/*
 * XML Type:  FinancialInstrumentAttributes9
 * Namespace: http://ksp.mkk.com.tr/rightusing/message/rightusing/MT565/NEWMSG
 * Java type: tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.FinancialInstrumentAttributes9
 *
 * Automatically generated - do not modify.
 */
package tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg;


/**
 * An XML FinancialInstrumentAttributes9(@http://ksp.mkk.com.tr/rightusing/message/rightusing/MT565/NEWMSG).
 *
 * This is a complex type.
 */
public interface FinancialInstrumentAttributes9 extends org.apache.xmlbeans.XmlObject
{
    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(FinancialInstrumentAttributes9.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sCCE99FCCFCCD8CCEB3F1E2781CA83230").resolveHandle("financialinstrumentattributes9c0cbtype");
    
    /**
     * Gets the "SctyId" element
     */
    tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.SecurityIdentification12 getSctyId();
    
    /**
     * True if has "SctyId" element
     */
    boolean isSetSctyId();
    
    /**
     * Sets the "SctyId" element
     */
    void setSctyId(tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.SecurityIdentification12 sctyId);
    
    /**
     * Appends and returns a new empty "SctyId" element
     */
    tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.SecurityIdentification12 addNewSctyId();
    
    /**
     * Unsets the "SctyId" element
     */
    void unsetSctyId();
    
    /**
     * Gets the "PlcOfListg" element
     */
    tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.MarketIdentification7 getPlcOfListg();
    
    /**
     * True if has "PlcOfListg" element
     */
    boolean isSetPlcOfListg();
    
    /**
     * Sets the "PlcOfListg" element
     */
    void setPlcOfListg(tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.MarketIdentification7 plcOfListg);
    
    /**
     * Appends and returns a new empty "PlcOfListg" element
     */
    tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.MarketIdentification7 addNewPlcOfListg();
    
    /**
     * Unsets the "PlcOfListg" element
     */
    void unsetPlcOfListg();
    
    /**
     * Gets the "DayCntBsis" element
     */
    tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.InterestComputationMethodFormat2Choice getDayCntBsis();
    
    /**
     * True if has "DayCntBsis" element
     */
    boolean isSetDayCntBsis();
    
    /**
     * Sets the "DayCntBsis" element
     */
    void setDayCntBsis(tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.InterestComputationMethodFormat2Choice dayCntBsis);
    
    /**
     * Appends and returns a new empty "DayCntBsis" element
     */
    tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.InterestComputationMethodFormat2Choice addNewDayCntBsis();
    
    /**
     * Unsets the "DayCntBsis" element
     */
    void unsetDayCntBsis();
    
    /**
     * Gets the "ClssfctnTp" element
     */
    tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.ClassificationType3Choice getClssfctnTp();
    
    /**
     * True if has "ClssfctnTp" element
     */
    boolean isSetClssfctnTp();
    
    /**
     * Sets the "ClssfctnTp" element
     */
    void setClssfctnTp(tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.ClassificationType3Choice clssfctnTp);
    
    /**
     * Appends and returns a new empty "ClssfctnTp" element
     */
    tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.ClassificationType3Choice addNewClssfctnTp();
    
    /**
     * Unsets the "ClssfctnTp" element
     */
    void unsetClssfctnTp();
    
    /**
     * Gets the "DnmtnCcy" element
     */
    java.lang.String getDnmtnCcy();
    
    /**
     * Gets (as xml) the "DnmtnCcy" element
     */
    tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.ActiveOrHistoricCurrencyCode xgetDnmtnCcy();
    
    /**
     * True if has "DnmtnCcy" element
     */
    boolean isSetDnmtnCcy();
    
    /**
     * Sets the "DnmtnCcy" element
     */
    void setDnmtnCcy(java.lang.String dnmtnCcy);
    
    /**
     * Sets (as xml) the "DnmtnCcy" element
     */
    void xsetDnmtnCcy(tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.ActiveOrHistoricCurrencyCode dnmtnCcy);
    
    /**
     * Unsets the "DnmtnCcy" element
     */
    void unsetDnmtnCcy();
    
    /**
     * Gets the "NxtCpnDt" element
     */
    java.util.Calendar getNxtCpnDt();
    
    /**
     * Gets (as xml) the "NxtCpnDt" element
     */
    tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.ISODate xgetNxtCpnDt();
    
    /**
     * True if has "NxtCpnDt" element
     */
    boolean isSetNxtCpnDt();
    
    /**
     * Sets the "NxtCpnDt" element
     */
    void setNxtCpnDt(java.util.Calendar nxtCpnDt);
    
    /**
     * Sets (as xml) the "NxtCpnDt" element
     */
    void xsetNxtCpnDt(tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.ISODate nxtCpnDt);
    
    /**
     * Unsets the "NxtCpnDt" element
     */
    void unsetNxtCpnDt();
    
    /**
     * Gets the "XpryDt" element
     */
    java.util.Calendar getXpryDt();
    
    /**
     * Gets (as xml) the "XpryDt" element
     */
    tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.ISODate xgetXpryDt();
    
    /**
     * True if has "XpryDt" element
     */
    boolean isSetXpryDt();
    
    /**
     * Sets the "XpryDt" element
     */
    void setXpryDt(java.util.Calendar xpryDt);
    
    /**
     * Sets (as xml) the "XpryDt" element
     */
    void xsetXpryDt(tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.ISODate xpryDt);
    
    /**
     * Unsets the "XpryDt" element
     */
    void unsetXpryDt();
    
    /**
     * Gets the "FltgRateFxgDt" element
     */
    java.util.Calendar getFltgRateFxgDt();
    
    /**
     * Gets (as xml) the "FltgRateFxgDt" element
     */
    tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.ISODate xgetFltgRateFxgDt();
    
    /**
     * True if has "FltgRateFxgDt" element
     */
    boolean isSetFltgRateFxgDt();
    
    /**
     * Sets the "FltgRateFxgDt" element
     */
    void setFltgRateFxgDt(java.util.Calendar fltgRateFxgDt);
    
    /**
     * Sets (as xml) the "FltgRateFxgDt" element
     */
    void xsetFltgRateFxgDt(tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.ISODate fltgRateFxgDt);
    
    /**
     * Unsets the "FltgRateFxgDt" element
     */
    void unsetFltgRateFxgDt();
    
    /**
     * Gets the "MtrtyDt" element
     */
    java.util.Calendar getMtrtyDt();
    
    /**
     * Gets (as xml) the "MtrtyDt" element
     */
    tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.ISODate xgetMtrtyDt();
    
    /**
     * True if has "MtrtyDt" element
     */
    boolean isSetMtrtyDt();
    
    /**
     * Sets the "MtrtyDt" element
     */
    void setMtrtyDt(java.util.Calendar mtrtyDt);
    
    /**
     * Sets (as xml) the "MtrtyDt" element
     */
    void xsetMtrtyDt(tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.ISODate mtrtyDt);
    
    /**
     * Unsets the "MtrtyDt" element
     */
    void unsetMtrtyDt();
    
    /**
     * Gets the "IsseDt" element
     */
    java.util.Calendar getIsseDt();
    
    /**
     * Gets (as xml) the "IsseDt" element
     */
    tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.ISODate xgetIsseDt();
    
    /**
     * True if has "IsseDt" element
     */
    boolean isSetIsseDt();
    
    /**
     * Sets the "IsseDt" element
     */
    void setIsseDt(java.util.Calendar isseDt);
    
    /**
     * Sets (as xml) the "IsseDt" element
     */
    void xsetIsseDt(tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.ISODate isseDt);
    
    /**
     * Unsets the "IsseDt" element
     */
    void unsetIsseDt();
    
    /**
     * Gets the "NxtCllblDt" element
     */
    java.util.Calendar getNxtCllblDt();
    
    /**
     * Gets (as xml) the "NxtCllblDt" element
     */
    tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.ISODate xgetNxtCllblDt();
    
    /**
     * True if has "NxtCllblDt" element
     */
    boolean isSetNxtCllblDt();
    
    /**
     * Sets the "NxtCllblDt" element
     */
    void setNxtCllblDt(java.util.Calendar nxtCllblDt);
    
    /**
     * Sets (as xml) the "NxtCllblDt" element
     */
    void xsetNxtCllblDt(tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.ISODate nxtCllblDt);
    
    /**
     * Unsets the "NxtCllblDt" element
     */
    void unsetNxtCllblDt();
    
    /**
     * Gets the "PutblDt" element
     */
    java.util.Calendar getPutblDt();
    
    /**
     * Gets (as xml) the "PutblDt" element
     */
    tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.ISODate xgetPutblDt();
    
    /**
     * True if has "PutblDt" element
     */
    boolean isSetPutblDt();
    
    /**
     * Sets the "PutblDt" element
     */
    void setPutblDt(java.util.Calendar putblDt);
    
    /**
     * Sets (as xml) the "PutblDt" element
     */
    void xsetPutblDt(tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.ISODate putblDt);
    
    /**
     * Unsets the "PutblDt" element
     */
    void unsetPutblDt();
    
    /**
     * Gets the "DtdDt" element
     */
    java.util.Calendar getDtdDt();
    
    /**
     * Gets (as xml) the "DtdDt" element
     */
    tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.ISODate xgetDtdDt();
    
    /**
     * True if has "DtdDt" element
     */
    boolean isSetDtdDt();
    
    /**
     * Sets the "DtdDt" element
     */
    void setDtdDt(java.util.Calendar dtdDt);
    
    /**
     * Sets (as xml) the "DtdDt" element
     */
    void xsetDtdDt(tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.ISODate dtdDt);
    
    /**
     * Unsets the "DtdDt" element
     */
    void unsetDtdDt();
    
    /**
     * Gets the "ConvsDt" element
     */
    java.util.Calendar getConvsDt();
    
    /**
     * Gets (as xml) the "ConvsDt" element
     */
    tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.ISODate xgetConvsDt();
    
    /**
     * True if has "ConvsDt" element
     */
    boolean isSetConvsDt();
    
    /**
     * Sets the "ConvsDt" element
     */
    void setConvsDt(java.util.Calendar convsDt);
    
    /**
     * Sets (as xml) the "ConvsDt" element
     */
    void xsetConvsDt(tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.ISODate convsDt);
    
    /**
     * Unsets the "ConvsDt" element
     */
    void unsetConvsDt();
    
    /**
     * Gets the "PrvsFctr" element
     */
    java.math.BigDecimal getPrvsFctr();
    
    /**
     * Gets (as xml) the "PrvsFctr" element
     */
    tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.PercentageRate xgetPrvsFctr();
    
    /**
     * True if has "PrvsFctr" element
     */
    boolean isSetPrvsFctr();
    
    /**
     * Sets the "PrvsFctr" element
     */
    void setPrvsFctr(java.math.BigDecimal prvsFctr);
    
    /**
     * Sets (as xml) the "PrvsFctr" element
     */
    void xsetPrvsFctr(tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.PercentageRate prvsFctr);
    
    /**
     * Unsets the "PrvsFctr" element
     */
    void unsetPrvsFctr();
    
    /**
     * Gets the "NxtFctr" element
     */
    java.math.BigDecimal getNxtFctr();
    
    /**
     * Gets (as xml) the "NxtFctr" element
     */
    tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.PercentageRate xgetNxtFctr();
    
    /**
     * True if has "NxtFctr" element
     */
    boolean isSetNxtFctr();
    
    /**
     * Sets the "NxtFctr" element
     */
    void setNxtFctr(java.math.BigDecimal nxtFctr);
    
    /**
     * Sets (as xml) the "NxtFctr" element
     */
    void xsetNxtFctr(tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.PercentageRate nxtFctr);
    
    /**
     * Unsets the "NxtFctr" element
     */
    void unsetNxtFctr();
    
    /**
     * Gets the "IntrstRate" element
     */
    java.math.BigDecimal getIntrstRate();
    
    /**
     * Gets (as xml) the "IntrstRate" element
     */
    tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.PercentageRate xgetIntrstRate();
    
    /**
     * True if has "IntrstRate" element
     */
    boolean isSetIntrstRate();
    
    /**
     * Sets the "IntrstRate" element
     */
    void setIntrstRate(java.math.BigDecimal intrstRate);
    
    /**
     * Sets (as xml) the "IntrstRate" element
     */
    void xsetIntrstRate(tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.PercentageRate intrstRate);
    
    /**
     * Unsets the "IntrstRate" element
     */
    void unsetIntrstRate();
    
    /**
     * Gets the "NxtIntrstRate" element
     */
    java.math.BigDecimal getNxtIntrstRate();
    
    /**
     * Gets (as xml) the "NxtIntrstRate" element
     */
    tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.PercentageRate xgetNxtIntrstRate();
    
    /**
     * True if has "NxtIntrstRate" element
     */
    boolean isSetNxtIntrstRate();
    
    /**
     * Sets the "NxtIntrstRate" element
     */
    void setNxtIntrstRate(java.math.BigDecimal nxtIntrstRate);
    
    /**
     * Sets (as xml) the "NxtIntrstRate" element
     */
    void xsetNxtIntrstRate(tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.PercentageRate nxtIntrstRate);
    
    /**
     * Unsets the "NxtIntrstRate" element
     */
    void unsetNxtIntrstRate();
    
    /**
     * Gets the "MinNmnlQty" element
     */
    tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.FinancialInstrumentQuantity15Choice getMinNmnlQty();
    
    /**
     * True if has "MinNmnlQty" element
     */
    boolean isSetMinNmnlQty();
    
    /**
     * Sets the "MinNmnlQty" element
     */
    void setMinNmnlQty(tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.FinancialInstrumentQuantity15Choice minNmnlQty);
    
    /**
     * Appends and returns a new empty "MinNmnlQty" element
     */
    tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.FinancialInstrumentQuantity15Choice addNewMinNmnlQty();
    
    /**
     * Unsets the "MinNmnlQty" element
     */
    void unsetMinNmnlQty();
    
    /**
     * Gets the "MinExrcblQty" element
     */
    tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.FinancialInstrumentQuantity15Choice getMinExrcblQty();
    
    /**
     * True if has "MinExrcblQty" element
     */
    boolean isSetMinExrcblQty();
    
    /**
     * Sets the "MinExrcblQty" element
     */
    void setMinExrcblQty(tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.FinancialInstrumentQuantity15Choice minExrcblQty);
    
    /**
     * Appends and returns a new empty "MinExrcblQty" element
     */
    tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.FinancialInstrumentQuantity15Choice addNewMinExrcblQty();
    
    /**
     * Unsets the "MinExrcblQty" element
     */
    void unsetMinExrcblQty();
    
    /**
     * Gets the "MinExrcblMltplQty" element
     */
    tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.FinancialInstrumentQuantity15Choice getMinExrcblMltplQty();
    
    /**
     * True if has "MinExrcblMltplQty" element
     */
    boolean isSetMinExrcblMltplQty();
    
    /**
     * Sets the "MinExrcblMltplQty" element
     */
    void setMinExrcblMltplQty(tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.FinancialInstrumentQuantity15Choice minExrcblMltplQty);
    
    /**
     * Appends and returns a new empty "MinExrcblMltplQty" element
     */
    tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.FinancialInstrumentQuantity15Choice addNewMinExrcblMltplQty();
    
    /**
     * Unsets the "MinExrcblMltplQty" element
     */
    void unsetMinExrcblMltplQty();
    
    /**
     * Gets the "CtrctSz" element
     */
    tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.FinancialInstrumentQuantity15Choice getCtrctSz();
    
    /**
     * True if has "CtrctSz" element
     */
    boolean isSetCtrctSz();
    
    /**
     * Sets the "CtrctSz" element
     */
    void setCtrctSz(tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.FinancialInstrumentQuantity15Choice ctrctSz);
    
    /**
     * Appends and returns a new empty "CtrctSz" element
     */
    tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.FinancialInstrumentQuantity15Choice addNewCtrctSz();
    
    /**
     * Unsets the "CtrctSz" element
     */
    void unsetCtrctSz();
    
    /**
     * A factory class with static methods for creating instances
     * of this type.
     */
    
    public static final class Factory
    {
        public static tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.FinancialInstrumentAttributes9 newInstance() {
          return (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.FinancialInstrumentAttributes9) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
        
        public static tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.FinancialInstrumentAttributes9 newInstance(org.apache.xmlbeans.XmlOptions options) {
          return (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.FinancialInstrumentAttributes9) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
        
        /** @param xmlAsString the string value to parse */
        public static tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.FinancialInstrumentAttributes9 parse(java.lang.String xmlAsString) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.FinancialInstrumentAttributes9) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, null ); }
        
        public static tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.FinancialInstrumentAttributes9 parse(java.lang.String xmlAsString, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.FinancialInstrumentAttributes9) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, options ); }
        
        /** @param file the file from which to load an xml document */
        public static tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.FinancialInstrumentAttributes9 parse(java.io.File file) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.FinancialInstrumentAttributes9) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, null ); }
        
        public static tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.FinancialInstrumentAttributes9 parse(java.io.File file, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.FinancialInstrumentAttributes9) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, options ); }
        
        public static tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.FinancialInstrumentAttributes9 parse(java.net.URL u) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.FinancialInstrumentAttributes9) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, null ); }
        
        public static tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.FinancialInstrumentAttributes9 parse(java.net.URL u, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.FinancialInstrumentAttributes9) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, options ); }
        
        public static tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.FinancialInstrumentAttributes9 parse(java.io.InputStream is) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.FinancialInstrumentAttributes9) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, null ); }
        
        public static tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.FinancialInstrumentAttributes9 parse(java.io.InputStream is, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.FinancialInstrumentAttributes9) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, options ); }
        
        public static tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.FinancialInstrumentAttributes9 parse(java.io.Reader r) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.FinancialInstrumentAttributes9) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, null ); }
        
        public static tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.FinancialInstrumentAttributes9 parse(java.io.Reader r, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.FinancialInstrumentAttributes9) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, options ); }
        
        public static tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.FinancialInstrumentAttributes9 parse(javax.xml.stream.XMLStreamReader sr) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.FinancialInstrumentAttributes9) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, null ); }
        
        public static tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.FinancialInstrumentAttributes9 parse(javax.xml.stream.XMLStreamReader sr, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.FinancialInstrumentAttributes9) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, options ); }
        
        public static tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.FinancialInstrumentAttributes9 parse(org.w3c.dom.Node node) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.FinancialInstrumentAttributes9) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, null ); }
        
        public static tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.FinancialInstrumentAttributes9 parse(org.w3c.dom.Node node, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.FinancialInstrumentAttributes9) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.FinancialInstrumentAttributes9 parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.FinancialInstrumentAttributes9) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.FinancialInstrumentAttributes9 parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.FinancialInstrumentAttributes9) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, options ); }
        
        private Factory() { } // No instance of this class allowed
    }
}
