/*
 * XML Type:  QuantityAndAccount37
 * Namespace: http://ksp.mkk.com.tr/transfer/message/KTE/MT544MT546/NEWMSG
 * Java type: tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.QuantityAndAccount37
 *
 * Automatically generated - do not modify.
 */
package tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg;


/**
 * An XML QuantityAndAccount37(@http://ksp.mkk.com.tr/transfer/message/KTE/MT544MT546/NEWMSG).
 *
 * This is a complex type.
 */
public interface QuantityAndAccount37 extends org.apache.xmlbeans.XmlObject
{
    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(QuantityAndAccount37.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sCCE99FCCFCCD8CCEB3F1E2781CA83230").resolveHandle("quantityandaccount37528ctype");
    
    /**
     * Gets the "SttldQty" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.Quantity10Choice getSttldQty();
    
    /**
     * Sets the "SttldQty" element
     */
    void setSttldQty(tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.Quantity10Choice sttldQty);
    
    /**
     * Appends and returns a new empty "SttldQty" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.Quantity10Choice addNewSttldQty();
    
    /**
     * Gets the "PrevslySttldQty" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.FinancialInstrumentQuantity15Choice getPrevslySttldQty();
    
    /**
     * True if has "PrevslySttldQty" element
     */
    boolean isSetPrevslySttldQty();
    
    /**
     * Sets the "PrevslySttldQty" element
     */
    void setPrevslySttldQty(tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.FinancialInstrumentQuantity15Choice prevslySttldQty);
    
    /**
     * Appends and returns a new empty "PrevslySttldQty" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.FinancialInstrumentQuantity15Choice addNewPrevslySttldQty();
    
    /**
     * Unsets the "PrevslySttldQty" element
     */
    void unsetPrevslySttldQty();
    
    /**
     * Gets the "RmngToBeSttldQty" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.FinancialInstrumentQuantity15Choice getRmngToBeSttldQty();
    
    /**
     * True if has "RmngToBeSttldQty" element
     */
    boolean isSetRmngToBeSttldQty();
    
    /**
     * Sets the "RmngToBeSttldQty" element
     */
    void setRmngToBeSttldQty(tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.FinancialInstrumentQuantity15Choice rmngToBeSttldQty);
    
    /**
     * Appends and returns a new empty "RmngToBeSttldQty" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.FinancialInstrumentQuantity15Choice addNewRmngToBeSttldQty();
    
    /**
     * Unsets the "RmngToBeSttldQty" element
     */
    void unsetRmngToBeSttldQty();
    
    /**
     * Gets the "PrevslySttldAmt" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.AmountAndDirection15 getPrevslySttldAmt();
    
    /**
     * True if has "PrevslySttldAmt" element
     */
    boolean isSetPrevslySttldAmt();
    
    /**
     * Sets the "PrevslySttldAmt" element
     */
    void setPrevslySttldAmt(tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.AmountAndDirection15 prevslySttldAmt);
    
    /**
     * Appends and returns a new empty "PrevslySttldAmt" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.AmountAndDirection15 addNewPrevslySttldAmt();
    
    /**
     * Unsets the "PrevslySttldAmt" element
     */
    void unsetPrevslySttldAmt();
    
    /**
     * Gets the "RmngToBeSttldAmt" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.AmountAndDirection15 getRmngToBeSttldAmt();
    
    /**
     * True if has "RmngToBeSttldAmt" element
     */
    boolean isSetRmngToBeSttldAmt();
    
    /**
     * Sets the "RmngToBeSttldAmt" element
     */
    void setRmngToBeSttldAmt(tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.AmountAndDirection15 rmngToBeSttldAmt);
    
    /**
     * Appends and returns a new empty "RmngToBeSttldAmt" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.AmountAndDirection15 addNewRmngToBeSttldAmt();
    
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
    tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.RestrictedFINXMax210Text xgetDnmtnChc();
    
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
    void xsetDnmtnChc(tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.RestrictedFINXMax210Text dnmtnChc);
    
    /**
     * Unsets the "DnmtnChc" element
     */
    void unsetDnmtnChc();
    
    /**
     * Gets the "AcctOwnr" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.PartyIdentification51Choice getAcctOwnr();
    
    /**
     * True if has "AcctOwnr" element
     */
    boolean isSetAcctOwnr();
    
    /**
     * Sets the "AcctOwnr" element
     */
    void setAcctOwnr(tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.PartyIdentification51Choice acctOwnr);
    
    /**
     * Appends and returns a new empty "AcctOwnr" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.PartyIdentification51Choice addNewAcctOwnr();
    
    /**
     * Unsets the "AcctOwnr" element
     */
    void unsetAcctOwnr();
    
    /**
     * Gets the "SfkpgAcct" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.SecuritiesAccount17 getSfkpgAcct();
    
    /**
     * Sets the "SfkpgAcct" element
     */
    void setSfkpgAcct(tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.SecuritiesAccount17 sfkpgAcct);
    
    /**
     * Appends and returns a new empty "SfkpgAcct" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.SecuritiesAccount17 addNewSfkpgAcct();
    
    /**
     * Gets the "CshAcct" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.CashAccountIdentification6Choice getCshAcct();
    
    /**
     * True if has "CshAcct" element
     */
    boolean isSetCshAcct();
    
    /**
     * Sets the "CshAcct" element
     */
    void setCshAcct(tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.CashAccountIdentification6Choice cshAcct);
    
    /**
     * Appends and returns a new empty "CshAcct" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.CashAccountIdentification6Choice addNewCshAcct();
    
    /**
     * Unsets the "CshAcct" element
     */
    void unsetCshAcct();
    
    /**
     * Gets array of all "QtyBrkdwn" elements
     */
    tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.QuantityBreakdown21[] getQtyBrkdwnArray();
    
    /**
     * Gets ith "QtyBrkdwn" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.QuantityBreakdown21 getQtyBrkdwnArray(int i);
    
    /**
     * Returns number of "QtyBrkdwn" element
     */
    int sizeOfQtyBrkdwnArray();
    
    /**
     * Sets array of all "QtyBrkdwn" element
     */
    void setQtyBrkdwnArray(tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.QuantityBreakdown21[] qtyBrkdwnArray);
    
    /**
     * Sets ith "QtyBrkdwn" element
     */
    void setQtyBrkdwnArray(int i, tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.QuantityBreakdown21 qtyBrkdwn);
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "QtyBrkdwn" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.QuantityBreakdown21 insertNewQtyBrkdwn(int i);
    
    /**
     * Appends and returns a new empty value (as xml) as the last "QtyBrkdwn" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.QuantityBreakdown21 addNewQtyBrkdwn();
    
    /**
     * Removes the ith "QtyBrkdwn" element
     */
    void removeQtyBrkdwn(int i);
    
    /**
     * Gets the "SfkpgPlc" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.SafekeepingPlaceFormat4Choice getSfkpgPlc();
    
    /**
     * True if has "SfkpgPlc" element
     */
    boolean isSetSfkpgPlc();
    
    /**
     * Sets the "SfkpgPlc" element
     */
    void setSfkpgPlc(tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.SafekeepingPlaceFormat4Choice sfkpgPlc);
    
    /**
     * Appends and returns a new empty "SfkpgPlc" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.SafekeepingPlaceFormat4Choice addNewSfkpgPlc();
    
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
        public static tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.QuantityAndAccount37 newInstance() {
          return (tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.QuantityAndAccount37) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.QuantityAndAccount37 newInstance(org.apache.xmlbeans.XmlOptions options) {
          return (tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.QuantityAndAccount37) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
        
        /** @param xmlAsString the string value to parse */
        public static tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.QuantityAndAccount37 parse(java.lang.String xmlAsString) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.QuantityAndAccount37) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, null ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.QuantityAndAccount37 parse(java.lang.String xmlAsString, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.QuantityAndAccount37) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, options ); }
        
        /** @param file the file from which to load an xml document */
        public static tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.QuantityAndAccount37 parse(java.io.File file) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.QuantityAndAccount37) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, null ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.QuantityAndAccount37 parse(java.io.File file, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.QuantityAndAccount37) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, options ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.QuantityAndAccount37 parse(java.net.URL u) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.QuantityAndAccount37) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, null ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.QuantityAndAccount37 parse(java.net.URL u, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.QuantityAndAccount37) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, options ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.QuantityAndAccount37 parse(java.io.InputStream is) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.QuantityAndAccount37) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, null ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.QuantityAndAccount37 parse(java.io.InputStream is, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.QuantityAndAccount37) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, options ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.QuantityAndAccount37 parse(java.io.Reader r) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.QuantityAndAccount37) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, null ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.QuantityAndAccount37 parse(java.io.Reader r, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.QuantityAndAccount37) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, options ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.QuantityAndAccount37 parse(javax.xml.stream.XMLStreamReader sr) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.QuantityAndAccount37) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, null ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.QuantityAndAccount37 parse(javax.xml.stream.XMLStreamReader sr, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.QuantityAndAccount37) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, options ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.QuantityAndAccount37 parse(org.w3c.dom.Node node) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.QuantityAndAccount37) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, null ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.QuantityAndAccount37 parse(org.w3c.dom.Node node, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.QuantityAndAccount37) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.QuantityAndAccount37 parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.QuantityAndAccount37) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.QuantityAndAccount37 parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.QuantityAndAccount37) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, options ); }
        
        private Factory() { } // No instance of this class allowed
    }
}
