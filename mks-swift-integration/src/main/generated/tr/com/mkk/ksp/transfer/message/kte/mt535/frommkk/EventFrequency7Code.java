/*
 * XML Type:  EventFrequency7Code
 * Namespace: http://ksp.mkk.com.tr/transfer/message/KTE/MT535/FROMMKK
 * Java type: tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.EventFrequency7Code
 *
 * Automatically generated - do not modify.
 */
package tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk;


/**
 * An XML EventFrequency7Code(@http://ksp.mkk.com.tr/transfer/message/KTE/MT535/FROMMKK).
 *
 * This is an atomic type that is a restriction of tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.EventFrequency7Code.
 */
public interface EventFrequency7Code extends org.apache.xmlbeans.XmlString
{
    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(EventFrequency7Code.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sCCE99FCCFCCD8CCEB3F1E2781CA83230").resolveHandle("eventfrequency7codeec57type");
    
    org.apache.xmlbeans.StringEnumAbstractBase enumValue();
    void set(org.apache.xmlbeans.StringEnumAbstractBase e);
    
    static final Enum YEAR = Enum.forString("YEAR");
    static final Enum ADHO = Enum.forString("ADHO");
    static final Enum MNTH = Enum.forString("MNTH");
    static final Enum DAIL = Enum.forString("DAIL");
    static final Enum INDA = Enum.forString("INDA");
    static final Enum WEEK = Enum.forString("WEEK");
    static final Enum SEMI = Enum.forString("SEMI");
    static final Enum QUTR = Enum.forString("QUTR");
    static final Enum TOMN = Enum.forString("TOMN");
    static final Enum TOWK = Enum.forString("TOWK");
    static final Enum TWMN = Enum.forString("TWMN");
    static final Enum OVNG = Enum.forString("OVNG");
    static final Enum ONDE = Enum.forString("ONDE");
    
    static final int INT_YEAR = Enum.INT_YEAR;
    static final int INT_ADHO = Enum.INT_ADHO;
    static final int INT_MNTH = Enum.INT_MNTH;
    static final int INT_DAIL = Enum.INT_DAIL;
    static final int INT_INDA = Enum.INT_INDA;
    static final int INT_WEEK = Enum.INT_WEEK;
    static final int INT_SEMI = Enum.INT_SEMI;
    static final int INT_QUTR = Enum.INT_QUTR;
    static final int INT_TOMN = Enum.INT_TOMN;
    static final int INT_TOWK = Enum.INT_TOWK;
    static final int INT_TWMN = Enum.INT_TWMN;
    static final int INT_OVNG = Enum.INT_OVNG;
    static final int INT_ONDE = Enum.INT_ONDE;
    
    /**
     * Enumeration value class for tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.EventFrequency7Code.
     * These enum values can be used as follows:
     * <pre>
     * enum.toString(); // returns the string value of the enum
     * enum.intValue(); // returns an int value, useful for switches
     * // e.g., case Enum.INT_YEAR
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
        
        static final int INT_YEAR = 1;
        static final int INT_ADHO = 2;
        static final int INT_MNTH = 3;
        static final int INT_DAIL = 4;
        static final int INT_INDA = 5;
        static final int INT_WEEK = 6;
        static final int INT_SEMI = 7;
        static final int INT_QUTR = 8;
        static final int INT_TOMN = 9;
        static final int INT_TOWK = 10;
        static final int INT_TWMN = 11;
        static final int INT_OVNG = 12;
        static final int INT_ONDE = 13;
        
        public static final org.apache.xmlbeans.StringEnumAbstractBase.Table table =
            new org.apache.xmlbeans.StringEnumAbstractBase.Table
        (
            new Enum[]
            {
                new Enum("YEAR", INT_YEAR),
                new Enum("ADHO", INT_ADHO),
                new Enum("MNTH", INT_MNTH),
                new Enum("DAIL", INT_DAIL),
                new Enum("INDA", INT_INDA),
                new Enum("WEEK", INT_WEEK),
                new Enum("SEMI", INT_SEMI),
                new Enum("QUTR", INT_QUTR),
                new Enum("TOMN", INT_TOMN),
                new Enum("TOWK", INT_TOWK),
                new Enum("TWMN", INT_TWMN),
                new Enum("OVNG", INT_OVNG),
                new Enum("ONDE", INT_ONDE),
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
        public static tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.EventFrequency7Code newValue(java.lang.Object obj) {
          return (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.EventFrequency7Code) type.newValue( obj ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.EventFrequency7Code newInstance() {
          return (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.EventFrequency7Code) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.EventFrequency7Code newInstance(org.apache.xmlbeans.XmlOptions options) {
          return (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.EventFrequency7Code) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
        
        /** @param xmlAsString the string value to parse */
        public static tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.EventFrequency7Code parse(java.lang.String xmlAsString) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.EventFrequency7Code) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, null ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.EventFrequency7Code parse(java.lang.String xmlAsString, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.EventFrequency7Code) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, options ); }
        
        /** @param file the file from which to load an xml document */
        public static tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.EventFrequency7Code parse(java.io.File file) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.EventFrequency7Code) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, null ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.EventFrequency7Code parse(java.io.File file, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.EventFrequency7Code) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, options ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.EventFrequency7Code parse(java.net.URL u) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.EventFrequency7Code) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, null ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.EventFrequency7Code parse(java.net.URL u, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.EventFrequency7Code) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, options ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.EventFrequency7Code parse(java.io.InputStream is) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.EventFrequency7Code) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, null ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.EventFrequency7Code parse(java.io.InputStream is, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.EventFrequency7Code) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, options ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.EventFrequency7Code parse(java.io.Reader r) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.EventFrequency7Code) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, null ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.EventFrequency7Code parse(java.io.Reader r, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.EventFrequency7Code) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, options ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.EventFrequency7Code parse(javax.xml.stream.XMLStreamReader sr) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.EventFrequency7Code) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, null ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.EventFrequency7Code parse(javax.xml.stream.XMLStreamReader sr, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.EventFrequency7Code) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, options ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.EventFrequency7Code parse(org.w3c.dom.Node node) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.EventFrequency7Code) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, null ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.EventFrequency7Code parse(org.w3c.dom.Node node, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.EventFrequency7Code) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.EventFrequency7Code parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.EventFrequency7Code) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.EventFrequency7Code parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.EventFrequency7Code) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, options ); }
        
        private Factory() { } // No instance of this class allowed
    }
}
