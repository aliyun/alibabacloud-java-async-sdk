// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.sophonsoar20220728;

import com.aliyun.core.utils.SdkAutoCloseable;
import com.aliyun.sdk.service.sophonsoar20220728.models.*;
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
     * @param request the request parameters of ComparePlaybooks  ComparePlaybooksRequest
     * @return ComparePlaybooksResponse
     */
    CompletableFuture<ComparePlaybooksResponse> comparePlaybooks(ComparePlaybooksRequest request);

    /**
     * <b>description</b> :
     * <p>Before you use this operation, make sure that you fully understand the billing method &lt;props=&quot;china&quot;&gt;and <a href="https://www.aliyun.com/price/product#/sas/detail/sas">pricing</a> of the Security Orchestration Automation Response (SOAR) product (threat analysis and response log ingestion traffic).</p>
     * 
     * @param request the request parameters of ConvertPlaybook  ConvertPlaybookRequest
     * @return ConvertPlaybookResponse
     */
    CompletableFuture<ConvertPlaybookResponse> convertPlaybook(ConvertPlaybookRequest request);

    /**
     * <b>description</b> :
     * <p>Before using this operation, make sure that you fully understand the billing method &lt;props=&quot;china&quot;&gt;and <a href="https://www.aliyun.com/price/product#/sas/detail/sas">pricing</a> of the response orchestration product (threat analysis and response log ingestion traffic).</p>
     * 
     * @param request the request parameters of CopyPlaybook  CopyPlaybookRequest
     * @return CopyPlaybookResponse
     */
    CompletableFuture<CopyPlaybookResponse> copyPlaybook(CopyPlaybookRequest request);

    /**
     * @param request the request parameters of CreatePlaybook  CreatePlaybookRequest
     * @return CreatePlaybookResponse
     */
    CompletableFuture<CreatePlaybookResponse> createPlaybook(CreatePlaybookRequest request);

    /**
     * @param request the request parameters of DebugPlaybook  DebugPlaybookRequest
     * @return DebugPlaybookResponse
     */
    CompletableFuture<DebugPlaybookResponse> debugPlaybook(DebugPlaybookRequest request);

    /**
     * @param request the request parameters of DeleteComponentAsset  DeleteComponentAssetRequest
     * @return DeleteComponentAssetResponse
     */
    CompletableFuture<DeleteComponentAssetResponse> deleteComponentAsset(DeleteComponentAssetRequest request);

    /**
     * @param request the request parameters of DeletePlaybook  DeletePlaybookRequest
     * @return DeletePlaybookResponse
     */
    CompletableFuture<DeletePlaybookResponse> deletePlaybook(DeletePlaybookRequest request);

    /**
     * <b>description</b> :
     * <p>Before you call this operation, make sure that you fully understand the billing methods and <a href="https://www.aliyun.com/price/product#/sas/detail/sas">pricing</a> of the response orchestration feature (that is, the log ingestion traffic of Cloud Threat Detection and Response).</p>
     * 
     * @param request the request parameters of DescribeApiList  DescribeApiListRequest
     * @return DescribeApiListResponse
     */
    CompletableFuture<DescribeApiListResponse> describeApiList(DescribeApiListRequest request);

    /**
     * <b>description</b> :
     * <p>Before you call this operation, you must activate the Cloud Threat Detection and Response (CTDR) service in Security Center. You can obtain the component name by calling the DescribeComponentList operation. When you call this operation, you must provide the PlaybookUuid of the playbook.</p>
     * 
     * @param request the request parameters of DescribeComponentAssetForm  DescribeComponentAssetFormRequest
     * @return DescribeComponentAssetFormResponse
     */
    CompletableFuture<DescribeComponentAssetFormResponse> describeComponentAssetForm(DescribeComponentAssetFormRequest request);

    /**
     * @param request the request parameters of DescribeComponentAssets  DescribeComponentAssetsRequest
     * @return DescribeComponentAssetsResponse
     */
    CompletableFuture<DescribeComponentAssetsResponse> describeComponentAssets(DescribeComponentAssetsRequest request);

    /**
     * @param request the request parameters of DescribeComponentList  DescribeComponentListRequest
     * @return DescribeComponentListResponse
     */
    CompletableFuture<DescribeComponentListResponse> describeComponentList(DescribeComponentListRequest request);

    /**
     * @param request the request parameters of DescribeComponentPlaybook  DescribeComponentPlaybookRequest
     * @return DescribeComponentPlaybookResponse
     */
    CompletableFuture<DescribeComponentPlaybookResponse> describeComponentPlaybook(DescribeComponentPlaybookRequest request);

    /**
     * <b>description</b> :
     * <p>When you call this operation, include the view type parameter RoleType in the request to specify the account scope of the query. A value of <strong>0</strong> indicates the current Alibaba Cloud account view, and <strong>1</strong> indicates the view of all accounts in the enterprise. This parameter is not listed in the request parameters. Explicitly pass this parameter with the values described above.</p>
     * 
     * @param request the request parameters of DescribeComponentsJs  DescribeComponentsJsRequest
     * @return DescribeComponentsJsResponse
     */
    CompletableFuture<DescribeComponentsJsResponse> describeComponentsJs(DescribeComponentsJsRequest request);

    /**
     * <b>description</b> :
     * <p>When you call this operation, the request must include the RoleType parameter to specify the account scope for the query: <strong>0</strong> indicates the current Alibaba Cloud account view, and <strong>1</strong> indicates the view of all accounts in the enterprise. This parameter is not listed in the request parameters. Explicitly pass this parameter with one of the preceding values.</p>
     * 
     * @param request the request parameters of DescribeDistinctReleases  DescribeDistinctReleasesRequest
     * @return DescribeDistinctReleasesResponse
     */
    CompletableFuture<DescribeDistinctReleasesResponse> describeDistinctReleases(DescribeDistinctReleasesRequest request);

    /**
     * @param request the request parameters of DescribeEnumItems  DescribeEnumItemsRequest
     * @return DescribeEnumItemsResponse
     */
    CompletableFuture<DescribeEnumItemsResponse> describeEnumItems(DescribeEnumItemsRequest request);

    /**
     * @param request the request parameters of DescribeExecutePlaybooks  DescribeExecutePlaybooksRequest
     * @return DescribeExecutePlaybooksResponse
     */
    CompletableFuture<DescribeExecutePlaybooksResponse> describeExecutePlaybooks(DescribeExecutePlaybooksRequest request);

    /**
     * <b>description</b> :
     * <p>When you call this operation, the request must include the RoleType parameter to specify the account scope covered by the query. A value of <strong>0</strong> indicates the view of the current Alibaba Cloud account, and a value of <strong>1</strong> indicates the view of all accounts in the enterprise. This parameter is not listed separately in the request parameter list. Explicitly pass this parameter with the preceding values.</p>
     * 
     * @param request the request parameters of DescribeField  DescribeFieldRequest
     * @return DescribeFieldResponse
     */
    CompletableFuture<DescribeFieldResponse> describeField(DescribeFieldRequest request);

    /**
     * <b>description</b> :
     * <p>Before using this operation, make sure that you fully understand the billing method &lt;props=&quot;china&quot;&gt;and <a href="https://www.aliyun.com/price/product#/sas/detail/sas">pricing</a> of the response orchestration product (threat analysis and response log ingestion traffic).</p>
     * 
     * @param request the request parameters of DescribeGroupProductions  DescribeGroupProductionsRequest
     * @return DescribeGroupProductionsResponse
     */
    CompletableFuture<DescribeGroupProductionsResponse> describeGroupProductions(DescribeGroupProductionsRequest request);

    /**
     * @param request the request parameters of DescribeLatestRecordSchema  DescribeLatestRecordSchemaRequest
     * @return DescribeLatestRecordSchemaResponse
     */
    CompletableFuture<DescribeLatestRecordSchemaResponse> describeLatestRecordSchema(DescribeLatestRecordSchemaRequest request);

    /**
     * @param request the request parameters of DescribeNodeParamTags  DescribeNodeParamTagsRequest
     * @return DescribeNodeParamTagsResponse
     */
    CompletableFuture<DescribeNodeParamTagsResponse> describeNodeParamTags(DescribeNodeParamTagsRequest request);

    /**
     * <b>description</b> :
     * <p>Before using this operation, make sure that you fully understand the billing method &lt;props=&quot;china&quot;&gt;and <a href="https://www.aliyun.com/price/product#/sas/detail/sas">pricing</a> of the response orchestration product (threat analysis and response log ingestion traffic).</p>
     * 
     * @param request the request parameters of DescribeNotifyTemplateList  DescribeNotifyTemplateListRequest
     * @return DescribeNotifyTemplateListResponse
     */
    CompletableFuture<DescribeNotifyTemplateListResponse> describeNotifyTemplateList(DescribeNotifyTemplateListRequest request);

    /**
     * <b>description</b> :
     * <p>Before using this operation, make sure that you fully understand the billing method &lt;props=&quot;china&quot;&gt;and <a href="https://www.aliyun.com/price/product#/sas/detail/sas">pricing</a> of the response orchestration product (threat analysis and response log ingestion traffic).</p>
     * 
     * @param request the request parameters of DescribeOpenApiInfo  DescribeOpenApiInfoRequest
     * @return DescribeOpenApiInfoResponse
     */
    CompletableFuture<DescribeOpenApiInfoResponse> describeOpenApiInfo(DescribeOpenApiInfoRequest request);

    /**
     * <b>description</b> :
     * <p>Before using this operation, make sure that you fully understand the billing method &lt;props=&quot;china&quot;&gt;and <a href="https://www.aliyun.com/price/product#/sas/detail/sas">pricing</a> of the response orchestration product (threat analysis and response log ingestion traffic).</p>
     * 
     * @param request the request parameters of DescribeOpenApiList  DescribeOpenApiListRequest
     * @return DescribeOpenApiListResponse
     */
    CompletableFuture<DescribeOpenApiListResponse> describeOpenApiList(DescribeOpenApiListRequest request);

    /**
     * @param request the request parameters of DescribePlaybook  DescribePlaybookRequest
     * @return DescribePlaybookResponse
     */
    CompletableFuture<DescribePlaybookResponse> describePlaybook(DescribePlaybookRequest request);

    /**
     * @param request the request parameters of DescribePlaybookInputOutput  DescribePlaybookInputOutputRequest
     * @return DescribePlaybookInputOutputResponse
     */
    CompletableFuture<DescribePlaybookInputOutputResponse> describePlaybookInputOutput(DescribePlaybookInputOutputRequest request);

    /**
     * @param request the request parameters of DescribePlaybookMetrics  DescribePlaybookMetricsRequest
     * @return DescribePlaybookMetricsResponse
     */
    CompletableFuture<DescribePlaybookMetricsResponse> describePlaybookMetrics(DescribePlaybookMetricsRequest request);

    /**
     * @param request the request parameters of DescribePlaybookNodesOutput  DescribePlaybookNodesOutputRequest
     * @return DescribePlaybookNodesOutputResponse
     */
    CompletableFuture<DescribePlaybookNodesOutputResponse> describePlaybookNodesOutput(DescribePlaybookNodesOutputRequest request);

    /**
     * @param request the request parameters of DescribePlaybookNumberMetrics  DescribePlaybookNumberMetricsRequest
     * @return DescribePlaybookNumberMetricsResponse
     */
    CompletableFuture<DescribePlaybookNumberMetricsResponse> describePlaybookNumberMetrics(DescribePlaybookNumberMetricsRequest request);

    /**
     * @param request the request parameters of DescribePlaybookReleases  DescribePlaybookReleasesRequest
     * @return DescribePlaybookReleasesResponse
     */
    CompletableFuture<DescribePlaybookReleasesResponse> describePlaybookReleases(DescribePlaybookReleasesRequest request);

    /**
     * <b>description</b> :
     * <p>Before you call this operation, make sure that you fully understand the billing methods of the response orchestration feature (specifically, the log ingestion traffic of Cloud Threat Detection and Response (CTDR))&lt;props=&quot;china&quot;&gt; and <a href="https://www.aliyun.com/price/product#/sas/detail/sas">pricing</a>.</p>
     * 
     * @param request the request parameters of DescribePlaybooks  DescribePlaybooksRequest
     * @return DescribePlaybooksResponse
     */
    CompletableFuture<DescribePlaybooksResponse> describePlaybooks(DescribePlaybooksRequest request);

    /**
     * @param request the request parameters of DescribePopApi  DescribePopApiRequest
     * @return DescribePopApiResponse
     */
    CompletableFuture<DescribePopApiResponse> describePopApi(DescribePopApiRequest request);

    /**
     * <b>description</b> :
     * <p>Before using this operation, make sure that you fully understand the billing method &lt;props=&quot;china&quot;&gt;and <a href="https://www.aliyun.com/price/product#/sas/detail/sas">pricing</a> of the response orchestration product (threat analysis and response log ingestion traffic).</p>
     * 
     * @param request the request parameters of DescribeProcessStatistics  DescribeProcessStatisticsRequest
     * @return DescribeProcessStatisticsResponse
     */
    CompletableFuture<DescribeProcessStatisticsResponse> describeProcessStatistics(DescribeProcessStatisticsRequest request);

    /**
     * @param request the request parameters of DescribeProcessTaskCount  DescribeProcessTaskCountRequest
     * @return DescribeProcessTaskCountResponse
     */
    CompletableFuture<DescribeProcessTaskCountResponse> describeProcessTaskCount(DescribeProcessTaskCountRequest request);

    /**
     * <b>description</b> :
     * <p>Queries the list of response tasks in Security Orchestration, Automation, and Response (SOAR). You can filter the results by entity, task status, response source, cloud service, and response scenario. The results are paginated.
     * Before calling this operation, make sure that you fully understand the billing methods &lt;props=&quot;china&quot;&gt;and <a href="https://www.aliyun.com/price/product#/sas/detail/sas">pricing</a> of the SOAR feature (specifically, the log ingestion traffic of Cloud Threat Detection and Response).</p>
     * 
     * @param request the request parameters of DescribeProcessTasks  DescribeProcessTasksRequest
     * @return DescribeProcessTasksResponse
     */
    CompletableFuture<DescribeProcessTasksResponse> describeProcessTasks(DescribeProcessTasksRequest request);

    /**
     * @param request the request parameters of DescribeSoarRecordActionOutputList  DescribeSoarRecordActionOutputListRequest
     * @return DescribeSoarRecordActionOutputListResponse
     */
    CompletableFuture<DescribeSoarRecordActionOutputListResponse> describeSoarRecordActionOutputList(DescribeSoarRecordActionOutputListRequest request);

    /**
     * @param request the request parameters of DescribeSoarRecordInOutput  DescribeSoarRecordInOutputRequest
     * @return DescribeSoarRecordInOutputResponse
     */
    CompletableFuture<DescribeSoarRecordInOutputResponse> describeSoarRecordInOutput(DescribeSoarRecordInOutputRequest request);

    /**
     * @param request the request parameters of DescribeSoarRecords  DescribeSoarRecordsRequest
     * @return DescribeSoarRecordsResponse
     */
    CompletableFuture<DescribeSoarRecordsResponse> describeSoarRecords(DescribeSoarRecordsRequest request);

    /**
     * @param request the request parameters of DescribeSoarTaskAndActions  DescribeSoarTaskAndActionsRequest
     * @return DescribeSoarTaskAndActionsResponse
     */
    CompletableFuture<DescribeSoarTaskAndActionsResponse> describeSoarTaskAndActions(DescribeSoarTaskAndActionsRequest request);

    /**
     * @param request the request parameters of DescribeSophonCommands  DescribeSophonCommandsRequest
     * @return DescribeSophonCommandsResponse
     */
    CompletableFuture<DescribeSophonCommandsResponse> describeSophonCommands(DescribeSophonCommandsRequest request);

    /**
     * <b>description</b> :
     * <p>Before using this operation, make sure that you fully understand the billing method &lt;props=&quot;china&quot;&gt;and <a href="https://www.aliyun.com/price/product#/sas/detail/sas">pricing</a> of the response orchestration product (threat analysis and response log ingestion traffic).</p>
     * 
     * @param request the request parameters of DescribeVendorApiList  DescribeVendorApiListRequest
     * @return DescribeVendorApiListResponse
     */
    CompletableFuture<DescribeVendorApiListResponse> describeVendorApiList(DescribeVendorApiListRequest request);

    /**
     * @param request the request parameters of DescriberPython3ScriptLogs  DescriberPython3ScriptLogsRequest
     * @return DescriberPython3ScriptLogsResponse
     */
    CompletableFuture<DescriberPython3ScriptLogsResponse> describerPython3ScriptLogs(DescriberPython3ScriptLogsRequest request);

    /**
     * @param request the request parameters of ModifyComponentAsset  ModifyComponentAssetRequest
     * @return ModifyComponentAssetResponse
     */
    CompletableFuture<ModifyComponentAssetResponse> modifyComponentAsset(ModifyComponentAssetRequest request);

    /**
     * @param request the request parameters of ModifyPlaybook  ModifyPlaybookRequest
     * @return ModifyPlaybookResponse
     */
    CompletableFuture<ModifyPlaybookResponse> modifyPlaybook(ModifyPlaybookRequest request);

    /**
     * @param request the request parameters of ModifyPlaybookInputOutput  ModifyPlaybookInputOutputRequest
     * @return ModifyPlaybookInputOutputResponse
     */
    CompletableFuture<ModifyPlaybookInputOutputResponse> modifyPlaybookInputOutput(ModifyPlaybookInputOutputRequest request);

    /**
     * @param request the request parameters of PublishPlaybook  PublishPlaybookRequest
     * @return PublishPlaybookResponse
     */
    CompletableFuture<PublishPlaybookResponse> publishPlaybook(PublishPlaybookRequest request);

    /**
     * <b>description</b> :
     * <p>When you call this operation, the request must include the RoleType parameter to specify the account scope of the query. A value of <strong>0</strong> specifies the current Alibaba Cloud account view, and <strong>1</strong> specifies the view of all accounts in the enterprise. This parameter is not listed in the request parameters. Explicitly pass this parameter with the specified values.</p>
     * 
     * @param request the request parameters of QueryTreeData  QueryTreeDataRequest
     * @return QueryTreeDataResponse
     */
    CompletableFuture<QueryTreeDataResponse> queryTreeData(QueryTreeDataRequest request);

    /**
     * <b>description</b> :
     * <p>This operation is valid only for user-defined (user) playbooks. System preset (preset) playbooks do not support rollback operations.</p>
     * 
     * @param request the request parameters of RevertPlaybookRelease  RevertPlaybookReleaseRequest
     * @return RevertPlaybookReleaseResponse
     */
    CompletableFuture<RevertPlaybookReleaseResponse> revertPlaybookRelease(RevertPlaybookReleaseRequest request);

    /**
     * <b>description</b> :
     * <p>Before using this operation, make sure that you fully understand the billing method &lt;props=&quot;china&quot;&gt;and <a href="https://www.aliyun.com/price/product#/sas/detail/sas">pricing</a> of the response orchestration product (threat analysis and response log ingestion traffic).</p>
     * 
     * @param request the request parameters of RunNotifyComponentWithEmail  RunNotifyComponentWithEmailRequest
     * @return RunNotifyComponentWithEmailResponse
     */
    CompletableFuture<RunNotifyComponentWithEmailResponse> runNotifyComponentWithEmail(RunNotifyComponentWithEmailRequest request);

    /**
     * <b>description</b> :
     * <p>Before using this operation, make sure that you fully understand the billing method &lt;props=&quot;china&quot;&gt;and <a href="https://www.aliyun.com/price/product#/sas/detail/sas">pricing</a> of the response orchestration product (Threat Analysis and Response log ingestion traffic).</p>
     * 
     * @param request the request parameters of RunNotifyComponentWithMessageCenter  RunNotifyComponentWithMessageCenterRequest
     * @return RunNotifyComponentWithMessageCenterResponse
     */
    CompletableFuture<RunNotifyComponentWithMessageCenterResponse> runNotifyComponentWithMessageCenter(RunNotifyComponentWithMessageCenterRequest request);

    /**
     * <b>description</b> :
     * <p>Before using this operation, make sure that you fully understand the billing method &lt;props=&quot;china&quot;&gt;and <a href="https://www.aliyun.com/price/product#/sas/detail/sas">pricing</a> of the response orchestration product (threat analysis and response log ingestion traffic).</p>
     * 
     * @param request the request parameters of RunNotifyComponentWithWebhook  RunNotifyComponentWithWebhookRequest
     * @return RunNotifyComponentWithWebhookResponse
     */
    CompletableFuture<RunNotifyComponentWithWebhookResponse> runNotifyComponentWithWebhook(RunNotifyComponentWithWebhookRequest request);

    /**
     * <b>description</b> :
     * <p>Before you call this operation, make sure that you fully understand the billing methods of the response orchestration feature (that is, the log ingestion traffic of Cloud Threat Detection and Response)&lt;props=&quot;china&quot;&gt; and <a href="https://www.aliyun.com/price/product#/sas/detail/sas">pricing</a>.</p>
     * 
     * @param request the request parameters of RunPython3Script  RunPython3ScriptRequest
     * @return RunPython3ScriptResponse
     */
    CompletableFuture<RunPython3ScriptResponse> runPython3Script(RunPython3ScriptRequest request);

    /**
     * <b>description</b> :
     * <p>Make sure that you fully understand the billing methods of the response orchestration feature (the traffic for log ingestion in Cloud Threat Detection and Response) &lt;props=&quot;china&quot;&gt;and <a href="https://www.aliyun.com/price/product#/sas/detail/sas">pricing</a> before you call this operation.</p>
     * 
     * @param request the request parameters of TriggerPlaybook  TriggerPlaybookRequest
     * @return TriggerPlaybookResponse
     */
    CompletableFuture<TriggerPlaybookResponse> triggerPlaybook(TriggerPlaybookRequest request);

    /**
     * @param request the request parameters of TriggerProcessTask  TriggerProcessTaskRequest
     * @return TriggerProcessTaskResponse
     */
    CompletableFuture<TriggerProcessTaskResponse> triggerProcessTask(TriggerProcessTaskRequest request);

    /**
     * <b>description</b> :
     * <p>Before calling this operation, make sure that you fully understand the billing methods of the response orchestration feature (log ingestion traffic for Cloud Threat Detection and Response)&lt;props=&quot;china&quot;&gt; and <a href="https://www.aliyun.com/price/product#/sas/detail/sas">pricing</a>.</p>
     * 
     * @param request the request parameters of TriggerSophonPlaybook  TriggerSophonPlaybookRequest
     * @return TriggerSophonPlaybookResponse
     */
    CompletableFuture<TriggerSophonPlaybookResponse> triggerSophonPlaybook(TriggerSophonPlaybookRequest request);

    /**
     * @param request the request parameters of VerifyPlaybook  VerifyPlaybookRequest
     * @return VerifyPlaybookResponse
     */
    CompletableFuture<VerifyPlaybookResponse> verifyPlaybook(VerifyPlaybookRequest request);

    /**
     * @param request the request parameters of VerifyPythonFile  VerifyPythonFileRequest
     * @return VerifyPythonFileResponse
     */
    CompletableFuture<VerifyPythonFileResponse> verifyPythonFile(VerifyPythonFileRequest request);

}
