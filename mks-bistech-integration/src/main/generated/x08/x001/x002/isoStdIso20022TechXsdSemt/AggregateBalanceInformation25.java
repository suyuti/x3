/*
 * XML Type:  AggregateBalanceInformation25
 * Namespace: urn:iso:std:iso:20022:tech:xsd:semt.002.001.08
 * Java type: x08.x001.x002.isoStdIso20022TechXsdSemt.AggregateBalanceInformation25
 *
 * Automatically generated - do not modify.
 */
package x08.x001.x002.isoStdIso20022TechXsdSemt;


/**
 * An XML AggregateBalanceInformation25(@urn:iso:std:iso:20022:tech:xsd:semt.002.001.08).
 *
 * This is a complex type.
 */
public interface AggregateBalanceInformation25 extends org.apache.xmlbeans.XmlObject
{
    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(AggregateBalanceInformation25.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sC25E1ECAA33614907489E34E88D1F27B").resolveHandle("aggregatebalanceinformation25f76atype");
    
    /**
     * Gets the "FinInstrmId" element
     */
    x08.x001.x002.isoStdIso20022TechXsdSemt.SecurityIdentification14 getFinInstrmId();
    
    /**
     * Sets the "FinInstrmId" element
     */
    void setFinInstrmId(x08.x001.x002.isoStdIso20022TechXsdSemt.SecurityIdentification14 finInstrmId);
    
    /**
     * Appends and returns a new empty "FinInstrmId" element
     */
    x08.x001.x002.isoStdIso20022TechXsdSemt.SecurityIdentification14 addNewFinInstrmId();
    
    /**
     * Gets the "FinInstrmAttrbts" element
     */
    x08.x001.x002.isoStdIso20022TechXsdSemt.FinancialInstrumentAttributes35 getFinInstrmAttrbts();
    
    /**
     * True if has "FinInstrmAttrbts" element
     */
    boolean isSetFinInstrmAttrbts();
    
    /**
     * Sets the "FinInstrmAttrbts" element
     */
    void setFinInstrmAttrbts(x08.x001.x002.isoStdIso20022TechXsdSemt.FinancialInstrumentAttributes35 finInstrmAttrbts);
    
    /**
     * Appends and returns a new empty "FinInstrmAttrbts" element
     */
    x08.x001.x002.isoStdIso20022TechXsdSemt.FinancialInstrumentAttributes35 addNewFinInstrmAttrbts();
    
    /**
     * Unsets the "FinInstrmAttrbts" element
     */
    void unsetFinInstrmAttrbts();
    
    /**
     * Gets the "InvstmtFndsFinInstrmAttrbts" element
     */
    x08.x001.x002.isoStdIso20022TechXsdSemt.FinancialInstrument21 getInvstmtFndsFinInstrmAttrbts();
    
    /**
     * True if has "InvstmtFndsFinInstrmAttrbts" element
     */
    boolean isSetInvstmtFndsFinInstrmAttrbts();
    
    /**
     * Sets the "InvstmtFndsFinInstrmAttrbts" element
     */
    void setInvstmtFndsFinInstrmAttrbts(x08.x001.x002.isoStdIso20022TechXsdSemt.FinancialInstrument21 invstmtFndsFinInstrmAttrbts);
    
    /**
     * Appends and returns a new empty "InvstmtFndsFinInstrmAttrbts" element
     */
    x08.x001.x002.isoStdIso20022TechXsdSemt.FinancialInstrument21 addNewInvstmtFndsFinInstrmAttrbts();
    
    /**
     * Unsets the "InvstmtFndsFinInstrmAttrbts" element
     */
    void unsetInvstmtFndsFinInstrmAttrbts();
    
    /**
     * Gets the "ValtnHrcutDtls" element
     */
    x08.x001.x002.isoStdIso20022TechXsdSemt.BasicCollateralValuation1Details getValtnHrcutDtls();
    
    /**
     * True if has "ValtnHrcutDtls" element
     */
    boolean isSetValtnHrcutDtls();
    
    /**
     * Sets the "ValtnHrcutDtls" element
     */
    void setValtnHrcutDtls(x08.x001.x002.isoStdIso20022TechXsdSemt.BasicCollateralValuation1Details valtnHrcutDtls);
    
    /**
     * Appends and returns a new empty "ValtnHrcutDtls" element
     */
    x08.x001.x002.isoStdIso20022TechXsdSemt.BasicCollateralValuation1Details addNewValtnHrcutDtls();
    
    /**
     * Unsets the "ValtnHrcutDtls" element
     */
    void unsetValtnHrcutDtls();
    
    /**
     * Gets the "AggtBal" element
     */
    x08.x001.x002.isoStdIso20022TechXsdSemt.Balance1 getAggtBal();
    
    /**
     * Sets the "AggtBal" element
     */
    void setAggtBal(x08.x001.x002.isoStdIso20022TechXsdSemt.Balance1 aggtBal);
    
    /**
     * Appends and returns a new empty "AggtBal" element
     */
    x08.x001.x002.isoStdIso20022TechXsdSemt.Balance1 addNewAggtBal();
    
    /**
     * Gets the "AvlblBal" element
     */
    x08.x001.x002.isoStdIso20022TechXsdSemt.BalanceQuantity5Choice getAvlblBal();
    
    /**
     * True if has "AvlblBal" element
     */
    boolean isSetAvlblBal();
    
    /**
     * Sets the "AvlblBal" element
     */
    void setAvlblBal(x08.x001.x002.isoStdIso20022TechXsdSemt.BalanceQuantity5Choice avlblBal);
    
    /**
     * Appends and returns a new empty "AvlblBal" element
     */
    x08.x001.x002.isoStdIso20022TechXsdSemt.BalanceQuantity5Choice addNewAvlblBal();
    
    /**
     * Unsets the "AvlblBal" element
     */
    void unsetAvlblBal();
    
    /**
     * Gets the "NotAvlblBal" element
     */
    x08.x001.x002.isoStdIso20022TechXsdSemt.BalanceQuantity5Choice getNotAvlblBal();
    
    /**
     * True if has "NotAvlblBal" element
     */
    boolean isSetNotAvlblBal();
    
    /**
     * Sets the "NotAvlblBal" element
     */
    void setNotAvlblBal(x08.x001.x002.isoStdIso20022TechXsdSemt.BalanceQuantity5Choice notAvlblBal);
    
    /**
     * Appends and returns a new empty "NotAvlblBal" element
     */
    x08.x001.x002.isoStdIso20022TechXsdSemt.BalanceQuantity5Choice addNewNotAvlblBal();
    
    /**
     * Unsets the "NotAvlblBal" element
     */
    void unsetNotAvlblBal();
    
    /**
     * Gets the "SfkpgPlc" element
     */
    x08.x001.x002.isoStdIso20022TechXsdSemt.SafekeepingPlaceFormat3Choice getSfkpgPlc();
    
    /**
     * True if has "SfkpgPlc" element
     */
    boolean isSetSfkpgPlc();
    
    /**
     * Sets the "SfkpgPlc" element
     */
    void setSfkpgPlc(x08.x001.x002.isoStdIso20022TechXsdSemt.SafekeepingPlaceFormat3Choice sfkpgPlc);
    
    /**
     * Appends and returns a new empty "SfkpgPlc" element
     */
    x08.x001.x002.isoStdIso20022TechXsdSemt.SafekeepingPlaceFormat3Choice addNewSfkpgPlc();
    
    /**
     * Unsets the "SfkpgPlc" element
     */
    void unsetSfkpgPlc();
    
    /**
     * Gets the "CorpActnOptnTp" element
     */
    x08.x001.x002.isoStdIso20022TechXsdSemt.CorporateActionOption5Code.Enum getCorpActnOptnTp();
    
    /**
     * Gets (as xml) the "CorpActnOptnTp" element
     */
    x08.x001.x002.isoStdIso20022TechXsdSemt.CorporateActionOption5Code xgetCorpActnOptnTp();
    
    /**
     * True if has "CorpActnOptnTp" element
     */
    boolean isSetCorpActnOptnTp();
    
    /**
     * Sets the "CorpActnOptnTp" element
     */
    void setCorpActnOptnTp(x08.x001.x002.isoStdIso20022TechXsdSemt.CorporateActionOption5Code.Enum corpActnOptnTp);
    
    /**
     * Sets (as xml) the "CorpActnOptnTp" element
     */
    void xsetCorpActnOptnTp(x08.x001.x002.isoStdIso20022TechXsdSemt.CorporateActionOption5Code corpActnOptnTp);
    
    /**
     * Unsets the "CorpActnOptnTp" element
     */
    void unsetCorpActnOptnTp();
    
    /**
     * Gets array of all "PricDtls" elements
     */
    x08.x001.x002.isoStdIso20022TechXsdSemt.PriceInformation5[] getPricDtlsArray();
    
    /**
     * Gets ith "PricDtls" element
     */
    x08.x001.x002.isoStdIso20022TechXsdSemt.PriceInformation5 getPricDtlsArray(int i);
    
    /**
     * Returns number of "PricDtls" element
     */
    int sizeOfPricDtlsArray();
    
    /**
     * Sets array of all "PricDtls" element
     */
    void setPricDtlsArray(x08.x001.x002.isoStdIso20022TechXsdSemt.PriceInformation5[] pricDtlsArray);
    
    /**
     * Sets ith "PricDtls" element
     */
    void setPricDtlsArray(int i, x08.x001.x002.isoStdIso20022TechXsdSemt.PriceInformation5 pricDtls);
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "PricDtls" element
     */
    x08.x001.x002.isoStdIso20022TechXsdSemt.PriceInformation5 insertNewPricDtls(int i);
    
    /**
     * Appends and returns a new empty value (as xml) as the last "PricDtls" element
     */
    x08.x001.x002.isoStdIso20022TechXsdSemt.PriceInformation5 addNewPricDtls();
    
    /**
     * Removes the ith "PricDtls" element
     */
    void removePricDtls(int i);
    
    /**
     * Gets array of all "FXDtls" elements
     */
    x08.x001.x002.isoStdIso20022TechXsdSemt.ForeignExchangeTerms14[] getFXDtlsArray();
    
    /**
     * Gets ith "FXDtls" element
     */
    x08.x001.x002.isoStdIso20022TechXsdSemt.ForeignExchangeTerms14 getFXDtlsArray(int i);
    
    /**
     * Returns number of "FXDtls" element
     */
    int sizeOfFXDtlsArray();
    
    /**
     * Sets array of all "FXDtls" element
     */
    void setFXDtlsArray(x08.x001.x002.isoStdIso20022TechXsdSemt.ForeignExchangeTerms14[] fxDtlsArray);
    
    /**
     * Sets ith "FXDtls" element
     */
    void setFXDtlsArray(int i, x08.x001.x002.isoStdIso20022TechXsdSemt.ForeignExchangeTerms14 fxDtls);
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "FXDtls" element
     */
    x08.x001.x002.isoStdIso20022TechXsdSemt.ForeignExchangeTerms14 insertNewFXDtls(int i);
    
    /**
     * Appends and returns a new empty value (as xml) as the last "FXDtls" element
     */
    x08.x001.x002.isoStdIso20022TechXsdSemt.ForeignExchangeTerms14 addNewFXDtls();
    
    /**
     * Removes the ith "FXDtls" element
     */
    void removeFXDtls(int i);
    
    /**
     * Gets the "DaysAcrd" element
     */
    long getDaysAcrd();
    
    /**
     * Gets (as xml) the "DaysAcrd" element
     */
    x08.x001.x002.isoStdIso20022TechXsdSemt.Number xgetDaysAcrd();
    
    /**
     * True if has "DaysAcrd" element
     */
    boolean isSetDaysAcrd();
    
    /**
     * Sets the "DaysAcrd" element
     */
    void setDaysAcrd(long daysAcrd);
    
    /**
     * Sets (as xml) the "DaysAcrd" element
     */
    void xsetDaysAcrd(x08.x001.x002.isoStdIso20022TechXsdSemt.Number daysAcrd);
    
    /**
     * Unsets the "DaysAcrd" element
     */
    void unsetDaysAcrd();
    
    /**
     * Gets the "AcctBaseCcyAmts" element
     */
    x08.x001.x002.isoStdIso20022TechXsdSemt.BalanceAmounts3 getAcctBaseCcyAmts();
    
    /**
     * True if has "AcctBaseCcyAmts" element
     */
    boolean isSetAcctBaseCcyAmts();
    
    /**
     * Sets the "AcctBaseCcyAmts" element
     */
    void setAcctBaseCcyAmts(x08.x001.x002.isoStdIso20022TechXsdSemt.BalanceAmounts3 acctBaseCcyAmts);
    
    /**
     * Appends and returns a new empty "AcctBaseCcyAmts" element
     */
    x08.x001.x002.isoStdIso20022TechXsdSemt.BalanceAmounts3 addNewAcctBaseCcyAmts();
    
    /**
     * Unsets the "AcctBaseCcyAmts" element
     */
    void unsetAcctBaseCcyAmts();
    
    /**
     * Gets the "InstrmCcyAmts" element
     */
    x08.x001.x002.isoStdIso20022TechXsdSemt.BalanceAmounts3 getInstrmCcyAmts();
    
    /**
     * True if has "InstrmCcyAmts" element
     */
    boolean isSetInstrmCcyAmts();
    
    /**
     * Sets the "InstrmCcyAmts" element
     */
    void setInstrmCcyAmts(x08.x001.x002.isoStdIso20022TechXsdSemt.BalanceAmounts3 instrmCcyAmts);
    
    /**
     * Appends and returns a new empty "InstrmCcyAmts" element
     */
    x08.x001.x002.isoStdIso20022TechXsdSemt.BalanceAmounts3 addNewInstrmCcyAmts();
    
    /**
     * Unsets the "InstrmCcyAmts" element
     */
    void unsetInstrmCcyAmts();
    
    /**
     * Gets array of all "QtyBrkdwn" elements
     */
    x08.x001.x002.isoStdIso20022TechXsdSemt.QuantityBreakdown23[] getQtyBrkdwnArray();
    
    /**
     * Gets ith "QtyBrkdwn" element
     */
    x08.x001.x002.isoStdIso20022TechXsdSemt.QuantityBreakdown23 getQtyBrkdwnArray(int i);
    
    /**
     * Returns number of "QtyBrkdwn" element
     */
    int sizeOfQtyBrkdwnArray();
    
    /**
     * Sets array of all "QtyBrkdwn" element
     */
    void setQtyBrkdwnArray(x08.x001.x002.isoStdIso20022TechXsdSemt.QuantityBreakdown23[] qtyBrkdwnArray);
    
    /**
     * Sets ith "QtyBrkdwn" element
     */
    void setQtyBrkdwnArray(int i, x08.x001.x002.isoStdIso20022TechXsdSemt.QuantityBreakdown23 qtyBrkdwn);
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "QtyBrkdwn" element
     */
    x08.x001.x002.isoStdIso20022TechXsdSemt.QuantityBreakdown23 insertNewQtyBrkdwn(int i);
    
    /**
     * Appends and returns a new empty value (as xml) as the last "QtyBrkdwn" element
     */
    x08.x001.x002.isoStdIso20022TechXsdSemt.QuantityBreakdown23 addNewQtyBrkdwn();
    
    /**
     * Removes the ith "QtyBrkdwn" element
     */
    void removeQtyBrkdwn(int i);
    
    /**
     * Gets array of all "BalBrkdwn" elements
     */
    x08.x001.x002.isoStdIso20022TechXsdSemt.SubBalanceInformation11[] getBalBrkdwnArray();
    
    /**
     * Gets ith "BalBrkdwn" element
     */
    x08.x001.x002.isoStdIso20022TechXsdSemt.SubBalanceInformation11 getBalBrkdwnArray(int i);
    
    /**
     * Returns number of "BalBrkdwn" element
     */
    int sizeOfBalBrkdwnArray();
    
    /**
     * Sets array of all "BalBrkdwn" element
     */
    void setBalBrkdwnArray(x08.x001.x002.isoStdIso20022TechXsdSemt.SubBalanceInformation11[] balBrkdwnArray);
    
    /**
     * Sets ith "BalBrkdwn" element
     */
    void setBalBrkdwnArray(int i, x08.x001.x002.isoStdIso20022TechXsdSemt.SubBalanceInformation11 balBrkdwn);
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "BalBrkdwn" element
     */
    x08.x001.x002.isoStdIso20022TechXsdSemt.SubBalanceInformation11 insertNewBalBrkdwn(int i);
    
    /**
     * Appends and returns a new empty value (as xml) as the last "BalBrkdwn" element
     */
    x08.x001.x002.isoStdIso20022TechXsdSemt.SubBalanceInformation11 addNewBalBrkdwn();
    
    /**
     * Removes the ith "BalBrkdwn" element
     */
    void removeBalBrkdwn(int i);
    
    /**
     * Gets array of all "AddtlBalBrkdwn" elements
     */
    x08.x001.x002.isoStdIso20022TechXsdSemt.AdditionalBalanceInformation11[] getAddtlBalBrkdwnArray();
    
    /**
     * Gets ith "AddtlBalBrkdwn" element
     */
    x08.x001.x002.isoStdIso20022TechXsdSemt.AdditionalBalanceInformation11 getAddtlBalBrkdwnArray(int i);
    
    /**
     * Returns number of "AddtlBalBrkdwn" element
     */
    int sizeOfAddtlBalBrkdwnArray();
    
    /**
     * Sets array of all "AddtlBalBrkdwn" element
     */
    void setAddtlBalBrkdwnArray(x08.x001.x002.isoStdIso20022TechXsdSemt.AdditionalBalanceInformation11[] addtlBalBrkdwnArray);
    
    /**
     * Sets ith "AddtlBalBrkdwn" element
     */
    void setAddtlBalBrkdwnArray(int i, x08.x001.x002.isoStdIso20022TechXsdSemt.AdditionalBalanceInformation11 addtlBalBrkdwn);
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "AddtlBalBrkdwn" element
     */
    x08.x001.x002.isoStdIso20022TechXsdSemt.AdditionalBalanceInformation11 insertNewAddtlBalBrkdwn(int i);
    
    /**
     * Appends and returns a new empty value (as xml) as the last "AddtlBalBrkdwn" element
     */
    x08.x001.x002.isoStdIso20022TechXsdSemt.AdditionalBalanceInformation11 addNewAddtlBalBrkdwn();
    
    /**
     * Removes the ith "AddtlBalBrkdwn" element
     */
    void removeAddtlBalBrkdwn(int i);
    
    /**
     * Gets array of all "BalAtSfkpgPlc" elements
     */
    x08.x001.x002.isoStdIso20022TechXsdSemt.AggregateBalancePerSafekeepingPlace24[] getBalAtSfkpgPlcArray();
    
    /**
     * Gets ith "BalAtSfkpgPlc" element
     */
    x08.x001.x002.isoStdIso20022TechXsdSemt.AggregateBalancePerSafekeepingPlace24 getBalAtSfkpgPlcArray(int i);
    
    /**
     * Returns number of "BalAtSfkpgPlc" element
     */
    int sizeOfBalAtSfkpgPlcArray();
    
    /**
     * Sets array of all "BalAtSfkpgPlc" element
     */
    void setBalAtSfkpgPlcArray(x08.x001.x002.isoStdIso20022TechXsdSemt.AggregateBalancePerSafekeepingPlace24[] balAtSfkpgPlcArray);
    
    /**
     * Sets ith "BalAtSfkpgPlc" element
     */
    void setBalAtSfkpgPlcArray(int i, x08.x001.x002.isoStdIso20022TechXsdSemt.AggregateBalancePerSafekeepingPlace24 balAtSfkpgPlc);
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "BalAtSfkpgPlc" element
     */
    x08.x001.x002.isoStdIso20022TechXsdSemt.AggregateBalancePerSafekeepingPlace24 insertNewBalAtSfkpgPlc(int i);
    
    /**
     * Appends and returns a new empty value (as xml) as the last "BalAtSfkpgPlc" element
     */
    x08.x001.x002.isoStdIso20022TechXsdSemt.AggregateBalancePerSafekeepingPlace24 addNewBalAtSfkpgPlc();
    
    /**
     * Removes the ith "BalAtSfkpgPlc" element
     */
    void removeBalAtSfkpgPlc(int i);
    
    /**
     * Gets the "HldgAddtlDtls" element
     */
    java.lang.String getHldgAddtlDtls();
    
    /**
     * Gets (as xml) the "HldgAddtlDtls" element
     */
    x08.x001.x002.isoStdIso20022TechXsdSemt.Max350Text xgetHldgAddtlDtls();
    
    /**
     * True if has "HldgAddtlDtls" element
     */
    boolean isSetHldgAddtlDtls();
    
    /**
     * Sets the "HldgAddtlDtls" element
     */
    void setHldgAddtlDtls(java.lang.String hldgAddtlDtls);
    
    /**
     * Sets (as xml) the "HldgAddtlDtls" element
     */
    void xsetHldgAddtlDtls(x08.x001.x002.isoStdIso20022TechXsdSemt.Max350Text hldgAddtlDtls);
    
    /**
     * Unsets the "HldgAddtlDtls" element
     */
    void unsetHldgAddtlDtls();
    
    /**
     * Gets array of all "SplmtryData" elements
     */
    x08.x001.x002.isoStdIso20022TechXsdSemt.SupplementaryData1[] getSplmtryDataArray();
    
    /**
     * Gets ith "SplmtryData" element
     */
    x08.x001.x002.isoStdIso20022TechXsdSemt.SupplementaryData1 getSplmtryDataArray(int i);
    
    /**
     * Returns number of "SplmtryData" element
     */
    int sizeOfSplmtryDataArray();
    
    /**
     * Sets array of all "SplmtryData" element
     */
    void setSplmtryDataArray(x08.x001.x002.isoStdIso20022TechXsdSemt.SupplementaryData1[] splmtryDataArray);
    
    /**
     * Sets ith "SplmtryData" element
     */
    void setSplmtryDataArray(int i, x08.x001.x002.isoStdIso20022TechXsdSemt.SupplementaryData1 splmtryData);
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "SplmtryData" element
     */
    x08.x001.x002.isoStdIso20022TechXsdSemt.SupplementaryData1 insertNewSplmtryData(int i);
    
    /**
     * Appends and returns a new empty value (as xml) as the last "SplmtryData" element
     */
    x08.x001.x002.isoStdIso20022TechXsdSemt.SupplementaryData1 addNewSplmtryData();
    
    /**
     * Removes the ith "SplmtryData" element
     */
    void removeSplmtryData(int i);
    
    /**
     * A factory class with static methods for creating instances
     * of this type.
     */
    
    public static final class Factory
    {
        public static x08.x001.x002.isoStdIso20022TechXsdSemt.AggregateBalanceInformation25 newInstance() {
          return (x08.x001.x002.isoStdIso20022TechXsdSemt.AggregateBalanceInformation25) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
        
        public static x08.x001.x002.isoStdIso20022TechXsdSemt.AggregateBalanceInformation25 newInstance(org.apache.xmlbeans.XmlOptions options) {
          return (x08.x001.x002.isoStdIso20022TechXsdSemt.AggregateBalanceInformation25) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
        
        /** @param xmlAsString the string value to parse */
        public static x08.x001.x002.isoStdIso20022TechXsdSemt.AggregateBalanceInformation25 parse(java.lang.String xmlAsString) throws org.apache.xmlbeans.XmlException {
          return (x08.x001.x002.isoStdIso20022TechXsdSemt.AggregateBalanceInformation25) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, null ); }
        
        public static x08.x001.x002.isoStdIso20022TechXsdSemt.AggregateBalanceInformation25 parse(java.lang.String xmlAsString, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (x08.x001.x002.isoStdIso20022TechXsdSemt.AggregateBalanceInformation25) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, options ); }
        
        /** @param file the file from which to load an xml document */
        public static x08.x001.x002.isoStdIso20022TechXsdSemt.AggregateBalanceInformation25 parse(java.io.File file) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (x08.x001.x002.isoStdIso20022TechXsdSemt.AggregateBalanceInformation25) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, null ); }
        
        public static x08.x001.x002.isoStdIso20022TechXsdSemt.AggregateBalanceInformation25 parse(java.io.File file, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (x08.x001.x002.isoStdIso20022TechXsdSemt.AggregateBalanceInformation25) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, options ); }
        
        public static x08.x001.x002.isoStdIso20022TechXsdSemt.AggregateBalanceInformation25 parse(java.net.URL u) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (x08.x001.x002.isoStdIso20022TechXsdSemt.AggregateBalanceInformation25) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, null ); }
        
        public static x08.x001.x002.isoStdIso20022TechXsdSemt.AggregateBalanceInformation25 parse(java.net.URL u, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (x08.x001.x002.isoStdIso20022TechXsdSemt.AggregateBalanceInformation25) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, options ); }
        
        public static x08.x001.x002.isoStdIso20022TechXsdSemt.AggregateBalanceInformation25 parse(java.io.InputStream is) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (x08.x001.x002.isoStdIso20022TechXsdSemt.AggregateBalanceInformation25) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, null ); }
        
        public static x08.x001.x002.isoStdIso20022TechXsdSemt.AggregateBalanceInformation25 parse(java.io.InputStream is, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (x08.x001.x002.isoStdIso20022TechXsdSemt.AggregateBalanceInformation25) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, options ); }
        
        public static x08.x001.x002.isoStdIso20022TechXsdSemt.AggregateBalanceInformation25 parse(java.io.Reader r) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (x08.x001.x002.isoStdIso20022TechXsdSemt.AggregateBalanceInformation25) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, null ); }
        
        public static x08.x001.x002.isoStdIso20022TechXsdSemt.AggregateBalanceInformation25 parse(java.io.Reader r, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (x08.x001.x002.isoStdIso20022TechXsdSemt.AggregateBalanceInformation25) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, options ); }
        
        public static x08.x001.x002.isoStdIso20022TechXsdSemt.AggregateBalanceInformation25 parse(javax.xml.stream.XMLStreamReader sr) throws org.apache.xmlbeans.XmlException {
          return (x08.x001.x002.isoStdIso20022TechXsdSemt.AggregateBalanceInformation25) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, null ); }
        
        public static x08.x001.x002.isoStdIso20022TechXsdSemt.AggregateBalanceInformation25 parse(javax.xml.stream.XMLStreamReader sr, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (x08.x001.x002.isoStdIso20022TechXsdSemt.AggregateBalanceInformation25) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, options ); }
        
        public static x08.x001.x002.isoStdIso20022TechXsdSemt.AggregateBalanceInformation25 parse(org.w3c.dom.Node node) throws org.apache.xmlbeans.XmlException {
          return (x08.x001.x002.isoStdIso20022TechXsdSemt.AggregateBalanceInformation25) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, null ); }
        
        public static x08.x001.x002.isoStdIso20022TechXsdSemt.AggregateBalanceInformation25 parse(org.w3c.dom.Node node, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (x08.x001.x002.isoStdIso20022TechXsdSemt.AggregateBalanceInformation25) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static x08.x001.x002.isoStdIso20022TechXsdSemt.AggregateBalanceInformation25 parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (x08.x001.x002.isoStdIso20022TechXsdSemt.AggregateBalanceInformation25) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static x08.x001.x002.isoStdIso20022TechXsdSemt.AggregateBalanceInformation25 parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (x08.x001.x002.isoStdIso20022TechXsdSemt.AggregateBalanceInformation25) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, options ); }
        
        private Factory() { } // No instance of this class allowed
    }
}
