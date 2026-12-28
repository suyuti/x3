/*
 * XML Type:  TypeOfPrice11Code
 * Namespace: http://ksp.mkk.com.tr/transfer/message/KTE/MT535/FROMMKK
 * Java type: tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.TypeOfPrice11Code
 *
 * Automatically generated - do not modify.
 */
package tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk;


/**
 * An XML TypeOfPrice11Code(@http://ksp.mkk.com.tr/transfer/message/KTE/MT535/FROMMKK).
 *
 * This is an atomic type that is a restriction of tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.TypeOfPrice11Code.
 */
public interface TypeOfPrice11Code extends org.apache.xmlbeans.XmlString
{
    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(TypeOfPrice11Code.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sCCE99FCCFCCD8CCEB3F1E2781CA83230").resolveHandle("typeofprice11codef4d4type");
    
    org.apache.xmlbeans.StringEnumAbstractBase enumValue();
    void set(org.apache.xmlbeans.StringEnumAbstractBase e);
    
    static final Enum BIDE = Enum.forString("BIDE");
    static final Enum OFFR = Enum.forString("OFFR");
    static final Enum NAVL = Enum.forString("NAVL");
    static final Enum CREA = Enum.forString("CREA");
    static final Enum CANC = Enum.forString("CANC");
    static final Enum INTE = Enum.forString("INTE");
    static final Enum SWNG = Enum.forString("SWNG");
    static final Enum MIDD = Enum.forString("MIDD");
    static final Enum RINV = Enum.forString("RINV");
    static final Enum SWIC = Enum.forString("SWIC");
    static final Enum MRKT = Enum.forString("MRKT");
    static final Enum INDC = Enum.forString("INDC");
    
    static final int INT_BIDE = Enum.INT_BIDE;
    static final int INT_OFFR = Enum.INT_OFFR;
    static final int INT_NAVL = Enum.INT_NAVL;
    static final int INT_CREA = Enum.INT_CREA;
    static final int INT_CANC = Enum.INT_CANC;
    static final int INT_INTE = Enum.INT_INTE;
    static final int INT_SWNG = Enum.INT_SWNG;
    static final int INT_MIDD = Enum.INT_MIDD;
    static final int INT_RINV = Enum.INT_RINV;
    static final int INT_SWIC = Enum.INT_SWIC;
    static final int INT_MRKT = Enum.INT_MRKT;
    static final int INT_INDC = Enum.INT_INDC;
    
    /**
     * Enumeration value class for tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.TypeOfPrice11Code.
     * These enum values can be used as follows:
     * <pre>
     * enum.toString(); // returns the string value of the enum
     * enum.intValue(); // returns an int value, useful for switches
     * // e.g., case Enum.INT_BIDE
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
        
        static final int INT_BIDE = 1;
        static final int INT_OFFR = 2;
        static final int INT_NAVL = 3;
        static final int INT_CREA = 4;
        static final int INT_CANC = 5;
        static final int INT_INTE = 6;
        static final int INT_SWNG = 7;
        static final int INT_MIDD = 8;
        static final int INT_RINV = 9;
        static final int INT_SWIC = 10;
        static final int INT_MRKT = 11;
        static final int INT_INDC = 12;
        
        public static final org.apache.xmlbeans.StringEnumAbstractBase.Table table =
            new org.apache.xmlbeans.StringEnumAbstractBase.Table
        (
            new Enum[]
            {
                new Enum("BIDE", INT_BIDE),
                new Enum("OFFR", INT_OFFR),
                new Enum("NAVL", INT_NAVL),
                new Enum("CREA", INT_CREA),
                new Enum("CANC", INT_CANC),
                new Enum("INTE", INT_INTE),
                new Enum("SWNG", INT_SWNG),
                new Enum("MIDD", INT_MIDD),
                new Enum("RINV", INT_RINV),
                new Enum("SWIC", INT_SWIC),
                new Enum("MRKT", INT_MRKT),
                new Enum("INDC", INT_INDC),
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
        public static tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.TypeOfPrice11Code newValue(java.lang.Object obj) {
          return (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.TypeOfPrice11Code) type.newValue( obj ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.TypeOfPrice11Code newInstance() {
          return (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.TypeOfPrice11Code) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.TypeOfPrice11Code newInstance(org.apache.xmlbeans.XmlOptions options) {
          return (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.TypeOfPrice11Code) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
        
        /** @param xmlAsString the string value to parse */
        public static tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.TypeOfPrice11Code parse(java.lang.String xmlAsString) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.TypeOfPrice11Code) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, null ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.TypeOfPrice11Code parse(java.lang.String xmlAsString, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.TypeOfPrice11Code) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, options ); }
        
        /** @param file the file from which to load an xml document */
        public static tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.TypeOfPrice11Code parse(java.io.File file) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.TypeOfPrice11Code) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, null ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.TypeOfPrice11Code parse(java.io.File file, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.TypeOfPrice11Code) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, options ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.TypeOfPrice11Code parse(java.net.URL u) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.TypeOfPrice11Code) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, null ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.TypeOfPrice11Code parse(java.net.URL u, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.TypeOfPrice11Code) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, options ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.TypeOfPrice11Code parse(java.io.InputStream is) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.TypeOfPrice11Code) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, null ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.TypeOfPrice11Code parse(java.io.InputStream is, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.TypeOfPrice11Code) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, options ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.TypeOfPrice11Code parse(java.io.Reader r) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.TypeOfPrice11Code) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, null ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.TypeOfPrice11Code parse(java.io.Reader r, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.TypeOfPrice11Code) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, options ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.TypeOfPrice11Code parse(javax.xml.stream.XMLStreamReader sr) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.TypeOfPrice11Code) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, null ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.TypeOfPrice11Code parse(javax.xml.stream.XMLStreamReader sr, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.TypeOfPrice11Code) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, options ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.TypeOfPrice11Code parse(org.w3c.dom.Node node) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.TypeOfPrice11Code) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, null ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.TypeOfPrice11Code parse(org.w3c.dom.Node node, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.TypeOfPrice11Code) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.TypeOfPrice11Code parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.TypeOfPrice11Code) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.TypeOfPrice11Code parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.TypeOfPrice11Code) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, options ); }
        
        private Factory() { } // No instance of this class allowed
    }
}
