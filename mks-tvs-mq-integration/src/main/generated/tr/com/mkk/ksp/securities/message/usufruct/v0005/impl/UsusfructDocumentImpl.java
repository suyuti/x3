/*
 * An XML document type.
 * Localname: Ususfruct
 * Namespace: http://ksp.mkk.com.tr/securities/message/usufruct/v0_005
 * Java type: tr.com.mkk.ksp.securities.message.usufruct.v0005.UsusfructDocument
 *
 * Automatically generated - do not modify.
 */
package tr.com.mkk.ksp.securities.message.usufruct.v0005.impl;
/**
 * A document containing one Ususfruct(@http://ksp.mkk.com.tr/securities/message/usufruct/v0_005) element.
 *
 * This is a complex type.
 */
public class UsusfructDocumentImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.securities.message.usufruct.v0005.UsusfructDocument
{
    private static final long serialVersionUID = 1L;
    
    public UsusfructDocumentImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName USUSFRUCT$0 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/securities/message/usufruct/v0_005", "Ususfruct");
    
    
    /**
     * Gets the "Ususfruct" element
     */
    public tr.com.mkk.ksp.securities.message.usufruct.v0005.UsusfructDocument.Ususfruct getUsusfruct()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.securities.message.usufruct.v0005.UsusfructDocument.Ususfruct target = null;
            target = (tr.com.mkk.ksp.securities.message.usufruct.v0005.UsusfructDocument.Ususfruct)get_store().find_element_user(USUSFRUCT$0, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * Sets the "Ususfruct" element
     */
    public void setUsusfruct(tr.com.mkk.ksp.securities.message.usufruct.v0005.UsusfructDocument.Ususfruct ususfruct)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.securities.message.usufruct.v0005.UsusfructDocument.Ususfruct target = null;
            target = (tr.com.mkk.ksp.securities.message.usufruct.v0005.UsusfructDocument.Ususfruct)get_store().find_element_user(USUSFRUCT$0, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.securities.message.usufruct.v0005.UsusfructDocument.Ususfruct)get_store().add_element_user(USUSFRUCT$0);
            }
            target.set(ususfruct);
        }
    }
    
    /**
     * Appends and returns a new empty "Ususfruct" element
     */
    public tr.com.mkk.ksp.securities.message.usufruct.v0005.UsusfructDocument.Ususfruct addNewUsusfruct()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.securities.message.usufruct.v0005.UsusfructDocument.Ususfruct target = null;
            target = (tr.com.mkk.ksp.securities.message.usufruct.v0005.UsusfructDocument.Ususfruct)get_store().add_element_user(USUSFRUCT$0);
            return target;
        }
    }
    /**
     * An XML Ususfruct(@http://ksp.mkk.com.tr/securities/message/usufruct/v0_005).
     *
     * This is a complex type.
     */
    public static class UsusfructImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.securities.message.usufruct.v0005.UsusfructDocument.Ususfruct
    {
        private static final long serialVersionUID = 1L;
        
        public UsusfructImpl(org.apache.xmlbeans.SchemaType sType)
        {
            super(sType);
        }
        
        private static final javax.xml.namespace.QName ROOTMSG$0 = 
            new javax.xml.namespace.QName("http://ksp.mkk.com.tr/securities/message/usufruct/v0_005", "RootMsg");
        private static final javax.xml.namespace.QName USUSFRUCTBODY$2 = 
            new javax.xml.namespace.QName("http://ksp.mkk.com.tr/securities/message/usufruct/v0_005", "UsusfructBody");
        
        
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
         * Gets the "UsusfructBody" element
         */
        public tr.com.mkk.ksp.securities.message.usufruct.v0005.UsusfructDocument.Ususfruct.UsusfructBody getUsusfructBody()
        {
            synchronized (monitor())
            {
                check_orphaned();
                tr.com.mkk.ksp.securities.message.usufruct.v0005.UsusfructDocument.Ususfruct.UsusfructBody target = null;
                target = (tr.com.mkk.ksp.securities.message.usufruct.v0005.UsusfructDocument.Ususfruct.UsusfructBody)get_store().find_element_user(USUSFRUCTBODY$2, 0);
                if (target == null)
                {
                    return null;
                }
                return target;
            }
        }
        
        /**
         * Sets the "UsusfructBody" element
         */
        public void setUsusfructBody(tr.com.mkk.ksp.securities.message.usufruct.v0005.UsusfructDocument.Ususfruct.UsusfructBody ususfructBody)
        {
            synchronized (monitor())
            {
                check_orphaned();
                tr.com.mkk.ksp.securities.message.usufruct.v0005.UsusfructDocument.Ususfruct.UsusfructBody target = null;
                target = (tr.com.mkk.ksp.securities.message.usufruct.v0005.UsusfructDocument.Ususfruct.UsusfructBody)get_store().find_element_user(USUSFRUCTBODY$2, 0);
                if (target == null)
                {
                    target = (tr.com.mkk.ksp.securities.message.usufruct.v0005.UsusfructDocument.Ususfruct.UsusfructBody)get_store().add_element_user(USUSFRUCTBODY$2);
                }
                target.set(ususfructBody);
            }
        }
        
        /**
         * Appends and returns a new empty "UsusfructBody" element
         */
        public tr.com.mkk.ksp.securities.message.usufruct.v0005.UsusfructDocument.Ususfruct.UsusfructBody addNewUsusfructBody()
        {
            synchronized (monitor())
            {
                check_orphaned();
                tr.com.mkk.ksp.securities.message.usufruct.v0005.UsusfructDocument.Ususfruct.UsusfructBody target = null;
                target = (tr.com.mkk.ksp.securities.message.usufruct.v0005.UsusfructDocument.Ususfruct.UsusfructBody)get_store().add_element_user(USUSFRUCTBODY$2);
                return target;
            }
        }
        /**
         * An XML UsusfructBody(@http://ksp.mkk.com.tr/securities/message/usufruct/v0_005).
         *
         * This is a complex type.
         */
        public static class UsusfructBodyImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.securities.message.usufruct.v0005.UsusfructDocument.Ususfruct.UsusfructBody
        {
            private static final long serialVersionUID = 1L;
            
            public UsusfructBodyImpl(org.apache.xmlbeans.SchemaType sType)
            {
                super(sType);
            }
            
            private static final javax.xml.namespace.QName CANCELUSUSFRUCT$0 = 
                new javax.xml.namespace.QName("http://ksp.mkk.com.tr/securities/message/usufruct/v0_005", "CancelUsusfruct");
            private static final javax.xml.namespace.QName NEWUSUSFRUCT$2 = 
                new javax.xml.namespace.QName("http://ksp.mkk.com.tr/securities/message/usufruct/v0_005", "NewUsusfruct");
            
            
            /**
             * Gets the "CancelUsusfruct" element
             */
            public tr.com.mkk.ksp.securities.message.usufruct.v0005.UsusfructDocument.Ususfruct.UsusfructBody.CancelUsusfruct getCancelUsusfruct()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.securities.message.usufruct.v0005.UsusfructDocument.Ususfruct.UsusfructBody.CancelUsusfruct target = null;
                    target = (tr.com.mkk.ksp.securities.message.usufruct.v0005.UsusfructDocument.Ususfruct.UsusfructBody.CancelUsusfruct)get_store().find_element_user(CANCELUSUSFRUCT$0, 0);
                    if (target == null)
                    {
                      return null;
                    }
                    return target;
                }
            }
            
            /**
             * True if has "CancelUsusfruct" element
             */
            public boolean isSetCancelUsusfruct()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    return get_store().count_elements(CANCELUSUSFRUCT$0) != 0;
                }
            }
            
            /**
             * Sets the "CancelUsusfruct" element
             */
            public void setCancelUsusfruct(tr.com.mkk.ksp.securities.message.usufruct.v0005.UsusfructDocument.Ususfruct.UsusfructBody.CancelUsusfruct cancelUsusfruct)
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.securities.message.usufruct.v0005.UsusfructDocument.Ususfruct.UsusfructBody.CancelUsusfruct target = null;
                    target = (tr.com.mkk.ksp.securities.message.usufruct.v0005.UsusfructDocument.Ususfruct.UsusfructBody.CancelUsusfruct)get_store().find_element_user(CANCELUSUSFRUCT$0, 0);
                    if (target == null)
                    {
                      target = (tr.com.mkk.ksp.securities.message.usufruct.v0005.UsusfructDocument.Ususfruct.UsusfructBody.CancelUsusfruct)get_store().add_element_user(CANCELUSUSFRUCT$0);
                    }
                    target.set(cancelUsusfruct);
                }
            }
            
            /**
             * Appends and returns a new empty "CancelUsusfruct" element
             */
            public tr.com.mkk.ksp.securities.message.usufruct.v0005.UsusfructDocument.Ususfruct.UsusfructBody.CancelUsusfruct addNewCancelUsusfruct()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.securities.message.usufruct.v0005.UsusfructDocument.Ususfruct.UsusfructBody.CancelUsusfruct target = null;
                    target = (tr.com.mkk.ksp.securities.message.usufruct.v0005.UsusfructDocument.Ususfruct.UsusfructBody.CancelUsusfruct)get_store().add_element_user(CANCELUSUSFRUCT$0);
                    return target;
                }
            }
            
            /**
             * Unsets the "CancelUsusfruct" element
             */
            public void unsetCancelUsusfruct()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    get_store().remove_element(CANCELUSUSFRUCT$0, 0);
                }
            }
            
            /**
             * Gets the "NewUsusfruct" element
             */
            public tr.com.mkk.ksp.securities.message.usufruct.v0005.UsusfructDocument.Ususfruct.UsusfructBody.NewUsusfruct getNewUsusfruct()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.securities.message.usufruct.v0005.UsusfructDocument.Ususfruct.UsusfructBody.NewUsusfruct target = null;
                    target = (tr.com.mkk.ksp.securities.message.usufruct.v0005.UsusfructDocument.Ususfruct.UsusfructBody.NewUsusfruct)get_store().find_element_user(NEWUSUSFRUCT$2, 0);
                    if (target == null)
                    {
                      return null;
                    }
                    return target;
                }
            }
            
            /**
             * True if has "NewUsusfruct" element
             */
            public boolean isSetNewUsusfruct()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    return get_store().count_elements(NEWUSUSFRUCT$2) != 0;
                }
            }
            
            /**
             * Sets the "NewUsusfruct" element
             */
            public void setNewUsusfruct(tr.com.mkk.ksp.securities.message.usufruct.v0005.UsusfructDocument.Ususfruct.UsusfructBody.NewUsusfruct newUsusfruct)
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.securities.message.usufruct.v0005.UsusfructDocument.Ususfruct.UsusfructBody.NewUsusfruct target = null;
                    target = (tr.com.mkk.ksp.securities.message.usufruct.v0005.UsusfructDocument.Ususfruct.UsusfructBody.NewUsusfruct)get_store().find_element_user(NEWUSUSFRUCT$2, 0);
                    if (target == null)
                    {
                      target = (tr.com.mkk.ksp.securities.message.usufruct.v0005.UsusfructDocument.Ususfruct.UsusfructBody.NewUsusfruct)get_store().add_element_user(NEWUSUSFRUCT$2);
                    }
                    target.set(newUsusfruct);
                }
            }
            
            /**
             * Appends and returns a new empty "NewUsusfruct" element
             */
            public tr.com.mkk.ksp.securities.message.usufruct.v0005.UsusfructDocument.Ususfruct.UsusfructBody.NewUsusfruct addNewNewUsusfruct()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.securities.message.usufruct.v0005.UsusfructDocument.Ususfruct.UsusfructBody.NewUsusfruct target = null;
                    target = (tr.com.mkk.ksp.securities.message.usufruct.v0005.UsusfructDocument.Ususfruct.UsusfructBody.NewUsusfruct)get_store().add_element_user(NEWUSUSFRUCT$2);
                    return target;
                }
            }
            
            /**
             * Unsets the "NewUsusfruct" element
             */
            public void unsetNewUsusfruct()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    get_store().remove_element(NEWUSUSFRUCT$2, 0);
                }
            }
            /**
             * An XML CancelUsusfruct(@http://ksp.mkk.com.tr/securities/message/usufruct/v0_005).
             *
             * This is a complex type.
             */
            public static class CancelUsusfructImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.securities.message.usufruct.v0005.UsusfructDocument.Ususfruct.UsusfructBody.CancelUsusfruct
            {
                private static final long serialVersionUID = 1L;
                
                public CancelUsusfructImpl(org.apache.xmlbeans.SchemaType sType)
                {
                    super(sType);
                }
                
                private static final javax.xml.namespace.QName INSTCODE$0 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/securities/message/usufruct/v0_005", "InstCode");
                private static final javax.xml.namespace.QName VALUEDATE$2 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/securities/message/usufruct/v0_005", "ValueDate");
                private static final javax.xml.namespace.QName INVSACCNO$4 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/securities/message/usufruct/v0_005", "InvsAccNo");
                private static final javax.xml.namespace.QName EXTENT$6 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/securities/message/usufruct/v0_005", "Extent");
                private static final javax.xml.namespace.QName MIC$8 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/securities/message/usufruct/v0_005", "MIC");
                private static final javax.xml.namespace.QName ISIN$10 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/securities/message/usufruct/v0_005", "ISIN");
                private static final javax.xml.namespace.QName SECADDDEF$12 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/securities/message/usufruct/v0_005", "SecAddDef");
                private static final javax.xml.namespace.QName AMOUNT$14 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/securities/message/usufruct/v0_005", "Amount");
                
                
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
                 * Gets the "Extent" element
                 */
                public java.lang.String getExtent()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(EXTENT$6, 0);
                      if (target == null)
                      {
                        return null;
                      }
                      return target.getStringValue();
                    }
                }
                
                /**
                 * Gets (as xml) the "Extent" element
                 */
                public tr.com.mkk.ksp.common.message.v0005.UsusfructExtentType xgetExtent()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.UsusfructExtentType target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.UsusfructExtentType)get_store().find_element_user(EXTENT$6, 0);
                      return target;
                    }
                }
                
                /**
                 * Sets the "Extent" element
                 */
                public void setExtent(java.lang.String extent)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(EXTENT$6, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(EXTENT$6);
                      }
                      target.setStringValue(extent);
                    }
                }
                
                /**
                 * Sets (as xml) the "Extent" element
                 */
                public void xsetExtent(tr.com.mkk.ksp.common.message.v0005.UsusfructExtentType extent)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.UsusfructExtentType target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.UsusfructExtentType)get_store().find_element_user(EXTENT$6, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.UsusfructExtentType)get_store().add_element_user(EXTENT$6);
                      }
                      target.set(extent);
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
             * An XML NewUsusfruct(@http://ksp.mkk.com.tr/securities/message/usufruct/v0_005).
             *
             * This is a complex type.
             */
            public static class NewUsusfructImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.securities.message.usufruct.v0005.UsusfructDocument.Ususfruct.UsusfructBody.NewUsusfruct
            {
                private static final long serialVersionUID = 1L;
                
                public NewUsusfructImpl(org.apache.xmlbeans.SchemaType sType)
                {
                    super(sType);
                }
                
                private static final javax.xml.namespace.QName INSTCODE$0 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/securities/message/usufruct/v0_005", "InstCode");
                private static final javax.xml.namespace.QName INVSACCNO$2 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/securities/message/usufruct/v0_005", "InvsAccNo");
                private static final javax.xml.namespace.QName EXTENT$4 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/securities/message/usufruct/v0_005", "Extent");
                private static final javax.xml.namespace.QName MATURITY$6 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/securities/message/usufruct/v0_005", "Maturity");
                private static final javax.xml.namespace.QName MIC$8 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/securities/message/usufruct/v0_005", "MIC");
                private static final javax.xml.namespace.QName ISIN$10 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/securities/message/usufruct/v0_005", "ISIN");
                private static final javax.xml.namespace.QName SECADDDEF$12 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/securities/message/usufruct/v0_005", "SecAddDef");
                private static final javax.xml.namespace.QName AMOUNT$14 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/securities/message/usufruct/v0_005", "Amount");
                private static final javax.xml.namespace.QName USUSFRUCTINSTCODE$16 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/securities/message/usufruct/v0_005", "UsusfructInstCode");
                private static final javax.xml.namespace.QName USUSFRUCTINVSACCNO$18 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/securities/message/usufruct/v0_005", "UsusfructInvsAccNo");
                private static final javax.xml.namespace.QName OWNER$20 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/securities/message/usufruct/v0_005", "Owner");
                
                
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
                 * Gets the "InvsAccNo" element
                 */
                public java.lang.String getInvsAccNo()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(INVSACCNO$2, 0);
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
                      target = (tr.com.mkk.ksp.common.message.v0005.AccountNumber)get_store().find_element_user(INVSACCNO$2, 0);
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
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(INVSACCNO$2, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(INVSACCNO$2);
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
                      target = (tr.com.mkk.ksp.common.message.v0005.AccountNumber)get_store().find_element_user(INVSACCNO$2, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.AccountNumber)get_store().add_element_user(INVSACCNO$2);
                      }
                      target.set(invsAccNo);
                    }
                }
                
                /**
                 * Gets the "Extent" element
                 */
                public java.lang.String getExtent()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(EXTENT$4, 0);
                      if (target == null)
                      {
                        return null;
                      }
                      return target.getStringValue();
                    }
                }
                
                /**
                 * Gets (as xml) the "Extent" element
                 */
                public tr.com.mkk.ksp.common.message.v0005.UsusfructExtentType xgetExtent()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.UsusfructExtentType target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.UsusfructExtentType)get_store().find_element_user(EXTENT$4, 0);
                      return target;
                    }
                }
                
                /**
                 * Sets the "Extent" element
                 */
                public void setExtent(java.lang.String extent)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(EXTENT$4, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(EXTENT$4);
                      }
                      target.setStringValue(extent);
                    }
                }
                
                /**
                 * Sets (as xml) the "Extent" element
                 */
                public void xsetExtent(tr.com.mkk.ksp.common.message.v0005.UsusfructExtentType extent)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.UsusfructExtentType target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.UsusfructExtentType)get_store().find_element_user(EXTENT$4, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.UsusfructExtentType)get_store().add_element_user(EXTENT$4);
                      }
                      target.set(extent);
                    }
                }
                
                /**
                 * Gets the "Maturity" element
                 */
                public java.lang.String getMaturity()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MATURITY$6, 0);
                      if (target == null)
                      {
                        return null;
                      }
                      return target.getStringValue();
                    }
                }
                
                /**
                 * Gets (as xml) the "Maturity" element
                 */
                public tr.com.mkk.ksp.common.message.v0005.DateType xgetMaturity()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.DateType target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.DateType)get_store().find_element_user(MATURITY$6, 0);
                      return target;
                    }
                }
                
                /**
                 * True if has "Maturity" element
                 */
                public boolean isSetMaturity()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      return get_store().count_elements(MATURITY$6) != 0;
                    }
                }
                
                /**
                 * Sets the "Maturity" element
                 */
                public void setMaturity(java.lang.String maturity)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MATURITY$6, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(MATURITY$6);
                      }
                      target.setStringValue(maturity);
                    }
                }
                
                /**
                 * Sets (as xml) the "Maturity" element
                 */
                public void xsetMaturity(tr.com.mkk.ksp.common.message.v0005.DateType maturity)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.DateType target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.DateType)get_store().find_element_user(MATURITY$6, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.DateType)get_store().add_element_user(MATURITY$6);
                      }
                      target.set(maturity);
                    }
                }
                
                /**
                 * Unsets the "Maturity" element
                 */
                public void unsetMaturity()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      get_store().remove_element(MATURITY$6, 0);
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
                 * Gets the "UsusfructInstCode" element
                 */
                public java.lang.String getUsusfructInstCode()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(USUSFRUCTINSTCODE$16, 0);
                      if (target == null)
                      {
                        return null;
                      }
                      return target.getStringValue();
                    }
                }
                
                /**
                 * Gets (as xml) the "UsusfructInstCode" element
                 */
                public tr.com.mkk.ksp.common.message.v0005.MemberCode xgetUsusfructInstCode()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.MemberCode target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.MemberCode)get_store().find_element_user(USUSFRUCTINSTCODE$16, 0);
                      return target;
                    }
                }
                
                /**
                 * Sets the "UsusfructInstCode" element
                 */
                public void setUsusfructInstCode(java.lang.String ususfructInstCode)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(USUSFRUCTINSTCODE$16, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(USUSFRUCTINSTCODE$16);
                      }
                      target.setStringValue(ususfructInstCode);
                    }
                }
                
                /**
                 * Sets (as xml) the "UsusfructInstCode" element
                 */
                public void xsetUsusfructInstCode(tr.com.mkk.ksp.common.message.v0005.MemberCode ususfructInstCode)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.MemberCode target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.MemberCode)get_store().find_element_user(USUSFRUCTINSTCODE$16, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.MemberCode)get_store().add_element_user(USUSFRUCTINSTCODE$16);
                      }
                      target.set(ususfructInstCode);
                    }
                }
                
                /**
                 * Gets the "UsusfructInvsAccNo" element
                 */
                public java.lang.String getUsusfructInvsAccNo()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(USUSFRUCTINVSACCNO$18, 0);
                      if (target == null)
                      {
                        return null;
                      }
                      return target.getStringValue();
                    }
                }
                
                /**
                 * Gets (as xml) the "UsusfructInvsAccNo" element
                 */
                public tr.com.mkk.ksp.common.message.v0005.AccountNumber xgetUsusfructInvsAccNo()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.AccountNumber target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.AccountNumber)get_store().find_element_user(USUSFRUCTINVSACCNO$18, 0);
                      return target;
                    }
                }
                
                /**
                 * Sets the "UsusfructInvsAccNo" element
                 */
                public void setUsusfructInvsAccNo(java.lang.String ususfructInvsAccNo)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(USUSFRUCTINVSACCNO$18, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(USUSFRUCTINVSACCNO$18);
                      }
                      target.setStringValue(ususfructInvsAccNo);
                    }
                }
                
                /**
                 * Sets (as xml) the "UsusfructInvsAccNo" element
                 */
                public void xsetUsusfructInvsAccNo(tr.com.mkk.ksp.common.message.v0005.AccountNumber ususfructInvsAccNo)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.AccountNumber target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.AccountNumber)get_store().find_element_user(USUSFRUCTINVSACCNO$18, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.AccountNumber)get_store().add_element_user(USUSFRUCTINVSACCNO$18);
                      }
                      target.set(ususfructInvsAccNo);
                    }
                }
                
                /**
                 * Gets array of all "Owner" elements
                 */
                public tr.com.mkk.ksp.securities.message.usufruct.v0005.UsusfructDocument.Ususfruct.UsusfructBody.NewUsusfruct.Owner[] getOwnerArray()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      java.util.List targetList = new java.util.ArrayList();
                      get_store().find_all_element_users(OWNER$20, targetList);
                      tr.com.mkk.ksp.securities.message.usufruct.v0005.UsusfructDocument.Ususfruct.UsusfructBody.NewUsusfruct.Owner[] result = new tr.com.mkk.ksp.securities.message.usufruct.v0005.UsusfructDocument.Ususfruct.UsusfructBody.NewUsusfruct.Owner[targetList.size()];
                      targetList.toArray(result);
                      return result;
                    }
                }
                
                /**
                 * Gets ith "Owner" element
                 */
                public tr.com.mkk.ksp.securities.message.usufruct.v0005.UsusfructDocument.Ususfruct.UsusfructBody.NewUsusfruct.Owner getOwnerArray(int i)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.securities.message.usufruct.v0005.UsusfructDocument.Ususfruct.UsusfructBody.NewUsusfruct.Owner target = null;
                      target = (tr.com.mkk.ksp.securities.message.usufruct.v0005.UsusfructDocument.Ususfruct.UsusfructBody.NewUsusfruct.Owner)get_store().find_element_user(OWNER$20, i);
                      if (target == null)
                      {
                        throw new IndexOutOfBoundsException();
                      }
                      return target;
                    }
                }
                
                /**
                 * Returns number of "Owner" element
                 */
                public int sizeOfOwnerArray()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      return get_store().count_elements(OWNER$20);
                    }
                }
                
                /**
                 * Sets array of all "Owner" element
                 */
                public void setOwnerArray(tr.com.mkk.ksp.securities.message.usufruct.v0005.UsusfructDocument.Ususfruct.UsusfructBody.NewUsusfruct.Owner[] ownerArray)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      arraySetterHelper(ownerArray, OWNER$20);
                    }
                }
                
                /**
                 * Sets ith "Owner" element
                 */
                public void setOwnerArray(int i, tr.com.mkk.ksp.securities.message.usufruct.v0005.UsusfructDocument.Ususfruct.UsusfructBody.NewUsusfruct.Owner owner)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.securities.message.usufruct.v0005.UsusfructDocument.Ususfruct.UsusfructBody.NewUsusfruct.Owner target = null;
                      target = (tr.com.mkk.ksp.securities.message.usufruct.v0005.UsusfructDocument.Ususfruct.UsusfructBody.NewUsusfruct.Owner)get_store().find_element_user(OWNER$20, i);
                      if (target == null)
                      {
                        throw new IndexOutOfBoundsException();
                      }
                      target.set(owner);
                    }
                }
                
                /**
                 * Inserts and returns a new empty value (as xml) as the ith "Owner" element
                 */
                public tr.com.mkk.ksp.securities.message.usufruct.v0005.UsusfructDocument.Ususfruct.UsusfructBody.NewUsusfruct.Owner insertNewOwner(int i)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.securities.message.usufruct.v0005.UsusfructDocument.Ususfruct.UsusfructBody.NewUsusfruct.Owner target = null;
                      target = (tr.com.mkk.ksp.securities.message.usufruct.v0005.UsusfructDocument.Ususfruct.UsusfructBody.NewUsusfruct.Owner)get_store().insert_element_user(OWNER$20, i);
                      return target;
                    }
                }
                
                /**
                 * Appends and returns a new empty value (as xml) as the last "Owner" element
                 */
                public tr.com.mkk.ksp.securities.message.usufruct.v0005.UsusfructDocument.Ususfruct.UsusfructBody.NewUsusfruct.Owner addNewOwner()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.securities.message.usufruct.v0005.UsusfructDocument.Ususfruct.UsusfructBody.NewUsusfruct.Owner target = null;
                      target = (tr.com.mkk.ksp.securities.message.usufruct.v0005.UsusfructDocument.Ususfruct.UsusfructBody.NewUsusfruct.Owner)get_store().add_element_user(OWNER$20);
                      return target;
                    }
                }
                
                /**
                 * Removes the ith "Owner" element
                 */
                public void removeOwner(int i)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      get_store().remove_element(OWNER$20, i);
                    }
                }
                /**
                 * An XML Owner(@http://ksp.mkk.com.tr/securities/message/usufruct/v0_005).
                 *
                 * This is a complex type.
                 */
                public static class OwnerImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.securities.message.usufruct.v0005.UsusfructDocument.Ususfruct.UsusfructBody.NewUsusfruct.Owner
                {
                    private static final long serialVersionUID = 1L;
                    
                    public OwnerImpl(org.apache.xmlbeans.SchemaType sType)
                    {
                      super(sType);
                    }
                    
                    private static final javax.xml.namespace.QName INVSREGNO$0 = 
                      new javax.xml.namespace.QName("http://ksp.mkk.com.tr/securities/message/usufruct/v0_005", "InvsRegNo");
                    
                    
                    /**
                     * Gets the "InvsRegNo" element
                     */
                    public java.lang.String getInvsRegNo()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(INVSREGNO$0, 0);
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
                        target = (tr.com.mkk.ksp.common.message.v0005.TakasbankRegisterNumber)get_store().find_element_user(INVSREGNO$0, 0);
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
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(INVSREGNO$0, 0);
                        if (target == null)
                        {
                          target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(INVSREGNO$0);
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
                        target = (tr.com.mkk.ksp.common.message.v0005.TakasbankRegisterNumber)get_store().find_element_user(INVSREGNO$0, 0);
                        if (target == null)
                        {
                          target = (tr.com.mkk.ksp.common.message.v0005.TakasbankRegisterNumber)get_store().add_element_user(INVSREGNO$0);
                        }
                        target.set(invsRegNo);
                      }
                    }
                }
            }
        }
    }
}
