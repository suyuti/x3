/*
 * XML Type:  SecuritiesBalanceType12Code
 * Namespace: http://ksp.mkk.com.tr/transfer/message/KTE/MT535/FROMMKK
 * Java type: tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.SecuritiesBalanceType12Code
 *
 * Automatically generated - do not modify.
 */
package tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk;


/**
 * An XML SecuritiesBalanceType12Code(@http://ksp.mkk.com.tr/transfer/message/KTE/MT535/FROMMKK).
 *
 * This is an atomic type that is a restriction of tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.SecuritiesBalanceType12Code.
 */
public interface SecuritiesBalanceType12Code extends org.apache.xmlbeans.XmlString
{
    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(SecuritiesBalanceType12Code.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sCCE99FCCFCCD8CCEB3F1E2781CA83230").resolveHandle("securitiesbalancetype12code48d3type");
    
    org.apache.xmlbeans.StringEnumAbstractBase enumValue();
    void set(org.apache.xmlbeans.StringEnumAbstractBase e);
    
    static final Enum BLOK = Enum.forString("BLOK");
    static final Enum AWAS = Enum.forString("AWAS");
    static final Enum BLCA = Enum.forString("BLCA");
    static final Enum BLOT = Enum.forString("BLOT");
    static final Enum BLOV = Enum.forString("BLOV");
    static final Enum BORR = Enum.forString("BORR");
    static final Enum BODE = Enum.forString("BODE");
    static final Enum BORE = Enum.forString("BORE");
    static final Enum COLI = Enum.forString("COLI");
    static final Enum COLO = Enum.forString("COLO");
    static final Enum LOAN = Enum.forString("LOAN");
    static final Enum LODE = Enum.forString("LODE");
    static final Enum LORE = Enum.forString("LORE");
    static final Enum MARG = Enum.forString("MARG");
    static final Enum PECA = Enum.forString("PECA");
    static final Enum PEDA = Enum.forString("PEDA");
    static final Enum PEND = Enum.forString("PEND");
    static final Enum PENR = Enum.forString("PENR");
    static final Enum PLED = Enum.forString("PLED");
    static final Enum REGO = Enum.forString("REGO");
    static final Enum RSTR = Enum.forString("RSTR");
    static final Enum OTHR = Enum.forString("OTHR");
    static final Enum TRAN = Enum.forString("TRAN");
    static final Enum DRAW = Enum.forString("DRAW");
    static final Enum WDOC = Enum.forString("WDOC");
    static final Enum BTRA = Enum.forString("BTRA");
    
    static final int INT_BLOK = Enum.INT_BLOK;
    static final int INT_AWAS = Enum.INT_AWAS;
    static final int INT_BLCA = Enum.INT_BLCA;
    static final int INT_BLOT = Enum.INT_BLOT;
    static final int INT_BLOV = Enum.INT_BLOV;
    static final int INT_BORR = Enum.INT_BORR;
    static final int INT_BODE = Enum.INT_BODE;
    static final int INT_BORE = Enum.INT_BORE;
    static final int INT_COLI = Enum.INT_COLI;
    static final int INT_COLO = Enum.INT_COLO;
    static final int INT_LOAN = Enum.INT_LOAN;
    static final int INT_LODE = Enum.INT_LODE;
    static final int INT_LORE = Enum.INT_LORE;
    static final int INT_MARG = Enum.INT_MARG;
    static final int INT_PECA = Enum.INT_PECA;
    static final int INT_PEDA = Enum.INT_PEDA;
    static final int INT_PEND = Enum.INT_PEND;
    static final int INT_PENR = Enum.INT_PENR;
    static final int INT_PLED = Enum.INT_PLED;
    static final int INT_REGO = Enum.INT_REGO;
    static final int INT_RSTR = Enum.INT_RSTR;
    static final int INT_OTHR = Enum.INT_OTHR;
    static final int INT_TRAN = Enum.INT_TRAN;
    static final int INT_DRAW = Enum.INT_DRAW;
    static final int INT_WDOC = Enum.INT_WDOC;
    static final int INT_BTRA = Enum.INT_BTRA;
    
    /**
     * Enumeration value class for tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.SecuritiesBalanceType12Code.
     * These enum values can be used as follows:
     * <pre>
     * enum.toString(); // returns the string value of the enum
     * enum.intValue(); // returns an int value, useful for switches
     * // e.g., case Enum.INT_BLOK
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
        
        static final int INT_BLOK = 1;
        static final int INT_AWAS = 2;
        static final int INT_BLCA = 3;
        static final int INT_BLOT = 4;
        static final int INT_BLOV = 5;
        static final int INT_BORR = 6;
        static final int INT_BODE = 7;
        static final int INT_BORE = 8;
        static final int INT_COLI = 9;
        static final int INT_COLO = 10;
        static final int INT_LOAN = 11;
        static final int INT_LODE = 12;
        static final int INT_LORE = 13;
        static final int INT_MARG = 14;
        static final int INT_PECA = 15;
        static final int INT_PEDA = 16;
        static final int INT_PEND = 17;
        static final int INT_PENR = 18;
        static final int INT_PLED = 19;
        static final int INT_REGO = 20;
        static final int INT_RSTR = 21;
        static final int INT_OTHR = 22;
        static final int INT_TRAN = 23;
        static final int INT_DRAW = 24;
        static final int INT_WDOC = 25;
        static final int INT_BTRA = 26;
        
        public static final org.apache.xmlbeans.StringEnumAbstractBase.Table table =
            new org.apache.xmlbeans.StringEnumAbstractBase.Table
        (
            new Enum[]
            {
                new Enum("BLOK", INT_BLOK),
                new Enum("AWAS", INT_AWAS),
                new Enum("BLCA", INT_BLCA),
                new Enum("BLOT", INT_BLOT),
                new Enum("BLOV", INT_BLOV),
                new Enum("BORR", INT_BORR),
                new Enum("BODE", INT_BODE),
                new Enum("BORE", INT_BORE),
                new Enum("COLI", INT_COLI),
                new Enum("COLO", INT_COLO),
                new Enum("LOAN", INT_LOAN),
                new Enum("LODE", INT_LODE),
                new Enum("LORE", INT_LORE),
                new Enum("MARG", INT_MARG),
                new Enum("PECA", INT_PECA),
                new Enum("PEDA", INT_PEDA),
                new Enum("PEND", INT_PEND),
                new Enum("PENR", INT_PENR),
                new Enum("PLED", INT_PLED),
                new Enum("REGO", INT_REGO),
                new Enum("RSTR", INT_RSTR),
                new Enum("OTHR", INT_OTHR),
                new Enum("TRAN", INT_TRAN),
                new Enum("DRAW", INT_DRAW),
                new Enum("WDOC", INT_WDOC),
                new Enum("BTRA", INT_BTRA),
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
        public static tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.SecuritiesBalanceType12Code newValue(java.lang.Object obj) {
          return (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.SecuritiesBalanceType12Code) type.newValue( obj ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.SecuritiesBalanceType12Code newInstance() {
          return (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.SecuritiesBalanceType12Code) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.SecuritiesBalanceType12Code newInstance(org.apache.xmlbeans.XmlOptions options) {
          return (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.SecuritiesBalanceType12Code) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
        
        /** @param xmlAsString the string value to parse */
        public static tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.SecuritiesBalanceType12Code parse(java.lang.String xmlAsString) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.SecuritiesBalanceType12Code) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, null ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.SecuritiesBalanceType12Code parse(java.lang.String xmlAsString, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.SecuritiesBalanceType12Code) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, options ); }
        
        /** @param file the file from which to load an xml document */
        public static tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.SecuritiesBalanceType12Code parse(java.io.File file) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.SecuritiesBalanceType12Code) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, null ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.SecuritiesBalanceType12Code parse(java.io.File file, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.SecuritiesBalanceType12Code) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, options ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.SecuritiesBalanceType12Code parse(java.net.URL u) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.SecuritiesBalanceType12Code) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, null ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.SecuritiesBalanceType12Code parse(java.net.URL u, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.SecuritiesBalanceType12Code) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, options ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.SecuritiesBalanceType12Code parse(java.io.InputStream is) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.SecuritiesBalanceType12Code) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, null ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.SecuritiesBalanceType12Code parse(java.io.InputStream is, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.SecuritiesBalanceType12Code) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, options ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.SecuritiesBalanceType12Code parse(java.io.Reader r) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.SecuritiesBalanceType12Code) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, null ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.SecuritiesBalanceType12Code parse(java.io.Reader r, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.SecuritiesBalanceType12Code) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, options ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.SecuritiesBalanceType12Code parse(javax.xml.stream.XMLStreamReader sr) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.SecuritiesBalanceType12Code) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, null ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.SecuritiesBalanceType12Code parse(javax.xml.stream.XMLStreamReader sr, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.SecuritiesBalanceType12Code) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, options ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.SecuritiesBalanceType12Code parse(org.w3c.dom.Node node) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.SecuritiesBalanceType12Code) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, null ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.SecuritiesBalanceType12Code parse(org.w3c.dom.Node node, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.SecuritiesBalanceType12Code) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.SecuritiesBalanceType12Code parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.SecuritiesBalanceType12Code) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.SecuritiesBalanceType12Code parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.SecuritiesBalanceType12Code) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, options ); }
        
        private Factory() { } // No instance of this class allowed
    }
}
