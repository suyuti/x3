/*
 * XML Type:  PendingProcessingReason2Code
 * Namespace: http://ksp.mkk.com.tr/transfer/message/KTE/MT548/INST
 * Java type: tr.com.mkk.ksp.transfer.message.kte.mt548.inst.PendingProcessingReason2Code
 *
 * Automatically generated - do not modify.
 */
package tr.com.mkk.ksp.transfer.message.kte.mt548.inst;


/**
 * An XML PendingProcessingReason2Code(@http://ksp.mkk.com.tr/transfer/message/KTE/MT548/INST).
 *
 * This is an atomic type that is a restriction of tr.com.mkk.ksp.transfer.message.kte.mt548.inst.PendingProcessingReason2Code.
 */
public interface PendingProcessingReason2Code extends org.apache.xmlbeans.XmlString
{
    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(PendingProcessingReason2Code.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sCCE99FCCFCCD8CCEB3F1E2781CA83230").resolveHandle("pendingprocessingreason2code5271type");
    
    org.apache.xmlbeans.StringEnumAbstractBase enumValue();
    void set(org.apache.xmlbeans.StringEnumAbstractBase e);
    
    static final Enum ADEA = Enum.forString("ADEA");
    static final Enum CAIS = Enum.forString("CAIS");
    static final Enum DOCY = Enum.forString("DOCY");
    static final Enum NOFX = Enum.forString("NOFX");
    static final Enum BLOC = Enum.forString("BLOC");
    static final Enum MUNO = Enum.forString("MUNO");
    static final Enum GLOB = Enum.forString("GLOB");
    static final Enum YCOL = Enum.forString("YCOL");
    static final Enum COLL = Enum.forString("COLL");
    static final Enum FLIM = Enum.forString("FLIM");
    static final Enum NEXT = Enum.forString("NEXT");
    static final Enum LACK = Enum.forString("LACK");
    static final Enum LALO = Enum.forString("LALO");
    static final Enum MONY = Enum.forString("MONY");
    static final Enum MINO = Enum.forString("MINO");
    static final Enum OTHR = Enum.forString("OTHR");
    static final Enum DENO = Enum.forString("DENO");
    static final Enum LIQU = Enum.forString("LIQU");
    static final Enum CERT = Enum.forString("CERT");
    static final Enum CSDH = Enum.forString("CSDH");
    static final Enum CVAL = Enum.forString("CVAL");
    static final Enum CDEL = Enum.forString("CDEL");
    static final Enum CDLR = Enum.forString("CDLR");
    static final Enum CDAC = Enum.forString("CDAC");
    static final Enum INBC = Enum.forString("INBC");
    
    static final int INT_ADEA = Enum.INT_ADEA;
    static final int INT_CAIS = Enum.INT_CAIS;
    static final int INT_DOCY = Enum.INT_DOCY;
    static final int INT_NOFX = Enum.INT_NOFX;
    static final int INT_BLOC = Enum.INT_BLOC;
    static final int INT_MUNO = Enum.INT_MUNO;
    static final int INT_GLOB = Enum.INT_GLOB;
    static final int INT_YCOL = Enum.INT_YCOL;
    static final int INT_COLL = Enum.INT_COLL;
    static final int INT_FLIM = Enum.INT_FLIM;
    static final int INT_NEXT = Enum.INT_NEXT;
    static final int INT_LACK = Enum.INT_LACK;
    static final int INT_LALO = Enum.INT_LALO;
    static final int INT_MONY = Enum.INT_MONY;
    static final int INT_MINO = Enum.INT_MINO;
    static final int INT_OTHR = Enum.INT_OTHR;
    static final int INT_DENO = Enum.INT_DENO;
    static final int INT_LIQU = Enum.INT_LIQU;
    static final int INT_CERT = Enum.INT_CERT;
    static final int INT_CSDH = Enum.INT_CSDH;
    static final int INT_CVAL = Enum.INT_CVAL;
    static final int INT_CDEL = Enum.INT_CDEL;
    static final int INT_CDLR = Enum.INT_CDLR;
    static final int INT_CDAC = Enum.INT_CDAC;
    static final int INT_INBC = Enum.INT_INBC;
    
    /**
     * Enumeration value class for tr.com.mkk.ksp.transfer.message.kte.mt548.inst.PendingProcessingReason2Code.
     * These enum values can be used as follows:
     * <pre>
     * enum.toString(); // returns the string value of the enum
     * enum.intValue(); // returns an int value, useful for switches
     * // e.g., case Enum.INT_ADEA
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
        
        static final int INT_ADEA = 1;
        static final int INT_CAIS = 2;
        static final int INT_DOCY = 3;
        static final int INT_NOFX = 4;
        static final int INT_BLOC = 5;
        static final int INT_MUNO = 6;
        static final int INT_GLOB = 7;
        static final int INT_YCOL = 8;
        static final int INT_COLL = 9;
        static final int INT_FLIM = 10;
        static final int INT_NEXT = 11;
        static final int INT_LACK = 12;
        static final int INT_LALO = 13;
        static final int INT_MONY = 14;
        static final int INT_MINO = 15;
        static final int INT_OTHR = 16;
        static final int INT_DENO = 17;
        static final int INT_LIQU = 18;
        static final int INT_CERT = 19;
        static final int INT_CSDH = 20;
        static final int INT_CVAL = 21;
        static final int INT_CDEL = 22;
        static final int INT_CDLR = 23;
        static final int INT_CDAC = 24;
        static final int INT_INBC = 25;
        
        public static final org.apache.xmlbeans.StringEnumAbstractBase.Table table =
            new org.apache.xmlbeans.StringEnumAbstractBase.Table
        (
            new Enum[]
            {
                new Enum("ADEA", INT_ADEA),
                new Enum("CAIS", INT_CAIS),
                new Enum("DOCY", INT_DOCY),
                new Enum("NOFX", INT_NOFX),
                new Enum("BLOC", INT_BLOC),
                new Enum("MUNO", INT_MUNO),
                new Enum("GLOB", INT_GLOB),
                new Enum("YCOL", INT_YCOL),
                new Enum("COLL", INT_COLL),
                new Enum("FLIM", INT_FLIM),
                new Enum("NEXT", INT_NEXT),
                new Enum("LACK", INT_LACK),
                new Enum("LALO", INT_LALO),
                new Enum("MONY", INT_MONY),
                new Enum("MINO", INT_MINO),
                new Enum("OTHR", INT_OTHR),
                new Enum("DENO", INT_DENO),
                new Enum("LIQU", INT_LIQU),
                new Enum("CERT", INT_CERT),
                new Enum("CSDH", INT_CSDH),
                new Enum("CVAL", INT_CVAL),
                new Enum("CDEL", INT_CDEL),
                new Enum("CDLR", INT_CDLR),
                new Enum("CDAC", INT_CDAC),
                new Enum("INBC", INT_INBC),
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
        public static tr.com.mkk.ksp.transfer.message.kte.mt548.inst.PendingProcessingReason2Code newValue(java.lang.Object obj) {
          return (tr.com.mkk.ksp.transfer.message.kte.mt548.inst.PendingProcessingReason2Code) type.newValue( obj ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt548.inst.PendingProcessingReason2Code newInstance() {
          return (tr.com.mkk.ksp.transfer.message.kte.mt548.inst.PendingProcessingReason2Code) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt548.inst.PendingProcessingReason2Code newInstance(org.apache.xmlbeans.XmlOptions options) {
          return (tr.com.mkk.ksp.transfer.message.kte.mt548.inst.PendingProcessingReason2Code) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
        
        /** @param xmlAsString the string value to parse */
        public static tr.com.mkk.ksp.transfer.message.kte.mt548.inst.PendingProcessingReason2Code parse(java.lang.String xmlAsString) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt548.inst.PendingProcessingReason2Code) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, null ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt548.inst.PendingProcessingReason2Code parse(java.lang.String xmlAsString, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt548.inst.PendingProcessingReason2Code) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, options ); }
        
        /** @param file the file from which to load an xml document */
        public static tr.com.mkk.ksp.transfer.message.kte.mt548.inst.PendingProcessingReason2Code parse(java.io.File file) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt548.inst.PendingProcessingReason2Code) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, null ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt548.inst.PendingProcessingReason2Code parse(java.io.File file, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt548.inst.PendingProcessingReason2Code) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, options ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt548.inst.PendingProcessingReason2Code parse(java.net.URL u) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt548.inst.PendingProcessingReason2Code) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, null ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt548.inst.PendingProcessingReason2Code parse(java.net.URL u, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt548.inst.PendingProcessingReason2Code) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, options ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt548.inst.PendingProcessingReason2Code parse(java.io.InputStream is) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt548.inst.PendingProcessingReason2Code) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, null ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt548.inst.PendingProcessingReason2Code parse(java.io.InputStream is, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt548.inst.PendingProcessingReason2Code) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, options ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt548.inst.PendingProcessingReason2Code parse(java.io.Reader r) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt548.inst.PendingProcessingReason2Code) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, null ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt548.inst.PendingProcessingReason2Code parse(java.io.Reader r, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt548.inst.PendingProcessingReason2Code) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, options ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt548.inst.PendingProcessingReason2Code parse(javax.xml.stream.XMLStreamReader sr) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt548.inst.PendingProcessingReason2Code) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, null ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt548.inst.PendingProcessingReason2Code parse(javax.xml.stream.XMLStreamReader sr, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt548.inst.PendingProcessingReason2Code) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, options ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt548.inst.PendingProcessingReason2Code parse(org.w3c.dom.Node node) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt548.inst.PendingProcessingReason2Code) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, null ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt548.inst.PendingProcessingReason2Code parse(org.w3c.dom.Node node, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt548.inst.PendingProcessingReason2Code) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static tr.com.mkk.ksp.transfer.message.kte.mt548.inst.PendingProcessingReason2Code parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt548.inst.PendingProcessingReason2Code) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static tr.com.mkk.ksp.transfer.message.kte.mt548.inst.PendingProcessingReason2Code parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt548.inst.PendingProcessingReason2Code) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, options ); }
        
        private Factory() { } // No instance of this class allowed
    }
}
