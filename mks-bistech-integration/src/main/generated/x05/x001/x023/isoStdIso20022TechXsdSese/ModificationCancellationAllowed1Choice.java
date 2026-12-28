/*
 * XML Type:  ModificationCancellationAllowed1Choice
 * Namespace: urn:iso:std:iso:20022:tech:xsd:sese.023.001.05
 * Java type: x05.x001.x023.isoStdIso20022TechXsdSese.ModificationCancellationAllowed1Choice
 *
 * Automatically generated - do not modify.
 */
package x05.x001.x023.isoStdIso20022TechXsdSese;


/**
 * An XML ModificationCancellationAllowed1Choice(@urn:iso:std:iso:20022:tech:xsd:sese.023.001.05).
 *
 * This is a complex type.
 */
public interface ModificationCancellationAllowed1Choice extends org.apache.xmlbeans.XmlObject
{
    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(ModificationCancellationAllowed1Choice.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sC25E1ECAA33614907489E34E88D1F27B").resolveHandle("modificationcancellationallowed1choicebe14type");
    
    /**
     * Gets the "Ind" element
     */
    boolean getInd();
    
    /**
     * Gets (as xml) the "Ind" element
     */
    x05.x001.x023.isoStdIso20022TechXsdSese.YesNoIndicator xgetInd();
    
    /**
     * True if has "Ind" element
     */
    boolean isSetInd();
    
    /**
     * Sets the "Ind" element
     */
    void setInd(boolean ind);
    
    /**
     * Sets (as xml) the "Ind" element
     */
    void xsetInd(x05.x001.x023.isoStdIso20022TechXsdSese.YesNoIndicator ind);
    
    /**
     * Unsets the "Ind" element
     */
    void unsetInd();
    
    /**
     * Gets the "Prtry" element
     */
    x05.x001.x023.isoStdIso20022TechXsdSese.GenericIdentification20 getPrtry();
    
    /**
     * True if has "Prtry" element
     */
    boolean isSetPrtry();
    
    /**
     * Sets the "Prtry" element
     */
    void setPrtry(x05.x001.x023.isoStdIso20022TechXsdSese.GenericIdentification20 prtry);
    
    /**
     * Appends and returns a new empty "Prtry" element
     */
    x05.x001.x023.isoStdIso20022TechXsdSese.GenericIdentification20 addNewPrtry();
    
    /**
     * Unsets the "Prtry" element
     */
    void unsetPrtry();
    
    /**
     * A factory class with static methods for creating instances
     * of this type.
     */
    
    public static final class Factory
    {
        public static x05.x001.x023.isoStdIso20022TechXsdSese.ModificationCancellationAllowed1Choice newInstance() {
          return (x05.x001.x023.isoStdIso20022TechXsdSese.ModificationCancellationAllowed1Choice) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
        
        public static x05.x001.x023.isoStdIso20022TechXsdSese.ModificationCancellationAllowed1Choice newInstance(org.apache.xmlbeans.XmlOptions options) {
          return (x05.x001.x023.isoStdIso20022TechXsdSese.ModificationCancellationAllowed1Choice) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
        
        /** @param xmlAsString the string value to parse */
        public static x05.x001.x023.isoStdIso20022TechXsdSese.ModificationCancellationAllowed1Choice parse(java.lang.String xmlAsString) throws org.apache.xmlbeans.XmlException {
          return (x05.x001.x023.isoStdIso20022TechXsdSese.ModificationCancellationAllowed1Choice) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, null ); }
        
        public static x05.x001.x023.isoStdIso20022TechXsdSese.ModificationCancellationAllowed1Choice parse(java.lang.String xmlAsString, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (x05.x001.x023.isoStdIso20022TechXsdSese.ModificationCancellationAllowed1Choice) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, options ); }
        
        /** @param file the file from which to load an xml document */
        public static x05.x001.x023.isoStdIso20022TechXsdSese.ModificationCancellationAllowed1Choice parse(java.io.File file) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (x05.x001.x023.isoStdIso20022TechXsdSese.ModificationCancellationAllowed1Choice) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, null ); }
        
        public static x05.x001.x023.isoStdIso20022TechXsdSese.ModificationCancellationAllowed1Choice parse(java.io.File file, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (x05.x001.x023.isoStdIso20022TechXsdSese.ModificationCancellationAllowed1Choice) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, options ); }
        
        public static x05.x001.x023.isoStdIso20022TechXsdSese.ModificationCancellationAllowed1Choice parse(java.net.URL u) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (x05.x001.x023.isoStdIso20022TechXsdSese.ModificationCancellationAllowed1Choice) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, null ); }
        
        public static x05.x001.x023.isoStdIso20022TechXsdSese.ModificationCancellationAllowed1Choice parse(java.net.URL u, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (x05.x001.x023.isoStdIso20022TechXsdSese.ModificationCancellationAllowed1Choice) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, options ); }
        
        public static x05.x001.x023.isoStdIso20022TechXsdSese.ModificationCancellationAllowed1Choice parse(java.io.InputStream is) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (x05.x001.x023.isoStdIso20022TechXsdSese.ModificationCancellationAllowed1Choice) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, null ); }
        
        public static x05.x001.x023.isoStdIso20022TechXsdSese.ModificationCancellationAllowed1Choice parse(java.io.InputStream is, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (x05.x001.x023.isoStdIso20022TechXsdSese.ModificationCancellationAllowed1Choice) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, options ); }
        
        public static x05.x001.x023.isoStdIso20022TechXsdSese.ModificationCancellationAllowed1Choice parse(java.io.Reader r) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (x05.x001.x023.isoStdIso20022TechXsdSese.ModificationCancellationAllowed1Choice) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, null ); }
        
        public static x05.x001.x023.isoStdIso20022TechXsdSese.ModificationCancellationAllowed1Choice parse(java.io.Reader r, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (x05.x001.x023.isoStdIso20022TechXsdSese.ModificationCancellationAllowed1Choice) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, options ); }
        
        public static x05.x001.x023.isoStdIso20022TechXsdSese.ModificationCancellationAllowed1Choice parse(javax.xml.stream.XMLStreamReader sr) throws org.apache.xmlbeans.XmlException {
          return (x05.x001.x023.isoStdIso20022TechXsdSese.ModificationCancellationAllowed1Choice) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, null ); }
        
        public static x05.x001.x023.isoStdIso20022TechXsdSese.ModificationCancellationAllowed1Choice parse(javax.xml.stream.XMLStreamReader sr, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (x05.x001.x023.isoStdIso20022TechXsdSese.ModificationCancellationAllowed1Choice) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, options ); }
        
        public static x05.x001.x023.isoStdIso20022TechXsdSese.ModificationCancellationAllowed1Choice parse(org.w3c.dom.Node node) throws org.apache.xmlbeans.XmlException {
          return (x05.x001.x023.isoStdIso20022TechXsdSese.ModificationCancellationAllowed1Choice) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, null ); }
        
        public static x05.x001.x023.isoStdIso20022TechXsdSese.ModificationCancellationAllowed1Choice parse(org.w3c.dom.Node node, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (x05.x001.x023.isoStdIso20022TechXsdSese.ModificationCancellationAllowed1Choice) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static x05.x001.x023.isoStdIso20022TechXsdSese.ModificationCancellationAllowed1Choice parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (x05.x001.x023.isoStdIso20022TechXsdSese.ModificationCancellationAllowed1Choice) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static x05.x001.x023.isoStdIso20022TechXsdSese.ModificationCancellationAllowed1Choice parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (x05.x001.x023.isoStdIso20022TechXsdSese.ModificationCancellationAllowed1Choice) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, options ); }
        
        private Factory() { } // No instance of this class allowed
    }
}
