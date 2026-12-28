/*
 * XML Type:  CorporateActionOption13
 * Namespace: http://ksp.mkk.com.tr/rightusing/message/rightusing/MT565/NEWMSG
 * Java type: tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CorporateActionOption13
 *
 * Automatically generated - do not modify.
 */
package tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.impl;
/**
 * An XML CorporateActionOption13(@http://ksp.mkk.com.tr/rightusing/message/rightusing/MT565/NEWMSG).
 *
 * This is a complex type.
 */
public class CorporateActionOption13Impl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CorporateActionOption13
{
    private static final long serialVersionUID = 1L;
    
    public CorporateActionOption13Impl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName OPTNNB$0 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/rightusing/message/rightusing/MT565/NEWMSG", "OptnNb");
    private static final javax.xml.namespace.QName OPTNTP$2 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/rightusing/message/rightusing/MT565/NEWMSG", "OptnTp");
    private static final javax.xml.namespace.QName FRCTNDSPSTN$4 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/rightusing/message/rightusing/MT565/NEWMSG", "FrctnDspstn");
    private static final javax.xml.namespace.QName CHNGTP$6 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/rightusing/message/rightusing/MT565/NEWMSG", "ChngTp");
    private static final javax.xml.namespace.QName ELGBLFORCOLLIND$8 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/rightusing/message/rightusing/MT565/NEWMSG", "ElgblForCollInd");
    private static final javax.xml.namespace.QName CCYTOBUY$10 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/rightusing/message/rightusing/MT565/NEWMSG", "CcyToBuy");
    private static final javax.xml.namespace.QName CCYTOSELL$12 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/rightusing/message/rightusing/MT565/NEWMSG", "CcyToSell");
    private static final javax.xml.namespace.QName CCYOPTN$14 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/rightusing/message/rightusing/MT565/NEWMSG", "CcyOptn");
    private static final javax.xml.namespace.QName SCTYID$16 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/rightusing/message/rightusing/MT565/NEWMSG", "SctyId");
    private static final javax.xml.namespace.QName SCTIESQTY$18 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/rightusing/message/rightusing/MT565/NEWMSG", "SctiesQty");
    private static final javax.xml.namespace.QName EXCTNREQDDTTM$20 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/rightusing/message/rightusing/MT565/NEWMSG", "ExctnReqdDtTm");
    private static final javax.xml.namespace.QName RATEANDAMTDTLS$22 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/rightusing/message/rightusing/MT565/NEWMSG", "RateAndAmtDtls");
    private static final javax.xml.namespace.QName PRICDTLS$24 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/rightusing/message/rightusing/MT565/NEWMSG", "PricDtls");
    private static final javax.xml.namespace.QName ADDTLINF$26 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/rightusing/message/rightusing/MT565/NEWMSG", "AddtlInf");
    
    
    /**
     * Gets the "OptnNb" element
     */
    public tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.OptionNumber1Choice getOptnNb()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.OptionNumber1Choice target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.OptionNumber1Choice)get_store().find_element_user(OPTNNB$0, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * Sets the "OptnNb" element
     */
    public void setOptnNb(tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.OptionNumber1Choice optnNb)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.OptionNumber1Choice target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.OptionNumber1Choice)get_store().find_element_user(OPTNNB$0, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.OptionNumber1Choice)get_store().add_element_user(OPTNNB$0);
            }
            target.set(optnNb);
        }
    }
    
    /**
     * Appends and returns a new empty "OptnNb" element
     */
    public tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.OptionNumber1Choice addNewOptnNb()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.OptionNumber1Choice target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.OptionNumber1Choice)get_store().add_element_user(OPTNNB$0);
            return target;
        }
    }
    
    /**
     * Gets the "OptnTp" element
     */
    public tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CorporateActionOption6Choice getOptnTp()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CorporateActionOption6Choice target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CorporateActionOption6Choice)get_store().find_element_user(OPTNTP$2, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * Sets the "OptnTp" element
     */
    public void setOptnTp(tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CorporateActionOption6Choice optnTp)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CorporateActionOption6Choice target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CorporateActionOption6Choice)get_store().find_element_user(OPTNTP$2, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CorporateActionOption6Choice)get_store().add_element_user(OPTNTP$2);
            }
            target.set(optnTp);
        }
    }
    
    /**
     * Appends and returns a new empty "OptnTp" element
     */
    public tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CorporateActionOption6Choice addNewOptnTp()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CorporateActionOption6Choice target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CorporateActionOption6Choice)get_store().add_element_user(OPTNTP$2);
            return target;
        }
    }
    
    /**
     * Gets the "FrctnDspstn" element
     */
    public tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.FractionDispositionType8Choice getFrctnDspstn()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.FractionDispositionType8Choice target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.FractionDispositionType8Choice)get_store().find_element_user(FRCTNDSPSTN$4, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "FrctnDspstn" element
     */
    public boolean isSetFrctnDspstn()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(FRCTNDSPSTN$4) != 0;
        }
    }
    
    /**
     * Sets the "FrctnDspstn" element
     */
    public void setFrctnDspstn(tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.FractionDispositionType8Choice frctnDspstn)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.FractionDispositionType8Choice target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.FractionDispositionType8Choice)get_store().find_element_user(FRCTNDSPSTN$4, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.FractionDispositionType8Choice)get_store().add_element_user(FRCTNDSPSTN$4);
            }
            target.set(frctnDspstn);
        }
    }
    
    /**
     * Appends and returns a new empty "FrctnDspstn" element
     */
    public tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.FractionDispositionType8Choice addNewFrctnDspstn()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.FractionDispositionType8Choice target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.FractionDispositionType8Choice)get_store().add_element_user(FRCTNDSPSTN$4);
            return target;
        }
    }
    
    /**
     * Unsets the "FrctnDspstn" element
     */
    public void unsetFrctnDspstn()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(FRCTNDSPSTN$4, 0);
        }
    }
    
    /**
     * Gets array of all "ChngTp" elements
     */
    public tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CorporateActionChangeTypeFormat4Choice[] getChngTpArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(CHNGTP$6, targetList);
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CorporateActionChangeTypeFormat4Choice[] result = new tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CorporateActionChangeTypeFormat4Choice[targetList.size()];
            targetList.toArray(result);
            return result;
        }
    }
    
    /**
     * Gets ith "ChngTp" element
     */
    public tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CorporateActionChangeTypeFormat4Choice getChngTpArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CorporateActionChangeTypeFormat4Choice target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CorporateActionChangeTypeFormat4Choice)get_store().find_element_user(CHNGTP$6, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    /**
     * Returns number of "ChngTp" element
     */
    public int sizeOfChngTpArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CHNGTP$6);
        }
    }
    
    /**
     * Sets array of all "ChngTp" element
     */
    public void setChngTpArray(tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CorporateActionChangeTypeFormat4Choice[] chngTpArray)
    {
        synchronized (monitor())
        {
            check_orphaned();
            arraySetterHelper(chngTpArray, CHNGTP$6);
        }
    }
    
    /**
     * Sets ith "ChngTp" element
     */
    public void setChngTpArray(int i, tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CorporateActionChangeTypeFormat4Choice chngTp)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CorporateActionChangeTypeFormat4Choice target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CorporateActionChangeTypeFormat4Choice)get_store().find_element_user(CHNGTP$6, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            target.set(chngTp);
        }
    }
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "ChngTp" element
     */
    public tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CorporateActionChangeTypeFormat4Choice insertNewChngTp(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CorporateActionChangeTypeFormat4Choice target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CorporateActionChangeTypeFormat4Choice)get_store().insert_element_user(CHNGTP$6, i);
            return target;
        }
    }
    
    /**
     * Appends and returns a new empty value (as xml) as the last "ChngTp" element
     */
    public tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CorporateActionChangeTypeFormat4Choice addNewChngTp()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CorporateActionChangeTypeFormat4Choice target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CorporateActionChangeTypeFormat4Choice)get_store().add_element_user(CHNGTP$6);
            return target;
        }
    }
    
    /**
     * Removes the ith "ChngTp" element
     */
    public void removeChngTp(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CHNGTP$6, i);
        }
    }
    
    /**
     * Gets the "ElgblForCollInd" element
     */
    public boolean getElgblForCollInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ELGBLFORCOLLIND$8, 0);
            if (target == null)
            {
                return false;
            }
            return target.getBooleanValue();
        }
    }
    
    /**
     * Gets (as xml) the "ElgblForCollInd" element
     */
    public tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.YesNoIndicator xgetElgblForCollInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.YesNoIndicator target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.YesNoIndicator)get_store().find_element_user(ELGBLFORCOLLIND$8, 0);
            return target;
        }
    }
    
    /**
     * True if has "ElgblForCollInd" element
     */
    public boolean isSetElgblForCollInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(ELGBLFORCOLLIND$8) != 0;
        }
    }
    
    /**
     * Sets the "ElgblForCollInd" element
     */
    public void setElgblForCollInd(boolean elgblForCollInd)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ELGBLFORCOLLIND$8, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ELGBLFORCOLLIND$8);
            }
            target.setBooleanValue(elgblForCollInd);
        }
    }
    
    /**
     * Sets (as xml) the "ElgblForCollInd" element
     */
    public void xsetElgblForCollInd(tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.YesNoIndicator elgblForCollInd)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.YesNoIndicator target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.YesNoIndicator)get_store().find_element_user(ELGBLFORCOLLIND$8, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.YesNoIndicator)get_store().add_element_user(ELGBLFORCOLLIND$8);
            }
            target.set(elgblForCollInd);
        }
    }
    
    /**
     * Unsets the "ElgblForCollInd" element
     */
    public void unsetElgblForCollInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(ELGBLFORCOLLIND$8, 0);
        }
    }
    
    /**
     * Gets the "CcyToBuy" element
     */
    public java.lang.String getCcyToBuy()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CCYTOBUY$10, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "CcyToBuy" element
     */
    public tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.ActiveCurrencyCode xgetCcyToBuy()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.ActiveCurrencyCode target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.ActiveCurrencyCode)get_store().find_element_user(CCYTOBUY$10, 0);
            return target;
        }
    }
    
    /**
     * True if has "CcyToBuy" element
     */
    public boolean isSetCcyToBuy()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CCYTOBUY$10) != 0;
        }
    }
    
    /**
     * Sets the "CcyToBuy" element
     */
    public void setCcyToBuy(java.lang.String ccyToBuy)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CCYTOBUY$10, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CCYTOBUY$10);
            }
            target.setStringValue(ccyToBuy);
        }
    }
    
    /**
     * Sets (as xml) the "CcyToBuy" element
     */
    public void xsetCcyToBuy(tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.ActiveCurrencyCode ccyToBuy)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.ActiveCurrencyCode target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.ActiveCurrencyCode)get_store().find_element_user(CCYTOBUY$10, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.ActiveCurrencyCode)get_store().add_element_user(CCYTOBUY$10);
            }
            target.set(ccyToBuy);
        }
    }
    
    /**
     * Unsets the "CcyToBuy" element
     */
    public void unsetCcyToBuy()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CCYTOBUY$10, 0);
        }
    }
    
    /**
     * Gets the "CcyToSell" element
     */
    public java.lang.String getCcyToSell()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CCYTOSELL$12, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "CcyToSell" element
     */
    public tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.ActiveCurrencyCode xgetCcyToSell()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.ActiveCurrencyCode target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.ActiveCurrencyCode)get_store().find_element_user(CCYTOSELL$12, 0);
            return target;
        }
    }
    
    /**
     * True if has "CcyToSell" element
     */
    public boolean isSetCcyToSell()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CCYTOSELL$12) != 0;
        }
    }
    
    /**
     * Sets the "CcyToSell" element
     */
    public void setCcyToSell(java.lang.String ccyToSell)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CCYTOSELL$12, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CCYTOSELL$12);
            }
            target.setStringValue(ccyToSell);
        }
    }
    
    /**
     * Sets (as xml) the "CcyToSell" element
     */
    public void xsetCcyToSell(tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.ActiveCurrencyCode ccyToSell)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.ActiveCurrencyCode target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.ActiveCurrencyCode)get_store().find_element_user(CCYTOSELL$12, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.ActiveCurrencyCode)get_store().add_element_user(CCYTOSELL$12);
            }
            target.set(ccyToSell);
        }
    }
    
    /**
     * Unsets the "CcyToSell" element
     */
    public void unsetCcyToSell()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CCYTOSELL$12, 0);
        }
    }
    
    /**
     * Gets the "CcyOptn" element
     */
    public java.lang.String getCcyOptn()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CCYOPTN$14, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "CcyOptn" element
     */
    public tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.ActiveCurrencyCode xgetCcyOptn()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.ActiveCurrencyCode target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.ActiveCurrencyCode)get_store().find_element_user(CCYOPTN$14, 0);
            return target;
        }
    }
    
    /**
     * True if has "CcyOptn" element
     */
    public boolean isSetCcyOptn()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CCYOPTN$14) != 0;
        }
    }
    
    /**
     * Sets the "CcyOptn" element
     */
    public void setCcyOptn(java.lang.String ccyOptn)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CCYOPTN$14, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CCYOPTN$14);
            }
            target.setStringValue(ccyOptn);
        }
    }
    
    /**
     * Sets (as xml) the "CcyOptn" element
     */
    public void xsetCcyOptn(tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.ActiveCurrencyCode ccyOptn)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.ActiveCurrencyCode target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.ActiveCurrencyCode)get_store().find_element_user(CCYOPTN$14, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.ActiveCurrencyCode)get_store().add_element_user(CCYOPTN$14);
            }
            target.set(ccyOptn);
        }
    }
    
    /**
     * Unsets the "CcyOptn" element
     */
    public void unsetCcyOptn()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CCYOPTN$14, 0);
        }
    }
    
    /**
     * Gets the "SctyId" element
     */
    public tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.SecurityIdentification12 getSctyId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.SecurityIdentification12 target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.SecurityIdentification12)get_store().find_element_user(SCTYID$16, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "SctyId" element
     */
    public boolean isSetSctyId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(SCTYID$16) != 0;
        }
    }
    
    /**
     * Sets the "SctyId" element
     */
    public void setSctyId(tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.SecurityIdentification12 sctyId)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.SecurityIdentification12 target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.SecurityIdentification12)get_store().find_element_user(SCTYID$16, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.SecurityIdentification12)get_store().add_element_user(SCTYID$16);
            }
            target.set(sctyId);
        }
    }
    
    /**
     * Appends and returns a new empty "SctyId" element
     */
    public tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.SecurityIdentification12 addNewSctyId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.SecurityIdentification12 target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.SecurityIdentification12)get_store().add_element_user(SCTYID$16);
            return target;
        }
    }
    
    /**
     * Unsets the "SctyId" element
     */
    public void unsetSctyId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(SCTYID$16, 0);
        }
    }
    
    /**
     * Gets the "SctiesQty" element
     */
    public tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.SecuritiesOption7 getSctiesQty()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.SecuritiesOption7 target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.SecuritiesOption7)get_store().find_element_user(SCTIESQTY$18, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * Sets the "SctiesQty" element
     */
    public void setSctiesQty(tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.SecuritiesOption7 sctiesQty)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.SecuritiesOption7 target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.SecuritiesOption7)get_store().find_element_user(SCTIESQTY$18, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.SecuritiesOption7)get_store().add_element_user(SCTIESQTY$18);
            }
            target.set(sctiesQty);
        }
    }
    
    /**
     * Appends and returns a new empty "SctiesQty" element
     */
    public tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.SecuritiesOption7 addNewSctiesQty()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.SecuritiesOption7 target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.SecuritiesOption7)get_store().add_element_user(SCTIESQTY$18);
            return target;
        }
    }
    
    /**
     * Gets the "ExctnReqdDtTm" element
     */
    public tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.DateAndDateTimeChoice getExctnReqdDtTm()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.DateAndDateTimeChoice target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.DateAndDateTimeChoice)get_store().find_element_user(EXCTNREQDDTTM$20, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "ExctnReqdDtTm" element
     */
    public boolean isSetExctnReqdDtTm()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(EXCTNREQDDTTM$20) != 0;
        }
    }
    
    /**
     * Sets the "ExctnReqdDtTm" element
     */
    public void setExctnReqdDtTm(tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.DateAndDateTimeChoice exctnReqdDtTm)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.DateAndDateTimeChoice target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.DateAndDateTimeChoice)get_store().find_element_user(EXCTNREQDDTTM$20, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.DateAndDateTimeChoice)get_store().add_element_user(EXCTNREQDDTTM$20);
            }
            target.set(exctnReqdDtTm);
        }
    }
    
    /**
     * Appends and returns a new empty "ExctnReqdDtTm" element
     */
    public tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.DateAndDateTimeChoice addNewExctnReqdDtTm()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.DateAndDateTimeChoice target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.DateAndDateTimeChoice)get_store().add_element_user(EXCTNREQDDTTM$20);
            return target;
        }
    }
    
    /**
     * Unsets the "ExctnReqdDtTm" element
     */
    public void unsetExctnReqdDtTm()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(EXCTNREQDDTTM$20, 0);
        }
    }
    
    /**
     * Gets the "RateAndAmtDtls" element
     */
    public tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CorporateActionRate9 getRateAndAmtDtls()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CorporateActionRate9 target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CorporateActionRate9)get_store().find_element_user(RATEANDAMTDTLS$22, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "RateAndAmtDtls" element
     */
    public boolean isSetRateAndAmtDtls()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(RATEANDAMTDTLS$22) != 0;
        }
    }
    
    /**
     * Sets the "RateAndAmtDtls" element
     */
    public void setRateAndAmtDtls(tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CorporateActionRate9 rateAndAmtDtls)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CorporateActionRate9 target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CorporateActionRate9)get_store().find_element_user(RATEANDAMTDTLS$22, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CorporateActionRate9)get_store().add_element_user(RATEANDAMTDTLS$22);
            }
            target.set(rateAndAmtDtls);
        }
    }
    
    /**
     * Appends and returns a new empty "RateAndAmtDtls" element
     */
    public tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CorporateActionRate9 addNewRateAndAmtDtls()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CorporateActionRate9 target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CorporateActionRate9)get_store().add_element_user(RATEANDAMTDTLS$22);
            return target;
        }
    }
    
    /**
     * Unsets the "RateAndAmtDtls" element
     */
    public void unsetRateAndAmtDtls()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(RATEANDAMTDTLS$22, 0);
        }
    }
    
    /**
     * Gets the "PricDtls" element
     */
    public tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CorporateActionPrice11 getPricDtls()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CorporateActionPrice11 target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CorporateActionPrice11)get_store().find_element_user(PRICDTLS$24, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "PricDtls" element
     */
    public boolean isSetPricDtls()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(PRICDTLS$24) != 0;
        }
    }
    
    /**
     * Sets the "PricDtls" element
     */
    public void setPricDtls(tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CorporateActionPrice11 pricDtls)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CorporateActionPrice11 target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CorporateActionPrice11)get_store().find_element_user(PRICDTLS$24, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CorporateActionPrice11)get_store().add_element_user(PRICDTLS$24);
            }
            target.set(pricDtls);
        }
    }
    
    /**
     * Appends and returns a new empty "PricDtls" element
     */
    public tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CorporateActionPrice11 addNewPricDtls()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CorporateActionPrice11 target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CorporateActionPrice11)get_store().add_element_user(PRICDTLS$24);
            return target;
        }
    }
    
    /**
     * Unsets the "PricDtls" element
     */
    public void unsetPricDtls()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(PRICDTLS$24, 0);
        }
    }
    
    /**
     * Gets the "AddtlInf" element
     */
    public tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CorporateActionNarrative13 getAddtlInf()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CorporateActionNarrative13 target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CorporateActionNarrative13)get_store().find_element_user(ADDTLINF$26, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "AddtlInf" element
     */
    public boolean isSetAddtlInf()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(ADDTLINF$26) != 0;
        }
    }
    
    /**
     * Sets the "AddtlInf" element
     */
    public void setAddtlInf(tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CorporateActionNarrative13 addtlInf)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CorporateActionNarrative13 target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CorporateActionNarrative13)get_store().find_element_user(ADDTLINF$26, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CorporateActionNarrative13)get_store().add_element_user(ADDTLINF$26);
            }
            target.set(addtlInf);
        }
    }
    
    /**
     * Appends and returns a new empty "AddtlInf" element
     */
    public tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CorporateActionNarrative13 addNewAddtlInf()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CorporateActionNarrative13 target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CorporateActionNarrative13)get_store().add_element_user(ADDTLINF$26);
            return target;
        }
    }
    
    /**
     * Unsets the "AddtlInf" element
     */
    public void unsetAddtlInf()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(ADDTLINF$26, 0);
        }
    }
}
