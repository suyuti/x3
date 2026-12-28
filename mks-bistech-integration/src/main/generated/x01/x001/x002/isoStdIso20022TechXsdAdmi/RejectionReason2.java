/*
 * XML Type:  RejectionReason2
 * Namespace: urn:iso:std:iso:20022:tech:xsd:admi.002.001.01
 * Java type: x01.x001.x002.isoStdIso20022TechXsdAdmi.RejectionReason2
 *
 * Automatically generated - do not modify.
 */
package x01.x001.x002.isoStdIso20022TechXsdAdmi;


/**
 * An XML RejectionReason2(@urn:iso:std:iso:20022:tech:xsd:admi.002.001.01).
 *
 * This is a complex type.
 */
public interface RejectionReason2 extends org.apache.xmlbeans.XmlObject
{
    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(RejectionReason2.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sC25E1ECAA33614907489E34E88D1F27B").resolveHandle("rejectionreason2f638type");
    
    /**
     * Gets the "RjctgPtyRsn" element
     */
    java.lang.String getRjctgPtyRsn();
    
    /**
     * Gets (as xml) the "RjctgPtyRsn" element
     */
    x01.x001.x002.isoStdIso20022TechXsdAdmi.Max35Text xgetRjctgPtyRsn();
    
    /**
     * Sets the "RjctgPtyRsn" element
     */
    void setRjctgPtyRsn(java.lang.String rjctgPtyRsn);
    
    /**
     * Sets (as xml) the "RjctgPtyRsn" element
     */
    void xsetRjctgPtyRsn(x01.x001.x002.isoStdIso20022TechXsdAdmi.Max35Text rjctgPtyRsn);
    
    /**
     * Gets the "RjctnDtTm" element
     */
    java.util.Calendar getRjctnDtTm();
    
    /**
     * Gets (as xml) the "RjctnDtTm" element
     */
    x01.x001.x002.isoStdIso20022TechXsdAdmi.ISODateTime xgetRjctnDtTm();
    
    /**
     * True if has "RjctnDtTm" element
     */
    boolean isSetRjctnDtTm();
    
    /**
     * Sets the "RjctnDtTm" element
     */
    void setRjctnDtTm(java.util.Calendar rjctnDtTm);
    
    /**
     * Sets (as xml) the "RjctnDtTm" element
     */
    void xsetRjctnDtTm(x01.x001.x002.isoStdIso20022TechXsdAdmi.ISODateTime rjctnDtTm);
    
    /**
     * Unsets the "RjctnDtTm" element
     */
    void unsetRjctnDtTm();
    
    /**
     * Gets the "ErrLctn" element
     */
    java.lang.String getErrLctn();
    
    /**
     * Gets (as xml) the "ErrLctn" element
     */
    x01.x001.x002.isoStdIso20022TechXsdAdmi.Max350Text xgetErrLctn();
    
    /**
     * True if has "ErrLctn" element
     */
    boolean isSetErrLctn();
    
    /**
     * Sets the "ErrLctn" element
     */
    void setErrLctn(java.lang.String errLctn);
    
    /**
     * Sets (as xml) the "ErrLctn" element
     */
    void xsetErrLctn(x01.x001.x002.isoStdIso20022TechXsdAdmi.Max350Text errLctn);
    
    /**
     * Unsets the "ErrLctn" element
     */
    void unsetErrLctn();
    
    /**
     * Gets the "RsnDesc" element
     */
    java.lang.String getRsnDesc();
    
    /**
     * Gets (as xml) the "RsnDesc" element
     */
    x01.x001.x002.isoStdIso20022TechXsdAdmi.Max350Text xgetRsnDesc();
    
    /**
     * True if has "RsnDesc" element
     */
    boolean isSetRsnDesc();
    
    /**
     * Sets the "RsnDesc" element
     */
    void setRsnDesc(java.lang.String rsnDesc);
    
    /**
     * Sets (as xml) the "RsnDesc" element
     */
    void xsetRsnDesc(x01.x001.x002.isoStdIso20022TechXsdAdmi.Max350Text rsnDesc);
    
    /**
     * Unsets the "RsnDesc" element
     */
    void unsetRsnDesc();
    
    /**
     * Gets the "AddtlData" element
     */
    java.lang.String getAddtlData();
    
    /**
     * Gets (as xml) the "AddtlData" element
     */
    x01.x001.x002.isoStdIso20022TechXsdAdmi.Max20000Text xgetAddtlData();
    
    /**
     * True if has "AddtlData" element
     */
    boolean isSetAddtlData();
    
    /**
     * Sets the "AddtlData" element
     */
    void setAddtlData(java.lang.String addtlData);
    
    /**
     * Sets (as xml) the "AddtlData" element
     */
    void xsetAddtlData(x01.x001.x002.isoStdIso20022TechXsdAdmi.Max20000Text addtlData);
    
    /**
     * Unsets the "AddtlData" element
     */
    void unsetAddtlData();
    
    /**
     * A factory class with static methods for creating instances
     * of this type.
     */
    
    public static final class Factory
    {
        public static x01.x001.x002.isoStdIso20022TechXsdAdmi.RejectionReason2 newInstance() {
          return (x01.x001.x002.isoStdIso20022TechXsdAdmi.RejectionReason2) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
        
        public static x01.x001.x002.isoStdIso20022TechXsdAdmi.RejectionReason2 newInstance(org.apache.xmlbeans.XmlOptions options) {
          return (x01.x001.x002.isoStdIso20022TechXsdAdmi.RejectionReason2) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
        
        /** @param xmlAsString the string value to parse */
        public static x01.x001.x002.isoStdIso20022TechXsdAdmi.RejectionReason2 parse(java.lang.String xmlAsString) throws org.apache.xmlbeans.XmlException {
          return (x01.x001.x002.isoStdIso20022TechXsdAdmi.RejectionReason2) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, null ); }
        
        public static x01.x001.x002.isoStdIso20022TechXsdAdmi.RejectionReason2 parse(java.lang.String xmlAsString, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (x01.x001.x002.isoStdIso20022TechXsdAdmi.RejectionReason2) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, options ); }
        
        /** @param file the file from which to load an xml document */
        public static x01.x001.x002.isoStdIso20022TechXsdAdmi.RejectionReason2 parse(java.io.File file) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (x01.x001.x002.isoStdIso20022TechXsdAdmi.RejectionReason2) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, null ); }
        
        public static x01.x001.x002.isoStdIso20022TechXsdAdmi.RejectionReason2 parse(java.io.File file, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (x01.x001.x002.isoStdIso20022TechXsdAdmi.RejectionReason2) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, options ); }
        
        public static x01.x001.x002.isoStdIso20022TechXsdAdmi.RejectionReason2 parse(java.net.URL u) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (x01.x001.x002.isoStdIso20022TechXsdAdmi.RejectionReason2) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, null ); }
        
        public static x01.x001.x002.isoStdIso20022TechXsdAdmi.RejectionReason2 parse(java.net.URL u, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (x01.x001.x002.isoStdIso20022TechXsdAdmi.RejectionReason2) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, options ); }
        
        public static x01.x001.x002.isoStdIso20022TechXsdAdmi.RejectionReason2 parse(java.io.InputStream is) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (x01.x001.x002.isoStdIso20022TechXsdAdmi.RejectionReason2) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, null ); }
        
        public static x01.x001.x002.isoStdIso20022TechXsdAdmi.RejectionReason2 parse(java.io.InputStream is, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (x01.x001.x002.isoStdIso20022TechXsdAdmi.RejectionReason2) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, options ); }
        
        public static x01.x001.x002.isoStdIso20022TechXsdAdmi.RejectionReason2 parse(java.io.Reader r) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (x01.x001.x002.isoStdIso20022TechXsdAdmi.RejectionReason2) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, null ); }
        
        public static x01.x001.x002.isoStdIso20022TechXsdAdmi.RejectionReason2 parse(java.io.Reader r, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (x01.x001.x002.isoStdIso20022TechXsdAdmi.RejectionReason2) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, options ); }
        
        public static x01.x001.x002.isoStdIso20022TechXsdAdmi.RejectionReason2 parse(javax.xml.stream.XMLStreamReader sr) throws org.apache.xmlbeans.XmlException {
          return (x01.x001.x002.isoStdIso20022TechXsdAdmi.RejectionReason2) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, null ); }
        
        public static x01.x001.x002.isoStdIso20022TechXsdAdmi.RejectionReason2 parse(javax.xml.stream.XMLStreamReader sr, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (x01.x001.x002.isoStdIso20022TechXsdAdmi.RejectionReason2) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, options ); }
        
        public static x01.x001.x002.isoStdIso20022TechXsdAdmi.RejectionReason2 parse(org.w3c.dom.Node node) throws org.apache.xmlbeans.XmlException {
          return (x01.x001.x002.isoStdIso20022TechXsdAdmi.RejectionReason2) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, null ); }
        
        public static x01.x001.x002.isoStdIso20022TechXsdAdmi.RejectionReason2 parse(org.w3c.dom.Node node, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (x01.x001.x002.isoStdIso20022TechXsdAdmi.RejectionReason2) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static x01.x001.x002.isoStdIso20022TechXsdAdmi.RejectionReason2 parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (x01.x001.x002.isoStdIso20022TechXsdAdmi.RejectionReason2) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static x01.x001.x002.isoStdIso20022TechXsdAdmi.RejectionReason2 parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (x01.x001.x002.isoStdIso20022TechXsdAdmi.RejectionReason2) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, options ); }
        
        private Factory() { } // No instance of this class allowed
    }
}
