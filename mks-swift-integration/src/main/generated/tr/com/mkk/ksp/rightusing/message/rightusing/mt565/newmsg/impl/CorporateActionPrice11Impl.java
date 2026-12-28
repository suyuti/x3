/*
 * XML Type:  CorporateActionPrice11
 * Namespace: http://ksp.mkk.com.tr/rightusing/message/rightusing/MT565/NEWMSG
 * Java type: tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CorporateActionPrice11
 *
 * Automatically generated - do not modify.
 */
package tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.impl;
/**
 * An XML CorporateActionPrice11(@http://ksp.mkk.com.tr/rightusing/message/rightusing/MT565/NEWMSG).
 *
 * This is a complex type.
 */
public class CorporateActionPrice11Impl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CorporateActionPrice11
{
    private static final long serialVersionUID = 1L;
    
    public CorporateActionPrice11Impl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName INDCTVORMKTPRIC$0 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/rightusing/message/rightusing/MT565/NEWMSG", "IndctvOrMktPric");
    private static final javax.xml.namespace.QName EXRCPRIC$2 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/rightusing/message/rightusing/MT565/NEWMSG", "ExrcPric");
    private static final javax.xml.namespace.QName ISSEPRIC$4 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/rightusing/message/rightusing/MT565/NEWMSG", "IssePric");
    private static final javax.xml.namespace.QName GNCCSHPRICRCVDPERPDCT$6 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/rightusing/message/rightusing/MT565/NEWMSG", "GncCshPricRcvdPerPdct");
    private static final javax.xml.namespace.QName GNCCSHPRICPDPERPDCT$8 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/rightusing/message/rightusing/MT565/NEWMSG", "GncCshPricPdPerPdct");
    
    
    /**
     * Gets the "IndctvOrMktPric" element
     */
    public tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.IndicativeOrMarketPrice4Choice getIndctvOrMktPric()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.IndicativeOrMarketPrice4Choice target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.IndicativeOrMarketPrice4Choice)get_store().find_element_user(INDCTVORMKTPRIC$0, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "IndctvOrMktPric" element
     */
    public boolean isSetIndctvOrMktPric()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(INDCTVORMKTPRIC$0) != 0;
        }
    }
    
    /**
     * Sets the "IndctvOrMktPric" element
     */
    public void setIndctvOrMktPric(tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.IndicativeOrMarketPrice4Choice indctvOrMktPric)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.IndicativeOrMarketPrice4Choice target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.IndicativeOrMarketPrice4Choice)get_store().find_element_user(INDCTVORMKTPRIC$0, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.IndicativeOrMarketPrice4Choice)get_store().add_element_user(INDCTVORMKTPRIC$0);
            }
            target.set(indctvOrMktPric);
        }
    }
    
    /**
     * Appends and returns a new empty "IndctvOrMktPric" element
     */
    public tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.IndicativeOrMarketPrice4Choice addNewIndctvOrMktPric()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.IndicativeOrMarketPrice4Choice target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.IndicativeOrMarketPrice4Choice)get_store().add_element_user(INDCTVORMKTPRIC$0);
            return target;
        }
    }
    
    /**
     * Unsets the "IndctvOrMktPric" element
     */
    public void unsetIndctvOrMktPric()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(INDCTVORMKTPRIC$0, 0);
        }
    }
    
    /**
     * Gets the "ExrcPric" element
     */
    public tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.PriceFormat17Choice getExrcPric()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.PriceFormat17Choice target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.PriceFormat17Choice)get_store().find_element_user(EXRCPRIC$2, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "ExrcPric" element
     */
    public boolean isSetExrcPric()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(EXRCPRIC$2) != 0;
        }
    }
    
    /**
     * Sets the "ExrcPric" element
     */
    public void setExrcPric(tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.PriceFormat17Choice exrcPric)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.PriceFormat17Choice target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.PriceFormat17Choice)get_store().find_element_user(EXRCPRIC$2, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.PriceFormat17Choice)get_store().add_element_user(EXRCPRIC$2);
            }
            target.set(exrcPric);
        }
    }
    
    /**
     * Appends and returns a new empty "ExrcPric" element
     */
    public tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.PriceFormat17Choice addNewExrcPric()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.PriceFormat17Choice target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.PriceFormat17Choice)get_store().add_element_user(EXRCPRIC$2);
            return target;
        }
    }
    
    /**
     * Unsets the "ExrcPric" element
     */
    public void unsetExrcPric()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(EXRCPRIC$2, 0);
        }
    }
    
    /**
     * Gets the "IssePric" element
     */
    public tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.PriceFormat17Choice getIssePric()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.PriceFormat17Choice target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.PriceFormat17Choice)get_store().find_element_user(ISSEPRIC$4, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "IssePric" element
     */
    public boolean isSetIssePric()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(ISSEPRIC$4) != 0;
        }
    }
    
    /**
     * Sets the "IssePric" element
     */
    public void setIssePric(tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.PriceFormat17Choice issePric)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.PriceFormat17Choice target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.PriceFormat17Choice)get_store().find_element_user(ISSEPRIC$4, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.PriceFormat17Choice)get_store().add_element_user(ISSEPRIC$4);
            }
            target.set(issePric);
        }
    }
    
    /**
     * Appends and returns a new empty "IssePric" element
     */
    public tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.PriceFormat17Choice addNewIssePric()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.PriceFormat17Choice target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.PriceFormat17Choice)get_store().add_element_user(ISSEPRIC$4);
            return target;
        }
    }
    
    /**
     * Unsets the "IssePric" element
     */
    public void unsetIssePric()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(ISSEPRIC$4, 0);
        }
    }
    
    /**
     * Gets the "GncCshPricRcvdPerPdct" element
     */
    public tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.PriceFormat18Choice getGncCshPricRcvdPerPdct()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.PriceFormat18Choice target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.PriceFormat18Choice)get_store().find_element_user(GNCCSHPRICRCVDPERPDCT$6, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "GncCshPricRcvdPerPdct" element
     */
    public boolean isSetGncCshPricRcvdPerPdct()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(GNCCSHPRICRCVDPERPDCT$6) != 0;
        }
    }
    
    /**
     * Sets the "GncCshPricRcvdPerPdct" element
     */
    public void setGncCshPricRcvdPerPdct(tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.PriceFormat18Choice gncCshPricRcvdPerPdct)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.PriceFormat18Choice target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.PriceFormat18Choice)get_store().find_element_user(GNCCSHPRICRCVDPERPDCT$6, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.PriceFormat18Choice)get_store().add_element_user(GNCCSHPRICRCVDPERPDCT$6);
            }
            target.set(gncCshPricRcvdPerPdct);
        }
    }
    
    /**
     * Appends and returns a new empty "GncCshPricRcvdPerPdct" element
     */
    public tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.PriceFormat18Choice addNewGncCshPricRcvdPerPdct()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.PriceFormat18Choice target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.PriceFormat18Choice)get_store().add_element_user(GNCCSHPRICRCVDPERPDCT$6);
            return target;
        }
    }
    
    /**
     * Unsets the "GncCshPricRcvdPerPdct" element
     */
    public void unsetGncCshPricRcvdPerPdct()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(GNCCSHPRICRCVDPERPDCT$6, 0);
        }
    }
    
    /**
     * Gets the "GncCshPricPdPerPdct" element
     */
    public tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.PriceFormat17Choice getGncCshPricPdPerPdct()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.PriceFormat17Choice target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.PriceFormat17Choice)get_store().find_element_user(GNCCSHPRICPDPERPDCT$8, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "GncCshPricPdPerPdct" element
     */
    public boolean isSetGncCshPricPdPerPdct()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(GNCCSHPRICPDPERPDCT$8) != 0;
        }
    }
    
    /**
     * Sets the "GncCshPricPdPerPdct" element
     */
    public void setGncCshPricPdPerPdct(tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.PriceFormat17Choice gncCshPricPdPerPdct)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.PriceFormat17Choice target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.PriceFormat17Choice)get_store().find_element_user(GNCCSHPRICPDPERPDCT$8, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.PriceFormat17Choice)get_store().add_element_user(GNCCSHPRICPDPERPDCT$8);
            }
            target.set(gncCshPricPdPerPdct);
        }
    }
    
    /**
     * Appends and returns a new empty "GncCshPricPdPerPdct" element
     */
    public tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.PriceFormat17Choice addNewGncCshPricPdPerPdct()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.PriceFormat17Choice target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.PriceFormat17Choice)get_store().add_element_user(GNCCSHPRICPDPERPDCT$8);
            return target;
        }
    }
    
    /**
     * Unsets the "GncCshPricPdPerPdct" element
     */
    public void unsetGncCshPricPdPerPdct()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(GNCCSHPRICPDPERPDCT$8, 0);
        }
    }
}
