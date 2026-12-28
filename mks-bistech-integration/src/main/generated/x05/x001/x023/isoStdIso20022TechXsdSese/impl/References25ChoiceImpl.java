/*
 * XML Type:  References25Choice
 * Namespace: urn:iso:std:iso:20022:tech:xsd:sese.023.001.05
 * Java type: x05.x001.x023.isoStdIso20022TechXsdSese.References25Choice
 *
 * Automatically generated - do not modify.
 */
package x05.x001.x023.isoStdIso20022TechXsdSese.impl;
/**
 * An XML References25Choice(@urn:iso:std:iso:20022:tech:xsd:sese.023.001.05).
 *
 * This is a complex type.
 */
public class References25ChoiceImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements x05.x001.x023.isoStdIso20022TechXsdSese.References25Choice
{
    private static final long serialVersionUID = 1L;
    
    public References25ChoiceImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName SCTIESSTTLMTXID$0 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:sese.023.001.05", "SctiesSttlmTxId");
    private static final javax.xml.namespace.QName INTRAPOSMVMNTID$2 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:sese.023.001.05", "IntraPosMvmntId");
    private static final javax.xml.namespace.QName INTRABALMVMNTID$4 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:sese.023.001.05", "IntraBalMvmntId");
    private static final javax.xml.namespace.QName ACCTSVCRTXID$6 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:sese.023.001.05", "AcctSvcrTxId");
    private static final javax.xml.namespace.QName MKTINFRSTRCTRTXID$8 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:sese.023.001.05", "MktInfrstrctrTxId");
    private static final javax.xml.namespace.QName POOLID$10 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:sese.023.001.05", "PoolId");
    private static final javax.xml.namespace.QName OTHRTXID$12 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:sese.023.001.05", "OthrTxId");
    
    
    /**
     * Gets the "SctiesSttlmTxId" element
     */
    public java.lang.String getSctiesSttlmTxId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SCTIESSTTLMTXID$0, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "SctiesSttlmTxId" element
     */
    public x05.x001.x023.isoStdIso20022TechXsdSese.Max35Text xgetSctiesSttlmTxId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x023.isoStdIso20022TechXsdSese.Max35Text target = null;
            target = (x05.x001.x023.isoStdIso20022TechXsdSese.Max35Text)get_store().find_element_user(SCTIESSTTLMTXID$0, 0);
            return target;
        }
    }
    
    /**
     * True if has "SctiesSttlmTxId" element
     */
    public boolean isSetSctiesSttlmTxId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(SCTIESSTTLMTXID$0) != 0;
        }
    }
    
    /**
     * Sets the "SctiesSttlmTxId" element
     */
    public void setSctiesSttlmTxId(java.lang.String sctiesSttlmTxId)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SCTIESSTTLMTXID$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(SCTIESSTTLMTXID$0);
            }
            target.setStringValue(sctiesSttlmTxId);
        }
    }
    
    /**
     * Sets (as xml) the "SctiesSttlmTxId" element
     */
    public void xsetSctiesSttlmTxId(x05.x001.x023.isoStdIso20022TechXsdSese.Max35Text sctiesSttlmTxId)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x023.isoStdIso20022TechXsdSese.Max35Text target = null;
            target = (x05.x001.x023.isoStdIso20022TechXsdSese.Max35Text)get_store().find_element_user(SCTIESSTTLMTXID$0, 0);
            if (target == null)
            {
                target = (x05.x001.x023.isoStdIso20022TechXsdSese.Max35Text)get_store().add_element_user(SCTIESSTTLMTXID$0);
            }
            target.set(sctiesSttlmTxId);
        }
    }
    
    /**
     * Unsets the "SctiesSttlmTxId" element
     */
    public void unsetSctiesSttlmTxId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(SCTIESSTTLMTXID$0, 0);
        }
    }
    
    /**
     * Gets the "IntraPosMvmntId" element
     */
    public java.lang.String getIntraPosMvmntId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(INTRAPOSMVMNTID$2, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "IntraPosMvmntId" element
     */
    public x05.x001.x023.isoStdIso20022TechXsdSese.Max35Text xgetIntraPosMvmntId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x023.isoStdIso20022TechXsdSese.Max35Text target = null;
            target = (x05.x001.x023.isoStdIso20022TechXsdSese.Max35Text)get_store().find_element_user(INTRAPOSMVMNTID$2, 0);
            return target;
        }
    }
    
    /**
     * True if has "IntraPosMvmntId" element
     */
    public boolean isSetIntraPosMvmntId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(INTRAPOSMVMNTID$2) != 0;
        }
    }
    
    /**
     * Sets the "IntraPosMvmntId" element
     */
    public void setIntraPosMvmntId(java.lang.String intraPosMvmntId)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(INTRAPOSMVMNTID$2, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(INTRAPOSMVMNTID$2);
            }
            target.setStringValue(intraPosMvmntId);
        }
    }
    
    /**
     * Sets (as xml) the "IntraPosMvmntId" element
     */
    public void xsetIntraPosMvmntId(x05.x001.x023.isoStdIso20022TechXsdSese.Max35Text intraPosMvmntId)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x023.isoStdIso20022TechXsdSese.Max35Text target = null;
            target = (x05.x001.x023.isoStdIso20022TechXsdSese.Max35Text)get_store().find_element_user(INTRAPOSMVMNTID$2, 0);
            if (target == null)
            {
                target = (x05.x001.x023.isoStdIso20022TechXsdSese.Max35Text)get_store().add_element_user(INTRAPOSMVMNTID$2);
            }
            target.set(intraPosMvmntId);
        }
    }
    
    /**
     * Unsets the "IntraPosMvmntId" element
     */
    public void unsetIntraPosMvmntId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(INTRAPOSMVMNTID$2, 0);
        }
    }
    
    /**
     * Gets the "IntraBalMvmntId" element
     */
    public java.lang.String getIntraBalMvmntId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(INTRABALMVMNTID$4, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "IntraBalMvmntId" element
     */
    public x05.x001.x023.isoStdIso20022TechXsdSese.Max35Text xgetIntraBalMvmntId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x023.isoStdIso20022TechXsdSese.Max35Text target = null;
            target = (x05.x001.x023.isoStdIso20022TechXsdSese.Max35Text)get_store().find_element_user(INTRABALMVMNTID$4, 0);
            return target;
        }
    }
    
    /**
     * True if has "IntraBalMvmntId" element
     */
    public boolean isSetIntraBalMvmntId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(INTRABALMVMNTID$4) != 0;
        }
    }
    
    /**
     * Sets the "IntraBalMvmntId" element
     */
    public void setIntraBalMvmntId(java.lang.String intraBalMvmntId)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(INTRABALMVMNTID$4, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(INTRABALMVMNTID$4);
            }
            target.setStringValue(intraBalMvmntId);
        }
    }
    
    /**
     * Sets (as xml) the "IntraBalMvmntId" element
     */
    public void xsetIntraBalMvmntId(x05.x001.x023.isoStdIso20022TechXsdSese.Max35Text intraBalMvmntId)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x023.isoStdIso20022TechXsdSese.Max35Text target = null;
            target = (x05.x001.x023.isoStdIso20022TechXsdSese.Max35Text)get_store().find_element_user(INTRABALMVMNTID$4, 0);
            if (target == null)
            {
                target = (x05.x001.x023.isoStdIso20022TechXsdSese.Max35Text)get_store().add_element_user(INTRABALMVMNTID$4);
            }
            target.set(intraBalMvmntId);
        }
    }
    
    /**
     * Unsets the "IntraBalMvmntId" element
     */
    public void unsetIntraBalMvmntId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(INTRABALMVMNTID$4, 0);
        }
    }
    
    /**
     * Gets the "AcctSvcrTxId" element
     */
    public java.lang.String getAcctSvcrTxId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ACCTSVCRTXID$6, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "AcctSvcrTxId" element
     */
    public x05.x001.x023.isoStdIso20022TechXsdSese.Max35Text xgetAcctSvcrTxId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x023.isoStdIso20022TechXsdSese.Max35Text target = null;
            target = (x05.x001.x023.isoStdIso20022TechXsdSese.Max35Text)get_store().find_element_user(ACCTSVCRTXID$6, 0);
            return target;
        }
    }
    
    /**
     * True if has "AcctSvcrTxId" element
     */
    public boolean isSetAcctSvcrTxId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(ACCTSVCRTXID$6) != 0;
        }
    }
    
    /**
     * Sets the "AcctSvcrTxId" element
     */
    public void setAcctSvcrTxId(java.lang.String acctSvcrTxId)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ACCTSVCRTXID$6, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ACCTSVCRTXID$6);
            }
            target.setStringValue(acctSvcrTxId);
        }
    }
    
    /**
     * Sets (as xml) the "AcctSvcrTxId" element
     */
    public void xsetAcctSvcrTxId(x05.x001.x023.isoStdIso20022TechXsdSese.Max35Text acctSvcrTxId)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x023.isoStdIso20022TechXsdSese.Max35Text target = null;
            target = (x05.x001.x023.isoStdIso20022TechXsdSese.Max35Text)get_store().find_element_user(ACCTSVCRTXID$6, 0);
            if (target == null)
            {
                target = (x05.x001.x023.isoStdIso20022TechXsdSese.Max35Text)get_store().add_element_user(ACCTSVCRTXID$6);
            }
            target.set(acctSvcrTxId);
        }
    }
    
    /**
     * Unsets the "AcctSvcrTxId" element
     */
    public void unsetAcctSvcrTxId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(ACCTSVCRTXID$6, 0);
        }
    }
    
    /**
     * Gets the "MktInfrstrctrTxId" element
     */
    public java.lang.String getMktInfrstrctrTxId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MKTINFRSTRCTRTXID$8, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "MktInfrstrctrTxId" element
     */
    public x05.x001.x023.isoStdIso20022TechXsdSese.Max35Text xgetMktInfrstrctrTxId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x023.isoStdIso20022TechXsdSese.Max35Text target = null;
            target = (x05.x001.x023.isoStdIso20022TechXsdSese.Max35Text)get_store().find_element_user(MKTINFRSTRCTRTXID$8, 0);
            return target;
        }
    }
    
    /**
     * True if has "MktInfrstrctrTxId" element
     */
    public boolean isSetMktInfrstrctrTxId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(MKTINFRSTRCTRTXID$8) != 0;
        }
    }
    
    /**
     * Sets the "MktInfrstrctrTxId" element
     */
    public void setMktInfrstrctrTxId(java.lang.String mktInfrstrctrTxId)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MKTINFRSTRCTRTXID$8, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(MKTINFRSTRCTRTXID$8);
            }
            target.setStringValue(mktInfrstrctrTxId);
        }
    }
    
    /**
     * Sets (as xml) the "MktInfrstrctrTxId" element
     */
    public void xsetMktInfrstrctrTxId(x05.x001.x023.isoStdIso20022TechXsdSese.Max35Text mktInfrstrctrTxId)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x023.isoStdIso20022TechXsdSese.Max35Text target = null;
            target = (x05.x001.x023.isoStdIso20022TechXsdSese.Max35Text)get_store().find_element_user(MKTINFRSTRCTRTXID$8, 0);
            if (target == null)
            {
                target = (x05.x001.x023.isoStdIso20022TechXsdSese.Max35Text)get_store().add_element_user(MKTINFRSTRCTRTXID$8);
            }
            target.set(mktInfrstrctrTxId);
        }
    }
    
    /**
     * Unsets the "MktInfrstrctrTxId" element
     */
    public void unsetMktInfrstrctrTxId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(MKTINFRSTRCTRTXID$8, 0);
        }
    }
    
    /**
     * Gets the "PoolId" element
     */
    public java.lang.String getPoolId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(POOLID$10, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "PoolId" element
     */
    public x05.x001.x023.isoStdIso20022TechXsdSese.Max35Text xgetPoolId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x023.isoStdIso20022TechXsdSese.Max35Text target = null;
            target = (x05.x001.x023.isoStdIso20022TechXsdSese.Max35Text)get_store().find_element_user(POOLID$10, 0);
            return target;
        }
    }
    
    /**
     * True if has "PoolId" element
     */
    public boolean isSetPoolId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(POOLID$10) != 0;
        }
    }
    
    /**
     * Sets the "PoolId" element
     */
    public void setPoolId(java.lang.String poolId)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(POOLID$10, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(POOLID$10);
            }
            target.setStringValue(poolId);
        }
    }
    
    /**
     * Sets (as xml) the "PoolId" element
     */
    public void xsetPoolId(x05.x001.x023.isoStdIso20022TechXsdSese.Max35Text poolId)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x023.isoStdIso20022TechXsdSese.Max35Text target = null;
            target = (x05.x001.x023.isoStdIso20022TechXsdSese.Max35Text)get_store().find_element_user(POOLID$10, 0);
            if (target == null)
            {
                target = (x05.x001.x023.isoStdIso20022TechXsdSese.Max35Text)get_store().add_element_user(POOLID$10);
            }
            target.set(poolId);
        }
    }
    
    /**
     * Unsets the "PoolId" element
     */
    public void unsetPoolId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(POOLID$10, 0);
        }
    }
    
    /**
     * Gets the "OthrTxId" element
     */
    public java.lang.String getOthrTxId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(OTHRTXID$12, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "OthrTxId" element
     */
    public x05.x001.x023.isoStdIso20022TechXsdSese.Max35Text xgetOthrTxId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x023.isoStdIso20022TechXsdSese.Max35Text target = null;
            target = (x05.x001.x023.isoStdIso20022TechXsdSese.Max35Text)get_store().find_element_user(OTHRTXID$12, 0);
            return target;
        }
    }
    
    /**
     * True if has "OthrTxId" element
     */
    public boolean isSetOthrTxId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(OTHRTXID$12) != 0;
        }
    }
    
    /**
     * Sets the "OthrTxId" element
     */
    public void setOthrTxId(java.lang.String othrTxId)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(OTHRTXID$12, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(OTHRTXID$12);
            }
            target.setStringValue(othrTxId);
        }
    }
    
    /**
     * Sets (as xml) the "OthrTxId" element
     */
    public void xsetOthrTxId(x05.x001.x023.isoStdIso20022TechXsdSese.Max35Text othrTxId)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x023.isoStdIso20022TechXsdSese.Max35Text target = null;
            target = (x05.x001.x023.isoStdIso20022TechXsdSese.Max35Text)get_store().find_element_user(OTHRTXID$12, 0);
            if (target == null)
            {
                target = (x05.x001.x023.isoStdIso20022TechXsdSese.Max35Text)get_store().add_element_user(OTHRTXID$12);
            }
            target.set(othrTxId);
        }
    }
    
    /**
     * Unsets the "OthrTxId" element
     */
    public void unsetOthrTxId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(OTHRTXID$12, 0);
        }
    }
}
