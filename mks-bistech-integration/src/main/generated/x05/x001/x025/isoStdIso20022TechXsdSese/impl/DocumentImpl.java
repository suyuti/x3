/*
 * XML Type:  Document
 * Namespace: urn:iso:std:iso:20022:tech:xsd:sese.025.001.05
 * Java type: x05.x001.x025.isoStdIso20022TechXsdSese.Document
 *
 * Automatically generated - do not modify.
 */
package x05.x001.x025.isoStdIso20022TechXsdSese.impl;
/**
 * An XML Document(@urn:iso:std:iso:20022:tech:xsd:sese.025.001.05).
 *
 * This is a complex type.
 */
public class DocumentImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements x05.x001.x025.isoStdIso20022TechXsdSese.Document
{
    private static final long serialVersionUID = 1L;
    
    public DocumentImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName SCTIESSTTLMTXCONF$0 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:sese.025.001.05", "SctiesSttlmTxConf");
    
    
    /**
     * Gets the "SctiesSttlmTxConf" element
     */
    public x05.x001.x025.isoStdIso20022TechXsdSese.SecuritiesSettlementTransactionConfirmationV05 getSctiesSttlmTxConf()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x025.isoStdIso20022TechXsdSese.SecuritiesSettlementTransactionConfirmationV05 target = null;
            target = (x05.x001.x025.isoStdIso20022TechXsdSese.SecuritiesSettlementTransactionConfirmationV05)get_store().find_element_user(SCTIESSTTLMTXCONF$0, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * Sets the "SctiesSttlmTxConf" element
     */
    public void setSctiesSttlmTxConf(x05.x001.x025.isoStdIso20022TechXsdSese.SecuritiesSettlementTransactionConfirmationV05 sctiesSttlmTxConf)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x025.isoStdIso20022TechXsdSese.SecuritiesSettlementTransactionConfirmationV05 target = null;
            target = (x05.x001.x025.isoStdIso20022TechXsdSese.SecuritiesSettlementTransactionConfirmationV05)get_store().find_element_user(SCTIESSTTLMTXCONF$0, 0);
            if (target == null)
            {
                target = (x05.x001.x025.isoStdIso20022TechXsdSese.SecuritiesSettlementTransactionConfirmationV05)get_store().add_element_user(SCTIESSTTLMTXCONF$0);
            }
            target.set(sctiesSttlmTxConf);
        }
    }
    
    /**
     * Appends and returns a new empty "SctiesSttlmTxConf" element
     */
    public x05.x001.x025.isoStdIso20022TechXsdSese.SecuritiesSettlementTransactionConfirmationV05 addNewSctiesSttlmTxConf()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x025.isoStdIso20022TechXsdSese.SecuritiesSettlementTransactionConfirmationV05 target = null;
            target = (x05.x001.x025.isoStdIso20022TechXsdSese.SecuritiesSettlementTransactionConfirmationV05)get_store().add_element_user(SCTIESSTTLMTXCONF$0);
            return target;
        }
    }
}
