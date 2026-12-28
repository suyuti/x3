/*
 * XML Type:  TradeTransactionCondition4Code
 * Namespace: http://ksp.mkk.com.tr/notification/message/BS/swiftResult/v0_005
 * Java type: tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.TradeTransactionCondition4Code
 *
 * Automatically generated - do not modify.
 */
package tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005;


/**
 * An XML TradeTransactionCondition4Code(@http://ksp.mkk.com.tr/notification/message/BS/swiftResult/v0_005).
 *
 * This is an atomic type that is a restriction of tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.TradeTransactionCondition4Code.
 */
public interface TradeTransactionCondition4Code extends org.apache.xmlbeans.XmlString
{
    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(TradeTransactionCondition4Code.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sCCE99FCCFCCD8CCEB3F1E2781CA83230").resolveHandle("tradetransactioncondition4code2f63type");
    
    org.apache.xmlbeans.StringEnumAbstractBase enumValue();
    void set(org.apache.xmlbeans.StringEnumAbstractBase e);
    
    static final Enum CBNS = Enum.forString("CBNS");
    static final Enum XBNS = Enum.forString("XBNS");
    static final Enum CCPN = Enum.forString("CCPN");
    static final Enum XCPN = Enum.forString("XCPN");
    static final Enum CDIV = Enum.forString("CDIV");
    static final Enum XDIV = Enum.forString("XDIV");
    static final Enum CRTS = Enum.forString("CRTS");
    static final Enum XRTS = Enum.forString("XRTS");
    static final Enum CWAR = Enum.forString("CWAR");
    static final Enum XWAR = Enum.forString("XWAR");
    static final Enum SPCU = Enum.forString("SPCU");
    static final Enum SPEX = Enum.forString("SPEX");
    static final Enum GTDL = Enum.forString("GTDL");
    static final Enum BCRO = Enum.forString("BCRO");
    static final Enum BCRP = Enum.forString("BCRP");
    static final Enum BCFD = Enum.forString("BCFD");
    static final Enum BCBL = Enum.forString("BCBL");
    static final Enum BCBN = Enum.forString("BCBN");
    static final Enum MAPR = Enum.forString("MAPR");
    static final Enum NEGO = Enum.forString("NEGO");
    static final Enum NMPR = Enum.forString("NMPR");
    static final Enum BCPD = Enum.forString("BCPD");
    
    static final int INT_CBNS = Enum.INT_CBNS;
    static final int INT_XBNS = Enum.INT_XBNS;
    static final int INT_CCPN = Enum.INT_CCPN;
    static final int INT_XCPN = Enum.INT_XCPN;
    static final int INT_CDIV = Enum.INT_CDIV;
    static final int INT_XDIV = Enum.INT_XDIV;
    static final int INT_CRTS = Enum.INT_CRTS;
    static final int INT_XRTS = Enum.INT_XRTS;
    static final int INT_CWAR = Enum.INT_CWAR;
    static final int INT_XWAR = Enum.INT_XWAR;
    static final int INT_SPCU = Enum.INT_SPCU;
    static final int INT_SPEX = Enum.INT_SPEX;
    static final int INT_GTDL = Enum.INT_GTDL;
    static final int INT_BCRO = Enum.INT_BCRO;
    static final int INT_BCRP = Enum.INT_BCRP;
    static final int INT_BCFD = Enum.INT_BCFD;
    static final int INT_BCBL = Enum.INT_BCBL;
    static final int INT_BCBN = Enum.INT_BCBN;
    static final int INT_MAPR = Enum.INT_MAPR;
    static final int INT_NEGO = Enum.INT_NEGO;
    static final int INT_NMPR = Enum.INT_NMPR;
    static final int INT_BCPD = Enum.INT_BCPD;
    
    /**
     * Enumeration value class for tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.TradeTransactionCondition4Code.
     * These enum values can be used as follows:
     * <pre>
     * enum.toString(); // returns the string value of the enum
     * enum.intValue(); // returns an int value, useful for switches
     * // e.g., case Enum.INT_CBNS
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
        
        static final int INT_CBNS = 1;
        static final int INT_XBNS = 2;
        static final int INT_CCPN = 3;
        static final int INT_XCPN = 4;
        static final int INT_CDIV = 5;
        static final int INT_XDIV = 6;
        static final int INT_CRTS = 7;
        static final int INT_XRTS = 8;
        static final int INT_CWAR = 9;
        static final int INT_XWAR = 10;
        static final int INT_SPCU = 11;
        static final int INT_SPEX = 12;
        static final int INT_GTDL = 13;
        static final int INT_BCRO = 14;
        static final int INT_BCRP = 15;
        static final int INT_BCFD = 16;
        static final int INT_BCBL = 17;
        static final int INT_BCBN = 18;
        static final int INT_MAPR = 19;
        static final int INT_NEGO = 20;
        static final int INT_NMPR = 21;
        static final int INT_BCPD = 22;
        
        public static final org.apache.xmlbeans.StringEnumAbstractBase.Table table =
            new org.apache.xmlbeans.StringEnumAbstractBase.Table
        (
            new Enum[]
            {
                new Enum("CBNS", INT_CBNS),
                new Enum("XBNS", INT_XBNS),
                new Enum("CCPN", INT_CCPN),
                new Enum("XCPN", INT_XCPN),
                new Enum("CDIV", INT_CDIV),
                new Enum("XDIV", INT_XDIV),
                new Enum("CRTS", INT_CRTS),
                new Enum("XRTS", INT_XRTS),
                new Enum("CWAR", INT_CWAR),
                new Enum("XWAR", INT_XWAR),
                new Enum("SPCU", INT_SPCU),
                new Enum("SPEX", INT_SPEX),
                new Enum("GTDL", INT_GTDL),
                new Enum("BCRO", INT_BCRO),
                new Enum("BCRP", INT_BCRP),
                new Enum("BCFD", INT_BCFD),
                new Enum("BCBL", INT_BCBL),
                new Enum("BCBN", INT_BCBN),
                new Enum("MAPR", INT_MAPR),
                new Enum("NEGO", INT_NEGO),
                new Enum("NMPR", INT_NMPR),
                new Enum("BCPD", INT_BCPD),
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
        public static tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.TradeTransactionCondition4Code newValue(java.lang.Object obj) {
          return (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.TradeTransactionCondition4Code) type.newValue( obj ); }
        
        public static tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.TradeTransactionCondition4Code newInstance() {
          return (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.TradeTransactionCondition4Code) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
        
        public static tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.TradeTransactionCondition4Code newInstance(org.apache.xmlbeans.XmlOptions options) {
          return (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.TradeTransactionCondition4Code) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
        
        /** @param xmlAsString the string value to parse */
        public static tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.TradeTransactionCondition4Code parse(java.lang.String xmlAsString) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.TradeTransactionCondition4Code) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, null ); }
        
        public static tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.TradeTransactionCondition4Code parse(java.lang.String xmlAsString, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.TradeTransactionCondition4Code) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, options ); }
        
        /** @param file the file from which to load an xml document */
        public static tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.TradeTransactionCondition4Code parse(java.io.File file) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.TradeTransactionCondition4Code) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, null ); }
        
        public static tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.TradeTransactionCondition4Code parse(java.io.File file, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.TradeTransactionCondition4Code) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, options ); }
        
        public static tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.TradeTransactionCondition4Code parse(java.net.URL u) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.TradeTransactionCondition4Code) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, null ); }
        
        public static tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.TradeTransactionCondition4Code parse(java.net.URL u, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.TradeTransactionCondition4Code) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, options ); }
        
        public static tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.TradeTransactionCondition4Code parse(java.io.InputStream is) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.TradeTransactionCondition4Code) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, null ); }
        
        public static tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.TradeTransactionCondition4Code parse(java.io.InputStream is, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.TradeTransactionCondition4Code) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, options ); }
        
        public static tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.TradeTransactionCondition4Code parse(java.io.Reader r) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.TradeTransactionCondition4Code) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, null ); }
        
        public static tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.TradeTransactionCondition4Code parse(java.io.Reader r, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.TradeTransactionCondition4Code) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, options ); }
        
        public static tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.TradeTransactionCondition4Code parse(javax.xml.stream.XMLStreamReader sr) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.TradeTransactionCondition4Code) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, null ); }
        
        public static tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.TradeTransactionCondition4Code parse(javax.xml.stream.XMLStreamReader sr, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.TradeTransactionCondition4Code) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, options ); }
        
        public static tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.TradeTransactionCondition4Code parse(org.w3c.dom.Node node) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.TradeTransactionCondition4Code) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, null ); }
        
        public static tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.TradeTransactionCondition4Code parse(org.w3c.dom.Node node, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.TradeTransactionCondition4Code) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.TradeTransactionCondition4Code parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.TradeTransactionCondition4Code) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.TradeTransactionCondition4Code parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.TradeTransactionCondition4Code) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, options ); }
        
        private Factory() { } // No instance of this class allowed
    }
}
