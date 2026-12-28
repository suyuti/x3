/*
 * XML Type:  RepairReason4Code
 * Namespace: http://ksp.mkk.com.tr/transfer/message/KTE/MT548/INST
 * Java type: tr.com.mkk.ksp.transfer.message.kte.mt548.inst.RepairReason4Code
 *
 * Automatically generated - do not modify.
 */
package tr.com.mkk.ksp.transfer.message.kte.mt548.inst;


/**
 * An XML RepairReason4Code(@http://ksp.mkk.com.tr/transfer/message/KTE/MT548/INST).
 *
 * This is an atomic type that is a restriction of tr.com.mkk.ksp.transfer.message.kte.mt548.inst.RepairReason4Code.
 */
public interface RepairReason4Code extends org.apache.xmlbeans.XmlString
{
    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(RepairReason4Code.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sCCE99FCCFCCD8CCEB3F1E2781CA83230").resolveHandle("repairreason4code7fdetype");
    
    org.apache.xmlbeans.StringEnumAbstractBase enumValue();
    void set(org.apache.xmlbeans.StringEnumAbstractBase e);
    
    static final Enum BATC = Enum.forString("BATC");
    static final Enum CAEV = Enum.forString("CAEV");
    static final Enum CASH = Enum.forString("CASH");
    static final Enum CASY = Enum.forString("CASY");
    static final Enum DDAT = Enum.forString("DDAT");
    static final Enum DDEA = Enum.forString("DDEA");
    static final Enum DMON = Enum.forString("DMON");
    static final Enum DQUA = Enum.forString("DQUA");
    static final Enum DSEC = Enum.forString("DSEC");
    static final Enum DTRD = Enum.forString("DTRD");
    static final Enum IIND = Enum.forString("IIND");
    static final Enum MINO = Enum.forString("MINO");
    static final Enum MUNO = Enum.forString("MUNO");
    static final Enum NCRR = Enum.forString("NCRR");
    static final Enum PHYS = Enum.forString("PHYS");
    static final Enum PLCE = Enum.forString("PLCE");
    static final Enum REFE = Enum.forString("REFE");
    static final Enum RTGS = Enum.forString("RTGS");
    static final Enum SAFE = Enum.forString("SAFE");
    static final Enum SETR = Enum.forString("SETR");
    static final Enum SETS = Enum.forString("SETS");
    static final Enum TXST = Enum.forString("TXST");
    static final Enum INPS = Enum.forString("INPS");
    static final Enum SDUT = Enum.forString("SDUT");
    static final Enum OTHR = Enum.forString("OTHR");
    static final Enum IEXE = Enum.forString("IEXE");
    static final Enum ICAG = Enum.forString("ICAG");
    static final Enum DEPT = Enum.forString("DEPT");
    static final Enum ICUS = Enum.forString("ICUS");
    
    static final int INT_BATC = Enum.INT_BATC;
    static final int INT_CAEV = Enum.INT_CAEV;
    static final int INT_CASH = Enum.INT_CASH;
    static final int INT_CASY = Enum.INT_CASY;
    static final int INT_DDAT = Enum.INT_DDAT;
    static final int INT_DDEA = Enum.INT_DDEA;
    static final int INT_DMON = Enum.INT_DMON;
    static final int INT_DQUA = Enum.INT_DQUA;
    static final int INT_DSEC = Enum.INT_DSEC;
    static final int INT_DTRD = Enum.INT_DTRD;
    static final int INT_IIND = Enum.INT_IIND;
    static final int INT_MINO = Enum.INT_MINO;
    static final int INT_MUNO = Enum.INT_MUNO;
    static final int INT_NCRR = Enum.INT_NCRR;
    static final int INT_PHYS = Enum.INT_PHYS;
    static final int INT_PLCE = Enum.INT_PLCE;
    static final int INT_REFE = Enum.INT_REFE;
    static final int INT_RTGS = Enum.INT_RTGS;
    static final int INT_SAFE = Enum.INT_SAFE;
    static final int INT_SETR = Enum.INT_SETR;
    static final int INT_SETS = Enum.INT_SETS;
    static final int INT_TXST = Enum.INT_TXST;
    static final int INT_INPS = Enum.INT_INPS;
    static final int INT_SDUT = Enum.INT_SDUT;
    static final int INT_OTHR = Enum.INT_OTHR;
    static final int INT_IEXE = Enum.INT_IEXE;
    static final int INT_ICAG = Enum.INT_ICAG;
    static final int INT_DEPT = Enum.INT_DEPT;
    static final int INT_ICUS = Enum.INT_ICUS;
    
    /**
     * Enumeration value class for tr.com.mkk.ksp.transfer.message.kte.mt548.inst.RepairReason4Code.
     * These enum values can be used as follows:
     * <pre>
     * enum.toString(); // returns the string value of the enum
     * enum.intValue(); // returns an int value, useful for switches
     * // e.g., case Enum.INT_BATC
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
        
        static final int INT_BATC = 1;
        static final int INT_CAEV = 2;
        static final int INT_CASH = 3;
        static final int INT_CASY = 4;
        static final int INT_DDAT = 5;
        static final int INT_DDEA = 6;
        static final int INT_DMON = 7;
        static final int INT_DQUA = 8;
        static final int INT_DSEC = 9;
        static final int INT_DTRD = 10;
        static final int INT_IIND = 11;
        static final int INT_MINO = 12;
        static final int INT_MUNO = 13;
        static final int INT_NCRR = 14;
        static final int INT_PHYS = 15;
        static final int INT_PLCE = 16;
        static final int INT_REFE = 17;
        static final int INT_RTGS = 18;
        static final int INT_SAFE = 19;
        static final int INT_SETR = 20;
        static final int INT_SETS = 21;
        static final int INT_TXST = 22;
        static final int INT_INPS = 23;
        static final int INT_SDUT = 24;
        static final int INT_OTHR = 25;
        static final int INT_IEXE = 26;
        static final int INT_ICAG = 27;
        static final int INT_DEPT = 28;
        static final int INT_ICUS = 29;
        
        public static final org.apache.xmlbeans.StringEnumAbstractBase.Table table =
            new org.apache.xmlbeans.StringEnumAbstractBase.Table
        (
            new Enum[]
            {
                new Enum("BATC", INT_BATC),
                new Enum("CAEV", INT_CAEV),
                new Enum("CASH", INT_CASH),
                new Enum("CASY", INT_CASY),
                new Enum("DDAT", INT_DDAT),
                new Enum("DDEA", INT_DDEA),
                new Enum("DMON", INT_DMON),
                new Enum("DQUA", INT_DQUA),
                new Enum("DSEC", INT_DSEC),
                new Enum("DTRD", INT_DTRD),
                new Enum("IIND", INT_IIND),
                new Enum("MINO", INT_MINO),
                new Enum("MUNO", INT_MUNO),
                new Enum("NCRR", INT_NCRR),
                new Enum("PHYS", INT_PHYS),
                new Enum("PLCE", INT_PLCE),
                new Enum("REFE", INT_REFE),
                new Enum("RTGS", INT_RTGS),
                new Enum("SAFE", INT_SAFE),
                new Enum("SETR", INT_SETR),
                new Enum("SETS", INT_SETS),
                new Enum("TXST", INT_TXST),
                new Enum("INPS", INT_INPS),
                new Enum("SDUT", INT_SDUT),
                new Enum("OTHR", INT_OTHR),
                new Enum("IEXE", INT_IEXE),
                new Enum("ICAG", INT_ICAG),
                new Enum("DEPT", INT_DEPT),
                new Enum("ICUS", INT_ICUS),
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
        public static tr.com.mkk.ksp.transfer.message.kte.mt548.inst.RepairReason4Code newValue(java.lang.Object obj) {
          return (tr.com.mkk.ksp.transfer.message.kte.mt548.inst.RepairReason4Code) type.newValue( obj ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt548.inst.RepairReason4Code newInstance() {
          return (tr.com.mkk.ksp.transfer.message.kte.mt548.inst.RepairReason4Code) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt548.inst.RepairReason4Code newInstance(org.apache.xmlbeans.XmlOptions options) {
          return (tr.com.mkk.ksp.transfer.message.kte.mt548.inst.RepairReason4Code) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
        
        /** @param xmlAsString the string value to parse */
        public static tr.com.mkk.ksp.transfer.message.kte.mt548.inst.RepairReason4Code parse(java.lang.String xmlAsString) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt548.inst.RepairReason4Code) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, null ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt548.inst.RepairReason4Code parse(java.lang.String xmlAsString, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt548.inst.RepairReason4Code) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, options ); }
        
        /** @param file the file from which to load an xml document */
        public static tr.com.mkk.ksp.transfer.message.kte.mt548.inst.RepairReason4Code parse(java.io.File file) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt548.inst.RepairReason4Code) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, null ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt548.inst.RepairReason4Code parse(java.io.File file, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt548.inst.RepairReason4Code) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, options ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt548.inst.RepairReason4Code parse(java.net.URL u) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt548.inst.RepairReason4Code) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, null ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt548.inst.RepairReason4Code parse(java.net.URL u, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt548.inst.RepairReason4Code) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, options ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt548.inst.RepairReason4Code parse(java.io.InputStream is) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt548.inst.RepairReason4Code) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, null ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt548.inst.RepairReason4Code parse(java.io.InputStream is, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt548.inst.RepairReason4Code) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, options ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt548.inst.RepairReason4Code parse(java.io.Reader r) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt548.inst.RepairReason4Code) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, null ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt548.inst.RepairReason4Code parse(java.io.Reader r, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt548.inst.RepairReason4Code) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, options ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt548.inst.RepairReason4Code parse(javax.xml.stream.XMLStreamReader sr) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt548.inst.RepairReason4Code) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, null ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt548.inst.RepairReason4Code parse(javax.xml.stream.XMLStreamReader sr, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt548.inst.RepairReason4Code) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, options ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt548.inst.RepairReason4Code parse(org.w3c.dom.Node node) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt548.inst.RepairReason4Code) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, null ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt548.inst.RepairReason4Code parse(org.w3c.dom.Node node, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt548.inst.RepairReason4Code) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static tr.com.mkk.ksp.transfer.message.kte.mt548.inst.RepairReason4Code parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt548.inst.RepairReason4Code) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static tr.com.mkk.ksp.transfer.message.kte.mt548.inst.RepairReason4Code parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt548.inst.RepairReason4Code) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, options ); }
        
        private Factory() { } // No instance of this class allowed
    }
}
