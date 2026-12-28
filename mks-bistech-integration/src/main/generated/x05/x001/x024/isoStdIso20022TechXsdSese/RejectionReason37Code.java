/*
 * XML Type:  RejectionReason37Code
 * Namespace: urn:iso:std:iso:20022:tech:xsd:sese.024.001.05
 * Java type: x05.x001.x024.isoStdIso20022TechXsdSese.RejectionReason37Code
 *
 * Automatically generated - do not modify.
 */
package x05.x001.x024.isoStdIso20022TechXsdSese;


/**
 * An XML RejectionReason37Code(@urn:iso:std:iso:20022:tech:xsd:sese.024.001.05).
 *
 * This is an atomic type that is a restriction of x05.x001.x024.isoStdIso20022TechXsdSese.RejectionReason37Code.
 */
public interface RejectionReason37Code extends org.apache.xmlbeans.XmlString
{
    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(RejectionReason37Code.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sC25E1ECAA33614907489E34E88D1F27B").resolveHandle("rejectionreason37codef810type");
    
    org.apache.xmlbeans.StringEnumAbstractBase enumValue();
    void set(org.apache.xmlbeans.StringEnumAbstractBase e);
    
    static final Enum SAFE = Enum.forString("SAFE");
    static final Enum DQUA = Enum.forString("DQUA");
    static final Enum ADEA = Enum.forString("ADEA");
    static final Enum DSEC = Enum.forString("DSEC");
    static final Enum LATE = Enum.forString("LATE");
    static final Enum CASH = Enum.forString("CASH");
    static final Enum DDEA = Enum.forString("DDEA");
    static final Enum DTRD = Enum.forString("DTRD");
    static final Enum PLCE = Enum.forString("PLCE");
    static final Enum RTGS = Enum.forString("RTGS");
    static final Enum NCRR = Enum.forString("NCRR");
    static final Enum PHYS = Enum.forString("PHYS");
    static final Enum REFE = Enum.forString("REFE");
    static final Enum DMON = Enum.forString("DMON");
    static final Enum MINO = Enum.forString("MINO");
    static final Enum BATC = Enum.forString("BATC");
    static final Enum MUNO = Enum.forString("MUNO");
    static final Enum TXST = Enum.forString("TXST");
    static final Enum SETS = Enum.forString("SETS");
    static final Enum IIND = Enum.forString("IIND");
    static final Enum CAEV = Enum.forString("CAEV");
    static final Enum CASY = Enum.forString("CASY");
    static final Enum DDAT = Enum.forString("DDAT");
    static final Enum SETR = Enum.forString("SETR");
    static final Enum SDUT = Enum.forString("SDUT");
    static final Enum INPS = Enum.forString("INPS");
    static final Enum OTHR = Enum.forString("OTHR");
    static final Enum ICUS = Enum.forString("ICUS");
    static final Enum ICAG = Enum.forString("ICAG");
    static final Enum DEPT = Enum.forString("DEPT");
    static final Enum IEXE = Enum.forString("IEXE");
    static final Enum INVB = Enum.forString("INVB");
    static final Enum INVL = Enum.forString("INVL");
    static final Enum INVN = Enum.forString("INVN");
    static final Enum VALR = Enum.forString("VALR");
    static final Enum INVE = Enum.forString("INVE");
    static final Enum PLIS = Enum.forString("PLIS");
    
    static final int INT_SAFE = Enum.INT_SAFE;
    static final int INT_DQUA = Enum.INT_DQUA;
    static final int INT_ADEA = Enum.INT_ADEA;
    static final int INT_DSEC = Enum.INT_DSEC;
    static final int INT_LATE = Enum.INT_LATE;
    static final int INT_CASH = Enum.INT_CASH;
    static final int INT_DDEA = Enum.INT_DDEA;
    static final int INT_DTRD = Enum.INT_DTRD;
    static final int INT_PLCE = Enum.INT_PLCE;
    static final int INT_RTGS = Enum.INT_RTGS;
    static final int INT_NCRR = Enum.INT_NCRR;
    static final int INT_PHYS = Enum.INT_PHYS;
    static final int INT_REFE = Enum.INT_REFE;
    static final int INT_DMON = Enum.INT_DMON;
    static final int INT_MINO = Enum.INT_MINO;
    static final int INT_BATC = Enum.INT_BATC;
    static final int INT_MUNO = Enum.INT_MUNO;
    static final int INT_TXST = Enum.INT_TXST;
    static final int INT_SETS = Enum.INT_SETS;
    static final int INT_IIND = Enum.INT_IIND;
    static final int INT_CAEV = Enum.INT_CAEV;
    static final int INT_CASY = Enum.INT_CASY;
    static final int INT_DDAT = Enum.INT_DDAT;
    static final int INT_SETR = Enum.INT_SETR;
    static final int INT_SDUT = Enum.INT_SDUT;
    static final int INT_INPS = Enum.INT_INPS;
    static final int INT_OTHR = Enum.INT_OTHR;
    static final int INT_ICUS = Enum.INT_ICUS;
    static final int INT_ICAG = Enum.INT_ICAG;
    static final int INT_DEPT = Enum.INT_DEPT;
    static final int INT_IEXE = Enum.INT_IEXE;
    static final int INT_INVB = Enum.INT_INVB;
    static final int INT_INVL = Enum.INT_INVL;
    static final int INT_INVN = Enum.INT_INVN;
    static final int INT_VALR = Enum.INT_VALR;
    static final int INT_INVE = Enum.INT_INVE;
    static final int INT_PLIS = Enum.INT_PLIS;
    
    /**
     * Enumeration value class for x05.x001.x024.isoStdIso20022TechXsdSese.RejectionReason37Code.
     * These enum values can be used as follows:
     * <pre>
     * enum.toString(); // returns the string value of the enum
     * enum.intValue(); // returns an int value, useful for switches
     * // e.g., case Enum.INT_SAFE
     * Enum.forString(s); // returns the enum value for a string
     * Enum.forInt(i); // returns the enum value for an int
     * </pre>
     * Enumeration objects are immutable singleton objects that
     * can be compared using == object equality. They have no
     * public constructor. See the constants defined within this
     * class for all the valid values.
     */
    static final class Enum extends org.apache.xmlbeans.StringEnumAbstractBase
    {
        /**
         * Returns the enum value for a string, or null if none.
         */
        public static Enum forString(java.lang.String s)
            { return (Enum)table.forString(s); }
        /**
         * Returns the enum value corresponding to an int, or null if none.
         */
        public static Enum forInt(int i)
            { return (Enum)table.forInt(i); }
        
        private Enum(java.lang.String s, int i)
            { super(s, i); }
        
        static final int INT_SAFE = 1;
        static final int INT_DQUA = 2;
        static final int INT_ADEA = 3;
        static final int INT_DSEC = 4;
        static final int INT_LATE = 5;
        static final int INT_CASH = 6;
        static final int INT_DDEA = 7;
        static final int INT_DTRD = 8;
        static final int INT_PLCE = 9;
        static final int INT_RTGS = 10;
        static final int INT_NCRR = 11;
        static final int INT_PHYS = 12;
        static final int INT_REFE = 13;
        static final int INT_DMON = 14;
        static final int INT_MINO = 15;
        static final int INT_BATC = 16;
        static final int INT_MUNO = 17;
        static final int INT_TXST = 18;
        static final int INT_SETS = 19;
        static final int INT_IIND = 20;
        static final int INT_CAEV = 21;
        static final int INT_CASY = 22;
        static final int INT_DDAT = 23;
        static final int INT_SETR = 24;
        static final int INT_SDUT = 25;
        static final int INT_INPS = 26;
        static final int INT_OTHR = 27;
        static final int INT_ICUS = 28;
        static final int INT_ICAG = 29;
        static final int INT_DEPT = 30;
        static final int INT_IEXE = 31;
        static final int INT_INVB = 32;
        static final int INT_INVL = 33;
        static final int INT_INVN = 34;
        static final int INT_VALR = 35;
        static final int INT_INVE = 36;
        static final int INT_PLIS = 37;
        
        public static final org.apache.xmlbeans.StringEnumAbstractBase.Table table =
            new org.apache.xmlbeans.StringEnumAbstractBase.Table
        (
            new Enum[]
            {
                new Enum("SAFE", INT_SAFE),
                new Enum("DQUA", INT_DQUA),
                new Enum("ADEA", INT_ADEA),
                new Enum("DSEC", INT_DSEC),
                new Enum("LATE", INT_LATE),
                new Enum("CASH", INT_CASH),
                new Enum("DDEA", INT_DDEA),
                new Enum("DTRD", INT_DTRD),
                new Enum("PLCE", INT_PLCE),
                new Enum("RTGS", INT_RTGS),
                new Enum("NCRR", INT_NCRR),
                new Enum("PHYS", INT_PHYS),
                new Enum("REFE", INT_REFE),
                new Enum("DMON", INT_DMON),
                new Enum("MINO", INT_MINO),
                new Enum("BATC", INT_BATC),
                new Enum("MUNO", INT_MUNO),
                new Enum("TXST", INT_TXST),
                new Enum("SETS", INT_SETS),
                new Enum("IIND", INT_IIND),
                new Enum("CAEV", INT_CAEV),
                new Enum("CASY", INT_CASY),
                new Enum("DDAT", INT_DDAT),
                new Enum("SETR", INT_SETR),
                new Enum("SDUT", INT_SDUT),
                new Enum("INPS", INT_INPS),
                new Enum("OTHR", INT_OTHR),
                new Enum("ICUS", INT_ICUS),
                new Enum("ICAG", INT_ICAG),
                new Enum("DEPT", INT_DEPT),
                new Enum("IEXE", INT_IEXE),
                new Enum("INVB", INT_INVB),
                new Enum("INVL", INT_INVL),
                new Enum("INVN", INT_INVN),
                new Enum("VALR", INT_VALR),
                new Enum("INVE", INT_INVE),
                new Enum("PLIS", INT_PLIS),
            }
        );
        private static final long serialVersionUID = 1L;
        private java.lang.Object readResolve() { return forInt(intValue()); } 
    }
    
    /**
     * A factory class with static methods for creating instances
     * of this type.
     */
    
    public static final class Factory
    {
        public static x05.x001.x024.isoStdIso20022TechXsdSese.RejectionReason37Code newValue(java.lang.Object obj) {
          return (x05.x001.x024.isoStdIso20022TechXsdSese.RejectionReason37Code) type.newValue( obj ); }
        
        public static x05.x001.x024.isoStdIso20022TechXsdSese.RejectionReason37Code newInstance() {
          return (x05.x001.x024.isoStdIso20022TechXsdSese.RejectionReason37Code) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
        
        public static x05.x001.x024.isoStdIso20022TechXsdSese.RejectionReason37Code newInstance(org.apache.xmlbeans.XmlOptions options) {
          return (x05.x001.x024.isoStdIso20022TechXsdSese.RejectionReason37Code) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
        
        /** @param xmlAsString the string value to parse */
        public static x05.x001.x024.isoStdIso20022TechXsdSese.RejectionReason37Code parse(java.lang.String xmlAsString) throws org.apache.xmlbeans.XmlException {
          return (x05.x001.x024.isoStdIso20022TechXsdSese.RejectionReason37Code) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, null ); }
        
        public static x05.x001.x024.isoStdIso20022TechXsdSese.RejectionReason37Code parse(java.lang.String xmlAsString, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (x05.x001.x024.isoStdIso20022TechXsdSese.RejectionReason37Code) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, options ); }
        
        /** @param file the file from which to load an xml document */
        public static x05.x001.x024.isoStdIso20022TechXsdSese.RejectionReason37Code parse(java.io.File file) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (x05.x001.x024.isoStdIso20022TechXsdSese.RejectionReason37Code) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, null ); }
        
        public static x05.x001.x024.isoStdIso20022TechXsdSese.RejectionReason37Code parse(java.io.File file, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (x05.x001.x024.isoStdIso20022TechXsdSese.RejectionReason37Code) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, options ); }
        
        public static x05.x001.x024.isoStdIso20022TechXsdSese.RejectionReason37Code parse(java.net.URL u) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (x05.x001.x024.isoStdIso20022TechXsdSese.RejectionReason37Code) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, null ); }
        
        public static x05.x001.x024.isoStdIso20022TechXsdSese.RejectionReason37Code parse(java.net.URL u, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (x05.x001.x024.isoStdIso20022TechXsdSese.RejectionReason37Code) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, options ); }
        
        public static x05.x001.x024.isoStdIso20022TechXsdSese.RejectionReason37Code parse(java.io.InputStream is) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (x05.x001.x024.isoStdIso20022TechXsdSese.RejectionReason37Code) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, null ); }
        
        public static x05.x001.x024.isoStdIso20022TechXsdSese.RejectionReason37Code parse(java.io.InputStream is, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (x05.x001.x024.isoStdIso20022TechXsdSese.RejectionReason37Code) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, options ); }
        
        public static x05.x001.x024.isoStdIso20022TechXsdSese.RejectionReason37Code parse(java.io.Reader r) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (x05.x001.x024.isoStdIso20022TechXsdSese.RejectionReason37Code) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, null ); }
        
        public static x05.x001.x024.isoStdIso20022TechXsdSese.RejectionReason37Code parse(java.io.Reader r, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (x05.x001.x024.isoStdIso20022TechXsdSese.RejectionReason37Code) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, options ); }
        
        public static x05.x001.x024.isoStdIso20022TechXsdSese.RejectionReason37Code parse(javax.xml.stream.XMLStreamReader sr) throws org.apache.xmlbeans.XmlException {
          return (x05.x001.x024.isoStdIso20022TechXsdSese.RejectionReason37Code) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, null ); }
        
        public static x05.x001.x024.isoStdIso20022TechXsdSese.RejectionReason37Code parse(javax.xml.stream.XMLStreamReader sr, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (x05.x001.x024.isoStdIso20022TechXsdSese.RejectionReason37Code) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, options ); }
        
        public static x05.x001.x024.isoStdIso20022TechXsdSese.RejectionReason37Code parse(org.w3c.dom.Node node) throws org.apache.xmlbeans.XmlException {
          return (x05.x001.x024.isoStdIso20022TechXsdSese.RejectionReason37Code) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, null ); }
        
        public static x05.x001.x024.isoStdIso20022TechXsdSese.RejectionReason37Code parse(org.w3c.dom.Node node, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (x05.x001.x024.isoStdIso20022TechXsdSese.RejectionReason37Code) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static x05.x001.x024.isoStdIso20022TechXsdSese.RejectionReason37Code parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (x05.x001.x024.isoStdIso20022TechXsdSese.RejectionReason37Code) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static x05.x001.x024.isoStdIso20022TechXsdSese.RejectionReason37Code parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (x05.x001.x024.isoStdIso20022TechXsdSese.RejectionReason37Code) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, options ); }
        
        private Factory() { } // No instance of this class allowed
    }
}
