/*
 * An XML document type.
 * Localname: DVPTransferMessage
 * Namespace: http://ksp.mkk.com.tr/dvp/message/SV/v0_005
 * Java type: tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument
 *
 * Automatically generated - do not modify.
 */
package tr.com.mkk.ksp.dvp.message.sv.v0005.impl;
/**
 * A document containing one DVPTransferMessage(@http://ksp.mkk.com.tr/dvp/message/SV/v0_005) element.
 *
 * This is a complex type.
 */
public class DVPTransferMessageDocumentImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument
{
    private static final long serialVersionUID = 1L;
    
    public DVPTransferMessageDocumentImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName DVPTRANSFERMESSAGE$0 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/dvp/message/SV/v0_005", "DVPTransferMessage");
    
    
    /**
     * Gets the "DVPTransferMessage" element
     */
    public tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage getDVPTransferMessage()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage target = null;
            target = (tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage)get_store().find_element_user(DVPTRANSFERMESSAGE$0, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * Sets the "DVPTransferMessage" element
     */
    public void setDVPTransferMessage(tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage dvpTransferMessage)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage target = null;
            target = (tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage)get_store().find_element_user(DVPTRANSFERMESSAGE$0, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage)get_store().add_element_user(DVPTRANSFERMESSAGE$0);
            }
            target.set(dvpTransferMessage);
        }
    }
    
    /**
     * Appends and returns a new empty "DVPTransferMessage" element
     */
    public tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage addNewDVPTransferMessage()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage target = null;
            target = (tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage)get_store().add_element_user(DVPTRANSFERMESSAGE$0);
            return target;
        }
    }
    /**
     * An XML DVPTransferMessage(@http://ksp.mkk.com.tr/dvp/message/SV/v0_005).
     *
     * This is a complex type.
     */
    public static class DVPTransferMessageImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage
    {
        private static final long serialVersionUID = 1L;
        
        public DVPTransferMessageImpl(org.apache.xmlbeans.SchemaType sType)
        {
            super(sType);
        }
        
        private static final javax.xml.namespace.QName ROOTMSG$0 = 
            new javax.xml.namespace.QName("http://ksp.mkk.com.tr/dvp/message/SV/v0_005", "RootMsg");
        private static final javax.xml.namespace.QName DVPTRANSFERBODY$2 = 
            new javax.xml.namespace.QName("http://ksp.mkk.com.tr/dvp/message/SV/v0_005", "DVPTransferBody");
        
        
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
         * Gets the "DVPTransferBody" element
         */
        public tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody getDVPTransferBody()
        {
            synchronized (monitor())
            {
                check_orphaned();
                tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody target = null;
                target = (tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody)get_store().find_element_user(DVPTRANSFERBODY$2, 0);
                if (target == null)
                {
                    return null;
                }
                return target;
            }
        }
        
        /**
         * Sets the "DVPTransferBody" element
         */
        public void setDVPTransferBody(tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody dvpTransferBody)
        {
            synchronized (monitor())
            {
                check_orphaned();
                tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody target = null;
                target = (tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody)get_store().find_element_user(DVPTRANSFERBODY$2, 0);
                if (target == null)
                {
                    target = (tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody)get_store().add_element_user(DVPTRANSFERBODY$2);
                }
                target.set(dvpTransferBody);
            }
        }
        
        /**
         * Appends and returns a new empty "DVPTransferBody" element
         */
        public tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody addNewDVPTransferBody()
        {
            synchronized (monitor())
            {
                check_orphaned();
                tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody target = null;
                target = (tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody)get_store().add_element_user(DVPTRANSFERBODY$2);
                return target;
            }
        }
        /**
         * An XML DVPTransferBody(@http://ksp.mkk.com.tr/dvp/message/SV/v0_005).
         *
         * This is a complex type.
         */
        public static class DVPTransferBodyImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody
        {
            private static final long serialVersionUID = 1L;
            
            public DVPTransferBodyImpl(org.apache.xmlbeans.SchemaType sType)
            {
                super(sType);
            }
            
            private static final javax.xml.namespace.QName DVPCREDITALLOCATION$0 = 
                new javax.xml.namespace.QName("http://ksp.mkk.com.tr/dvp/message/SV/v0_005", "DVPCreditAllocation");
            private static final javax.xml.namespace.QName DVPTRANSFERTAKASBANK$2 = 
                new javax.xml.namespace.QName("http://ksp.mkk.com.tr/dvp/message/SV/v0_005", "DVPTransferTakasbank");
            private static final javax.xml.namespace.QName MAKEDVP$4 = 
                new javax.xml.namespace.QName("http://ksp.mkk.com.tr/dvp/message/SV/v0_005", "MakeDVP");
            private static final javax.xml.namespace.QName CLRDDVP$6 = 
                new javax.xml.namespace.QName("http://ksp.mkk.com.tr/dvp/message/SV/v0_005", "ClrdDVP");
            private static final javax.xml.namespace.QName CHAINDVP$8 = 
                new javax.xml.namespace.QName("http://ksp.mkk.com.tr/dvp/message/SV/v0_005", "ChainDVP");
            private static final javax.xml.namespace.QName CANCELDVPCONTRACT$10 = 
                new javax.xml.namespace.QName("http://ksp.mkk.com.tr/dvp/message/SV/v0_005", "CancelDVPContract");
            
            
            /**
             * Gets the "DVPCreditAllocation" element
             */
            public tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody.DVPCreditAllocation getDVPCreditAllocation()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody.DVPCreditAllocation target = null;
                    target = (tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody.DVPCreditAllocation)get_store().find_element_user(DVPCREDITALLOCATION$0, 0);
                    if (target == null)
                    {
                      return null;
                    }
                    return target;
                }
            }
            
            /**
             * True if has "DVPCreditAllocation" element
             */
            public boolean isSetDVPCreditAllocation()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    return get_store().count_elements(DVPCREDITALLOCATION$0) != 0;
                }
            }
            
            /**
             * Sets the "DVPCreditAllocation" element
             */
            public void setDVPCreditAllocation(tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody.DVPCreditAllocation dvpCreditAllocation)
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody.DVPCreditAllocation target = null;
                    target = (tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody.DVPCreditAllocation)get_store().find_element_user(DVPCREDITALLOCATION$0, 0);
                    if (target == null)
                    {
                      target = (tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody.DVPCreditAllocation)get_store().add_element_user(DVPCREDITALLOCATION$0);
                    }
                    target.set(dvpCreditAllocation);
                }
            }
            
            /**
             * Appends and returns a new empty "DVPCreditAllocation" element
             */
            public tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody.DVPCreditAllocation addNewDVPCreditAllocation()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody.DVPCreditAllocation target = null;
                    target = (tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody.DVPCreditAllocation)get_store().add_element_user(DVPCREDITALLOCATION$0);
                    return target;
                }
            }
            
            /**
             * Unsets the "DVPCreditAllocation" element
             */
            public void unsetDVPCreditAllocation()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    get_store().remove_element(DVPCREDITALLOCATION$0, 0);
                }
            }
            
            /**
             * Gets array of all "DVPTransferTakasbank" elements
             */
            public tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody.DVPTransferTakasbank[] getDVPTransferTakasbankArray()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    java.util.List targetList = new java.util.ArrayList();
                    get_store().find_all_element_users(DVPTRANSFERTAKASBANK$2, targetList);
                    tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody.DVPTransferTakasbank[] result = new tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody.DVPTransferTakasbank[targetList.size()];
                    targetList.toArray(result);
                    return result;
                }
            }
            
            /**
             * Gets ith "DVPTransferTakasbank" element
             */
            public tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody.DVPTransferTakasbank getDVPTransferTakasbankArray(int i)
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody.DVPTransferTakasbank target = null;
                    target = (tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody.DVPTransferTakasbank)get_store().find_element_user(DVPTRANSFERTAKASBANK$2, i);
                    if (target == null)
                    {
                      throw new IndexOutOfBoundsException();
                    }
                    return target;
                }
            }
            
            /**
             * Returns number of "DVPTransferTakasbank" element
             */
            public int sizeOfDVPTransferTakasbankArray()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    return get_store().count_elements(DVPTRANSFERTAKASBANK$2);
                }
            }
            
            /**
             * Sets array of all "DVPTransferTakasbank" element
             */
            public void setDVPTransferTakasbankArray(tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody.DVPTransferTakasbank[] dvpTransferTakasbankArray)
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    arraySetterHelper(dvpTransferTakasbankArray, DVPTRANSFERTAKASBANK$2);
                }
            }
            
            /**
             * Sets ith "DVPTransferTakasbank" element
             */
            public void setDVPTransferTakasbankArray(int i, tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody.DVPTransferTakasbank dvpTransferTakasbank)
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody.DVPTransferTakasbank target = null;
                    target = (tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody.DVPTransferTakasbank)get_store().find_element_user(DVPTRANSFERTAKASBANK$2, i);
                    if (target == null)
                    {
                      throw new IndexOutOfBoundsException();
                    }
                    target.set(dvpTransferTakasbank);
                }
            }
            
            /**
             * Inserts and returns a new empty value (as xml) as the ith "DVPTransferTakasbank" element
             */
            public tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody.DVPTransferTakasbank insertNewDVPTransferTakasbank(int i)
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody.DVPTransferTakasbank target = null;
                    target = (tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody.DVPTransferTakasbank)get_store().insert_element_user(DVPTRANSFERTAKASBANK$2, i);
                    return target;
                }
            }
            
            /**
             * Appends and returns a new empty value (as xml) as the last "DVPTransferTakasbank" element
             */
            public tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody.DVPTransferTakasbank addNewDVPTransferTakasbank()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody.DVPTransferTakasbank target = null;
                    target = (tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody.DVPTransferTakasbank)get_store().add_element_user(DVPTRANSFERTAKASBANK$2);
                    return target;
                }
            }
            
            /**
             * Removes the ith "DVPTransferTakasbank" element
             */
            public void removeDVPTransferTakasbank(int i)
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    get_store().remove_element(DVPTRANSFERTAKASBANK$2, i);
                }
            }
            
            /**
             * Gets the "MakeDVP" element
             */
            public tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody.MakeDVP getMakeDVP()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody.MakeDVP target = null;
                    target = (tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody.MakeDVP)get_store().find_element_user(MAKEDVP$4, 0);
                    if (target == null)
                    {
                      return null;
                    }
                    return target;
                }
            }
            
            /**
             * True if has "MakeDVP" element
             */
            public boolean isSetMakeDVP()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    return get_store().count_elements(MAKEDVP$4) != 0;
                }
            }
            
            /**
             * Sets the "MakeDVP" element
             */
            public void setMakeDVP(tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody.MakeDVP makeDVP)
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody.MakeDVP target = null;
                    target = (tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody.MakeDVP)get_store().find_element_user(MAKEDVP$4, 0);
                    if (target == null)
                    {
                      target = (tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody.MakeDVP)get_store().add_element_user(MAKEDVP$4);
                    }
                    target.set(makeDVP);
                }
            }
            
            /**
             * Appends and returns a new empty "MakeDVP" element
             */
            public tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody.MakeDVP addNewMakeDVP()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody.MakeDVP target = null;
                    target = (tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody.MakeDVP)get_store().add_element_user(MAKEDVP$4);
                    return target;
                }
            }
            
            /**
             * Unsets the "MakeDVP" element
             */
            public void unsetMakeDVP()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    get_store().remove_element(MAKEDVP$4, 0);
                }
            }
            
            /**
             * Gets the "ClrdDVP" element
             */
            public tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody.ClrdDVP getClrdDVP()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody.ClrdDVP target = null;
                    target = (tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody.ClrdDVP)get_store().find_element_user(CLRDDVP$6, 0);
                    if (target == null)
                    {
                      return null;
                    }
                    return target;
                }
            }
            
            /**
             * True if has "ClrdDVP" element
             */
            public boolean isSetClrdDVP()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    return get_store().count_elements(CLRDDVP$6) != 0;
                }
            }
            
            /**
             * Sets the "ClrdDVP" element
             */
            public void setClrdDVP(tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody.ClrdDVP clrdDVP)
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody.ClrdDVP target = null;
                    target = (tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody.ClrdDVP)get_store().find_element_user(CLRDDVP$6, 0);
                    if (target == null)
                    {
                      target = (tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody.ClrdDVP)get_store().add_element_user(CLRDDVP$6);
                    }
                    target.set(clrdDVP);
                }
            }
            
            /**
             * Appends and returns a new empty "ClrdDVP" element
             */
            public tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody.ClrdDVP addNewClrdDVP()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody.ClrdDVP target = null;
                    target = (tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody.ClrdDVP)get_store().add_element_user(CLRDDVP$6);
                    return target;
                }
            }
            
            /**
             * Unsets the "ClrdDVP" element
             */
            public void unsetClrdDVP()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    get_store().remove_element(CLRDDVP$6, 0);
                }
            }
            
            /**
             * Gets the "ChainDVP" element
             */
            public tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody.ChainDVP getChainDVP()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody.ChainDVP target = null;
                    target = (tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody.ChainDVP)get_store().find_element_user(CHAINDVP$8, 0);
                    if (target == null)
                    {
                      return null;
                    }
                    return target;
                }
            }
            
            /**
             * True if has "ChainDVP" element
             */
            public boolean isSetChainDVP()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    return get_store().count_elements(CHAINDVP$8) != 0;
                }
            }
            
            /**
             * Sets the "ChainDVP" element
             */
            public void setChainDVP(tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody.ChainDVP chainDVP)
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody.ChainDVP target = null;
                    target = (tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody.ChainDVP)get_store().find_element_user(CHAINDVP$8, 0);
                    if (target == null)
                    {
                      target = (tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody.ChainDVP)get_store().add_element_user(CHAINDVP$8);
                    }
                    target.set(chainDVP);
                }
            }
            
            /**
             * Appends and returns a new empty "ChainDVP" element
             */
            public tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody.ChainDVP addNewChainDVP()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody.ChainDVP target = null;
                    target = (tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody.ChainDVP)get_store().add_element_user(CHAINDVP$8);
                    return target;
                }
            }
            
            /**
             * Unsets the "ChainDVP" element
             */
            public void unsetChainDVP()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    get_store().remove_element(CHAINDVP$8, 0);
                }
            }
            
            /**
             * Gets the "CancelDVPContract" element
             */
            public tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody.CancelDVPContract getCancelDVPContract()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody.CancelDVPContract target = null;
                    target = (tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody.CancelDVPContract)get_store().find_element_user(CANCELDVPCONTRACT$10, 0);
                    if (target == null)
                    {
                      return null;
                    }
                    return target;
                }
            }
            
            /**
             * True if has "CancelDVPContract" element
             */
            public boolean isSetCancelDVPContract()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    return get_store().count_elements(CANCELDVPCONTRACT$10) != 0;
                }
            }
            
            /**
             * Sets the "CancelDVPContract" element
             */
            public void setCancelDVPContract(tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody.CancelDVPContract cancelDVPContract)
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody.CancelDVPContract target = null;
                    target = (tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody.CancelDVPContract)get_store().find_element_user(CANCELDVPCONTRACT$10, 0);
                    if (target == null)
                    {
                      target = (tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody.CancelDVPContract)get_store().add_element_user(CANCELDVPCONTRACT$10);
                    }
                    target.set(cancelDVPContract);
                }
            }
            
            /**
             * Appends and returns a new empty "CancelDVPContract" element
             */
            public tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody.CancelDVPContract addNewCancelDVPContract()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody.CancelDVPContract target = null;
                    target = (tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody.CancelDVPContract)get_store().add_element_user(CANCELDVPCONTRACT$10);
                    return target;
                }
            }
            
            /**
             * Unsets the "CancelDVPContract" element
             */
            public void unsetCancelDVPContract()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    get_store().remove_element(CANCELDVPCONTRACT$10, 0);
                }
            }
            /**
             * An XML DVPCreditAllocation(@http://ksp.mkk.com.tr/dvp/message/SV/v0_005).
             *
             * This is a complex type.
             */
            public static class DVPCreditAllocationImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody.DVPCreditAllocation
            {
                private static final long serialVersionUID = 1L;
                
                public DVPCreditAllocationImpl(org.apache.xmlbeans.SchemaType sType)
                {
                    super(sType);
                }
                
                private static final javax.xml.namespace.QName ORDERSEQNO$0 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/dvp/message/SV/v0_005", "OrderSeqNo");
                private static final javax.xml.namespace.QName SETTDATE$2 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/dvp/message/SV/v0_005", "SettDate");
                private static final javax.xml.namespace.QName SENDMBRCODE$4 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/dvp/message/SV/v0_005", "SendMbrCode");
                private static final javax.xml.namespace.QName RCVMBRCODE$6 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/dvp/message/SV/v0_005", "RcvMbrCode");
                private static final javax.xml.namespace.QName RCVINVSACCNO$8 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/dvp/message/SV/v0_005", "RcvInvsAccNo");
                private static final javax.xml.namespace.QName RCVINVSSUBACCNO$10 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/dvp/message/SV/v0_005", "RcvInvsSubAccNo");
                private static final javax.xml.namespace.QName DVPCONTRACTNO$12 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/dvp/message/SV/v0_005", "DVPContractNo");
                private static final javax.xml.namespace.QName MIC$14 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/dvp/message/SV/v0_005", "MIC");
                private static final javax.xml.namespace.QName ISIN$16 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/dvp/message/SV/v0_005", "ISIN");
                private static final javax.xml.namespace.QName SECADDDEF$18 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/dvp/message/SV/v0_005", "SecAddDef");
                private static final javax.xml.namespace.QName AMOUNT$20 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/dvp/message/SV/v0_005", "Amount");
                
                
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
                 * Gets the "SendMbrCode" element
                 */
                public java.lang.String getSendMbrCode()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SENDMBRCODE$4, 0);
                      if (target == null)
                      {
                        return null;
                      }
                      return target.getStringValue();
                    }
                }
                
                /**
                 * Gets (as xml) the "SendMbrCode" element
                 */
                public tr.com.mkk.ksp.common.message.v0005.MemberCode xgetSendMbrCode()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.MemberCode target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.MemberCode)get_store().find_element_user(SENDMBRCODE$4, 0);
                      return target;
                    }
                }
                
                /**
                 * Sets the "SendMbrCode" element
                 */
                public void setSendMbrCode(java.lang.String sendMbrCode)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SENDMBRCODE$4, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(SENDMBRCODE$4);
                      }
                      target.setStringValue(sendMbrCode);
                    }
                }
                
                /**
                 * Sets (as xml) the "SendMbrCode" element
                 */
                public void xsetSendMbrCode(tr.com.mkk.ksp.common.message.v0005.MemberCode sendMbrCode)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.MemberCode target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.MemberCode)get_store().find_element_user(SENDMBRCODE$4, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.MemberCode)get_store().add_element_user(SENDMBRCODE$4);
                      }
                      target.set(sendMbrCode);
                    }
                }
                
                /**
                 * Gets the "RcvMbrCode" element
                 */
                public java.lang.String getRcvMbrCode()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(RCVMBRCODE$6, 0);
                      if (target == null)
                      {
                        return null;
                      }
                      return target.getStringValue();
                    }
                }
                
                /**
                 * Gets (as xml) the "RcvMbrCode" element
                 */
                public tr.com.mkk.ksp.common.message.v0005.MemberCode xgetRcvMbrCode()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.MemberCode target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.MemberCode)get_store().find_element_user(RCVMBRCODE$6, 0);
                      return target;
                    }
                }
                
                /**
                 * Sets the "RcvMbrCode" element
                 */
                public void setRcvMbrCode(java.lang.String rcvMbrCode)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(RCVMBRCODE$6, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(RCVMBRCODE$6);
                      }
                      target.setStringValue(rcvMbrCode);
                    }
                }
                
                /**
                 * Sets (as xml) the "RcvMbrCode" element
                 */
                public void xsetRcvMbrCode(tr.com.mkk.ksp.common.message.v0005.MemberCode rcvMbrCode)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.MemberCode target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.MemberCode)get_store().find_element_user(RCVMBRCODE$6, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.MemberCode)get_store().add_element_user(RCVMBRCODE$6);
                      }
                      target.set(rcvMbrCode);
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
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(RCVINVSACCNO$8, 0);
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
                      target = (tr.com.mkk.ksp.common.message.v0005.AccountNumber)get_store().find_element_user(RCVINVSACCNO$8, 0);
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
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(RCVINVSACCNO$8, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(RCVINVSACCNO$8);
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
                      target = (tr.com.mkk.ksp.common.message.v0005.AccountNumber)get_store().find_element_user(RCVINVSACCNO$8, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.AccountNumber)get_store().add_element_user(RCVINVSACCNO$8);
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
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(RCVINVSSUBACCNO$10, 0);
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
                      target = (tr.com.mkk.ksp.common.message.v0005.SubAccountCode)get_store().find_element_user(RCVINVSSUBACCNO$10, 0);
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
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(RCVINVSSUBACCNO$10, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(RCVINVSSUBACCNO$10);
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
                      target = (tr.com.mkk.ksp.common.message.v0005.SubAccountCode)get_store().find_element_user(RCVINVSSUBACCNO$10, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.SubAccountCode)get_store().add_element_user(RCVINVSSUBACCNO$10);
                      }
                      target.set(rcvInvsSubAccNo);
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
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(DVPCONTRACTNO$12, 0);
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
                      target = (tr.com.mkk.ksp.common.message.v0005.DVPContractNumber)get_store().find_element_user(DVPCONTRACTNO$12, 0);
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
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(DVPCONTRACTNO$12, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(DVPCONTRACTNO$12);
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
                      target = (tr.com.mkk.ksp.common.message.v0005.DVPContractNumber)get_store().find_element_user(DVPCONTRACTNO$12, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.DVPContractNumber)get_store().add_element_user(DVPCONTRACTNO$12);
                      }
                      target.set(dvpContractNo);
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
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MIC$14, 0);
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
                      target = (tr.com.mkk.ksp.common.message.v0005.MICCode)get_store().find_element_user(MIC$14, 0);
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
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MIC$14, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(MIC$14);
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
                      target = (tr.com.mkk.ksp.common.message.v0005.MICCode)get_store().find_element_user(MIC$14, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.MICCode)get_store().add_element_user(MIC$14);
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
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ISIN$16, 0);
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
                      target = (tr.com.mkk.ksp.common.message.v0005.ISIN)get_store().find_element_user(ISIN$16, 0);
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
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ISIN$16, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ISIN$16);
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
                      target = (tr.com.mkk.ksp.common.message.v0005.ISIN)get_store().find_element_user(ISIN$16, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.ISIN)get_store().add_element_user(ISIN$16);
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
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SECADDDEF$18, 0);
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
                      target = (tr.com.mkk.ksp.common.message.v0005.SecurityAdditionalDefinitionCode)get_store().find_element_user(SECADDDEF$18, 0);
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
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SECADDDEF$18, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(SECADDDEF$18);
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
                      target = (tr.com.mkk.ksp.common.message.v0005.SecurityAdditionalDefinitionCode)get_store().find_element_user(SECADDDEF$18, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.SecurityAdditionalDefinitionCode)get_store().add_element_user(SECADDDEF$18);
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
            /**
             * An XML DVPTransferTakasbank(@http://ksp.mkk.com.tr/dvp/message/SV/v0_005).
             *
             * This is a complex type.
             */
            public static class DVPTransferTakasbankImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody.DVPTransferTakasbank
            {
                private static final long serialVersionUID = 1L;
                
                public DVPTransferTakasbankImpl(org.apache.xmlbeans.SchemaType sType)
                {
                    super(sType);
                }
                
                private static final javax.xml.namespace.QName ORDERSEQNO$0 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/dvp/message/SV/v0_005", "OrderSeqNo");
                private static final javax.xml.namespace.QName VALUEDATE$2 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/dvp/message/SV/v0_005", "ValueDate");
                private static final javax.xml.namespace.QName DVPCONTRACTNO$4 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/dvp/message/SV/v0_005", "DVPContractNo");
                private static final javax.xml.namespace.QName ISPIECEBLOCKAGE$6 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/dvp/message/SV/v0_005", "IsPieceBlockage");
                private static final javax.xml.namespace.QName SENDINSTCODE$8 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/dvp/message/SV/v0_005", "SendInstCode");
                private static final javax.xml.namespace.QName SENDINVSACCNO$10 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/dvp/message/SV/v0_005", "SendInvsAccNo");
                private static final javax.xml.namespace.QName SENDINVSSUBACCNO$12 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/dvp/message/SV/v0_005", "SendInvsSubAccNo");
                private static final javax.xml.namespace.QName RCVINSTCODE$14 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/dvp/message/SV/v0_005", "RcvInstCode");
                private static final javax.xml.namespace.QName RCVINVSACCNO$16 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/dvp/message/SV/v0_005", "RcvInvsAccNo");
                private static final javax.xml.namespace.QName RCVINVSSUBACCNO$18 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/dvp/message/SV/v0_005", "RcvInvsSubAccNo");
                private static final javax.xml.namespace.QName MIC$20 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/dvp/message/SV/v0_005", "MIC");
                private static final javax.xml.namespace.QName ISIN$22 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/dvp/message/SV/v0_005", "ISIN");
                private static final javax.xml.namespace.QName SECADDDEF$24 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/dvp/message/SV/v0_005", "SecAddDef");
                private static final javax.xml.namespace.QName AMOUNT$26 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/dvp/message/SV/v0_005", "Amount");
                private static final javax.xml.namespace.QName CLRDINSTCODE$28 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/dvp/message/SV/v0_005", "ClrdInstCode");
                private static final javax.xml.namespace.QName CLRDAMOUNT$30 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/dvp/message/SV/v0_005", "ClrdAmount");
                private static final javax.xml.namespace.QName MARKETCONTRACTID$32 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/dvp/message/SV/v0_005", "MarketContractId");
                
                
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
                 * Gets the "DVPContractNo" element
                 */
                public java.math.BigInteger getDVPContractNo()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(DVPCONTRACTNO$4, 0);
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
                      target = (tr.com.mkk.ksp.common.message.v0005.DVPContractNumber)get_store().find_element_user(DVPCONTRACTNO$4, 0);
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
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(DVPCONTRACTNO$4, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(DVPCONTRACTNO$4);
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
                      target = (tr.com.mkk.ksp.common.message.v0005.DVPContractNumber)get_store().find_element_user(DVPCONTRACTNO$4, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.DVPContractNumber)get_store().add_element_user(DVPCONTRACTNO$4);
                      }
                      target.set(dvpContractNo);
                    }
                }
                
                /**
                 * Gets the "IsPieceBlockage" element
                 */
                public java.lang.String getIsPieceBlockage()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ISPIECEBLOCKAGE$6, 0);
                      if (target == null)
                      {
                        return null;
                      }
                      return target.getStringValue();
                    }
                }
                
                /**
                 * Gets (as xml) the "IsPieceBlockage" element
                 */
                public tr.com.mkk.ksp.common.message.v0005.YesNo xgetIsPieceBlockage()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.YesNo target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.YesNo)get_store().find_element_user(ISPIECEBLOCKAGE$6, 0);
                      return target;
                    }
                }
                
                /**
                 * Sets the "IsPieceBlockage" element
                 */
                public void setIsPieceBlockage(java.lang.String isPieceBlockage)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ISPIECEBLOCKAGE$6, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ISPIECEBLOCKAGE$6);
                      }
                      target.setStringValue(isPieceBlockage);
                    }
                }
                
                /**
                 * Sets (as xml) the "IsPieceBlockage" element
                 */
                public void xsetIsPieceBlockage(tr.com.mkk.ksp.common.message.v0005.YesNo isPieceBlockage)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.YesNo target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.YesNo)get_store().find_element_user(ISPIECEBLOCKAGE$6, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.YesNo)get_store().add_element_user(ISPIECEBLOCKAGE$6);
                      }
                      target.set(isPieceBlockage);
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
                 * Gets the "ClrdInstCode" element
                 */
                public java.lang.String getClrdInstCode()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CLRDINSTCODE$28, 0);
                      if (target == null)
                      {
                        return null;
                      }
                      return target.getStringValue();
                    }
                }
                
                /**
                 * Gets (as xml) the "ClrdInstCode" element
                 */
                public tr.com.mkk.ksp.common.message.v0005.MemberCode xgetClrdInstCode()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.MemberCode target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.MemberCode)get_store().find_element_user(CLRDINSTCODE$28, 0);
                      return target;
                    }
                }
                
                /**
                 * True if has "ClrdInstCode" element
                 */
                public boolean isSetClrdInstCode()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      return get_store().count_elements(CLRDINSTCODE$28) != 0;
                    }
                }
                
                /**
                 * Sets the "ClrdInstCode" element
                 */
                public void setClrdInstCode(java.lang.String clrdInstCode)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CLRDINSTCODE$28, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CLRDINSTCODE$28);
                      }
                      target.setStringValue(clrdInstCode);
                    }
                }
                
                /**
                 * Sets (as xml) the "ClrdInstCode" element
                 */
                public void xsetClrdInstCode(tr.com.mkk.ksp.common.message.v0005.MemberCode clrdInstCode)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.MemberCode target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.MemberCode)get_store().find_element_user(CLRDINSTCODE$28, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.MemberCode)get_store().add_element_user(CLRDINSTCODE$28);
                      }
                      target.set(clrdInstCode);
                    }
                }
                
                /**
                 * Unsets the "ClrdInstCode" element
                 */
                public void unsetClrdInstCode()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      get_store().remove_element(CLRDINSTCODE$28, 0);
                    }
                }
                
                /**
                 * Gets the "ClrdAmount" element
                 */
                public java.math.BigDecimal getClrdAmount()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CLRDAMOUNT$30, 0);
                      if (target == null)
                      {
                        return null;
                      }
                      return target.getBigDecimalValue();
                    }
                }
                
                /**
                 * Gets (as xml) the "ClrdAmount" element
                 */
                public tr.com.mkk.ksp.common.message.v0005.AmountType xgetClrdAmount()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.AmountType target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.AmountType)get_store().find_element_user(CLRDAMOUNT$30, 0);
                      return target;
                    }
                }
                
                /**
                 * True if has "ClrdAmount" element
                 */
                public boolean isSetClrdAmount()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      return get_store().count_elements(CLRDAMOUNT$30) != 0;
                    }
                }
                
                /**
                 * Sets the "ClrdAmount" element
                 */
                public void setClrdAmount(java.math.BigDecimal clrdAmount)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CLRDAMOUNT$30, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CLRDAMOUNT$30);
                      }
                      target.setBigDecimalValue(clrdAmount);
                    }
                }
                
                /**
                 * Sets (as xml) the "ClrdAmount" element
                 */
                public void xsetClrdAmount(tr.com.mkk.ksp.common.message.v0005.AmountType clrdAmount)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.AmountType target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.AmountType)get_store().find_element_user(CLRDAMOUNT$30, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.AmountType)get_store().add_element_user(CLRDAMOUNT$30);
                      }
                      target.set(clrdAmount);
                    }
                }
                
                /**
                 * Unsets the "ClrdAmount" element
                 */
                public void unsetClrdAmount()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      get_store().remove_element(CLRDAMOUNT$30, 0);
                    }
                }
                
                /**
                 * Gets the "MarketContractId" element
                 */
                public java.lang.String getMarketContractId()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MARKETCONTRACTID$32, 0);
                      if (target == null)
                      {
                        return null;
                      }
                      return target.getStringValue();
                    }
                }
                
                /**
                 * Gets (as xml) the "MarketContractId" element
                 */
                public tr.com.mkk.ksp.common.message.v0005.BicCode xgetMarketContractId()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.BicCode target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.BicCode)get_store().find_element_user(MARKETCONTRACTID$32, 0);
                      return target;
                    }
                }
                
                /**
                 * True if has "MarketContractId" element
                 */
                public boolean isSetMarketContractId()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      return get_store().count_elements(MARKETCONTRACTID$32) != 0;
                    }
                }
                
                /**
                 * Sets the "MarketContractId" element
                 */
                public void setMarketContractId(java.lang.String marketContractId)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MARKETCONTRACTID$32, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(MARKETCONTRACTID$32);
                      }
                      target.setStringValue(marketContractId);
                    }
                }
                
                /**
                 * Sets (as xml) the "MarketContractId" element
                 */
                public void xsetMarketContractId(tr.com.mkk.ksp.common.message.v0005.BicCode marketContractId)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.BicCode target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.BicCode)get_store().find_element_user(MARKETCONTRACTID$32, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.BicCode)get_store().add_element_user(MARKETCONTRACTID$32);
                      }
                      target.set(marketContractId);
                    }
                }
                
                /**
                 * Unsets the "MarketContractId" element
                 */
                public void unsetMarketContractId()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      get_store().remove_element(MARKETCONTRACTID$32, 0);
                    }
                }
            }
            /**
             * An XML MakeDVP(@http://ksp.mkk.com.tr/dvp/message/SV/v0_005).
             *
             * This is a complex type.
             */
            public static class MakeDVPImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody.MakeDVP
            {
                private static final long serialVersionUID = 1L;
                
                public MakeDVPImpl(org.apache.xmlbeans.SchemaType sType)
                {
                    super(sType);
                }
                
                private static final javax.xml.namespace.QName VALUEDATE$0 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/dvp/message/SV/v0_005", "ValueDate");
                private static final javax.xml.namespace.QName LASTEXECUTIONTIME$2 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/dvp/message/SV/v0_005", "LastExecutionTime");
                private static final javax.xml.namespace.QName MIC$4 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/dvp/message/SV/v0_005", "MIC");
                private static final javax.xml.namespace.QName ISIN$6 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/dvp/message/SV/v0_005", "ISIN");
                private static final javax.xml.namespace.QName SECADDDEF$8 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/dvp/message/SV/v0_005", "SecAddDef");
                private static final javax.xml.namespace.QName CHAINNO$10 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/dvp/message/SV/v0_005", "ChainNo");
                private static final javax.xml.namespace.QName CASHTRANSFER$12 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/dvp/message/SV/v0_005", "CashTransfer");
                private static final javax.xml.namespace.QName MAKEDVPORDER$14 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/dvp/message/SV/v0_005", "MakeDVPOrder");
                
                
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
                 * Gets the "LastExecutionTime" element
                 */
                public java.lang.String getLastExecutionTime()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(LASTEXECUTIONTIME$2, 0);
                      if (target == null)
                      {
                        return null;
                      }
                      return target.getStringValue();
                    }
                }
                
                /**
                 * Gets (as xml) the "LastExecutionTime" element
                 */
                public tr.com.mkk.ksp.common.message.v0005.DateTimeType xgetLastExecutionTime()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.DateTimeType target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.DateTimeType)get_store().find_element_user(LASTEXECUTIONTIME$2, 0);
                      return target;
                    }
                }
                
                /**
                 * Sets the "LastExecutionTime" element
                 */
                public void setLastExecutionTime(java.lang.String lastExecutionTime)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(LASTEXECUTIONTIME$2, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(LASTEXECUTIONTIME$2);
                      }
                      target.setStringValue(lastExecutionTime);
                    }
                }
                
                /**
                 * Sets (as xml) the "LastExecutionTime" element
                 */
                public void xsetLastExecutionTime(tr.com.mkk.ksp.common.message.v0005.DateTimeType lastExecutionTime)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.DateTimeType target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.DateTimeType)get_store().find_element_user(LASTEXECUTIONTIME$2, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.DateTimeType)get_store().add_element_user(LASTEXECUTIONTIME$2);
                      }
                      target.set(lastExecutionTime);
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
                 * Gets the "ChainNo" element
                 */
                public java.math.BigDecimal getChainNo()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CHAINNO$10, 0);
                      if (target == null)
                      {
                        return null;
                      }
                      return target.getBigDecimalValue();
                    }
                }
                
                /**
                 * Gets (as xml) the "ChainNo" element
                 */
                public tr.com.mkk.ksp.common.message.v0005.CRINumber xgetChainNo()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.CRINumber target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.CRINumber)get_store().find_element_user(CHAINNO$10, 0);
                      return target;
                    }
                }
                
                /**
                 * True if has "ChainNo" element
                 */
                public boolean isSetChainNo()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      return get_store().count_elements(CHAINNO$10) != 0;
                    }
                }
                
                /**
                 * Sets the "ChainNo" element
                 */
                public void setChainNo(java.math.BigDecimal chainNo)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CHAINNO$10, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CHAINNO$10);
                      }
                      target.setBigDecimalValue(chainNo);
                    }
                }
                
                /**
                 * Sets (as xml) the "ChainNo" element
                 */
                public void xsetChainNo(tr.com.mkk.ksp.common.message.v0005.CRINumber chainNo)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.CRINumber target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.CRINumber)get_store().find_element_user(CHAINNO$10, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.CRINumber)get_store().add_element_user(CHAINNO$10);
                      }
                      target.set(chainNo);
                    }
                }
                
                /**
                 * Unsets the "ChainNo" element
                 */
                public void unsetChainNo()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      get_store().remove_element(CHAINNO$10, 0);
                    }
                }
                
                /**
                 * Gets the "CashTransfer" element
                 */
                public java.lang.String getCashTransfer()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CASHTRANSFER$12, 0);
                      if (target == null)
                      {
                        return null;
                      }
                      return target.getStringValue();
                    }
                }
                
                /**
                 * Gets (as xml) the "CashTransfer" element
                 */
                public tr.com.mkk.ksp.common.message.v0005.YesNo xgetCashTransfer()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.YesNo target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.YesNo)get_store().find_element_user(CASHTRANSFER$12, 0);
                      return target;
                    }
                }
                
                /**
                 * True if has "CashTransfer" element
                 */
                public boolean isSetCashTransfer()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      return get_store().count_elements(CASHTRANSFER$12) != 0;
                    }
                }
                
                /**
                 * Sets the "CashTransfer" element
                 */
                public void setCashTransfer(java.lang.String cashTransfer)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CASHTRANSFER$12, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CASHTRANSFER$12);
                      }
                      target.setStringValue(cashTransfer);
                    }
                }
                
                /**
                 * Sets (as xml) the "CashTransfer" element
                 */
                public void xsetCashTransfer(tr.com.mkk.ksp.common.message.v0005.YesNo cashTransfer)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.YesNo target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.YesNo)get_store().find_element_user(CASHTRANSFER$12, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.YesNo)get_store().add_element_user(CASHTRANSFER$12);
                      }
                      target.set(cashTransfer);
                    }
                }
                
                /**
                 * Unsets the "CashTransfer" element
                 */
                public void unsetCashTransfer()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      get_store().remove_element(CASHTRANSFER$12, 0);
                    }
                }
                
                /**
                 * Gets array of all "MakeDVPOrder" elements
                 */
                public tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody.MakeDVP.MakeDVPOrder[] getMakeDVPOrderArray()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      java.util.List targetList = new java.util.ArrayList();
                      get_store().find_all_element_users(MAKEDVPORDER$14, targetList);
                      tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody.MakeDVP.MakeDVPOrder[] result = new tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody.MakeDVP.MakeDVPOrder[targetList.size()];
                      targetList.toArray(result);
                      return result;
                    }
                }
                
                /**
                 * Gets ith "MakeDVPOrder" element
                 */
                public tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody.MakeDVP.MakeDVPOrder getMakeDVPOrderArray(int i)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody.MakeDVP.MakeDVPOrder target = null;
                      target = (tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody.MakeDVP.MakeDVPOrder)get_store().find_element_user(MAKEDVPORDER$14, i);
                      if (target == null)
                      {
                        throw new IndexOutOfBoundsException();
                      }
                      return target;
                    }
                }
                
                /**
                 * Returns number of "MakeDVPOrder" element
                 */
                public int sizeOfMakeDVPOrderArray()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      return get_store().count_elements(MAKEDVPORDER$14);
                    }
                }
                
                /**
                 * Sets array of all "MakeDVPOrder" element
                 */
                public void setMakeDVPOrderArray(tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody.MakeDVP.MakeDVPOrder[] makeDVPOrderArray)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      arraySetterHelper(makeDVPOrderArray, MAKEDVPORDER$14);
                    }
                }
                
                /**
                 * Sets ith "MakeDVPOrder" element
                 */
                public void setMakeDVPOrderArray(int i, tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody.MakeDVP.MakeDVPOrder makeDVPOrder)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody.MakeDVP.MakeDVPOrder target = null;
                      target = (tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody.MakeDVP.MakeDVPOrder)get_store().find_element_user(MAKEDVPORDER$14, i);
                      if (target == null)
                      {
                        throw new IndexOutOfBoundsException();
                      }
                      target.set(makeDVPOrder);
                    }
                }
                
                /**
                 * Inserts and returns a new empty value (as xml) as the ith "MakeDVPOrder" element
                 */
                public tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody.MakeDVP.MakeDVPOrder insertNewMakeDVPOrder(int i)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody.MakeDVP.MakeDVPOrder target = null;
                      target = (tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody.MakeDVP.MakeDVPOrder)get_store().insert_element_user(MAKEDVPORDER$14, i);
                      return target;
                    }
                }
                
                /**
                 * Appends and returns a new empty value (as xml) as the last "MakeDVPOrder" element
                 */
                public tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody.MakeDVP.MakeDVPOrder addNewMakeDVPOrder()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody.MakeDVP.MakeDVPOrder target = null;
                      target = (tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody.MakeDVP.MakeDVPOrder)get_store().add_element_user(MAKEDVPORDER$14);
                      return target;
                    }
                }
                
                /**
                 * Removes the ith "MakeDVPOrder" element
                 */
                public void removeMakeDVPOrder(int i)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      get_store().remove_element(MAKEDVPORDER$14, i);
                    }
                }
                /**
                 * An XML MakeDVPOrder(@http://ksp.mkk.com.tr/dvp/message/SV/v0_005).
                 *
                 * This is a complex type.
                 */
                public static class MakeDVPOrderImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody.MakeDVP.MakeDVPOrder
                {
                    private static final long serialVersionUID = 1L;
                    
                    public MakeDVPOrderImpl(org.apache.xmlbeans.SchemaType sType)
                    {
                      super(sType);
                    }
                    
                    private static final javax.xml.namespace.QName ORDERSEQNO$0 = 
                      new javax.xml.namespace.QName("http://ksp.mkk.com.tr/dvp/message/SV/v0_005", "OrderSeqNo");
                    private static final javax.xml.namespace.QName DVPCONTRACTNO$2 = 
                      new javax.xml.namespace.QName("http://ksp.mkk.com.tr/dvp/message/SV/v0_005", "DVPContractNo");
                    private static final javax.xml.namespace.QName SENDINSTCODE$4 = 
                      new javax.xml.namespace.QName("http://ksp.mkk.com.tr/dvp/message/SV/v0_005", "SendInstCode");
                    private static final javax.xml.namespace.QName SENDINVSACCNO$6 = 
                      new javax.xml.namespace.QName("http://ksp.mkk.com.tr/dvp/message/SV/v0_005", "SendInvsAccNo");
                    private static final javax.xml.namespace.QName SENDINVSSUBACCNO$8 = 
                      new javax.xml.namespace.QName("http://ksp.mkk.com.tr/dvp/message/SV/v0_005", "SendInvsSubAccNo");
                    private static final javax.xml.namespace.QName RCVINSTCODE$10 = 
                      new javax.xml.namespace.QName("http://ksp.mkk.com.tr/dvp/message/SV/v0_005", "RcvInstCode");
                    private static final javax.xml.namespace.QName RCVINVSACCNO$12 = 
                      new javax.xml.namespace.QName("http://ksp.mkk.com.tr/dvp/message/SV/v0_005", "RcvInvsAccNo");
                    private static final javax.xml.namespace.QName RCVINVSSUBACCNO$14 = 
                      new javax.xml.namespace.QName("http://ksp.mkk.com.tr/dvp/message/SV/v0_005", "RcvInvsSubAccNo");
                    private static final javax.xml.namespace.QName AMOUNT$16 = 
                      new javax.xml.namespace.QName("http://ksp.mkk.com.tr/dvp/message/SV/v0_005", "Amount");
                    private static final javax.xml.namespace.QName CLRDINSTCODE$18 = 
                      new javax.xml.namespace.QName("http://ksp.mkk.com.tr/dvp/message/SV/v0_005", "ClrdInstCode");
                    private static final javax.xml.namespace.QName CLRDAMOUNT$20 = 
                      new javax.xml.namespace.QName("http://ksp.mkk.com.tr/dvp/message/SV/v0_005", "ClrdAmount");
                    
                    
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
                     * Gets the "SendInstCode" element
                     */
                    public java.lang.String getSendInstCode()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SENDINSTCODE$4, 0);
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
                        target = (tr.com.mkk.ksp.common.message.v0005.MemberCode)get_store().find_element_user(SENDINSTCODE$4, 0);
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
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SENDINSTCODE$4, 0);
                        if (target == null)
                        {
                          target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(SENDINSTCODE$4);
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
                        target = (tr.com.mkk.ksp.common.message.v0005.MemberCode)get_store().find_element_user(SENDINSTCODE$4, 0);
                        if (target == null)
                        {
                          target = (tr.com.mkk.ksp.common.message.v0005.MemberCode)get_store().add_element_user(SENDINSTCODE$4);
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
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SENDINVSACCNO$6, 0);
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
                        target = (tr.com.mkk.ksp.common.message.v0005.AccountNumber)get_store().find_element_user(SENDINVSACCNO$6, 0);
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
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SENDINVSACCNO$6, 0);
                        if (target == null)
                        {
                          target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(SENDINVSACCNO$6);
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
                        target = (tr.com.mkk.ksp.common.message.v0005.AccountNumber)get_store().find_element_user(SENDINVSACCNO$6, 0);
                        if (target == null)
                        {
                          target = (tr.com.mkk.ksp.common.message.v0005.AccountNumber)get_store().add_element_user(SENDINVSACCNO$6);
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
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SENDINVSSUBACCNO$8, 0);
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
                        target = (tr.com.mkk.ksp.common.message.v0005.SubAccountCode)get_store().find_element_user(SENDINVSSUBACCNO$8, 0);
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
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SENDINVSSUBACCNO$8, 0);
                        if (target == null)
                        {
                          target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(SENDINVSSUBACCNO$8);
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
                        target = (tr.com.mkk.ksp.common.message.v0005.SubAccountCode)get_store().find_element_user(SENDINVSSUBACCNO$8, 0);
                        if (target == null)
                        {
                          target = (tr.com.mkk.ksp.common.message.v0005.SubAccountCode)get_store().add_element_user(SENDINVSSUBACCNO$8);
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
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(RCVINSTCODE$10, 0);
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
                        target = (tr.com.mkk.ksp.common.message.v0005.MemberCode)get_store().find_element_user(RCVINSTCODE$10, 0);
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
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(RCVINSTCODE$10, 0);
                        if (target == null)
                        {
                          target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(RCVINSTCODE$10);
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
                        target = (tr.com.mkk.ksp.common.message.v0005.MemberCode)get_store().find_element_user(RCVINSTCODE$10, 0);
                        if (target == null)
                        {
                          target = (tr.com.mkk.ksp.common.message.v0005.MemberCode)get_store().add_element_user(RCVINSTCODE$10);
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
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(RCVINVSACCNO$12, 0);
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
                        target = (tr.com.mkk.ksp.common.message.v0005.AccountNumber)get_store().find_element_user(RCVINVSACCNO$12, 0);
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
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(RCVINVSACCNO$12, 0);
                        if (target == null)
                        {
                          target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(RCVINVSACCNO$12);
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
                        target = (tr.com.mkk.ksp.common.message.v0005.AccountNumber)get_store().find_element_user(RCVINVSACCNO$12, 0);
                        if (target == null)
                        {
                          target = (tr.com.mkk.ksp.common.message.v0005.AccountNumber)get_store().add_element_user(RCVINVSACCNO$12);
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
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(RCVINVSSUBACCNO$14, 0);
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
                        target = (tr.com.mkk.ksp.common.message.v0005.SubAccountCode)get_store().find_element_user(RCVINVSSUBACCNO$14, 0);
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
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(RCVINVSSUBACCNO$14, 0);
                        if (target == null)
                        {
                          target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(RCVINVSSUBACCNO$14);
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
                        target = (tr.com.mkk.ksp.common.message.v0005.SubAccountCode)get_store().find_element_user(RCVINVSSUBACCNO$14, 0);
                        if (target == null)
                        {
                          target = (tr.com.mkk.ksp.common.message.v0005.SubAccountCode)get_store().add_element_user(RCVINVSSUBACCNO$14);
                        }
                        target.set(rcvInvsSubAccNo);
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
                     * Gets the "ClrdInstCode" element
                     */
                    public java.lang.String getClrdInstCode()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CLRDINSTCODE$18, 0);
                        if (target == null)
                        {
                          return null;
                        }
                        return target.getStringValue();
                      }
                    }
                    
                    /**
                     * Gets (as xml) the "ClrdInstCode" element
                     */
                    public tr.com.mkk.ksp.common.message.v0005.MemberCode xgetClrdInstCode()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.MemberCode target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.MemberCode)get_store().find_element_user(CLRDINSTCODE$18, 0);
                        return target;
                      }
                    }
                    
                    /**
                     * True if has "ClrdInstCode" element
                     */
                    public boolean isSetClrdInstCode()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        return get_store().count_elements(CLRDINSTCODE$18) != 0;
                      }
                    }
                    
                    /**
                     * Sets the "ClrdInstCode" element
                     */
                    public void setClrdInstCode(java.lang.String clrdInstCode)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CLRDINSTCODE$18, 0);
                        if (target == null)
                        {
                          target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CLRDINSTCODE$18);
                        }
                        target.setStringValue(clrdInstCode);
                      }
                    }
                    
                    /**
                     * Sets (as xml) the "ClrdInstCode" element
                     */
                    public void xsetClrdInstCode(tr.com.mkk.ksp.common.message.v0005.MemberCode clrdInstCode)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.MemberCode target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.MemberCode)get_store().find_element_user(CLRDINSTCODE$18, 0);
                        if (target == null)
                        {
                          target = (tr.com.mkk.ksp.common.message.v0005.MemberCode)get_store().add_element_user(CLRDINSTCODE$18);
                        }
                        target.set(clrdInstCode);
                      }
                    }
                    
                    /**
                     * Unsets the "ClrdInstCode" element
                     */
                    public void unsetClrdInstCode()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        get_store().remove_element(CLRDINSTCODE$18, 0);
                      }
                    }
                    
                    /**
                     * Gets the "ClrdAmount" element
                     */
                    public java.math.BigDecimal getClrdAmount()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CLRDAMOUNT$20, 0);
                        if (target == null)
                        {
                          return null;
                        }
                        return target.getBigDecimalValue();
                      }
                    }
                    
                    /**
                     * Gets (as xml) the "ClrdAmount" element
                     */
                    public tr.com.mkk.ksp.common.message.v0005.AmountType xgetClrdAmount()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.AmountType target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.AmountType)get_store().find_element_user(CLRDAMOUNT$20, 0);
                        return target;
                      }
                    }
                    
                    /**
                     * True if has "ClrdAmount" element
                     */
                    public boolean isSetClrdAmount()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        return get_store().count_elements(CLRDAMOUNT$20) != 0;
                      }
                    }
                    
                    /**
                     * Sets the "ClrdAmount" element
                     */
                    public void setClrdAmount(java.math.BigDecimal clrdAmount)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CLRDAMOUNT$20, 0);
                        if (target == null)
                        {
                          target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CLRDAMOUNT$20);
                        }
                        target.setBigDecimalValue(clrdAmount);
                      }
                    }
                    
                    /**
                     * Sets (as xml) the "ClrdAmount" element
                     */
                    public void xsetClrdAmount(tr.com.mkk.ksp.common.message.v0005.AmountType clrdAmount)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.AmountType target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.AmountType)get_store().find_element_user(CLRDAMOUNT$20, 0);
                        if (target == null)
                        {
                          target = (tr.com.mkk.ksp.common.message.v0005.AmountType)get_store().add_element_user(CLRDAMOUNT$20);
                        }
                        target.set(clrdAmount);
                      }
                    }
                    
                    /**
                     * Unsets the "ClrdAmount" element
                     */
                    public void unsetClrdAmount()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        get_store().remove_element(CLRDAMOUNT$20, 0);
                      }
                    }
                }
            }
            /**
             * An XML ClrdDVP(@http://ksp.mkk.com.tr/dvp/message/SV/v0_005).
             *
             * This is a complex type.
             */
            public static class ClrdDVPImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody.ClrdDVP
            {
                private static final long serialVersionUID = 1L;
                
                public ClrdDVPImpl(org.apache.xmlbeans.SchemaType sType)
                {
                    super(sType);
                }
                
                private static final javax.xml.namespace.QName CLRDDVPREQUESTORDER$0 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/dvp/message/SV/v0_005", "ClrdDVPRequestOrder");
                private static final javax.xml.namespace.QName CLRDDVPMAKEORDER$2 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/dvp/message/SV/v0_005", "ClrdDVPMakeOrder");
                private static final javax.xml.namespace.QName CLRDDVPCANCELORDER$4 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/dvp/message/SV/v0_005", "ClrdDVPCancelOrder");
                
                
                /**
                 * Gets the "ClrdDVPRequestOrder" element
                 */
                public tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody.ClrdDVP.ClrdDVPRequestOrder getClrdDVPRequestOrder()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody.ClrdDVP.ClrdDVPRequestOrder target = null;
                      target = (tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody.ClrdDVP.ClrdDVPRequestOrder)get_store().find_element_user(CLRDDVPREQUESTORDER$0, 0);
                      if (target == null)
                      {
                        return null;
                      }
                      return target;
                    }
                }
                
                /**
                 * True if has "ClrdDVPRequestOrder" element
                 */
                public boolean isSetClrdDVPRequestOrder()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      return get_store().count_elements(CLRDDVPREQUESTORDER$0) != 0;
                    }
                }
                
                /**
                 * Sets the "ClrdDVPRequestOrder" element
                 */
                public void setClrdDVPRequestOrder(tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody.ClrdDVP.ClrdDVPRequestOrder clrdDVPRequestOrder)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody.ClrdDVP.ClrdDVPRequestOrder target = null;
                      target = (tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody.ClrdDVP.ClrdDVPRequestOrder)get_store().find_element_user(CLRDDVPREQUESTORDER$0, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody.ClrdDVP.ClrdDVPRequestOrder)get_store().add_element_user(CLRDDVPREQUESTORDER$0);
                      }
                      target.set(clrdDVPRequestOrder);
                    }
                }
                
                /**
                 * Appends and returns a new empty "ClrdDVPRequestOrder" element
                 */
                public tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody.ClrdDVP.ClrdDVPRequestOrder addNewClrdDVPRequestOrder()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody.ClrdDVP.ClrdDVPRequestOrder target = null;
                      target = (tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody.ClrdDVP.ClrdDVPRequestOrder)get_store().add_element_user(CLRDDVPREQUESTORDER$0);
                      return target;
                    }
                }
                
                /**
                 * Unsets the "ClrdDVPRequestOrder" element
                 */
                public void unsetClrdDVPRequestOrder()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      get_store().remove_element(CLRDDVPREQUESTORDER$0, 0);
                    }
                }
                
                /**
                 * Gets the "ClrdDVPMakeOrder" element
                 */
                public tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody.ClrdDVP.ClrdDVPMakeOrder getClrdDVPMakeOrder()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody.ClrdDVP.ClrdDVPMakeOrder target = null;
                      target = (tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody.ClrdDVP.ClrdDVPMakeOrder)get_store().find_element_user(CLRDDVPMAKEORDER$2, 0);
                      if (target == null)
                      {
                        return null;
                      }
                      return target;
                    }
                }
                
                /**
                 * True if has "ClrdDVPMakeOrder" element
                 */
                public boolean isSetClrdDVPMakeOrder()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      return get_store().count_elements(CLRDDVPMAKEORDER$2) != 0;
                    }
                }
                
                /**
                 * Sets the "ClrdDVPMakeOrder" element
                 */
                public void setClrdDVPMakeOrder(tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody.ClrdDVP.ClrdDVPMakeOrder clrdDVPMakeOrder)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody.ClrdDVP.ClrdDVPMakeOrder target = null;
                      target = (tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody.ClrdDVP.ClrdDVPMakeOrder)get_store().find_element_user(CLRDDVPMAKEORDER$2, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody.ClrdDVP.ClrdDVPMakeOrder)get_store().add_element_user(CLRDDVPMAKEORDER$2);
                      }
                      target.set(clrdDVPMakeOrder);
                    }
                }
                
                /**
                 * Appends and returns a new empty "ClrdDVPMakeOrder" element
                 */
                public tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody.ClrdDVP.ClrdDVPMakeOrder addNewClrdDVPMakeOrder()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody.ClrdDVP.ClrdDVPMakeOrder target = null;
                      target = (tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody.ClrdDVP.ClrdDVPMakeOrder)get_store().add_element_user(CLRDDVPMAKEORDER$2);
                      return target;
                    }
                }
                
                /**
                 * Unsets the "ClrdDVPMakeOrder" element
                 */
                public void unsetClrdDVPMakeOrder()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      get_store().remove_element(CLRDDVPMAKEORDER$2, 0);
                    }
                }
                
                /**
                 * Gets the "ClrdDVPCancelOrder" element
                 */
                public tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody.ClrdDVP.ClrdDVPCancelOrder getClrdDVPCancelOrder()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody.ClrdDVP.ClrdDVPCancelOrder target = null;
                      target = (tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody.ClrdDVP.ClrdDVPCancelOrder)get_store().find_element_user(CLRDDVPCANCELORDER$4, 0);
                      if (target == null)
                      {
                        return null;
                      }
                      return target;
                    }
                }
                
                /**
                 * True if has "ClrdDVPCancelOrder" element
                 */
                public boolean isSetClrdDVPCancelOrder()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      return get_store().count_elements(CLRDDVPCANCELORDER$4) != 0;
                    }
                }
                
                /**
                 * Sets the "ClrdDVPCancelOrder" element
                 */
                public void setClrdDVPCancelOrder(tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody.ClrdDVP.ClrdDVPCancelOrder clrdDVPCancelOrder)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody.ClrdDVP.ClrdDVPCancelOrder target = null;
                      target = (tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody.ClrdDVP.ClrdDVPCancelOrder)get_store().find_element_user(CLRDDVPCANCELORDER$4, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody.ClrdDVP.ClrdDVPCancelOrder)get_store().add_element_user(CLRDDVPCANCELORDER$4);
                      }
                      target.set(clrdDVPCancelOrder);
                    }
                }
                
                /**
                 * Appends and returns a new empty "ClrdDVPCancelOrder" element
                 */
                public tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody.ClrdDVP.ClrdDVPCancelOrder addNewClrdDVPCancelOrder()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody.ClrdDVP.ClrdDVPCancelOrder target = null;
                      target = (tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody.ClrdDVP.ClrdDVPCancelOrder)get_store().add_element_user(CLRDDVPCANCELORDER$4);
                      return target;
                    }
                }
                
                /**
                 * Unsets the "ClrdDVPCancelOrder" element
                 */
                public void unsetClrdDVPCancelOrder()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      get_store().remove_element(CLRDDVPCANCELORDER$4, 0);
                    }
                }
                /**
                 * An XML ClrdDVPRequestOrder(@http://ksp.mkk.com.tr/dvp/message/SV/v0_005).
                 *
                 * This is a complex type.
                 */
                public static class ClrdDVPRequestOrderImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody.ClrdDVP.ClrdDVPRequestOrder
                {
                    private static final long serialVersionUID = 1L;
                    
                    public ClrdDVPRequestOrderImpl(org.apache.xmlbeans.SchemaType sType)
                    {
                      super(sType);
                    }
                    
                    private static final javax.xml.namespace.QName ORDERSEQNO$0 = 
                      new javax.xml.namespace.QName("http://ksp.mkk.com.tr/dvp/message/SV/v0_005", "OrderSeqNo");
                    private static final javax.xml.namespace.QName VALUEDATE$2 = 
                      new javax.xml.namespace.QName("http://ksp.mkk.com.tr/dvp/message/SV/v0_005", "ValueDate");
                    private static final javax.xml.namespace.QName DVPCONTRACTNO$4 = 
                      new javax.xml.namespace.QName("http://ksp.mkk.com.tr/dvp/message/SV/v0_005", "DVPContractNo");
                    private static final javax.xml.namespace.QName SENDINSTCODE$6 = 
                      new javax.xml.namespace.QName("http://ksp.mkk.com.tr/dvp/message/SV/v0_005", "SendInstCode");
                    private static final javax.xml.namespace.QName SENDINVSACCNO$8 = 
                      new javax.xml.namespace.QName("http://ksp.mkk.com.tr/dvp/message/SV/v0_005", "SendInvsAccNo");
                    private static final javax.xml.namespace.QName SENDINVSSUBACCNO$10 = 
                      new javax.xml.namespace.QName("http://ksp.mkk.com.tr/dvp/message/SV/v0_005", "SendInvsSubAccNo");
                    private static final javax.xml.namespace.QName MIC$12 = 
                      new javax.xml.namespace.QName("http://ksp.mkk.com.tr/dvp/message/SV/v0_005", "MIC");
                    private static final javax.xml.namespace.QName ISIN$14 = 
                      new javax.xml.namespace.QName("http://ksp.mkk.com.tr/dvp/message/SV/v0_005", "ISIN");
                    private static final javax.xml.namespace.QName SECADDDEF$16 = 
                      new javax.xml.namespace.QName("http://ksp.mkk.com.tr/dvp/message/SV/v0_005", "SecAddDef");
                    private static final javax.xml.namespace.QName AMOUNT$18 = 
                      new javax.xml.namespace.QName("http://ksp.mkk.com.tr/dvp/message/SV/v0_005", "Amount");
                    private static final javax.xml.namespace.QName RCVINSTCODE$20 = 
                      new javax.xml.namespace.QName("http://ksp.mkk.com.tr/dvp/message/SV/v0_005", "RcvInstCode");
                    private static final javax.xml.namespace.QName RCVINVSACCNO$22 = 
                      new javax.xml.namespace.QName("http://ksp.mkk.com.tr/dvp/message/SV/v0_005", "RcvInvsAccNo");
                    private static final javax.xml.namespace.QName RCVINVSSUBACCNO$24 = 
                      new javax.xml.namespace.QName("http://ksp.mkk.com.tr/dvp/message/SV/v0_005", "RcvInvsSubAccNo");
                    private static final javax.xml.namespace.QName CLRDINSTCODE$26 = 
                      new javax.xml.namespace.QName("http://ksp.mkk.com.tr/dvp/message/SV/v0_005", "ClrdInstCode");
                    
                    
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
                     * Gets the "DVPContractNo" element
                     */
                    public java.math.BigInteger getDVPContractNo()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(DVPCONTRACTNO$4, 0);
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
                        target = (tr.com.mkk.ksp.common.message.v0005.DVPContractNumber)get_store().find_element_user(DVPCONTRACTNO$4, 0);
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
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(DVPCONTRACTNO$4, 0);
                        if (target == null)
                        {
                          target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(DVPCONTRACTNO$4);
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
                        target = (tr.com.mkk.ksp.common.message.v0005.DVPContractNumber)get_store().find_element_user(DVPCONTRACTNO$4, 0);
                        if (target == null)
                        {
                          target = (tr.com.mkk.ksp.common.message.v0005.DVPContractNumber)get_store().add_element_user(DVPCONTRACTNO$4);
                        }
                        target.set(dvpContractNo);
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
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SENDINSTCODE$6, 0);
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
                        target = (tr.com.mkk.ksp.common.message.v0005.MemberCode)get_store().find_element_user(SENDINSTCODE$6, 0);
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
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SENDINSTCODE$6, 0);
                        if (target == null)
                        {
                          target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(SENDINSTCODE$6);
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
                        target = (tr.com.mkk.ksp.common.message.v0005.MemberCode)get_store().find_element_user(SENDINSTCODE$6, 0);
                        if (target == null)
                        {
                          target = (tr.com.mkk.ksp.common.message.v0005.MemberCode)get_store().add_element_user(SENDINSTCODE$6);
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
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SENDINVSACCNO$8, 0);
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
                        target = (tr.com.mkk.ksp.common.message.v0005.AccountNumber)get_store().find_element_user(SENDINVSACCNO$8, 0);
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
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SENDINVSACCNO$8, 0);
                        if (target == null)
                        {
                          target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(SENDINVSACCNO$8);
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
                        target = (tr.com.mkk.ksp.common.message.v0005.AccountNumber)get_store().find_element_user(SENDINVSACCNO$8, 0);
                        if (target == null)
                        {
                          target = (tr.com.mkk.ksp.common.message.v0005.AccountNumber)get_store().add_element_user(SENDINVSACCNO$8);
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
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SENDINVSSUBACCNO$10, 0);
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
                        target = (tr.com.mkk.ksp.common.message.v0005.SubAccountCode)get_store().find_element_user(SENDINVSSUBACCNO$10, 0);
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
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SENDINVSSUBACCNO$10, 0);
                        if (target == null)
                        {
                          target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(SENDINVSSUBACCNO$10);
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
                        target = (tr.com.mkk.ksp.common.message.v0005.SubAccountCode)get_store().find_element_user(SENDINVSSUBACCNO$10, 0);
                        if (target == null)
                        {
                          target = (tr.com.mkk.ksp.common.message.v0005.SubAccountCode)get_store().add_element_user(SENDINVSSUBACCNO$10);
                        }
                        target.set(sendInvsSubAccNo);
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
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MIC$12, 0);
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
                        target = (tr.com.mkk.ksp.common.message.v0005.MICCode)get_store().find_element_user(MIC$12, 0);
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
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MIC$12, 0);
                        if (target == null)
                        {
                          target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(MIC$12);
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
                        target = (tr.com.mkk.ksp.common.message.v0005.MICCode)get_store().find_element_user(MIC$12, 0);
                        if (target == null)
                        {
                          target = (tr.com.mkk.ksp.common.message.v0005.MICCode)get_store().add_element_user(MIC$12);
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
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ISIN$14, 0);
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
                        target = (tr.com.mkk.ksp.common.message.v0005.ISIN)get_store().find_element_user(ISIN$14, 0);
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
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ISIN$14, 0);
                        if (target == null)
                        {
                          target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ISIN$14);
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
                        target = (tr.com.mkk.ksp.common.message.v0005.ISIN)get_store().find_element_user(ISIN$14, 0);
                        if (target == null)
                        {
                          target = (tr.com.mkk.ksp.common.message.v0005.ISIN)get_store().add_element_user(ISIN$14);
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
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SECADDDEF$16, 0);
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
                        target = (tr.com.mkk.ksp.common.message.v0005.SecurityAdditionalDefinitionCode)get_store().find_element_user(SECADDDEF$16, 0);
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
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SECADDDEF$16, 0);
                        if (target == null)
                        {
                          target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(SECADDDEF$16);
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
                        target = (tr.com.mkk.ksp.common.message.v0005.SecurityAdditionalDefinitionCode)get_store().find_element_user(SECADDDEF$16, 0);
                        if (target == null)
                        {
                          target = (tr.com.mkk.ksp.common.message.v0005.SecurityAdditionalDefinitionCode)get_store().add_element_user(SECADDDEF$16);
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
                     * Gets the "RcvInstCode" element
                     */
                    public java.lang.String getRcvInstCode()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(RCVINSTCODE$20, 0);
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
                        target = (tr.com.mkk.ksp.common.message.v0005.MemberCode)get_store().find_element_user(RCVINSTCODE$20, 0);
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
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(RCVINSTCODE$20, 0);
                        if (target == null)
                        {
                          target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(RCVINSTCODE$20);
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
                        target = (tr.com.mkk.ksp.common.message.v0005.MemberCode)get_store().find_element_user(RCVINSTCODE$20, 0);
                        if (target == null)
                        {
                          target = (tr.com.mkk.ksp.common.message.v0005.MemberCode)get_store().add_element_user(RCVINSTCODE$20);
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
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(RCVINVSACCNO$22, 0);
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
                        target = (tr.com.mkk.ksp.common.message.v0005.AccountNumber)get_store().find_element_user(RCVINVSACCNO$22, 0);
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
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(RCVINVSACCNO$22, 0);
                        if (target == null)
                        {
                          target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(RCVINVSACCNO$22);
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
                        target = (tr.com.mkk.ksp.common.message.v0005.AccountNumber)get_store().find_element_user(RCVINVSACCNO$22, 0);
                        if (target == null)
                        {
                          target = (tr.com.mkk.ksp.common.message.v0005.AccountNumber)get_store().add_element_user(RCVINVSACCNO$22);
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
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(RCVINVSSUBACCNO$24, 0);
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
                        target = (tr.com.mkk.ksp.common.message.v0005.SubAccountCode)get_store().find_element_user(RCVINVSSUBACCNO$24, 0);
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
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(RCVINVSSUBACCNO$24, 0);
                        if (target == null)
                        {
                          target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(RCVINVSSUBACCNO$24);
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
                        target = (tr.com.mkk.ksp.common.message.v0005.SubAccountCode)get_store().find_element_user(RCVINVSSUBACCNO$24, 0);
                        if (target == null)
                        {
                          target = (tr.com.mkk.ksp.common.message.v0005.SubAccountCode)get_store().add_element_user(RCVINVSSUBACCNO$24);
                        }
                        target.set(rcvInvsSubAccNo);
                      }
                    }
                    
                    /**
                     * Gets the "ClrdInstCode" element
                     */
                    public java.lang.String getClrdInstCode()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CLRDINSTCODE$26, 0);
                        if (target == null)
                        {
                          return null;
                        }
                        return target.getStringValue();
                      }
                    }
                    
                    /**
                     * Gets (as xml) the "ClrdInstCode" element
                     */
                    public tr.com.mkk.ksp.common.message.v0005.MemberCode xgetClrdInstCode()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.MemberCode target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.MemberCode)get_store().find_element_user(CLRDINSTCODE$26, 0);
                        return target;
                      }
                    }
                    
                    /**
                     * Sets the "ClrdInstCode" element
                     */
                    public void setClrdInstCode(java.lang.String clrdInstCode)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CLRDINSTCODE$26, 0);
                        if (target == null)
                        {
                          target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CLRDINSTCODE$26);
                        }
                        target.setStringValue(clrdInstCode);
                      }
                    }
                    
                    /**
                     * Sets (as xml) the "ClrdInstCode" element
                     */
                    public void xsetClrdInstCode(tr.com.mkk.ksp.common.message.v0005.MemberCode clrdInstCode)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.MemberCode target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.MemberCode)get_store().find_element_user(CLRDINSTCODE$26, 0);
                        if (target == null)
                        {
                          target = (tr.com.mkk.ksp.common.message.v0005.MemberCode)get_store().add_element_user(CLRDINSTCODE$26);
                        }
                        target.set(clrdInstCode);
                      }
                    }
                }
                /**
                 * An XML ClrdDVPMakeOrder(@http://ksp.mkk.com.tr/dvp/message/SV/v0_005).
                 *
                 * This is a complex type.
                 */
                public static class ClrdDVPMakeOrderImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody.ClrdDVP.ClrdDVPMakeOrder
                {
                    private static final long serialVersionUID = 1L;
                    
                    public ClrdDVPMakeOrderImpl(org.apache.xmlbeans.SchemaType sType)
                    {
                      super(sType);
                    }
                    
                    private static final javax.xml.namespace.QName ORDERSEQNO$0 = 
                      new javax.xml.namespace.QName("http://ksp.mkk.com.tr/dvp/message/SV/v0_005", "OrderSeqNo");
                    private static final javax.xml.namespace.QName VALUEDATE$2 = 
                      new javax.xml.namespace.QName("http://ksp.mkk.com.tr/dvp/message/SV/v0_005", "ValueDate");
                    private static final javax.xml.namespace.QName DVPCONTRACTNO$4 = 
                      new javax.xml.namespace.QName("http://ksp.mkk.com.tr/dvp/message/SV/v0_005", "DVPContractNo");
                    private static final javax.xml.namespace.QName RELATEDMSGID$6 = 
                      new javax.xml.namespace.QName("http://ksp.mkk.com.tr/dvp/message/SV/v0_005", "RelatedMsgId");
                    private static final javax.xml.namespace.QName CLRDINSTCODE$8 = 
                      new javax.xml.namespace.QName("http://ksp.mkk.com.tr/dvp/message/SV/v0_005", "ClrdInstCode");
                    private static final javax.xml.namespace.QName CLRDAMOUNT$10 = 
                      new javax.xml.namespace.QName("http://ksp.mkk.com.tr/dvp/message/SV/v0_005", "ClrdAmount");
                    
                    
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
                     * Gets the "DVPContractNo" element
                     */
                    public java.math.BigInteger getDVPContractNo()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(DVPCONTRACTNO$4, 0);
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
                        target = (tr.com.mkk.ksp.common.message.v0005.DVPContractNumber)get_store().find_element_user(DVPCONTRACTNO$4, 0);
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
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(DVPCONTRACTNO$4, 0);
                        if (target == null)
                        {
                          target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(DVPCONTRACTNO$4);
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
                        target = (tr.com.mkk.ksp.common.message.v0005.DVPContractNumber)get_store().find_element_user(DVPCONTRACTNO$4, 0);
                        if (target == null)
                        {
                          target = (tr.com.mkk.ksp.common.message.v0005.DVPContractNumber)get_store().add_element_user(DVPCONTRACTNO$4);
                        }
                        target.set(dvpContractNo);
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
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(RELATEDMSGID$6, 0);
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
                        target = (tr.com.mkk.ksp.common.message.v0005.MessageId)get_store().find_element_user(RELATEDMSGID$6, 0);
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
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(RELATEDMSGID$6, 0);
                        if (target == null)
                        {
                          target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(RELATEDMSGID$6);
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
                        target = (tr.com.mkk.ksp.common.message.v0005.MessageId)get_store().find_element_user(RELATEDMSGID$6, 0);
                        if (target == null)
                        {
                          target = (tr.com.mkk.ksp.common.message.v0005.MessageId)get_store().add_element_user(RELATEDMSGID$6);
                        }
                        target.set(relatedMsgId);
                      }
                    }
                    
                    /**
                     * Gets the "ClrdInstCode" element
                     */
                    public java.lang.String getClrdInstCode()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CLRDINSTCODE$8, 0);
                        if (target == null)
                        {
                          return null;
                        }
                        return target.getStringValue();
                      }
                    }
                    
                    /**
                     * Gets (as xml) the "ClrdInstCode" element
                     */
                    public tr.com.mkk.ksp.common.message.v0005.MemberCode xgetClrdInstCode()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.MemberCode target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.MemberCode)get_store().find_element_user(CLRDINSTCODE$8, 0);
                        return target;
                      }
                    }
                    
                    /**
                     * Sets the "ClrdInstCode" element
                     */
                    public void setClrdInstCode(java.lang.String clrdInstCode)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CLRDINSTCODE$8, 0);
                        if (target == null)
                        {
                          target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CLRDINSTCODE$8);
                        }
                        target.setStringValue(clrdInstCode);
                      }
                    }
                    
                    /**
                     * Sets (as xml) the "ClrdInstCode" element
                     */
                    public void xsetClrdInstCode(tr.com.mkk.ksp.common.message.v0005.MemberCode clrdInstCode)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.MemberCode target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.MemberCode)get_store().find_element_user(CLRDINSTCODE$8, 0);
                        if (target == null)
                        {
                          target = (tr.com.mkk.ksp.common.message.v0005.MemberCode)get_store().add_element_user(CLRDINSTCODE$8);
                        }
                        target.set(clrdInstCode);
                      }
                    }
                    
                    /**
                     * Gets the "ClrdAmount" element
                     */
                    public java.math.BigDecimal getClrdAmount()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CLRDAMOUNT$10, 0);
                        if (target == null)
                        {
                          return null;
                        }
                        return target.getBigDecimalValue();
                      }
                    }
                    
                    /**
                     * Gets (as xml) the "ClrdAmount" element
                     */
                    public tr.com.mkk.ksp.common.message.v0005.AmountType xgetClrdAmount()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.AmountType target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.AmountType)get_store().find_element_user(CLRDAMOUNT$10, 0);
                        return target;
                      }
                    }
                    
                    /**
                     * Sets the "ClrdAmount" element
                     */
                    public void setClrdAmount(java.math.BigDecimal clrdAmount)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CLRDAMOUNT$10, 0);
                        if (target == null)
                        {
                          target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CLRDAMOUNT$10);
                        }
                        target.setBigDecimalValue(clrdAmount);
                      }
                    }
                    
                    /**
                     * Sets (as xml) the "ClrdAmount" element
                     */
                    public void xsetClrdAmount(tr.com.mkk.ksp.common.message.v0005.AmountType clrdAmount)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.AmountType target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.AmountType)get_store().find_element_user(CLRDAMOUNT$10, 0);
                        if (target == null)
                        {
                          target = (tr.com.mkk.ksp.common.message.v0005.AmountType)get_store().add_element_user(CLRDAMOUNT$10);
                        }
                        target.set(clrdAmount);
                      }
                    }
                }
                /**
                 * An XML ClrdDVPCancelOrder(@http://ksp.mkk.com.tr/dvp/message/SV/v0_005).
                 *
                 * This is a complex type.
                 */
                public static class ClrdDVPCancelOrderImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody.ClrdDVP.ClrdDVPCancelOrder
                {
                    private static final long serialVersionUID = 1L;
                    
                    public ClrdDVPCancelOrderImpl(org.apache.xmlbeans.SchemaType sType)
                    {
                      super(sType);
                    }
                    
                    private static final javax.xml.namespace.QName ORDERSEQNO$0 = 
                      new javax.xml.namespace.QName("http://ksp.mkk.com.tr/dvp/message/SV/v0_005", "OrderSeqNo");
                    private static final javax.xml.namespace.QName VALUEDATE$2 = 
                      new javax.xml.namespace.QName("http://ksp.mkk.com.tr/dvp/message/SV/v0_005", "ValueDate");
                    private static final javax.xml.namespace.QName DVPCONTRACTNO$4 = 
                      new javax.xml.namespace.QName("http://ksp.mkk.com.tr/dvp/message/SV/v0_005", "DVPContractNo");
                    private static final javax.xml.namespace.QName CLRDINSTCODE$6 = 
                      new javax.xml.namespace.QName("http://ksp.mkk.com.tr/dvp/message/SV/v0_005", "ClrdInstCode");
                    
                    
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
                     * Gets the "DVPContractNo" element
                     */
                    public java.math.BigInteger getDVPContractNo()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(DVPCONTRACTNO$4, 0);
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
                        target = (tr.com.mkk.ksp.common.message.v0005.DVPContractNumber)get_store().find_element_user(DVPCONTRACTNO$4, 0);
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
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(DVPCONTRACTNO$4, 0);
                        if (target == null)
                        {
                          target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(DVPCONTRACTNO$4);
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
                        target = (tr.com.mkk.ksp.common.message.v0005.DVPContractNumber)get_store().find_element_user(DVPCONTRACTNO$4, 0);
                        if (target == null)
                        {
                          target = (tr.com.mkk.ksp.common.message.v0005.DVPContractNumber)get_store().add_element_user(DVPCONTRACTNO$4);
                        }
                        target.set(dvpContractNo);
                      }
                    }
                    
                    /**
                     * Gets the "ClrdInstCode" element
                     */
                    public java.lang.String getClrdInstCode()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CLRDINSTCODE$6, 0);
                        if (target == null)
                        {
                          return null;
                        }
                        return target.getStringValue();
                      }
                    }
                    
                    /**
                     * Gets (as xml) the "ClrdInstCode" element
                     */
                    public tr.com.mkk.ksp.common.message.v0005.MemberCode xgetClrdInstCode()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.MemberCode target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.MemberCode)get_store().find_element_user(CLRDINSTCODE$6, 0);
                        return target;
                      }
                    }
                    
                    /**
                     * Sets the "ClrdInstCode" element
                     */
                    public void setClrdInstCode(java.lang.String clrdInstCode)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CLRDINSTCODE$6, 0);
                        if (target == null)
                        {
                          target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CLRDINSTCODE$6);
                        }
                        target.setStringValue(clrdInstCode);
                      }
                    }
                    
                    /**
                     * Sets (as xml) the "ClrdInstCode" element
                     */
                    public void xsetClrdInstCode(tr.com.mkk.ksp.common.message.v0005.MemberCode clrdInstCode)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.MemberCode target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.MemberCode)get_store().find_element_user(CLRDINSTCODE$6, 0);
                        if (target == null)
                        {
                          target = (tr.com.mkk.ksp.common.message.v0005.MemberCode)get_store().add_element_user(CLRDINSTCODE$6);
                        }
                        target.set(clrdInstCode);
                      }
                    }
                }
            }
            /**
             * An XML ChainDVP(@http://ksp.mkk.com.tr/dvp/message/SV/v0_005).
             *
             * This is a complex type.
             */
            public static class ChainDVPImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody.ChainDVP
            {
                private static final long serialVersionUID = 1L;
                
                public ChainDVPImpl(org.apache.xmlbeans.SchemaType sType)
                {
                    super(sType);
                }
                
                private static final javax.xml.namespace.QName CANCELCHAINDVPORDER$0 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/dvp/message/SV/v0_005", "CancelChainDVPOrder");
                private static final javax.xml.namespace.QName MAKECHAINDVP$2 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/dvp/message/SV/v0_005", "MakeChainDVP");
                
                
                /**
                 * Gets array of all "CancelChainDVPOrder" elements
                 */
                public tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody.ChainDVP.CancelChainDVPOrder[] getCancelChainDVPOrderArray()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      java.util.List targetList = new java.util.ArrayList();
                      get_store().find_all_element_users(CANCELCHAINDVPORDER$0, targetList);
                      tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody.ChainDVP.CancelChainDVPOrder[] result = new tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody.ChainDVP.CancelChainDVPOrder[targetList.size()];
                      targetList.toArray(result);
                      return result;
                    }
                }
                
                /**
                 * Gets ith "CancelChainDVPOrder" element
                 */
                public tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody.ChainDVP.CancelChainDVPOrder getCancelChainDVPOrderArray(int i)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody.ChainDVP.CancelChainDVPOrder target = null;
                      target = (tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody.ChainDVP.CancelChainDVPOrder)get_store().find_element_user(CANCELCHAINDVPORDER$0, i);
                      if (target == null)
                      {
                        throw new IndexOutOfBoundsException();
                      }
                      return target;
                    }
                }
                
                /**
                 * Returns number of "CancelChainDVPOrder" element
                 */
                public int sizeOfCancelChainDVPOrderArray()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      return get_store().count_elements(CANCELCHAINDVPORDER$0);
                    }
                }
                
                /**
                 * Sets array of all "CancelChainDVPOrder" element
                 */
                public void setCancelChainDVPOrderArray(tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody.ChainDVP.CancelChainDVPOrder[] cancelChainDVPOrderArray)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      arraySetterHelper(cancelChainDVPOrderArray, CANCELCHAINDVPORDER$0);
                    }
                }
                
                /**
                 * Sets ith "CancelChainDVPOrder" element
                 */
                public void setCancelChainDVPOrderArray(int i, tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody.ChainDVP.CancelChainDVPOrder cancelChainDVPOrder)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody.ChainDVP.CancelChainDVPOrder target = null;
                      target = (tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody.ChainDVP.CancelChainDVPOrder)get_store().find_element_user(CANCELCHAINDVPORDER$0, i);
                      if (target == null)
                      {
                        throw new IndexOutOfBoundsException();
                      }
                      target.set(cancelChainDVPOrder);
                    }
                }
                
                /**
                 * Inserts and returns a new empty value (as xml) as the ith "CancelChainDVPOrder" element
                 */
                public tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody.ChainDVP.CancelChainDVPOrder insertNewCancelChainDVPOrder(int i)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody.ChainDVP.CancelChainDVPOrder target = null;
                      target = (tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody.ChainDVP.CancelChainDVPOrder)get_store().insert_element_user(CANCELCHAINDVPORDER$0, i);
                      return target;
                    }
                }
                
                /**
                 * Appends and returns a new empty value (as xml) as the last "CancelChainDVPOrder" element
                 */
                public tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody.ChainDVP.CancelChainDVPOrder addNewCancelChainDVPOrder()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody.ChainDVP.CancelChainDVPOrder target = null;
                      target = (tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody.ChainDVP.CancelChainDVPOrder)get_store().add_element_user(CANCELCHAINDVPORDER$0);
                      return target;
                    }
                }
                
                /**
                 * Removes the ith "CancelChainDVPOrder" element
                 */
                public void removeCancelChainDVPOrder(int i)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      get_store().remove_element(CANCELCHAINDVPORDER$0, i);
                    }
                }
                
                /**
                 * Gets the "MakeChainDVP" element
                 */
                public tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody.ChainDVP.MakeChainDVP getMakeChainDVP()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody.ChainDVP.MakeChainDVP target = null;
                      target = (tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody.ChainDVP.MakeChainDVP)get_store().find_element_user(MAKECHAINDVP$2, 0);
                      if (target == null)
                      {
                        return null;
                      }
                      return target;
                    }
                }
                
                /**
                 * True if has "MakeChainDVP" element
                 */
                public boolean isSetMakeChainDVP()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      return get_store().count_elements(MAKECHAINDVP$2) != 0;
                    }
                }
                
                /**
                 * Sets the "MakeChainDVP" element
                 */
                public void setMakeChainDVP(tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody.ChainDVP.MakeChainDVP makeChainDVP)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody.ChainDVP.MakeChainDVP target = null;
                      target = (tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody.ChainDVP.MakeChainDVP)get_store().find_element_user(MAKECHAINDVP$2, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody.ChainDVP.MakeChainDVP)get_store().add_element_user(MAKECHAINDVP$2);
                      }
                      target.set(makeChainDVP);
                    }
                }
                
                /**
                 * Appends and returns a new empty "MakeChainDVP" element
                 */
                public tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody.ChainDVP.MakeChainDVP addNewMakeChainDVP()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody.ChainDVP.MakeChainDVP target = null;
                      target = (tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody.ChainDVP.MakeChainDVP)get_store().add_element_user(MAKECHAINDVP$2);
                      return target;
                    }
                }
                
                /**
                 * Unsets the "MakeChainDVP" element
                 */
                public void unsetMakeChainDVP()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      get_store().remove_element(MAKECHAINDVP$2, 0);
                    }
                }
                /**
                 * An XML CancelChainDVPOrder(@http://ksp.mkk.com.tr/dvp/message/SV/v0_005).
                 *
                 * This is a complex type.
                 */
                public static class CancelChainDVPOrderImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody.ChainDVP.CancelChainDVPOrder
                {
                    private static final long serialVersionUID = 1L;
                    
                    public CancelChainDVPOrderImpl(org.apache.xmlbeans.SchemaType sType)
                    {
                      super(sType);
                    }
                    
                    private static final javax.xml.namespace.QName ORDERSEQNO$0 = 
                      new javax.xml.namespace.QName("http://ksp.mkk.com.tr/dvp/message/SV/v0_005", "OrderSeqNo");
                    private static final javax.xml.namespace.QName VALUEDATE$2 = 
                      new javax.xml.namespace.QName("http://ksp.mkk.com.tr/dvp/message/SV/v0_005", "ValueDate");
                    private static final javax.xml.namespace.QName CHAINNO$4 = 
                      new javax.xml.namespace.QName("http://ksp.mkk.com.tr/dvp/message/SV/v0_005", "ChainNo");
                    
                    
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
                     * Gets the "ChainNo" element
                     */
                    public java.math.BigInteger getChainNo()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CHAINNO$4, 0);
                        if (target == null)
                        {
                          return null;
                        }
                        return target.getBigIntegerValue();
                      }
                    }
                    
                    /**
                     * Gets (as xml) the "ChainNo" element
                     */
                    public tr.com.mkk.ksp.common.message.v0005.MessageId xgetChainNo()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.MessageId target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.MessageId)get_store().find_element_user(CHAINNO$4, 0);
                        return target;
                      }
                    }
                    
                    /**
                     * Sets the "ChainNo" element
                     */
                    public void setChainNo(java.math.BigInteger chainNo)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CHAINNO$4, 0);
                        if (target == null)
                        {
                          target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CHAINNO$4);
                        }
                        target.setBigIntegerValue(chainNo);
                      }
                    }
                    
                    /**
                     * Sets (as xml) the "ChainNo" element
                     */
                    public void xsetChainNo(tr.com.mkk.ksp.common.message.v0005.MessageId chainNo)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.MessageId target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.MessageId)get_store().find_element_user(CHAINNO$4, 0);
                        if (target == null)
                        {
                          target = (tr.com.mkk.ksp.common.message.v0005.MessageId)get_store().add_element_user(CHAINNO$4);
                        }
                        target.set(chainNo);
                      }
                    }
                }
                /**
                 * An XML MakeChainDVP(@http://ksp.mkk.com.tr/dvp/message/SV/v0_005).
                 *
                 * This is a complex type.
                 */
                public static class MakeChainDVPImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody.ChainDVP.MakeChainDVP
                {
                    private static final long serialVersionUID = 1L;
                    
                    public MakeChainDVPImpl(org.apache.xmlbeans.SchemaType sType)
                    {
                      super(sType);
                    }
                    
                    private static final javax.xml.namespace.QName VALUEDATE$0 = 
                      new javax.xml.namespace.QName("http://ksp.mkk.com.tr/dvp/message/SV/v0_005", "ValueDate");
                    private static final javax.xml.namespace.QName CHAINMAKEINSTCODE$2 = 
                      new javax.xml.namespace.QName("http://ksp.mkk.com.tr/dvp/message/SV/v0_005", "ChainMakeInstCode");
                    private static final javax.xml.namespace.QName CHAINMAKEINVSACCNO$4 = 
                      new javax.xml.namespace.QName("http://ksp.mkk.com.tr/dvp/message/SV/v0_005", "ChainMakeInvsAccNo");
                    private static final javax.xml.namespace.QName CHAINMAKEINVSSUBACCNO$6 = 
                      new javax.xml.namespace.QName("http://ksp.mkk.com.tr/dvp/message/SV/v0_005", "ChainMakeInvsSubAccNo");
                    private static final javax.xml.namespace.QName CHAINNO$8 = 
                      new javax.xml.namespace.QName("http://ksp.mkk.com.tr/dvp/message/SV/v0_005", "ChainNo");
                    private static final javax.xml.namespace.QName MIC$10 = 
                      new javax.xml.namespace.QName("http://ksp.mkk.com.tr/dvp/message/SV/v0_005", "MIC");
                    private static final javax.xml.namespace.QName ISIN$12 = 
                      new javax.xml.namespace.QName("http://ksp.mkk.com.tr/dvp/message/SV/v0_005", "ISIN");
                    private static final javax.xml.namespace.QName SECADDDEF$14 = 
                      new javax.xml.namespace.QName("http://ksp.mkk.com.tr/dvp/message/SV/v0_005", "SecAddDef");
                    private static final javax.xml.namespace.QName CHAINDEBITAMOUNT$16 = 
                      new javax.xml.namespace.QName("http://ksp.mkk.com.tr/dvp/message/SV/v0_005", "ChainDebitAmount");
                    private static final javax.xml.namespace.QName MAKECHAINDVPORDER$18 = 
                      new javax.xml.namespace.QName("http://ksp.mkk.com.tr/dvp/message/SV/v0_005", "MakeChainDVPOrder");
                    
                    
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
                     * Gets the "ChainMakeInstCode" element
                     */
                    public java.lang.String getChainMakeInstCode()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CHAINMAKEINSTCODE$2, 0);
                        if (target == null)
                        {
                          return null;
                        }
                        return target.getStringValue();
                      }
                    }
                    
                    /**
                     * Gets (as xml) the "ChainMakeInstCode" element
                     */
                    public tr.com.mkk.ksp.common.message.v0005.MemberCode xgetChainMakeInstCode()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.MemberCode target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.MemberCode)get_store().find_element_user(CHAINMAKEINSTCODE$2, 0);
                        return target;
                      }
                    }
                    
                    /**
                     * Sets the "ChainMakeInstCode" element
                     */
                    public void setChainMakeInstCode(java.lang.String chainMakeInstCode)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CHAINMAKEINSTCODE$2, 0);
                        if (target == null)
                        {
                          target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CHAINMAKEINSTCODE$2);
                        }
                        target.setStringValue(chainMakeInstCode);
                      }
                    }
                    
                    /**
                     * Sets (as xml) the "ChainMakeInstCode" element
                     */
                    public void xsetChainMakeInstCode(tr.com.mkk.ksp.common.message.v0005.MemberCode chainMakeInstCode)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.MemberCode target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.MemberCode)get_store().find_element_user(CHAINMAKEINSTCODE$2, 0);
                        if (target == null)
                        {
                          target = (tr.com.mkk.ksp.common.message.v0005.MemberCode)get_store().add_element_user(CHAINMAKEINSTCODE$2);
                        }
                        target.set(chainMakeInstCode);
                      }
                    }
                    
                    /**
                     * Gets the "ChainMakeInvsAccNo" element
                     */
                    public java.lang.String getChainMakeInvsAccNo()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CHAINMAKEINVSACCNO$4, 0);
                        if (target == null)
                        {
                          return null;
                        }
                        return target.getStringValue();
                      }
                    }
                    
                    /**
                     * Gets (as xml) the "ChainMakeInvsAccNo" element
                     */
                    public tr.com.mkk.ksp.common.message.v0005.AccountNumber xgetChainMakeInvsAccNo()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.AccountNumber target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.AccountNumber)get_store().find_element_user(CHAINMAKEINVSACCNO$4, 0);
                        return target;
                      }
                    }
                    
                    /**
                     * Sets the "ChainMakeInvsAccNo" element
                     */
                    public void setChainMakeInvsAccNo(java.lang.String chainMakeInvsAccNo)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CHAINMAKEINVSACCNO$4, 0);
                        if (target == null)
                        {
                          target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CHAINMAKEINVSACCNO$4);
                        }
                        target.setStringValue(chainMakeInvsAccNo);
                      }
                    }
                    
                    /**
                     * Sets (as xml) the "ChainMakeInvsAccNo" element
                     */
                    public void xsetChainMakeInvsAccNo(tr.com.mkk.ksp.common.message.v0005.AccountNumber chainMakeInvsAccNo)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.AccountNumber target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.AccountNumber)get_store().find_element_user(CHAINMAKEINVSACCNO$4, 0);
                        if (target == null)
                        {
                          target = (tr.com.mkk.ksp.common.message.v0005.AccountNumber)get_store().add_element_user(CHAINMAKEINVSACCNO$4);
                        }
                        target.set(chainMakeInvsAccNo);
                      }
                    }
                    
                    /**
                     * Gets the "ChainMakeInvsSubAccNo" element
                     */
                    public java.lang.String getChainMakeInvsSubAccNo()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CHAINMAKEINVSSUBACCNO$6, 0);
                        if (target == null)
                        {
                          return null;
                        }
                        return target.getStringValue();
                      }
                    }
                    
                    /**
                     * Gets (as xml) the "ChainMakeInvsSubAccNo" element
                     */
                    public tr.com.mkk.ksp.common.message.v0005.SubAccountCode xgetChainMakeInvsSubAccNo()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.SubAccountCode target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.SubAccountCode)get_store().find_element_user(CHAINMAKEINVSSUBACCNO$6, 0);
                        return target;
                      }
                    }
                    
                    /**
                     * Sets the "ChainMakeInvsSubAccNo" element
                     */
                    public void setChainMakeInvsSubAccNo(java.lang.String chainMakeInvsSubAccNo)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CHAINMAKEINVSSUBACCNO$6, 0);
                        if (target == null)
                        {
                          target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CHAINMAKEINVSSUBACCNO$6);
                        }
                        target.setStringValue(chainMakeInvsSubAccNo);
                      }
                    }
                    
                    /**
                     * Sets (as xml) the "ChainMakeInvsSubAccNo" element
                     */
                    public void xsetChainMakeInvsSubAccNo(tr.com.mkk.ksp.common.message.v0005.SubAccountCode chainMakeInvsSubAccNo)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.SubAccountCode target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.SubAccountCode)get_store().find_element_user(CHAINMAKEINVSSUBACCNO$6, 0);
                        if (target == null)
                        {
                          target = (tr.com.mkk.ksp.common.message.v0005.SubAccountCode)get_store().add_element_user(CHAINMAKEINVSSUBACCNO$6);
                        }
                        target.set(chainMakeInvsSubAccNo);
                      }
                    }
                    
                    /**
                     * Gets the "ChainNo" element
                     */
                    public java.math.BigDecimal getChainNo()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CHAINNO$8, 0);
                        if (target == null)
                        {
                          return null;
                        }
                        return target.getBigDecimalValue();
                      }
                    }
                    
                    /**
                     * Gets (as xml) the "ChainNo" element
                     */
                    public tr.com.mkk.ksp.common.message.v0005.CRINumber xgetChainNo()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.CRINumber target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.CRINumber)get_store().find_element_user(CHAINNO$8, 0);
                        return target;
                      }
                    }
                    
                    /**
                     * Sets the "ChainNo" element
                     */
                    public void setChainNo(java.math.BigDecimal chainNo)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CHAINNO$8, 0);
                        if (target == null)
                        {
                          target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CHAINNO$8);
                        }
                        target.setBigDecimalValue(chainNo);
                      }
                    }
                    
                    /**
                     * Sets (as xml) the "ChainNo" element
                     */
                    public void xsetChainNo(tr.com.mkk.ksp.common.message.v0005.CRINumber chainNo)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.CRINumber target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.CRINumber)get_store().find_element_user(CHAINNO$8, 0);
                        if (target == null)
                        {
                          target = (tr.com.mkk.ksp.common.message.v0005.CRINumber)get_store().add_element_user(CHAINNO$8);
                        }
                        target.set(chainNo);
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
                     * Gets the "ChainDebitAmount" element
                     */
                    public java.math.BigDecimal getChainDebitAmount()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CHAINDEBITAMOUNT$16, 0);
                        if (target == null)
                        {
                          return null;
                        }
                        return target.getBigDecimalValue();
                      }
                    }
                    
                    /**
                     * Gets (as xml) the "ChainDebitAmount" element
                     */
                    public tr.com.mkk.ksp.common.message.v0005.AmountType xgetChainDebitAmount()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.AmountType target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.AmountType)get_store().find_element_user(CHAINDEBITAMOUNT$16, 0);
                        return target;
                      }
                    }
                    
                    /**
                     * Sets the "ChainDebitAmount" element
                     */
                    public void setChainDebitAmount(java.math.BigDecimal chainDebitAmount)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CHAINDEBITAMOUNT$16, 0);
                        if (target == null)
                        {
                          target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CHAINDEBITAMOUNT$16);
                        }
                        target.setBigDecimalValue(chainDebitAmount);
                      }
                    }
                    
                    /**
                     * Sets (as xml) the "ChainDebitAmount" element
                     */
                    public void xsetChainDebitAmount(tr.com.mkk.ksp.common.message.v0005.AmountType chainDebitAmount)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.AmountType target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.AmountType)get_store().find_element_user(CHAINDEBITAMOUNT$16, 0);
                        if (target == null)
                        {
                          target = (tr.com.mkk.ksp.common.message.v0005.AmountType)get_store().add_element_user(CHAINDEBITAMOUNT$16);
                        }
                        target.set(chainDebitAmount);
                      }
                    }
                    
                    /**
                     * Gets array of all "MakeChainDVPOrder" elements
                     */
                    public tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody.ChainDVP.MakeChainDVP.MakeChainDVPOrder[] getMakeChainDVPOrderArray()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        java.util.List targetList = new java.util.ArrayList();
                        get_store().find_all_element_users(MAKECHAINDVPORDER$18, targetList);
                        tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody.ChainDVP.MakeChainDVP.MakeChainDVPOrder[] result = new tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody.ChainDVP.MakeChainDVP.MakeChainDVPOrder[targetList.size()];
                        targetList.toArray(result);
                        return result;
                      }
                    }
                    
                    /**
                     * Gets ith "MakeChainDVPOrder" element
                     */
                    public tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody.ChainDVP.MakeChainDVP.MakeChainDVPOrder getMakeChainDVPOrderArray(int i)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody.ChainDVP.MakeChainDVP.MakeChainDVPOrder target = null;
                        target = (tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody.ChainDVP.MakeChainDVP.MakeChainDVPOrder)get_store().find_element_user(MAKECHAINDVPORDER$18, i);
                        if (target == null)
                        {
                          throw new IndexOutOfBoundsException();
                        }
                        return target;
                      }
                    }
                    
                    /**
                     * Returns number of "MakeChainDVPOrder" element
                     */
                    public int sizeOfMakeChainDVPOrderArray()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        return get_store().count_elements(MAKECHAINDVPORDER$18);
                      }
                    }
                    
                    /**
                     * Sets array of all "MakeChainDVPOrder" element
                     */
                    public void setMakeChainDVPOrderArray(tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody.ChainDVP.MakeChainDVP.MakeChainDVPOrder[] makeChainDVPOrderArray)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        arraySetterHelper(makeChainDVPOrderArray, MAKECHAINDVPORDER$18);
                      }
                    }
                    
                    /**
                     * Sets ith "MakeChainDVPOrder" element
                     */
                    public void setMakeChainDVPOrderArray(int i, tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody.ChainDVP.MakeChainDVP.MakeChainDVPOrder makeChainDVPOrder)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody.ChainDVP.MakeChainDVP.MakeChainDVPOrder target = null;
                        target = (tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody.ChainDVP.MakeChainDVP.MakeChainDVPOrder)get_store().find_element_user(MAKECHAINDVPORDER$18, i);
                        if (target == null)
                        {
                          throw new IndexOutOfBoundsException();
                        }
                        target.set(makeChainDVPOrder);
                      }
                    }
                    
                    /**
                     * Inserts and returns a new empty value (as xml) as the ith "MakeChainDVPOrder" element
                     */
                    public tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody.ChainDVP.MakeChainDVP.MakeChainDVPOrder insertNewMakeChainDVPOrder(int i)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody.ChainDVP.MakeChainDVP.MakeChainDVPOrder target = null;
                        target = (tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody.ChainDVP.MakeChainDVP.MakeChainDVPOrder)get_store().insert_element_user(MAKECHAINDVPORDER$18, i);
                        return target;
                      }
                    }
                    
                    /**
                     * Appends and returns a new empty value (as xml) as the last "MakeChainDVPOrder" element
                     */
                    public tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody.ChainDVP.MakeChainDVP.MakeChainDVPOrder addNewMakeChainDVPOrder()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody.ChainDVP.MakeChainDVP.MakeChainDVPOrder target = null;
                        target = (tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody.ChainDVP.MakeChainDVP.MakeChainDVPOrder)get_store().add_element_user(MAKECHAINDVPORDER$18);
                        return target;
                      }
                    }
                    
                    /**
                     * Removes the ith "MakeChainDVPOrder" element
                     */
                    public void removeMakeChainDVPOrder(int i)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        get_store().remove_element(MAKECHAINDVPORDER$18, i);
                      }
                    }
                    /**
                     * An XML MakeChainDVPOrder(@http://ksp.mkk.com.tr/dvp/message/SV/v0_005).
                     *
                     * This is a complex type.
                     */
                    public static class MakeChainDVPOrderImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody.ChainDVP.MakeChainDVP.MakeChainDVPOrder
                    {
                      private static final long serialVersionUID = 1L;
                      
                      public MakeChainDVPOrderImpl(org.apache.xmlbeans.SchemaType sType)
                      {
                        super(sType);
                      }
                      
                      private static final javax.xml.namespace.QName ORDERSEQNO$0 = 
                        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/dvp/message/SV/v0_005", "OrderSeqNo");
                      private static final javax.xml.namespace.QName DVPCONTRACTNO$2 = 
                        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/dvp/message/SV/v0_005", "DVPContractNo");
                      private static final javax.xml.namespace.QName ADDORCANCEL$4 = 
                        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/dvp/message/SV/v0_005", "AddOrCancel");
                      
                      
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
                       * Gets the "AddOrCancel" element
                       */
                      public java.lang.String getAddOrCancel()
                      {
                        synchronized (monitor())
                        {
                          check_orphaned();
                          org.apache.xmlbeans.SimpleValue target = null;
                          target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ADDORCANCEL$4, 0);
                          if (target == null)
                          {
                            return null;
                          }
                          return target.getStringValue();
                        }
                      }
                      
                      /**
                       * Gets (as xml) the "AddOrCancel" element
                       */
                      public tr.com.mkk.ksp.common.message.v0005.YesNo xgetAddOrCancel()
                      {
                        synchronized (monitor())
                        {
                          check_orphaned();
                          tr.com.mkk.ksp.common.message.v0005.YesNo target = null;
                          target = (tr.com.mkk.ksp.common.message.v0005.YesNo)get_store().find_element_user(ADDORCANCEL$4, 0);
                          return target;
                        }
                      }
                      
                      /**
                       * Sets the "AddOrCancel" element
                       */
                      public void setAddOrCancel(java.lang.String addOrCancel)
                      {
                        synchronized (monitor())
                        {
                          check_orphaned();
                          org.apache.xmlbeans.SimpleValue target = null;
                          target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ADDORCANCEL$4, 0);
                          if (target == null)
                          {
                            target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ADDORCANCEL$4);
                          }
                          target.setStringValue(addOrCancel);
                        }
                      }
                      
                      /**
                       * Sets (as xml) the "AddOrCancel" element
                       */
                      public void xsetAddOrCancel(tr.com.mkk.ksp.common.message.v0005.YesNo addOrCancel)
                      {
                        synchronized (monitor())
                        {
                          check_orphaned();
                          tr.com.mkk.ksp.common.message.v0005.YesNo target = null;
                          target = (tr.com.mkk.ksp.common.message.v0005.YesNo)get_store().find_element_user(ADDORCANCEL$4, 0);
                          if (target == null)
                          {
                            target = (tr.com.mkk.ksp.common.message.v0005.YesNo)get_store().add_element_user(ADDORCANCEL$4);
                          }
                          target.set(addOrCancel);
                        }
                      }
                    }
                }
            }
            /**
             * An XML CancelDVPContract(@http://ksp.mkk.com.tr/dvp/message/SV/v0_005).
             *
             * This is a complex type.
             */
            public static class CancelDVPContractImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody.CancelDVPContract
            {
                private static final long serialVersionUID = 1L;
                
                public CancelDVPContractImpl(org.apache.xmlbeans.SchemaType sType)
                {
                    super(sType);
                }
                
                private static final javax.xml.namespace.QName CANCELDVPCONTRACTENTRY$0 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/dvp/message/SV/v0_005", "CancelDVPContractEntry");
                private static final javax.xml.namespace.QName PROCESSCANCELDVPCONTRACT$2 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/dvp/message/SV/v0_005", "ProcessCancelDVPContract");
                
                
                /**
                 * Gets array of all "CancelDVPContractEntry" elements
                 */
                public tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody.CancelDVPContract.CancelDVPContractEntry[] getCancelDVPContractEntryArray()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      java.util.List targetList = new java.util.ArrayList();
                      get_store().find_all_element_users(CANCELDVPCONTRACTENTRY$0, targetList);
                      tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody.CancelDVPContract.CancelDVPContractEntry[] result = new tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody.CancelDVPContract.CancelDVPContractEntry[targetList.size()];
                      targetList.toArray(result);
                      return result;
                    }
                }
                
                /**
                 * Gets ith "CancelDVPContractEntry" element
                 */
                public tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody.CancelDVPContract.CancelDVPContractEntry getCancelDVPContractEntryArray(int i)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody.CancelDVPContract.CancelDVPContractEntry target = null;
                      target = (tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody.CancelDVPContract.CancelDVPContractEntry)get_store().find_element_user(CANCELDVPCONTRACTENTRY$0, i);
                      if (target == null)
                      {
                        throw new IndexOutOfBoundsException();
                      }
                      return target;
                    }
                }
                
                /**
                 * Returns number of "CancelDVPContractEntry" element
                 */
                public int sizeOfCancelDVPContractEntryArray()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      return get_store().count_elements(CANCELDVPCONTRACTENTRY$0);
                    }
                }
                
                /**
                 * Sets array of all "CancelDVPContractEntry" element
                 */
                public void setCancelDVPContractEntryArray(tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody.CancelDVPContract.CancelDVPContractEntry[] cancelDVPContractEntryArray)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      arraySetterHelper(cancelDVPContractEntryArray, CANCELDVPCONTRACTENTRY$0);
                    }
                }
                
                /**
                 * Sets ith "CancelDVPContractEntry" element
                 */
                public void setCancelDVPContractEntryArray(int i, tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody.CancelDVPContract.CancelDVPContractEntry cancelDVPContractEntry)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody.CancelDVPContract.CancelDVPContractEntry target = null;
                      target = (tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody.CancelDVPContract.CancelDVPContractEntry)get_store().find_element_user(CANCELDVPCONTRACTENTRY$0, i);
                      if (target == null)
                      {
                        throw new IndexOutOfBoundsException();
                      }
                      target.set(cancelDVPContractEntry);
                    }
                }
                
                /**
                 * Inserts and returns a new empty value (as xml) as the ith "CancelDVPContractEntry" element
                 */
                public tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody.CancelDVPContract.CancelDVPContractEntry insertNewCancelDVPContractEntry(int i)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody.CancelDVPContract.CancelDVPContractEntry target = null;
                      target = (tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody.CancelDVPContract.CancelDVPContractEntry)get_store().insert_element_user(CANCELDVPCONTRACTENTRY$0, i);
                      return target;
                    }
                }
                
                /**
                 * Appends and returns a new empty value (as xml) as the last "CancelDVPContractEntry" element
                 */
                public tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody.CancelDVPContract.CancelDVPContractEntry addNewCancelDVPContractEntry()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody.CancelDVPContract.CancelDVPContractEntry target = null;
                      target = (tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody.CancelDVPContract.CancelDVPContractEntry)get_store().add_element_user(CANCELDVPCONTRACTENTRY$0);
                      return target;
                    }
                }
                
                /**
                 * Removes the ith "CancelDVPContractEntry" element
                 */
                public void removeCancelDVPContractEntry(int i)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      get_store().remove_element(CANCELDVPCONTRACTENTRY$0, i);
                    }
                }
                
                /**
                 * Gets array of all "ProcessCancelDVPContract" elements
                 */
                public tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody.CancelDVPContract.ProcessCancelDVPContract[] getProcessCancelDVPContractArray()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      java.util.List targetList = new java.util.ArrayList();
                      get_store().find_all_element_users(PROCESSCANCELDVPCONTRACT$2, targetList);
                      tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody.CancelDVPContract.ProcessCancelDVPContract[] result = new tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody.CancelDVPContract.ProcessCancelDVPContract[targetList.size()];
                      targetList.toArray(result);
                      return result;
                    }
                }
                
                /**
                 * Gets ith "ProcessCancelDVPContract" element
                 */
                public tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody.CancelDVPContract.ProcessCancelDVPContract getProcessCancelDVPContractArray(int i)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody.CancelDVPContract.ProcessCancelDVPContract target = null;
                      target = (tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody.CancelDVPContract.ProcessCancelDVPContract)get_store().find_element_user(PROCESSCANCELDVPCONTRACT$2, i);
                      if (target == null)
                      {
                        throw new IndexOutOfBoundsException();
                      }
                      return target;
                    }
                }
                
                /**
                 * Returns number of "ProcessCancelDVPContract" element
                 */
                public int sizeOfProcessCancelDVPContractArray()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      return get_store().count_elements(PROCESSCANCELDVPCONTRACT$2);
                    }
                }
                
                /**
                 * Sets array of all "ProcessCancelDVPContract" element
                 */
                public void setProcessCancelDVPContractArray(tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody.CancelDVPContract.ProcessCancelDVPContract[] processCancelDVPContractArray)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      arraySetterHelper(processCancelDVPContractArray, PROCESSCANCELDVPCONTRACT$2);
                    }
                }
                
                /**
                 * Sets ith "ProcessCancelDVPContract" element
                 */
                public void setProcessCancelDVPContractArray(int i, tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody.CancelDVPContract.ProcessCancelDVPContract processCancelDVPContract)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody.CancelDVPContract.ProcessCancelDVPContract target = null;
                      target = (tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody.CancelDVPContract.ProcessCancelDVPContract)get_store().find_element_user(PROCESSCANCELDVPCONTRACT$2, i);
                      if (target == null)
                      {
                        throw new IndexOutOfBoundsException();
                      }
                      target.set(processCancelDVPContract);
                    }
                }
                
                /**
                 * Inserts and returns a new empty value (as xml) as the ith "ProcessCancelDVPContract" element
                 */
                public tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody.CancelDVPContract.ProcessCancelDVPContract insertNewProcessCancelDVPContract(int i)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody.CancelDVPContract.ProcessCancelDVPContract target = null;
                      target = (tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody.CancelDVPContract.ProcessCancelDVPContract)get_store().insert_element_user(PROCESSCANCELDVPCONTRACT$2, i);
                      return target;
                    }
                }
                
                /**
                 * Appends and returns a new empty value (as xml) as the last "ProcessCancelDVPContract" element
                 */
                public tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody.CancelDVPContract.ProcessCancelDVPContract addNewProcessCancelDVPContract()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody.CancelDVPContract.ProcessCancelDVPContract target = null;
                      target = (tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody.CancelDVPContract.ProcessCancelDVPContract)get_store().add_element_user(PROCESSCANCELDVPCONTRACT$2);
                      return target;
                    }
                }
                
                /**
                 * Removes the ith "ProcessCancelDVPContract" element
                 */
                public void removeProcessCancelDVPContract(int i)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      get_store().remove_element(PROCESSCANCELDVPCONTRACT$2, i);
                    }
                }
                /**
                 * An XML CancelDVPContractEntry(@http://ksp.mkk.com.tr/dvp/message/SV/v0_005).
                 *
                 * This is a complex type.
                 */
                public static class CancelDVPContractEntryImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody.CancelDVPContract.CancelDVPContractEntry
                {
                    private static final long serialVersionUID = 1L;
                    
                    public CancelDVPContractEntryImpl(org.apache.xmlbeans.SchemaType sType)
                    {
                      super(sType);
                    }
                    
                    private static final javax.xml.namespace.QName ORDERSEQNO$0 = 
                      new javax.xml.namespace.QName("http://ksp.mkk.com.tr/dvp/message/SV/v0_005", "OrderSeqNo");
                    private static final javax.xml.namespace.QName VALUEDATE$2 = 
                      new javax.xml.namespace.QName("http://ksp.mkk.com.tr/dvp/message/SV/v0_005", "ValueDate");
                    private static final javax.xml.namespace.QName DVPCONTRACTNO$4 = 
                      new javax.xml.namespace.QName("http://ksp.mkk.com.tr/dvp/message/SV/v0_005", "DVPContractNo");
                    private static final javax.xml.namespace.QName EXPLANATION$6 = 
                      new javax.xml.namespace.QName("http://ksp.mkk.com.tr/dvp/message/SV/v0_005", "Explanation");
                    
                    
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
                     * Gets the "DVPContractNo" element
                     */
                    public java.math.BigInteger getDVPContractNo()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(DVPCONTRACTNO$4, 0);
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
                        target = (tr.com.mkk.ksp.common.message.v0005.DVPContractNumber)get_store().find_element_user(DVPCONTRACTNO$4, 0);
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
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(DVPCONTRACTNO$4, 0);
                        if (target == null)
                        {
                          target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(DVPCONTRACTNO$4);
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
                        target = (tr.com.mkk.ksp.common.message.v0005.DVPContractNumber)get_store().find_element_user(DVPCONTRACTNO$4, 0);
                        if (target == null)
                        {
                          target = (tr.com.mkk.ksp.common.message.v0005.DVPContractNumber)get_store().add_element_user(DVPCONTRACTNO$4);
                        }
                        target.set(dvpContractNo);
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
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(EXPLANATION$6, 0);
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
                    public tr.com.mkk.ksp.common.message.v0005.DescriptionType xgetExplanation()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.DescriptionType target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.DescriptionType)get_store().find_element_user(EXPLANATION$6, 0);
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
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(EXPLANATION$6, 0);
                        if (target == null)
                        {
                          target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(EXPLANATION$6);
                        }
                        target.setStringValue(explanation);
                      }
                    }
                    
                    /**
                     * Sets (as xml) the "Explanation" element
                     */
                    public void xsetExplanation(tr.com.mkk.ksp.common.message.v0005.DescriptionType explanation)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.DescriptionType target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.DescriptionType)get_store().find_element_user(EXPLANATION$6, 0);
                        if (target == null)
                        {
                          target = (tr.com.mkk.ksp.common.message.v0005.DescriptionType)get_store().add_element_user(EXPLANATION$6);
                        }
                        target.set(explanation);
                      }
                    }
                }
                /**
                 * An XML ProcessCancelDVPContract(@http://ksp.mkk.com.tr/dvp/message/SV/v0_005).
                 *
                 * This is a complex type.
                 */
                public static class ProcessCancelDVPContractImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody.CancelDVPContract.ProcessCancelDVPContract
                {
                    private static final long serialVersionUID = 1L;
                    
                    public ProcessCancelDVPContractImpl(org.apache.xmlbeans.SchemaType sType)
                    {
                      super(sType);
                    }
                    
                    private static final javax.xml.namespace.QName PURPOSE$0 = 
                      new javax.xml.namespace.QName("http://ksp.mkk.com.tr/dvp/message/SV/v0_005", "Purpose");
                    private static final javax.xml.namespace.QName PROCESSCANCELDVPCONTRACTORDER$2 = 
                      new javax.xml.namespace.QName("http://ksp.mkk.com.tr/dvp/message/SV/v0_005", "ProcessCancelDVPContractOrder");
                    
                    
                    /**
                     * Gets the "Purpose" element
                     */
                    public java.lang.String getPurpose()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PURPOSE$0, 0);
                        if (target == null)
                        {
                          return null;
                        }
                        return target.getStringValue();
                      }
                    }
                    
                    /**
                     * Gets (as xml) the "Purpose" element
                     */
                    public tr.com.mkk.ksp.common.message.v0005.CancelApprovePurposeType xgetPurpose()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.CancelApprovePurposeType target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.CancelApprovePurposeType)get_store().find_element_user(PURPOSE$0, 0);
                        return target;
                      }
                    }
                    
                    /**
                     * Sets the "Purpose" element
                     */
                    public void setPurpose(java.lang.String purpose)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PURPOSE$0, 0);
                        if (target == null)
                        {
                          target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(PURPOSE$0);
                        }
                        target.setStringValue(purpose);
                      }
                    }
                    
                    /**
                     * Sets (as xml) the "Purpose" element
                     */
                    public void xsetPurpose(tr.com.mkk.ksp.common.message.v0005.CancelApprovePurposeType purpose)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.CancelApprovePurposeType target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.CancelApprovePurposeType)get_store().find_element_user(PURPOSE$0, 0);
                        if (target == null)
                        {
                          target = (tr.com.mkk.ksp.common.message.v0005.CancelApprovePurposeType)get_store().add_element_user(PURPOSE$0);
                        }
                        target.set(purpose);
                      }
                    }
                    
                    /**
                     * Gets array of all "ProcessCancelDVPContractOrder" elements
                     */
                    public tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody.CancelDVPContract.ProcessCancelDVPContract.ProcessCancelDVPContractOrder[] getProcessCancelDVPContractOrderArray()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        java.util.List targetList = new java.util.ArrayList();
                        get_store().find_all_element_users(PROCESSCANCELDVPCONTRACTORDER$2, targetList);
                        tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody.CancelDVPContract.ProcessCancelDVPContract.ProcessCancelDVPContractOrder[] result = new tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody.CancelDVPContract.ProcessCancelDVPContract.ProcessCancelDVPContractOrder[targetList.size()];
                        targetList.toArray(result);
                        return result;
                      }
                    }
                    
                    /**
                     * Gets ith "ProcessCancelDVPContractOrder" element
                     */
                    public tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody.CancelDVPContract.ProcessCancelDVPContract.ProcessCancelDVPContractOrder getProcessCancelDVPContractOrderArray(int i)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody.CancelDVPContract.ProcessCancelDVPContract.ProcessCancelDVPContractOrder target = null;
                        target = (tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody.CancelDVPContract.ProcessCancelDVPContract.ProcessCancelDVPContractOrder)get_store().find_element_user(PROCESSCANCELDVPCONTRACTORDER$2, i);
                        if (target == null)
                        {
                          throw new IndexOutOfBoundsException();
                        }
                        return target;
                      }
                    }
                    
                    /**
                     * Returns number of "ProcessCancelDVPContractOrder" element
                     */
                    public int sizeOfProcessCancelDVPContractOrderArray()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        return get_store().count_elements(PROCESSCANCELDVPCONTRACTORDER$2);
                      }
                    }
                    
                    /**
                     * Sets array of all "ProcessCancelDVPContractOrder" element
                     */
                    public void setProcessCancelDVPContractOrderArray(tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody.CancelDVPContract.ProcessCancelDVPContract.ProcessCancelDVPContractOrder[] processCancelDVPContractOrderArray)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        arraySetterHelper(processCancelDVPContractOrderArray, PROCESSCANCELDVPCONTRACTORDER$2);
                      }
                    }
                    
                    /**
                     * Sets ith "ProcessCancelDVPContractOrder" element
                     */
                    public void setProcessCancelDVPContractOrderArray(int i, tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody.CancelDVPContract.ProcessCancelDVPContract.ProcessCancelDVPContractOrder processCancelDVPContractOrder)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody.CancelDVPContract.ProcessCancelDVPContract.ProcessCancelDVPContractOrder target = null;
                        target = (tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody.CancelDVPContract.ProcessCancelDVPContract.ProcessCancelDVPContractOrder)get_store().find_element_user(PROCESSCANCELDVPCONTRACTORDER$2, i);
                        if (target == null)
                        {
                          throw new IndexOutOfBoundsException();
                        }
                        target.set(processCancelDVPContractOrder);
                      }
                    }
                    
                    /**
                     * Inserts and returns a new empty value (as xml) as the ith "ProcessCancelDVPContractOrder" element
                     */
                    public tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody.CancelDVPContract.ProcessCancelDVPContract.ProcessCancelDVPContractOrder insertNewProcessCancelDVPContractOrder(int i)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody.CancelDVPContract.ProcessCancelDVPContract.ProcessCancelDVPContractOrder target = null;
                        target = (tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody.CancelDVPContract.ProcessCancelDVPContract.ProcessCancelDVPContractOrder)get_store().insert_element_user(PROCESSCANCELDVPCONTRACTORDER$2, i);
                        return target;
                      }
                    }
                    
                    /**
                     * Appends and returns a new empty value (as xml) as the last "ProcessCancelDVPContractOrder" element
                     */
                    public tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody.CancelDVPContract.ProcessCancelDVPContract.ProcessCancelDVPContractOrder addNewProcessCancelDVPContractOrder()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody.CancelDVPContract.ProcessCancelDVPContract.ProcessCancelDVPContractOrder target = null;
                        target = (tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody.CancelDVPContract.ProcessCancelDVPContract.ProcessCancelDVPContractOrder)get_store().add_element_user(PROCESSCANCELDVPCONTRACTORDER$2);
                        return target;
                      }
                    }
                    
                    /**
                     * Removes the ith "ProcessCancelDVPContractOrder" element
                     */
                    public void removeProcessCancelDVPContractOrder(int i)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        get_store().remove_element(PROCESSCANCELDVPCONTRACTORDER$2, i);
                      }
                    }
                    /**
                     * An XML ProcessCancelDVPContractOrder(@http://ksp.mkk.com.tr/dvp/message/SV/v0_005).
                     *
                     * This is a complex type.
                     */
                    public static class ProcessCancelDVPContractOrderImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody.CancelDVPContract.ProcessCancelDVPContract.ProcessCancelDVPContractOrder
                    {
                      private static final long serialVersionUID = 1L;
                      
                      public ProcessCancelDVPContractOrderImpl(org.apache.xmlbeans.SchemaType sType)
                      {
                        super(sType);
                      }
                      
                      private static final javax.xml.namespace.QName ORDERSEQNO$0 = 
                        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/dvp/message/SV/v0_005", "OrderSeqNo");
                      private static final javax.xml.namespace.QName VALUEDATE$2 = 
                        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/dvp/message/SV/v0_005", "ValueDate");
                      private static final javax.xml.namespace.QName RELATEDCONTRACTNO$4 = 
                        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/dvp/message/SV/v0_005", "RelatedContractNo");
                      private static final javax.xml.namespace.QName EXPLANATION$6 = 
                        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/dvp/message/SV/v0_005", "Explanation");
                      
                      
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
                       * Gets the "RelatedContractNo" element
                       */
                      public java.math.BigInteger getRelatedContractNo()
                      {
                        synchronized (monitor())
                        {
                          check_orphaned();
                          org.apache.xmlbeans.SimpleValue target = null;
                          target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(RELATEDCONTRACTNO$4, 0);
                          if (target == null)
                          {
                            return null;
                          }
                          return target.getBigIntegerValue();
                        }
                      }
                      
                      /**
                       * Gets (as xml) the "RelatedContractNo" element
                       */
                      public tr.com.mkk.ksp.common.message.v0005.DVPContractNumber xgetRelatedContractNo()
                      {
                        synchronized (monitor())
                        {
                          check_orphaned();
                          tr.com.mkk.ksp.common.message.v0005.DVPContractNumber target = null;
                          target = (tr.com.mkk.ksp.common.message.v0005.DVPContractNumber)get_store().find_element_user(RELATEDCONTRACTNO$4, 0);
                          return target;
                        }
                      }
                      
                      /**
                       * Sets the "RelatedContractNo" element
                       */
                      public void setRelatedContractNo(java.math.BigInteger relatedContractNo)
                      {
                        synchronized (monitor())
                        {
                          check_orphaned();
                          org.apache.xmlbeans.SimpleValue target = null;
                          target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(RELATEDCONTRACTNO$4, 0);
                          if (target == null)
                          {
                            target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(RELATEDCONTRACTNO$4);
                          }
                          target.setBigIntegerValue(relatedContractNo);
                        }
                      }
                      
                      /**
                       * Sets (as xml) the "RelatedContractNo" element
                       */
                      public void xsetRelatedContractNo(tr.com.mkk.ksp.common.message.v0005.DVPContractNumber relatedContractNo)
                      {
                        synchronized (monitor())
                        {
                          check_orphaned();
                          tr.com.mkk.ksp.common.message.v0005.DVPContractNumber target = null;
                          target = (tr.com.mkk.ksp.common.message.v0005.DVPContractNumber)get_store().find_element_user(RELATEDCONTRACTNO$4, 0);
                          if (target == null)
                          {
                            target = (tr.com.mkk.ksp.common.message.v0005.DVPContractNumber)get_store().add_element_user(RELATEDCONTRACTNO$4);
                          }
                          target.set(relatedContractNo);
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
                          target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(EXPLANATION$6, 0);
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
                      public tr.com.mkk.ksp.common.message.v0005.DescriptionType xgetExplanation()
                      {
                        synchronized (monitor())
                        {
                          check_orphaned();
                          tr.com.mkk.ksp.common.message.v0005.DescriptionType target = null;
                          target = (tr.com.mkk.ksp.common.message.v0005.DescriptionType)get_store().find_element_user(EXPLANATION$6, 0);
                          return target;
                        }
                      }
                      
                      /**
                       * True if has "Explanation" element
                       */
                      public boolean isSetExplanation()
                      {
                        synchronized (monitor())
                        {
                          check_orphaned();
                          return get_store().count_elements(EXPLANATION$6) != 0;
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
                          target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(EXPLANATION$6, 0);
                          if (target == null)
                          {
                            target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(EXPLANATION$6);
                          }
                          target.setStringValue(explanation);
                        }
                      }
                      
                      /**
                       * Sets (as xml) the "Explanation" element
                       */
                      public void xsetExplanation(tr.com.mkk.ksp.common.message.v0005.DescriptionType explanation)
                      {
                        synchronized (monitor())
                        {
                          check_orphaned();
                          tr.com.mkk.ksp.common.message.v0005.DescriptionType target = null;
                          target = (tr.com.mkk.ksp.common.message.v0005.DescriptionType)get_store().find_element_user(EXPLANATION$6, 0);
                          if (target == null)
                          {
                            target = (tr.com.mkk.ksp.common.message.v0005.DescriptionType)get_store().add_element_user(EXPLANATION$6);
                          }
                          target.set(explanation);
                        }
                      }
                      
                      /**
                       * Unsets the "Explanation" element
                       */
                      public void unsetExplanation()
                      {
                        synchronized (monitor())
                        {
                          check_orphaned();
                          get_store().remove_element(EXPLANATION$6, 0);
                        }
                      }
                    }
                }
            }
        }
    }
}
