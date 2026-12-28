/*
 * An XML document type.
 * Localname: Notification
 * Namespace: http://ksp.mkk.com.tr/notification/message/webservice/v0_001
 * Java type: tr.com.mkk.ksp.notification.message.webservice.v0001.NotificationDocument
 *
 * Automatically generated - do not modify.
 */
package tr.com.mkk.ksp.notification.message.webservice.v0001.impl;
/**
 * A document containing one Notification(@http://ksp.mkk.com.tr/notification/message/webservice/v0_001) element.
 *
 * This is a complex type.
 */
public class NotificationDocumentImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.notification.message.webservice.v0001.NotificationDocument
{
    private static final long serialVersionUID = 1L;
    
    public NotificationDocumentImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName NOTIFICATION$0 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/notification/message/webservice/v0_001", "Notification");
    
    
    /**
     * Gets the "Notification" element
     */
    public tr.com.mkk.ksp.notification.message.webservice.v0001.NotificationDocument.Notification getNotification()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.webservice.v0001.NotificationDocument.Notification target = null;
            target = (tr.com.mkk.ksp.notification.message.webservice.v0001.NotificationDocument.Notification)get_store().find_element_user(NOTIFICATION$0, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * Sets the "Notification" element
     */
    public void setNotification(tr.com.mkk.ksp.notification.message.webservice.v0001.NotificationDocument.Notification notification)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.webservice.v0001.NotificationDocument.Notification target = null;
            target = (tr.com.mkk.ksp.notification.message.webservice.v0001.NotificationDocument.Notification)get_store().find_element_user(NOTIFICATION$0, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.notification.message.webservice.v0001.NotificationDocument.Notification)get_store().add_element_user(NOTIFICATION$0);
            }
            target.set(notification);
        }
    }
    
    /**
     * Appends and returns a new empty "Notification" element
     */
    public tr.com.mkk.ksp.notification.message.webservice.v0001.NotificationDocument.Notification addNewNotification()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.webservice.v0001.NotificationDocument.Notification target = null;
            target = (tr.com.mkk.ksp.notification.message.webservice.v0001.NotificationDocument.Notification)get_store().add_element_user(NOTIFICATION$0);
            return target;
        }
    }
    /**
     * An XML Notification(@http://ksp.mkk.com.tr/notification/message/webservice/v0_001).
     *
     * This is a complex type.
     */
    public static class NotificationImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.notification.message.webservice.v0001.NotificationDocument.Notification
    {
        private static final long serialVersionUID = 1L;
        
        public NotificationImpl(org.apache.xmlbeans.SchemaType sType)
        {
            super(sType);
        }
        
        private static final javax.xml.namespace.QName OPERATIONS$0 = 
            new javax.xml.namespace.QName("http://ksp.mkk.com.tr/notification/message/webservice/v0_001", "Operations");
        
        
        /**
         * Gets the "Operations" element
         */
        public tr.com.mkk.ksp.notification.message.webservice.v0001.NotificationDocument.Notification.Operations getOperations()
        {
            synchronized (monitor())
            {
                check_orphaned();
                tr.com.mkk.ksp.notification.message.webservice.v0001.NotificationDocument.Notification.Operations target = null;
                target = (tr.com.mkk.ksp.notification.message.webservice.v0001.NotificationDocument.Notification.Operations)get_store().find_element_user(OPERATIONS$0, 0);
                if (target == null)
                {
                    return null;
                }
                return target;
            }
        }
        
        /**
         * Sets the "Operations" element
         */
        public void setOperations(tr.com.mkk.ksp.notification.message.webservice.v0001.NotificationDocument.Notification.Operations operations)
        {
            synchronized (monitor())
            {
                check_orphaned();
                tr.com.mkk.ksp.notification.message.webservice.v0001.NotificationDocument.Notification.Operations target = null;
                target = (tr.com.mkk.ksp.notification.message.webservice.v0001.NotificationDocument.Notification.Operations)get_store().find_element_user(OPERATIONS$0, 0);
                if (target == null)
                {
                    target = (tr.com.mkk.ksp.notification.message.webservice.v0001.NotificationDocument.Notification.Operations)get_store().add_element_user(OPERATIONS$0);
                }
                target.set(operations);
            }
        }
        
        /**
         * Appends and returns a new empty "Operations" element
         */
        public tr.com.mkk.ksp.notification.message.webservice.v0001.NotificationDocument.Notification.Operations addNewOperations()
        {
            synchronized (monitor())
            {
                check_orphaned();
                tr.com.mkk.ksp.notification.message.webservice.v0001.NotificationDocument.Notification.Operations target = null;
                target = (tr.com.mkk.ksp.notification.message.webservice.v0001.NotificationDocument.Notification.Operations)get_store().add_element_user(OPERATIONS$0);
                return target;
            }
        }
        /**
         * An XML Operations(@http://ksp.mkk.com.tr/notification/message/webservice/v0_001).
         *
         * This is a complex type.
         */
        public static class OperationsImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.notification.message.webservice.v0001.NotificationDocument.Notification.Operations
        {
            private static final long serialVersionUID = 1L;
            
            public OperationsImpl(org.apache.xmlbeans.SchemaType sType)
            {
                super(sType);
            }
            
            private static final javax.xml.namespace.QName GETPROCESSTYPES$0 = 
                new javax.xml.namespace.QName("http://ksp.mkk.com.tr/notification/message/webservice/v0_001", "GetProcessTypes");
            private static final javax.xml.namespace.QName GETPROCESSESOFPROCESSTYPE$2 = 
                new javax.xml.namespace.QName("http://ksp.mkk.com.tr/notification/message/webservice/v0_001", "GetProcessesOfProcessType");
            private static final javax.xml.namespace.QName CREATEINVPREFERENCES$4 = 
                new javax.xml.namespace.QName("http://ksp.mkk.com.tr/notification/message/webservice/v0_001", "CreateInvPreferences");
            private static final javax.xml.namespace.QName LISTINVPREFERENCES$6 = 
                new javax.xml.namespace.QName("http://ksp.mkk.com.tr/notification/message/webservice/v0_001", "ListInvPreferences");
            private static final javax.xml.namespace.QName CANCELINVPREFERENCE$8 = 
                new javax.xml.namespace.QName("http://ksp.mkk.com.tr/notification/message/webservice/v0_001", "CancelInvPreference");
            
            
            /**
             * Gets the "GetProcessTypes" element
             */
            public tr.com.mkk.ksp.notification.message.webservice.v0001.NotificationDocument.Notification.Operations.GetProcessTypes getGetProcessTypes()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.notification.message.webservice.v0001.NotificationDocument.Notification.Operations.GetProcessTypes target = null;
                    target = (tr.com.mkk.ksp.notification.message.webservice.v0001.NotificationDocument.Notification.Operations.GetProcessTypes)get_store().find_element_user(GETPROCESSTYPES$0, 0);
                    if (target == null)
                    {
                      return null;
                    }
                    return target;
                }
            }
            
            /**
             * True if has "GetProcessTypes" element
             */
            public boolean isSetGetProcessTypes()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    return get_store().count_elements(GETPROCESSTYPES$0) != 0;
                }
            }
            
            /**
             * Sets the "GetProcessTypes" element
             */
            public void setGetProcessTypes(tr.com.mkk.ksp.notification.message.webservice.v0001.NotificationDocument.Notification.Operations.GetProcessTypes getProcessTypes)
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.notification.message.webservice.v0001.NotificationDocument.Notification.Operations.GetProcessTypes target = null;
                    target = (tr.com.mkk.ksp.notification.message.webservice.v0001.NotificationDocument.Notification.Operations.GetProcessTypes)get_store().find_element_user(GETPROCESSTYPES$0, 0);
                    if (target == null)
                    {
                      target = (tr.com.mkk.ksp.notification.message.webservice.v0001.NotificationDocument.Notification.Operations.GetProcessTypes)get_store().add_element_user(GETPROCESSTYPES$0);
                    }
                    target.set(getProcessTypes);
                }
            }
            
            /**
             * Appends and returns a new empty "GetProcessTypes" element
             */
            public tr.com.mkk.ksp.notification.message.webservice.v0001.NotificationDocument.Notification.Operations.GetProcessTypes addNewGetProcessTypes()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.notification.message.webservice.v0001.NotificationDocument.Notification.Operations.GetProcessTypes target = null;
                    target = (tr.com.mkk.ksp.notification.message.webservice.v0001.NotificationDocument.Notification.Operations.GetProcessTypes)get_store().add_element_user(GETPROCESSTYPES$0);
                    return target;
                }
            }
            
            /**
             * Unsets the "GetProcessTypes" element
             */
            public void unsetGetProcessTypes()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    get_store().remove_element(GETPROCESSTYPES$0, 0);
                }
            }
            
            /**
             * Gets the "GetProcessesOfProcessType" element
             */
            public tr.com.mkk.ksp.notification.message.webservice.v0001.NotificationDocument.Notification.Operations.GetProcessesOfProcessType getGetProcessesOfProcessType()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.notification.message.webservice.v0001.NotificationDocument.Notification.Operations.GetProcessesOfProcessType target = null;
                    target = (tr.com.mkk.ksp.notification.message.webservice.v0001.NotificationDocument.Notification.Operations.GetProcessesOfProcessType)get_store().find_element_user(GETPROCESSESOFPROCESSTYPE$2, 0);
                    if (target == null)
                    {
                      return null;
                    }
                    return target;
                }
            }
            
            /**
             * True if has "GetProcessesOfProcessType" element
             */
            public boolean isSetGetProcessesOfProcessType()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    return get_store().count_elements(GETPROCESSESOFPROCESSTYPE$2) != 0;
                }
            }
            
            /**
             * Sets the "GetProcessesOfProcessType" element
             */
            public void setGetProcessesOfProcessType(tr.com.mkk.ksp.notification.message.webservice.v0001.NotificationDocument.Notification.Operations.GetProcessesOfProcessType getProcessesOfProcessType)
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.notification.message.webservice.v0001.NotificationDocument.Notification.Operations.GetProcessesOfProcessType target = null;
                    target = (tr.com.mkk.ksp.notification.message.webservice.v0001.NotificationDocument.Notification.Operations.GetProcessesOfProcessType)get_store().find_element_user(GETPROCESSESOFPROCESSTYPE$2, 0);
                    if (target == null)
                    {
                      target = (tr.com.mkk.ksp.notification.message.webservice.v0001.NotificationDocument.Notification.Operations.GetProcessesOfProcessType)get_store().add_element_user(GETPROCESSESOFPROCESSTYPE$2);
                    }
                    target.set(getProcessesOfProcessType);
                }
            }
            
            /**
             * Appends and returns a new empty "GetProcessesOfProcessType" element
             */
            public tr.com.mkk.ksp.notification.message.webservice.v0001.NotificationDocument.Notification.Operations.GetProcessesOfProcessType addNewGetProcessesOfProcessType()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.notification.message.webservice.v0001.NotificationDocument.Notification.Operations.GetProcessesOfProcessType target = null;
                    target = (tr.com.mkk.ksp.notification.message.webservice.v0001.NotificationDocument.Notification.Operations.GetProcessesOfProcessType)get_store().add_element_user(GETPROCESSESOFPROCESSTYPE$2);
                    return target;
                }
            }
            
            /**
             * Unsets the "GetProcessesOfProcessType" element
             */
            public void unsetGetProcessesOfProcessType()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    get_store().remove_element(GETPROCESSESOFPROCESSTYPE$2, 0);
                }
            }
            
            /**
             * Gets array of all "CreateInvPreferences" elements
             */
            public tr.com.mkk.ksp.notification.message.webservice.v0001.NotificationDocument.Notification.Operations.CreateInvPreferences[] getCreateInvPreferencesArray()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    java.util.List targetList = new java.util.ArrayList();
                    get_store().find_all_element_users(CREATEINVPREFERENCES$4, targetList);
                    tr.com.mkk.ksp.notification.message.webservice.v0001.NotificationDocument.Notification.Operations.CreateInvPreferences[] result = new tr.com.mkk.ksp.notification.message.webservice.v0001.NotificationDocument.Notification.Operations.CreateInvPreferences[targetList.size()];
                    targetList.toArray(result);
                    return result;
                }
            }
            
            /**
             * Gets ith "CreateInvPreferences" element
             */
            public tr.com.mkk.ksp.notification.message.webservice.v0001.NotificationDocument.Notification.Operations.CreateInvPreferences getCreateInvPreferencesArray(int i)
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.notification.message.webservice.v0001.NotificationDocument.Notification.Operations.CreateInvPreferences target = null;
                    target = (tr.com.mkk.ksp.notification.message.webservice.v0001.NotificationDocument.Notification.Operations.CreateInvPreferences)get_store().find_element_user(CREATEINVPREFERENCES$4, i);
                    if (target == null)
                    {
                      throw new IndexOutOfBoundsException();
                    }
                    return target;
                }
            }
            
            /**
             * Returns number of "CreateInvPreferences" element
             */
            public int sizeOfCreateInvPreferencesArray()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    return get_store().count_elements(CREATEINVPREFERENCES$4);
                }
            }
            
            /**
             * Sets array of all "CreateInvPreferences" element
             */
            public void setCreateInvPreferencesArray(tr.com.mkk.ksp.notification.message.webservice.v0001.NotificationDocument.Notification.Operations.CreateInvPreferences[] createInvPreferencesArray)
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    arraySetterHelper(createInvPreferencesArray, CREATEINVPREFERENCES$4);
                }
            }
            
            /**
             * Sets ith "CreateInvPreferences" element
             */
            public void setCreateInvPreferencesArray(int i, tr.com.mkk.ksp.notification.message.webservice.v0001.NotificationDocument.Notification.Operations.CreateInvPreferences createInvPreferences)
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.notification.message.webservice.v0001.NotificationDocument.Notification.Operations.CreateInvPreferences target = null;
                    target = (tr.com.mkk.ksp.notification.message.webservice.v0001.NotificationDocument.Notification.Operations.CreateInvPreferences)get_store().find_element_user(CREATEINVPREFERENCES$4, i);
                    if (target == null)
                    {
                      throw new IndexOutOfBoundsException();
                    }
                    target.set(createInvPreferences);
                }
            }
            
            /**
             * Inserts and returns a new empty value (as xml) as the ith "CreateInvPreferences" element
             */
            public tr.com.mkk.ksp.notification.message.webservice.v0001.NotificationDocument.Notification.Operations.CreateInvPreferences insertNewCreateInvPreferences(int i)
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.notification.message.webservice.v0001.NotificationDocument.Notification.Operations.CreateInvPreferences target = null;
                    target = (tr.com.mkk.ksp.notification.message.webservice.v0001.NotificationDocument.Notification.Operations.CreateInvPreferences)get_store().insert_element_user(CREATEINVPREFERENCES$4, i);
                    return target;
                }
            }
            
            /**
             * Appends and returns a new empty value (as xml) as the last "CreateInvPreferences" element
             */
            public tr.com.mkk.ksp.notification.message.webservice.v0001.NotificationDocument.Notification.Operations.CreateInvPreferences addNewCreateInvPreferences()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.notification.message.webservice.v0001.NotificationDocument.Notification.Operations.CreateInvPreferences target = null;
                    target = (tr.com.mkk.ksp.notification.message.webservice.v0001.NotificationDocument.Notification.Operations.CreateInvPreferences)get_store().add_element_user(CREATEINVPREFERENCES$4);
                    return target;
                }
            }
            
            /**
             * Removes the ith "CreateInvPreferences" element
             */
            public void removeCreateInvPreferences(int i)
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    get_store().remove_element(CREATEINVPREFERENCES$4, i);
                }
            }
            
            /**
             * Gets the "ListInvPreferences" element
             */
            public tr.com.mkk.ksp.notification.message.webservice.v0001.NotificationDocument.Notification.Operations.ListInvPreferences getListInvPreferences()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.notification.message.webservice.v0001.NotificationDocument.Notification.Operations.ListInvPreferences target = null;
                    target = (tr.com.mkk.ksp.notification.message.webservice.v0001.NotificationDocument.Notification.Operations.ListInvPreferences)get_store().find_element_user(LISTINVPREFERENCES$6, 0);
                    if (target == null)
                    {
                      return null;
                    }
                    return target;
                }
            }
            
            /**
             * True if has "ListInvPreferences" element
             */
            public boolean isSetListInvPreferences()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    return get_store().count_elements(LISTINVPREFERENCES$6) != 0;
                }
            }
            
            /**
             * Sets the "ListInvPreferences" element
             */
            public void setListInvPreferences(tr.com.mkk.ksp.notification.message.webservice.v0001.NotificationDocument.Notification.Operations.ListInvPreferences listInvPreferences)
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.notification.message.webservice.v0001.NotificationDocument.Notification.Operations.ListInvPreferences target = null;
                    target = (tr.com.mkk.ksp.notification.message.webservice.v0001.NotificationDocument.Notification.Operations.ListInvPreferences)get_store().find_element_user(LISTINVPREFERENCES$6, 0);
                    if (target == null)
                    {
                      target = (tr.com.mkk.ksp.notification.message.webservice.v0001.NotificationDocument.Notification.Operations.ListInvPreferences)get_store().add_element_user(LISTINVPREFERENCES$6);
                    }
                    target.set(listInvPreferences);
                }
            }
            
            /**
             * Appends and returns a new empty "ListInvPreferences" element
             */
            public tr.com.mkk.ksp.notification.message.webservice.v0001.NotificationDocument.Notification.Operations.ListInvPreferences addNewListInvPreferences()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.notification.message.webservice.v0001.NotificationDocument.Notification.Operations.ListInvPreferences target = null;
                    target = (tr.com.mkk.ksp.notification.message.webservice.v0001.NotificationDocument.Notification.Operations.ListInvPreferences)get_store().add_element_user(LISTINVPREFERENCES$6);
                    return target;
                }
            }
            
            /**
             * Unsets the "ListInvPreferences" element
             */
            public void unsetListInvPreferences()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    get_store().remove_element(LISTINVPREFERENCES$6, 0);
                }
            }
            
            /**
             * Gets the "CancelInvPreference" element
             */
            public tr.com.mkk.ksp.notification.message.webservice.v0001.NotificationDocument.Notification.Operations.CancelInvPreference getCancelInvPreference()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.notification.message.webservice.v0001.NotificationDocument.Notification.Operations.CancelInvPreference target = null;
                    target = (tr.com.mkk.ksp.notification.message.webservice.v0001.NotificationDocument.Notification.Operations.CancelInvPreference)get_store().find_element_user(CANCELINVPREFERENCE$8, 0);
                    if (target == null)
                    {
                      return null;
                    }
                    return target;
                }
            }
            
            /**
             * True if has "CancelInvPreference" element
             */
            public boolean isSetCancelInvPreference()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    return get_store().count_elements(CANCELINVPREFERENCE$8) != 0;
                }
            }
            
            /**
             * Sets the "CancelInvPreference" element
             */
            public void setCancelInvPreference(tr.com.mkk.ksp.notification.message.webservice.v0001.NotificationDocument.Notification.Operations.CancelInvPreference cancelInvPreference)
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.notification.message.webservice.v0001.NotificationDocument.Notification.Operations.CancelInvPreference target = null;
                    target = (tr.com.mkk.ksp.notification.message.webservice.v0001.NotificationDocument.Notification.Operations.CancelInvPreference)get_store().find_element_user(CANCELINVPREFERENCE$8, 0);
                    if (target == null)
                    {
                      target = (tr.com.mkk.ksp.notification.message.webservice.v0001.NotificationDocument.Notification.Operations.CancelInvPreference)get_store().add_element_user(CANCELINVPREFERENCE$8);
                    }
                    target.set(cancelInvPreference);
                }
            }
            
            /**
             * Appends and returns a new empty "CancelInvPreference" element
             */
            public tr.com.mkk.ksp.notification.message.webservice.v0001.NotificationDocument.Notification.Operations.CancelInvPreference addNewCancelInvPreference()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.notification.message.webservice.v0001.NotificationDocument.Notification.Operations.CancelInvPreference target = null;
                    target = (tr.com.mkk.ksp.notification.message.webservice.v0001.NotificationDocument.Notification.Operations.CancelInvPreference)get_store().add_element_user(CANCELINVPREFERENCE$8);
                    return target;
                }
            }
            
            /**
             * Unsets the "CancelInvPreference" element
             */
            public void unsetCancelInvPreference()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    get_store().remove_element(CANCELINVPREFERENCE$8, 0);
                }
            }
            /**
             * An XML GetProcessTypes(@http://ksp.mkk.com.tr/notification/message/webservice/v0_001).
             *
             * This is a complex type.
             */
            public static class GetProcessTypesImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.notification.message.webservice.v0001.NotificationDocument.Notification.Operations.GetProcessTypes
            {
                private static final long serialVersionUID = 1L;
                
                public GetProcessTypesImpl(org.apache.xmlbeans.SchemaType sType)
                {
                    super(sType);
                }
                
                
            }
            /**
             * An XML GetProcessesOfProcessType(@http://ksp.mkk.com.tr/notification/message/webservice/v0_001).
             *
             * This is a complex type.
             */
            public static class GetProcessesOfProcessTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.notification.message.webservice.v0001.NotificationDocument.Notification.Operations.GetProcessesOfProcessType
            {
                private static final long serialVersionUID = 1L;
                
                public GetProcessesOfProcessTypeImpl(org.apache.xmlbeans.SchemaType sType)
                {
                    super(sType);
                }
                
                private static final javax.xml.namespace.QName PROCESSTYPECODE$0 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/notification/message/webservice/v0_001", "ProcessTypeCode");
                
                
                /**
                 * Gets the "ProcessTypeCode" element
                 */
                public java.lang.String getProcessTypeCode()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PROCESSTYPECODE$0, 0);
                      if (target == null)
                      {
                        return null;
                      }
                      return target.getStringValue();
                    }
                }
                
                /**
                 * Gets (as xml) the "ProcessTypeCode" element
                 */
                public org.apache.xmlbeans.XmlString xgetProcessTypeCode()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.XmlString target = null;
                      target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(PROCESSTYPECODE$0, 0);
                      return target;
                    }
                }
                
                /**
                 * Sets the "ProcessTypeCode" element
                 */
                public void setProcessTypeCode(java.lang.String processTypeCode)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PROCESSTYPECODE$0, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(PROCESSTYPECODE$0);
                      }
                      target.setStringValue(processTypeCode);
                    }
                }
                
                /**
                 * Sets (as xml) the "ProcessTypeCode" element
                 */
                public void xsetProcessTypeCode(org.apache.xmlbeans.XmlString processTypeCode)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.XmlString target = null;
                      target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(PROCESSTYPECODE$0, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(PROCESSTYPECODE$0);
                      }
                      target.set(processTypeCode);
                    }
                }
            }
            /**
             * An XML CreateInvPreferences(@http://ksp.mkk.com.tr/notification/message/webservice/v0_001).
             *
             * This is a complex type.
             */
            public static class CreateInvPreferencesImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.notification.message.webservice.v0001.NotificationDocument.Notification.Operations.CreateInvPreferences
            {
                private static final long serialVersionUID = 1L;
                
                public CreateInvPreferencesImpl(org.apache.xmlbeans.SchemaType sType)
                {
                    super(sType);
                }
                
                private static final javax.xml.namespace.QName REGISTRYNO$0 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/notification/message/webservice/v0_001", "RegistryNo");
                private static final javax.xml.namespace.QName LANGUAGECODE$2 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/notification/message/webservice/v0_001", "LanguageCode");
                private static final javax.xml.namespace.QName PERIOD$4 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/notification/message/webservice/v0_001", "Period");
                private static final javax.xml.namespace.QName TRANSFERLIMIT$6 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/notification/message/webservice/v0_001", "TransferLimit");
                private static final javax.xml.namespace.QName CHANNEL$8 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/notification/message/webservice/v0_001", "Channel");
                private static final javax.xml.namespace.QName CHOICETYPE$10 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/notification/message/webservice/v0_001", "ChoiceType");
                private static final javax.xml.namespace.QName CHOICECODE$12 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/notification/message/webservice/v0_001", "ChoiceCode");
                
                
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
                 * Gets the "LanguageCode" element
                 */
                public java.lang.String getLanguageCode()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(LANGUAGECODE$2, 0);
                      if (target == null)
                      {
                        return null;
                      }
                      return target.getStringValue();
                    }
                }
                
                /**
                 * Gets (as xml) the "LanguageCode" element
                 */
                public org.apache.xmlbeans.XmlString xgetLanguageCode()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.XmlString target = null;
                      target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(LANGUAGECODE$2, 0);
                      return target;
                    }
                }
                
                /**
                 * Sets the "LanguageCode" element
                 */
                public void setLanguageCode(java.lang.String languageCode)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(LANGUAGECODE$2, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(LANGUAGECODE$2);
                      }
                      target.setStringValue(languageCode);
                    }
                }
                
                /**
                 * Sets (as xml) the "LanguageCode" element
                 */
                public void xsetLanguageCode(org.apache.xmlbeans.XmlString languageCode)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.XmlString target = null;
                      target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(LANGUAGECODE$2, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(LANGUAGECODE$2);
                      }
                      target.set(languageCode);
                    }
                }
                
                /**
                 * Gets the "Period" element
                 */
                public java.lang.String getPeriod()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PERIOD$4, 0);
                      if (target == null)
                      {
                        return null;
                      }
                      return target.getStringValue();
                    }
                }
                
                /**
                 * Gets (as xml) the "Period" element
                 */
                public org.apache.xmlbeans.XmlString xgetPeriod()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.XmlString target = null;
                      target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(PERIOD$4, 0);
                      return target;
                    }
                }
                
                /**
                 * Sets the "Period" element
                 */
                public void setPeriod(java.lang.String period)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PERIOD$4, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(PERIOD$4);
                      }
                      target.setStringValue(period);
                    }
                }
                
                /**
                 * Sets (as xml) the "Period" element
                 */
                public void xsetPeriod(org.apache.xmlbeans.XmlString period)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.XmlString target = null;
                      target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(PERIOD$4, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(PERIOD$4);
                      }
                      target.set(period);
                    }
                }
                
                /**
                 * Gets the "TransferLimit" element
                 */
                public java.math.BigDecimal getTransferLimit()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TRANSFERLIMIT$6, 0);
                      if (target == null)
                      {
                        return null;
                      }
                      return target.getBigDecimalValue();
                    }
                }
                
                /**
                 * Gets (as xml) the "TransferLimit" element
                 */
                public tr.com.mkk.ksp.common.message.v0005.AmountType xgetTransferLimit()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.AmountType target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.AmountType)get_store().find_element_user(TRANSFERLIMIT$6, 0);
                      return target;
                    }
                }
                
                /**
                 * True if has "TransferLimit" element
                 */
                public boolean isSetTransferLimit()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      return get_store().count_elements(TRANSFERLIMIT$6) != 0;
                    }
                }
                
                /**
                 * Sets the "TransferLimit" element
                 */
                public void setTransferLimit(java.math.BigDecimal transferLimit)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TRANSFERLIMIT$6, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(TRANSFERLIMIT$6);
                      }
                      target.setBigDecimalValue(transferLimit);
                    }
                }
                
                /**
                 * Sets (as xml) the "TransferLimit" element
                 */
                public void xsetTransferLimit(tr.com.mkk.ksp.common.message.v0005.AmountType transferLimit)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.AmountType target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.AmountType)get_store().find_element_user(TRANSFERLIMIT$6, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.AmountType)get_store().add_element_user(TRANSFERLIMIT$6);
                      }
                      target.set(transferLimit);
                    }
                }
                
                /**
                 * Unsets the "TransferLimit" element
                 */
                public void unsetTransferLimit()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      get_store().remove_element(TRANSFERLIMIT$6, 0);
                    }
                }
                
                /**
                 * Gets the "Channel" element
                 */
                public java.lang.String getChannel()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CHANNEL$8, 0);
                      if (target == null)
                      {
                        return null;
                      }
                      return target.getStringValue();
                    }
                }
                
                /**
                 * Gets (as xml) the "Channel" element
                 */
                public org.apache.xmlbeans.XmlString xgetChannel()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.XmlString target = null;
                      target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(CHANNEL$8, 0);
                      return target;
                    }
                }
                
                /**
                 * Sets the "Channel" element
                 */
                public void setChannel(java.lang.String channel)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CHANNEL$8, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CHANNEL$8);
                      }
                      target.setStringValue(channel);
                    }
                }
                
                /**
                 * Sets (as xml) the "Channel" element
                 */
                public void xsetChannel(org.apache.xmlbeans.XmlString channel)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.XmlString target = null;
                      target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(CHANNEL$8, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(CHANNEL$8);
                      }
                      target.set(channel);
                    }
                }
                
                /**
                 * Gets the "ChoiceType" element
                 */
                public java.lang.String getChoiceType()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CHOICETYPE$10, 0);
                      if (target == null)
                      {
                        return null;
                      }
                      return target.getStringValue();
                    }
                }
                
                /**
                 * Gets (as xml) the "ChoiceType" element
                 */
                public org.apache.xmlbeans.XmlString xgetChoiceType()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.XmlString target = null;
                      target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(CHOICETYPE$10, 0);
                      return target;
                    }
                }
                
                /**
                 * Sets the "ChoiceType" element
                 */
                public void setChoiceType(java.lang.String choiceType)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CHOICETYPE$10, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CHOICETYPE$10);
                      }
                      target.setStringValue(choiceType);
                    }
                }
                
                /**
                 * Sets (as xml) the "ChoiceType" element
                 */
                public void xsetChoiceType(org.apache.xmlbeans.XmlString choiceType)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.XmlString target = null;
                      target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(CHOICETYPE$10, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(CHOICETYPE$10);
                      }
                      target.set(choiceType);
                    }
                }
                
                /**
                 * Gets the "ChoiceCode" element
                 */
                public java.lang.String getChoiceCode()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CHOICECODE$12, 0);
                      if (target == null)
                      {
                        return null;
                      }
                      return target.getStringValue();
                    }
                }
                
                /**
                 * Gets (as xml) the "ChoiceCode" element
                 */
                public org.apache.xmlbeans.XmlString xgetChoiceCode()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.XmlString target = null;
                      target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(CHOICECODE$12, 0);
                      return target;
                    }
                }
                
                /**
                 * Sets the "ChoiceCode" element
                 */
                public void setChoiceCode(java.lang.String choiceCode)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CHOICECODE$12, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CHOICECODE$12);
                      }
                      target.setStringValue(choiceCode);
                    }
                }
                
                /**
                 * Sets (as xml) the "ChoiceCode" element
                 */
                public void xsetChoiceCode(org.apache.xmlbeans.XmlString choiceCode)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.XmlString target = null;
                      target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(CHOICECODE$12, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(CHOICECODE$12);
                      }
                      target.set(choiceCode);
                    }
                }
            }
            /**
             * An XML ListInvPreferences(@http://ksp.mkk.com.tr/notification/message/webservice/v0_001).
             *
             * This is a complex type.
             */
            public static class ListInvPreferencesImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.notification.message.webservice.v0001.NotificationDocument.Notification.Operations.ListInvPreferences
            {
                private static final long serialVersionUID = 1L;
                
                public ListInvPreferencesImpl(org.apache.xmlbeans.SchemaType sType)
                {
                    super(sType);
                }
                
                private static final javax.xml.namespace.QName REGISTRYNO$0 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/notification/message/webservice/v0_001", "RegistryNo");
                
                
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
            }
            /**
             * An XML CancelInvPreference(@http://ksp.mkk.com.tr/notification/message/webservice/v0_001).
             *
             * This is a complex type.
             */
            public static class CancelInvPreferenceImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.notification.message.webservice.v0001.NotificationDocument.Notification.Operations.CancelInvPreference
            {
                private static final long serialVersionUID = 1L;
                
                public CancelInvPreferenceImpl(org.apache.xmlbeans.SchemaType sType)
                {
                    super(sType);
                }
                
                private static final javax.xml.namespace.QName PREFERENCESOID$0 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/notification/message/webservice/v0_001", "PreferencesOid");
                
                
                /**
                 * Gets the "PreferencesOid" element
                 */
                public java.lang.String getPreferencesOid()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PREFERENCESOID$0, 0);
                      if (target == null)
                      {
                        return null;
                      }
                      return target.getStringValue();
                    }
                }
                
                /**
                 * Gets (as xml) the "PreferencesOid" element
                 */
                public org.apache.xmlbeans.XmlString xgetPreferencesOid()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.XmlString target = null;
                      target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(PREFERENCESOID$0, 0);
                      return target;
                    }
                }
                
                /**
                 * Sets the "PreferencesOid" element
                 */
                public void setPreferencesOid(java.lang.String preferencesOid)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PREFERENCESOID$0, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(PREFERENCESOID$0);
                      }
                      target.setStringValue(preferencesOid);
                    }
                }
                
                /**
                 * Sets (as xml) the "PreferencesOid" element
                 */
                public void xsetPreferencesOid(org.apache.xmlbeans.XmlString preferencesOid)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.XmlString target = null;
                      target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(PREFERENCESOID$0, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(PREFERENCESOID$0);
                      }
                      target.set(preferencesOid);
                    }
                }
            }
        }
    }
}
