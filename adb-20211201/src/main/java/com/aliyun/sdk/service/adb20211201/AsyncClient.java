// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.adb20211201;

import com.aliyun.core.utils.SdkAutoCloseable;
import com.aliyun.sdk.service.adb20211201.models.*;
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
     * @param request the request parameters of AddKnowledgeFile  AddKnowledgeFileRequest
     * @return AddKnowledgeFileResponse
     */
    CompletableFuture<AddKnowledgeFileResponse> addKnowledgeFile(AddKnowledgeFileRequest request);

    /**
     * @param request the request parameters of AddKnowledgeTags  AddKnowledgeTagsRequest
     * @return AddKnowledgeTagsResponse
     */
    CompletableFuture<AddKnowledgeTagsResponse> addKnowledgeTags(AddKnowledgeTagsRequest request);

    /**
     * @param request the request parameters of AddKnowledgeUploadUser  AddKnowledgeUploadUserRequest
     * @return AddKnowledgeUploadUserResponse
     */
    CompletableFuture<AddKnowledgeUploadUserResponse> addKnowledgeUploadUser(AddKnowledgeUploadUserRequest request);

    /**
     * <b>description</b> :
     * <p>For the service registration endpoint of the current service, see <a href="https://help.aliyun.com/document_detail/612373.html">Endpoints</a>.</p>
     * 
     * @param request the request parameters of AllocateClusterPublicConnection  AllocateClusterPublicConnectionRequest
     * @return AllocateClusterPublicConnectionResponse
     */
    CompletableFuture<AllocateClusterPublicConnectionResponse> allocateClusterPublicConnection(AllocateClusterPublicConnectionRequest request);

    /**
     * <b>description</b> :
     * <p>For the service registration address of the current service, see <a href="https://help.aliyun.com/document_detail/612373.html">Endpoints</a>.</p>
     * 
     * @param request the request parameters of ApplyAdviceById  ApplyAdviceByIdRequest
     * @return ApplyAdviceByIdResponse
     */
    CompletableFuture<ApplyAdviceByIdResponse> applyAdviceById(ApplyAdviceByIdRequest request);

    /**
     * <b>description</b> :
     * <p>For the endpoint of the current service, see <a href="https://help.aliyun.com/document_detail/612373.html">Endpoints</a>.</p>
     * 
     * @param request the request parameters of AttachUserENI  AttachUserENIRequest
     * @return AttachUserENIResponse
     */
    CompletableFuture<AttachUserENIResponse> attachUserENI(AttachUserENIRequest request);

    /**
     * <b>description</b> :
     * <p>For the service registration address of the current service, see <a href="https://help.aliyun.com/document_detail/612373.html">Endpoints</a>.</p>
     * 
     * @param request the request parameters of BatchApplyAdviceByIdList  BatchApplyAdviceByIdListRequest
     * @return BatchApplyAdviceByIdListResponse
     */
    CompletableFuture<BatchApplyAdviceByIdListResponse> batchApplyAdviceByIdList(BatchApplyAdviceByIdListRequest request);

    /**
     * <b>description</b> :
     * <p>For the service registration endpoint of this service, see <a href="https://help.aliyun.com/document_detail/612373.html">Endpoints</a>.</p>
     * 
     * @param request the request parameters of BindAccount  BindAccountRequest
     * @return BindAccountResponse
     */
    CompletableFuture<BindAccountResponse> bindAccount(BindAccountRequest request);

    /**
     * <b>description</b> :
     * <p>For the service registration address of the current service, refer to <a href="https://help.aliyun.com/document_detail/612373.html">Endpoints</a>.</p>
     * 
     * @param request the request parameters of BindDBResourceGroupWithUser  BindDBResourceGroupWithUserRequest
     * @return BindDBResourceGroupWithUserResponse
     */
    CompletableFuture<BindDBResourceGroupWithUserResponse> bindDBResourceGroupWithUser(BindDBResourceGroupWithUserRequest request);

    /**
     * @param request the request parameters of CancelOperatorTask  CancelOperatorTaskRequest
     * @return CancelOperatorTaskResponse
     */
    CompletableFuture<CancelOperatorTaskResponse> cancelOperatorTask(CancelOperatorTaskRequest request);

    /**
     * @param request the request parameters of CancelSparkReplStatement  CancelSparkReplStatementRequest
     * @return CancelSparkReplStatementResponse
     */
    CompletableFuture<CancelSparkReplStatementResponse> cancelSparkReplStatement(CancelSparkReplStatementRequest request);

    /**
     * <b>description</b> :
     * <ul>
     * <li>The public endpoint for the region: <code>adb.&lt;region-id&gt;.aliyuncs.com</code>. Example: <code>adb.cn-hangzhou.aliyuncs.com</code>.</li>
     * <li>The VPC endpoint for the region: <code>adb-vpc.&lt;region-id&gt;.aliyuncs.com</code>. Example: <code>adb-vpc.cn-hangzhou.aliyuncs.com</code>.<blockquote>
     * <p>If you encounter a 409 fault when initiating requests in China (Qingdao), China (Shenzhen), China (Guangzhou), or Hong Kong (China), contact technical support.</p>
     * </blockquote>
     * </li>
     * </ul>
     * 
     * @param request the request parameters of CancelSparkWarehouseBatchSQL  CancelSparkWarehouseBatchSQLRequest
     * @return CancelSparkWarehouseBatchSQLResponse
     */
    CompletableFuture<CancelSparkWarehouseBatchSQLResponse> cancelSparkWarehouseBatchSQL(CancelSparkWarehouseBatchSQLRequest request);

    /**
     * <b>description</b> :
     * <p>Cancels a specified SQL pattern comparison report. You can cancel reports in the following states:</p>
     * <ul>
     * <li><code>PENDING</code>: Pending generation.</li>
     * <li><code>RUNNING</code>: Generation in progress.<blockquote>
     * <ul>
     * <li>Only reports with <code>CancelAvailable</code> set to <code>true</code> can be canceled.</li>
     * <li>Completed, failed, or expired reports cannot be canceled.</li>
     * <li>If you cancel an already canceled report again, <code>Canceled</code> still returns <code>true</code>, and <code>CancelTime</code> remains the time of the first cancellation.</li>
     * <li>Reports are isolated by instance and Alibaba Cloud account.</li>
     * </ul>
     * </blockquote>
     * </li>
     * </ul>
     * 
     * @param request the request parameters of CancelSqlPatternCompareReport  CancelSqlPatternCompareReportRequest
     * @return CancelSqlPatternCompareReportResponse
     */
    CompletableFuture<CancelSqlPatternCompareReportResponse> cancelSqlPatternCompareReport(CancelSqlPatternCompareReportRequest request);

    /**
     * <b>description</b> :
     * <p>For the service registration address of the current service, see <a href="https://help.aliyun.com/document_detail/612373.html">Endpoints</a>.</p>
     * 
     * @param request the request parameters of CheckBindRamUser  CheckBindRamUserRequest
     * @return CheckBindRamUserResponse
     */
    CompletableFuture<CheckBindRamUserResponse> checkBindRamUser(CheckBindRamUserRequest request);

    /**
     * @param request the request parameters of CheckFormationSchemaExists  CheckFormationSchemaExistsRequest
     * @return CheckFormationSchemaExistsResponse
     */
    CompletableFuture<CheckFormationSchemaExistsResponse> checkFormationSchemaExists(CheckFormationSchemaExistsRequest request);

    /**
     * <b>description</b> :
     * <p>For the service registration address of the current service, see <a href="https://help.aliyun.com/document_detail/612373.html">Endpoints</a>.</p>
     * 
     * @param request the request parameters of CheckSampleDataSet  CheckSampleDataSetRequest
     * @return CheckSampleDataSetResponse
     */
    CompletableFuture<CheckSampleDataSetResponse> checkSampleDataSet(CheckSampleDataSetRequest request);

    /**
     * <b>description</b> :
     * <ul>
     * <li>The public endpoint for the center: <code>adb.aliyuncs.com</code>.</li>
     * <li>The public endpoint for a region: <code>adb.&lt;region-id&gt;.aliyuncs.com</code>. Example: <code>adb.cn-hangzhou.aliyuncs.com</code>.</li>
     * <li>The VPC endpoint for a region: <code>adb-vpc.&lt;region-id&gt;.aliyuncs.com</code>. Example: <code>adb-vpc.cn-hangzhou.aliyuncs.com</code>.</li>
     * </ul>
     * 
     * @param request the request parameters of CloseLogSyncToSLS  CloseLogSyncToSLSRequest
     * @return CloseLogSyncToSLSResponse
     */
    CompletableFuture<CloseLogSyncToSLSResponse> closeLogSyncToSLS(CloseLogSyncToSLSRequest request);

    /**
     * @param request the request parameters of ConfigureResultExport  ConfigureResultExportRequest
     * @return ConfigureResultExportResponse
     */
    CompletableFuture<ConfigureResultExportResponse> configureResultExport(ConfigureResultExportRequest request);

    /**
     * <b>description</b> :
     * <p>For the service registration address of the current service, see <a href="https://help.aliyun.com/document_detail/612373.html">Endpoints</a>.</p>
     * 
     * @param request the request parameters of CreateAPSJob  CreateAPSJobRequest
     * @return CreateAPSJobResponse
     */
    CompletableFuture<CreateAPSJobResponse> createAPSJob(CreateAPSJobRequest request);

    /**
     * <b>description</b> :
     * <p>For the access address of the current service registration, refer to <a href="https://help.aliyun.com/document_detail/612373.html">Endpoints</a>.</p>
     * 
     * @param request the request parameters of CreateAccount  CreateAccountRequest
     * @return CreateAccountResponse
     */
    CompletableFuture<CreateAccountResponse> createAccount(CreateAccountRequest request);

    /**
     * @param request the request parameters of CreateApsCopyWorkload  CreateApsCopyWorkloadRequest
     * @return CreateApsCopyWorkloadResponse
     */
    CompletableFuture<CreateApsCopyWorkloadResponse> createApsCopyWorkload(CreateApsCopyWorkloadRequest request);

    /**
     * <b>description</b> :
     * <p>For the service registration address of this service, see <a href="https://help.aliyun.com/document_detail/612373.html">Endpoints</a>.</p>
     * 
     * @param request the request parameters of CreateApsDatasoure  CreateApsDatasoureRequest
     * @return CreateApsDatasoureResponse
     */
    CompletableFuture<CreateApsDatasoureResponse> createApsDatasoure(CreateApsDatasoureRequest request);

    /**
     * <b>description</b> :
     * <p>For the service registration address of the current service, see <a href="https://help.aliyun.com/document_detail/612373.html">Endpoints</a>.</p>
     * 
     * @param request the request parameters of CreateApsHiveJob  CreateApsHiveJobRequest
     * @return CreateApsHiveJobResponse
     */
    CompletableFuture<CreateApsHiveJobResponse> createApsHiveJob(CreateApsHiveJobRequest request);

    /**
     * @param request the request parameters of CreateApsKafkaHudiJob  CreateApsKafkaHudiJobRequest
     * @return CreateApsKafkaHudiJobResponse
     */
    CompletableFuture<CreateApsKafkaHudiJobResponse> createApsKafkaHudiJob(CreateApsKafkaHudiJobRequest request);

    /**
     * @param request the request parameters of CreateApsSlsADBJob  CreateApsSlsADBJobRequest
     * @return CreateApsSlsADBJobResponse
     */
    CompletableFuture<CreateApsSlsADBJobResponse> createApsSlsADBJob(CreateApsSlsADBJobRequest request);

    /**
     * @param request the request parameters of CreateApsWebhook  CreateApsWebhookRequest
     * @return CreateApsWebhookResponse
     */
    CompletableFuture<CreateApsWebhookResponse> createApsWebhook(CreateApsWebhookRequest request);

    /**
     * <b>description</b> :
     * <p><em>Before you call this operation, make sure that you fully understand the billing methods and &lt;props=&quot;china&quot;&gt;<a href="https://www.aliyun.com/price/product#/ads/detail/ads_pre">pricing</a>
     * &lt;props=&quot;intl&quot;&gt;<a href="https://www.alibabacloud.com/zh/zh/pricing-calculator?_p_lc=1#/">pricing</a> of AnalyticDB for MySQL.</em>* 
     * Temporary backups and regular backups have the same pricing and backup set retention periods.</p>
     * 
     * @param request the request parameters of CreateBackup  CreateBackupRequest
     * @return CreateBackupResponse
     */
    CompletableFuture<CreateBackupResponse> createBackup(CreateBackupRequest request);

    /**
     * <b>description</b> :
     * <p>For the service registration of the current service, see <a href="https://help.aliyun.com/document_detail/612373.html">Service registration</a>.</p>
     * 
     * @param request the request parameters of CreateDBCluster  CreateDBClusterRequest
     * @return CreateDBClusterResponse
     */
    CompletableFuture<CreateDBClusterResponse> createDBCluster(CreateDBClusterRequest request);

    /**
     * <b>description</b> :
     * <p>For the service registration endpoint of the current service, refer to <a href="https://help.aliyun.com/document_detail/612373.html">Endpoints</a>.</p>
     * 
     * @param request the request parameters of CreateDBResourceGroup  CreateDBResourceGroupRequest
     * @return CreateDBResourceGroupResponse
     */
    CompletableFuture<CreateDBResourceGroupResponse> createDBResourceGroup(CreateDBResourceGroupRequest request);

    /**
     * <b>description</b> :
     * <p>For the service registration endpoint of this service, see <a href="https://help.aliyun.com/document_detail/612373.html">Endpoints</a>.</p>
     * 
     * @param request the request parameters of CreateElasticPlan  CreateElasticPlanRequest
     * @return CreateElasticPlanResponse
     */
    CompletableFuture<CreateElasticPlanResponse> createElasticPlan(CreateElasticPlanRequest request);

    /**
     * <b>description</b> :
     * <h2>Operation description</h2>
     * <ul>
     * <li>This operation creates a Formation Crawler metadata discovery task in an AnalyticDB for MySQL instance.</li>
     * <li>The created task configuration is not executed immediately. You must call StartFormationCrawler to start the task.</li>
     * <li>The CrawlerInfo field is a JSON string that contains the core configuration information of the task, such as the destination database name and data source type.</li>
     * <li>Note that some parameters, such as classifiers and frequency, require double JSON encoding.</li>
     * <li>The database name specified by dbName is automatically converted to lowercase by the server.</li>
     * <li>schemaChangePolicy is required. You must specify both updateRule and deleteRule.</li>
     * <li>Use the RUN_ON_DEMAND scheduling mode to avoid unnecessary repeated scans.</li>
     * <li>Make sure that the product name is adb and the domain name format is adb.{regionId}.aliyuncs.com.</li>
     * <li>After the task is created, you must manually call StartFormationCrawler to trigger the first metadata discovery.</li>
     * </ul>
     * 
     * @param request the request parameters of CreateFormationCrawler  CreateFormationCrawlerRequest
     * @return CreateFormationCrawlerResponse
     */
    CompletableFuture<CreateFormationCrawlerResponse> createFormationCrawler(CreateFormationCrawlerRequest request);

    /**
     * @param request the request parameters of CreateLakeStorage  CreateLakeStorageRequest
     * @return CreateLakeStorageResponse
     */
    CompletableFuture<CreateLakeStorageResponse> createLakeStorage(CreateLakeStorageRequest request);

    /**
     * @param request the request parameters of CreateMaterializedViewRecommend  CreateMaterializedViewRecommendRequest
     * @return CreateMaterializedViewRecommendResponse
     */
    CompletableFuture<CreateMaterializedViewRecommendResponse> createMaterializedViewRecommend(CreateMaterializedViewRecommendRequest request);

    /**
     * <b>description</b> :
     * <ul>
     * <li>Public endpoint for the center: <code>adb.aliyuncs.com</code>.</li>
     * <li>Public endpoint for a region: <code>adb.&lt;region-id&gt;.aliyuncs.com</code>. Example: <code>adb.cn-hangzhou.aliyuncs.com</code>.</li>
     * <li>VPC endpoint for a region: <code>adb-vpc.&lt;region-id&gt;.aliyuncs.com</code>. Example: <code>adb-vpc.cn-hangzhou.aliyuncs.com</code>.</li>
     * </ul>
     * 
     * @param request the request parameters of CreateOssSubDirectory  CreateOssSubDirectoryRequest
     * @return CreateOssSubDirectoryResponse
     */
    CompletableFuture<CreateOssSubDirectoryResponse> createOssSubDirectory(CreateOssSubDirectoryRequest request);

    /**
     * @param request the request parameters of CreatePerformanceView  CreatePerformanceViewRequest
     * @return CreatePerformanceViewResponse
     */
    CompletableFuture<CreatePerformanceViewResponse> createPerformanceView(CreatePerformanceViewRequest request);

    /**
     * <b>description</b> :
     * <p>Creates a semantic view. Before you call this operation, ensure that the following conditions are met:</p>
     * <ol>
     * <li>An AnalyticDB for MySQL cluster is created. You can call the DescribeDBClusters operation to obtain the cluster ID (DBClusterId).</li>
     * <li>A Super database account exists in the cluster. You can call the CreateAccount operation to create one.</li>
     * <li>The current Resource Access Management (RAM) user is bound to the database account. The BindAccount operation only supports binding regular database accounts. If the target account is a Super account, use the RamUserList parameter of the CreateAccount operation to bind the RAM user.</li>
     * <li>The database specified by SchemaName exists.</li>
     * </ol>
     * 
     * @param request the request parameters of CreateSemanticView  CreateSemanticViewRequest
     * @return CreateSemanticViewResponse
     */
    CompletableFuture<CreateSemanticViewResponse> createSemanticView(CreateSemanticViewRequest request);

    /**
     * <b>description</b> :
     * <ul>
     * <li>The public endpoint for a region: <code>adb.&lt;region-id&gt;.aliyuncs.com</code>. Example: <code>adb.cn-hangzhou.aliyuncs.com</code>.</li>
     * <li>The VPC endpoint for a region: <code>adb-vpc.&lt;region-id&gt;.aliyuncs.com</code>. Example: <code>adb-vpc.cn-hangzhou.aliyuncs.com</code>.<blockquote>
     * <p>If you encounter a 409 fault when initiating a request from China (Qingdao), China (Shenzhen), China (Guangzhou), or Hong Kong (China), contact technical support.</p>
     * </blockquote>
     * </li>
     * </ul>
     * 
     * @param request the request parameters of CreateSparkTemplate  CreateSparkTemplateRequest
     * @return CreateSparkTemplateResponse
     */
    CompletableFuture<CreateSparkTemplateResponse> createSparkTemplate(CreateSparkTemplateRequest request);

    /**
     * <b>description</b> :
     * <p>Compares two time windows and asynchronously generates a SQL pattern comparison report.</p>
     * <blockquote>
     * <ul>
     * <li>The start time of each window must be earlier than the end time, and the duration must not exceed 24 hours. Select windows with the same duration and similar business cycles.</li>
     * <li>The returned <code>ReportId</code> only indicates that the request is accepted. Call <code>DescribeSqlPatternCompareReports</code> to query the report status, and query the details when <code>DetailEnabled</code> is <code>true</code>.</li>
     * <li>Only one report can be generated for an instance at a time.</li>
     * <li>The report is valid for 7 days and is isolated by instance and Alibaba Cloud account.</li>
     * </ul>
     * </blockquote>
     * 
     * @param request the request parameters of CreateSqlPatternCompareReport  CreateSqlPatternCompareReportRequest
     * @return CreateSqlPatternCompareReportResponse
     */
    CompletableFuture<CreateSqlPatternCompareReportResponse> createSqlPatternCompareReport(CreateSqlPatternCompareReportRequest request);

    /**
     * <b>description</b> :
     * <p>For the service registration address of the current service, see <a href="https://help.aliyun.com/document_detail/612373.html">Endpoints</a>.</p>
     * 
     * @param request the request parameters of DeleteAccount  DeleteAccountRequest
     * @return DeleteAccountResponse
     */
    CompletableFuture<DeleteAccountResponse> deleteAccount(DeleteAccountRequest request);

    /**
     * <b>description</b> :
     * <p>For the service registration address of the current service, refer to <a href="https://help.aliyun.com/document_detail/612373.html">Endpoints</a>.</p>
     * 
     * @param request the request parameters of DeleteApsDatasoure  DeleteApsDatasoureRequest
     * @return DeleteApsDatasoureResponse
     */
    CompletableFuture<DeleteApsDatasoureResponse> deleteApsDatasoure(DeleteApsDatasoureRequest request);

    /**
     * <b>description</b> :
     * <ul>
     * <li>Deleting a backup set is an asynchronous operation. The frontend display may be delayed, and it takes about 10 to 20 minutes to take effect.</li>
     * <li>You can delete a maximum of 100 backup sets at a time. To delete more than 100 backup sets, make multiple calls.</li>
     * <li>To ensure data security, the system forcibly retains one valid backup set. If you attempt to delete the only remaining backup set, the API rejects the request.</li>
     * </ul>
     * 
     * @param request the request parameters of DeleteApsJob  DeleteApsJobRequest
     * @return DeleteApsJobResponse
     */
    CompletableFuture<DeleteApsJobResponse> deleteApsJob(DeleteApsJobRequest request);

    /**
     * <b>description</b> :
     * <p>This operation deletes an existing webhook configuration by specifying the region ID, cluster ID, and webhook ID. Ensure that the parameter values are accurate to prevent accidental deletion of important settings.</p>
     * 
     * @param request the request parameters of DeleteApsWebhook  DeleteApsWebhookRequest
     * @return DeleteApsWebhookResponse
     */
    CompletableFuture<DeleteApsWebhookResponse> deleteApsWebhook(DeleteApsWebhookRequest request);

    /**
     * <b>description</b> :
     * <ul>
     * <li>You can delete up to 100 backup sets in a single call. To delete more than 100 backup sets, make multiple calls.</li>
     * <li>To ensure data security, the system forcibly retains one valid backup set. The API rejects requests to delete the only remaining backup set.</li>
     * </ul>
     * 
     * @param request the request parameters of DeleteBackups  DeleteBackupsRequest
     * @return DeleteBackupsResponse
     */
    CompletableFuture<DeleteBackupsResponse> deleteBackups(DeleteBackupsRequest request);

    /**
     * <b>description</b> :
     * <h3>Precautions</h3>
     * <ul>
     * <li>Only pay-as-you-go clusters can be deleted.</li>
     * <li>The cluster must be in the Running state.</li>
     * <li>For the current service registration address, see <a href="https://help.aliyun.com/document_detail/612373.html">Endpoints</a>.</li>
     * </ul>
     * 
     * @param request the request parameters of DeleteDBCluster  DeleteDBClusterRequest
     * @return DeleteDBClusterResponse
     */
    CompletableFuture<DeleteDBClusterResponse> deleteDBCluster(DeleteDBClusterRequest request);

    /**
     * <b>description</b> :
     * <p>For the service registration endpoint of this service, see <a href="https://help.aliyun.com/document_detail/612373.html">Endpoints</a>.</p>
     * 
     * @param request the request parameters of DeleteDBResourceGroup  DeleteDBResourceGroupRequest
     * @return DeleteDBResourceGroupResponse
     */
    CompletableFuture<DeleteDBResourceGroupResponse> deleteDBResourceGroup(DeleteDBResourceGroupRequest request);

    /**
     * <b>description</b> :
     * <ul>
     * <li>Before you delete an elastic plan, disable it.</li>
     * <li>For the service registration address, see <a href="https://help.aliyun.com/document_detail/612373.html">Endpoints</a>.</li>
     * </ul>
     * 
     * @param request the request parameters of DeleteElasticPlan  DeleteElasticPlanRequest
     * @return DeleteElasticPlanResponse
     */
    CompletableFuture<DeleteElasticPlanResponse> deleteElasticPlan(DeleteElasticPlanRequest request);

    /**
     * @param request the request parameters of DeleteFormationCrawler  DeleteFormationCrawlerRequest
     * @return DeleteFormationCrawlerResponse
     */
    CompletableFuture<DeleteFormationCrawlerResponse> deleteFormationCrawler(DeleteFormationCrawlerRequest request);

    /**
     * @param request the request parameters of DeleteKnowledgeFile  DeleteKnowledgeFileRequest
     * @return DeleteKnowledgeFileResponse
     */
    CompletableFuture<DeleteKnowledgeFileResponse> deleteKnowledgeFile(DeleteKnowledgeFileRequest request);

    /**
     * <b>description</b> :
     * <p>For the service registration address of the current service, see <a href="https://help.aliyun.com/document_detail/612373.html">Endpoints</a>.</p>
     * 
     * @param request the request parameters of DeleteLakeStorage  DeleteLakeStorageRequest
     * @return DeleteLakeStorageResponse
     */
    CompletableFuture<DeleteLakeStorageResponse> deleteLakeStorage(DeleteLakeStorageRequest request);

    /**
     * @param request the request parameters of DeleteMaterializedViewRecommend  DeleteMaterializedViewRecommendRequest
     * @return DeleteMaterializedViewRecommendResponse
     */
    CompletableFuture<DeleteMaterializedViewRecommendResponse> deleteMaterializedViewRecommend(DeleteMaterializedViewRecommendRequest request);

    /**
     * @param request the request parameters of DeletePerformanceView  DeletePerformanceViewRequest
     * @return DeletePerformanceViewResponse
     */
    CompletableFuture<DeletePerformanceViewResponse> deletePerformanceView(DeletePerformanceViewRequest request);

    /**
     * @param request the request parameters of DeleteSemanticView  DeleteSemanticViewRequest
     * @return DeleteSemanticViewResponse
     */
    CompletableFuture<DeleteSemanticViewResponse> deleteSemanticView(DeleteSemanticViewRequest request);

    /**
     * <b>description</b> :
     * <ul>
     * <li>Public endpoint for a region: <code>adb.&lt;region-id&gt;.aliyuncs.com</code>. Example: <code>adb.cn-hangzhou.aliyuncs.com</code>.</li>
     * <li>VPC endpoint for a region: <code>adb-vpc.&lt;region-id&gt;.aliyuncs.com</code>. Example: <code>adb-vpc.cn-hangzhou.aliyuncs.com</code>.<blockquote>
     * <p>If you encounter a 409 fault when sending a request from China (Qingdao), China (Shenzhen), China (Guangzhou), or Hong Kong (China), contact technical support.</p>
     * </blockquote>
     * </li>
     * </ul>
     * 
     * @param request the request parameters of DeleteSparkTemplate  DeleteSparkTemplateRequest
     * @return DeleteSparkTemplateResponse
     */
    CompletableFuture<DeleteSparkTemplateResponse> deleteSparkTemplate(DeleteSparkTemplateRequest request);

    /**
     * <b>description</b> :
     * <ul>
     * <li>The public endpoint for a region: <code>adb.&lt;region-id&gt;.aliyuncs.com</code>. Example: <code>adb.cn-hangzhou.aliyuncs.com</code>.</li>
     * <li>The VPC endpoint for a region: <code>adb-vpc.&lt;region-id&gt;.aliyuncs.com</code>. Example: <code>adb-vpc.cn-hangzhou.aliyuncs.com</code>.<blockquote>
     * <p>If you encounter a 409 fault when initiating requests in China (Qingdao), China (Shenzhen), China (Guangzhou), or Hong Kong (China), contact technical support.</p>
     * </blockquote>
     * </li>
     * </ul>
     * 
     * @param request the request parameters of DeleteSparkTemplateFile  DeleteSparkTemplateFileRequest
     * @return DeleteSparkTemplateFileResponse
     */
    CompletableFuture<DeleteSparkTemplateFileResponse> deleteSparkTemplateFile(DeleteSparkTemplateFileRequest request);

    /**
     * <b>description</b> :
     * <p>Queries the performance monitoring data of a specific cluster within a specified time range based on performance parameters. The collection granularity is 30 seconds. You can query slow SQL statements and view monitoring metrics such as SQL query duration, number of scanned rows, and amount of scanned data.</p>
     * 
     * @param request the request parameters of DescribeAPSADBInstances  DescribeAPSADBInstancesRequest
     * @return DescribeAPSADBInstancesResponse
     */
    CompletableFuture<DescribeAPSADBInstancesResponse> describeAPSADBInstances(DescribeAPSADBInstancesRequest request);

    /**
     * @param request the request parameters of DescribeAbnormalPatternDetection  DescribeAbnormalPatternDetectionRequest
     * @return DescribeAbnormalPatternDetectionResponse
     */
    CompletableFuture<DescribeAbnormalPatternDetectionResponse> describeAbnormalPatternDetection(DescribeAbnormalPatternDetectionRequest request);

    /**
     * <b>description</b> :
     * <p>For the service registration address of the current service, refer to <a href="https://help.aliyun.com/document_detail/612373.html">Endpoints</a>.</p>
     * 
     * @param request the request parameters of DescribeAccountAllPrivileges  DescribeAccountAllPrivilegesRequest
     * @return DescribeAccountAllPrivilegesResponse
     */
    CompletableFuture<DescribeAccountAllPrivilegesResponse> describeAccountAllPrivileges(DescribeAccountAllPrivilegesRequest request);

    /**
     * <b>description</b> :
     * <p>For the service registration endpoint of the current service, refer to <a href="https://help.aliyun.com/document_detail/612373.html">Endpoints</a>.</p>
     * 
     * @param request the request parameters of DescribeAccountPrivilegeObjects  DescribeAccountPrivilegeObjectsRequest
     * @return DescribeAccountPrivilegeObjectsResponse
     */
    CompletableFuture<DescribeAccountPrivilegeObjectsResponse> describeAccountPrivilegeObjects(DescribeAccountPrivilegeObjectsRequest request);

    /**
     * <b>description</b> :
     * <p>For the service registration endpoint of the current service, see <a href="https://help.aliyun.com/document_detail/612373.html">Endpoints</a>.</p>
     * 
     * @param request the request parameters of DescribeAccountPrivileges  DescribeAccountPrivilegesRequest
     * @return DescribeAccountPrivilegesResponse
     */
    CompletableFuture<DescribeAccountPrivilegesResponse> describeAccountPrivileges(DescribeAccountPrivilegesRequest request);

    /**
     * <b>description</b> :
     * <p>For the service registration endpoint of the current service, see <a href="https://help.aliyun.com/document_detail/612373.html">Endpoints</a>.</p>
     * 
     * @param request the request parameters of DescribeAccounts  DescribeAccountsRequest
     * @return DescribeAccountsResponse
     */
    CompletableFuture<DescribeAccountsResponse> describeAccounts(DescribeAccountsRequest request);

    /**
     * <b>description</b> :
     * <ul>
     * <li>Public endpoint for a region: <code>adb.&lt;region-id&gt;.aliyuncs.com</code>. Example: <code>adb.cn-hangzhou.aliyuncs.com</code>.</li>
     * <li>VPC endpoint for a region: <code>adb-vpc.&lt;region-id&gt;.aliyuncs.com</code>. Example: <code>adb-vpc.cn-hangzhou.aliyuncs.com</code>.</li>
     * </ul>
     * 
     * @param request the request parameters of DescribeAdbMySqlColumns  DescribeAdbMySqlColumnsRequest
     * @return DescribeAdbMySqlColumnsResponse
     */
    CompletableFuture<DescribeAdbMySqlColumnsResponse> describeAdbMySqlColumns(DescribeAdbMySqlColumnsRequest request);

    /**
     * @param request the request parameters of DescribeAdbMySqlIndexes  DescribeAdbMySqlIndexesRequest
     * @return DescribeAdbMySqlIndexesResponse
     */
    CompletableFuture<DescribeAdbMySqlIndexesResponse> describeAdbMySqlIndexes(DescribeAdbMySqlIndexesRequest request);

    /**
     * <b>description</b> :
     * <ul>
     * <li>The public endpoint for a region: <code>adb.&lt;region-id&gt;.aliyuncs.com</code>. Example: <code>adb.cn-hangzhou.aliyuncs.com</code>.</li>
     * <li>The VPC endpoint for a region: <code>adb-vpc.&lt;region-id&gt;.aliyuncs.com</code>. Example: <code>adb-vpc.cn-hangzhou.aliyuncs.com</code>.</li>
     * </ul>
     * 
     * @param request the request parameters of DescribeAdbMySqlSchemas  DescribeAdbMySqlSchemasRequest
     * @return DescribeAdbMySqlSchemasResponse
     */
    CompletableFuture<DescribeAdbMySqlSchemasResponse> describeAdbMySqlSchemas(DescribeAdbMySqlSchemasRequest request);

    /**
     * @param request the request parameters of DescribeAdbMySqlTableMeta  DescribeAdbMySqlTableMetaRequest
     * @return DescribeAdbMySqlTableMetaResponse
     */
    CompletableFuture<DescribeAdbMySqlTableMetaResponse> describeAdbMySqlTableMeta(DescribeAdbMySqlTableMetaRequest request);

    /**
     * <b>description</b> :
     * <ul>
     * <li>The public endpoint of a region: <code>adb.&lt;region-id&gt;.aliyuncs.com</code>. Example: <code>adb.cn-hangzhou.aliyuncs.com</code>.</li>
     * <li>The VPC endpoint of a region: <code>adb-vpc.&lt;region-id&gt;.aliyuncs.com</code>. Example: <code>adb-vpc.cn-hangzhou.aliyuncs.com</code>.</li>
     * </ul>
     * 
     * @param request the request parameters of DescribeAdbMySqlTables  DescribeAdbMySqlTablesRequest
     * @return DescribeAdbMySqlTablesResponse
     */
    CompletableFuture<DescribeAdbMySqlTablesResponse> describeAdbMySqlTables(DescribeAdbMySqlTablesRequest request);

    /**
     * <b>description</b> :
     * <p>For the service registration address of the current service, refer to <a href="https://help.aliyun.com/document_detail/612373.html">Endpoints</a>.</p>
     * 
     * @param request the request parameters of DescribeAdviceServiceEnabled  DescribeAdviceServiceEnabledRequest
     * @return DescribeAdviceServiceEnabledResponse
     */
    CompletableFuture<DescribeAdviceServiceEnabledResponse> describeAdviceServiceEnabled(DescribeAdviceServiceEnabledRequest request);

    /**
     * <b>description</b> :
     * <p>  Regional public endpoint: <code>adb.&lt;region-id&gt;.aliyuncs.com</code>. Example: <code>adb.cn-hangzhou.aliyuncs.com</code>.</p>
     * <ul>
     * <li>Regional Virtual Private Cloud (VPC) endpoint: <code>adb-vpc.&lt;region-id&gt;.aliyuncs.com</code>. Example: <code>adb-vpc.cn-hangzhou.aliyuncs.com</code>.</li>
     * </ul>
     * 
     * @param request the request parameters of DescribeAllDataSource  DescribeAllDataSourceRequest
     * @return DescribeAllDataSourceResponse
     */
    CompletableFuture<DescribeAllDataSourceResponse> describeAllDataSource(DescribeAllDataSourceRequest request);

    /**
     * @param request the request parameters of DescribeAppliedAdvices  DescribeAppliedAdvicesRequest
     * @return DescribeAppliedAdvicesResponse
     */
    CompletableFuture<DescribeAppliedAdvicesResponse> describeAppliedAdvices(DescribeAppliedAdvicesRequest request);

    /**
     * <b>description</b> :
     * <ul>
     * <li>The central public endpoint: <code>adb.aliyuncs.com</code>.</li>
     * <li>The public endpoint for a region: <code>adb.&lt;region-id&gt;.aliyuncs.com</code>. Example: <code>adb.cn-hangzhou.aliyuncs.com</code>.</li>
     * <li>The VPC endpoint for a region: <code>adb-vpc.&lt;region-id&gt;.aliyuncs.com</code>. Example: <code>adb-vpc.cn-hangzhou.aliyuncs.com</code>.</li>
     * </ul>
     * 
     * @param request the request parameters of DescribeApsActionLogs  DescribeApsActionLogsRequest
     * @return DescribeApsActionLogsResponse
     */
    CompletableFuture<DescribeApsActionLogsResponse> describeApsActionLogs(DescribeApsActionLogsRequest request);

    /**
     * @param request the request parameters of DescribeApsDatasource  DescribeApsDatasourceRequest
     * @return DescribeApsDatasourceResponse
     */
    CompletableFuture<DescribeApsDatasourceResponse> describeApsDatasource(DescribeApsDatasourceRequest request);

    /**
     * @param request the request parameters of DescribeApsDatasources  DescribeApsDatasourcesRequest
     * @return DescribeApsDatasourcesResponse
     */
    CompletableFuture<DescribeApsDatasourcesResponse> describeApsDatasources(DescribeApsDatasourcesRequest request);

    /**
     * @param request the request parameters of DescribeApsHiveWorkload  DescribeApsHiveWorkloadRequest
     * @return DescribeApsHiveWorkloadResponse
     */
    CompletableFuture<DescribeApsHiveWorkloadResponse> describeApsHiveWorkload(DescribeApsHiveWorkloadRequest request);

    /**
     * @param request the request parameters of DescribeApsJobDetail  DescribeApsJobDetailRequest
     * @return DescribeApsJobDetailResponse
     */
    CompletableFuture<DescribeApsJobDetailResponse> describeApsJobDetail(DescribeApsJobDetailRequest request);

    /**
     * @param request the request parameters of DescribeApsJobs  DescribeApsJobsRequest
     * @return DescribeApsJobsResponse
     */
    CompletableFuture<DescribeApsJobsResponse> describeApsJobs(DescribeApsJobsRequest request);

    /**
     * @param request the request parameters of DescribeApsMigrationWorkloads  DescribeApsMigrationWorkloadsRequest
     * @return DescribeApsMigrationWorkloadsResponse
     */
    CompletableFuture<DescribeApsMigrationWorkloadsResponse> describeApsMigrationWorkloads(DescribeApsMigrationWorkloadsRequest request);

    /**
     * @param request the request parameters of DescribeApsProgress  DescribeApsProgressRequest
     * @return DescribeApsProgressResponse
     */
    CompletableFuture<DescribeApsProgressResponse> describeApsProgress(DescribeApsProgressRequest request);

    /**
     * <b>description</b> :
     * <ul>
     * <li>Public endpoint for a region: <code>adb.&lt;region-id&gt;.aliyuncs.com</code>. Example: <code>adb.cn-hangzhou.aliyuncs.com</code>.</li>
     * <li>VPC endpoint for a region: <code>adb-vpc.&lt;region-id&gt;.aliyuncs.com</code>. Example: <code>adb-vpc.cn-hangzhou.aliyuncs.com</code>.</li>
     * </ul>
     * 
     * @param request the request parameters of DescribeApsResourceGroups  DescribeApsResourceGroupsRequest
     * @return DescribeApsResourceGroupsResponse
     */
    CompletableFuture<DescribeApsResourceGroupsResponse> describeApsResourceGroups(DescribeApsResourceGroupsRequest request);

    /**
     * <b>description</b> :
     * <ul>
     * <li>You can query SQL audit logs only when the SQL audit feature is enabled. You can query only the SQL audit logs generated within the last 30 days. If you shutdown the SQL audit feature and then enable it again, you can query only the SQL audit logs generated after the feature is re-enabled. SQL audit logs do not record <strong>INSERT INTO VALUES</strong>, <strong>REPLACE INTO VALUES</strong>, and <strong>UPSERT INTO VALUES</strong> operations.</li>
     * <li>For the service registration address of the current service, see <a href="https://help.aliyun.com/document_detail/612373.html">Endpoints</a>.</li>
     * </ul>
     * 
     * @param request the request parameters of DescribeAuditLogRecords  DescribeAuditLogRecordsRequest
     * @return DescribeAuditLogRecordsResponse
     */
    CompletableFuture<DescribeAuditLogRecordsResponse> describeAuditLogRecords(DescribeAuditLogRecordsRequest request);

    /**
     * @param request the request parameters of DescribeAutoRenewalAttribute  DescribeAutoRenewalAttributeRequest
     * @return DescribeAutoRenewalAttributeResponse
     */
    CompletableFuture<DescribeAutoRenewalAttributeResponse> describeAutoRenewalAttribute(DescribeAutoRenewalAttributeRequest request);

    /**
     * @param request the request parameters of DescribeAvailableAdvices  DescribeAvailableAdvicesRequest
     * @return DescribeAvailableAdvicesResponse
     */
    CompletableFuture<DescribeAvailableAdvicesResponse> describeAvailableAdvices(DescribeAvailableAdvicesRequest request);

    /**
     * <b>description</b> :
     * <p>For the endpoint of the current service, see <a href="https://help.aliyun.com/document_detail/612373.html">service registration</a>.</p>
     * 
     * @param request the request parameters of DescribeBackupPolicy  DescribeBackupPolicyRequest
     * @return DescribeBackupPolicyResponse
     */
    CompletableFuture<DescribeBackupPolicyResponse> describeBackupPolicy(DescribeBackupPolicyRequest request);

    /**
     * <b>description</b> :
     * <p>For the service registration address of the current service, refer to <a href="https://help.aliyun.com/document_detail/612373.html">Endpoints</a>.</p>
     * 
     * @param request the request parameters of DescribeBackups  DescribeBackupsRequest
     * @return DescribeBackupsResponse
     */
    CompletableFuture<DescribeBackupsResponse> describeBackups(DescribeBackupsRequest request);

    /**
     * @param request the request parameters of DescribeBadSqlDetection  DescribeBadSqlDetectionRequest
     * @return DescribeBadSqlDetectionResponse
     */
    CompletableFuture<DescribeBadSqlDetectionResponse> describeBadSqlDetection(DescribeBadSqlDetectionRequest request);

    /**
     * <b>description</b> :
     * <p>For information about endpoints, see <a href="https://help.aliyun.com/document_detail/612373.html">Endpoints</a>.</p>
     * 
     * @param request the request parameters of DescribeClusterAccessWhiteList  DescribeClusterAccessWhiteListRequest
     * @return DescribeClusterAccessWhiteListResponse
     */
    CompletableFuture<DescribeClusterAccessWhiteListResponse> describeClusterAccessWhiteList(DescribeClusterAccessWhiteListRequest request);

    /**
     * <b>description</b> :
     * <p>For the endpoint of the current service, see <a href="https://help.aliyun.com/document_detail/612373.html">Endpoints</a>.</p>
     * 
     * @param request the request parameters of DescribeClusterNetInfo  DescribeClusterNetInfoRequest
     * @return DescribeClusterNetInfoResponse
     */
    CompletableFuture<DescribeClusterNetInfoResponse> describeClusterNetInfo(DescribeClusterNetInfoRequest request);

    /**
     * <b>description</b> :
     * <p>For the service registration endpoint of the current service, refer to <a href="https://help.aliyun.com/document_detail/612373.html">Endpoints</a>.</p>
     * 
     * @param request the request parameters of DescribeClusterResourceDetail  DescribeClusterResourceDetailRequest
     * @return DescribeClusterResourceDetailResponse
     */
    CompletableFuture<DescribeClusterResourceDetailResponse> describeClusterResourceDetail(DescribeClusterResourceDetailRequest request);

    /**
     * <b>description</b> :
     * <p>For the service registration endpoint of the current service, see <a href="https://help.aliyun.com/document_detail/612373.html">Endpoints</a>.</p>
     * 
     * @param request the request parameters of DescribeClusterResourceUsage  DescribeClusterResourceUsageRequest
     * @return DescribeClusterResourceUsageResponse
     */
    CompletableFuture<DescribeClusterResourceUsageResponse> describeClusterResourceUsage(DescribeClusterResourceUsageRequest request);

    /**
     * <b>description</b> :
     * <ul>
     * <li>The public endpoint of the region: <code>adb.&lt;region-id&gt;.aliyuncs.com</code>. Example: <code>adb.cn-hangzhou.aliyuncs.com</code>.</li>
     * <li>The VPC endpoint of the region: <code>adb-vpc.&lt;region-id&gt;.aliyuncs.com</code>. Example: <code>adb-vpc.cn-hangzhou.aliyuncs.com</code>.</li>
     * </ul>
     * 
     * @param request the request parameters of DescribeColumns  DescribeColumnsRequest
     * @return DescribeColumnsResponse
     */
    CompletableFuture<DescribeColumnsResponse> describeColumns(DescribeColumnsRequest request);

    /**
     * @param request the request parameters of DescribeCompactionServiceSwitch  DescribeCompactionServiceSwitchRequest
     * @return DescribeCompactionServiceSwitchResponse
     */
    CompletableFuture<DescribeCompactionServiceSwitchResponse> describeCompactionServiceSwitch(DescribeCompactionServiceSwitchRequest request);

    /**
     * <b>description</b> :
     * <p>For the service registration address of the current service, see <a href="https://help.aliyun.com/document_detail/612373.html">Endpoints</a>.</p>
     * 
     * @param request the request parameters of DescribeComputeResourceUsage  DescribeComputeResourceUsageRequest
     * @return DescribeComputeResourceUsageResponse
     */
    CompletableFuture<DescribeComputeResourceUsageResponse> describeComputeResourceUsage(DescribeComputeResourceUsageRequest request);

    /**
     * @param request the request parameters of DescribeControllerDetection  DescribeControllerDetectionRequest
     * @return DescribeControllerDetectionResponse
     */
    CompletableFuture<DescribeControllerDetectionResponse> describeControllerDetection(DescribeControllerDetectionRequest request);

    /**
     * <b>description</b> :
     * <p>For the service registration addresses of this service, see <a href="https://help.aliyun.com/document_detail/612373.html">service registration</a>.</p>
     * 
     * @param request the request parameters of DescribeDBClusterAttribute  DescribeDBClusterAttributeRequest
     * @return DescribeDBClusterAttributeResponse
     */
    CompletableFuture<DescribeDBClusterAttributeResponse> describeDBClusterAttribute(DescribeDBClusterAttributeRequest request);

    /**
     * <b>description</b> :
     * <p>For the service registration endpoint of the current service, see <a href="https://help.aliyun.com/document_detail/612373.html">Service registration</a>.</p>
     * 
     * @param request the request parameters of DescribeDBClusterHealthStatus  DescribeDBClusterHealthStatusRequest
     * @return DescribeDBClusterHealthStatusResponse
     */
    CompletableFuture<DescribeDBClusterHealthStatusResponse> describeDBClusterHealthStatus(DescribeDBClusterHealthStatusRequest request);

    /**
     * <b>description</b> :
     * <p>For the service registration endpoint of the current service, see <a href="https://help.aliyun.com/document_detail/612373.html">Endpoints</a>.</p>
     * 
     * @param request the request parameters of DescribeDBClusterPerformance  DescribeDBClusterPerformanceRequest
     * @return DescribeDBClusterPerformanceResponse
     */
    CompletableFuture<DescribeDBClusterPerformanceResponse> describeDBClusterPerformance(DescribeDBClusterPerformanceRequest request);

    /**
     * <b>description</b> :
     * <blockquote>
     * <p>Warning: This feature is in the invitational preview stage. The console interface and API operations are not yet stable and may be subject to change.</p>
     * </blockquote>
     * 
     * @param request the request parameters of DescribeDBClusterSSL  DescribeDBClusterSSLRequest
     * @return DescribeDBClusterSSLResponse
     */
    CompletableFuture<DescribeDBClusterSSLResponse> describeDBClusterSSL(DescribeDBClusterSSLRequest request);

    /**
     * <b>description</b> :
     * <p>For the service registration address of the current service, see <a href="https://help.aliyun.com/document_detail/612373.html">Endpoints</a>.</p>
     * 
     * @param request the request parameters of DescribeDBClusterSpaceSummary  DescribeDBClusterSpaceSummaryRequest
     * @return DescribeDBClusterSpaceSummaryResponse
     */
    CompletableFuture<DescribeDBClusterSpaceSummaryResponse> describeDBClusterSpaceSummary(DescribeDBClusterSpaceSummaryRequest request);

    /**
     * <b>description</b> :
     * <p>For the service registration address of the current service, see <a href="https://help.aliyun.com/document_detail/612373.html">Endpoints</a>.</p>
     * 
     * @param request the request parameters of DescribeDBClusterStatus  DescribeDBClusterStatusRequest
     * @return DescribeDBClusterStatusResponse
     */
    CompletableFuture<DescribeDBClusterStatusResponse> describeDBClusterStatus(DescribeDBClusterStatusRequest request);

    /**
     * <b>description</b> :
     * <p>For a current list of service endpoints, see <a href="https://help.aliyun.com/document_detail/612373.html">Service Endpoints</a>.</p>
     * 
     * @param request the request parameters of DescribeDBClusters  DescribeDBClustersRequest
     * @return DescribeDBClustersResponse
     */
    CompletableFuture<DescribeDBClustersResponse> describeDBClusters(DescribeDBClustersRequest request);

    /**
     * <b>description</b> :
     * <p>For the service registration endpoint of the current service, see <a href="https://help.aliyun.com/document_detail/612373.html">Endpoints</a>.</p>
     * 
     * @param request the request parameters of DescribeDBResourceGroup  DescribeDBResourceGroupRequest
     * @return DescribeDBResourceGroupResponse
     */
    CompletableFuture<DescribeDBResourceGroupResponse> describeDBResourceGroup(DescribeDBResourceGroupRequest request);

    /**
     * <b>description</b> :
     * <p>For the service registration endpoint of this service, see <a href="https://help.aliyun.com/document_detail/612373.html">Service registration endpoints</a>.</p>
     * 
     * @param request the request parameters of DescribeDiagnosisDimensions  DescribeDiagnosisDimensionsRequest
     * @return DescribeDiagnosisDimensionsResponse
     */
    CompletableFuture<DescribeDiagnosisDimensionsResponse> describeDiagnosisDimensions(DescribeDiagnosisDimensionsRequest request);

    /**
     * <b>description</b> :
     * <p>For the service registration address of the current service, see <a href="https://help.aliyun.com/document_detail/612373.html">Endpoints</a>.</p>
     * 
     * @param request the request parameters of DescribeDiagnosisRecords  DescribeDiagnosisRecordsRequest
     * @return DescribeDiagnosisRecordsResponse
     */
    CompletableFuture<DescribeDiagnosisRecordsResponse> describeDiagnosisRecords(DescribeDiagnosisRecordsRequest request);

    /**
     * <b>description</b> :
     * <p>For the service registration address of the current service, see <a href="https://help.aliyun.com/document_detail/612373.html">Endpoints</a>.</p>
     * 
     * @param request the request parameters of DescribeDiagnosisSQLInfo  DescribeDiagnosisSQLInfoRequest
     * @return DescribeDiagnosisSQLInfoResponse
     */
    CompletableFuture<DescribeDiagnosisSQLInfoResponse> describeDiagnosisSQLInfo(DescribeDiagnosisSQLInfoRequest request);

    /**
     * <b>description</b> :
     * <p>For the service registration endpoint of the current service, refer to <a href="https://help.aliyun.com/document_detail/612373.html">Endpoints</a>.</p>
     * 
     * @param request the request parameters of DescribeDownloadRecords  DescribeDownloadRecordsRequest
     * @return DescribeDownloadRecordsResponse
     */
    CompletableFuture<DescribeDownloadRecordsResponse> describeDownloadRecords(DescribeDownloadRecordsRequest request);

    /**
     * <b>description</b> :
     * <p>For the service registration endpoint of the current service, see <a href="https://help.aliyun.com/document_detail/612373.html">Endpoints</a>.</p>
     * 
     * @param request the request parameters of DescribeElasticPlanAttribute  DescribeElasticPlanAttributeRequest
     * @return DescribeElasticPlanAttributeResponse
     */
    CompletableFuture<DescribeElasticPlanAttributeResponse> describeElasticPlanAttribute(DescribeElasticPlanAttributeRequest request);

    /**
     * <b>description</b> :
     * <p>For the service registration address of the current service, refer to <a href="https://help.aliyun.com/document_detail/612373.html">Endpoints</a>.</p>
     * 
     * @param request the request parameters of DescribeElasticPlanJobs  DescribeElasticPlanJobsRequest
     * @return DescribeElasticPlanJobsResponse
     */
    CompletableFuture<DescribeElasticPlanJobsResponse> describeElasticPlanJobs(DescribeElasticPlanJobsRequest request);

    /**
     * <b>description</b> :
     * <p>For the service registration endpoint of the current service, see <a href="https://help.aliyun.com/document_detail/612373.html">Endpoints</a>.</p>
     * 
     * @param request the request parameters of DescribeElasticPlanSpecifications  DescribeElasticPlanSpecificationsRequest
     * @return DescribeElasticPlanSpecificationsResponse
     */
    CompletableFuture<DescribeElasticPlanSpecificationsResponse> describeElasticPlanSpecifications(DescribeElasticPlanSpecificationsRequest request);

    /**
     * <b>description</b> :
     * <p>For the service registration address of the current service, refer to <a href="https://help.aliyun.com/document_detail/612373.html">Endpoints</a>.</p>
     * 
     * @param request the request parameters of DescribeElasticPlans  DescribeElasticPlansRequest
     * @return DescribeElasticPlansResponse
     */
    CompletableFuture<DescribeElasticPlansResponse> describeElasticPlans(DescribeElasticPlansRequest request);

    /**
     * <b>description</b> :
     * <ul>
     * <li>The global public endpoint: <code>adb.aliyuncs.com</code>.</li>
     * <li>The public endpoint of a region: <code>adb.&lt;region-id&gt;.aliyuncs.com</code>. Example: <code>adb.cn-hangzhou.aliyuncs.com</code>.</li>
     * <li>The VPC endpoint of a region: <code>adb-vpc.&lt;region-id&gt;.aliyuncs.com</code>. Example: <code>adb-vpc.cn-hangzhou.aliyuncs.com</code>.</li>
     * </ul>
     * 
     * @param request the request parameters of DescribeEnabledPrivileges  DescribeEnabledPrivilegesRequest
     * @return DescribeEnabledPrivilegesResponse
     */
    CompletableFuture<DescribeEnabledPrivilegesResponse> describeEnabledPrivileges(DescribeEnabledPrivilegesRequest request);

    /**
     * @param request the request parameters of DescribeEssdCacheConfig  DescribeEssdCacheConfigRequest
     * @return DescribeEssdCacheConfigResponse
     */
    CompletableFuture<DescribeEssdCacheConfigResponse> describeEssdCacheConfig(DescribeEssdCacheConfigRequest request);

    /**
     * @param request the request parameters of DescribeExcessivePrimaryKeys  DescribeExcessivePrimaryKeysRequest
     * @return DescribeExcessivePrimaryKeysResponse
     */
    CompletableFuture<DescribeExcessivePrimaryKeysResponse> describeExcessivePrimaryKeys(DescribeExcessivePrimaryKeysRequest request);

    /**
     * @param request the request parameters of DescribeExecutorDetection  DescribeExecutorDetectionRequest
     * @return DescribeExecutorDetectionResponse
     */
    CompletableFuture<DescribeExecutorDetectionResponse> describeExecutorDetection(DescribeExecutorDetectionRequest request);

    /**
     * <b>description</b> :
     * <p>Only tasks from the last 30 days can be viewed.</p>
     * 
     * @param request the request parameters of DescribeHistoryTasks  DescribeHistoryTasksRequest
     * @return DescribeHistoryTasksResponse
     */
    CompletableFuture<DescribeHistoryTasksResponse> describeHistoryTasks(DescribeHistoryTasksRequest request);

    /**
     * @param request the request parameters of DescribeHistoryTasksStat  DescribeHistoryTasksStatRequest
     * @return DescribeHistoryTasksStatResponse
     */
    CompletableFuture<DescribeHistoryTasksStatResponse> describeHistoryTasksStat(DescribeHistoryTasksStatRequest request);

    /**
     * <b>description</b> :
     * <p>For the endpoint of the current service, refer to <a href="https://help.aliyun.com/document_detail/612373.html">service registration</a>.</p>
     * 
     * @param request the request parameters of DescribeInclinedNodes  DescribeInclinedNodesRequest
     * @return DescribeInclinedNodesResponse
     */
    CompletableFuture<DescribeInclinedNodesResponse> describeInclinedNodes(DescribeInclinedNodesRequest request);

    /**
     * @param request the request parameters of DescribeInclinedTables  DescribeInclinedTablesRequest
     * @return DescribeInclinedTablesResponse
     */
    CompletableFuture<DescribeInclinedTablesResponse> describeInclinedTables(DescribeInclinedTablesRequest request);

    /**
     * <b>description</b> :
     * <p>For the service registration endpoint of the current service, refer to <a href="https://help.aliyun.com/document_detail/612373.html">Endpoints</a>.</p>
     * 
     * @param request the request parameters of DescribeJobResourceUsage  DescribeJobResourceUsageRequest
     * @return DescribeJobResourceUsageResponse
     */
    CompletableFuture<DescribeJobResourceUsageResponse> describeJobResourceUsage(DescribeJobResourceUsageRequest request);

    /**
     * @param request the request parameters of DescribeKernelVersion  DescribeKernelVersionRequest
     * @return DescribeKernelVersionResponse
     */
    CompletableFuture<DescribeKernelVersionResponse> describeKernelVersion(DescribeKernelVersionRequest request);

    /**
     * @param request the request parameters of DescribeLakeCacheSize  DescribeLakeCacheSizeRequest
     * @return DescribeLakeCacheSizeResponse
     */
    CompletableFuture<DescribeLakeCacheSizeResponse> describeLakeCacheSize(DescribeLakeCacheSizeRequest request);

    /**
     * <b>description</b> :
     * <p>For information about the endpoints of this service, see <a href="https://help.aliyun.com/document_detail/612373.html">Endpoints</a>.</p>
     * 
     * @param request the request parameters of DescribeMVRecommendResults  DescribeMVRecommendResultsRequest
     * @return DescribeMVRecommendResultsResponse
     */
    CompletableFuture<DescribeMVRecommendResultsResponse> describeMVRecommendResults(DescribeMVRecommendResultsRequest request);

    /**
     * @param request the request parameters of DescribeMvRecommendSubTasks  DescribeMvRecommendSubTasksRequest
     * @return DescribeMvRecommendSubTasksResponse
     */
    CompletableFuture<DescribeMvRecommendSubTasksResponse> describeMvRecommendSubTasks(DescribeMvRecommendSubTasksRequest request);

    /**
     * @param request the request parameters of DescribeMvRecommendTasks  DescribeMvRecommendTasksRequest
     * @return DescribeMvRecommendTasksResponse
     */
    CompletableFuture<DescribeMvRecommendTasksResponse> describeMvRecommendTasks(DescribeMvRecommendTasksRequest request);

    /**
     * @param request the request parameters of DescribeOperatorPermission  DescribeOperatorPermissionRequest
     * @return DescribeOperatorPermissionResponse
     */
    CompletableFuture<DescribeOperatorPermissionResponse> describeOperatorPermission(DescribeOperatorPermissionRequest request);

    /**
     * @param request the request parameters of DescribeOversizeNonPartitionTableInfos  DescribeOversizeNonPartitionTableInfosRequest
     * @return DescribeOversizeNonPartitionTableInfosResponse
     */
    CompletableFuture<DescribeOversizeNonPartitionTableInfosResponse> describeOversizeNonPartitionTableInfos(DescribeOversizeNonPartitionTableInfosRequest request);

    /**
     * <b>description</b> :
     * <p>For the endpoint of the current service, refer to <a href="https://help.aliyun.com/document_detail/612373.html">Endpoints</a>.</p>
     * 
     * @param request the request parameters of DescribePatternPerformance  DescribePatternPerformanceRequest
     * @return DescribePatternPerformanceResponse
     */
    CompletableFuture<DescribePatternPerformanceResponse> describePatternPerformance(DescribePatternPerformanceRequest request);

    /**
     * @param request the request parameters of DescribePerformanceViewAttribute  DescribePerformanceViewAttributeRequest
     * @return DescribePerformanceViewAttributeResponse
     */
    CompletableFuture<DescribePerformanceViewAttributeResponse> describePerformanceViewAttribute(DescribePerformanceViewAttributeRequest request);

    /**
     * @param request the request parameters of DescribePerformanceViews  DescribePerformanceViewsRequest
     * @return DescribePerformanceViewsResponse
     */
    CompletableFuture<DescribePerformanceViewsResponse> describePerformanceViews(DescribePerformanceViewsRequest request);

    /**
     * @param request the request parameters of DescribeProcessList  DescribeProcessListRequest
     * @return DescribeProcessListResponse
     */
    CompletableFuture<DescribeProcessListResponse> describeProcessList(DescribeProcessListRequest request);

    /**
     * <b>description</b> :
     * <p>For the service registration endpoint of this service, refer to <a href="https://help.aliyun.com/document_detail/612373.html">Endpoints</a>.</p>
     * 
     * @param request the request parameters of DescribeRegions  DescribeRegionsRequest
     * @return DescribeRegionsResponse
     */
    CompletableFuture<DescribeRegionsResponse> describeRegions(DescribeRegionsRequest request);

    /**
     * <b>description</b> :
     * <p>For the service registration address of the current service, refer to <a href="https://help.aliyun.com/document_detail/612373.html">Endpoints</a>.</p>
     * 
     * @param request the request parameters of DescribeResourceGroupSpec  DescribeResourceGroupSpecRequest
     * @return DescribeResourceGroupSpecResponse
     */
    CompletableFuture<DescribeResourceGroupSpecResponse> describeResourceGroupSpec(DescribeResourceGroupSpecRequest request);

    /**
     * @param request the request parameters of DescribeResultExportConfig  DescribeResultExportConfigRequest
     * @return DescribeResultExportConfigResponse
     */
    CompletableFuture<DescribeResultExportConfigResponse> describeResultExportConfig(DescribeResultExportConfigRequest request);

    /**
     * <b>description</b> :
     * <ul>
     * <li>The public endpoint for the center: <code>adb.aliyuncs.com</code>.</li>
     * <li>The public endpoint for a region: <code>adb.&lt;region-id&gt;.aliyuncs.com</code>. Example: <code>adb.cn-hangzhou.aliyuncs.com</code>.</li>
     * <li>The VPC endpoint for a region: <code>adb-vpc.&lt;region-id&gt;.aliyuncs.com</code>. Example: <code>adb-vpc.cn-hangzhou.aliyuncs.com</code>.</li>
     * </ul>
     * 
     * @param request the request parameters of DescribeSQLPatterns  DescribeSQLPatternsRequest
     * @return DescribeSQLPatternsResponse
     */
    CompletableFuture<DescribeSQLPatternsResponse> describeSQLPatterns(DescribeSQLPatternsRequest request);

    /**
     * @param request the request parameters of DescribeSQLWebSocketDomain  DescribeSQLWebSocketDomainRequest
     * @return DescribeSQLWebSocketDomainResponse
     */
    CompletableFuture<DescribeSQLWebSocketDomainResponse> describeSQLWebSocketDomain(DescribeSQLWebSocketDomainRequest request);

    /**
     * <b>description</b> :
     * <p>  Regional public endpoint: <code>adb.&lt;region-id&gt;.aliyuncs.com</code>. Example: <code>adb.cn-hangzhou.aliyuncs.com</code>.</p>
     * <ul>
     * <li>Regional Virtual Private Cloud (VPC) endpoint: <code>adb-vpc.&lt;region-id&gt;.aliyuncs.com</code>. Example: <code>adb-vpc.cn-hangzhou.aliyuncs.com</code>.</li>
     * </ul>
     * 
     * @param request the request parameters of DescribeSchemas  DescribeSchemasRequest
     * @return DescribeSchemasResponse
     */
    CompletableFuture<DescribeSchemasResponse> describeSchemas(DescribeSchemasRequest request);

    /**
     * @param request the request parameters of DescribeSparkAppDiagnosisInfo  DescribeSparkAppDiagnosisInfoRequest
     * @return DescribeSparkAppDiagnosisInfoResponse
     */
    CompletableFuture<DescribeSparkAppDiagnosisInfoResponse> describeSparkAppDiagnosisInfo(DescribeSparkAppDiagnosisInfoRequest request);

    /**
     * @param request the request parameters of DescribeSparkAppType  DescribeSparkAppTypeRequest
     * @return DescribeSparkAppTypeResponse
     */
    CompletableFuture<DescribeSparkAppTypeResponse> describeSparkAppType(DescribeSparkAppTypeRequest request);

    /**
     * <b>description</b> :
     * <p>SQL audit logs can be queried only when the SQL audit feature is enabled, and only logs generated within the last 30 days are supported. If the SQL audit feature is disabled and then re-enabled, only the logs generated after it is re-enabled can be queried.</p>
     * <blockquote>
     * <p>Notice: This operation can only query SQL audit logs executed through <strong>Spark Interactive resource groups</strong>.</p>
     * </blockquote>
     * 
     * @param request the request parameters of DescribeSparkAuditLogRecords  DescribeSparkAuditLogRecordsRequest
     * @return DescribeSparkAuditLogRecordsResponse
     */
    CompletableFuture<DescribeSparkAuditLogRecordsResponse> describeSparkAuditLogRecords(DescribeSparkAuditLogRecordsRequest request);

    /**
     * <b>description</b> :
     * <ul>
     * <li>The public endpoint of the region: <code>adb.&lt;region-id&gt;.aliyuncs.com</code>. Example: <code>adb.cn-hangzhou.aliyuncs.com</code>.</li>
     * <li>The VPC endpoint of the region: <code>adb-vpc.&lt;region-id&gt;.aliyuncs.com</code>. Example: <code>adb-vpc.cn-hangzhou.aliyuncs.com</code>.</li>
     * </ul>
     * 
     * @param request the request parameters of DescribeSparkCodeLog  DescribeSparkCodeLogRequest
     * @return DescribeSparkCodeLogResponse
     */
    CompletableFuture<DescribeSparkCodeLogResponse> describeSparkCodeLog(DescribeSparkCodeLogRequest request);

    /**
     * <b>description</b> :
     * <p>  Regional public endpoint: <code>adb.&lt;region-id&gt;.aliyuncs.com</code>. Example: <code>adb.cn-hangzhou.aliyuncs.com</code>.</p>
     * <ul>
     * <li>Regional Virtual Private Cloud (VPC) endpoint: <code>adb-vpc.&lt;region-id&gt;.aliyuncs.com</code>. Example: <code>adb-vpc.cn-hangzhou.aliyuncs.com</code>.</li>
     * </ul>
     * 
     * @param request the request parameters of DescribeSparkCodeOutput  DescribeSparkCodeOutputRequest
     * @return DescribeSparkCodeOutputResponse
     */
    CompletableFuture<DescribeSparkCodeOutputResponse> describeSparkCodeOutput(DescribeSparkCodeOutputRequest request);

    /**
     * <b>description</b> :
     * <p>  Regional public endpoint: <code>adb.&lt;region-id&gt;.aliyuncs.com</code>. Example: <code>adb.cn-hangzhou.aliyuncs.com</code>.</p>
     * <ul>
     * <li>Regional Virtual Private Cloud (VPC) endpoint: <code>adb-vpc.&lt;region-id&gt;.aliyuncs.com</code>. Example: <code>adb-vpc.cn-hangzhou.aliyuncs.com</code>.</li>
     * </ul>
     * 
     * @param request the request parameters of DescribeSparkCodeWebUi  DescribeSparkCodeWebUiRequest
     * @return DescribeSparkCodeWebUiResponse
     */
    CompletableFuture<DescribeSparkCodeWebUiResponse> describeSparkCodeWebUi(DescribeSparkCodeWebUiRequest request);

    /**
     * @param request the request parameters of DescribeSparkSQLDiagnosisAttribute  DescribeSparkSQLDiagnosisAttributeRequest
     * @return DescribeSparkSQLDiagnosisAttributeResponse
     */
    CompletableFuture<DescribeSparkSQLDiagnosisAttributeResponse> describeSparkSQLDiagnosisAttribute(DescribeSparkSQLDiagnosisAttributeRequest request);

    /**
     * @param request the request parameters of DescribeSparkSQLDiagnosisList  DescribeSparkSQLDiagnosisListRequest
     * @return DescribeSparkSQLDiagnosisListResponse
     */
    CompletableFuture<DescribeSparkSQLDiagnosisListResponse> describeSparkSQLDiagnosisList(DescribeSparkSQLDiagnosisListRequest request);

    /**
     * <b>description</b> :
     * <p>For the service registration address, refer to <a href="https://help.aliyun.com/document_detail/612373.html">Endpoints</a>.</p>
     * 
     * @param request the request parameters of DescribeSqlPattern  DescribeSqlPatternRequest
     * @return DescribeSqlPatternResponse
     */
    CompletableFuture<DescribeSqlPatternResponse> describeSqlPattern(DescribeSqlPatternRequest request);

    /**
     * <b>description</b> :
     * <p>Queries the details of an SQL pattern comparison report by using paging based on <code>MetricType</code>. Report types:</p>
     * <ul>
     * <li>NEW: Returns patterns added at Time 2. <code>MetricValues</code> returns <code>Time2</code>.</li>
     * <li>CHANGED: Returns patterns that exist in both time windows and have an increased average value in the current dimension. <code>MetricValues</code> returns <code>Avg</code>, <code>Sum</code>, and <code>Max</code>.
     * Metric calculation methods:</li>
     * <li><code>Sum</code>: The sum of metric values in valid query minute buckets.</li>
     * <li><code>Avg</code>: The average of metric values in valid query minute buckets.</li>
     * <li><code>Max</code>: The peak metric value in a single minute bucket.
     * Metric units:</li>
     * <li><code>QUERY_COUNT</code>: Count.</li>
     * <li><code>CPU_COST</code>: Seconds.</li>
     * <li><code>SHUFFLE_SIZE</code>, <code>PEAK_MEMORY</code>, and <code>SCAN_SIZE</code>: GB.<blockquote>
     * <ul>
     * <li>You can query the details of only reports whose <code>DetailEnabled</code> is set to <code>true</code>. You cannot query reports that are incomplete, canceled, or expired.</li>
     * <li>Fields ending with <code>Percent</code> are already percentages. If the metric value at Time 1 is 0, <code>ChangeRatePercent</code> may not be returned and should not be considered as 0%.</li>
     * <li>Reports are isolated by instance and Alibaba Cloud account.</li>
     * </ul>
     * </blockquote>
     * </li>
     * </ul>
     * 
     * @param request the request parameters of DescribeSqlPatternCompareReport  DescribeSqlPatternCompareReportRequest
     * @return DescribeSqlPatternCompareReportResponse
     */
    CompletableFuture<DescribeSqlPatternCompareReportResponse> describeSqlPatternCompareReport(DescribeSqlPatternCompareReportRequest request);

    /**
     * <b>description</b> :
     * <p>Queries SQL pattern comparison reports created by the current Alibaba Cloud account for a specified instance. RAM users can query reports that belong to their Alibaba Cloud account.
     * The following pagination methods are supported:</p>
     * <ul>
     * <li>Page number pagination (recommended): Use PageNumber and PageSize.</li>
     * <li>Token pagination: Use MaxResults and NextToken.<blockquote>
     * <ul>
     * <li>You cannot mix the two pagination methods. When you use page number pagination, the MaxResults parameter automatically added by the platform does not take effect.</li>
     * <li>The list returns only unexpired reports in the PENDING, RUNNING, or SUCCESS state.</li>
     * <li>You can use DetailEnabled to check whether details can be queried, and CancelAvailable to check whether the report can be canceled.</li>
     * <li>Reports are valid for 7 days and are isolated by instance and Alibaba Cloud account.</li>
     * </ul>
     * </blockquote>
     * </li>
     * </ul>
     * 
     * @param request the request parameters of DescribeSqlPatternCompareReports  DescribeSqlPatternCompareReportsRequest
     * @return DescribeSqlPatternCompareReportsResponse
     */
    CompletableFuture<DescribeSqlPatternCompareReportsResponse> describeSqlPatternCompareReports(DescribeSqlPatternCompareReportsRequest request);

    /**
     * <b>description</b> :
     * <p>For information about the endpoints of AnalyticDB for MySQL, see <a href="https://help.aliyun.com/document_detail/612373.html">Endpoints</a>.</p>
     * 
     * @param request the request parameters of DescribeStorageResourceUsage  DescribeStorageResourceUsageRequest
     * @return DescribeStorageResourceUsageResponse
     */
    CompletableFuture<DescribeStorageResourceUsageResponse> describeStorageResourceUsage(DescribeStorageResourceUsageRequest request);

    /**
     * <b>description</b> :
     * <p>For the endpoint of the current service, refer to <a href="https://help.aliyun.com/document_detail/612373.html">service registration</a>.</p>
     * 
     * @param request the request parameters of DescribeTableAccessCount  DescribeTableAccessCountRequest
     * @return DescribeTableAccessCountResponse
     */
    CompletableFuture<DescribeTableAccessCountResponse> describeTableAccessCount(DescribeTableAccessCountRequest request);

    /**
     * @param request the request parameters of DescribeTableDetail  DescribeTableDetailRequest
     * @return DescribeTableDetailResponse
     */
    CompletableFuture<DescribeTableDetailResponse> describeTableDetail(DescribeTableDetailRequest request);

    /**
     * @param request the request parameters of DescribeTablePartitionDiagnose  DescribeTablePartitionDiagnoseRequest
     * @return DescribeTablePartitionDiagnoseResponse
     */
    CompletableFuture<DescribeTablePartitionDiagnoseResponse> describeTablePartitionDiagnose(DescribeTablePartitionDiagnoseRequest request);

    /**
     * @param request the request parameters of DescribeTableStatistics  DescribeTableStatisticsRequest
     * @return DescribeTableStatisticsResponse
     */
    CompletableFuture<DescribeTableStatisticsResponse> describeTableStatistics(DescribeTableStatisticsRequest request);

    /**
     * <b>description</b> :
     * <p>  Regional public endpoint: <code>adb.&lt;region-id&gt;.aliyuncs.com</code>. Example: <code>adb.cn-hangzhou.aliyuncs.com</code>.</p>
     * <ul>
     * <li>Regional Virtual Private Cloud (VPC) endpoint: <code>adb-vpc.&lt;region-id&gt;.aliyuncs.com</code>. Example: <code>adb-vpc.cn-hangzhou.aliyuncs.com</code>.</li>
     * </ul>
     * 
     * @param request the request parameters of DescribeTables  DescribeTablesRequest
     * @return DescribeTablesResponse
     */
    CompletableFuture<DescribeTablesResponse> describeTables(DescribeTablesRequest request);

    /**
     * <b>description</b> :
     * <p>For the service registration address of the current service, see <a href="https://help.aliyun.com/document_detail/612373.html">Endpoints</a>.</p>
     * 
     * @param request the request parameters of DescribeUserQuota  DescribeUserQuotaRequest
     * @return DescribeUserQuotaResponse
     */
    CompletableFuture<DescribeUserQuotaResponse> describeUserQuota(DescribeUserQuotaRequest request);

    /**
     * @param request the request parameters of DescribeViewJobs  DescribeViewJobsRequest
     * @return DescribeViewJobsResponse
     */
    CompletableFuture<DescribeViewJobsResponse> describeViewJobs(DescribeViewJobsRequest request);

    /**
     * @param request the request parameters of DescribeWorkerDetection  DescribeWorkerDetectionRequest
     * @return DescribeWorkerDetectionResponse
     */
    CompletableFuture<DescribeWorkerDetectionResponse> describeWorkerDetection(DescribeWorkerDetectionRequest request);

    /**
     * <b>description</b> :
     * <p>For the service endpoint, see <a href="https://help.aliyun.com/document_detail/612373.html">Endpoints</a>.</p>
     * 
     * @param request the request parameters of DetachUserENI  DetachUserENIRequest
     * @return DetachUserENIResponse
     */
    CompletableFuture<DetachUserENIResponse> detachUserENI(DetachUserENIRequest request);

    /**
     * @param request the request parameters of DisableAdviceService  DisableAdviceServiceRequest
     * @return DisableAdviceServiceResponse
     */
    CompletableFuture<DisableAdviceServiceResponse> disableAdviceService(DisableAdviceServiceRequest request);

    /**
     * <b>description</b> :
     * <p>For the service registration address of the current service, see <a href="https://help.aliyun.com/document_detail/612373.html">Endpoints</a>.</p>
     * 
     * @param request the request parameters of DisableElasticPlan  DisableElasticPlanRequest
     * @return DisableElasticPlanResponse
     */
    CompletableFuture<DisableElasticPlanResponse> disableElasticPlan(DisableElasticPlanRequest request);

    /**
     * <b>description</b> :
     * <p>For information about the endpoints of AnalyticDB for MySQL, see <a href="https://help.aliyun.com/document_detail/612373.html">Endpoints</a>.</p>
     * 
     * @param request the request parameters of DownloadDiagnosisRecords  DownloadDiagnosisRecordsRequest
     * @return DownloadDiagnosisRecordsResponse
     */
    CompletableFuture<DownloadDiagnosisRecordsResponse> downloadDiagnosisRecords(DownloadDiagnosisRecordsRequest request);

    /**
     * @param request the request parameters of DownloadInstanceCACertificate  DownloadInstanceCACertificateRequest
     * @return DownloadInstanceCACertificateResponse
     */
    CompletableFuture<DownloadInstanceCACertificateResponse> downloadInstanceCACertificate(DownloadInstanceCACertificateRequest request);

    /**
     * @param request the request parameters of EnableAdviceService  EnableAdviceServiceRequest
     * @return EnableAdviceServiceResponse
     */
    CompletableFuture<EnableAdviceServiceResponse> enableAdviceService(EnableAdviceServiceRequest request);

    /**
     * <b>description</b> :
     * <p>For information about the endpoints of AnalyticDB for MySQL, see <a href="https://help.aliyun.com/document_detail/612373.html">Endpoints</a>.</p>
     * 
     * @param request the request parameters of EnableElasticPlan  EnableElasticPlanRequest
     * @return EnableElasticPlanResponse
     */
    CompletableFuture<EnableElasticPlanResponse> enableElasticPlan(EnableElasticPlanRequest request);

    /**
     * @param request the request parameters of ExecuteSparkReplStatement  ExecuteSparkReplStatementRequest
     * @return ExecuteSparkReplStatementResponse
     */
    CompletableFuture<ExecuteSparkReplStatementResponse> executeSparkReplStatement(ExecuteSparkReplStatementRequest request);

    /**
     * <b>description</b> :
     * <ul>
     * <li>The public endpoint for a region: <code>adb.&lt;region-id&gt;.aliyuncs.com</code>. Example: <code>adb.cn-hangzhou.aliyuncs.com</code>.</li>
     * <li>The VPC endpoint for a region: <code>adb-vpc.&lt;region-id&gt;.aliyuncs.com</code>. Example: <code>adb-vpc.cn-hangzhou.aliyuncs.com</code>.<blockquote>
     * <p>If you encounter a 409 error when sending requests from China (Qingdao), China (Shenzhen), China (Guangzhou), or Hong Kong (China), contact technical support.</p>
     * </blockquote>
     * </li>
     * </ul>
     * 
     * @param request the request parameters of ExecuteSparkWarehouseBatchSQL  ExecuteSparkWarehouseBatchSQLRequest
     * @return ExecuteSparkWarehouseBatchSQLResponse
     */
    CompletableFuture<ExecuteSparkWarehouseBatchSQLResponse> executeSparkWarehouseBatchSQL(ExecuteSparkWarehouseBatchSQLRequest request);

    /**
     * @deprecated OpenAPI ExistRunningSQLEngine is deprecated  * @description *   Regional public endpoint: `adb.<region-id>.aliyuncs.com`. Example: `adb.cn-hangzhou.aliyuncs.com`.
     * *   Regional Virtual Private Cloud (VPC) endpoint: `adb-vpc.<region-id>.aliyuncs.com`. Example: `adb-vpc.cn-hangzhou.aliyuncs.com`.
     * >  If HTTP status code 409 is returned when you call this operation in the China (Qingdao), China (Shenzhen), China (Guangzhou), or China (Hong Kong) region, contact technical support.
     * 
     * @param request the request parameters of ExistRunningSQLEngine  ExistRunningSQLEngineRequest
     * @return ExistRunningSQLEngineResponse
     */
    @Deprecated
    CompletableFuture<ExistRunningSQLEngineResponse> existRunningSQLEngine(ExistRunningSQLEngineRequest request);

    /**
     * <b>description</b> :
     * <p>Creates a knowledge base file reference record. Before calling this operation, make sure that the current RAM user is bound to a database account of the ADB instance. You can bind the RAM user by using the RamUserList parameter of CreateAccount or by calling BindAccount. If the RAM user is not bound, the operation returns error code 119.</p>
     * 
     * @param request the request parameters of ForkKnowledgeFile  ForkKnowledgeFileRequest
     * @return ForkKnowledgeFileResponse
     */
    CompletableFuture<ForkKnowledgeFileResponse> forkKnowledgeFile(ForkKnowledgeFileRequest request);

    /**
     * @param request the request parameters of GenerateSqlBySemanticSql  GenerateSqlBySemanticSqlRequest
     * @return GenerateSqlBySemanticSqlResponse
     */
    CompletableFuture<GenerateSqlBySemanticSqlResponse> generateSqlBySemanticSql(GenerateSqlBySemanticSqlRequest request);

    /**
     * <b>description</b> :
     * <p>The API diagnostic report indicates whether the current user has all the permissions required for ADB Spark-related features. The scope of the checked permissions may exceed the minimum business requirements. The diagnostic report of this API is used for the quick environment initialization scenario of ADB Spark. For fine-grained permission configuration, refer to the <a href="https://www.alibabacloud.com/help/zh/analyticdb/analyticdb-for-mysql/user-guide/create-the-aliyunadbsparkprocessingdatarole-role-for-a-ram-user-and-grant-permissions-to-the-role?spm=a2c63.p38356.help-menu-92664.d_2_5_0.48362a487dMzm9#section-y2z-ucd-1ko">ADB Spark fine-grained permission configuration documentation</a>.</p>
     * 
     * @param request the request parameters of GetADBSparkNecessaryRAMPermissions  GetADBSparkNecessaryRAMPermissionsRequest
     * @return GetADBSparkNecessaryRAMPermissionsResponse
     */
    CompletableFuture<GetADBSparkNecessaryRAMPermissionsResponse> getADBSparkNecessaryRAMPermissions(GetADBSparkNecessaryRAMPermissionsRequest request);

    /**
     * @param request the request parameters of GetCreateTableSQL  GetCreateTableSQLRequest
     * @return GetCreateTableSQLResponse
     */
    CompletableFuture<GetCreateTableSQLResponse> getCreateTableSQL(GetCreateTableSQLRequest request);

    /**
     * <b>description</b> :
     * <ul>
     * <li>The public endpoint for a region: <code>adb.&lt;region-id&gt;.aliyuncs.com</code>. Example: <code>adb.cn-hangzhou.aliyuncs.com</code>.</li>
     * <li>The VPC endpoint for a region: <code>adb-vpc.&lt;region-id&gt;.aliyuncs.com</code>. Example: <code>adb-vpc.cn-hangzhou.aliyuncs.com</code>.</li>
     * </ul>
     * 
     * @param request the request parameters of GetDatabaseObjects  GetDatabaseObjectsRequest
     * @return GetDatabaseObjectsResponse
     */
    CompletableFuture<GetDatabaseObjectsResponse> getDatabaseObjects(GetDatabaseObjectsRequest request);

    /**
     * @param request the request parameters of GetFormationCrawler  GetFormationCrawlerRequest
     * @return GetFormationCrawlerResponse
     */
    CompletableFuture<GetFormationCrawlerResponse> getFormationCrawler(GetFormationCrawlerRequest request);

    /**
     * @param request the request parameters of GetKnowledgeRecall  GetKnowledgeRecallRequest
     * @return GetKnowledgeRecallResponse
     */
    CompletableFuture<GetKnowledgeRecallResponse> getKnowledgeRecall(GetKnowledgeRecallRequest request);

    /**
     * @param request the request parameters of GetLakeStorage  GetLakeStorageRequest
     * @return GetLakeStorageResponse
     */
    CompletableFuture<GetLakeStorageResponse> getLakeStorage(GetLakeStorageRequest request);

    /**
     * @param request the request parameters of GetLineageEdges  GetLineageEdgesRequest
     * @return GetLineageEdgesResponse
     */
    CompletableFuture<GetLineageEdgesResponse> getLineageEdges(GetLineageEdgesRequest request);

    /**
     * @param request the request parameters of GetLineageEvidence  GetLineageEvidenceRequest
     * @return GetLineageEvidenceResponse
     */
    CompletableFuture<GetLineageEvidenceResponse> getLineageEvidence(GetLineageEvidenceRequest request);

    /**
     * @param request the request parameters of GetLineageLogicalObject  GetLineageLogicalObjectRequest
     * @return GetLineageLogicalObjectResponse
     */
    CompletableFuture<GetLineageLogicalObjectResponse> getLineageLogicalObject(GetLineageLogicalObjectRequest request);

    /**
     * @param request the request parameters of GetLineageObjectName  GetLineageObjectNameRequest
     * @return GetLineageObjectNameResponse
     */
    CompletableFuture<GetLineageObjectNameResponse> getLineageObjectName(GetLineageObjectNameRequest request);

    /**
     * <b>description</b> :
     * <ul>
     * <li>The central public endpoint: <code>adb.aliyuncs.com</code>.</li>
     * <li>The public endpoint for a region: <code>adb.&lt;region-id&gt;.aliyuncs.com</code>. Example: <code>adb.cn-hangzhou.aliyuncs.com</code>.</li>
     * <li>The VPC endpoint for a region: <code>adb-vpc.&lt;region-id&gt;.aliyuncs.com</code>. Example: <code>adb-vpc.cn-hangzhou.aliyuncs.com</code>.</li>
     * </ul>
     * 
     * @param request the request parameters of GetLogSyncToSLS  GetLogSyncToSLSRequest
     * @return GetLogSyncToSLSResponse
     */
    CompletableFuture<GetLogSyncToSLSResponse> getLogSyncToSLS(GetLogSyncToSLSRequest request);

    /**
     * @param request the request parameters of GetOperatorTask  GetOperatorTaskRequest
     * @return GetOperatorTaskResponse
     */
    CompletableFuture<GetOperatorTaskResponse> getOperatorTask(GetOperatorTaskRequest request);

    /**
     * @param request the request parameters of GetSemanticView  GetSemanticViewRequest
     * @return GetSemanticViewResponse
     */
    CompletableFuture<GetSemanticViewResponse> getSemanticView(GetSemanticViewRequest request);

    /**
     * <b>description</b> :
     * <ul>
     * <li>Public endpoint of a region: <code>adb.&lt;region-id&gt;.aliyuncs.com</code>. Example: <code>adb.cn-hangzhou.aliyuncs.com</code>.</li>
     * <li>VPC endpoint of a region: <code>adb-vpc.&lt;region-id&gt;.aliyuncs.com</code>. Example: <code>adb-vpc.cn-hangzhou.aliyuncs.com</code>.<blockquote>
     * <p>If you encounter a 409 error when sending requests from China (Qingdao), China (Shenzhen), China (Guangzhou), or Hong Kong (China), contact technical support.</p>
     * </blockquote>
     * </li>
     * </ul>
     * 
     * @param request the request parameters of GetSparkAppAttemptLog  GetSparkAppAttemptLogRequest
     * @return GetSparkAppAttemptLogResponse
     */
    CompletableFuture<GetSparkAppAttemptLogResponse> getSparkAppAttemptLog(GetSparkAppAttemptLogRequest request);

    /**
     * <b>description</b> :
     * <ul>
     * <li>Public endpoint for a region: <code>adb.&lt;region-id&gt;.aliyuncs.com</code>. Example: <code>adb.cn-hangzhou.aliyuncs.com</code>.</li>
     * <li>VPC endpoint for a region: <code>adb-vpc.&lt;region-id&gt;.aliyuncs.com</code>. Example: <code>adb-vpc.cn-hangzhou.aliyuncs.com</code>.<blockquote>
     * <p>If you encounter a 409 error when making requests in China (Qingdao), China (Shenzhen), China (Guangzhou), or Hong Kong (China), contact technical support.</p>
     * </blockquote>
     * </li>
     * </ul>
     * 
     * @param request the request parameters of GetSparkAppInfo  GetSparkAppInfoRequest
     * @return GetSparkAppInfoResponse
     */
    CompletableFuture<GetSparkAppInfoResponse> getSparkAppInfo(GetSparkAppInfoRequest request);

    /**
     * <b>description</b> :
     * <ul>
     * <li>Public endpoint for a region: <code>adb.&lt;region-id&gt;.aliyuncs.com</code>. Example: <code>adb.cn-hangzhou.aliyuncs.com</code>.</li>
     * <li>VPC endpoint for a region: <code>adb-vpc.&lt;region-id&gt;.aliyuncs.com</code>. Example: <code>adb-vpc.cn-hangzhou.aliyuncs.com</code>.<blockquote>
     * <p>If you encounter a 409 fault when initiating requests from China (Qingdao), China (Shenzhen), China (Guangzhou), or Hong Kong (China), contact technical support.</p>
     * </blockquote>
     * </li>
     * </ul>
     * 
     * @param request the request parameters of GetSparkAppLog  GetSparkAppLogRequest
     * @return GetSparkAppLogResponse
     */
    CompletableFuture<GetSparkAppLogResponse> getSparkAppLog(GetSparkAppLogRequest request);

    /**
     * <b>description</b> :
     * <ul>
     * <li>Before invoking this operation, invoke the <a href="https://help.aliyun.com/document_detail/612447.html">PreloadSparkAppMetrics</a> operation to preload the metric data of the Spark node. Otherwise, the invocation will be failed.</li>
     * <li>Public endpoint for a region: <code>adb.&lt;region-id&gt;.aliyuncs.com</code>. Example: <code>adb.cn-hangzhou.aliyuncs.com</code>.</li>
     * <li>VPC endpoint for a region: <code>adb-vpc.&lt;region-id&gt;.aliyuncs.com</code>. Example: <code>adb-vpc.cn-hangzhou.aliyuncs.com</code>.<blockquote>
     * <p>If you encounter a 409 fault when initiating requests in China (Qingdao), China (Shenzhen), China (Guangzhou), or Hong Kong (China), contact technical support.</p>
     * </blockquote>
     * </li>
     * </ul>
     * 
     * @param request the request parameters of GetSparkAppMetrics  GetSparkAppMetricsRequest
     * @return GetSparkAppMetricsResponse
     */
    CompletableFuture<GetSparkAppMetricsResponse> getSparkAppMetrics(GetSparkAppMetricsRequest request);

    /**
     * <b>description</b> :
     * <ul>
     * <li>The public endpoint of the region: <code>adb.&lt;region-id&gt;.aliyuncs.com</code>. Example: <code>adb.cn-hangzhou.aliyuncs.com</code>.</li>
     * <li>The VPC endpoint of the region: <code>adb-vpc.&lt;region-id&gt;.aliyuncs.com</code>. Example: <code>adb-vpc.cn-hangzhou.aliyuncs.com</code>.<blockquote>
     * <p>If you encounter a 409 fault when initiating requests from China (Qingdao), China (Shenzhen), China (Guangzhou), or Hong Kong (China), contact technical support.</p>
     * </blockquote>
     * </li>
     * </ul>
     * 
     * @param request the request parameters of GetSparkAppState  GetSparkAppStateRequest
     * @return GetSparkAppStateResponse
     */
    CompletableFuture<GetSparkAppStateResponse> getSparkAppState(GetSparkAppStateRequest request);

    /**
     * <b>description</b> :
     * <p>  General endpoint: <code>adb.aliyuncs.com</code>.</p>
     * <ul>
     * <li>Regional public endpoint: <code>adb.&lt;region-id&gt;.aliyuncs.com</code>. Example: <code>adb.cn-hangzhou.aliyuncs.com</code>.</li>
     * <li>Regional Virtual Private Cloud (VPC) endpoint: <code>adb-vpc.&lt;region-id&gt;.aliyuncs.com</code>. Example: <code>adb-vpc.cn-hangzhou.aliyuncs.com</code>.</li>
     * </ul>
     * 
     * @param request the request parameters of GetSparkAppWebUiAddress  GetSparkAppWebUiAddressRequest
     * @return GetSparkAppWebUiAddressResponse
     */
    CompletableFuture<GetSparkAppWebUiAddressResponse> getSparkAppWebUiAddress(GetSparkAppWebUiAddressRequest request);

    /**
     * <b>description</b> :
     * <p>  Regional public endpoint: <code>adb.&lt;region-id&gt;.aliyuncs.com</code>. Example: <code>adb.cn-hangzhou.aliyuncs.com</code>.</p>
     * <ul>
     * <li>Regional Virtual Private Cloud (VPC) endpoint: <code>adb-vpc.&lt;region-id&gt;.aliyuncs.com</code>. Example: <code>adb-vpc.cn-hangzhou.aliyuncs.com</code>.<blockquote>
     * <p> If HTTP status code 409 is returned when you call this operation in the China (Qingdao), China (Shenzhen), China (Guangzhou), or China (Hong Kong) region, contact technical support.</p>
     * </blockquote>
     * </li>
     * </ul>
     * 
     * @param request the request parameters of GetSparkConfigLogPath  GetSparkConfigLogPathRequest
     * @return GetSparkConfigLogPathResponse
     */
    CompletableFuture<GetSparkConfigLogPathResponse> getSparkConfigLogPath(GetSparkConfigLogPathRequest request);

    /**
     * <b>description</b> :
     * <p>  Regional public endpoint: <code>adb.&lt;region-id&gt;.aliyuncs.com</code>. Example: <code>adb.cn-hangzhou.aliyuncs.com</code>.</p>
     * <ul>
     * <li>Regional Virtual Private Cloud (VPC) endpoint: <code>adb-vpc.&lt;region-id&gt;.aliyuncs.com</code>. Example: <code>adb-vpc.cn-hangzhou.aliyuncs.com</code>.<blockquote>
     * <p> If HTTP status code 409 is returned when you call this operation in the China (Qingdao), China (Shenzhen), China (Guangzhou), or China (Hong Kong) region, contact technical support.</p>
     * </blockquote>
     * </li>
     * </ul>
     * 
     * @param request the request parameters of GetSparkLogAnalyzeTask  GetSparkLogAnalyzeTaskRequest
     * @return GetSparkLogAnalyzeTaskResponse
     */
    CompletableFuture<GetSparkLogAnalyzeTaskResponse> getSparkLogAnalyzeTask(GetSparkLogAnalyzeTaskRequest request);

    /**
     * @param request the request parameters of GetSparkReplSession  GetSparkReplSessionRequest
     * @return GetSparkReplSessionResponse
     */
    CompletableFuture<GetSparkReplSessionResponse> getSparkReplSession(GetSparkReplSessionRequest request);

    /**
     * @param request the request parameters of GetSparkReplStatement  GetSparkReplStatementRequest
     * @return GetSparkReplStatementResponse
     */
    CompletableFuture<GetSparkReplStatementResponse> getSparkReplStatement(GetSparkReplStatementRequest request);

    /**
     * @deprecated OpenAPI GetSparkSQLEngineState is deprecated  * @description - The public endpoint for a region: `adb.<region-id>.aliyuncs.com`. Example: `adb.cn-hangzhou.aliyuncs.com`.
     * - The VPC endpoint for a region: `adb-vpc.<region-id>.aliyuncs.com`. Example: `adb-vpc.cn-hangzhou.aliyuncs.com`.
     * > If you encounter a 409 fault when initiating requests from China (Qingdao), China (Shenzhen), China (Guangzhou), or Hong Kong (China), contact technical support.
     * 
     * @param request the request parameters of GetSparkSQLEngineState  GetSparkSQLEngineStateRequest
     * @return GetSparkSQLEngineStateResponse
     */
    @Deprecated
    CompletableFuture<GetSparkSQLEngineStateResponse> getSparkSQLEngineState(GetSparkSQLEngineStateRequest request);

    /**
     * <b>description</b> :
     * <p>  Regional public endpoint: <code>adb.&lt;region-id&gt;.aliyuncs.com</code>. Example: <code>adb.cn-hangzhou.aliyuncs.com</code>.</p>
     * <ul>
     * <li>Regional Virtual Private Cloud (VPC) endpoint: <code>adb-vpc.&lt;region-id&gt;.aliyuncs.com</code>. Example: <code>adb-vpc.cn-hangzhou.aliyuncs.com</code>.<blockquote>
     * <p> If HTTP status code 409 is returned when you call this operation in the China (Qingdao), China (Shenzhen), China (Guangzhou), or China (Hong Kong) region, contact technical support.</p>
     * </blockquote>
     * </li>
     * </ul>
     * 
     * @param request the request parameters of GetSparkTemplateFileContent  GetSparkTemplateFileContentRequest
     * @return GetSparkTemplateFileContentResponse
     */
    CompletableFuture<GetSparkTemplateFileContentResponse> getSparkTemplateFileContent(GetSparkTemplateFileContentRequest request);

    /**
     * <b>description</b> :
     * <p>  Regional public endpoint: <code>adb.&lt;region-id&gt;.aliyuncs.com</code>. Example: <code>adb.cn-hangzhou.aliyuncs.com</code>.</p>
     * <ul>
     * <li>Regional Virtual Private Cloud (VPC) endpoint: <code>adb-vpc.&lt;region-id&gt;.aliyuncs.com</code>. Example: <code>adb-vpc.cn-hangzhou.aliyuncs.com</code>.<blockquote>
     * <p> If HTTP status code 409 is returned when you call this operation in the China (Qingdao), China (Shenzhen), China (Guangzhou), or China (Hong Kong) region, contact technical support.</p>
     * </blockquote>
     * </li>
     * </ul>
     * 
     * @param request the request parameters of GetSparkTemplateFolderTree  GetSparkTemplateFolderTreeRequest
     * @return GetSparkTemplateFolderTreeResponse
     */
    CompletableFuture<GetSparkTemplateFolderTreeResponse> getSparkTemplateFolderTree(GetSparkTemplateFolderTreeRequest request);

    /**
     * <b>description</b> :
     * <p>  Regional public endpoint: <code>adb.&lt;region-id&gt;.aliyuncs.com</code>. Example: <code>adb.cn-hangzhou.aliyuncs.com</code>.</p>
     * <ul>
     * <li>Regional Virtual Private Cloud (VPC) endpoint: <code>adb-vpc.&lt;region-id&gt;.aliyuncs.com</code>. Example: <code>adb-vpc.cn-hangzhou.aliyuncs.com</code>.<blockquote>
     * <p> If HTTP status code 409 is returned when you call this operation in the China (Qingdao), China (Shenzhen), China (Guangzhou), or China (Hong Kong) region, contact technical support.</p>
     * </blockquote>
     * </li>
     * </ul>
     * 
     * @param request the request parameters of GetSparkTemplateFullTree  GetSparkTemplateFullTreeRequest
     * @return GetSparkTemplateFullTreeResponse
     */
    CompletableFuture<GetSparkTemplateFullTreeResponse> getSparkTemplateFullTree(GetSparkTemplateFullTreeRequest request);

    /**
     * <b>description</b> :
     * <ul>
     * <li>The public endpoint for the region: <code>adb.&lt;region-id&gt;.aliyuncs.com</code>. Example: <code>adb.cn-hangzhou.aliyuncs.com</code>.</li>
     * <li>The VPC endpoint for the region: <code>adb-vpc.&lt;region-id&gt;.aliyuncs.com</code>. Example: <code>adb-vpc.cn-hangzhou.aliyuncs.com</code>.<blockquote>
     * <p>If you encounter a 409 fault when sending requests from China (Qingdao), China (Shenzhen), China (Guangzhou), or Hong Kong (China), contact technical support.</p>
     * </blockquote>
     * </li>
     * </ul>
     * 
     * @param request the request parameters of GetSparkWarehouseBatchSQL  GetSparkWarehouseBatchSQLRequest
     * @return GetSparkWarehouseBatchSQLResponse
     */
    CompletableFuture<GetSparkWarehouseBatchSQLResponse> getSparkWarehouseBatchSQL(GetSparkWarehouseBatchSQLRequest request);

    /**
     * <b>description</b> :
     * <ul>
     * <li>The public endpoint for the region: <code>adb.&lt;region-id&gt;.aliyuncs.com</code>. Example: <code>adb.cn-hangzhou.aliyuncs.com</code>.</li>
     * <li>The VPC endpoint for the region: <code>adb-vpc.&lt;region-id&gt;.aliyuncs.com</code>. Example: <code>adb-vpc.cn-hangzhou.aliyuncs.com</code>.</li>
     * </ul>
     * 
     * @param request the request parameters of GetTable  GetTableRequest
     * @return GetTableResponse
     */
    CompletableFuture<GetTableResponse> getTable(GetTableRequest request);

    /**
     * <b>description</b> :
     * <ul>
     * <li>Public endpoint for a region: <code>adb.&lt;region-id&gt;.aliyuncs.com</code>. Example: <code>adb.cn-hangzhou.aliyuncs.com</code>.</li>
     * <li>VPC endpoint for a region: <code>adb-vpc.&lt;region-id&gt;.aliyuncs.com</code>. Example: <code>adb-vpc.cn-hangzhou.aliyuncs.com</code>.</li>
     * </ul>
     * 
     * @param request the request parameters of GetTableColumns  GetTableColumnsRequest
     * @return GetTableColumnsResponse
     */
    CompletableFuture<GetTableColumnsResponse> getTableColumns(GetTableColumnsRequest request);

    /**
     * <b>description</b> :
     * <ul>
     * <li>Public endpoint for a region: <code>adb.&lt;region-id&gt;.aliyuncs.com</code>. Example: <code>adb.cn-hangzhou.aliyuncs.com</code>.</li>
     * <li>VPC endpoint for a region: <code>adb-vpc.&lt;region-id&gt;.aliyuncs.com</code>. Example: <code>adb-vpc.cn-hangzhou.aliyuncs.com</code>.</li>
     * </ul>
     * 
     * @param request the request parameters of GetTableDDL  GetTableDDLRequest
     * @return GetTableDDLResponse
     */
    CompletableFuture<GetTableDDLResponse> getTableDDL(GetTableDDLRequest request);

    /**
     * <b>description</b> :
     * <ul>
     * <li>Public endpoint of a region: <code>adb.&lt;region-id&gt;.aliyuncs.com</code>. Example: <code>adb.ap-southeast-1.aliyuncs.com</code>.</li>
     * <li>VPC endpoint of a region: <code>adb-vpc.&lt;region-id&gt;.aliyuncs.com</code>. Example: <code>adb-vpc.ap-southeast-1.aliyuncs.com</code>.</li>
     * </ul>
     * 
     * @param request the request parameters of GetTableObjects  GetTableObjectsRequest
     * @return GetTableObjectsResponse
     */
    CompletableFuture<GetTableObjectsResponse> getTableObjects(GetTableObjectsRequest request);

    /**
     * <b>description</b> :
     * <ul>
     * <li>The public endpoint for a region: <code>adb.&lt;region-id&gt;.aliyuncs.com</code>. Example: <code>adb.cn-hangzhou.aliyuncs.com</code>.</li>
     * <li>The VPC endpoint for a region: <code>adb-vpc.&lt;region-id&gt;.aliyuncs.com</code>. Example: <code>adb-vpc.cn-hangzhou.aliyuncs.com</code>.</li>
     * </ul>
     * 
     * @param request the request parameters of GetViewDDL  GetViewDDLRequest
     * @return GetViewDDLResponse
     */
    CompletableFuture<GetViewDDLResponse> getViewDDL(GetViewDDLRequest request);

    /**
     * <b>description</b> :
     * <ul>
     * <li>The public endpoint for the region: <code>adb.&lt;region-id&gt;.aliyuncs.com</code>. Example: <code>adb.cn-hangzhou.aliyuncs.com</code>.</li>
     * <li>The VPC endpoint for the region: <code>adb-vpc.&lt;region-id&gt;.aliyuncs.com</code>. Example: <code>adb-vpc.cn-hangzhou.aliyuncs.com</code>.</li>
     * </ul>
     * 
     * @param request the request parameters of GetViewObjects  GetViewObjectsRequest
     * @return GetViewObjectsResponse
     */
    CompletableFuture<GetViewObjectsResponse> getViewObjects(GetViewObjectsRequest request);

    /**
     * @param request the request parameters of GrantOperatorPermission  GrantOperatorPermissionRequest
     * @return GrantOperatorPermissionResponse
     */
    CompletableFuture<GrantOperatorPermissionResponse> grantOperatorPermission(GrantOperatorPermissionRequest request);

    /**
     * @param request the request parameters of KillProcess  KillProcessRequest
     * @return KillProcessResponse
     */
    CompletableFuture<KillProcessResponse> killProcess(KillProcessRequest request);

    /**
     * <b>description</b> :
     * <p>  Regional public endpoint: <code>adb.&lt;region-id&gt;.aliyuncs.com</code>. Example: <code>adb.cn-hangzhou.aliyuncs.com</code>.</p>
     * <ul>
     * <li>Regional Virtual Private Cloud (VPC) endpoint: <code>adb-vpc.&lt;region-id&gt;.aliyuncs.com</code>. Example: <code>adb-vpc.cn-hangzhou.aliyuncs.com</code>.<blockquote>
     * <p> If HTTP status code 409 is returned when you call this operation in the China (Qingdao), China (Shenzhen), China (Guangzhou), or China (Hong Kong) region, contact technical support.</p>
     * </blockquote>
     * </li>
     * </ul>
     * 
     * @param request the request parameters of KillSparkApp  KillSparkAppRequest
     * @return KillSparkAppResponse
     */
    CompletableFuture<KillSparkAppResponse> killSparkApp(KillSparkAppRequest request);

    /**
     * <b>description</b> :
     * <p>  Regional public endpoint: <code>adb.&lt;region-id&gt;.aliyuncs.com</code>. Example: <code>adb.cn-hangzhou.aliyuncs.com</code>.</p>
     * <ul>
     * <li>Regional Virtual Private Cloud (VPC) endpoint: <code>adb-vpc.&lt;region-id&gt;.aliyuncs.com</code>. Example: <code>adb-vpc.cn-hangzhou.aliyuncs.com</code>.<blockquote>
     * <p> If HTTP status code 409 is returned when you call this operation in the China (Qingdao), China (Shenzhen), China (Guangzhou), or China (Hong Kong) region, contact technical support.</p>
     * </blockquote>
     * </li>
     * </ul>
     * 
     * @param request the request parameters of KillSparkLogAnalyzeTask  KillSparkLogAnalyzeTaskRequest
     * @return KillSparkLogAnalyzeTaskResponse
     */
    CompletableFuture<KillSparkLogAnalyzeTaskResponse> killSparkLogAnalyzeTask(KillSparkLogAnalyzeTaskRequest request);

    /**
     * @deprecated OpenAPI KillSparkSQLEngine is deprecated  * @description *   Regional public endpoint: `adb.<region-id>.aliyuncs.com`. Example: `adb.cn-hangzhou.aliyuncs.com`.
     * *   Regional Virtual Private Cloud (VPC) endpoint: `adb-vpc.<region-id>.aliyuncs.com`. Example: `adb-vpc.cn-hangzhou.aliyuncs.com`.
     * >  If HTTP status code 409 is returned when you call this operation in the China (Qingdao), China (Shenzhen), China (Guangzhou), or China (Hong Kong) region, contact technical support.
     * 
     * @param request the request parameters of KillSparkSQLEngine  KillSparkSQLEngineRequest
     * @return KillSparkSQLEngineResponse
     */
    @Deprecated
    CompletableFuture<KillSparkSQLEngineResponse> killSparkSQLEngine(KillSparkSQLEngineRequest request);

    /**
     * <b>description</b> :
     * <p>Retrieves a list of configured webhooks based on <code>RegionId</code>, <code>DBClusterId</code>, and the optional <code>JobType</code>. The <code>JobType</code> parameter specifies the task type, such as an SLS or OSS export task. If this parameter is provided, webhooks related to the specified task type are returned. If this parameter is not provided, webhooks of all types are returned.
     * Note: Ensure that the <code>RegionId</code> and <code>DBClusterId</code> you provide are correct. Otherwise, the webhook information may not be retrieved correctly.</p>
     * 
     * @param request the request parameters of ListApsWebhook  ListApsWebhookRequest
     * @return ListApsWebhookResponse
     */
    CompletableFuture<ListApsWebhookResponse> listApsWebhook(ListApsWebhookRequest request);

    /**
     * @param request the request parameters of ListEdgeEvidence  ListEdgeEvidenceRequest
     * @return ListEdgeEvidenceResponse
     */
    CompletableFuture<ListEdgeEvidenceResponse> listEdgeEvidence(ListEdgeEvidenceRequest request);

    /**
     * @param request the request parameters of ListKnowledgeFiles  ListKnowledgeFilesRequest
     * @return ListKnowledgeFilesResponse
     */
    CompletableFuture<ListKnowledgeFilesResponse> listKnowledgeFiles(ListKnowledgeFilesRequest request);

    /**
     * @param request the request parameters of ListKnowledgeTags  ListKnowledgeTagsRequest
     * @return ListKnowledgeTagsResponse
     */
    CompletableFuture<ListKnowledgeTagsResponse> listKnowledgeTags(ListKnowledgeTagsRequest request);

    /**
     * @param request the request parameters of ListKnowledgeUploadUser  ListKnowledgeUploadUserRequest
     * @return ListKnowledgeUploadUserResponse
     */
    CompletableFuture<ListKnowledgeUploadUserResponse> listKnowledgeUploadUser(ListKnowledgeUploadUserRequest request);

    /**
     * @param request the request parameters of ListLakeStorages  ListLakeStoragesRequest
     * @return ListLakeStoragesResponse
     */
    CompletableFuture<ListLakeStoragesResponse> listLakeStorages(ListLakeStoragesRequest request);

    /**
     * @param request the request parameters of ListResultExportJobHistory  ListResultExportJobHistoryRequest
     * @return ListResultExportJobHistoryResponse
     */
    CompletableFuture<ListResultExportJobHistoryResponse> listResultExportJobHistory(ListResultExportJobHistoryRequest request);

    /**
     * <b>description</b> :
     * <p>For the service registration address of the current service, see <a href="https://help.aliyun.com/document_detail/612373.html">Endpoints</a>.</p>
     * 
     * @param request the request parameters of ListSemanticViewNames  ListSemanticViewNamesRequest
     * @return ListSemanticViewNamesResponse
     */
    CompletableFuture<ListSemanticViewNamesResponse> listSemanticViewNames(ListSemanticViewNamesRequest request);

    /**
     * <b>description</b> :
     * <ul>
     * <li>The public endpoint of the region: <code>adb.&lt;region-id&gt;.aliyuncs.com</code>. Example: <code>adb.cn-hangzhou.aliyuncs.com</code>.</li>
     * <li>The VPC endpoint of the region: <code>adb-vpc.&lt;region-id&gt;.aliyuncs.com</code>. Example: <code>adb-vpc.cn-hangzhou.aliyuncs.com</code>.<blockquote>
     * <p>If you encounter a 409 error when initiating a request in China (Qingdao), China (Shenzhen), China (Guangzhou), or Hong Kong (China), contact technical support.</p>
     * </blockquote>
     * </li>
     * </ul>
     * 
     * @param request the request parameters of ListSparkAppAttempts  ListSparkAppAttemptsRequest
     * @return ListSparkAppAttemptsResponse
     */
    CompletableFuture<ListSparkAppAttemptsResponse> listSparkAppAttempts(ListSparkAppAttemptsRequest request);

    /**
     * <b>description</b> :
     * <ul>
     * <li>The public endpoint for the region: <code>adb.&lt;region-id&gt;.aliyuncs.com</code>. Example: <code>adb.cn-hangzhou.aliyuncs.com</code>.</li>
     * <li>The VPC endpoint for the region: <code>adb-vpc.&lt;region-id&gt;.aliyuncs.com</code>. Example: <code>adb-vpc.cn-hangzhou.aliyuncs.com</code>.<blockquote>
     * <p>If you encounter a 409 fault when initiating requests from China (Qingdao), China (Shenzhen), China (Guangzhou), or Hong Kong (China), contact technical support.</p>
     * </blockquote>
     * </li>
     * </ul>
     * 
     * @param request the request parameters of ListSparkApps  ListSparkAppsRequest
     * @return ListSparkAppsResponse
     */
    CompletableFuture<ListSparkAppsResponse> listSparkApps(ListSparkAppsRequest request);

    /**
     * <b>description</b> :
     * <p>  Regional public endpoint: <code>adb.&lt;region-id&gt;.aliyuncs.com</code>. Example: <code>adb.cn-hangzhou.aliyuncs.com</code>.</p>
     * <ul>
     * <li>Regional Virtual Private Cloud (VPC) endpoint: <code>adb-vpc.&lt;region-id&gt;.aliyuncs.com</code>. Example: <code>adb-vpc.cn-hangzhou.aliyuncs.com</code>.<blockquote>
     * <p> If HTTP status code 409 is returned when you call this operation in the China (Qingdao), China (Shenzhen), China (Guangzhou), or China (Hong Kong) region, contact technical support.</p>
     * </blockquote>
     * </li>
     * </ul>
     * 
     * @param request the request parameters of ListSparkLogAnalyzeTasks  ListSparkLogAnalyzeTasksRequest
     * @return ListSparkLogAnalyzeTasksResponse
     */
    CompletableFuture<ListSparkLogAnalyzeTasksResponse> listSparkLogAnalyzeTasks(ListSparkLogAnalyzeTasksRequest request);

    /**
     * <b>description</b> :
     * <p>  Regional public endpoint: <code>adb.&lt;region-id&gt;.aliyuncs.com</code>. Example: <code>adb.cn-hangzhou.aliyuncs.com</code>.</p>
     * <ul>
     * <li>Regional Virtual Private Cloud (VPC) endpoint: <code>adb-vpc.&lt;region-id&gt;.aliyuncs.com</code>. Example: <code>adb-vpc.cn-hangzhou.aliyuncs.com</code>.<blockquote>
     * <p> If HTTP status code 409 is returned when you call this operation in the China (Qingdao), China (Shenzhen), China (Guangzhou), or China (Hong Kong) region, contact technical support.</p>
     * </blockquote>
     * </li>
     * </ul>
     * 
     * @param request the request parameters of ListSparkTemplateFileIds  ListSparkTemplateFileIdsRequest
     * @return ListSparkTemplateFileIdsResponse
     */
    CompletableFuture<ListSparkTemplateFileIdsResponse> listSparkTemplateFileIds(ListSparkTemplateFileIdsRequest request);

    /**
     * <b>description</b> :
     * <ul>
     * <li>The public endpoint of the region: <code>adb.&lt;region-id&gt;.aliyuncs.com</code>. Example: <code>adb.cn-hangzhou.aliyuncs.com</code>.</li>
     * <li>The VPC endpoint of the region: <code>adb-vpc.&lt;region-id&gt;.aliyuncs.com</code>. Example: <code>adb-vpc.cn-hangzhou.aliyuncs.com</code>.<blockquote>
     * <p>If you encounter a 409 error when sending requests from the China (Qingdao), China (Shenzhen), China (Guangzhou), or Hong Kong (China) regions, contact technical support.</p>
     * </blockquote>
     * </li>
     * </ul>
     * 
     * @param request the request parameters of ListSparkWarehouseBatchSQL  ListSparkWarehouseBatchSQLRequest
     * @return ListSparkWarehouseBatchSQLResponse
     */
    CompletableFuture<ListSparkWarehouseBatchSQLResponse> listSparkWarehouseBatchSQL(ListSparkWarehouseBatchSQLRequest request);

    /**
     * @param request the request parameters of ListTagResources  ListTagResourcesRequest
     * @return ListTagResourcesResponse
     */
    CompletableFuture<ListTagResourcesResponse> listTagResources(ListTagResourcesRequest request);

    /**
     * <b>description</b> :
     * <p>For information about the endpoints of AnalyticDB for MySQL, see <a href="https://help.aliyun.com/document_detail/612373.html">Endpoints</a>.</p>
     * 
     * @param request the request parameters of LoadSampleDataSet  LoadSampleDataSetRequest
     * @return LoadSampleDataSetResponse
     */
    CompletableFuture<LoadSampleDataSetResponse> loadSampleDataSet(LoadSampleDataSetRequest request);

    /**
     * <b>description</b> :
     * <p>For the endpoint of the current service, refer to <a href="https://help.aliyun.com/document_detail/612373.html">service registration</a>.</p>
     * 
     * @param request the request parameters of ModifyAccountDescription  ModifyAccountDescriptionRequest
     * @return ModifyAccountDescriptionResponse
     */
    CompletableFuture<ModifyAccountDescriptionResponse> modifyAccountDescription(ModifyAccountDescriptionRequest request);

    /**
     * <b>description</b> :
     * <p>For the service registration address of the current service, refer to <a href="https://help.aliyun.com/document_detail/612373.html">Endpoints</a>.</p>
     * 
     * @param request the request parameters of ModifyAccountPrivileges  ModifyAccountPrivilegesRequest
     * @return ModifyAccountPrivilegesResponse
     */
    CompletableFuture<ModifyAccountPrivilegesResponse> modifyAccountPrivileges(ModifyAccountPrivilegesRequest request);

    /**
     * <b>description</b> :
     * <h3>Precautions</h3>
     * <ul>
     * <li>This operation is applicable only to elastic mode Cluster Edition (new version) clusters with 32 or more cores.</li>
     * <li>You cannot modify the number of nodes in the default resource group USER_DEFAULT.</li>
     * </ul>
     * 
     * @param request the request parameters of ModifyApsDatasoure  ModifyApsDatasoureRequest
     * @return ModifyApsDatasoureResponse
     */
    CompletableFuture<ModifyApsDatasoureResponse> modifyApsDatasoure(ModifyApsDatasoureRequest request);

    /**
     * <b>description</b> :
     * <p>For the service registration address of the current service, refer to <a href="https://help.aliyun.com/document_detail/612373.html">Endpoints</a>.</p>
     * 
     * @param request the request parameters of ModifyApsJob  ModifyApsJobRequest
     * @return ModifyApsJobResponse
     */
    CompletableFuture<ModifyApsJobResponse> modifyApsJob(ModifyApsJobRequest request);

    /**
     * <b>description</b> :
     * <p>修改 SLS 投递 ADB 数仓任务。调用前需确认：</p>
     * <ol>
     * <li>已创建并处于运行中的 ADB 集群，可通过 CreateDBCluster 创建、DescribeDBClusters 查询状态。</li>
     * <li>集群已创建数据库账号，可通过 CreateAccount 创建。</li>
     * <li>已通过 CreateApsSlsADBJob 创建 SLS 数据链路任务，并从响应获取 WorkloadId。</li>
     * </ol>
     * 
     * @param request the request parameters of ModifyApsSlsADBJob  ModifyApsSlsADBJobRequest
     * @return ModifyApsSlsADBJobResponse
     */
    CompletableFuture<ModifyApsSlsADBJobResponse> modifyApsSlsADBJob(ModifyApsSlsADBJobRequest request);

    /**
     * <b>description</b> :
     * <p>For information about the endpoints of AnalyticDB for MySQL, see <a href="https://help.aliyun.com/document_detail/612373.html">Endpoints</a>.</p>
     * 
     * @param request the request parameters of ModifyApsWorkloadName  ModifyApsWorkloadNameRequest
     * @return ModifyApsWorkloadNameResponse
     */
    CompletableFuture<ModifyApsWorkloadNameResponse> modifyApsWorkloadName(ModifyApsWorkloadNameRequest request);

    /**
     * <b>description</b> :
     * <p>For the endpoint of this service, see <a href="https://help.aliyun.com/document_detail/612373.html">Endpoint</a>.</p>
     * 
     * @param request the request parameters of ModifyAuditLogConfig  ModifyAuditLogConfigRequest
     * @return ModifyAuditLogConfigResponse
     */
    CompletableFuture<ModifyAuditLogConfigResponse> modifyAuditLogConfig(ModifyAuditLogConfigRequest request);

    /**
     * @param request the request parameters of ModifyAutoRenewalAttribute  ModifyAutoRenewalAttributeRequest
     * @return ModifyAutoRenewalAttributeResponse
     */
    CompletableFuture<ModifyAutoRenewalAttributeResponse> modifyAutoRenewalAttribute(ModifyAutoRenewalAttributeRequest request);

    /**
     * <b>description</b> :
     * <p>For information about the endpoint of the current service, see <a href="https://help.aliyun.com/document_detail/612373.html">Endpoint</a>.</p>
     * 
     * @param request the request parameters of ModifyBackupPolicy  ModifyBackupPolicyRequest
     * @return ModifyBackupPolicyResponse
     */
    CompletableFuture<ModifyBackupPolicyResponse> modifyBackupPolicy(ModifyBackupPolicyRequest request);

    /**
     * @param request the request parameters of ModifyClickhouseEngine  ModifyClickhouseEngineRequest
     * @return ModifyClickhouseEngineResponse
     */
    CompletableFuture<ModifyClickhouseEngineResponse> modifyClickhouseEngine(ModifyClickhouseEngineRequest request);

    /**
     * <b>description</b> :
     * <p>For information about the endpoints of AnalyticDB for MySQL, see Endpoints.</p>
     * 
     * @param request the request parameters of ModifyClusterAccessWhiteList  ModifyClusterAccessWhiteListRequest
     * @return ModifyClusterAccessWhiteListResponse
     */
    CompletableFuture<ModifyClusterAccessWhiteListResponse> modifyClusterAccessWhiteList(ModifyClusterAccessWhiteListRequest request);

    /**
     * @param request the request parameters of ModifyCompactionServiceSwitch  ModifyCompactionServiceSwitchRequest
     * @return ModifyCompactionServiceSwitchResponse
     */
    CompletableFuture<ModifyCompactionServiceSwitchResponse> modifyCompactionServiceSwitch(ModifyCompactionServiceSwitchRequest request);

    /**
     * <b>description</b> :
     * <h3>Precautions</h3>
     * <ul>
     * <li>During scale-out or scale-in, the <code>submit job</code> operation for submitting asynchronous tasks is prohibited. If your business relies on this feature, execute the scaling operation during off-peak hours based on your business requirements.</li>
     * <li>Scaling operations trigger data redistribution and migration. The migration duration is proportional to the data volume, and services are not interrupted during the scaling process. When you scale down a cluster from a large specification to a small specification, data migration typically takes several hours or even dozens of hours. Exercise caution when scaling down clusters with a large amount of data.</li>
     * <li>If the cluster has built-in datasets loaded, ensure that the cluster has at least 24 ACUs of reserved storage resources during scale-in. Otherwise, the built-in datasets become unavailable.</li>
     * <li>Transient disconnections may occur when the scaling operation is about to complete. Perform scaling operations during off-peak hours or ensure that your applications have an automatic reconnection mechanism.</li>
     * <li>You cannot change a Data Lakehouse Edition cluster to a Data Warehouse Edition cluster. You can change a Data Warehouse Edition cluster to a Data Lakehouse Edition cluster. For more information, see Change a Data Warehouse Edition cluster to a Data Lakehouse Edition cluster.</li>
     * <li>For the endpoint of the current service, see <a href="https://help.aliyun.com/document_detail/612373.html">Endpoints</a>.</li>
     * </ul>
     * 
     * @param request the request parameters of ModifyDBCluster  ModifyDBClusterRequest
     * @return ModifyDBClusterResponse
     */
    CompletableFuture<ModifyDBClusterResponse> modifyDBCluster(ModifyDBClusterRequest request);

    /**
     * <b>description</b> :
     * <p>For information about the endpoints of AnalyticDB for MySQL, see <a href="https://help.aliyun.com/document_detail/612373.html">Endpoints</a>.</p>
     * 
     * @param request the request parameters of ModifyDBClusterDescription  ModifyDBClusterDescriptionRequest
     * @return ModifyDBClusterDescriptionResponse
     */
    CompletableFuture<ModifyDBClusterDescriptionResponse> modifyDBClusterDescription(ModifyDBClusterDescriptionRequest request);

    /**
     * <b>description</b> :
     * <p>For information about the endpoints of AnalyticDB for MySQL, see <a href="https://help.aliyun.com/document_detail/612373.html">Endpoints</a>.</p>
     * 
     * @param request the request parameters of ModifyDBClusterMaintainTime  ModifyDBClusterMaintainTimeRequest
     * @return ModifyDBClusterMaintainTimeResponse
     */
    CompletableFuture<ModifyDBClusterMaintainTimeResponse> modifyDBClusterMaintainTime(ModifyDBClusterMaintainTimeRequest request);

    /**
     * @param request the request parameters of ModifyDBClusterResourceGroup  ModifyDBClusterResourceGroupRequest
     * @return ModifyDBClusterResourceGroupResponse
     */
    CompletableFuture<ModifyDBClusterResourceGroupResponse> modifyDBClusterResourceGroup(ModifyDBClusterResourceGroupRequest request);

    /**
     * @param request the request parameters of ModifyDBClusterSSL  ModifyDBClusterSSLRequest
     * @return ModifyDBClusterSSLResponse
     */
    CompletableFuture<ModifyDBClusterSSLResponse> modifyDBClusterSSL(ModifyDBClusterSSLRequest request);

    /**
     * @param request the request parameters of ModifyDBClusterVip  ModifyDBClusterVipRequest
     * @return ModifyDBClusterVipResponse
     */
    CompletableFuture<ModifyDBClusterVipResponse> modifyDBClusterVip(ModifyDBClusterVipRequest request);

    /**
     * <b>description</b> :
     * <p>For the service registration address of the current service, refer to <a href="https://help.aliyun.com/document_detail/612373.html">Endpoints</a>.</p>
     * 
     * @param request the request parameters of ModifyDBResourceGroup  ModifyDBResourceGroupRequest
     * @return ModifyDBResourceGroupResponse
     */
    CompletableFuture<ModifyDBResourceGroupResponse> modifyDBResourceGroup(ModifyDBResourceGroupRequest request);

    /**
     * <b>description</b> :
     * <p>For information about the endpoints of AnalyticDB for MySQL, see Endpoints.</p>
     * 
     * @param request the request parameters of ModifyElasticPlan  ModifyElasticPlanRequest
     * @return ModifyElasticPlanResponse
     */
    CompletableFuture<ModifyElasticPlanResponse> modifyElasticPlan(ModifyElasticPlanRequest request);

    /**
     * @param request the request parameters of ModifyEssdCacheConfig  ModifyEssdCacheConfigRequest
     * @return ModifyEssdCacheConfigResponse
     */
    CompletableFuture<ModifyEssdCacheConfigResponse> modifyEssdCacheConfig(ModifyEssdCacheConfigRequest request);

    /**
     * @param request the request parameters of ModifyLakeCacheSize  ModifyLakeCacheSizeRequest
     * @return ModifyLakeCacheSizeResponse
     */
    CompletableFuture<ModifyLakeCacheSizeResponse> modifyLakeCacheSize(ModifyLakeCacheSizeRequest request);

    /**
     * @param request the request parameters of ModifyMaterializedView  ModifyMaterializedViewRequest
     * @return ModifyMaterializedViewResponse
     */
    CompletableFuture<ModifyMaterializedViewResponse> modifyMaterializedView(ModifyMaterializedViewRequest request);

    /**
     * @param request the request parameters of ModifyMaterializedViewRecommend  ModifyMaterializedViewRecommendRequest
     * @return ModifyMaterializedViewRecommendResponse
     */
    CompletableFuture<ModifyMaterializedViewRecommendResponse> modifyMaterializedViewRecommend(ModifyMaterializedViewRecommendRequest request);

    /**
     * @param request the request parameters of ModifyPerformanceView  ModifyPerformanceViewRequest
     * @return ModifyPerformanceViewResponse
     */
    CompletableFuture<ModifyPerformanceViewResponse> modifyPerformanceView(ModifyPerformanceViewRequest request);

    /**
     * <b>description</b> :
     * <p>For information about the endpoints of AnalyticDB for MySQL, see <a href="https://help.aliyun.com/document_detail/612373.html">Endpoints</a>.</p>
     * 
     * @param request the request parameters of ModifySqlTemplatePosition  ModifySqlTemplatePositionRequest
     * @return ModifySqlTemplatePositionResponse
     */
    CompletableFuture<ModifySqlTemplatePositionResponse> modifySqlTemplatePosition(ModifySqlTemplatePositionRequest request);

    /**
     * @param request the request parameters of ModifyUserEniVswitchOptions  ModifyUserEniVswitchOptionsRequest
     * @return ModifyUserEniVswitchOptionsResponse
     */
    CompletableFuture<ModifyUserEniVswitchOptionsResponse> modifyUserEniVswitchOptions(ModifyUserEniVswitchOptionsRequest request);

    /**
     * <b>description</b> :
     * <ul>
     * <li>The central public endpoint: <code>adb.aliyuncs.com</code>.</li>
     * <li>The public endpoint for a region: <code>adb.&lt;region-id&gt;.aliyuncs.com</code>. Example: <code>adb.cn-hangzhou.aliyuncs.com</code>.</li>
     * <li>The VPC endpoint for a region: <code>adb-vpc.&lt;region-id&gt;.aliyuncs.com</code>. Example: <code>adb-vpc.cn-hangzhou.aliyuncs.com</code>.</li>
     * </ul>
     * 
     * @param request the request parameters of OpenLogSyncToSLS  OpenLogSyncToSLSRequest
     * @return OpenLogSyncToSLSResponse
     */
    CompletableFuture<OpenLogSyncToSLSResponse> openLogSyncToSLS(OpenLogSyncToSLSRequest request);

    /**
     * <b>description</b> :
     * <p>  Regional public endpoint: <code>adb.&lt;region-id&gt;.aliyuncs.com</code>. Example: <code>adb.cn-hangzhou.aliyuncs.com</code>.</p>
     * <ul>
     * <li>Regional Virtual Private Cloud (VPC) endpoint: <code>adb-vpc.&lt;region-id&gt;.aliyuncs.com</code>. Example: <code>adb-vpc.cn-hangzhou.aliyuncs.com</code>.<blockquote>
     * <p> If HTTP status code 409 is returned when you call this operation in the China (Qingdao), China (Shenzhen), China (Guangzhou), or China (Hong Kong) region, contact technical support.</p>
     * </blockquote>
     * </li>
     * </ul>
     * 
     * @param request the request parameters of PreloadSparkAppMetrics  PreloadSparkAppMetricsRequest
     * @return PreloadSparkAppMetricsResponse
     */
    CompletableFuture<PreloadSparkAppMetricsResponse> preloadSparkAppMetrics(PreloadSparkAppMetricsRequest request);

    /**
     * @param request the request parameters of QueryFormationInstsByTaskID  QueryFormationInstsByTaskIDRequest
     * @return QueryFormationInstsByTaskIDResponse
     */
    CompletableFuture<QueryFormationInstsByTaskIDResponse> queryFormationInstsByTaskID(QueryFormationInstsByTaskIDRequest request);

    /**
     * @param request the request parameters of QueryFormationTaskByID  QueryFormationTaskByIDRequest
     * @return QueryFormationTaskByIDResponse
     */
    CompletableFuture<QueryFormationTaskByIDResponse> queryFormationTaskByID(QueryFormationTaskByIDRequest request);

    /**
     * @param request the request parameters of QueryFormationTasksByType  QueryFormationTasksByTypeRequest
     * @return QueryFormationTasksByTypeResponse
     */
    CompletableFuture<QueryFormationTasksByTypeResponse> queryFormationTasksByType(QueryFormationTasksByTypeRequest request);

    /**
     * <b>description</b> :
     * <p>Refer to <a href="https://help.aliyun.com/document_detail/612373.html">Endpoints</a> for the service registration endpoint of the current service.</p>
     * 
     * @param request the request parameters of ReleaseClusterPublicConnection  ReleaseClusterPublicConnectionRequest
     * @return ReleaseClusterPublicConnectionResponse
     */
    CompletableFuture<ReleaseClusterPublicConnectionResponse> releaseClusterPublicConnection(ReleaseClusterPublicConnectionRequest request);

    /**
     * @param request the request parameters of RemoveKnowledgeTags  RemoveKnowledgeTagsRequest
     * @return RemoveKnowledgeTagsResponse
     */
    CompletableFuture<RemoveKnowledgeTagsResponse> removeKnowledgeTags(RemoveKnowledgeTagsRequest request);

    /**
     * @param request the request parameters of RemoveKnowledgeUploadUser  RemoveKnowledgeUploadUserRequest
     * @return RemoveKnowledgeUploadUserResponse
     */
    CompletableFuture<RemoveKnowledgeUploadUserResponse> removeKnowledgeUploadUser(RemoveKnowledgeUploadUserRequest request);

    /**
     * @param request the request parameters of RenameSemanticView  RenameSemanticViewRequest
     * @return RenameSemanticViewResponse
     */
    CompletableFuture<RenameSemanticViewResponse> renameSemanticView(RenameSemanticViewRequest request);

    /**
     * @param request the request parameters of ReplaceSemanticView  ReplaceSemanticViewRequest
     * @return ReplaceSemanticViewResponse
     */
    CompletableFuture<ReplaceSemanticViewResponse> replaceSemanticView(ReplaceSemanticViewRequest request);

    /**
     * <b>description</b> :
     * <p>For the service registration address of the current service, refer to <a href="https://help.aliyun.com/document_detail/612373.html">Endpoints</a>.</p>
     * 
     * @param request the request parameters of ResetAccountPassword  ResetAccountPasswordRequest
     * @return ResetAccountPasswordResponse
     */
    CompletableFuture<ResetAccountPasswordResponse> resetAccountPassword(ResetAccountPasswordRequest request);

    /**
     * @param request the request parameters of RevokeOperatorPermission  RevokeOperatorPermissionRequest
     * @return RevokeOperatorPermissionResponse
     */
    CompletableFuture<RevokeOperatorPermissionResponse> revokeOperatorPermission(RevokeOperatorPermissionRequest request);

    /**
     * @param request the request parameters of RunMaterializedViewRecommend  RunMaterializedViewRecommendRequest
     * @return RunMaterializedViewRecommendResponse
     */
    CompletableFuture<RunMaterializedViewRecommendResponse> runMaterializedViewRecommend(RunMaterializedViewRecommendRequest request);

    /**
     * @param request the request parameters of SearchSemanticViews  SearchSemanticViewsRequest
     * @return SearchSemanticViewsResponse
     */
    CompletableFuture<SearchSemanticViewsResponse> searchSemanticViews(SearchSemanticViewsRequest request);

    /**
     * <b>description</b> :
     * <ul>
     * <li>Public endpoint of a region: <code>adb.&lt;region-id&gt;.aliyuncs.com</code>. Example: <code>adb.cn-hangzhou.aliyuncs.com</code>.</li>
     * <li>VPC endpoint of a region: <code>adb-vpc.&lt;region-id&gt;.aliyuncs.com</code>. Example: <code>adb-vpc.cn-hangzhou.aliyuncs.com</code>.<blockquote>
     * <p>If you encounter a 409 fault when making requests in the China (Qingdao), China (Shenzhen), China (Guangzhou), or Hong Kong (China) regions, contact technical support.</p>
     * </blockquote>
     * </li>
     * </ul>
     * 
     * @param request the request parameters of SetSparkAppLogRootPath  SetSparkAppLogRootPathRequest
     * @return SetSparkAppLogRootPathResponse
     */
    CompletableFuture<SetSparkAppLogRootPathResponse> setSparkAppLogRootPath(SetSparkAppLogRootPathRequest request);

    /**
     * @param request the request parameters of StartApsJob  StartApsJobRequest
     * @return StartApsJobResponse
     */
    CompletableFuture<StartApsJobResponse> startApsJob(StartApsJobRequest request);

    /**
     * <b>description</b> :
     * <h3>Usage notes</h3>
     * <p>When you use a cloud-native data repository AnalyticDB for MySQL cluster and require technical support from Alibaba Cloud, if the helpdesk needs to perform operations on your cluster during the support procedure, you must authorize the service account of the AnalyticDB for MySQL cluster. This allows the helpdesk to provide technical support through the service account. After the authorization validity period expires, the permissions of the service account are automatically revoked.</p>
     * 
     * @param request the request parameters of StartFormationCrawler  StartFormationCrawlerRequest
     * @return StartFormationCrawlerResponse
     */
    CompletableFuture<StartFormationCrawlerResponse> startFormationCrawler(StartFormationCrawlerRequest request);

    /**
     * @param request the request parameters of StartSparkReplSession  StartSparkReplSessionRequest
     * @return StartSparkReplSessionResponse
     */
    CompletableFuture<StartSparkReplSessionResponse> startSparkReplSession(StartSparkReplSessionRequest request);

    /**
     * @deprecated OpenAPI StartSparkSQLEngine is deprecated  * @description *   Regional public endpoint: `adb.<region-id>.aliyuncs.com`. Example: `adb.cn-hangzhou.aliyuncs.com`.
     * *   Regional Virtual Private Cloud (VPC) endpoint: `adb-vpc.<region-id>.aliyuncs.com`. Example: `adb-vpc.cn-hangzhou.aliyuncs.com`.
     * >  If HTTP status code 409 is returned when you call this operation in the China (Qingdao), China (Shenzhen), China (Guangzhou), or China (Hong Kong) region, contact technical support.
     * 
     * @param request the request parameters of StartSparkSQLEngine  StartSparkSQLEngineRequest
     * @return StartSparkSQLEngineResponse
     */
    @Deprecated
    CompletableFuture<StartSparkSQLEngineResponse> startSparkSQLEngine(StartSparkSQLEngineRequest request);

    /**
     * <b>description</b> :
     * <p>Stops only the currently running task without stopping subsequent cron schedules.</p>
     * 
     * @param request the request parameters of StopFormationCrawler  StopFormationCrawlerRequest
     * @return StopFormationCrawlerResponse
     */
    CompletableFuture<StopFormationCrawlerResponse> stopFormationCrawler(StopFormationCrawlerRequest request);

    /**
     * @param request the request parameters of SubmitOperatorTask  SubmitOperatorTaskRequest
     * @return SubmitOperatorTaskResponse
     */
    CompletableFuture<SubmitOperatorTaskResponse> submitOperatorTask(SubmitOperatorTaskRequest request);

    /**
     * <b>description</b> :
     * <p>提交结果集导出任务。调用前须先调用 ConfigureResultExport 配置导出目标（SLS 或 OSS），否则接口返回 APS.NotExists 错误。</p>
     * 
     * @param request the request parameters of SubmitResultExportJob  SubmitResultExportJobRequest
     * @return SubmitResultExportJobResponse
     */
    CompletableFuture<SubmitResultExportJobResponse> submitResultExportJob(SubmitResultExportJobRequest request);

    /**
     * <b>description</b> :
     * <p>  Regional public endpoint: <code>adb.&lt;region-id&gt;.aliyuncs.com</code>. Example: <code>adb.cn-hangzhou.aliyuncs.com</code>.</p>
     * <ul>
     * <li>Regional Virtual Private Cloud (VPC) endpoint: <code>adb-vpc.&lt;region-id&gt;.aliyuncs.com</code>. Example: <code>adb-vpc.cn-hangzhou.aliyuncs.com</code>.<blockquote>
     * <p> If HTTP status code 409 is returned when you call this operation in the China (Qingdao), China (Shenzhen), China (Guangzhou), or China (Hong Kong) region, contact technical support.</p>
     * </blockquote>
     * </li>
     * </ul>
     * 
     * @param request the request parameters of SubmitSparkApp  SubmitSparkAppRequest
     * @return SubmitSparkAppResponse
     */
    CompletableFuture<SubmitSparkAppResponse> submitSparkApp(SubmitSparkAppRequest request);

    /**
     * <b>description</b> :
     * <ul>
     * <li>The public endpoint for the region: <code>adb.&lt;region-id&gt;.aliyuncs.com</code>. Example: <code>adb.cn-hangzhou.aliyuncs.com</code>.</li>
     * <li>The VPC endpoint for the region: <code>adb-vpc.&lt;region-id&gt;.aliyuncs.com</code>. Example: <code>adb-vpc.cn-hangzhou.aliyuncs.com</code>.<blockquote>
     * <p>If you encounter a 409 fault when initiating requests in China (Qingdao), China (Shenzhen), China (Guangzhou), or Hong Kong (China), contact technical support.</p>
     * </blockquote>
     * </li>
     * </ul>
     * 
     * @param request the request parameters of SubmitSparkLogAnalyzeTask  SubmitSparkLogAnalyzeTaskRequest
     * @return SubmitSparkLogAnalyzeTaskResponse
     */
    CompletableFuture<SubmitSparkLogAnalyzeTaskResponse> submitSparkLogAnalyzeTask(SubmitSparkLogAnalyzeTaskRequest request);

    /**
     * @param request the request parameters of SuspendApsJob  SuspendApsJobRequest
     * @return SuspendApsJobResponse
     */
    CompletableFuture<SuspendApsJobResponse> suspendApsJob(SuspendApsJobRequest request);

    /**
     * @param request the request parameters of TriggerKnowledgeFileParse  TriggerKnowledgeFileParseRequest
     * @return TriggerKnowledgeFileParseResponse
     */
    CompletableFuture<TriggerKnowledgeFileParseResponse> triggerKnowledgeFileParse(TriggerKnowledgeFileParseRequest request);

    /**
     * <b>description</b> :
     * <p>For information about the endpoints of AnalyticDB for MySQL, see <a href="https://help.aliyun.com/document_detail/612373.html">Endpoints</a>.</p>
     * 
     * @param request the request parameters of UnbindAccount  UnbindAccountRequest
     * @return UnbindAccountResponse
     */
    CompletableFuture<UnbindAccountResponse> unbindAccount(UnbindAccountRequest request);

    /**
     * <b>description</b> :
     * <p>For information about the endpoints of AnalyticDB for MySQL, see <a href="https://help.aliyun.com/document_detail/612373.html">Endpoints</a>.</p>
     * 
     * @param request the request parameters of UnbindDBResourceGroupWithUser  UnbindDBResourceGroupWithUserRequest
     * @return UnbindDBResourceGroupWithUserResponse
     */
    CompletableFuture<UnbindDBResourceGroupWithUserResponse> unbindDBResourceGroupWithUser(UnbindDBResourceGroupWithUserRequest request);

    /**
     * @param request the request parameters of UpdateApsWebhook  UpdateApsWebhookRequest
     * @return UpdateApsWebhookResponse
     */
    CompletableFuture<UpdateApsWebhookResponse> updateApsWebhook(UpdateApsWebhookRequest request);

    /**
     * @param request the request parameters of UpdateFormationCrawler  UpdateFormationCrawlerRequest
     * @return UpdateFormationCrawlerResponse
     */
    CompletableFuture<UpdateFormationCrawlerResponse> updateFormationCrawler(UpdateFormationCrawlerRequest request);

    /**
     * @param request the request parameters of UpdateFormationCrawlerScheduleState  UpdateFormationCrawlerScheduleStateRequest
     * @return UpdateFormationCrawlerScheduleStateResponse
     */
    CompletableFuture<UpdateFormationCrawlerScheduleStateResponse> updateFormationCrawlerScheduleState(UpdateFormationCrawlerScheduleStateRequest request);

    /**
     * @param request the request parameters of UpdateKnowledgeFileTitle  UpdateKnowledgeFileTitleRequest
     * @return UpdateKnowledgeFileTitleResponse
     */
    CompletableFuture<UpdateKnowledgeFileTitleResponse> updateKnowledgeFileTitle(UpdateKnowledgeFileTitleRequest request);

    /**
     * <b>description</b> :
     * <p>更新湖存储。LakeStorageId 和 DBClusterId 为更新湖存储的必要标识，实际调用时需同时传入，未传时请求会被拒绝。</p>
     * 
     * @param request the request parameters of UpdateLakeStorage  UpdateLakeStorageRequest
     * @return UpdateLakeStorageResponse
     */
    CompletableFuture<UpdateLakeStorageResponse> updateLakeStorage(UpdateLakeStorageRequest request);

    /**
     * <b>description</b> :
     * <p>  Regional public endpoint: <code>adb.&lt;region-id&gt;.aliyuncs.com</code>. Example: <code>adb.cn-hangzhou.aliyuncs.com</code>.</p>
     * <ul>
     * <li>Regional Virtual Private Cloud (VPC) endpoint: <code>adb-vpc.&lt;region-id&gt;.aliyuncs.com</code>. Example: <code>adb-vpc.cn-hangzhou.aliyuncs.com</code>.<blockquote>
     * <p> If HTTP status code 409 is returned when you call this operation in the China (Qingdao), China (Shenzhen), China (Guangzhou), or China (Hong Kong) region, contact technical support.</p>
     * </blockquote>
     * </li>
     * </ul>
     * 
     * @param request the request parameters of UpdateSparkTemplateFile  UpdateSparkTemplateFileRequest
     * @return UpdateSparkTemplateFileResponse
     */
    CompletableFuture<UpdateSparkTemplateFileResponse> updateSparkTemplateFile(UpdateSparkTemplateFileRequest request);

    /**
     * @param request the request parameters of UpgradeKernelVersion  UpgradeKernelVersionRequest
     * @return UpgradeKernelVersionResponse
     */
    CompletableFuture<UpgradeKernelVersionResponse> upgradeKernelVersion(UpgradeKernelVersionRequest request);

}
