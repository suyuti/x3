/*
 * An XML document type.
 * Localname: GeneralAssembly
 * Namespace: http://ksp.mkk.com.tr/generalassembly/message/generalassembly/v0_005
 * Java type: tr.com.mkk.ksp.generalassembly.message.generalassembly.v0005.GeneralAssemblyDocument
 *
 * Automatically generated - do not modify.
 */
package tr.com.mkk.ksp.generalassembly.message.generalassembly.v0005.impl;
/**
 * A document containing one GeneralAssembly(@http://ksp.mkk.com.tr/generalassembly/message/generalassembly/v0_005) element.
 *
 * This is a complex type.
 */
public class GeneralAssemblyDocumentImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.generalassembly.message.generalassembly.v0005.GeneralAssemblyDocument
{
    private static final long serialVersionUID = 1L;
    
    public GeneralAssemblyDocumentImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName GENERALASSEMBLY$0 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/generalassembly/message/generalassembly/v0_005", "GeneralAssembly");
    
    
    /**
     * Gets the "GeneralAssembly" element
     */
    public tr.com.mkk.ksp.generalassembly.message.generalassembly.v0005.GeneralAssemblyDocument.GeneralAssembly getGeneralAssembly()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.generalassembly.message.generalassembly.v0005.GeneralAssemblyDocument.GeneralAssembly target = null;
            target = (tr.com.mkk.ksp.generalassembly.message.generalassembly.v0005.GeneralAssemblyDocument.GeneralAssembly)get_store().find_element_user(GENERALASSEMBLY$0, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * Sets the "GeneralAssembly" element
     */
    public void setGeneralAssembly(tr.com.mkk.ksp.generalassembly.message.generalassembly.v0005.GeneralAssemblyDocument.GeneralAssembly generalAssembly)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.generalassembly.message.generalassembly.v0005.GeneralAssemblyDocument.GeneralAssembly target = null;
            target = (tr.com.mkk.ksp.generalassembly.message.generalassembly.v0005.GeneralAssemblyDocument.GeneralAssembly)get_store().find_element_user(GENERALASSEMBLY$0, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.generalassembly.message.generalassembly.v0005.GeneralAssemblyDocument.GeneralAssembly)get_store().add_element_user(GENERALASSEMBLY$0);
            }
            target.set(generalAssembly);
        }
    }
    
    /**
     * Appends and returns a new empty "GeneralAssembly" element
     */
    public tr.com.mkk.ksp.generalassembly.message.generalassembly.v0005.GeneralAssemblyDocument.GeneralAssembly addNewGeneralAssembly()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.generalassembly.message.generalassembly.v0005.GeneralAssemblyDocument.GeneralAssembly target = null;
            target = (tr.com.mkk.ksp.generalassembly.message.generalassembly.v0005.GeneralAssemblyDocument.GeneralAssembly)get_store().add_element_user(GENERALASSEMBLY$0);
            return target;
        }
    }
    /**
     * An XML GeneralAssembly(@http://ksp.mkk.com.tr/generalassembly/message/generalassembly/v0_005).
     *
     * This is a complex type.
     */
    public static class GeneralAssemblyImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.generalassembly.message.generalassembly.v0005.GeneralAssemblyDocument.GeneralAssembly
    {
        private static final long serialVersionUID = 1L;
        
        public GeneralAssemblyImpl(org.apache.xmlbeans.SchemaType sType)
        {
            super(sType);
        }
        
        private static final javax.xml.namespace.QName ROOTMSG$0 = 
            new javax.xml.namespace.QName("http://ksp.mkk.com.tr/generalassembly/message/generalassembly/v0_005", "RootMsg");
        private static final javax.xml.namespace.QName GENERALASSEMBLYBODY$2 = 
            new javax.xml.namespace.QName("http://ksp.mkk.com.tr/generalassembly/message/generalassembly/v0_005", "GeneralAssemblyBody");
        
        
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
         * Gets the "GeneralAssemblyBody" element
         */
        public tr.com.mkk.ksp.generalassembly.message.generalassembly.v0005.GeneralAssemblyDocument.GeneralAssembly.GeneralAssemblyBody getGeneralAssemblyBody()
        {
            synchronized (monitor())
            {
                check_orphaned();
                tr.com.mkk.ksp.generalassembly.message.generalassembly.v0005.GeneralAssemblyDocument.GeneralAssembly.GeneralAssemblyBody target = null;
                target = (tr.com.mkk.ksp.generalassembly.message.generalassembly.v0005.GeneralAssemblyDocument.GeneralAssembly.GeneralAssemblyBody)get_store().find_element_user(GENERALASSEMBLYBODY$2, 0);
                if (target == null)
                {
                    return null;
                }
                return target;
            }
        }
        
        /**
         * Sets the "GeneralAssemblyBody" element
         */
        public void setGeneralAssemblyBody(tr.com.mkk.ksp.generalassembly.message.generalassembly.v0005.GeneralAssemblyDocument.GeneralAssembly.GeneralAssemblyBody generalAssemblyBody)
        {
            synchronized (monitor())
            {
                check_orphaned();
                tr.com.mkk.ksp.generalassembly.message.generalassembly.v0005.GeneralAssemblyDocument.GeneralAssembly.GeneralAssemblyBody target = null;
                target = (tr.com.mkk.ksp.generalassembly.message.generalassembly.v0005.GeneralAssemblyDocument.GeneralAssembly.GeneralAssemblyBody)get_store().find_element_user(GENERALASSEMBLYBODY$2, 0);
                if (target == null)
                {
                    target = (tr.com.mkk.ksp.generalassembly.message.generalassembly.v0005.GeneralAssemblyDocument.GeneralAssembly.GeneralAssemblyBody)get_store().add_element_user(GENERALASSEMBLYBODY$2);
                }
                target.set(generalAssemblyBody);
            }
        }
        
        /**
         * Appends and returns a new empty "GeneralAssemblyBody" element
         */
        public tr.com.mkk.ksp.generalassembly.message.generalassembly.v0005.GeneralAssemblyDocument.GeneralAssembly.GeneralAssemblyBody addNewGeneralAssemblyBody()
        {
            synchronized (monitor())
            {
                check_orphaned();
                tr.com.mkk.ksp.generalassembly.message.generalassembly.v0005.GeneralAssemblyDocument.GeneralAssembly.GeneralAssemblyBody target = null;
                target = (tr.com.mkk.ksp.generalassembly.message.generalassembly.v0005.GeneralAssemblyDocument.GeneralAssembly.GeneralAssemblyBody)get_store().add_element_user(GENERALASSEMBLYBODY$2);
                return target;
            }
        }
        /**
         * An XML GeneralAssemblyBody(@http://ksp.mkk.com.tr/generalassembly/message/generalassembly/v0_005).
         *
         * This is a complex type.
         */
        public static class GeneralAssemblyBodyImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.generalassembly.message.generalassembly.v0005.GeneralAssemblyDocument.GeneralAssembly.GeneralAssemblyBody
        {
            private static final long serialVersionUID = 1L;
            
            public GeneralAssemblyBodyImpl(org.apache.xmlbeans.SchemaType sType)
            {
                super(sType);
            }
            
            private static final javax.xml.namespace.QName NEWDATE$0 = 
                new javax.xml.namespace.QName("http://ksp.mkk.com.tr/generalassembly/message/generalassembly/v0_005", "NewDate");
            private static final javax.xml.namespace.QName CANCELDATE$2 = 
                new javax.xml.namespace.QName("http://ksp.mkk.com.tr/generalassembly/message/generalassembly/v0_005", "CancelDate");
            private static final javax.xml.namespace.QName PUTORCANCELBLOCKAGE$4 = 
                new javax.xml.namespace.QName("http://ksp.mkk.com.tr/generalassembly/message/generalassembly/v0_005", "PutOrCancelBlockage");
            private static final javax.xml.namespace.QName NEWTRANSFER$6 = 
                new javax.xml.namespace.QName("http://ksp.mkk.com.tr/generalassembly/message/generalassembly/v0_005", "NewTransfer");
            private static final javax.xml.namespace.QName CANCELTRANSFER$8 = 
                new javax.xml.namespace.QName("http://ksp.mkk.com.tr/generalassembly/message/generalassembly/v0_005", "CancelTransfer");
            private static final javax.xml.namespace.QName GETINFO$10 = 
                new javax.xml.namespace.QName("http://ksp.mkk.com.tr/generalassembly/message/generalassembly/v0_005", "GetInfo");
            
            
            /**
             * Gets the "NewDate" element
             */
            public tr.com.mkk.ksp.generalassembly.message.generalassembly.v0005.GeneralAssemblyDocument.GeneralAssembly.GeneralAssemblyBody.NewDate getNewDate()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.generalassembly.message.generalassembly.v0005.GeneralAssemblyDocument.GeneralAssembly.GeneralAssemblyBody.NewDate target = null;
                    target = (tr.com.mkk.ksp.generalassembly.message.generalassembly.v0005.GeneralAssemblyDocument.GeneralAssembly.GeneralAssemblyBody.NewDate)get_store().find_element_user(NEWDATE$0, 0);
                    if (target == null)
                    {
                      return null;
                    }
                    return target;
                }
            }
            
            /**
             * True if has "NewDate" element
             */
            public boolean isSetNewDate()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    return get_store().count_elements(NEWDATE$0) != 0;
                }
            }
            
            /**
             * Sets the "NewDate" element
             */
            public void setNewDate(tr.com.mkk.ksp.generalassembly.message.generalassembly.v0005.GeneralAssemblyDocument.GeneralAssembly.GeneralAssemblyBody.NewDate newDate)
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.generalassembly.message.generalassembly.v0005.GeneralAssemblyDocument.GeneralAssembly.GeneralAssemblyBody.NewDate target = null;
                    target = (tr.com.mkk.ksp.generalassembly.message.generalassembly.v0005.GeneralAssemblyDocument.GeneralAssembly.GeneralAssemblyBody.NewDate)get_store().find_element_user(NEWDATE$0, 0);
                    if (target == null)
                    {
                      target = (tr.com.mkk.ksp.generalassembly.message.generalassembly.v0005.GeneralAssemblyDocument.GeneralAssembly.GeneralAssemblyBody.NewDate)get_store().add_element_user(NEWDATE$0);
                    }
                    target.set(newDate);
                }
            }
            
            /**
             * Appends and returns a new empty "NewDate" element
             */
            public tr.com.mkk.ksp.generalassembly.message.generalassembly.v0005.GeneralAssemblyDocument.GeneralAssembly.GeneralAssemblyBody.NewDate addNewNewDate()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.generalassembly.message.generalassembly.v0005.GeneralAssemblyDocument.GeneralAssembly.GeneralAssemblyBody.NewDate target = null;
                    target = (tr.com.mkk.ksp.generalassembly.message.generalassembly.v0005.GeneralAssemblyDocument.GeneralAssembly.GeneralAssemblyBody.NewDate)get_store().add_element_user(NEWDATE$0);
                    return target;
                }
            }
            
            /**
             * Unsets the "NewDate" element
             */
            public void unsetNewDate()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    get_store().remove_element(NEWDATE$0, 0);
                }
            }
            
            /**
             * Gets array of all "CancelDate" elements
             */
            public tr.com.mkk.ksp.generalassembly.message.generalassembly.v0005.GeneralAssemblyDocument.GeneralAssembly.GeneralAssemblyBody.CancelDate[] getCancelDateArray()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    java.util.List targetList = new java.util.ArrayList();
                    get_store().find_all_element_users(CANCELDATE$2, targetList);
                    tr.com.mkk.ksp.generalassembly.message.generalassembly.v0005.GeneralAssemblyDocument.GeneralAssembly.GeneralAssemblyBody.CancelDate[] result = new tr.com.mkk.ksp.generalassembly.message.generalassembly.v0005.GeneralAssemblyDocument.GeneralAssembly.GeneralAssemblyBody.CancelDate[targetList.size()];
                    targetList.toArray(result);
                    return result;
                }
            }
            
            /**
             * Gets ith "CancelDate" element
             */
            public tr.com.mkk.ksp.generalassembly.message.generalassembly.v0005.GeneralAssemblyDocument.GeneralAssembly.GeneralAssemblyBody.CancelDate getCancelDateArray(int i)
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.generalassembly.message.generalassembly.v0005.GeneralAssemblyDocument.GeneralAssembly.GeneralAssemblyBody.CancelDate target = null;
                    target = (tr.com.mkk.ksp.generalassembly.message.generalassembly.v0005.GeneralAssemblyDocument.GeneralAssembly.GeneralAssemblyBody.CancelDate)get_store().find_element_user(CANCELDATE$2, i);
                    if (target == null)
                    {
                      throw new IndexOutOfBoundsException();
                    }
                    return target;
                }
            }
            
            /**
             * Returns number of "CancelDate" element
             */
            public int sizeOfCancelDateArray()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    return get_store().count_elements(CANCELDATE$2);
                }
            }
            
            /**
             * Sets array of all "CancelDate" element
             */
            public void setCancelDateArray(tr.com.mkk.ksp.generalassembly.message.generalassembly.v0005.GeneralAssemblyDocument.GeneralAssembly.GeneralAssemblyBody.CancelDate[] cancelDateArray)
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    arraySetterHelper(cancelDateArray, CANCELDATE$2);
                }
            }
            
            /**
             * Sets ith "CancelDate" element
             */
            public void setCancelDateArray(int i, tr.com.mkk.ksp.generalassembly.message.generalassembly.v0005.GeneralAssemblyDocument.GeneralAssembly.GeneralAssemblyBody.CancelDate cancelDate)
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.generalassembly.message.generalassembly.v0005.GeneralAssemblyDocument.GeneralAssembly.GeneralAssemblyBody.CancelDate target = null;
                    target = (tr.com.mkk.ksp.generalassembly.message.generalassembly.v0005.GeneralAssemblyDocument.GeneralAssembly.GeneralAssemblyBody.CancelDate)get_store().find_element_user(CANCELDATE$2, i);
                    if (target == null)
                    {
                      throw new IndexOutOfBoundsException();
                    }
                    target.set(cancelDate);
                }
            }
            
            /**
             * Inserts and returns a new empty value (as xml) as the ith "CancelDate" element
             */
            public tr.com.mkk.ksp.generalassembly.message.generalassembly.v0005.GeneralAssemblyDocument.GeneralAssembly.GeneralAssemblyBody.CancelDate insertNewCancelDate(int i)
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.generalassembly.message.generalassembly.v0005.GeneralAssemblyDocument.GeneralAssembly.GeneralAssemblyBody.CancelDate target = null;
                    target = (tr.com.mkk.ksp.generalassembly.message.generalassembly.v0005.GeneralAssemblyDocument.GeneralAssembly.GeneralAssemblyBody.CancelDate)get_store().insert_element_user(CANCELDATE$2, i);
                    return target;
                }
            }
            
            /**
             * Appends and returns a new empty value (as xml) as the last "CancelDate" element
             */
            public tr.com.mkk.ksp.generalassembly.message.generalassembly.v0005.GeneralAssemblyDocument.GeneralAssembly.GeneralAssemblyBody.CancelDate addNewCancelDate()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.generalassembly.message.generalassembly.v0005.GeneralAssemblyDocument.GeneralAssembly.GeneralAssemblyBody.CancelDate target = null;
                    target = (tr.com.mkk.ksp.generalassembly.message.generalassembly.v0005.GeneralAssemblyDocument.GeneralAssembly.GeneralAssemblyBody.CancelDate)get_store().add_element_user(CANCELDATE$2);
                    return target;
                }
            }
            
            /**
             * Removes the ith "CancelDate" element
             */
            public void removeCancelDate(int i)
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    get_store().remove_element(CANCELDATE$2, i);
                }
            }
            
            /**
             * Gets the "PutOrCancelBlockage" element
             */
            public tr.com.mkk.ksp.generalassembly.message.generalassembly.v0005.GeneralAssemblyDocument.GeneralAssembly.GeneralAssemblyBody.PutOrCancelBlockage getPutOrCancelBlockage()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.generalassembly.message.generalassembly.v0005.GeneralAssemblyDocument.GeneralAssembly.GeneralAssemblyBody.PutOrCancelBlockage target = null;
                    target = (tr.com.mkk.ksp.generalassembly.message.generalassembly.v0005.GeneralAssemblyDocument.GeneralAssembly.GeneralAssemblyBody.PutOrCancelBlockage)get_store().find_element_user(PUTORCANCELBLOCKAGE$4, 0);
                    if (target == null)
                    {
                      return null;
                    }
                    return target;
                }
            }
            
            /**
             * True if has "PutOrCancelBlockage" element
             */
            public boolean isSetPutOrCancelBlockage()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    return get_store().count_elements(PUTORCANCELBLOCKAGE$4) != 0;
                }
            }
            
            /**
             * Sets the "PutOrCancelBlockage" element
             */
            public void setPutOrCancelBlockage(tr.com.mkk.ksp.generalassembly.message.generalassembly.v0005.GeneralAssemblyDocument.GeneralAssembly.GeneralAssemblyBody.PutOrCancelBlockage putOrCancelBlockage)
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.generalassembly.message.generalassembly.v0005.GeneralAssemblyDocument.GeneralAssembly.GeneralAssemblyBody.PutOrCancelBlockage target = null;
                    target = (tr.com.mkk.ksp.generalassembly.message.generalassembly.v0005.GeneralAssemblyDocument.GeneralAssembly.GeneralAssemblyBody.PutOrCancelBlockage)get_store().find_element_user(PUTORCANCELBLOCKAGE$4, 0);
                    if (target == null)
                    {
                      target = (tr.com.mkk.ksp.generalassembly.message.generalassembly.v0005.GeneralAssemblyDocument.GeneralAssembly.GeneralAssemblyBody.PutOrCancelBlockage)get_store().add_element_user(PUTORCANCELBLOCKAGE$4);
                    }
                    target.set(putOrCancelBlockage);
                }
            }
            
            /**
             * Appends and returns a new empty "PutOrCancelBlockage" element
             */
            public tr.com.mkk.ksp.generalassembly.message.generalassembly.v0005.GeneralAssemblyDocument.GeneralAssembly.GeneralAssemblyBody.PutOrCancelBlockage addNewPutOrCancelBlockage()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.generalassembly.message.generalassembly.v0005.GeneralAssemblyDocument.GeneralAssembly.GeneralAssemblyBody.PutOrCancelBlockage target = null;
                    target = (tr.com.mkk.ksp.generalassembly.message.generalassembly.v0005.GeneralAssemblyDocument.GeneralAssembly.GeneralAssemblyBody.PutOrCancelBlockage)get_store().add_element_user(PUTORCANCELBLOCKAGE$4);
                    return target;
                }
            }
            
            /**
             * Unsets the "PutOrCancelBlockage" element
             */
            public void unsetPutOrCancelBlockage()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    get_store().remove_element(PUTORCANCELBLOCKAGE$4, 0);
                }
            }
            
            /**
             * Gets array of all "NewTransfer" elements
             */
            public tr.com.mkk.ksp.generalassembly.message.generalassembly.v0005.GeneralAssemblyDocument.GeneralAssembly.GeneralAssemblyBody.NewTransfer[] getNewTransferArray()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    java.util.List targetList = new java.util.ArrayList();
                    get_store().find_all_element_users(NEWTRANSFER$6, targetList);
                    tr.com.mkk.ksp.generalassembly.message.generalassembly.v0005.GeneralAssemblyDocument.GeneralAssembly.GeneralAssemblyBody.NewTransfer[] result = new tr.com.mkk.ksp.generalassembly.message.generalassembly.v0005.GeneralAssemblyDocument.GeneralAssembly.GeneralAssemblyBody.NewTransfer[targetList.size()];
                    targetList.toArray(result);
                    return result;
                }
            }
            
            /**
             * Gets ith "NewTransfer" element
             */
            public tr.com.mkk.ksp.generalassembly.message.generalassembly.v0005.GeneralAssemblyDocument.GeneralAssembly.GeneralAssemblyBody.NewTransfer getNewTransferArray(int i)
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.generalassembly.message.generalassembly.v0005.GeneralAssemblyDocument.GeneralAssembly.GeneralAssemblyBody.NewTransfer target = null;
                    target = (tr.com.mkk.ksp.generalassembly.message.generalassembly.v0005.GeneralAssemblyDocument.GeneralAssembly.GeneralAssemblyBody.NewTransfer)get_store().find_element_user(NEWTRANSFER$6, i);
                    if (target == null)
                    {
                      throw new IndexOutOfBoundsException();
                    }
                    return target;
                }
            }
            
            /**
             * Returns number of "NewTransfer" element
             */
            public int sizeOfNewTransferArray()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    return get_store().count_elements(NEWTRANSFER$6);
                }
            }
            
            /**
             * Sets array of all "NewTransfer" element
             */
            public void setNewTransferArray(tr.com.mkk.ksp.generalassembly.message.generalassembly.v0005.GeneralAssemblyDocument.GeneralAssembly.GeneralAssemblyBody.NewTransfer[] newTransferArray)
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    arraySetterHelper(newTransferArray, NEWTRANSFER$6);
                }
            }
            
            /**
             * Sets ith "NewTransfer" element
             */
            public void setNewTransferArray(int i, tr.com.mkk.ksp.generalassembly.message.generalassembly.v0005.GeneralAssemblyDocument.GeneralAssembly.GeneralAssemblyBody.NewTransfer newTransfer)
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.generalassembly.message.generalassembly.v0005.GeneralAssemblyDocument.GeneralAssembly.GeneralAssemblyBody.NewTransfer target = null;
                    target = (tr.com.mkk.ksp.generalassembly.message.generalassembly.v0005.GeneralAssemblyDocument.GeneralAssembly.GeneralAssemblyBody.NewTransfer)get_store().find_element_user(NEWTRANSFER$6, i);
                    if (target == null)
                    {
                      throw new IndexOutOfBoundsException();
                    }
                    target.set(newTransfer);
                }
            }
            
            /**
             * Inserts and returns a new empty value (as xml) as the ith "NewTransfer" element
             */
            public tr.com.mkk.ksp.generalassembly.message.generalassembly.v0005.GeneralAssemblyDocument.GeneralAssembly.GeneralAssemblyBody.NewTransfer insertNewNewTransfer(int i)
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.generalassembly.message.generalassembly.v0005.GeneralAssemblyDocument.GeneralAssembly.GeneralAssemblyBody.NewTransfer target = null;
                    target = (tr.com.mkk.ksp.generalassembly.message.generalassembly.v0005.GeneralAssemblyDocument.GeneralAssembly.GeneralAssemblyBody.NewTransfer)get_store().insert_element_user(NEWTRANSFER$6, i);
                    return target;
                }
            }
            
            /**
             * Appends and returns a new empty value (as xml) as the last "NewTransfer" element
             */
            public tr.com.mkk.ksp.generalassembly.message.generalassembly.v0005.GeneralAssemblyDocument.GeneralAssembly.GeneralAssemblyBody.NewTransfer addNewNewTransfer()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.generalassembly.message.generalassembly.v0005.GeneralAssemblyDocument.GeneralAssembly.GeneralAssemblyBody.NewTransfer target = null;
                    target = (tr.com.mkk.ksp.generalassembly.message.generalassembly.v0005.GeneralAssemblyDocument.GeneralAssembly.GeneralAssemblyBody.NewTransfer)get_store().add_element_user(NEWTRANSFER$6);
                    return target;
                }
            }
            
            /**
             * Removes the ith "NewTransfer" element
             */
            public void removeNewTransfer(int i)
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    get_store().remove_element(NEWTRANSFER$6, i);
                }
            }
            
            /**
             * Gets array of all "CancelTransfer" elements
             */
            public tr.com.mkk.ksp.generalassembly.message.generalassembly.v0005.GeneralAssemblyDocument.GeneralAssembly.GeneralAssemblyBody.CancelTransfer[] getCancelTransferArray()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    java.util.List targetList = new java.util.ArrayList();
                    get_store().find_all_element_users(CANCELTRANSFER$8, targetList);
                    tr.com.mkk.ksp.generalassembly.message.generalassembly.v0005.GeneralAssemblyDocument.GeneralAssembly.GeneralAssemblyBody.CancelTransfer[] result = new tr.com.mkk.ksp.generalassembly.message.generalassembly.v0005.GeneralAssemblyDocument.GeneralAssembly.GeneralAssemblyBody.CancelTransfer[targetList.size()];
                    targetList.toArray(result);
                    return result;
                }
            }
            
            /**
             * Gets ith "CancelTransfer" element
             */
            public tr.com.mkk.ksp.generalassembly.message.generalassembly.v0005.GeneralAssemblyDocument.GeneralAssembly.GeneralAssemblyBody.CancelTransfer getCancelTransferArray(int i)
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.generalassembly.message.generalassembly.v0005.GeneralAssemblyDocument.GeneralAssembly.GeneralAssemblyBody.CancelTransfer target = null;
                    target = (tr.com.mkk.ksp.generalassembly.message.generalassembly.v0005.GeneralAssemblyDocument.GeneralAssembly.GeneralAssemblyBody.CancelTransfer)get_store().find_element_user(CANCELTRANSFER$8, i);
                    if (target == null)
                    {
                      throw new IndexOutOfBoundsException();
                    }
                    return target;
                }
            }
            
            /**
             * Returns number of "CancelTransfer" element
             */
            public int sizeOfCancelTransferArray()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    return get_store().count_elements(CANCELTRANSFER$8);
                }
            }
            
            /**
             * Sets array of all "CancelTransfer" element
             */
            public void setCancelTransferArray(tr.com.mkk.ksp.generalassembly.message.generalassembly.v0005.GeneralAssemblyDocument.GeneralAssembly.GeneralAssemblyBody.CancelTransfer[] cancelTransferArray)
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    arraySetterHelper(cancelTransferArray, CANCELTRANSFER$8);
                }
            }
            
            /**
             * Sets ith "CancelTransfer" element
             */
            public void setCancelTransferArray(int i, tr.com.mkk.ksp.generalassembly.message.generalassembly.v0005.GeneralAssemblyDocument.GeneralAssembly.GeneralAssemblyBody.CancelTransfer cancelTransfer)
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.generalassembly.message.generalassembly.v0005.GeneralAssemblyDocument.GeneralAssembly.GeneralAssemblyBody.CancelTransfer target = null;
                    target = (tr.com.mkk.ksp.generalassembly.message.generalassembly.v0005.GeneralAssemblyDocument.GeneralAssembly.GeneralAssemblyBody.CancelTransfer)get_store().find_element_user(CANCELTRANSFER$8, i);
                    if (target == null)
                    {
                      throw new IndexOutOfBoundsException();
                    }
                    target.set(cancelTransfer);
                }
            }
            
            /**
             * Inserts and returns a new empty value (as xml) as the ith "CancelTransfer" element
             */
            public tr.com.mkk.ksp.generalassembly.message.generalassembly.v0005.GeneralAssemblyDocument.GeneralAssembly.GeneralAssemblyBody.CancelTransfer insertNewCancelTransfer(int i)
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.generalassembly.message.generalassembly.v0005.GeneralAssemblyDocument.GeneralAssembly.GeneralAssemblyBody.CancelTransfer target = null;
                    target = (tr.com.mkk.ksp.generalassembly.message.generalassembly.v0005.GeneralAssemblyDocument.GeneralAssembly.GeneralAssemblyBody.CancelTransfer)get_store().insert_element_user(CANCELTRANSFER$8, i);
                    return target;
                }
            }
            
            /**
             * Appends and returns a new empty value (as xml) as the last "CancelTransfer" element
             */
            public tr.com.mkk.ksp.generalassembly.message.generalassembly.v0005.GeneralAssemblyDocument.GeneralAssembly.GeneralAssemblyBody.CancelTransfer addNewCancelTransfer()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.generalassembly.message.generalassembly.v0005.GeneralAssemblyDocument.GeneralAssembly.GeneralAssemblyBody.CancelTransfer target = null;
                    target = (tr.com.mkk.ksp.generalassembly.message.generalassembly.v0005.GeneralAssemblyDocument.GeneralAssembly.GeneralAssemblyBody.CancelTransfer)get_store().add_element_user(CANCELTRANSFER$8);
                    return target;
                }
            }
            
            /**
             * Removes the ith "CancelTransfer" element
             */
            public void removeCancelTransfer(int i)
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    get_store().remove_element(CANCELTRANSFER$8, i);
                }
            }
            
            /**
             * Gets the "GetInfo" element
             */
            public tr.com.mkk.ksp.generalassembly.message.generalassembly.v0005.GeneralAssemblyDocument.GeneralAssembly.GeneralAssemblyBody.GetInfo getGetInfo()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.generalassembly.message.generalassembly.v0005.GeneralAssemblyDocument.GeneralAssembly.GeneralAssemblyBody.GetInfo target = null;
                    target = (tr.com.mkk.ksp.generalassembly.message.generalassembly.v0005.GeneralAssemblyDocument.GeneralAssembly.GeneralAssemblyBody.GetInfo)get_store().find_element_user(GETINFO$10, 0);
                    if (target == null)
                    {
                      return null;
                    }
                    return target;
                }
            }
            
            /**
             * True if has "GetInfo" element
             */
            public boolean isSetGetInfo()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    return get_store().count_elements(GETINFO$10) != 0;
                }
            }
            
            /**
             * Sets the "GetInfo" element
             */
            public void setGetInfo(tr.com.mkk.ksp.generalassembly.message.generalassembly.v0005.GeneralAssemblyDocument.GeneralAssembly.GeneralAssemblyBody.GetInfo getInfo)
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.generalassembly.message.generalassembly.v0005.GeneralAssemblyDocument.GeneralAssembly.GeneralAssemblyBody.GetInfo target = null;
                    target = (tr.com.mkk.ksp.generalassembly.message.generalassembly.v0005.GeneralAssemblyDocument.GeneralAssembly.GeneralAssemblyBody.GetInfo)get_store().find_element_user(GETINFO$10, 0);
                    if (target == null)
                    {
                      target = (tr.com.mkk.ksp.generalassembly.message.generalassembly.v0005.GeneralAssemblyDocument.GeneralAssembly.GeneralAssemblyBody.GetInfo)get_store().add_element_user(GETINFO$10);
                    }
                    target.set(getInfo);
                }
            }
            
            /**
             * Appends and returns a new empty "GetInfo" element
             */
            public tr.com.mkk.ksp.generalassembly.message.generalassembly.v0005.GeneralAssemblyDocument.GeneralAssembly.GeneralAssemblyBody.GetInfo addNewGetInfo()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.generalassembly.message.generalassembly.v0005.GeneralAssemblyDocument.GeneralAssembly.GeneralAssemblyBody.GetInfo target = null;
                    target = (tr.com.mkk.ksp.generalassembly.message.generalassembly.v0005.GeneralAssemblyDocument.GeneralAssembly.GeneralAssemblyBody.GetInfo)get_store().add_element_user(GETINFO$10);
                    return target;
                }
            }
            
            /**
             * Unsets the "GetInfo" element
             */
            public void unsetGetInfo()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    get_store().remove_element(GETINFO$10, 0);
                }
            }
            /**
             * An XML NewDate(@http://ksp.mkk.com.tr/generalassembly/message/generalassembly/v0_005).
             *
             * This is a complex type.
             */
            public static class NewDateImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.generalassembly.message.generalassembly.v0005.GeneralAssemblyDocument.GeneralAssembly.GeneralAssemblyBody.NewDate
            {
                private static final long serialVersionUID = 1L;
                
                public NewDateImpl(org.apache.xmlbeans.SchemaType sType)
                {
                    super(sType);
                }
                
                private static final javax.xml.namespace.QName MIC$0 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/generalassembly/message/generalassembly/v0_005", "MIC");
                private static final javax.xml.namespace.QName ISIN$2 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/generalassembly/message/generalassembly/v0_005", "ISIN");
                private static final javax.xml.namespace.QName ISSUERINSTCODE$4 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/generalassembly/message/generalassembly/v0_005", "IssuerInstCode");
                private static final javax.xml.namespace.QName DATE$6 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/generalassembly/message/generalassembly/v0_005", "Date");
                private static final javax.xml.namespace.QName TIME$8 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/generalassembly/message/generalassembly/v0_005", "Time");
                private static final javax.xml.namespace.QName ENDDATE$10 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/generalassembly/message/generalassembly/v0_005", "EndDate");
                private static final javax.xml.namespace.QName MAKEBLOCKAGESTARTDATE$12 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/generalassembly/message/generalassembly/v0_005", "MakeBlockageStartDate");
                private static final javax.xml.namespace.QName MAKEBLOCKAGESTARTTIME$14 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/generalassembly/message/generalassembly/v0_005", "MakeBlockageStartTime");
                private static final javax.xml.namespace.QName MAKEBLOCKAGEENDDATE$16 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/generalassembly/message/generalassembly/v0_005", "MakeBlockageEndDate");
                private static final javax.xml.namespace.QName MAKEBLOCKAGEENDTIME$18 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/generalassembly/message/generalassembly/v0_005", "MakeBlockageEndTime");
                private static final javax.xml.namespace.QName LIFTBLOCKAGEENDDATE$20 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/generalassembly/message/generalassembly/v0_005", "LiftBlockageEndDate");
                private static final javax.xml.namespace.QName LIFTBLOCKAGEENDTIME$22 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/generalassembly/message/generalassembly/v0_005", "LiftBlockageEndTime");
                
                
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
                 * Gets the "IssuerInstCode" element
                 */
                public java.lang.String getIssuerInstCode()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ISSUERINSTCODE$4, 0);
                      if (target == null)
                      {
                        return null;
                      }
                      return target.getStringValue();
                    }
                }
                
                /**
                 * Gets (as xml) the "IssuerInstCode" element
                 */
                public tr.com.mkk.ksp.common.message.v0005.MemberCode xgetIssuerInstCode()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.MemberCode target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.MemberCode)get_store().find_element_user(ISSUERINSTCODE$4, 0);
                      return target;
                    }
                }
                
                /**
                 * Sets the "IssuerInstCode" element
                 */
                public void setIssuerInstCode(java.lang.String issuerInstCode)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ISSUERINSTCODE$4, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ISSUERINSTCODE$4);
                      }
                      target.setStringValue(issuerInstCode);
                    }
                }
                
                /**
                 * Sets (as xml) the "IssuerInstCode" element
                 */
                public void xsetIssuerInstCode(tr.com.mkk.ksp.common.message.v0005.MemberCode issuerInstCode)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.MemberCode target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.MemberCode)get_store().find_element_user(ISSUERINSTCODE$4, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.MemberCode)get_store().add_element_user(ISSUERINSTCODE$4);
                      }
                      target.set(issuerInstCode);
                    }
                }
                
                /**
                 * Gets the "Date" element
                 */
                public java.lang.String getDate()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(DATE$6, 0);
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
                      target = (tr.com.mkk.ksp.common.message.v0005.DateType)get_store().find_element_user(DATE$6, 0);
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
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(DATE$6, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(DATE$6);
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
                      target = (tr.com.mkk.ksp.common.message.v0005.DateType)get_store().find_element_user(DATE$6, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.DateType)get_store().add_element_user(DATE$6);
                      }
                      target.set(date);
                    }
                }
                
                /**
                 * Gets the "Time" element
                 */
                public java.lang.String getTime()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TIME$8, 0);
                      if (target == null)
                      {
                        return null;
                      }
                      return target.getStringValue();
                    }
                }
                
                /**
                 * Gets (as xml) the "Time" element
                 */
                public tr.com.mkk.ksp.common.message.v0005.DateTimeType xgetTime()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.DateTimeType target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.DateTimeType)get_store().find_element_user(TIME$8, 0);
                      return target;
                    }
                }
                
                /**
                 * Sets the "Time" element
                 */
                public void setTime(java.lang.String time)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TIME$8, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(TIME$8);
                      }
                      target.setStringValue(time);
                    }
                }
                
                /**
                 * Sets (as xml) the "Time" element
                 */
                public void xsetTime(tr.com.mkk.ksp.common.message.v0005.DateTimeType time)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.DateTimeType target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.DateTimeType)get_store().find_element_user(TIME$8, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.DateTimeType)get_store().add_element_user(TIME$8);
                      }
                      target.set(time);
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
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ENDDATE$10, 0);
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
                      target = (tr.com.mkk.ksp.common.message.v0005.DateType)get_store().find_element_user(ENDDATE$10, 0);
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
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ENDDATE$10, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ENDDATE$10);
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
                      target = (tr.com.mkk.ksp.common.message.v0005.DateType)get_store().find_element_user(ENDDATE$10, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.DateType)get_store().add_element_user(ENDDATE$10);
                      }
                      target.set(endDate);
                    }
                }
                
                /**
                 * Gets the "MakeBlockageStartDate" element
                 */
                public java.lang.String getMakeBlockageStartDate()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MAKEBLOCKAGESTARTDATE$12, 0);
                      if (target == null)
                      {
                        return null;
                      }
                      return target.getStringValue();
                    }
                }
                
                /**
                 * Gets (as xml) the "MakeBlockageStartDate" element
                 */
                public tr.com.mkk.ksp.common.message.v0005.DateType xgetMakeBlockageStartDate()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.DateType target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.DateType)get_store().find_element_user(MAKEBLOCKAGESTARTDATE$12, 0);
                      return target;
                    }
                }
                
                /**
                 * Sets the "MakeBlockageStartDate" element
                 */
                public void setMakeBlockageStartDate(java.lang.String makeBlockageStartDate)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MAKEBLOCKAGESTARTDATE$12, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(MAKEBLOCKAGESTARTDATE$12);
                      }
                      target.setStringValue(makeBlockageStartDate);
                    }
                }
                
                /**
                 * Sets (as xml) the "MakeBlockageStartDate" element
                 */
                public void xsetMakeBlockageStartDate(tr.com.mkk.ksp.common.message.v0005.DateType makeBlockageStartDate)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.DateType target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.DateType)get_store().find_element_user(MAKEBLOCKAGESTARTDATE$12, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.DateType)get_store().add_element_user(MAKEBLOCKAGESTARTDATE$12);
                      }
                      target.set(makeBlockageStartDate);
                    }
                }
                
                /**
                 * Gets the "MakeBlockageStartTime" element
                 */
                public java.lang.String getMakeBlockageStartTime()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MAKEBLOCKAGESTARTTIME$14, 0);
                      if (target == null)
                      {
                        return null;
                      }
                      return target.getStringValue();
                    }
                }
                
                /**
                 * Gets (as xml) the "MakeBlockageStartTime" element
                 */
                public tr.com.mkk.ksp.common.message.v0005.DateTimeType xgetMakeBlockageStartTime()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.DateTimeType target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.DateTimeType)get_store().find_element_user(MAKEBLOCKAGESTARTTIME$14, 0);
                      return target;
                    }
                }
                
                /**
                 * Sets the "MakeBlockageStartTime" element
                 */
                public void setMakeBlockageStartTime(java.lang.String makeBlockageStartTime)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MAKEBLOCKAGESTARTTIME$14, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(MAKEBLOCKAGESTARTTIME$14);
                      }
                      target.setStringValue(makeBlockageStartTime);
                    }
                }
                
                /**
                 * Sets (as xml) the "MakeBlockageStartTime" element
                 */
                public void xsetMakeBlockageStartTime(tr.com.mkk.ksp.common.message.v0005.DateTimeType makeBlockageStartTime)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.DateTimeType target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.DateTimeType)get_store().find_element_user(MAKEBLOCKAGESTARTTIME$14, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.DateTimeType)get_store().add_element_user(MAKEBLOCKAGESTARTTIME$14);
                      }
                      target.set(makeBlockageStartTime);
                    }
                }
                
                /**
                 * Gets the "MakeBlockageEndDate" element
                 */
                public java.lang.String getMakeBlockageEndDate()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MAKEBLOCKAGEENDDATE$16, 0);
                      if (target == null)
                      {
                        return null;
                      }
                      return target.getStringValue();
                    }
                }
                
                /**
                 * Gets (as xml) the "MakeBlockageEndDate" element
                 */
                public tr.com.mkk.ksp.common.message.v0005.DateType xgetMakeBlockageEndDate()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.DateType target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.DateType)get_store().find_element_user(MAKEBLOCKAGEENDDATE$16, 0);
                      return target;
                    }
                }
                
                /**
                 * Sets the "MakeBlockageEndDate" element
                 */
                public void setMakeBlockageEndDate(java.lang.String makeBlockageEndDate)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MAKEBLOCKAGEENDDATE$16, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(MAKEBLOCKAGEENDDATE$16);
                      }
                      target.setStringValue(makeBlockageEndDate);
                    }
                }
                
                /**
                 * Sets (as xml) the "MakeBlockageEndDate" element
                 */
                public void xsetMakeBlockageEndDate(tr.com.mkk.ksp.common.message.v0005.DateType makeBlockageEndDate)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.DateType target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.DateType)get_store().find_element_user(MAKEBLOCKAGEENDDATE$16, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.DateType)get_store().add_element_user(MAKEBLOCKAGEENDDATE$16);
                      }
                      target.set(makeBlockageEndDate);
                    }
                }
                
                /**
                 * Gets the "MakeBlockageEndTime" element
                 */
                public java.lang.String getMakeBlockageEndTime()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MAKEBLOCKAGEENDTIME$18, 0);
                      if (target == null)
                      {
                        return null;
                      }
                      return target.getStringValue();
                    }
                }
                
                /**
                 * Gets (as xml) the "MakeBlockageEndTime" element
                 */
                public tr.com.mkk.ksp.common.message.v0005.DateTimeType xgetMakeBlockageEndTime()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.DateTimeType target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.DateTimeType)get_store().find_element_user(MAKEBLOCKAGEENDTIME$18, 0);
                      return target;
                    }
                }
                
                /**
                 * Sets the "MakeBlockageEndTime" element
                 */
                public void setMakeBlockageEndTime(java.lang.String makeBlockageEndTime)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MAKEBLOCKAGEENDTIME$18, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(MAKEBLOCKAGEENDTIME$18);
                      }
                      target.setStringValue(makeBlockageEndTime);
                    }
                }
                
                /**
                 * Sets (as xml) the "MakeBlockageEndTime" element
                 */
                public void xsetMakeBlockageEndTime(tr.com.mkk.ksp.common.message.v0005.DateTimeType makeBlockageEndTime)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.DateTimeType target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.DateTimeType)get_store().find_element_user(MAKEBLOCKAGEENDTIME$18, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.DateTimeType)get_store().add_element_user(MAKEBLOCKAGEENDTIME$18);
                      }
                      target.set(makeBlockageEndTime);
                    }
                }
                
                /**
                 * Gets the "LiftBlockageEndDate" element
                 */
                public java.lang.String getLiftBlockageEndDate()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(LIFTBLOCKAGEENDDATE$20, 0);
                      if (target == null)
                      {
                        return null;
                      }
                      return target.getStringValue();
                    }
                }
                
                /**
                 * Gets (as xml) the "LiftBlockageEndDate" element
                 */
                public tr.com.mkk.ksp.common.message.v0005.DateType xgetLiftBlockageEndDate()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.DateType target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.DateType)get_store().find_element_user(LIFTBLOCKAGEENDDATE$20, 0);
                      return target;
                    }
                }
                
                /**
                 * Sets the "LiftBlockageEndDate" element
                 */
                public void setLiftBlockageEndDate(java.lang.String liftBlockageEndDate)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(LIFTBLOCKAGEENDDATE$20, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(LIFTBLOCKAGEENDDATE$20);
                      }
                      target.setStringValue(liftBlockageEndDate);
                    }
                }
                
                /**
                 * Sets (as xml) the "LiftBlockageEndDate" element
                 */
                public void xsetLiftBlockageEndDate(tr.com.mkk.ksp.common.message.v0005.DateType liftBlockageEndDate)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.DateType target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.DateType)get_store().find_element_user(LIFTBLOCKAGEENDDATE$20, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.DateType)get_store().add_element_user(LIFTBLOCKAGEENDDATE$20);
                      }
                      target.set(liftBlockageEndDate);
                    }
                }
                
                /**
                 * Gets the "LiftBlockageEndTime" element
                 */
                public java.lang.String getLiftBlockageEndTime()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(LIFTBLOCKAGEENDTIME$22, 0);
                      if (target == null)
                      {
                        return null;
                      }
                      return target.getStringValue();
                    }
                }
                
                /**
                 * Gets (as xml) the "LiftBlockageEndTime" element
                 */
                public tr.com.mkk.ksp.common.message.v0005.DateTimeType xgetLiftBlockageEndTime()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.DateTimeType target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.DateTimeType)get_store().find_element_user(LIFTBLOCKAGEENDTIME$22, 0);
                      return target;
                    }
                }
                
                /**
                 * Sets the "LiftBlockageEndTime" element
                 */
                public void setLiftBlockageEndTime(java.lang.String liftBlockageEndTime)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(LIFTBLOCKAGEENDTIME$22, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(LIFTBLOCKAGEENDTIME$22);
                      }
                      target.setStringValue(liftBlockageEndTime);
                    }
                }
                
                /**
                 * Sets (as xml) the "LiftBlockageEndTime" element
                 */
                public void xsetLiftBlockageEndTime(tr.com.mkk.ksp.common.message.v0005.DateTimeType liftBlockageEndTime)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.DateTimeType target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.DateTimeType)get_store().find_element_user(LIFTBLOCKAGEENDTIME$22, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.DateTimeType)get_store().add_element_user(LIFTBLOCKAGEENDTIME$22);
                      }
                      target.set(liftBlockageEndTime);
                    }
                }
            }
            /**
             * An XML CancelDate(@http://ksp.mkk.com.tr/generalassembly/message/generalassembly/v0_005).
             *
             * This is a complex type.
             */
            public static class CancelDateImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.generalassembly.message.generalassembly.v0005.GeneralAssemblyDocument.GeneralAssembly.GeneralAssemblyBody.CancelDate
            {
                private static final long serialVersionUID = 1L;
                
                public CancelDateImpl(org.apache.xmlbeans.SchemaType sType)
                {
                    super(sType);
                }
                
                private static final javax.xml.namespace.QName REFNO$0 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/generalassembly/message/generalassembly/v0_005", "RefNo");
                
                
                /**
                 * Gets the "RefNo" element
                 */
                public java.lang.String getRefNo()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(REFNO$0, 0);
                      if (target == null)
                      {
                        return null;
                      }
                      return target.getStringValue();
                    }
                }
                
                /**
                 * Gets (as xml) the "RefNo" element
                 */
                public tr.com.mkk.ksp.common.message.v0005.GeneralAssemblyReferansNoType xgetRefNo()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.GeneralAssemblyReferansNoType target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.GeneralAssemblyReferansNoType)get_store().find_element_user(REFNO$0, 0);
                      return target;
                    }
                }
                
                /**
                 * Sets the "RefNo" element
                 */
                public void setRefNo(java.lang.String refNo)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(REFNO$0, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(REFNO$0);
                      }
                      target.setStringValue(refNo);
                    }
                }
                
                /**
                 * Sets (as xml) the "RefNo" element
                 */
                public void xsetRefNo(tr.com.mkk.ksp.common.message.v0005.GeneralAssemblyReferansNoType refNo)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.GeneralAssemblyReferansNoType target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.GeneralAssemblyReferansNoType)get_store().find_element_user(REFNO$0, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.GeneralAssemblyReferansNoType)get_store().add_element_user(REFNO$0);
                      }
                      target.set(refNo);
                    }
                }
            }
            /**
             * An XML PutOrCancelBlockage(@http://ksp.mkk.com.tr/generalassembly/message/generalassembly/v0_005).
             *
             * This is a complex type.
             */
            public static class PutOrCancelBlockageImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.generalassembly.message.generalassembly.v0005.GeneralAssemblyDocument.GeneralAssembly.GeneralAssemblyBody.PutOrCancelBlockage
            {
                private static final long serialVersionUID = 1L;
                
                public PutOrCancelBlockageImpl(org.apache.xmlbeans.SchemaType sType)
                {
                    super(sType);
                }
                
                private static final javax.xml.namespace.QName REGISTRYNO$0 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/generalassembly/message/generalassembly/v0_005", "RegistryNo");
                private static final javax.xml.namespace.QName PROCESSTYPE$2 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/generalassembly/message/generalassembly/v0_005", "ProcessType");
                private static final javax.xml.namespace.QName MEMBERCODE$4 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/generalassembly/message/generalassembly/v0_005", "MemberCode");
                private static final javax.xml.namespace.QName MEMBERACCOUNTNO$6 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/generalassembly/message/generalassembly/v0_005", "MemberAccountNo");
                private static final javax.xml.namespace.QName SUBACCOUNTCODE$8 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/generalassembly/message/generalassembly/v0_005", "SubAccountCode");
                private static final javax.xml.namespace.QName ISIN$10 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/generalassembly/message/generalassembly/v0_005", "ISIN");
                private static final javax.xml.namespace.QName SECADDDEF$12 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/generalassembly/message/generalassembly/v0_005", "SecAddDef");
                private static final javax.xml.namespace.QName AMOUNT$14 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/generalassembly/message/generalassembly/v0_005", "Amount");
                
                
                /**
                 * Gets the "RegistryNo" element
                 */
                public java.lang.String getRegistryNo()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(REGISTRYNO$0, 0);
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
                      target = (tr.com.mkk.ksp.common.message.v0005.TakasbankRegisterNumber)get_store().find_element_user(REGISTRYNO$0, 0);
                      return target;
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
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(REGISTRYNO$0, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(REGISTRYNO$0);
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
                      target = (tr.com.mkk.ksp.common.message.v0005.TakasbankRegisterNumber)get_store().find_element_user(REGISTRYNO$0, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.TakasbankRegisterNumber)get_store().add_element_user(REGISTRYNO$0);
                      }
                      target.set(registryNo);
                    }
                }
                
                /**
                 * Gets the "ProcessType" element
                 */
                public java.lang.String getProcessType()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PROCESSTYPE$2, 0);
                      if (target == null)
                      {
                        return null;
                      }
                      return target.getStringValue();
                    }
                }
                
                /**
                 * Gets (as xml) the "ProcessType" element
                 */
                public tr.com.mkk.ksp.common.message.v0005.MessagePurposeCode xgetProcessType()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.MessagePurposeCode target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.MessagePurposeCode)get_store().find_element_user(PROCESSTYPE$2, 0);
                      return target;
                    }
                }
                
                /**
                 * Sets the "ProcessType" element
                 */
                public void setProcessType(java.lang.String processType)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PROCESSTYPE$2, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(PROCESSTYPE$2);
                      }
                      target.setStringValue(processType);
                    }
                }
                
                /**
                 * Sets (as xml) the "ProcessType" element
                 */
                public void xsetProcessType(tr.com.mkk.ksp.common.message.v0005.MessagePurposeCode processType)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.MessagePurposeCode target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.MessagePurposeCode)get_store().find_element_user(PROCESSTYPE$2, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.MessagePurposeCode)get_store().add_element_user(PROCESSTYPE$2);
                      }
                      target.set(processType);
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
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MEMBERCODE$4, 0);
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
                      target = (tr.com.mkk.ksp.common.message.v0005.MemberCode)get_store().find_element_user(MEMBERCODE$4, 0);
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
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MEMBERCODE$4, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(MEMBERCODE$4);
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
                      target = (tr.com.mkk.ksp.common.message.v0005.MemberCode)get_store().find_element_user(MEMBERCODE$4, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.MemberCode)get_store().add_element_user(MEMBERCODE$4);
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
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MEMBERACCOUNTNO$6, 0);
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
                      target = (tr.com.mkk.ksp.common.message.v0005.AccountNumber)get_store().find_element_user(MEMBERACCOUNTNO$6, 0);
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
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MEMBERACCOUNTNO$6, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(MEMBERACCOUNTNO$6);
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
                      target = (tr.com.mkk.ksp.common.message.v0005.AccountNumber)get_store().find_element_user(MEMBERACCOUNTNO$6, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.AccountNumber)get_store().add_element_user(MEMBERACCOUNTNO$6);
                      }
                      target.set(memberAccountNo);
                    }
                }
                
                /**
                 * Gets the "SubAccountCode" element
                 */
                public java.lang.String getSubAccountCode()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SUBACCOUNTCODE$8, 0);
                      if (target == null)
                      {
                        return null;
                      }
                      return target.getStringValue();
                    }
                }
                
                /**
                 * Gets (as xml) the "SubAccountCode" element
                 */
                public tr.com.mkk.ksp.common.message.v0005.SubAccountCode xgetSubAccountCode()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.SubAccountCode target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.SubAccountCode)get_store().find_element_user(SUBACCOUNTCODE$8, 0);
                      return target;
                    }
                }
                
                /**
                 * Sets the "SubAccountCode" element
                 */
                public void setSubAccountCode(java.lang.String subAccountCode)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SUBACCOUNTCODE$8, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(SUBACCOUNTCODE$8);
                      }
                      target.setStringValue(subAccountCode);
                    }
                }
                
                /**
                 * Sets (as xml) the "SubAccountCode" element
                 */
                public void xsetSubAccountCode(tr.com.mkk.ksp.common.message.v0005.SubAccountCode subAccountCode)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.SubAccountCode target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.SubAccountCode)get_store().find_element_user(SUBACCOUNTCODE$8, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.SubAccountCode)get_store().add_element_user(SUBACCOUNTCODE$8);
                      }
                      target.set(subAccountCode);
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
             * An XML NewTransfer(@http://ksp.mkk.com.tr/generalassembly/message/generalassembly/v0_005).
             *
             * This is a complex type.
             */
            public static class NewTransferImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.generalassembly.message.generalassembly.v0005.GeneralAssemblyDocument.GeneralAssembly.GeneralAssemblyBody.NewTransfer
            {
                private static final long serialVersionUID = 1L;
                
                public NewTransferImpl(org.apache.xmlbeans.SchemaType sType)
                {
                    super(sType);
                }
                
                private static final javax.xml.namespace.QName INSTCODE$0 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/generalassembly/message/generalassembly/v0_005", "InstCode");
                private static final javax.xml.namespace.QName ISIN$2 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/generalassembly/message/generalassembly/v0_005", "ISIN");
                private static final javax.xml.namespace.QName SECADDDEF$4 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/generalassembly/message/generalassembly/v0_005", "SecAddDef");
                private static final javax.xml.namespace.QName INVSREGNO$6 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/generalassembly/message/generalassembly/v0_005", "InvsRegNo");
                private static final javax.xml.namespace.QName INVSACCNO$8 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/generalassembly/message/generalassembly/v0_005", "InvsAccNo");
                private static final javax.xml.namespace.QName RCVINVSNAME$10 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/generalassembly/message/generalassembly/v0_005", "RcvInvsName");
                private static final javax.xml.namespace.QName RCVINVSSURNAME$12 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/generalassembly/message/generalassembly/v0_005", "RcvInvsSurname");
                private static final javax.xml.namespace.QName RCVINVSTITLE$14 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/generalassembly/message/generalassembly/v0_005", "RcvInvsTitle");
                private static final javax.xml.namespace.QName INVSSUBACCNO$16 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/generalassembly/message/generalassembly/v0_005", "InvsSubAccNo");
                
                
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
                 * Gets the "InvsRegNo" element
                 */
                public java.lang.String getInvsRegNo()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(INVSREGNO$6, 0);
                      if (target == null)
                      {
                        return null;
                      }
                      return target.getStringValue();
                    }
                }
                
                /**
                 * Gets (as xml) the "InvsRegNo" element
                 */
                public tr.com.mkk.ksp.common.message.v0005.TakasbankRegisterNumber xgetInvsRegNo()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.TakasbankRegisterNumber target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.TakasbankRegisterNumber)get_store().find_element_user(INVSREGNO$6, 0);
                      return target;
                    }
                }
                
                /**
                 * Sets the "InvsRegNo" element
                 */
                public void setInvsRegNo(java.lang.String invsRegNo)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(INVSREGNO$6, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(INVSREGNO$6);
                      }
                      target.setStringValue(invsRegNo);
                    }
                }
                
                /**
                 * Sets (as xml) the "InvsRegNo" element
                 */
                public void xsetInvsRegNo(tr.com.mkk.ksp.common.message.v0005.TakasbankRegisterNumber invsRegNo)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.TakasbankRegisterNumber target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.TakasbankRegisterNumber)get_store().find_element_user(INVSREGNO$6, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.TakasbankRegisterNumber)get_store().add_element_user(INVSREGNO$6);
                      }
                      target.set(invsRegNo);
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
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(INVSACCNO$8, 0);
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
                      target = (tr.com.mkk.ksp.common.message.v0005.AccountNumber)get_store().find_element_user(INVSACCNO$8, 0);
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
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(INVSACCNO$8, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(INVSACCNO$8);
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
                      target = (tr.com.mkk.ksp.common.message.v0005.AccountNumber)get_store().find_element_user(INVSACCNO$8, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.AccountNumber)get_store().add_element_user(INVSACCNO$8);
                      }
                      target.set(invsAccNo);
                    }
                }
                
                /**
                 * Gets the "RcvInvsName" element
                 */
                public java.lang.String getRcvInvsName()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(RCVINVSNAME$10, 0);
                      if (target == null)
                      {
                        return null;
                      }
                      return target.getStringValue();
                    }
                }
                
                /**
                 * Gets (as xml) the "RcvInvsName" element
                 */
                public tr.com.mkk.ksp.common.message.v0005.InvestorName xgetRcvInvsName()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.InvestorName target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.InvestorName)get_store().find_element_user(RCVINVSNAME$10, 0);
                      return target;
                    }
                }
                
                /**
                 * True if has "RcvInvsName" element
                 */
                public boolean isSetRcvInvsName()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      return get_store().count_elements(RCVINVSNAME$10) != 0;
                    }
                }
                
                /**
                 * Sets the "RcvInvsName" element
                 */
                public void setRcvInvsName(java.lang.String rcvInvsName)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(RCVINVSNAME$10, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(RCVINVSNAME$10);
                      }
                      target.setStringValue(rcvInvsName);
                    }
                }
                
                /**
                 * Sets (as xml) the "RcvInvsName" element
                 */
                public void xsetRcvInvsName(tr.com.mkk.ksp.common.message.v0005.InvestorName rcvInvsName)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.InvestorName target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.InvestorName)get_store().find_element_user(RCVINVSNAME$10, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.InvestorName)get_store().add_element_user(RCVINVSNAME$10);
                      }
                      target.set(rcvInvsName);
                    }
                }
                
                /**
                 * Unsets the "RcvInvsName" element
                 */
                public void unsetRcvInvsName()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      get_store().remove_element(RCVINVSNAME$10, 0);
                    }
                }
                
                /**
                 * Gets the "RcvInvsSurname" element
                 */
                public java.lang.String getRcvInvsSurname()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(RCVINVSSURNAME$12, 0);
                      if (target == null)
                      {
                        return null;
                      }
                      return target.getStringValue();
                    }
                }
                
                /**
                 * Gets (as xml) the "RcvInvsSurname" element
                 */
                public tr.com.mkk.ksp.common.message.v0005.InvestorName xgetRcvInvsSurname()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.InvestorName target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.InvestorName)get_store().find_element_user(RCVINVSSURNAME$12, 0);
                      return target;
                    }
                }
                
                /**
                 * True if has "RcvInvsSurname" element
                 */
                public boolean isSetRcvInvsSurname()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      return get_store().count_elements(RCVINVSSURNAME$12) != 0;
                    }
                }
                
                /**
                 * Sets the "RcvInvsSurname" element
                 */
                public void setRcvInvsSurname(java.lang.String rcvInvsSurname)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(RCVINVSSURNAME$12, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(RCVINVSSURNAME$12);
                      }
                      target.setStringValue(rcvInvsSurname);
                    }
                }
                
                /**
                 * Sets (as xml) the "RcvInvsSurname" element
                 */
                public void xsetRcvInvsSurname(tr.com.mkk.ksp.common.message.v0005.InvestorName rcvInvsSurname)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.InvestorName target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.InvestorName)get_store().find_element_user(RCVINVSSURNAME$12, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.InvestorName)get_store().add_element_user(RCVINVSSURNAME$12);
                      }
                      target.set(rcvInvsSurname);
                    }
                }
                
                /**
                 * Unsets the "RcvInvsSurname" element
                 */
                public void unsetRcvInvsSurname()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      get_store().remove_element(RCVINVSSURNAME$12, 0);
                    }
                }
                
                /**
                 * Gets the "RcvInvsTitle" element
                 */
                public java.lang.String getRcvInvsTitle()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(RCVINVSTITLE$14, 0);
                      if (target == null)
                      {
                        return null;
                      }
                      return target.getStringValue();
                    }
                }
                
                /**
                 * Gets (as xml) the "RcvInvsTitle" element
                 */
                public tr.com.mkk.ksp.common.message.v0005.InvestorTitle xgetRcvInvsTitle()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.InvestorTitle target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.InvestorTitle)get_store().find_element_user(RCVINVSTITLE$14, 0);
                      return target;
                    }
                }
                
                /**
                 * True if has "RcvInvsTitle" element
                 */
                public boolean isSetRcvInvsTitle()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      return get_store().count_elements(RCVINVSTITLE$14) != 0;
                    }
                }
                
                /**
                 * Sets the "RcvInvsTitle" element
                 */
                public void setRcvInvsTitle(java.lang.String rcvInvsTitle)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(RCVINVSTITLE$14, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(RCVINVSTITLE$14);
                      }
                      target.setStringValue(rcvInvsTitle);
                    }
                }
                
                /**
                 * Sets (as xml) the "RcvInvsTitle" element
                 */
                public void xsetRcvInvsTitle(tr.com.mkk.ksp.common.message.v0005.InvestorTitle rcvInvsTitle)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.InvestorTitle target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.InvestorTitle)get_store().find_element_user(RCVINVSTITLE$14, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.InvestorTitle)get_store().add_element_user(RCVINVSTITLE$14);
                      }
                      target.set(rcvInvsTitle);
                    }
                }
                
                /**
                 * Unsets the "RcvInvsTitle" element
                 */
                public void unsetRcvInvsTitle()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      get_store().remove_element(RCVINVSTITLE$14, 0);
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
            }
            /**
             * An XML CancelTransfer(@http://ksp.mkk.com.tr/generalassembly/message/generalassembly/v0_005).
             *
             * This is a complex type.
             */
            public static class CancelTransferImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.generalassembly.message.generalassembly.v0005.GeneralAssemblyDocument.GeneralAssembly.GeneralAssemblyBody.CancelTransfer
            {
                private static final long serialVersionUID = 1L;
                
                public CancelTransferImpl(org.apache.xmlbeans.SchemaType sType)
                {
                    super(sType);
                }
                
                private static final javax.xml.namespace.QName REFNO$0 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/generalassembly/message/generalassembly/v0_005", "RefNo");
                
                
                /**
                 * Gets the "RefNo" element
                 */
                public java.lang.String getRefNo()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(REFNO$0, 0);
                      if (target == null)
                      {
                        return null;
                      }
                      return target.getStringValue();
                    }
                }
                
                /**
                 * Gets (as xml) the "RefNo" element
                 */
                public tr.com.mkk.ksp.common.message.v0005.GeneralAssemblyReferansNoType xgetRefNo()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.GeneralAssemblyReferansNoType target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.GeneralAssemblyReferansNoType)get_store().find_element_user(REFNO$0, 0);
                      return target;
                    }
                }
                
                /**
                 * Sets the "RefNo" element
                 */
                public void setRefNo(java.lang.String refNo)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(REFNO$0, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(REFNO$0);
                      }
                      target.setStringValue(refNo);
                    }
                }
                
                /**
                 * Sets (as xml) the "RefNo" element
                 */
                public void xsetRefNo(tr.com.mkk.ksp.common.message.v0005.GeneralAssemblyReferansNoType refNo)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.GeneralAssemblyReferansNoType target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.GeneralAssemblyReferansNoType)get_store().find_element_user(REFNO$0, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.GeneralAssemblyReferansNoType)get_store().add_element_user(REFNO$0);
                      }
                      target.set(refNo);
                    }
                }
            }
            /**
             * An XML GetInfo(@http://ksp.mkk.com.tr/generalassembly/message/generalassembly/v0_005).
             *
             * This is a complex type.
             */
            public static class GetInfoImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.generalassembly.message.generalassembly.v0005.GeneralAssemblyDocument.GeneralAssembly.GeneralAssemblyBody.GetInfo
            {
                private static final long serialVersionUID = 1L;
                
                public GetInfoImpl(org.apache.xmlbeans.SchemaType sType)
                {
                    super(sType);
                }
                
                private static final javax.xml.namespace.QName ISIN$0 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/generalassembly/message/generalassembly/v0_005", "ISIN");
                
                
                /**
                 * Gets the "ISIN" element
                 */
                public java.lang.String getISIN()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ISIN$0, 0);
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
                      target = (tr.com.mkk.ksp.common.message.v0005.ISIN)get_store().find_element_user(ISIN$0, 0);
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
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ISIN$0, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ISIN$0);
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
                      target = (tr.com.mkk.ksp.common.message.v0005.ISIN)get_store().find_element_user(ISIN$0, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.ISIN)get_store().add_element_user(ISIN$0);
                      }
                      target.set(isin);
                    }
                }
            }
        }
    }
}
