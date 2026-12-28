/*
 * XML Type:  Linkages17
 * Namespace: urn:iso:std:iso:20022:tech:xsd:sese.023.001.05
 * Java type: x05.x001.x023.isoStdIso20022TechXsdSese.Linkages17
 *
 * Automatically generated - do not modify.
 */
package x05.x001.x023.isoStdIso20022TechXsdSese;


/**
 * An XML Linkages17(@urn:iso:std:iso:20022:tech:xsd:sese.023.001.05).
 *
 * This is a complex type.
 */
public interface Linkages17 extends org.apache.xmlbeans.XmlObject
{
    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(Linkages17.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sC25E1ECAA33614907489E34E88D1F27B").resolveHandle("linkages172769type");
    
    /**
     * Gets the "PrcgPos" element
     */
    x05.x001.x023.isoStdIso20022TechXsdSese.ProcessingPosition1Choice getPrcgPos();
    
    /**
     * True if has "PrcgPos" element
     */
    boolean isSetPrcgPos();
    
    /**
     * Sets the "PrcgPos" element
     */
    void setPrcgPos(x05.x001.x023.isoStdIso20022TechXsdSese.ProcessingPosition1Choice prcgPos);
    
    /**
     * Appends and returns a new empty "PrcgPos" element
     */
    x05.x001.x023.isoStdIso20022TechXsdSese.ProcessingPosition1Choice addNewPrcgPos();
    
    /**
     * Unsets the "PrcgPos" element
     */
    void unsetPrcgPos();
    
    /**
     * Gets the "MsgNb" element
     */
    x05.x001.x023.isoStdIso20022TechXsdSese.DocumentNumber1Choice getMsgNb();
    
    /**
     * True if has "MsgNb" element
     */
    boolean isSetMsgNb();
    
    /**
     * Sets the "MsgNb" element
     */
    void setMsgNb(x05.x001.x023.isoStdIso20022TechXsdSese.DocumentNumber1Choice msgNb);
    
    /**
     * Appends and returns a new empty "MsgNb" element
     */
    x05.x001.x023.isoStdIso20022TechXsdSese.DocumentNumber1Choice addNewMsgNb();
    
    /**
     * Unsets the "MsgNb" element
     */
    void unsetMsgNb();
    
    /**
     * Gets the "Ref" element
     */
    x05.x001.x023.isoStdIso20022TechXsdSese.References25Choice getRef();
    
    /**
     * Sets the "Ref" element
     */
    void setRef(x05.x001.x023.isoStdIso20022TechXsdSese.References25Choice ref);
    
    /**
     * Appends and returns a new empty "Ref" element
     */
    x05.x001.x023.isoStdIso20022TechXsdSese.References25Choice addNewRef();
    
    /**
     * Gets the "LkdQty" element
     */
    x05.x001.x023.isoStdIso20022TechXsdSese.PairedOrTurnedQuantity1Choice getLkdQty();
    
    /**
     * True if has "LkdQty" element
     */
    boolean isSetLkdQty();
    
    /**
     * Sets the "LkdQty" element
     */
    void setLkdQty(x05.x001.x023.isoStdIso20022TechXsdSese.PairedOrTurnedQuantity1Choice lkdQty);
    
    /**
     * Appends and returns a new empty "LkdQty" element
     */
    x05.x001.x023.isoStdIso20022TechXsdSese.PairedOrTurnedQuantity1Choice addNewLkdQty();
    
    /**
     * Unsets the "LkdQty" element
     */
    void unsetLkdQty();
    
    /**
     * Gets the "RefOwnr" element
     */
    x05.x001.x023.isoStdIso20022TechXsdSese.PartyIdentification36Choice getRefOwnr();
    
    /**
     * True if has "RefOwnr" element
     */
    boolean isSetRefOwnr();
    
    /**
     * Sets the "RefOwnr" element
     */
    void setRefOwnr(x05.x001.x023.isoStdIso20022TechXsdSese.PartyIdentification36Choice refOwnr);
    
    /**
     * Appends and returns a new empty "RefOwnr" element
     */
    x05.x001.x023.isoStdIso20022TechXsdSese.PartyIdentification36Choice addNewRefOwnr();
    
    /**
     * Unsets the "RefOwnr" element
     */
    void unsetRefOwnr();
    
    /**
     * A factory class with static methods for creating instances
     * of this type.
     */
    
    public static final class Factory
    {
        public static x05.x001.x023.isoStdIso20022TechXsdSese.Linkages17 newInstance() {
          return (x05.x001.x023.isoStdIso20022TechXsdSese.Linkages17) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
        
        public static x05.x001.x023.isoStdIso20022TechXsdSese.Linkages17 newInstance(org.apache.xmlbeans.XmlOptions options) {
          return (x05.x001.x023.isoStdIso20022TechXsdSese.Linkages17) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
        
        /** @param xmlAsString the string value to parse */
        public static x05.x001.x023.isoStdIso20022TechXsdSese.Linkages17 parse(java.lang.String xmlAsString) throws org.apache.xmlbeans.XmlException {
          return (x05.x001.x023.isoStdIso20022TechXsdSese.Linkages17) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, null ); }
        
        public static x05.x001.x023.isoStdIso20022TechXsdSese.Linkages17 parse(java.lang.String xmlAsString, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (x05.x001.x023.isoStdIso20022TechXsdSese.Linkages17) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, options ); }
        
        /** @param file the file from which to load an xml document */
        public static x05.x001.x023.isoStdIso20022TechXsdSese.Linkages17 parse(java.io.File file) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (x05.x001.x023.isoStdIso20022TechXsdSese.Linkages17) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, null ); }
        
        public static x05.x001.x023.isoStdIso20022TechXsdSese.Linkages17 parse(java.io.File file, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (x05.x001.x023.isoStdIso20022TechXsdSese.Linkages17) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, options ); }
        
        public static x05.x001.x023.isoStdIso20022TechXsdSese.Linkages17 parse(java.net.URL u) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (x05.x001.x023.isoStdIso20022TechXsdSese.Linkages17) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, null ); }
        
        public static x05.x001.x023.isoStdIso20022TechXsdSese.Linkages17 parse(java.net.URL u, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (x05.x001.x023.isoStdIso20022TechXsdSese.Linkages17) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, options ); }
        
        public static x05.x001.x023.isoStdIso20022TechXsdSese.Linkages17 parse(java.io.InputStream is) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (x05.x001.x023.isoStdIso20022TechXsdSese.Linkages17) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, null ); }
        
        public static x05.x001.x023.isoStdIso20022TechXsdSese.Linkages17 parse(java.io.InputStream is, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (x05.x001.x023.isoStdIso20022TechXsdSese.Linkages17) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, options ); }
        
        public static x05.x001.x023.isoStdIso20022TechXsdSese.Linkages17 parse(java.io.Reader r) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (x05.x001.x023.isoStdIso20022TechXsdSese.Linkages17) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, null ); }
        
        public static x05.x001.x023.isoStdIso20022TechXsdSese.Linkages17 parse(java.io.Reader r, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (x05.x001.x023.isoStdIso20022TechXsdSese.Linkages17) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, options ); }
        
        public static x05.x001.x023.isoStdIso20022TechXsdSese.Linkages17 parse(javax.xml.stream.XMLStreamReader sr) throws org.apache.xmlbeans.XmlException {
          return (x05.x001.x023.isoStdIso20022TechXsdSese.Linkages17) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, null ); }
        
        public static x05.x001.x023.isoStdIso20022TechXsdSese.Linkages17 parse(javax.xml.stream.XMLStreamReader sr, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (x05.x001.x023.isoStdIso20022TechXsdSese.Linkages17) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, options ); }
        
        public static x05.x001.x023.isoStdIso20022TechXsdSese.Linkages17 parse(org.w3c.dom.Node node) throws org.apache.xmlbeans.XmlException {
          return (x05.x001.x023.isoStdIso20022TechXsdSese.Linkages17) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, null ); }
        
        public static x05.x001.x023.isoStdIso20022TechXsdSese.Linkages17 parse(org.w3c.dom.Node node, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (x05.x001.x023.isoStdIso20022TechXsdSese.Linkages17) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static x05.x001.x023.isoStdIso20022TechXsdSese.Linkages17 parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (x05.x001.x023.isoStdIso20022TechXsdSese.Linkages17) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static x05.x001.x023.isoStdIso20022TechXsdSese.Linkages17 parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (x05.x001.x023.isoStdIso20022TechXsdSese.Linkages17) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, options ); }
        
        private Factory() { } // No instance of this class allowed
    }
}
