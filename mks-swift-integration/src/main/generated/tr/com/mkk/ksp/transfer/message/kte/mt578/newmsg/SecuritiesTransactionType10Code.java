/*
 * XML Type:  SecuritiesTransactionType10Code
 * Namespace: http://ksp.mkk.com.tr/transfer/message/KTE/MT578/NEWMSG
 * Java type: tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.SecuritiesTransactionType10Code
 *
 * Automatically generated - do not modify.
 */
package tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg;


/**
 * An XML SecuritiesTransactionType10Code(@http://ksp.mkk.com.tr/transfer/message/KTE/MT578/NEWMSG).
 *
 * This is an atomic type that is a restriction of tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.SecuritiesTransactionType10Code.
 */
public interface SecuritiesTransactionType10Code extends org.apache.xmlbeans.XmlString
{
    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(SecuritiesTransactionType10Code.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sCCE99FCCFCCD8CCEB3F1E2781CA83230").resolveHandle("securitiestransactiontype10code2632type");
    
    org.apache.xmlbeans.StringEnumAbstractBase enumValue();
    void set(org.apache.xmlbeans.StringEnumAbstractBase e);
    
    static final Enum CNCB = Enum.forString("CNCB");
    static final Enum BSBK = Enum.forString("BSBK");
    static final Enum COLI = Enum.forString("COLI");
    static final Enum COLO = Enum.forString("COLO");
    static final Enum NETT = Enum.forString("NETT");
    static final Enum OWNE = Enum.forString("OWNE");
    static final Enum OWNI = Enum.forString("OWNI");
    static final Enum PAIR = Enum.forString("PAIR");
    static final Enum PLAC = Enum.forString("PLAC");
    static final Enum PORT = Enum.forString("PORT");
    static final Enum REAL = Enum.forString("REAL");
    static final Enum REDM = Enum.forString("REDM");
    static final Enum REPU = Enum.forString("REPU");
    static final Enum RVPO = Enum.forString("RVPO");
    static final Enum SECB = Enum.forString("SECB");
    static final Enum SECL = Enum.forString("SECL");
    static final Enum SUBS = Enum.forString("SUBS");
    static final Enum TRAD = Enum.forString("TRAD");
    static final Enum TRPO = Enum.forString("TRPO");
    static final Enum TRVO = Enum.forString("TRVO");
    static final Enum TURN = Enum.forString("TURN");
    static final Enum AUTO = Enum.forString("AUTO");
    static final Enum CLAI = Enum.forString("CLAI");
    static final Enum CORP = Enum.forString("CORP");
    static final Enum ETFT = Enum.forString("ETFT");
    
    static final int INT_CNCB = Enum.INT_CNCB;
    static final int INT_BSBK = Enum.INT_BSBK;
    static final int INT_COLI = Enum.INT_COLI;
    static final int INT_COLO = Enum.INT_COLO;
    static final int INT_NETT = Enum.INT_NETT;
    static final int INT_OWNE = Enum.INT_OWNE;
    static final int INT_OWNI = Enum.INT_OWNI;
    static final int INT_PAIR = Enum.INT_PAIR;
    static final int INT_PLAC = Enum.INT_PLAC;
    static final int INT_PORT = Enum.INT_PORT;
    static final int INT_REAL = Enum.INT_REAL;
    static final int INT_REDM = Enum.INT_REDM;
    static final int INT_REPU = Enum.INT_REPU;
    static final int INT_RVPO = Enum.INT_RVPO;
    static final int INT_SECB = Enum.INT_SECB;
    static final int INT_SECL = Enum.INT_SECL;
    static final int INT_SUBS = Enum.INT_SUBS;
    static final int INT_TRAD = Enum.INT_TRAD;
    static final int INT_TRPO = Enum.INT_TRPO;
    static final int INT_TRVO = Enum.INT_TRVO;
    static final int INT_TURN = Enum.INT_TURN;
    static final int INT_AUTO = Enum.INT_AUTO;
    static final int INT_CLAI = Enum.INT_CLAI;
    static final int INT_CORP = Enum.INT_CORP;
    static final int INT_ETFT = Enum.INT_ETFT;
    
    /**
     * Enumeration value class for tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.SecuritiesTransactionType10Code.
     * These enum values can be used as follows:
     * <pre>
     * enum.toString(); // returns the string value of the enum
     * enum.intValue(); // returns an int value, useful for switches
     * // e.g., case Enum.INT_CNCB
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
        
        static final int INT_CNCB = 1;
        static final int INT_BSBK = 2;
        static final int INT_COLI = 3;
        static final int INT_COLO = 4;
        static final int INT_NETT = 5;
        static final int INT_OWNE = 6;
        static final int INT_OWNI = 7;
        static final int INT_PAIR = 8;
        static final int INT_PLAC = 9;
        static final int INT_PORT = 10;
        static final int INT_REAL = 11;
        static final int INT_REDM = 12;
        static final int INT_REPU = 13;
        static final int INT_RVPO = 14;
        static final int INT_SECB = 15;
        static final int INT_SECL = 16;
        static final int INT_SUBS = 17;
        static final int INT_TRAD = 18;
        static final int INT_TRPO = 19;
        static final int INT_TRVO = 20;
        static final int INT_TURN = 21;
        static final int INT_AUTO = 22;
        static final int INT_CLAI = 23;
        static final int INT_CORP = 24;
        static final int INT_ETFT = 25;
        
        public static final org.apache.xmlbeans.StringEnumAbstractBase.Table table =
            new org.apache.xmlbeans.StringEnumAbstractBase.Table
        (
            new Enum[]
            {
                new Enum("CNCB", INT_CNCB),
                new Enum("BSBK", INT_BSBK),
                new Enum("COLI", INT_COLI),
                new Enum("COLO", INT_COLO),
                new Enum("NETT", INT_NETT),
                new Enum("OWNE", INT_OWNE),
                new Enum("OWNI", INT_OWNI),
                new Enum("PAIR", INT_PAIR),
                new Enum("PLAC", INT_PLAC),
                new Enum("PORT", INT_PORT),
                new Enum("REAL", INT_REAL),
                new Enum("REDM", INT_REDM),
                new Enum("REPU", INT_REPU),
                new Enum("RVPO", INT_RVPO),
                new Enum("SECB", INT_SECB),
                new Enum("SECL", INT_SECL),
                new Enum("SUBS", INT_SUBS),
                new Enum("TRAD", INT_TRAD),
                new Enum("TRPO", INT_TRPO),
                new Enum("TRVO", INT_TRVO),
                new Enum("TURN", INT_TURN),
                new Enum("AUTO", INT_AUTO),
                new Enum("CLAI", INT_CLAI),
                new Enum("CORP", INT_CORP),
                new Enum("ETFT", INT_ETFT),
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
        public static tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.SecuritiesTransactionType10Code newValue(java.lang.Object obj) {
          return (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.SecuritiesTransactionType10Code) type.newValue( obj ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.SecuritiesTransactionType10Code newInstance() {
          return (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.SecuritiesTransactionType10Code) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.SecuritiesTransactionType10Code newInstance(org.apache.xmlbeans.XmlOptions options) {
          return (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.SecuritiesTransactionType10Code) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
        
        /** @param xmlAsString the string value to parse */
        public static tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.SecuritiesTransactionType10Code parse(java.lang.String xmlAsString) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.SecuritiesTransactionType10Code) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, null ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.SecuritiesTransactionType10Code parse(java.lang.String xmlAsString, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.SecuritiesTransactionType10Code) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, options ); }
        
        /** @param file the file from which to load an xml document */
        public static tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.SecuritiesTransactionType10Code parse(java.io.File file) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.SecuritiesTransactionType10Code) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, null ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.SecuritiesTransactionType10Code parse(java.io.File file, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.SecuritiesTransactionType10Code) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, options ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.SecuritiesTransactionType10Code parse(java.net.URL u) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.SecuritiesTransactionType10Code) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, null ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.SecuritiesTransactionType10Code parse(java.net.URL u, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.SecuritiesTransactionType10Code) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, options ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.SecuritiesTransactionType10Code parse(java.io.InputStream is) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.SecuritiesTransactionType10Code) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, null ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.SecuritiesTransactionType10Code parse(java.io.InputStream is, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.SecuritiesTransactionType10Code) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, options ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.SecuritiesTransactionType10Code parse(java.io.Reader r) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.SecuritiesTransactionType10Code) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, null ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.SecuritiesTransactionType10Code parse(java.io.Reader r, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.SecuritiesTransactionType10Code) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, options ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.SecuritiesTransactionType10Code parse(javax.xml.stream.XMLStreamReader sr) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.SecuritiesTransactionType10Code) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, null ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.SecuritiesTransactionType10Code parse(javax.xml.stream.XMLStreamReader sr, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.SecuritiesTransactionType10Code) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, options ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.SecuritiesTransactionType10Code parse(org.w3c.dom.Node node) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.SecuritiesTransactionType10Code) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, null ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.SecuritiesTransactionType10Code parse(org.w3c.dom.Node node, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.SecuritiesTransactionType10Code) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.SecuritiesTransactionType10Code parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.SecuritiesTransactionType10Code) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.SecuritiesTransactionType10Code parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.SecuritiesTransactionType10Code) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, options ); }
        
        private Factory() { } // No instance of this class allowed
    }
}
