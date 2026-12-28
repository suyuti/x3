/*
 * XML Type:  Document
 * Namespace: urn:iso:std:iso:20022:tech:xsd:sese.027.001.03
 * Java type: x03.x001.x027.isoStdIso20022TechXsdSese.Document
 *
 * Automatically generated - do not modify.
 */
package x03.x001.x027.isoStdIso20022TechXsdSese.impl;
/**
 * An XML Document(@urn:iso:std:iso:20022:tech:xsd:sese.027.001.03).
 *
 * This is a complex type.
 */
public class DocumentImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements x03.x001.x027.isoStdIso20022TechXsdSese.Document
{
    private static final long serialVersionUID = 1L;
    
    public DocumentImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName SCTIESTXCXLREQSTSADVC$0 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:sese.027.001.03", "SctiesTxCxlReqStsAdvc");
    
    
    /**
     * Gets the "SctiesTxCxlReqStsAdvc" element
     */
    public x03.x001.x027.isoStdIso20022TechXsdSese.SecuritiesTransactionCancellationRequestStatusAdviceV03 getSctiesTxCxlReqStsAdvc()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x03.x001.x027.isoStdIso20022TechXsdSese.SecuritiesTransactionCancellationRequestStatusAdviceV03 target = null;
            target = (x03.x001.x027.isoStdIso20022TechXsdSese.SecuritiesTransactionCancellationRequestStatusAdviceV03)get_store().find_element_user(SCTIESTXCXLREQSTSADVC$0, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * Sets the "SctiesTxCxlReqStsAdvc" element
     */
    public void setSctiesTxCxlReqStsAdvc(x03.x001.x027.isoStdIso20022TechXsdSese.SecuritiesTransactionCancellationRequestStatusAdviceV03 sctiesTxCxlReqStsAdvc)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x03.x001.x027.isoStdIso20022TechXsdSese.SecuritiesTransactionCancellationRequestStatusAdviceV03 target = null;
            target = (x03.x001.x027.isoStdIso20022TechXsdSese.SecuritiesTransactionCancellationRequestStatusAdviceV03)get_store().find_element_user(SCTIESTXCXLREQSTSADVC$0, 0);
            if (target == null)
            {
                target = (x03.x001.x027.isoStdIso20022TechXsdSese.SecuritiesTransactionCancellationRequestStatusAdviceV03)get_store().add_element_user(SCTIESTXCXLREQSTSADVC$0);
            }
            target.set(sctiesTxCxlReqStsAdvc);
        }
    }
    
    /**
     * Appends and returns a new empty "SctiesTxCxlReqStsAdvc" element
     */
    public x03.x001.x027.isoStdIso20022TechXsdSese.SecuritiesTransactionCancellationRequestStatusAdviceV03 addNewSctiesTxCxlReqStsAdvc()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x03.x001.x027.isoStdIso20022TechXsdSese.SecuritiesTransactionCancellationRequestStatusAdviceV03 target = null;
            target = (x03.x001.x027.isoStdIso20022TechXsdSese.SecuritiesTransactionCancellationRequestStatusAdviceV03)get_store().add_element_user(SCTIESTXCXLREQSTSADVC$0);
            return target;
        }
    }
}
