/*
 * An XML document type.
 * Localname: SPBean
 * Namespace: http://ksp.mkk.com.tr/common/message/spbean/v0_001
 * Java type: tr.com.mkk.ksp.common.message.spbean.v0001.SPBeanDocument
 *
 * Automatically generated - do not modify.
 */
package tr.com.mkk.ksp.common.message.spbean.v0001;


/**
 * A document containing one SPBean(@http://ksp.mkk.com.tr/common/message/spbean/v0_001) element.
 *
 * This is a complex type.
 */
public interface SPBeanDocument extends org.apache.xmlbeans.XmlObject
{
    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(SPBeanDocument.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.s50610E2BB5A4CA5D3CEAC9CE1EAA2C2A").resolveHandle("spbean8507doctype");
    
    /**
     * Gets the "SPBean" element
     */
    tr.com.mkk.ksp.common.message.spbean.v0001.SPBeanDocument.SPBean getSPBean();
    
    /**
     * Sets the "SPBean" element
     */
    void setSPBean(tr.com.mkk.ksp.common.message.spbean.v0001.SPBeanDocument.SPBean spBean);
    
    /**
     * Appends and returns a new empty "SPBean" element
     */
    tr.com.mkk.ksp.common.message.spbean.v0001.SPBeanDocument.SPBean addNewSPBean();
    
    /**
     * An XML SPBean(@http://ksp.mkk.com.tr/common/message/spbean/v0_001).
     *
     * This is a complex type.
     */
    public interface SPBean extends org.apache.xmlbeans.XmlObject
    {
        public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
            org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(SPBean.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.s50610E2BB5A4CA5D3CEAC9CE1EAA2C2A").resolveHandle("spbean9bd0elemtype");
        
        /**
         * Gets the "ServiceName" element
         */
        java.lang.String getServiceName();
        
        /**
         * Gets (as xml) the "ServiceName" element
         */
        org.apache.xmlbeans.XmlString xgetServiceName();
        
        /**
         * True if has "ServiceName" element
         */
        boolean isSetServiceName();
        
        /**
         * Sets the "ServiceName" element
         */
        void setServiceName(java.lang.String serviceName);
        
        /**
         * Sets (as xml) the "ServiceName" element
         */
        void xsetServiceName(org.apache.xmlbeans.XmlString serviceName);
        
        /**
         * Unsets the "ServiceName" element
         */
        void unsetServiceName();
        
        /**
         * Gets the "Keys" element
         */
        tr.com.mkk.ksp.common.message.spbean.v0001.SPBeanDocument.SPBean.Keys getKeys();
        
        /**
         * True if has "Keys" element
         */
        boolean isSetKeys();
        
        /**
         * Sets the "Keys" element
         */
        void setKeys(tr.com.mkk.ksp.common.message.spbean.v0001.SPBeanDocument.SPBean.Keys keys);
        
        /**
         * Appends and returns a new empty "Keys" element
         */
        tr.com.mkk.ksp.common.message.spbean.v0001.SPBeanDocument.SPBean.Keys addNewKeys();
        
        /**
         * Unsets the "Keys" element
         */
        void unsetKeys();
        
        /**
         * An XML Keys(@http://ksp.mkk.com.tr/common/message/spbean/v0_001).
         *
         * This is a complex type.
         */
        public interface Keys extends org.apache.xmlbeans.XmlObject
        {
            public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(Keys.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.s50610E2BB5A4CA5D3CEAC9CE1EAA2C2A").resolveHandle("keys2b20elemtype");
            
            /**
             * Gets array of all "Pair" elements
             */
            tr.com.mkk.ksp.common.message.spbean.v0001.SPBeanDocument.SPBean.Keys.Pair[] getPairArray();
            
            /**
             * Gets ith "Pair" element
             */
            tr.com.mkk.ksp.common.message.spbean.v0001.SPBeanDocument.SPBean.Keys.Pair getPairArray(int i);
            
            /**
             * Returns number of "Pair" element
             */
            int sizeOfPairArray();
            
            /**
             * Sets array of all "Pair" element
             */
            void setPairArray(tr.com.mkk.ksp.common.message.spbean.v0001.SPBeanDocument.SPBean.Keys.Pair[] pairArray);
            
            /**
             * Sets ith "Pair" element
             */
            void setPairArray(int i, tr.com.mkk.ksp.common.message.spbean.v0001.SPBeanDocument.SPBean.Keys.Pair pair);
            
            /**
             * Inserts and returns a new empty value (as xml) as the ith "Pair" element
             */
            tr.com.mkk.ksp.common.message.spbean.v0001.SPBeanDocument.SPBean.Keys.Pair insertNewPair(int i);
            
            /**
             * Appends and returns a new empty value (as xml) as the last "Pair" element
             */
            tr.com.mkk.ksp.common.message.spbean.v0001.SPBeanDocument.SPBean.Keys.Pair addNewPair();
            
            /**
             * Removes the ith "Pair" element
             */
            void removePair(int i);
            
            /**
             * Gets array of all "Vector" elements
             */
            tr.com.mkk.ksp.common.message.spbean.v0001.SPBeanDocument.SPBean.Keys.Vector[] getVectorArray();
            
            /**
             * Gets ith "Vector" element
             */
            tr.com.mkk.ksp.common.message.spbean.v0001.SPBeanDocument.SPBean.Keys.Vector getVectorArray(int i);
            
            /**
             * Returns number of "Vector" element
             */
            int sizeOfVectorArray();
            
            /**
             * Sets array of all "Vector" element
             */
            void setVectorArray(tr.com.mkk.ksp.common.message.spbean.v0001.SPBeanDocument.SPBean.Keys.Vector[] vectorArray);
            
            /**
             * Sets ith "Vector" element
             */
            void setVectorArray(int i, tr.com.mkk.ksp.common.message.spbean.v0001.SPBeanDocument.SPBean.Keys.Vector vector);
            
            /**
             * Inserts and returns a new empty value (as xml) as the ith "Vector" element
             */
            tr.com.mkk.ksp.common.message.spbean.v0001.SPBeanDocument.SPBean.Keys.Vector insertNewVector(int i);
            
            /**
             * Appends and returns a new empty value (as xml) as the last "Vector" element
             */
            tr.com.mkk.ksp.common.message.spbean.v0001.SPBeanDocument.SPBean.Keys.Vector addNewVector();
            
            /**
             * Removes the ith "Vector" element
             */
            void removeVector(int i);
            
            /**
             * Gets array of all "Matrix" elements
             */
            tr.com.mkk.ksp.common.message.spbean.v0001.SPBeanDocument.SPBean.Keys.Matrix[] getMatrixArray();
            
            /**
             * Gets ith "Matrix" element
             */
            tr.com.mkk.ksp.common.message.spbean.v0001.SPBeanDocument.SPBean.Keys.Matrix getMatrixArray(int i);
            
            /**
             * Returns number of "Matrix" element
             */
            int sizeOfMatrixArray();
            
            /**
             * Sets array of all "Matrix" element
             */
            void setMatrixArray(tr.com.mkk.ksp.common.message.spbean.v0001.SPBeanDocument.SPBean.Keys.Matrix[] matrixArray);
            
            /**
             * Sets ith "Matrix" element
             */
            void setMatrixArray(int i, tr.com.mkk.ksp.common.message.spbean.v0001.SPBeanDocument.SPBean.Keys.Matrix matrix);
            
            /**
             * Inserts and returns a new empty value (as xml) as the ith "Matrix" element
             */
            tr.com.mkk.ksp.common.message.spbean.v0001.SPBeanDocument.SPBean.Keys.Matrix insertNewMatrix(int i);
            
            /**
             * Appends and returns a new empty value (as xml) as the last "Matrix" element
             */
            tr.com.mkk.ksp.common.message.spbean.v0001.SPBeanDocument.SPBean.Keys.Matrix addNewMatrix();
            
            /**
             * Removes the ith "Matrix" element
             */
            void removeMatrix(int i);
            
            /**
             * An XML Pair(@http://ksp.mkk.com.tr/common/message/spbean/v0_001).
             *
             * This is a complex type.
             */
            public interface Pair extends org.apache.xmlbeans.XmlObject
            {
                public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                    org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(Pair.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.s50610E2BB5A4CA5D3CEAC9CE1EAA2C2A").resolveHandle("pair9db6elemtype");
                
                /**
                 * Gets the "Value" element
                 */
                tr.com.mkk.ksp.common.message.spbean.v0001.SPBeanDocument.SPBean.Keys.Pair.Value getValue();
                
                /**
                 * Sets the "Value" element
                 */
                void setValue(tr.com.mkk.ksp.common.message.spbean.v0001.SPBeanDocument.SPBean.Keys.Pair.Value value);
                
                /**
                 * Appends and returns a new empty "Value" element
                 */
                tr.com.mkk.ksp.common.message.spbean.v0001.SPBeanDocument.SPBean.Keys.Pair.Value addNewValue();
                
                /**
                 * Gets the "Name" attribute
                 */
                java.lang.String getName();
                
                /**
                 * Gets (as xml) the "Name" attribute
                 */
                org.apache.xmlbeans.XmlString xgetName();
                
                /**
                 * Sets the "Name" attribute
                 */
                void setName(java.lang.String name);
                
                /**
                 * Sets (as xml) the "Name" attribute
                 */
                void xsetName(org.apache.xmlbeans.XmlString name);
                
                /**
                 * An XML Value(@http://ksp.mkk.com.tr/common/message/spbean/v0_001).
                 *
                 * This is an atomic type that is a restriction of tr.com.mkk.ksp.common.message.spbean.v0001.SPBeanDocument$SPBean$Keys$Pair$Value.
                 */
                public interface Value extends org.apache.xmlbeans.XmlString
                {
                    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                      org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(Value.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.s50610E2BB5A4CA5D3CEAC9CE1EAA2C2A").resolveHandle("valueb2d9elemtype");
                    
                    /**
                     * Gets the "Row" attribute
                     */
                    java.math.BigInteger getRow();
                    
                    /**
                     * Gets (as xml) the "Row" attribute
                     */
                    org.apache.xmlbeans.XmlNonNegativeInteger xgetRow();
                    
                    /**
                     * True if has "Row" attribute
                     */
                    boolean isSetRow();
                    
                    /**
                     * Sets the "Row" attribute
                     */
                    void setRow(java.math.BigInteger row);
                    
                    /**
                     * Sets (as xml) the "Row" attribute
                     */
                    void xsetRow(org.apache.xmlbeans.XmlNonNegativeInteger row);
                    
                    /**
                     * Unsets the "Row" attribute
                     */
                    void unsetRow();
                    
                    /**
                     * Gets the "Col" attribute
                     */
                    java.lang.String getCol();
                    
                    /**
                     * Gets (as xml) the "Col" attribute
                     */
                    org.apache.xmlbeans.XmlString xgetCol();
                    
                    /**
                     * True if has "Col" attribute
                     */
                    boolean isSetCol();
                    
                    /**
                     * Sets the "Col" attribute
                     */
                    void setCol(java.lang.String col);
                    
                    /**
                     * Sets (as xml) the "Col" attribute
                     */
                    void xsetCol(org.apache.xmlbeans.XmlString col);
                    
                    /**
                     * Unsets the "Col" attribute
                     */
                    void unsetCol();
                    
                    /**
                     * A factory class with static methods for creating instances
                     * of this type.
                     */
                    
                    public static final class Factory
                    {
                      public static tr.com.mkk.ksp.common.message.spbean.v0001.SPBeanDocument.SPBean.Keys.Pair.Value newInstance() {
                        return (tr.com.mkk.ksp.common.message.spbean.v0001.SPBeanDocument.SPBean.Keys.Pair.Value) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                      
                      public static tr.com.mkk.ksp.common.message.spbean.v0001.SPBeanDocument.SPBean.Keys.Pair.Value newInstance(org.apache.xmlbeans.XmlOptions options) {
                        return (tr.com.mkk.ksp.common.message.spbean.v0001.SPBeanDocument.SPBean.Keys.Pair.Value) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                      
                      private Factory() { } // No instance of this class allowed
                    }
                }
                
                /**
                 * A factory class with static methods for creating instances
                 * of this type.
                 */
                
                public static final class Factory
                {
                    public static tr.com.mkk.ksp.common.message.spbean.v0001.SPBeanDocument.SPBean.Keys.Pair newInstance() {
                      return (tr.com.mkk.ksp.common.message.spbean.v0001.SPBeanDocument.SPBean.Keys.Pair) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                    
                    public static tr.com.mkk.ksp.common.message.spbean.v0001.SPBeanDocument.SPBean.Keys.Pair newInstance(org.apache.xmlbeans.XmlOptions options) {
                      return (tr.com.mkk.ksp.common.message.spbean.v0001.SPBeanDocument.SPBean.Keys.Pair) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                    
                    private Factory() { } // No instance of this class allowed
                }
            }
            
            /**
             * An XML Vector(@http://ksp.mkk.com.tr/common/message/spbean/v0_001).
             *
             * This is a complex type.
             */
            public interface Vector extends org.apache.xmlbeans.XmlObject
            {
                public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                    org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(Vector.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.s50610E2BB5A4CA5D3CEAC9CE1EAA2C2A").resolveHandle("vectorb09felemtype");
                
                /**
                 * Gets the "Size" element
                 */
                java.math.BigInteger getSize();
                
                /**
                 * Gets (as xml) the "Size" element
                 */
                org.apache.xmlbeans.XmlPositiveInteger xgetSize();
                
                /**
                 * Sets the "Size" element
                 */
                void setSize(java.math.BigInteger size);
                
                /**
                 * Sets (as xml) the "Size" element
                 */
                void xsetSize(org.apache.xmlbeans.XmlPositiveInteger size);
                
                /**
                 * Gets the "Values" element
                 */
                tr.com.mkk.ksp.common.message.spbean.v0001.SPBeanDocument.SPBean.Keys.Vector.Values getValues();
                
                /**
                 * Sets the "Values" element
                 */
                void setValues(tr.com.mkk.ksp.common.message.spbean.v0001.SPBeanDocument.SPBean.Keys.Vector.Values values);
                
                /**
                 * Appends and returns a new empty "Values" element
                 */
                tr.com.mkk.ksp.common.message.spbean.v0001.SPBeanDocument.SPBean.Keys.Vector.Values addNewValues();
                
                /**
                 * Gets the "Name" attribute
                 */
                java.lang.String getName();
                
                /**
                 * Gets (as xml) the "Name" attribute
                 */
                org.apache.xmlbeans.XmlString xgetName();
                
                /**
                 * Sets the "Name" attribute
                 */
                void setName(java.lang.String name);
                
                /**
                 * Sets (as xml) the "Name" attribute
                 */
                void xsetName(org.apache.xmlbeans.XmlString name);
                
                /**
                 * An XML Values(@http://ksp.mkk.com.tr/common/message/spbean/v0_001).
                 *
                 * This is a complex type.
                 */
                public interface Values extends org.apache.xmlbeans.XmlObject
                {
                    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                      org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(Values.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.s50610E2BB5A4CA5D3CEAC9CE1EAA2C2A").resolveHandle("values1781elemtype");
                    
                    /**
                     * Gets array of all "Value" elements
                     */
                    tr.com.mkk.ksp.common.message.spbean.v0001.SPBeanDocument.SPBean.Keys.Vector.Values.Value[] getValueArray();
                    
                    /**
                     * Gets ith "Value" element
                     */
                    tr.com.mkk.ksp.common.message.spbean.v0001.SPBeanDocument.SPBean.Keys.Vector.Values.Value getValueArray(int i);
                    
                    /**
                     * Returns number of "Value" element
                     */
                    int sizeOfValueArray();
                    
                    /**
                     * Sets array of all "Value" element
                     */
                    void setValueArray(tr.com.mkk.ksp.common.message.spbean.v0001.SPBeanDocument.SPBean.Keys.Vector.Values.Value[] valueArray);
                    
                    /**
                     * Sets ith "Value" element
                     */
                    void setValueArray(int i, tr.com.mkk.ksp.common.message.spbean.v0001.SPBeanDocument.SPBean.Keys.Vector.Values.Value value);
                    
                    /**
                     * Inserts and returns a new empty value (as xml) as the ith "Value" element
                     */
                    tr.com.mkk.ksp.common.message.spbean.v0001.SPBeanDocument.SPBean.Keys.Vector.Values.Value insertNewValue(int i);
                    
                    /**
                     * Appends and returns a new empty value (as xml) as the last "Value" element
                     */
                    tr.com.mkk.ksp.common.message.spbean.v0001.SPBeanDocument.SPBean.Keys.Vector.Values.Value addNewValue();
                    
                    /**
                     * Removes the ith "Value" element
                     */
                    void removeValue(int i);
                    
                    /**
                     * An XML Value(@http://ksp.mkk.com.tr/common/message/spbean/v0_001).
                     *
                     * This is an atomic type that is a restriction of tr.com.mkk.ksp.common.message.spbean.v0001.SPBeanDocument$SPBean$Keys$Vector$Values$Value.
                     */
                    public interface Value extends org.apache.xmlbeans.XmlString
                    {
                      public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(Value.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.s50610E2BB5A4CA5D3CEAC9CE1EAA2C2A").resolveHandle("value7e7eelemtype");
                      
                      /**
                       * Gets the "Row" attribute
                       */
                      java.math.BigInteger getRow();
                      
                      /**
                       * Gets (as xml) the "Row" attribute
                       */
                      org.apache.xmlbeans.XmlNonNegativeInteger xgetRow();
                      
                      /**
                       * True if has "Row" attribute
                       */
                      boolean isSetRow();
                      
                      /**
                       * Sets the "Row" attribute
                       */
                      void setRow(java.math.BigInteger row);
                      
                      /**
                       * Sets (as xml) the "Row" attribute
                       */
                      void xsetRow(org.apache.xmlbeans.XmlNonNegativeInteger row);
                      
                      /**
                       * Unsets the "Row" attribute
                       */
                      void unsetRow();
                      
                      /**
                       * Gets the "Col" attribute
                       */
                      java.lang.String getCol();
                      
                      /**
                       * Gets (as xml) the "Col" attribute
                       */
                      org.apache.xmlbeans.XmlString xgetCol();
                      
                      /**
                       * True if has "Col" attribute
                       */
                      boolean isSetCol();
                      
                      /**
                       * Sets the "Col" attribute
                       */
                      void setCol(java.lang.String col);
                      
                      /**
                       * Sets (as xml) the "Col" attribute
                       */
                      void xsetCol(org.apache.xmlbeans.XmlString col);
                      
                      /**
                       * Unsets the "Col" attribute
                       */
                      void unsetCol();
                      
                      /**
                       * A factory class with static methods for creating instances
                       * of this type.
                       */
                      
                      public static final class Factory
                      {
                        public static tr.com.mkk.ksp.common.message.spbean.v0001.SPBeanDocument.SPBean.Keys.Vector.Values.Value newInstance() {
                          return (tr.com.mkk.ksp.common.message.spbean.v0001.SPBeanDocument.SPBean.Keys.Vector.Values.Value) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                        
                        public static tr.com.mkk.ksp.common.message.spbean.v0001.SPBeanDocument.SPBean.Keys.Vector.Values.Value newInstance(org.apache.xmlbeans.XmlOptions options) {
                          return (tr.com.mkk.ksp.common.message.spbean.v0001.SPBeanDocument.SPBean.Keys.Vector.Values.Value) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                        
                        private Factory() { } // No instance of this class allowed
                      }
                    }
                    
                    /**
                     * A factory class with static methods for creating instances
                     * of this type.
                     */
                    
                    public static final class Factory
                    {
                      public static tr.com.mkk.ksp.common.message.spbean.v0001.SPBeanDocument.SPBean.Keys.Vector.Values newInstance() {
                        return (tr.com.mkk.ksp.common.message.spbean.v0001.SPBeanDocument.SPBean.Keys.Vector.Values) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                      
                      public static tr.com.mkk.ksp.common.message.spbean.v0001.SPBeanDocument.SPBean.Keys.Vector.Values newInstance(org.apache.xmlbeans.XmlOptions options) {
                        return (tr.com.mkk.ksp.common.message.spbean.v0001.SPBeanDocument.SPBean.Keys.Vector.Values) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                      
                      private Factory() { } // No instance of this class allowed
                    }
                }
                
                /**
                 * A factory class with static methods for creating instances
                 * of this type.
                 */
                
                public static final class Factory
                {
                    public static tr.com.mkk.ksp.common.message.spbean.v0001.SPBeanDocument.SPBean.Keys.Vector newInstance() {
                      return (tr.com.mkk.ksp.common.message.spbean.v0001.SPBeanDocument.SPBean.Keys.Vector) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                    
                    public static tr.com.mkk.ksp.common.message.spbean.v0001.SPBeanDocument.SPBean.Keys.Vector newInstance(org.apache.xmlbeans.XmlOptions options) {
                      return (tr.com.mkk.ksp.common.message.spbean.v0001.SPBeanDocument.SPBean.Keys.Vector) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                    
                    private Factory() { } // No instance of this class allowed
                }
            }
            
            /**
             * An XML Matrix(@http://ksp.mkk.com.tr/common/message/spbean/v0_001).
             *
             * This is a complex type.
             */
            public interface Matrix extends org.apache.xmlbeans.XmlObject
            {
                public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                    org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(Matrix.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.s50610E2BB5A4CA5D3CEAC9CE1EAA2C2A").resolveHandle("matrixaa1delemtype");
                
                /**
                 * Gets the "Size" element
                 */
                java.math.BigInteger getSize();
                
                /**
                 * Gets (as xml) the "Size" element
                 */
                org.apache.xmlbeans.XmlPositiveInteger xgetSize();
                
                /**
                 * Sets the "Size" element
                 */
                void setSize(java.math.BigInteger size);
                
                /**
                 * Sets (as xml) the "Size" element
                 */
                void xsetSize(org.apache.xmlbeans.XmlPositiveInteger size);
                
                /**
                 * Gets the "Values" element
                 */
                tr.com.mkk.ksp.common.message.spbean.v0001.SPBeanDocument.SPBean.Keys.Matrix.Values getValues();
                
                /**
                 * Sets the "Values" element
                 */
                void setValues(tr.com.mkk.ksp.common.message.spbean.v0001.SPBeanDocument.SPBean.Keys.Matrix.Values values);
                
                /**
                 * Appends and returns a new empty "Values" element
                 */
                tr.com.mkk.ksp.common.message.spbean.v0001.SPBeanDocument.SPBean.Keys.Matrix.Values addNewValues();
                
                /**
                 * Gets the "Name" attribute
                 */
                java.lang.String getName();
                
                /**
                 * Gets (as xml) the "Name" attribute
                 */
                org.apache.xmlbeans.XmlString xgetName();
                
                /**
                 * Sets the "Name" attribute
                 */
                void setName(java.lang.String name);
                
                /**
                 * Sets (as xml) the "Name" attribute
                 */
                void xsetName(org.apache.xmlbeans.XmlString name);
                
                /**
                 * An XML Values(@http://ksp.mkk.com.tr/common/message/spbean/v0_001).
                 *
                 * This is a complex type.
                 */
                public interface Values extends org.apache.xmlbeans.XmlObject
                {
                    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                      org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(Values.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.s50610E2BB5A4CA5D3CEAC9CE1EAA2C2A").resolveHandle("values10ffelemtype");
                    
                    /**
                     * Gets array of all "Value" elements
                     */
                    tr.com.mkk.ksp.common.message.spbean.v0001.SPBeanDocument.SPBean.Keys.Matrix.Values.Value[] getValueArray();
                    
                    /**
                     * Gets ith "Value" element
                     */
                    tr.com.mkk.ksp.common.message.spbean.v0001.SPBeanDocument.SPBean.Keys.Matrix.Values.Value getValueArray(int i);
                    
                    /**
                     * Returns number of "Value" element
                     */
                    int sizeOfValueArray();
                    
                    /**
                     * Sets array of all "Value" element
                     */
                    void setValueArray(tr.com.mkk.ksp.common.message.spbean.v0001.SPBeanDocument.SPBean.Keys.Matrix.Values.Value[] valueArray);
                    
                    /**
                     * Sets ith "Value" element
                     */
                    void setValueArray(int i, tr.com.mkk.ksp.common.message.spbean.v0001.SPBeanDocument.SPBean.Keys.Matrix.Values.Value value);
                    
                    /**
                     * Inserts and returns a new empty value (as xml) as the ith "Value" element
                     */
                    tr.com.mkk.ksp.common.message.spbean.v0001.SPBeanDocument.SPBean.Keys.Matrix.Values.Value insertNewValue(int i);
                    
                    /**
                     * Appends and returns a new empty value (as xml) as the last "Value" element
                     */
                    tr.com.mkk.ksp.common.message.spbean.v0001.SPBeanDocument.SPBean.Keys.Matrix.Values.Value addNewValue();
                    
                    /**
                     * Removes the ith "Value" element
                     */
                    void removeValue(int i);
                    
                    /**
                     * An XML Value(@http://ksp.mkk.com.tr/common/message/spbean/v0_001).
                     *
                     * This is an atomic type that is a restriction of tr.com.mkk.ksp.common.message.spbean.v0001.SPBeanDocument$SPBean$Keys$Matrix$Values$Value.
                     */
                    public interface Value extends org.apache.xmlbeans.XmlString
                    {
                      public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(Value.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.s50610E2BB5A4CA5D3CEAC9CE1EAA2C2A").resolveHandle("value77fcelemtype");
                      
                      /**
                       * Gets the "Row" attribute
                       */
                      java.math.BigInteger getRow();
                      
                      /**
                       * Gets (as xml) the "Row" attribute
                       */
                      org.apache.xmlbeans.XmlNonNegativeInteger xgetRow();
                      
                      /**
                       * True if has "Row" attribute
                       */
                      boolean isSetRow();
                      
                      /**
                       * Sets the "Row" attribute
                       */
                      void setRow(java.math.BigInteger row);
                      
                      /**
                       * Sets (as xml) the "Row" attribute
                       */
                      void xsetRow(org.apache.xmlbeans.XmlNonNegativeInteger row);
                      
                      /**
                       * Unsets the "Row" attribute
                       */
                      void unsetRow();
                      
                      /**
                       * Gets the "Col" attribute
                       */
                      java.lang.String getCol();
                      
                      /**
                       * Gets (as xml) the "Col" attribute
                       */
                      org.apache.xmlbeans.XmlString xgetCol();
                      
                      /**
                       * True if has "Col" attribute
                       */
                      boolean isSetCol();
                      
                      /**
                       * Sets the "Col" attribute
                       */
                      void setCol(java.lang.String col);
                      
                      /**
                       * Sets (as xml) the "Col" attribute
                       */
                      void xsetCol(org.apache.xmlbeans.XmlString col);
                      
                      /**
                       * Unsets the "Col" attribute
                       */
                      void unsetCol();
                      
                      /**
                       * A factory class with static methods for creating instances
                       * of this type.
                       */
                      
                      public static final class Factory
                      {
                        public static tr.com.mkk.ksp.common.message.spbean.v0001.SPBeanDocument.SPBean.Keys.Matrix.Values.Value newInstance() {
                          return (tr.com.mkk.ksp.common.message.spbean.v0001.SPBeanDocument.SPBean.Keys.Matrix.Values.Value) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                        
                        public static tr.com.mkk.ksp.common.message.spbean.v0001.SPBeanDocument.SPBean.Keys.Matrix.Values.Value newInstance(org.apache.xmlbeans.XmlOptions options) {
                          return (tr.com.mkk.ksp.common.message.spbean.v0001.SPBeanDocument.SPBean.Keys.Matrix.Values.Value) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                        
                        private Factory() { } // No instance of this class allowed
                      }
                    }
                    
                    /**
                     * A factory class with static methods for creating instances
                     * of this type.
                     */
                    
                    public static final class Factory
                    {
                      public static tr.com.mkk.ksp.common.message.spbean.v0001.SPBeanDocument.SPBean.Keys.Matrix.Values newInstance() {
                        return (tr.com.mkk.ksp.common.message.spbean.v0001.SPBeanDocument.SPBean.Keys.Matrix.Values) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                      
                      public static tr.com.mkk.ksp.common.message.spbean.v0001.SPBeanDocument.SPBean.Keys.Matrix.Values newInstance(org.apache.xmlbeans.XmlOptions options) {
                        return (tr.com.mkk.ksp.common.message.spbean.v0001.SPBeanDocument.SPBean.Keys.Matrix.Values) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                      
                      private Factory() { } // No instance of this class allowed
                    }
                }
                
                /**
                 * A factory class with static methods for creating instances
                 * of this type.
                 */
                
                public static final class Factory
                {
                    public static tr.com.mkk.ksp.common.message.spbean.v0001.SPBeanDocument.SPBean.Keys.Matrix newInstance() {
                      return (tr.com.mkk.ksp.common.message.spbean.v0001.SPBeanDocument.SPBean.Keys.Matrix) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                    
                    public static tr.com.mkk.ksp.common.message.spbean.v0001.SPBeanDocument.SPBean.Keys.Matrix newInstance(org.apache.xmlbeans.XmlOptions options) {
                      return (tr.com.mkk.ksp.common.message.spbean.v0001.SPBeanDocument.SPBean.Keys.Matrix) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                    
                    private Factory() { } // No instance of this class allowed
                }
            }
            
            /**
             * A factory class with static methods for creating instances
             * of this type.
             */
            
            public static final class Factory
            {
                public static tr.com.mkk.ksp.common.message.spbean.v0001.SPBeanDocument.SPBean.Keys newInstance() {
                  return (tr.com.mkk.ksp.common.message.spbean.v0001.SPBeanDocument.SPBean.Keys) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                
                public static tr.com.mkk.ksp.common.message.spbean.v0001.SPBeanDocument.SPBean.Keys newInstance(org.apache.xmlbeans.XmlOptions options) {
                  return (tr.com.mkk.ksp.common.message.spbean.v0001.SPBeanDocument.SPBean.Keys) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                
                private Factory() { } // No instance of this class allowed
            }
        }
        
        /**
         * A factory class with static methods for creating instances
         * of this type.
         */
        
        public static final class Factory
        {
            public static tr.com.mkk.ksp.common.message.spbean.v0001.SPBeanDocument.SPBean newInstance() {
              return (tr.com.mkk.ksp.common.message.spbean.v0001.SPBeanDocument.SPBean) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
            
            public static tr.com.mkk.ksp.common.message.spbean.v0001.SPBeanDocument.SPBean newInstance(org.apache.xmlbeans.XmlOptions options) {
              return (tr.com.mkk.ksp.common.message.spbean.v0001.SPBeanDocument.SPBean) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
            
            private Factory() { } // No instance of this class allowed
        }
    }
    
    /**
     * A factory class with static methods for creating instances
     * of this type.
     */
    
    public static final class Factory
    {
        public static tr.com.mkk.ksp.common.message.spbean.v0001.SPBeanDocument newInstance() {
          return (tr.com.mkk.ksp.common.message.spbean.v0001.SPBeanDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
        
        public static tr.com.mkk.ksp.common.message.spbean.v0001.SPBeanDocument newInstance(org.apache.xmlbeans.XmlOptions options) {
          return (tr.com.mkk.ksp.common.message.spbean.v0001.SPBeanDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
        
        /** @param xmlAsString the string value to parse */
        public static tr.com.mkk.ksp.common.message.spbean.v0001.SPBeanDocument parse(java.lang.String xmlAsString) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.common.message.spbean.v0001.SPBeanDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, null ); }
        
        public static tr.com.mkk.ksp.common.message.spbean.v0001.SPBeanDocument parse(java.lang.String xmlAsString, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.common.message.spbean.v0001.SPBeanDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, options ); }
        
        /** @param file the file from which to load an xml document */
        public static tr.com.mkk.ksp.common.message.spbean.v0001.SPBeanDocument parse(java.io.File file) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.common.message.spbean.v0001.SPBeanDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, null ); }
        
        public static tr.com.mkk.ksp.common.message.spbean.v0001.SPBeanDocument parse(java.io.File file, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.common.message.spbean.v0001.SPBeanDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, options ); }
        
        public static tr.com.mkk.ksp.common.message.spbean.v0001.SPBeanDocument parse(java.net.URL u) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.common.message.spbean.v0001.SPBeanDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, null ); }
        
        public static tr.com.mkk.ksp.common.message.spbean.v0001.SPBeanDocument parse(java.net.URL u, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.common.message.spbean.v0001.SPBeanDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, options ); }
        
        public static tr.com.mkk.ksp.common.message.spbean.v0001.SPBeanDocument parse(java.io.InputStream is) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.common.message.spbean.v0001.SPBeanDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, null ); }
        
        public static tr.com.mkk.ksp.common.message.spbean.v0001.SPBeanDocument parse(java.io.InputStream is, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.common.message.spbean.v0001.SPBeanDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, options ); }
        
        public static tr.com.mkk.ksp.common.message.spbean.v0001.SPBeanDocument parse(java.io.Reader r) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.common.message.spbean.v0001.SPBeanDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, null ); }
        
        public static tr.com.mkk.ksp.common.message.spbean.v0001.SPBeanDocument parse(java.io.Reader r, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.common.message.spbean.v0001.SPBeanDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, options ); }
        
        public static tr.com.mkk.ksp.common.message.spbean.v0001.SPBeanDocument parse(javax.xml.stream.XMLStreamReader sr) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.common.message.spbean.v0001.SPBeanDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, null ); }
        
        public static tr.com.mkk.ksp.common.message.spbean.v0001.SPBeanDocument parse(javax.xml.stream.XMLStreamReader sr, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.common.message.spbean.v0001.SPBeanDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, options ); }
        
        public static tr.com.mkk.ksp.common.message.spbean.v0001.SPBeanDocument parse(org.w3c.dom.Node node) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.common.message.spbean.v0001.SPBeanDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, null ); }
        
        public static tr.com.mkk.ksp.common.message.spbean.v0001.SPBeanDocument parse(org.w3c.dom.Node node, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.common.message.spbean.v0001.SPBeanDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static tr.com.mkk.ksp.common.message.spbean.v0001.SPBeanDocument parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (tr.com.mkk.ksp.common.message.spbean.v0001.SPBeanDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static tr.com.mkk.ksp.common.message.spbean.v0001.SPBeanDocument parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (tr.com.mkk.ksp.common.message.spbean.v0001.SPBeanDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, options ); }
        
        private Factory() { } // No instance of this class allowed
    }
}
