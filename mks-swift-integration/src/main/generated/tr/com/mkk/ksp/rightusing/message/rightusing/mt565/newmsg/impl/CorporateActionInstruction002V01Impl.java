/*
 * XML Type:  CorporateActionInstruction.002V01
 * Namespace: http://ksp.mkk.com.tr/rightusing/message/rightusing/MT565/NEWMSG
 * Java type: tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CorporateActionInstruction002V01
 *
 * Automatically generated - do not modify.
 */
package tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.impl;
/**
 * An XML CorporateActionInstruction.002V01(@http://ksp.mkk.com.tr/rightusing/message/rightusing/MT565/NEWMSG).
 *
 * This is a complex type.
 */
public class CorporateActionInstruction002V01Impl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CorporateActionInstruction002V01
{
    private static final long serialVersionUID = 1L;
    
    public CorporateActionInstruction002V01Impl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName ID$0 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/rightusing/message/rightusing/MT565/NEWMSG", "Id");
    private static final javax.xml.namespace.QName CANCINSTRID$2 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/rightusing/message/rightusing/MT565/NEWMSG", "CancInstrId");
    private static final javax.xml.namespace.QName INSTRCXLREQID$4 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/rightusing/message/rightusing/MT565/NEWMSG", "InstrCxlReqId");
    private static final javax.xml.namespace.QName OTHRDOCID$6 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/rightusing/message/rightusing/MT565/NEWMSG", "OthrDocId");
    private static final javax.xml.namespace.QName EVTSLKG$8 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/rightusing/message/rightusing/MT565/NEWMSG", "EvtsLkg");
    private static final javax.xml.namespace.QName CORPACTNGNLINF$10 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/rightusing/message/rightusing/MT565/NEWMSG", "CorpActnGnlInf");
    private static final javax.xml.namespace.QName ACCTDTLS$12 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/rightusing/message/rightusing/MT565/NEWMSG", "AcctDtls");
    private static final javax.xml.namespace.QName BNFCLOWNRDTLS$14 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/rightusing/message/rightusing/MT565/NEWMSG", "BnfclOwnrDtls");
    private static final javax.xml.namespace.QName CORPACTNINSTR$16 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/rightusing/message/rightusing/MT565/NEWMSG", "CorpActnInstr");
    private static final javax.xml.namespace.QName ADDTLINF$18 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/rightusing/message/rightusing/MT565/NEWMSG", "AddtlInf");
    private static final javax.xml.namespace.QName MSGORGTR$20 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/rightusing/message/rightusing/MT565/NEWMSG", "MsgOrgtr");
    private static final javax.xml.namespace.QName MSGRCPT$22 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/rightusing/message/rightusing/MT565/NEWMSG", "MsgRcpt");
    private static final javax.xml.namespace.QName XTNSN$24 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/rightusing/message/rightusing/MT565/NEWMSG", "Xtnsn");
    
    
    /**
     * Gets the "Id" element
     */
    public tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.DocumentIdentification18 getId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.DocumentIdentification18 target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.DocumentIdentification18)get_store().find_element_user(ID$0, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * Sets the "Id" element
     */
    public void setId(tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.DocumentIdentification18 id)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.DocumentIdentification18 target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.DocumentIdentification18)get_store().find_element_user(ID$0, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.DocumentIdentification18)get_store().add_element_user(ID$0);
            }
            target.set(id);
        }
    }
    
    /**
     * Appends and returns a new empty "Id" element
     */
    public tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.DocumentIdentification18 addNewId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.DocumentIdentification18 target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.DocumentIdentification18)get_store().add_element_user(ID$0);
            return target;
        }
    }
    
    /**
     * Gets the "CancInstrId" element
     */
    public tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.DocumentIdentification19 getCancInstrId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.DocumentIdentification19 target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.DocumentIdentification19)get_store().find_element_user(CANCINSTRID$2, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "CancInstrId" element
     */
    public boolean isSetCancInstrId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CANCINSTRID$2) != 0;
        }
    }
    
    /**
     * Sets the "CancInstrId" element
     */
    public void setCancInstrId(tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.DocumentIdentification19 cancInstrId)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.DocumentIdentification19 target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.DocumentIdentification19)get_store().find_element_user(CANCINSTRID$2, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.DocumentIdentification19)get_store().add_element_user(CANCINSTRID$2);
            }
            target.set(cancInstrId);
        }
    }
    
    /**
     * Appends and returns a new empty "CancInstrId" element
     */
    public tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.DocumentIdentification19 addNewCancInstrId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.DocumentIdentification19 target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.DocumentIdentification19)get_store().add_element_user(CANCINSTRID$2);
            return target;
        }
    }
    
    /**
     * Unsets the "CancInstrId" element
     */
    public void unsetCancInstrId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CANCINSTRID$2, 0);
        }
    }
    
    /**
     * Gets the "InstrCxlReqId" element
     */
    public tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.DocumentIdentification19 getInstrCxlReqId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.DocumentIdentification19 target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.DocumentIdentification19)get_store().find_element_user(INSTRCXLREQID$4, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "InstrCxlReqId" element
     */
    public boolean isSetInstrCxlReqId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(INSTRCXLREQID$4) != 0;
        }
    }
    
    /**
     * Sets the "InstrCxlReqId" element
     */
    public void setInstrCxlReqId(tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.DocumentIdentification19 instrCxlReqId)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.DocumentIdentification19 target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.DocumentIdentification19)get_store().find_element_user(INSTRCXLREQID$4, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.DocumentIdentification19)get_store().add_element_user(INSTRCXLREQID$4);
            }
            target.set(instrCxlReqId);
        }
    }
    
    /**
     * Appends and returns a new empty "InstrCxlReqId" element
     */
    public tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.DocumentIdentification19 addNewInstrCxlReqId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.DocumentIdentification19 target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.DocumentIdentification19)get_store().add_element_user(INSTRCXLREQID$4);
            return target;
        }
    }
    
    /**
     * Unsets the "InstrCxlReqId" element
     */
    public void unsetInstrCxlReqId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(INSTRCXLREQID$4, 0);
        }
    }
    
    /**
     * Gets array of all "OthrDocId" elements
     */
    public tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.DocumentIdentification20[] getOthrDocIdArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(OTHRDOCID$6, targetList);
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.DocumentIdentification20[] result = new tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.DocumentIdentification20[targetList.size()];
            targetList.toArray(result);
            return result;
        }
    }
    
    /**
     * Gets ith "OthrDocId" element
     */
    public tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.DocumentIdentification20 getOthrDocIdArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.DocumentIdentification20 target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.DocumentIdentification20)get_store().find_element_user(OTHRDOCID$6, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    /**
     * Returns number of "OthrDocId" element
     */
    public int sizeOfOthrDocIdArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(OTHRDOCID$6);
        }
    }
    
    /**
     * Sets array of all "OthrDocId" element
     */
    public void setOthrDocIdArray(tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.DocumentIdentification20[] othrDocIdArray)
    {
        synchronized (monitor())
        {
            check_orphaned();
            arraySetterHelper(othrDocIdArray, OTHRDOCID$6);
        }
    }
    
    /**
     * Sets ith "OthrDocId" element
     */
    public void setOthrDocIdArray(int i, tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.DocumentIdentification20 othrDocId)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.DocumentIdentification20 target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.DocumentIdentification20)get_store().find_element_user(OTHRDOCID$6, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            target.set(othrDocId);
        }
    }
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "OthrDocId" element
     */
    public tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.DocumentIdentification20 insertNewOthrDocId(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.DocumentIdentification20 target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.DocumentIdentification20)get_store().insert_element_user(OTHRDOCID$6, i);
            return target;
        }
    }
    
    /**
     * Appends and returns a new empty value (as xml) as the last "OthrDocId" element
     */
    public tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.DocumentIdentification20 addNewOthrDocId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.DocumentIdentification20 target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.DocumentIdentification20)get_store().add_element_user(OTHRDOCID$6);
            return target;
        }
    }
    
    /**
     * Removes the ith "OthrDocId" element
     */
    public void removeOthrDocId(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(OTHRDOCID$6, i);
        }
    }
    
    /**
     * Gets array of all "EvtsLkg" elements
     */
    public tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CorporateActionEventReference2[] getEvtsLkgArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(EVTSLKG$8, targetList);
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CorporateActionEventReference2[] result = new tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CorporateActionEventReference2[targetList.size()];
            targetList.toArray(result);
            return result;
        }
    }
    
    /**
     * Gets ith "EvtsLkg" element
     */
    public tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CorporateActionEventReference2 getEvtsLkgArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CorporateActionEventReference2 target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CorporateActionEventReference2)get_store().find_element_user(EVTSLKG$8, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    /**
     * Returns number of "EvtsLkg" element
     */
    public int sizeOfEvtsLkgArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(EVTSLKG$8);
        }
    }
    
    /**
     * Sets array of all "EvtsLkg" element
     */
    public void setEvtsLkgArray(tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CorporateActionEventReference2[] evtsLkgArray)
    {
        synchronized (monitor())
        {
            check_orphaned();
            arraySetterHelper(evtsLkgArray, EVTSLKG$8);
        }
    }
    
    /**
     * Sets ith "EvtsLkg" element
     */
    public void setEvtsLkgArray(int i, tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CorporateActionEventReference2 evtsLkg)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CorporateActionEventReference2 target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CorporateActionEventReference2)get_store().find_element_user(EVTSLKG$8, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            target.set(evtsLkg);
        }
    }
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "EvtsLkg" element
     */
    public tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CorporateActionEventReference2 insertNewEvtsLkg(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CorporateActionEventReference2 target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CorporateActionEventReference2)get_store().insert_element_user(EVTSLKG$8, i);
            return target;
        }
    }
    
    /**
     * Appends and returns a new empty value (as xml) as the last "EvtsLkg" element
     */
    public tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CorporateActionEventReference2 addNewEvtsLkg()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CorporateActionEventReference2 target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CorporateActionEventReference2)get_store().add_element_user(EVTSLKG$8);
            return target;
        }
    }
    
    /**
     * Removes the ith "EvtsLkg" element
     */
    public void removeEvtsLkg(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(EVTSLKG$8, i);
        }
    }
    
    /**
     * Gets the "CorpActnGnlInf" element
     */
    public tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CorporateActionGeneralInformation15 getCorpActnGnlInf()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CorporateActionGeneralInformation15 target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CorporateActionGeneralInformation15)get_store().find_element_user(CORPACTNGNLINF$10, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * Sets the "CorpActnGnlInf" element
     */
    public void setCorpActnGnlInf(tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CorporateActionGeneralInformation15 corpActnGnlInf)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CorporateActionGeneralInformation15 target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CorporateActionGeneralInformation15)get_store().find_element_user(CORPACTNGNLINF$10, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CorporateActionGeneralInformation15)get_store().add_element_user(CORPACTNGNLINF$10);
            }
            target.set(corpActnGnlInf);
        }
    }
    
    /**
     * Appends and returns a new empty "CorpActnGnlInf" element
     */
    public tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CorporateActionGeneralInformation15 addNewCorpActnGnlInf()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CorporateActionGeneralInformation15 target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CorporateActionGeneralInformation15)get_store().add_element_user(CORPACTNGNLINF$10);
            return target;
        }
    }
    
    /**
     * Gets the "AcctDtls" element
     */
    public tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.AccountAndBalance5 getAcctDtls()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.AccountAndBalance5 target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.AccountAndBalance5)get_store().find_element_user(ACCTDTLS$12, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * Sets the "AcctDtls" element
     */
    public void setAcctDtls(tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.AccountAndBalance5 acctDtls)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.AccountAndBalance5 target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.AccountAndBalance5)get_store().find_element_user(ACCTDTLS$12, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.AccountAndBalance5)get_store().add_element_user(ACCTDTLS$12);
            }
            target.set(acctDtls);
        }
    }
    
    /**
     * Appends and returns a new empty "AcctDtls" element
     */
    public tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.AccountAndBalance5 addNewAcctDtls()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.AccountAndBalance5 target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.AccountAndBalance5)get_store().add_element_user(ACCTDTLS$12);
            return target;
        }
    }
    
    /**
     * Gets array of all "BnfclOwnrDtls" elements
     */
    public tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.PartyIdentification34[] getBnfclOwnrDtlsArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(BNFCLOWNRDTLS$14, targetList);
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.PartyIdentification34[] result = new tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.PartyIdentification34[targetList.size()];
            targetList.toArray(result);
            return result;
        }
    }
    
    /**
     * Gets ith "BnfclOwnrDtls" element
     */
    public tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.PartyIdentification34 getBnfclOwnrDtlsArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.PartyIdentification34 target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.PartyIdentification34)get_store().find_element_user(BNFCLOWNRDTLS$14, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    /**
     * Returns number of "BnfclOwnrDtls" element
     */
    public int sizeOfBnfclOwnrDtlsArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(BNFCLOWNRDTLS$14);
        }
    }
    
    /**
     * Sets array of all "BnfclOwnrDtls" element
     */
    public void setBnfclOwnrDtlsArray(tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.PartyIdentification34[] bnfclOwnrDtlsArray)
    {
        synchronized (monitor())
        {
            check_orphaned();
            arraySetterHelper(bnfclOwnrDtlsArray, BNFCLOWNRDTLS$14);
        }
    }
    
    /**
     * Sets ith "BnfclOwnrDtls" element
     */
    public void setBnfclOwnrDtlsArray(int i, tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.PartyIdentification34 bnfclOwnrDtls)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.PartyIdentification34 target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.PartyIdentification34)get_store().find_element_user(BNFCLOWNRDTLS$14, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            target.set(bnfclOwnrDtls);
        }
    }
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "BnfclOwnrDtls" element
     */
    public tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.PartyIdentification34 insertNewBnfclOwnrDtls(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.PartyIdentification34 target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.PartyIdentification34)get_store().insert_element_user(BNFCLOWNRDTLS$14, i);
            return target;
        }
    }
    
    /**
     * Appends and returns a new empty value (as xml) as the last "BnfclOwnrDtls" element
     */
    public tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.PartyIdentification34 addNewBnfclOwnrDtls()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.PartyIdentification34 target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.PartyIdentification34)get_store().add_element_user(BNFCLOWNRDTLS$14);
            return target;
        }
    }
    
    /**
     * Removes the ith "BnfclOwnrDtls" element
     */
    public void removeBnfclOwnrDtls(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(BNFCLOWNRDTLS$14, i);
        }
    }
    
    /**
     * Gets the "CorpActnInstr" element
     */
    public tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CorporateActionOption13 getCorpActnInstr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CorporateActionOption13 target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CorporateActionOption13)get_store().find_element_user(CORPACTNINSTR$16, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * Sets the "CorpActnInstr" element
     */
    public void setCorpActnInstr(tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CorporateActionOption13 corpActnInstr)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CorporateActionOption13 target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CorporateActionOption13)get_store().find_element_user(CORPACTNINSTR$16, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CorporateActionOption13)get_store().add_element_user(CORPACTNINSTR$16);
            }
            target.set(corpActnInstr);
        }
    }
    
    /**
     * Appends and returns a new empty "CorpActnInstr" element
     */
    public tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CorporateActionOption13 addNewCorpActnInstr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CorporateActionOption13 target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CorporateActionOption13)get_store().add_element_user(CORPACTNINSTR$16);
            return target;
        }
    }
    
    /**
     * Gets the "AddtlInf" element
     */
    public tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CorporateActionNarrative12 getAddtlInf()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CorporateActionNarrative12 target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CorporateActionNarrative12)get_store().find_element_user(ADDTLINF$18, 0);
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
            return get_store().count_elements(ADDTLINF$18) != 0;
        }
    }
    
    /**
     * Sets the "AddtlInf" element
     */
    public void setAddtlInf(tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CorporateActionNarrative12 addtlInf)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CorporateActionNarrative12 target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CorporateActionNarrative12)get_store().find_element_user(ADDTLINF$18, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CorporateActionNarrative12)get_store().add_element_user(ADDTLINF$18);
            }
            target.set(addtlInf);
        }
    }
    
    /**
     * Appends and returns a new empty "AddtlInf" element
     */
    public tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CorporateActionNarrative12 addNewAddtlInf()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CorporateActionNarrative12 target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CorporateActionNarrative12)get_store().add_element_user(ADDTLINF$18);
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
            get_store().remove_element(ADDTLINF$18, 0);
        }
    }
    
    /**
     * Gets the "MsgOrgtr" element
     */
    public tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.PartyIdentification16Choice getMsgOrgtr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.PartyIdentification16Choice target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.PartyIdentification16Choice)get_store().find_element_user(MSGORGTR$20, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "MsgOrgtr" element
     */
    public boolean isSetMsgOrgtr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(MSGORGTR$20) != 0;
        }
    }
    
    /**
     * Sets the "MsgOrgtr" element
     */
    public void setMsgOrgtr(tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.PartyIdentification16Choice msgOrgtr)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.PartyIdentification16Choice target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.PartyIdentification16Choice)get_store().find_element_user(MSGORGTR$20, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.PartyIdentification16Choice)get_store().add_element_user(MSGORGTR$20);
            }
            target.set(msgOrgtr);
        }
    }
    
    /**
     * Appends and returns a new empty "MsgOrgtr" element
     */
    public tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.PartyIdentification16Choice addNewMsgOrgtr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.PartyIdentification16Choice target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.PartyIdentification16Choice)get_store().add_element_user(MSGORGTR$20);
            return target;
        }
    }
    
    /**
     * Unsets the "MsgOrgtr" element
     */
    public void unsetMsgOrgtr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(MSGORGTR$20, 0);
        }
    }
    
    /**
     * Gets the "MsgRcpt" element
     */
    public tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.PartyIdentification16Choice getMsgRcpt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.PartyIdentification16Choice target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.PartyIdentification16Choice)get_store().find_element_user(MSGRCPT$22, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "MsgRcpt" element
     */
    public boolean isSetMsgRcpt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(MSGRCPT$22) != 0;
        }
    }
    
    /**
     * Sets the "MsgRcpt" element
     */
    public void setMsgRcpt(tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.PartyIdentification16Choice msgRcpt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.PartyIdentification16Choice target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.PartyIdentification16Choice)get_store().find_element_user(MSGRCPT$22, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.PartyIdentification16Choice)get_store().add_element_user(MSGRCPT$22);
            }
            target.set(msgRcpt);
        }
    }
    
    /**
     * Appends and returns a new empty "MsgRcpt" element
     */
    public tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.PartyIdentification16Choice addNewMsgRcpt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.PartyIdentification16Choice target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.PartyIdentification16Choice)get_store().add_element_user(MSGRCPT$22);
            return target;
        }
    }
    
    /**
     * Unsets the "MsgRcpt" element
     */
    public void unsetMsgRcpt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(MSGRCPT$22, 0);
        }
    }
    
    /**
     * Gets array of all "Xtnsn" elements
     */
    public tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.Extension2[] getXtnsnArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(XTNSN$24, targetList);
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.Extension2[] result = new tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.Extension2[targetList.size()];
            targetList.toArray(result);
            return result;
        }
    }
    
    /**
     * Gets ith "Xtnsn" element
     */
    public tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.Extension2 getXtnsnArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.Extension2 target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.Extension2)get_store().find_element_user(XTNSN$24, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    /**
     * Returns number of "Xtnsn" element
     */
    public int sizeOfXtnsnArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(XTNSN$24);
        }
    }
    
    /**
     * Sets array of all "Xtnsn" element
     */
    public void setXtnsnArray(tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.Extension2[] xtnsnArray)
    {
        synchronized (monitor())
        {
            check_orphaned();
            arraySetterHelper(xtnsnArray, XTNSN$24);
        }
    }
    
    /**
     * Sets ith "Xtnsn" element
     */
    public void setXtnsnArray(int i, tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.Extension2 xtnsn)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.Extension2 target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.Extension2)get_store().find_element_user(XTNSN$24, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            target.set(xtnsn);
        }
    }
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "Xtnsn" element
     */
    public tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.Extension2 insertNewXtnsn(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.Extension2 target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.Extension2)get_store().insert_element_user(XTNSN$24, i);
            return target;
        }
    }
    
    /**
     * Appends and returns a new empty value (as xml) as the last "Xtnsn" element
     */
    public tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.Extension2 addNewXtnsn()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.Extension2 target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.Extension2)get_store().add_element_user(XTNSN$24);
            return target;
        }
    }
    
    /**
     * Removes the ith "Xtnsn" element
     */
    public void removeXtnsn(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(XTNSN$24, i);
        }
    }
}
