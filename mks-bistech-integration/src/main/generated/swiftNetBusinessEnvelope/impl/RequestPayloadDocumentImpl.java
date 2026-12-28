/*
 * An XML document type.
 * Localname: RequestPayload
 * Namespace: SWIFTNetBusinessEnvelope
 * Java type: swiftNetBusinessEnvelope.RequestPayloadDocument
 *
 * Automatically generated - do not modify.
 */
package swiftNetBusinessEnvelope.impl;
/**
 * A document containing one RequestPayload(@SWIFTNetBusinessEnvelope) element.
 *
 * This is a complex type.
 */
public class RequestPayloadDocumentImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements swiftNetBusinessEnvelope.RequestPayloadDocument
{
    private static final long serialVersionUID = 1L;
    
    public RequestPayloadDocumentImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName REQUESTPAYLOAD$0 = 
        new javax.xml.namespace.QName("SWIFTNetBusinessEnvelope", "RequestPayload");
    
    
    /**
     * Gets the "RequestPayload" element
     */
    public swiftNetBusinessEnvelope.RequestPayloadType getRequestPayload()
    {
        synchronized (monitor())
        {
            check_orphaned();
            swiftNetBusinessEnvelope.RequestPayloadType target = null;
            target = (swiftNetBusinessEnvelope.RequestPayloadType)get_store().find_element_user(REQUESTPAYLOAD$0, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * Sets the "RequestPayload" element
     */
    public void setRequestPayload(swiftNetBusinessEnvelope.RequestPayloadType requestPayload)
    {
        synchronized (monitor())
        {
            check_orphaned();
            swiftNetBusinessEnvelope.RequestPayloadType target = null;
            target = (swiftNetBusinessEnvelope.RequestPayloadType)get_store().find_element_user(REQUESTPAYLOAD$0, 0);
            if (target == null)
            {
                target = (swiftNetBusinessEnvelope.RequestPayloadType)get_store().add_element_user(REQUESTPAYLOAD$0);
            }
            target.set(requestPayload);
        }
    }
    
    /**
     * Appends and returns a new empty "RequestPayload" element
     */
    public swiftNetBusinessEnvelope.RequestPayloadType addNewRequestPayload()
    {
        synchronized (monitor())
        {
            check_orphaned();
            swiftNetBusinessEnvelope.RequestPayloadType target = null;
            target = (swiftNetBusinessEnvelope.RequestPayloadType)get_store().add_element_user(REQUESTPAYLOAD$0);
            return target;
        }
    }
}
