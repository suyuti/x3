/*
 * XML Type:  OrderStatus
 * Namespace: http://ksp.mkk.com.tr/common/message/v0_005
 * Java type: tr.com.mkk.ksp.common.message.v0005.OrderStatus
 *
 * Automatically generated - do not modify.
 */
package tr.com.mkk.ksp.common.message.v0005.impl;
/**
 * An XML OrderStatus(@http://ksp.mkk.com.tr/common/message/v0_005).
 *
 * This is an atomic type that is a restriction of tr.com.mkk.ksp.common.message.v0005.OrderStatus.
 */
public class OrderStatusImpl extends org.apache.xmlbeans.impl.values.JavaStringHolderEx implements tr.com.mkk.ksp.common.message.v0005.OrderStatus
{
    private static final long serialVersionUID = 1L;
    
    public OrderStatusImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType, true);
    }
    
    protected OrderStatusImpl(org.apache.xmlbeans.SchemaType sType, boolean b)
    {
        super(sType, b);
    }
    
    private static final javax.xml.namespace.QName STATUSCODE$0 = 
        new javax.xml.namespace.QName("", "StatusCode");
    private static final javax.xml.namespace.QName ERRORCODE$2 = 
        new javax.xml.namespace.QName("", "ErrorCode");
    
    
    /**
     * Gets the "StatusCode" attribute
     */
    public java.lang.String getStatusCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_attribute_user(STATUSCODE$0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "StatusCode" attribute
     */
    public tr.com.mkk.ksp.common.message.v0005.OrderStatus.StatusCode xgetStatusCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.common.message.v0005.OrderStatus.StatusCode target = null;
            target = (tr.com.mkk.ksp.common.message.v0005.OrderStatus.StatusCode)get_store().find_attribute_user(STATUSCODE$0);
            return target;
        }
    }
    
    /**
     * Sets the "StatusCode" attribute
     */
    public void setStatusCode(java.lang.String statusCode)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_attribute_user(STATUSCODE$0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_attribute_user(STATUSCODE$0);
            }
            target.setStringValue(statusCode);
        }
    }
    
    /**
     * Sets (as xml) the "StatusCode" attribute
     */
    public void xsetStatusCode(tr.com.mkk.ksp.common.message.v0005.OrderStatus.StatusCode statusCode)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.common.message.v0005.OrderStatus.StatusCode target = null;
            target = (tr.com.mkk.ksp.common.message.v0005.OrderStatus.StatusCode)get_store().find_attribute_user(STATUSCODE$0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.common.message.v0005.OrderStatus.StatusCode)get_store().add_attribute_user(STATUSCODE$0);
            }
            target.set(statusCode);
        }
    }
    
    /**
     * Gets the "ErrorCode" attribute
     */
    public java.lang.String getErrorCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_attribute_user(ERRORCODE$2);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "ErrorCode" attribute
     */
    public tr.com.mkk.ksp.common.message.v0005.ErrorCode xgetErrorCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.common.message.v0005.ErrorCode target = null;
            target = (tr.com.mkk.ksp.common.message.v0005.ErrorCode)get_store().find_attribute_user(ERRORCODE$2);
            return target;
        }
    }
    
    /**
     * True if has "ErrorCode" attribute
     */
    public boolean isSetErrorCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().find_attribute_user(ERRORCODE$2) != null;
        }
    }
    
    /**
     * Sets the "ErrorCode" attribute
     */
    public void setErrorCode(java.lang.String errorCode)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_attribute_user(ERRORCODE$2);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_attribute_user(ERRORCODE$2);
            }
            target.setStringValue(errorCode);
        }
    }
    
    /**
     * Sets (as xml) the "ErrorCode" attribute
     */
    public void xsetErrorCode(tr.com.mkk.ksp.common.message.v0005.ErrorCode errorCode)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.common.message.v0005.ErrorCode target = null;
            target = (tr.com.mkk.ksp.common.message.v0005.ErrorCode)get_store().find_attribute_user(ERRORCODE$2);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.common.message.v0005.ErrorCode)get_store().add_attribute_user(ERRORCODE$2);
            }
            target.set(errorCode);
        }
    }
    
    /**
     * Unsets the "ErrorCode" attribute
     */
    public void unsetErrorCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_attribute(ERRORCODE$2);
        }
    }
    /**
     * An XML StatusCode(@).
     *
     * This is an atomic type that is a restriction of tr.com.mkk.ksp.common.message.v0005.OrderStatus$StatusCode.
     */
    public static class StatusCodeImpl extends org.apache.xmlbeans.impl.values.JavaStringHolderEx implements tr.com.mkk.ksp.common.message.v0005.OrderStatus.StatusCode
    {
        private static final long serialVersionUID = 1L;
        
        public StatusCodeImpl(org.apache.xmlbeans.SchemaType sType)
        {
            super(sType, false);
        }
        
        protected StatusCodeImpl(org.apache.xmlbeans.SchemaType sType, boolean b)
        {
            super(sType, b);
        }
    }
}
