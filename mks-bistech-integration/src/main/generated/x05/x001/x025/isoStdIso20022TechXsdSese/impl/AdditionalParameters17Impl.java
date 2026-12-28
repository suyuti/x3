/*
 * XML Type:  AdditionalParameters17
 * Namespace: urn:iso:std:iso:20022:tech:xsd:sese.025.001.05
 * Java type: x05.x001.x025.isoStdIso20022TechXsdSese.AdditionalParameters17
 *
 * Automatically generated - do not modify.
 */
package x05.x001.x025.isoStdIso20022TechXsdSese.impl;
/**
 * An XML AdditionalParameters17(@urn:iso:std:iso:20022:tech:xsd:sese.025.001.05).
 *
 * This is a complex type.
 */
public class AdditionalParameters17Impl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements x05.x001.x025.isoStdIso20022TechXsdSese.AdditionalParameters17
{
    private static final long serialVersionUID = 1L;
    
    public AdditionalParameters17Impl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName PRECONF$0 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:sese.025.001.05", "PreConf");
    private static final javax.xml.namespace.QName PRTLSTTLM$2 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:sese.025.001.05", "PrtlSttlm");
    private static final javax.xml.namespace.QName PRVSPRTLCONFID$4 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:sese.025.001.05", "PrvsPrtlConfId");
    private static final javax.xml.namespace.QName TRPTYAGTCOLLTXID$6 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:sese.025.001.05", "TrptyAgtCollTxId");
    private static final javax.xml.namespace.QName CLNTTRPTYCOLLTXID$8 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:sese.025.001.05", "ClntTrptyCollTxId");
    private static final javax.xml.namespace.QName CLNTCOLLINSTRID$10 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:sese.025.001.05", "ClntCollInstrId");
    private static final javax.xml.namespace.QName TRPTYCOLLINSTRID$12 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:sese.025.001.05", "TrptyCollInstrId");
    
    
    /**
     * Gets the "PreConf" element
     */
    public x05.x001.x025.isoStdIso20022TechXsdSese.PreConfirmation1Code.Enum getPreConf()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PRECONF$0, 0);
            if (target == null)
            {
                return null;
            }
            return (x05.x001.x025.isoStdIso20022TechXsdSese.PreConfirmation1Code.Enum)target.getEnumValue();
        }
    }
    
    /**
     * Gets (as xml) the "PreConf" element
     */
    public x05.x001.x025.isoStdIso20022TechXsdSese.PreConfirmation1Code xgetPreConf()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x025.isoStdIso20022TechXsdSese.PreConfirmation1Code target = null;
            target = (x05.x001.x025.isoStdIso20022TechXsdSese.PreConfirmation1Code)get_store().find_element_user(PRECONF$0, 0);
            return target;
        }
    }
    
    /**
     * True if has "PreConf" element
     */
    public boolean isSetPreConf()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(PRECONF$0) != 0;
        }
    }
    
    /**
     * Sets the "PreConf" element
     */
    public void setPreConf(x05.x001.x025.isoStdIso20022TechXsdSese.PreConfirmation1Code.Enum preConf)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PRECONF$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(PRECONF$0);
            }
            target.setEnumValue(preConf);
        }
    }
    
    /**
     * Sets (as xml) the "PreConf" element
     */
    public void xsetPreConf(x05.x001.x025.isoStdIso20022TechXsdSese.PreConfirmation1Code preConf)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x025.isoStdIso20022TechXsdSese.PreConfirmation1Code target = null;
            target = (x05.x001.x025.isoStdIso20022TechXsdSese.PreConfirmation1Code)get_store().find_element_user(PRECONF$0, 0);
            if (target == null)
            {
                target = (x05.x001.x025.isoStdIso20022TechXsdSese.PreConfirmation1Code)get_store().add_element_user(PRECONF$0);
            }
            target.set(preConf);
        }
    }
    
    /**
     * Unsets the "PreConf" element
     */
    public void unsetPreConf()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(PRECONF$0, 0);
        }
    }
    
    /**
     * Gets the "PrtlSttlm" element
     */
    public x05.x001.x025.isoStdIso20022TechXsdSese.PartialSettlement2Code.Enum getPrtlSttlm()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PRTLSTTLM$2, 0);
            if (target == null)
            {
                return null;
            }
            return (x05.x001.x025.isoStdIso20022TechXsdSese.PartialSettlement2Code.Enum)target.getEnumValue();
        }
    }
    
    /**
     * Gets (as xml) the "PrtlSttlm" element
     */
    public x05.x001.x025.isoStdIso20022TechXsdSese.PartialSettlement2Code xgetPrtlSttlm()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x025.isoStdIso20022TechXsdSese.PartialSettlement2Code target = null;
            target = (x05.x001.x025.isoStdIso20022TechXsdSese.PartialSettlement2Code)get_store().find_element_user(PRTLSTTLM$2, 0);
            return target;
        }
    }
    
    /**
     * True if has "PrtlSttlm" element
     */
    public boolean isSetPrtlSttlm()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(PRTLSTTLM$2) != 0;
        }
    }
    
    /**
     * Sets the "PrtlSttlm" element
     */
    public void setPrtlSttlm(x05.x001.x025.isoStdIso20022TechXsdSese.PartialSettlement2Code.Enum prtlSttlm)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PRTLSTTLM$2, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(PRTLSTTLM$2);
            }
            target.setEnumValue(prtlSttlm);
        }
    }
    
    /**
     * Sets (as xml) the "PrtlSttlm" element
     */
    public void xsetPrtlSttlm(x05.x001.x025.isoStdIso20022TechXsdSese.PartialSettlement2Code prtlSttlm)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x025.isoStdIso20022TechXsdSese.PartialSettlement2Code target = null;
            target = (x05.x001.x025.isoStdIso20022TechXsdSese.PartialSettlement2Code)get_store().find_element_user(PRTLSTTLM$2, 0);
            if (target == null)
            {
                target = (x05.x001.x025.isoStdIso20022TechXsdSese.PartialSettlement2Code)get_store().add_element_user(PRTLSTTLM$2);
            }
            target.set(prtlSttlm);
        }
    }
    
    /**
     * Unsets the "PrtlSttlm" element
     */
    public void unsetPrtlSttlm()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(PRTLSTTLM$2, 0);
        }
    }
    
    /**
     * Gets the "PrvsPrtlConfId" element
     */
    public java.lang.String getPrvsPrtlConfId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PRVSPRTLCONFID$4, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "PrvsPrtlConfId" element
     */
    public x05.x001.x025.isoStdIso20022TechXsdSese.Max35Text xgetPrvsPrtlConfId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x025.isoStdIso20022TechXsdSese.Max35Text target = null;
            target = (x05.x001.x025.isoStdIso20022TechXsdSese.Max35Text)get_store().find_element_user(PRVSPRTLCONFID$4, 0);
            return target;
        }
    }
    
    /**
     * True if has "PrvsPrtlConfId" element
     */
    public boolean isSetPrvsPrtlConfId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(PRVSPRTLCONFID$4) != 0;
        }
    }
    
    /**
     * Sets the "PrvsPrtlConfId" element
     */
    public void setPrvsPrtlConfId(java.lang.String prvsPrtlConfId)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PRVSPRTLCONFID$4, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(PRVSPRTLCONFID$4);
            }
            target.setStringValue(prvsPrtlConfId);
        }
    }
    
    /**
     * Sets (as xml) the "PrvsPrtlConfId" element
     */
    public void xsetPrvsPrtlConfId(x05.x001.x025.isoStdIso20022TechXsdSese.Max35Text prvsPrtlConfId)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x025.isoStdIso20022TechXsdSese.Max35Text target = null;
            target = (x05.x001.x025.isoStdIso20022TechXsdSese.Max35Text)get_store().find_element_user(PRVSPRTLCONFID$4, 0);
            if (target == null)
            {
                target = (x05.x001.x025.isoStdIso20022TechXsdSese.Max35Text)get_store().add_element_user(PRVSPRTLCONFID$4);
            }
            target.set(prvsPrtlConfId);
        }
    }
    
    /**
     * Unsets the "PrvsPrtlConfId" element
     */
    public void unsetPrvsPrtlConfId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(PRVSPRTLCONFID$4, 0);
        }
    }
    
    /**
     * Gets the "TrptyAgtCollTxId" element
     */
    public java.lang.String getTrptyAgtCollTxId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TRPTYAGTCOLLTXID$6, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "TrptyAgtCollTxId" element
     */
    public x05.x001.x025.isoStdIso20022TechXsdSese.Max35Text xgetTrptyAgtCollTxId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x025.isoStdIso20022TechXsdSese.Max35Text target = null;
            target = (x05.x001.x025.isoStdIso20022TechXsdSese.Max35Text)get_store().find_element_user(TRPTYAGTCOLLTXID$6, 0);
            return target;
        }
    }
    
    /**
     * True if has "TrptyAgtCollTxId" element
     */
    public boolean isSetTrptyAgtCollTxId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(TRPTYAGTCOLLTXID$6) != 0;
        }
    }
    
    /**
     * Sets the "TrptyAgtCollTxId" element
     */
    public void setTrptyAgtCollTxId(java.lang.String trptyAgtCollTxId)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TRPTYAGTCOLLTXID$6, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(TRPTYAGTCOLLTXID$6);
            }
            target.setStringValue(trptyAgtCollTxId);
        }
    }
    
    /**
     * Sets (as xml) the "TrptyAgtCollTxId" element
     */
    public void xsetTrptyAgtCollTxId(x05.x001.x025.isoStdIso20022TechXsdSese.Max35Text trptyAgtCollTxId)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x025.isoStdIso20022TechXsdSese.Max35Text target = null;
            target = (x05.x001.x025.isoStdIso20022TechXsdSese.Max35Text)get_store().find_element_user(TRPTYAGTCOLLTXID$6, 0);
            if (target == null)
            {
                target = (x05.x001.x025.isoStdIso20022TechXsdSese.Max35Text)get_store().add_element_user(TRPTYAGTCOLLTXID$6);
            }
            target.set(trptyAgtCollTxId);
        }
    }
    
    /**
     * Unsets the "TrptyAgtCollTxId" element
     */
    public void unsetTrptyAgtCollTxId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(TRPTYAGTCOLLTXID$6, 0);
        }
    }
    
    /**
     * Gets the "ClntTrptyCollTxId" element
     */
    public java.lang.String getClntTrptyCollTxId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CLNTTRPTYCOLLTXID$8, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "ClntTrptyCollTxId" element
     */
    public x05.x001.x025.isoStdIso20022TechXsdSese.Max35Text xgetClntTrptyCollTxId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x025.isoStdIso20022TechXsdSese.Max35Text target = null;
            target = (x05.x001.x025.isoStdIso20022TechXsdSese.Max35Text)get_store().find_element_user(CLNTTRPTYCOLLTXID$8, 0);
            return target;
        }
    }
    
    /**
     * True if has "ClntTrptyCollTxId" element
     */
    public boolean isSetClntTrptyCollTxId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CLNTTRPTYCOLLTXID$8) != 0;
        }
    }
    
    /**
     * Sets the "ClntTrptyCollTxId" element
     */
    public void setClntTrptyCollTxId(java.lang.String clntTrptyCollTxId)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CLNTTRPTYCOLLTXID$8, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CLNTTRPTYCOLLTXID$8);
            }
            target.setStringValue(clntTrptyCollTxId);
        }
    }
    
    /**
     * Sets (as xml) the "ClntTrptyCollTxId" element
     */
    public void xsetClntTrptyCollTxId(x05.x001.x025.isoStdIso20022TechXsdSese.Max35Text clntTrptyCollTxId)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x025.isoStdIso20022TechXsdSese.Max35Text target = null;
            target = (x05.x001.x025.isoStdIso20022TechXsdSese.Max35Text)get_store().find_element_user(CLNTTRPTYCOLLTXID$8, 0);
            if (target == null)
            {
                target = (x05.x001.x025.isoStdIso20022TechXsdSese.Max35Text)get_store().add_element_user(CLNTTRPTYCOLLTXID$8);
            }
            target.set(clntTrptyCollTxId);
        }
    }
    
    /**
     * Unsets the "ClntTrptyCollTxId" element
     */
    public void unsetClntTrptyCollTxId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CLNTTRPTYCOLLTXID$8, 0);
        }
    }
    
    /**
     * Gets the "ClntCollInstrId" element
     */
    public java.lang.String getClntCollInstrId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CLNTCOLLINSTRID$10, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "ClntCollInstrId" element
     */
    public x05.x001.x025.isoStdIso20022TechXsdSese.Max35Text xgetClntCollInstrId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x025.isoStdIso20022TechXsdSese.Max35Text target = null;
            target = (x05.x001.x025.isoStdIso20022TechXsdSese.Max35Text)get_store().find_element_user(CLNTCOLLINSTRID$10, 0);
            return target;
        }
    }
    
    /**
     * True if has "ClntCollInstrId" element
     */
    public boolean isSetClntCollInstrId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CLNTCOLLINSTRID$10) != 0;
        }
    }
    
    /**
     * Sets the "ClntCollInstrId" element
     */
    public void setClntCollInstrId(java.lang.String clntCollInstrId)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CLNTCOLLINSTRID$10, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CLNTCOLLINSTRID$10);
            }
            target.setStringValue(clntCollInstrId);
        }
    }
    
    /**
     * Sets (as xml) the "ClntCollInstrId" element
     */
    public void xsetClntCollInstrId(x05.x001.x025.isoStdIso20022TechXsdSese.Max35Text clntCollInstrId)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x025.isoStdIso20022TechXsdSese.Max35Text target = null;
            target = (x05.x001.x025.isoStdIso20022TechXsdSese.Max35Text)get_store().find_element_user(CLNTCOLLINSTRID$10, 0);
            if (target == null)
            {
                target = (x05.x001.x025.isoStdIso20022TechXsdSese.Max35Text)get_store().add_element_user(CLNTCOLLINSTRID$10);
            }
            target.set(clntCollInstrId);
        }
    }
    
    /**
     * Unsets the "ClntCollInstrId" element
     */
    public void unsetClntCollInstrId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CLNTCOLLINSTRID$10, 0);
        }
    }
    
    /**
     * Gets the "TrptyCollInstrId" element
     */
    public java.lang.String getTrptyCollInstrId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TRPTYCOLLINSTRID$12, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "TrptyCollInstrId" element
     */
    public x05.x001.x025.isoStdIso20022TechXsdSese.Max35Text xgetTrptyCollInstrId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x025.isoStdIso20022TechXsdSese.Max35Text target = null;
            target = (x05.x001.x025.isoStdIso20022TechXsdSese.Max35Text)get_store().find_element_user(TRPTYCOLLINSTRID$12, 0);
            return target;
        }
    }
    
    /**
     * True if has "TrptyCollInstrId" element
     */
    public boolean isSetTrptyCollInstrId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(TRPTYCOLLINSTRID$12) != 0;
        }
    }
    
    /**
     * Sets the "TrptyCollInstrId" element
     */
    public void setTrptyCollInstrId(java.lang.String trptyCollInstrId)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TRPTYCOLLINSTRID$12, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(TRPTYCOLLINSTRID$12);
            }
            target.setStringValue(trptyCollInstrId);
        }
    }
    
    /**
     * Sets (as xml) the "TrptyCollInstrId" element
     */
    public void xsetTrptyCollInstrId(x05.x001.x025.isoStdIso20022TechXsdSese.Max35Text trptyCollInstrId)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x025.isoStdIso20022TechXsdSese.Max35Text target = null;
            target = (x05.x001.x025.isoStdIso20022TechXsdSese.Max35Text)get_store().find_element_user(TRPTYCOLLINSTRID$12, 0);
            if (target == null)
            {
                target = (x05.x001.x025.isoStdIso20022TechXsdSese.Max35Text)get_store().add_element_user(TRPTYCOLLINSTRID$12);
            }
            target.set(trptyCollInstrId);
        }
    }
    
    /**
     * Unsets the "TrptyCollInstrId" element
     */
    public void unsetTrptyCollInstrId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(TRPTYCOLLINSTRID$12, 0);
        }
    }
}
