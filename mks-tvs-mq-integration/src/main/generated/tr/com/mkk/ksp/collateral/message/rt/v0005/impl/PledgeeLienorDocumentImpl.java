/*
 * An XML document type.
 * Localname: PledgeeLienor
 * Namespace: http://ksp.mkk.com.tr/collateral/message/RT/v0_005
 * Java type: tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument
 *
 * Automatically generated - do not modify.
 */
package tr.com.mkk.ksp.collateral.message.rt.v0005.impl;
/**
 * A document containing one PledgeeLienor(@http://ksp.mkk.com.tr/collateral/message/RT/v0_005) element.
 *
 * This is a complex type.
 */
public class PledgeeLienorDocumentImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument
{
    private static final long serialVersionUID = 1L;
    
    public PledgeeLienorDocumentImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName PLEDGEELIENOR$0 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/collateral/message/RT/v0_005", "PledgeeLienor");
    
    
    /**
     * Gets the "PledgeeLienor" element
     */
    public tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor getPledgeeLienor()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor target = null;
            target = (tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor)get_store().find_element_user(PLEDGEELIENOR$0, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * Sets the "PledgeeLienor" element
     */
    public void setPledgeeLienor(tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor pledgeeLienor)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor target = null;
            target = (tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor)get_store().find_element_user(PLEDGEELIENOR$0, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor)get_store().add_element_user(PLEDGEELIENOR$0);
            }
            target.set(pledgeeLienor);
        }
    }
    
    /**
     * Appends and returns a new empty "PledgeeLienor" element
     */
    public tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor addNewPledgeeLienor()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor target = null;
            target = (tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor)get_store().add_element_user(PLEDGEELIENOR$0);
            return target;
        }
    }
    /**
     * An XML PledgeeLienor(@http://ksp.mkk.com.tr/collateral/message/RT/v0_005).
     *
     * This is a complex type.
     */
    public static class PledgeeLienorImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor
    {
        private static final long serialVersionUID = 1L;
        
        public PledgeeLienorImpl(org.apache.xmlbeans.SchemaType sType)
        {
            super(sType);
        }
        
        private static final javax.xml.namespace.QName ROOTMSG$0 = 
            new javax.xml.namespace.QName("http://ksp.mkk.com.tr/collateral/message/RT/v0_005", "RootMsg");
        private static final javax.xml.namespace.QName PLEDGEELIENORBODY$2 = 
            new javax.xml.namespace.QName("http://ksp.mkk.com.tr/collateral/message/RT/v0_005", "PledgeeLienorBody");
        
        
        /**
         * Gets the "RootMsg" element
         */
        public tr.com.mkk.ksp.common.message.v0005.AbstractMessageType getRootMsg()
        {
            synchronized (monitor())
            {
                check_orphaned();
                tr.com.mkk.ksp.common.message.v0005.AbstractMessageType target = null;
                target = (tr.com.mkk.ksp.common.message.v0005.AbstractMessageType)get_store().find_element_user(ROOTMSG$0, 0);
                if (target == null)
                {
                    return null;
                }
                return target;
            }
        }
        
        /**
         * Sets the "RootMsg" element
         */
        public void setRootMsg(tr.com.mkk.ksp.common.message.v0005.AbstractMessageType rootMsg)
        {
            synchronized (monitor())
            {
                check_orphaned();
                tr.com.mkk.ksp.common.message.v0005.AbstractMessageType target = null;
                target = (tr.com.mkk.ksp.common.message.v0005.AbstractMessageType)get_store().find_element_user(ROOTMSG$0, 0);
                if (target == null)
                {
                    target = (tr.com.mkk.ksp.common.message.v0005.AbstractMessageType)get_store().add_element_user(ROOTMSG$0);
                }
                target.set(rootMsg);
            }
        }
        
        /**
         * Appends and returns a new empty "RootMsg" element
         */
        public tr.com.mkk.ksp.common.message.v0005.AbstractMessageType addNewRootMsg()
        {
            synchronized (monitor())
            {
                check_orphaned();
                tr.com.mkk.ksp.common.message.v0005.AbstractMessageType target = null;
                target = (tr.com.mkk.ksp.common.message.v0005.AbstractMessageType)get_store().add_element_user(ROOTMSG$0);
                return target;
            }
        }
        
        /**
         * Gets the "PledgeeLienorBody" element
         */
        public tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody getPledgeeLienorBody()
        {
            synchronized (monitor())
            {
                check_orphaned();
                tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody target = null;
                target = (tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody)get_store().find_element_user(PLEDGEELIENORBODY$2, 0);
                if (target == null)
                {
                    return null;
                }
                return target;
            }
        }
        
        /**
         * Sets the "PledgeeLienorBody" element
         */
        public void setPledgeeLienorBody(tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody pledgeeLienorBody)
        {
            synchronized (monitor())
            {
                check_orphaned();
                tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody target = null;
                target = (tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody)get_store().find_element_user(PLEDGEELIENORBODY$2, 0);
                if (target == null)
                {
                    target = (tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody)get_store().add_element_user(PLEDGEELIENORBODY$2);
                }
                target.set(pledgeeLienorBody);
            }
        }
        
        /**
         * Appends and returns a new empty "PledgeeLienorBody" element
         */
        public tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody addNewPledgeeLienorBody()
        {
            synchronized (monitor())
            {
                check_orphaned();
                tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody target = null;
                target = (tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody)get_store().add_element_user(PLEDGEELIENORBODY$2);
                return target;
            }
        }
        /**
         * An XML PledgeeLienorBody(@http://ksp.mkk.com.tr/collateral/message/RT/v0_005).
         *
         * This is a complex type.
         */
        public static class PledgeeLienorBodyImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody
        {
            private static final long serialVersionUID = 1L;
            
            public PledgeeLienorBodyImpl(org.apache.xmlbeans.SchemaType sType)
            {
                super(sType);
            }
            
            private static final javax.xml.namespace.QName NEWPL$0 = 
                new javax.xml.namespace.QName("http://ksp.mkk.com.tr/collateral/message/RT/v0_005", "NewPL");
            private static final javax.xml.namespace.QName EXITPL$2 = 
                new javax.xml.namespace.QName("http://ksp.mkk.com.tr/collateral/message/RT/v0_005", "ExitPL");
            private static final javax.xml.namespace.QName SELLPL$4 = 
                new javax.xml.namespace.QName("http://ksp.mkk.com.tr/collateral/message/RT/v0_005", "SellPL");
            private static final javax.xml.namespace.QName SOLDCANCELPL$6 = 
                new javax.xml.namespace.QName("http://ksp.mkk.com.tr/collateral/message/RT/v0_005", "SoldCancelPL");
            private static final javax.xml.namespace.QName PRORATABLESELL$8 = 
                new javax.xml.namespace.QName("http://ksp.mkk.com.tr/collateral/message/RT/v0_005", "ProratableSell");
            private static final javax.xml.namespace.QName PROCESSPL$10 = 
                new javax.xml.namespace.QName("http://ksp.mkk.com.tr/collateral/message/RT/v0_005", "ProcessPL");
            private static final javax.xml.namespace.QName CSVCONTENT$12 = 
                new javax.xml.namespace.QName("http://ksp.mkk.com.tr/collateral/message/RT/v0_005", "CSVContent");
            private static final javax.xml.namespace.QName REQUESTINTERNALTRANSFEROFCOLLATERAL$14 = 
                new javax.xml.namespace.QName("http://ksp.mkk.com.tr/collateral/message/RT/v0_005", "RequestInternalTransferOfCollateral");
            private static final javax.xml.namespace.QName REQUESTBACKUPMBRTRANSFEROFCOLLATERAL$16 = 
                new javax.xml.namespace.QName("http://ksp.mkk.com.tr/collateral/message/RT/v0_005", "RequestBackUpMbrTransferOfCollateral");
            
            
            /**
             * Gets the "NewPL" element
             */
            public tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.NewPL getNewPL()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.NewPL target = null;
                    target = (tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.NewPL)get_store().find_element_user(NEWPL$0, 0);
                    if (target == null)
                    {
                      return null;
                    }
                    return target;
                }
            }
            
            /**
             * True if has "NewPL" element
             */
            public boolean isSetNewPL()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    return get_store().count_elements(NEWPL$0) != 0;
                }
            }
            
            /**
             * Sets the "NewPL" element
             */
            public void setNewPL(tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.NewPL newPL)
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.NewPL target = null;
                    target = (tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.NewPL)get_store().find_element_user(NEWPL$0, 0);
                    if (target == null)
                    {
                      target = (tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.NewPL)get_store().add_element_user(NEWPL$0);
                    }
                    target.set(newPL);
                }
            }
            
            /**
             * Appends and returns a new empty "NewPL" element
             */
            public tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.NewPL addNewNewPL()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.NewPL target = null;
                    target = (tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.NewPL)get_store().add_element_user(NEWPL$0);
                    return target;
                }
            }
            
            /**
             * Unsets the "NewPL" element
             */
            public void unsetNewPL()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    get_store().remove_element(NEWPL$0, 0);
                }
            }
            
            /**
             * Gets the "ExitPL" element
             */
            public tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.ExitPL getExitPL()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.ExitPL target = null;
                    target = (tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.ExitPL)get_store().find_element_user(EXITPL$2, 0);
                    if (target == null)
                    {
                      return null;
                    }
                    return target;
                }
            }
            
            /**
             * True if has "ExitPL" element
             */
            public boolean isSetExitPL()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    return get_store().count_elements(EXITPL$2) != 0;
                }
            }
            
            /**
             * Sets the "ExitPL" element
             */
            public void setExitPL(tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.ExitPL exitPL)
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.ExitPL target = null;
                    target = (tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.ExitPL)get_store().find_element_user(EXITPL$2, 0);
                    if (target == null)
                    {
                      target = (tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.ExitPL)get_store().add_element_user(EXITPL$2);
                    }
                    target.set(exitPL);
                }
            }
            
            /**
             * Appends and returns a new empty "ExitPL" element
             */
            public tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.ExitPL addNewExitPL()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.ExitPL target = null;
                    target = (tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.ExitPL)get_store().add_element_user(EXITPL$2);
                    return target;
                }
            }
            
            /**
             * Unsets the "ExitPL" element
             */
            public void unsetExitPL()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    get_store().remove_element(EXITPL$2, 0);
                }
            }
            
            /**
             * Gets the "SellPL" element
             */
            public tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.SellPL getSellPL()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.SellPL target = null;
                    target = (tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.SellPL)get_store().find_element_user(SELLPL$4, 0);
                    if (target == null)
                    {
                      return null;
                    }
                    return target;
                }
            }
            
            /**
             * True if has "SellPL" element
             */
            public boolean isSetSellPL()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    return get_store().count_elements(SELLPL$4) != 0;
                }
            }
            
            /**
             * Sets the "SellPL" element
             */
            public void setSellPL(tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.SellPL sellPL)
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.SellPL target = null;
                    target = (tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.SellPL)get_store().find_element_user(SELLPL$4, 0);
                    if (target == null)
                    {
                      target = (tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.SellPL)get_store().add_element_user(SELLPL$4);
                    }
                    target.set(sellPL);
                }
            }
            
            /**
             * Appends and returns a new empty "SellPL" element
             */
            public tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.SellPL addNewSellPL()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.SellPL target = null;
                    target = (tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.SellPL)get_store().add_element_user(SELLPL$4);
                    return target;
                }
            }
            
            /**
             * Unsets the "SellPL" element
             */
            public void unsetSellPL()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    get_store().remove_element(SELLPL$4, 0);
                }
            }
            
            /**
             * Gets the "SoldCancelPL" element
             */
            public tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.SoldCancelPL getSoldCancelPL()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.SoldCancelPL target = null;
                    target = (tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.SoldCancelPL)get_store().find_element_user(SOLDCANCELPL$6, 0);
                    if (target == null)
                    {
                      return null;
                    }
                    return target;
                }
            }
            
            /**
             * True if has "SoldCancelPL" element
             */
            public boolean isSetSoldCancelPL()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    return get_store().count_elements(SOLDCANCELPL$6) != 0;
                }
            }
            
            /**
             * Sets the "SoldCancelPL" element
             */
            public void setSoldCancelPL(tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.SoldCancelPL soldCancelPL)
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.SoldCancelPL target = null;
                    target = (tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.SoldCancelPL)get_store().find_element_user(SOLDCANCELPL$6, 0);
                    if (target == null)
                    {
                      target = (tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.SoldCancelPL)get_store().add_element_user(SOLDCANCELPL$6);
                    }
                    target.set(soldCancelPL);
                }
            }
            
            /**
             * Appends and returns a new empty "SoldCancelPL" element
             */
            public tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.SoldCancelPL addNewSoldCancelPL()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.SoldCancelPL target = null;
                    target = (tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.SoldCancelPL)get_store().add_element_user(SOLDCANCELPL$6);
                    return target;
                }
            }
            
            /**
             * Unsets the "SoldCancelPL" element
             */
            public void unsetSoldCancelPL()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    get_store().remove_element(SOLDCANCELPL$6, 0);
                }
            }
            
            /**
             * Gets the "ProratableSell" element
             */
            public tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.ProratableSell getProratableSell()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.ProratableSell target = null;
                    target = (tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.ProratableSell)get_store().find_element_user(PRORATABLESELL$8, 0);
                    if (target == null)
                    {
                      return null;
                    }
                    return target;
                }
            }
            
            /**
             * True if has "ProratableSell" element
             */
            public boolean isSetProratableSell()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    return get_store().count_elements(PRORATABLESELL$8) != 0;
                }
            }
            
            /**
             * Sets the "ProratableSell" element
             */
            public void setProratableSell(tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.ProratableSell proratableSell)
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.ProratableSell target = null;
                    target = (tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.ProratableSell)get_store().find_element_user(PRORATABLESELL$8, 0);
                    if (target == null)
                    {
                      target = (tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.ProratableSell)get_store().add_element_user(PRORATABLESELL$8);
                    }
                    target.set(proratableSell);
                }
            }
            
            /**
             * Appends and returns a new empty "ProratableSell" element
             */
            public tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.ProratableSell addNewProratableSell()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.ProratableSell target = null;
                    target = (tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.ProratableSell)get_store().add_element_user(PRORATABLESELL$8);
                    return target;
                }
            }
            
            /**
             * Unsets the "ProratableSell" element
             */
            public void unsetProratableSell()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    get_store().remove_element(PRORATABLESELL$8, 0);
                }
            }
            
            /**
             * Gets array of all "ProcessPL" elements
             */
            public tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.ProcessPL[] getProcessPLArray()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    java.util.List targetList = new java.util.ArrayList();
                    get_store().find_all_element_users(PROCESSPL$10, targetList);
                    tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.ProcessPL[] result = new tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.ProcessPL[targetList.size()];
                    targetList.toArray(result);
                    return result;
                }
            }
            
            /**
             * Gets ith "ProcessPL" element
             */
            public tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.ProcessPL getProcessPLArray(int i)
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.ProcessPL target = null;
                    target = (tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.ProcessPL)get_store().find_element_user(PROCESSPL$10, i);
                    if (target == null)
                    {
                      throw new IndexOutOfBoundsException();
                    }
                    return target;
                }
            }
            
            /**
             * Returns number of "ProcessPL" element
             */
            public int sizeOfProcessPLArray()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    return get_store().count_elements(PROCESSPL$10);
                }
            }
            
            /**
             * Sets array of all "ProcessPL" element
             */
            public void setProcessPLArray(tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.ProcessPL[] processPLArray)
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    arraySetterHelper(processPLArray, PROCESSPL$10);
                }
            }
            
            /**
             * Sets ith "ProcessPL" element
             */
            public void setProcessPLArray(int i, tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.ProcessPL processPL)
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.ProcessPL target = null;
                    target = (tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.ProcessPL)get_store().find_element_user(PROCESSPL$10, i);
                    if (target == null)
                    {
                      throw new IndexOutOfBoundsException();
                    }
                    target.set(processPL);
                }
            }
            
            /**
             * Inserts and returns a new empty value (as xml) as the ith "ProcessPL" element
             */
            public tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.ProcessPL insertNewProcessPL(int i)
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.ProcessPL target = null;
                    target = (tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.ProcessPL)get_store().insert_element_user(PROCESSPL$10, i);
                    return target;
                }
            }
            
            /**
             * Appends and returns a new empty value (as xml) as the last "ProcessPL" element
             */
            public tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.ProcessPL addNewProcessPL()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.ProcessPL target = null;
                    target = (tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.ProcessPL)get_store().add_element_user(PROCESSPL$10);
                    return target;
                }
            }
            
            /**
             * Removes the ith "ProcessPL" element
             */
            public void removeProcessPL(int i)
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    get_store().remove_element(PROCESSPL$10, i);
                }
            }
            
            /**
             * Gets the "CSVContent" element
             */
            public java.lang.String getCSVContent()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    org.apache.xmlbeans.SimpleValue target = null;
                    target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CSVCONTENT$12, 0);
                    if (target == null)
                    {
                      return null;
                    }
                    return target.getStringValue();
                }
            }
            
            /**
             * Gets (as xml) the "CSVContent" element
             */
            public org.apache.xmlbeans.XmlString xgetCSVContent()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    org.apache.xmlbeans.XmlString target = null;
                    target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(CSVCONTENT$12, 0);
                    return target;
                }
            }
            
            /**
             * True if has "CSVContent" element
             */
            public boolean isSetCSVContent()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    return get_store().count_elements(CSVCONTENT$12) != 0;
                }
            }
            
            /**
             * Sets the "CSVContent" element
             */
            public void setCSVContent(java.lang.String csvContent)
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    org.apache.xmlbeans.SimpleValue target = null;
                    target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CSVCONTENT$12, 0);
                    if (target == null)
                    {
                      target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CSVCONTENT$12);
                    }
                    target.setStringValue(csvContent);
                }
            }
            
            /**
             * Sets (as xml) the "CSVContent" element
             */
            public void xsetCSVContent(org.apache.xmlbeans.XmlString csvContent)
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    org.apache.xmlbeans.XmlString target = null;
                    target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(CSVCONTENT$12, 0);
                    if (target == null)
                    {
                      target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(CSVCONTENT$12);
                    }
                    target.set(csvContent);
                }
            }
            
            /**
             * Unsets the "CSVContent" element
             */
            public void unsetCSVContent()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    get_store().remove_element(CSVCONTENT$12, 0);
                }
            }
            
            /**
             * Gets the "RequestInternalTransferOfCollateral" element
             */
            public tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.RequestInternalTransferOfCollateral getRequestInternalTransferOfCollateral()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.RequestInternalTransferOfCollateral target = null;
                    target = (tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.RequestInternalTransferOfCollateral)get_store().find_element_user(REQUESTINTERNALTRANSFEROFCOLLATERAL$14, 0);
                    if (target == null)
                    {
                      return null;
                    }
                    return target;
                }
            }
            
            /**
             * True if has "RequestInternalTransferOfCollateral" element
             */
            public boolean isSetRequestInternalTransferOfCollateral()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    return get_store().count_elements(REQUESTINTERNALTRANSFEROFCOLLATERAL$14) != 0;
                }
            }
            
            /**
             * Sets the "RequestInternalTransferOfCollateral" element
             */
            public void setRequestInternalTransferOfCollateral(tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.RequestInternalTransferOfCollateral requestInternalTransferOfCollateral)
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.RequestInternalTransferOfCollateral target = null;
                    target = (tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.RequestInternalTransferOfCollateral)get_store().find_element_user(REQUESTINTERNALTRANSFEROFCOLLATERAL$14, 0);
                    if (target == null)
                    {
                      target = (tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.RequestInternalTransferOfCollateral)get_store().add_element_user(REQUESTINTERNALTRANSFEROFCOLLATERAL$14);
                    }
                    target.set(requestInternalTransferOfCollateral);
                }
            }
            
            /**
             * Appends and returns a new empty "RequestInternalTransferOfCollateral" element
             */
            public tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.RequestInternalTransferOfCollateral addNewRequestInternalTransferOfCollateral()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.RequestInternalTransferOfCollateral target = null;
                    target = (tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.RequestInternalTransferOfCollateral)get_store().add_element_user(REQUESTINTERNALTRANSFEROFCOLLATERAL$14);
                    return target;
                }
            }
            
            /**
             * Unsets the "RequestInternalTransferOfCollateral" element
             */
            public void unsetRequestInternalTransferOfCollateral()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    get_store().remove_element(REQUESTINTERNALTRANSFEROFCOLLATERAL$14, 0);
                }
            }
            
            /**
             * Gets the "RequestBackUpMbrTransferOfCollateral" element
             */
            public tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.RequestBackUpMbrTransferOfCollateral getRequestBackUpMbrTransferOfCollateral()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.RequestBackUpMbrTransferOfCollateral target = null;
                    target = (tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.RequestBackUpMbrTransferOfCollateral)get_store().find_element_user(REQUESTBACKUPMBRTRANSFEROFCOLLATERAL$16, 0);
                    if (target == null)
                    {
                      return null;
                    }
                    return target;
                }
            }
            
            /**
             * True if has "RequestBackUpMbrTransferOfCollateral" element
             */
            public boolean isSetRequestBackUpMbrTransferOfCollateral()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    return get_store().count_elements(REQUESTBACKUPMBRTRANSFEROFCOLLATERAL$16) != 0;
                }
            }
            
            /**
             * Sets the "RequestBackUpMbrTransferOfCollateral" element
             */
            public void setRequestBackUpMbrTransferOfCollateral(tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.RequestBackUpMbrTransferOfCollateral requestBackUpMbrTransferOfCollateral)
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.RequestBackUpMbrTransferOfCollateral target = null;
                    target = (tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.RequestBackUpMbrTransferOfCollateral)get_store().find_element_user(REQUESTBACKUPMBRTRANSFEROFCOLLATERAL$16, 0);
                    if (target == null)
                    {
                      target = (tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.RequestBackUpMbrTransferOfCollateral)get_store().add_element_user(REQUESTBACKUPMBRTRANSFEROFCOLLATERAL$16);
                    }
                    target.set(requestBackUpMbrTransferOfCollateral);
                }
            }
            
            /**
             * Appends and returns a new empty "RequestBackUpMbrTransferOfCollateral" element
             */
            public tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.RequestBackUpMbrTransferOfCollateral addNewRequestBackUpMbrTransferOfCollateral()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.RequestBackUpMbrTransferOfCollateral target = null;
                    target = (tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.RequestBackUpMbrTransferOfCollateral)get_store().add_element_user(REQUESTBACKUPMBRTRANSFEROFCOLLATERAL$16);
                    return target;
                }
            }
            
            /**
             * Unsets the "RequestBackUpMbrTransferOfCollateral" element
             */
            public void unsetRequestBackUpMbrTransferOfCollateral()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    get_store().remove_element(REQUESTBACKUPMBRTRANSFEROFCOLLATERAL$16, 0);
                }
            }
            /**
             * An XML NewPL(@http://ksp.mkk.com.tr/collateral/message/RT/v0_005).
             *
             * This is a complex type.
             */
            public static class NewPLImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.NewPL
            {
                private static final long serialVersionUID = 1L;
                
                public NewPLImpl(org.apache.xmlbeans.SchemaType sType)
                {
                    super(sType);
                }
                
                private static final javax.xml.namespace.QName NEWPLENTRY$0 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/collateral/message/RT/v0_005", "NewPLEntry");
                
                
                /**
                 * Gets the "NewPLEntry" element
                 */
                public tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.NewPL.NewPLEntry getNewPLEntry()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.NewPL.NewPLEntry target = null;
                      target = (tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.NewPL.NewPLEntry)get_store().find_element_user(NEWPLENTRY$0, 0);
                      if (target == null)
                      {
                        return null;
                      }
                      return target;
                    }
                }
                
                /**
                 * Sets the "NewPLEntry" element
                 */
                public void setNewPLEntry(tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.NewPL.NewPLEntry newPLEntry)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.NewPL.NewPLEntry target = null;
                      target = (tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.NewPL.NewPLEntry)get_store().find_element_user(NEWPLENTRY$0, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.NewPL.NewPLEntry)get_store().add_element_user(NEWPLENTRY$0);
                      }
                      target.set(newPLEntry);
                    }
                }
                
                /**
                 * Appends and returns a new empty "NewPLEntry" element
                 */
                public tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.NewPL.NewPLEntry addNewNewPLEntry()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.NewPL.NewPLEntry target = null;
                      target = (tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.NewPL.NewPLEntry)get_store().add_element_user(NEWPLENTRY$0);
                      return target;
                    }
                }
                /**
                 * An XML NewPLEntry(@http://ksp.mkk.com.tr/collateral/message/RT/v0_005).
                 *
                 * This is a complex type.
                 */
                public static class NewPLEntryImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.NewPL.NewPLEntry
                {
                    private static final long serialVersionUID = 1L;
                    
                    public NewPLEntryImpl(org.apache.xmlbeans.SchemaType sType)
                    {
                      super(sType);
                    }
                    
                    private static final javax.xml.namespace.QName SENDINSTCODE$0 = 
                      new javax.xml.namespace.QName("http://ksp.mkk.com.tr/collateral/message/RT/v0_005", "SendInstCode");
                    private static final javax.xml.namespace.QName VALUEDATE$2 = 
                      new javax.xml.namespace.QName("http://ksp.mkk.com.tr/collateral/message/RT/v0_005", "ValueDate");
                    private static final javax.xml.namespace.QName CSDINSTCODE$4 = 
                      new javax.xml.namespace.QName("http://ksp.mkk.com.tr/collateral/message/RT/v0_005", "CsdInstCode");
                    private static final javax.xml.namespace.QName CSDACCNO$6 = 
                      new javax.xml.namespace.QName("http://ksp.mkk.com.tr/collateral/message/RT/v0_005", "CsdAccNo");
                    private static final javax.xml.namespace.QName CSDSUBACCNO$8 = 
                      new javax.xml.namespace.QName("http://ksp.mkk.com.tr/collateral/message/RT/v0_005", "CsdSubAccNo");
                    private static final javax.xml.namespace.QName PLREF$10 = 
                      new javax.xml.namespace.QName("http://ksp.mkk.com.tr/collateral/message/RT/v0_005", "PLRef");
                    private static final javax.xml.namespace.QName NEWPLENTRYORDER$12 = 
                      new javax.xml.namespace.QName("http://ksp.mkk.com.tr/collateral/message/RT/v0_005", "NewPLEntryOrder");
                    
                    
                    /**
                     * Gets the "SendInstCode" element
                     */
                    public java.lang.String getSendInstCode()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SENDINSTCODE$0, 0);
                        if (target == null)
                        {
                          return null;
                        }
                        return target.getStringValue();
                      }
                    }
                    
                    /**
                     * Gets (as xml) the "SendInstCode" element
                     */
                    public tr.com.mkk.ksp.common.message.v0005.MemberCode xgetSendInstCode()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.MemberCode target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.MemberCode)get_store().find_element_user(SENDINSTCODE$0, 0);
                        return target;
                      }
                    }
                    
                    /**
                     * Sets the "SendInstCode" element
                     */
                    public void setSendInstCode(java.lang.String sendInstCode)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SENDINSTCODE$0, 0);
                        if (target == null)
                        {
                          target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(SENDINSTCODE$0);
                        }
                        target.setStringValue(sendInstCode);
                      }
                    }
                    
                    /**
                     * Sets (as xml) the "SendInstCode" element
                     */
                    public void xsetSendInstCode(tr.com.mkk.ksp.common.message.v0005.MemberCode sendInstCode)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.MemberCode target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.MemberCode)get_store().find_element_user(SENDINSTCODE$0, 0);
                        if (target == null)
                        {
                          target = (tr.com.mkk.ksp.common.message.v0005.MemberCode)get_store().add_element_user(SENDINSTCODE$0);
                        }
                        target.set(sendInstCode);
                      }
                    }
                    
                    /**
                     * Gets the "ValueDate" element
                     */
                    public java.lang.String getValueDate()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(VALUEDATE$2, 0);
                        if (target == null)
                        {
                          return null;
                        }
                        return target.getStringValue();
                      }
                    }
                    
                    /**
                     * Gets (as xml) the "ValueDate" element
                     */
                    public tr.com.mkk.ksp.common.message.v0005.DateType xgetValueDate()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.DateType target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.DateType)get_store().find_element_user(VALUEDATE$2, 0);
                        return target;
                      }
                    }
                    
                    /**
                     * Sets the "ValueDate" element
                     */
                    public void setValueDate(java.lang.String valueDate)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(VALUEDATE$2, 0);
                        if (target == null)
                        {
                          target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(VALUEDATE$2);
                        }
                        target.setStringValue(valueDate);
                      }
                    }
                    
                    /**
                     * Sets (as xml) the "ValueDate" element
                     */
                    public void xsetValueDate(tr.com.mkk.ksp.common.message.v0005.DateType valueDate)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.DateType target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.DateType)get_store().find_element_user(VALUEDATE$2, 0);
                        if (target == null)
                        {
                          target = (tr.com.mkk.ksp.common.message.v0005.DateType)get_store().add_element_user(VALUEDATE$2);
                        }
                        target.set(valueDate);
                      }
                    }
                    
                    /**
                     * Gets the "CsdInstCode" element
                     */
                    public java.lang.String getCsdInstCode()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CSDINSTCODE$4, 0);
                        if (target == null)
                        {
                          return null;
                        }
                        return target.getStringValue();
                      }
                    }
                    
                    /**
                     * Gets (as xml) the "CsdInstCode" element
                     */
                    public tr.com.mkk.ksp.common.message.v0005.MemberCode xgetCsdInstCode()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.MemberCode target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.MemberCode)get_store().find_element_user(CSDINSTCODE$4, 0);
                        return target;
                      }
                    }
                    
                    /**
                     * Sets the "CsdInstCode" element
                     */
                    public void setCsdInstCode(java.lang.String csdInstCode)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CSDINSTCODE$4, 0);
                        if (target == null)
                        {
                          target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CSDINSTCODE$4);
                        }
                        target.setStringValue(csdInstCode);
                      }
                    }
                    
                    /**
                     * Sets (as xml) the "CsdInstCode" element
                     */
                    public void xsetCsdInstCode(tr.com.mkk.ksp.common.message.v0005.MemberCode csdInstCode)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.MemberCode target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.MemberCode)get_store().find_element_user(CSDINSTCODE$4, 0);
                        if (target == null)
                        {
                          target = (tr.com.mkk.ksp.common.message.v0005.MemberCode)get_store().add_element_user(CSDINSTCODE$4);
                        }
                        target.set(csdInstCode);
                      }
                    }
                    
                    /**
                     * Gets the "CsdAccNo" element
                     */
                    public java.lang.String getCsdAccNo()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CSDACCNO$6, 0);
                        if (target == null)
                        {
                          return null;
                        }
                        return target.getStringValue();
                      }
                    }
                    
                    /**
                     * Gets (as xml) the "CsdAccNo" element
                     */
                    public tr.com.mkk.ksp.common.message.v0005.AccountNumber xgetCsdAccNo()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.AccountNumber target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.AccountNumber)get_store().find_element_user(CSDACCNO$6, 0);
                        return target;
                      }
                    }
                    
                    /**
                     * Sets the "CsdAccNo" element
                     */
                    public void setCsdAccNo(java.lang.String csdAccNo)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CSDACCNO$6, 0);
                        if (target == null)
                        {
                          target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CSDACCNO$6);
                        }
                        target.setStringValue(csdAccNo);
                      }
                    }
                    
                    /**
                     * Sets (as xml) the "CsdAccNo" element
                     */
                    public void xsetCsdAccNo(tr.com.mkk.ksp.common.message.v0005.AccountNumber csdAccNo)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.AccountNumber target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.AccountNumber)get_store().find_element_user(CSDACCNO$6, 0);
                        if (target == null)
                        {
                          target = (tr.com.mkk.ksp.common.message.v0005.AccountNumber)get_store().add_element_user(CSDACCNO$6);
                        }
                        target.set(csdAccNo);
                      }
                    }
                    
                    /**
                     * Gets the "CsdSubAccNo" element
                     */
                    public java.lang.String getCsdSubAccNo()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CSDSUBACCNO$8, 0);
                        if (target == null)
                        {
                          return null;
                        }
                        return target.getStringValue();
                      }
                    }
                    
                    /**
                     * Gets (as xml) the "CsdSubAccNo" element
                     */
                    public tr.com.mkk.ksp.common.message.v0005.SubAccountCode xgetCsdSubAccNo()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.SubAccountCode target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.SubAccountCode)get_store().find_element_user(CSDSUBACCNO$8, 0);
                        return target;
                      }
                    }
                    
                    /**
                     * Sets the "CsdSubAccNo" element
                     */
                    public void setCsdSubAccNo(java.lang.String csdSubAccNo)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CSDSUBACCNO$8, 0);
                        if (target == null)
                        {
                          target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CSDSUBACCNO$8);
                        }
                        target.setStringValue(csdSubAccNo);
                      }
                    }
                    
                    /**
                     * Sets (as xml) the "CsdSubAccNo" element
                     */
                    public void xsetCsdSubAccNo(tr.com.mkk.ksp.common.message.v0005.SubAccountCode csdSubAccNo)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.SubAccountCode target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.SubAccountCode)get_store().find_element_user(CSDSUBACCNO$8, 0);
                        if (target == null)
                        {
                          target = (tr.com.mkk.ksp.common.message.v0005.SubAccountCode)get_store().add_element_user(CSDSUBACCNO$8);
                        }
                        target.set(csdSubAccNo);
                      }
                    }
                    
                    /**
                     * Gets the "PLRef" element
                     */
                    public java.lang.String getPLRef()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PLREF$10, 0);
                        if (target == null)
                        {
                          return null;
                        }
                        return target.getStringValue();
                      }
                    }
                    
                    /**
                     * Gets (as xml) the "PLRef" element
                     */
                    public tr.com.mkk.ksp.common.message.v0005.MessageReference xgetPLRef()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.MessageReference target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.MessageReference)get_store().find_element_user(PLREF$10, 0);
                        return target;
                      }
                    }
                    
                    /**
                     * True if has "PLRef" element
                     */
                    public boolean isSetPLRef()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        return get_store().count_elements(PLREF$10) != 0;
                      }
                    }
                    
                    /**
                     * Sets the "PLRef" element
                     */
                    public void setPLRef(java.lang.String plRef)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PLREF$10, 0);
                        if (target == null)
                        {
                          target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(PLREF$10);
                        }
                        target.setStringValue(plRef);
                      }
                    }
                    
                    /**
                     * Sets (as xml) the "PLRef" element
                     */
                    public void xsetPLRef(tr.com.mkk.ksp.common.message.v0005.MessageReference plRef)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.MessageReference target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.MessageReference)get_store().find_element_user(PLREF$10, 0);
                        if (target == null)
                        {
                          target = (tr.com.mkk.ksp.common.message.v0005.MessageReference)get_store().add_element_user(PLREF$10);
                        }
                        target.set(plRef);
                      }
                    }
                    
                    /**
                     * Unsets the "PLRef" element
                     */
                    public void unsetPLRef()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        get_store().remove_element(PLREF$10, 0);
                      }
                    }
                    
                    /**
                     * Gets array of all "NewPLEntryOrder" elements
                     */
                    public tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.NewPL.NewPLEntry.NewPLEntryOrder[] getNewPLEntryOrderArray()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        java.util.List targetList = new java.util.ArrayList();
                        get_store().find_all_element_users(NEWPLENTRYORDER$12, targetList);
                        tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.NewPL.NewPLEntry.NewPLEntryOrder[] result = new tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.NewPL.NewPLEntry.NewPLEntryOrder[targetList.size()];
                        targetList.toArray(result);
                        return result;
                      }
                    }
                    
                    /**
                     * Gets ith "NewPLEntryOrder" element
                     */
                    public tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.NewPL.NewPLEntry.NewPLEntryOrder getNewPLEntryOrderArray(int i)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.NewPL.NewPLEntry.NewPLEntryOrder target = null;
                        target = (tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.NewPL.NewPLEntry.NewPLEntryOrder)get_store().find_element_user(NEWPLENTRYORDER$12, i);
                        if (target == null)
                        {
                          throw new IndexOutOfBoundsException();
                        }
                        return target;
                      }
                    }
                    
                    /**
                     * Returns number of "NewPLEntryOrder" element
                     */
                    public int sizeOfNewPLEntryOrderArray()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        return get_store().count_elements(NEWPLENTRYORDER$12);
                      }
                    }
                    
                    /**
                     * Sets array of all "NewPLEntryOrder" element
                     */
                    public void setNewPLEntryOrderArray(tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.NewPL.NewPLEntry.NewPLEntryOrder[] newPLEntryOrderArray)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        arraySetterHelper(newPLEntryOrderArray, NEWPLENTRYORDER$12);
                      }
                    }
                    
                    /**
                     * Sets ith "NewPLEntryOrder" element
                     */
                    public void setNewPLEntryOrderArray(int i, tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.NewPL.NewPLEntry.NewPLEntryOrder newPLEntryOrder)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.NewPL.NewPLEntry.NewPLEntryOrder target = null;
                        target = (tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.NewPL.NewPLEntry.NewPLEntryOrder)get_store().find_element_user(NEWPLENTRYORDER$12, i);
                        if (target == null)
                        {
                          throw new IndexOutOfBoundsException();
                        }
                        target.set(newPLEntryOrder);
                      }
                    }
                    
                    /**
                     * Inserts and returns a new empty value (as xml) as the ith "NewPLEntryOrder" element
                     */
                    public tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.NewPL.NewPLEntry.NewPLEntryOrder insertNewNewPLEntryOrder(int i)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.NewPL.NewPLEntry.NewPLEntryOrder target = null;
                        target = (tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.NewPL.NewPLEntry.NewPLEntryOrder)get_store().insert_element_user(NEWPLENTRYORDER$12, i);
                        return target;
                      }
                    }
                    
                    /**
                     * Appends and returns a new empty value (as xml) as the last "NewPLEntryOrder" element
                     */
                    public tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.NewPL.NewPLEntry.NewPLEntryOrder addNewNewPLEntryOrder()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.NewPL.NewPLEntry.NewPLEntryOrder target = null;
                        target = (tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.NewPL.NewPLEntry.NewPLEntryOrder)get_store().add_element_user(NEWPLENTRYORDER$12);
                        return target;
                      }
                    }
                    
                    /**
                     * Removes the ith "NewPLEntryOrder" element
                     */
                    public void removeNewPLEntryOrder(int i)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        get_store().remove_element(NEWPLENTRYORDER$12, i);
                      }
                    }
                    /**
                     * An XML NewPLEntryOrder(@http://ksp.mkk.com.tr/collateral/message/RT/v0_005).
                     *
                     * This is a complex type.
                     */
                    public static class NewPLEntryOrderImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.NewPL.NewPLEntry.NewPLEntryOrder
                    {
                      private static final long serialVersionUID = 1L;
                      
                      public NewPLEntryOrderImpl(org.apache.xmlbeans.SchemaType sType)
                      {
                        super(sType);
                      }
                      
                      private static final javax.xml.namespace.QName ORDERSEQNO$0 = 
                        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/collateral/message/RT/v0_005", "OrderSeqNo");
                      private static final javax.xml.namespace.QName PLREASON$2 = 
                        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/collateral/message/RT/v0_005", "PLReason");
                      private static final javax.xml.namespace.QName MIC$4 = 
                        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/collateral/message/RT/v0_005", "MIC");
                      private static final javax.xml.namespace.QName ISIN$6 = 
                        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/collateral/message/RT/v0_005", "ISIN");
                      private static final javax.xml.namespace.QName SECADDDEF$8 = 
                        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/collateral/message/RT/v0_005", "SecAddDef");
                      private static final javax.xml.namespace.QName PLSENDACCNO$10 = 
                        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/collateral/message/RT/v0_005", "PLSendAccNo");
                      private static final javax.xml.namespace.QName PLSENDSUBACCNO$12 = 
                        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/collateral/message/RT/v0_005", "PLSendSubAccNo");
                      private static final javax.xml.namespace.QName AMOUNT$14 = 
                        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/collateral/message/RT/v0_005", "Amount");
                      private static final javax.xml.namespace.QName SECSENDINSTDESC$16 = 
                        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/collateral/message/RT/v0_005", "SecSendInstDesc");
                      private static final javax.xml.namespace.QName RELATEDMSGID$18 = 
                        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/collateral/message/RT/v0_005", "RelatedMsgId");
                      private static final javax.xml.namespace.QName RELATEDORDERSEQNO$20 = 
                        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/collateral/message/RT/v0_005", "RelatedOrderSeqNo");
                      
                      
                      /**
                       * Gets the "OrderSeqNo" element
                       */
                      public java.math.BigDecimal getOrderSeqNo()
                      {
                        synchronized (monitor())
                        {
                          check_orphaned();
                          org.apache.xmlbeans.SimpleValue target = null;
                          target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ORDERSEQNO$0, 0);
                          if (target == null)
                          {
                            return null;
                          }
                          return target.getBigDecimalValue();
                        }
                      }
                      
                      /**
                       * Gets (as xml) the "OrderSeqNo" element
                       */
                      public tr.com.mkk.ksp.common.message.v0005.CRINumber xgetOrderSeqNo()
                      {
                        synchronized (monitor())
                        {
                          check_orphaned();
                          tr.com.mkk.ksp.common.message.v0005.CRINumber target = null;
                          target = (tr.com.mkk.ksp.common.message.v0005.CRINumber)get_store().find_element_user(ORDERSEQNO$0, 0);
                          return target;
                        }
                      }
                      
                      /**
                       * Sets the "OrderSeqNo" element
                       */
                      public void setOrderSeqNo(java.math.BigDecimal orderSeqNo)
                      {
                        synchronized (monitor())
                        {
                          check_orphaned();
                          org.apache.xmlbeans.SimpleValue target = null;
                          target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ORDERSEQNO$0, 0);
                          if (target == null)
                          {
                            target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ORDERSEQNO$0);
                          }
                          target.setBigDecimalValue(orderSeqNo);
                        }
                      }
                      
                      /**
                       * Sets (as xml) the "OrderSeqNo" element
                       */
                      public void xsetOrderSeqNo(tr.com.mkk.ksp.common.message.v0005.CRINumber orderSeqNo)
                      {
                        synchronized (monitor())
                        {
                          check_orphaned();
                          tr.com.mkk.ksp.common.message.v0005.CRINumber target = null;
                          target = (tr.com.mkk.ksp.common.message.v0005.CRINumber)get_store().find_element_user(ORDERSEQNO$0, 0);
                          if (target == null)
                          {
                            target = (tr.com.mkk.ksp.common.message.v0005.CRINumber)get_store().add_element_user(ORDERSEQNO$0);
                          }
                          target.set(orderSeqNo);
                        }
                      }
                      
                      /**
                       * Gets the "PLReason" element
                       */
                      public tr.com.mkk.ksp.common.message.v0005.PLReasonCode.Enum getPLReason()
                      {
                        synchronized (monitor())
                        {
                          check_orphaned();
                          org.apache.xmlbeans.SimpleValue target = null;
                          target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PLREASON$2, 0);
                          if (target == null)
                          {
                            return null;
                          }
                          return (tr.com.mkk.ksp.common.message.v0005.PLReasonCode.Enum)target.getEnumValue();
                        }
                      }
                      
                      /**
                       * Gets (as xml) the "PLReason" element
                       */
                      public tr.com.mkk.ksp.common.message.v0005.PLReasonCode xgetPLReason()
                      {
                        synchronized (monitor())
                        {
                          check_orphaned();
                          tr.com.mkk.ksp.common.message.v0005.PLReasonCode target = null;
                          target = (tr.com.mkk.ksp.common.message.v0005.PLReasonCode)get_store().find_element_user(PLREASON$2, 0);
                          return target;
                        }
                      }
                      
                      /**
                       * Sets the "PLReason" element
                       */
                      public void setPLReason(tr.com.mkk.ksp.common.message.v0005.PLReasonCode.Enum plReason)
                      {
                        synchronized (monitor())
                        {
                          check_orphaned();
                          org.apache.xmlbeans.SimpleValue target = null;
                          target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PLREASON$2, 0);
                          if (target == null)
                          {
                            target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(PLREASON$2);
                          }
                          target.setEnumValue(plReason);
                        }
                      }
                      
                      /**
                       * Sets (as xml) the "PLReason" element
                       */
                      public void xsetPLReason(tr.com.mkk.ksp.common.message.v0005.PLReasonCode plReason)
                      {
                        synchronized (monitor())
                        {
                          check_orphaned();
                          tr.com.mkk.ksp.common.message.v0005.PLReasonCode target = null;
                          target = (tr.com.mkk.ksp.common.message.v0005.PLReasonCode)get_store().find_element_user(PLREASON$2, 0);
                          if (target == null)
                          {
                            target = (tr.com.mkk.ksp.common.message.v0005.PLReasonCode)get_store().add_element_user(PLREASON$2);
                          }
                          target.set(plReason);
                        }
                      }
                      
                      /**
                       * Gets the "MIC" element
                       */
                      public java.lang.String getMIC()
                      {
                        synchronized (monitor())
                        {
                          check_orphaned();
                          org.apache.xmlbeans.SimpleValue target = null;
                          target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MIC$4, 0);
                          if (target == null)
                          {
                            return null;
                          }
                          return target.getStringValue();
                        }
                      }
                      
                      /**
                       * Gets (as xml) the "MIC" element
                       */
                      public tr.com.mkk.ksp.common.message.v0005.MICCode xgetMIC()
                      {
                        synchronized (monitor())
                        {
                          check_orphaned();
                          tr.com.mkk.ksp.common.message.v0005.MICCode target = null;
                          target = (tr.com.mkk.ksp.common.message.v0005.MICCode)get_store().find_element_user(MIC$4, 0);
                          return target;
                        }
                      }
                      
                      /**
                       * Sets the "MIC" element
                       */
                      public void setMIC(java.lang.String mic)
                      {
                        synchronized (monitor())
                        {
                          check_orphaned();
                          org.apache.xmlbeans.SimpleValue target = null;
                          target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MIC$4, 0);
                          if (target == null)
                          {
                            target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(MIC$4);
                          }
                          target.setStringValue(mic);
                        }
                      }
                      
                      /**
                       * Sets (as xml) the "MIC" element
                       */
                      public void xsetMIC(tr.com.mkk.ksp.common.message.v0005.MICCode mic)
                      {
                        synchronized (monitor())
                        {
                          check_orphaned();
                          tr.com.mkk.ksp.common.message.v0005.MICCode target = null;
                          target = (tr.com.mkk.ksp.common.message.v0005.MICCode)get_store().find_element_user(MIC$4, 0);
                          if (target == null)
                          {
                            target = (tr.com.mkk.ksp.common.message.v0005.MICCode)get_store().add_element_user(MIC$4);
                          }
                          target.set(mic);
                        }
                      }
                      
                      /**
                       * Gets the "ISIN" element
                       */
                      public java.lang.String getISIN()
                      {
                        synchronized (monitor())
                        {
                          check_orphaned();
                          org.apache.xmlbeans.SimpleValue target = null;
                          target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ISIN$6, 0);
                          if (target == null)
                          {
                            return null;
                          }
                          return target.getStringValue();
                        }
                      }
                      
                      /**
                       * Gets (as xml) the "ISIN" element
                       */
                      public tr.com.mkk.ksp.common.message.v0005.ISIN xgetISIN()
                      {
                        synchronized (monitor())
                        {
                          check_orphaned();
                          tr.com.mkk.ksp.common.message.v0005.ISIN target = null;
                          target = (tr.com.mkk.ksp.common.message.v0005.ISIN)get_store().find_element_user(ISIN$6, 0);
                          return target;
                        }
                      }
                      
                      /**
                       * Sets the "ISIN" element
                       */
                      public void setISIN(java.lang.String isin)
                      {
                        synchronized (monitor())
                        {
                          check_orphaned();
                          org.apache.xmlbeans.SimpleValue target = null;
                          target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ISIN$6, 0);
                          if (target == null)
                          {
                            target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ISIN$6);
                          }
                          target.setStringValue(isin);
                        }
                      }
                      
                      /**
                       * Sets (as xml) the "ISIN" element
                       */
                      public void xsetISIN(tr.com.mkk.ksp.common.message.v0005.ISIN isin)
                      {
                        synchronized (monitor())
                        {
                          check_orphaned();
                          tr.com.mkk.ksp.common.message.v0005.ISIN target = null;
                          target = (tr.com.mkk.ksp.common.message.v0005.ISIN)get_store().find_element_user(ISIN$6, 0);
                          if (target == null)
                          {
                            target = (tr.com.mkk.ksp.common.message.v0005.ISIN)get_store().add_element_user(ISIN$6);
                          }
                          target.set(isin);
                        }
                      }
                      
                      /**
                       * Gets the "SecAddDef" element
                       */
                      public java.lang.String getSecAddDef()
                      {
                        synchronized (monitor())
                        {
                          check_orphaned();
                          org.apache.xmlbeans.SimpleValue target = null;
                          target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SECADDDEF$8, 0);
                          if (target == null)
                          {
                            return null;
                          }
                          return target.getStringValue();
                        }
                      }
                      
                      /**
                       * Gets (as xml) the "SecAddDef" element
                       */
                      public tr.com.mkk.ksp.common.message.v0005.SecurityAdditionalDefinitionCode xgetSecAddDef()
                      {
                        synchronized (monitor())
                        {
                          check_orphaned();
                          tr.com.mkk.ksp.common.message.v0005.SecurityAdditionalDefinitionCode target = null;
                          target = (tr.com.mkk.ksp.common.message.v0005.SecurityAdditionalDefinitionCode)get_store().find_element_user(SECADDDEF$8, 0);
                          return target;
                        }
                      }
                      
                      /**
                       * Sets the "SecAddDef" element
                       */
                      public void setSecAddDef(java.lang.String secAddDef)
                      {
                        synchronized (monitor())
                        {
                          check_orphaned();
                          org.apache.xmlbeans.SimpleValue target = null;
                          target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SECADDDEF$8, 0);
                          if (target == null)
                          {
                            target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(SECADDDEF$8);
                          }
                          target.setStringValue(secAddDef);
                        }
                      }
                      
                      /**
                       * Sets (as xml) the "SecAddDef" element
                       */
                      public void xsetSecAddDef(tr.com.mkk.ksp.common.message.v0005.SecurityAdditionalDefinitionCode secAddDef)
                      {
                        synchronized (monitor())
                        {
                          check_orphaned();
                          tr.com.mkk.ksp.common.message.v0005.SecurityAdditionalDefinitionCode target = null;
                          target = (tr.com.mkk.ksp.common.message.v0005.SecurityAdditionalDefinitionCode)get_store().find_element_user(SECADDDEF$8, 0);
                          if (target == null)
                          {
                            target = (tr.com.mkk.ksp.common.message.v0005.SecurityAdditionalDefinitionCode)get_store().add_element_user(SECADDDEF$8);
                          }
                          target.set(secAddDef);
                        }
                      }
                      
                      /**
                       * Gets the "PLSendAccNo" element
                       */
                      public java.lang.String getPLSendAccNo()
                      {
                        synchronized (monitor())
                        {
                          check_orphaned();
                          org.apache.xmlbeans.SimpleValue target = null;
                          target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PLSENDACCNO$10, 0);
                          if (target == null)
                          {
                            return null;
                          }
                          return target.getStringValue();
                        }
                      }
                      
                      /**
                       * Gets (as xml) the "PLSendAccNo" element
                       */
                      public tr.com.mkk.ksp.common.message.v0005.AccountNumber xgetPLSendAccNo()
                      {
                        synchronized (monitor())
                        {
                          check_orphaned();
                          tr.com.mkk.ksp.common.message.v0005.AccountNumber target = null;
                          target = (tr.com.mkk.ksp.common.message.v0005.AccountNumber)get_store().find_element_user(PLSENDACCNO$10, 0);
                          return target;
                        }
                      }
                      
                      /**
                       * Sets the "PLSendAccNo" element
                       */
                      public void setPLSendAccNo(java.lang.String plSendAccNo)
                      {
                        synchronized (monitor())
                        {
                          check_orphaned();
                          org.apache.xmlbeans.SimpleValue target = null;
                          target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PLSENDACCNO$10, 0);
                          if (target == null)
                          {
                            target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(PLSENDACCNO$10);
                          }
                          target.setStringValue(plSendAccNo);
                        }
                      }
                      
                      /**
                       * Sets (as xml) the "PLSendAccNo" element
                       */
                      public void xsetPLSendAccNo(tr.com.mkk.ksp.common.message.v0005.AccountNumber plSendAccNo)
                      {
                        synchronized (monitor())
                        {
                          check_orphaned();
                          tr.com.mkk.ksp.common.message.v0005.AccountNumber target = null;
                          target = (tr.com.mkk.ksp.common.message.v0005.AccountNumber)get_store().find_element_user(PLSENDACCNO$10, 0);
                          if (target == null)
                          {
                            target = (tr.com.mkk.ksp.common.message.v0005.AccountNumber)get_store().add_element_user(PLSENDACCNO$10);
                          }
                          target.set(plSendAccNo);
                        }
                      }
                      
                      /**
                       * Gets the "PLSendSubAccNo" element
                       */
                      public java.lang.String getPLSendSubAccNo()
                      {
                        synchronized (monitor())
                        {
                          check_orphaned();
                          org.apache.xmlbeans.SimpleValue target = null;
                          target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PLSENDSUBACCNO$12, 0);
                          if (target == null)
                          {
                            return null;
                          }
                          return target.getStringValue();
                        }
                      }
                      
                      /**
                       * Gets (as xml) the "PLSendSubAccNo" element
                       */
                      public tr.com.mkk.ksp.common.message.v0005.SubAccountCode xgetPLSendSubAccNo()
                      {
                        synchronized (monitor())
                        {
                          check_orphaned();
                          tr.com.mkk.ksp.common.message.v0005.SubAccountCode target = null;
                          target = (tr.com.mkk.ksp.common.message.v0005.SubAccountCode)get_store().find_element_user(PLSENDSUBACCNO$12, 0);
                          return target;
                        }
                      }
                      
                      /**
                       * Sets the "PLSendSubAccNo" element
                       */
                      public void setPLSendSubAccNo(java.lang.String plSendSubAccNo)
                      {
                        synchronized (monitor())
                        {
                          check_orphaned();
                          org.apache.xmlbeans.SimpleValue target = null;
                          target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PLSENDSUBACCNO$12, 0);
                          if (target == null)
                          {
                            target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(PLSENDSUBACCNO$12);
                          }
                          target.setStringValue(plSendSubAccNo);
                        }
                      }
                      
                      /**
                       * Sets (as xml) the "PLSendSubAccNo" element
                       */
                      public void xsetPLSendSubAccNo(tr.com.mkk.ksp.common.message.v0005.SubAccountCode plSendSubAccNo)
                      {
                        synchronized (monitor())
                        {
                          check_orphaned();
                          tr.com.mkk.ksp.common.message.v0005.SubAccountCode target = null;
                          target = (tr.com.mkk.ksp.common.message.v0005.SubAccountCode)get_store().find_element_user(PLSENDSUBACCNO$12, 0);
                          if (target == null)
                          {
                            target = (tr.com.mkk.ksp.common.message.v0005.SubAccountCode)get_store().add_element_user(PLSENDSUBACCNO$12);
                          }
                          target.set(plSendSubAccNo);
                        }
                      }
                      
                      /**
                       * Gets the "Amount" element
                       */
                      public java.math.BigDecimal getAmount()
                      {
                        synchronized (monitor())
                        {
                          check_orphaned();
                          org.apache.xmlbeans.SimpleValue target = null;
                          target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(AMOUNT$14, 0);
                          if (target == null)
                          {
                            return null;
                          }
                          return target.getBigDecimalValue();
                        }
                      }
                      
                      /**
                       * Gets (as xml) the "Amount" element
                       */
                      public tr.com.mkk.ksp.common.message.v0005.AmountType xgetAmount()
                      {
                        synchronized (monitor())
                        {
                          check_orphaned();
                          tr.com.mkk.ksp.common.message.v0005.AmountType target = null;
                          target = (tr.com.mkk.ksp.common.message.v0005.AmountType)get_store().find_element_user(AMOUNT$14, 0);
                          return target;
                        }
                      }
                      
                      /**
                       * Sets the "Amount" element
                       */
                      public void setAmount(java.math.BigDecimal amount)
                      {
                        synchronized (monitor())
                        {
                          check_orphaned();
                          org.apache.xmlbeans.SimpleValue target = null;
                          target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(AMOUNT$14, 0);
                          if (target == null)
                          {
                            target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(AMOUNT$14);
                          }
                          target.setBigDecimalValue(amount);
                        }
                      }
                      
                      /**
                       * Sets (as xml) the "Amount" element
                       */
                      public void xsetAmount(tr.com.mkk.ksp.common.message.v0005.AmountType amount)
                      {
                        synchronized (monitor())
                        {
                          check_orphaned();
                          tr.com.mkk.ksp.common.message.v0005.AmountType target = null;
                          target = (tr.com.mkk.ksp.common.message.v0005.AmountType)get_store().find_element_user(AMOUNT$14, 0);
                          if (target == null)
                          {
                            target = (tr.com.mkk.ksp.common.message.v0005.AmountType)get_store().add_element_user(AMOUNT$14);
                          }
                          target.set(amount);
                        }
                      }
                      
                      /**
                       * Gets the "SecSendInstDesc" element
                       */
                      public java.lang.String getSecSendInstDesc()
                      {
                        synchronized (monitor())
                        {
                          check_orphaned();
                          org.apache.xmlbeans.SimpleValue target = null;
                          target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SECSENDINSTDESC$16, 0);
                          if (target == null)
                          {
                            return null;
                          }
                          return target.getStringValue();
                        }
                      }
                      
                      /**
                       * Gets (as xml) the "SecSendInstDesc" element
                       */
                      public tr.com.mkk.ksp.common.message.v0005.FreeDescriptionType xgetSecSendInstDesc()
                      {
                        synchronized (monitor())
                        {
                          check_orphaned();
                          tr.com.mkk.ksp.common.message.v0005.FreeDescriptionType target = null;
                          target = (tr.com.mkk.ksp.common.message.v0005.FreeDescriptionType)get_store().find_element_user(SECSENDINSTDESC$16, 0);
                          return target;
                        }
                      }
                      
                      /**
                       * Sets the "SecSendInstDesc" element
                       */
                      public void setSecSendInstDesc(java.lang.String secSendInstDesc)
                      {
                        synchronized (monitor())
                        {
                          check_orphaned();
                          org.apache.xmlbeans.SimpleValue target = null;
                          target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SECSENDINSTDESC$16, 0);
                          if (target == null)
                          {
                            target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(SECSENDINSTDESC$16);
                          }
                          target.setStringValue(secSendInstDesc);
                        }
                      }
                      
                      /**
                       * Sets (as xml) the "SecSendInstDesc" element
                       */
                      public void xsetSecSendInstDesc(tr.com.mkk.ksp.common.message.v0005.FreeDescriptionType secSendInstDesc)
                      {
                        synchronized (monitor())
                        {
                          check_orphaned();
                          tr.com.mkk.ksp.common.message.v0005.FreeDescriptionType target = null;
                          target = (tr.com.mkk.ksp.common.message.v0005.FreeDescriptionType)get_store().find_element_user(SECSENDINSTDESC$16, 0);
                          if (target == null)
                          {
                            target = (tr.com.mkk.ksp.common.message.v0005.FreeDescriptionType)get_store().add_element_user(SECSENDINSTDESC$16);
                          }
                          target.set(secSendInstDesc);
                        }
                      }
                      
                      /**
                       * Gets the "RelatedMsgId" element
                       */
                      public java.math.BigInteger getRelatedMsgId()
                      {
                        synchronized (monitor())
                        {
                          check_orphaned();
                          org.apache.xmlbeans.SimpleValue target = null;
                          target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(RELATEDMSGID$18, 0);
                          if (target == null)
                          {
                            return null;
                          }
                          return target.getBigIntegerValue();
                        }
                      }
                      
                      /**
                       * Gets (as xml) the "RelatedMsgId" element
                       */
                      public tr.com.mkk.ksp.common.message.v0005.MessageId xgetRelatedMsgId()
                      {
                        synchronized (monitor())
                        {
                          check_orphaned();
                          tr.com.mkk.ksp.common.message.v0005.MessageId target = null;
                          target = (tr.com.mkk.ksp.common.message.v0005.MessageId)get_store().find_element_user(RELATEDMSGID$18, 0);
                          return target;
                        }
                      }
                      
                      /**
                       * True if has "RelatedMsgId" element
                       */
                      public boolean isSetRelatedMsgId()
                      {
                        synchronized (monitor())
                        {
                          check_orphaned();
                          return get_store().count_elements(RELATEDMSGID$18) != 0;
                        }
                      }
                      
                      /**
                       * Sets the "RelatedMsgId" element
                       */
                      public void setRelatedMsgId(java.math.BigInteger relatedMsgId)
                      {
                        synchronized (monitor())
                        {
                          check_orphaned();
                          org.apache.xmlbeans.SimpleValue target = null;
                          target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(RELATEDMSGID$18, 0);
                          if (target == null)
                          {
                            target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(RELATEDMSGID$18);
                          }
                          target.setBigIntegerValue(relatedMsgId);
                        }
                      }
                      
                      /**
                       * Sets (as xml) the "RelatedMsgId" element
                       */
                      public void xsetRelatedMsgId(tr.com.mkk.ksp.common.message.v0005.MessageId relatedMsgId)
                      {
                        synchronized (monitor())
                        {
                          check_orphaned();
                          tr.com.mkk.ksp.common.message.v0005.MessageId target = null;
                          target = (tr.com.mkk.ksp.common.message.v0005.MessageId)get_store().find_element_user(RELATEDMSGID$18, 0);
                          if (target == null)
                          {
                            target = (tr.com.mkk.ksp.common.message.v0005.MessageId)get_store().add_element_user(RELATEDMSGID$18);
                          }
                          target.set(relatedMsgId);
                        }
                      }
                      
                      /**
                       * Unsets the "RelatedMsgId" element
                       */
                      public void unsetRelatedMsgId()
                      {
                        synchronized (monitor())
                        {
                          check_orphaned();
                          get_store().remove_element(RELATEDMSGID$18, 0);
                        }
                      }
                      
                      /**
                       * Gets the "RelatedOrderSeqNo" element
                       */
                      public java.math.BigDecimal getRelatedOrderSeqNo()
                      {
                        synchronized (monitor())
                        {
                          check_orphaned();
                          org.apache.xmlbeans.SimpleValue target = null;
                          target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(RELATEDORDERSEQNO$20, 0);
                          if (target == null)
                          {
                            return null;
                          }
                          return target.getBigDecimalValue();
                        }
                      }
                      
                      /**
                       * Gets (as xml) the "RelatedOrderSeqNo" element
                       */
                      public tr.com.mkk.ksp.common.message.v0005.CRINumber xgetRelatedOrderSeqNo()
                      {
                        synchronized (monitor())
                        {
                          check_orphaned();
                          tr.com.mkk.ksp.common.message.v0005.CRINumber target = null;
                          target = (tr.com.mkk.ksp.common.message.v0005.CRINumber)get_store().find_element_user(RELATEDORDERSEQNO$20, 0);
                          return target;
                        }
                      }
                      
                      /**
                       * True if has "RelatedOrderSeqNo" element
                       */
                      public boolean isSetRelatedOrderSeqNo()
                      {
                        synchronized (monitor())
                        {
                          check_orphaned();
                          return get_store().count_elements(RELATEDORDERSEQNO$20) != 0;
                        }
                      }
                      
                      /**
                       * Sets the "RelatedOrderSeqNo" element
                       */
                      public void setRelatedOrderSeqNo(java.math.BigDecimal relatedOrderSeqNo)
                      {
                        synchronized (monitor())
                        {
                          check_orphaned();
                          org.apache.xmlbeans.SimpleValue target = null;
                          target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(RELATEDORDERSEQNO$20, 0);
                          if (target == null)
                          {
                            target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(RELATEDORDERSEQNO$20);
                          }
                          target.setBigDecimalValue(relatedOrderSeqNo);
                        }
                      }
                      
                      /**
                       * Sets (as xml) the "RelatedOrderSeqNo" element
                       */
                      public void xsetRelatedOrderSeqNo(tr.com.mkk.ksp.common.message.v0005.CRINumber relatedOrderSeqNo)
                      {
                        synchronized (monitor())
                        {
                          check_orphaned();
                          tr.com.mkk.ksp.common.message.v0005.CRINumber target = null;
                          target = (tr.com.mkk.ksp.common.message.v0005.CRINumber)get_store().find_element_user(RELATEDORDERSEQNO$20, 0);
                          if (target == null)
                          {
                            target = (tr.com.mkk.ksp.common.message.v0005.CRINumber)get_store().add_element_user(RELATEDORDERSEQNO$20);
                          }
                          target.set(relatedOrderSeqNo);
                        }
                      }
                      
                      /**
                       * Unsets the "RelatedOrderSeqNo" element
                       */
                      public void unsetRelatedOrderSeqNo()
                      {
                        synchronized (monitor())
                        {
                          check_orphaned();
                          get_store().remove_element(RELATEDORDERSEQNO$20, 0);
                        }
                      }
                    }
                }
            }
            /**
             * An XML ExitPL(@http://ksp.mkk.com.tr/collateral/message/RT/v0_005).
             *
             * This is a complex type.
             */
            public static class ExitPLImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.ExitPL
            {
                private static final long serialVersionUID = 1L;
                
                public ExitPLImpl(org.apache.xmlbeans.SchemaType sType)
                {
                    super(sType);
                }
                
                private static final javax.xml.namespace.QName EXITPLENTRY$0 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/collateral/message/RT/v0_005", "ExitPLEntry");
                
                
                /**
                 * Gets the "ExitPLEntry" element
                 */
                public tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.ExitPL.ExitPLEntry getExitPLEntry()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.ExitPL.ExitPLEntry target = null;
                      target = (tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.ExitPL.ExitPLEntry)get_store().find_element_user(EXITPLENTRY$0, 0);
                      if (target == null)
                      {
                        return null;
                      }
                      return target;
                    }
                }
                
                /**
                 * Sets the "ExitPLEntry" element
                 */
                public void setExitPLEntry(tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.ExitPL.ExitPLEntry exitPLEntry)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.ExitPL.ExitPLEntry target = null;
                      target = (tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.ExitPL.ExitPLEntry)get_store().find_element_user(EXITPLENTRY$0, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.ExitPL.ExitPLEntry)get_store().add_element_user(EXITPLENTRY$0);
                      }
                      target.set(exitPLEntry);
                    }
                }
                
                /**
                 * Appends and returns a new empty "ExitPLEntry" element
                 */
                public tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.ExitPL.ExitPLEntry addNewExitPLEntry()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.ExitPL.ExitPLEntry target = null;
                      target = (tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.ExitPL.ExitPLEntry)get_store().add_element_user(EXITPLENTRY$0);
                      return target;
                    }
                }
                /**
                 * An XML ExitPLEntry(@http://ksp.mkk.com.tr/collateral/message/RT/v0_005).
                 *
                 * This is a complex type.
                 */
                public static class ExitPLEntryImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.ExitPL.ExitPLEntry
                {
                    private static final long serialVersionUID = 1L;
                    
                    public ExitPLEntryImpl(org.apache.xmlbeans.SchemaType sType)
                    {
                      super(sType);
                    }
                    
                    private static final javax.xml.namespace.QName SENDINSTCODE$0 = 
                      new javax.xml.namespace.QName("http://ksp.mkk.com.tr/collateral/message/RT/v0_005", "SendInstCode");
                    private static final javax.xml.namespace.QName VALUEDATE$2 = 
                      new javax.xml.namespace.QName("http://ksp.mkk.com.tr/collateral/message/RT/v0_005", "ValueDate");
                    private static final javax.xml.namespace.QName PLREF$4 = 
                      new javax.xml.namespace.QName("http://ksp.mkk.com.tr/collateral/message/RT/v0_005", "PLRef");
                    private static final javax.xml.namespace.QName CSDINSTCODE$6 = 
                      new javax.xml.namespace.QName("http://ksp.mkk.com.tr/collateral/message/RT/v0_005", "CsdInstCode");
                    private static final javax.xml.namespace.QName PLCSDACCNO$8 = 
                      new javax.xml.namespace.QName("http://ksp.mkk.com.tr/collateral/message/RT/v0_005", "PLCsdAccNo");
                    private static final javax.xml.namespace.QName PLCSDSUBACCNO$10 = 
                      new javax.xml.namespace.QName("http://ksp.mkk.com.tr/collateral/message/RT/v0_005", "PLCsdSubAccNo");
                    private static final javax.xml.namespace.QName EXITPLORDER$12 = 
                      new javax.xml.namespace.QName("http://ksp.mkk.com.tr/collateral/message/RT/v0_005", "ExitPLOrder");
                    
                    
                    /**
                     * Gets the "SendInstCode" element
                     */
                    public java.lang.String getSendInstCode()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SENDINSTCODE$0, 0);
                        if (target == null)
                        {
                          return null;
                        }
                        return target.getStringValue();
                      }
                    }
                    
                    /**
                     * Gets (as xml) the "SendInstCode" element
                     */
                    public tr.com.mkk.ksp.common.message.v0005.MemberCode xgetSendInstCode()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.MemberCode target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.MemberCode)get_store().find_element_user(SENDINSTCODE$0, 0);
                        return target;
                      }
                    }
                    
                    /**
                     * Sets the "SendInstCode" element
                     */
                    public void setSendInstCode(java.lang.String sendInstCode)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SENDINSTCODE$0, 0);
                        if (target == null)
                        {
                          target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(SENDINSTCODE$0);
                        }
                        target.setStringValue(sendInstCode);
                      }
                    }
                    
                    /**
                     * Sets (as xml) the "SendInstCode" element
                     */
                    public void xsetSendInstCode(tr.com.mkk.ksp.common.message.v0005.MemberCode sendInstCode)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.MemberCode target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.MemberCode)get_store().find_element_user(SENDINSTCODE$0, 0);
                        if (target == null)
                        {
                          target = (tr.com.mkk.ksp.common.message.v0005.MemberCode)get_store().add_element_user(SENDINSTCODE$0);
                        }
                        target.set(sendInstCode);
                      }
                    }
                    
                    /**
                     * Gets the "ValueDate" element
                     */
                    public java.lang.String getValueDate()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(VALUEDATE$2, 0);
                        if (target == null)
                        {
                          return null;
                        }
                        return target.getStringValue();
                      }
                    }
                    
                    /**
                     * Gets (as xml) the "ValueDate" element
                     */
                    public tr.com.mkk.ksp.common.message.v0005.DateType xgetValueDate()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.DateType target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.DateType)get_store().find_element_user(VALUEDATE$2, 0);
                        return target;
                      }
                    }
                    
                    /**
                     * Sets the "ValueDate" element
                     */
                    public void setValueDate(java.lang.String valueDate)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(VALUEDATE$2, 0);
                        if (target == null)
                        {
                          target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(VALUEDATE$2);
                        }
                        target.setStringValue(valueDate);
                      }
                    }
                    
                    /**
                     * Sets (as xml) the "ValueDate" element
                     */
                    public void xsetValueDate(tr.com.mkk.ksp.common.message.v0005.DateType valueDate)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.DateType target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.DateType)get_store().find_element_user(VALUEDATE$2, 0);
                        if (target == null)
                        {
                          target = (tr.com.mkk.ksp.common.message.v0005.DateType)get_store().add_element_user(VALUEDATE$2);
                        }
                        target.set(valueDate);
                      }
                    }
                    
                    /**
                     * Gets the "PLRef" element
                     */
                    public java.lang.String getPLRef()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PLREF$4, 0);
                        if (target == null)
                        {
                          return null;
                        }
                        return target.getStringValue();
                      }
                    }
                    
                    /**
                     * Gets (as xml) the "PLRef" element
                     */
                    public tr.com.mkk.ksp.common.message.v0005.MessageReference xgetPLRef()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.MessageReference target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.MessageReference)get_store().find_element_user(PLREF$4, 0);
                        return target;
                      }
                    }
                    
                    /**
                     * True if has "PLRef" element
                     */
                    public boolean isSetPLRef()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        return get_store().count_elements(PLREF$4) != 0;
                      }
                    }
                    
                    /**
                     * Sets the "PLRef" element
                     */
                    public void setPLRef(java.lang.String plRef)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PLREF$4, 0);
                        if (target == null)
                        {
                          target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(PLREF$4);
                        }
                        target.setStringValue(plRef);
                      }
                    }
                    
                    /**
                     * Sets (as xml) the "PLRef" element
                     */
                    public void xsetPLRef(tr.com.mkk.ksp.common.message.v0005.MessageReference plRef)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.MessageReference target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.MessageReference)get_store().find_element_user(PLREF$4, 0);
                        if (target == null)
                        {
                          target = (tr.com.mkk.ksp.common.message.v0005.MessageReference)get_store().add_element_user(PLREF$4);
                        }
                        target.set(plRef);
                      }
                    }
                    
                    /**
                     * Unsets the "PLRef" element
                     */
                    public void unsetPLRef()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        get_store().remove_element(PLREF$4, 0);
                      }
                    }
                    
                    /**
                     * Gets the "CsdInstCode" element
                     */
                    public java.lang.String getCsdInstCode()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CSDINSTCODE$6, 0);
                        if (target == null)
                        {
                          return null;
                        }
                        return target.getStringValue();
                      }
                    }
                    
                    /**
                     * Gets (as xml) the "CsdInstCode" element
                     */
                    public tr.com.mkk.ksp.common.message.v0005.MemberCode xgetCsdInstCode()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.MemberCode target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.MemberCode)get_store().find_element_user(CSDINSTCODE$6, 0);
                        return target;
                      }
                    }
                    
                    /**
                     * Sets the "CsdInstCode" element
                     */
                    public void setCsdInstCode(java.lang.String csdInstCode)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CSDINSTCODE$6, 0);
                        if (target == null)
                        {
                          target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CSDINSTCODE$6);
                        }
                        target.setStringValue(csdInstCode);
                      }
                    }
                    
                    /**
                     * Sets (as xml) the "CsdInstCode" element
                     */
                    public void xsetCsdInstCode(tr.com.mkk.ksp.common.message.v0005.MemberCode csdInstCode)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.MemberCode target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.MemberCode)get_store().find_element_user(CSDINSTCODE$6, 0);
                        if (target == null)
                        {
                          target = (tr.com.mkk.ksp.common.message.v0005.MemberCode)get_store().add_element_user(CSDINSTCODE$6);
                        }
                        target.set(csdInstCode);
                      }
                    }
                    
                    /**
                     * Gets the "PLCsdAccNo" element
                     */
                    public java.lang.String getPLCsdAccNo()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PLCSDACCNO$8, 0);
                        if (target == null)
                        {
                          return null;
                        }
                        return target.getStringValue();
                      }
                    }
                    
                    /**
                     * Gets (as xml) the "PLCsdAccNo" element
                     */
                    public tr.com.mkk.ksp.common.message.v0005.AccountNumber xgetPLCsdAccNo()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.AccountNumber target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.AccountNumber)get_store().find_element_user(PLCSDACCNO$8, 0);
                        return target;
                      }
                    }
                    
                    /**
                     * Sets the "PLCsdAccNo" element
                     */
                    public void setPLCsdAccNo(java.lang.String plCsdAccNo)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PLCSDACCNO$8, 0);
                        if (target == null)
                        {
                          target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(PLCSDACCNO$8);
                        }
                        target.setStringValue(plCsdAccNo);
                      }
                    }
                    
                    /**
                     * Sets (as xml) the "PLCsdAccNo" element
                     */
                    public void xsetPLCsdAccNo(tr.com.mkk.ksp.common.message.v0005.AccountNumber plCsdAccNo)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.AccountNumber target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.AccountNumber)get_store().find_element_user(PLCSDACCNO$8, 0);
                        if (target == null)
                        {
                          target = (tr.com.mkk.ksp.common.message.v0005.AccountNumber)get_store().add_element_user(PLCSDACCNO$8);
                        }
                        target.set(plCsdAccNo);
                      }
                    }
                    
                    /**
                     * Gets the "PLCsdSubAccNo" element
                     */
                    public java.lang.String getPLCsdSubAccNo()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PLCSDSUBACCNO$10, 0);
                        if (target == null)
                        {
                          return null;
                        }
                        return target.getStringValue();
                      }
                    }
                    
                    /**
                     * Gets (as xml) the "PLCsdSubAccNo" element
                     */
                    public tr.com.mkk.ksp.common.message.v0005.SubAccountCode xgetPLCsdSubAccNo()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.SubAccountCode target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.SubAccountCode)get_store().find_element_user(PLCSDSUBACCNO$10, 0);
                        return target;
                      }
                    }
                    
                    /**
                     * Sets the "PLCsdSubAccNo" element
                     */
                    public void setPLCsdSubAccNo(java.lang.String plCsdSubAccNo)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PLCSDSUBACCNO$10, 0);
                        if (target == null)
                        {
                          target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(PLCSDSUBACCNO$10);
                        }
                        target.setStringValue(plCsdSubAccNo);
                      }
                    }
                    
                    /**
                     * Sets (as xml) the "PLCsdSubAccNo" element
                     */
                    public void xsetPLCsdSubAccNo(tr.com.mkk.ksp.common.message.v0005.SubAccountCode plCsdSubAccNo)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.SubAccountCode target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.SubAccountCode)get_store().find_element_user(PLCSDSUBACCNO$10, 0);
                        if (target == null)
                        {
                          target = (tr.com.mkk.ksp.common.message.v0005.SubAccountCode)get_store().add_element_user(PLCSDSUBACCNO$10);
                        }
                        target.set(plCsdSubAccNo);
                      }
                    }
                    
                    /**
                     * Gets array of all "ExitPLOrder" elements
                     */
                    public tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.ExitPL.ExitPLEntry.ExitPLOrder[] getExitPLOrderArray()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        java.util.List targetList = new java.util.ArrayList();
                        get_store().find_all_element_users(EXITPLORDER$12, targetList);
                        tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.ExitPL.ExitPLEntry.ExitPLOrder[] result = new tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.ExitPL.ExitPLEntry.ExitPLOrder[targetList.size()];
                        targetList.toArray(result);
                        return result;
                      }
                    }
                    
                    /**
                     * Gets ith "ExitPLOrder" element
                     */
                    public tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.ExitPL.ExitPLEntry.ExitPLOrder getExitPLOrderArray(int i)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.ExitPL.ExitPLEntry.ExitPLOrder target = null;
                        target = (tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.ExitPL.ExitPLEntry.ExitPLOrder)get_store().find_element_user(EXITPLORDER$12, i);
                        if (target == null)
                        {
                          throw new IndexOutOfBoundsException();
                        }
                        return target;
                      }
                    }
                    
                    /**
                     * Returns number of "ExitPLOrder" element
                     */
                    public int sizeOfExitPLOrderArray()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        return get_store().count_elements(EXITPLORDER$12);
                      }
                    }
                    
                    /**
                     * Sets array of all "ExitPLOrder" element
                     */
                    public void setExitPLOrderArray(tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.ExitPL.ExitPLEntry.ExitPLOrder[] exitPLOrderArray)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        arraySetterHelper(exitPLOrderArray, EXITPLORDER$12);
                      }
                    }
                    
                    /**
                     * Sets ith "ExitPLOrder" element
                     */
                    public void setExitPLOrderArray(int i, tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.ExitPL.ExitPLEntry.ExitPLOrder exitPLOrder)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.ExitPL.ExitPLEntry.ExitPLOrder target = null;
                        target = (tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.ExitPL.ExitPLEntry.ExitPLOrder)get_store().find_element_user(EXITPLORDER$12, i);
                        if (target == null)
                        {
                          throw new IndexOutOfBoundsException();
                        }
                        target.set(exitPLOrder);
                      }
                    }
                    
                    /**
                     * Inserts and returns a new empty value (as xml) as the ith "ExitPLOrder" element
                     */
                    public tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.ExitPL.ExitPLEntry.ExitPLOrder insertNewExitPLOrder(int i)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.ExitPL.ExitPLEntry.ExitPLOrder target = null;
                        target = (tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.ExitPL.ExitPLEntry.ExitPLOrder)get_store().insert_element_user(EXITPLORDER$12, i);
                        return target;
                      }
                    }
                    
                    /**
                     * Appends and returns a new empty value (as xml) as the last "ExitPLOrder" element
                     */
                    public tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.ExitPL.ExitPLEntry.ExitPLOrder addNewExitPLOrder()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.ExitPL.ExitPLEntry.ExitPLOrder target = null;
                        target = (tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.ExitPL.ExitPLEntry.ExitPLOrder)get_store().add_element_user(EXITPLORDER$12);
                        return target;
                      }
                    }
                    
                    /**
                     * Removes the ith "ExitPLOrder" element
                     */
                    public void removeExitPLOrder(int i)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        get_store().remove_element(EXITPLORDER$12, i);
                      }
                    }
                    /**
                     * An XML ExitPLOrder(@http://ksp.mkk.com.tr/collateral/message/RT/v0_005).
                     *
                     * This is a complex type.
                     */
                    public static class ExitPLOrderImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.ExitPL.ExitPLEntry.ExitPLOrder
                    {
                      private static final long serialVersionUID = 1L;
                      
                      public ExitPLOrderImpl(org.apache.xmlbeans.SchemaType sType)
                      {
                        super(sType);
                      }
                      
                      private static final javax.xml.namespace.QName ORDERSEQNO$0 = 
                        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/collateral/message/RT/v0_005", "OrderSeqNo");
                      private static final javax.xml.namespace.QName PLREASON$2 = 
                        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/collateral/message/RT/v0_005", "PLReason");
                      private static final javax.xml.namespace.QName MIC$4 = 
                        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/collateral/message/RT/v0_005", "MIC");
                      private static final javax.xml.namespace.QName ISIN$6 = 
                        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/collateral/message/RT/v0_005", "ISIN");
                      private static final javax.xml.namespace.QName SECADDDEF$8 = 
                        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/collateral/message/RT/v0_005", "SecAddDef");
                      private static final javax.xml.namespace.QName PLSENDACCNO$10 = 
                        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/collateral/message/RT/v0_005", "PLSendAccNo");
                      private static final javax.xml.namespace.QName PLSENDSUBACCNO$12 = 
                        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/collateral/message/RT/v0_005", "PLSendSubAccNo");
                      private static final javax.xml.namespace.QName AMOUNT$14 = 
                        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/collateral/message/RT/v0_005", "Amount");
                      private static final javax.xml.namespace.QName SECSENDINSTDESC$16 = 
                        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/collateral/message/RT/v0_005", "SecSendInstDesc");
                      private static final javax.xml.namespace.QName RELATEDMSGID$18 = 
                        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/collateral/message/RT/v0_005", "RelatedMsgId");
                      private static final javax.xml.namespace.QName RELATEDORDERSEQNO$20 = 
                        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/collateral/message/RT/v0_005", "RelatedOrderSeqNo");
                      
                      
                      /**
                       * Gets the "OrderSeqNo" element
                       */
                      public java.math.BigDecimal getOrderSeqNo()
                      {
                        synchronized (monitor())
                        {
                          check_orphaned();
                          org.apache.xmlbeans.SimpleValue target = null;
                          target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ORDERSEQNO$0, 0);
                          if (target == null)
                          {
                            return null;
                          }
                          return target.getBigDecimalValue();
                        }
                      }
                      
                      /**
                       * Gets (as xml) the "OrderSeqNo" element
                       */
                      public tr.com.mkk.ksp.common.message.v0005.CRINumber xgetOrderSeqNo()
                      {
                        synchronized (monitor())
                        {
                          check_orphaned();
                          tr.com.mkk.ksp.common.message.v0005.CRINumber target = null;
                          target = (tr.com.mkk.ksp.common.message.v0005.CRINumber)get_store().find_element_user(ORDERSEQNO$0, 0);
                          return target;
                        }
                      }
                      
                      /**
                       * Sets the "OrderSeqNo" element
                       */
                      public void setOrderSeqNo(java.math.BigDecimal orderSeqNo)
                      {
                        synchronized (monitor())
                        {
                          check_orphaned();
                          org.apache.xmlbeans.SimpleValue target = null;
                          target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ORDERSEQNO$0, 0);
                          if (target == null)
                          {
                            target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ORDERSEQNO$0);
                          }
                          target.setBigDecimalValue(orderSeqNo);
                        }
                      }
                      
                      /**
                       * Sets (as xml) the "OrderSeqNo" element
                       */
                      public void xsetOrderSeqNo(tr.com.mkk.ksp.common.message.v0005.CRINumber orderSeqNo)
                      {
                        synchronized (monitor())
                        {
                          check_orphaned();
                          tr.com.mkk.ksp.common.message.v0005.CRINumber target = null;
                          target = (tr.com.mkk.ksp.common.message.v0005.CRINumber)get_store().find_element_user(ORDERSEQNO$0, 0);
                          if (target == null)
                          {
                            target = (tr.com.mkk.ksp.common.message.v0005.CRINumber)get_store().add_element_user(ORDERSEQNO$0);
                          }
                          target.set(orderSeqNo);
                        }
                      }
                      
                      /**
                       * Gets the "PLReason" element
                       */
                      public tr.com.mkk.ksp.common.message.v0005.PLReasonCode.Enum getPLReason()
                      {
                        synchronized (monitor())
                        {
                          check_orphaned();
                          org.apache.xmlbeans.SimpleValue target = null;
                          target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PLREASON$2, 0);
                          if (target == null)
                          {
                            return null;
                          }
                          return (tr.com.mkk.ksp.common.message.v0005.PLReasonCode.Enum)target.getEnumValue();
                        }
                      }
                      
                      /**
                       * Gets (as xml) the "PLReason" element
                       */
                      public tr.com.mkk.ksp.common.message.v0005.PLReasonCode xgetPLReason()
                      {
                        synchronized (monitor())
                        {
                          check_orphaned();
                          tr.com.mkk.ksp.common.message.v0005.PLReasonCode target = null;
                          target = (tr.com.mkk.ksp.common.message.v0005.PLReasonCode)get_store().find_element_user(PLREASON$2, 0);
                          return target;
                        }
                      }
                      
                      /**
                       * Sets the "PLReason" element
                       */
                      public void setPLReason(tr.com.mkk.ksp.common.message.v0005.PLReasonCode.Enum plReason)
                      {
                        synchronized (monitor())
                        {
                          check_orphaned();
                          org.apache.xmlbeans.SimpleValue target = null;
                          target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PLREASON$2, 0);
                          if (target == null)
                          {
                            target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(PLREASON$2);
                          }
                          target.setEnumValue(plReason);
                        }
                      }
                      
                      /**
                       * Sets (as xml) the "PLReason" element
                       */
                      public void xsetPLReason(tr.com.mkk.ksp.common.message.v0005.PLReasonCode plReason)
                      {
                        synchronized (monitor())
                        {
                          check_orphaned();
                          tr.com.mkk.ksp.common.message.v0005.PLReasonCode target = null;
                          target = (tr.com.mkk.ksp.common.message.v0005.PLReasonCode)get_store().find_element_user(PLREASON$2, 0);
                          if (target == null)
                          {
                            target = (tr.com.mkk.ksp.common.message.v0005.PLReasonCode)get_store().add_element_user(PLREASON$2);
                          }
                          target.set(plReason);
                        }
                      }
                      
                      /**
                       * Gets the "MIC" element
                       */
                      public java.lang.String getMIC()
                      {
                        synchronized (monitor())
                        {
                          check_orphaned();
                          org.apache.xmlbeans.SimpleValue target = null;
                          target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MIC$4, 0);
                          if (target == null)
                          {
                            return null;
                          }
                          return target.getStringValue();
                        }
                      }
                      
                      /**
                       * Gets (as xml) the "MIC" element
                       */
                      public tr.com.mkk.ksp.common.message.v0005.MICCode xgetMIC()
                      {
                        synchronized (monitor())
                        {
                          check_orphaned();
                          tr.com.mkk.ksp.common.message.v0005.MICCode target = null;
                          target = (tr.com.mkk.ksp.common.message.v0005.MICCode)get_store().find_element_user(MIC$4, 0);
                          return target;
                        }
                      }
                      
                      /**
                       * Sets the "MIC" element
                       */
                      public void setMIC(java.lang.String mic)
                      {
                        synchronized (monitor())
                        {
                          check_orphaned();
                          org.apache.xmlbeans.SimpleValue target = null;
                          target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MIC$4, 0);
                          if (target == null)
                          {
                            target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(MIC$4);
                          }
                          target.setStringValue(mic);
                        }
                      }
                      
                      /**
                       * Sets (as xml) the "MIC" element
                       */
                      public void xsetMIC(tr.com.mkk.ksp.common.message.v0005.MICCode mic)
                      {
                        synchronized (monitor())
                        {
                          check_orphaned();
                          tr.com.mkk.ksp.common.message.v0005.MICCode target = null;
                          target = (tr.com.mkk.ksp.common.message.v0005.MICCode)get_store().find_element_user(MIC$4, 0);
                          if (target == null)
                          {
                            target = (tr.com.mkk.ksp.common.message.v0005.MICCode)get_store().add_element_user(MIC$4);
                          }
                          target.set(mic);
                        }
                      }
                      
                      /**
                       * Gets the "ISIN" element
                       */
                      public java.lang.String getISIN()
                      {
                        synchronized (monitor())
                        {
                          check_orphaned();
                          org.apache.xmlbeans.SimpleValue target = null;
                          target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ISIN$6, 0);
                          if (target == null)
                          {
                            return null;
                          }
                          return target.getStringValue();
                        }
                      }
                      
                      /**
                       * Gets (as xml) the "ISIN" element
                       */
                      public tr.com.mkk.ksp.common.message.v0005.ISIN xgetISIN()
                      {
                        synchronized (monitor())
                        {
                          check_orphaned();
                          tr.com.mkk.ksp.common.message.v0005.ISIN target = null;
                          target = (tr.com.mkk.ksp.common.message.v0005.ISIN)get_store().find_element_user(ISIN$6, 0);
                          return target;
                        }
                      }
                      
                      /**
                       * Sets the "ISIN" element
                       */
                      public void setISIN(java.lang.String isin)
                      {
                        synchronized (monitor())
                        {
                          check_orphaned();
                          org.apache.xmlbeans.SimpleValue target = null;
                          target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ISIN$6, 0);
                          if (target == null)
                          {
                            target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ISIN$6);
                          }
                          target.setStringValue(isin);
                        }
                      }
                      
                      /**
                       * Sets (as xml) the "ISIN" element
                       */
                      public void xsetISIN(tr.com.mkk.ksp.common.message.v0005.ISIN isin)
                      {
                        synchronized (monitor())
                        {
                          check_orphaned();
                          tr.com.mkk.ksp.common.message.v0005.ISIN target = null;
                          target = (tr.com.mkk.ksp.common.message.v0005.ISIN)get_store().find_element_user(ISIN$6, 0);
                          if (target == null)
                          {
                            target = (tr.com.mkk.ksp.common.message.v0005.ISIN)get_store().add_element_user(ISIN$6);
                          }
                          target.set(isin);
                        }
                      }
                      
                      /**
                       * Gets the "SecAddDef" element
                       */
                      public java.lang.String getSecAddDef()
                      {
                        synchronized (monitor())
                        {
                          check_orphaned();
                          org.apache.xmlbeans.SimpleValue target = null;
                          target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SECADDDEF$8, 0);
                          if (target == null)
                          {
                            return null;
                          }
                          return target.getStringValue();
                        }
                      }
                      
                      /**
                       * Gets (as xml) the "SecAddDef" element
                       */
                      public tr.com.mkk.ksp.common.message.v0005.SecurityAdditionalDefinitionCode xgetSecAddDef()
                      {
                        synchronized (monitor())
                        {
                          check_orphaned();
                          tr.com.mkk.ksp.common.message.v0005.SecurityAdditionalDefinitionCode target = null;
                          target = (tr.com.mkk.ksp.common.message.v0005.SecurityAdditionalDefinitionCode)get_store().find_element_user(SECADDDEF$8, 0);
                          return target;
                        }
                      }
                      
                      /**
                       * Sets the "SecAddDef" element
                       */
                      public void setSecAddDef(java.lang.String secAddDef)
                      {
                        synchronized (monitor())
                        {
                          check_orphaned();
                          org.apache.xmlbeans.SimpleValue target = null;
                          target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SECADDDEF$8, 0);
                          if (target == null)
                          {
                            target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(SECADDDEF$8);
                          }
                          target.setStringValue(secAddDef);
                        }
                      }
                      
                      /**
                       * Sets (as xml) the "SecAddDef" element
                       */
                      public void xsetSecAddDef(tr.com.mkk.ksp.common.message.v0005.SecurityAdditionalDefinitionCode secAddDef)
                      {
                        synchronized (monitor())
                        {
                          check_orphaned();
                          tr.com.mkk.ksp.common.message.v0005.SecurityAdditionalDefinitionCode target = null;
                          target = (tr.com.mkk.ksp.common.message.v0005.SecurityAdditionalDefinitionCode)get_store().find_element_user(SECADDDEF$8, 0);
                          if (target == null)
                          {
                            target = (tr.com.mkk.ksp.common.message.v0005.SecurityAdditionalDefinitionCode)get_store().add_element_user(SECADDDEF$8);
                          }
                          target.set(secAddDef);
                        }
                      }
                      
                      /**
                       * Gets the "PLSendAccNo" element
                       */
                      public java.lang.String getPLSendAccNo()
                      {
                        synchronized (monitor())
                        {
                          check_orphaned();
                          org.apache.xmlbeans.SimpleValue target = null;
                          target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PLSENDACCNO$10, 0);
                          if (target == null)
                          {
                            return null;
                          }
                          return target.getStringValue();
                        }
                      }
                      
                      /**
                       * Gets (as xml) the "PLSendAccNo" element
                       */
                      public tr.com.mkk.ksp.common.message.v0005.AccountNumber xgetPLSendAccNo()
                      {
                        synchronized (monitor())
                        {
                          check_orphaned();
                          tr.com.mkk.ksp.common.message.v0005.AccountNumber target = null;
                          target = (tr.com.mkk.ksp.common.message.v0005.AccountNumber)get_store().find_element_user(PLSENDACCNO$10, 0);
                          return target;
                        }
                      }
                      
                      /**
                       * Sets the "PLSendAccNo" element
                       */
                      public void setPLSendAccNo(java.lang.String plSendAccNo)
                      {
                        synchronized (monitor())
                        {
                          check_orphaned();
                          org.apache.xmlbeans.SimpleValue target = null;
                          target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PLSENDACCNO$10, 0);
                          if (target == null)
                          {
                            target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(PLSENDACCNO$10);
                          }
                          target.setStringValue(plSendAccNo);
                        }
                      }
                      
                      /**
                       * Sets (as xml) the "PLSendAccNo" element
                       */
                      public void xsetPLSendAccNo(tr.com.mkk.ksp.common.message.v0005.AccountNumber plSendAccNo)
                      {
                        synchronized (monitor())
                        {
                          check_orphaned();
                          tr.com.mkk.ksp.common.message.v0005.AccountNumber target = null;
                          target = (tr.com.mkk.ksp.common.message.v0005.AccountNumber)get_store().find_element_user(PLSENDACCNO$10, 0);
                          if (target == null)
                          {
                            target = (tr.com.mkk.ksp.common.message.v0005.AccountNumber)get_store().add_element_user(PLSENDACCNO$10);
                          }
                          target.set(plSendAccNo);
                        }
                      }
                      
                      /**
                       * Gets the "PLSendSubAccNo" element
                       */
                      public java.lang.String getPLSendSubAccNo()
                      {
                        synchronized (monitor())
                        {
                          check_orphaned();
                          org.apache.xmlbeans.SimpleValue target = null;
                          target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PLSENDSUBACCNO$12, 0);
                          if (target == null)
                          {
                            return null;
                          }
                          return target.getStringValue();
                        }
                      }
                      
                      /**
                       * Gets (as xml) the "PLSendSubAccNo" element
                       */
                      public tr.com.mkk.ksp.common.message.v0005.SubAccountCode xgetPLSendSubAccNo()
                      {
                        synchronized (monitor())
                        {
                          check_orphaned();
                          tr.com.mkk.ksp.common.message.v0005.SubAccountCode target = null;
                          target = (tr.com.mkk.ksp.common.message.v0005.SubAccountCode)get_store().find_element_user(PLSENDSUBACCNO$12, 0);
                          return target;
                        }
                      }
                      
                      /**
                       * Sets the "PLSendSubAccNo" element
                       */
                      public void setPLSendSubAccNo(java.lang.String plSendSubAccNo)
                      {
                        synchronized (monitor())
                        {
                          check_orphaned();
                          org.apache.xmlbeans.SimpleValue target = null;
                          target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PLSENDSUBACCNO$12, 0);
                          if (target == null)
                          {
                            target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(PLSENDSUBACCNO$12);
                          }
                          target.setStringValue(plSendSubAccNo);
                        }
                      }
                      
                      /**
                       * Sets (as xml) the "PLSendSubAccNo" element
                       */
                      public void xsetPLSendSubAccNo(tr.com.mkk.ksp.common.message.v0005.SubAccountCode plSendSubAccNo)
                      {
                        synchronized (monitor())
                        {
                          check_orphaned();
                          tr.com.mkk.ksp.common.message.v0005.SubAccountCode target = null;
                          target = (tr.com.mkk.ksp.common.message.v0005.SubAccountCode)get_store().find_element_user(PLSENDSUBACCNO$12, 0);
                          if (target == null)
                          {
                            target = (tr.com.mkk.ksp.common.message.v0005.SubAccountCode)get_store().add_element_user(PLSENDSUBACCNO$12);
                          }
                          target.set(plSendSubAccNo);
                        }
                      }
                      
                      /**
                       * Gets the "Amount" element
                       */
                      public java.math.BigDecimal getAmount()
                      {
                        synchronized (monitor())
                        {
                          check_orphaned();
                          org.apache.xmlbeans.SimpleValue target = null;
                          target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(AMOUNT$14, 0);
                          if (target == null)
                          {
                            return null;
                          }
                          return target.getBigDecimalValue();
                        }
                      }
                      
                      /**
                       * Gets (as xml) the "Amount" element
                       */
                      public tr.com.mkk.ksp.common.message.v0005.AmountType xgetAmount()
                      {
                        synchronized (monitor())
                        {
                          check_orphaned();
                          tr.com.mkk.ksp.common.message.v0005.AmountType target = null;
                          target = (tr.com.mkk.ksp.common.message.v0005.AmountType)get_store().find_element_user(AMOUNT$14, 0);
                          return target;
                        }
                      }
                      
                      /**
                       * Sets the "Amount" element
                       */
                      public void setAmount(java.math.BigDecimal amount)
                      {
                        synchronized (monitor())
                        {
                          check_orphaned();
                          org.apache.xmlbeans.SimpleValue target = null;
                          target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(AMOUNT$14, 0);
                          if (target == null)
                          {
                            target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(AMOUNT$14);
                          }
                          target.setBigDecimalValue(amount);
                        }
                      }
                      
                      /**
                       * Sets (as xml) the "Amount" element
                       */
                      public void xsetAmount(tr.com.mkk.ksp.common.message.v0005.AmountType amount)
                      {
                        synchronized (monitor())
                        {
                          check_orphaned();
                          tr.com.mkk.ksp.common.message.v0005.AmountType target = null;
                          target = (tr.com.mkk.ksp.common.message.v0005.AmountType)get_store().find_element_user(AMOUNT$14, 0);
                          if (target == null)
                          {
                            target = (tr.com.mkk.ksp.common.message.v0005.AmountType)get_store().add_element_user(AMOUNT$14);
                          }
                          target.set(amount);
                        }
                      }
                      
                      /**
                       * Gets the "SecSendInstDesc" element
                       */
                      public java.lang.String getSecSendInstDesc()
                      {
                        synchronized (monitor())
                        {
                          check_orphaned();
                          org.apache.xmlbeans.SimpleValue target = null;
                          target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SECSENDINSTDESC$16, 0);
                          if (target == null)
                          {
                            return null;
                          }
                          return target.getStringValue();
                        }
                      }
                      
                      /**
                       * Gets (as xml) the "SecSendInstDesc" element
                       */
                      public tr.com.mkk.ksp.common.message.v0005.FreeDescriptionType xgetSecSendInstDesc()
                      {
                        synchronized (monitor())
                        {
                          check_orphaned();
                          tr.com.mkk.ksp.common.message.v0005.FreeDescriptionType target = null;
                          target = (tr.com.mkk.ksp.common.message.v0005.FreeDescriptionType)get_store().find_element_user(SECSENDINSTDESC$16, 0);
                          return target;
                        }
                      }
                      
                      /**
                       * Sets the "SecSendInstDesc" element
                       */
                      public void setSecSendInstDesc(java.lang.String secSendInstDesc)
                      {
                        synchronized (monitor())
                        {
                          check_orphaned();
                          org.apache.xmlbeans.SimpleValue target = null;
                          target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SECSENDINSTDESC$16, 0);
                          if (target == null)
                          {
                            target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(SECSENDINSTDESC$16);
                          }
                          target.setStringValue(secSendInstDesc);
                        }
                      }
                      
                      /**
                       * Sets (as xml) the "SecSendInstDesc" element
                       */
                      public void xsetSecSendInstDesc(tr.com.mkk.ksp.common.message.v0005.FreeDescriptionType secSendInstDesc)
                      {
                        synchronized (monitor())
                        {
                          check_orphaned();
                          tr.com.mkk.ksp.common.message.v0005.FreeDescriptionType target = null;
                          target = (tr.com.mkk.ksp.common.message.v0005.FreeDescriptionType)get_store().find_element_user(SECSENDINSTDESC$16, 0);
                          if (target == null)
                          {
                            target = (tr.com.mkk.ksp.common.message.v0005.FreeDescriptionType)get_store().add_element_user(SECSENDINSTDESC$16);
                          }
                          target.set(secSendInstDesc);
                        }
                      }
                      
                      /**
                       * Gets the "RelatedMsgId" element
                       */
                      public java.math.BigInteger getRelatedMsgId()
                      {
                        synchronized (monitor())
                        {
                          check_orphaned();
                          org.apache.xmlbeans.SimpleValue target = null;
                          target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(RELATEDMSGID$18, 0);
                          if (target == null)
                          {
                            return null;
                          }
                          return target.getBigIntegerValue();
                        }
                      }
                      
                      /**
                       * Gets (as xml) the "RelatedMsgId" element
                       */
                      public tr.com.mkk.ksp.common.message.v0005.MessageId xgetRelatedMsgId()
                      {
                        synchronized (monitor())
                        {
                          check_orphaned();
                          tr.com.mkk.ksp.common.message.v0005.MessageId target = null;
                          target = (tr.com.mkk.ksp.common.message.v0005.MessageId)get_store().find_element_user(RELATEDMSGID$18, 0);
                          return target;
                        }
                      }
                      
                      /**
                       * True if has "RelatedMsgId" element
                       */
                      public boolean isSetRelatedMsgId()
                      {
                        synchronized (monitor())
                        {
                          check_orphaned();
                          return get_store().count_elements(RELATEDMSGID$18) != 0;
                        }
                      }
                      
                      /**
                       * Sets the "RelatedMsgId" element
                       */
                      public void setRelatedMsgId(java.math.BigInteger relatedMsgId)
                      {
                        synchronized (monitor())
                        {
                          check_orphaned();
                          org.apache.xmlbeans.SimpleValue target = null;
                          target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(RELATEDMSGID$18, 0);
                          if (target == null)
                          {
                            target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(RELATEDMSGID$18);
                          }
                          target.setBigIntegerValue(relatedMsgId);
                        }
                      }
                      
                      /**
                       * Sets (as xml) the "RelatedMsgId" element
                       */
                      public void xsetRelatedMsgId(tr.com.mkk.ksp.common.message.v0005.MessageId relatedMsgId)
                      {
                        synchronized (monitor())
                        {
                          check_orphaned();
                          tr.com.mkk.ksp.common.message.v0005.MessageId target = null;
                          target = (tr.com.mkk.ksp.common.message.v0005.MessageId)get_store().find_element_user(RELATEDMSGID$18, 0);
                          if (target == null)
                          {
                            target = (tr.com.mkk.ksp.common.message.v0005.MessageId)get_store().add_element_user(RELATEDMSGID$18);
                          }
                          target.set(relatedMsgId);
                        }
                      }
                      
                      /**
                       * Unsets the "RelatedMsgId" element
                       */
                      public void unsetRelatedMsgId()
                      {
                        synchronized (monitor())
                        {
                          check_orphaned();
                          get_store().remove_element(RELATEDMSGID$18, 0);
                        }
                      }
                      
                      /**
                       * Gets the "RelatedOrderSeqNo" element
                       */
                      public java.math.BigDecimal getRelatedOrderSeqNo()
                      {
                        synchronized (monitor())
                        {
                          check_orphaned();
                          org.apache.xmlbeans.SimpleValue target = null;
                          target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(RELATEDORDERSEQNO$20, 0);
                          if (target == null)
                          {
                            return null;
                          }
                          return target.getBigDecimalValue();
                        }
                      }
                      
                      /**
                       * Gets (as xml) the "RelatedOrderSeqNo" element
                       */
                      public tr.com.mkk.ksp.common.message.v0005.CRINumber xgetRelatedOrderSeqNo()
                      {
                        synchronized (monitor())
                        {
                          check_orphaned();
                          tr.com.mkk.ksp.common.message.v0005.CRINumber target = null;
                          target = (tr.com.mkk.ksp.common.message.v0005.CRINumber)get_store().find_element_user(RELATEDORDERSEQNO$20, 0);
                          return target;
                        }
                      }
                      
                      /**
                       * True if has "RelatedOrderSeqNo" element
                       */
                      public boolean isSetRelatedOrderSeqNo()
                      {
                        synchronized (monitor())
                        {
                          check_orphaned();
                          return get_store().count_elements(RELATEDORDERSEQNO$20) != 0;
                        }
                      }
                      
                      /**
                       * Sets the "RelatedOrderSeqNo" element
                       */
                      public void setRelatedOrderSeqNo(java.math.BigDecimal relatedOrderSeqNo)
                      {
                        synchronized (monitor())
                        {
                          check_orphaned();
                          org.apache.xmlbeans.SimpleValue target = null;
                          target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(RELATEDORDERSEQNO$20, 0);
                          if (target == null)
                          {
                            target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(RELATEDORDERSEQNO$20);
                          }
                          target.setBigDecimalValue(relatedOrderSeqNo);
                        }
                      }
                      
                      /**
                       * Sets (as xml) the "RelatedOrderSeqNo" element
                       */
                      public void xsetRelatedOrderSeqNo(tr.com.mkk.ksp.common.message.v0005.CRINumber relatedOrderSeqNo)
                      {
                        synchronized (monitor())
                        {
                          check_orphaned();
                          tr.com.mkk.ksp.common.message.v0005.CRINumber target = null;
                          target = (tr.com.mkk.ksp.common.message.v0005.CRINumber)get_store().find_element_user(RELATEDORDERSEQNO$20, 0);
                          if (target == null)
                          {
                            target = (tr.com.mkk.ksp.common.message.v0005.CRINumber)get_store().add_element_user(RELATEDORDERSEQNO$20);
                          }
                          target.set(relatedOrderSeqNo);
                        }
                      }
                      
                      /**
                       * Unsets the "RelatedOrderSeqNo" element
                       */
                      public void unsetRelatedOrderSeqNo()
                      {
                        synchronized (monitor())
                        {
                          check_orphaned();
                          get_store().remove_element(RELATEDORDERSEQNO$20, 0);
                        }
                      }
                    }
                }
            }
            /**
             * An XML SellPL(@http://ksp.mkk.com.tr/collateral/message/RT/v0_005).
             *
             * This is a complex type.
             */
            public static class SellPLImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.SellPL
            {
                private static final long serialVersionUID = 1L;
                
                public SellPLImpl(org.apache.xmlbeans.SchemaType sType)
                {
                    super(sType);
                }
                
                private static final javax.xml.namespace.QName SELLPLENTRY$0 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/collateral/message/RT/v0_005", "SellPLEntry");
                
                
                /**
                 * Gets the "SellPLEntry" element
                 */
                public tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.SellPL.SellPLEntry getSellPLEntry()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.SellPL.SellPLEntry target = null;
                      target = (tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.SellPL.SellPLEntry)get_store().find_element_user(SELLPLENTRY$0, 0);
                      if (target == null)
                      {
                        return null;
                      }
                      return target;
                    }
                }
                
                /**
                 * Sets the "SellPLEntry" element
                 */
                public void setSellPLEntry(tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.SellPL.SellPLEntry sellPLEntry)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.SellPL.SellPLEntry target = null;
                      target = (tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.SellPL.SellPLEntry)get_store().find_element_user(SELLPLENTRY$0, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.SellPL.SellPLEntry)get_store().add_element_user(SELLPLENTRY$0);
                      }
                      target.set(sellPLEntry);
                    }
                }
                
                /**
                 * Appends and returns a new empty "SellPLEntry" element
                 */
                public tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.SellPL.SellPLEntry addNewSellPLEntry()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.SellPL.SellPLEntry target = null;
                      target = (tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.SellPL.SellPLEntry)get_store().add_element_user(SELLPLENTRY$0);
                      return target;
                    }
                }
                /**
                 * An XML SellPLEntry(@http://ksp.mkk.com.tr/collateral/message/RT/v0_005).
                 *
                 * This is a complex type.
                 */
                public static class SellPLEntryImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.SellPL.SellPLEntry
                {
                    private static final long serialVersionUID = 1L;
                    
                    public SellPLEntryImpl(org.apache.xmlbeans.SchemaType sType)
                    {
                      super(sType);
                    }
                    
                    private static final javax.xml.namespace.QName CSDINSTCODE$0 = 
                      new javax.xml.namespace.QName("http://ksp.mkk.com.tr/collateral/message/RT/v0_005", "CsdInstCode");
                    private static final javax.xml.namespace.QName VALUEDATE$2 = 
                      new javax.xml.namespace.QName("http://ksp.mkk.com.tr/collateral/message/RT/v0_005", "ValueDate");
                    private static final javax.xml.namespace.QName SENDINSTCODE$4 = 
                      new javax.xml.namespace.QName("http://ksp.mkk.com.tr/collateral/message/RT/v0_005", "SendInstCode");
                    private static final javax.xml.namespace.QName CSDPORTACCNO$6 = 
                      new javax.xml.namespace.QName("http://ksp.mkk.com.tr/collateral/message/RT/v0_005", "CsdPortAccNo");
                    private static final javax.xml.namespace.QName CSDPORTSUBACCNO$8 = 
                      new javax.xml.namespace.QName("http://ksp.mkk.com.tr/collateral/message/RT/v0_005", "CsdPortSubAccNo");
                    private static final javax.xml.namespace.QName PLCSDACCNO$10 = 
                      new javax.xml.namespace.QName("http://ksp.mkk.com.tr/collateral/message/RT/v0_005", "PLCsdAccNo");
                    private static final javax.xml.namespace.QName PLCSDSUBACCNO$12 = 
                      new javax.xml.namespace.QName("http://ksp.mkk.com.tr/collateral/message/RT/v0_005", "PLCsdSubAccNo");
                    private static final javax.xml.namespace.QName PLREF$14 = 
                      new javax.xml.namespace.QName("http://ksp.mkk.com.tr/collateral/message/RT/v0_005", "PLRef");
                    private static final javax.xml.namespace.QName SELLSECURITYORDER$16 = 
                      new javax.xml.namespace.QName("http://ksp.mkk.com.tr/collateral/message/RT/v0_005", "SellSecurityOrder");
                    
                    
                    /**
                     * Gets the "CsdInstCode" element
                     */
                    public java.lang.String getCsdInstCode()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CSDINSTCODE$0, 0);
                        if (target == null)
                        {
                          return null;
                        }
                        return target.getStringValue();
                      }
                    }
                    
                    /**
                     * Gets (as xml) the "CsdInstCode" element
                     */
                    public tr.com.mkk.ksp.common.message.v0005.MemberCode xgetCsdInstCode()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.MemberCode target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.MemberCode)get_store().find_element_user(CSDINSTCODE$0, 0);
                        return target;
                      }
                    }
                    
                    /**
                     * Sets the "CsdInstCode" element
                     */
                    public void setCsdInstCode(java.lang.String csdInstCode)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CSDINSTCODE$0, 0);
                        if (target == null)
                        {
                          target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CSDINSTCODE$0);
                        }
                        target.setStringValue(csdInstCode);
                      }
                    }
                    
                    /**
                     * Sets (as xml) the "CsdInstCode" element
                     */
                    public void xsetCsdInstCode(tr.com.mkk.ksp.common.message.v0005.MemberCode csdInstCode)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.MemberCode target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.MemberCode)get_store().find_element_user(CSDINSTCODE$0, 0);
                        if (target == null)
                        {
                          target = (tr.com.mkk.ksp.common.message.v0005.MemberCode)get_store().add_element_user(CSDINSTCODE$0);
                        }
                        target.set(csdInstCode);
                      }
                    }
                    
                    /**
                     * Gets the "ValueDate" element
                     */
                    public java.lang.String getValueDate()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(VALUEDATE$2, 0);
                        if (target == null)
                        {
                          return null;
                        }
                        return target.getStringValue();
                      }
                    }
                    
                    /**
                     * Gets (as xml) the "ValueDate" element
                     */
                    public tr.com.mkk.ksp.common.message.v0005.DateType xgetValueDate()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.DateType target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.DateType)get_store().find_element_user(VALUEDATE$2, 0);
                        return target;
                      }
                    }
                    
                    /**
                     * Sets the "ValueDate" element
                     */
                    public void setValueDate(java.lang.String valueDate)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(VALUEDATE$2, 0);
                        if (target == null)
                        {
                          target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(VALUEDATE$2);
                        }
                        target.setStringValue(valueDate);
                      }
                    }
                    
                    /**
                     * Sets (as xml) the "ValueDate" element
                     */
                    public void xsetValueDate(tr.com.mkk.ksp.common.message.v0005.DateType valueDate)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.DateType target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.DateType)get_store().find_element_user(VALUEDATE$2, 0);
                        if (target == null)
                        {
                          target = (tr.com.mkk.ksp.common.message.v0005.DateType)get_store().add_element_user(VALUEDATE$2);
                        }
                        target.set(valueDate);
                      }
                    }
                    
                    /**
                     * Gets the "SendInstCode" element
                     */
                    public java.lang.String getSendInstCode()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SENDINSTCODE$4, 0);
                        if (target == null)
                        {
                          return null;
                        }
                        return target.getStringValue();
                      }
                    }
                    
                    /**
                     * Gets (as xml) the "SendInstCode" element
                     */
                    public tr.com.mkk.ksp.common.message.v0005.MemberCode xgetSendInstCode()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.MemberCode target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.MemberCode)get_store().find_element_user(SENDINSTCODE$4, 0);
                        return target;
                      }
                    }
                    
                    /**
                     * Sets the "SendInstCode" element
                     */
                    public void setSendInstCode(java.lang.String sendInstCode)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SENDINSTCODE$4, 0);
                        if (target == null)
                        {
                          target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(SENDINSTCODE$4);
                        }
                        target.setStringValue(sendInstCode);
                      }
                    }
                    
                    /**
                     * Sets (as xml) the "SendInstCode" element
                     */
                    public void xsetSendInstCode(tr.com.mkk.ksp.common.message.v0005.MemberCode sendInstCode)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.MemberCode target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.MemberCode)get_store().find_element_user(SENDINSTCODE$4, 0);
                        if (target == null)
                        {
                          target = (tr.com.mkk.ksp.common.message.v0005.MemberCode)get_store().add_element_user(SENDINSTCODE$4);
                        }
                        target.set(sendInstCode);
                      }
                    }
                    
                    /**
                     * Gets the "CsdPortAccNo" element
                     */
                    public java.lang.String getCsdPortAccNo()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CSDPORTACCNO$6, 0);
                        if (target == null)
                        {
                          return null;
                        }
                        return target.getStringValue();
                      }
                    }
                    
                    /**
                     * Gets (as xml) the "CsdPortAccNo" element
                     */
                    public tr.com.mkk.ksp.common.message.v0005.AccountNumber xgetCsdPortAccNo()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.AccountNumber target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.AccountNumber)get_store().find_element_user(CSDPORTACCNO$6, 0);
                        return target;
                      }
                    }
                    
                    /**
                     * Sets the "CsdPortAccNo" element
                     */
                    public void setCsdPortAccNo(java.lang.String csdPortAccNo)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CSDPORTACCNO$6, 0);
                        if (target == null)
                        {
                          target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CSDPORTACCNO$6);
                        }
                        target.setStringValue(csdPortAccNo);
                      }
                    }
                    
                    /**
                     * Sets (as xml) the "CsdPortAccNo" element
                     */
                    public void xsetCsdPortAccNo(tr.com.mkk.ksp.common.message.v0005.AccountNumber csdPortAccNo)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.AccountNumber target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.AccountNumber)get_store().find_element_user(CSDPORTACCNO$6, 0);
                        if (target == null)
                        {
                          target = (tr.com.mkk.ksp.common.message.v0005.AccountNumber)get_store().add_element_user(CSDPORTACCNO$6);
                        }
                        target.set(csdPortAccNo);
                      }
                    }
                    
                    /**
                     * Gets the "CsdPortSubAccNo" element
                     */
                    public java.lang.String getCsdPortSubAccNo()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CSDPORTSUBACCNO$8, 0);
                        if (target == null)
                        {
                          return null;
                        }
                        return target.getStringValue();
                      }
                    }
                    
                    /**
                     * Gets (as xml) the "CsdPortSubAccNo" element
                     */
                    public tr.com.mkk.ksp.common.message.v0005.SubAccountCode xgetCsdPortSubAccNo()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.SubAccountCode target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.SubAccountCode)get_store().find_element_user(CSDPORTSUBACCNO$8, 0);
                        return target;
                      }
                    }
                    
                    /**
                     * Sets the "CsdPortSubAccNo" element
                     */
                    public void setCsdPortSubAccNo(java.lang.String csdPortSubAccNo)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CSDPORTSUBACCNO$8, 0);
                        if (target == null)
                        {
                          target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CSDPORTSUBACCNO$8);
                        }
                        target.setStringValue(csdPortSubAccNo);
                      }
                    }
                    
                    /**
                     * Sets (as xml) the "CsdPortSubAccNo" element
                     */
                    public void xsetCsdPortSubAccNo(tr.com.mkk.ksp.common.message.v0005.SubAccountCode csdPortSubAccNo)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.SubAccountCode target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.SubAccountCode)get_store().find_element_user(CSDPORTSUBACCNO$8, 0);
                        if (target == null)
                        {
                          target = (tr.com.mkk.ksp.common.message.v0005.SubAccountCode)get_store().add_element_user(CSDPORTSUBACCNO$8);
                        }
                        target.set(csdPortSubAccNo);
                      }
                    }
                    
                    /**
                     * Gets the "PLCsdAccNo" element
                     */
                    public java.lang.String getPLCsdAccNo()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PLCSDACCNO$10, 0);
                        if (target == null)
                        {
                          return null;
                        }
                        return target.getStringValue();
                      }
                    }
                    
                    /**
                     * Gets (as xml) the "PLCsdAccNo" element
                     */
                    public tr.com.mkk.ksp.common.message.v0005.AccountNumber xgetPLCsdAccNo()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.AccountNumber target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.AccountNumber)get_store().find_element_user(PLCSDACCNO$10, 0);
                        return target;
                      }
                    }
                    
                    /**
                     * Sets the "PLCsdAccNo" element
                     */
                    public void setPLCsdAccNo(java.lang.String plCsdAccNo)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PLCSDACCNO$10, 0);
                        if (target == null)
                        {
                          target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(PLCSDACCNO$10);
                        }
                        target.setStringValue(plCsdAccNo);
                      }
                    }
                    
                    /**
                     * Sets (as xml) the "PLCsdAccNo" element
                     */
                    public void xsetPLCsdAccNo(tr.com.mkk.ksp.common.message.v0005.AccountNumber plCsdAccNo)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.AccountNumber target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.AccountNumber)get_store().find_element_user(PLCSDACCNO$10, 0);
                        if (target == null)
                        {
                          target = (tr.com.mkk.ksp.common.message.v0005.AccountNumber)get_store().add_element_user(PLCSDACCNO$10);
                        }
                        target.set(plCsdAccNo);
                      }
                    }
                    
                    /**
                     * Gets the "PLCsdSubAccNo" element
                     */
                    public java.lang.String getPLCsdSubAccNo()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PLCSDSUBACCNO$12, 0);
                        if (target == null)
                        {
                          return null;
                        }
                        return target.getStringValue();
                      }
                    }
                    
                    /**
                     * Gets (as xml) the "PLCsdSubAccNo" element
                     */
                    public tr.com.mkk.ksp.common.message.v0005.SubAccountCode xgetPLCsdSubAccNo()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.SubAccountCode target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.SubAccountCode)get_store().find_element_user(PLCSDSUBACCNO$12, 0);
                        return target;
                      }
                    }
                    
                    /**
                     * Sets the "PLCsdSubAccNo" element
                     */
                    public void setPLCsdSubAccNo(java.lang.String plCsdSubAccNo)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PLCSDSUBACCNO$12, 0);
                        if (target == null)
                        {
                          target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(PLCSDSUBACCNO$12);
                        }
                        target.setStringValue(plCsdSubAccNo);
                      }
                    }
                    
                    /**
                     * Sets (as xml) the "PLCsdSubAccNo" element
                     */
                    public void xsetPLCsdSubAccNo(tr.com.mkk.ksp.common.message.v0005.SubAccountCode plCsdSubAccNo)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.SubAccountCode target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.SubAccountCode)get_store().find_element_user(PLCSDSUBACCNO$12, 0);
                        if (target == null)
                        {
                          target = (tr.com.mkk.ksp.common.message.v0005.SubAccountCode)get_store().add_element_user(PLCSDSUBACCNO$12);
                        }
                        target.set(plCsdSubAccNo);
                      }
                    }
                    
                    /**
                     * Gets the "PLRef" element
                     */
                    public java.lang.String getPLRef()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PLREF$14, 0);
                        if (target == null)
                        {
                          return null;
                        }
                        return target.getStringValue();
                      }
                    }
                    
                    /**
                     * Gets (as xml) the "PLRef" element
                     */
                    public tr.com.mkk.ksp.common.message.v0005.MessageReference xgetPLRef()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.MessageReference target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.MessageReference)get_store().find_element_user(PLREF$14, 0);
                        return target;
                      }
                    }
                    
                    /**
                     * Sets the "PLRef" element
                     */
                    public void setPLRef(java.lang.String plRef)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PLREF$14, 0);
                        if (target == null)
                        {
                          target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(PLREF$14);
                        }
                        target.setStringValue(plRef);
                      }
                    }
                    
                    /**
                     * Sets (as xml) the "PLRef" element
                     */
                    public void xsetPLRef(tr.com.mkk.ksp.common.message.v0005.MessageReference plRef)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.MessageReference target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.MessageReference)get_store().find_element_user(PLREF$14, 0);
                        if (target == null)
                        {
                          target = (tr.com.mkk.ksp.common.message.v0005.MessageReference)get_store().add_element_user(PLREF$14);
                        }
                        target.set(plRef);
                      }
                    }
                    
                    /**
                     * Gets array of all "SellSecurityOrder" elements
                     */
                    public tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.SellPL.SellPLEntry.SellSecurityOrder[] getSellSecurityOrderArray()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        java.util.List targetList = new java.util.ArrayList();
                        get_store().find_all_element_users(SELLSECURITYORDER$16, targetList);
                        tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.SellPL.SellPLEntry.SellSecurityOrder[] result = new tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.SellPL.SellPLEntry.SellSecurityOrder[targetList.size()];
                        targetList.toArray(result);
                        return result;
                      }
                    }
                    
                    /**
                     * Gets ith "SellSecurityOrder" element
                     */
                    public tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.SellPL.SellPLEntry.SellSecurityOrder getSellSecurityOrderArray(int i)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.SellPL.SellPLEntry.SellSecurityOrder target = null;
                        target = (tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.SellPL.SellPLEntry.SellSecurityOrder)get_store().find_element_user(SELLSECURITYORDER$16, i);
                        if (target == null)
                        {
                          throw new IndexOutOfBoundsException();
                        }
                        return target;
                      }
                    }
                    
                    /**
                     * Returns number of "SellSecurityOrder" element
                     */
                    public int sizeOfSellSecurityOrderArray()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        return get_store().count_elements(SELLSECURITYORDER$16);
                      }
                    }
                    
                    /**
                     * Sets array of all "SellSecurityOrder" element
                     */
                    public void setSellSecurityOrderArray(tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.SellPL.SellPLEntry.SellSecurityOrder[] sellSecurityOrderArray)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        arraySetterHelper(sellSecurityOrderArray, SELLSECURITYORDER$16);
                      }
                    }
                    
                    /**
                     * Sets ith "SellSecurityOrder" element
                     */
                    public void setSellSecurityOrderArray(int i, tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.SellPL.SellPLEntry.SellSecurityOrder sellSecurityOrder)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.SellPL.SellPLEntry.SellSecurityOrder target = null;
                        target = (tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.SellPL.SellPLEntry.SellSecurityOrder)get_store().find_element_user(SELLSECURITYORDER$16, i);
                        if (target == null)
                        {
                          throw new IndexOutOfBoundsException();
                        }
                        target.set(sellSecurityOrder);
                      }
                    }
                    
                    /**
                     * Inserts and returns a new empty value (as xml) as the ith "SellSecurityOrder" element
                     */
                    public tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.SellPL.SellPLEntry.SellSecurityOrder insertNewSellSecurityOrder(int i)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.SellPL.SellPLEntry.SellSecurityOrder target = null;
                        target = (tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.SellPL.SellPLEntry.SellSecurityOrder)get_store().insert_element_user(SELLSECURITYORDER$16, i);
                        return target;
                      }
                    }
                    
                    /**
                     * Appends and returns a new empty value (as xml) as the last "SellSecurityOrder" element
                     */
                    public tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.SellPL.SellPLEntry.SellSecurityOrder addNewSellSecurityOrder()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.SellPL.SellPLEntry.SellSecurityOrder target = null;
                        target = (tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.SellPL.SellPLEntry.SellSecurityOrder)get_store().add_element_user(SELLSECURITYORDER$16);
                        return target;
                      }
                    }
                    
                    /**
                     * Removes the ith "SellSecurityOrder" element
                     */
                    public void removeSellSecurityOrder(int i)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        get_store().remove_element(SELLSECURITYORDER$16, i);
                      }
                    }
                    /**
                     * An XML SellSecurityOrder(@http://ksp.mkk.com.tr/collateral/message/RT/v0_005).
                     *
                     * This is a complex type.
                     */
                    public static class SellSecurityOrderImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.SellPL.SellPLEntry.SellSecurityOrder
                    {
                      private static final long serialVersionUID = 1L;
                      
                      public SellSecurityOrderImpl(org.apache.xmlbeans.SchemaType sType)
                      {
                        super(sType);
                      }
                      
                      private static final javax.xml.namespace.QName MIC$0 = 
                        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/collateral/message/RT/v0_005", "MIC");
                      private static final javax.xml.namespace.QName ISIN$2 = 
                        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/collateral/message/RT/v0_005", "ISIN");
                      private static final javax.xml.namespace.QName SECADDDEF$4 = 
                        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/collateral/message/RT/v0_005", "SecAddDef");
                      private static final javax.xml.namespace.QName PLREASON$6 = 
                        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/collateral/message/RT/v0_005", "PLReason");
                      private static final javax.xml.namespace.QName PLSENDACCNO$8 = 
                        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/collateral/message/RT/v0_005", "PLSendAccNo");
                      private static final javax.xml.namespace.QName AMOUNT$10 = 
                        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/collateral/message/RT/v0_005", "Amount");
                      
                      
                      /**
                       * Gets the "MIC" element
                       */
                      public java.lang.String getMIC()
                      {
                        synchronized (monitor())
                        {
                          check_orphaned();
                          org.apache.xmlbeans.SimpleValue target = null;
                          target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MIC$0, 0);
                          if (target == null)
                          {
                            return null;
                          }
                          return target.getStringValue();
                        }
                      }
                      
                      /**
                       * Gets (as xml) the "MIC" element
                       */
                      public tr.com.mkk.ksp.common.message.v0005.MICCode xgetMIC()
                      {
                        synchronized (monitor())
                        {
                          check_orphaned();
                          tr.com.mkk.ksp.common.message.v0005.MICCode target = null;
                          target = (tr.com.mkk.ksp.common.message.v0005.MICCode)get_store().find_element_user(MIC$0, 0);
                          return target;
                        }
                      }
                      
                      /**
                       * Sets the "MIC" element
                       */
                      public void setMIC(java.lang.String mic)
                      {
                        synchronized (monitor())
                        {
                          check_orphaned();
                          org.apache.xmlbeans.SimpleValue target = null;
                          target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MIC$0, 0);
                          if (target == null)
                          {
                            target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(MIC$0);
                          }
                          target.setStringValue(mic);
                        }
                      }
                      
                      /**
                       * Sets (as xml) the "MIC" element
                       */
                      public void xsetMIC(tr.com.mkk.ksp.common.message.v0005.MICCode mic)
                      {
                        synchronized (monitor())
                        {
                          check_orphaned();
                          tr.com.mkk.ksp.common.message.v0005.MICCode target = null;
                          target = (tr.com.mkk.ksp.common.message.v0005.MICCode)get_store().find_element_user(MIC$0, 0);
                          if (target == null)
                          {
                            target = (tr.com.mkk.ksp.common.message.v0005.MICCode)get_store().add_element_user(MIC$0);
                          }
                          target.set(mic);
                        }
                      }
                      
                      /**
                       * Gets the "ISIN" element
                       */
                      public java.lang.String getISIN()
                      {
                        synchronized (monitor())
                        {
                          check_orphaned();
                          org.apache.xmlbeans.SimpleValue target = null;
                          target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ISIN$2, 0);
                          if (target == null)
                          {
                            return null;
                          }
                          return target.getStringValue();
                        }
                      }
                      
                      /**
                       * Gets (as xml) the "ISIN" element
                       */
                      public tr.com.mkk.ksp.common.message.v0005.ISIN xgetISIN()
                      {
                        synchronized (monitor())
                        {
                          check_orphaned();
                          tr.com.mkk.ksp.common.message.v0005.ISIN target = null;
                          target = (tr.com.mkk.ksp.common.message.v0005.ISIN)get_store().find_element_user(ISIN$2, 0);
                          return target;
                        }
                      }
                      
                      /**
                       * Sets the "ISIN" element
                       */
                      public void setISIN(java.lang.String isin)
                      {
                        synchronized (monitor())
                        {
                          check_orphaned();
                          org.apache.xmlbeans.SimpleValue target = null;
                          target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ISIN$2, 0);
                          if (target == null)
                          {
                            target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ISIN$2);
                          }
                          target.setStringValue(isin);
                        }
                      }
                      
                      /**
                       * Sets (as xml) the "ISIN" element
                       */
                      public void xsetISIN(tr.com.mkk.ksp.common.message.v0005.ISIN isin)
                      {
                        synchronized (monitor())
                        {
                          check_orphaned();
                          tr.com.mkk.ksp.common.message.v0005.ISIN target = null;
                          target = (tr.com.mkk.ksp.common.message.v0005.ISIN)get_store().find_element_user(ISIN$2, 0);
                          if (target == null)
                          {
                            target = (tr.com.mkk.ksp.common.message.v0005.ISIN)get_store().add_element_user(ISIN$2);
                          }
                          target.set(isin);
                        }
                      }
                      
                      /**
                       * Gets the "SecAddDef" element
                       */
                      public java.lang.String getSecAddDef()
                      {
                        synchronized (monitor())
                        {
                          check_orphaned();
                          org.apache.xmlbeans.SimpleValue target = null;
                          target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SECADDDEF$4, 0);
                          if (target == null)
                          {
                            return null;
                          }
                          return target.getStringValue();
                        }
                      }
                      
                      /**
                       * Gets (as xml) the "SecAddDef" element
                       */
                      public tr.com.mkk.ksp.common.message.v0005.SecurityAdditionalDefinitionCode xgetSecAddDef()
                      {
                        synchronized (monitor())
                        {
                          check_orphaned();
                          tr.com.mkk.ksp.common.message.v0005.SecurityAdditionalDefinitionCode target = null;
                          target = (tr.com.mkk.ksp.common.message.v0005.SecurityAdditionalDefinitionCode)get_store().find_element_user(SECADDDEF$4, 0);
                          return target;
                        }
                      }
                      
                      /**
                       * Sets the "SecAddDef" element
                       */
                      public void setSecAddDef(java.lang.String secAddDef)
                      {
                        synchronized (monitor())
                        {
                          check_orphaned();
                          org.apache.xmlbeans.SimpleValue target = null;
                          target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SECADDDEF$4, 0);
                          if (target == null)
                          {
                            target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(SECADDDEF$4);
                          }
                          target.setStringValue(secAddDef);
                        }
                      }
                      
                      /**
                       * Sets (as xml) the "SecAddDef" element
                       */
                      public void xsetSecAddDef(tr.com.mkk.ksp.common.message.v0005.SecurityAdditionalDefinitionCode secAddDef)
                      {
                        synchronized (monitor())
                        {
                          check_orphaned();
                          tr.com.mkk.ksp.common.message.v0005.SecurityAdditionalDefinitionCode target = null;
                          target = (tr.com.mkk.ksp.common.message.v0005.SecurityAdditionalDefinitionCode)get_store().find_element_user(SECADDDEF$4, 0);
                          if (target == null)
                          {
                            target = (tr.com.mkk.ksp.common.message.v0005.SecurityAdditionalDefinitionCode)get_store().add_element_user(SECADDDEF$4);
                          }
                          target.set(secAddDef);
                        }
                      }
                      
                      /**
                       * Gets the "PLReason" element
                       */
                      public tr.com.mkk.ksp.common.message.v0005.PLReasonCode.Enum getPLReason()
                      {
                        synchronized (monitor())
                        {
                          check_orphaned();
                          org.apache.xmlbeans.SimpleValue target = null;
                          target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PLREASON$6, 0);
                          if (target == null)
                          {
                            return null;
                          }
                          return (tr.com.mkk.ksp.common.message.v0005.PLReasonCode.Enum)target.getEnumValue();
                        }
                      }
                      
                      /**
                       * Gets (as xml) the "PLReason" element
                       */
                      public tr.com.mkk.ksp.common.message.v0005.PLReasonCode xgetPLReason()
                      {
                        synchronized (monitor())
                        {
                          check_orphaned();
                          tr.com.mkk.ksp.common.message.v0005.PLReasonCode target = null;
                          target = (tr.com.mkk.ksp.common.message.v0005.PLReasonCode)get_store().find_element_user(PLREASON$6, 0);
                          return target;
                        }
                      }
                      
                      /**
                       * True if has "PLReason" element
                       */
                      public boolean isSetPLReason()
                      {
                        synchronized (monitor())
                        {
                          check_orphaned();
                          return get_store().count_elements(PLREASON$6) != 0;
                        }
                      }
                      
                      /**
                       * Sets the "PLReason" element
                       */
                      public void setPLReason(tr.com.mkk.ksp.common.message.v0005.PLReasonCode.Enum plReason)
                      {
                        synchronized (monitor())
                        {
                          check_orphaned();
                          org.apache.xmlbeans.SimpleValue target = null;
                          target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PLREASON$6, 0);
                          if (target == null)
                          {
                            target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(PLREASON$6);
                          }
                          target.setEnumValue(plReason);
                        }
                      }
                      
                      /**
                       * Sets (as xml) the "PLReason" element
                       */
                      public void xsetPLReason(tr.com.mkk.ksp.common.message.v0005.PLReasonCode plReason)
                      {
                        synchronized (monitor())
                        {
                          check_orphaned();
                          tr.com.mkk.ksp.common.message.v0005.PLReasonCode target = null;
                          target = (tr.com.mkk.ksp.common.message.v0005.PLReasonCode)get_store().find_element_user(PLREASON$6, 0);
                          if (target == null)
                          {
                            target = (tr.com.mkk.ksp.common.message.v0005.PLReasonCode)get_store().add_element_user(PLREASON$6);
                          }
                          target.set(plReason);
                        }
                      }
                      
                      /**
                       * Unsets the "PLReason" element
                       */
                      public void unsetPLReason()
                      {
                        synchronized (monitor())
                        {
                          check_orphaned();
                          get_store().remove_element(PLREASON$6, 0);
                        }
                      }
                      
                      /**
                       * Gets the "PLSendAccNo" element
                       */
                      public java.lang.String getPLSendAccNo()
                      {
                        synchronized (monitor())
                        {
                          check_orphaned();
                          org.apache.xmlbeans.SimpleValue target = null;
                          target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PLSENDACCNO$8, 0);
                          if (target == null)
                          {
                            return null;
                          }
                          return target.getStringValue();
                        }
                      }
                      
                      /**
                       * Gets (as xml) the "PLSendAccNo" element
                       */
                      public tr.com.mkk.ksp.common.message.v0005.AccountNumber xgetPLSendAccNo()
                      {
                        synchronized (monitor())
                        {
                          check_orphaned();
                          tr.com.mkk.ksp.common.message.v0005.AccountNumber target = null;
                          target = (tr.com.mkk.ksp.common.message.v0005.AccountNumber)get_store().find_element_user(PLSENDACCNO$8, 0);
                          return target;
                        }
                      }
                      
                      /**
                       * True if has "PLSendAccNo" element
                       */
                      public boolean isSetPLSendAccNo()
                      {
                        synchronized (monitor())
                        {
                          check_orphaned();
                          return get_store().count_elements(PLSENDACCNO$8) != 0;
                        }
                      }
                      
                      /**
                       * Sets the "PLSendAccNo" element
                       */
                      public void setPLSendAccNo(java.lang.String plSendAccNo)
                      {
                        synchronized (monitor())
                        {
                          check_orphaned();
                          org.apache.xmlbeans.SimpleValue target = null;
                          target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PLSENDACCNO$8, 0);
                          if (target == null)
                          {
                            target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(PLSENDACCNO$8);
                          }
                          target.setStringValue(plSendAccNo);
                        }
                      }
                      
                      /**
                       * Sets (as xml) the "PLSendAccNo" element
                       */
                      public void xsetPLSendAccNo(tr.com.mkk.ksp.common.message.v0005.AccountNumber plSendAccNo)
                      {
                        synchronized (monitor())
                        {
                          check_orphaned();
                          tr.com.mkk.ksp.common.message.v0005.AccountNumber target = null;
                          target = (tr.com.mkk.ksp.common.message.v0005.AccountNumber)get_store().find_element_user(PLSENDACCNO$8, 0);
                          if (target == null)
                          {
                            target = (tr.com.mkk.ksp.common.message.v0005.AccountNumber)get_store().add_element_user(PLSENDACCNO$8);
                          }
                          target.set(plSendAccNo);
                        }
                      }
                      
                      /**
                       * Unsets the "PLSendAccNo" element
                       */
                      public void unsetPLSendAccNo()
                      {
                        synchronized (monitor())
                        {
                          check_orphaned();
                          get_store().remove_element(PLSENDACCNO$8, 0);
                        }
                      }
                      
                      /**
                       * Gets the "Amount" element
                       */
                      public java.math.BigDecimal getAmount()
                      {
                        synchronized (monitor())
                        {
                          check_orphaned();
                          org.apache.xmlbeans.SimpleValue target = null;
                          target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(AMOUNT$10, 0);
                          if (target == null)
                          {
                            return null;
                          }
                          return target.getBigDecimalValue();
                        }
                      }
                      
                      /**
                       * Gets (as xml) the "Amount" element
                       */
                      public tr.com.mkk.ksp.common.message.v0005.AmountType xgetAmount()
                      {
                        synchronized (monitor())
                        {
                          check_orphaned();
                          tr.com.mkk.ksp.common.message.v0005.AmountType target = null;
                          target = (tr.com.mkk.ksp.common.message.v0005.AmountType)get_store().find_element_user(AMOUNT$10, 0);
                          return target;
                        }
                      }
                      
                      /**
                       * True if has "Amount" element
                       */
                      public boolean isSetAmount()
                      {
                        synchronized (monitor())
                        {
                          check_orphaned();
                          return get_store().count_elements(AMOUNT$10) != 0;
                        }
                      }
                      
                      /**
                       * Sets the "Amount" element
                       */
                      public void setAmount(java.math.BigDecimal amount)
                      {
                        synchronized (monitor())
                        {
                          check_orphaned();
                          org.apache.xmlbeans.SimpleValue target = null;
                          target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(AMOUNT$10, 0);
                          if (target == null)
                          {
                            target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(AMOUNT$10);
                          }
                          target.setBigDecimalValue(amount);
                        }
                      }
                      
                      /**
                       * Sets (as xml) the "Amount" element
                       */
                      public void xsetAmount(tr.com.mkk.ksp.common.message.v0005.AmountType amount)
                      {
                        synchronized (monitor())
                        {
                          check_orphaned();
                          tr.com.mkk.ksp.common.message.v0005.AmountType target = null;
                          target = (tr.com.mkk.ksp.common.message.v0005.AmountType)get_store().find_element_user(AMOUNT$10, 0);
                          if (target == null)
                          {
                            target = (tr.com.mkk.ksp.common.message.v0005.AmountType)get_store().add_element_user(AMOUNT$10);
                          }
                          target.set(amount);
                        }
                      }
                      
                      /**
                       * Unsets the "Amount" element
                       */
                      public void unsetAmount()
                      {
                        synchronized (monitor())
                        {
                          check_orphaned();
                          get_store().remove_element(AMOUNT$10, 0);
                        }
                      }
                    }
                }
            }
            /**
             * An XML SoldCancelPL(@http://ksp.mkk.com.tr/collateral/message/RT/v0_005).
             *
             * This is a complex type.
             */
            public static class SoldCancelPLImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.SoldCancelPL
            {
                private static final long serialVersionUID = 1L;
                
                public SoldCancelPLImpl(org.apache.xmlbeans.SchemaType sType)
                {
                    super(sType);
                }
                
                private static final javax.xml.namespace.QName RELATEDMSGID$0 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/collateral/message/RT/v0_005", "RelatedMsgId");
                
                
                /**
                 * Gets the "RelatedMsgId" element
                 */
                public java.math.BigInteger getRelatedMsgId()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(RELATEDMSGID$0, 0);
                      if (target == null)
                      {
                        return null;
                      }
                      return target.getBigIntegerValue();
                    }
                }
                
                /**
                 * Gets (as xml) the "RelatedMsgId" element
                 */
                public tr.com.mkk.ksp.common.message.v0005.MessageId xgetRelatedMsgId()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.MessageId target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.MessageId)get_store().find_element_user(RELATEDMSGID$0, 0);
                      return target;
                    }
                }
                
                /**
                 * Sets the "RelatedMsgId" element
                 */
                public void setRelatedMsgId(java.math.BigInteger relatedMsgId)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(RELATEDMSGID$0, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(RELATEDMSGID$0);
                      }
                      target.setBigIntegerValue(relatedMsgId);
                    }
                }
                
                /**
                 * Sets (as xml) the "RelatedMsgId" element
                 */
                public void xsetRelatedMsgId(tr.com.mkk.ksp.common.message.v0005.MessageId relatedMsgId)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.MessageId target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.MessageId)get_store().find_element_user(RELATEDMSGID$0, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.MessageId)get_store().add_element_user(RELATEDMSGID$0);
                      }
                      target.set(relatedMsgId);
                    }
                }
            }
            /**
             * An XML ProratableSell(@http://ksp.mkk.com.tr/collateral/message/RT/v0_005).
             *
             * This is a complex type.
             */
            public static class ProratableSellImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.ProratableSell
            {
                private static final long serialVersionUID = 1L;
                
                public ProratableSellImpl(org.apache.xmlbeans.SchemaType sType)
                {
                    super(sType);
                }
                
                private static final javax.xml.namespace.QName PRORATABLESELLENTRY$0 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/collateral/message/RT/v0_005", "ProratableSellEntry");
                
                
                /**
                 * Gets the "ProratableSellEntry" element
                 */
                public tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.ProratableSell.ProratableSellEntry getProratableSellEntry()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.ProratableSell.ProratableSellEntry target = null;
                      target = (tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.ProratableSell.ProratableSellEntry)get_store().find_element_user(PRORATABLESELLENTRY$0, 0);
                      if (target == null)
                      {
                        return null;
                      }
                      return target;
                    }
                }
                
                /**
                 * Sets the "ProratableSellEntry" element
                 */
                public void setProratableSellEntry(tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.ProratableSell.ProratableSellEntry proratableSellEntry)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.ProratableSell.ProratableSellEntry target = null;
                      target = (tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.ProratableSell.ProratableSellEntry)get_store().find_element_user(PRORATABLESELLENTRY$0, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.ProratableSell.ProratableSellEntry)get_store().add_element_user(PRORATABLESELLENTRY$0);
                      }
                      target.set(proratableSellEntry);
                    }
                }
                
                /**
                 * Appends and returns a new empty "ProratableSellEntry" element
                 */
                public tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.ProratableSell.ProratableSellEntry addNewProratableSellEntry()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.ProratableSell.ProratableSellEntry target = null;
                      target = (tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.ProratableSell.ProratableSellEntry)get_store().add_element_user(PRORATABLESELLENTRY$0);
                      return target;
                    }
                }
                /**
                 * An XML ProratableSellEntry(@http://ksp.mkk.com.tr/collateral/message/RT/v0_005).
                 *
                 * This is a complex type.
                 */
                public static class ProratableSellEntryImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.ProratableSell.ProratableSellEntry
                {
                    private static final long serialVersionUID = 1L;
                    
                    public ProratableSellEntryImpl(org.apache.xmlbeans.SchemaType sType)
                    {
                      super(sType);
                    }
                    
                    private static final javax.xml.namespace.QName SENDINSTCODE$0 = 
                      new javax.xml.namespace.QName("http://ksp.mkk.com.tr/collateral/message/RT/v0_005", "SendInstCode");
                    private static final javax.xml.namespace.QName RELATEDMSGID$2 = 
                      new javax.xml.namespace.QName("http://ksp.mkk.com.tr/collateral/message/RT/v0_005", "RelatedMsgId");
                    private static final javax.xml.namespace.QName MIC$4 = 
                      new javax.xml.namespace.QName("http://ksp.mkk.com.tr/collateral/message/RT/v0_005", "MIC");
                    private static final javax.xml.namespace.QName ISIN$6 = 
                      new javax.xml.namespace.QName("http://ksp.mkk.com.tr/collateral/message/RT/v0_005", "ISIN");
                    private static final javax.xml.namespace.QName SECADDDEF$8 = 
                      new javax.xml.namespace.QName("http://ksp.mkk.com.tr/collateral/message/RT/v0_005", "SecAddDef");
                    private static final javax.xml.namespace.QName SELLCORRECTORDER$10 = 
                      new javax.xml.namespace.QName("http://ksp.mkk.com.tr/collateral/message/RT/v0_005", "SellCorrectOrder");
                    
                    
                    /**
                     * Gets the "SendInstCode" element
                     */
                    public java.lang.String getSendInstCode()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SENDINSTCODE$0, 0);
                        if (target == null)
                        {
                          return null;
                        }
                        return target.getStringValue();
                      }
                    }
                    
                    /**
                     * Gets (as xml) the "SendInstCode" element
                     */
                    public tr.com.mkk.ksp.common.message.v0005.MemberCode xgetSendInstCode()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.MemberCode target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.MemberCode)get_store().find_element_user(SENDINSTCODE$0, 0);
                        return target;
                      }
                    }
                    
                    /**
                     * Sets the "SendInstCode" element
                     */
                    public void setSendInstCode(java.lang.String sendInstCode)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SENDINSTCODE$0, 0);
                        if (target == null)
                        {
                          target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(SENDINSTCODE$0);
                        }
                        target.setStringValue(sendInstCode);
                      }
                    }
                    
                    /**
                     * Sets (as xml) the "SendInstCode" element
                     */
                    public void xsetSendInstCode(tr.com.mkk.ksp.common.message.v0005.MemberCode sendInstCode)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.MemberCode target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.MemberCode)get_store().find_element_user(SENDINSTCODE$0, 0);
                        if (target == null)
                        {
                          target = (tr.com.mkk.ksp.common.message.v0005.MemberCode)get_store().add_element_user(SENDINSTCODE$0);
                        }
                        target.set(sendInstCode);
                      }
                    }
                    
                    /**
                     * Gets the "RelatedMsgId" element
                     */
                    public java.math.BigInteger getRelatedMsgId()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(RELATEDMSGID$2, 0);
                        if (target == null)
                        {
                          return null;
                        }
                        return target.getBigIntegerValue();
                      }
                    }
                    
                    /**
                     * Gets (as xml) the "RelatedMsgId" element
                     */
                    public tr.com.mkk.ksp.common.message.v0005.MessageId xgetRelatedMsgId()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.MessageId target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.MessageId)get_store().find_element_user(RELATEDMSGID$2, 0);
                        return target;
                      }
                    }
                    
                    /**
                     * Sets the "RelatedMsgId" element
                     */
                    public void setRelatedMsgId(java.math.BigInteger relatedMsgId)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(RELATEDMSGID$2, 0);
                        if (target == null)
                        {
                          target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(RELATEDMSGID$2);
                        }
                        target.setBigIntegerValue(relatedMsgId);
                      }
                    }
                    
                    /**
                     * Sets (as xml) the "RelatedMsgId" element
                     */
                    public void xsetRelatedMsgId(tr.com.mkk.ksp.common.message.v0005.MessageId relatedMsgId)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.MessageId target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.MessageId)get_store().find_element_user(RELATEDMSGID$2, 0);
                        if (target == null)
                        {
                          target = (tr.com.mkk.ksp.common.message.v0005.MessageId)get_store().add_element_user(RELATEDMSGID$2);
                        }
                        target.set(relatedMsgId);
                      }
                    }
                    
                    /**
                     * Gets the "MIC" element
                     */
                    public java.lang.String getMIC()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MIC$4, 0);
                        if (target == null)
                        {
                          return null;
                        }
                        return target.getStringValue();
                      }
                    }
                    
                    /**
                     * Gets (as xml) the "MIC" element
                     */
                    public tr.com.mkk.ksp.common.message.v0005.MICCode xgetMIC()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.MICCode target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.MICCode)get_store().find_element_user(MIC$4, 0);
                        return target;
                      }
                    }
                    
                    /**
                     * Sets the "MIC" element
                     */
                    public void setMIC(java.lang.String mic)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MIC$4, 0);
                        if (target == null)
                        {
                          target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(MIC$4);
                        }
                        target.setStringValue(mic);
                      }
                    }
                    
                    /**
                     * Sets (as xml) the "MIC" element
                     */
                    public void xsetMIC(tr.com.mkk.ksp.common.message.v0005.MICCode mic)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.MICCode target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.MICCode)get_store().find_element_user(MIC$4, 0);
                        if (target == null)
                        {
                          target = (tr.com.mkk.ksp.common.message.v0005.MICCode)get_store().add_element_user(MIC$4);
                        }
                        target.set(mic);
                      }
                    }
                    
                    /**
                     * Gets the "ISIN" element
                     */
                    public java.lang.String getISIN()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ISIN$6, 0);
                        if (target == null)
                        {
                          return null;
                        }
                        return target.getStringValue();
                      }
                    }
                    
                    /**
                     * Gets (as xml) the "ISIN" element
                     */
                    public tr.com.mkk.ksp.common.message.v0005.ISIN xgetISIN()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.ISIN target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.ISIN)get_store().find_element_user(ISIN$6, 0);
                        return target;
                      }
                    }
                    
                    /**
                     * Sets the "ISIN" element
                     */
                    public void setISIN(java.lang.String isin)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ISIN$6, 0);
                        if (target == null)
                        {
                          target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ISIN$6);
                        }
                        target.setStringValue(isin);
                      }
                    }
                    
                    /**
                     * Sets (as xml) the "ISIN" element
                     */
                    public void xsetISIN(tr.com.mkk.ksp.common.message.v0005.ISIN isin)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.ISIN target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.ISIN)get_store().find_element_user(ISIN$6, 0);
                        if (target == null)
                        {
                          target = (tr.com.mkk.ksp.common.message.v0005.ISIN)get_store().add_element_user(ISIN$6);
                        }
                        target.set(isin);
                      }
                    }
                    
                    /**
                     * Gets the "SecAddDef" element
                     */
                    public java.lang.String getSecAddDef()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SECADDDEF$8, 0);
                        if (target == null)
                        {
                          return null;
                        }
                        return target.getStringValue();
                      }
                    }
                    
                    /**
                     * Gets (as xml) the "SecAddDef" element
                     */
                    public tr.com.mkk.ksp.common.message.v0005.SecurityAdditionalDefinitionCode xgetSecAddDef()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.SecurityAdditionalDefinitionCode target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.SecurityAdditionalDefinitionCode)get_store().find_element_user(SECADDDEF$8, 0);
                        return target;
                      }
                    }
                    
                    /**
                     * Sets the "SecAddDef" element
                     */
                    public void setSecAddDef(java.lang.String secAddDef)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SECADDDEF$8, 0);
                        if (target == null)
                        {
                          target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(SECADDDEF$8);
                        }
                        target.setStringValue(secAddDef);
                      }
                    }
                    
                    /**
                     * Sets (as xml) the "SecAddDef" element
                     */
                    public void xsetSecAddDef(tr.com.mkk.ksp.common.message.v0005.SecurityAdditionalDefinitionCode secAddDef)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.SecurityAdditionalDefinitionCode target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.SecurityAdditionalDefinitionCode)get_store().find_element_user(SECADDDEF$8, 0);
                        if (target == null)
                        {
                          target = (tr.com.mkk.ksp.common.message.v0005.SecurityAdditionalDefinitionCode)get_store().add_element_user(SECADDDEF$8);
                        }
                        target.set(secAddDef);
                      }
                    }
                    
                    /**
                     * Gets array of all "SellCorrectOrder" elements
                     */
                    public tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.ProratableSell.ProratableSellEntry.SellCorrectOrder[] getSellCorrectOrderArray()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        java.util.List targetList = new java.util.ArrayList();
                        get_store().find_all_element_users(SELLCORRECTORDER$10, targetList);
                        tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.ProratableSell.ProratableSellEntry.SellCorrectOrder[] result = new tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.ProratableSell.ProratableSellEntry.SellCorrectOrder[targetList.size()];
                        targetList.toArray(result);
                        return result;
                      }
                    }
                    
                    /**
                     * Gets ith "SellCorrectOrder" element
                     */
                    public tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.ProratableSell.ProratableSellEntry.SellCorrectOrder getSellCorrectOrderArray(int i)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.ProratableSell.ProratableSellEntry.SellCorrectOrder target = null;
                        target = (tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.ProratableSell.ProratableSellEntry.SellCorrectOrder)get_store().find_element_user(SELLCORRECTORDER$10, i);
                        if (target == null)
                        {
                          throw new IndexOutOfBoundsException();
                        }
                        return target;
                      }
                    }
                    
                    /**
                     * Returns number of "SellCorrectOrder" element
                     */
                    public int sizeOfSellCorrectOrderArray()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        return get_store().count_elements(SELLCORRECTORDER$10);
                      }
                    }
                    
                    /**
                     * Sets array of all "SellCorrectOrder" element
                     */
                    public void setSellCorrectOrderArray(tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.ProratableSell.ProratableSellEntry.SellCorrectOrder[] sellCorrectOrderArray)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        arraySetterHelper(sellCorrectOrderArray, SELLCORRECTORDER$10);
                      }
                    }
                    
                    /**
                     * Sets ith "SellCorrectOrder" element
                     */
                    public void setSellCorrectOrderArray(int i, tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.ProratableSell.ProratableSellEntry.SellCorrectOrder sellCorrectOrder)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.ProratableSell.ProratableSellEntry.SellCorrectOrder target = null;
                        target = (tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.ProratableSell.ProratableSellEntry.SellCorrectOrder)get_store().find_element_user(SELLCORRECTORDER$10, i);
                        if (target == null)
                        {
                          throw new IndexOutOfBoundsException();
                        }
                        target.set(sellCorrectOrder);
                      }
                    }
                    
                    /**
                     * Inserts and returns a new empty value (as xml) as the ith "SellCorrectOrder" element
                     */
                    public tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.ProratableSell.ProratableSellEntry.SellCorrectOrder insertNewSellCorrectOrder(int i)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.ProratableSell.ProratableSellEntry.SellCorrectOrder target = null;
                        target = (tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.ProratableSell.ProratableSellEntry.SellCorrectOrder)get_store().insert_element_user(SELLCORRECTORDER$10, i);
                        return target;
                      }
                    }
                    
                    /**
                     * Appends and returns a new empty value (as xml) as the last "SellCorrectOrder" element
                     */
                    public tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.ProratableSell.ProratableSellEntry.SellCorrectOrder addNewSellCorrectOrder()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.ProratableSell.ProratableSellEntry.SellCorrectOrder target = null;
                        target = (tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.ProratableSell.ProratableSellEntry.SellCorrectOrder)get_store().add_element_user(SELLCORRECTORDER$10);
                        return target;
                      }
                    }
                    
                    /**
                     * Removes the ith "SellCorrectOrder" element
                     */
                    public void removeSellCorrectOrder(int i)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        get_store().remove_element(SELLCORRECTORDER$10, i);
                      }
                    }
                    /**
                     * An XML SellCorrectOrder(@http://ksp.mkk.com.tr/collateral/message/RT/v0_005).
                     *
                     * This is a complex type.
                     */
                    public static class SellCorrectOrderImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.ProratableSell.ProratableSellEntry.SellCorrectOrder
                    {
                      private static final long serialVersionUID = 1L;
                      
                      public SellCorrectOrderImpl(org.apache.xmlbeans.SchemaType sType)
                      {
                        super(sType);
                      }
                      
                      private static final javax.xml.namespace.QName ORDERSEQNO$0 = 
                        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/collateral/message/RT/v0_005", "OrderSeqNo");
                      private static final javax.xml.namespace.QName PLREASON$2 = 
                        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/collateral/message/RT/v0_005", "PLReason");
                      private static final javax.xml.namespace.QName PLSENDACCNO$4 = 
                        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/collateral/message/RT/v0_005", "PLSendAccNo");
                      private static final javax.xml.namespace.QName AMOUNT$6 = 
                        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/collateral/message/RT/v0_005", "Amount");
                      
                      
                      /**
                       * Gets the "OrderSeqNo" element
                       */
                      public java.math.BigDecimal getOrderSeqNo()
                      {
                        synchronized (monitor())
                        {
                          check_orphaned();
                          org.apache.xmlbeans.SimpleValue target = null;
                          target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ORDERSEQNO$0, 0);
                          if (target == null)
                          {
                            return null;
                          }
                          return target.getBigDecimalValue();
                        }
                      }
                      
                      /**
                       * Gets (as xml) the "OrderSeqNo" element
                       */
                      public tr.com.mkk.ksp.common.message.v0005.CRINumber xgetOrderSeqNo()
                      {
                        synchronized (monitor())
                        {
                          check_orphaned();
                          tr.com.mkk.ksp.common.message.v0005.CRINumber target = null;
                          target = (tr.com.mkk.ksp.common.message.v0005.CRINumber)get_store().find_element_user(ORDERSEQNO$0, 0);
                          return target;
                        }
                      }
                      
                      /**
                       * Sets the "OrderSeqNo" element
                       */
                      public void setOrderSeqNo(java.math.BigDecimal orderSeqNo)
                      {
                        synchronized (monitor())
                        {
                          check_orphaned();
                          org.apache.xmlbeans.SimpleValue target = null;
                          target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ORDERSEQNO$0, 0);
                          if (target == null)
                          {
                            target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ORDERSEQNO$0);
                          }
                          target.setBigDecimalValue(orderSeqNo);
                        }
                      }
                      
                      /**
                       * Sets (as xml) the "OrderSeqNo" element
                       */
                      public void xsetOrderSeqNo(tr.com.mkk.ksp.common.message.v0005.CRINumber orderSeqNo)
                      {
                        synchronized (monitor())
                        {
                          check_orphaned();
                          tr.com.mkk.ksp.common.message.v0005.CRINumber target = null;
                          target = (tr.com.mkk.ksp.common.message.v0005.CRINumber)get_store().find_element_user(ORDERSEQNO$0, 0);
                          if (target == null)
                          {
                            target = (tr.com.mkk.ksp.common.message.v0005.CRINumber)get_store().add_element_user(ORDERSEQNO$0);
                          }
                          target.set(orderSeqNo);
                        }
                      }
                      
                      /**
                       * Gets the "PLReason" element
                       */
                      public tr.com.mkk.ksp.common.message.v0005.PLReasonCode.Enum getPLReason()
                      {
                        synchronized (monitor())
                        {
                          check_orphaned();
                          org.apache.xmlbeans.SimpleValue target = null;
                          target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PLREASON$2, 0);
                          if (target == null)
                          {
                            return null;
                          }
                          return (tr.com.mkk.ksp.common.message.v0005.PLReasonCode.Enum)target.getEnumValue();
                        }
                      }
                      
                      /**
                       * Gets (as xml) the "PLReason" element
                       */
                      public tr.com.mkk.ksp.common.message.v0005.PLReasonCode xgetPLReason()
                      {
                        synchronized (monitor())
                        {
                          check_orphaned();
                          tr.com.mkk.ksp.common.message.v0005.PLReasonCode target = null;
                          target = (tr.com.mkk.ksp.common.message.v0005.PLReasonCode)get_store().find_element_user(PLREASON$2, 0);
                          return target;
                        }
                      }
                      
                      /**
                       * Sets the "PLReason" element
                       */
                      public void setPLReason(tr.com.mkk.ksp.common.message.v0005.PLReasonCode.Enum plReason)
                      {
                        synchronized (monitor())
                        {
                          check_orphaned();
                          org.apache.xmlbeans.SimpleValue target = null;
                          target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PLREASON$2, 0);
                          if (target == null)
                          {
                            target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(PLREASON$2);
                          }
                          target.setEnumValue(plReason);
                        }
                      }
                      
                      /**
                       * Sets (as xml) the "PLReason" element
                       */
                      public void xsetPLReason(tr.com.mkk.ksp.common.message.v0005.PLReasonCode plReason)
                      {
                        synchronized (monitor())
                        {
                          check_orphaned();
                          tr.com.mkk.ksp.common.message.v0005.PLReasonCode target = null;
                          target = (tr.com.mkk.ksp.common.message.v0005.PLReasonCode)get_store().find_element_user(PLREASON$2, 0);
                          if (target == null)
                          {
                            target = (tr.com.mkk.ksp.common.message.v0005.PLReasonCode)get_store().add_element_user(PLREASON$2);
                          }
                          target.set(plReason);
                        }
                      }
                      
                      /**
                       * Gets the "PLSendAccNo" element
                       */
                      public java.lang.String getPLSendAccNo()
                      {
                        synchronized (monitor())
                        {
                          check_orphaned();
                          org.apache.xmlbeans.SimpleValue target = null;
                          target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PLSENDACCNO$4, 0);
                          if (target == null)
                          {
                            return null;
                          }
                          return target.getStringValue();
                        }
                      }
                      
                      /**
                       * Gets (as xml) the "PLSendAccNo" element
                       */
                      public tr.com.mkk.ksp.common.message.v0005.AccountNumber xgetPLSendAccNo()
                      {
                        synchronized (monitor())
                        {
                          check_orphaned();
                          tr.com.mkk.ksp.common.message.v0005.AccountNumber target = null;
                          target = (tr.com.mkk.ksp.common.message.v0005.AccountNumber)get_store().find_element_user(PLSENDACCNO$4, 0);
                          return target;
                        }
                      }
                      
                      /**
                       * Sets the "PLSendAccNo" element
                       */
                      public void setPLSendAccNo(java.lang.String plSendAccNo)
                      {
                        synchronized (monitor())
                        {
                          check_orphaned();
                          org.apache.xmlbeans.SimpleValue target = null;
                          target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PLSENDACCNO$4, 0);
                          if (target == null)
                          {
                            target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(PLSENDACCNO$4);
                          }
                          target.setStringValue(plSendAccNo);
                        }
                      }
                      
                      /**
                       * Sets (as xml) the "PLSendAccNo" element
                       */
                      public void xsetPLSendAccNo(tr.com.mkk.ksp.common.message.v0005.AccountNumber plSendAccNo)
                      {
                        synchronized (monitor())
                        {
                          check_orphaned();
                          tr.com.mkk.ksp.common.message.v0005.AccountNumber target = null;
                          target = (tr.com.mkk.ksp.common.message.v0005.AccountNumber)get_store().find_element_user(PLSENDACCNO$4, 0);
                          if (target == null)
                          {
                            target = (tr.com.mkk.ksp.common.message.v0005.AccountNumber)get_store().add_element_user(PLSENDACCNO$4);
                          }
                          target.set(plSendAccNo);
                        }
                      }
                      
                      /**
                       * Gets the "Amount" element
                       */
                      public java.math.BigDecimal getAmount()
                      {
                        synchronized (monitor())
                        {
                          check_orphaned();
                          org.apache.xmlbeans.SimpleValue target = null;
                          target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(AMOUNT$6, 0);
                          if (target == null)
                          {
                            return null;
                          }
                          return target.getBigDecimalValue();
                        }
                      }
                      
                      /**
                       * Gets (as xml) the "Amount" element
                       */
                      public tr.com.mkk.ksp.common.message.v0005.AmountType xgetAmount()
                      {
                        synchronized (monitor())
                        {
                          check_orphaned();
                          tr.com.mkk.ksp.common.message.v0005.AmountType target = null;
                          target = (tr.com.mkk.ksp.common.message.v0005.AmountType)get_store().find_element_user(AMOUNT$6, 0);
                          return target;
                        }
                      }
                      
                      /**
                       * Sets the "Amount" element
                       */
                      public void setAmount(java.math.BigDecimal amount)
                      {
                        synchronized (monitor())
                        {
                          check_orphaned();
                          org.apache.xmlbeans.SimpleValue target = null;
                          target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(AMOUNT$6, 0);
                          if (target == null)
                          {
                            target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(AMOUNT$6);
                          }
                          target.setBigDecimalValue(amount);
                        }
                      }
                      
                      /**
                       * Sets (as xml) the "Amount" element
                       */
                      public void xsetAmount(tr.com.mkk.ksp.common.message.v0005.AmountType amount)
                      {
                        synchronized (monitor())
                        {
                          check_orphaned();
                          tr.com.mkk.ksp.common.message.v0005.AmountType target = null;
                          target = (tr.com.mkk.ksp.common.message.v0005.AmountType)get_store().find_element_user(AMOUNT$6, 0);
                          if (target == null)
                          {
                            target = (tr.com.mkk.ksp.common.message.v0005.AmountType)get_store().add_element_user(AMOUNT$6);
                          }
                          target.set(amount);
                        }
                      }
                    }
                }
            }
            /**
             * An XML ProcessPL(@http://ksp.mkk.com.tr/collateral/message/RT/v0_005).
             *
             * This is a complex type.
             */
            public static class ProcessPLImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.ProcessPL
            {
                private static final long serialVersionUID = 1L;
                
                public ProcessPLImpl(org.apache.xmlbeans.SchemaType sType)
                {
                    super(sType);
                }
                
                private static final javax.xml.namespace.QName RELATEDMSGID$0 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/collateral/message/RT/v0_005", "RelatedMsgId");
                private static final javax.xml.namespace.QName RELATEDORDERSEQNO$2 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/collateral/message/RT/v0_005", "RelatedOrderSeqNo");
                private static final javax.xml.namespace.QName EXPLANATION$4 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/collateral/message/RT/v0_005", "Explanation");
                
                
                /**
                 * Gets the "RelatedMsgId" element
                 */
                public java.math.BigInteger getRelatedMsgId()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(RELATEDMSGID$0, 0);
                      if (target == null)
                      {
                        return null;
                      }
                      return target.getBigIntegerValue();
                    }
                }
                
                /**
                 * Gets (as xml) the "RelatedMsgId" element
                 */
                public tr.com.mkk.ksp.common.message.v0005.MessageId xgetRelatedMsgId()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.MessageId target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.MessageId)get_store().find_element_user(RELATEDMSGID$0, 0);
                      return target;
                    }
                }
                
                /**
                 * Sets the "RelatedMsgId" element
                 */
                public void setRelatedMsgId(java.math.BigInteger relatedMsgId)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(RELATEDMSGID$0, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(RELATEDMSGID$0);
                      }
                      target.setBigIntegerValue(relatedMsgId);
                    }
                }
                
                /**
                 * Sets (as xml) the "RelatedMsgId" element
                 */
                public void xsetRelatedMsgId(tr.com.mkk.ksp.common.message.v0005.MessageId relatedMsgId)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.MessageId target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.MessageId)get_store().find_element_user(RELATEDMSGID$0, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.MessageId)get_store().add_element_user(RELATEDMSGID$0);
                      }
                      target.set(relatedMsgId);
                    }
                }
                
                /**
                 * Gets the "RelatedOrderSeqNo" element
                 */
                public java.math.BigDecimal getRelatedOrderSeqNo()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(RELATEDORDERSEQNO$2, 0);
                      if (target == null)
                      {
                        return null;
                      }
                      return target.getBigDecimalValue();
                    }
                }
                
                /**
                 * Gets (as xml) the "RelatedOrderSeqNo" element
                 */
                public tr.com.mkk.ksp.common.message.v0005.CRINumber xgetRelatedOrderSeqNo()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.CRINumber target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.CRINumber)get_store().find_element_user(RELATEDORDERSEQNO$2, 0);
                      return target;
                    }
                }
                
                /**
                 * Sets the "RelatedOrderSeqNo" element
                 */
                public void setRelatedOrderSeqNo(java.math.BigDecimal relatedOrderSeqNo)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(RELATEDORDERSEQNO$2, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(RELATEDORDERSEQNO$2);
                      }
                      target.setBigDecimalValue(relatedOrderSeqNo);
                    }
                }
                
                /**
                 * Sets (as xml) the "RelatedOrderSeqNo" element
                 */
                public void xsetRelatedOrderSeqNo(tr.com.mkk.ksp.common.message.v0005.CRINumber relatedOrderSeqNo)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.CRINumber target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.CRINumber)get_store().find_element_user(RELATEDORDERSEQNO$2, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.CRINumber)get_store().add_element_user(RELATEDORDERSEQNO$2);
                      }
                      target.set(relatedOrderSeqNo);
                    }
                }
                
                /**
                 * Gets the "Explanation" element
                 */
                public java.lang.String getExplanation()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(EXPLANATION$4, 0);
                      if (target == null)
                      {
                        return null;
                      }
                      return target.getStringValue();
                    }
                }
                
                /**
                 * Gets (as xml) the "Explanation" element
                 */
                public tr.com.mkk.ksp.common.message.v0005.FreeDescriptionType xgetExplanation()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.FreeDescriptionType target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.FreeDescriptionType)get_store().find_element_user(EXPLANATION$4, 0);
                      return target;
                    }
                }
                
                /**
                 * True if has "Explanation" element
                 */
                public boolean isSetExplanation()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      return get_store().count_elements(EXPLANATION$4) != 0;
                    }
                }
                
                /**
                 * Sets the "Explanation" element
                 */
                public void setExplanation(java.lang.String explanation)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(EXPLANATION$4, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(EXPLANATION$4);
                      }
                      target.setStringValue(explanation);
                    }
                }
                
                /**
                 * Sets (as xml) the "Explanation" element
                 */
                public void xsetExplanation(tr.com.mkk.ksp.common.message.v0005.FreeDescriptionType explanation)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.FreeDescriptionType target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.FreeDescriptionType)get_store().find_element_user(EXPLANATION$4, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.FreeDescriptionType)get_store().add_element_user(EXPLANATION$4);
                      }
                      target.set(explanation);
                    }
                }
                
                /**
                 * Unsets the "Explanation" element
                 */
                public void unsetExplanation()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      get_store().remove_element(EXPLANATION$4, 0);
                    }
                }
            }
            /**
             * An XML RequestInternalTransferOfCollateral(@http://ksp.mkk.com.tr/collateral/message/RT/v0_005).
             *
             * This is a complex type.
             */
            public static class RequestInternalTransferOfCollateralImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.RequestInternalTransferOfCollateral
            {
                private static final long serialVersionUID = 1L;
                
                public RequestInternalTransferOfCollateralImpl(org.apache.xmlbeans.SchemaType sType)
                {
                    super(sType);
                }
                
                private static final javax.xml.namespace.QName REQUESTPLTRANSFER$0 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/collateral/message/RT/v0_005", "RequestPLTransfer");
                
                
                /**
                 * Gets the "RequestPLTransfer" element
                 */
                public tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.RequestInternalTransferOfCollateral.RequestPLTransfer getRequestPLTransfer()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.RequestInternalTransferOfCollateral.RequestPLTransfer target = null;
                      target = (tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.RequestInternalTransferOfCollateral.RequestPLTransfer)get_store().find_element_user(REQUESTPLTRANSFER$0, 0);
                      if (target == null)
                      {
                        return null;
                      }
                      return target;
                    }
                }
                
                /**
                 * Sets the "RequestPLTransfer" element
                 */
                public void setRequestPLTransfer(tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.RequestInternalTransferOfCollateral.RequestPLTransfer requestPLTransfer)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.RequestInternalTransferOfCollateral.RequestPLTransfer target = null;
                      target = (tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.RequestInternalTransferOfCollateral.RequestPLTransfer)get_store().find_element_user(REQUESTPLTRANSFER$0, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.RequestInternalTransferOfCollateral.RequestPLTransfer)get_store().add_element_user(REQUESTPLTRANSFER$0);
                      }
                      target.set(requestPLTransfer);
                    }
                }
                
                /**
                 * Appends and returns a new empty "RequestPLTransfer" element
                 */
                public tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.RequestInternalTransferOfCollateral.RequestPLTransfer addNewRequestPLTransfer()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.RequestInternalTransferOfCollateral.RequestPLTransfer target = null;
                      target = (tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.RequestInternalTransferOfCollateral.RequestPLTransfer)get_store().add_element_user(REQUESTPLTRANSFER$0);
                      return target;
                    }
                }
                /**
                 * An XML RequestPLTransfer(@http://ksp.mkk.com.tr/collateral/message/RT/v0_005).
                 *
                 * This is a complex type.
                 */
                public static class RequestPLTransferImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.RequestInternalTransferOfCollateral.RequestPLTransfer
                {
                    private static final long serialVersionUID = 1L;
                    
                    public RequestPLTransferImpl(org.apache.xmlbeans.SchemaType sType)
                    {
                      super(sType);
                    }
                    
                    private static final javax.xml.namespace.QName SENDINSTCODE$0 = 
                      new javax.xml.namespace.QName("http://ksp.mkk.com.tr/collateral/message/RT/v0_005", "SendInstCode");
                    private static final javax.xml.namespace.QName PLSENDACCNO$2 = 
                      new javax.xml.namespace.QName("http://ksp.mkk.com.tr/collateral/message/RT/v0_005", "PLSendAccNo");
                    private static final javax.xml.namespace.QName PLSENDSUBACCNO$4 = 
                      new javax.xml.namespace.QName("http://ksp.mkk.com.tr/collateral/message/RT/v0_005", "PLSendSubAccNo");
                    private static final javax.xml.namespace.QName CSDINSTCODE$6 = 
                      new javax.xml.namespace.QName("http://ksp.mkk.com.tr/collateral/message/RT/v0_005", "CsdInstCode");
                    private static final javax.xml.namespace.QName CSDACCNO$8 = 
                      new javax.xml.namespace.QName("http://ksp.mkk.com.tr/collateral/message/RT/v0_005", "CsdAccNo");
                    private static final javax.xml.namespace.QName CSDSUBACCNO$10 = 
                      new javax.xml.namespace.QName("http://ksp.mkk.com.tr/collateral/message/RT/v0_005", "CsdSubAccNo");
                    private static final javax.xml.namespace.QName NEWCSDACCNO$12 = 
                      new javax.xml.namespace.QName("http://ksp.mkk.com.tr/collateral/message/RT/v0_005", "NewCsdAccNo");
                    private static final javax.xml.namespace.QName NEWCSDSUBACCNO$14 = 
                      new javax.xml.namespace.QName("http://ksp.mkk.com.tr/collateral/message/RT/v0_005", "NewCsdSubAccNo");
                    private static final javax.xml.namespace.QName MIC$16 = 
                      new javax.xml.namespace.QName("http://ksp.mkk.com.tr/collateral/message/RT/v0_005", "MIC");
                    private static final javax.xml.namespace.QName ISIN$18 = 
                      new javax.xml.namespace.QName("http://ksp.mkk.com.tr/collateral/message/RT/v0_005", "ISIN");
                    private static final javax.xml.namespace.QName SECADDDEF$20 = 
                      new javax.xml.namespace.QName("http://ksp.mkk.com.tr/collateral/message/RT/v0_005", "SecAddDef");
                    private static final javax.xml.namespace.QName AMOUNT$22 = 
                      new javax.xml.namespace.QName("http://ksp.mkk.com.tr/collateral/message/RT/v0_005", "Amount");
                    private static final javax.xml.namespace.QName PLREASON$24 = 
                      new javax.xml.namespace.QName("http://ksp.mkk.com.tr/collateral/message/RT/v0_005", "PLReason");
                    private static final javax.xml.namespace.QName NEWPLREASON$26 = 
                      new javax.xml.namespace.QName("http://ksp.mkk.com.tr/collateral/message/RT/v0_005", "NewPLReason");
                    private static final javax.xml.namespace.QName PLREF$28 = 
                      new javax.xml.namespace.QName("http://ksp.mkk.com.tr/collateral/message/RT/v0_005", "PLRef");
                    
                    
                    /**
                     * Gets the "SendInstCode" element
                     */
                    public java.lang.String getSendInstCode()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SENDINSTCODE$0, 0);
                        if (target == null)
                        {
                          return null;
                        }
                        return target.getStringValue();
                      }
                    }
                    
                    /**
                     * Gets (as xml) the "SendInstCode" element
                     */
                    public tr.com.mkk.ksp.common.message.v0005.MemberCode xgetSendInstCode()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.MemberCode target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.MemberCode)get_store().find_element_user(SENDINSTCODE$0, 0);
                        return target;
                      }
                    }
                    
                    /**
                     * Sets the "SendInstCode" element
                     */
                    public void setSendInstCode(java.lang.String sendInstCode)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SENDINSTCODE$0, 0);
                        if (target == null)
                        {
                          target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(SENDINSTCODE$0);
                        }
                        target.setStringValue(sendInstCode);
                      }
                    }
                    
                    /**
                     * Sets (as xml) the "SendInstCode" element
                     */
                    public void xsetSendInstCode(tr.com.mkk.ksp.common.message.v0005.MemberCode sendInstCode)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.MemberCode target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.MemberCode)get_store().find_element_user(SENDINSTCODE$0, 0);
                        if (target == null)
                        {
                          target = (tr.com.mkk.ksp.common.message.v0005.MemberCode)get_store().add_element_user(SENDINSTCODE$0);
                        }
                        target.set(sendInstCode);
                      }
                    }
                    
                    /**
                     * Gets the "PLSendAccNo" element
                     */
                    public java.lang.String getPLSendAccNo()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PLSENDACCNO$2, 0);
                        if (target == null)
                        {
                          return null;
                        }
                        return target.getStringValue();
                      }
                    }
                    
                    /**
                     * Gets (as xml) the "PLSendAccNo" element
                     */
                    public tr.com.mkk.ksp.common.message.v0005.AccountNumber xgetPLSendAccNo()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.AccountNumber target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.AccountNumber)get_store().find_element_user(PLSENDACCNO$2, 0);
                        return target;
                      }
                    }
                    
                    /**
                     * Sets the "PLSendAccNo" element
                     */
                    public void setPLSendAccNo(java.lang.String plSendAccNo)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PLSENDACCNO$2, 0);
                        if (target == null)
                        {
                          target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(PLSENDACCNO$2);
                        }
                        target.setStringValue(plSendAccNo);
                      }
                    }
                    
                    /**
                     * Sets (as xml) the "PLSendAccNo" element
                     */
                    public void xsetPLSendAccNo(tr.com.mkk.ksp.common.message.v0005.AccountNumber plSendAccNo)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.AccountNumber target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.AccountNumber)get_store().find_element_user(PLSENDACCNO$2, 0);
                        if (target == null)
                        {
                          target = (tr.com.mkk.ksp.common.message.v0005.AccountNumber)get_store().add_element_user(PLSENDACCNO$2);
                        }
                        target.set(plSendAccNo);
                      }
                    }
                    
                    /**
                     * Gets the "PLSendSubAccNo" element
                     */
                    public java.lang.String getPLSendSubAccNo()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PLSENDSUBACCNO$4, 0);
                        if (target == null)
                        {
                          return null;
                        }
                        return target.getStringValue();
                      }
                    }
                    
                    /**
                     * Gets (as xml) the "PLSendSubAccNo" element
                     */
                    public tr.com.mkk.ksp.common.message.v0005.SubAccountCode xgetPLSendSubAccNo()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.SubAccountCode target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.SubAccountCode)get_store().find_element_user(PLSENDSUBACCNO$4, 0);
                        return target;
                      }
                    }
                    
                    /**
                     * Sets the "PLSendSubAccNo" element
                     */
                    public void setPLSendSubAccNo(java.lang.String plSendSubAccNo)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PLSENDSUBACCNO$4, 0);
                        if (target == null)
                        {
                          target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(PLSENDSUBACCNO$4);
                        }
                        target.setStringValue(plSendSubAccNo);
                      }
                    }
                    
                    /**
                     * Sets (as xml) the "PLSendSubAccNo" element
                     */
                    public void xsetPLSendSubAccNo(tr.com.mkk.ksp.common.message.v0005.SubAccountCode plSendSubAccNo)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.SubAccountCode target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.SubAccountCode)get_store().find_element_user(PLSENDSUBACCNO$4, 0);
                        if (target == null)
                        {
                          target = (tr.com.mkk.ksp.common.message.v0005.SubAccountCode)get_store().add_element_user(PLSENDSUBACCNO$4);
                        }
                        target.set(plSendSubAccNo);
                      }
                    }
                    
                    /**
                     * Gets the "CsdInstCode" element
                     */
                    public java.lang.String getCsdInstCode()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CSDINSTCODE$6, 0);
                        if (target == null)
                        {
                          return null;
                        }
                        return target.getStringValue();
                      }
                    }
                    
                    /**
                     * Gets (as xml) the "CsdInstCode" element
                     */
                    public tr.com.mkk.ksp.common.message.v0005.MemberCode xgetCsdInstCode()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.MemberCode target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.MemberCode)get_store().find_element_user(CSDINSTCODE$6, 0);
                        return target;
                      }
                    }
                    
                    /**
                     * Sets the "CsdInstCode" element
                     */
                    public void setCsdInstCode(java.lang.String csdInstCode)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CSDINSTCODE$6, 0);
                        if (target == null)
                        {
                          target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CSDINSTCODE$6);
                        }
                        target.setStringValue(csdInstCode);
                      }
                    }
                    
                    /**
                     * Sets (as xml) the "CsdInstCode" element
                     */
                    public void xsetCsdInstCode(tr.com.mkk.ksp.common.message.v0005.MemberCode csdInstCode)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.MemberCode target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.MemberCode)get_store().find_element_user(CSDINSTCODE$6, 0);
                        if (target == null)
                        {
                          target = (tr.com.mkk.ksp.common.message.v0005.MemberCode)get_store().add_element_user(CSDINSTCODE$6);
                        }
                        target.set(csdInstCode);
                      }
                    }
                    
                    /**
                     * Gets the "CsdAccNo" element
                     */
                    public java.lang.String getCsdAccNo()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CSDACCNO$8, 0);
                        if (target == null)
                        {
                          return null;
                        }
                        return target.getStringValue();
                      }
                    }
                    
                    /**
                     * Gets (as xml) the "CsdAccNo" element
                     */
                    public tr.com.mkk.ksp.common.message.v0005.AccountNumber xgetCsdAccNo()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.AccountNumber target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.AccountNumber)get_store().find_element_user(CSDACCNO$8, 0);
                        return target;
                      }
                    }
                    
                    /**
                     * Sets the "CsdAccNo" element
                     */
                    public void setCsdAccNo(java.lang.String csdAccNo)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CSDACCNO$8, 0);
                        if (target == null)
                        {
                          target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CSDACCNO$8);
                        }
                        target.setStringValue(csdAccNo);
                      }
                    }
                    
                    /**
                     * Sets (as xml) the "CsdAccNo" element
                     */
                    public void xsetCsdAccNo(tr.com.mkk.ksp.common.message.v0005.AccountNumber csdAccNo)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.AccountNumber target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.AccountNumber)get_store().find_element_user(CSDACCNO$8, 0);
                        if (target == null)
                        {
                          target = (tr.com.mkk.ksp.common.message.v0005.AccountNumber)get_store().add_element_user(CSDACCNO$8);
                        }
                        target.set(csdAccNo);
                      }
                    }
                    
                    /**
                     * Gets the "CsdSubAccNo" element
                     */
                    public tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.RequestInternalTransferOfCollateral.RequestPLTransfer.CsdSubAccNo.Enum getCsdSubAccNo()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CSDSUBACCNO$10, 0);
                        if (target == null)
                        {
                          return null;
                        }
                        return (tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.RequestInternalTransferOfCollateral.RequestPLTransfer.CsdSubAccNo.Enum)target.getEnumValue();
                      }
                    }
                    
                    /**
                     * Gets (as xml) the "CsdSubAccNo" element
                     */
                    public tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.RequestInternalTransferOfCollateral.RequestPLTransfer.CsdSubAccNo xgetCsdSubAccNo()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.RequestInternalTransferOfCollateral.RequestPLTransfer.CsdSubAccNo target = null;
                        target = (tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.RequestInternalTransferOfCollateral.RequestPLTransfer.CsdSubAccNo)get_store().find_element_user(CSDSUBACCNO$10, 0);
                        return target;
                      }
                    }
                    
                    /**
                     * Sets the "CsdSubAccNo" element
                     */
                    public void setCsdSubAccNo(tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.RequestInternalTransferOfCollateral.RequestPLTransfer.CsdSubAccNo.Enum csdSubAccNo)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CSDSUBACCNO$10, 0);
                        if (target == null)
                        {
                          target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CSDSUBACCNO$10);
                        }
                        target.setEnumValue(csdSubAccNo);
                      }
                    }
                    
                    /**
                     * Sets (as xml) the "CsdSubAccNo" element
                     */
                    public void xsetCsdSubAccNo(tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.RequestInternalTransferOfCollateral.RequestPLTransfer.CsdSubAccNo csdSubAccNo)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.RequestInternalTransferOfCollateral.RequestPLTransfer.CsdSubAccNo target = null;
                        target = (tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.RequestInternalTransferOfCollateral.RequestPLTransfer.CsdSubAccNo)get_store().find_element_user(CSDSUBACCNO$10, 0);
                        if (target == null)
                        {
                          target = (tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.RequestInternalTransferOfCollateral.RequestPLTransfer.CsdSubAccNo)get_store().add_element_user(CSDSUBACCNO$10);
                        }
                        target.set(csdSubAccNo);
                      }
                    }
                    
                    /**
                     * Gets the "NewCsdAccNo" element
                     */
                    public java.lang.String getNewCsdAccNo()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(NEWCSDACCNO$12, 0);
                        if (target == null)
                        {
                          return null;
                        }
                        return target.getStringValue();
                      }
                    }
                    
                    /**
                     * Gets (as xml) the "NewCsdAccNo" element
                     */
                    public tr.com.mkk.ksp.common.message.v0005.AccountNumber xgetNewCsdAccNo()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.AccountNumber target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.AccountNumber)get_store().find_element_user(NEWCSDACCNO$12, 0);
                        return target;
                      }
                    }
                    
                    /**
                     * Sets the "NewCsdAccNo" element
                     */
                    public void setNewCsdAccNo(java.lang.String newCsdAccNo)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(NEWCSDACCNO$12, 0);
                        if (target == null)
                        {
                          target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(NEWCSDACCNO$12);
                        }
                        target.setStringValue(newCsdAccNo);
                      }
                    }
                    
                    /**
                     * Sets (as xml) the "NewCsdAccNo" element
                     */
                    public void xsetNewCsdAccNo(tr.com.mkk.ksp.common.message.v0005.AccountNumber newCsdAccNo)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.AccountNumber target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.AccountNumber)get_store().find_element_user(NEWCSDACCNO$12, 0);
                        if (target == null)
                        {
                          target = (tr.com.mkk.ksp.common.message.v0005.AccountNumber)get_store().add_element_user(NEWCSDACCNO$12);
                        }
                        target.set(newCsdAccNo);
                      }
                    }
                    
                    /**
                     * Gets the "NewCsdSubAccNo" element
                     */
                    public tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.RequestInternalTransferOfCollateral.RequestPLTransfer.NewCsdSubAccNo.Enum getNewCsdSubAccNo()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(NEWCSDSUBACCNO$14, 0);
                        if (target == null)
                        {
                          return null;
                        }
                        return (tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.RequestInternalTransferOfCollateral.RequestPLTransfer.NewCsdSubAccNo.Enum)target.getEnumValue();
                      }
                    }
                    
                    /**
                     * Gets (as xml) the "NewCsdSubAccNo" element
                     */
                    public tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.RequestInternalTransferOfCollateral.RequestPLTransfer.NewCsdSubAccNo xgetNewCsdSubAccNo()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.RequestInternalTransferOfCollateral.RequestPLTransfer.NewCsdSubAccNo target = null;
                        target = (tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.RequestInternalTransferOfCollateral.RequestPLTransfer.NewCsdSubAccNo)get_store().find_element_user(NEWCSDSUBACCNO$14, 0);
                        return target;
                      }
                    }
                    
                    /**
                     * Sets the "NewCsdSubAccNo" element
                     */
                    public void setNewCsdSubAccNo(tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.RequestInternalTransferOfCollateral.RequestPLTransfer.NewCsdSubAccNo.Enum newCsdSubAccNo)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(NEWCSDSUBACCNO$14, 0);
                        if (target == null)
                        {
                          target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(NEWCSDSUBACCNO$14);
                        }
                        target.setEnumValue(newCsdSubAccNo);
                      }
                    }
                    
                    /**
                     * Sets (as xml) the "NewCsdSubAccNo" element
                     */
                    public void xsetNewCsdSubAccNo(tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.RequestInternalTransferOfCollateral.RequestPLTransfer.NewCsdSubAccNo newCsdSubAccNo)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.RequestInternalTransferOfCollateral.RequestPLTransfer.NewCsdSubAccNo target = null;
                        target = (tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.RequestInternalTransferOfCollateral.RequestPLTransfer.NewCsdSubAccNo)get_store().find_element_user(NEWCSDSUBACCNO$14, 0);
                        if (target == null)
                        {
                          target = (tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.RequestInternalTransferOfCollateral.RequestPLTransfer.NewCsdSubAccNo)get_store().add_element_user(NEWCSDSUBACCNO$14);
                        }
                        target.set(newCsdSubAccNo);
                      }
                    }
                    
                    /**
                     * Gets the "MIC" element
                     */
                    public java.lang.String getMIC()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MIC$16, 0);
                        if (target == null)
                        {
                          return null;
                        }
                        return target.getStringValue();
                      }
                    }
                    
                    /**
                     * Gets (as xml) the "MIC" element
                     */
                    public tr.com.mkk.ksp.common.message.v0005.MICCode xgetMIC()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.MICCode target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.MICCode)get_store().find_element_user(MIC$16, 0);
                        return target;
                      }
                    }
                    
                    /**
                     * Sets the "MIC" element
                     */
                    public void setMIC(java.lang.String mic)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MIC$16, 0);
                        if (target == null)
                        {
                          target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(MIC$16);
                        }
                        target.setStringValue(mic);
                      }
                    }
                    
                    /**
                     * Sets (as xml) the "MIC" element
                     */
                    public void xsetMIC(tr.com.mkk.ksp.common.message.v0005.MICCode mic)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.MICCode target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.MICCode)get_store().find_element_user(MIC$16, 0);
                        if (target == null)
                        {
                          target = (tr.com.mkk.ksp.common.message.v0005.MICCode)get_store().add_element_user(MIC$16);
                        }
                        target.set(mic);
                      }
                    }
                    
                    /**
                     * Gets the "ISIN" element
                     */
                    public java.lang.String getISIN()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ISIN$18, 0);
                        if (target == null)
                        {
                          return null;
                        }
                        return target.getStringValue();
                      }
                    }
                    
                    /**
                     * Gets (as xml) the "ISIN" element
                     */
                    public tr.com.mkk.ksp.common.message.v0005.ISIN xgetISIN()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.ISIN target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.ISIN)get_store().find_element_user(ISIN$18, 0);
                        return target;
                      }
                    }
                    
                    /**
                     * Sets the "ISIN" element
                     */
                    public void setISIN(java.lang.String isin)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ISIN$18, 0);
                        if (target == null)
                        {
                          target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ISIN$18);
                        }
                        target.setStringValue(isin);
                      }
                    }
                    
                    /**
                     * Sets (as xml) the "ISIN" element
                     */
                    public void xsetISIN(tr.com.mkk.ksp.common.message.v0005.ISIN isin)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.ISIN target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.ISIN)get_store().find_element_user(ISIN$18, 0);
                        if (target == null)
                        {
                          target = (tr.com.mkk.ksp.common.message.v0005.ISIN)get_store().add_element_user(ISIN$18);
                        }
                        target.set(isin);
                      }
                    }
                    
                    /**
                     * Gets the "SecAddDef" element
                     */
                    public java.lang.String getSecAddDef()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SECADDDEF$20, 0);
                        if (target == null)
                        {
                          return null;
                        }
                        return target.getStringValue();
                      }
                    }
                    
                    /**
                     * Gets (as xml) the "SecAddDef" element
                     */
                    public tr.com.mkk.ksp.common.message.v0005.SecurityAdditionalDefinitionCode xgetSecAddDef()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.SecurityAdditionalDefinitionCode target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.SecurityAdditionalDefinitionCode)get_store().find_element_user(SECADDDEF$20, 0);
                        return target;
                      }
                    }
                    
                    /**
                     * Sets the "SecAddDef" element
                     */
                    public void setSecAddDef(java.lang.String secAddDef)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SECADDDEF$20, 0);
                        if (target == null)
                        {
                          target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(SECADDDEF$20);
                        }
                        target.setStringValue(secAddDef);
                      }
                    }
                    
                    /**
                     * Sets (as xml) the "SecAddDef" element
                     */
                    public void xsetSecAddDef(tr.com.mkk.ksp.common.message.v0005.SecurityAdditionalDefinitionCode secAddDef)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.SecurityAdditionalDefinitionCode target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.SecurityAdditionalDefinitionCode)get_store().find_element_user(SECADDDEF$20, 0);
                        if (target == null)
                        {
                          target = (tr.com.mkk.ksp.common.message.v0005.SecurityAdditionalDefinitionCode)get_store().add_element_user(SECADDDEF$20);
                        }
                        target.set(secAddDef);
                      }
                    }
                    
                    /**
                     * Gets the "Amount" element
                     */
                    public java.math.BigDecimal getAmount()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(AMOUNT$22, 0);
                        if (target == null)
                        {
                          return null;
                        }
                        return target.getBigDecimalValue();
                      }
                    }
                    
                    /**
                     * Gets (as xml) the "Amount" element
                     */
                    public tr.com.mkk.ksp.common.message.v0005.AmountType xgetAmount()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.AmountType target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.AmountType)get_store().find_element_user(AMOUNT$22, 0);
                        return target;
                      }
                    }
                    
                    /**
                     * Sets the "Amount" element
                     */
                    public void setAmount(java.math.BigDecimal amount)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(AMOUNT$22, 0);
                        if (target == null)
                        {
                          target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(AMOUNT$22);
                        }
                        target.setBigDecimalValue(amount);
                      }
                    }
                    
                    /**
                     * Sets (as xml) the "Amount" element
                     */
                    public void xsetAmount(tr.com.mkk.ksp.common.message.v0005.AmountType amount)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.AmountType target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.AmountType)get_store().find_element_user(AMOUNT$22, 0);
                        if (target == null)
                        {
                          target = (tr.com.mkk.ksp.common.message.v0005.AmountType)get_store().add_element_user(AMOUNT$22);
                        }
                        target.set(amount);
                      }
                    }
                    
                    /**
                     * Gets the "PLReason" element
                     */
                    public tr.com.mkk.ksp.common.message.v0005.PLReasonCode.Enum getPLReason()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PLREASON$24, 0);
                        if (target == null)
                        {
                          return null;
                        }
                        return (tr.com.mkk.ksp.common.message.v0005.PLReasonCode.Enum)target.getEnumValue();
                      }
                    }
                    
                    /**
                     * Gets (as xml) the "PLReason" element
                     */
                    public tr.com.mkk.ksp.common.message.v0005.PLReasonCode xgetPLReason()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.PLReasonCode target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.PLReasonCode)get_store().find_element_user(PLREASON$24, 0);
                        return target;
                      }
                    }
                    
                    /**
                     * Sets the "PLReason" element
                     */
                    public void setPLReason(tr.com.mkk.ksp.common.message.v0005.PLReasonCode.Enum plReason)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PLREASON$24, 0);
                        if (target == null)
                        {
                          target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(PLREASON$24);
                        }
                        target.setEnumValue(plReason);
                      }
                    }
                    
                    /**
                     * Sets (as xml) the "PLReason" element
                     */
                    public void xsetPLReason(tr.com.mkk.ksp.common.message.v0005.PLReasonCode plReason)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.PLReasonCode target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.PLReasonCode)get_store().find_element_user(PLREASON$24, 0);
                        if (target == null)
                        {
                          target = (tr.com.mkk.ksp.common.message.v0005.PLReasonCode)get_store().add_element_user(PLREASON$24);
                        }
                        target.set(plReason);
                      }
                    }
                    
                    /**
                     * Gets the "NewPLReason" element
                     */
                    public tr.com.mkk.ksp.common.message.v0005.PLReasonCode.Enum getNewPLReason()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(NEWPLREASON$26, 0);
                        if (target == null)
                        {
                          return null;
                        }
                        return (tr.com.mkk.ksp.common.message.v0005.PLReasonCode.Enum)target.getEnumValue();
                      }
                    }
                    
                    /**
                     * Gets (as xml) the "NewPLReason" element
                     */
                    public tr.com.mkk.ksp.common.message.v0005.PLReasonCode xgetNewPLReason()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.PLReasonCode target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.PLReasonCode)get_store().find_element_user(NEWPLREASON$26, 0);
                        return target;
                      }
                    }
                    
                    /**
                     * Sets the "NewPLReason" element
                     */
                    public void setNewPLReason(tr.com.mkk.ksp.common.message.v0005.PLReasonCode.Enum newPLReason)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(NEWPLREASON$26, 0);
                        if (target == null)
                        {
                          target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(NEWPLREASON$26);
                        }
                        target.setEnumValue(newPLReason);
                      }
                    }
                    
                    /**
                     * Sets (as xml) the "NewPLReason" element
                     */
                    public void xsetNewPLReason(tr.com.mkk.ksp.common.message.v0005.PLReasonCode newPLReason)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.PLReasonCode target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.PLReasonCode)get_store().find_element_user(NEWPLREASON$26, 0);
                        if (target == null)
                        {
                          target = (tr.com.mkk.ksp.common.message.v0005.PLReasonCode)get_store().add_element_user(NEWPLREASON$26);
                        }
                        target.set(newPLReason);
                      }
                    }
                    
                    /**
                     * Gets the "PLRef" element
                     */
                    public java.lang.String getPLRef()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PLREF$28, 0);
                        if (target == null)
                        {
                          return null;
                        }
                        return target.getStringValue();
                      }
                    }
                    
                    /**
                     * Gets (as xml) the "PLRef" element
                     */
                    public tr.com.mkk.ksp.common.message.v0005.MessageReference xgetPLRef()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.MessageReference target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.MessageReference)get_store().find_element_user(PLREF$28, 0);
                        return target;
                      }
                    }
                    
                    /**
                     * True if has "PLRef" element
                     */
                    public boolean isSetPLRef()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        return get_store().count_elements(PLREF$28) != 0;
                      }
                    }
                    
                    /**
                     * Sets the "PLRef" element
                     */
                    public void setPLRef(java.lang.String plRef)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PLREF$28, 0);
                        if (target == null)
                        {
                          target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(PLREF$28);
                        }
                        target.setStringValue(plRef);
                      }
                    }
                    
                    /**
                     * Sets (as xml) the "PLRef" element
                     */
                    public void xsetPLRef(tr.com.mkk.ksp.common.message.v0005.MessageReference plRef)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.MessageReference target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.MessageReference)get_store().find_element_user(PLREF$28, 0);
                        if (target == null)
                        {
                          target = (tr.com.mkk.ksp.common.message.v0005.MessageReference)get_store().add_element_user(PLREF$28);
                        }
                        target.set(plRef);
                      }
                    }
                    
                    /**
                     * Unsets the "PLRef" element
                     */
                    public void unsetPLRef()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        get_store().remove_element(PLREF$28, 0);
                      }
                    }
                    /**
                     * An XML CsdSubAccNo(@http://ksp.mkk.com.tr/collateral/message/RT/v0_005).
                     *
                     * This is an atomic type that is a restriction of tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument$PledgeeLienor$PledgeeLienorBody$RequestInternalTransferOfCollateral$RequestPLTransfer$CsdSubAccNo.
                     */
                    public static class CsdSubAccNoImpl extends org.apache.xmlbeans.impl.values.JavaStringEnumerationHolderEx implements tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.RequestInternalTransferOfCollateral.RequestPLTransfer.CsdSubAccNo
                    {
                      private static final long serialVersionUID = 1L;
                      
                      public CsdSubAccNoImpl(org.apache.xmlbeans.SchemaType sType)
                      {
                        super(sType, false);
                      }
                      
                      protected CsdSubAccNoImpl(org.apache.xmlbeans.SchemaType sType, boolean b)
                      {
                        super(sType, b);
                      }
                    }
                    /**
                     * An XML NewCsdSubAccNo(@http://ksp.mkk.com.tr/collateral/message/RT/v0_005).
                     *
                     * This is an atomic type that is a restriction of tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument$PledgeeLienor$PledgeeLienorBody$RequestInternalTransferOfCollateral$RequestPLTransfer$NewCsdSubAccNo.
                     */
                    public static class NewCsdSubAccNoImpl extends org.apache.xmlbeans.impl.values.JavaStringEnumerationHolderEx implements tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.RequestInternalTransferOfCollateral.RequestPLTransfer.NewCsdSubAccNo
                    {
                      private static final long serialVersionUID = 1L;
                      
                      public NewCsdSubAccNoImpl(org.apache.xmlbeans.SchemaType sType)
                      {
                        super(sType, false);
                      }
                      
                      protected NewCsdSubAccNoImpl(org.apache.xmlbeans.SchemaType sType, boolean b)
                      {
                        super(sType, b);
                      }
                    }
                }
            }
            /**
             * An XML RequestBackUpMbrTransferOfCollateral(@http://ksp.mkk.com.tr/collateral/message/RT/v0_005).
             *
             * This is a complex type.
             */
            public static class RequestBackUpMbrTransferOfCollateralImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.RequestBackUpMbrTransferOfCollateral
            {
                private static final long serialVersionUID = 1L;
                
                public RequestBackUpMbrTransferOfCollateralImpl(org.apache.xmlbeans.SchemaType sType)
                {
                    super(sType);
                }
                
                private static final javax.xml.namespace.QName REQUESTBACKUPPLTRANSFER$0 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/collateral/message/RT/v0_005", "RequestBackupPLTransfer");
                
                
                /**
                 * Gets the "RequestBackupPLTransfer" element
                 */
                public tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.RequestBackUpMbrTransferOfCollateral.RequestBackupPLTransfer getRequestBackupPLTransfer()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.RequestBackUpMbrTransferOfCollateral.RequestBackupPLTransfer target = null;
                      target = (tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.RequestBackUpMbrTransferOfCollateral.RequestBackupPLTransfer)get_store().find_element_user(REQUESTBACKUPPLTRANSFER$0, 0);
                      if (target == null)
                      {
                        return null;
                      }
                      return target;
                    }
                }
                
                /**
                 * Sets the "RequestBackupPLTransfer" element
                 */
                public void setRequestBackupPLTransfer(tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.RequestBackUpMbrTransferOfCollateral.RequestBackupPLTransfer requestBackupPLTransfer)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.RequestBackUpMbrTransferOfCollateral.RequestBackupPLTransfer target = null;
                      target = (tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.RequestBackUpMbrTransferOfCollateral.RequestBackupPLTransfer)get_store().find_element_user(REQUESTBACKUPPLTRANSFER$0, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.RequestBackUpMbrTransferOfCollateral.RequestBackupPLTransfer)get_store().add_element_user(REQUESTBACKUPPLTRANSFER$0);
                      }
                      target.set(requestBackupPLTransfer);
                    }
                }
                
                /**
                 * Appends and returns a new empty "RequestBackupPLTransfer" element
                 */
                public tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.RequestBackUpMbrTransferOfCollateral.RequestBackupPLTransfer addNewRequestBackupPLTransfer()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.RequestBackUpMbrTransferOfCollateral.RequestBackupPLTransfer target = null;
                      target = (tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.RequestBackUpMbrTransferOfCollateral.RequestBackupPLTransfer)get_store().add_element_user(REQUESTBACKUPPLTRANSFER$0);
                      return target;
                    }
                }
                /**
                 * An XML RequestBackupPLTransfer(@http://ksp.mkk.com.tr/collateral/message/RT/v0_005).
                 *
                 * This is a complex type.
                 */
                public static class RequestBackupPLTransferImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.RequestBackUpMbrTransferOfCollateral.RequestBackupPLTransfer
                {
                    private static final long serialVersionUID = 1L;
                    
                    public RequestBackupPLTransferImpl(org.apache.xmlbeans.SchemaType sType)
                    {
                      super(sType);
                    }
                    
                    private static final javax.xml.namespace.QName CSDINSTCODE$0 = 
                      new javax.xml.namespace.QName("http://ksp.mkk.com.tr/collateral/message/RT/v0_005", "CsdInstCode");
                    private static final javax.xml.namespace.QName CSDACCNO$2 = 
                      new javax.xml.namespace.QName("http://ksp.mkk.com.tr/collateral/message/RT/v0_005", "CsdAccNo");
                    private static final javax.xml.namespace.QName CSDSUBACCNO$4 = 
                      new javax.xml.namespace.QName("http://ksp.mkk.com.tr/collateral/message/RT/v0_005", "CsdSubAccNo");
                    private static final javax.xml.namespace.QName PLSENDINSTCODE$6 = 
                      new javax.xml.namespace.QName("http://ksp.mkk.com.tr/collateral/message/RT/v0_005", "PLSendInstCode");
                    private static final javax.xml.namespace.QName PLSENDACCNO$8 = 
                      new javax.xml.namespace.QName("http://ksp.mkk.com.tr/collateral/message/RT/v0_005", "PLSendAccNo");
                    private static final javax.xml.namespace.QName PLSENDSUBACCNO$10 = 
                      new javax.xml.namespace.QName("http://ksp.mkk.com.tr/collateral/message/RT/v0_005", "PLSendSubAccNo");
                    private static final javax.xml.namespace.QName NEWPLSENDINSTCODE$12 = 
                      new javax.xml.namespace.QName("http://ksp.mkk.com.tr/collateral/message/RT/v0_005", "NewPLSendInstCode");
                    private static final javax.xml.namespace.QName NEWPLSENDACCNO$14 = 
                      new javax.xml.namespace.QName("http://ksp.mkk.com.tr/collateral/message/RT/v0_005", "NewPLSendAccNo");
                    private static final javax.xml.namespace.QName NEWPLSENDSUBACCNO$16 = 
                      new javax.xml.namespace.QName("http://ksp.mkk.com.tr/collateral/message/RT/v0_005", "NewPLSendSubAccNo");
                    private static final javax.xml.namespace.QName MIC$18 = 
                      new javax.xml.namespace.QName("http://ksp.mkk.com.tr/collateral/message/RT/v0_005", "MIC");
                    private static final javax.xml.namespace.QName ISIN$20 = 
                      new javax.xml.namespace.QName("http://ksp.mkk.com.tr/collateral/message/RT/v0_005", "ISIN");
                    private static final javax.xml.namespace.QName SECADDDEF$22 = 
                      new javax.xml.namespace.QName("http://ksp.mkk.com.tr/collateral/message/RT/v0_005", "SecAddDef");
                    private static final javax.xml.namespace.QName AMOUNT$24 = 
                      new javax.xml.namespace.QName("http://ksp.mkk.com.tr/collateral/message/RT/v0_005", "Amount");
                    private static final javax.xml.namespace.QName PLREASON$26 = 
                      new javax.xml.namespace.QName("http://ksp.mkk.com.tr/collateral/message/RT/v0_005", "PLReason");
                    private static final javax.xml.namespace.QName NEWPLREASON$28 = 
                      new javax.xml.namespace.QName("http://ksp.mkk.com.tr/collateral/message/RT/v0_005", "NewPLReason");
                    private static final javax.xml.namespace.QName PLREF$30 = 
                      new javax.xml.namespace.QName("http://ksp.mkk.com.tr/collateral/message/RT/v0_005", "PLRef");
                    
                    
                    /**
                     * Gets the "CsdInstCode" element
                     */
                    public java.lang.String getCsdInstCode()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CSDINSTCODE$0, 0);
                        if (target == null)
                        {
                          return null;
                        }
                        return target.getStringValue();
                      }
                    }
                    
                    /**
                     * Gets (as xml) the "CsdInstCode" element
                     */
                    public tr.com.mkk.ksp.common.message.v0005.MemberCode xgetCsdInstCode()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.MemberCode target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.MemberCode)get_store().find_element_user(CSDINSTCODE$0, 0);
                        return target;
                      }
                    }
                    
                    /**
                     * Sets the "CsdInstCode" element
                     */
                    public void setCsdInstCode(java.lang.String csdInstCode)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CSDINSTCODE$0, 0);
                        if (target == null)
                        {
                          target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CSDINSTCODE$0);
                        }
                        target.setStringValue(csdInstCode);
                      }
                    }
                    
                    /**
                     * Sets (as xml) the "CsdInstCode" element
                     */
                    public void xsetCsdInstCode(tr.com.mkk.ksp.common.message.v0005.MemberCode csdInstCode)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.MemberCode target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.MemberCode)get_store().find_element_user(CSDINSTCODE$0, 0);
                        if (target == null)
                        {
                          target = (tr.com.mkk.ksp.common.message.v0005.MemberCode)get_store().add_element_user(CSDINSTCODE$0);
                        }
                        target.set(csdInstCode);
                      }
                    }
                    
                    /**
                     * Gets the "CsdAccNo" element
                     */
                    public java.lang.String getCsdAccNo()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CSDACCNO$2, 0);
                        if (target == null)
                        {
                          return null;
                        }
                        return target.getStringValue();
                      }
                    }
                    
                    /**
                     * Gets (as xml) the "CsdAccNo" element
                     */
                    public tr.com.mkk.ksp.common.message.v0005.AccountNumber xgetCsdAccNo()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.AccountNumber target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.AccountNumber)get_store().find_element_user(CSDACCNO$2, 0);
                        return target;
                      }
                    }
                    
                    /**
                     * Sets the "CsdAccNo" element
                     */
                    public void setCsdAccNo(java.lang.String csdAccNo)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CSDACCNO$2, 0);
                        if (target == null)
                        {
                          target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CSDACCNO$2);
                        }
                        target.setStringValue(csdAccNo);
                      }
                    }
                    
                    /**
                     * Sets (as xml) the "CsdAccNo" element
                     */
                    public void xsetCsdAccNo(tr.com.mkk.ksp.common.message.v0005.AccountNumber csdAccNo)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.AccountNumber target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.AccountNumber)get_store().find_element_user(CSDACCNO$2, 0);
                        if (target == null)
                        {
                          target = (tr.com.mkk.ksp.common.message.v0005.AccountNumber)get_store().add_element_user(CSDACCNO$2);
                        }
                        target.set(csdAccNo);
                      }
                    }
                    
                    /**
                     * Gets the "CsdSubAccNo" element
                     */
                    public tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.RequestBackUpMbrTransferOfCollateral.RequestBackupPLTransfer.CsdSubAccNo.Enum getCsdSubAccNo()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CSDSUBACCNO$4, 0);
                        if (target == null)
                        {
                          return null;
                        }
                        return (tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.RequestBackUpMbrTransferOfCollateral.RequestBackupPLTransfer.CsdSubAccNo.Enum)target.getEnumValue();
                      }
                    }
                    
                    /**
                     * Gets (as xml) the "CsdSubAccNo" element
                     */
                    public tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.RequestBackUpMbrTransferOfCollateral.RequestBackupPLTransfer.CsdSubAccNo xgetCsdSubAccNo()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.RequestBackUpMbrTransferOfCollateral.RequestBackupPLTransfer.CsdSubAccNo target = null;
                        target = (tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.RequestBackUpMbrTransferOfCollateral.RequestBackupPLTransfer.CsdSubAccNo)get_store().find_element_user(CSDSUBACCNO$4, 0);
                        return target;
                      }
                    }
                    
                    /**
                     * Sets the "CsdSubAccNo" element
                     */
                    public void setCsdSubAccNo(tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.RequestBackUpMbrTransferOfCollateral.RequestBackupPLTransfer.CsdSubAccNo.Enum csdSubAccNo)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CSDSUBACCNO$4, 0);
                        if (target == null)
                        {
                          target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CSDSUBACCNO$4);
                        }
                        target.setEnumValue(csdSubAccNo);
                      }
                    }
                    
                    /**
                     * Sets (as xml) the "CsdSubAccNo" element
                     */
                    public void xsetCsdSubAccNo(tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.RequestBackUpMbrTransferOfCollateral.RequestBackupPLTransfer.CsdSubAccNo csdSubAccNo)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.RequestBackUpMbrTransferOfCollateral.RequestBackupPLTransfer.CsdSubAccNo target = null;
                        target = (tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.RequestBackUpMbrTransferOfCollateral.RequestBackupPLTransfer.CsdSubAccNo)get_store().find_element_user(CSDSUBACCNO$4, 0);
                        if (target == null)
                        {
                          target = (tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.RequestBackUpMbrTransferOfCollateral.RequestBackupPLTransfer.CsdSubAccNo)get_store().add_element_user(CSDSUBACCNO$4);
                        }
                        target.set(csdSubAccNo);
                      }
                    }
                    
                    /**
                     * Gets the "PLSendInstCode" element
                     */
                    public java.lang.String getPLSendInstCode()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PLSENDINSTCODE$6, 0);
                        if (target == null)
                        {
                          return null;
                        }
                        return target.getStringValue();
                      }
                    }
                    
                    /**
                     * Gets (as xml) the "PLSendInstCode" element
                     */
                    public tr.com.mkk.ksp.common.message.v0005.MemberCode xgetPLSendInstCode()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.MemberCode target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.MemberCode)get_store().find_element_user(PLSENDINSTCODE$6, 0);
                        return target;
                      }
                    }
                    
                    /**
                     * Sets the "PLSendInstCode" element
                     */
                    public void setPLSendInstCode(java.lang.String plSendInstCode)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PLSENDINSTCODE$6, 0);
                        if (target == null)
                        {
                          target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(PLSENDINSTCODE$6);
                        }
                        target.setStringValue(plSendInstCode);
                      }
                    }
                    
                    /**
                     * Sets (as xml) the "PLSendInstCode" element
                     */
                    public void xsetPLSendInstCode(tr.com.mkk.ksp.common.message.v0005.MemberCode plSendInstCode)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.MemberCode target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.MemberCode)get_store().find_element_user(PLSENDINSTCODE$6, 0);
                        if (target == null)
                        {
                          target = (tr.com.mkk.ksp.common.message.v0005.MemberCode)get_store().add_element_user(PLSENDINSTCODE$6);
                        }
                        target.set(plSendInstCode);
                      }
                    }
                    
                    /**
                     * Gets the "PLSendAccNo" element
                     */
                    public java.lang.String getPLSendAccNo()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PLSENDACCNO$8, 0);
                        if (target == null)
                        {
                          return null;
                        }
                        return target.getStringValue();
                      }
                    }
                    
                    /**
                     * Gets (as xml) the "PLSendAccNo" element
                     */
                    public tr.com.mkk.ksp.common.message.v0005.AccountNumber xgetPLSendAccNo()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.AccountNumber target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.AccountNumber)get_store().find_element_user(PLSENDACCNO$8, 0);
                        return target;
                      }
                    }
                    
                    /**
                     * Sets the "PLSendAccNo" element
                     */
                    public void setPLSendAccNo(java.lang.String plSendAccNo)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PLSENDACCNO$8, 0);
                        if (target == null)
                        {
                          target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(PLSENDACCNO$8);
                        }
                        target.setStringValue(plSendAccNo);
                      }
                    }
                    
                    /**
                     * Sets (as xml) the "PLSendAccNo" element
                     */
                    public void xsetPLSendAccNo(tr.com.mkk.ksp.common.message.v0005.AccountNumber plSendAccNo)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.AccountNumber target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.AccountNumber)get_store().find_element_user(PLSENDACCNO$8, 0);
                        if (target == null)
                        {
                          target = (tr.com.mkk.ksp.common.message.v0005.AccountNumber)get_store().add_element_user(PLSENDACCNO$8);
                        }
                        target.set(plSendAccNo);
                      }
                    }
                    
                    /**
                     * Gets the "PLSendSubAccNo" element
                     */
                    public java.lang.String getPLSendSubAccNo()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PLSENDSUBACCNO$10, 0);
                        if (target == null)
                        {
                          return null;
                        }
                        return target.getStringValue();
                      }
                    }
                    
                    /**
                     * Gets (as xml) the "PLSendSubAccNo" element
                     */
                    public tr.com.mkk.ksp.common.message.v0005.SubAccountCode xgetPLSendSubAccNo()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.SubAccountCode target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.SubAccountCode)get_store().find_element_user(PLSENDSUBACCNO$10, 0);
                        return target;
                      }
                    }
                    
                    /**
                     * Sets the "PLSendSubAccNo" element
                     */
                    public void setPLSendSubAccNo(java.lang.String plSendSubAccNo)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PLSENDSUBACCNO$10, 0);
                        if (target == null)
                        {
                          target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(PLSENDSUBACCNO$10);
                        }
                        target.setStringValue(plSendSubAccNo);
                      }
                    }
                    
                    /**
                     * Sets (as xml) the "PLSendSubAccNo" element
                     */
                    public void xsetPLSendSubAccNo(tr.com.mkk.ksp.common.message.v0005.SubAccountCode plSendSubAccNo)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.SubAccountCode target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.SubAccountCode)get_store().find_element_user(PLSENDSUBACCNO$10, 0);
                        if (target == null)
                        {
                          target = (tr.com.mkk.ksp.common.message.v0005.SubAccountCode)get_store().add_element_user(PLSENDSUBACCNO$10);
                        }
                        target.set(plSendSubAccNo);
                      }
                    }
                    
                    /**
                     * Gets the "NewPLSendInstCode" element
                     */
                    public java.lang.String getNewPLSendInstCode()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(NEWPLSENDINSTCODE$12, 0);
                        if (target == null)
                        {
                          return null;
                        }
                        return target.getStringValue();
                      }
                    }
                    
                    /**
                     * Gets (as xml) the "NewPLSendInstCode" element
                     */
                    public tr.com.mkk.ksp.common.message.v0005.MemberCode xgetNewPLSendInstCode()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.MemberCode target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.MemberCode)get_store().find_element_user(NEWPLSENDINSTCODE$12, 0);
                        return target;
                      }
                    }
                    
                    /**
                     * Sets the "NewPLSendInstCode" element
                     */
                    public void setNewPLSendInstCode(java.lang.String newPLSendInstCode)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(NEWPLSENDINSTCODE$12, 0);
                        if (target == null)
                        {
                          target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(NEWPLSENDINSTCODE$12);
                        }
                        target.setStringValue(newPLSendInstCode);
                      }
                    }
                    
                    /**
                     * Sets (as xml) the "NewPLSendInstCode" element
                     */
                    public void xsetNewPLSendInstCode(tr.com.mkk.ksp.common.message.v0005.MemberCode newPLSendInstCode)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.MemberCode target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.MemberCode)get_store().find_element_user(NEWPLSENDINSTCODE$12, 0);
                        if (target == null)
                        {
                          target = (tr.com.mkk.ksp.common.message.v0005.MemberCode)get_store().add_element_user(NEWPLSENDINSTCODE$12);
                        }
                        target.set(newPLSendInstCode);
                      }
                    }
                    
                    /**
                     * Gets the "NewPLSendAccNo" element
                     */
                    public java.lang.String getNewPLSendAccNo()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(NEWPLSENDACCNO$14, 0);
                        if (target == null)
                        {
                          return null;
                        }
                        return target.getStringValue();
                      }
                    }
                    
                    /**
                     * Gets (as xml) the "NewPLSendAccNo" element
                     */
                    public tr.com.mkk.ksp.common.message.v0005.AccountNumber xgetNewPLSendAccNo()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.AccountNumber target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.AccountNumber)get_store().find_element_user(NEWPLSENDACCNO$14, 0);
                        return target;
                      }
                    }
                    
                    /**
                     * Sets the "NewPLSendAccNo" element
                     */
                    public void setNewPLSendAccNo(java.lang.String newPLSendAccNo)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(NEWPLSENDACCNO$14, 0);
                        if (target == null)
                        {
                          target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(NEWPLSENDACCNO$14);
                        }
                        target.setStringValue(newPLSendAccNo);
                      }
                    }
                    
                    /**
                     * Sets (as xml) the "NewPLSendAccNo" element
                     */
                    public void xsetNewPLSendAccNo(tr.com.mkk.ksp.common.message.v0005.AccountNumber newPLSendAccNo)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.AccountNumber target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.AccountNumber)get_store().find_element_user(NEWPLSENDACCNO$14, 0);
                        if (target == null)
                        {
                          target = (tr.com.mkk.ksp.common.message.v0005.AccountNumber)get_store().add_element_user(NEWPLSENDACCNO$14);
                        }
                        target.set(newPLSendAccNo);
                      }
                    }
                    
                    /**
                     * Gets the "NewPLSendSubAccNo" element
                     */
                    public java.lang.String getNewPLSendSubAccNo()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(NEWPLSENDSUBACCNO$16, 0);
                        if (target == null)
                        {
                          return null;
                        }
                        return target.getStringValue();
                      }
                    }
                    
                    /**
                     * Gets (as xml) the "NewPLSendSubAccNo" element
                     */
                    public tr.com.mkk.ksp.common.message.v0005.SubAccountCode xgetNewPLSendSubAccNo()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.SubAccountCode target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.SubAccountCode)get_store().find_element_user(NEWPLSENDSUBACCNO$16, 0);
                        return target;
                      }
                    }
                    
                    /**
                     * Sets the "NewPLSendSubAccNo" element
                     */
                    public void setNewPLSendSubAccNo(java.lang.String newPLSendSubAccNo)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(NEWPLSENDSUBACCNO$16, 0);
                        if (target == null)
                        {
                          target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(NEWPLSENDSUBACCNO$16);
                        }
                        target.setStringValue(newPLSendSubAccNo);
                      }
                    }
                    
                    /**
                     * Sets (as xml) the "NewPLSendSubAccNo" element
                     */
                    public void xsetNewPLSendSubAccNo(tr.com.mkk.ksp.common.message.v0005.SubAccountCode newPLSendSubAccNo)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.SubAccountCode target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.SubAccountCode)get_store().find_element_user(NEWPLSENDSUBACCNO$16, 0);
                        if (target == null)
                        {
                          target = (tr.com.mkk.ksp.common.message.v0005.SubAccountCode)get_store().add_element_user(NEWPLSENDSUBACCNO$16);
                        }
                        target.set(newPLSendSubAccNo);
                      }
                    }
                    
                    /**
                     * Gets the "MIC" element
                     */
                    public java.lang.String getMIC()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MIC$18, 0);
                        if (target == null)
                        {
                          return null;
                        }
                        return target.getStringValue();
                      }
                    }
                    
                    /**
                     * Gets (as xml) the "MIC" element
                     */
                    public tr.com.mkk.ksp.common.message.v0005.MICCode xgetMIC()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.MICCode target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.MICCode)get_store().find_element_user(MIC$18, 0);
                        return target;
                      }
                    }
                    
                    /**
                     * Sets the "MIC" element
                     */
                    public void setMIC(java.lang.String mic)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MIC$18, 0);
                        if (target == null)
                        {
                          target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(MIC$18);
                        }
                        target.setStringValue(mic);
                      }
                    }
                    
                    /**
                     * Sets (as xml) the "MIC" element
                     */
                    public void xsetMIC(tr.com.mkk.ksp.common.message.v0005.MICCode mic)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.MICCode target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.MICCode)get_store().find_element_user(MIC$18, 0);
                        if (target == null)
                        {
                          target = (tr.com.mkk.ksp.common.message.v0005.MICCode)get_store().add_element_user(MIC$18);
                        }
                        target.set(mic);
                      }
                    }
                    
                    /**
                     * Gets the "ISIN" element
                     */
                    public java.lang.String getISIN()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ISIN$20, 0);
                        if (target == null)
                        {
                          return null;
                        }
                        return target.getStringValue();
                      }
                    }
                    
                    /**
                     * Gets (as xml) the "ISIN" element
                     */
                    public tr.com.mkk.ksp.common.message.v0005.ISIN xgetISIN()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.ISIN target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.ISIN)get_store().find_element_user(ISIN$20, 0);
                        return target;
                      }
                    }
                    
                    /**
                     * Sets the "ISIN" element
                     */
                    public void setISIN(java.lang.String isin)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ISIN$20, 0);
                        if (target == null)
                        {
                          target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ISIN$20);
                        }
                        target.setStringValue(isin);
                      }
                    }
                    
                    /**
                     * Sets (as xml) the "ISIN" element
                     */
                    public void xsetISIN(tr.com.mkk.ksp.common.message.v0005.ISIN isin)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.ISIN target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.ISIN)get_store().find_element_user(ISIN$20, 0);
                        if (target == null)
                        {
                          target = (tr.com.mkk.ksp.common.message.v0005.ISIN)get_store().add_element_user(ISIN$20);
                        }
                        target.set(isin);
                      }
                    }
                    
                    /**
                     * Gets the "SecAddDef" element
                     */
                    public java.lang.String getSecAddDef()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SECADDDEF$22, 0);
                        if (target == null)
                        {
                          return null;
                        }
                        return target.getStringValue();
                      }
                    }
                    
                    /**
                     * Gets (as xml) the "SecAddDef" element
                     */
                    public tr.com.mkk.ksp.common.message.v0005.SecurityAdditionalDefinitionCode xgetSecAddDef()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.SecurityAdditionalDefinitionCode target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.SecurityAdditionalDefinitionCode)get_store().find_element_user(SECADDDEF$22, 0);
                        return target;
                      }
                    }
                    
                    /**
                     * Sets the "SecAddDef" element
                     */
                    public void setSecAddDef(java.lang.String secAddDef)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SECADDDEF$22, 0);
                        if (target == null)
                        {
                          target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(SECADDDEF$22);
                        }
                        target.setStringValue(secAddDef);
                      }
                    }
                    
                    /**
                     * Sets (as xml) the "SecAddDef" element
                     */
                    public void xsetSecAddDef(tr.com.mkk.ksp.common.message.v0005.SecurityAdditionalDefinitionCode secAddDef)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.SecurityAdditionalDefinitionCode target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.SecurityAdditionalDefinitionCode)get_store().find_element_user(SECADDDEF$22, 0);
                        if (target == null)
                        {
                          target = (tr.com.mkk.ksp.common.message.v0005.SecurityAdditionalDefinitionCode)get_store().add_element_user(SECADDDEF$22);
                        }
                        target.set(secAddDef);
                      }
                    }
                    
                    /**
                     * Gets the "Amount" element
                     */
                    public java.math.BigDecimal getAmount()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(AMOUNT$24, 0);
                        if (target == null)
                        {
                          return null;
                        }
                        return target.getBigDecimalValue();
                      }
                    }
                    
                    /**
                     * Gets (as xml) the "Amount" element
                     */
                    public tr.com.mkk.ksp.common.message.v0005.AmountType xgetAmount()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.AmountType target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.AmountType)get_store().find_element_user(AMOUNT$24, 0);
                        return target;
                      }
                    }
                    
                    /**
                     * Sets the "Amount" element
                     */
                    public void setAmount(java.math.BigDecimal amount)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(AMOUNT$24, 0);
                        if (target == null)
                        {
                          target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(AMOUNT$24);
                        }
                        target.setBigDecimalValue(amount);
                      }
                    }
                    
                    /**
                     * Sets (as xml) the "Amount" element
                     */
                    public void xsetAmount(tr.com.mkk.ksp.common.message.v0005.AmountType amount)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.AmountType target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.AmountType)get_store().find_element_user(AMOUNT$24, 0);
                        if (target == null)
                        {
                          target = (tr.com.mkk.ksp.common.message.v0005.AmountType)get_store().add_element_user(AMOUNT$24);
                        }
                        target.set(amount);
                      }
                    }
                    
                    /**
                     * Gets the "PLReason" element
                     */
                    public tr.com.mkk.ksp.common.message.v0005.PLReasonCode.Enum getPLReason()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PLREASON$26, 0);
                        if (target == null)
                        {
                          return null;
                        }
                        return (tr.com.mkk.ksp.common.message.v0005.PLReasonCode.Enum)target.getEnumValue();
                      }
                    }
                    
                    /**
                     * Gets (as xml) the "PLReason" element
                     */
                    public tr.com.mkk.ksp.common.message.v0005.PLReasonCode xgetPLReason()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.PLReasonCode target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.PLReasonCode)get_store().find_element_user(PLREASON$26, 0);
                        return target;
                      }
                    }
                    
                    /**
                     * Sets the "PLReason" element
                     */
                    public void setPLReason(tr.com.mkk.ksp.common.message.v0005.PLReasonCode.Enum plReason)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PLREASON$26, 0);
                        if (target == null)
                        {
                          target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(PLREASON$26);
                        }
                        target.setEnumValue(plReason);
                      }
                    }
                    
                    /**
                     * Sets (as xml) the "PLReason" element
                     */
                    public void xsetPLReason(tr.com.mkk.ksp.common.message.v0005.PLReasonCode plReason)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.PLReasonCode target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.PLReasonCode)get_store().find_element_user(PLREASON$26, 0);
                        if (target == null)
                        {
                          target = (tr.com.mkk.ksp.common.message.v0005.PLReasonCode)get_store().add_element_user(PLREASON$26);
                        }
                        target.set(plReason);
                      }
                    }
                    
                    /**
                     * Gets the "NewPLReason" element
                     */
                    public tr.com.mkk.ksp.common.message.v0005.PLReasonCode.Enum getNewPLReason()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(NEWPLREASON$28, 0);
                        if (target == null)
                        {
                          return null;
                        }
                        return (tr.com.mkk.ksp.common.message.v0005.PLReasonCode.Enum)target.getEnumValue();
                      }
                    }
                    
                    /**
                     * Gets (as xml) the "NewPLReason" element
                     */
                    public tr.com.mkk.ksp.common.message.v0005.PLReasonCode xgetNewPLReason()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.PLReasonCode target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.PLReasonCode)get_store().find_element_user(NEWPLREASON$28, 0);
                        return target;
                      }
                    }
                    
                    /**
                     * Sets the "NewPLReason" element
                     */
                    public void setNewPLReason(tr.com.mkk.ksp.common.message.v0005.PLReasonCode.Enum newPLReason)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(NEWPLREASON$28, 0);
                        if (target == null)
                        {
                          target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(NEWPLREASON$28);
                        }
                        target.setEnumValue(newPLReason);
                      }
                    }
                    
                    /**
                     * Sets (as xml) the "NewPLReason" element
                     */
                    public void xsetNewPLReason(tr.com.mkk.ksp.common.message.v0005.PLReasonCode newPLReason)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.PLReasonCode target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.PLReasonCode)get_store().find_element_user(NEWPLREASON$28, 0);
                        if (target == null)
                        {
                          target = (tr.com.mkk.ksp.common.message.v0005.PLReasonCode)get_store().add_element_user(NEWPLREASON$28);
                        }
                        target.set(newPLReason);
                      }
                    }
                    
                    /**
                     * Gets the "PLRef" element
                     */
                    public java.lang.String getPLRef()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PLREF$30, 0);
                        if (target == null)
                        {
                          return null;
                        }
                        return target.getStringValue();
                      }
                    }
                    
                    /**
                     * Gets (as xml) the "PLRef" element
                     */
                    public tr.com.mkk.ksp.common.message.v0005.MessageReference xgetPLRef()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.MessageReference target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.MessageReference)get_store().find_element_user(PLREF$30, 0);
                        return target;
                      }
                    }
                    
                    /**
                     * True if has "PLRef" element
                     */
                    public boolean isSetPLRef()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        return get_store().count_elements(PLREF$30) != 0;
                      }
                    }
                    
                    /**
                     * Sets the "PLRef" element
                     */
                    public void setPLRef(java.lang.String plRef)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PLREF$30, 0);
                        if (target == null)
                        {
                          target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(PLREF$30);
                        }
                        target.setStringValue(plRef);
                      }
                    }
                    
                    /**
                     * Sets (as xml) the "PLRef" element
                     */
                    public void xsetPLRef(tr.com.mkk.ksp.common.message.v0005.MessageReference plRef)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.MessageReference target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.MessageReference)get_store().find_element_user(PLREF$30, 0);
                        if (target == null)
                        {
                          target = (tr.com.mkk.ksp.common.message.v0005.MessageReference)get_store().add_element_user(PLREF$30);
                        }
                        target.set(plRef);
                      }
                    }
                    
                    /**
                     * Unsets the "PLRef" element
                     */
                    public void unsetPLRef()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        get_store().remove_element(PLREF$30, 0);
                      }
                    }
                    /**
                     * An XML CsdSubAccNo(@http://ksp.mkk.com.tr/collateral/message/RT/v0_005).
                     *
                     * This is an atomic type that is a restriction of tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument$PledgeeLienor$PledgeeLienorBody$RequestBackUpMbrTransferOfCollateral$RequestBackupPLTransfer$CsdSubAccNo.
                     */
                    public static class CsdSubAccNoImpl extends org.apache.xmlbeans.impl.values.JavaStringEnumerationHolderEx implements tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.RequestBackUpMbrTransferOfCollateral.RequestBackupPLTransfer.CsdSubAccNo
                    {
                      private static final long serialVersionUID = 1L;
                      
                      public CsdSubAccNoImpl(org.apache.xmlbeans.SchemaType sType)
                      {
                        super(sType, false);
                      }
                      
                      protected CsdSubAccNoImpl(org.apache.xmlbeans.SchemaType sType, boolean b)
                      {
                        super(sType, b);
                      }
                    }
                }
            }
        }
    }
}
