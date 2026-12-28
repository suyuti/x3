/*
 * XML Type:  Linkages24
 * Namespace: http://ksp.mkk.com.tr/transfer/message/KTE/MT540MT542/NEWMSG
 * Java type: tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.Linkages24
 *
 * Automatically generated - do not modify.
 */
package tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg;


/**
 * An XML Linkages24(@http://ksp.mkk.com.tr/transfer/message/KTE/MT540MT542/NEWMSG).
 *
 * This is a complex type.
 */
public interface Linkages24 extends org.apache.xmlbeans.XmlObject
{
    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(Linkages24.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sCCE99FCCFCCD8CCEB3F1E2781CA83230").resolveHandle("linkages24c201type");
    
    /**
     * Gets the "PrcgPos" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.ProcessingPosition3Choice getPrcgPos();
    
    /**
     * True if has "PrcgPos" element
     */
    boolean isSetPrcgPos();
    
    /**
     * Sets the "PrcgPos" element
     */
    void setPrcgPos(tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.ProcessingPosition3Choice prcgPos);
    
    /**
     * Appends and returns a new empty "PrcgPos" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.ProcessingPosition3Choice addNewPrcgPos();
    
    /**
     * Unsets the "PrcgPos" element
     */
    void unsetPrcgPos();
    
    /**
     * Gets the "MsgNb" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.DocumentNumber2Choice getMsgNb();
    
    /**
     * True if has "MsgNb" element
     */
    boolean isSetMsgNb();
    
    /**
     * Sets the "MsgNb" element
     */
    void setMsgNb(tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.DocumentNumber2Choice msgNb);
    
    /**
     * Appends and returns a new empty "MsgNb" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.DocumentNumber2Choice addNewMsgNb();
    
    /**
     * Unsets the "MsgNb" element
     */
    void unsetMsgNb();
    
    /**
     * Gets the "Ref" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.References32Choice getRef();
    
    /**
     * Sets the "Ref" element
     */
    void setRef(tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.References32Choice ref);
    
    /**
     * Appends and returns a new empty "Ref" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.References32Choice addNewRef();
    
    /**
     * Gets the "LkdQty" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.PairedOrTurnedQuantity2Choice getLkdQty();
    
    /**
     * True if has "LkdQty" element
     */
    boolean isSetLkdQty();
    
    /**
     * Sets the "LkdQty" element
     */
    void setLkdQty(tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.PairedOrTurnedQuantity2Choice lkdQty);
    
    /**
     * Appends and returns a new empty "LkdQty" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.PairedOrTurnedQuantity2Choice addNewLkdQty();
    
    /**
     * Unsets the "LkdQty" element
     */
    void unsetLkdQty();
    
    /**
     * Gets the "RefOwnr" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.PartyIdentification51Choice getRefOwnr();
    
    /**
     * True if has "RefOwnr" element
     */
    boolean isSetRefOwnr();
    
    /**
     * Sets the "RefOwnr" element
     */
    void setRefOwnr(tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.PartyIdentification51Choice refOwnr);
    
    /**
     * Appends and returns a new empty "RefOwnr" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.PartyIdentification51Choice addNewRefOwnr();
    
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
        public static tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.Linkages24 newInstance() {
          return (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.Linkages24) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.Linkages24 newInstance(org.apache.xmlbeans.XmlOptions options) {
          return (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.Linkages24) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
        
        /** @param xmlAsString the string value to parse */
        public static tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.Linkages24 parse(java.lang.String xmlAsString) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.Linkages24) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, null ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.Linkages24 parse(java.lang.String xmlAsString, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.Linkages24) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, options ); }
        
        /** @param file the file from which to load an xml document */
        public static tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.Linkages24 parse(java.io.File file) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.Linkages24) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, null ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.Linkages24 parse(java.io.File file, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.Linkages24) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, options ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.Linkages24 parse(java.net.URL u) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.Linkages24) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, null ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.Linkages24 parse(java.net.URL u, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.Linkages24) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, options ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.Linkages24 parse(java.io.InputStream is) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.Linkages24) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, null ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.Linkages24 parse(java.io.InputStream is, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.Linkages24) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, options ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.Linkages24 parse(java.io.Reader r) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.Linkages24) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, null ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.Linkages24 parse(java.io.Reader r, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.Linkages24) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, options ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.Linkages24 parse(javax.xml.stream.XMLStreamReader sr) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.Linkages24) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, null ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.Linkages24 parse(javax.xml.stream.XMLStreamReader sr, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.Linkages24) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, options ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.Linkages24 parse(org.w3c.dom.Node node) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.Linkages24) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, null ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.Linkages24 parse(org.w3c.dom.Node node, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.Linkages24) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.Linkages24 parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.Linkages24) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.Linkages24 parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.Linkages24) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, options ); }
        
        private Factory() { } // No instance of this class allowed
    }
}
