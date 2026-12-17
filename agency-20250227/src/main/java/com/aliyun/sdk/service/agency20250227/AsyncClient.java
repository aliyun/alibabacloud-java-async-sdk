// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.agency20250227;

import com.aliyun.core.utils.SdkAutoCloseable;
import com.aliyun.sdk.service.agency20250227.models.*;
import darabonba.core.*;
import darabonba.core.async.*;
import darabonba.core.sync.*;

import java.util.concurrent.CompletableFuture;

public interface AsyncClient extends SdkAutoCloseable {

    static DefaultAsyncClientBuilder builder() {
        return new DefaultAsyncClientBuilder();
    }

    static AsyncClient create() {
        return builder().build();
    }

    /**
     * @param request the request parameters of CustomerNoteCreate  CustomerNoteCreateRequest
     * @return CustomerNoteCreateResponse
     */
    CompletableFuture<CustomerNoteCreateResponse> customerNoteCreate(CustomerNoteCreateRequest request);

    /**
     * @param request the request parameters of CustomerNoteEdit  CustomerNoteEditRequest
     * @return CustomerNoteEditResponse
     */
    CompletableFuture<CustomerNoteEditResponse> customerNoteEdit(CustomerNoteEditRequest request);

    /**
     * @param request the request parameters of CustomerNoteList  CustomerNoteListRequest
     * @return CustomerNoteListResponse
     */
    CompletableFuture<CustomerNoteListResponse> customerNoteList(CustomerNoteListRequest request);

    /**
     * @param request the request parameters of CustomerNoteListDetail  CustomerNoteListDetailRequest
     * @return CustomerNoteListDetailResponse
     */
    CompletableFuture<CustomerNoteListDetailResponse> customerNoteListDetail(CustomerNoteListDetailRequest request);

    /**
     * <b>description</b> :
     * <ol>
     * <li>You must call this operation by using an Alibaba Cloud account (Alibaba Cloud UID).</li>
     * <li>The caller must be a valid ecosystem distribution partner.</li>
     * <li>If you call this operation multiple times for the same billing cycle within the minimum interval (8 hours by default), the system returns the previously generated file and does not export it again.</li>
     * <li>If a generated file is matched for a historical billing cycle (3 months by default), the system reuses the file and does not export it again.</li>
     * <li>Billing cycle range: Only billing cycles within a specific number of recent months (12 months by default) are supported.</li>
     * </ol>
     * 
     * @param request the request parameters of GetBillDetailFileList  GetBillDetailFileListRequest
     * @return GetBillDetailFileListResponse
     */
    CompletableFuture<GetBillDetailFileListResponse> getBillDetailFileList(GetBillDetailFileListRequest request);

    /**
     * @param request the request parameters of GetCommissionDetailFileList  GetCommissionDetailFileListRequest
     * @return GetCommissionDetailFileListResponse
     */
    CompletableFuture<GetCommissionDetailFileListResponse> getCommissionDetailFileList(GetCommissionDetailFileListRequest request);

    /**
     * @param request the request parameters of GetCustomerBasicDetail  GetCustomerBasicDetailRequest
     * @return GetCustomerBasicDetailResponse
     */
    CompletableFuture<GetCustomerBasicDetailResponse> getCustomerBasicDetail(GetCustomerBasicDetailRequest request);

    /**
     * @param request the request parameters of GetCustomerInvitationList  GetCustomerInvitationListRequest
     * @return GetCustomerInvitationListResponse
     */
    CompletableFuture<GetCustomerInvitationListResponse> getCustomerInvitationList(GetCustomerInvitationListRequest request);

    /**
     * @param request the request parameters of GetCustomerList  GetCustomerListRequest
     * @return GetCustomerListResponse
     */
    CompletableFuture<GetCustomerListResponse> getCustomerList(GetCustomerListRequest request);

    /**
     * @param request the request parameters of GetCustomerOrderList  GetCustomerOrderListRequest
     * @return GetCustomerOrderListResponse
     */
    CompletableFuture<GetCustomerOrderListResponse> getCustomerOrderList(GetCustomerOrderListRequest request);

    /**
     * @param request the request parameters of GetCustomerReportList  GetCustomerReportListRequest
     * @return GetCustomerReportListResponse
     */
    CompletableFuture<GetCustomerReportListResponse> getCustomerReportList(GetCustomerReportListRequest request);

    /**
     * <b>description</b> :
     * <p>Ensure that the current caller account is a T1 distribution partner. 
     * <notice>Available only on the international site.</notice></p>
     * 
     * @param request the request parameters of GetIntlCommissionDetailFileList  GetIntlCommissionDetailFileListRequest
     * @return GetIntlCommissionDetailFileListResponse
     */
    CompletableFuture<GetIntlCommissionDetailFileListResponse> getIntlCommissionDetailFileList(GetIntlCommissionDetailFileListRequest request);

    /**
     * @param request the request parameters of GetReleasedCustomerList  GetReleasedCustomerListRequest
     * @return GetReleasedCustomerListResponse
     */
    CompletableFuture<GetReleasedCustomerListResponse> getReleasedCustomerList(GetReleasedCustomerListRequest request);

    /**
     * @param request the request parameters of GetRenewalRateList  GetRenewalRateListRequest
     * @return GetRenewalRateListResponse
     */
    CompletableFuture<GetRenewalRateListResponse> getRenewalRateList(GetRenewalRateListRequest request);

    /**
     * @param request the request parameters of GetSubPartnerList  GetSubPartnerListRequest
     * @return GetSubPartnerListResponse
     */
    CompletableFuture<GetSubPartnerListResponse> getSubPartnerList(GetSubPartnerListRequest request);

    /**
     * @param request the request parameters of GetSubPartnerOrderList  GetSubPartnerOrderListRequest
     * @return GetSubPartnerOrderListResponse
     */
    CompletableFuture<GetSubPartnerOrderListResponse> getSubPartnerOrderList(GetSubPartnerOrderListRequest request);

    /**
     * @param request the request parameters of IntelligenceDetail  IntelligenceDetailRequest
     * @return IntelligenceDetailResponse
     */
    CompletableFuture<IntelligenceDetailResponse> intelligenceDetail(IntelligenceDetailRequest request);

    /**
     * @param request the request parameters of IntelligenceFeedback  IntelligenceFeedbackRequest
     * @return IntelligenceFeedbackResponse
     */
    CompletableFuture<IntelligenceFeedbackResponse> intelligenceFeedback(IntelligenceFeedbackRequest request);

    /**
     * @param request the request parameters of IntelligenceList  IntelligenceListRequest
     * @return IntelligenceListResponse
     */
    CompletableFuture<IntelligenceListResponse> intelligenceList(IntelligenceListRequest request);

    /**
     * @param request the request parameters of IntelligenceProcessRecords  IntelligenceProcessRecordsRequest
     * @return IntelligenceProcessRecordsResponse
     */
    CompletableFuture<IntelligenceProcessRecordsResponse> intelligenceProcessRecords(IntelligenceProcessRecordsRequest request);

    /**
     * @param request the request parameters of LeadsDetail  LeadsDetailRequest
     * @return LeadsDetailResponse
     */
    CompletableFuture<LeadsDetailResponse> leadsDetail(LeadsDetailRequest request);

    /**
     * @param request the request parameters of LeadsList  LeadsListRequest
     * @return LeadsListResponse
     */
    CompletableFuture<LeadsListResponse> leadsList(LeadsListRequest request);

    /**
     * @param request the request parameters of LeadsProcessRecords  LeadsProcessRecordsRequest
     * @return LeadsProcessRecordsResponse
     */
    CompletableFuture<LeadsProcessRecordsResponse> leadsProcessRecords(LeadsProcessRecordsRequest request);

    /**
     * @param request the request parameters of LeadsReportRecords  LeadsReportRecordsRequest
     * @return LeadsReportRecordsResponse
     */
    CompletableFuture<LeadsReportRecordsResponse> leadsReportRecords(LeadsReportRecordsRequest request);

    /**
     * @param request the request parameters of LeadsSubmitFeedback  LeadsSubmitFeedbackRequest
     * @return LeadsSubmitFeedbackResponse
     */
    CompletableFuture<LeadsSubmitFeedbackResponse> leadsSubmitFeedback(LeadsSubmitFeedbackRequest request);

    /**
     * @param request the request parameters of OutboundQueryRecordList  OutboundQueryRecordListRequest
     * @return OutboundQueryRecordListResponse
     */
    CompletableFuture<OutboundQueryRecordListResponse> outboundQueryRecordList(OutboundQueryRecordListRequest request);

    /**
     * @param request the request parameters of VisitDetail  VisitDetailRequest
     * @return VisitDetailResponse
     */
    CompletableFuture<VisitDetailResponse> visitDetail(VisitDetailRequest request);

    /**
     * @param request the request parameters of VisitList  VisitListRequest
     * @return VisitListResponse
     */
    CompletableFuture<VisitListResponse> visitList(VisitListRequest request);

}
