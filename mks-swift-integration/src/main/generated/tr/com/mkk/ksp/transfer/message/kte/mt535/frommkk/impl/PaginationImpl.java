/*
 * XML Type:  Pagination
 * Namespace: http://ksp.mkk.com.tr/transfer/message/KTE/MT535/FROMMKK
 * Java type: tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.Pagination
 *
 * Automatically generated - do not modify.
 */
package tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.impl;
/**
 * An XML Pagination(@http://ksp.mkk.com.tr/transfer/message/KTE/MT535/FROMMKK).
 *
 * This is a complex type.
 */
public class PaginationImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.Pagination
{
    private static final long serialVersionUID = 1L;
    
    public PaginationImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName PGNB$0 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT535/FROMMKK", "PgNb");
    private static final javax.xml.namespace.QName LASTPGIND$2 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT535/FROMMKK", "LastPgInd");
    
    
    /**
     * Gets the "PgNb" element
     */
    public java.lang.String getPgNb()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PGNB$0, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "PgNb" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.Max5NumericText xgetPgNb()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.Max5NumericText target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.Max5NumericText)get_store().find_element_user(PGNB$0, 0);
            return target;
        }
    }
    
    /**
     * Sets the "PgNb" element
     */
    public void setPgNb(java.lang.String pgNb)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PGNB$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(PGNB$0);
            }
            target.setStringValue(pgNb);
        }
    }
    
    /**
     * Sets (as xml) the "PgNb" element
     */
    public void xsetPgNb(tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.Max5NumericText pgNb)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.Max5NumericText target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.Max5NumericText)get_store().find_element_user(PGNB$0, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.Max5NumericText)get_store().add_element_user(PGNB$0);
            }
            target.set(pgNb);
        }
    }
    
    /**
     * Gets the "LastPgInd" element
     */
    public boolean getLastPgInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(LASTPGIND$2, 0);
            if (target == null)
            {
                return false;
            }
            return target.getBooleanValue();
        }
    }
    
    /**
     * Gets (as xml) the "LastPgInd" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.YesNoIndicator xgetLastPgInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.YesNoIndicator target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.YesNoIndicator)get_store().find_element_user(LASTPGIND$2, 0);
            return target;
        }
    }
    
    /**
     * Sets the "LastPgInd" element
     */
    public void setLastPgInd(boolean lastPgInd)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(LASTPGIND$2, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(LASTPGIND$2);
            }
            target.setBooleanValue(lastPgInd);
        }
    }
    
    /**
     * Sets (as xml) the "LastPgInd" element
     */
    public void xsetLastPgInd(tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.YesNoIndicator lastPgInd)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.YesNoIndicator target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.YesNoIndicator)get_store().find_element_user(LASTPGIND$2, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.YesNoIndicator)get_store().add_element_user(LASTPGIND$2);
            }
            target.set(lastPgInd);
        }
    }
}
