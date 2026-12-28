/*
 * XML Type:  PartyIdentification34
 * Namespace: http://ksp.mkk.com.tr/rightusing/message/rightusing/MT565/NEWMSG
 * Java type: tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.PartyIdentification34
 *
 * Automatically generated - do not modify.
 */
package tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg;


/**
 * An XML PartyIdentification34(@http://ksp.mkk.com.tr/rightusing/message/rightusing/MT565/NEWMSG).
 *
 * This is a complex type.
 */
public interface PartyIdentification34 extends org.apache.xmlbeans.XmlObject
{
    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(PartyIdentification34.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sCCE99FCCFCCD8CCEB3F1E2781CA83230").resolveHandle("partyidentification34749atype");
    
    /**
     * Gets the "OwnrId" element
     */
    tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.PartyIdentification16Choice getOwnrId();
    
    /**
     * Sets the "OwnrId" element
     */
    void setOwnrId(tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.PartyIdentification16Choice ownrId);
    
    /**
     * Appends and returns a new empty "OwnrId" element
     */
    tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.PartyIdentification16Choice addNewOwnrId();
    
    /**
     * Gets array of all "AltrnId" elements
     */
    tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.AlternatePartyIdentification3[] getAltrnIdArray();
    
    /**
     * Gets ith "AltrnId" element
     */
    tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.AlternatePartyIdentification3 getAltrnIdArray(int i);
    
    /**
     * Returns number of "AltrnId" element
     */
    int sizeOfAltrnIdArray();
    
    /**
     * Sets array of all "AltrnId" element
     */
    void setAltrnIdArray(tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.AlternatePartyIdentification3[] altrnIdArray);
    
    /**
     * Sets ith "AltrnId" element
     */
    void setAltrnIdArray(int i, tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.AlternatePartyIdentification3 altrnId);
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "AltrnId" element
     */
    tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.AlternatePartyIdentification3 insertNewAltrnId(int i);
    
    /**
     * Appends and returns a new empty value (as xml) as the last "AltrnId" element
     */
    tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.AlternatePartyIdentification3 addNewAltrnId();
    
    /**
     * Removes the ith "AltrnId" element
     */
    void removeAltrnId(int i);
    
    /**
     * Gets the "DmclCtry" element
     */
    java.lang.String getDmclCtry();
    
    /**
     * Gets (as xml) the "DmclCtry" element
     */
    tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CountryCode xgetDmclCtry();
    
    /**
     * True if has "DmclCtry" element
     */
    boolean isSetDmclCtry();
    
    /**
     * Sets the "DmclCtry" element
     */
    void setDmclCtry(java.lang.String dmclCtry);
    
    /**
     * Sets (as xml) the "DmclCtry" element
     */
    void xsetDmclCtry(tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CountryCode dmclCtry);
    
    /**
     * Unsets the "DmclCtry" element
     */
    void unsetDmclCtry();
    
    /**
     * Gets array of all "NonDmclCtry" elements
     */
    java.lang.String[] getNonDmclCtryArray();
    
    /**
     * Gets ith "NonDmclCtry" element
     */
    java.lang.String getNonDmclCtryArray(int i);
    
    /**
     * Gets (as xml) array of all "NonDmclCtry" elements
     */
    tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CountryCode[] xgetNonDmclCtryArray();
    
    /**
     * Gets (as xml) ith "NonDmclCtry" element
     */
    tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CountryCode xgetNonDmclCtryArray(int i);
    
    /**
     * Returns number of "NonDmclCtry" element
     */
    int sizeOfNonDmclCtryArray();
    
    /**
     * Sets array of all "NonDmclCtry" element
     */
    void setNonDmclCtryArray(java.lang.String[] nonDmclCtryArray);
    
    /**
     * Sets ith "NonDmclCtry" element
     */
    void setNonDmclCtryArray(int i, java.lang.String nonDmclCtry);
    
    /**
     * Sets (as xml) array of all "NonDmclCtry" element
     */
    void xsetNonDmclCtryArray(tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CountryCode[] nonDmclCtryArray);
    
    /**
     * Sets (as xml) ith "NonDmclCtry" element
     */
    void xsetNonDmclCtryArray(int i, tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CountryCode nonDmclCtry);
    
    /**
     * Inserts the value as the ith "NonDmclCtry" element
     */
    void insertNonDmclCtry(int i, java.lang.String nonDmclCtry);
    
    /**
     * Appends the value as the last "NonDmclCtry" element
     */
    void addNonDmclCtry(java.lang.String nonDmclCtry);
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "NonDmclCtry" element
     */
    tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CountryCode insertNewNonDmclCtry(int i);
    
    /**
     * Appends and returns a new empty value (as xml) as the last "NonDmclCtry" element
     */
    tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CountryCode addNewNonDmclCtry();
    
    /**
     * Removes the ith "NonDmclCtry" element
     */
    void removeNonDmclCtry(int i);
    
    /**
     * Gets the "OwndSctiesQty" element
     */
    tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.FinancialInstrumentQuantity15Choice getOwndSctiesQty();
    
    /**
     * Sets the "OwndSctiesQty" element
     */
    void setOwndSctiesQty(tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.FinancialInstrumentQuantity15Choice owndSctiesQty);
    
    /**
     * Appends and returns a new empty "OwndSctiesQty" element
     */
    tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.FinancialInstrumentQuantity15Choice addNewOwndSctiesQty();
    
    /**
     * Gets array of all "CertfctnTp" elements
     */
    tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.BeneficiaryCertificationType4Choice[] getCertfctnTpArray();
    
    /**
     * Gets ith "CertfctnTp" element
     */
    tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.BeneficiaryCertificationType4Choice getCertfctnTpArray(int i);
    
    /**
     * Returns number of "CertfctnTp" element
     */
    int sizeOfCertfctnTpArray();
    
    /**
     * Sets array of all "CertfctnTp" element
     */
    void setCertfctnTpArray(tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.BeneficiaryCertificationType4Choice[] certfctnTpArray);
    
    /**
     * Sets ith "CertfctnTp" element
     */
    void setCertfctnTpArray(int i, tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.BeneficiaryCertificationType4Choice certfctnTp);
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "CertfctnTp" element
     */
    tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.BeneficiaryCertificationType4Choice insertNewCertfctnTp(int i);
    
    /**
     * Appends and returns a new empty value (as xml) as the last "CertfctnTp" element
     */
    tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.BeneficiaryCertificationType4Choice addNewCertfctnTp();
    
    /**
     * Removes the ith "CertfctnTp" element
     */
    void removeCertfctnTp(int i);
    
    /**
     * Gets the "DclrtnDtls" element
     */
    java.lang.String getDclrtnDtls();
    
    /**
     * Gets (as xml) the "DclrtnDtls" element
     */
    tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.RestrictedFINXMax350Text xgetDclrtnDtls();
    
    /**
     * True if has "DclrtnDtls" element
     */
    boolean isSetDclrtnDtls();
    
    /**
     * Sets the "DclrtnDtls" element
     */
    void setDclrtnDtls(java.lang.String dclrtnDtls);
    
    /**
     * Sets (as xml) the "DclrtnDtls" element
     */
    void xsetDclrtnDtls(tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.RestrictedFINXMax350Text dclrtnDtls);
    
    /**
     * Unsets the "DclrtnDtls" element
     */
    void unsetDclrtnDtls();
    
    /**
     * A factory class with static methods for creating instances
     * of this type.
     */
    
    public static final class Factory
    {
        public static tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.PartyIdentification34 newInstance() {
          return (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.PartyIdentification34) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
        
        public static tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.PartyIdentification34 newInstance(org.apache.xmlbeans.XmlOptions options) {
          return (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.PartyIdentification34) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
        
        /** @param xmlAsString the string value to parse */
        public static tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.PartyIdentification34 parse(java.lang.String xmlAsString) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.PartyIdentification34) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, null ); }
        
        public static tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.PartyIdentification34 parse(java.lang.String xmlAsString, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.PartyIdentification34) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, options ); }
        
        /** @param file the file from which to load an xml document */
        public static tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.PartyIdentification34 parse(java.io.File file) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.PartyIdentification34) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, null ); }
        
        public static tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.PartyIdentification34 parse(java.io.File file, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.PartyIdentification34) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, options ); }
        
        public static tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.PartyIdentification34 parse(java.net.URL u) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.PartyIdentification34) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, null ); }
        
        public static tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.PartyIdentification34 parse(java.net.URL u, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.PartyIdentification34) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, options ); }
        
        public static tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.PartyIdentification34 parse(java.io.InputStream is) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.PartyIdentification34) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, null ); }
        
        public static tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.PartyIdentification34 parse(java.io.InputStream is, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.PartyIdentification34) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, options ); }
        
        public static tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.PartyIdentification34 parse(java.io.Reader r) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.PartyIdentification34) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, null ); }
        
        public static tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.PartyIdentification34 parse(java.io.Reader r, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.PartyIdentification34) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, options ); }
        
        public static tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.PartyIdentification34 parse(javax.xml.stream.XMLStreamReader sr) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.PartyIdentification34) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, null ); }
        
        public static tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.PartyIdentification34 parse(javax.xml.stream.XMLStreamReader sr, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.PartyIdentification34) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, options ); }
        
        public static tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.PartyIdentification34 parse(org.w3c.dom.Node node) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.PartyIdentification34) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, null ); }
        
        public static tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.PartyIdentification34 parse(org.w3c.dom.Node node, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.PartyIdentification34) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.PartyIdentification34 parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.PartyIdentification34) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.PartyIdentification34 parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.PartyIdentification34) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, options ); }
        
        private Factory() { } // No instance of this class allowed
    }
}
