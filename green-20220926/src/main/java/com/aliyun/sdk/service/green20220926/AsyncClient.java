// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.green20220926;

import com.aliyun.core.utils.SdkAutoCloseable;
import com.aliyun.sdk.service.green20220926.models.*;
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
     * @param request the request parameters of AddAnswerSample  AddAnswerSampleRequest
     * @return AddAnswerSampleResponse
     */
    CompletableFuture<AddAnswerSampleResponse> addAnswerSample(AddAnswerSampleRequest request);

    /**
     * @param request the request parameters of AddAppAgent  AddAppAgentRequest
     * @return AddAppAgentResponse
     */
    CompletableFuture<AddAppAgentResponse> addAppAgent(AddAppAgentRequest request);

    /**
     * @param request the request parameters of AddAppConfig  AddAppConfigRequest
     * @return AddAppConfigResponse
     */
    CompletableFuture<AddAppConfigResponse> addAppConfig(AddAppConfigRequest request);

    /**
     * @param request the request parameters of AddImageLib  AddImageLibRequest
     * @return AddImageLibResponse
     */
    CompletableFuture<AddImageLibResponse> addImageLib(AddImageLibRequest request);

    /**
     * <b>description</b> :
     * <p>Adds multiple images to an image library. Before calling this operation, call GetUploadInfo to obtain the Object Storage Service (OSS) upload credentials (Host, Policy, Signature, SecurityToken, and Key). Use the credentials to upload images to the returned Host. Finally, pass the Key value returned by GetUploadInfo as the ImgUrl parameter to this operation.</p>
     * 
     * @param request the request parameters of AddImages2Lib  AddImages2LibRequest
     * @return AddImages2LibResponse
     */
    CompletableFuture<AddImages2LibResponse> addImages2Lib(AddImages2LibRequest request);

    /**
     * @param request the request parameters of AddKeywordLib  AddKeywordLibRequest
     * @return AddKeywordLibResponse
     */
    CompletableFuture<AddKeywordLibResponse> addKeywordLib(AddKeywordLibRequest request);

    /**
     * @param request the request parameters of AddKeywords  AddKeywordsRequest
     * @return AddKeywordsResponse
     */
    CompletableFuture<AddKeywordsResponse> addKeywords(AddKeywordsRequest request);

    /**
     * @param request the request parameters of AddKeywordsToLib  AddKeywordsToLibRequest
     * @return AddKeywordsToLibResponse
     */
    CompletableFuture<AddKeywordsToLibResponse> addKeywordsToLib(AddKeywordsToLibRequest request);

    /**
     * @param request the request parameters of CancelStockOssCheckTask  CancelStockOssCheckTaskRequest
     * @return CancelStockOssCheckTaskResponse
     */
    CompletableFuture<CancelStockOssCheckTaskResponse> cancelStockOssCheckTask(CancelStockOssCheckTaskRequest request);

    /**
     * @param request the request parameters of ConfirmAiAppScan  ConfirmAiAppScanRequest
     * @return ConfirmAiAppScanResponse
     */
    CompletableFuture<ConfirmAiAppScanResponse> confirmAiAppScan(ConfirmAiAppScanRequest request);

    /**
     * @param request the request parameters of CopyAppConfig  CopyAppConfigRequest
     * @return CopyAppConfigResponse
     */
    CompletableFuture<CopyAppConfigResponse> copyAppConfig(CopyAppConfigRequest request);

    /**
     * @param request the request parameters of CopyServiceConfig  CopyServiceConfigRequest
     * @return CopyServiceConfigResponse
     */
    CompletableFuture<CopyServiceConfigResponse> copyServiceConfig(CopyServiceConfigRequest request);

    /**
     * @param request the request parameters of CreatStockOssCheckTask  CreatStockOssCheckTaskRequest
     * @return CreatStockOssCheckTaskResponse
     */
    CompletableFuture<CreatStockOssCheckTaskResponse> creatStockOssCheckTask(CreatStockOssCheckTaskRequest request);

    /**
     * @param request the request parameters of CreateAnswerLib  CreateAnswerLibRequest
     * @return CreateAnswerLibResponse
     */
    CompletableFuture<CreateAnswerLibResponse> createAnswerLib(CreateAnswerLibRequest request);

    /**
     * @param request the request parameters of CreateAppConfig  CreateAppConfigRequest
     * @return CreateAppConfigResponse
     */
    CompletableFuture<CreateAppConfigResponse> createAppConfig(CreateAppConfigRequest request);

    /**
     * @param request the request parameters of CreateCallback  CreateCallbackRequest
     * @return CreateCallbackResponse
     */
    CompletableFuture<CreateCallbackResponse> createCallback(CreateCallbackRequest request);

    /**
     * <b>description</b> :
     * <p>Before you call this operation, make sure that the following conditions are met:</p>
     * <ol>
     * <li>You have activated <a href="https://common-buy.aliyun.com/?commodityCode=lvwang_cip_public_cn">Content Moderation Enhanced Edition</a>.</li>
     * <li>You fully understand the <a href="https://help.aliyun.com/document_detail/467826.html?#section-h06-qz6-1pt">billing methods and pricing</a> of Image Moderation Enhanced Edition.</li>
     * <li>For more information about how to use the API operation and its parameters, refer to the <a href="https://help.aliyun.com/document_detail/467829.html">API reference</a>.</li>
     * </ol>
     * 
     * @param request the request parameters of CreateImageLib  CreateImageLibRequest
     * @return CreateImageLibResponse
     */
    CompletableFuture<CreateImageLibResponse> createImageLib(CreateImageLibRequest request);

    /**
     * @param request the request parameters of CreateOnlineTest  CreateOnlineTestRequest
     * @return CreateOnlineTestResponse
     */
    CompletableFuture<CreateOnlineTestResponse> createOnlineTest(CreateOnlineTestRequest request);

    /**
     * @param request the request parameters of CreatePreCheck  CreatePreCheckRequest
     * @return CreatePreCheckResponse
     */
    CompletableFuture<CreatePreCheckResponse> createPreCheck(CreatePreCheckRequest request);

    /**
     * @param request the request parameters of DeleteAnswerLib  DeleteAnswerLibRequest
     * @return DeleteAnswerLibResponse
     */
    CompletableFuture<DeleteAnswerLibResponse> deleteAnswerLib(DeleteAnswerLibRequest request);

    /**
     * @param request the request parameters of DeleteAnswerSample  DeleteAnswerSampleRequest
     * @return DeleteAnswerSampleResponse
     */
    CompletableFuture<DeleteAnswerSampleResponse> deleteAnswerSample(DeleteAnswerSampleRequest request);

    /**
     * @param request the request parameters of DeleteAppAgent  DeleteAppAgentRequest
     * @return DeleteAppAgentResponse
     */
    CompletableFuture<DeleteAppAgentResponse> deleteAppAgent(DeleteAppAgentRequest request);

    /**
     * @param request the request parameters of DeleteCallback  DeleteCallbackRequest
     * @return DeleteCallbackResponse
     */
    CompletableFuture<DeleteCallbackResponse> deleteCallback(DeleteCallbackRequest request);

    /**
     * @param request the request parameters of DeleteFeatureConfig  DeleteFeatureConfigRequest
     * @return DeleteFeatureConfigResponse
     */
    CompletableFuture<DeleteFeatureConfigResponse> deleteFeatureConfig(DeleteFeatureConfigRequest request);

    /**
     * @param request the request parameters of DeleteImagesFromLib  DeleteImagesFromLibRequest
     * @return DeleteImagesFromLibResponse
     */
    CompletableFuture<DeleteImagesFromLibResponse> deleteImagesFromLib(DeleteImagesFromLibRequest request);

    /**
     * @param request the request parameters of DeleteKeyword  DeleteKeywordRequest
     * @return DeleteKeywordResponse
     */
    CompletableFuture<DeleteKeywordResponse> deleteKeyword(DeleteKeywordRequest request);

    /**
     * @param request the request parameters of DeleteKeywordLib  DeleteKeywordLibRequest
     * @return DeleteKeywordLibResponse
     */
    CompletableFuture<DeleteKeywordLibResponse> deleteKeywordLib(DeleteKeywordLibRequest request);

    /**
     * @param request the request parameters of DeleteOnlineTest  DeleteOnlineTestRequest
     * @return DeleteOnlineTestResponse
     */
    CompletableFuture<DeleteOnlineTestResponse> deleteOnlineTest(DeleteOnlineTestRequest request);

    /**
     * @param request the request parameters of DescribeOnlineTestResult  DescribeOnlineTestResultRequest
     * @return DescribeOnlineTestResultResponse
     */
    CompletableFuture<DescribeOnlineTestResultResponse> describeOnlineTestResult(DescribeOnlineTestResultRequest request);

    /**
     * <b>description</b> :
     * <p>API operation must be used in conjunction with the Image Moderation Enhancement Edition API. After you call the Image Moderation Enhancement Edition API, you can call API operation to obtain more scan information. API operation is free of charge.</p>
     * 
     * @param request the request parameters of DescribeOssV2Result  DescribeOssV2ResultRequest
     * @return DescribeOssV2ResultResponse
     */
    CompletableFuture<DescribeOssV2ResultResponse> describeOssV2Result(DescribeOssV2ResultRequest request);

    /**
     * @param request the request parameters of ExportAnswerSample  ExportAnswerSampleRequest
     * @return ExportAnswerSampleResponse
     */
    CompletableFuture<ExportAnswerSampleResponse> exportAnswerSample(ExportAnswerSampleRequest request);

    /**
     * @param request the request parameters of ExportCipStats  ExportCipStatsRequest
     * @return ExportCipStatsResponse
     */
    CompletableFuture<ExportCipStatsResponse> exportCipStats(ExportCipStatsRequest request);

    /**
     * @param request the request parameters of ExportKeyword  ExportKeywordRequest
     * @return ExportKeywordResponse
     */
    CompletableFuture<ExportKeywordResponse> exportKeyword(ExportKeywordRequest request);

    /**
     * @param request the request parameters of ExportOssCheckStat  ExportOssCheckStatRequest
     * @return ExportOssCheckStatResponse
     */
    CompletableFuture<ExportOssCheckStatResponse> exportOssCheckStat(ExportOssCheckStatRequest request);

    /**
     * @param request the request parameters of ExportResult  ExportResultRequest
     * @return ExportResultResponse
     */
    CompletableFuture<ExportResultResponse> exportResult(ExportResultRequest request);

    /**
     * @param request the request parameters of ExportScanResult  ExportScanResultRequest
     * @return ExportScanResultResponse
     */
    CompletableFuture<ExportScanResultResponse> exportScanResult(ExportScanResultRequest request);

    /**
     * @param request the request parameters of ExportTextScanResult  ExportTextScanResultRequest
     * @return ExportTextScanResultResponse
     */
    CompletableFuture<ExportTextScanResultResponse> exportTextScanResult(ExportTextScanResultRequest request);

    /**
     * @param request the request parameters of GetAiAppDetail  GetAiAppDetailRequest
     * @return GetAiAppDetailResponse
     */
    CompletableFuture<GetAiAppDetailResponse> getAiAppDetail(GetAiAppDetailRequest request);

    /**
     * @param request the request parameters of GetAiAppDetailStat  GetAiAppDetailStatRequest
     * @return GetAiAppDetailStatResponse
     */
    CompletableFuture<GetAiAppDetailStatResponse> getAiAppDetailStat(GetAiAppDetailStatRequest request);

    /**
     * @param request the request parameters of GetAiAppDetailTopo  GetAiAppDetailTopoRequest
     * @return GetAiAppDetailTopoResponse
     */
    CompletableFuture<GetAiAppDetailTopoResponse> getAiAppDetailTopo(GetAiAppDetailTopoRequest request);

    /**
     * <b>description</b> :
     * <p>AI applications must be created through the Model Studio or Dify platform. Call chain: ListAiAppByPage (obtain AppId) → GetAiAppDetailTopo (obtain NodeId, NodeName, and NodeType) → GetAiAppNodeDetail.</p>
     * 
     * @param request the request parameters of GetAiAppNodeDetail  GetAiAppNodeDetailRequest
     * @return GetAiAppNodeDetailResponse
     */
    CompletableFuture<GetAiAppNodeDetailResponse> getAiAppNodeDetail(GetAiAppNodeDetailRequest request);

    /**
     * @param request the request parameters of GetAiAppOverview  GetAiAppOverviewRequest
     * @return GetAiAppOverviewResponse
     */
    CompletableFuture<GetAiAppOverviewResponse> getAiAppOverview(GetAiAppOverviewRequest request);

    /**
     * @param request the request parameters of GetAiAppStats  GetAiAppStatsRequest
     * @return GetAiAppStatsResponse
     */
    CompletableFuture<GetAiAppStatsResponse> getAiAppStats(GetAiAppStatsRequest request);

    /**
     * @param request the request parameters of GetAiAppTraceDetail  GetAiAppTraceDetailRequest
     * @return GetAiAppTraceDetailResponse
     */
    CompletableFuture<GetAiAppTraceDetailResponse> getAiAppTraceDetail(GetAiAppTraceDetailRequest request);

    /**
     * @param request the request parameters of GetAnswerImportProgress  GetAnswerImportProgressRequest
     * @return GetAnswerImportProgressResponse
     */
    CompletableFuture<GetAnswerImportProgressResponse> getAnswerImportProgress(GetAnswerImportProgressRequest request);

    /**
     * @param request the request parameters of GetAppConfig  GetAppConfigRequest
     * @return GetAppConfigResponse
     */
    CompletableFuture<GetAppConfigResponse> getAppConfig(GetAppConfigRequest request);

    /**
     * @param request the request parameters of GetBackupBucketsList  GetBackupBucketsListRequest
     * @return GetBackupBucketsListResponse
     */
    CompletableFuture<GetBackupBucketsListResponse> getBackupBucketsList(GetBackupBucketsListRequest request);

    /**
     * @param request the request parameters of GetBackupConfig  GetBackupConfigRequest
     * @return GetBackupConfigResponse
     */
    CompletableFuture<GetBackupConfigResponse> getBackupConfig(GetBackupConfigRequest request);

    /**
     * @param request the request parameters of GetBackupStatus  GetBackupStatusRequest
     * @return GetBackupStatusResponse
     */
    CompletableFuture<GetBackupStatusResponse> getBackupStatus(GetBackupStatusRequest request);

    /**
     * @param request the request parameters of GetBucketsList  GetBucketsListRequest
     * @return GetBucketsListResponse
     */
    CompletableFuture<GetBucketsListResponse> getBucketsList(GetBucketsListRequest request);

    /**
     * @param request the request parameters of GetCipStats  GetCipStatsRequest
     * @return GetCipStatsResponse
     */
    CompletableFuture<GetCipStatsResponse> getCipStats(GetCipStatsRequest request);

    /**
     * @param request the request parameters of GetExecuteTime  GetExecuteTimeRequest
     * @return GetExecuteTimeResponse
     */
    CompletableFuture<GetExecuteTimeResponse> getExecuteTime(GetExecuteTimeRequest request);

    /**
     * @param request the request parameters of GetFeatureConfig  GetFeatureConfigRequest
     * @return GetFeatureConfigResponse
     */
    CompletableFuture<GetFeatureConfigResponse> getFeatureConfig(GetFeatureConfigRequest request);

    /**
     * @param request the request parameters of GetGuardLogStats  GetGuardLogStatsRequest
     * @return GetGuardLogStatsResponse
     */
    CompletableFuture<GetGuardLogStatsResponse> getGuardLogStats(GetGuardLogStatsRequest request);

    /**
     * @param request the request parameters of GetGuardStatus  GetGuardStatusRequest
     * @return GetGuardStatusResponse
     */
    CompletableFuture<GetGuardStatusResponse> getGuardStatus(GetGuardStatusRequest request);

    /**
     * @param request the request parameters of GetImageSceneLabelConf  GetImageSceneLabelConfRequest
     * @return GetImageSceneLabelConfResponse
     */
    CompletableFuture<GetImageSceneLabelConfResponse> getImageSceneLabelConf(GetImageSceneLabelConfRequest request);

    /**
     * @param request the request parameters of GetImageSceneLabelListConf  GetImageSceneLabelListConfRequest
     * @return GetImageSceneLabelListConfResponse
     */
    CompletableFuture<GetImageSceneLabelListConfResponse> getImageSceneLabelListConf(GetImageSceneLabelListConfRequest request);

    /**
     * @param request the request parameters of GetJobNameList  GetJobNameListRequest
     * @return GetJobNameListResponse
     */
    CompletableFuture<GetJobNameListResponse> getJobNameList(GetJobNameListRequest request);

    /**
     * @param request the request parameters of GetKeywordImportResult  GetKeywordImportResultRequest
     * @return GetKeywordImportResultResponse
     */
    CompletableFuture<GetKeywordImportResultResponse> getKeywordImportResult(GetKeywordImportResultRequest request);

    /**
     * @param request the request parameters of GetKeywordLib  GetKeywordLibRequest
     * @return GetKeywordLibResponse
     */
    CompletableFuture<GetKeywordLibResponse> getKeywordLib(GetKeywordLibRequest request);

    /**
     * <b>description</b> :
     * <p>Queries the freezing disposal results of OSS detection tasks.
     * Prerequisites: Before calling this operation, you must call CreatStockOssCheckTask to create an OSS inventory detection task and generate freezing results. Then, call GetStockOssCheckTasksList to obtain an available TaskId and pass it as a query parameter to this operation.</p>
     * 
     * @param request the request parameters of GetOssCheckFreezeResult  GetOssCheckFreezeResultRequest
     * @return GetOssCheckFreezeResultResponse
     */
    CompletableFuture<GetOssCheckFreezeResultResponse> getOssCheckFreezeResult(GetOssCheckFreezeResultRequest request);

    /**
     * @param request the request parameters of GetOssCheckResultDetail  GetOssCheckResultDetailRequest
     * @return GetOssCheckResultDetailResponse
     */
    CompletableFuture<GetOssCheckResultDetailResponse> getOssCheckResultDetail(GetOssCheckResultDetailRequest request);

    /**
     * @param request the request parameters of GetOssCheckStat  GetOssCheckStatRequest
     * @return GetOssCheckStatResponse
     */
    CompletableFuture<GetOssCheckStatResponse> getOssCheckStat(GetOssCheckStatRequest request);

    /**
     * @param request the request parameters of GetOssCheckStatus  GetOssCheckStatusRequest
     * @return GetOssCheckStatusResponse
     */
    CompletableFuture<GetOssCheckStatusResponse> getOssCheckStatus(GetOssCheckStatusRequest request);

    /**
     * @param request the request parameters of GetOssCheckTaskInfo  GetOssCheckTaskInfoRequest
     * @return GetOssCheckTaskInfoResponse
     */
    CompletableFuture<GetOssCheckTaskInfoResponse> getOssCheckTaskInfo(GetOssCheckTaskInfoRequest request);

    /**
     * @param request the request parameters of GetPromptTestResult  GetPromptTestResultRequest
     * @return GetPromptTestResultResponse
     */
    CompletableFuture<GetPromptTestResultResponse> getPromptTestResult(GetPromptTestResultRequest request);

    /**
     * @param request the request parameters of GetQpsStats  GetQpsStatsRequest
     * @return GetQpsStatsResponse
     */
    CompletableFuture<GetQpsStatsResponse> getQpsStats(GetQpsStatsRequest request);

    /**
     * @param request the request parameters of GetRiskStats  GetRiskStatsRequest
     * @return GetRiskStatsResponse
     */
    CompletableFuture<GetRiskStatsResponse> getRiskStats(GetRiskStatsRequest request);

    /**
     * @param request the request parameters of GetScanNum  GetScanNumRequest
     * @return GetScanNumResponse
     */
    CompletableFuture<GetScanNumResponse> getScanNum(GetScanNumRequest request);

    /**
     * @param request the request parameters of GetScanResult  GetScanResultRequest
     * @return GetScanResultResponse
     */
    CompletableFuture<GetScanResultResponse> getScanResult(GetScanResultRequest request);

    /**
     * @param request the request parameters of GetServiceConf  GetServiceConfRequest
     * @return GetServiceConfResponse
     */
    CompletableFuture<GetServiceConfResponse> getServiceConf(GetServiceConfRequest request);

    /**
     * @param request the request parameters of GetServiceConfig  GetServiceConfigRequest
     * @return GetServiceConfigResponse
     */
    CompletableFuture<GetServiceConfigResponse> getServiceConfig(GetServiceConfigRequest request);

    /**
     * @param request the request parameters of GetServiceLabelConfig  GetServiceLabelConfigRequest
     * @return GetServiceLabelConfigResponse
     */
    CompletableFuture<GetServiceLabelConfigResponse> getServiceLabelConfig(GetServiceLabelConfigRequest request);

    /**
     * @param request the request parameters of GetStockOssCheckTasksList  GetStockOssCheckTasksListRequest
     * @return GetStockOssCheckTasksListResponse
     */
    CompletableFuture<GetStockOssCheckTasksListResponse> getStockOssCheckTasksList(GetStockOssCheckTasksListRequest request);

    /**
     * @param request the request parameters of GetTextScanResult  GetTextScanResultRequest
     * @return GetTextScanResultResponse
     */
    CompletableFuture<GetTextScanResultResponse> getTextScanResult(GetTextScanResultRequest request);

    /**
     * <b>description</b> :
     * <p>API operation must be used in conjunction with the enhanced image moderation API. After you call the enhanced image moderation API, you can call API operation to retrieve additional detection information. API operation is free of charge.</p>
     * 
     * @param request the request parameters of GetTuneProposalById  GetTuneProposalByIdRequest
     * @return GetTuneProposalByIdResponse
     */
    CompletableFuture<GetTuneProposalByIdResponse> getTuneProposalById(GetTuneProposalByIdRequest request);

    /**
     * @param request the request parameters of GetUploadContent  GetUploadContentRequest
     * @return GetUploadContentResponse
     */
    CompletableFuture<GetUploadContentResponse> getUploadContent(GetUploadContentRequest request);

    /**
     * @param request the request parameters of GetUploadInfo  GetUploadInfoRequest
     * @return GetUploadInfoResponse
     */
    CompletableFuture<GetUploadInfoResponse> getUploadInfo(GetUploadInfoRequest request);

    /**
     * @param request the request parameters of GetUploadLink  GetUploadLinkRequest
     * @return GetUploadLinkResponse
     */
    CompletableFuture<GetUploadLinkResponse> getUploadLink(GetUploadLinkRequest request);

    /**
     * @param request the request parameters of GetUserBuyStatus  GetUserBuyStatusRequest
     * @return GetUserBuyStatusResponse
     */
    CompletableFuture<GetUserBuyStatusResponse> getUserBuyStatus(GetUserBuyStatusRequest request);

    /**
     * @param request the request parameters of InitAiAppScan  InitAiAppScanRequest
     * @return InitAiAppScanResponse
     */
    CompletableFuture<InitAiAppScanResponse> initAiAppScan(InitAiAppScanRequest request);

    /**
     * @param request the request parameters of ListAiAppByPage  ListAiAppByPageRequest
     * @return ListAiAppByPageResponse
     */
    CompletableFuture<ListAiAppByPageResponse> listAiAppByPage(ListAiAppByPageRequest request);

    /**
     * @param request the request parameters of ListAiAppRiskEvent  ListAiAppRiskEventRequest
     * @return ListAiAppRiskEventResponse
     */
    CompletableFuture<ListAiAppRiskEventResponse> listAiAppRiskEvent(ListAiAppRiskEventRequest request);

    /**
     * @param request the request parameters of ListAiAppRiskEventByPage  ListAiAppRiskEventByPageRequest
     * @return ListAiAppRiskEventByPageResponse
     */
    CompletableFuture<ListAiAppRiskEventByPageResponse> listAiAppRiskEventByPage(ListAiAppRiskEventByPageRequest request);

    /**
     * @param request the request parameters of ListAiAppWarningByPage  ListAiAppWarningByPageRequest
     * @return ListAiAppWarningByPageResponse
     */
    CompletableFuture<ListAiAppWarningByPageResponse> listAiAppWarningByPage(ListAiAppWarningByPageRequest request);

    /**
     * @param request the request parameters of ListAnswerLib  ListAnswerLibRequest
     * @return ListAnswerLibResponse
     */
    CompletableFuture<ListAnswerLibResponse> listAnswerLib(ListAnswerLibRequest request);

    /**
     * @param request the request parameters of ListAppConfigHistory  ListAppConfigHistoryRequest
     * @return ListAppConfigHistoryResponse
     */
    CompletableFuture<ListAppConfigHistoryResponse> listAppConfigHistory(ListAppConfigHistoryRequest request);

    /**
     * @param request the request parameters of ListAppConfigs  ListAppConfigsRequest
     * @return ListAppConfigsResponse
     */
    CompletableFuture<ListAppConfigsResponse> listAppConfigs(ListAppConfigsRequest request);

    /**
     * @param request the request parameters of ListCallback  ListCallbackRequest
     * @return ListCallbackResponse
     */
    CompletableFuture<ListCallbackResponse> listCallback(ListCallbackRequest request);

    /**
     * @param request the request parameters of ListGuardAccess  ListGuardAccessRequest
     * @return ListGuardAccessResponse
     */
    CompletableFuture<ListGuardAccessResponse> listGuardAccess(ListGuardAccessRequest request);

    /**
     * @param request the request parameters of ListImageLib  ListImageLibRequest
     * @return ListImageLibResponse
     */
    CompletableFuture<ListImageLibResponse> listImageLib(ListImageLibRequest request);

    /**
     * @param request the request parameters of ListImagesFromLib  ListImagesFromLibRequest
     * @return ListImagesFromLibResponse
     */
    CompletableFuture<ListImagesFromLibResponse> listImagesFromLib(ListImagesFromLibRequest request);

    /**
     * @param request the request parameters of ListKeywordLibs  ListKeywordLibsRequest
     * @return ListKeywordLibsResponse
     */
    CompletableFuture<ListKeywordLibsResponse> listKeywordLibs(ListKeywordLibsRequest request);

    /**
     * @param request the request parameters of ListKeywords  ListKeywordsRequest
     * @return ListKeywordsResponse
     */
    CompletableFuture<ListKeywordsResponse> listKeywords(ListKeywordsRequest request);

    /**
     * @param request the request parameters of ListOssCheckResult  ListOssCheckResultRequest
     * @return ListOssCheckResultResponse
     */
    CompletableFuture<ListOssCheckResultResponse> listOssCheckResult(ListOssCheckResultRequest request);

    /**
     * @param request the request parameters of ListServiceConfigs  ListServiceConfigsRequest
     * @return ListServiceConfigsResponse
     */
    CompletableFuture<ListServiceConfigsResponse> listServiceConfigs(ListServiceConfigsRequest request);

    /**
     * @param request the request parameters of LlmStreamChat  LlmStreamChatRequest
     * @return LlmStreamChatResponse
     */
    CompletableFuture<LlmStreamChatResponse> llmStreamChat(LlmStreamChatRequest request);

    ResponseIterable<LlmStreamChatResponseBody> llmStreamChatWithResponseIterable(LlmStreamChatRequest request);

    /**
     * <b>description</b> :
     * <p>This API operation is free of charge. Set the query interval to 30 seconds (that is, query the results 30 seconds after submitting the asynchronous detection task). The maximum interval must not exceed 24 hours. Otherwise, the results are automatically deleted.</p>
     * 
     * @param request the request parameters of MarkOssV2Result  MarkOssV2ResultRequest
     * @return MarkOssV2ResultResponse
     */
    CompletableFuture<MarkOssV2ResultResponse> markOssV2Result(MarkOssV2ResultRequest request);

    /**
     * @param request the request parameters of ModifyAnswerLib  ModifyAnswerLibRequest
     * @return ModifyAnswerLibResponse
     */
    CompletableFuture<ModifyAnswerLibResponse> modifyAnswerLib(ModifyAnswerLibRequest request);

    /**
     * @param request the request parameters of ModifyAppAgent  ModifyAppAgentRequest
     * @return ModifyAppAgentResponse
     */
    CompletableFuture<ModifyAppAgentResponse> modifyAppAgent(ModifyAppAgentRequest request);

    /**
     * @param request the request parameters of ModifyAppInfo  ModifyAppInfoRequest
     * @return ModifyAppInfoResponse
     */
    CompletableFuture<ModifyAppInfoResponse> modifyAppInfo(ModifyAppInfoRequest request);

    /**
     * @param request the request parameters of ModifyCallback  ModifyCallbackRequest
     * @return ModifyCallbackResponse
     */
    CompletableFuture<ModifyCallbackResponse> modifyCallback(ModifyCallbackRequest request);

    /**
     * <b>description</b> :
     * <p>Prerequisites: Before you call ModifyFeatureConfig, call GetFeatureConfig to query valid Type and Field combinations and their corresponding Config structures. Submit modifications based on the query results to prevent configuration update failures caused by invalid combinations.</p>
     * 
     * @param request the request parameters of ModifyFeatureConfig  ModifyFeatureConfigRequest
     * @return ModifyFeatureConfigResponse
     */
    CompletableFuture<ModifyFeatureConfigResponse> modifyFeatureConfig(ModifyFeatureConfigRequest request);

    /**
     * @param request the request parameters of ModifyServiceInfo  ModifyServiceInfoRequest
     * @return ModifyServiceInfoResponse
     */
    CompletableFuture<ModifyServiceInfoResponse> modifyServiceInfo(ModifyServiceInfoRequest request);

    /**
     * @param request the request parameters of OssCheckResultList  OssCheckResultListRequest
     * @return OssCheckResultListResponse
     */
    CompletableFuture<OssCheckResultListResponse> ossCheckResultList(OssCheckResultListRequest request);

    /**
     * @param request the request parameters of PublishAppConfig  PublishAppConfigRequest
     * @return PublishAppConfigResponse
     */
    CompletableFuture<PublishAppConfigResponse> publishAppConfig(PublishAppConfigRequest request);

    /**
     * @param request the request parameters of QueryAnswerSampleByPage  QueryAnswerSampleByPageRequest
     * @return QueryAnswerSampleByPageResponse
     */
    CompletableFuture<QueryAnswerSampleByPageResponse> queryAnswerSampleByPage(QueryAnswerSampleByPageRequest request);

    /**
     * @param request the request parameters of QueryCallback  QueryCallbackRequest
     * @return QueryCallbackResponse
     */
    CompletableFuture<QueryCallbackResponse> queryCallback(QueryCallbackRequest request);

    /**
     * @param request the request parameters of QueryCallbackByPage  QueryCallbackByPageRequest
     * @return QueryCallbackByPageResponse
     */
    CompletableFuture<QueryCallbackByPageResponse> queryCallbackByPage(QueryCallbackByPageRequest request);

    /**
     * @param request the request parameters of QueryLabelConfig  QueryLabelConfigRequest
     * @return QueryLabelConfigResponse
     */
    CompletableFuture<QueryLabelConfigResponse> queryLabelConfig(QueryLabelConfigRequest request);

    /**
     * @param request the request parameters of RecoverAppConfigHistory  RecoverAppConfigHistoryRequest
     * @return RecoverAppConfigHistoryResponse
     */
    CompletableFuture<RecoverAppConfigHistoryResponse> recoverAppConfigHistory(RecoverAppConfigHistoryRequest request);

    /**
     * @param request the request parameters of StopOnlineTest  StopOnlineTestRequest
     * @return StopOnlineTestResponse
     */
    CompletableFuture<StopOnlineTestResponse> stopOnlineTest(StopOnlineTestRequest request);

    /**
     * @param request the request parameters of UpdateAiAppScanStatus  UpdateAiAppScanStatusRequest
     * @return UpdateAiAppScanStatusResponse
     */
    CompletableFuture<UpdateAiAppScanStatusResponse> updateAiAppScanStatus(UpdateAiAppScanStatusRequest request);

    /**
     * @param request the request parameters of UpdateBackupConfig  UpdateBackupConfigRequest
     * @return UpdateBackupConfigResponse
     */
    CompletableFuture<UpdateBackupConfigResponse> updateBackupConfig(UpdateBackupConfigRequest request);

    /**
     * @param request the request parameters of UpdateEventStatus  UpdateEventStatusRequest
     * @return UpdateEventStatusResponse
     */
    CompletableFuture<UpdateEventStatusResponse> updateEventStatus(UpdateEventStatusRequest request);

    /**
     * @param request the request parameters of UpdateImageLib  UpdateImageLibRequest
     * @return UpdateImageLibResponse
     */
    CompletableFuture<UpdateImageLibResponse> updateImageLib(UpdateImageLibRequest request);

    /**
     * @param request the request parameters of UpdateImageLibFreeInspection  UpdateImageLibFreeInspectionRequest
     * @return UpdateImageLibFreeInspectionResponse
     */
    CompletableFuture<UpdateImageLibFreeInspectionResponse> updateImageLibFreeInspection(UpdateImageLibFreeInspectionRequest request);

    /**
     * @param request the request parameters of UpdateKeywordLib  UpdateKeywordLibRequest
     * @return UpdateKeywordLibResponse
     */
    CompletableFuture<UpdateKeywordLibResponse> updateKeywordLib(UpdateKeywordLibRequest request);

    /**
     * @param request the request parameters of UpdateMetaLog  UpdateMetaLogRequest
     * @return UpdateMetaLogResponse
     */
    CompletableFuture<UpdateMetaLogResponse> updateMetaLog(UpdateMetaLogRequest request);

    /**
     * @param request the request parameters of UpdateOssCheckResultsBatchFeedback  UpdateOssCheckResultsBatchFeedbackRequest
     * @return UpdateOssCheckResultsBatchFeedbackResponse
     */
    CompletableFuture<UpdateOssCheckResultsBatchFeedbackResponse> updateOssCheckResultsBatchFeedback(UpdateOssCheckResultsBatchFeedbackRequest request);

    /**
     * @param request the request parameters of UpdateOssCheckResultsFeedBack  UpdateOssCheckResultsFeedBackRequest
     * @return UpdateOssCheckResultsFeedBackResponse
     */
    CompletableFuture<UpdateOssCheckResultsFeedBackResponse> updateOssCheckResultsFeedBack(UpdateOssCheckResultsFeedBackRequest request);

    /**
     * @param request the request parameters of UpdateOssCheckResultsFreeze  UpdateOssCheckResultsFreezeRequest
     * @return UpdateOssCheckResultsFreezeResponse
     */
    CompletableFuture<UpdateOssCheckResultsFreezeResponse> updateOssCheckResultsFreeze(UpdateOssCheckResultsFreezeRequest request);

    /**
     * @param request the request parameters of UpdateOssCheckResultsUnfreeze  UpdateOssCheckResultsUnfreezeRequest
     * @return UpdateOssCheckResultsUnfreezeResponse
     */
    CompletableFuture<UpdateOssCheckResultsUnfreezeResponse> updateOssCheckResultsUnfreeze(UpdateOssCheckResultsUnfreezeRequest request);

    /**
     * @param request the request parameters of UpdateScanResultFeedback  UpdateScanResultFeedbackRequest
     * @return UpdateScanResultFeedbackResponse
     */
    CompletableFuture<UpdateScanResultFeedbackResponse> updateScanResultFeedback(UpdateScanResultFeedbackRequest request);

    /**
     * @param request the request parameters of UpdateServiceConfig  UpdateServiceConfigRequest
     * @return UpdateServiceConfigResponse
     */
    CompletableFuture<UpdateServiceConfigResponse> updateServiceConfig(UpdateServiceConfigRequest request);

}
