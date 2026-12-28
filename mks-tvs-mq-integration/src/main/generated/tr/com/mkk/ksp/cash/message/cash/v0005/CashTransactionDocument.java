/*
 * An XML document type.
 * Localname: CashTransaction
 * Namespace: http://ksp.mkk.com.tr/cash/message/cash/v0_005
 * Java type: tr.com.mkk.ksp.cash.message.cash.v0005.CashTransactionDocument
 *
 * Automatically generated - do not modify.
 */
package tr.com.mkk.ksp.cash.message.cash.v0005;


/**
 * A document containing one CashTransaction(@http://ksp.mkk.com.tr/cash/message/cash/v0_005) element.
 *
 * This is a complex type.
 */
public interface CashTransactionDocument extends org.apache.xmlbeans.XmlObject
{
    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(CashTransactionDocument.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("cashtransaction4761doctype");
    
    /**
     * Gets the "CashTransaction" element
     */
    tr.com.mkk.ksp.cash.message.cash.v0005.CashTransactionDocument.CashTransaction getCashTransaction();
    
    /**
     * Sets the "CashTransaction" element
     */
    void setCashTransaction(tr.com.mkk.ksp.cash.message.cash.v0005.CashTransactionDocument.CashTransaction cashTransaction);
    
    /**
     * Appends and returns a new empty "CashTransaction" element
     */
    tr.com.mkk.ksp.cash.message.cash.v0005.CashTransactionDocument.CashTransaction addNewCashTransaction();
    
    /**
     * An XML CashTransaction(@http://ksp.mkk.com.tr/cash/message/cash/v0_005).
     *
     * This is a complex type.
     */
    public interface CashTransaction extends org.apache.xmlbeans.XmlObject
    {
        public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
            org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(CashTransaction.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("cashtransactionc04aelemtype");
        
        /**
         * Gets the "RootMsg" element
         */
        tr.com.mkk.ksp.common.message.v0005.AbstractMessageType getRootMsg();
        
        /**
         * Sets the "RootMsg" element
         */
        void setRootMsg(tr.com.mkk.ksp.common.message.v0005.AbstractMessageType rootMsg);
        
        /**
         * Appends and returns a new empty "RootMsg" element
         */
        tr.com.mkk.ksp.common.message.v0005.AbstractMessageType addNewRootMsg();
        
        /**
         * Gets the "CashTransactionBody" element
         */
        tr.com.mkk.ksp.cash.message.cash.v0005.CashTransactionDocument.CashTransaction.CashTransactionBody getCashTransactionBody();
        
        /**
         * Sets the "CashTransactionBody" element
         */
        void setCashTransactionBody(tr.com.mkk.ksp.cash.message.cash.v0005.CashTransactionDocument.CashTransaction.CashTransactionBody cashTransactionBody);
        
        /**
         * Appends and returns a new empty "CashTransactionBody" element
         */
        tr.com.mkk.ksp.cash.message.cash.v0005.CashTransactionDocument.CashTransaction.CashTransactionBody addNewCashTransactionBody();
        
        /**
         * An XML CashTransactionBody(@http://ksp.mkk.com.tr/cash/message/cash/v0_005).
         *
         * This is a complex type.
         */
        public interface CashTransactionBody extends org.apache.xmlbeans.XmlObject
        {
            public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(CashTransactionBody.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("cashtransactionbody8971elemtype");
            
            /**
             * Gets the "DividendPaymentDeposit" element
             */
            tr.com.mkk.ksp.cash.message.cash.v0005.CashTransactionDocument.CashTransaction.CashTransactionBody.DividendPaymentDeposit getDividendPaymentDeposit();
            
            /**
             * True if has "DividendPaymentDeposit" element
             */
            boolean isSetDividendPaymentDeposit();
            
            /**
             * Sets the "DividendPaymentDeposit" element
             */
            void setDividendPaymentDeposit(tr.com.mkk.ksp.cash.message.cash.v0005.CashTransactionDocument.CashTransaction.CashTransactionBody.DividendPaymentDeposit dividendPaymentDeposit);
            
            /**
             * Appends and returns a new empty "DividendPaymentDeposit" element
             */
            tr.com.mkk.ksp.cash.message.cash.v0005.CashTransactionDocument.CashTransaction.CashTransactionBody.DividendPaymentDeposit addNewDividendPaymentDeposit();
            
            /**
             * Unsets the "DividendPaymentDeposit" element
             */
            void unsetDividendPaymentDeposit();
            
            /**
             * Gets the "DividendPaymentConfirm" element
             */
            tr.com.mkk.ksp.cash.message.cash.v0005.CashTransactionDocument.CashTransaction.CashTransactionBody.DividendPaymentConfirm getDividendPaymentConfirm();
            
            /**
             * True if has "DividendPaymentConfirm" element
             */
            boolean isSetDividendPaymentConfirm();
            
            /**
             * Sets the "DividendPaymentConfirm" element
             */
            void setDividendPaymentConfirm(tr.com.mkk.ksp.cash.message.cash.v0005.CashTransactionDocument.CashTransaction.CashTransactionBody.DividendPaymentConfirm dividendPaymentConfirm);
            
            /**
             * Appends and returns a new empty "DividendPaymentConfirm" element
             */
            tr.com.mkk.ksp.cash.message.cash.v0005.CashTransactionDocument.CashTransaction.CashTransactionBody.DividendPaymentConfirm addNewDividendPaymentConfirm();
            
            /**
             * Unsets the "DividendPaymentConfirm" element
             */
            void unsetDividendPaymentConfirm();
            
            /**
             * Gets the "AllotmentRightMbr" element
             */
            tr.com.mkk.ksp.cash.message.cash.v0005.CashTransactionDocument.CashTransaction.CashTransactionBody.AllotmentRightMbr getAllotmentRightMbr();
            
            /**
             * True if has "AllotmentRightMbr" element
             */
            boolean isSetAllotmentRightMbr();
            
            /**
             * Sets the "AllotmentRightMbr" element
             */
            void setAllotmentRightMbr(tr.com.mkk.ksp.cash.message.cash.v0005.CashTransactionDocument.CashTransaction.CashTransactionBody.AllotmentRightMbr allotmentRightMbr);
            
            /**
             * Appends and returns a new empty "AllotmentRightMbr" element
             */
            tr.com.mkk.ksp.cash.message.cash.v0005.CashTransactionDocument.CashTransaction.CashTransactionBody.AllotmentRightMbr addNewAllotmentRightMbr();
            
            /**
             * Unsets the "AllotmentRightMbr" element
             */
            void unsetAllotmentRightMbr();
            
            /**
             * Gets the "ConfirmAllotmentRightEntry" element
             */
            tr.com.mkk.ksp.cash.message.cash.v0005.CashTransactionDocument.CashTransaction.CashTransactionBody.ConfirmAllotmentRightEntry getConfirmAllotmentRightEntry();
            
            /**
             * True if has "ConfirmAllotmentRightEntry" element
             */
            boolean isSetConfirmAllotmentRightEntry();
            
            /**
             * Sets the "ConfirmAllotmentRightEntry" element
             */
            void setConfirmAllotmentRightEntry(tr.com.mkk.ksp.cash.message.cash.v0005.CashTransactionDocument.CashTransaction.CashTransactionBody.ConfirmAllotmentRightEntry confirmAllotmentRightEntry);
            
            /**
             * Appends and returns a new empty "ConfirmAllotmentRightEntry" element
             */
            tr.com.mkk.ksp.cash.message.cash.v0005.CashTransactionDocument.CashTransaction.CashTransactionBody.ConfirmAllotmentRightEntry addNewConfirmAllotmentRightEntry();
            
            /**
             * Unsets the "ConfirmAllotmentRightEntry" element
             */
            void unsetConfirmAllotmentRightEntry();
            
            /**
             * Gets the "ConfirmMemberUnusedCashEntry" element
             */
            tr.com.mkk.ksp.cash.message.cash.v0005.CashTransactionDocument.CashTransaction.CashTransactionBody.ConfirmMemberUnusedCashEntry getConfirmMemberUnusedCashEntry();
            
            /**
             * True if has "ConfirmMemberUnusedCashEntry" element
             */
            boolean isSetConfirmMemberUnusedCashEntry();
            
            /**
             * Sets the "ConfirmMemberUnusedCashEntry" element
             */
            void setConfirmMemberUnusedCashEntry(tr.com.mkk.ksp.cash.message.cash.v0005.CashTransactionDocument.CashTransaction.CashTransactionBody.ConfirmMemberUnusedCashEntry confirmMemberUnusedCashEntry);
            
            /**
             * Appends and returns a new empty "ConfirmMemberUnusedCashEntry" element
             */
            tr.com.mkk.ksp.cash.message.cash.v0005.CashTransactionDocument.CashTransaction.CashTransactionBody.ConfirmMemberUnusedCashEntry addNewConfirmMemberUnusedCashEntry();
            
            /**
             * Unsets the "ConfirmMemberUnusedCashEntry" element
             */
            void unsetConfirmMemberUnusedCashEntry();
            
            /**
             * Gets the "DVPCashEntry" element
             */
            tr.com.mkk.ksp.cash.message.cash.v0005.CashTransactionDocument.CashTransaction.CashTransactionBody.DVPCashEntry getDVPCashEntry();
            
            /**
             * True if has "DVPCashEntry" element
             */
            boolean isSetDVPCashEntry();
            
            /**
             * Sets the "DVPCashEntry" element
             */
            void setDVPCashEntry(tr.com.mkk.ksp.cash.message.cash.v0005.CashTransactionDocument.CashTransaction.CashTransactionBody.DVPCashEntry dvpCashEntry);
            
            /**
             * Appends and returns a new empty "DVPCashEntry" element
             */
            tr.com.mkk.ksp.cash.message.cash.v0005.CashTransactionDocument.CashTransaction.CashTransactionBody.DVPCashEntry addNewDVPCashEntry();
            
            /**
             * Unsets the "DVPCashEntry" element
             */
            void unsetDVPCashEntry();
            
            /**
             * Gets the "ConfirmRedemptionPayment" element
             */
            tr.com.mkk.ksp.cash.message.cash.v0005.CashTransactionDocument.CashTransaction.CashTransactionBody.ConfirmRedemptionPayment getConfirmRedemptionPayment();
            
            /**
             * True if has "ConfirmRedemptionPayment" element
             */
            boolean isSetConfirmRedemptionPayment();
            
            /**
             * Sets the "ConfirmRedemptionPayment" element
             */
            void setConfirmRedemptionPayment(tr.com.mkk.ksp.cash.message.cash.v0005.CashTransactionDocument.CashTransaction.CashTransactionBody.ConfirmRedemptionPayment confirmRedemptionPayment);
            
            /**
             * Appends and returns a new empty "ConfirmRedemptionPayment" element
             */
            tr.com.mkk.ksp.cash.message.cash.v0005.CashTransactionDocument.CashTransaction.CashTransactionBody.ConfirmRedemptionPayment addNewConfirmRedemptionPayment();
            
            /**
             * Unsets the "ConfirmRedemptionPayment" element
             */
            void unsetConfirmRedemptionPayment();
            
            /**
             * Gets the "RedemptionPaymentDeposit" element
             */
            tr.com.mkk.ksp.cash.message.cash.v0005.CashTransactionDocument.CashTransaction.CashTransactionBody.RedemptionPaymentDeposit getRedemptionPaymentDeposit();
            
            /**
             * True if has "RedemptionPaymentDeposit" element
             */
            boolean isSetRedemptionPaymentDeposit();
            
            /**
             * Sets the "RedemptionPaymentDeposit" element
             */
            void setRedemptionPaymentDeposit(tr.com.mkk.ksp.cash.message.cash.v0005.CashTransactionDocument.CashTransaction.CashTransactionBody.RedemptionPaymentDeposit redemptionPaymentDeposit);
            
            /**
             * Appends and returns a new empty "RedemptionPaymentDeposit" element
             */
            tr.com.mkk.ksp.cash.message.cash.v0005.CashTransactionDocument.CashTransaction.CashTransactionBody.RedemptionPaymentDeposit addNewRedemptionPaymentDeposit();
            
            /**
             * Unsets the "RedemptionPaymentDeposit" element
             */
            void unsetRedemptionPaymentDeposit();
            
            /**
             * Gets the "InformCorrbankAccBalance" element
             */
            tr.com.mkk.ksp.cash.message.cash.v0005.CashTransactionDocument.CashTransaction.CashTransactionBody.InformCorrbankAccBalance getInformCorrbankAccBalance();
            
            /**
             * True if has "InformCorrbankAccBalance" element
             */
            boolean isSetInformCorrbankAccBalance();
            
            /**
             * Sets the "InformCorrbankAccBalance" element
             */
            void setInformCorrbankAccBalance(tr.com.mkk.ksp.cash.message.cash.v0005.CashTransactionDocument.CashTransaction.CashTransactionBody.InformCorrbankAccBalance informCorrbankAccBalance);
            
            /**
             * Appends and returns a new empty "InformCorrbankAccBalance" element
             */
            tr.com.mkk.ksp.cash.message.cash.v0005.CashTransactionDocument.CashTransaction.CashTransactionBody.InformCorrbankAccBalance addNewInformCorrbankAccBalance();
            
            /**
             * Unsets the "InformCorrbankAccBalance" element
             */
            void unsetInformCorrbankAccBalance();
            
            /**
             * Gets the "ConfirmNparRepaymentCashEntry" element
             */
            tr.com.mkk.ksp.cash.message.cash.v0005.CashTransactionDocument.CashTransaction.CashTransactionBody.ConfirmNparRepaymentCashEntry getConfirmNparRepaymentCashEntry();
            
            /**
             * True if has "ConfirmNparRepaymentCashEntry" element
             */
            boolean isSetConfirmNparRepaymentCashEntry();
            
            /**
             * Sets the "ConfirmNparRepaymentCashEntry" element
             */
            void setConfirmNparRepaymentCashEntry(tr.com.mkk.ksp.cash.message.cash.v0005.CashTransactionDocument.CashTransaction.CashTransactionBody.ConfirmNparRepaymentCashEntry confirmNparRepaymentCashEntry);
            
            /**
             * Appends and returns a new empty "ConfirmNparRepaymentCashEntry" element
             */
            tr.com.mkk.ksp.cash.message.cash.v0005.CashTransactionDocument.CashTransaction.CashTransactionBody.ConfirmNparRepaymentCashEntry addNewConfirmNparRepaymentCashEntry();
            
            /**
             * Unsets the "ConfirmNparRepaymentCashEntry" element
             */
            void unsetConfirmNparRepaymentCashEntry();
            
            /**
             * An XML DividendPaymentDeposit(@http://ksp.mkk.com.tr/cash/message/cash/v0_005).
             *
             * This is a complex type.
             */
            public interface DividendPaymentDeposit extends org.apache.xmlbeans.XmlObject
            {
                public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                    org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(DividendPaymentDeposit.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("dividendpaymentdeposit3e8eelemtype");
                
                /**
                 * Gets the "CorrespondentBankCode" element
                 */
                java.lang.String getCorrespondentBankCode();
                
                /**
                 * Gets (as xml) the "CorrespondentBankCode" element
                 */
                tr.com.mkk.ksp.common.message.v0005.EFTBankCode xgetCorrespondentBankCode();
                
                /**
                 * Sets the "CorrespondentBankCode" element
                 */
                void setCorrespondentBankCode(java.lang.String correspondentBankCode);
                
                /**
                 * Sets (as xml) the "CorrespondentBankCode" element
                 */
                void xsetCorrespondentBankCode(tr.com.mkk.ksp.common.message.v0005.EFTBankCode correspondentBankCode);
                
                /**
                 * Gets the "CorrespondentBankBranchCode" element
                 */
                java.lang.String getCorrespondentBankBranchCode();
                
                /**
                 * Gets (as xml) the "CorrespondentBankBranchCode" element
                 */
                tr.com.mkk.ksp.common.message.v0005.EFTBankBranchCode xgetCorrespondentBankBranchCode();
                
                /**
                 * Sets the "CorrespondentBankBranchCode" element
                 */
                void setCorrespondentBankBranchCode(java.lang.String correspondentBankBranchCode);
                
                /**
                 * Sets (as xml) the "CorrespondentBankBranchCode" element
                 */
                void xsetCorrespondentBankBranchCode(tr.com.mkk.ksp.common.message.v0005.EFTBankBranchCode correspondentBankBranchCode);
                
                /**
                 * Gets the "MKKAccountNo" element
                 */
                java.lang.String getMKKAccountNo();
                
                /**
                 * Gets (as xml) the "MKKAccountNo" element
                 */
                tr.com.mkk.ksp.common.message.v0005.EFTAccountNumber xgetMKKAccountNo();
                
                /**
                 * Sets the "MKKAccountNo" element
                 */
                void setMKKAccountNo(java.lang.String mkkAccountNo);
                
                /**
                 * Sets (as xml) the "MKKAccountNo" element
                 */
                void xsetMKKAccountNo(tr.com.mkk.ksp.common.message.v0005.EFTAccountNumber mkkAccountNo);
                
                /**
                 * Gets the "ValueDate" element
                 */
                java.lang.String getValueDate();
                
                /**
                 * Gets (as xml) the "ValueDate" element
                 */
                tr.com.mkk.ksp.common.message.v0005.DateType xgetValueDate();
                
                /**
                 * Sets the "ValueDate" element
                 */
                void setValueDate(java.lang.String valueDate);
                
                /**
                 * Sets (as xml) the "ValueDate" element
                 */
                void xsetValueDate(tr.com.mkk.ksp.common.message.v0005.DateType valueDate);
                
                /**
                 * Gets the "Currency" element
                 */
                java.lang.String getCurrency();
                
                /**
                 * Gets (as xml) the "Currency" element
                 */
                tr.com.mkk.ksp.common.message.v0005.CurrencyCode xgetCurrency();
                
                /**
                 * Sets the "Currency" element
                 */
                void setCurrency(java.lang.String currency);
                
                /**
                 * Sets (as xml) the "Currency" element
                 */
                void xsetCurrency(tr.com.mkk.ksp.common.message.v0005.CurrencyCode currency);
                
                /**
                 * Gets the "Amount" element
                 */
                java.math.BigDecimal getAmount();
                
                /**
                 * Gets (as xml) the "Amount" element
                 */
                tr.com.mkk.ksp.common.message.v0005.TLAmountType xgetAmount();
                
                /**
                 * Sets the "Amount" element
                 */
                void setAmount(java.math.BigDecimal amount);
                
                /**
                 * Sets (as xml) the "Amount" element
                 */
                void xsetAmount(tr.com.mkk.ksp.common.message.v0005.TLAmountType amount);
                
                /**
                 * Gets the "TakasbankFisNo" element
                 */
                java.math.BigDecimal getTakasbankFisNo();
                
                /**
                 * Gets (as xml) the "TakasbankFisNo" element
                 */
                tr.com.mkk.ksp.common.message.v0005.CRINumber xgetTakasbankFisNo();
                
                /**
                 * Sets the "TakasbankFisNo" element
                 */
                void setTakasbankFisNo(java.math.BigDecimal takasbankFisNo);
                
                /**
                 * Sets (as xml) the "TakasbankFisNo" element
                 */
                void xsetTakasbankFisNo(tr.com.mkk.ksp.common.message.v0005.CRINumber takasbankFisNo);
                
                /**
                 * Gets the "TakasbankFisTarihi" element
                 */
                java.lang.String getTakasbankFisTarihi();
                
                /**
                 * Gets (as xml) the "TakasbankFisTarihi" element
                 */
                tr.com.mkk.ksp.common.message.v0005.DateType xgetTakasbankFisTarihi();
                
                /**
                 * Sets the "TakasbankFisTarihi" element
                 */
                void setTakasbankFisTarihi(java.lang.String takasbankFisTarihi);
                
                /**
                 * Sets (as xml) the "TakasbankFisTarihi" element
                 */
                void xsetTakasbankFisTarihi(tr.com.mkk.ksp.common.message.v0005.DateType takasbankFisTarihi);
                
                /**
                 * Gets the "SenderBankCode" element
                 */
                java.lang.String getSenderBankCode();
                
                /**
                 * Gets (as xml) the "SenderBankCode" element
                 */
                tr.com.mkk.ksp.common.message.v0005.EFTBankCode xgetSenderBankCode();
                
                /**
                 * Sets the "SenderBankCode" element
                 */
                void setSenderBankCode(java.lang.String senderBankCode);
                
                /**
                 * Sets (as xml) the "SenderBankCode" element
                 */
                void xsetSenderBankCode(tr.com.mkk.ksp.common.message.v0005.EFTBankCode senderBankCode);
                
                /**
                 * Gets the "SenderBankBranchCode" element
                 */
                java.lang.String getSenderBankBranchCode();
                
                /**
                 * Gets (as xml) the "SenderBankBranchCode" element
                 */
                tr.com.mkk.ksp.common.message.v0005.EFTBankBranchCode xgetSenderBankBranchCode();
                
                /**
                 * Sets the "SenderBankBranchCode" element
                 */
                void setSenderBankBranchCode(java.lang.String senderBankBranchCode);
                
                /**
                 * Sets (as xml) the "SenderBankBranchCode" element
                 */
                void xsetSenderBankBranchCode(tr.com.mkk.ksp.common.message.v0005.EFTBankBranchCode senderBankBranchCode);
                
                /**
                 * Gets the "EFTInquiryNo" element
                 */
                java.math.BigDecimal getEFTInquiryNo();
                
                /**
                 * Gets (as xml) the "EFTInquiryNo" element
                 */
                tr.com.mkk.ksp.common.message.v0005.CRINumber xgetEFTInquiryNo();
                
                /**
                 * True if has "EFTInquiryNo" element
                 */
                boolean isSetEFTInquiryNo();
                
                /**
                 * Sets the "EFTInquiryNo" element
                 */
                void setEFTInquiryNo(java.math.BigDecimal eftInquiryNo);
                
                /**
                 * Sets (as xml) the "EFTInquiryNo" element
                 */
                void xsetEFTInquiryNo(tr.com.mkk.ksp.common.message.v0005.CRINumber eftInquiryNo);
                
                /**
                 * Unsets the "EFTInquiryNo" element
                 */
                void unsetEFTInquiryNo();
                
                /**
                 * Gets the "EFTExplanation" element
                 */
                java.lang.String getEFTExplanation();
                
                /**
                 * Gets (as xml) the "EFTExplanation" element
                 */
                tr.com.mkk.ksp.common.message.v0005.EFTDescriptionType xgetEFTExplanation();
                
                /**
                 * Sets the "EFTExplanation" element
                 */
                void setEFTExplanation(java.lang.String eftExplanation);
                
                /**
                 * Sets (as xml) the "EFTExplanation" element
                 */
                void xsetEFTExplanation(tr.com.mkk.ksp.common.message.v0005.EFTDescriptionType eftExplanation);
                
                /**
                 * A factory class with static methods for creating instances
                 * of this type.
                 */
                
                public static final class Factory
                {
                    public static tr.com.mkk.ksp.cash.message.cash.v0005.CashTransactionDocument.CashTransaction.CashTransactionBody.DividendPaymentDeposit newInstance() {
                      return (tr.com.mkk.ksp.cash.message.cash.v0005.CashTransactionDocument.CashTransaction.CashTransactionBody.DividendPaymentDeposit) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                    
                    public static tr.com.mkk.ksp.cash.message.cash.v0005.CashTransactionDocument.CashTransaction.CashTransactionBody.DividendPaymentDeposit newInstance(org.apache.xmlbeans.XmlOptions options) {
                      return (tr.com.mkk.ksp.cash.message.cash.v0005.CashTransactionDocument.CashTransaction.CashTransactionBody.DividendPaymentDeposit) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                    
                    private Factory() { } // No instance of this class allowed
                }
            }
            
            /**
             * An XML DividendPaymentConfirm(@http://ksp.mkk.com.tr/cash/message/cash/v0_005).
             *
             * This is a complex type.
             */
            public interface DividendPaymentConfirm extends org.apache.xmlbeans.XmlObject
            {
                public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                    org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(DividendPaymentConfirm.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("dividendpaymentconfirm8cacelemtype");
                
                /**
                 * Gets the "MKKPaymentRefNo" element
                 */
                java.math.BigDecimal getMKKPaymentRefNo();
                
                /**
                 * Gets (as xml) the "MKKPaymentRefNo" element
                 */
                tr.com.mkk.ksp.common.message.v0005.CRINumber xgetMKKPaymentRefNo();
                
                /**
                 * Sets the "MKKPaymentRefNo" element
                 */
                void setMKKPaymentRefNo(java.math.BigDecimal mkkPaymentRefNo);
                
                /**
                 * Sets (as xml) the "MKKPaymentRefNo" element
                 */
                void xsetMKKPaymentRefNo(tr.com.mkk.ksp.common.message.v0005.CRINumber mkkPaymentRefNo);
                
                /**
                 * Gets the "TakasbankFisNo" element
                 */
                java.math.BigDecimal getTakasbankFisNo();
                
                /**
                 * Gets (as xml) the "TakasbankFisNo" element
                 */
                tr.com.mkk.ksp.common.message.v0005.CRINumber xgetTakasbankFisNo();
                
                /**
                 * Sets the "TakasbankFisNo" element
                 */
                void setTakasbankFisNo(java.math.BigDecimal takasbankFisNo);
                
                /**
                 * Sets (as xml) the "TakasbankFisNo" element
                 */
                void xsetTakasbankFisNo(tr.com.mkk.ksp.common.message.v0005.CRINumber takasbankFisNo);
                
                /**
                 * Gets the "TakasbankFisTarihi" element
                 */
                java.lang.String getTakasbankFisTarihi();
                
                /**
                 * Gets (as xml) the "TakasbankFisTarihi" element
                 */
                tr.com.mkk.ksp.common.message.v0005.DateType xgetTakasbankFisTarihi();
                
                /**
                 * Sets the "TakasbankFisTarihi" element
                 */
                void setTakasbankFisTarihi(java.lang.String takasbankFisTarihi);
                
                /**
                 * Sets (as xml) the "TakasbankFisTarihi" element
                 */
                void xsetTakasbankFisTarihi(tr.com.mkk.ksp.common.message.v0005.DateType takasbankFisTarihi);
                
                /**
                 * Gets the "HataKodu" element
                 */
                java.lang.String getHataKodu();
                
                /**
                 * Gets (as xml) the "HataKodu" element
                 */
                tr.com.mkk.ksp.common.message.v0005.ErrorCode xgetHataKodu();
                
                /**
                 * Sets the "HataKodu" element
                 */
                void setHataKodu(java.lang.String hataKodu);
                
                /**
                 * Sets (as xml) the "HataKodu" element
                 */
                void xsetHataKodu(tr.com.mkk.ksp.common.message.v0005.ErrorCode hataKodu);
                
                /**
                 * A factory class with static methods for creating instances
                 * of this type.
                 */
                
                public static final class Factory
                {
                    public static tr.com.mkk.ksp.cash.message.cash.v0005.CashTransactionDocument.CashTransaction.CashTransactionBody.DividendPaymentConfirm newInstance() {
                      return (tr.com.mkk.ksp.cash.message.cash.v0005.CashTransactionDocument.CashTransaction.CashTransactionBody.DividendPaymentConfirm) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                    
                    public static tr.com.mkk.ksp.cash.message.cash.v0005.CashTransactionDocument.CashTransaction.CashTransactionBody.DividendPaymentConfirm newInstance(org.apache.xmlbeans.XmlOptions options) {
                      return (tr.com.mkk.ksp.cash.message.cash.v0005.CashTransactionDocument.CashTransaction.CashTransactionBody.DividendPaymentConfirm) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                    
                    private Factory() { } // No instance of this class allowed
                }
            }
            
            /**
             * An XML AllotmentRightMbr(@http://ksp.mkk.com.tr/cash/message/cash/v0_005).
             *
             * This is a complex type.
             */
            public interface AllotmentRightMbr extends org.apache.xmlbeans.XmlObject
            {
                public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                    org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(AllotmentRightMbr.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("allotmentrightmbr0ac0elemtype");
                
                /**
                 * Gets the "CorrespondentBankCode" element
                 */
                java.lang.String getCorrespondentBankCode();
                
                /**
                 * Gets (as xml) the "CorrespondentBankCode" element
                 */
                tr.com.mkk.ksp.common.message.v0005.EFTBankCode xgetCorrespondentBankCode();
                
                /**
                 * Sets the "CorrespondentBankCode" element
                 */
                void setCorrespondentBankCode(java.lang.String correspondentBankCode);
                
                /**
                 * Sets (as xml) the "CorrespondentBankCode" element
                 */
                void xsetCorrespondentBankCode(tr.com.mkk.ksp.common.message.v0005.EFTBankCode correspondentBankCode);
                
                /**
                 * Gets the "CorrespondentBankBranchCode" element
                 */
                java.lang.String getCorrespondentBankBranchCode();
                
                /**
                 * Gets (as xml) the "CorrespondentBankBranchCode" element
                 */
                tr.com.mkk.ksp.common.message.v0005.EFTBankBranchCode xgetCorrespondentBankBranchCode();
                
                /**
                 * Sets the "CorrespondentBankBranchCode" element
                 */
                void setCorrespondentBankBranchCode(java.lang.String correspondentBankBranchCode);
                
                /**
                 * Sets (as xml) the "CorrespondentBankBranchCode" element
                 */
                void xsetCorrespondentBankBranchCode(tr.com.mkk.ksp.common.message.v0005.EFTBankBranchCode correspondentBankBranchCode);
                
                /**
                 * Gets the "MKKAccountNo" element
                 */
                java.lang.String getMKKAccountNo();
                
                /**
                 * Gets (as xml) the "MKKAccountNo" element
                 */
                tr.com.mkk.ksp.common.message.v0005.EFTAccountNumber xgetMKKAccountNo();
                
                /**
                 * Sets the "MKKAccountNo" element
                 */
                void setMKKAccountNo(java.lang.String mkkAccountNo);
                
                /**
                 * Sets (as xml) the "MKKAccountNo" element
                 */
                void xsetMKKAccountNo(tr.com.mkk.ksp.common.message.v0005.EFTAccountNumber mkkAccountNo);
                
                /**
                 * Gets the "InstCode" element
                 */
                java.lang.String getInstCode();
                
                /**
                 * Gets (as xml) the "InstCode" element
                 */
                tr.com.mkk.ksp.common.message.v0005.MemberCode xgetInstCode();
                
                /**
                 * Sets the "InstCode" element
                 */
                void setInstCode(java.lang.String instCode);
                
                /**
                 * Sets (as xml) the "InstCode" element
                 */
                void xsetInstCode(tr.com.mkk.ksp.common.message.v0005.MemberCode instCode);
                
                /**
                 * Gets the "ValueDate" element
                 */
                java.lang.String getValueDate();
                
                /**
                 * Gets (as xml) the "ValueDate" element
                 */
                tr.com.mkk.ksp.common.message.v0005.DateType xgetValueDate();
                
                /**
                 * Sets the "ValueDate" element
                 */
                void setValueDate(java.lang.String valueDate);
                
                /**
                 * Sets (as xml) the "ValueDate" element
                 */
                void xsetValueDate(tr.com.mkk.ksp.common.message.v0005.DateType valueDate);
                
                /**
                 * Gets the "Currency" element
                 */
                java.lang.String getCurrency();
                
                /**
                 * Gets (as xml) the "Currency" element
                 */
                tr.com.mkk.ksp.common.message.v0005.CurrencyCode xgetCurrency();
                
                /**
                 * Sets the "Currency" element
                 */
                void setCurrency(java.lang.String currency);
                
                /**
                 * Sets (as xml) the "Currency" element
                 */
                void xsetCurrency(tr.com.mkk.ksp.common.message.v0005.CurrencyCode currency);
                
                /**
                 * Gets the "Amount" element
                 */
                java.math.BigDecimal getAmount();
                
                /**
                 * Gets (as xml) the "Amount" element
                 */
                tr.com.mkk.ksp.common.message.v0005.TLAmountType xgetAmount();
                
                /**
                 * Sets the "Amount" element
                 */
                void setAmount(java.math.BigDecimal amount);
                
                /**
                 * Sets (as xml) the "Amount" element
                 */
                void xsetAmount(tr.com.mkk.ksp.common.message.v0005.TLAmountType amount);
                
                /**
                 * Gets the "TakasbankFisNo" element
                 */
                java.math.BigDecimal getTakasbankFisNo();
                
                /**
                 * Gets (as xml) the "TakasbankFisNo" element
                 */
                tr.com.mkk.ksp.common.message.v0005.CRINumber xgetTakasbankFisNo();
                
                /**
                 * Sets the "TakasbankFisNo" element
                 */
                void setTakasbankFisNo(java.math.BigDecimal takasbankFisNo);
                
                /**
                 * Sets (as xml) the "TakasbankFisNo" element
                 */
                void xsetTakasbankFisNo(tr.com.mkk.ksp.common.message.v0005.CRINumber takasbankFisNo);
                
                /**
                 * Gets the "TakasbankFisTarihi" element
                 */
                java.lang.String getTakasbankFisTarihi();
                
                /**
                 * Gets (as xml) the "TakasbankFisTarihi" element
                 */
                tr.com.mkk.ksp.common.message.v0005.DateType xgetTakasbankFisTarihi();
                
                /**
                 * Sets the "TakasbankFisTarihi" element
                 */
                void setTakasbankFisTarihi(java.lang.String takasbankFisTarihi);
                
                /**
                 * Sets (as xml) the "TakasbankFisTarihi" element
                 */
                void xsetTakasbankFisTarihi(tr.com.mkk.ksp.common.message.v0005.DateType takasbankFisTarihi);
                
                /**
                 * A factory class with static methods for creating instances
                 * of this type.
                 */
                
                public static final class Factory
                {
                    public static tr.com.mkk.ksp.cash.message.cash.v0005.CashTransactionDocument.CashTransaction.CashTransactionBody.AllotmentRightMbr newInstance() {
                      return (tr.com.mkk.ksp.cash.message.cash.v0005.CashTransactionDocument.CashTransaction.CashTransactionBody.AllotmentRightMbr) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                    
                    public static tr.com.mkk.ksp.cash.message.cash.v0005.CashTransactionDocument.CashTransaction.CashTransactionBody.AllotmentRightMbr newInstance(org.apache.xmlbeans.XmlOptions options) {
                      return (tr.com.mkk.ksp.cash.message.cash.v0005.CashTransactionDocument.CashTransaction.CashTransactionBody.AllotmentRightMbr) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                    
                    private Factory() { } // No instance of this class allowed
                }
            }
            
            /**
             * An XML ConfirmAllotmentRightEntry(@http://ksp.mkk.com.tr/cash/message/cash/v0_005).
             *
             * This is a complex type.
             */
            public interface ConfirmAllotmentRightEntry extends org.apache.xmlbeans.XmlObject
            {
                public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                    org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(ConfirmAllotmentRightEntry.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("confirmallotmentrightentry05dbelemtype");
                
                /**
                 * Gets the "MKKPaymentRefNo" element
                 */
                java.math.BigDecimal getMKKPaymentRefNo();
                
                /**
                 * Gets (as xml) the "MKKPaymentRefNo" element
                 */
                tr.com.mkk.ksp.common.message.v0005.CRINumber xgetMKKPaymentRefNo();
                
                /**
                 * Sets the "MKKPaymentRefNo" element
                 */
                void setMKKPaymentRefNo(java.math.BigDecimal mkkPaymentRefNo);
                
                /**
                 * Sets (as xml) the "MKKPaymentRefNo" element
                 */
                void xsetMKKPaymentRefNo(tr.com.mkk.ksp.common.message.v0005.CRINumber mkkPaymentRefNo);
                
                /**
                 * Gets the "TakasbankFisNo" element
                 */
                java.math.BigDecimal getTakasbankFisNo();
                
                /**
                 * Gets (as xml) the "TakasbankFisNo" element
                 */
                tr.com.mkk.ksp.common.message.v0005.CRINumber xgetTakasbankFisNo();
                
                /**
                 * Sets the "TakasbankFisNo" element
                 */
                void setTakasbankFisNo(java.math.BigDecimal takasbankFisNo);
                
                /**
                 * Sets (as xml) the "TakasbankFisNo" element
                 */
                void xsetTakasbankFisNo(tr.com.mkk.ksp.common.message.v0005.CRINumber takasbankFisNo);
                
                /**
                 * Gets the "TakasbankFisTarihi" element
                 */
                java.lang.String getTakasbankFisTarihi();
                
                /**
                 * Gets (as xml) the "TakasbankFisTarihi" element
                 */
                tr.com.mkk.ksp.common.message.v0005.DateType xgetTakasbankFisTarihi();
                
                /**
                 * Sets the "TakasbankFisTarihi" element
                 */
                void setTakasbankFisTarihi(java.lang.String takasbankFisTarihi);
                
                /**
                 * Sets (as xml) the "TakasbankFisTarihi" element
                 */
                void xsetTakasbankFisTarihi(tr.com.mkk.ksp.common.message.v0005.DateType takasbankFisTarihi);
                
                /**
                 * Gets the "HataKodu" element
                 */
                java.lang.String getHataKodu();
                
                /**
                 * Gets (as xml) the "HataKodu" element
                 */
                tr.com.mkk.ksp.common.message.v0005.ErrorCode xgetHataKodu();
                
                /**
                 * Sets the "HataKodu" element
                 */
                void setHataKodu(java.lang.String hataKodu);
                
                /**
                 * Sets (as xml) the "HataKodu" element
                 */
                void xsetHataKodu(tr.com.mkk.ksp.common.message.v0005.ErrorCode hataKodu);
                
                /**
                 * A factory class with static methods for creating instances
                 * of this type.
                 */
                
                public static final class Factory
                {
                    public static tr.com.mkk.ksp.cash.message.cash.v0005.CashTransactionDocument.CashTransaction.CashTransactionBody.ConfirmAllotmentRightEntry newInstance() {
                      return (tr.com.mkk.ksp.cash.message.cash.v0005.CashTransactionDocument.CashTransaction.CashTransactionBody.ConfirmAllotmentRightEntry) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                    
                    public static tr.com.mkk.ksp.cash.message.cash.v0005.CashTransactionDocument.CashTransaction.CashTransactionBody.ConfirmAllotmentRightEntry newInstance(org.apache.xmlbeans.XmlOptions options) {
                      return (tr.com.mkk.ksp.cash.message.cash.v0005.CashTransactionDocument.CashTransaction.CashTransactionBody.ConfirmAllotmentRightEntry) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                    
                    private Factory() { } // No instance of this class allowed
                }
            }
            
            /**
             * An XML ConfirmMemberUnusedCashEntry(@http://ksp.mkk.com.tr/cash/message/cash/v0_005).
             *
             * This is a complex type.
             */
            public interface ConfirmMemberUnusedCashEntry extends org.apache.xmlbeans.XmlObject
            {
                public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                    org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(ConfirmMemberUnusedCashEntry.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("confirmmemberunusedcashentry7e26elemtype");
                
                /**
                 * Gets the "MKKPaymentRefNo" element
                 */
                java.math.BigDecimal getMKKPaymentRefNo();
                
                /**
                 * Gets (as xml) the "MKKPaymentRefNo" element
                 */
                tr.com.mkk.ksp.common.message.v0005.CRINumber xgetMKKPaymentRefNo();
                
                /**
                 * Sets the "MKKPaymentRefNo" element
                 */
                void setMKKPaymentRefNo(java.math.BigDecimal mkkPaymentRefNo);
                
                /**
                 * Sets (as xml) the "MKKPaymentRefNo" element
                 */
                void xsetMKKPaymentRefNo(tr.com.mkk.ksp.common.message.v0005.CRINumber mkkPaymentRefNo);
                
                /**
                 * Gets the "TakasbankFisNo" element
                 */
                java.math.BigDecimal getTakasbankFisNo();
                
                /**
                 * Gets (as xml) the "TakasbankFisNo" element
                 */
                tr.com.mkk.ksp.common.message.v0005.CRINumber xgetTakasbankFisNo();
                
                /**
                 * Sets the "TakasbankFisNo" element
                 */
                void setTakasbankFisNo(java.math.BigDecimal takasbankFisNo);
                
                /**
                 * Sets (as xml) the "TakasbankFisNo" element
                 */
                void xsetTakasbankFisNo(tr.com.mkk.ksp.common.message.v0005.CRINumber takasbankFisNo);
                
                /**
                 * Gets the "TakasbankFisTarihi" element
                 */
                java.lang.String getTakasbankFisTarihi();
                
                /**
                 * Gets (as xml) the "TakasbankFisTarihi" element
                 */
                tr.com.mkk.ksp.common.message.v0005.DateType xgetTakasbankFisTarihi();
                
                /**
                 * Sets the "TakasbankFisTarihi" element
                 */
                void setTakasbankFisTarihi(java.lang.String takasbankFisTarihi);
                
                /**
                 * Sets (as xml) the "TakasbankFisTarihi" element
                 */
                void xsetTakasbankFisTarihi(tr.com.mkk.ksp.common.message.v0005.DateType takasbankFisTarihi);
                
                /**
                 * Gets the "HataKodu" element
                 */
                java.lang.String getHataKodu();
                
                /**
                 * Gets (as xml) the "HataKodu" element
                 */
                tr.com.mkk.ksp.common.message.v0005.ErrorCode xgetHataKodu();
                
                /**
                 * Sets the "HataKodu" element
                 */
                void setHataKodu(java.lang.String hataKodu);
                
                /**
                 * Sets (as xml) the "HataKodu" element
                 */
                void xsetHataKodu(tr.com.mkk.ksp.common.message.v0005.ErrorCode hataKodu);
                
                /**
                 * A factory class with static methods for creating instances
                 * of this type.
                 */
                
                public static final class Factory
                {
                    public static tr.com.mkk.ksp.cash.message.cash.v0005.CashTransactionDocument.CashTransaction.CashTransactionBody.ConfirmMemberUnusedCashEntry newInstance() {
                      return (tr.com.mkk.ksp.cash.message.cash.v0005.CashTransactionDocument.CashTransaction.CashTransactionBody.ConfirmMemberUnusedCashEntry) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                    
                    public static tr.com.mkk.ksp.cash.message.cash.v0005.CashTransactionDocument.CashTransaction.CashTransactionBody.ConfirmMemberUnusedCashEntry newInstance(org.apache.xmlbeans.XmlOptions options) {
                      return (tr.com.mkk.ksp.cash.message.cash.v0005.CashTransactionDocument.CashTransaction.CashTransactionBody.ConfirmMemberUnusedCashEntry) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                    
                    private Factory() { } // No instance of this class allowed
                }
            }
            
            /**
             * An XML DVPCashEntry(@http://ksp.mkk.com.tr/cash/message/cash/v0_005).
             *
             * This is a complex type.
             */
            public interface DVPCashEntry extends org.apache.xmlbeans.XmlObject
            {
                public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                    org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(DVPCashEntry.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("dvpcashentry3cd4elemtype");
                
                /**
                 * Gets the "ValueDate" element
                 */
                java.lang.String getValueDate();
                
                /**
                 * Gets (as xml) the "ValueDate" element
                 */
                tr.com.mkk.ksp.common.message.v0005.DateType xgetValueDate();
                
                /**
                 * Sets the "ValueDate" element
                 */
                void setValueDate(java.lang.String valueDate);
                
                /**
                 * Sets (as xml) the "ValueDate" element
                 */
                void xsetValueDate(tr.com.mkk.ksp.common.message.v0005.DateType valueDate);
                
                /**
                 * Gets the "DVPContractNo" element
                 */
                java.math.BigInteger getDVPContractNo();
                
                /**
                 * Gets (as xml) the "DVPContractNo" element
                 */
                tr.com.mkk.ksp.common.message.v0005.DVPContractNumber xgetDVPContractNo();
                
                /**
                 * Sets the "DVPContractNo" element
                 */
                void setDVPContractNo(java.math.BigInteger dvpContractNo);
                
                /**
                 * Sets (as xml) the "DVPContractNo" element
                 */
                void xsetDVPContractNo(tr.com.mkk.ksp.common.message.v0005.DVPContractNumber dvpContractNo);
                
                /**
                 * Gets the "RcvInstCode" element
                 */
                java.lang.String getRcvInstCode();
                
                /**
                 * Gets (as xml) the "RcvInstCode" element
                 */
                tr.com.mkk.ksp.common.message.v0005.MemberCode xgetRcvInstCode();
                
                /**
                 * Sets the "RcvInstCode" element
                 */
                void setRcvInstCode(java.lang.String rcvInstCode);
                
                /**
                 * Sets (as xml) the "RcvInstCode" element
                 */
                void xsetRcvInstCode(tr.com.mkk.ksp.common.message.v0005.MemberCode rcvInstCode);
                
                /**
                 * Gets the "CurrencyCode" element
                 */
                java.lang.String getCurrencyCode();
                
                /**
                 * Gets (as xml) the "CurrencyCode" element
                 */
                tr.com.mkk.ksp.common.message.v0005.CurrencyCode xgetCurrencyCode();
                
                /**
                 * Sets the "CurrencyCode" element
                 */
                void setCurrencyCode(java.lang.String currencyCode);
                
                /**
                 * Sets (as xml) the "CurrencyCode" element
                 */
                void xsetCurrencyCode(tr.com.mkk.ksp.common.message.v0005.CurrencyCode currencyCode);
                
                /**
                 * Gets the "Amount" element
                 */
                java.math.BigDecimal getAmount();
                
                /**
                 * Gets (as xml) the "Amount" element
                 */
                tr.com.mkk.ksp.common.message.v0005.TLAmountType xgetAmount();
                
                /**
                 * Sets the "Amount" element
                 */
                void setAmount(java.math.BigDecimal amount);
                
                /**
                 * Sets (as xml) the "Amount" element
                 */
                void xsetAmount(tr.com.mkk.ksp.common.message.v0005.TLAmountType amount);
                
                /**
                 * Gets the "TransferDate" element
                 */
                java.lang.String getTransferDate();
                
                /**
                 * Gets (as xml) the "TransferDate" element
                 */
                tr.com.mkk.ksp.common.message.v0005.DateType xgetTransferDate();
                
                /**
                 * Sets the "TransferDate" element
                 */
                void setTransferDate(java.lang.String transferDate);
                
                /**
                 * Sets (as xml) the "TransferDate" element
                 */
                void xsetTransferDate(tr.com.mkk.ksp.common.message.v0005.DateType transferDate);
                
                /**
                 * Gets the "TransferTime" element
                 */
                java.lang.String getTransferTime();
                
                /**
                 * Gets (as xml) the "TransferTime" element
                 */
                tr.com.mkk.ksp.common.message.v0005.DateTimeType xgetTransferTime();
                
                /**
                 * Sets the "TransferTime" element
                 */
                void setTransferTime(java.lang.String transferTime);
                
                /**
                 * Sets (as xml) the "TransferTime" element
                 */
                void xsetTransferTime(tr.com.mkk.ksp.common.message.v0005.DateTimeType transferTime);
                
                /**
                 * Gets the "InstRefNo" element
                 */
                java.lang.String getInstRefNo();
                
                /**
                 * Gets (as xml) the "InstRefNo" element
                 */
                tr.com.mkk.ksp.common.message.v0005.MessageReference xgetInstRefNo();
                
                /**
                 * Sets the "InstRefNo" element
                 */
                void setInstRefNo(java.lang.String instRefNo);
                
                /**
                 * Sets (as xml) the "InstRefNo" element
                 */
                void xsetInstRefNo(tr.com.mkk.ksp.common.message.v0005.MessageReference instRefNo);
                
                /**
                 * Gets the "OperationType" element
                 */
                org.apache.xmlbeans.XmlObject getOperationType();
                
                /**
                 * Sets the "OperationType" element
                 */
                void setOperationType(org.apache.xmlbeans.XmlObject operationType);
                
                /**
                 * Appends and returns a new empty "OperationType" element
                 */
                org.apache.xmlbeans.XmlObject addNewOperationType();
                
                /**
                 * Gets the "ReasonCode" element
                 */
                org.apache.xmlbeans.XmlObject getReasonCode();
                
                /**
                 * Sets the "ReasonCode" element
                 */
                void setReasonCode(org.apache.xmlbeans.XmlObject reasonCode);
                
                /**
                 * Appends and returns a new empty "ReasonCode" element
                 */
                org.apache.xmlbeans.XmlObject addNewReasonCode();
                
                /**
                 * A factory class with static methods for creating instances
                 * of this type.
                 */
                
                public static final class Factory
                {
                    public static tr.com.mkk.ksp.cash.message.cash.v0005.CashTransactionDocument.CashTransaction.CashTransactionBody.DVPCashEntry newInstance() {
                      return (tr.com.mkk.ksp.cash.message.cash.v0005.CashTransactionDocument.CashTransaction.CashTransactionBody.DVPCashEntry) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                    
                    public static tr.com.mkk.ksp.cash.message.cash.v0005.CashTransactionDocument.CashTransaction.CashTransactionBody.DVPCashEntry newInstance(org.apache.xmlbeans.XmlOptions options) {
                      return (tr.com.mkk.ksp.cash.message.cash.v0005.CashTransactionDocument.CashTransaction.CashTransactionBody.DVPCashEntry) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                    
                    private Factory() { } // No instance of this class allowed
                }
            }
            
            /**
             * An XML ConfirmRedemptionPayment(@http://ksp.mkk.com.tr/cash/message/cash/v0_005).
             *
             * This is a complex type.
             */
            public interface ConfirmRedemptionPayment extends org.apache.xmlbeans.XmlObject
            {
                public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                    org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(ConfirmRedemptionPayment.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("confirmredemptionpayment4c1aelemtype");
                
                /**
                 * Gets the "MKKPaymentRefNo" element
                 */
                java.math.BigDecimal getMKKPaymentRefNo();
                
                /**
                 * Gets (as xml) the "MKKPaymentRefNo" element
                 */
                tr.com.mkk.ksp.common.message.v0005.CRINumber xgetMKKPaymentRefNo();
                
                /**
                 * Sets the "MKKPaymentRefNo" element
                 */
                void setMKKPaymentRefNo(java.math.BigDecimal mkkPaymentRefNo);
                
                /**
                 * Sets (as xml) the "MKKPaymentRefNo" element
                 */
                void xsetMKKPaymentRefNo(tr.com.mkk.ksp.common.message.v0005.CRINumber mkkPaymentRefNo);
                
                /**
                 * Gets the "TakasbankFisNo" element
                 */
                java.math.BigDecimal getTakasbankFisNo();
                
                /**
                 * Gets (as xml) the "TakasbankFisNo" element
                 */
                tr.com.mkk.ksp.common.message.v0005.CRINumber xgetTakasbankFisNo();
                
                /**
                 * Sets the "TakasbankFisNo" element
                 */
                void setTakasbankFisNo(java.math.BigDecimal takasbankFisNo);
                
                /**
                 * Sets (as xml) the "TakasbankFisNo" element
                 */
                void xsetTakasbankFisNo(tr.com.mkk.ksp.common.message.v0005.CRINumber takasbankFisNo);
                
                /**
                 * Gets the "TakasbankFisTarihi" element
                 */
                java.lang.String getTakasbankFisTarihi();
                
                /**
                 * Gets (as xml) the "TakasbankFisTarihi" element
                 */
                tr.com.mkk.ksp.common.message.v0005.DateType xgetTakasbankFisTarihi();
                
                /**
                 * Sets the "TakasbankFisTarihi" element
                 */
                void setTakasbankFisTarihi(java.lang.String takasbankFisTarihi);
                
                /**
                 * Sets (as xml) the "TakasbankFisTarihi" element
                 */
                void xsetTakasbankFisTarihi(tr.com.mkk.ksp.common.message.v0005.DateType takasbankFisTarihi);
                
                /**
                 * Gets the "HataKodu" element
                 */
                java.lang.String getHataKodu();
                
                /**
                 * Gets (as xml) the "HataKodu" element
                 */
                tr.com.mkk.ksp.common.message.v0005.ErrorCode xgetHataKodu();
                
                /**
                 * Sets the "HataKodu" element
                 */
                void setHataKodu(java.lang.String hataKodu);
                
                /**
                 * Sets (as xml) the "HataKodu" element
                 */
                void xsetHataKodu(tr.com.mkk.ksp.common.message.v0005.ErrorCode hataKodu);
                
                /**
                 * A factory class with static methods for creating instances
                 * of this type.
                 */
                
                public static final class Factory
                {
                    public static tr.com.mkk.ksp.cash.message.cash.v0005.CashTransactionDocument.CashTransaction.CashTransactionBody.ConfirmRedemptionPayment newInstance() {
                      return (tr.com.mkk.ksp.cash.message.cash.v0005.CashTransactionDocument.CashTransaction.CashTransactionBody.ConfirmRedemptionPayment) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                    
                    public static tr.com.mkk.ksp.cash.message.cash.v0005.CashTransactionDocument.CashTransaction.CashTransactionBody.ConfirmRedemptionPayment newInstance(org.apache.xmlbeans.XmlOptions options) {
                      return (tr.com.mkk.ksp.cash.message.cash.v0005.CashTransactionDocument.CashTransaction.CashTransactionBody.ConfirmRedemptionPayment) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                    
                    private Factory() { } // No instance of this class allowed
                }
            }
            
            /**
             * An XML RedemptionPaymentDeposit(@http://ksp.mkk.com.tr/cash/message/cash/v0_005).
             *
             * This is a complex type.
             */
            public interface RedemptionPaymentDeposit extends org.apache.xmlbeans.XmlObject
            {
                public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                    org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(RedemptionPaymentDeposit.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("redemptionpaymentdepositbed2elemtype");
                
                /**
                 * Gets the "CorrespondentBankCode" element
                 */
                java.lang.String getCorrespondentBankCode();
                
                /**
                 * Gets (as xml) the "CorrespondentBankCode" element
                 */
                tr.com.mkk.ksp.common.message.v0005.EFTBankCode xgetCorrespondentBankCode();
                
                /**
                 * Sets the "CorrespondentBankCode" element
                 */
                void setCorrespondentBankCode(java.lang.String correspondentBankCode);
                
                /**
                 * Sets (as xml) the "CorrespondentBankCode" element
                 */
                void xsetCorrespondentBankCode(tr.com.mkk.ksp.common.message.v0005.EFTBankCode correspondentBankCode);
                
                /**
                 * Gets the "CorrespondentBankBranchCode" element
                 */
                java.lang.String getCorrespondentBankBranchCode();
                
                /**
                 * Gets (as xml) the "CorrespondentBankBranchCode" element
                 */
                tr.com.mkk.ksp.common.message.v0005.EFTBankBranchCode xgetCorrespondentBankBranchCode();
                
                /**
                 * Sets the "CorrespondentBankBranchCode" element
                 */
                void setCorrespondentBankBranchCode(java.lang.String correspondentBankBranchCode);
                
                /**
                 * Sets (as xml) the "CorrespondentBankBranchCode" element
                 */
                void xsetCorrespondentBankBranchCode(tr.com.mkk.ksp.common.message.v0005.EFTBankBranchCode correspondentBankBranchCode);
                
                /**
                 * Gets the "MKKAccountNo" element
                 */
                java.lang.String getMKKAccountNo();
                
                /**
                 * Gets (as xml) the "MKKAccountNo" element
                 */
                tr.com.mkk.ksp.common.message.v0005.EFTAccountNumber xgetMKKAccountNo();
                
                /**
                 * Sets the "MKKAccountNo" element
                 */
                void setMKKAccountNo(java.lang.String mkkAccountNo);
                
                /**
                 * Sets (as xml) the "MKKAccountNo" element
                 */
                void xsetMKKAccountNo(tr.com.mkk.ksp.common.message.v0005.EFTAccountNumber mkkAccountNo);
                
                /**
                 * Gets the "ValueDate" element
                 */
                java.lang.String getValueDate();
                
                /**
                 * Gets (as xml) the "ValueDate" element
                 */
                tr.com.mkk.ksp.common.message.v0005.DateType xgetValueDate();
                
                /**
                 * Sets the "ValueDate" element
                 */
                void setValueDate(java.lang.String valueDate);
                
                /**
                 * Sets (as xml) the "ValueDate" element
                 */
                void xsetValueDate(tr.com.mkk.ksp.common.message.v0005.DateType valueDate);
                
                /**
                 * Gets the "ISIN" element
                 */
                java.lang.String getISIN();
                
                /**
                 * Gets (as xml) the "ISIN" element
                 */
                tr.com.mkk.ksp.common.message.v0005.ISIN xgetISIN();
                
                /**
                 * Sets the "ISIN" element
                 */
                void setISIN(java.lang.String isin);
                
                /**
                 * Sets (as xml) the "ISIN" element
                 */
                void xsetISIN(tr.com.mkk.ksp.common.message.v0005.ISIN isin);
                
                /**
                 * Gets the "Currency" element
                 */
                java.lang.String getCurrency();
                
                /**
                 * Gets (as xml) the "Currency" element
                 */
                tr.com.mkk.ksp.common.message.v0005.CurrencyCode xgetCurrency();
                
                /**
                 * Sets the "Currency" element
                 */
                void setCurrency(java.lang.String currency);
                
                /**
                 * Sets (as xml) the "Currency" element
                 */
                void xsetCurrency(tr.com.mkk.ksp.common.message.v0005.CurrencyCode currency);
                
                /**
                 * Gets the "Amount" element
                 */
                java.math.BigDecimal getAmount();
                
                /**
                 * Gets (as xml) the "Amount" element
                 */
                tr.com.mkk.ksp.common.message.v0005.TLAmountType xgetAmount();
                
                /**
                 * Sets the "Amount" element
                 */
                void setAmount(java.math.BigDecimal amount);
                
                /**
                 * Sets (as xml) the "Amount" element
                 */
                void xsetAmount(tr.com.mkk.ksp.common.message.v0005.TLAmountType amount);
                
                /**
                 * Gets the "TakasbankFisNo" element
                 */
                java.math.BigDecimal getTakasbankFisNo();
                
                /**
                 * Gets (as xml) the "TakasbankFisNo" element
                 */
                tr.com.mkk.ksp.common.message.v0005.CRINumber xgetTakasbankFisNo();
                
                /**
                 * Sets the "TakasbankFisNo" element
                 */
                void setTakasbankFisNo(java.math.BigDecimal takasbankFisNo);
                
                /**
                 * Sets (as xml) the "TakasbankFisNo" element
                 */
                void xsetTakasbankFisNo(tr.com.mkk.ksp.common.message.v0005.CRINumber takasbankFisNo);
                
                /**
                 * Gets the "TakasbankFisTarihi" element
                 */
                java.lang.String getTakasbankFisTarihi();
                
                /**
                 * Gets (as xml) the "TakasbankFisTarihi" element
                 */
                tr.com.mkk.ksp.common.message.v0005.DateType xgetTakasbankFisTarihi();
                
                /**
                 * Sets the "TakasbankFisTarihi" element
                 */
                void setTakasbankFisTarihi(java.lang.String takasbankFisTarihi);
                
                /**
                 * Sets (as xml) the "TakasbankFisTarihi" element
                 */
                void xsetTakasbankFisTarihi(tr.com.mkk.ksp.common.message.v0005.DateType takasbankFisTarihi);
                
                /**
                 * Gets the "EFTExplanation" element
                 */
                java.lang.String getEFTExplanation();
                
                /**
                 * Gets (as xml) the "EFTExplanation" element
                 */
                tr.com.mkk.ksp.common.message.v0005.EFTDescriptionType xgetEFTExplanation();
                
                /**
                 * Sets the "EFTExplanation" element
                 */
                void setEFTExplanation(java.lang.String eftExplanation);
                
                /**
                 * Sets (as xml) the "EFTExplanation" element
                 */
                void xsetEFTExplanation(tr.com.mkk.ksp.common.message.v0005.EFTDescriptionType eftExplanation);
                
                /**
                 * A factory class with static methods for creating instances
                 * of this type.
                 */
                
                public static final class Factory
                {
                    public static tr.com.mkk.ksp.cash.message.cash.v0005.CashTransactionDocument.CashTransaction.CashTransactionBody.RedemptionPaymentDeposit newInstance() {
                      return (tr.com.mkk.ksp.cash.message.cash.v0005.CashTransactionDocument.CashTransaction.CashTransactionBody.RedemptionPaymentDeposit) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                    
                    public static tr.com.mkk.ksp.cash.message.cash.v0005.CashTransactionDocument.CashTransaction.CashTransactionBody.RedemptionPaymentDeposit newInstance(org.apache.xmlbeans.XmlOptions options) {
                      return (tr.com.mkk.ksp.cash.message.cash.v0005.CashTransactionDocument.CashTransaction.CashTransactionBody.RedemptionPaymentDeposit) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                    
                    private Factory() { } // No instance of this class allowed
                }
            }
            
            /**
             * An XML InformCorrbankAccBalance(@http://ksp.mkk.com.tr/cash/message/cash/v0_005).
             *
             * This is a complex type.
             */
            public interface InformCorrbankAccBalance extends org.apache.xmlbeans.XmlObject
            {
                public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                    org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(InformCorrbankAccBalance.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("informcorrbankaccbalance7949elemtype");
                
                /**
                 * Gets array of all "MKKAccountNo" elements
                 */
                java.lang.String[] getMKKAccountNoArray();
                
                /**
                 * Gets ith "MKKAccountNo" element
                 */
                java.lang.String getMKKAccountNoArray(int i);
                
                /**
                 * Gets (as xml) array of all "MKKAccountNo" elements
                 */
                tr.com.mkk.ksp.common.message.v0005.EFTAccountNumber[] xgetMKKAccountNoArray();
                
                /**
                 * Gets (as xml) ith "MKKAccountNo" element
                 */
                tr.com.mkk.ksp.common.message.v0005.EFTAccountNumber xgetMKKAccountNoArray(int i);
                
                /**
                 * Returns number of "MKKAccountNo" element
                 */
                int sizeOfMKKAccountNoArray();
                
                /**
                 * Sets array of all "MKKAccountNo" element
                 */
                void setMKKAccountNoArray(java.lang.String[] mkkAccountNoArray);
                
                /**
                 * Sets ith "MKKAccountNo" element
                 */
                void setMKKAccountNoArray(int i, java.lang.String mkkAccountNo);
                
                /**
                 * Sets (as xml) array of all "MKKAccountNo" element
                 */
                void xsetMKKAccountNoArray(tr.com.mkk.ksp.common.message.v0005.EFTAccountNumber[] mkkAccountNoArray);
                
                /**
                 * Sets (as xml) ith "MKKAccountNo" element
                 */
                void xsetMKKAccountNoArray(int i, tr.com.mkk.ksp.common.message.v0005.EFTAccountNumber mkkAccountNo);
                
                /**
                 * Inserts the value as the ith "MKKAccountNo" element
                 */
                void insertMKKAccountNo(int i, java.lang.String mkkAccountNo);
                
                /**
                 * Appends the value as the last "MKKAccountNo" element
                 */
                void addMKKAccountNo(java.lang.String mkkAccountNo);
                
                /**
                 * Inserts and returns a new empty value (as xml) as the ith "MKKAccountNo" element
                 */
                tr.com.mkk.ksp.common.message.v0005.EFTAccountNumber insertNewMKKAccountNo(int i);
                
                /**
                 * Appends and returns a new empty value (as xml) as the last "MKKAccountNo" element
                 */
                tr.com.mkk.ksp.common.message.v0005.EFTAccountNumber addNewMKKAccountNo();
                
                /**
                 * Removes the ith "MKKAccountNo" element
                 */
                void removeMKKAccountNo(int i);
                
                /**
                 * Gets array of all "TotalBalance" elements
                 */
                java.math.BigDecimal[] getTotalBalanceArray();
                
                /**
                 * Gets ith "TotalBalance" element
                 */
                java.math.BigDecimal getTotalBalanceArray(int i);
                
                /**
                 * Gets (as xml) array of all "TotalBalance" elements
                 */
                tr.com.mkk.ksp.common.message.v0005.TLAmountType[] xgetTotalBalanceArray();
                
                /**
                 * Gets (as xml) ith "TotalBalance" element
                 */
                tr.com.mkk.ksp.common.message.v0005.TLAmountType xgetTotalBalanceArray(int i);
                
                /**
                 * Returns number of "TotalBalance" element
                 */
                int sizeOfTotalBalanceArray();
                
                /**
                 * Sets array of all "TotalBalance" element
                 */
                void setTotalBalanceArray(java.math.BigDecimal[] totalBalanceArray);
                
                /**
                 * Sets ith "TotalBalance" element
                 */
                void setTotalBalanceArray(int i, java.math.BigDecimal totalBalance);
                
                /**
                 * Sets (as xml) array of all "TotalBalance" element
                 */
                void xsetTotalBalanceArray(tr.com.mkk.ksp.common.message.v0005.TLAmountType[] totalBalanceArray);
                
                /**
                 * Sets (as xml) ith "TotalBalance" element
                 */
                void xsetTotalBalanceArray(int i, tr.com.mkk.ksp.common.message.v0005.TLAmountType totalBalance);
                
                /**
                 * Inserts the value as the ith "TotalBalance" element
                 */
                void insertTotalBalance(int i, java.math.BigDecimal totalBalance);
                
                /**
                 * Appends the value as the last "TotalBalance" element
                 */
                void addTotalBalance(java.math.BigDecimal totalBalance);
                
                /**
                 * Inserts and returns a new empty value (as xml) as the ith "TotalBalance" element
                 */
                tr.com.mkk.ksp.common.message.v0005.TLAmountType insertNewTotalBalance(int i);
                
                /**
                 * Appends and returns a new empty value (as xml) as the last "TotalBalance" element
                 */
                tr.com.mkk.ksp.common.message.v0005.TLAmountType addNewTotalBalance();
                
                /**
                 * Removes the ith "TotalBalance" element
                 */
                void removeTotalBalance(int i);
                
                /**
                 * Gets array of all "Currency" elements
                 */
                java.lang.String[] getCurrencyArray();
                
                /**
                 * Gets ith "Currency" element
                 */
                java.lang.String getCurrencyArray(int i);
                
                /**
                 * Gets (as xml) array of all "Currency" elements
                 */
                tr.com.mkk.ksp.common.message.v0005.CurrencyCode[] xgetCurrencyArray();
                
                /**
                 * Gets (as xml) ith "Currency" element
                 */
                tr.com.mkk.ksp.common.message.v0005.CurrencyCode xgetCurrencyArray(int i);
                
                /**
                 * Returns number of "Currency" element
                 */
                int sizeOfCurrencyArray();
                
                /**
                 * Sets array of all "Currency" element
                 */
                void setCurrencyArray(java.lang.String[] currencyArray);
                
                /**
                 * Sets ith "Currency" element
                 */
                void setCurrencyArray(int i, java.lang.String currency);
                
                /**
                 * Sets (as xml) array of all "Currency" element
                 */
                void xsetCurrencyArray(tr.com.mkk.ksp.common.message.v0005.CurrencyCode[] currencyArray);
                
                /**
                 * Sets (as xml) ith "Currency" element
                 */
                void xsetCurrencyArray(int i, tr.com.mkk.ksp.common.message.v0005.CurrencyCode currency);
                
                /**
                 * Inserts the value as the ith "Currency" element
                 */
                void insertCurrency(int i, java.lang.String currency);
                
                /**
                 * Appends the value as the last "Currency" element
                 */
                void addCurrency(java.lang.String currency);
                
                /**
                 * Inserts and returns a new empty value (as xml) as the ith "Currency" element
                 */
                tr.com.mkk.ksp.common.message.v0005.CurrencyCode insertNewCurrency(int i);
                
                /**
                 * Appends and returns a new empty value (as xml) as the last "Currency" element
                 */
                tr.com.mkk.ksp.common.message.v0005.CurrencyCode addNewCurrency();
                
                /**
                 * Removes the ith "Currency" element
                 */
                void removeCurrency(int i);
                
                /**
                 * Gets array of all "BalanceDate" elements
                 */
                java.lang.String[] getBalanceDateArray();
                
                /**
                 * Gets ith "BalanceDate" element
                 */
                java.lang.String getBalanceDateArray(int i);
                
                /**
                 * Gets (as xml) array of all "BalanceDate" elements
                 */
                tr.com.mkk.ksp.common.message.v0005.DateType[] xgetBalanceDateArray();
                
                /**
                 * Gets (as xml) ith "BalanceDate" element
                 */
                tr.com.mkk.ksp.common.message.v0005.DateType xgetBalanceDateArray(int i);
                
                /**
                 * Returns number of "BalanceDate" element
                 */
                int sizeOfBalanceDateArray();
                
                /**
                 * Sets array of all "BalanceDate" element
                 */
                void setBalanceDateArray(java.lang.String[] balanceDateArray);
                
                /**
                 * Sets ith "BalanceDate" element
                 */
                void setBalanceDateArray(int i, java.lang.String balanceDate);
                
                /**
                 * Sets (as xml) array of all "BalanceDate" element
                 */
                void xsetBalanceDateArray(tr.com.mkk.ksp.common.message.v0005.DateType[] balanceDateArray);
                
                /**
                 * Sets (as xml) ith "BalanceDate" element
                 */
                void xsetBalanceDateArray(int i, tr.com.mkk.ksp.common.message.v0005.DateType balanceDate);
                
                /**
                 * Inserts the value as the ith "BalanceDate" element
                 */
                void insertBalanceDate(int i, java.lang.String balanceDate);
                
                /**
                 * Appends the value as the last "BalanceDate" element
                 */
                void addBalanceDate(java.lang.String balanceDate);
                
                /**
                 * Inserts and returns a new empty value (as xml) as the ith "BalanceDate" element
                 */
                tr.com.mkk.ksp.common.message.v0005.DateType insertNewBalanceDate(int i);
                
                /**
                 * Appends and returns a new empty value (as xml) as the last "BalanceDate" element
                 */
                tr.com.mkk.ksp.common.message.v0005.DateType addNewBalanceDate();
                
                /**
                 * Removes the ith "BalanceDate" element
                 */
                void removeBalanceDate(int i);
                
                /**
                 * Gets array of all "BalanceTime" elements
                 */
                java.lang.String[] getBalanceTimeArray();
                
                /**
                 * Gets ith "BalanceTime" element
                 */
                java.lang.String getBalanceTimeArray(int i);
                
                /**
                 * Gets (as xml) array of all "BalanceTime" elements
                 */
                tr.com.mkk.ksp.common.message.v0005.DateTimeType[] xgetBalanceTimeArray();
                
                /**
                 * Gets (as xml) ith "BalanceTime" element
                 */
                tr.com.mkk.ksp.common.message.v0005.DateTimeType xgetBalanceTimeArray(int i);
                
                /**
                 * Returns number of "BalanceTime" element
                 */
                int sizeOfBalanceTimeArray();
                
                /**
                 * Sets array of all "BalanceTime" element
                 */
                void setBalanceTimeArray(java.lang.String[] balanceTimeArray);
                
                /**
                 * Sets ith "BalanceTime" element
                 */
                void setBalanceTimeArray(int i, java.lang.String balanceTime);
                
                /**
                 * Sets (as xml) array of all "BalanceTime" element
                 */
                void xsetBalanceTimeArray(tr.com.mkk.ksp.common.message.v0005.DateTimeType[] balanceTimeArray);
                
                /**
                 * Sets (as xml) ith "BalanceTime" element
                 */
                void xsetBalanceTimeArray(int i, tr.com.mkk.ksp.common.message.v0005.DateTimeType balanceTime);
                
                /**
                 * Inserts the value as the ith "BalanceTime" element
                 */
                void insertBalanceTime(int i, java.lang.String balanceTime);
                
                /**
                 * Appends the value as the last "BalanceTime" element
                 */
                void addBalanceTime(java.lang.String balanceTime);
                
                /**
                 * Inserts and returns a new empty value (as xml) as the ith "BalanceTime" element
                 */
                tr.com.mkk.ksp.common.message.v0005.DateTimeType insertNewBalanceTime(int i);
                
                /**
                 * Appends and returns a new empty value (as xml) as the last "BalanceTime" element
                 */
                tr.com.mkk.ksp.common.message.v0005.DateTimeType addNewBalanceTime();
                
                /**
                 * Removes the ith "BalanceTime" element
                 */
                void removeBalanceTime(int i);
                
                /**
                 * A factory class with static methods for creating instances
                 * of this type.
                 */
                
                public static final class Factory
                {
                    public static tr.com.mkk.ksp.cash.message.cash.v0005.CashTransactionDocument.CashTransaction.CashTransactionBody.InformCorrbankAccBalance newInstance() {
                      return (tr.com.mkk.ksp.cash.message.cash.v0005.CashTransactionDocument.CashTransaction.CashTransactionBody.InformCorrbankAccBalance) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                    
                    public static tr.com.mkk.ksp.cash.message.cash.v0005.CashTransactionDocument.CashTransaction.CashTransactionBody.InformCorrbankAccBalance newInstance(org.apache.xmlbeans.XmlOptions options) {
                      return (tr.com.mkk.ksp.cash.message.cash.v0005.CashTransactionDocument.CashTransaction.CashTransactionBody.InformCorrbankAccBalance) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                    
                    private Factory() { } // No instance of this class allowed
                }
            }
            
            /**
             * An XML ConfirmNparRepaymentCashEntry(@http://ksp.mkk.com.tr/cash/message/cash/v0_005).
             *
             * This is a complex type.
             */
            public interface ConfirmNparRepaymentCashEntry extends org.apache.xmlbeans.XmlObject
            {
                public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                    org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(ConfirmNparRepaymentCashEntry.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("confirmnparrepaymentcashentry7806elemtype");
                
                /**
                 * Gets the "EFTInquiryNo" element
                 */
                java.math.BigDecimal getEFTInquiryNo();
                
                /**
                 * Gets (as xml) the "EFTInquiryNo" element
                 */
                tr.com.mkk.ksp.common.message.v0005.CRINumber xgetEFTInquiryNo();
                
                /**
                 * Sets the "EFTInquiryNo" element
                 */
                void setEFTInquiryNo(java.math.BigDecimal eftInquiryNo);
                
                /**
                 * Sets (as xml) the "EFTInquiryNo" element
                 */
                void xsetEFTInquiryNo(tr.com.mkk.ksp.common.message.v0005.CRINumber eftInquiryNo);
                
                /**
                 * Gets the "ValueDate" element
                 */
                java.lang.String getValueDate();
                
                /**
                 * Gets (as xml) the "ValueDate" element
                 */
                tr.com.mkk.ksp.common.message.v0005.DateType xgetValueDate();
                
                /**
                 * Sets the "ValueDate" element
                 */
                void setValueDate(java.lang.String valueDate);
                
                /**
                 * Sets (as xml) the "ValueDate" element
                 */
                void xsetValueDate(tr.com.mkk.ksp.common.message.v0005.DateType valueDate);
                
                /**
                 * Gets the "HataKodu" element
                 */
                java.lang.String getHataKodu();
                
                /**
                 * Gets (as xml) the "HataKodu" element
                 */
                tr.com.mkk.ksp.common.message.v0005.ErrorCode xgetHataKodu();
                
                /**
                 * Sets the "HataKodu" element
                 */
                void setHataKodu(java.lang.String hataKodu);
                
                /**
                 * Sets (as xml) the "HataKodu" element
                 */
                void xsetHataKodu(tr.com.mkk.ksp.common.message.v0005.ErrorCode hataKodu);
                
                /**
                 * A factory class with static methods for creating instances
                 * of this type.
                 */
                
                public static final class Factory
                {
                    public static tr.com.mkk.ksp.cash.message.cash.v0005.CashTransactionDocument.CashTransaction.CashTransactionBody.ConfirmNparRepaymentCashEntry newInstance() {
                      return (tr.com.mkk.ksp.cash.message.cash.v0005.CashTransactionDocument.CashTransaction.CashTransactionBody.ConfirmNparRepaymentCashEntry) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                    
                    public static tr.com.mkk.ksp.cash.message.cash.v0005.CashTransactionDocument.CashTransaction.CashTransactionBody.ConfirmNparRepaymentCashEntry newInstance(org.apache.xmlbeans.XmlOptions options) {
                      return (tr.com.mkk.ksp.cash.message.cash.v0005.CashTransactionDocument.CashTransaction.CashTransactionBody.ConfirmNparRepaymentCashEntry) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                    
                    private Factory() { } // No instance of this class allowed
                }
            }
            
            /**
             * A factory class with static methods for creating instances
             * of this type.
             */
            
            public static final class Factory
            {
                public static tr.com.mkk.ksp.cash.message.cash.v0005.CashTransactionDocument.CashTransaction.CashTransactionBody newInstance() {
                  return (tr.com.mkk.ksp.cash.message.cash.v0005.CashTransactionDocument.CashTransaction.CashTransactionBody) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                
                public static tr.com.mkk.ksp.cash.message.cash.v0005.CashTransactionDocument.CashTransaction.CashTransactionBody newInstance(org.apache.xmlbeans.XmlOptions options) {
                  return (tr.com.mkk.ksp.cash.message.cash.v0005.CashTransactionDocument.CashTransaction.CashTransactionBody) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                
                private Factory() { } // No instance of this class allowed
            }
        }
        
        /**
         * A factory class with static methods for creating instances
         * of this type.
         */
        
        public static final class Factory
        {
            public static tr.com.mkk.ksp.cash.message.cash.v0005.CashTransactionDocument.CashTransaction newInstance() {
              return (tr.com.mkk.ksp.cash.message.cash.v0005.CashTransactionDocument.CashTransaction) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
            
            public static tr.com.mkk.ksp.cash.message.cash.v0005.CashTransactionDocument.CashTransaction newInstance(org.apache.xmlbeans.XmlOptions options) {
              return (tr.com.mkk.ksp.cash.message.cash.v0005.CashTransactionDocument.CashTransaction) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
            
            private Factory() { } // No instance of this class allowed
        }
    }
    
    /**
     * A factory class with static methods for creating instances
     * of this type.
     */
    
    public static final class Factory
    {
        public static tr.com.mkk.ksp.cash.message.cash.v0005.CashTransactionDocument newInstance() {
          return (tr.com.mkk.ksp.cash.message.cash.v0005.CashTransactionDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
        
        public static tr.com.mkk.ksp.cash.message.cash.v0005.CashTransactionDocument newInstance(org.apache.xmlbeans.XmlOptions options) {
          return (tr.com.mkk.ksp.cash.message.cash.v0005.CashTransactionDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
        
        /** @param xmlAsString the string value to parse */
        public static tr.com.mkk.ksp.cash.message.cash.v0005.CashTransactionDocument parse(java.lang.String xmlAsString) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.cash.message.cash.v0005.CashTransactionDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, null ); }
        
        public static tr.com.mkk.ksp.cash.message.cash.v0005.CashTransactionDocument parse(java.lang.String xmlAsString, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.cash.message.cash.v0005.CashTransactionDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, options ); }
        
        /** @param file the file from which to load an xml document */
        public static tr.com.mkk.ksp.cash.message.cash.v0005.CashTransactionDocument parse(java.io.File file) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.cash.message.cash.v0005.CashTransactionDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, null ); }
        
        public static tr.com.mkk.ksp.cash.message.cash.v0005.CashTransactionDocument parse(java.io.File file, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.cash.message.cash.v0005.CashTransactionDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, options ); }
        
        public static tr.com.mkk.ksp.cash.message.cash.v0005.CashTransactionDocument parse(java.net.URL u) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.cash.message.cash.v0005.CashTransactionDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, null ); }
        
        public static tr.com.mkk.ksp.cash.message.cash.v0005.CashTransactionDocument parse(java.net.URL u, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.cash.message.cash.v0005.CashTransactionDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, options ); }
        
        public static tr.com.mkk.ksp.cash.message.cash.v0005.CashTransactionDocument parse(java.io.InputStream is) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.cash.message.cash.v0005.CashTransactionDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, null ); }
        
        public static tr.com.mkk.ksp.cash.message.cash.v0005.CashTransactionDocument parse(java.io.InputStream is, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.cash.message.cash.v0005.CashTransactionDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, options ); }
        
        public static tr.com.mkk.ksp.cash.message.cash.v0005.CashTransactionDocument parse(java.io.Reader r) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.cash.message.cash.v0005.CashTransactionDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, null ); }
        
        public static tr.com.mkk.ksp.cash.message.cash.v0005.CashTransactionDocument parse(java.io.Reader r, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.cash.message.cash.v0005.CashTransactionDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, options ); }
        
        public static tr.com.mkk.ksp.cash.message.cash.v0005.CashTransactionDocument parse(javax.xml.stream.XMLStreamReader sr) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.cash.message.cash.v0005.CashTransactionDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, null ); }
        
        public static tr.com.mkk.ksp.cash.message.cash.v0005.CashTransactionDocument parse(javax.xml.stream.XMLStreamReader sr, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.cash.message.cash.v0005.CashTransactionDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, options ); }
        
        public static tr.com.mkk.ksp.cash.message.cash.v0005.CashTransactionDocument parse(org.w3c.dom.Node node) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.cash.message.cash.v0005.CashTransactionDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, null ); }
        
        public static tr.com.mkk.ksp.cash.message.cash.v0005.CashTransactionDocument parse(org.w3c.dom.Node node, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.cash.message.cash.v0005.CashTransactionDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static tr.com.mkk.ksp.cash.message.cash.v0005.CashTransactionDocument parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (tr.com.mkk.ksp.cash.message.cash.v0005.CashTransactionDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static tr.com.mkk.ksp.cash.message.cash.v0005.CashTransactionDocument parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (tr.com.mkk.ksp.cash.message.cash.v0005.CashTransactionDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, options ); }
        
        private Factory() { } // No instance of this class allowed
    }
}
