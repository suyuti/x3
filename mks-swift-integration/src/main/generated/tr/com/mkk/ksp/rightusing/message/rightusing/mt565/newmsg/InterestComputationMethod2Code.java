/*
 * XML Type:  InterestComputationMethod2Code
 * Namespace: http://ksp.mkk.com.tr/rightusing/message/rightusing/MT565/NEWMSG
 * Java type: tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.InterestComputationMethod2Code
 *
 * Automatically generated - do not modify.
 */
package tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg;


/**
 * An XML InterestComputationMethod2Code(@http://ksp.mkk.com.tr/rightusing/message/rightusing/MT565/NEWMSG).
 *
 * This is an atomic type that is a restriction of tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.InterestComputationMethod2Code.
 */
public interface InterestComputationMethod2Code extends org.apache.xmlbeans.XmlString
{
    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(InterestComputationMethod2Code.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sCCE99FCCFCCD8CCEB3F1E2781CA83230").resolveHandle("interestcomputationmethod2codee07ctype");
    
    org.apache.xmlbeans.StringEnumAbstractBase enumValue();
    void set(org.apache.xmlbeans.StringEnumAbstractBase e);
    
    static final Enum A_001 = Enum.forString("A001");
    static final Enum A_002 = Enum.forString("A002");
    static final Enum A_003 = Enum.forString("A003");
    static final Enum A_004 = Enum.forString("A004");
    static final Enum A_005 = Enum.forString("A005");
    static final Enum A_006 = Enum.forString("A006");
    static final Enum A_007 = Enum.forString("A007");
    static final Enum A_008 = Enum.forString("A008");
    static final Enum A_009 = Enum.forString("A009");
    static final Enum A_010 = Enum.forString("A010");
    static final Enum A_011 = Enum.forString("A011");
    static final Enum A_012 = Enum.forString("A012");
    static final Enum A_013 = Enum.forString("A013");
    static final Enum A_014 = Enum.forString("A014");
    static final Enum NARR = Enum.forString("NARR");
    
    static final int INT_A_001 = Enum.INT_A_001;
    static final int INT_A_002 = Enum.INT_A_002;
    static final int INT_A_003 = Enum.INT_A_003;
    static final int INT_A_004 = Enum.INT_A_004;
    static final int INT_A_005 = Enum.INT_A_005;
    static final int INT_A_006 = Enum.INT_A_006;
    static final int INT_A_007 = Enum.INT_A_007;
    static final int INT_A_008 = Enum.INT_A_008;
    static final int INT_A_009 = Enum.INT_A_009;
    static final int INT_A_010 = Enum.INT_A_010;
    static final int INT_A_011 = Enum.INT_A_011;
    static final int INT_A_012 = Enum.INT_A_012;
    static final int INT_A_013 = Enum.INT_A_013;
    static final int INT_A_014 = Enum.INT_A_014;
    static final int INT_NARR = Enum.INT_NARR;
    
    /**
     * Enumeration value class for tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.InterestComputationMethod2Code.
     * These enum values can be used as follows:
     * <pre>
     * enum.toString(); // returns the string value of the enum
     * enum.intValue(); // returns an int value, useful for switches
     * // e.g., case Enum.INT_A_001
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
        
        static final int INT_A_001 = 1;
        static final int INT_A_002 = 2;
        static final int INT_A_003 = 3;
        static final int INT_A_004 = 4;
        static final int INT_A_005 = 5;
        static final int INT_A_006 = 6;
        static final int INT_A_007 = 7;
        static final int INT_A_008 = 8;
        static final int INT_A_009 = 9;
        static final int INT_A_010 = 10;
        static final int INT_A_011 = 11;
        static final int INT_A_012 = 12;
        static final int INT_A_013 = 13;
        static final int INT_A_014 = 14;
        static final int INT_NARR = 15;
        
        public static final org.apache.xmlbeans.StringEnumAbstractBase.Table table =
            new org.apache.xmlbeans.StringEnumAbstractBase.Table
        (
            new Enum[]
            {
                new Enum("A001", INT_A_001),
                new Enum("A002", INT_A_002),
                new Enum("A003", INT_A_003),
                new Enum("A004", INT_A_004),
                new Enum("A005", INT_A_005),
                new Enum("A006", INT_A_006),
                new Enum("A007", INT_A_007),
                new Enum("A008", INT_A_008),
                new Enum("A009", INT_A_009),
                new Enum("A010", INT_A_010),
                new Enum("A011", INT_A_011),
                new Enum("A012", INT_A_012),
                new Enum("A013", INT_A_013),
                new Enum("A014", INT_A_014),
                new Enum("NARR", INT_NARR),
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
        public static tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.InterestComputationMethod2Code newValue(java.lang.Object obj) {
          return (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.InterestComputationMethod2Code) type.newValue( obj ); }
        
        public static tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.InterestComputationMethod2Code newInstance() {
          return (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.InterestComputationMethod2Code) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
        
        public static tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.InterestComputationMethod2Code newInstance(org.apache.xmlbeans.XmlOptions options) {
          return (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.InterestComputationMethod2Code) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
        
        /** @param xmlAsString the string value to parse */
        public static tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.InterestComputationMethod2Code parse(java.lang.String xmlAsString) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.InterestComputationMethod2Code) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, null ); }
        
        public static tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.InterestComputationMethod2Code parse(java.lang.String xmlAsString, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.InterestComputationMethod2Code) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, options ); }
        
        /** @param file the file from which to load an xml document */
        public static tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.InterestComputationMethod2Code parse(java.io.File file) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.InterestComputationMethod2Code) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, null ); }
        
        public static tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.InterestComputationMethod2Code parse(java.io.File file, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.InterestComputationMethod2Code) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, options ); }
        
        public static tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.InterestComputationMethod2Code parse(java.net.URL u) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.InterestComputationMethod2Code) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, null ); }
        
        public static tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.InterestComputationMethod2Code parse(java.net.URL u, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.InterestComputationMethod2Code) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, options ); }
        
        public static tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.InterestComputationMethod2Code parse(java.io.InputStream is) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.InterestComputationMethod2Code) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, null ); }
        
        public static tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.InterestComputationMethod2Code parse(java.io.InputStream is, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.InterestComputationMethod2Code) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, options ); }
        
        public static tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.InterestComputationMethod2Code parse(java.io.Reader r) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.InterestComputationMethod2Code) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, null ); }
        
        public static tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.InterestComputationMethod2Code parse(java.io.Reader r, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.InterestComputationMethod2Code) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, options ); }
        
        public static tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.InterestComputationMethod2Code parse(javax.xml.stream.XMLStreamReader sr) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.InterestComputationMethod2Code) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, null ); }
        
        public static tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.InterestComputationMethod2Code parse(javax.xml.stream.XMLStreamReader sr, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.InterestComputationMethod2Code) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, options ); }
        
        public static tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.InterestComputationMethod2Code parse(org.w3c.dom.Node node) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.InterestComputationMethod2Code) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, null ); }
        
        public static tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.InterestComputationMethod2Code parse(org.w3c.dom.Node node, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.InterestComputationMethod2Code) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.InterestComputationMethod2Code parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.InterestComputationMethod2Code) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.InterestComputationMethod2Code parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.InterestComputationMethod2Code) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, options ); }
        
        private Factory() { } // No instance of this class allowed
    }
}
