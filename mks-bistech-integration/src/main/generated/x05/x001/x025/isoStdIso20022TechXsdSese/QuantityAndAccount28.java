/*
 * XML Type:  QuantityAndAccount28
 * Namespace: urn:iso:std:iso:20022:tech:xsd:sese.025.001.05
 * Java type: x05.x001.x025.isoStdIso20022TechXsdSese.QuantityAndAccount28
 *
 * Automatically generated - do not modify.
 */
package x05.x001.x025.isoStdIso20022TechXsdSese;


/**
 * An XML QuantityAndAccount28(@urn:iso:std:iso:20022:tech:xsd:sese.025.001.05).
 *
 * This is a complex type.
 */
public interface QuantityAndAccount28 extends org.apache.xmlbeans.XmlObject
{
    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(QuantityAndAccount28.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sC25E1ECAA33614907489E34E88D1F27B").resolveHandle("quantityandaccount285fb4type");
    
    /**
     * Gets the "SttldQty" element
     */
    x05.x001.x025.isoStdIso20022TechXsdSese.Quantity6Choice getSttldQty();
    
    /**
     * Sets the "SttldQty" element
     */
    void setSttldQty(x05.x001.x025.isoStdIso20022TechXsdSese.Quantity6Choice sttldQty);
    
    /**
     * Appends and returns a new empty "SttldQty" element
     */
    x05.x001.x025.isoStdIso20022TechXsdSese.Quantity6Choice addNewSttldQty();
    
    /**
     * Gets the "PrevslySttldQty" element
     */
    x05.x001.x025.isoStdIso20022TechXsdSese.FinancialInstrumentQuantity1Choice getPrevslySttldQty();
    
    /**
     * True if has "PrevslySttldQty" element
     */
    boolean isSetPrevslySttldQty();
    
    /**
     * Sets the "PrevslySttldQty" element
     */
    void setPrevslySttldQty(x05.x001.x025.isoStdIso20022TechXsdSese.FinancialInstrumentQuantity1Choice prevslySttldQty);
    
    /**
     * Appends and returns a new empty "PrevslySttldQty" element
     */
    x05.x001.x025.isoStdIso20022TechXsdSese.FinancialInstrumentQuantity1Choice addNewPrevslySttldQty();
    
    /**
     * Unsets the "PrevslySttldQty" element
     */
    void unsetPrevslySttldQty();
    
    /**
     * Gets the "RmngToBeSttldQty" element
     */
    x05.x001.x025.isoStdIso20022TechXsdSese.FinancialInstrumentQuantity1Choice getRmngToBeSttldQty();
    
    /**
     * True if has "RmngToBeSttldQty" element
     */
    boolean isSetRmngToBeSttldQty();
    
    /**
     * Sets the "RmngToBeSttldQty" element
     */
    void setRmngToBeSttldQty(x05.x001.x025.isoStdIso20022TechXsdSese.FinancialInstrumentQuantity1Choice rmngToBeSttldQty);
    
    /**
     * Appends and returns a new empty "RmngToBeSttldQty" element
     */
    x05.x001.x025.isoStdIso20022TechXsdSese.FinancialInstrumentQuantity1Choice addNewRmngToBeSttldQty();
    
    /**
     * Unsets the "RmngToBeSttldQty" element
     */
    void unsetRmngToBeSttldQty();
    
    /**
     * Gets the "PrevslySttldAmt" element
     */
    x05.x001.x025.isoStdIso20022TechXsdSese.AmountAndDirection7 getPrevslySttldAmt();
    
    /**
     * True if has "PrevslySttldAmt" element
     */
    boolean isSetPrevslySttldAmt();
    
    /**
     * Sets the "PrevslySttldAmt" element
     */
    void setPrevslySttldAmt(x05.x001.x025.isoStdIso20022TechXsdSese.AmountAndDirection7 prevslySttldAmt);
    
    /**
     * Appends and returns a new empty "PrevslySttldAmt" element
     */
    x05.x001.x025.isoStdIso20022TechXsdSese.AmountAndDirection7 addNewPrevslySttldAmt();
    
    /**
     * Unsets the "PrevslySttldAmt" element
     */
    void unsetPrevslySttldAmt();
    
    /**
     * Gets the "RmngToBeSttldAmt" element
     */
    x05.x001.x025.isoStdIso20022TechXsdSese.AmountAndDirection7 getRmngToBeSttldAmt();
    
    /**
     * True if has "RmngToBeSttldAmt" element
     */
    boolean isSetRmngToBeSttldAmt();
    
    /**
     * Sets the "RmngToBeSttldAmt" element
     */
    void setRmngToBeSttldAmt(x05.x001.x025.isoStdIso20022TechXsdSese.AmountAndDirection7 rmngToBeSttldAmt);
    
    /**
     * Appends and returns a new empty "RmngToBeSttldAmt" element
     */
    x05.x001.x025.isoStdIso20022TechXsdSese.AmountAndDirection7 addNewRmngToBeSttldAmt();
    
    /**
     * Unsets the "RmngToBeSttldAmt" element
     */
    void unsetRmngToBeSttldAmt();
    
    /**
     * Gets the "DnmtnChc" element
     */
    java.lang.String getDnmtnChc();
    
    /**
     * Gets (as xml) the "DnmtnChc" element
     */
    x05.x001.x025.isoStdIso20022TechXsdSese.Max210Text xgetDnmtnChc();
    
    /**
     * True if has "DnmtnChc" element
     */
    boolean isSetDnmtnChc();
    
    /**
     * Sets the "DnmtnChc" element
     */
    void setDnmtnChc(java.lang.String dnmtnChc);
    
    /**
     * Sets (as xml) the "DnmtnChc" element
     */
    void xsetDnmtnChc(x05.x001.x025.isoStdIso20022TechXsdSese.Max210Text dnmtnChc);
    
    /**
     * Unsets the "DnmtnChc" element
     */
    void unsetDnmtnChc();
    
    /**
     * Gets the "AcctOwnr" element
     */
    x05.x001.x025.isoStdIso20022TechXsdSese.PartyIdentification36Choice getAcctOwnr();
    
    /**
     * True if has "AcctOwnr" element
     */
    boolean isSetAcctOwnr();
    
    /**
     * Sets the "AcctOwnr" element
     */
    void setAcctOwnr(x05.x001.x025.isoStdIso20022TechXsdSese.PartyIdentification36Choice acctOwnr);
    
    /**
     * Appends and returns a new empty "AcctOwnr" element
     */
    x05.x001.x025.isoStdIso20022TechXsdSese.PartyIdentification36Choice addNewAcctOwnr();
    
    /**
     * Unsets the "AcctOwnr" element
     */
    void unsetAcctOwnr();
    
    /**
     * Gets the "SfkpgAcct" element
     */
    x05.x001.x025.isoStdIso20022TechXsdSese.SecuritiesAccount13 getSfkpgAcct();
    
    /**
     * Sets the "SfkpgAcct" element
     */
    void setSfkpgAcct(x05.x001.x025.isoStdIso20022TechXsdSese.SecuritiesAccount13 sfkpgAcct);
    
    /**
     * Appends and returns a new empty "SfkpgAcct" element
     */
    x05.x001.x025.isoStdIso20022TechXsdSese.SecuritiesAccount13 addNewSfkpgAcct();
    
    /**
     * Gets the "CshAcct" element
     */
    x05.x001.x025.isoStdIso20022TechXsdSese.CashAccountIdentification5Choice getCshAcct();
    
    /**
     * True if has "CshAcct" element
     */
    boolean isSetCshAcct();
    
    /**
     * Sets the "CshAcct" element
     */
    void setCshAcct(x05.x001.x025.isoStdIso20022TechXsdSese.CashAccountIdentification5Choice cshAcct);
    
    /**
     * Appends and returns a new empty "CshAcct" element
     */
    x05.x001.x025.isoStdIso20022TechXsdSese.CashAccountIdentification5Choice addNewCshAcct();
    
    /**
     * Unsets the "CshAcct" element
     */
    void unsetCshAcct();
    
    /**
     * Gets array of all "QtyBrkdwn" elements
     */
    x05.x001.x025.isoStdIso20022TechXsdSese.QuantityBreakdown16[] getQtyBrkdwnArray();
    
    /**
     * Gets ith "QtyBrkdwn" element
     */
    x05.x001.x025.isoStdIso20022TechXsdSese.QuantityBreakdown16 getQtyBrkdwnArray(int i);
    
    /**
     * Returns number of "QtyBrkdwn" element
     */
    int sizeOfQtyBrkdwnArray();
    
    /**
     * Sets array of all "QtyBrkdwn" element
     */
    void setQtyBrkdwnArray(x05.x001.x025.isoStdIso20022TechXsdSese.QuantityBreakdown16[] qtyBrkdwnArray);
    
    /**
     * Sets ith "QtyBrkdwn" element
     */
    void setQtyBrkdwnArray(int i, x05.x001.x025.isoStdIso20022TechXsdSese.QuantityBreakdown16 qtyBrkdwn);
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "QtyBrkdwn" element
     */
    x05.x001.x025.isoStdIso20022TechXsdSese.QuantityBreakdown16 insertNewQtyBrkdwn(int i);
    
    /**
     * Appends and returns a new empty value (as xml) as the last "QtyBrkdwn" element
     */
    x05.x001.x025.isoStdIso20022TechXsdSese.QuantityBreakdown16 addNewQtyBrkdwn();
    
    /**
     * Removes the ith "QtyBrkdwn" element
     */
    void removeQtyBrkdwn(int i);
    
    /**
     * Gets the "SfkpgPlc" element
     */
    x05.x001.x025.isoStdIso20022TechXsdSese.SafekeepingPlaceFormat3Choice getSfkpgPlc();
    
    /**
     * True if has "SfkpgPlc" element
     */
    boolean isSetSfkpgPlc();
    
    /**
     * Sets the "SfkpgPlc" element
     */
    void setSfkpgPlc(x05.x001.x025.isoStdIso20022TechXsdSese.SafekeepingPlaceFormat3Choice sfkpgPlc);
    
    /**
     * Appends and returns a new empty "SfkpgPlc" element
     */
    x05.x001.x025.isoStdIso20022TechXsdSese.SafekeepingPlaceFormat3Choice addNewSfkpgPlc();
    
    /**
     * Unsets the "SfkpgPlc" element
     */
    void unsetSfkpgPlc();
    
    /**
     * A factory class with static methods for creating instances
     * of this type.
     */
    
    public static final class Factory
    {
        public static x05.x001.x025.isoStdIso20022TechXsdSese.QuantityAndAccount28 newInstance() {
          return (x05.x001.x025.isoStdIso20022TechXsdSese.QuantityAndAccount28) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
        
        public static x05.x001.x025.isoStdIso20022TechXsdSese.QuantityAndAccount28 newInstance(org.apache.xmlbeans.XmlOptions options) {
          return (x05.x001.x025.isoStdIso20022TechXsdSese.QuantityAndAccount28) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
        
        /** @param xmlAsString the string value to parse */
        public static x05.x001.x025.isoStdIso20022TechXsdSese.QuantityAndAccount28 parse(java.lang.String xmlAsString) throws org.apache.xmlbeans.XmlException {
          return (x05.x001.x025.isoStdIso20022TechXsdSese.QuantityAndAccount28) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, null ); }
        
        public static x05.x001.x025.isoStdIso20022TechXsdSese.QuantityAndAccount28 parse(java.lang.String xmlAsString, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (x05.x001.x025.isoStdIso20022TechXsdSese.QuantityAndAccount28) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, options ); }
        
        /** @param file the file from which to load an xml document */
        public static x05.x001.x025.isoStdIso20022TechXsdSese.QuantityAndAccount28 parse(java.io.File file) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (x05.x001.x025.isoStdIso20022TechXsdSese.QuantityAndAccount28) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, null ); }
        
        public static x05.x001.x025.isoStdIso20022TechXsdSese.QuantityAndAccount28 parse(java.io.File file, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (x05.x001.x025.isoStdIso20022TechXsdSese.QuantityAndAccount28) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, options ); }
        
        public static x05.x001.x025.isoStdIso20022TechXsdSese.QuantityAndAccount28 parse(java.net.URL u) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (x05.x001.x025.isoStdIso20022TechXsdSese.QuantityAndAccount28) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, null ); }
        
        public static x05.x001.x025.isoStdIso20022TechXsdSese.QuantityAndAccount28 parse(java.net.URL u, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (x05.x001.x025.isoStdIso20022TechXsdSese.QuantityAndAccount28) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, options ); }
        
        public static x05.x001.x025.isoStdIso20022TechXsdSese.QuantityAndAccount28 parse(java.io.InputStream is) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (x05.x001.x025.isoStdIso20022TechXsdSese.QuantityAndAccount28) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, null ); }
        
        public static x05.x001.x025.isoStdIso20022TechXsdSese.QuantityAndAccount28 parse(java.io.InputStream is, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (x05.x001.x025.isoStdIso20022TechXsdSese.QuantityAndAccount28) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, options ); }
        
        public static x05.x001.x025.isoStdIso20022TechXsdSese.QuantityAndAccount28 parse(java.io.Reader r) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (x05.x001.x025.isoStdIso20022TechXsdSese.QuantityAndAccount28) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, null ); }
        
        public static x05.x001.x025.isoStdIso20022TechXsdSese.QuantityAndAccount28 parse(java.io.Reader r, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (x05.x001.x025.isoStdIso20022TechXsdSese.QuantityAndAccount28) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, options ); }
        
        public static x05.x001.x025.isoStdIso20022TechXsdSese.QuantityAndAccount28 parse(javax.xml.stream.XMLStreamReader sr) throws org.apache.xmlbeans.XmlException {
          return (x05.x001.x025.isoStdIso20022TechXsdSese.QuantityAndAccount28) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, null ); }
        
        public static x05.x001.x025.isoStdIso20022TechXsdSese.QuantityAndAccount28 parse(javax.xml.stream.XMLStreamReader sr, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (x05.x001.x025.isoStdIso20022TechXsdSese.QuantityAndAccount28) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, options ); }
        
        public static x05.x001.x025.isoStdIso20022TechXsdSese.QuantityAndAccount28 parse(org.w3c.dom.Node node) throws org.apache.xmlbeans.XmlException {
          return (x05.x001.x025.isoStdIso20022TechXsdSese.QuantityAndAccount28) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, null ); }
        
        public static x05.x001.x025.isoStdIso20022TechXsdSese.QuantityAndAccount28 parse(org.w3c.dom.Node node, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (x05.x001.x025.isoStdIso20022TechXsdSese.QuantityAndAccount28) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static x05.x001.x025.isoStdIso20022TechXsdSese.QuantityAndAccount28 parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (x05.x001.x025.isoStdIso20022TechXsdSese.QuantityAndAccount28) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static x05.x001.x025.isoStdIso20022TechXsdSese.QuantityAndAccount28 parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (x05.x001.x025.isoStdIso20022TechXsdSese.QuantityAndAccount28) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, options ); }
        
        private Factory() { } // No instance of this class allowed
    }
}
