/*
 * XML Type:  OtherParties19
 * Namespace: urn:iso:std:iso:20022:tech:xsd:sese.023.001.05
 * Java type: x05.x001.x023.isoStdIso20022TechXsdSese.OtherParties19
 *
 * Automatically generated - do not modify.
 */
package x05.x001.x023.isoStdIso20022TechXsdSese.impl;
/**
 * An XML OtherParties19(@urn:iso:std:iso:20022:tech:xsd:sese.023.001.05).
 *
 * This is a complex type.
 */
public class OtherParties19Impl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements x05.x001.x023.isoStdIso20022TechXsdSese.OtherParties19
{
    private static final long serialVersionUID = 1L;
    
    public OtherParties19Impl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName INVSTR$0 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:sese.023.001.05", "Invstr");
    private static final javax.xml.namespace.QName QLFDFRGNINTRMY$2 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:sese.023.001.05", "QlfdFrgnIntrmy");
    private static final javax.xml.namespace.QName STOCKXCHG$4 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:sese.023.001.05", "StockXchg");
    private static final javax.xml.namespace.QName TRADRGLTR$6 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:sese.023.001.05", "TradRgltr");
    private static final javax.xml.namespace.QName TRPTYAGT$8 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:sese.023.001.05", "TrptyAgt");
    private static final javax.xml.namespace.QName BRKR$10 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:sese.023.001.05", "Brkr");
    
    
    /**
     * Gets array of all "Invstr" elements
     */
    public x05.x001.x023.isoStdIso20022TechXsdSese.PartyIdentificationAndAccount81[] getInvstrArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(INVSTR$0, targetList);
            x05.x001.x023.isoStdIso20022TechXsdSese.PartyIdentificationAndAccount81[] result = new x05.x001.x023.isoStdIso20022TechXsdSese.PartyIdentificationAndAccount81[targetList.size()];
            targetList.toArray(result);
            return result;
        }
    }
    
    /**
     * Gets ith "Invstr" element
     */
    public x05.x001.x023.isoStdIso20022TechXsdSese.PartyIdentificationAndAccount81 getInvstrArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x023.isoStdIso20022TechXsdSese.PartyIdentificationAndAccount81 target = null;
            target = (x05.x001.x023.isoStdIso20022TechXsdSese.PartyIdentificationAndAccount81)get_store().find_element_user(INVSTR$0, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    /**
     * Returns number of "Invstr" element
     */
    public int sizeOfInvstrArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(INVSTR$0);
        }
    }
    
    /**
     * Sets array of all "Invstr" element
     */
    public void setInvstrArray(x05.x001.x023.isoStdIso20022TechXsdSese.PartyIdentificationAndAccount81[] invstrArray)
    {
        synchronized (monitor())
        {
            check_orphaned();
            arraySetterHelper(invstrArray, INVSTR$0);
        }
    }
    
    /**
     * Sets ith "Invstr" element
     */
    public void setInvstrArray(int i, x05.x001.x023.isoStdIso20022TechXsdSese.PartyIdentificationAndAccount81 invstr)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x023.isoStdIso20022TechXsdSese.PartyIdentificationAndAccount81 target = null;
            target = (x05.x001.x023.isoStdIso20022TechXsdSese.PartyIdentificationAndAccount81)get_store().find_element_user(INVSTR$0, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            target.set(invstr);
        }
    }
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "Invstr" element
     */
    public x05.x001.x023.isoStdIso20022TechXsdSese.PartyIdentificationAndAccount81 insertNewInvstr(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x023.isoStdIso20022TechXsdSese.PartyIdentificationAndAccount81 target = null;
            target = (x05.x001.x023.isoStdIso20022TechXsdSese.PartyIdentificationAndAccount81)get_store().insert_element_user(INVSTR$0, i);
            return target;
        }
    }
    
    /**
     * Appends and returns a new empty value (as xml) as the last "Invstr" element
     */
    public x05.x001.x023.isoStdIso20022TechXsdSese.PartyIdentificationAndAccount81 addNewInvstr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x023.isoStdIso20022TechXsdSese.PartyIdentificationAndAccount81 target = null;
            target = (x05.x001.x023.isoStdIso20022TechXsdSese.PartyIdentificationAndAccount81)get_store().add_element_user(INVSTR$0);
            return target;
        }
    }
    
    /**
     * Removes the ith "Invstr" element
     */
    public void removeInvstr(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(INVSTR$0, i);
        }
    }
    
    /**
     * Gets the "QlfdFrgnIntrmy" element
     */
    public x05.x001.x023.isoStdIso20022TechXsdSese.PartyIdentificationAndAccount41 getQlfdFrgnIntrmy()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x023.isoStdIso20022TechXsdSese.PartyIdentificationAndAccount41 target = null;
            target = (x05.x001.x023.isoStdIso20022TechXsdSese.PartyIdentificationAndAccount41)get_store().find_element_user(QLFDFRGNINTRMY$2, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "QlfdFrgnIntrmy" element
     */
    public boolean isSetQlfdFrgnIntrmy()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(QLFDFRGNINTRMY$2) != 0;
        }
    }
    
    /**
     * Sets the "QlfdFrgnIntrmy" element
     */
    public void setQlfdFrgnIntrmy(x05.x001.x023.isoStdIso20022TechXsdSese.PartyIdentificationAndAccount41 qlfdFrgnIntrmy)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x023.isoStdIso20022TechXsdSese.PartyIdentificationAndAccount41 target = null;
            target = (x05.x001.x023.isoStdIso20022TechXsdSese.PartyIdentificationAndAccount41)get_store().find_element_user(QLFDFRGNINTRMY$2, 0);
            if (target == null)
            {
                target = (x05.x001.x023.isoStdIso20022TechXsdSese.PartyIdentificationAndAccount41)get_store().add_element_user(QLFDFRGNINTRMY$2);
            }
            target.set(qlfdFrgnIntrmy);
        }
    }
    
    /**
     * Appends and returns a new empty "QlfdFrgnIntrmy" element
     */
    public x05.x001.x023.isoStdIso20022TechXsdSese.PartyIdentificationAndAccount41 addNewQlfdFrgnIntrmy()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x023.isoStdIso20022TechXsdSese.PartyIdentificationAndAccount41 target = null;
            target = (x05.x001.x023.isoStdIso20022TechXsdSese.PartyIdentificationAndAccount41)get_store().add_element_user(QLFDFRGNINTRMY$2);
            return target;
        }
    }
    
    /**
     * Unsets the "QlfdFrgnIntrmy" element
     */
    public void unsetQlfdFrgnIntrmy()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(QLFDFRGNINTRMY$2, 0);
        }
    }
    
    /**
     * Gets the "StockXchg" element
     */
    public x05.x001.x023.isoStdIso20022TechXsdSese.PartyIdentificationAndAccount86 getStockXchg()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x023.isoStdIso20022TechXsdSese.PartyIdentificationAndAccount86 target = null;
            target = (x05.x001.x023.isoStdIso20022TechXsdSese.PartyIdentificationAndAccount86)get_store().find_element_user(STOCKXCHG$4, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "StockXchg" element
     */
    public boolean isSetStockXchg()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(STOCKXCHG$4) != 0;
        }
    }
    
    /**
     * Sets the "StockXchg" element
     */
    public void setStockXchg(x05.x001.x023.isoStdIso20022TechXsdSese.PartyIdentificationAndAccount86 stockXchg)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x023.isoStdIso20022TechXsdSese.PartyIdentificationAndAccount86 target = null;
            target = (x05.x001.x023.isoStdIso20022TechXsdSese.PartyIdentificationAndAccount86)get_store().find_element_user(STOCKXCHG$4, 0);
            if (target == null)
            {
                target = (x05.x001.x023.isoStdIso20022TechXsdSese.PartyIdentificationAndAccount86)get_store().add_element_user(STOCKXCHG$4);
            }
            target.set(stockXchg);
        }
    }
    
    /**
     * Appends and returns a new empty "StockXchg" element
     */
    public x05.x001.x023.isoStdIso20022TechXsdSese.PartyIdentificationAndAccount86 addNewStockXchg()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x023.isoStdIso20022TechXsdSese.PartyIdentificationAndAccount86 target = null;
            target = (x05.x001.x023.isoStdIso20022TechXsdSese.PartyIdentificationAndAccount86)get_store().add_element_user(STOCKXCHG$4);
            return target;
        }
    }
    
    /**
     * Unsets the "StockXchg" element
     */
    public void unsetStockXchg()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(STOCKXCHG$4, 0);
        }
    }
    
    /**
     * Gets the "TradRgltr" element
     */
    public x05.x001.x023.isoStdIso20022TechXsdSese.PartyIdentificationAndAccount86 getTradRgltr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x023.isoStdIso20022TechXsdSese.PartyIdentificationAndAccount86 target = null;
            target = (x05.x001.x023.isoStdIso20022TechXsdSese.PartyIdentificationAndAccount86)get_store().find_element_user(TRADRGLTR$6, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "TradRgltr" element
     */
    public boolean isSetTradRgltr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(TRADRGLTR$6) != 0;
        }
    }
    
    /**
     * Sets the "TradRgltr" element
     */
    public void setTradRgltr(x05.x001.x023.isoStdIso20022TechXsdSese.PartyIdentificationAndAccount86 tradRgltr)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x023.isoStdIso20022TechXsdSese.PartyIdentificationAndAccount86 target = null;
            target = (x05.x001.x023.isoStdIso20022TechXsdSese.PartyIdentificationAndAccount86)get_store().find_element_user(TRADRGLTR$6, 0);
            if (target == null)
            {
                target = (x05.x001.x023.isoStdIso20022TechXsdSese.PartyIdentificationAndAccount86)get_store().add_element_user(TRADRGLTR$6);
            }
            target.set(tradRgltr);
        }
    }
    
    /**
     * Appends and returns a new empty "TradRgltr" element
     */
    public x05.x001.x023.isoStdIso20022TechXsdSese.PartyIdentificationAndAccount86 addNewTradRgltr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x023.isoStdIso20022TechXsdSese.PartyIdentificationAndAccount86 target = null;
            target = (x05.x001.x023.isoStdIso20022TechXsdSese.PartyIdentificationAndAccount86)get_store().add_element_user(TRADRGLTR$6);
            return target;
        }
    }
    
    /**
     * Unsets the "TradRgltr" element
     */
    public void unsetTradRgltr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(TRADRGLTR$6, 0);
        }
    }
    
    /**
     * Gets the "TrptyAgt" element
     */
    public x05.x001.x023.isoStdIso20022TechXsdSese.PartyIdentificationAndAccount41 getTrptyAgt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x023.isoStdIso20022TechXsdSese.PartyIdentificationAndAccount41 target = null;
            target = (x05.x001.x023.isoStdIso20022TechXsdSese.PartyIdentificationAndAccount41)get_store().find_element_user(TRPTYAGT$8, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "TrptyAgt" element
     */
    public boolean isSetTrptyAgt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(TRPTYAGT$8) != 0;
        }
    }
    
    /**
     * Sets the "TrptyAgt" element
     */
    public void setTrptyAgt(x05.x001.x023.isoStdIso20022TechXsdSese.PartyIdentificationAndAccount41 trptyAgt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x023.isoStdIso20022TechXsdSese.PartyIdentificationAndAccount41 target = null;
            target = (x05.x001.x023.isoStdIso20022TechXsdSese.PartyIdentificationAndAccount41)get_store().find_element_user(TRPTYAGT$8, 0);
            if (target == null)
            {
                target = (x05.x001.x023.isoStdIso20022TechXsdSese.PartyIdentificationAndAccount41)get_store().add_element_user(TRPTYAGT$8);
            }
            target.set(trptyAgt);
        }
    }
    
    /**
     * Appends and returns a new empty "TrptyAgt" element
     */
    public x05.x001.x023.isoStdIso20022TechXsdSese.PartyIdentificationAndAccount41 addNewTrptyAgt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x023.isoStdIso20022TechXsdSese.PartyIdentificationAndAccount41 target = null;
            target = (x05.x001.x023.isoStdIso20022TechXsdSese.PartyIdentificationAndAccount41)get_store().add_element_user(TRPTYAGT$8);
            return target;
        }
    }
    
    /**
     * Unsets the "TrptyAgt" element
     */
    public void unsetTrptyAgt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(TRPTYAGT$8, 0);
        }
    }
    
    /**
     * Gets the "Brkr" element
     */
    public x05.x001.x023.isoStdIso20022TechXsdSese.PartyIdentificationAndAccount41 getBrkr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x023.isoStdIso20022TechXsdSese.PartyIdentificationAndAccount41 target = null;
            target = (x05.x001.x023.isoStdIso20022TechXsdSese.PartyIdentificationAndAccount41)get_store().find_element_user(BRKR$10, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "Brkr" element
     */
    public boolean isSetBrkr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(BRKR$10) != 0;
        }
    }
    
    /**
     * Sets the "Brkr" element
     */
    public void setBrkr(x05.x001.x023.isoStdIso20022TechXsdSese.PartyIdentificationAndAccount41 brkr)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x023.isoStdIso20022TechXsdSese.PartyIdentificationAndAccount41 target = null;
            target = (x05.x001.x023.isoStdIso20022TechXsdSese.PartyIdentificationAndAccount41)get_store().find_element_user(BRKR$10, 0);
            if (target == null)
            {
                target = (x05.x001.x023.isoStdIso20022TechXsdSese.PartyIdentificationAndAccount41)get_store().add_element_user(BRKR$10);
            }
            target.set(brkr);
        }
    }
    
    /**
     * Appends and returns a new empty "Brkr" element
     */
    public x05.x001.x023.isoStdIso20022TechXsdSese.PartyIdentificationAndAccount41 addNewBrkr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x023.isoStdIso20022TechXsdSese.PartyIdentificationAndAccount41 target = null;
            target = (x05.x001.x023.isoStdIso20022TechXsdSese.PartyIdentificationAndAccount41)get_store().add_element_user(BRKR$10);
            return target;
        }
    }
    
    /**
     * Unsets the "Brkr" element
     */
    public void unsetBrkr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(BRKR$10, 0);
        }
    }
}
