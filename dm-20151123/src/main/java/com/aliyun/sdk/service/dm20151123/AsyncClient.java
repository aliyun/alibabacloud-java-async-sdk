// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.dm20151123;

import com.aliyun.core.utils.SdkAutoCloseable;
import com.aliyun.sdk.service.dm20151123.models.*;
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
     * @param request the request parameters of AddIpfilter  AddIpfilterRequest
     * @return AddIpfilterResponse
     */
    CompletableFuture<AddIpfilterResponse> addIpfilter(AddIpfilterRequest request);

    /**
     * @param request the request parameters of ApproveReplyMailAddress  ApproveReplyMailAddressRequest
     * @return ApproveReplyMailAddressResponse
     */
    CompletableFuture<ApproveReplyMailAddressResponse> approveReplyMailAddress(ApproveReplyMailAddressRequest request);

    /**
     * @param request the request parameters of BatchSendMail  BatchSendMailRequest
     * @return BatchSendMailResponse
     */
    CompletableFuture<BatchSendMailResponse> batchSendMail(BatchSendMailRequest request);

    /**
     * @param request the request parameters of ChangeDomainDkimRecord  ChangeDomainDkimRecordRequest
     * @return ChangeDomainDkimRecordResponse
     */
    CompletableFuture<ChangeDomainDkimRecordResponse> changeDomainDkimRecord(ChangeDomainDkimRecordRequest request);

    /**
     * @param request the request parameters of CheckDisposable  CheckDisposableRequest
     * @return CheckDisposableResponse
     */
    CompletableFuture<CheckDisposableResponse> checkDisposable(CheckDisposableRequest request);

    /**
     * @param request the request parameters of CheckDomain  CheckDomainRequest
     * @return CheckDomainResponse
     */
    CompletableFuture<CheckDomainResponse> checkDomain(CheckDomainRequest request);

    /**
     * @deprecated OpenAPI CheckReplyToMailAddress is deprecated  * @param request  the request parameters of CheckReplyToMailAddress  CheckReplyToMailAddressRequest
     * @return CheckReplyToMailAddressResponse
     */
    @Deprecated
    CompletableFuture<CheckReplyToMailAddressResponse> checkReplyToMailAddress(CheckReplyToMailAddressRequest request);

    /**
     * @param request the request parameters of ConfigSetCancelRelationFromAddress  ConfigSetCancelRelationFromAddressRequest
     * @return ConfigSetCancelRelationFromAddressResponse
     */
    CompletableFuture<ConfigSetCancelRelationFromAddressResponse> configSetCancelRelationFromAddress(ConfigSetCancelRelationFromAddressRequest request);

    /**
     * @param request the request parameters of ConfigSetCreate  ConfigSetCreateRequest
     * @return ConfigSetCreateResponse
     */
    CompletableFuture<ConfigSetCreateResponse> configSetCreate(ConfigSetCreateRequest request);

    /**
     * @param request the request parameters of ConfigSetDelete  ConfigSetDeleteRequest
     * @return ConfigSetDeleteResponse
     */
    CompletableFuture<ConfigSetDeleteResponse> configSetDelete(ConfigSetDeleteRequest request);

    /**
     * @param request the request parameters of ConfigSetDetail  ConfigSetDetailRequest
     * @return ConfigSetDetailResponse
     */
    CompletableFuture<ConfigSetDetailResponse> configSetDetail(ConfigSetDetailRequest request);

    /**
     * @param request the request parameters of ConfigSetList  ConfigSetListRequest
     * @return ConfigSetListResponse
     */
    CompletableFuture<ConfigSetListResponse> configSetList(ConfigSetListRequest request);

    /**
     * @param request the request parameters of ConfigSetRelationFromAddress  ConfigSetRelationFromAddressRequest
     * @return ConfigSetRelationFromAddressResponse
     */
    CompletableFuture<ConfigSetRelationFromAddressResponse> configSetRelationFromAddress(ConfigSetRelationFromAddressRequest request);

    /**
     * @param request the request parameters of ConfigSetUpdate  ConfigSetUpdateRequest
     * @return ConfigSetUpdateResponse
     */
    CompletableFuture<ConfigSetUpdateResponse> configSetUpdate(ConfigSetUpdateRequest request);

    /**
     * @param request the request parameters of CreateDomain  CreateDomainRequest
     * @return CreateDomainResponse
     */
    CompletableFuture<CreateDomainResponse> createDomain(CreateDomainRequest request);

    /**
     * @param request the request parameters of CreateMailAddress  CreateMailAddressRequest
     * @return CreateMailAddressResponse
     */
    CompletableFuture<CreateMailAddressResponse> createMailAddress(CreateMailAddressRequest request);

    /**
     * @param request the request parameters of CreateReceiver  CreateReceiverRequest
     * @return CreateReceiverResponse
     */
    CompletableFuture<CreateReceiverResponse> createReceiver(CreateReceiverRequest request);

    /**
     * @param request the request parameters of CreateTag  CreateTagRequest
     * @return CreateTagResponse
     */
    CompletableFuture<CreateTagResponse> createTag(CreateTagRequest request);

    /**
     * <b>description</b> :
     * <h2>Request description</h2>
     * <ul>
     * <li>The <strong>templateType</strong> field specifies the type of the template to create. A value of 0 indicates an email template.</li>
     * <li>For an email template, you must specify <code>templateSubject</code> (the email subject), <code>templateNickName</code> (the sender nickname), and <code>templateText</code> (the HTML body of the email).</li>
     * <li>The template name (<code>templateName</code>) must be unique within the same account.</li>
     * <li>After creation, the template status is draft (TemplateStatus=0) by default. You must go to the DirectMail console &gt; Template Management and click Submit for Review. After the template is approved (TemplateStatus=2), it can be used for BatchSendMail or batch sending in the console.</li>
     * </ul>
     * 
     * @param request the request parameters of CreateTemplate  CreateTemplateRequest
     * @return CreateTemplateResponse
     */
    CompletableFuture<CreateTemplateResponse> createTemplate(CreateTemplateRequest request);

    /**
     * @param request the request parameters of CreateUserSuppression  CreateUserSuppressionRequest
     * @return CreateUserSuppressionResponse
     */
    CompletableFuture<CreateUserSuppressionResponse> createUserSuppression(CreateUserSuppressionRequest request);

    /**
     * @param request the request parameters of DedicatedIpAutoRenewal  DedicatedIpAutoRenewalRequest
     * @return DedicatedIpAutoRenewalResponse
     */
    CompletableFuture<DedicatedIpAutoRenewalResponse> dedicatedIpAutoRenewal(DedicatedIpAutoRenewalRequest request);

    /**
     * @param request the request parameters of DedicatedIpChangeWarmupType  DedicatedIpChangeWarmupTypeRequest
     * @return DedicatedIpChangeWarmupTypeResponse
     */
    CompletableFuture<DedicatedIpChangeWarmupTypeResponse> dedicatedIpChangeWarmupType(DedicatedIpChangeWarmupTypeRequest request);

    /**
     * @param request the request parameters of DedicatedIpList  DedicatedIpListRequest
     * @return DedicatedIpListResponse
     */
    CompletableFuture<DedicatedIpListResponse> dedicatedIpList(DedicatedIpListRequest request);

    /**
     * @param request the request parameters of DedicatedIpNonePoolList  DedicatedIpNonePoolListRequest
     * @return DedicatedIpNonePoolListResponse
     */
    CompletableFuture<DedicatedIpNonePoolListResponse> dedicatedIpNonePoolList(DedicatedIpNonePoolListRequest request);

    /**
     * @param request the request parameters of DedicatedIpPoolCreate  DedicatedIpPoolCreateRequest
     * @return DedicatedIpPoolCreateResponse
     */
    CompletableFuture<DedicatedIpPoolCreateResponse> dedicatedIpPoolCreate(DedicatedIpPoolCreateRequest request);

    /**
     * @param request the request parameters of DedicatedIpPoolDelete  DedicatedIpPoolDeleteRequest
     * @return DedicatedIpPoolDeleteResponse
     */
    CompletableFuture<DedicatedIpPoolDeleteResponse> dedicatedIpPoolDelete(DedicatedIpPoolDeleteRequest request);

    /**
     * @param request the request parameters of DedicatedIpPoolList  DedicatedIpPoolListRequest
     * @return DedicatedIpPoolListResponse
     */
    CompletableFuture<DedicatedIpPoolListResponse> dedicatedIpPoolList(DedicatedIpPoolListRequest request);

    /**
     * @param request the request parameters of DedicatedIpPoolUpdate  DedicatedIpPoolUpdateRequest
     * @return DedicatedIpPoolUpdateResponse
     */
    CompletableFuture<DedicatedIpPoolUpdateResponse> dedicatedIpPoolUpdate(DedicatedIpPoolUpdateRequest request);

    /**
     * @param request the request parameters of DeleteDomain  DeleteDomainRequest
     * @return DeleteDomainResponse
     */
    CompletableFuture<DeleteDomainResponse> deleteDomain(DeleteDomainRequest request);

    /**
     * @param request the request parameters of DeleteInvalidAddress  DeleteInvalidAddressRequest
     * @return DeleteInvalidAddressResponse
     */
    CompletableFuture<DeleteInvalidAddressResponse> deleteInvalidAddress(DeleteInvalidAddressRequest request);

    /**
     * @param request the request parameters of DeleteIpfilterByEdmId  DeleteIpfilterByEdmIdRequest
     * @return DeleteIpfilterByEdmIdResponse
     */
    CompletableFuture<DeleteIpfilterByEdmIdResponse> deleteIpfilterByEdmId(DeleteIpfilterByEdmIdRequest request);

    /**
     * @param request the request parameters of DeleteMailAddress  DeleteMailAddressRequest
     * @return DeleteMailAddressResponse
     */
    CompletableFuture<DeleteMailAddressResponse> deleteMailAddress(DeleteMailAddressRequest request);

    /**
     * @param request the request parameters of DeleteReceiver  DeleteReceiverRequest
     * @return DeleteReceiverResponse
     */
    CompletableFuture<DeleteReceiverResponse> deleteReceiver(DeleteReceiverRequest request);

    /**
     * @param request the request parameters of DeleteReceiverDetail  DeleteReceiverDetailRequest
     * @return DeleteReceiverDetailResponse
     */
    CompletableFuture<DeleteReceiverDetailResponse> deleteReceiverDetail(DeleteReceiverDetailRequest request);

    /**
     * @param request the request parameters of DeleteTag  DeleteTagRequest
     * @return DeleteTagResponse
     */
    CompletableFuture<DeleteTagResponse> deleteTag(DeleteTagRequest request);

    /**
     * @param request the request parameters of DeleteTemplate  DeleteTemplateRequest
     * @return DeleteTemplateResponse
     */
    CompletableFuture<DeleteTemplateResponse> deleteTemplate(DeleteTemplateRequest request);

    /**
     * @param request the request parameters of DeleteValidateFile  DeleteValidateFileRequest
     * @return DeleteValidateFileResponse
     */
    CompletableFuture<DeleteValidateFileResponse> deleteValidateFile(DeleteValidateFileRequest request);

    /**
     * @param request the request parameters of DescAccountSummary  DescAccountSummaryRequest
     * @return DescAccountSummaryResponse
     */
    CompletableFuture<DescAccountSummaryResponse> descAccountSummary(DescAccountSummaryRequest request);

    /**
     * @param request the request parameters of DescDomain  DescDomainRequest
     * @return DescDomainResponse
     */
    CompletableFuture<DescDomainResponse> descDomain(DescDomainRequest request);

    /**
     * <b>description</b> :
     * <p>Queries template information.</p>
     * 
     * @param request the request parameters of DescTemplate  DescTemplateRequest
     * @return DescTemplateResponse
     */
    CompletableFuture<DescTemplateResponse> descTemplate(DescTemplateRequest request);

    /**
     * @param request the request parameters of GetDedicatedIpWarmUpDetail  GetDedicatedIpWarmUpDetailRequest
     * @return GetDedicatedIpWarmUpDetailResponse
     */
    CompletableFuture<GetDedicatedIpWarmUpDetailResponse> getDedicatedIpWarmUpDetail(GetDedicatedIpWarmUpDetailRequest request);

    /**
     * @param request the request parameters of GetDedicatedIpWarmUpInfo  GetDedicatedIpWarmUpInfoRequest
     * @return GetDedicatedIpWarmUpInfoResponse
     */
    CompletableFuture<GetDedicatedIpWarmUpInfoResponse> getDedicatedIpWarmUpInfo(GetDedicatedIpWarmUpInfoRequest request);

    /**
     * @param request the request parameters of GetIpProtection  GetIpProtectionRequest
     * @return GetIpProtectionResponse
     */
    CompletableFuture<GetIpProtectionResponse> getIpProtection(GetIpProtectionRequest request);

    /**
     * @param request the request parameters of GetIpfilterList  GetIpfilterListRequest
     * @return GetIpfilterListResponse
     */
    CompletableFuture<GetIpfilterListResponse> getIpfilterList(GetIpfilterListRequest request);

    /**
     * @param request the request parameters of GetSendifyAutoLoginURL  GetSendifyAutoLoginURLRequest
     * @return GetSendifyAutoLoginURLResponse
     */
    CompletableFuture<GetSendifyAutoLoginURLResponse> getSendifyAutoLoginURL(GetSendifyAutoLoginURLRequest request);

    /**
     * @param request the request parameters of GetSendifyInfo  GetSendifyInfoRequest
     * @return GetSendifyInfoResponse
     */
    CompletableFuture<GetSendifyInfoResponse> getSendifyInfo(GetSendifyInfoRequest request);

    /**
     * @param request the request parameters of GetSuppressionListLevel  GetSuppressionListLevelRequest
     * @return GetSuppressionListLevelResponse
     */
    CompletableFuture<GetSuppressionListLevelResponse> getSuppressionListLevel(GetSuppressionListLevelRequest request);

    /**
     * @param request the request parameters of GetTrackList  GetTrackListRequest
     * @return GetTrackListResponse
     */
    CompletableFuture<GetTrackListResponse> getTrackList(GetTrackListRequest request);

    /**
     * @param request the request parameters of GetTrackListByMailFromAndTagName  GetTrackListByMailFromAndTagNameRequest
     * @return GetTrackListByMailFromAndTagNameResponse
     */
    CompletableFuture<GetTrackListByMailFromAndTagNameResponse> getTrackListByMailFromAndTagName(GetTrackListByMailFromAndTagNameRequest request);

    /**
     * @param request the request parameters of GetUser  GetUserRequest
     * @return GetUserResponse
     */
    CompletableFuture<GetUserResponse> getUser(GetUserRequest request);

    /**
     * @param request the request parameters of GetValidateFile  GetValidateFileRequest
     * @return GetValidateFileResponse
     */
    CompletableFuture<GetValidateFileResponse> getValidateFile(GetValidateFileRequest request);

    /**
     * @param request the request parameters of GetValidateFileStatus  GetValidateFileStatusRequest
     * @return GetValidateFileStatusResponse
     */
    CompletableFuture<GetValidateFileStatusResponse> getValidateFileStatus(GetValidateFileStatusRequest request);

    /**
     * @param request the request parameters of GetValidationQuota  GetValidationQuotaRequest
     * @return GetValidationQuotaResponse
     */
    CompletableFuture<GetValidationQuotaResponse> getValidationQuota(GetValidationQuotaRequest request);

    /**
     * <b>description</b> :
     * <p>Queries data about unsubscribes or spam reports.</p>
     * 
     * @param request the request parameters of ListBlockSending  ListBlockSendingRequest
     * @return ListBlockSendingResponse
     */
    CompletableFuture<ListBlockSendingResponse> listBlockSending(ListBlockSendingRequest request);

    /**
     * @param request the request parameters of ListUserSuppression  ListUserSuppressionRequest
     * @return ListUserSuppressionResponse
     */
    CompletableFuture<ListUserSuppressionResponse> listUserSuppression(ListUserSuppressionRequest request);

    /**
     * @param request the request parameters of ListValidateFile  ListValidateFileRequest
     * @return ListValidateFileResponse
     */
    CompletableFuture<ListValidateFileResponse> listValidateFile(ListValidateFileRequest request);

    /**
     * @param request the request parameters of ModifyMailAddress  ModifyMailAddressRequest
     * @return ModifyMailAddressResponse
     */
    CompletableFuture<ModifyMailAddressResponse> modifyMailAddress(ModifyMailAddressRequest request);

    /**
     * @param request the request parameters of ModifyPWByDomain  ModifyPWByDomainRequest
     * @return ModifyPWByDomainResponse
     */
    CompletableFuture<ModifyPWByDomainResponse> modifyPWByDomain(ModifyPWByDomainRequest request);

    /**
     * @param request the request parameters of ModifyTag  ModifyTagRequest
     * @return ModifyTagResponse
     */
    CompletableFuture<ModifyTagResponse> modifyTag(ModifyTagRequest request);

    /**
     * @param request the request parameters of ModifyTemplate  ModifyTemplateRequest
     * @return ModifyTemplateResponse
     */
    CompletableFuture<ModifyTemplateResponse> modifyTemplate(ModifyTemplateRequest request);

    /**
     * @param request the request parameters of OpenSendifyTrialService  OpenSendifyTrialServiceRequest
     * @return OpenSendifyTrialServiceResponse
     */
    CompletableFuture<OpenSendifyTrialServiceResponse> openSendifyTrialService(OpenSendifyTrialServiceRequest request);

    /**
     * @param request the request parameters of QueryDomainByParam  QueryDomainByParamRequest
     * @return QueryDomainByParamResponse
     */
    CompletableFuture<QueryDomainByParamResponse> queryDomainByParam(QueryDomainByParamRequest request);

    /**
     * <b>description</b> :
     * <p>Retrieves deduplicated invalid address information. If multiple emails are sent to the same invalid address, only the first occurrence is recorded. You must query based on the time when the address was first classified as invalid.</p>
     * 
     * @param request the request parameters of QueryInvalidAddress  QueryInvalidAddressRequest
     * @return QueryInvalidAddressResponse
     */
    CompletableFuture<QueryInvalidAddressResponse> queryInvalidAddress(QueryInvalidAddressRequest request);

    /**
     * @param request the request parameters of QueryMailAddressByParam  QueryMailAddressByParamRequest
     * @return QueryMailAddressByParamResponse
     */
    CompletableFuture<QueryMailAddressByParamResponse> queryMailAddressByParam(QueryMailAddressByParamRequest request);

    /**
     * @param request the request parameters of QueryReceiverByParam  QueryReceiverByParamRequest
     * @return QueryReceiverByParamResponse
     */
    CompletableFuture<QueryReceiverByParamResponse> queryReceiverByParam(QueryReceiverByParamRequest request);

    /**
     * @param request the request parameters of QueryReceiverDetail  QueryReceiverDetailRequest
     * @return QueryReceiverDetailResponse
     */
    CompletableFuture<QueryReceiverDetailResponse> queryReceiverDetail(QueryReceiverDetailRequest request);

    /**
     * @param request the request parameters of QueryTagByParam  QueryTagByParamRequest
     * @return QueryTagByParamResponse
     */
    CompletableFuture<QueryTagByParamResponse> queryTagByParam(QueryTagByParamRequest request);

    /**
     * @param request the request parameters of QueryTaskByParam  QueryTaskByParamRequest
     * @return QueryTaskByParamResponse
     */
    CompletableFuture<QueryTaskByParamResponse> queryTaskByParam(QueryTaskByParamRequest request);

    /**
     * <b>description</b> :
     * <p>Queries the template list information by using paging.</p>
     * 
     * @param request the request parameters of QueryTemplateByParam  QueryTemplateByParamRequest
     * @return QueryTemplateByParamResponse
     */
    CompletableFuture<QueryTemplateByParamResponse> queryTemplateByParam(QueryTemplateByParamRequest request);

    /**
     * @param request the request parameters of RemoveUserSuppression  RemoveUserSuppressionRequest
     * @return RemoveUserSuppressionResponse
     */
    CompletableFuture<RemoveUserSuppressionResponse> removeUserSuppression(RemoveUserSuppressionRequest request);

    /**
     * @param request the request parameters of SaveReceiverDetail  SaveReceiverDetailRequest
     * @return SaveReceiverDetailResponse
     */
    CompletableFuture<SaveReceiverDetailResponse> saveReceiverDetail(SaveReceiverDetailRequest request);

    /**
     * @param request the request parameters of SendTestByTemplate  SendTestByTemplateRequest
     * @return SendTestByTemplateResponse
     */
    CompletableFuture<SendTestByTemplateResponse> sendTestByTemplate(SendTestByTemplateRequest request);

    /**
     * @param request the request parameters of SenderStatisticsByTagNameAndBatchID  SenderStatisticsByTagNameAndBatchIDRequest
     * @return SenderStatisticsByTagNameAndBatchIDResponse
     */
    CompletableFuture<SenderStatisticsByTagNameAndBatchIDResponse> senderStatisticsByTagNameAndBatchID(SenderStatisticsByTagNameAndBatchIDRequest request);

    /**
     * @param request the request parameters of SenderStatisticsDetailByParam  SenderStatisticsDetailByParamRequest
     * @return SenderStatisticsDetailByParamResponse
     */
    CompletableFuture<SenderStatisticsDetailByParamResponse> senderStatisticsDetailByParam(SenderStatisticsDetailByParamRequest request);

    /**
     * @param request the request parameters of SetSuppressionListLevel  SetSuppressionListLevelRequest
     * @return SetSuppressionListLevelResponse
     */
    CompletableFuture<SetSuppressionListLevelResponse> setSuppressionListLevel(SetSuppressionListLevelRequest request);

    /**
     * @param request the request parameters of UnblockSending  UnblockSendingRequest
     * @return UnblockSendingResponse
     */
    CompletableFuture<UnblockSendingResponse> unblockSending(UnblockSendingRequest request);

    /**
     * @param request the request parameters of UpdateIpProtection  UpdateIpProtectionRequest
     * @return UpdateIpProtectionResponse
     */
    CompletableFuture<UpdateIpProtectionResponse> updateIpProtection(UpdateIpProtectionRequest request);

    /**
     * @param request the request parameters of UpdateUser  UpdateUserRequest
     * @return UpdateUserResponse
     */
    CompletableFuture<UpdateUserResponse> updateUser(UpdateUserRequest request);

    /**
     * @param request the request parameters of ValidateEmail  ValidateEmailRequest
     * @return ValidateEmailResponse
     */
    CompletableFuture<ValidateEmailResponse> validateEmail(ValidateEmailRequest request);

}
