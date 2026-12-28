/*
 * XML Type:  ExposureType2Code
 * Namespace: http://ksp.mkk.com.tr/transfer/message/KTE/MT540MT542/NEWMSG
 * Java type: tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.ExposureType2Code
 *
 * Automatically generated - do not modify.
 */
package tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg;


/**
 * An XML ExposureType2Code(@http://ksp.mkk.com.tr/transfer/message/KTE/MT540MT542/NEWMSG).
 *
 * This is an atomic type that is a restriction of tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.ExposureType2Code.
 */
public interface ExposureType2Code extends org.apache.xmlbeans.XmlString
{
    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(ExposureType2Code.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sCCE99FCCFCCD8CCEB3F1E2781CA83230").resolveHandle("exposuretype2code8a45type");
    
    org.apache.xmlbeans.StringEnumAbstractBase enumValue();
    void set(org.apache.xmlbeans.StringEnumAbstractBase e);
    
    static final Enum CCIR = Enum.forString("CCIR");
    static final Enum COMM = Enum.forString("COMM");
    static final Enum CRDS = Enum.forString("CRDS");
    static final Enum CRPR = Enum.forString("CRPR");
    static final Enum CRSP = Enum.forString("CRSP");
    static final Enum CRTL = Enum.forString("CRTL");
    static final Enum EQPT = Enum.forString("EQPT");
    static final Enum EQUS = Enum.forString("EQUS");
    static final Enum EXPT = Enum.forString("EXPT");
    static final Enum EXTD = Enum.forString("EXTD");
    static final Enum FIXI = Enum.forString("FIXI");
    static final Enum FORW = Enum.forString("FORW");
    static final Enum FORX = Enum.forString("FORX");
    static final Enum FUTR = Enum.forString("FUTR");
    static final Enum LIQU = Enum.forString("LIQU");
    static final Enum OPTN = Enum.forString("OPTN");
    static final Enum OTCD = Enum.forString("OTCD");
    static final Enum PAYM = Enum.forString("PAYM");
    static final Enum REPO = Enum.forString("REPO");
    static final Enum SBSC = Enum.forString("SBSC");
    static final Enum SCIE = Enum.forString("SCIE");
    static final Enum SCIR = Enum.forString("SCIR");
    static final Enum SCRP = Enum.forString("SCRP");
    static final Enum SLEB = Enum.forString("SLEB");
    static final Enum SLOA = Enum.forString("SLOA");
    static final Enum SWPT = Enum.forString("SWPT");
    static final Enum TRCP = Enum.forString("TRCP");
    static final Enum BFWD = Enum.forString("BFWD");
    static final Enum RVPO = Enum.forString("RVPO");
    static final Enum TBAS = Enum.forString("TBAS");
    static final Enum SHSL = Enum.forString("SHSL");
    
    static final int INT_CCIR = Enum.INT_CCIR;
    static final int INT_COMM = Enum.INT_COMM;
    static final int INT_CRDS = Enum.INT_CRDS;
    static final int INT_CRPR = Enum.INT_CRPR;
    static final int INT_CRSP = Enum.INT_CRSP;
    static final int INT_CRTL = Enum.INT_CRTL;
    static final int INT_EQPT = Enum.INT_EQPT;
    static final int INT_EQUS = Enum.INT_EQUS;
    static final int INT_EXPT = Enum.INT_EXPT;
    static final int INT_EXTD = Enum.INT_EXTD;
    static final int INT_FIXI = Enum.INT_FIXI;
    static final int INT_FORW = Enum.INT_FORW;
    static final int INT_FORX = Enum.INT_FORX;
    static final int INT_FUTR = Enum.INT_FUTR;
    static final int INT_LIQU = Enum.INT_LIQU;
    static final int INT_OPTN = Enum.INT_OPTN;
    static final int INT_OTCD = Enum.INT_OTCD;
    static final int INT_PAYM = Enum.INT_PAYM;
    static final int INT_REPO = Enum.INT_REPO;
    static final int INT_SBSC = Enum.INT_SBSC;
    static final int INT_SCIE = Enum.INT_SCIE;
    static final int INT_SCIR = Enum.INT_SCIR;
    static final int INT_SCRP = Enum.INT_SCRP;
    static final int INT_SLEB = Enum.INT_SLEB;
    static final int INT_SLOA = Enum.INT_SLOA;
    static final int INT_SWPT = Enum.INT_SWPT;
    static final int INT_TRCP = Enum.INT_TRCP;
    static final int INT_BFWD = Enum.INT_BFWD;
    static final int INT_RVPO = Enum.INT_RVPO;
    static final int INT_TBAS = Enum.INT_TBAS;
    static final int INT_SHSL = Enum.INT_SHSL;
    
    /**
     * Enumeration value class for tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.ExposureType2Code.
     * These enum values can be used as follows:
     * <pre>
     * enum.toString(); // returns the string value of the enum
     * enum.intValue(); // returns an int value, useful for switches
     * // e.g., case Enum.INT_CCIR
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
        
        static final int INT_CCIR = 1;
        static final int INT_COMM = 2;
        static final int INT_CRDS = 3;
        static final int INT_CRPR = 4;
        static final int INT_CRSP = 5;
        static final int INT_CRTL = 6;
        static final int INT_EQPT = 7;
        static final int INT_EQUS = 8;
        static final int INT_EXPT = 9;
        static final int INT_EXTD = 10;
        static final int INT_FIXI = 11;
        static final int INT_FORW = 12;
        static final int INT_FORX = 13;
        static final int INT_FUTR = 14;
        static final int INT_LIQU = 15;
        static final int INT_OPTN = 16;
        static final int INT_OTCD = 17;
        static final int INT_PAYM = 18;
        static final int INT_REPO = 19;
        static final int INT_SBSC = 20;
        static final int INT_SCIE = 21;
        static final int INT_SCIR = 22;
        static final int INT_SCRP = 23;
        static final int INT_SLEB = 24;
        static final int INT_SLOA = 25;
        static final int INT_SWPT = 26;
        static final int INT_TRCP = 27;
        static final int INT_BFWD = 28;
        static final int INT_RVPO = 29;
        static final int INT_TBAS = 30;
        static final int INT_SHSL = 31;
        
        public static final org.apache.xmlbeans.StringEnumAbstractBase.Table table =
            new org.apache.xmlbeans.StringEnumAbstractBase.Table
        (
            new Enum[]
            {
                new Enum("CCIR", INT_CCIR),
                new Enum("COMM", INT_COMM),
                new Enum("CRDS", INT_CRDS),
                new Enum("CRPR", INT_CRPR),
                new Enum("CRSP", INT_CRSP),
                new Enum("CRTL", INT_CRTL),
                new Enum("EQPT", INT_EQPT),
                new Enum("EQUS", INT_EQUS),
                new Enum("EXPT", INT_EXPT),
                new Enum("EXTD", INT_EXTD),
                new Enum("FIXI", INT_FIXI),
                new Enum("FORW", INT_FORW),
                new Enum("FORX", INT_FORX),
                new Enum("FUTR", INT_FUTR),
                new Enum("LIQU", INT_LIQU),
                new Enum("OPTN", INT_OPTN),
                new Enum("OTCD", INT_OTCD),
                new Enum("PAYM", INT_PAYM),
                new Enum("REPO", INT_REPO),
                new Enum("SBSC", INT_SBSC),
                new Enum("SCIE", INT_SCIE),
                new Enum("SCIR", INT_SCIR),
                new Enum("SCRP", INT_SCRP),
                new Enum("SLEB", INT_SLEB),
                new Enum("SLOA", INT_SLOA),
                new Enum("SWPT", INT_SWPT),
                new Enum("TRCP", INT_TRCP),
                new Enum("BFWD", INT_BFWD),
                new Enum("RVPO", INT_RVPO),
                new Enum("TBAS", INT_TBAS),
                new Enum("SHSL", INT_SHSL),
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
        public static tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.ExposureType2Code newValue(java.lang.Object obj) {
          return (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.ExposureType2Code) type.newValue( obj ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.ExposureType2Code newInstance() {
          return (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.ExposureType2Code) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.ExposureType2Code newInstance(org.apache.xmlbeans.XmlOptions options) {
          return (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.ExposureType2Code) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
        
        /** @param xmlAsString the string value to parse */
        public static tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.ExposureType2Code parse(java.lang.String xmlAsString) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.ExposureType2Code) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, null ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.ExposureType2Code parse(java.lang.String xmlAsString, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.ExposureType2Code) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, options ); }
        
        /** @param file the file from which to load an xml document */
        public static tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.ExposureType2Code parse(java.io.File file) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.ExposureType2Code) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, null ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.ExposureType2Code parse(java.io.File file, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.ExposureType2Code) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, options ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.ExposureType2Code parse(java.net.URL u) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.ExposureType2Code) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, null ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.ExposureType2Code parse(java.net.URL u, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.ExposureType2Code) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, options ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.ExposureType2Code parse(java.io.InputStream is) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.ExposureType2Code) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, null ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.ExposureType2Code parse(java.io.InputStream is, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.ExposureType2Code) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, options ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.ExposureType2Code parse(java.io.Reader r) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.ExposureType2Code) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, null ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.ExposureType2Code parse(java.io.Reader r, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.ExposureType2Code) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, options ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.ExposureType2Code parse(javax.xml.stream.XMLStreamReader sr) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.ExposureType2Code) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, null ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.ExposureType2Code parse(javax.xml.stream.XMLStreamReader sr, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.ExposureType2Code) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, options ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.ExposureType2Code parse(org.w3c.dom.Node node) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.ExposureType2Code) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, null ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.ExposureType2Code parse(org.w3c.dom.Node node, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.ExposureType2Code) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.ExposureType2Code parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.ExposureType2Code) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.ExposureType2Code parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.ExposureType2Code) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, options ); }
        
        private Factory() { } // No instance of this class allowed
    }
}
