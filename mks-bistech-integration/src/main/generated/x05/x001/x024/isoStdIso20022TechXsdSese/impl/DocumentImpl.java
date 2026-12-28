/*
 * XML Type:  Document
 * Namespace: urn:iso:std:iso:20022:tech:xsd:sese.024.001.05
 * Java type: x05.x001.x024.isoStdIso20022TechXsdSese.Document
 *
 * Automatically generated - do not modify.
 */
package x05.x001.x024.isoStdIso20022TechXsdSese.impl;
/**
 * An XML Document(@urn:iso:std:iso:20022:tech:xsd:sese.024.001.05).
 *
 * This is a complex type.
 */
public class DocumentImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements x05.x001.x024.isoStdIso20022TechXsdSese.Document
{
    private static final long serialVersionUID = 1L;
    
    public DocumentImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName SCTIESSTTLMTXSTSADVC$0 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:sese.024.001.05", "SctiesSttlmTxStsAdvc");
    
    
    /**
     * Gets the "SctiesSttlmTxStsAdvc" element
     */
    public x05.x001.x024.isoStdIso20022TechXsdSese.SecuritiesSettlementTransactionStatusAdviceV05 getSctiesSttlmTxStsAdvc()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x024.isoStdIso20022TechXsdSese.SecuritiesSettlementTransactionStatusAdviceV05 target = null;
            target = (x05.x001.x024.isoStdIso20022TechXsdSese.SecuritiesSettlementTransactionStatusAdviceV05)get_store().find_element_user(SCTIESSTTLMTXSTSADVC$0, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * Sets the "SctiesSttlmTxStsAdvc" element
     */
    public void setSctiesSttlmTxStsAdvc(x05.x001.x024.isoStdIso20022TechXsdSese.SecuritiesSettlementTransactionStatusAdviceV05 sctiesSttlmTxStsAdvc)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x024.isoStdIso20022TechXsdSese.SecuritiesSettlementTransactionStatusAdviceV05 target = null;
            target = (x05.x001.x024.isoStdIso20022TechXsdSese.SecuritiesSettlementTransactionStatusAdviceV05)get_store().find_element_user(SCTIESSTTLMTXSTSADVC$0, 0);
            if (target == null)
            {
                target = (x05.x001.x024.isoStdIso20022TechXsdSese.SecuritiesSettlementTransactionStatusAdviceV05)get_store().add_element_user(SCTIESSTTLMTXSTSADVC$0);
            }
            target.set(sctiesSttlmTxStsAdvc);
        }
    }
    
    /**
     * Appends and returns a new empty "SctiesSttlmTxStsAdvc" element
     */
    public x05.x001.x024.isoStdIso20022TechXsdSese.SecuritiesSettlementTransactionStatusAdviceV05 addNewSctiesSttlmTxStsAdvc()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x024.isoStdIso20022TechXsdSese.SecuritiesSettlementTransactionStatusAdviceV05 target = null;
            target = (x05.x001.x024.isoStdIso20022TechXsdSese.SecuritiesSettlementTransactionStatusAdviceV05)get_store().add_element_user(SCTIESSTTLMTXSTSADVC$0);
            return target;
        }
    }
}
