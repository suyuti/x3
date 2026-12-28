/*
 * XML Type:  FinancialInstrument21
 * Namespace: http://ksp.mkk.com.tr/transfer/message/KTE/MT535/FROMMKK
 * Java type: tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.FinancialInstrument21
 *
 * Automatically generated - do not modify.
 */
package tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.impl;
/**
 * An XML FinancialInstrument21(@http://ksp.mkk.com.tr/transfer/message/KTE/MT535/FROMMKK).
 *
 * This is a complex type.
 */
public class FinancialInstrument21Impl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.FinancialInstrument21
{
    private static final long serialVersionUID = 1L;
    
    public FinancialInstrument21Impl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName CLSSTP$0 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT535/FROMMKK", "ClssTp");
    private static final javax.xml.namespace.QName SCTIESFORM$2 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT535/FROMMKK", "SctiesForm");
    private static final javax.xml.namespace.QName DSTRBTNPLCY$4 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT535/FROMMKK", "DstrbtnPlcy");
    private static final javax.xml.namespace.QName PDCTGRP$6 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT535/FROMMKK", "PdctGrp");
    private static final javax.xml.namespace.QName UMBRLLNM$8 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT535/FROMMKK", "UmbrllNm");
    private static final javax.xml.namespace.QName BASECCY$10 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT535/FROMMKK", "BaseCcy");
    private static final javax.xml.namespace.QName DNMTNCCY$12 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT535/FROMMKK", "DnmtnCcy");
    private static final javax.xml.namespace.QName REQDNAVCCY$14 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT535/FROMMKK", "ReqdNAVCcy");
    private static final javax.xml.namespace.QName DUALFNDIND$16 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT535/FROMMKK", "DualFndInd");
    private static final javax.xml.namespace.QName CTRYOFDMCL$18 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT535/FROMMKK", "CtryOfDmcl");
    private static final javax.xml.namespace.QName REGDDSTRBTNCTRY$20 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT535/FROMMKK", "RegdDstrbtnCtry");
    
    
    /**
     * Gets the "ClssTp" element
     */
    public java.lang.String getClssTp()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CLSSTP$0, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "ClssTp" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.Max35Text xgetClssTp()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.Max35Text target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.Max35Text)get_store().find_element_user(CLSSTP$0, 0);
            return target;
        }
    }
    
    /**
     * True if has "ClssTp" element
     */
    public boolean isSetClssTp()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CLSSTP$0) != 0;
        }
    }
    
    /**
     * Sets the "ClssTp" element
     */
    public void setClssTp(java.lang.String clssTp)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CLSSTP$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CLSSTP$0);
            }
            target.setStringValue(clssTp);
        }
    }
    
    /**
     * Sets (as xml) the "ClssTp" element
     */
    public void xsetClssTp(tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.Max35Text clssTp)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.Max35Text target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.Max35Text)get_store().find_element_user(CLSSTP$0, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.Max35Text)get_store().add_element_user(CLSSTP$0);
            }
            target.set(clssTp);
        }
    }
    
    /**
     * Unsets the "ClssTp" element
     */
    public void unsetClssTp()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CLSSTP$0, 0);
        }
    }
    
    /**
     * Gets the "SctiesForm" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.FormOfSecurity1Code.Enum getSctiesForm()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SCTIESFORM$2, 0);
            if (target == null)
            {
                return null;
            }
            return (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.FormOfSecurity1Code.Enum)target.getEnumValue();
        }
    }
    
    /**
     * Gets (as xml) the "SctiesForm" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.FormOfSecurity1Code xgetSctiesForm()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.FormOfSecurity1Code target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.FormOfSecurity1Code)get_store().find_element_user(SCTIESFORM$2, 0);
            return target;
        }
    }
    
    /**
     * True if has "SctiesForm" element
     */
    public boolean isSetSctiesForm()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(SCTIESFORM$2) != 0;
        }
    }
    
    /**
     * Sets the "SctiesForm" element
     */
    public void setSctiesForm(tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.FormOfSecurity1Code.Enum sctiesForm)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SCTIESFORM$2, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(SCTIESFORM$2);
            }
            target.setEnumValue(sctiesForm);
        }
    }
    
    /**
     * Sets (as xml) the "SctiesForm" element
     */
    public void xsetSctiesForm(tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.FormOfSecurity1Code sctiesForm)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.FormOfSecurity1Code target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.FormOfSecurity1Code)get_store().find_element_user(SCTIESFORM$2, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.FormOfSecurity1Code)get_store().add_element_user(SCTIESFORM$2);
            }
            target.set(sctiesForm);
        }
    }
    
    /**
     * Unsets the "SctiesForm" element
     */
    public void unsetSctiesForm()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(SCTIESFORM$2, 0);
        }
    }
    
    /**
     * Gets the "DstrbtnPlcy" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.DistributionPolicy1Code.Enum getDstrbtnPlcy()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(DSTRBTNPLCY$4, 0);
            if (target == null)
            {
                return null;
            }
            return (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.DistributionPolicy1Code.Enum)target.getEnumValue();
        }
    }
    
    /**
     * Gets (as xml) the "DstrbtnPlcy" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.DistributionPolicy1Code xgetDstrbtnPlcy()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.DistributionPolicy1Code target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.DistributionPolicy1Code)get_store().find_element_user(DSTRBTNPLCY$4, 0);
            return target;
        }
    }
    
    /**
     * True if has "DstrbtnPlcy" element
     */
    public boolean isSetDstrbtnPlcy()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(DSTRBTNPLCY$4) != 0;
        }
    }
    
    /**
     * Sets the "DstrbtnPlcy" element
     */
    public void setDstrbtnPlcy(tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.DistributionPolicy1Code.Enum dstrbtnPlcy)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(DSTRBTNPLCY$4, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(DSTRBTNPLCY$4);
            }
            target.setEnumValue(dstrbtnPlcy);
        }
    }
    
    /**
     * Sets (as xml) the "DstrbtnPlcy" element
     */
    public void xsetDstrbtnPlcy(tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.DistributionPolicy1Code dstrbtnPlcy)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.DistributionPolicy1Code target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.DistributionPolicy1Code)get_store().find_element_user(DSTRBTNPLCY$4, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.DistributionPolicy1Code)get_store().add_element_user(DSTRBTNPLCY$4);
            }
            target.set(dstrbtnPlcy);
        }
    }
    
    /**
     * Unsets the "DstrbtnPlcy" element
     */
    public void unsetDstrbtnPlcy()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(DSTRBTNPLCY$4, 0);
        }
    }
    
    /**
     * Gets the "PdctGrp" element
     */
    public java.lang.String getPdctGrp()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PDCTGRP$6, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "PdctGrp" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.Max140Text xgetPdctGrp()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.Max140Text target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.Max140Text)get_store().find_element_user(PDCTGRP$6, 0);
            return target;
        }
    }
    
    /**
     * True if has "PdctGrp" element
     */
    public boolean isSetPdctGrp()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(PDCTGRP$6) != 0;
        }
    }
    
    /**
     * Sets the "PdctGrp" element
     */
    public void setPdctGrp(java.lang.String pdctGrp)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PDCTGRP$6, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(PDCTGRP$6);
            }
            target.setStringValue(pdctGrp);
        }
    }
    
    /**
     * Sets (as xml) the "PdctGrp" element
     */
    public void xsetPdctGrp(tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.Max140Text pdctGrp)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.Max140Text target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.Max140Text)get_store().find_element_user(PDCTGRP$6, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.Max140Text)get_store().add_element_user(PDCTGRP$6);
            }
            target.set(pdctGrp);
        }
    }
    
    /**
     * Unsets the "PdctGrp" element
     */
    public void unsetPdctGrp()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(PDCTGRP$6, 0);
        }
    }
    
    /**
     * Gets the "UmbrllNm" element
     */
    public java.lang.String getUmbrllNm()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(UMBRLLNM$8, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "UmbrllNm" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.Max35Text xgetUmbrllNm()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.Max35Text target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.Max35Text)get_store().find_element_user(UMBRLLNM$8, 0);
            return target;
        }
    }
    
    /**
     * True if has "UmbrllNm" element
     */
    public boolean isSetUmbrllNm()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(UMBRLLNM$8) != 0;
        }
    }
    
    /**
     * Sets the "UmbrllNm" element
     */
    public void setUmbrllNm(java.lang.String umbrllNm)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(UMBRLLNM$8, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(UMBRLLNM$8);
            }
            target.setStringValue(umbrllNm);
        }
    }
    
    /**
     * Sets (as xml) the "UmbrllNm" element
     */
    public void xsetUmbrllNm(tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.Max35Text umbrllNm)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.Max35Text target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.Max35Text)get_store().find_element_user(UMBRLLNM$8, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.Max35Text)get_store().add_element_user(UMBRLLNM$8);
            }
            target.set(umbrllNm);
        }
    }
    
    /**
     * Unsets the "UmbrllNm" element
     */
    public void unsetUmbrllNm()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(UMBRLLNM$8, 0);
        }
    }
    
    /**
     * Gets the "BaseCcy" element
     */
    public java.lang.String getBaseCcy()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(BASECCY$10, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "BaseCcy" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.ActiveCurrencyCode xgetBaseCcy()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.ActiveCurrencyCode target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.ActiveCurrencyCode)get_store().find_element_user(BASECCY$10, 0);
            return target;
        }
    }
    
    /**
     * True if has "BaseCcy" element
     */
    public boolean isSetBaseCcy()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(BASECCY$10) != 0;
        }
    }
    
    /**
     * Sets the "BaseCcy" element
     */
    public void setBaseCcy(java.lang.String baseCcy)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(BASECCY$10, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(BASECCY$10);
            }
            target.setStringValue(baseCcy);
        }
    }
    
    /**
     * Sets (as xml) the "BaseCcy" element
     */
    public void xsetBaseCcy(tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.ActiveCurrencyCode baseCcy)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.ActiveCurrencyCode target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.ActiveCurrencyCode)get_store().find_element_user(BASECCY$10, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.ActiveCurrencyCode)get_store().add_element_user(BASECCY$10);
            }
            target.set(baseCcy);
        }
    }
    
    /**
     * Unsets the "BaseCcy" element
     */
    public void unsetBaseCcy()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(BASECCY$10, 0);
        }
    }
    
    /**
     * Gets the "DnmtnCcy" element
     */
    public java.lang.String getDnmtnCcy()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(DNMTNCCY$12, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "DnmtnCcy" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.ActiveCurrencyCode xgetDnmtnCcy()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.ActiveCurrencyCode target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.ActiveCurrencyCode)get_store().find_element_user(DNMTNCCY$12, 0);
            return target;
        }
    }
    
    /**
     * True if has "DnmtnCcy" element
     */
    public boolean isSetDnmtnCcy()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(DNMTNCCY$12) != 0;
        }
    }
    
    /**
     * Sets the "DnmtnCcy" element
     */
    public void setDnmtnCcy(java.lang.String dnmtnCcy)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(DNMTNCCY$12, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(DNMTNCCY$12);
            }
            target.setStringValue(dnmtnCcy);
        }
    }
    
    /**
     * Sets (as xml) the "DnmtnCcy" element
     */
    public void xsetDnmtnCcy(tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.ActiveCurrencyCode dnmtnCcy)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.ActiveCurrencyCode target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.ActiveCurrencyCode)get_store().find_element_user(DNMTNCCY$12, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.ActiveCurrencyCode)get_store().add_element_user(DNMTNCCY$12);
            }
            target.set(dnmtnCcy);
        }
    }
    
    /**
     * Unsets the "DnmtnCcy" element
     */
    public void unsetDnmtnCcy()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(DNMTNCCY$12, 0);
        }
    }
    
    /**
     * Gets the "ReqdNAVCcy" element
     */
    public java.lang.String getReqdNAVCcy()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(REQDNAVCCY$14, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "ReqdNAVCcy" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.ActiveOrHistoricCurrencyCode xgetReqdNAVCcy()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.ActiveOrHistoricCurrencyCode target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.ActiveOrHistoricCurrencyCode)get_store().find_element_user(REQDNAVCCY$14, 0);
            return target;
        }
    }
    
    /**
     * True if has "ReqdNAVCcy" element
     */
    public boolean isSetReqdNAVCcy()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(REQDNAVCCY$14) != 0;
        }
    }
    
    /**
     * Sets the "ReqdNAVCcy" element
     */
    public void setReqdNAVCcy(java.lang.String reqdNAVCcy)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(REQDNAVCCY$14, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(REQDNAVCCY$14);
            }
            target.setStringValue(reqdNAVCcy);
        }
    }
    
    /**
     * Sets (as xml) the "ReqdNAVCcy" element
     */
    public void xsetReqdNAVCcy(tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.ActiveOrHistoricCurrencyCode reqdNAVCcy)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.ActiveOrHistoricCurrencyCode target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.ActiveOrHistoricCurrencyCode)get_store().find_element_user(REQDNAVCCY$14, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.ActiveOrHistoricCurrencyCode)get_store().add_element_user(REQDNAVCCY$14);
            }
            target.set(reqdNAVCcy);
        }
    }
    
    /**
     * Unsets the "ReqdNAVCcy" element
     */
    public void unsetReqdNAVCcy()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(REQDNAVCCY$14, 0);
        }
    }
    
    /**
     * Gets the "DualFndInd" element
     */
    public boolean getDualFndInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(DUALFNDIND$16, 0);
            if (target == null)
            {
                return false;
            }
            return target.getBooleanValue();
        }
    }
    
    /**
     * Gets (as xml) the "DualFndInd" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.YesNoIndicator xgetDualFndInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.YesNoIndicator target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.YesNoIndicator)get_store().find_element_user(DUALFNDIND$16, 0);
            return target;
        }
    }
    
    /**
     * True if has "DualFndInd" element
     */
    public boolean isSetDualFndInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(DUALFNDIND$16) != 0;
        }
    }
    
    /**
     * Sets the "DualFndInd" element
     */
    public void setDualFndInd(boolean dualFndInd)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(DUALFNDIND$16, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(DUALFNDIND$16);
            }
            target.setBooleanValue(dualFndInd);
        }
    }
    
    /**
     * Sets (as xml) the "DualFndInd" element
     */
    public void xsetDualFndInd(tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.YesNoIndicator dualFndInd)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.YesNoIndicator target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.YesNoIndicator)get_store().find_element_user(DUALFNDIND$16, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.YesNoIndicator)get_store().add_element_user(DUALFNDIND$16);
            }
            target.set(dualFndInd);
        }
    }
    
    /**
     * Unsets the "DualFndInd" element
     */
    public void unsetDualFndInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(DUALFNDIND$16, 0);
        }
    }
    
    /**
     * Gets the "CtryOfDmcl" element
     */
    public java.lang.String getCtryOfDmcl()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CTRYOFDMCL$18, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "CtryOfDmcl" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.CountryCode xgetCtryOfDmcl()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.CountryCode target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.CountryCode)get_store().find_element_user(CTRYOFDMCL$18, 0);
            return target;
        }
    }
    
    /**
     * True if has "CtryOfDmcl" element
     */
    public boolean isSetCtryOfDmcl()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CTRYOFDMCL$18) != 0;
        }
    }
    
    /**
     * Sets the "CtryOfDmcl" element
     */
    public void setCtryOfDmcl(java.lang.String ctryOfDmcl)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CTRYOFDMCL$18, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CTRYOFDMCL$18);
            }
            target.setStringValue(ctryOfDmcl);
        }
    }
    
    /**
     * Sets (as xml) the "CtryOfDmcl" element
     */
    public void xsetCtryOfDmcl(tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.CountryCode ctryOfDmcl)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.CountryCode target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.CountryCode)get_store().find_element_user(CTRYOFDMCL$18, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.CountryCode)get_store().add_element_user(CTRYOFDMCL$18);
            }
            target.set(ctryOfDmcl);
        }
    }
    
    /**
     * Unsets the "CtryOfDmcl" element
     */
    public void unsetCtryOfDmcl()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CTRYOFDMCL$18, 0);
        }
    }
    
    /**
     * Gets array of all "RegdDstrbtnCtry" elements
     */
    public java.lang.String[] getRegdDstrbtnCtryArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(REGDDSTRBTNCTRY$20, targetList);
            java.lang.String[] result = new java.lang.String[targetList.size()];
            for (int i = 0, len = targetList.size() ; i < len ; i++)
                result[i] = ((org.apache.xmlbeans.SimpleValue)targetList.get(i)).getStringValue();
            return result;
        }
    }
    
    /**
     * Gets ith "RegdDstrbtnCtry" element
     */
    public java.lang.String getRegdDstrbtnCtryArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(REGDDSTRBTNCTRY$20, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) array of all "RegdDstrbtnCtry" elements
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.CountryCode[] xgetRegdDstrbtnCtryArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(REGDDSTRBTNCTRY$20, targetList);
            tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.CountryCode[] result = new tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.CountryCode[targetList.size()];
            targetList.toArray(result);
            return result;
        }
    }
    
    /**
     * Gets (as xml) ith "RegdDstrbtnCtry" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.CountryCode xgetRegdDstrbtnCtryArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.CountryCode target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.CountryCode)get_store().find_element_user(REGDDSTRBTNCTRY$20, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.CountryCode)target;
        }
    }
    
    /**
     * Returns number of "RegdDstrbtnCtry" element
     */
    public int sizeOfRegdDstrbtnCtryArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(REGDDSTRBTNCTRY$20);
        }
    }
    
    /**
     * Sets array of all "RegdDstrbtnCtry" element
     */
    public void setRegdDstrbtnCtryArray(java.lang.String[] regdDstrbtnCtryArray)
    {
        synchronized (monitor())
        {
            check_orphaned();
            arraySetterHelper(regdDstrbtnCtryArray, REGDDSTRBTNCTRY$20);
        }
    }
    
    /**
     * Sets ith "RegdDstrbtnCtry" element
     */
    public void setRegdDstrbtnCtryArray(int i, java.lang.String regdDstrbtnCtry)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(REGDDSTRBTNCTRY$20, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            target.setStringValue(regdDstrbtnCtry);
        }
    }
    
    /**
     * Sets (as xml) array of all "RegdDstrbtnCtry" element
     */
    public void xsetRegdDstrbtnCtryArray(tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.CountryCode[]regdDstrbtnCtryArray)
    {
        synchronized (monitor())
        {
            check_orphaned();
            arraySetterHelper(regdDstrbtnCtryArray, REGDDSTRBTNCTRY$20);
        }
    }
    
    /**
     * Sets (as xml) ith "RegdDstrbtnCtry" element
     */
    public void xsetRegdDstrbtnCtryArray(int i, tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.CountryCode regdDstrbtnCtry)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.CountryCode target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.CountryCode)get_store().find_element_user(REGDDSTRBTNCTRY$20, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            target.set(regdDstrbtnCtry);
        }
    }
    
    /**
     * Inserts the value as the ith "RegdDstrbtnCtry" element
     */
    public void insertRegdDstrbtnCtry(int i, java.lang.String regdDstrbtnCtry)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = 
                (org.apache.xmlbeans.SimpleValue)get_store().insert_element_user(REGDDSTRBTNCTRY$20, i);
            target.setStringValue(regdDstrbtnCtry);
        }
    }
    
    /**
     * Appends the value as the last "RegdDstrbtnCtry" element
     */
    public void addRegdDstrbtnCtry(java.lang.String regdDstrbtnCtry)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(REGDDSTRBTNCTRY$20);
            target.setStringValue(regdDstrbtnCtry);
        }
    }
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "RegdDstrbtnCtry" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.CountryCode insertNewRegdDstrbtnCtry(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.CountryCode target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.CountryCode)get_store().insert_element_user(REGDDSTRBTNCTRY$20, i);
            return target;
        }
    }
    
    /**
     * Appends and returns a new empty value (as xml) as the last "RegdDstrbtnCtry" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.CountryCode addNewRegdDstrbtnCtry()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.CountryCode target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.CountryCode)get_store().add_element_user(REGDDSTRBTNCTRY$20);
            return target;
        }
    }
    
    /**
     * Removes the ith "RegdDstrbtnCtry" element
     */
    public void removeRegdDstrbtnCtry(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(REGDDSTRBTNCTRY$20, i);
        }
    }
}
