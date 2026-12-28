/*
 * An XML document type.
 * Localname: SPBean
 * Namespace: http://ksp.mkk.com.tr/common/message/spbean/v0_001
 * Java type: tr.com.mkk.ksp.common.message.spbean.v0001.SPBeanDocument
 *
 * Automatically generated - do not modify.
 */
package tr.com.mkk.ksp.common.message.spbean.v0001.impl;
/**
 * A document containing one SPBean(@http://ksp.mkk.com.tr/common/message/spbean/v0_001) element.
 *
 * This is a complex type.
 */
public class SPBeanDocumentImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.common.message.spbean.v0001.SPBeanDocument
{
    private static final long serialVersionUID = 1L;
    
    public SPBeanDocumentImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName SPBEAN$0 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/common/message/spbean/v0_001", "SPBean");
    
    
    /**
     * Gets the "SPBean" element
     */
    public tr.com.mkk.ksp.common.message.spbean.v0001.SPBeanDocument.SPBean getSPBean()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.common.message.spbean.v0001.SPBeanDocument.SPBean target = null;
            target = (tr.com.mkk.ksp.common.message.spbean.v0001.SPBeanDocument.SPBean)get_store().find_element_user(SPBEAN$0, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * Sets the "SPBean" element
     */
    public void setSPBean(tr.com.mkk.ksp.common.message.spbean.v0001.SPBeanDocument.SPBean spBean)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.common.message.spbean.v0001.SPBeanDocument.SPBean target = null;
            target = (tr.com.mkk.ksp.common.message.spbean.v0001.SPBeanDocument.SPBean)get_store().find_element_user(SPBEAN$0, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.common.message.spbean.v0001.SPBeanDocument.SPBean)get_store().add_element_user(SPBEAN$0);
            }
            target.set(spBean);
        }
    }
    
    /**
     * Appends and returns a new empty "SPBean" element
     */
    public tr.com.mkk.ksp.common.message.spbean.v0001.SPBeanDocument.SPBean addNewSPBean()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.common.message.spbean.v0001.SPBeanDocument.SPBean target = null;
            target = (tr.com.mkk.ksp.common.message.spbean.v0001.SPBeanDocument.SPBean)get_store().add_element_user(SPBEAN$0);
            return target;
        }
    }
    /**
     * An XML SPBean(@http://ksp.mkk.com.tr/common/message/spbean/v0_001).
     *
     * This is a complex type.
     */
    public static class SPBeanImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.common.message.spbean.v0001.SPBeanDocument.SPBean
    {
        private static final long serialVersionUID = 1L;
        
        public SPBeanImpl(org.apache.xmlbeans.SchemaType sType)
        {
            super(sType);
        }
        
        private static final javax.xml.namespace.QName SERVICENAME$0 = 
            new javax.xml.namespace.QName("http://ksp.mkk.com.tr/common/message/spbean/v0_001", "ServiceName");
        private static final javax.xml.namespace.QName KEYS$2 = 
            new javax.xml.namespace.QName("http://ksp.mkk.com.tr/common/message/spbean/v0_001", "Keys");
        
        
        /**
         * Gets the "ServiceName" element
         */
        public java.lang.String getServiceName()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SERVICENAME$0, 0);
                if (target == null)
                {
                    return null;
                }
                return target.getStringValue();
            }
        }
        
        /**
         * Gets (as xml) the "ServiceName" element
         */
        public org.apache.xmlbeans.XmlString xgetServiceName()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.XmlString target = null;
                target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(SERVICENAME$0, 0);
                return target;
            }
        }
        
        /**
         * True if has "ServiceName" element
         */
        public boolean isSetServiceName()
        {
            synchronized (monitor())
            {
                check_orphaned();
                return get_store().count_elements(SERVICENAME$0) != 0;
            }
        }
        
        /**
         * Sets the "ServiceName" element
         */
        public void setServiceName(java.lang.String serviceName)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SERVICENAME$0, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(SERVICENAME$0);
                }
                target.setStringValue(serviceName);
            }
        }
        
        /**
         * Sets (as xml) the "ServiceName" element
         */
        public void xsetServiceName(org.apache.xmlbeans.XmlString serviceName)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.XmlString target = null;
                target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(SERVICENAME$0, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(SERVICENAME$0);
                }
                target.set(serviceName);
            }
        }
        
        /**
         * Unsets the "ServiceName" element
         */
        public void unsetServiceName()
        {
            synchronized (monitor())
            {
                check_orphaned();
                get_store().remove_element(SERVICENAME$0, 0);
            }
        }
        
        /**
         * Gets the "Keys" element
         */
        public tr.com.mkk.ksp.common.message.spbean.v0001.SPBeanDocument.SPBean.Keys getKeys()
        {
            synchronized (monitor())
            {
                check_orphaned();
                tr.com.mkk.ksp.common.message.spbean.v0001.SPBeanDocument.SPBean.Keys target = null;
                target = (tr.com.mkk.ksp.common.message.spbean.v0001.SPBeanDocument.SPBean.Keys)get_store().find_element_user(KEYS$2, 0);
                if (target == null)
                {
                    return null;
                }
                return target;
            }
        }
        
        /**
         * True if has "Keys" element
         */
        public boolean isSetKeys()
        {
            synchronized (monitor())
            {
                check_orphaned();
                return get_store().count_elements(KEYS$2) != 0;
            }
        }
        
        /**
         * Sets the "Keys" element
         */
        public void setKeys(tr.com.mkk.ksp.common.message.spbean.v0001.SPBeanDocument.SPBean.Keys keys)
        {
            synchronized (monitor())
            {
                check_orphaned();
                tr.com.mkk.ksp.common.message.spbean.v0001.SPBeanDocument.SPBean.Keys target = null;
                target = (tr.com.mkk.ksp.common.message.spbean.v0001.SPBeanDocument.SPBean.Keys)get_store().find_element_user(KEYS$2, 0);
                if (target == null)
                {
                    target = (tr.com.mkk.ksp.common.message.spbean.v0001.SPBeanDocument.SPBean.Keys)get_store().add_element_user(KEYS$2);
                }
                target.set(keys);
            }
        }
        
        /**
         * Appends and returns a new empty "Keys" element
         */
        public tr.com.mkk.ksp.common.message.spbean.v0001.SPBeanDocument.SPBean.Keys addNewKeys()
        {
            synchronized (monitor())
            {
                check_orphaned();
                tr.com.mkk.ksp.common.message.spbean.v0001.SPBeanDocument.SPBean.Keys target = null;
                target = (tr.com.mkk.ksp.common.message.spbean.v0001.SPBeanDocument.SPBean.Keys)get_store().add_element_user(KEYS$2);
                return target;
            }
        }
        
        /**
         * Unsets the "Keys" element
         */
        public void unsetKeys()
        {
            synchronized (monitor())
            {
                check_orphaned();
                get_store().remove_element(KEYS$2, 0);
            }
        }
        /**
         * An XML Keys(@http://ksp.mkk.com.tr/common/message/spbean/v0_001).
         *
         * This is a complex type.
         */
        public static class KeysImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.common.message.spbean.v0001.SPBeanDocument.SPBean.Keys
        {
            private static final long serialVersionUID = 1L;
            
            public KeysImpl(org.apache.xmlbeans.SchemaType sType)
            {
                super(sType);
            }
            
            private static final javax.xml.namespace.QName PAIR$0 = 
                new javax.xml.namespace.QName("http://ksp.mkk.com.tr/common/message/spbean/v0_001", "Pair");
            private static final javax.xml.namespace.QName VECTOR$2 = 
                new javax.xml.namespace.QName("http://ksp.mkk.com.tr/common/message/spbean/v0_001", "Vector");
            private static final javax.xml.namespace.QName MATRIX$4 = 
                new javax.xml.namespace.QName("http://ksp.mkk.com.tr/common/message/spbean/v0_001", "Matrix");
            
            
            /**
             * Gets array of all "Pair" elements
             */
            public tr.com.mkk.ksp.common.message.spbean.v0001.SPBeanDocument.SPBean.Keys.Pair[] getPairArray()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    java.util.List targetList = new java.util.ArrayList();
                    get_store().find_all_element_users(PAIR$0, targetList);
                    tr.com.mkk.ksp.common.message.spbean.v0001.SPBeanDocument.SPBean.Keys.Pair[] result = new tr.com.mkk.ksp.common.message.spbean.v0001.SPBeanDocument.SPBean.Keys.Pair[targetList.size()];
                    targetList.toArray(result);
                    return result;
                }
            }
            
            /**
             * Gets ith "Pair" element
             */
            public tr.com.mkk.ksp.common.message.spbean.v0001.SPBeanDocument.SPBean.Keys.Pair getPairArray(int i)
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.common.message.spbean.v0001.SPBeanDocument.SPBean.Keys.Pair target = null;
                    target = (tr.com.mkk.ksp.common.message.spbean.v0001.SPBeanDocument.SPBean.Keys.Pair)get_store().find_element_user(PAIR$0, i);
                    if (target == null)
                    {
                      throw new IndexOutOfBoundsException();
                    }
                    return target;
                }
            }
            
            /**
             * Returns number of "Pair" element
             */
            public int sizeOfPairArray()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    return get_store().count_elements(PAIR$0);
                }
            }
            
            /**
             * Sets array of all "Pair" element
             */
            public void setPairArray(tr.com.mkk.ksp.common.message.spbean.v0001.SPBeanDocument.SPBean.Keys.Pair[] pairArray)
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    arraySetterHelper(pairArray, PAIR$0);
                }
            }
            
            /**
             * Sets ith "Pair" element
             */
            public void setPairArray(int i, tr.com.mkk.ksp.common.message.spbean.v0001.SPBeanDocument.SPBean.Keys.Pair pair)
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.common.message.spbean.v0001.SPBeanDocument.SPBean.Keys.Pair target = null;
                    target = (tr.com.mkk.ksp.common.message.spbean.v0001.SPBeanDocument.SPBean.Keys.Pair)get_store().find_element_user(PAIR$0, i);
                    if (target == null)
                    {
                      throw new IndexOutOfBoundsException();
                    }
                    target.set(pair);
                }
            }
            
            /**
             * Inserts and returns a new empty value (as xml) as the ith "Pair" element
             */
            public tr.com.mkk.ksp.common.message.spbean.v0001.SPBeanDocument.SPBean.Keys.Pair insertNewPair(int i)
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.common.message.spbean.v0001.SPBeanDocument.SPBean.Keys.Pair target = null;
                    target = (tr.com.mkk.ksp.common.message.spbean.v0001.SPBeanDocument.SPBean.Keys.Pair)get_store().insert_element_user(PAIR$0, i);
                    return target;
                }
            }
            
            /**
             * Appends and returns a new empty value (as xml) as the last "Pair" element
             */
            public tr.com.mkk.ksp.common.message.spbean.v0001.SPBeanDocument.SPBean.Keys.Pair addNewPair()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.common.message.spbean.v0001.SPBeanDocument.SPBean.Keys.Pair target = null;
                    target = (tr.com.mkk.ksp.common.message.spbean.v0001.SPBeanDocument.SPBean.Keys.Pair)get_store().add_element_user(PAIR$0);
                    return target;
                }
            }
            
            /**
             * Removes the ith "Pair" element
             */
            public void removePair(int i)
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    get_store().remove_element(PAIR$0, i);
                }
            }
            
            /**
             * Gets array of all "Vector" elements
             */
            public tr.com.mkk.ksp.common.message.spbean.v0001.SPBeanDocument.SPBean.Keys.Vector[] getVectorArray()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    java.util.List targetList = new java.util.ArrayList();
                    get_store().find_all_element_users(VECTOR$2, targetList);
                    tr.com.mkk.ksp.common.message.spbean.v0001.SPBeanDocument.SPBean.Keys.Vector[] result = new tr.com.mkk.ksp.common.message.spbean.v0001.SPBeanDocument.SPBean.Keys.Vector[targetList.size()];
                    targetList.toArray(result);
                    return result;
                }
            }
            
            /**
             * Gets ith "Vector" element
             */
            public tr.com.mkk.ksp.common.message.spbean.v0001.SPBeanDocument.SPBean.Keys.Vector getVectorArray(int i)
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.common.message.spbean.v0001.SPBeanDocument.SPBean.Keys.Vector target = null;
                    target = (tr.com.mkk.ksp.common.message.spbean.v0001.SPBeanDocument.SPBean.Keys.Vector)get_store().find_element_user(VECTOR$2, i);
                    if (target == null)
                    {
                      throw new IndexOutOfBoundsException();
                    }
                    return target;
                }
            }
            
            /**
             * Returns number of "Vector" element
             */
            public int sizeOfVectorArray()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    return get_store().count_elements(VECTOR$2);
                }
            }
            
            /**
             * Sets array of all "Vector" element
             */
            public void setVectorArray(tr.com.mkk.ksp.common.message.spbean.v0001.SPBeanDocument.SPBean.Keys.Vector[] vectorArray)
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    arraySetterHelper(vectorArray, VECTOR$2);
                }
            }
            
            /**
             * Sets ith "Vector" element
             */
            public void setVectorArray(int i, tr.com.mkk.ksp.common.message.spbean.v0001.SPBeanDocument.SPBean.Keys.Vector vector)
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.common.message.spbean.v0001.SPBeanDocument.SPBean.Keys.Vector target = null;
                    target = (tr.com.mkk.ksp.common.message.spbean.v0001.SPBeanDocument.SPBean.Keys.Vector)get_store().find_element_user(VECTOR$2, i);
                    if (target == null)
                    {
                      throw new IndexOutOfBoundsException();
                    }
                    target.set(vector);
                }
            }
            
            /**
             * Inserts and returns a new empty value (as xml) as the ith "Vector" element
             */
            public tr.com.mkk.ksp.common.message.spbean.v0001.SPBeanDocument.SPBean.Keys.Vector insertNewVector(int i)
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.common.message.spbean.v0001.SPBeanDocument.SPBean.Keys.Vector target = null;
                    target = (tr.com.mkk.ksp.common.message.spbean.v0001.SPBeanDocument.SPBean.Keys.Vector)get_store().insert_element_user(VECTOR$2, i);
                    return target;
                }
            }
            
            /**
             * Appends and returns a new empty value (as xml) as the last "Vector" element
             */
            public tr.com.mkk.ksp.common.message.spbean.v0001.SPBeanDocument.SPBean.Keys.Vector addNewVector()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.common.message.spbean.v0001.SPBeanDocument.SPBean.Keys.Vector target = null;
                    target = (tr.com.mkk.ksp.common.message.spbean.v0001.SPBeanDocument.SPBean.Keys.Vector)get_store().add_element_user(VECTOR$2);
                    return target;
                }
            }
            
            /**
             * Removes the ith "Vector" element
             */
            public void removeVector(int i)
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    get_store().remove_element(VECTOR$2, i);
                }
            }
            
            /**
             * Gets array of all "Matrix" elements
             */
            public tr.com.mkk.ksp.common.message.spbean.v0001.SPBeanDocument.SPBean.Keys.Matrix[] getMatrixArray()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    java.util.List targetList = new java.util.ArrayList();
                    get_store().find_all_element_users(MATRIX$4, targetList);
                    tr.com.mkk.ksp.common.message.spbean.v0001.SPBeanDocument.SPBean.Keys.Matrix[] result = new tr.com.mkk.ksp.common.message.spbean.v0001.SPBeanDocument.SPBean.Keys.Matrix[targetList.size()];
                    targetList.toArray(result);
                    return result;
                }
            }
            
            /**
             * Gets ith "Matrix" element
             */
            public tr.com.mkk.ksp.common.message.spbean.v0001.SPBeanDocument.SPBean.Keys.Matrix getMatrixArray(int i)
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.common.message.spbean.v0001.SPBeanDocument.SPBean.Keys.Matrix target = null;
                    target = (tr.com.mkk.ksp.common.message.spbean.v0001.SPBeanDocument.SPBean.Keys.Matrix)get_store().find_element_user(MATRIX$4, i);
                    if (target == null)
                    {
                      throw new IndexOutOfBoundsException();
                    }
                    return target;
                }
            }
            
            /**
             * Returns number of "Matrix" element
             */
            public int sizeOfMatrixArray()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    return get_store().count_elements(MATRIX$4);
                }
            }
            
            /**
             * Sets array of all "Matrix" element
             */
            public void setMatrixArray(tr.com.mkk.ksp.common.message.spbean.v0001.SPBeanDocument.SPBean.Keys.Matrix[] matrixArray)
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    arraySetterHelper(matrixArray, MATRIX$4);
                }
            }
            
            /**
             * Sets ith "Matrix" element
             */
            public void setMatrixArray(int i, tr.com.mkk.ksp.common.message.spbean.v0001.SPBeanDocument.SPBean.Keys.Matrix matrix)
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.common.message.spbean.v0001.SPBeanDocument.SPBean.Keys.Matrix target = null;
                    target = (tr.com.mkk.ksp.common.message.spbean.v0001.SPBeanDocument.SPBean.Keys.Matrix)get_store().find_element_user(MATRIX$4, i);
                    if (target == null)
                    {
                      throw new IndexOutOfBoundsException();
                    }
                    target.set(matrix);
                }
            }
            
            /**
             * Inserts and returns a new empty value (as xml) as the ith "Matrix" element
             */
            public tr.com.mkk.ksp.common.message.spbean.v0001.SPBeanDocument.SPBean.Keys.Matrix insertNewMatrix(int i)
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.common.message.spbean.v0001.SPBeanDocument.SPBean.Keys.Matrix target = null;
                    target = (tr.com.mkk.ksp.common.message.spbean.v0001.SPBeanDocument.SPBean.Keys.Matrix)get_store().insert_element_user(MATRIX$4, i);
                    return target;
                }
            }
            
            /**
             * Appends and returns a new empty value (as xml) as the last "Matrix" element
             */
            public tr.com.mkk.ksp.common.message.spbean.v0001.SPBeanDocument.SPBean.Keys.Matrix addNewMatrix()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.common.message.spbean.v0001.SPBeanDocument.SPBean.Keys.Matrix target = null;
                    target = (tr.com.mkk.ksp.common.message.spbean.v0001.SPBeanDocument.SPBean.Keys.Matrix)get_store().add_element_user(MATRIX$4);
                    return target;
                }
            }
            
            /**
             * Removes the ith "Matrix" element
             */
            public void removeMatrix(int i)
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    get_store().remove_element(MATRIX$4, i);
                }
            }
            /**
             * An XML Pair(@http://ksp.mkk.com.tr/common/message/spbean/v0_001).
             *
             * This is a complex type.
             */
            public static class PairImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.common.message.spbean.v0001.SPBeanDocument.SPBean.Keys.Pair
            {
                private static final long serialVersionUID = 1L;
                
                public PairImpl(org.apache.xmlbeans.SchemaType sType)
                {
                    super(sType);
                }
                
                private static final javax.xml.namespace.QName VALUE$0 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/common/message/spbean/v0_001", "Value");
                private static final javax.xml.namespace.QName NAME$2 = 
                    new javax.xml.namespace.QName("", "Name");
                
                
                /**
                 * Gets the "Value" element
                 */
                public tr.com.mkk.ksp.common.message.spbean.v0001.SPBeanDocument.SPBean.Keys.Pair.Value getValue()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.spbean.v0001.SPBeanDocument.SPBean.Keys.Pair.Value target = null;
                      target = (tr.com.mkk.ksp.common.message.spbean.v0001.SPBeanDocument.SPBean.Keys.Pair.Value)get_store().find_element_user(VALUE$0, 0);
                      if (target == null)
                      {
                        return null;
                      }
                      return target;
                    }
                }
                
                /**
                 * Sets the "Value" element
                 */
                public void setValue(tr.com.mkk.ksp.common.message.spbean.v0001.SPBeanDocument.SPBean.Keys.Pair.Value value)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.spbean.v0001.SPBeanDocument.SPBean.Keys.Pair.Value target = null;
                      target = (tr.com.mkk.ksp.common.message.spbean.v0001.SPBeanDocument.SPBean.Keys.Pair.Value)get_store().find_element_user(VALUE$0, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.spbean.v0001.SPBeanDocument.SPBean.Keys.Pair.Value)get_store().add_element_user(VALUE$0);
                      }
                      target.set(value);
                    }
                }
                
                /**
                 * Appends and returns a new empty "Value" element
                 */
                public tr.com.mkk.ksp.common.message.spbean.v0001.SPBeanDocument.SPBean.Keys.Pair.Value addNewValue()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.spbean.v0001.SPBeanDocument.SPBean.Keys.Pair.Value target = null;
                      target = (tr.com.mkk.ksp.common.message.spbean.v0001.SPBeanDocument.SPBean.Keys.Pair.Value)get_store().add_element_user(VALUE$0);
                      return target;
                    }
                }
                
                /**
                 * Gets the "Name" attribute
                 */
                public java.lang.String getName()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_attribute_user(NAME$2);
                      if (target == null)
                      {
                        return null;
                      }
                      return target.getStringValue();
                    }
                }
                
                /**
                 * Gets (as xml) the "Name" attribute
                 */
                public org.apache.xmlbeans.XmlString xgetName()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.XmlString target = null;
                      target = (org.apache.xmlbeans.XmlString)get_store().find_attribute_user(NAME$2);
                      return target;
                    }
                }
                
                /**
                 * Sets the "Name" attribute
                 */
                public void setName(java.lang.String name)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_attribute_user(NAME$2);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_attribute_user(NAME$2);
                      }
                      target.setStringValue(name);
                    }
                }
                
                /**
                 * Sets (as xml) the "Name" attribute
                 */
                public void xsetName(org.apache.xmlbeans.XmlString name)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.XmlString target = null;
                      target = (org.apache.xmlbeans.XmlString)get_store().find_attribute_user(NAME$2);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.XmlString)get_store().add_attribute_user(NAME$2);
                      }
                      target.set(name);
                    }
                }
                /**
                 * An XML Value(@http://ksp.mkk.com.tr/common/message/spbean/v0_001).
                 *
                 * This is an atomic type that is a restriction of tr.com.mkk.ksp.common.message.spbean.v0001.SPBeanDocument$SPBean$Keys$Pair$Value.
                 */
                public static class ValueImpl extends org.apache.xmlbeans.impl.values.JavaStringHolderEx implements tr.com.mkk.ksp.common.message.spbean.v0001.SPBeanDocument.SPBean.Keys.Pair.Value
                {
                    private static final long serialVersionUID = 1L;
                    
                    public ValueImpl(org.apache.xmlbeans.SchemaType sType)
                    {
                      super(sType, true);
                    }
                    
                    protected ValueImpl(org.apache.xmlbeans.SchemaType sType, boolean b)
                    {
                      super(sType, b);
                    }
                    
                    private static final javax.xml.namespace.QName ROW$0 = 
                      new javax.xml.namespace.QName("", "Row");
                    private static final javax.xml.namespace.QName COL$2 = 
                      new javax.xml.namespace.QName("", "Col");
                    
                    
                    /**
                     * Gets the "Row" attribute
                     */
                    public java.math.BigInteger getRow()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_attribute_user(ROW$0);
                        if (target == null)
                        {
                          return null;
                        }
                        return target.getBigIntegerValue();
                      }
                    }
                    
                    /**
                     * Gets (as xml) the "Row" attribute
                     */
                    public org.apache.xmlbeans.XmlNonNegativeInteger xgetRow()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.XmlNonNegativeInteger target = null;
                        target = (org.apache.xmlbeans.XmlNonNegativeInteger)get_store().find_attribute_user(ROW$0);
                        return target;
                      }
                    }
                    
                    /**
                     * True if has "Row" attribute
                     */
                    public boolean isSetRow()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        return get_store().find_attribute_user(ROW$0) != null;
                      }
                    }
                    
                    /**
                     * Sets the "Row" attribute
                     */
                    public void setRow(java.math.BigInteger row)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_attribute_user(ROW$0);
                        if (target == null)
                        {
                          target = (org.apache.xmlbeans.SimpleValue)get_store().add_attribute_user(ROW$0);
                        }
                        target.setBigIntegerValue(row);
                      }
                    }
                    
                    /**
                     * Sets (as xml) the "Row" attribute
                     */
                    public void xsetRow(org.apache.xmlbeans.XmlNonNegativeInteger row)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.XmlNonNegativeInteger target = null;
                        target = (org.apache.xmlbeans.XmlNonNegativeInteger)get_store().find_attribute_user(ROW$0);
                        if (target == null)
                        {
                          target = (org.apache.xmlbeans.XmlNonNegativeInteger)get_store().add_attribute_user(ROW$0);
                        }
                        target.set(row);
                      }
                    }
                    
                    /**
                     * Unsets the "Row" attribute
                     */
                    public void unsetRow()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        get_store().remove_attribute(ROW$0);
                      }
                    }
                    
                    /**
                     * Gets the "Col" attribute
                     */
                    public java.lang.String getCol()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_attribute_user(COL$2);
                        if (target == null)
                        {
                          return null;
                        }
                        return target.getStringValue();
                      }
                    }
                    
                    /**
                     * Gets (as xml) the "Col" attribute
                     */
                    public org.apache.xmlbeans.XmlString xgetCol()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.XmlString target = null;
                        target = (org.apache.xmlbeans.XmlString)get_store().find_attribute_user(COL$2);
                        return target;
                      }
                    }
                    
                    /**
                     * True if has "Col" attribute
                     */
                    public boolean isSetCol()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        return get_store().find_attribute_user(COL$2) != null;
                      }
                    }
                    
                    /**
                     * Sets the "Col" attribute
                     */
                    public void setCol(java.lang.String col)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_attribute_user(COL$2);
                        if (target == null)
                        {
                          target = (org.apache.xmlbeans.SimpleValue)get_store().add_attribute_user(COL$2);
                        }
                        target.setStringValue(col);
                      }
                    }
                    
                    /**
                     * Sets (as xml) the "Col" attribute
                     */
                    public void xsetCol(org.apache.xmlbeans.XmlString col)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.XmlString target = null;
                        target = (org.apache.xmlbeans.XmlString)get_store().find_attribute_user(COL$2);
                        if (target == null)
                        {
                          target = (org.apache.xmlbeans.XmlString)get_store().add_attribute_user(COL$2);
                        }
                        target.set(col);
                      }
                    }
                    
                    /**
                     * Unsets the "Col" attribute
                     */
                    public void unsetCol()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        get_store().remove_attribute(COL$2);
                      }
                    }
                }
            }
            /**
             * An XML Vector(@http://ksp.mkk.com.tr/common/message/spbean/v0_001).
             *
             * This is a complex type.
             */
            public static class VectorImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.common.message.spbean.v0001.SPBeanDocument.SPBean.Keys.Vector
            {
                private static final long serialVersionUID = 1L;
                
                public VectorImpl(org.apache.xmlbeans.SchemaType sType)
                {
                    super(sType);
                }
                
                private static final javax.xml.namespace.QName SIZE$0 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/common/message/spbean/v0_001", "Size");
                private static final javax.xml.namespace.QName VALUES$2 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/common/message/spbean/v0_001", "Values");
                private static final javax.xml.namespace.QName NAME$4 = 
                    new javax.xml.namespace.QName("", "Name");
                
                
                /**
                 * Gets the "Size" element
                 */
                public java.math.BigInteger getSize()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SIZE$0, 0);
                      if (target == null)
                      {
                        return null;
                      }
                      return target.getBigIntegerValue();
                    }
                }
                
                /**
                 * Gets (as xml) the "Size" element
                 */
                public org.apache.xmlbeans.XmlPositiveInteger xgetSize()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.XmlPositiveInteger target = null;
                      target = (org.apache.xmlbeans.XmlPositiveInteger)get_store().find_element_user(SIZE$0, 0);
                      return target;
                    }
                }
                
                /**
                 * Sets the "Size" element
                 */
                public void setSize(java.math.BigInteger size)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SIZE$0, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(SIZE$0);
                      }
                      target.setBigIntegerValue(size);
                    }
                }
                
                /**
                 * Sets (as xml) the "Size" element
                 */
                public void xsetSize(org.apache.xmlbeans.XmlPositiveInteger size)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.XmlPositiveInteger target = null;
                      target = (org.apache.xmlbeans.XmlPositiveInteger)get_store().find_element_user(SIZE$0, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.XmlPositiveInteger)get_store().add_element_user(SIZE$0);
                      }
                      target.set(size);
                    }
                }
                
                /**
                 * Gets the "Values" element
                 */
                public tr.com.mkk.ksp.common.message.spbean.v0001.SPBeanDocument.SPBean.Keys.Vector.Values getValues()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.spbean.v0001.SPBeanDocument.SPBean.Keys.Vector.Values target = null;
                      target = (tr.com.mkk.ksp.common.message.spbean.v0001.SPBeanDocument.SPBean.Keys.Vector.Values)get_store().find_element_user(VALUES$2, 0);
                      if (target == null)
                      {
                        return null;
                      }
                      return target;
                    }
                }
                
                /**
                 * Sets the "Values" element
                 */
                public void setValues(tr.com.mkk.ksp.common.message.spbean.v0001.SPBeanDocument.SPBean.Keys.Vector.Values values)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.spbean.v0001.SPBeanDocument.SPBean.Keys.Vector.Values target = null;
                      target = (tr.com.mkk.ksp.common.message.spbean.v0001.SPBeanDocument.SPBean.Keys.Vector.Values)get_store().find_element_user(VALUES$2, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.spbean.v0001.SPBeanDocument.SPBean.Keys.Vector.Values)get_store().add_element_user(VALUES$2);
                      }
                      target.set(values);
                    }
                }
                
                /**
                 * Appends and returns a new empty "Values" element
                 */
                public tr.com.mkk.ksp.common.message.spbean.v0001.SPBeanDocument.SPBean.Keys.Vector.Values addNewValues()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.spbean.v0001.SPBeanDocument.SPBean.Keys.Vector.Values target = null;
                      target = (tr.com.mkk.ksp.common.message.spbean.v0001.SPBeanDocument.SPBean.Keys.Vector.Values)get_store().add_element_user(VALUES$2);
                      return target;
                    }
                }
                
                /**
                 * Gets the "Name" attribute
                 */
                public java.lang.String getName()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_attribute_user(NAME$4);
                      if (target == null)
                      {
                        return null;
                      }
                      return target.getStringValue();
                    }
                }
                
                /**
                 * Gets (as xml) the "Name" attribute
                 */
                public org.apache.xmlbeans.XmlString xgetName()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.XmlString target = null;
                      target = (org.apache.xmlbeans.XmlString)get_store().find_attribute_user(NAME$4);
                      return target;
                    }
                }
                
                /**
                 * Sets the "Name" attribute
                 */
                public void setName(java.lang.String name)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_attribute_user(NAME$4);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_attribute_user(NAME$4);
                      }
                      target.setStringValue(name);
                    }
                }
                
                /**
                 * Sets (as xml) the "Name" attribute
                 */
                public void xsetName(org.apache.xmlbeans.XmlString name)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.XmlString target = null;
                      target = (org.apache.xmlbeans.XmlString)get_store().find_attribute_user(NAME$4);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.XmlString)get_store().add_attribute_user(NAME$4);
                      }
                      target.set(name);
                    }
                }
                /**
                 * An XML Values(@http://ksp.mkk.com.tr/common/message/spbean/v0_001).
                 *
                 * This is a complex type.
                 */
                public static class ValuesImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.common.message.spbean.v0001.SPBeanDocument.SPBean.Keys.Vector.Values
                {
                    private static final long serialVersionUID = 1L;
                    
                    public ValuesImpl(org.apache.xmlbeans.SchemaType sType)
                    {
                      super(sType);
                    }
                    
                    private static final javax.xml.namespace.QName VALUE$0 = 
                      new javax.xml.namespace.QName("http://ksp.mkk.com.tr/common/message/spbean/v0_001", "Value");
                    
                    
                    /**
                     * Gets array of all "Value" elements
                     */
                    public tr.com.mkk.ksp.common.message.spbean.v0001.SPBeanDocument.SPBean.Keys.Vector.Values.Value[] getValueArray()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        java.util.List targetList = new java.util.ArrayList();
                        get_store().find_all_element_users(VALUE$0, targetList);
                        tr.com.mkk.ksp.common.message.spbean.v0001.SPBeanDocument.SPBean.Keys.Vector.Values.Value[] result = new tr.com.mkk.ksp.common.message.spbean.v0001.SPBeanDocument.SPBean.Keys.Vector.Values.Value[targetList.size()];
                        targetList.toArray(result);
                        return result;
                      }
                    }
                    
                    /**
                     * Gets ith "Value" element
                     */
                    public tr.com.mkk.ksp.common.message.spbean.v0001.SPBeanDocument.SPBean.Keys.Vector.Values.Value getValueArray(int i)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.spbean.v0001.SPBeanDocument.SPBean.Keys.Vector.Values.Value target = null;
                        target = (tr.com.mkk.ksp.common.message.spbean.v0001.SPBeanDocument.SPBean.Keys.Vector.Values.Value)get_store().find_element_user(VALUE$0, i);
                        if (target == null)
                        {
                          throw new IndexOutOfBoundsException();
                        }
                        return target;
                      }
                    }
                    
                    /**
                     * Returns number of "Value" element
                     */
                    public int sizeOfValueArray()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        return get_store().count_elements(VALUE$0);
                      }
                    }
                    
                    /**
                     * Sets array of all "Value" element
                     */
                    public void setValueArray(tr.com.mkk.ksp.common.message.spbean.v0001.SPBeanDocument.SPBean.Keys.Vector.Values.Value[] valueArray)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        arraySetterHelper(valueArray, VALUE$0);
                      }
                    }
                    
                    /**
                     * Sets ith "Value" element
                     */
                    public void setValueArray(int i, tr.com.mkk.ksp.common.message.spbean.v0001.SPBeanDocument.SPBean.Keys.Vector.Values.Value value)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.spbean.v0001.SPBeanDocument.SPBean.Keys.Vector.Values.Value target = null;
                        target = (tr.com.mkk.ksp.common.message.spbean.v0001.SPBeanDocument.SPBean.Keys.Vector.Values.Value)get_store().find_element_user(VALUE$0, i);
                        if (target == null)
                        {
                          throw new IndexOutOfBoundsException();
                        }
                        target.set(value);
                      }
                    }
                    
                    /**
                     * Inserts and returns a new empty value (as xml) as the ith "Value" element
                     */
                    public tr.com.mkk.ksp.common.message.spbean.v0001.SPBeanDocument.SPBean.Keys.Vector.Values.Value insertNewValue(int i)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.spbean.v0001.SPBeanDocument.SPBean.Keys.Vector.Values.Value target = null;
                        target = (tr.com.mkk.ksp.common.message.spbean.v0001.SPBeanDocument.SPBean.Keys.Vector.Values.Value)get_store().insert_element_user(VALUE$0, i);
                        return target;
                      }
                    }
                    
                    /**
                     * Appends and returns a new empty value (as xml) as the last "Value" element
                     */
                    public tr.com.mkk.ksp.common.message.spbean.v0001.SPBeanDocument.SPBean.Keys.Vector.Values.Value addNewValue()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.spbean.v0001.SPBeanDocument.SPBean.Keys.Vector.Values.Value target = null;
                        target = (tr.com.mkk.ksp.common.message.spbean.v0001.SPBeanDocument.SPBean.Keys.Vector.Values.Value)get_store().add_element_user(VALUE$0);
                        return target;
                      }
                    }
                    
                    /**
                     * Removes the ith "Value" element
                     */
                    public void removeValue(int i)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        get_store().remove_element(VALUE$0, i);
                      }
                    }
                    /**
                     * An XML Value(@http://ksp.mkk.com.tr/common/message/spbean/v0_001).
                     *
                     * This is an atomic type that is a restriction of tr.com.mkk.ksp.common.message.spbean.v0001.SPBeanDocument$SPBean$Keys$Vector$Values$Value.
                     */
                    public static class ValueImpl extends org.apache.xmlbeans.impl.values.JavaStringHolderEx implements tr.com.mkk.ksp.common.message.spbean.v0001.SPBeanDocument.SPBean.Keys.Vector.Values.Value
                    {
                      private static final long serialVersionUID = 1L;
                      
                      public ValueImpl(org.apache.xmlbeans.SchemaType sType)
                      {
                        super(sType, true);
                      }
                      
                      protected ValueImpl(org.apache.xmlbeans.SchemaType sType, boolean b)
                      {
                        super(sType, b);
                      }
                      
                      private static final javax.xml.namespace.QName ROW$0 = 
                        new javax.xml.namespace.QName("", "Row");
                      private static final javax.xml.namespace.QName COL$2 = 
                        new javax.xml.namespace.QName("", "Col");
                      
                      
                      /**
                       * Gets the "Row" attribute
                       */
                      public java.math.BigInteger getRow()
                      {
                        synchronized (monitor())
                        {
                          check_orphaned();
                          org.apache.xmlbeans.SimpleValue target = null;
                          target = (org.apache.xmlbeans.SimpleValue)get_store().find_attribute_user(ROW$0);
                          if (target == null)
                          {
                            return null;
                          }
                          return target.getBigIntegerValue();
                        }
                      }
                      
                      /**
                       * Gets (as xml) the "Row" attribute
                       */
                      public org.apache.xmlbeans.XmlNonNegativeInteger xgetRow()
                      {
                        synchronized (monitor())
                        {
                          check_orphaned();
                          org.apache.xmlbeans.XmlNonNegativeInteger target = null;
                          target = (org.apache.xmlbeans.XmlNonNegativeInteger)get_store().find_attribute_user(ROW$0);
                          return target;
                        }
                      }
                      
                      /**
                       * True if has "Row" attribute
                       */
                      public boolean isSetRow()
                      {
                        synchronized (monitor())
                        {
                          check_orphaned();
                          return get_store().find_attribute_user(ROW$0) != null;
                        }
                      }
                      
                      /**
                       * Sets the "Row" attribute
                       */
                      public void setRow(java.math.BigInteger row)
                      {
                        synchronized (monitor())
                        {
                          check_orphaned();
                          org.apache.xmlbeans.SimpleValue target = null;
                          target = (org.apache.xmlbeans.SimpleValue)get_store().find_attribute_user(ROW$0);
                          if (target == null)
                          {
                            target = (org.apache.xmlbeans.SimpleValue)get_store().add_attribute_user(ROW$0);
                          }
                          target.setBigIntegerValue(row);
                        }
                      }
                      
                      /**
                       * Sets (as xml) the "Row" attribute
                       */
                      public void xsetRow(org.apache.xmlbeans.XmlNonNegativeInteger row)
                      {
                        synchronized (monitor())
                        {
                          check_orphaned();
                          org.apache.xmlbeans.XmlNonNegativeInteger target = null;
                          target = (org.apache.xmlbeans.XmlNonNegativeInteger)get_store().find_attribute_user(ROW$0);
                          if (target == null)
                          {
                            target = (org.apache.xmlbeans.XmlNonNegativeInteger)get_store().add_attribute_user(ROW$0);
                          }
                          target.set(row);
                        }
                      }
                      
                      /**
                       * Unsets the "Row" attribute
                       */
                      public void unsetRow()
                      {
                        synchronized (monitor())
                        {
                          check_orphaned();
                          get_store().remove_attribute(ROW$0);
                        }
                      }
                      
                      /**
                       * Gets the "Col" attribute
                       */
                      public java.lang.String getCol()
                      {
                        synchronized (monitor())
                        {
                          check_orphaned();
                          org.apache.xmlbeans.SimpleValue target = null;
                          target = (org.apache.xmlbeans.SimpleValue)get_store().find_attribute_user(COL$2);
                          if (target == null)
                          {
                            return null;
                          }
                          return target.getStringValue();
                        }
                      }
                      
                      /**
                       * Gets (as xml) the "Col" attribute
                       */
                      public org.apache.xmlbeans.XmlString xgetCol()
                      {
                        synchronized (monitor())
                        {
                          check_orphaned();
                          org.apache.xmlbeans.XmlString target = null;
                          target = (org.apache.xmlbeans.XmlString)get_store().find_attribute_user(COL$2);
                          return target;
                        }
                      }
                      
                      /**
                       * True if has "Col" attribute
                       */
                      public boolean isSetCol()
                      {
                        synchronized (monitor())
                        {
                          check_orphaned();
                          return get_store().find_attribute_user(COL$2) != null;
                        }
                      }
                      
                      /**
                       * Sets the "Col" attribute
                       */
                      public void setCol(java.lang.String col)
                      {
                        synchronized (monitor())
                        {
                          check_orphaned();
                          org.apache.xmlbeans.SimpleValue target = null;
                          target = (org.apache.xmlbeans.SimpleValue)get_store().find_attribute_user(COL$2);
                          if (target == null)
                          {
                            target = (org.apache.xmlbeans.SimpleValue)get_store().add_attribute_user(COL$2);
                          }
                          target.setStringValue(col);
                        }
                      }
                      
                      /**
                       * Sets (as xml) the "Col" attribute
                       */
                      public void xsetCol(org.apache.xmlbeans.XmlString col)
                      {
                        synchronized (monitor())
                        {
                          check_orphaned();
                          org.apache.xmlbeans.XmlString target = null;
                          target = (org.apache.xmlbeans.XmlString)get_store().find_attribute_user(COL$2);
                          if (target == null)
                          {
                            target = (org.apache.xmlbeans.XmlString)get_store().add_attribute_user(COL$2);
                          }
                          target.set(col);
                        }
                      }
                      
                      /**
                       * Unsets the "Col" attribute
                       */
                      public void unsetCol()
                      {
                        synchronized (monitor())
                        {
                          check_orphaned();
                          get_store().remove_attribute(COL$2);
                        }
                      }
                    }
                }
            }
            /**
             * An XML Matrix(@http://ksp.mkk.com.tr/common/message/spbean/v0_001).
             *
             * This is a complex type.
             */
            public static class MatrixImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.common.message.spbean.v0001.SPBeanDocument.SPBean.Keys.Matrix
            {
                private static final long serialVersionUID = 1L;
                
                public MatrixImpl(org.apache.xmlbeans.SchemaType sType)
                {
                    super(sType);
                }
                
                private static final javax.xml.namespace.QName SIZE$0 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/common/message/spbean/v0_001", "Size");
                private static final javax.xml.namespace.QName VALUES$2 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/common/message/spbean/v0_001", "Values");
                private static final javax.xml.namespace.QName NAME$4 = 
                    new javax.xml.namespace.QName("", "Name");
                
                
                /**
                 * Gets the "Size" element
                 */
                public java.math.BigInteger getSize()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SIZE$0, 0);
                      if (target == null)
                      {
                        return null;
                      }
                      return target.getBigIntegerValue();
                    }
                }
                
                /**
                 * Gets (as xml) the "Size" element
                 */
                public org.apache.xmlbeans.XmlPositiveInteger xgetSize()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.XmlPositiveInteger target = null;
                      target = (org.apache.xmlbeans.XmlPositiveInteger)get_store().find_element_user(SIZE$0, 0);
                      return target;
                    }
                }
                
                /**
                 * Sets the "Size" element
                 */
                public void setSize(java.math.BigInteger size)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SIZE$0, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(SIZE$0);
                      }
                      target.setBigIntegerValue(size);
                    }
                }
                
                /**
                 * Sets (as xml) the "Size" element
                 */
                public void xsetSize(org.apache.xmlbeans.XmlPositiveInteger size)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.XmlPositiveInteger target = null;
                      target = (org.apache.xmlbeans.XmlPositiveInteger)get_store().find_element_user(SIZE$0, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.XmlPositiveInteger)get_store().add_element_user(SIZE$0);
                      }
                      target.set(size);
                    }
                }
                
                /**
                 * Gets the "Values" element
                 */
                public tr.com.mkk.ksp.common.message.spbean.v0001.SPBeanDocument.SPBean.Keys.Matrix.Values getValues()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.spbean.v0001.SPBeanDocument.SPBean.Keys.Matrix.Values target = null;
                      target = (tr.com.mkk.ksp.common.message.spbean.v0001.SPBeanDocument.SPBean.Keys.Matrix.Values)get_store().find_element_user(VALUES$2, 0);
                      if (target == null)
                      {
                        return null;
                      }
                      return target;
                    }
                }
                
                /**
                 * Sets the "Values" element
                 */
                public void setValues(tr.com.mkk.ksp.common.message.spbean.v0001.SPBeanDocument.SPBean.Keys.Matrix.Values values)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.spbean.v0001.SPBeanDocument.SPBean.Keys.Matrix.Values target = null;
                      target = (tr.com.mkk.ksp.common.message.spbean.v0001.SPBeanDocument.SPBean.Keys.Matrix.Values)get_store().find_element_user(VALUES$2, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.spbean.v0001.SPBeanDocument.SPBean.Keys.Matrix.Values)get_store().add_element_user(VALUES$2);
                      }
                      target.set(values);
                    }
                }
                
                /**
                 * Appends and returns a new empty "Values" element
                 */
                public tr.com.mkk.ksp.common.message.spbean.v0001.SPBeanDocument.SPBean.Keys.Matrix.Values addNewValues()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.spbean.v0001.SPBeanDocument.SPBean.Keys.Matrix.Values target = null;
                      target = (tr.com.mkk.ksp.common.message.spbean.v0001.SPBeanDocument.SPBean.Keys.Matrix.Values)get_store().add_element_user(VALUES$2);
                      return target;
                    }
                }
                
                /**
                 * Gets the "Name" attribute
                 */
                public java.lang.String getName()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_attribute_user(NAME$4);
                      if (target == null)
                      {
                        return null;
                      }
                      return target.getStringValue();
                    }
                }
                
                /**
                 * Gets (as xml) the "Name" attribute
                 */
                public org.apache.xmlbeans.XmlString xgetName()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.XmlString target = null;
                      target = (org.apache.xmlbeans.XmlString)get_store().find_attribute_user(NAME$4);
                      return target;
                    }
                }
                
                /**
                 * Sets the "Name" attribute
                 */
                public void setName(java.lang.String name)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_attribute_user(NAME$4);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_attribute_user(NAME$4);
                      }
                      target.setStringValue(name);
                    }
                }
                
                /**
                 * Sets (as xml) the "Name" attribute
                 */
                public void xsetName(org.apache.xmlbeans.XmlString name)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.XmlString target = null;
                      target = (org.apache.xmlbeans.XmlString)get_store().find_attribute_user(NAME$4);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.XmlString)get_store().add_attribute_user(NAME$4);
                      }
                      target.set(name);
                    }
                }
                /**
                 * An XML Values(@http://ksp.mkk.com.tr/common/message/spbean/v0_001).
                 *
                 * This is a complex type.
                 */
                public static class ValuesImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.common.message.spbean.v0001.SPBeanDocument.SPBean.Keys.Matrix.Values
                {
                    private static final long serialVersionUID = 1L;
                    
                    public ValuesImpl(org.apache.xmlbeans.SchemaType sType)
                    {
                      super(sType);
                    }
                    
                    private static final javax.xml.namespace.QName VALUE$0 = 
                      new javax.xml.namespace.QName("http://ksp.mkk.com.tr/common/message/spbean/v0_001", "Value");
                    
                    
                    /**
                     * Gets array of all "Value" elements
                     */
                    public tr.com.mkk.ksp.common.message.spbean.v0001.SPBeanDocument.SPBean.Keys.Matrix.Values.Value[] getValueArray()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        java.util.List targetList = new java.util.ArrayList();
                        get_store().find_all_element_users(VALUE$0, targetList);
                        tr.com.mkk.ksp.common.message.spbean.v0001.SPBeanDocument.SPBean.Keys.Matrix.Values.Value[] result = new tr.com.mkk.ksp.common.message.spbean.v0001.SPBeanDocument.SPBean.Keys.Matrix.Values.Value[targetList.size()];
                        targetList.toArray(result);
                        return result;
                      }
                    }
                    
                    /**
                     * Gets ith "Value" element
                     */
                    public tr.com.mkk.ksp.common.message.spbean.v0001.SPBeanDocument.SPBean.Keys.Matrix.Values.Value getValueArray(int i)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.spbean.v0001.SPBeanDocument.SPBean.Keys.Matrix.Values.Value target = null;
                        target = (tr.com.mkk.ksp.common.message.spbean.v0001.SPBeanDocument.SPBean.Keys.Matrix.Values.Value)get_store().find_element_user(VALUE$0, i);
                        if (target == null)
                        {
                          throw new IndexOutOfBoundsException();
                        }
                        return target;
                      }
                    }
                    
                    /**
                     * Returns number of "Value" element
                     */
                    public int sizeOfValueArray()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        return get_store().count_elements(VALUE$0);
                      }
                    }
                    
                    /**
                     * Sets array of all "Value" element
                     */
                    public void setValueArray(tr.com.mkk.ksp.common.message.spbean.v0001.SPBeanDocument.SPBean.Keys.Matrix.Values.Value[] valueArray)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        arraySetterHelper(valueArray, VALUE$0);
                      }
                    }
                    
                    /**
                     * Sets ith "Value" element
                     */
                    public void setValueArray(int i, tr.com.mkk.ksp.common.message.spbean.v0001.SPBeanDocument.SPBean.Keys.Matrix.Values.Value value)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.spbean.v0001.SPBeanDocument.SPBean.Keys.Matrix.Values.Value target = null;
                        target = (tr.com.mkk.ksp.common.message.spbean.v0001.SPBeanDocument.SPBean.Keys.Matrix.Values.Value)get_store().find_element_user(VALUE$0, i);
                        if (target == null)
                        {
                          throw new IndexOutOfBoundsException();
                        }
                        target.set(value);
                      }
                    }
                    
                    /**
                     * Inserts and returns a new empty value (as xml) as the ith "Value" element
                     */
                    public tr.com.mkk.ksp.common.message.spbean.v0001.SPBeanDocument.SPBean.Keys.Matrix.Values.Value insertNewValue(int i)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.spbean.v0001.SPBeanDocument.SPBean.Keys.Matrix.Values.Value target = null;
                        target = (tr.com.mkk.ksp.common.message.spbean.v0001.SPBeanDocument.SPBean.Keys.Matrix.Values.Value)get_store().insert_element_user(VALUE$0, i);
                        return target;
                      }
                    }
                    
                    /**
                     * Appends and returns a new empty value (as xml) as the last "Value" element
                     */
                    public tr.com.mkk.ksp.common.message.spbean.v0001.SPBeanDocument.SPBean.Keys.Matrix.Values.Value addNewValue()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.spbean.v0001.SPBeanDocument.SPBean.Keys.Matrix.Values.Value target = null;
                        target = (tr.com.mkk.ksp.common.message.spbean.v0001.SPBeanDocument.SPBean.Keys.Matrix.Values.Value)get_store().add_element_user(VALUE$0);
                        return target;
                      }
                    }
                    
                    /**
                     * Removes the ith "Value" element
                     */
                    public void removeValue(int i)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        get_store().remove_element(VALUE$0, i);
                      }
                    }
                    /**
                     * An XML Value(@http://ksp.mkk.com.tr/common/message/spbean/v0_001).
                     *
                     * This is an atomic type that is a restriction of tr.com.mkk.ksp.common.message.spbean.v0001.SPBeanDocument$SPBean$Keys$Matrix$Values$Value.
                     */
                    public static class ValueImpl extends org.apache.xmlbeans.impl.values.JavaStringHolderEx implements tr.com.mkk.ksp.common.message.spbean.v0001.SPBeanDocument.SPBean.Keys.Matrix.Values.Value
                    {
                      private static final long serialVersionUID = 1L;
                      
                      public ValueImpl(org.apache.xmlbeans.SchemaType sType)
                      {
                        super(sType, true);
                      }
                      
                      protected ValueImpl(org.apache.xmlbeans.SchemaType sType, boolean b)
                      {
                        super(sType, b);
                      }
                      
                      private static final javax.xml.namespace.QName ROW$0 = 
                        new javax.xml.namespace.QName("", "Row");
                      private static final javax.xml.namespace.QName COL$2 = 
                        new javax.xml.namespace.QName("", "Col");
                      
                      
                      /**
                       * Gets the "Row" attribute
                       */
                      public java.math.BigInteger getRow()
                      {
                        synchronized (monitor())
                        {
                          check_orphaned();
                          org.apache.xmlbeans.SimpleValue target = null;
                          target = (org.apache.xmlbeans.SimpleValue)get_store().find_attribute_user(ROW$0);
                          if (target == null)
                          {
                            return null;
                          }
                          return target.getBigIntegerValue();
                        }
                      }
                      
                      /**
                       * Gets (as xml) the "Row" attribute
                       */
                      public org.apache.xmlbeans.XmlNonNegativeInteger xgetRow()
                      {
                        synchronized (monitor())
                        {
                          check_orphaned();
                          org.apache.xmlbeans.XmlNonNegativeInteger target = null;
                          target = (org.apache.xmlbeans.XmlNonNegativeInteger)get_store().find_attribute_user(ROW$0);
                          return target;
                        }
                      }
                      
                      /**
                       * True if has "Row" attribute
                       */
                      public boolean isSetRow()
                      {
                        synchronized (monitor())
                        {
                          check_orphaned();
                          return get_store().find_attribute_user(ROW$0) != null;
                        }
                      }
                      
                      /**
                       * Sets the "Row" attribute
                       */
                      public void setRow(java.math.BigInteger row)
                      {
                        synchronized (monitor())
                        {
                          check_orphaned();
                          org.apache.xmlbeans.SimpleValue target = null;
                          target = (org.apache.xmlbeans.SimpleValue)get_store().find_attribute_user(ROW$0);
                          if (target == null)
                          {
                            target = (org.apache.xmlbeans.SimpleValue)get_store().add_attribute_user(ROW$0);
                          }
                          target.setBigIntegerValue(row);
                        }
                      }
                      
                      /**
                       * Sets (as xml) the "Row" attribute
                       */
                      public void xsetRow(org.apache.xmlbeans.XmlNonNegativeInteger row)
                      {
                        synchronized (monitor())
                        {
                          check_orphaned();
                          org.apache.xmlbeans.XmlNonNegativeInteger target = null;
                          target = (org.apache.xmlbeans.XmlNonNegativeInteger)get_store().find_attribute_user(ROW$0);
                          if (target == null)
                          {
                            target = (org.apache.xmlbeans.XmlNonNegativeInteger)get_store().add_attribute_user(ROW$0);
                          }
                          target.set(row);
                        }
                      }
                      
                      /**
                       * Unsets the "Row" attribute
                       */
                      public void unsetRow()
                      {
                        synchronized (monitor())
                        {
                          check_orphaned();
                          get_store().remove_attribute(ROW$0);
                        }
                      }
                      
                      /**
                       * Gets the "Col" attribute
                       */
                      public java.lang.String getCol()
                      {
                        synchronized (monitor())
                        {
                          check_orphaned();
                          org.apache.xmlbeans.SimpleValue target = null;
                          target = (org.apache.xmlbeans.SimpleValue)get_store().find_attribute_user(COL$2);
                          if (target == null)
                          {
                            return null;
                          }
                          return target.getStringValue();
                        }
                      }
                      
                      /**
                       * Gets (as xml) the "Col" attribute
                       */
                      public org.apache.xmlbeans.XmlString xgetCol()
                      {
                        synchronized (monitor())
                        {
                          check_orphaned();
                          org.apache.xmlbeans.XmlString target = null;
                          target = (org.apache.xmlbeans.XmlString)get_store().find_attribute_user(COL$2);
                          return target;
                        }
                      }
                      
                      /**
                       * True if has "Col" attribute
                       */
                      public boolean isSetCol()
                      {
                        synchronized (monitor())
                        {
                          check_orphaned();
                          return get_store().find_attribute_user(COL$2) != null;
                        }
                      }
                      
                      /**
                       * Sets the "Col" attribute
                       */
                      public void setCol(java.lang.String col)
                      {
                        synchronized (monitor())
                        {
                          check_orphaned();
                          org.apache.xmlbeans.SimpleValue target = null;
                          target = (org.apache.xmlbeans.SimpleValue)get_store().find_attribute_user(COL$2);
                          if (target == null)
                          {
                            target = (org.apache.xmlbeans.SimpleValue)get_store().add_attribute_user(COL$2);
                          }
                          target.setStringValue(col);
                        }
                      }
                      
                      /**
                       * Sets (as xml) the "Col" attribute
                       */
                      public void xsetCol(org.apache.xmlbeans.XmlString col)
                      {
                        synchronized (monitor())
                        {
                          check_orphaned();
                          org.apache.xmlbeans.XmlString target = null;
                          target = (org.apache.xmlbeans.XmlString)get_store().find_attribute_user(COL$2);
                          if (target == null)
                          {
                            target = (org.apache.xmlbeans.XmlString)get_store().add_attribute_user(COL$2);
                          }
                          target.set(col);
                        }
                      }
                      
                      /**
                       * Unsets the "Col" attribute
                       */
                      public void unsetCol()
                      {
                        synchronized (monitor())
                        {
                          check_orphaned();
                          get_store().remove_attribute(COL$2);
                        }
                      }
                    }
                }
            }
        }
    }
}
