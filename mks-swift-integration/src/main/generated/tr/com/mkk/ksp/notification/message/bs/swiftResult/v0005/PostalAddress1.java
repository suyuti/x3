/*
 * XML Type:  PostalAddress1
 * Namespace: http://ksp.mkk.com.tr/notification/message/BS/swiftResult/v0_005
 * Java type: tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PostalAddress1
 *
 * Automatically generated - do not modify.
 */
package tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005;


/**
 * An XML PostalAddress1(@http://ksp.mkk.com.tr/notification/message/BS/swiftResult/v0_005).
 *
 * This is a complex type.
 */
public interface PostalAddress1 extends org.apache.xmlbeans.XmlObject
{
    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(PostalAddress1.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sCCE99FCCFCCD8CCEB3F1E2781CA83230").resolveHandle("postaladdress1d73btype");
    
    /**
     * Gets the "AdrTp" element
     */
    tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.AddressType2Code.Enum getAdrTp();
    
    /**
     * Gets (as xml) the "AdrTp" element
     */
    tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.AddressType2Code xgetAdrTp();
    
    /**
     * True if has "AdrTp" element
     */
    boolean isSetAdrTp();
    
    /**
     * Sets the "AdrTp" element
     */
    void setAdrTp(tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.AddressType2Code.Enum adrTp);
    
    /**
     * Sets (as xml) the "AdrTp" element
     */
    void xsetAdrTp(tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.AddressType2Code adrTp);
    
    /**
     * Unsets the "AdrTp" element
     */
    void unsetAdrTp();
    
    /**
     * Gets array of all "AdrLine" elements
     */
    java.lang.String[] getAdrLineArray();
    
    /**
     * Gets ith "AdrLine" element
     */
    java.lang.String getAdrLineArray(int i);
    
    /**
     * Gets (as xml) array of all "AdrLine" elements
     */
    tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Max70Text[] xgetAdrLineArray();
    
    /**
     * Gets (as xml) ith "AdrLine" element
     */
    tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Max70Text xgetAdrLineArray(int i);
    
    /**
     * Returns number of "AdrLine" element
     */
    int sizeOfAdrLineArray();
    
    /**
     * Sets array of all "AdrLine" element
     */
    void setAdrLineArray(java.lang.String[] adrLineArray);
    
    /**
     * Sets ith "AdrLine" element
     */
    void setAdrLineArray(int i, java.lang.String adrLine);
    
    /**
     * Sets (as xml) array of all "AdrLine" element
     */
    void xsetAdrLineArray(tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Max70Text[] adrLineArray);
    
    /**
     * Sets (as xml) ith "AdrLine" element
     */
    void xsetAdrLineArray(int i, tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Max70Text adrLine);
    
    /**
     * Inserts the value as the ith "AdrLine" element
     */
    void insertAdrLine(int i, java.lang.String adrLine);
    
    /**
     * Appends the value as the last "AdrLine" element
     */
    void addAdrLine(java.lang.String adrLine);
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "AdrLine" element
     */
    tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Max70Text insertNewAdrLine(int i);
    
    /**
     * Appends and returns a new empty value (as xml) as the last "AdrLine" element
     */
    tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Max70Text addNewAdrLine();
    
    /**
     * Removes the ith "AdrLine" element
     */
    void removeAdrLine(int i);
    
    /**
     * Gets the "StrtNm" element
     */
    java.lang.String getStrtNm();
    
    /**
     * Gets (as xml) the "StrtNm" element
     */
    tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Max70Text xgetStrtNm();
    
    /**
     * True if has "StrtNm" element
     */
    boolean isSetStrtNm();
    
    /**
     * Sets the "StrtNm" element
     */
    void setStrtNm(java.lang.String strtNm);
    
    /**
     * Sets (as xml) the "StrtNm" element
     */
    void xsetStrtNm(tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Max70Text strtNm);
    
    /**
     * Unsets the "StrtNm" element
     */
    void unsetStrtNm();
    
    /**
     * Gets the "BldgNb" element
     */
    java.lang.String getBldgNb();
    
    /**
     * Gets (as xml) the "BldgNb" element
     */
    tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Max16Text xgetBldgNb();
    
    /**
     * True if has "BldgNb" element
     */
    boolean isSetBldgNb();
    
    /**
     * Sets the "BldgNb" element
     */
    void setBldgNb(java.lang.String bldgNb);
    
    /**
     * Sets (as xml) the "BldgNb" element
     */
    void xsetBldgNb(tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Max16Text bldgNb);
    
    /**
     * Unsets the "BldgNb" element
     */
    void unsetBldgNb();
    
    /**
     * Gets the "PstCd" element
     */
    java.lang.String getPstCd();
    
    /**
     * Gets (as xml) the "PstCd" element
     */
    tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Max16Text xgetPstCd();
    
    /**
     * True if has "PstCd" element
     */
    boolean isSetPstCd();
    
    /**
     * Sets the "PstCd" element
     */
    void setPstCd(java.lang.String pstCd);
    
    /**
     * Sets (as xml) the "PstCd" element
     */
    void xsetPstCd(tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Max16Text pstCd);
    
    /**
     * Unsets the "PstCd" element
     */
    void unsetPstCd();
    
    /**
     * Gets the "TwnNm" element
     */
    java.lang.String getTwnNm();
    
    /**
     * Gets (as xml) the "TwnNm" element
     */
    tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Max35Text xgetTwnNm();
    
    /**
     * True if has "TwnNm" element
     */
    boolean isSetTwnNm();
    
    /**
     * Sets the "TwnNm" element
     */
    void setTwnNm(java.lang.String twnNm);
    
    /**
     * Sets (as xml) the "TwnNm" element
     */
    void xsetTwnNm(tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Max35Text twnNm);
    
    /**
     * Unsets the "TwnNm" element
     */
    void unsetTwnNm();
    
    /**
     * Gets the "CtrySubDvsn" element
     */
    java.lang.String getCtrySubDvsn();
    
    /**
     * Gets (as xml) the "CtrySubDvsn" element
     */
    tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Max35Text xgetCtrySubDvsn();
    
    /**
     * True if has "CtrySubDvsn" element
     */
    boolean isSetCtrySubDvsn();
    
    /**
     * Sets the "CtrySubDvsn" element
     */
    void setCtrySubDvsn(java.lang.String ctrySubDvsn);
    
    /**
     * Sets (as xml) the "CtrySubDvsn" element
     */
    void xsetCtrySubDvsn(tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Max35Text ctrySubDvsn);
    
    /**
     * Unsets the "CtrySubDvsn" element
     */
    void unsetCtrySubDvsn();
    
    /**
     * Gets the "Ctry" element
     */
    java.lang.String getCtry();
    
    /**
     * Gets (as xml) the "Ctry" element
     */
    tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.CountryCode xgetCtry();
    
    /**
     * Sets the "Ctry" element
     */
    void setCtry(java.lang.String ctry);
    
    /**
     * Sets (as xml) the "Ctry" element
     */
    void xsetCtry(tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.CountryCode ctry);
    
    /**
     * A factory class with static methods for creating instances
     * of this type.
     */
    
    public static final class Factory
    {
        public static tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PostalAddress1 newInstance() {
          return (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PostalAddress1) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
        
        public static tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PostalAddress1 newInstance(org.apache.xmlbeans.XmlOptions options) {
          return (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PostalAddress1) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
        
        /** @param xmlAsString the string value to parse */
        public static tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PostalAddress1 parse(java.lang.String xmlAsString) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PostalAddress1) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, null ); }
        
        public static tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PostalAddress1 parse(java.lang.String xmlAsString, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PostalAddress1) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, options ); }
        
        /** @param file the file from which to load an xml document */
        public static tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PostalAddress1 parse(java.io.File file) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PostalAddress1) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, null ); }
        
        public static tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PostalAddress1 parse(java.io.File file, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PostalAddress1) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, options ); }
        
        public static tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PostalAddress1 parse(java.net.URL u) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PostalAddress1) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, null ); }
        
        public static tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PostalAddress1 parse(java.net.URL u, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PostalAddress1) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, options ); }
        
        public static tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PostalAddress1 parse(java.io.InputStream is) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PostalAddress1) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, null ); }
        
        public static tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PostalAddress1 parse(java.io.InputStream is, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PostalAddress1) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, options ); }
        
        public static tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PostalAddress1 parse(java.io.Reader r) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PostalAddress1) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, null ); }
        
        public static tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PostalAddress1 parse(java.io.Reader r, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PostalAddress1) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, options ); }
        
        public static tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PostalAddress1 parse(javax.xml.stream.XMLStreamReader sr) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PostalAddress1) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, null ); }
        
        public static tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PostalAddress1 parse(javax.xml.stream.XMLStreamReader sr, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PostalAddress1) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, options ); }
        
        public static tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PostalAddress1 parse(org.w3c.dom.Node node) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PostalAddress1) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, null ); }
        
        public static tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PostalAddress1 parse(org.w3c.dom.Node node, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PostalAddress1) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PostalAddress1 parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PostalAddress1) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PostalAddress1 parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PostalAddress1) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, options ); }
        
        private Factory() { } // No instance of this class allowed
    }
}
