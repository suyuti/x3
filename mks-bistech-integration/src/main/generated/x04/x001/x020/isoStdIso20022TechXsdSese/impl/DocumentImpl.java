/*
 * XML Type:  Document
 * Namespace: urn:iso:std:iso:20022:tech:xsd:sese.020.001.04
 * Java type: x04.x001.x020.isoStdIso20022TechXsdSese.Document
 *
 * Automatically generated - do not modify.
 */
package x04.x001.x020.isoStdIso20022TechXsdSese.impl;
/**
 * An XML Document(@urn:iso:std:iso:20022:tech:xsd:sese.020.001.04).
 *
 * This is a complex type.
 */
public class DocumentImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements x04.x001.x020.isoStdIso20022TechXsdSese.Document
{
    private static final long serialVersionUID = 1L;
    
    public DocumentImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName SCTIESTXCXLREQ$0 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:sese.020.001.04", "SctiesTxCxlReq");
    
    
    /**
     * Gets the "SctiesTxCxlReq" element
     */
    public x04.x001.x020.isoStdIso20022TechXsdSese.SecuritiesTransactionCancellationRequestV04 getSctiesTxCxlReq()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x04.x001.x020.isoStdIso20022TechXsdSese.SecuritiesTransactionCancellationRequestV04 target = null;
            target = (x04.x001.x020.isoStdIso20022TechXsdSese.SecuritiesTransactionCancellationRequestV04)get_store().find_element_user(SCTIESTXCXLREQ$0, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * Sets the "SctiesTxCxlReq" element
     */
    public void setSctiesTxCxlReq(x04.x001.x020.isoStdIso20022TechXsdSese.SecuritiesTransactionCancellationRequestV04 sctiesTxCxlReq)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x04.x001.x020.isoStdIso20022TechXsdSese.SecuritiesTransactionCancellationRequestV04 target = null;
            target = (x04.x001.x020.isoStdIso20022TechXsdSese.SecuritiesTransactionCancellationRequestV04)get_store().find_element_user(SCTIESTXCXLREQ$0, 0);
            if (target == null)
            {
                target = (x04.x001.x020.isoStdIso20022TechXsdSese.SecuritiesTransactionCancellationRequestV04)get_store().add_element_user(SCTIESTXCXLREQ$0);
            }
            target.set(sctiesTxCxlReq);
        }
    }
    
    /**
     * Appends and returns a new empty "SctiesTxCxlReq" element
     */
    public x04.x001.x020.isoStdIso20022TechXsdSese.SecuritiesTransactionCancellationRequestV04 addNewSctiesTxCxlReq()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x04.x001.x020.isoStdIso20022TechXsdSese.SecuritiesTransactionCancellationRequestV04 target = null;
            target = (x04.x001.x020.isoStdIso20022TechXsdSese.SecuritiesTransactionCancellationRequestV04)get_store().add_element_user(SCTIESTXCXLREQ$0);
            return target;
        }
    }
}
