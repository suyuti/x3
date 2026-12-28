/*
 * XML Type:  SettlementTransactionCondition8Code
 * Namespace: http://ksp.mkk.com.tr/transfer/message/KTE/MT540MT542/NEWMSG
 * Java type: tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.SettlementTransactionCondition8Code
 *
 * Automatically generated - do not modify.
 */
package tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg;


/**
 * An XML SettlementTransactionCondition8Code(@http://ksp.mkk.com.tr/transfer/message/KTE/MT540MT542/NEWMSG).
 *
 * This is an atomic type that is a restriction of tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.SettlementTransactionCondition8Code.
 */
public interface SettlementTransactionCondition8Code extends org.apache.xmlbeans.XmlString
{
    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(SettlementTransactionCondition8Code.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sCCE99FCCFCCD8CCEB3F1E2781CA83230").resolveHandle("settlementtransactioncondition8codef344type");
    
    org.apache.xmlbeans.StringEnumAbstractBase enumValue();
    void set(org.apache.xmlbeans.StringEnumAbstractBase e);
    
    static final Enum ASGN = Enum.forString("ASGN");
    static final Enum BUTC = Enum.forString("BUTC");
    static final Enum CLEN = Enum.forString("CLEN");
    static final Enum DIRT = Enum.forString("DIRT");
    static final Enum DLWM = Enum.forString("DLWM");
    static final Enum DRAW = Enum.forString("DRAW");
    static final Enum EXER = Enum.forString("EXER");
    static final Enum FRCL = Enum.forString("FRCL");
    static final Enum KNOC = Enum.forString("KNOC");
    static final Enum PHYS = Enum.forString("PHYS");
    static final Enum RESI = Enum.forString("RESI");
    static final Enum SHOR = Enum.forString("SHOR");
    static final Enum SPDL = Enum.forString("SPDL");
    static final Enum SPST = Enum.forString("SPST");
    static final Enum EXPI = Enum.forString("EXPI");
    static final Enum PENS = Enum.forString("PENS");
    static final Enum UNEX = Enum.forString("UNEX");
    static final Enum TRIP = Enum.forString("TRIP");
    static final Enum NOMC = Enum.forString("NOMC");
    static final Enum TRAN = Enum.forString("TRAN");
    static final Enum RHYP = Enum.forString("RHYP");
    static final Enum ADEA = Enum.forString("ADEA");
    static final Enum RPTO = Enum.forString("RPTO");
    
    static final int INT_ASGN = Enum.INT_ASGN;
    static final int INT_BUTC = Enum.INT_BUTC;
    static final int INT_CLEN = Enum.INT_CLEN;
    static final int INT_DIRT = Enum.INT_DIRT;
    static final int INT_DLWM = Enum.INT_DLWM;
    static final int INT_DRAW = Enum.INT_DRAW;
    static final int INT_EXER = Enum.INT_EXER;
    static final int INT_FRCL = Enum.INT_FRCL;
    static final int INT_KNOC = Enum.INT_KNOC;
    static final int INT_PHYS = Enum.INT_PHYS;
    static final int INT_RESI = Enum.INT_RESI;
    static final int INT_SHOR = Enum.INT_SHOR;
    static final int INT_SPDL = Enum.INT_SPDL;
    static final int INT_SPST = Enum.INT_SPST;
    static final int INT_EXPI = Enum.INT_EXPI;
    static final int INT_PENS = Enum.INT_PENS;
    static final int INT_UNEX = Enum.INT_UNEX;
    static final int INT_TRIP = Enum.INT_TRIP;
    static final int INT_NOMC = Enum.INT_NOMC;
    static final int INT_TRAN = Enum.INT_TRAN;
    static final int INT_RHYP = Enum.INT_RHYP;
    static final int INT_ADEA = Enum.INT_ADEA;
    static final int INT_RPTO = Enum.INT_RPTO;
    
    /**
     * Enumeration value class for tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.SettlementTransactionCondition8Code.
     * These enum values can be used as follows:
     * <pre>
     * enum.toString(); // returns the string value of the enum
     * enum.intValue(); // returns an int value, useful for switches
     * // e.g., case Enum.INT_ASGN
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
        
        static final int INT_ASGN = 1;
        static final int INT_BUTC = 2;
        static final int INT_CLEN = 3;
        static final int INT_DIRT = 4;
        static final int INT_DLWM = 5;
        static final int INT_DRAW = 6;
        static final int INT_EXER = 7;
        static final int INT_FRCL = 8;
        static final int INT_KNOC = 9;
        static final int INT_PHYS = 10;
        static final int INT_RESI = 11;
        static final int INT_SHOR = 12;
        static final int INT_SPDL = 13;
        static final int INT_SPST = 14;
        static final int INT_EXPI = 15;
        static final int INT_PENS = 16;
        static final int INT_UNEX = 17;
        static final int INT_TRIP = 18;
        static final int INT_NOMC = 19;
        static final int INT_TRAN = 20;
        static final int INT_RHYP = 21;
        static final int INT_ADEA = 22;
        static final int INT_RPTO = 23;
        
        public static final org.apache.xmlbeans.StringEnumAbstractBase.Table table =
            new org.apache.xmlbeans.StringEnumAbstractBase.Table
        (
            new Enum[]
            {
                new Enum("ASGN", INT_ASGN),
                new Enum("BUTC", INT_BUTC),
                new Enum("CLEN", INT_CLEN),
                new Enum("DIRT", INT_DIRT),
                new Enum("DLWM", INT_DLWM),
                new Enum("DRAW", INT_DRAW),
                new Enum("EXER", INT_EXER),
                new Enum("FRCL", INT_FRCL),
                new Enum("KNOC", INT_KNOC),
                new Enum("PHYS", INT_PHYS),
                new Enum("RESI", INT_RESI),
                new Enum("SHOR", INT_SHOR),
                new Enum("SPDL", INT_SPDL),
                new Enum("SPST", INT_SPST),
                new Enum("EXPI", INT_EXPI),
                new Enum("PENS", INT_PENS),
                new Enum("UNEX", INT_UNEX),
                new Enum("TRIP", INT_TRIP),
                new Enum("NOMC", INT_NOMC),
                new Enum("TRAN", INT_TRAN),
                new Enum("RHYP", INT_RHYP),
                new Enum("ADEA", INT_ADEA),
                new Enum("RPTO", INT_RPTO),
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
        public static tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.SettlementTransactionCondition8Code newValue(java.lang.Object obj) {
          return (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.SettlementTransactionCondition8Code) type.newValue( obj ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.SettlementTransactionCondition8Code newInstance() {
          return (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.SettlementTransactionCondition8Code) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.SettlementTransactionCondition8Code newInstance(org.apache.xmlbeans.XmlOptions options) {
          return (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.SettlementTransactionCondition8Code) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
        
        /** @param xmlAsString the string value to parse */
        public static tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.SettlementTransactionCondition8Code parse(java.lang.String xmlAsString) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.SettlementTransactionCondition8Code) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, null ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.SettlementTransactionCondition8Code parse(java.lang.String xmlAsString, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.SettlementTransactionCondition8Code) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, options ); }
        
        /** @param file the file from which to load an xml document */
        public static tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.SettlementTransactionCondition8Code parse(java.io.File file) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.SettlementTransactionCondition8Code) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, null ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.SettlementTransactionCondition8Code parse(java.io.File file, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.SettlementTransactionCondition8Code) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, options ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.SettlementTransactionCondition8Code parse(java.net.URL u) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.SettlementTransactionCondition8Code) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, null ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.SettlementTransactionCondition8Code parse(java.net.URL u, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.SettlementTransactionCondition8Code) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, options ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.SettlementTransactionCondition8Code parse(java.io.InputStream is) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.SettlementTransactionCondition8Code) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, null ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.SettlementTransactionCondition8Code parse(java.io.InputStream is, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.SettlementTransactionCondition8Code) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, options ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.SettlementTransactionCondition8Code parse(java.io.Reader r) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.SettlementTransactionCondition8Code) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, null ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.SettlementTransactionCondition8Code parse(java.io.Reader r, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.SettlementTransactionCondition8Code) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, options ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.SettlementTransactionCondition8Code parse(javax.xml.stream.XMLStreamReader sr) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.SettlementTransactionCondition8Code) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, null ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.SettlementTransactionCondition8Code parse(javax.xml.stream.XMLStreamReader sr, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.SettlementTransactionCondition8Code) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, options ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.SettlementTransactionCondition8Code parse(org.w3c.dom.Node node) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.SettlementTransactionCondition8Code) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, null ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.SettlementTransactionCondition8Code parse(org.w3c.dom.Node node, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.SettlementTransactionCondition8Code) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.SettlementTransactionCondition8Code parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.SettlementTransactionCondition8Code) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.SettlementTransactionCondition8Code parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.SettlementTransactionCondition8Code) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, options ); }
        
        private Factory() { } // No instance of this class allowed
    }
}
