/*
 * XML Type:  IndicativeOrMarketPrice4Choice
 * Namespace: http://ksp.mkk.com.tr/rightusing/message/rightusing/MT565/NEWMSG
 * Java type: tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.IndicativeOrMarketPrice4Choice
 *
 * Automatically generated - do not modify.
 */
package tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.impl;
/**
 * An XML IndicativeOrMarketPrice4Choice(@http://ksp.mkk.com.tr/rightusing/message/rightusing/MT565/NEWMSG).
 *
 * This is a complex type.
 */
public class IndicativeOrMarketPrice4ChoiceImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.IndicativeOrMarketPrice4Choice
{
    private static final long serialVersionUID = 1L;
    
    public IndicativeOrMarketPrice4ChoiceImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName INDCTVPRIC$0 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/rightusing/message/rightusing/MT565/NEWMSG", "IndctvPric");
    private static final javax.xml.namespace.QName MKTPRIC$2 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/rightusing/message/rightusing/MT565/NEWMSG", "MktPric");
    
    
    /**
     * Gets the "IndctvPric" element
     */
    public tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.PriceFormat17Choice getIndctvPric()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.PriceFormat17Choice target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.PriceFormat17Choice)get_store().find_element_user(INDCTVPRIC$0, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "IndctvPric" element
     */
    public boolean isSetIndctvPric()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(INDCTVPRIC$0) != 0;
        }
    }
    
    /**
     * Sets the "IndctvPric" element
     */
    public void setIndctvPric(tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.PriceFormat17Choice indctvPric)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.PriceFormat17Choice target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.PriceFormat17Choice)get_store().find_element_user(INDCTVPRIC$0, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.PriceFormat17Choice)get_store().add_element_user(INDCTVPRIC$0);
            }
            target.set(indctvPric);
        }
    }
    
    /**
     * Appends and returns a new empty "IndctvPric" element
     */
    public tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.PriceFormat17Choice addNewIndctvPric()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.PriceFormat17Choice target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.PriceFormat17Choice)get_store().add_element_user(INDCTVPRIC$0);
            return target;
        }
    }
    
    /**
     * Unsets the "IndctvPric" element
     */
    public void unsetIndctvPric()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(INDCTVPRIC$0, 0);
        }
    }
    
    /**
     * Gets the "MktPric" element
     */
    public tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.PriceFormat17Choice getMktPric()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.PriceFormat17Choice target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.PriceFormat17Choice)get_store().find_element_user(MKTPRIC$2, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "MktPric" element
     */
    public boolean isSetMktPric()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(MKTPRIC$2) != 0;
        }
    }
    
    /**
     * Sets the "MktPric" element
     */
    public void setMktPric(tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.PriceFormat17Choice mktPric)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.PriceFormat17Choice target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.PriceFormat17Choice)get_store().find_element_user(MKTPRIC$2, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.PriceFormat17Choice)get_store().add_element_user(MKTPRIC$2);
            }
            target.set(mktPric);
        }
    }
    
    /**
     * Appends and returns a new empty "MktPric" element
     */
    public tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.PriceFormat17Choice addNewMktPric()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.PriceFormat17Choice target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.PriceFormat17Choice)get_store().add_element_user(MKTPRIC$2);
            return target;
        }
    }
    
    /**
     * Unsets the "MktPric" element
     */
    public void unsetMktPric()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(MKTPRIC$2, 0);
        }
    }
}
