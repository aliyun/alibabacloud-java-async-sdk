// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.dms_enterprise20181101;

import com.aliyun.core.utils.SdkAutoCloseable;
import com.aliyun.sdk.service.dms_enterprise20181101.models.*;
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
     * @param request the request parameters of AddAuthorityTemplateItems  AddAuthorityTemplateItemsRequest
     * @return AddAuthorityTemplateItemsResponse
     */
    CompletableFuture<AddAuthorityTemplateItemsResponse> addAuthorityTemplateItems(AddAuthorityTemplateItemsRequest request);

    /**
     * @param request the request parameters of AddDesensitizationRule  AddDesensitizationRuleRequest
     * @return AddDesensitizationRuleResponse
     */
    CompletableFuture<AddDesensitizationRuleResponse> addDesensitizationRule(AddDesensitizationRuleRequest request);

    /**
     * <b>description</b> :
     * <p>Your system role must be DBA or administrator. To view your system role, see <a href="https://help.aliyun.com/document_detail/324212.html">View my system role</a>.</p>
     * 
     * @param request the request parameters of AddInstance  AddInstanceRequest
     * @return AddInstanceResponse
     */
    CompletableFuture<AddInstanceResponse> addInstance(AddInstanceRequest request);

    /**
     * <b>description</b> :
     * <p>Before you begin: Your user role must be administrator, DBA, or storage management administrator.<br>Additional information:</p>
     * <ul>
     * <li>Before adding a node flow developer, first add the user as a workspace member. </li>
     * <li>This operation does not support transferring node flow owners. Invoke the <a href="https://help.aliyun.com/document_detail/424761.html">ChangLhDagOwner</a> operation to transfer the node flow owner of a project workspace.</li>
     * <li>For more information about role assignments in a data warehouse development project workspace, see <a href="https://help.aliyun.com/document_detail/410893.html">Project workspace permission system</a>.</li>
     * </ul>
     * 
     * @param request the request parameters of AddLhMembers  AddLhMembersRequest
     * @return AddLhMembersResponse
     */
    CompletableFuture<AddLhMembersResponse> addLhMembers(AddLhMembersRequest request);

    /**
     * @param request the request parameters of AddLogicTableRouteConfig  AddLogicTableRouteConfigRequest
     * @return AddLogicTableRouteConfigResponse
     */
    CompletableFuture<AddLogicTableRouteConfigResponse> addLogicTableRouteConfig(AddLogicTableRouteConfigRequest request);

    /**
     * @param request the request parameters of AddTableToCategory  AddTableToCategoryRequest
     * @return AddTableToCategoryResponse
     */
    CompletableFuture<AddTableToCategoryResponse> addTableToCategory(AddTableToCategoryRequest request);

    /**
     * <b>description</b> :
     * <h3>Before you begin</h3>
     * <p>The edges to be added must meet the following requirements. Otherwise, the edges cannot be added:</p>
     * <ol>
     * <li>The specified edge endpoints exist in the task flow DAG specified by DagId. </li>
     * <li>After the directed edges are added, the DAG does not contain cycles.</li>
     * </ol>
     * 
     * @param request the request parameters of AddTaskFlowEdges  AddTaskFlowEdgesRequest
     * @return AddTaskFlowEdgesResponse
     */
    CompletableFuture<AddTaskFlowEdgesResponse> addTaskFlowEdges(AddTaskFlowEdgesRequest request);

    /**
     * <b>description</b> :
     * <h2>Before you begin</h2>
     * <ul>
     * <li>A virtual private cloud (VPC) is created.</li>
     * <li>You have logged on to the Data Management (DMS) console by using an Alibaba Cloud account or a privileged Resource Access Management (RAM) user, and granted DMS the permissions to access cloud resources (AliyunDMSProcessingDataRolePolicy).</li>
     * </ul>
     * 
     * @param request the request parameters of AddWorkspaceUser  AddWorkspaceUserRequest
     * @return AddWorkspaceUserResponse
     */
    CompletableFuture<AddWorkspaceUserResponse> addWorkspaceUser(AddWorkspaceUserRequest request);

    /**
     * <b>description</b> :
     * <p>You must meet the following requirements before you can call this API operation:</p>
     * <ul>
     * <li>The database is ApsaraDB RDS for MySQL, PolarDB for MySQL, AnalyticDB for MySQL, ApsaraDB RDS for PostgreSQL, PolarDB for PostgreSQL, AnalyticDB for PostgreSQL, Oracle, or OpenGauss.</li>
     * <li>The control mode of the instance is Security Collaboration. For more information about control modes, see <a href="https://help.aliyun.com/document_detail/151629.html">Control modes</a>.</li>
     * </ul>
     * 
     * @param request the request parameters of AnalyzeSQLLineage  AnalyzeSQLLineageRequest
     * @return AnalyzeSQLLineageResponse
     */
    CompletableFuture<AnalyzeSQLLineageResponse> analyzeSQLLineage(AnalyzeSQLLineageRequest request);

    /**
     * <b>description</b> :
     * <p>Answers syntax questions for the corresponding database engine based on a specified database ID.</p>
     * 
     * @param request the request parameters of AnswerSqlSyntaxByMetaAgent  AnswerSqlSyntaxByMetaAgentRequest
     * @return AnswerSqlSyntaxByMetaAgentResponse
     */
    CompletableFuture<AnswerSqlSyntaxByMetaAgentResponse> answerSqlSyntaxByMetaAgent(AnswerSqlSyntaxByMetaAgentRequest request);

    /**
     * @param request the request parameters of ApproveOrder  ApproveOrderRequest
     * @return ApproveOrderResponse
     */
    CompletableFuture<ApproveOrderResponse> approveOrder(ApproveOrderRequest request);

    /**
     * <b>description</b> :
     * <p>Streams asset Q&amp;A results over Server-Sent Events (SSE). If DbId is specified, the Q&amp;A is performed within the specified database by using the asset_answer_agent. If DbId is not specified, tenant-level cross-database global Q&amp;A is performed by using the tenant_answer_agent.</p>
     * 
     * @param request the request parameters of AssetAnswerSSE  AssetAnswerSSERequest
     * @return AssetAnswerSSEResponse
     */
    CompletableFuture<AssetAnswerSSEResponse> assetAnswerSSE(AssetAnswerSSERequest request);

    ResponseIterable<AssetAnswerSSEResponseBody> assetAnswerSSEWithResponseIterable(AssetAnswerSSERequest request);

    /**
     * <b>description</b> :
     * <p>Submits an asynchronous export task with the same filter conditions as SearchInventoryAsset or ExportInventoryAsset. The API immediately returns an exportTaskId with the status set to RUNNING. After the system generates an XLSX file and uploads it to OSS in the background, poll the task status by calling GetInventoryExportTaskStatus. When the status is SUCCESS, a presigned downloadUrl is returned. The Size and Offset parameters are not required. A maximum of 50,000 records can be exported in a single request.</p>
     * 
     * @param request the request parameters of AsyncExportInventoryAsset  AsyncExportInventoryAssetRequest
     * @return AsyncExportInventoryAssetResponse
     */
    CompletableFuture<AsyncExportInventoryAssetResponse> asyncExportInventoryAsset(AsyncExportInventoryAssetRequest request);

    /**
     * <b>description</b> :
     * <p>Submits an asynchronous export task with the same filter conditions as SearchInventoryKnowledge or ExportInventoryKnowledge. The API immediately returns an exportTaskId with the status set to RUNNING. After the system generates an XLSX file and uploads it to OSS in the background, you can poll the task status by calling GetInventoryExportTaskStatus. When the status is SUCCESS, a pre-signed downloadUrl is returned. The Size and Offset parameters are not required. A maximum of 50,000 records can be exported in a single task.</p>
     * 
     * @param request the request parameters of AsyncExportInventoryKnowledge  AsyncExportInventoryKnowledgeRequest
     * @return AsyncExportInventoryKnowledgeResponse
     */
    CompletableFuture<AsyncExportInventoryKnowledgeResponse> asyncExportInventoryKnowledge(AsyncExportInventoryKnowledgeRequest request);

    /**
     * <b>description</b> :
     * <p>During data backfill, the task flow performs sequential execution by date. You can specify ascending or descending order by date to execute. After the data backfill is complete, you can specify a date or date range and a node range to run the task flow.</p>
     * 
     * @param request the request parameters of BackFill  BackFillRequest
     * @return BackFillResponse
     */
    CompletableFuture<BackFillResponse> backFill(BackFillRequest request);

    /**
     * @param request the request parameters of BatchCreateDataLakePartitions  BatchCreateDataLakePartitionsRequest
     * @return BatchCreateDataLakePartitionsResponse
     */
    CompletableFuture<BatchCreateDataLakePartitionsResponse> batchCreateDataLakePartitions(BatchCreateDataLakePartitionsRequest request);

    /**
     * @param request the request parameters of BatchDeleteDataLakePartitions  BatchDeleteDataLakePartitionsRequest
     * @return BatchDeleteDataLakePartitionsResponse
     */
    CompletableFuture<BatchDeleteDataLakePartitionsResponse> batchDeleteDataLakePartitions(BatchDeleteDataLakePartitionsRequest request);

    /**
     * @param request the request parameters of BatchUpdateDataLakePartitions  BatchUpdateDataLakePartitionsRequest
     * @return BatchUpdateDataLakePartitionsResponse
     */
    CompletableFuture<BatchUpdateDataLakePartitionsResponse> batchUpdateDataLakePartitions(BatchUpdateDataLakePartitionsRequest request);

    /**
     * @param request the request parameters of BuyPayAsYouGoOrder  BuyPayAsYouGoOrderRequest
     * @return BuyPayAsYouGoOrderResponse
     */
    CompletableFuture<BuyPayAsYouGoOrderResponse> buyPayAsYouGoOrder(BuyPayAsYouGoOrderRequest request);

    /**
     * <b>description</b> :
     * <p><em>[Deprecated]</em>* ChangeColumnSecLevel is deprecated. Call the <a href="https://help.aliyun.com/document_detail/2536099.html">ChangeColumnSecurityLevel</a> operation to modify the sensitivity level of a column.</p>
     * 
     * @param request the request parameters of ChangeColumnSecLevel  ChangeColumnSecLevelRequest
     * @return ChangeColumnSecLevelResponse
     */
    CompletableFuture<ChangeColumnSecLevelResponse> changeColumnSecLevel(ChangeColumnSecLevelRequest request);

    /**
     * @param request the request parameters of ChangeColumnSecurityLevel  ChangeColumnSecurityLevelRequest
     * @return ChangeColumnSecurityLevelResponse
     */
    CompletableFuture<ChangeColumnSecurityLevelResponse> changeColumnSecurityLevel(ChangeColumnSecurityLevelRequest request);

    /**
     * <b>description</b> :
     * <p>Additional information:</p>
     * <ul>
     * <li>After the task flow owner is transferred, the owner of the published task flow remains unchanged.</li>
     * <li>You can call the <a href="https://help.aliyun.com/document_detail/424712.html">ReDeployLhDagVersion</a> operation to redeploy a historical version of the task flow.</li>
     * </ul>
     * 
     * @param request the request parameters of ChangeLhDagOwner  ChangeLhDagOwnerRequest
     * @return ChangeLhDagOwnerResponse
     */
    CompletableFuture<ChangeLhDagOwnerResponse> changeLhDagOwner(ChangeLhDagOwnerRequest request);

    /**
     * @param request the request parameters of CheckBatchTableAccessPermission  CheckBatchTableAccessPermissionRequest
     * @return CheckBatchTableAccessPermissionResponse
     */
    CompletableFuture<CheckBatchTableAccessPermissionResponse> checkBatchTableAccessPermission(CheckBatchTableAccessPermissionRequest request);

    /**
     * <b>description</b> :
     * <p>Queries the execution status and progress information of an asset inventory task, including the subtask list, progress percentage, and knowledge statistics.</p>
     * 
     * @param request the request parameters of CheckInventoryJob  CheckInventoryJobRequest
     * @return CheckInventoryJobResponse
     */
    CompletableFuture<CheckInventoryJobResponse> checkInventoryJob(CheckInventoryJobRequest request);

    /**
     * <b>description</b> :
     * <p>Clears all tables mounted under a specified business category while keeping the category structure unchanged. The category level is not limited (L1 to L4 are all supported). The operation recursively covers all descendant categories with the specified category as the root. It only unmounts the tables from the categories and does not delete any categories. If DryRun is set to true, the operation only returns the statistics of affected items without actually clearing them.</p>
     * 
     * @param request the request parameters of ClearCategoryMountedTables  ClearCategoryMountedTablesRequest
     * @return ClearCategoryMountedTablesResponse
     */
    CompletableFuture<ClearCategoryMountedTablesResponse> clearCategoryMountedTables(ClearCategoryMountedTablesRequest request);

    /**
     * @param request the request parameters of CloneStandardGroup  CloneStandardGroupRequest
     * @return CloneStandardGroupResponse
     */
    CompletableFuture<CloneStandardGroupResponse> cloneStandardGroup(CloneStandardGroupRequest request);

    /**
     * @param request the request parameters of CloseOrder  CloseOrderRequest
     * @return CloseOrderResponse
     */
    CompletableFuture<CloseOrderResponse> closeOrder(CloseOrderRequest request);

    /**
     * <b>description</b> :
     * <p>Confirms a single knowledge entry in an inventory task and marks it as certified (unlocked level).</p>
     * 
     * @param request the request parameters of ConfirmInventoryKnowledge  ConfirmInventoryKnowledgeRequest
     * @return ConfirmInventoryKnowledgeResponse
     */
    CompletableFuture<ConfirmInventoryKnowledgeResponse> confirmInventoryKnowledge(ConfirmInventoryKnowledgeRequest request);

    /**
     * @param request the request parameters of CreateAbacAuthorization  CreateAbacAuthorizationRequest
     * @return CreateAbacAuthorizationResponse
     */
    CompletableFuture<CreateAbacAuthorizationResponse> createAbacAuthorization(CreateAbacAuthorizationRequest request);

    /**
     * <b>description</b> :
     * <p>Currently, this feature is in the phased release phase. Only users who have phased out can use this feature and related APIs. For more information about the policy feature, see <a href="https://help.aliyun.com/document_detail/2848565.html">Manage policies</a>.</p>
     * 
     * @param request the request parameters of CreateAbacPolicy  CreateAbacPolicyRequest
     * @return CreateAbacPolicyResponse
     */
    CompletableFuture<CreateAbacPolicyResponse> createAbacPolicy(CreateAbacPolicyRequest request);

    /**
     * <b>description</b> :
     * <p>You are a database administrator (DBA) or a Data Management (DMS) administrator. For more information about how to view system roles, see <a href="https://help.aliyun.com/document_detail/324212.html">View system roles</a>.</p>
     * 
     * @param request the request parameters of CreateAuthorityTemplate  CreateAuthorityTemplateRequest
     * @return CreateAuthorityTemplateResponse
     */
    CompletableFuture<CreateAuthorityTemplateResponse> createAuthorityTemplate(CreateAuthorityTemplateRequest request);

    /**
     * <b>description</b> :
     * <p>You can call this API operation only for database instances that are managed in Security Collaboration mode.</p>
     * 
     * @param request the request parameters of CreateDataArchiveOrder  CreateDataArchiveOrderRequest
     * @return CreateDataArchiveOrderResponse
     */
    CompletableFuture<CreateDataArchiveOrderResponse> createDataArchiveOrder(CreateDataArchiveOrderRequest request);

    /**
     * <b>description</b> :
     * <p>For more information about the Normal Data Modify feature, see <a href="https://help.aliyun.com/document_detail/58419.html">Change regular data</a>.</p>
     * 
     * @param request the request parameters of CreateDataCorrectOrder  CreateDataCorrectOrderRequest
     * @return CreateDataCorrectOrderResponse
     */
    CompletableFuture<CreateDataCorrectOrderResponse> createDataCorrectOrder(CreateDataCorrectOrderRequest request);

    /**
     * <b>description</b> :
     * <p>This API currently supports only MySQL instances under Security Collaboration control mode.
     * For more information about this feature, see <a href="https://help.aliyun.com/document_detail/162507.html">Historical Data Cleanup</a>.</p>
     * 
     * @param request the request parameters of CreateDataCronClearOrder  CreateDataCronClearOrderRequest
     * @return CreateDataCronClearOrderResponse
     */
    CompletableFuture<CreateDataCronClearOrderResponse> createDataCronClearOrder(CreateDataCronClearOrderRequest request);

    /**
     * <b>description</b> :
     * <p>Only database instances in the Security Collaboration management mode can call this API.</p>
     * 
     * @param request the request parameters of CreateDataExportOrder  CreateDataExportOrderRequest
     * @return CreateDataExportOrderResponse
     */
    CompletableFuture<CreateDataExportOrderResponse> createDataExportOrder(CreateDataExportOrderRequest request);

    /**
     * <b>description</b> :
     * <p>Only database instances whose control mode is set to Security Collaboration can call this API operation.
     * For more information about this feature, see <a href="https://help.aliyun.com/document_detail/161439.html">Data import</a>.</p>
     * 
     * @param request the request parameters of CreateDataImportOrder  CreateDataImportOrderRequest
     * @return CreateDataImportOrderResponse
     */
    CompletableFuture<CreateDataImportOrderResponse> createDataImportOrder(CreateDataImportOrderRequest request);

    /**
     * @param request the request parameters of CreateDataLakeDatabase  CreateDataLakeDatabaseRequest
     * @return CreateDataLakeDatabaseResponse
     */
    CompletableFuture<CreateDataLakeDatabaseResponse> createDataLakeDatabase(CreateDataLakeDatabaseRequest request);

    /**
     * @param request the request parameters of CreateDataLakeFunction  CreateDataLakeFunctionRequest
     * @return CreateDataLakeFunctionResponse
     */
    CompletableFuture<CreateDataLakeFunctionResponse> createDataLakeFunction(CreateDataLakeFunctionRequest request);

    /**
     * @param request the request parameters of CreateDataLakePartition  CreateDataLakePartitionRequest
     * @return CreateDataLakePartitionResponse
     */
    CompletableFuture<CreateDataLakePartitionResponse> createDataLakePartition(CreateDataLakePartitionRequest request);

    /**
     * @param request the request parameters of CreateDataLakeTable  CreateDataLakeTableRequest
     * @return CreateDataLakeTableResponse
     */
    CompletableFuture<CreateDataLakeTableResponse> createDataLakeTable(CreateDataLakeTableRequest request);

    /**
     * <b>description</b> :
     * <p>This operation is available only for instances that are managed in Security Collaboration mode.</p>
     * 
     * @param request the request parameters of CreateDataTrackOrder  CreateDataTrackOrderRequest
     * @return CreateDataTrackOrderResponse
     */
    CompletableFuture<CreateDataTrackOrderResponse> createDataTrackOrder(CreateDataTrackOrderRequest request);

    /**
     * <b>description</b> :
     * <p>Only database instances in the Security Collaboration management mode can call this API.</p>
     * 
     * @param request the request parameters of CreateDatabaseExportOrder  CreateDatabaseExportOrderRequest
     * @return CreateDatabaseExportOrderResponse
     */
    CompletableFuture<CreateDatabaseExportOrderResponse> createDatabaseExportOrder(CreateDatabaseExportOrderRequest request);

    /**
     * <b>description</b> :
     * <h2>请求说明</h2>
     * <ul>
     * <li><code>workspaceOption</code> 参数指示是否新建工作空间，默认使用已有工作空间。</li>
     * <li>如果选择新建工作空间 (<code>CreateNewInstance</code>)，则必须提供 <code>workspaceName</code> 和 <code>workspaceDescription</code>。</li>
     * <li><code>vpcId</code>, <code>VSwitchID</code>, <code>zoneId</code>, <code>regionCode</code>, <code>ResourceQuota</code>, <code>Replicas</code>, <code>storageType</code>, <code>dbInstanceClass</code>, <code>dbEngineVersion</code>, <code>kvstoreEngineVersion</code> 是必填项。</li>
     * <li>当 <code>storageType</code> 为 <code>oss</code> 时，需要指定 <code>ossBucketResourceId</code> 和 <code>ossPath</code>。</li>
     * <li>如果需要新建数据库实例，则必须提供 <code>instanceAccount</code> 和 <code>instancePassword</code>。</li>
     * <li>预付费模式下，<code>PayPeriodType</code> 和 <code>PayPeriod</code> 必须填写。</li>
     * <li>可以通过设置 <code>dryRun</code> 为 <code>true</code> 来执行预检查而不实际创建实例。</li>
     * </ul>
     * 
     * @param request the request parameters of CreateDifyInstance  CreateDifyInstanceRequest
     * @return CreateDifyInstanceResponse
     */
    CompletableFuture<CreateDifyInstanceResponse> createDifyInstance(CreateDifyInstanceRequest request);

    /**
     * <b>description</b> :
     * <p>Creates an asset inventory task. You can select instances, databases, or tables as the dimension for knowledge inventory. The task ID is returned.</p>
     * 
     * @param request the request parameters of CreateForecastAgent  CreateForecastAgentRequest
     * @return CreateForecastAgentResponse
     */
    CompletableFuture<CreateForecastAgentResponse> createForecastAgent(CreateForecastAgentRequest request);

    /**
     * <b>description</b> :
     * <ul>
     * <li>This API supports only instances whose control mode is Security Collaboration. For more information, see <a href="https://help.aliyun.com/document_detail/96145.html">Lockless Data Change</a> and <a href="https://help.aliyun.com/document_detail/98373.html">Lockless Schema Evolution</a>.</li>
     * <li>After successfully invoking CreateFreeLockCorrectOrder, you must also invoke the <a href="https://help.aliyun.com/document_detail/465869.html">SubmitOrderApproval</a> API to submit the ticket for approval, the <a href="https://help.aliyun.com/document_detail/465870.html">ApproveOrder</a> API to approve the ticket, and the <a href="https://help.aliyun.com/document_detail/466296.html">ExecuteDataCorrect</a> API to execute the data change.</li>
     * </ul>
     * 
     * @param request the request parameters of CreateFreeLockCorrectOrder  CreateFreeLockCorrectOrderRequest
     * @return CreateFreeLockCorrectOrderResponse
     */
    CompletableFuture<CreateFreeLockCorrectOrderResponse> createFreeLockCorrectOrder(CreateFreeLockCorrectOrderRequest request);

    /**
     * <b>description</b> :
     * <p>Creates an asset inventory task. You can perform a knowledge inventory at the instance, database, or table level. The task ID is returned.</p>
     * 
     * @param request the request parameters of CreateInventoryJob  CreateInventoryJobRequest
     * @return CreateInventoryJobResponse
     */
    CompletableFuture<CreateInventoryJobResponse> createInventoryJob(CreateInventoryJobRequest request);

    /**
     * <b>description</b> :
     * <ul>
     * <li>The workspace name must be unique within a tenant. If a workspace with the same name already exists within the tenant, the call may fail.</li>
     * <li>You can call the <a href="https://help.aliyun.com/document_detail/424379.html">GetLhSpaceByName</a> operation to query whether a workspace with a specific name already exists as a DMS administrator or database administrator (DBA).</li>
     * </ul>
     * 
     * @param request the request parameters of CreateLakeHouseSpace  CreateLakeHouseSpaceRequest
     * @return CreateLakeHouseSpaceResponse
     */
    CompletableFuture<CreateLakeHouseSpaceResponse> createLakeHouseSpace(CreateLakeHouseSpaceRequest request);

    /**
     * @param request the request parameters of CreateLogicDatabase  CreateLogicDatabaseRequest
     * @return CreateLogicDatabaseResponse
     */
    CompletableFuture<CreateLogicDatabaseResponse> createLogicDatabase(CreateLogicDatabaseRequest request);

    /**
     * @param request the request parameters of CreateMetaCategory  CreateMetaCategoryRequest
     * @return CreateMetaCategoryResponse
     */
    CompletableFuture<CreateMetaCategoryResponse> createMetaCategory(CreateMetaCategoryRequest request);

    /**
     * <b>description</b> :
     * <p>To simplify the process of creating tickets, call the dedicated API operations to create the following types of tickets:</p>
     * <ul>
     * <li>Common data change ticket: Call the <a href="https://help.aliyun.com/document_detail/208388.html">CreateDataCorrectOrder</a> operation.</li>
     * <li>Historical data cleanup ticket: Call the <a href="https://help.aliyun.com/document_detail/208385.html">CreateDataCronClearOrder</a> operation.</li>
     * <li>Data import ticket: Call the <a href="https://help.aliyun.com/document_detail/208387.html">CreateDataImportOrder</a> operation.</li>
     * <li>Lock-free change ticket: Call the <a href="https://help.aliyun.com/document_detail/208386.html">CreateFreeLockCorrectOrder</a> operation.</li>
     * </ul>
     * 
     * @param request the request parameters of CreateOrder  CreateOrderRequest
     * @return CreateOrderResponse
     */
    CompletableFuture<CreateOrderResponse> createOrder(CreateOrderRequest request);

    /**
     * <b>description</b> :
     * <p>You can call this API operation only for database instances that are managed in Security Collaboration mode.</p>
     * 
     * @param request the request parameters of CreateProcCorrectOrder  CreateProcCorrectOrderRequest
     * @return CreateProcCorrectOrderResponse
     */
    CompletableFuture<CreateProcCorrectOrderResponse> createProcCorrectOrder(CreateProcCorrectOrderRequest request);

    /**
     * <b>description</b> :
     * <ul>
     * <li>The database type of the instance is MySQL or MariaDB. Supported databases include ApsaraDB RDS for MySQL, PolarDB for MySQL, PolarDB-X, AnalyticDB for MySQL, self-managed MySQL and MariaDB databases, and MySQL and MariaDB databases on third-party clouds.</li>
     * <li>The database instance is deployed in the China (Hangzhou) or China (Beijing) region.</li>
     * <li>Your user role is Administrator, DBA, or the owner of the target instance.</li>
     * </ul>
     * 
     * @param request the request parameters of CreateProxy  CreateProxyRequest
     * @return CreateProxyResponse
     */
    CompletableFuture<CreateProxyResponse> createProxy(CreateProxyRequest request);

    /**
     * <b>description</b> :
     * <ul>
     * <li>The data security protection feature is enabled for the instance.</li>
     * <li>Your user role is the administrator role, DBA role, or the owner of data security protection for the current instance.</li>
     * </ul>
     * 
     * @param request the request parameters of CreateProxyAccess  CreateProxyAccessRequest
     * @return CreateProxyAccessResponse
     */
    CompletableFuture<CreateProxyAccessResponse> createProxyAccess(CreateProxyAccessRequest request);

    /**
     * <b>description</b> :
     * <p>Only database instances in the Security Collaboration management mode can call this API.</p>
     * 
     * @param request the request parameters of CreatePublishGroupTask  CreatePublishGroupTaskRequest
     * @return CreatePublishGroupTaskResponse
     */
    CompletableFuture<CreatePublishGroupTaskResponse> createPublishGroupTask(CreatePublishGroupTaskRequest request);

    /**
     * <b>description</b> :
     * <p>You can call this operation only for database instances that are managed in Security Collaboration mode.
     * For more information about the SQL review feature, see <a href="https://help.aliyun.com/document_detail/60374.html">SQL review</a>.</p>
     * 
     * @param request the request parameters of CreateSQLReviewOrder  CreateSQLReviewOrderRequest
     * @return CreateSQLReviewOrderResponse
     */
    CompletableFuture<CreateSQLReviewOrderResponse> createSQLReviewOrder(CreateSQLReviewOrderRequest request);

    /**
     * @param request the request parameters of CreateScenario  CreateScenarioRequest
     * @return CreateScenarioResponse
     */
    CompletableFuture<CreateScenarioResponse> createScenario(CreateScenarioRequest request);

    /**
     * @param request the request parameters of CreateStandardGroup  CreateStandardGroupRequest
     * @return CreateStandardGroupResponse
     */
    CompletableFuture<CreateStandardGroupResponse> createStandardGroup(CreateStandardGroupRequest request);

    /**
     * <b>description</b> :
     * <p>Only database instances in the Security Collaboration management mode can call this API.</p>
     * 
     * @param request the request parameters of CreateStructSyncOrder  CreateStructSyncOrderRequest
     * @return CreateStructSyncOrderResponse
     */
    CompletableFuture<CreateStructSyncOrderResponse> createStructSyncOrder(CreateStructSyncOrderRequest request);

    /**
     * @param request the request parameters of CreateTask  CreateTaskRequest
     * @return CreateTaskResponse
     */
    CompletableFuture<CreateTaskResponse> createTask(CreateTaskRequest request);

    /**
     * @param request the request parameters of CreateTaskFlow  CreateTaskFlowRequest
     * @return CreateTaskFlowResponse
     */
    CompletableFuture<CreateTaskFlowResponse> createTaskFlow(CreateTaskFlowRequest request);

    /**
     * @param request the request parameters of CreateUploadFileJob  CreateUploadFileJobRequest
     * @return CreateUploadFileJobResponse
     */
    CompletableFuture<CreateUploadFileJobResponse> createUploadFileJob(CreateUploadFileJobRequest request);

    /**
     * @param request the request parameters of CreateUploadOSSFileJob  CreateUploadOSSFileJobRequest
     * @return CreateUploadOSSFileJobResponse
     */
    CompletableFuture<CreateUploadOSSFileJobResponse> createUploadOSSFileJob(CreateUploadOSSFileJobRequest request);

    /**
     * @param request the request parameters of CreateWorkFlowNode  CreateWorkFlowNodeRequest
     * @return CreateWorkFlowNodeResponse
     */
    CompletableFuture<CreateWorkFlowNodeResponse> createWorkFlowNode(CreateWorkFlowNodeRequest request);

    /**
     * @param request the request parameters of CreateWorkFlowTemplate  CreateWorkFlowTemplateRequest
     * @return CreateWorkFlowTemplateResponse
     */
    CompletableFuture<CreateWorkFlowTemplateResponse> createWorkFlowTemplate(CreateWorkFlowTemplateRequest request);

    /**
     * <b>description</b> :
     * <h2>Before you begin</h2>
     * <ul>
     * <li>A VPC is created.</li>
     * <li>Logon to the DMS console by using an Alibaba Cloud account or a Resource Access Management (RAM) user with the required permissions, and grant DMS the permissions to access cloud resources (AliyunDMSProcessingDataRolePolicy).</li>
     * </ul>
     * 
     * @param request the request parameters of CreateWorkspace  CreateWorkspaceRequest
     * @return CreateWorkspaceResponse
     */
    CompletableFuture<CreateWorkspaceResponse> createWorkspace(CreateWorkspaceRequest request);

    /**
     * @param request the request parameters of DeleteAbacAuthorization  DeleteAbacAuthorizationRequest
     * @return DeleteAbacAuthorizationResponse
     */
    CompletableFuture<DeleteAbacAuthorizationResponse> deleteAbacAuthorization(DeleteAbacAuthorizationRequest request);

    /**
     * @param request the request parameters of DeleteAbacPolicy  DeleteAbacPolicyRequest
     * @return DeleteAbacPolicyResponse
     */
    CompletableFuture<DeleteAbacPolicyResponse> deleteAbacPolicy(DeleteAbacPolicyRequest request);

    /**
     * @param request the request parameters of DeleteAuthorityTemplate  DeleteAuthorityTemplateRequest
     * @return DeleteAuthorityTemplateResponse
     */
    CompletableFuture<DeleteAuthorityTemplateResponse> deleteAuthorityTemplate(DeleteAuthorityTemplateRequest request);

    /**
     * @param request the request parameters of DeleteDataLakeDatabase  DeleteDataLakeDatabaseRequest
     * @return DeleteDataLakeDatabaseResponse
     */
    CompletableFuture<DeleteDataLakeDatabaseResponse> deleteDataLakeDatabase(DeleteDataLakeDatabaseRequest request);

    /**
     * @param request the request parameters of DeleteDataLakeFunction  DeleteDataLakeFunctionRequest
     * @return DeleteDataLakeFunctionResponse
     */
    CompletableFuture<DeleteDataLakeFunctionResponse> deleteDataLakeFunction(DeleteDataLakeFunctionRequest request);

    /**
     * @param request the request parameters of DeleteDataLakePartition  DeleteDataLakePartitionRequest
     * @return DeleteDataLakePartitionResponse
     */
    CompletableFuture<DeleteDataLakePartitionResponse> deleteDataLakePartition(DeleteDataLakePartitionRequest request);

    /**
     * @param request the request parameters of DeleteDataLakeTable  DeleteDataLakeTableRequest
     * @return DeleteDataLakeTableResponse
     */
    CompletableFuture<DeleteDataLakeTableResponse> deleteDataLakeTable(DeleteDataLakeTableRequest request);

    /**
     * <b>description</b> :
     * <p>Note: You can call this operation only to remove a database instance from the instance list of DMS. The instance is not deleted or shut down.</p>
     * 
     * @param request the request parameters of DeleteInstance  DeleteInstanceRequest
     * @return DeleteInstanceResponse
     */
    CompletableFuture<DeleteInstanceResponse> deleteInstance(DeleteInstanceRequest request);

    /**
     * @param request the request parameters of DeleteLakeHouseSpace  DeleteLakeHouseSpaceRequest
     * @return DeleteLakeHouseSpaceResponse
     */
    CompletableFuture<DeleteLakeHouseSpaceResponse> deleteLakeHouseSpace(DeleteLakeHouseSpaceRequest request);

    /**
     * <b>description</b> :
     * <p>Before you begin: Your user role must be administrator, DBA, or project administrator.<br>Note: This operation does not support transferring task flow owners. To transfer a project workspace task flow owner, call the <a href="https://help.aliyun.com/document_detail/424761.html">ChangLhDagOwner</a> operation.</p>
     * 
     * @param request the request parameters of DeleteLhMembers  DeleteLhMembersRequest
     * @return DeleteLhMembersResponse
     */
    CompletableFuture<DeleteLhMembersResponse> deleteLhMembers(DeleteLhMembersRequest request);

    /**
     * @param request the request parameters of DeleteLogicDatabase  DeleteLogicDatabaseRequest
     * @return DeleteLogicDatabaseResponse
     */
    CompletableFuture<DeleteLogicDatabaseResponse> deleteLogicDatabase(DeleteLogicDatabaseRequest request);

    /**
     * @param request the request parameters of DeleteLogicTableRouteConfig  DeleteLogicTableRouteConfigRequest
     * @return DeleteLogicTableRouteConfigResponse
     */
    CompletableFuture<DeleteLogicTableRouteConfigResponse> deleteLogicTableRouteConfig(DeleteLogicTableRouteConfigRequest request);

    /**
     * @param request the request parameters of DeleteMetaCategory  DeleteMetaCategoryRequest
     * @return DeleteMetaCategoryResponse
     */
    CompletableFuture<DeleteMetaCategoryResponse> deleteMetaCategory(DeleteMetaCategoryRequest request);

    /**
     * <b>description</b> :
     * <p>After you disable this feature, your DB instance loses the JDBC protocol. All authorization information is recycled.</p>
     * 
     * @param request the request parameters of DeleteProxy  DeleteProxyRequest
     * @return DeleteProxyResponse
     */
    CompletableFuture<DeleteProxyResponse> deleteProxy(DeleteProxyRequest request);

    /**
     * @param request the request parameters of DeleteProxyAccess  DeleteProxyAccessRequest
     * @return DeleteProxyAccessResponse
     */
    CompletableFuture<DeleteProxyAccessResponse> deleteProxyAccess(DeleteProxyAccessRequest request);

    /**
     * <b>description</b> :
     * <p>When you call this operation, make sure that no task flow is specified in the business scenario.</p>
     * 
     * @param request the request parameters of DeleteScenario  DeleteScenarioRequest
     * @return DeleteScenarioResponse
     */
    CompletableFuture<DeleteScenarioResponse> deleteScenario(DeleteScenarioRequest request);

    /**
     * <b>description</b> :
     * <p>Before you call this API operation, make sure that the security rule set is not associated with an instance.</p>
     * 
     * @param request the request parameters of DeleteStandardGroup  DeleteStandardGroupRequest
     * @return DeleteStandardGroupResponse
     */
    CompletableFuture<DeleteStandardGroupResponse> deleteStandardGroup(DeleteStandardGroupRequest request);

    /**
     * @param request the request parameters of DeleteTask  DeleteTaskRequest
     * @return DeleteTaskResponse
     */
    CompletableFuture<DeleteTaskResponse> deleteTask(DeleteTaskRequest request);

    /**
     * @param request the request parameters of DeleteTaskFlow  DeleteTaskFlowRequest
     * @return DeleteTaskFlowResponse
     */
    CompletableFuture<DeleteTaskFlowResponse> deleteTaskFlow(DeleteTaskFlowRequest request);

    /**
     * <b>description</b> :
     * <p>This operation is used for multi-condition query. You can call it to delete the edges of a specified task flow that meet all specified conditions.</p>
     * 
     * @param request the request parameters of DeleteTaskFlowEdgesByCondition  DeleteTaskFlowEdgesByConditionRequest
     * @return DeleteTaskFlowEdgesByConditionResponse
     */
    CompletableFuture<DeleteTaskFlowEdgesByConditionResponse> deleteTaskFlowEdgesByCondition(DeleteTaskFlowEdgesByConditionRequest request);

    /**
     * <b>description</b> :
     * <ul>
     * <li>Only administrators can call this API operation to delete a user (Alibaba Cloud account) from DMS. For more information about deleting users, see <a href="https://help.aliyun.com/document_detail/60376.html">Manage DMS users</a>.</li>
     * <li>After a user is deleted, the data source permissions and data owner configurations of the user are revoked, and the user cannot log on to DMS unless the Alibaba Cloud account ID is added to DMS again.<blockquote>
     * <p>The delete operation only dissociates the Alibaba Cloud account from the user in DMS. It does not delete the Alibaba Cloud account.</p>
     * </blockquote>
     * </li>
     * </ul>
     * 
     * @param request the request parameters of DeleteUser  DeleteUserRequest
     * @return DeleteUserResponse
     */
    CompletableFuture<DeleteUserResponse> deleteUser(DeleteUserRequest request);

    /**
     * @param request the request parameters of DeleteWorkspace  DeleteWorkspaceRequest
     * @return DeleteWorkspaceResponse
     */
    CompletableFuture<DeleteWorkspaceResponse> deleteWorkspace(DeleteWorkspaceRequest request);

    /**
     * <b>description</b> :
     * <h2>请求说明</h2>
     * <ul>
     * <li><code>workspaceOption</code> 参数指示是否新建工作空间，默认使用已有工作空间。</li>
     * <li>如果选择新建工作空间 (<code>CreateNewInstance</code>)，则必须提供 <code>workspaceName</code> 和 <code>workspaceDescription</code>。</li>
     * <li><code>vpcId</code>, <code>VSwitchID</code>, <code>zoneId</code>, <code>regionCode</code>, <code>ResourceQuota</code>, <code>Replicas</code>, <code>storageType</code>, <code>dbInstanceClass</code>, <code>dbEngineVersion</code>, <code>kvstoreEngineVersion</code> 是必填项。</li>
     * <li>当 <code>storageType</code> 为 <code>oss</code> 时，需要指定 <code>ossBucketResourceId</code> 和 <code>ossPath</code>。</li>
     * <li>如果需要新建数据库实例，则必须提供 <code>instanceAccount</code> 和 <code>instancePassword</code>。</li>
     * <li>预付费模式下，<code>PayPeriodType</code> 和 <code>PayPeriod</code> 必须填写。</li>
     * <li>可以通过设置 <code>dryRun</code> 为 <code>true</code> 来执行预检查而不实际创建实例。</li>
     * </ul>
     * 
     * @param request the request parameters of DescribeDifyAttribute  DescribeDifyAttributeRequest
     * @return DescribeDifyAttributeResponse
     */
    CompletableFuture<DescribeDifyAttributeResponse> describeDifyAttribute(DescribeDifyAttributeRequest request);

    /**
     * <b>description</b> :
     * <h2>请求说明</h2>
     * <ul>
     * <li><code>workspaceOption</code> 参数指示是否新建工作空间，默认使用已有工作空间。</li>
     * <li>如果选择新建工作空间 (<code>CreateNewInstance</code>)，则必须提供 <code>workspaceName</code> 和 <code>workspaceDescription</code>。</li>
     * <li><code>vpcId</code>, <code>VSwitchID</code>, <code>zoneId</code>, <code>regionCode</code>, <code>ResourceQuota</code>, <code>Replicas</code>, <code>storageType</code>, <code>dbInstanceClass</code>, <code>dbEngineVersion</code>, <code>kvstoreEngineVersion</code> 是必填项。</li>
     * <li>当 <code>storageType</code> 为 <code>oss</code> 时，需要指定 <code>ossBucketResourceId</code> 和 <code>ossPath</code>。</li>
     * <li>如果需要新建数据库实例，则必须提供 <code>instanceAccount</code> 和 <code>instancePassword</code>。</li>
     * <li>预付费模式下，<code>PayPeriodType</code> 和 <code>PayPeriod</code> 必须填写。</li>
     * <li>可以通过设置 <code>dryRun</code> 为 <code>true</code> 来执行预检查而不实际创建实例。</li>
     * </ul>
     * 
     * @param request the request parameters of DescribeDifyDefaultVpc  DescribeDifyDefaultVpcRequest
     * @return DescribeDifyDefaultVpcResponse
     */
    CompletableFuture<DescribeDifyDefaultVpcResponse> describeDifyDefaultVpc(DescribeDifyDefaultVpcRequest request);

    /**
     * <b>description</b> :
     * <h2>请求说明</h2>
     * <ul>
     * <li><code>workspaceOption</code> 参数指示是否新建工作空间，默认使用已有工作空间。</li>
     * <li>如果选择新建工作空间 (<code>CreateNewInstance</code>)，则必须提供 <code>workspaceName</code> 和 <code>workspaceDescription</code>。</li>
     * <li><code>vpcId</code>, <code>VSwitchID</code>, <code>zoneId</code>, <code>regionCode</code>, <code>ResourceQuota</code>, <code>Replicas</code>, <code>storageType</code>, <code>dbInstanceClass</code>, <code>dbEngineVersion</code>, <code>kvstoreEngineVersion</code> 是必填项。</li>
     * <li>当 <code>storageType</code> 为 <code>oss</code> 时，需要指定 <code>ossBucketResourceId</code> 和 <code>ossPath</code>。</li>
     * <li>如果需要新建数据库实例，则必须提供 <code>instanceAccount</code> 和 <code>instancePassword</code>。</li>
     * <li>预付费模式下，<code>PayPeriodType</code> 和 <code>PayPeriod</code> 必须填写。</li>
     * <li>可以通过设置 <code>dryRun</code> 为 <code>true</code> 来执行预检查而不实际创建实例。</li>
     * </ul>
     * 
     * @param request the request parameters of DescribeDifyEditions  DescribeDifyEditionsRequest
     * @return DescribeDifyEditionsResponse
     */
    CompletableFuture<DescribeDifyEditionsResponse> describeDifyEditions(DescribeDifyEditionsRequest request);

    /**
     * <b>description</b> :
     * <h2>请求说明</h2>
     * <ul>
     * <li><code>workspaceOption</code> 参数指示是否新建工作空间，默认使用已有工作空间。</li>
     * <li>如果选择新建工作空间 (<code>CreateNewInstance</code>)，则必须提供 <code>workspaceName</code> 和 <code>workspaceDescription</code>。</li>
     * <li><code>vpcId</code>, <code>VSwitchID</code>, <code>zoneId</code>, <code>regionCode</code>, <code>ResourceQuota</code>, <code>Replicas</code>, <code>storageType</code>, <code>dbInstanceClass</code>, <code>dbEngineVersion</code>, <code>kvstoreEngineVersion</code> 是必填项。</li>
     * <li>当 <code>storageType</code> 为 <code>oss</code> 时，需要指定 <code>ossBucketResourceId</code> 和 <code>ossPath</code>。</li>
     * <li>如果需要新建数据库实例，则必须提供 <code>instanceAccount</code> 和 <code>instancePassword</code>。</li>
     * <li>预付费模式下，<code>PayPeriodType</code> 和 <code>PayPeriod</code> 必须填写。</li>
     * <li>可以通过设置 <code>dryRun</code> 为 <code>true</code> 来执行预检查而不实际创建实例。</li>
     * </ul>
     * 
     * @param request the request parameters of DescribeDifyRegions  DescribeDifyRegionsRequest
     * @return DescribeDifyRegionsResponse
     */
    CompletableFuture<DescribeDifyRegionsResponse> describeDifyRegions(DescribeDifyRegionsRequest request);

    /**
     * <b>description</b> :
     * <p>Only database instances whose control mode is Security Collaboration can call this API.</p>
     * 
     * @param request the request parameters of DescribeForecastAgent  DescribeForecastAgentRequest
     * @return DescribeForecastAgentResponse
     */
    CompletableFuture<DescribeForecastAgentResponse> describeForecastAgent(DescribeForecastAgentRequest request);

    /**
     * <b>description</b> :
     * <p>Generates an OSS PostObject V4 direct upload signature for asset inventory document uploads. The client uses the returned uploadHost, uploadDir, policy, ossCredential, ossDate, ossSignature, and ossSecurityToken to upload files directly. After a successful upload, pass the OSS key as the InputFiles parameter of CreateInventoryJob.</p>
     * 
     * @param request the request parameters of DescribeInventoryFileUploadSignature  DescribeInventoryFileUploadSignatureRequest
     * @return DescribeInventoryFileUploadSignatureResponse
     */
    CompletableFuture<DescribeInventoryFileUploadSignatureResponse> describeInventoryFileUploadSignature(DescribeInventoryFileUploadSignatureRequest request);

    /**
     * <b>description</b> :
     * <p>The effect of disabling a user by calling this operation is the same as that of disabling a user by choosing System Management &gt; User Management in the DMS Enterprise console. The administrator of DMS Enterprise can call this operation to disable a user that is temporarily not used in DMS Enterprise. After the user is disabled, the data source permission, data owner configuration, and database administrator (DBA) configuration of the corresponding Alibaba Cloud account or Resource Access Management (RAM) user are revoked and become invalid.</p>
     * <blockquote>
     * <p> This operation only stops the Alibaba Cloud account or RAM user from logging on to DMS Enterprise of the enterprise, rather than actually disabling the Alibaba Cloud account or RAM user. After the user is disabled, the Alibaba Cloud account or RAM user cannot log on to DMS Enterprise, unless the user is enabled again. The disabled user, however, still exists in DMS Enterprise.</p>
     * </blockquote>
     * 
     * @param request the request parameters of DisableUser  DisableUserRequest
     * @return DisableUserResponse
     */
    CompletableFuture<DisableUserResponse> disableUser(DisableUserRequest request);

    /**
     * <b>description</b> :
     * <p>Only database instances in the Security Collaboration management mode can call this API.</p>
     * 
     * @param request the request parameters of DownloadDataTrackResult  DownloadDataTrackResultRequest
     * @return DownloadDataTrackResultResponse
     */
    CompletableFuture<DownloadDataTrackResultResponse> downloadDataTrackResult(DownloadDataTrackResultRequest request);

    /**
     * @param request the request parameters of EditLogicDatabase  EditLogicDatabaseRequest
     * @return EditLogicDatabaseResponse
     */
    CompletableFuture<EditLogicDatabaseResponse> editLogicDatabase(EditLogicDatabaseRequest request);

    /**
     * <b>description</b> :
     * <p>Edits the business knowledge of the metadata represented by the specified GUID.</p>
     * 
     * @param request the request parameters of EditMetaKnowledgeAsset  EditMetaKnowledgeAssetRequest
     * @return EditMetaKnowledgeAssetResponse
     */
    CompletableFuture<EditMetaKnowledgeAssetResponse> editMetaKnowledgeAsset(EditMetaKnowledgeAssetRequest request);

    /**
     * <b>description</b> :
     * <p>Edits the business knowledge of a table (AI-enhanced description and summary), which affects the accuracy of semantic table search.</p>
     * 
     * @param request the request parameters of EditTableAssetInfo  EditTableAssetInfoRequest
     * @return EditTableAssetInfoResponse
     */
    CompletableFuture<EditTableAssetInfoResponse> editTableAssetInfo(EditTableAssetInfoRequest request);

    /**
     * <b>description</b> :
     * <p>The effect of enabling a user by calling this operation is the same as that of enabling a user by choosing System Management &gt; User Management in the DMS Enterprise console. The administrator of DMS Enterprise can call this operation to enable a user that has been disabled in DMS Enterprise. After the user is enabled, the corresponding Alibaba Cloud account or Resource Access Management (RAM) user can continue to log on to DMS Enterprise and perform relevant operations.</p>
     * <blockquote>
     * <p> This operation only enables the Alibaba Cloud account or RAM user to log on to DMS Enterprise of the enterprise and perform relevant operations, rather than granting other permissions to the Alibaba Cloud account or RAM user.</p>
     * </blockquote>
     * 
     * @param request the request parameters of EnableUser  EnableUserRequest
     * @return EnableUserResponse
     */
    CompletableFuture<EnableUserResponse> enableUser(EnableUserRequest request);

    /**
     * <b>description</b> :
     * <p>Only database instances in Security Collaboration control mode support this API.</p>
     * 
     * @param request the request parameters of ExecuteDataCorrect  ExecuteDataCorrectRequest
     * @return ExecuteDataCorrectResponse
     */
    CompletableFuture<ExecuteDataCorrectResponse> executeDataCorrect(ExecuteDataCorrectRequest request);

    /**
     * <b>description</b> :
     * <p>Only database instances whose control mode is set to Security Collaboration can call this API.</p>
     * 
     * @param request the request parameters of ExecuteDataExport  ExecuteDataExportRequest
     * @return ExecuteDataExportResponse
     */
    CompletableFuture<ExecuteDataExportResponse> executeDataExport(ExecuteDataExportRequest request);

    /**
     * <b>description</b> :
     * <ul>
     * <li>Currently, only instances with security hosting enabled can call this API operation. For more information about how to enable security hosting, see <a href="https://help.aliyun.com/document_detail/2637012.html">Security hosting</a>.</li>
     * <li>This API operation does not support NoSQL databases.</li>
     * </ul>
     * 
     * @param request the request parameters of ExecuteScript  ExecuteScriptRequest
     * @return ExecuteScriptResponse
     */
    CompletableFuture<ExecuteScriptResponse> executeScript(ExecuteScriptRequest request);

    /**
     * <b>description</b> :
     * <p>If the security rules of an instance indicate that a ticket must be approved before you perform schema synchronization, you can call the <a href="https://help.aliyun.com/document_detail/206166.html">SubmitStructSyncOrderApproval</a> operation to submit the ticket for approval.</p>
     * <blockquote>
     * <p> You can call the <a href="https://help.aliyun.com/document_detail/206160.html">GetStructSyncJobDetail</a> operation to query whether you need to submit a ticket for approval.</p>
     * </blockquote>
     * 
     * @param request the request parameters of ExecuteStructSync  ExecuteStructSyncRequest
     * @return ExecuteStructSyncResponse
     */
    CompletableFuture<ExecuteStructSyncResponse> executeStructSync(ExecuteStructSyncRequest request);

    /**
     * <b>description</b> :
     * <p>Exports all inventoried table assets based on the same filter conditions as SearchInventoryAsset. The server generates an XLSX file, uploads it to Object Storage Service (OSS), and returns a pre-signed download URL valid for one hour. Pagination parameters such as Size and Offset are not required. A maximum of 50,000 records can be exported in a single request.</p>
     * 
     * @param request the request parameters of ExportInventoryAsset  ExportInventoryAssetRequest
     * @return ExportInventoryAssetResponse
     */
    CompletableFuture<ExportInventoryAssetResponse> exportInventoryAsset(ExportInventoryAssetRequest request);

    /**
     * <b>description</b> :
     * <p>Exports all inventory knowledge based on the same filter conditions as SearchInventoryKnowledge. The server generates an XLSX file, uploads it to OSS, and returns a pre-signed download URL valid for 1 hour. Pagination parameters such as Size and Offset are not required. A maximum of 50,000 records can be exported in a single request.</p>
     * 
     * @param request the request parameters of ExportInventoryKnowledge  ExportInventoryKnowledgeRequest
     * @return ExportInventoryKnowledgeResponse
     */
    CompletableFuture<ExportInventoryKnowledgeResponse> exportInventoryKnowledge(ExportInventoryKnowledgeRequest request);

    /**
     * <b>description</b> :
     * <p>Analyzes the cause of an SQL error and fixes the error based on the SQL statement, error message, and database ID provided by the user.</p>
     * 
     * @param request the request parameters of FixSqlByMetaAgent  FixSqlByMetaAgentRequest
     * @return FixSqlByMetaAgentResponse
     */
    CompletableFuture<FixSqlByMetaAgentResponse> fixSqlByMetaAgent(FixSqlByMetaAgentRequest request);

    /**
     * @param request the request parameters of GenMetaKnowledgeAsset  GenMetaKnowledgeAssetRequest
     * @return GenMetaKnowledgeAssetResponse
     */
    CompletableFuture<GenMetaKnowledgeAssetResponse> genMetaKnowledgeAsset(GenMetaKnowledgeAssetRequest request);

    /**
     * <b>description</b> :
     * <p>In addition to the generated SQL statement, the result provides other useful information, such as the tables used, related concepts, and similar SQL.</p>
     * 
     * @param request the request parameters of GenerateSqlFromNL  GenerateSqlFromNLRequest
     * @return GenerateSqlFromNLResponse
     */
    CompletableFuture<GenerateSqlFromNLResponse> generateSqlFromNL(GenerateSqlFromNLRequest request);

    /**
     * <b>description</b> :
     * <p>You can call this operation to retrieve approval suggestions generated by a large language model only after a ticket is created.
     * The OrderId parameter is required.</p>
     * <blockquote>
     * <p>You can call the <a href="https://help.aliyun.com/document_detail/144643.html">ListOrders</a> operation to obtain the OrderId parameter of tickets pending approval and determine whether the ticket has been created.</p>
     * </blockquote>
     * 
     * @param request the request parameters of GetAIOrderApprovalCommentSSE  GetAIOrderApprovalCommentSSERequest
     * @return GetAIOrderApprovalCommentSSEResponse
     */
    CompletableFuture<GetAIOrderApprovalCommentSSEResponse> getAIOrderApprovalCommentSSE(GetAIOrderApprovalCommentSSERequest request);

    ResponseIterable<GetAIOrderApprovalCommentSSEResponseBody> getAIOrderApprovalCommentSSEWithResponseIterable(GetAIOrderApprovalCommentSSERequest request);

    /**
     * @param request the request parameters of GetAbacPolicy  GetAbacPolicyRequest
     * @return GetAbacPolicyResponse
     */
    CompletableFuture<GetAbacPolicyResponse> getAbacPolicy(GetAbacPolicyRequest request);

    /**
     * @param request the request parameters of GetApprovalDetail  GetApprovalDetailRequest
     * @return GetApprovalDetailResponse
     */
    CompletableFuture<GetApprovalDetailResponse> getApprovalDetail(GetApprovalDetailRequest request);

    /**
     * <b>description</b> :
     * <p>Your system role in Data Management (DMS) is Administrator or DBA. For more information about how to view your system role, see <a href="https://help.aliyun.com/document_detail/324212.html">View my system roles</a>.</p>
     * 
     * @param request the request parameters of GetAuthorityTemplate  GetAuthorityTemplateRequest
     * @return GetAuthorityTemplateResponse
     */
    CompletableFuture<GetAuthorityTemplateResponse> getAuthorityTemplate(GetAuthorityTemplateRequest request);

    /**
     * <b>description</b> :
     * <p>You are a database administrator (DBA) or a Data Management (DMS) administrator. For more information about how to view system roles, see <a href="https://help.aliyun.com/document_detail/324212.html">View system roles</a>.</p>
     * 
     * @param request the request parameters of GetAuthorityTemplateItem  GetAuthorityTemplateItemRequest
     * @return GetAuthorityTemplateItemResponse
     */
    CompletableFuture<GetAuthorityTemplateItemResponse> getAuthorityTemplateItem(GetAuthorityTemplateItemRequest request);

    /**
     * @param request the request parameters of GetClassificationTemplate  GetClassificationTemplateRequest
     * @return GetClassificationTemplateResponse
     */
    CompletableFuture<GetClassificationTemplateResponse> getClassificationTemplate(GetClassificationTemplateRequest request);

    /**
     * @param request the request parameters of GetDBTaskSQLJobLog  GetDBTaskSQLJobLogRequest
     * @return GetDBTaskSQLJobLogResponse
     */
    CompletableFuture<GetDBTaskSQLJobLogResponse> getDBTaskSQLJobLog(GetDBTaskSQLJobLogRequest request);

    /**
     * @param request the request parameters of GetDBTopology  GetDBTopologyRequest
     * @return GetDBTopologyResponse
     */
    CompletableFuture<GetDBTopologyResponse> getDBTopology(GetDBTopologyRequest request);

    /**
     * @param request the request parameters of GetDataArchiveCount  GetDataArchiveCountRequest
     * @return GetDataArchiveCountResponse
     */
    CompletableFuture<GetDataArchiveCountResponse> getDataArchiveCount(GetDataArchiveCountRequest request);

    /**
     * @param request the request parameters of GetDataArchiveOrderDetail  GetDataArchiveOrderDetailRequest
     * @return GetDataArchiveOrderDetailResponse
     */
    CompletableFuture<GetDataArchiveOrderDetailResponse> getDataArchiveOrderDetail(GetDataArchiveOrderDetailRequest request);

    /**
     * @param request the request parameters of GetDataCorrectBackupFiles  GetDataCorrectBackupFilesRequest
     * @return GetDataCorrectBackupFilesResponse
     */
    CompletableFuture<GetDataCorrectBackupFilesResponse> getDataCorrectBackupFiles(GetDataCorrectBackupFilesRequest request);

    /**
     * @param request the request parameters of GetDataCorrectOrderDetail  GetDataCorrectOrderDetailRequest
     * @return GetDataCorrectOrderDetailResponse
     */
    CompletableFuture<GetDataCorrectOrderDetailResponse> getDataCorrectOrderDetail(GetDataCorrectOrderDetailRequest request);

    /**
     * @param request the request parameters of GetDataCorrectRollbackFile  GetDataCorrectRollbackFileRequest
     * @return GetDataCorrectRollbackFileResponse
     */
    CompletableFuture<GetDataCorrectRollbackFileResponse> getDataCorrectRollbackFile(GetDataCorrectRollbackFileRequest request);

    /**
     * <b>description</b> :
     * <p>This operation applies to <a href="https://help.aliyun.com/document_detail/58419.html">regular data change</a> and <a href="https://help.aliyun.com/document_detail/144643.html">batch data import</a>.</p>
     * 
     * @param request the request parameters of GetDataCorrectSQLFile  GetDataCorrectSQLFileRequest
     * @return GetDataCorrectSQLFileResponse
     */
    CompletableFuture<GetDataCorrectSQLFileResponse> getDataCorrectSQLFile(GetDataCorrectSQLFileRequest request);

    /**
     * @param request the request parameters of GetDataCorrectTaskDetail  GetDataCorrectTaskDetailRequest
     * @return GetDataCorrectTaskDetailResponse
     */
    CompletableFuture<GetDataCorrectTaskDetailResponse> getDataCorrectTaskDetail(GetDataCorrectTaskDetailRequest request);

    /**
     * @param request the request parameters of GetDataCronClearConfig  GetDataCronClearConfigRequest
     * @return GetDataCronClearConfigResponse
     */
    CompletableFuture<GetDataCronClearConfigResponse> getDataCronClearConfig(GetDataCronClearConfigRequest request);

    /**
     * @param request the request parameters of GetDataCronClearTaskDetailList  GetDataCronClearTaskDetailListRequest
     * @return GetDataCronClearTaskDetailListResponse
     */
    CompletableFuture<GetDataCronClearTaskDetailListResponse> getDataCronClearTaskDetailList(GetDataCronClearTaskDetailListRequest request);

    /**
     * @param request the request parameters of GetDataExportDownloadURL  GetDataExportDownloadURLRequest
     * @return GetDataExportDownloadURLResponse
     */
    CompletableFuture<GetDataExportDownloadURLResponse> getDataExportDownloadURL(GetDataExportDownloadURLRequest request);

    /**
     * @param request the request parameters of GetDataExportOrderDetail  GetDataExportOrderDetailRequest
     * @return GetDataExportOrderDetailResponse
     */
    CompletableFuture<GetDataExportOrderDetailResponse> getDataExportOrderDetail(GetDataExportOrderDetailRequest request);

    /**
     * @param request the request parameters of GetDataExportPreCheckDetail  GetDataExportPreCheckDetailRequest
     * @return GetDataExportPreCheckDetailResponse
     */
    CompletableFuture<GetDataExportPreCheckDetailResponse> getDataExportPreCheckDetail(GetDataExportPreCheckDetailRequest request);

    /**
     * <b>description</b> :
     * <p>This API operation is supported only for data import tickets whose import pattern is safe mode. It does not support data import in the express pattern.</p>
     * 
     * @param request the request parameters of GetDataImportSQL  GetDataImportSQLRequest
     * @return GetDataImportSQLResponse
     */
    CompletableFuture<GetDataImportSQLResponse> getDataImportSQL(GetDataImportSQLRequest request);

    /**
     * @param request the request parameters of GetDataLakeCatalog  GetDataLakeCatalogRequest
     * @return GetDataLakeCatalogResponse
     */
    CompletableFuture<GetDataLakeCatalogResponse> getDataLakeCatalog(GetDataLakeCatalogRequest request);

    /**
     * @param request the request parameters of GetDataLakeDatabase  GetDataLakeDatabaseRequest
     * @return GetDataLakeDatabaseResponse
     */
    CompletableFuture<GetDataLakeDatabaseResponse> getDataLakeDatabase(GetDataLakeDatabaseRequest request);

    /**
     * @param request the request parameters of GetDataLakeFunction  GetDataLakeFunctionRequest
     * @return GetDataLakeFunctionResponse
     */
    CompletableFuture<GetDataLakeFunctionResponse> getDataLakeFunction(GetDataLakeFunctionRequest request);

    /**
     * @param request the request parameters of GetDataLakePartition  GetDataLakePartitionRequest
     * @return GetDataLakePartitionResponse
     */
    CompletableFuture<GetDataLakePartitionResponse> getDataLakePartition(GetDataLakePartitionRequest request);

    /**
     * @param request the request parameters of GetDataLakeTable  GetDataLakeTableRequest
     * @return GetDataLakeTableResponse
     */
    CompletableFuture<GetDataLakeTableResponse> getDataLakeTable(GetDataLakeTableRequest request);

    /**
     * @param request the request parameters of GetDataTrackJobDegree  GetDataTrackJobDegreeRequest
     * @return GetDataTrackJobDegreeResponse
     */
    CompletableFuture<GetDataTrackJobDegreeResponse> getDataTrackJobDegree(GetDataTrackJobDegreeRequest request);

    /**
     * @param request the request parameters of GetDataTrackJobTableMeta  GetDataTrackJobTableMetaRequest
     * @return GetDataTrackJobTableMetaResponse
     */
    CompletableFuture<GetDataTrackJobTableMetaResponse> getDataTrackJobTableMeta(GetDataTrackJobTableMetaRequest request);

    /**
     * @param request the request parameters of GetDataTrackOrderDetail  GetDataTrackOrderDetailRequest
     * @return GetDataTrackOrderDetailResponse
     */
    CompletableFuture<GetDataTrackOrderDetailResponse> getDataTrackOrderDetail(GetDataTrackOrderDetailRequest request);

    /**
     * @param request the request parameters of GetDatabase  GetDatabaseRequest
     * @return GetDatabaseResponse
     */
    CompletableFuture<GetDatabaseResponse> getDatabase(GetDatabaseRequest request);

    /**
     * @param request the request parameters of GetDatabaseExportOrderDetail  GetDatabaseExportOrderDetailRequest
     * @return GetDatabaseExportOrderDetailResponse
     */
    CompletableFuture<GetDatabaseExportOrderDetailResponse> getDatabaseExportOrderDetail(GetDatabaseExportOrderDetailRequest request);

    /**
     * @param request the request parameters of GetDbExportDownloadURL  GetDbExportDownloadURLRequest
     * @return GetDbExportDownloadURLResponse
     */
    CompletableFuture<GetDbExportDownloadURLResponse> getDbExportDownloadURL(GetDbExportDownloadURLRequest request);

    /**
     * <b>description</b> :
     * <p>Note: Deleting an instance removes it from the DMS instance list only. This operation does not delete or deactivate your instance.</p>
     * 
     * @param request the request parameters of GetForecastAgentInstance  GetForecastAgentInstanceRequest
     * @return GetForecastAgentInstanceResponse
     */
    CompletableFuture<GetForecastAgentInstanceResponse> getForecastAgentInstance(GetForecastAgentInstanceRequest request);

    /**
     * @param request the request parameters of GetInstance  GetInstanceRequest
     * @return GetInstanceResponse
     */
    CompletableFuture<GetInstanceResponse> getInstance(GetInstanceRequest request);

    /**
     * <b>description</b> :
     * <p>The scheduling cycle of a task flow must be greater than the minimum scheduling cycle configured in the SLA rule for the task flow.</p>
     * 
     * @param request the request parameters of GetIntervalLimitOfSLA  GetIntervalLimitOfSLARequest
     * @return GetIntervalLimitOfSLAResponse
     */
    CompletableFuture<GetIntervalLimitOfSLAResponse> getIntervalLimitOfSLA(GetIntervalLimitOfSLARequest request);

    /**
     * <b>description</b> :
     * <p>Polls the task status based on the exportTaskId returned by AsyncExportInventoryKnowledge or AsyncExportInventoryAsset. Returns an OSS pre-signed downloadUrl when the status is SUCCESS (signed upon each query), returns an errorMessage when the status is FAILED, and returns no downloadUrl when the status is RUNNING.</p>
     * 
     * @param request the request parameters of GetInventoryExportTaskStatus  GetInventoryExportTaskStatusRequest
     * @return GetInventoryExportTaskStatusResponse
     */
    CompletableFuture<GetInventoryExportTaskStatusResponse> getInventoryExportTaskStatus(GetInventoryExportTaskStatusRequest request);

    /**
     * <b>description</b> :
     * <p>The user role must be administrator or DBA.</p>
     * 
     * @param request the request parameters of GetLhSpaceByName  GetLhSpaceByNameRequest
     * @return GetLhSpaceByNameResponse
     */
    CompletableFuture<GetLhSpaceByNameResponse> getLhSpaceByName(GetLhSpaceByNameRequest request);

    /**
     * @param request the request parameters of GetLogicDatabase  GetLogicDatabaseRequest
     * @return GetLogicDatabaseResponse
     */
    CompletableFuture<GetLogicDatabaseResponse> getLogicDatabase(GetLogicDatabaseRequest request);

    /**
     * <b>description</b> :
     * <p>Queries whether the current authenticated Alibaba Cloud account has generated trial package purchase records (version=trial), including expired and discontinued records. This does not indicate that the current entitlements are valid. This operation does not accept the UID parameter and does not read internal trial records.</p>
     * 
     * @param request the request parameters of GetMetaAgentTrialPurchaseStatus  GetMetaAgentTrialPurchaseStatusRequest
     * @return GetMetaAgentTrialPurchaseStatusResponse
     */
    CompletableFuture<GetMetaAgentTrialPurchaseStatusResponse> getMetaAgentTrialPurchaseStatus(GetMetaAgentTrialPurchaseStatusRequest request);

    /**
     * <b>description</b> :
     * <p>You can call this operation only for database instances whose control mode is Security Collaboration.</p>
     * 
     * @param request the request parameters of GetMetaTableColumn  GetMetaTableColumnRequest
     * @return GetMetaTableColumnResponse
     */
    CompletableFuture<GetMetaTableColumnResponse> getMetaTableColumn(GetMetaTableColumnRequest request);

    /**
     * <b>description</b> :
     * <p>Only database instances in the Security Collaboration control mode can call this API.</p>
     * 
     * @param request the request parameters of GetMetaTableDetailInfo  GetMetaTableDetailInfoRequest
     * @return GetMetaTableDetailInfoResponse
     */
    CompletableFuture<GetMetaTableDetailInfoResponse> getMetaTableDetailInfo(GetMetaTableDetailInfoRequest request);

    /**
     * @param request the request parameters of GetOnlineDDLProgress  GetOnlineDDLProgressRequest
     * @return GetOnlineDDLProgressResponse
     */
    CompletableFuture<GetOnlineDDLProgressResponse> getOnlineDDLProgress(GetOnlineDDLProgressRequest request);

    /**
     * <b>description</b> :
     * <p>Prerequisites: You are an administrator of Data Management (DMS) or a security administrator. You can call the <a href="https://help.aliyun.com/document_detail/141938.html">ListUsers</a> or <a href="https://help.aliyun.com/document_detail/147098.html">GetUser</a> operation to obtain your user role from the RoleIdList parameter that is returned.</p>
     * 
     * @param request the request parameters of GetOpLog  GetOpLogRequest
     * @return GetOpLogResponse
     */
    CompletableFuture<GetOpLogResponse> getOpLog(GetOpLogRequest request);

    /**
     * <b>description</b> :
     * <p>You can call this operation to obtain the download URL of an attachment only if the attachment was uploaded when the order was created. &gt; You can call the <a href="https://help.aliyun.com/document_detail/465868.html">GetOrderBaseInfo</a> operation and check whether the AttachmentKey parameter is returned to determine whether an attachment was uploaded when the order was created.</p>
     * 
     * @param request the request parameters of GetOrderAttachmentFile  GetOrderAttachmentFileRequest
     * @return GetOrderAttachmentFileResponse
     */
    CompletableFuture<GetOrderAttachmentFileResponse> getOrderAttachmentFile(GetOrderAttachmentFileRequest request);

    /**
     * @param request the request parameters of GetOrderBaseInfo  GetOrderBaseInfoRequest
     * @return GetOrderBaseInfoResponse
     */
    CompletableFuture<GetOrderBaseInfoResponse> getOrderBaseInfo(GetOrderBaseInfoRequest request);

    /**
     * @param request the request parameters of GetOwnerApplyOrderDetail  GetOwnerApplyOrderDetailRequest
     * @return GetOwnerApplyOrderDetailResponse
     */
    CompletableFuture<GetOwnerApplyOrderDetailResponse> getOwnerApplyOrderDetail(GetOwnerApplyOrderDetailRequest request);

    /**
     * @param request the request parameters of GetPagedInstance  GetPagedInstanceRequest
     * @return GetPagedInstanceResponse
     */
    CompletableFuture<GetPagedInstanceResponse> getPagedInstance(GetPagedInstanceRequest request);

    /**
     * <b>description</b> :
     * <p>This API is applicable for obtaining permissions for: <strong>database-permission</strong>, <strong>table-permission</strong>, and <strong>sensitive column-permission</strong>.</p>
     * 
     * @param request the request parameters of GetPermApplyOrderDetail  GetPermApplyOrderDetailRequest
     * @return GetPermApplyOrderDetailResponse
     */
    CompletableFuture<GetPermApplyOrderDetailResponse> getPermApplyOrderDetail(GetPermApplyOrderDetailRequest request);

    /**
     * @param request the request parameters of GetPhysicalDatabase  GetPhysicalDatabaseRequest
     * @return GetPhysicalDatabaseResponse
     */
    CompletableFuture<GetPhysicalDatabaseResponse> getPhysicalDatabase(GetPhysicalDatabaseRequest request);

    /**
     * @param request the request parameters of GetProxy  GetProxyRequest
     * @return GetProxyResponse
     */
    CompletableFuture<GetProxyResponse> getProxy(GetProxyRequest request);

    /**
     * @param request the request parameters of GetProxyAccess  GetProxyAccessRequest
     * @return GetProxyAccessResponse
     */
    CompletableFuture<GetProxyAccessResponse> getProxyAccess(GetProxyAccessRequest request);

    /**
     * @param request the request parameters of GetRuleNumLimitOfSLA  GetRuleNumLimitOfSLARequest
     * @return GetRuleNumLimitOfSLAResponse
     */
    CompletableFuture<GetRuleNumLimitOfSLAResponse> getRuleNumLimitOfSLA(GetRuleNumLimitOfSLARequest request);

    /**
     * <b>description</b> :
     * <p>For more information about the SQL review feature, see <a href="https://help.aliyun.com/document_detail/60374.html">SQL review</a>.</p>
     * 
     * @param request the request parameters of GetSQLReviewCheckResultStatus  GetSQLReviewCheckResultStatusRequest
     * @return GetSQLReviewCheckResultStatusResponse
     */
    CompletableFuture<GetSQLReviewCheckResultStatusResponse> getSQLReviewCheckResultStatus(GetSQLReviewCheckResultStatusRequest request);

    /**
     * <b>description</b> :
     * <p>For more information about the SQL review feature, see <a href="https://help.aliyun.com/document_detail/60374.html">SQL review</a>.</p>
     * 
     * @param request the request parameters of GetSQLReviewOptimizeDetail  GetSQLReviewOptimizeDetailRequest
     * @return GetSQLReviewOptimizeDetailResponse
     */
    CompletableFuture<GetSQLReviewOptimizeDetailResponse> getSQLReviewOptimizeDetail(GetSQLReviewOptimizeDetailRequest request);

    /**
     * @param request the request parameters of GetStandardGroup  GetStandardGroupRequest
     * @return GetStandardGroupResponse
     */
    CompletableFuture<GetStandardGroupResponse> getStandardGroup(GetStandardGroupRequest request);

    /**
     * @param request the request parameters of GetStructSyncExecSqlDetail  GetStructSyncExecSqlDetailRequest
     * @return GetStructSyncExecSqlDetailResponse
     */
    CompletableFuture<GetStructSyncExecSqlDetailResponse> getStructSyncExecSqlDetail(GetStructSyncExecSqlDetailRequest request);

    /**
     * @param request the request parameters of GetStructSyncJobAnalyzeResult  GetStructSyncJobAnalyzeResultRequest
     * @return GetStructSyncJobAnalyzeResultResponse
     */
    CompletableFuture<GetStructSyncJobAnalyzeResultResponse> getStructSyncJobAnalyzeResult(GetStructSyncJobAnalyzeResultRequest request);

    /**
     * @param request the request parameters of GetStructSyncJobDetail  GetStructSyncJobDetailRequest
     * @return GetStructSyncJobDetailResponse
     */
    CompletableFuture<GetStructSyncJobDetailResponse> getStructSyncJobDetail(GetStructSyncJobDetailRequest request);

    /**
     * @param request the request parameters of GetStructSyncOrderDetail  GetStructSyncOrderDetailRequest
     * @return GetStructSyncOrderDetailResponse
     */
    CompletableFuture<GetStructSyncOrderDetailResponse> getStructSyncOrderDetail(GetStructSyncOrderDetailRequest request);

    /**
     * <b>description</b> :
     * <p>Queries the field knowledge list of a table and returns the metadata (such as type, nullability, and auto-increment), business description, terms, data standards, security level, and index information for each field.</p>
     * 
     * @param request the request parameters of GetTableColumnList  GetTableColumnListRequest
     * @return GetTableColumnListResponse
     */
    CompletableFuture<GetTableColumnListResponse> getTableColumnList(GetTableColumnListRequest request);

    /**
     * @param request the request parameters of GetTableDBTopology  GetTableDBTopologyRequest
     * @return GetTableDBTopologyResponse
     */
    CompletableFuture<GetTableDBTopologyResponse> getTableDBTopology(GetTableDBTopologyRequest request);

    /**
     * @param request the request parameters of GetTableDesignProjectFlow  GetTableDesignProjectFlowRequest
     * @return GetTableDesignProjectFlowResponse
     */
    CompletableFuture<GetTableDesignProjectFlowResponse> getTableDesignProjectFlow(GetTableDesignProjectFlowRequest request);

    /**
     * @param request the request parameters of GetTableDesignProjectInfo  GetTableDesignProjectInfoRequest
     * @return GetTableDesignProjectInfoResponse
     */
    CompletableFuture<GetTableDesignProjectInfoResponse> getTableDesignProjectInfo(GetTableDesignProjectInfoRequest request);

    /**
     * <b>description</b> :
     * <p>Queries the business knowledge and usage instructions of a table. Returns AI-enhanced business descriptions, table business summaries, and a list of associated assets to assist with semantic table search and table usage instructions.</p>
     * 
     * @param request the request parameters of GetTableInstructions  GetTableInstructionsRequest
     * @return GetTableInstructionsResponse
     */
    CompletableFuture<GetTableInstructionsResponse> getTableInstructions(GetTableInstructionsRequest request);

    /**
     * <b>description</b> :
     * <p>Queries the asset knowledge details of a table and returns the basic metadata, AI-enhanced business descriptions, summary information, and field knowledge list of the table.</p>
     * 
     * @param request the request parameters of GetTableKnowledgeDetails  GetTableKnowledgeDetailsRequest
     * @return GetTableKnowledgeDetailsResponse
     */
    CompletableFuture<GetTableKnowledgeDetailsResponse> getTableKnowledgeDetails(GetTableKnowledgeDetailsRequest request);

    /**
     * <b>description</b> :
     * <p>You can call this API only for database instances that have security hosting enabled.</p>
     * 
     * @param request the request parameters of GetTableKnowledgeInfo  GetTableKnowledgeInfoRequest
     * @return GetTableKnowledgeInfoResponse
     */
    CompletableFuture<GetTableKnowledgeInfoResponse> getTableKnowledgeInfo(GetTableKnowledgeInfoRequest request);

    /**
     * @param request the request parameters of GetTableTopology  GetTableTopologyRequest
     * @return GetTableTopologyResponse
     */
    CompletableFuture<GetTableTopologyResponse> getTableTopology(GetTableTopologyRequest request);

    /**
     * @param request the request parameters of GetTask  GetTaskRequest
     * @return GetTaskResponse
     */
    CompletableFuture<GetTaskResponse> getTask(GetTaskRequest request);

    /**
     * @param request the request parameters of GetTaskFlowGraph  GetTaskFlowGraphRequest
     * @return GetTaskFlowGraphResponse
     */
    CompletableFuture<GetTaskFlowGraphResponse> getTaskFlowGraph(GetTaskFlowGraphRequest request);

    /**
     * @param request the request parameters of GetTaskFlowNotification  GetTaskFlowNotificationRequest
     * @return GetTaskFlowNotificationResponse
     */
    CompletableFuture<GetTaskFlowNotificationResponse> getTaskFlowNotification(GetTaskFlowNotificationRequest request);

    /**
     * @param request the request parameters of GetTaskInstanceRelation  GetTaskInstanceRelationRequest
     * @return GetTaskInstanceRelationResponse
     */
    CompletableFuture<GetTaskInstanceRelationResponse> getTaskInstanceRelation(GetTaskInstanceRelationRequest request);

    /**
     * @param request the request parameters of GetUser  GetUserRequest
     * @return GetUserResponse
     */
    CompletableFuture<GetUserResponse> getUser(GetUserRequest request);

    /**
     * @param request the request parameters of GetUserActiveTenant  GetUserActiveTenantRequest
     * @return GetUserActiveTenantResponse
     */
    CompletableFuture<GetUserActiveTenantResponse> getUserActiveTenant(GetUserActiveTenantRequest request);

    /**
     * @param request the request parameters of GetUserUploadFileJob  GetUserUploadFileJobRequest
     * @return GetUserUploadFileJobResponse
     */
    CompletableFuture<GetUserUploadFileJobResponse> getUserUploadFileJob(GetUserUploadFileJobRequest request);

    /**
     * @param request the request parameters of GetWorkspace  GetWorkspaceRequest
     * @return GetWorkspaceResponse
     */
    CompletableFuture<GetWorkspaceResponse> getWorkspace(GetWorkspaceRequest request);

    /**
     * <b>description</b> :
     * <p>Your system role in Data Management (DMS) is Administrator or DBA. For more information about how to view your system role, see <a href="https://help.aliyun.com/document_detail/324212.html">View my system roles</a>.</p>
     * 
     * @param request the request parameters of GrantTemplateAuthority  GrantTemplateAuthorityRequest
     * @return GrantTemplateAuthorityResponse
     */
    CompletableFuture<GrantTemplateAuthorityResponse> grantTemplateAuthority(GrantTemplateAuthorityRequest request);

    /**
     * @param request the request parameters of GrantUserPermission  GrantUserPermissionRequest
     * @return GrantUserPermissionResponse
     */
    CompletableFuture<GrantUserPermissionResponse> grantUserPermission(GrantUserPermissionRequest request);

    /**
     * @param request the request parameters of InspectProxyAccessSecret  InspectProxyAccessSecretRequest
     * @return InspectProxyAccessSecretResponse
     */
    CompletableFuture<InspectProxyAccessSecretResponse> inspectProxyAccessSecret(InspectProxyAccessSecretRequest request);

    /**
     * @param request the request parameters of ListAbacAuthorizations  ListAbacAuthorizationsRequest
     * @return ListAbacAuthorizationsResponse
     */
    CompletableFuture<ListAbacAuthorizationsResponse> listAbacAuthorizations(ListAbacAuthorizationsRequest request);

    /**
     * @param request the request parameters of ListAbacPolicies  ListAbacPoliciesRequest
     * @return ListAbacPoliciesResponse
     */
    CompletableFuture<ListAbacPoliciesResponse> listAbacPolicies(ListAbacPoliciesRequest request);

    /**
     * <b>description</b> :
     * <p>Lists the asset category tree (up to 4 levels) to confirm the target folder ID before mounting.</p>
     * 
     * @param request the request parameters of ListAssetCategories  ListAssetCategoriesRequest
     * @return ListAssetCategoriesResponse
     */
    CompletableFuture<ListAssetCategoriesResponse> listAssetCategories(ListAssetCategoriesRequest request);

    /**
     * @param request the request parameters of ListAuthorityTemplate  ListAuthorityTemplateRequest
     * @return ListAuthorityTemplateResponse
     */
    CompletableFuture<ListAuthorityTemplateResponse> listAuthorityTemplate(ListAuthorityTemplateRequest request);

    /**
     * @param request the request parameters of ListAuthorizedDatabasesForUser  ListAuthorizedDatabasesForUserRequest
     * @return ListAuthorizedDatabasesForUserResponse
     */
    CompletableFuture<ListAuthorizedDatabasesForUserResponse> listAuthorizedDatabasesForUser(ListAuthorizedDatabasesForUserRequest request);

    /**
     * @param request the request parameters of ListAuthorizedInstancesForUser  ListAuthorizedInstancesForUserRequest
     * @return ListAuthorizedInstancesForUserResponse
     */
    CompletableFuture<ListAuthorizedInstancesForUserResponse> listAuthorizedInstancesForUser(ListAuthorizedInstancesForUserRequest request);

    /**
     * @param request the request parameters of ListAuthorizedUsersForDatabase  ListAuthorizedUsersForDatabaseRequest
     * @return ListAuthorizedUsersForDatabaseResponse
     */
    CompletableFuture<ListAuthorizedUsersForDatabaseResponse> listAuthorizedUsersForDatabase(ListAuthorizedUsersForDatabaseRequest request);

    /**
     * @param request the request parameters of ListAuthorizedUsersForInstance  ListAuthorizedUsersForInstanceRequest
     * @return ListAuthorizedUsersForInstanceResponse
     */
    CompletableFuture<ListAuthorizedUsersForInstanceResponse> listAuthorizedUsersForInstance(ListAuthorizedUsersForInstanceRequest request);

    /**
     * <b>description</b> :
     * <p>Lists the mounted table assets and the current directory mount path under a specified category.</p>
     * 
     * @param request the request parameters of ListCategoryMountedTables  ListCategoryMountedTablesRequest
     * @return ListCategoryMountedTablesResponse
     */
    CompletableFuture<ListCategoryMountedTablesResponse> listCategoryMountedTables(ListCategoryMountedTablesRequest request);

    /**
     * @param request the request parameters of ListClassificationTemplates  ListClassificationTemplatesRequest
     * @return ListClassificationTemplatesResponse
     */
    CompletableFuture<ListClassificationTemplatesResponse> listClassificationTemplates(ListClassificationTemplatesRequest request);

    /**
     * <b>description</b> :
     * <p>You can call this operation only for database instances whose control mode is Security Collaboration.</p>
     * 
     * @param request the request parameters of ListColumns  ListColumnsRequest
     * @return ListColumnsResponse
     */
    CompletableFuture<ListColumnsResponse> listColumns(ListColumnsRequest request);

    /**
     * @param request the request parameters of ListDAGVersions  ListDAGVersionsRequest
     * @return ListDAGVersionsResponse
     */
    CompletableFuture<ListDAGVersionsResponse> listDAGVersions(ListDAGVersionsRequest request);

    /**
     * @param request the request parameters of ListDBTaskSQLJob  ListDBTaskSQLJobRequest
     * @return ListDBTaskSQLJobResponse
     */
    CompletableFuture<ListDBTaskSQLJobResponse> listDBTaskSQLJob(ListDBTaskSQLJobRequest request);

    /**
     * @param request the request parameters of ListDBTaskSQLJobDetail  ListDBTaskSQLJobDetailRequest
     * @return ListDBTaskSQLJobDetailResponse
     */
    CompletableFuture<ListDBTaskSQLJobDetailResponse> listDBTaskSQLJobDetail(ListDBTaskSQLJobDetailRequest request);

    /**
     * @param request the request parameters of ListDDLPublishRecords  ListDDLPublishRecordsRequest
     * @return ListDDLPublishRecordsResponse
     */
    CompletableFuture<ListDDLPublishRecordsResponse> listDDLPublishRecords(ListDDLPublishRecordsRequest request);

    /**
     * <b>description</b> :
     * <p>For more information about this feature, see <a href="https://help.aliyun.com/document_detail/58419.html">Regular data change</a>.</p>
     * 
     * @param request the request parameters of ListDataCorrectPreCheckDB  ListDataCorrectPreCheckDBRequest
     * @return ListDataCorrectPreCheckDBResponse
     */
    CompletableFuture<ListDataCorrectPreCheckDBResponse> listDataCorrectPreCheckDB(ListDataCorrectPreCheckDBRequest request);

    /**
     * <b>description</b> :
     * <p>For more information about this feature, see <a href="https://help.aliyun.com/document_detail/58419.html">Regular data change</a>.</p>
     * 
     * @param request the request parameters of ListDataCorrectPreCheckSQL  ListDataCorrectPreCheckSQLRequest
     * @return ListDataCorrectPreCheckSQLResponse
     */
    CompletableFuture<ListDataCorrectPreCheckSQLResponse> listDataCorrectPreCheckSQL(ListDataCorrectPreCheckSQLRequest request);

    /**
     * <b>description</b> :
     * <p>This API operation is supported only for data import tickets in safe mode. Data import in express pattern is not supported.</p>
     * 
     * @param request the request parameters of ListDataImportSQLPreCheckDetail  ListDataImportSQLPreCheckDetailRequest
     * @return ListDataImportSQLPreCheckDetailResponse
     */
    CompletableFuture<ListDataImportSQLPreCheckDetailResponse> listDataImportSQLPreCheckDetail(ListDataImportSQLPreCheckDetailRequest request);

    /**
     * <b>description</b> :
     * <p>This API operation is supported only for data import tickets whose import pattern is safe mode. It does not support data import in express pattern.</p>
     * 
     * @param request the request parameters of ListDataImportSQLType  ListDataImportSQLTypeRequest
     * @return ListDataImportSQLTypeResponse
     */
    CompletableFuture<ListDataImportSQLTypeResponse> listDataImportSQLType(ListDataImportSQLTypeRequest request);

    /**
     * @param request the request parameters of ListDataLakeCatalog  ListDataLakeCatalogRequest
     * @return ListDataLakeCatalogResponse
     */
    CompletableFuture<ListDataLakeCatalogResponse> listDataLakeCatalog(ListDataLakeCatalogRequest request);

    /**
     * @param request the request parameters of ListDataLakeDatabase  ListDataLakeDatabaseRequest
     * @return ListDataLakeDatabaseResponse
     */
    CompletableFuture<ListDataLakeDatabaseResponse> listDataLakeDatabase(ListDataLakeDatabaseRequest request);

    /**
     * @param request the request parameters of ListDataLakeFunction  ListDataLakeFunctionRequest
     * @return ListDataLakeFunctionResponse
     */
    CompletableFuture<ListDataLakeFunctionResponse> listDataLakeFunction(ListDataLakeFunctionRequest request);

    /**
     * @param request the request parameters of ListDataLakeFunctionName  ListDataLakeFunctionNameRequest
     * @return ListDataLakeFunctionNameResponse
     */
    CompletableFuture<ListDataLakeFunctionNameResponse> listDataLakeFunctionName(ListDataLakeFunctionNameRequest request);

    /**
     * @param request the request parameters of ListDataLakePartition  ListDataLakePartitionRequest
     * @return ListDataLakePartitionResponse
     */
    CompletableFuture<ListDataLakePartitionResponse> listDataLakePartition(ListDataLakePartitionRequest request);

    /**
     * @param request the request parameters of ListDataLakePartitionByFilter  ListDataLakePartitionByFilterRequest
     * @return ListDataLakePartitionByFilterResponse
     */
    CompletableFuture<ListDataLakePartitionByFilterResponse> listDataLakePartitionByFilter(ListDataLakePartitionByFilterRequest request);

    /**
     * @param request the request parameters of ListDataLakePartitionName  ListDataLakePartitionNameRequest
     * @return ListDataLakePartitionNameResponse
     */
    CompletableFuture<ListDataLakePartitionNameResponse> listDataLakePartitionName(ListDataLakePartitionNameRequest request);

    /**
     * @param request the request parameters of ListDataLakeTable  ListDataLakeTableRequest
     * @return ListDataLakeTableResponse
     */
    CompletableFuture<ListDataLakeTableResponse> listDataLakeTable(ListDataLakeTableRequest request);

    /**
     * @param request the request parameters of ListDataLakeTableName  ListDataLakeTableNameRequest
     * @return ListDataLakeTableNameResponse
     */
    CompletableFuture<ListDataLakeTableNameResponse> listDataLakeTableName(ListDataLakeTableNameRequest request);

    /**
     * @param request the request parameters of ListDataLakeTablebaseInfo  ListDataLakeTablebaseInfoRequest
     * @return ListDataLakeTablebaseInfoResponse
     */
    CompletableFuture<ListDataLakeTablebaseInfoResponse> listDataLakeTablebaseInfo(ListDataLakeTablebaseInfoRequest request);

    /**
     * @param request the request parameters of ListDatabaseUserPermssions  ListDatabaseUserPermssionsRequest
     * @return ListDatabaseUserPermssionsResponse
     */
    CompletableFuture<ListDatabaseUserPermssionsResponse> listDatabaseUserPermssions(ListDatabaseUserPermssionsRequest request);

    /**
     * @param request the request parameters of ListDatabases  ListDatabasesRequest
     * @return ListDatabasesResponse
     */
    CompletableFuture<ListDatabasesResponse> listDatabases(ListDatabasesRequest request);

    /**
     * @param request the request parameters of ListDefaultSLARules  ListDefaultSLARulesRequest
     * @return ListDefaultSLARulesResponse
     */
    CompletableFuture<ListDefaultSLARulesResponse> listDefaultSLARules(ListDefaultSLARulesRequest request);

    /**
     * @param request the request parameters of ListDesensitizationRule  ListDesensitizationRuleRequest
     * @return ListDesensitizationRuleResponse
     */
    CompletableFuture<ListDesensitizationRuleResponse> listDesensitizationRule(ListDesensitizationRuleRequest request);

    /**
     * <b>description</b> :
     * <h2>请求说明</h2>
     * <ul>
     * <li><code>workspaceOption</code> 参数指示是否新建工作空间，默认使用已有工作空间。</li>
     * <li>如果选择新建工作空间 (<code>CreateNewInstance</code>)，则必须提供 <code>workspaceName</code> 和 <code>workspaceDescription</code>。</li>
     * <li><code>vpcId</code>, <code>VSwitchID</code>, <code>zoneId</code>, <code>regionCode</code>, <code>ResourceQuota</code>, <code>Replicas</code>, <code>storageType</code>, <code>dbInstanceClass</code>, <code>dbEngineVersion</code>, <code>kvstoreEngineVersion</code> 是必填项。</li>
     * <li>当 <code>storageType</code> 为 <code>oss</code> 时，需要指定 <code>ossBucketResourceId</code> 和 <code>ossPath</code>。</li>
     * <li>如果需要新建数据库实例，则必须提供 <code>instanceAccount</code> 和 <code>instancePassword</code>。</li>
     * <li>预付费模式下，<code>PayPeriodType</code> 和 <code>PayPeriod</code> 必须填写。</li>
     * <li>可以通过设置 <code>dryRun</code> 为 <code>true</code> 来执行预检查而不实际创建实例。</li>
     * </ul>
     * 
     * @param request the request parameters of ListDifyInstances  ListDifyInstancesRequest
     * @return ListDifyInstancesResponse
     */
    CompletableFuture<ListDifyInstancesResponse> listDifyInstances(ListDifyInstancesRequest request);

    /**
     * @param request the request parameters of ListEffectiveOrders  ListEffectiveOrdersRequest
     * @return ListEffectiveOrdersResponse
     */
    CompletableFuture<ListEffectiveOrdersResponse> listEffectiveOrders(ListEffectiveOrdersRequest request);

    /**
     * <b>description</b> :
     * <p>Only database instances in the Secure Collaboration control mode can call this API.</p>
     * 
     * @param request the request parameters of ListIndexes  ListIndexesRequest
     * @return ListIndexesResponse
     */
    CompletableFuture<ListIndexesResponse> listIndexes(ListIndexesRequest request);

    /**
     * @param request the request parameters of ListInstanceLoginAuditLog  ListInstanceLoginAuditLogRequest
     * @return ListInstanceLoginAuditLogResponse
     */
    CompletableFuture<ListInstanceLoginAuditLogResponse> listInstanceLoginAuditLog(ListInstanceLoginAuditLogRequest request);

    /**
     * @param request the request parameters of ListInstanceUserPermissions  ListInstanceUserPermissionsRequest
     * @return ListInstanceUserPermissionsResponse
     */
    CompletableFuture<ListInstanceUserPermissionsResponse> listInstanceUserPermissions(ListInstanceUserPermissionsRequest request);

    /**
     * @param request the request parameters of ListInstances  ListInstancesRequest
     * @return ListInstancesResponse
     */
    CompletableFuture<ListInstancesResponse> listInstances(ListInstancesRequest request);

    /**
     * <b>description</b> :
     * <p>Corresponds to the /knowledge/job/inventory/list page in the console. Performs a paging query on the history of asset inventory tasks for the current tenant and supports filtering by task ID, creator keyword, and status.</p>
     * 
     * @param request the request parameters of ListInventoryJobs  ListInventoryJobsRequest
     * @return ListInventoryJobsResponse
     */
    CompletableFuture<ListInventoryJobsResponse> listInventoryJobs(ListInventoryJobsRequest request);

    /**
     * <b>description</b> :
     * <ul>
     * <li>Before you begin: You must have access permissions on the target project workspace. If you do not have access permissions on the project workspace, a DMS administrator, DBA, or storage management administrator can invoke <a href="https://help.aliyun.com/document_detail/424759.html">AddLhMembers</a> to add you as a member of the target project workspace.</li>
     * <li>Additional information: If your user role is DMS administrator or storage management administrator, you can specify a user ID to query the common scenarios and node flow list associated with that user in a project workspace.</li>
     * </ul>
     * 
     * @param request the request parameters of ListLhTaskFlowAndScenario  ListLhTaskFlowAndScenarioRequest
     * @return ListLhTaskFlowAndScenarioResponse
     */
    CompletableFuture<ListLhTaskFlowAndScenarioResponse> listLhTaskFlowAndScenario(ListLhTaskFlowAndScenarioRequest request);

    /**
     * @param request the request parameters of ListLogicDatabases  ListLogicDatabasesRequest
     * @return ListLogicDatabasesResponse
     */
    CompletableFuture<ListLogicDatabasesResponse> listLogicDatabases(ListLogicDatabasesRequest request);

    /**
     * @param request the request parameters of ListLogicTableRouteConfig  ListLogicTableRouteConfigRequest
     * @return ListLogicTableRouteConfigResponse
     */
    CompletableFuture<ListLogicTableRouteConfigResponse> listLogicTableRouteConfig(ListLogicTableRouteConfigRequest request);

    /**
     * @param request the request parameters of ListLogicTables  ListLogicTablesRequest
     * @return ListLogicTablesResponse
     */
    CompletableFuture<ListLogicTablesResponse> listLogicTables(ListLogicTablesRequest request);

    /**
     * @param request the request parameters of ListMetaCategory  ListMetaCategoryRequest
     * @return ListMetaCategoryResponse
     */
    CompletableFuture<ListMetaCategoryResponse> listMetaCategory(ListMetaCategoryRequest request);

    /**
     * @param request the request parameters of ListOrders  ListOrdersRequest
     * @return ListOrdersResponse
     */
    CompletableFuture<ListOrdersResponse> listOrders(ListOrdersRequest request);

    /**
     * @param request the request parameters of ListProxies  ListProxiesRequest
     * @return ListProxiesResponse
     */
    CompletableFuture<ListProxiesResponse> listProxies(ListProxiesRequest request);

    /**
     * @param request the request parameters of ListProxyAccesses  ListProxyAccessesRequest
     * @return ListProxyAccessesResponse
     */
    CompletableFuture<ListProxyAccessesResponse> listProxyAccesses(ListProxyAccessesRequest request);

    /**
     * @param request the request parameters of ListProxySQLExecAuditLog  ListProxySQLExecAuditLogRequest
     * @return ListProxySQLExecAuditLogResponse
     */
    CompletableFuture<ListProxySQLExecAuditLogResponse> listProxySQLExecAuditLog(ListProxySQLExecAuditLogRequest request);

    /**
     * @param request the request parameters of ListSLARules  ListSLARulesRequest
     * @return ListSLARulesResponse
     */
    CompletableFuture<ListSLARulesResponse> listSLARules(ListSLARulesRequest request);

    /**
     * <b>description</b> :
     * <p>To query the execution history of the SQL window, call the <a href="https://www.alibabacloud.com/help/en/dms/developer-reference/api-dms-2025-04-14-getsqlconsoleoperationlog">GetSqlConsoleOperationLog</a> operation.</p>
     * 
     * @param request the request parameters of ListSQLExecAuditLog  ListSQLExecAuditLogRequest
     * @return ListSQLExecAuditLogResponse
     */
    CompletableFuture<ListSQLExecAuditLogResponse> listSQLExecAuditLog(ListSQLExecAuditLogRequest request);

    /**
     * <b>description</b> :
     * <p>For more information about the SQL review feature, see <a href="https://help.aliyun.com/document_detail/60374.html">SQL review</a>.</p>
     * 
     * @param request the request parameters of ListSQLReviewOriginSQL  ListSQLReviewOriginSQLRequest
     * @return ListSQLReviewOriginSQLResponse
     */
    CompletableFuture<ListSQLReviewOriginSQLResponse> listSQLReviewOriginSQL(ListSQLReviewOriginSQLRequest request);

    /**
     * @param request the request parameters of ListScenarios  ListScenariosRequest
     * @return ListScenariosResponse
     */
    CompletableFuture<ListScenariosResponse> listScenarios(ListScenariosRequest request);

    /**
     * @param request the request parameters of ListSensitiveColumnInfo  ListSensitiveColumnInfoRequest
     * @return ListSensitiveColumnInfoResponse
     */
    CompletableFuture<ListSensitiveColumnInfoResponse> listSensitiveColumnInfo(ListSensitiveColumnInfoRequest request);

    /**
     * <b>description</b> :
     * <p>This API is deprecated and no longer maintained. We recommend that you call the <a href="https://help.aliyun.com/document_detail/2539519.html">ListSensitiveColumnInfo</a> operation to obtain information about the desensitization algorithms of sensitive columns.</p>
     * 
     * @param request the request parameters of ListSensitiveColumns  ListSensitiveColumnsRequest
     * @return ListSensitiveColumnsResponse
     */
    CompletableFuture<ListSensitiveColumnsResponse> listSensitiveColumns(ListSensitiveColumnsRequest request);

    /**
     * @param request the request parameters of ListSensitiveColumnsDetail  ListSensitiveColumnsDetailRequest
     * @return ListSensitiveColumnsDetailResponse
     */
    CompletableFuture<ListSensitiveColumnsDetailResponse> listSensitiveColumnsDetail(ListSensitiveColumnsDetailRequest request);

    /**
     * @param request the request parameters of ListSensitiveDataAuditLog  ListSensitiveDataAuditLogRequest
     * @return ListSensitiveDataAuditLogResponse
     */
    CompletableFuture<ListSensitiveDataAuditLogResponse> listSensitiveDataAuditLog(ListSensitiveDataAuditLogRequest request);

    /**
     * @param request the request parameters of ListSensitivityLevel  ListSensitivityLevelRequest
     * @return ListSensitivityLevelResponse
     */
    CompletableFuture<ListSensitivityLevelResponse> listSensitivityLevel(ListSensitivityLevelRequest request);

    /**
     * @param request the request parameters of ListStandardGroups  ListStandardGroupsRequest
     * @return ListStandardGroupsResponse
     */
    CompletableFuture<ListStandardGroupsResponse> listStandardGroups(ListStandardGroupsRequest request);

    /**
     * @param request the request parameters of ListTableColumns  ListTableColumnsRequest
     * @return ListTableColumnsResponse
     */
    CompletableFuture<ListTableColumnsResponse> listTableColumns(ListTableColumnsRequest request);

    /**
     * <b>description</b> :
     * <p>This API can only be used for database instances where the control mode is set to secure collaboration.</p>
     * 
     * @param request the request parameters of ListTables  ListTablesRequest
     * @return ListTablesResponse
     */
    CompletableFuture<ListTablesResponse> listTables(ListTablesRequest request);

    /**
     * @param request the request parameters of ListTablesInCategory  ListTablesInCategoryRequest
     * @return ListTablesInCategoryResponse
     */
    CompletableFuture<ListTablesInCategoryResponse> listTablesInCategory(ListTablesInCategoryRequest request);

    /**
     * @param request the request parameters of ListTagMetaAsset  ListTagMetaAssetRequest
     * @return ListTagMetaAssetResponse
     */
    CompletableFuture<ListTagMetaAssetResponse> listTagMetaAsset(ListTagMetaAssetRequest request);

    /**
     * @param request the request parameters of ListTaskFlow  ListTaskFlowRequest
     * @return ListTaskFlowResponse
     */
    CompletableFuture<ListTaskFlowResponse> listTaskFlow(ListTaskFlowRequest request);

    /**
     * @param request the request parameters of ListTaskFlowConstants  ListTaskFlowConstantsRequest
     * @return ListTaskFlowConstantsResponse
     */
    CompletableFuture<ListTaskFlowConstantsResponse> listTaskFlowConstants(ListTaskFlowConstantsRequest request);

    /**
     * @param request the request parameters of ListTaskFlowCooperators  ListTaskFlowCooperatorsRequest
     * @return ListTaskFlowCooperatorsResponse
     */
    CompletableFuture<ListTaskFlowCooperatorsResponse> listTaskFlowCooperators(ListTaskFlowCooperatorsRequest request);

    /**
     * <b>description</b> :
     * <p>This operation is used for multi-condition query. You can call this operation to query the edges of a specified task flow that meet all specified conditions.</p>
     * 
     * @param request the request parameters of ListTaskFlowEdgesByCondition  ListTaskFlowEdgesByConditionRequest
     * @return ListTaskFlowEdgesByConditionResponse
     */
    CompletableFuture<ListTaskFlowEdgesByConditionResponse> listTaskFlowEdgesByCondition(ListTaskFlowEdgesByConditionRequest request);

    /**
     * @param request the request parameters of ListTaskFlowInstance  ListTaskFlowInstanceRequest
     * @return ListTaskFlowInstanceResponse
     */
    CompletableFuture<ListTaskFlowInstanceResponse> listTaskFlowInstance(ListTaskFlowInstanceRequest request);

    /**
     * @param request the request parameters of ListTaskFlowTimeVariables  ListTaskFlowTimeVariablesRequest
     * @return ListTaskFlowTimeVariablesResponse
     */
    CompletableFuture<ListTaskFlowTimeVariablesResponse> listTaskFlowTimeVariables(ListTaskFlowTimeVariablesRequest request);

    /**
     * @param request the request parameters of ListTaskFlowsByPage  ListTaskFlowsByPageRequest
     * @return ListTaskFlowsByPageResponse
     */
    CompletableFuture<ListTaskFlowsByPageResponse> listTaskFlowsByPage(ListTaskFlowsByPageRequest request);

    /**
     * @param request the request parameters of ListTasksInTaskFlow  ListTasksInTaskFlowRequest
     * @return ListTasksInTaskFlowResponse
     */
    CompletableFuture<ListTasksInTaskFlowResponse> listTasksInTaskFlow(ListTasksInTaskFlowRequest request);

    /**
     * @param request the request parameters of ListUserOwnedResources  ListUserOwnedResourcesRequest
     * @return ListUserOwnedResourcesResponse
     */
    CompletableFuture<ListUserOwnedResourcesResponse> listUserOwnedResources(ListUserOwnedResourcesRequest request);

    /**
     * @param request the request parameters of ListUserPermissions  ListUserPermissionsRequest
     * @return ListUserPermissionsResponse
     */
    CompletableFuture<ListUserPermissionsResponse> listUserPermissions(ListUserPermissionsRequest request);

    /**
     * @param request the request parameters of ListUserTenants  ListUserTenantsRequest
     * @return ListUserTenantsResponse
     */
    CompletableFuture<ListUserTenantsResponse> listUserTenants(ListUserTenantsRequest request);

    /**
     * @param request the request parameters of ListUsers  ListUsersRequest
     * @return ListUsersResponse
     */
    CompletableFuture<ListUsersResponse> listUsers(ListUsersRequest request);

    /**
     * <b>description</b> :
     * <p>Only users with the system role of administrator or DBA can call this API.</p>
     * 
     * @param request the request parameters of ListWorkFlowNodes  ListWorkFlowNodesRequest
     * @return ListWorkFlowNodesResponse
     */
    CompletableFuture<ListWorkFlowNodesResponse> listWorkFlowNodes(ListWorkFlowNodesRequest request);

    /**
     * @param request the request parameters of ListWorkFlowTemplates  ListWorkFlowTemplatesRequest
     * @return ListWorkFlowTemplatesResponse
     */
    CompletableFuture<ListWorkFlowTemplatesResponse> listWorkFlowTemplates(ListWorkFlowTemplatesRequest request);

    /**
     * <b>description</b> :
     * <h2>Before you begin</h2>
     * <ul>
     * <li>A VPC is created.</li>
     * <li>Logon to the DMS console by using an Alibaba Cloud account or a privileged Resource Access Management (RAM) user, and grant DMS the permissions to access cloud resources (AliyunDMSProcessingDataRolePolicy).</li>
     * </ul>
     * 
     * @param request the request parameters of ListWorkspaceUsers  ListWorkspaceUsersRequest
     * @return ListWorkspaceUsersResponse
     */
    CompletableFuture<ListWorkspaceUsersResponse> listWorkspaceUsers(ListWorkspaceUsersRequest request);

    /**
     * @param request the request parameters of ListWorkspaces  ListWorkspacesRequest
     * @return ListWorkspacesResponse
     */
    CompletableFuture<ListWorkspacesResponse> listWorkspaces(ListWorkspacesRequest request);

    /**
     * @param request the request parameters of MakeTaskFlowInstanceSuccess  MakeTaskFlowInstanceSuccessRequest
     * @return MakeTaskFlowInstanceSuccessResponse
     */
    CompletableFuture<MakeTaskFlowInstanceSuccessResponse> makeTaskFlowInstanceSuccess(MakeTaskFlowInstanceSuccessRequest request);

    /**
     * <b>description</b> :
     * <p>This API can be invoked only for database instances whose control mode is Security Collaboration.</p>
     * 
     * @param request the request parameters of ModifyDataCorrectExecSQL  ModifyDataCorrectExecSQLRequest
     * @return ModifyDataCorrectExecSQLResponse
     */
    CompletableFuture<ModifyDataCorrectExecSQLResponse> modifyDataCorrectExecSQL(ModifyDataCorrectExecSQLRequest request);

    /**
     * @param request the request parameters of ModifyDesensitizationStrategy  ModifyDesensitizationStrategyRequest
     * @return ModifyDesensitizationStrategyResponse
     */
    CompletableFuture<ModifyDesensitizationStrategyResponse> modifyDesensitizationStrategy(ModifyDesensitizationStrategyRequest request);

    /**
     * @param request the request parameters of ModifyInstance  ModifyInstanceRequest
     * @return ModifyInstanceResponse
     */
    CompletableFuture<ModifyInstanceResponse> modifyInstance(ModifyInstanceRequest request);

    /**
     * <b>description</b> :
     * <p>Manually mounts a table to a specified business category to correct incorrect category mounting. This operation uses single-mount semantics, which means mounting the table to a new category automatically unmounts it from the old category. The table can only be mounted to a leaf category. If neither CategoryId nor CategoryPath is specified, the operation functions solely as an unmount operation.</p>
     * 
     * @param request the request parameters of MountTableToCategory  MountTableToCategoryRequest
     * @return MountTableToCategoryResponse
     */
    CompletableFuture<MountTableToCategoryResponse> mountTableToCategory(MountTableToCategoryRequest request);

    /**
     * @param request the request parameters of MoveTaskFlowToScenario  MoveTaskFlowToScenarioRequest
     * @return MoveTaskFlowToScenarioResponse
     */
    CompletableFuture<MoveTaskFlowToScenarioResponse> moveTaskFlowToScenario(MoveTaskFlowToScenarioRequest request);

    /**
     * @param request the request parameters of OfflineTaskFlow  OfflineTaskFlowRequest
     * @return OfflineTaskFlowResponse
     */
    CompletableFuture<OfflineTaskFlowResponse> offlineTaskFlow(OfflineTaskFlowRequest request);

    /**
     * <b>description</b> :
     * <p>You can call this operation to analyze and optimize the SQL statements in the specified database.</p>
     * 
     * @param request the request parameters of OptimizeSqlByMetaAgent  OptimizeSqlByMetaAgentRequest
     * @return OptimizeSqlByMetaAgentResponse
     */
    CompletableFuture<OptimizeSqlByMetaAgentResponse> optimizeSqlByMetaAgent(OptimizeSqlByMetaAgentRequest request);

    /**
     * <b>description</b> :
     * <p>You can call this operation only for database instances that are managed in Security Collaboration mode.</p>
     * 
     * @param request the request parameters of PauseDataCorrectSQLJob  PauseDataCorrectSQLJobRequest
     * @return PauseDataCorrectSQLJobResponse
     */
    CompletableFuture<PauseDataCorrectSQLJobResponse> pauseDataCorrectSQLJob(PauseDataCorrectSQLJobRequest request);

    /**
     * @param request the request parameters of PauseDataExportJob  PauseDataExportJobRequest
     * @return PauseDataExportJobResponse
     */
    CompletableFuture<PauseDataExportJobResponse> pauseDataExportJob(PauseDataExportJobRequest request);

    /**
     * @param request the request parameters of PreviewWorkflow  PreviewWorkflowRequest
     * @return PreviewWorkflowResponse
     */
    CompletableFuture<PreviewWorkflowResponse> previewWorkflow(PreviewWorkflowRequest request);

    /**
     * @param request the request parameters of PublishAndDeployTaskFlow  PublishAndDeployTaskFlowRequest
     * @return PublishAndDeployTaskFlowResponse
     */
    CompletableFuture<PublishAndDeployTaskFlowResponse> publishAndDeployTaskFlow(PublishAndDeployTaskFlowRequest request);

    /**
     * @param request the request parameters of QueryDataTrackResultDownloadStatus  QueryDataTrackResultDownloadStatusRequest
     * @return QueryDataTrackResultDownloadStatusResponse
     */
    CompletableFuture<QueryDataTrackResultDownloadStatusResponse> queryDataTrackResultDownloadStatus(QueryDataTrackResultDownloadStatusRequest request);

    /**
     * @param request the request parameters of ReDeployLhDagVersion  ReDeployLhDagVersionRequest
     * @return ReDeployLhDagVersionResponse
     */
    CompletableFuture<ReDeployLhDagVersionResponse> reDeployLhDagVersion(ReDeployLhDagVersionRequest request);

    /**
     * @param request the request parameters of ReRunTaskFlowInstance  ReRunTaskFlowInstanceRequest
     * @return ReRunTaskFlowInstanceResponse
     */
    CompletableFuture<ReRunTaskFlowInstanceResponse> reRunTaskFlowInstance(ReRunTaskFlowInstanceRequest request);

    /**
     * <b>description</b> :
     * <h2>请求说明</h2>
     * <ul>
     * <li><code>workspaceOption</code> 参数指示是否新建工作空间，默认使用已有工作空间。</li>
     * <li>如果选择新建工作空间 (<code>CreateNewInstance</code>)，则必须提供 <code>workspaceName</code> 和 <code>workspaceDescription</code>。</li>
     * <li><code>vpcId</code>, <code>VSwitchID</code>, <code>zoneId</code>, <code>regionCode</code>, <code>ResourceQuota</code>, <code>Replicas</code>, <code>storageType</code>, <code>dbInstanceClass</code>, <code>dbEngineVersion</code>, <code>kvstoreEngineVersion</code> 是必填项。</li>
     * <li>当 <code>storageType</code> 为 <code>oss</code> 时，需要指定 <code>ossBucketResourceId</code> 和 <code>ossPath</code>。</li>
     * <li>如果需要新建数据库实例，则必须提供 <code>instanceAccount</code> 和 <code>instancePassword</code>。</li>
     * <li>预付费模式下，<code>PayPeriodType</code> 和 <code>PayPeriod</code> 必须填写。</li>
     * <li>可以通过设置 <code>dryRun</code> 为 <code>true</code> 来执行预检查而不实际创建实例。</li>
     * </ul>
     * 
     * @param request the request parameters of RedeployDifyInstance  RedeployDifyInstanceRequest
     * @return RedeployDifyInstanceResponse
     */
    CompletableFuture<RedeployDifyInstanceResponse> redeployDifyInstance(RedeployDifyInstanceRequest request);

    /**
     * @param request the request parameters of RefundPayAsYouGoOrder  RefundPayAsYouGoOrderRequest
     * @return RefundPayAsYouGoOrderResponse
     */
    CompletableFuture<RefundPayAsYouGoOrderResponse> refundPayAsYouGoOrder(RefundPayAsYouGoOrderRequest request);

    /**
     * <b>description</b> :
     * <p>Before you begin:
     * Your user role must be Administrator or DBA. You can call the <a href="https://help.aliyun.com/document_detail/141938.html">ListUsers</a> or <a href="https://help.aliyun.com/document_detail/147098.html">GetUser</a> operation to obtain the RoleIdList of the user role.</p>
     * 
     * @param request the request parameters of RegisterInstance  RegisterInstanceRequest
     * @return RegisterInstanceResponse
     */
    CompletableFuture<RegisterInstanceResponse> registerInstance(RegisterInstanceRequest request);

    /**
     * <b>description</b> :
     * <p>If you are an <strong>administrator</strong> in Data Management (DMS), you can call this operation to register a user for your enterprise. To view users that are assigned the administrator role, perform the following steps: Log on to the DMS console. In the top navigation bar, click O&amp;M. In the left-side navigation pane, click User.</p>
     * 
     * @param request the request parameters of RegisterUser  RegisterUserRequest
     * @return RegisterUserResponse
     */
    CompletableFuture<RegisterUserResponse> registerUser(RegisterUserRequest request);

    /**
     * @param request the request parameters of RemoveDataExportJob  RemoveDataExportJobRequest
     * @return RemoveDataExportJobResponse
     */
    CompletableFuture<RemoveDataExportJobResponse> removeDataExportJob(RemoveDataExportJobRequest request);

    /**
     * @param request the request parameters of RemoveTableFromCategory  RemoveTableFromCategoryRequest
     * @return RemoveTableFromCategoryResponse
     */
    CompletableFuture<RemoveTableFromCategoryResponse> removeTableFromCategory(RemoveTableFromCategoryRequest request);

    /**
     * <b>description</b> :
     * <h2>Prerequisites</h2>
     * <ul>
     * <li>A VPC has been created.</li>
     * <li>Log on to the DMS console using an Alibaba Cloud account (root account) or a RAM user with the required permissions, and grant DMS permissions to access cloud resources (AliyunDMSProcessingDataRolePolicy).</li>
     * </ul>
     * 
     * @param request the request parameters of RemoveWorkspaceUser  RemoveWorkspaceUserRequest
     * @return RemoveWorkspaceUserResponse
     */
    CompletableFuture<RemoveWorkspaceUserResponse> removeWorkspaceUser(RemoveWorkspaceUserRequest request);

    /**
     * <b>description</b> :
     * <p>This API can be invoked only for database instances whose control mode is Security Collaboration.</p>
     * 
     * @param request the request parameters of RestartDataCorrectSQLJob  RestartDataCorrectSQLJobRequest
     * @return RestartDataCorrectSQLJobResponse
     */
    CompletableFuture<RestartDataCorrectSQLJobResponse> restartDataCorrectSQLJob(RestartDataCorrectSQLJobRequest request);

    /**
     * @param request the request parameters of RestartDataExportJob  RestartDataExportJobRequest
     * @return RestartDataExportJobResponse
     */
    CompletableFuture<RestartDataExportJobResponse> restartDataExportJob(RestartDataExportJobRequest request);

    /**
     * <b>description</b> :
     * <p>This operation is applicable only to task flow instances that are paused.</p>
     * 
     * @param request the request parameters of ResumeTaskFlowInstance  ResumeTaskFlowInstanceRequest
     * @return ResumeTaskFlowInstanceResponse
     */
    CompletableFuture<ResumeTaskFlowInstanceResponse> resumeTaskFlowInstance(ResumeTaskFlowInstanceRequest request);

    /**
     * <b>description</b> :
     * <p>This API can be invoked only for database instances whose control mode is Security Collaboration.</p>
     * 
     * @param request the request parameters of RetryDataCorrectPreCheck  RetryDataCorrectPreCheckRequest
     * @return RetryDataCorrectPreCheckResponse
     */
    CompletableFuture<RetryDataCorrectPreCheckResponse> retryDataCorrectPreCheck(RetryDataCorrectPreCheckRequest request);

    /**
     * <b>description</b> :
     * <p>You must be a database administrator (DBA) or a DMS administrator. For more information about how to view system roles, see <a href="https://help.aliyun.com/document_detail/324212.html">View system roles</a>.</p>
     * 
     * @param request the request parameters of RevokeTemplateAuthority  RevokeTemplateAuthorityRequest
     * @return RevokeTemplateAuthorityResponse
     */
    CompletableFuture<RevokeTemplateAuthorityResponse> revokeTemplateAuthority(RevokeTemplateAuthorityRequest request);

    /**
     * @param request the request parameters of RevokeUserPermission  RevokeUserPermissionRequest
     * @return RevokeUserPermissionResponse
     */
    CompletableFuture<RevokeUserPermissionResponse> revokeUserPermission(RevokeUserPermissionRequest request);

    /**
     * @param request the request parameters of SearchDataTrackResult  SearchDataTrackResultRequest
     * @return SearchDataTrackResultResponse
     */
    CompletableFuture<SearchDataTrackResultResponse> searchDataTrackResult(SearchDataTrackResultRequest request);

    /**
     * @param request the request parameters of SearchDatabase  SearchDatabaseRequest
     * @return SearchDatabaseResponse
     */
    CompletableFuture<SearchDatabaseResponse> searchDatabase(SearchDatabaseRequest request);

    /**
     * <b>description</b> :
     * <p>Corresponds to the /knowledge/job/inventory/asset page in the console. Performs a paging query on the table-level asset information generated by a specified inventory task, and supports keyword filtering and sorting.</p>
     * 
     * @param request the request parameters of SearchInventoryAsset  SearchInventoryAssetRequest
     * @return SearchInventoryAssetResponse
     */
    CompletableFuture<SearchInventoryAssetResponse> searchInventoryAsset(SearchInventoryAssetRequest request);

    /**
     * <b>description</b> :
     * <p>Queries the knowledge list generated by an inventory task by using paging, and supports filtering by conditions such as keywords, knowledge types, and sorting methods.</p>
     * 
     * @param request the request parameters of SearchInventoryKnowledge  SearchInventoryKnowledgeRequest
     * @return SearchInventoryKnowledgeResponse
     */
    CompletableFuture<SearchInventoryKnowledgeResponse> searchInventoryKnowledge(SearchInventoryKnowledgeRequest request);

    /**
     * <b>description</b> :
     * <p>You can call this operation only for database instances that are managed in Security Collaboration mode.</p>
     * 
     * @param request the request parameters of SearchTable  SearchTableRequest
     * @return SearchTableResponse
     */
    CompletableFuture<SearchTableResponse> searchTable(SearchTableRequest request);

    /**
     * <b>description</b> :
     * <p>Performs a paging query on the asset knowledge list related to a specific table. Supports filtering by conditions such as knowledge type and keywords, and returns KnowledgeBaseVO paging results.</p>
     * 
     * @param request the request parameters of SearchTableAssetKnowledge  SearchTableAssetKnowledgeRequest
     * @return SearchTableAssetKnowledgeResponse
     */
    CompletableFuture<SearchTableAssetKnowledgeResponse> searchTableAssetKnowledge(SearchTableAssetKnowledgeRequest request);

    /**
     * <b>description</b> :
     * <p>Retrieves table knowledge through intelligent search based on user-provided questions.</p>
     * 
     * @param request the request parameters of SearchTableKnowledge  SearchTableKnowledgeRequest
     * @return SearchTableKnowledgeResponse
     */
    CompletableFuture<SearchTableKnowledgeResponse> searchTableKnowledge(SearchTableKnowledgeRequest request);

    /**
     * <b>description</b> :
     * <p>Searches for related tables across databases within a tenant by using natural language without the need to specify a database ID, and returns a list of structured TableKnowledgeVO objects.</p>
     * 
     * @param request the request parameters of SearchTenantTableKnowledge  SearchTenantTableKnowledgeRequest
     * @return SearchTenantTableKnowledgeResponse
     */
    CompletableFuture<SearchTenantTableKnowledgeResponse> searchTenantTableKnowledge(SearchTenantTableKnowledgeRequest request);

    /**
     * <b>description</b> :
     * <h2>Before you begin</h2>
     * <ul>
     * <li>A VPC is created.</li>
     * <li>Logon to the DMS console by using an Alibaba Cloud account or a privileged Resource Access Management (RAM) user, and grant DMS the permissions to access cloud resources (AliyunDMSProcessingDataRolePolicy).</li>
     * </ul>
     * 
     * @param request the request parameters of SearchWorkspaceRoles  SearchWorkspaceRolesRequest
     * @return SearchWorkspaceRolesResponse
     */
    CompletableFuture<SearchWorkspaceRolesResponse> searchWorkspaceRoles(SearchWorkspaceRolesRequest request);

    /**
     * <b>description</b> :
     * <p>Note: Deleting an instance removes it from the DMS instance list. This operation does not delete or take the instance offline.</p>
     * 
     * @param request the request parameters of SetForecastAgentInstance  SetForecastAgentInstanceRequest
     * @return SetForecastAgentInstanceResponse
     */
    CompletableFuture<SetForecastAgentInstanceResponse> setForecastAgentInstance(SetForecastAgentInstanceRequest request);

    /**
     * @param request the request parameters of SetOwners  SetOwnersRequest
     * @return SetOwnersResponse
     */
    CompletableFuture<SetOwnersResponse> setOwners(SetOwnersRequest request);

    /**
     * @param request the request parameters of SetWorkflowExtraInfo  SetWorkflowExtraInfoRequest
     * @return SetWorkflowExtraInfoResponse
     */
    CompletableFuture<SetWorkflowExtraInfoResponse> setWorkflowExtraInfo(SetWorkflowExtraInfoRequest request);

    /**
     * <b>description</b> :
     * <p>Your system role must be DBA or administrator. For more information about how to view your system role, see <a href="https://help.aliyun.com/document_detail/324212.html">View my system roles</a>.</p>
     * 
     * @param request the request parameters of SimplyAddInstance  SimplyAddInstanceRequest
     * @return SimplyAddInstanceResponse
     */
    CompletableFuture<SimplyAddInstanceResponse> simplyAddInstance(SimplyAddInstanceRequest request);

    /**
     * @param request the request parameters of SkipDataCorrectRowCheck  SkipDataCorrectRowCheckRequest
     * @return SkipDataCorrectRowCheckResponse
     */
    CompletableFuture<SkipDataCorrectRowCheckResponse> skipDataCorrectRowCheck(SkipDataCorrectRowCheckRequest request);

    /**
     * @param request the request parameters of StopTaskFlowInstance  StopTaskFlowInstanceRequest
     * @return StopTaskFlowInstanceResponse
     */
    CompletableFuture<StopTaskFlowInstanceResponse> stopTaskFlowInstance(StopTaskFlowInstanceRequest request);

    /**
     * @param request the request parameters of SubmitOrderApproval  SubmitOrderApprovalRequest
     * @return SubmitOrderApprovalResponse
     */
    CompletableFuture<SubmitOrderApprovalResponse> submitOrderApproval(SubmitOrderApprovalRequest request);

    /**
     * @param request the request parameters of SubmitStructSyncOrderApproval  SubmitStructSyncOrderApprovalRequest
     * @return SubmitStructSyncOrderApprovalResponse
     */
    CompletableFuture<SubmitStructSyncOrderApprovalResponse> submitStructSyncOrderApproval(SubmitStructSyncOrderApprovalRequest request);

    /**
     * @param request the request parameters of SuspendDataExportJob  SuspendDataExportJobRequest
     * @return SuspendDataExportJobResponse
     */
    CompletableFuture<SuspendDataExportJobResponse> suspendDataExportJob(SuspendDataExportJobRequest request);

    /**
     * @param request the request parameters of SuspendTaskFlowInstance  SuspendTaskFlowInstanceRequest
     * @return SuspendTaskFlowInstanceResponse
     */
    CompletableFuture<SuspendTaskFlowInstanceResponse> suspendTaskFlowInstance(SuspendTaskFlowInstanceRequest request);

    /**
     * <b>description</b> :
     * <p>Only database instances in the Security Collaboration management mode can call this API.</p>
     * 
     * @param request the request parameters of SyncDatabaseMeta  SyncDatabaseMetaRequest
     * @return SyncDatabaseMetaResponse
     */
    CompletableFuture<SyncDatabaseMetaResponse> syncDatabaseMeta(SyncDatabaseMetaRequest request);

    /**
     * <b>description</b> :
     * <p>You can call this operation only for database instances whose control mode is Security Collaboration.</p>
     * 
     * @param request the request parameters of SyncInstanceMeta  SyncInstanceMetaRequest
     * @return SyncInstanceMetaResponse
     */
    CompletableFuture<SyncInstanceMetaResponse> syncInstanceMeta(SyncInstanceMetaRequest request);

    /**
     * <b>description</b> :
     * <p>Calls this operation to bind a tag to a specified table asset. A DataAgent workspace uses a predefined TagName to identify the workspace and adds tables from DMS-managed data sources to the data center of the workspace.
     * The type of the asset to be added is table (META_TABLE). In DataAgent scenarios, set both CreateTagIfNotExists and TagSpread to true. This enables automatic creation of the label if it does not exist, and uploads the table label to the parent database.
     * After the table is added, you can call <a href="https://api.aliyun.com/document/dms-enterprise/2018-11-01/ListTagMetaAsset">ListTagMetaAsset</a> to query the database and table information under the same tag. To query the database list, set MetaType to META_DATABASE. To query the table list under a specific database, set MetaType to META_TABLE and set MetaParentId to the corresponding DMS database ID (dbId). To remove a table from the data center, call UnTagMetaAsset to unbind the tag from the table.</p>
     * 
     * @param request the request parameters of TagMetaAsset  TagMetaAssetRequest
     * @return TagMetaAssetResponse
     */
    CompletableFuture<TagMetaAssetResponse> tagMetaAsset(TagMetaAssetRequest request);

    /**
     * @param request the request parameters of TestInstanceConnection  TestInstanceConnectionRequest
     * @return TestInstanceConnectionResponse
     */
    CompletableFuture<TestInstanceConnectionResponse> testInstanceConnection(TestInstanceConnectionRequest request);

    /**
     * <b>description</b> :
     * <h3>Before you begin</h3>
     * <p>The newly added edges must meet the following requirements. Otherwise, the edges cannot be added:</p>
     * <ol>
     * <li>The specified edge endpoints exist in the task flow DAG specified by DagId. </li>
     * <li>After the directed edges are added, no cycles exist in the DAG.</li>
     * </ol>
     * 
     * @param request the request parameters of TryRunTaskFlow  TryRunTaskFlowRequest
     * @return TryRunTaskFlowResponse
     */
    CompletableFuture<TryRunTaskFlowResponse> tryRunTaskFlow(TryRunTaskFlowRequest request);

    /**
     * @param request the request parameters of UpdateAbacPolicy  UpdateAbacPolicyRequest
     * @return UpdateAbacPolicyResponse
     */
    CompletableFuture<UpdateAbacPolicyResponse> updateAbacPolicy(UpdateAbacPolicyRequest request);

    /**
     * <b>description</b> :
     * <p>You are a database administrator (DBA) or a Data Management (DMS) administrator. For more information about how to view system roles, see <a href="https://help.aliyun.com/document_detail/324212.html">View system roles</a>.</p>
     * 
     * @param request the request parameters of UpdateAuthorityTemplate  UpdateAuthorityTemplateRequest
     * @return UpdateAuthorityTemplateResponse
     */
    CompletableFuture<UpdateAuthorityTemplateResponse> updateAuthorityTemplate(UpdateAuthorityTemplateRequest request);

    /**
     * @param request the request parameters of UpdateDataLakeDatabase  UpdateDataLakeDatabaseRequest
     * @return UpdateDataLakeDatabaseResponse
     */
    CompletableFuture<UpdateDataLakeDatabaseResponse> updateDataLakeDatabase(UpdateDataLakeDatabaseRequest request);

    /**
     * @param request the request parameters of UpdateDataLakeFunction  UpdateDataLakeFunctionRequest
     * @return UpdateDataLakeFunctionResponse
     */
    CompletableFuture<UpdateDataLakeFunctionResponse> updateDataLakeFunction(UpdateDataLakeFunctionRequest request);

    /**
     * @param request the request parameters of UpdateDataLakePartition  UpdateDataLakePartitionRequest
     * @return UpdateDataLakePartitionResponse
     */
    CompletableFuture<UpdateDataLakePartitionResponse> updateDataLakePartition(UpdateDataLakePartitionRequest request);

    /**
     * @param request the request parameters of UpdateDataLakeTable  UpdateDataLakeTableRequest
     * @return UpdateDataLakeTableResponse
     */
    CompletableFuture<UpdateDataLakeTableResponse> updateDataLakeTable(UpdateDataLakeTableRequest request);

    /**
     * <b>description</b> :
     * <p>Before you call the UpdateInstance operation, call the <a href="https://help.aliyun.com/document_detail/141567.html">GetInstance</a> or <a href="https://help.aliyun.com/document_detail/141936.html">ListInstances</a> operation to obtain the complete information about the instance.</p>
     * 
     * @param request the request parameters of UpdateInstance  UpdateInstanceRequest
     * @return UpdateInstanceResponse
     */
    CompletableFuture<UpdateInstanceResponse> updateInstance(UpdateInstanceRequest request);

    /**
     * @param request the request parameters of UpdateMetaCategory  UpdateMetaCategoryRequest
     * @return UpdateMetaCategoryResponse
     */
    CompletableFuture<UpdateMetaCategoryResponse> updateMetaCategory(UpdateMetaCategoryRequest request);

    /**
     * <b>description</b> :
     * <p>Before calling this operation, ensure that the current DMS user has the administrator or DBA role and is granted the dms:UpdateOnlineDDLParams permission. Use the POST method.
     * Call ListDBTaskSQLJobDetail to obtain the JobDetailId of the target SQL statement before calling this operation to adjust parameters. You can call GetOnlineDDLProgress to view the task progress and current parameters.
     * Only lock-free structure change tasks that are initializing, executing, or restarting are supported. Parameters cannot be adjusted after the task enters the cutover phase, is paused, or is completed. Native DDL tasks of PolarDB-X are not supported.
     * A successful call indicates that the parameter modification request has been processed, but it does not mean that the new values are immediately applied to the batch being executed. The parameters take effect in subsequent relevant phases. Avoid frequent concurrent modifications to the same task.
     * Except for Tid and JobDetailId, you must specify at least one runtime parameter. Unspecified parameters retain their original values. You cannot clear parameters by passing empty values. When modifying the cutover window, you must specify both the start time and end time. You can pass 00:00:00 and 23:59:59 to restore the all-day window.</p>
     * 
     * @param request the request parameters of UpdateOnlineDDLParams  UpdateOnlineDDLParamsRequest
     * @return UpdateOnlineDDLParamsResponse
     */
    CompletableFuture<UpdateOnlineDDLParamsResponse> updateOnlineDDLParams(UpdateOnlineDDLParamsRequest request);

    /**
     * <b>description</b> :
     * <p>SLA rules take effect when the task flow is deployed and published.</p>
     * 
     * @param request the request parameters of UpdateSLARules  UpdateSLARulesRequest
     * @return UpdateSLARulesResponse
     */
    CompletableFuture<UpdateSLARulesResponse> updateSLARules(UpdateSLARulesRequest request);

    /**
     * @param request the request parameters of UpdateScenario  UpdateScenarioRequest
     * @return UpdateScenarioResponse
     */
    CompletableFuture<UpdateScenarioResponse> updateScenario(UpdateScenarioRequest request);

    /**
     * @param request the request parameters of UpdateStandardGroup  UpdateStandardGroupRequest
     * @return UpdateStandardGroupResponse
     */
    CompletableFuture<UpdateStandardGroupResponse> updateStandardGroup(UpdateStandardGroupRequest request);

    /**
     * <b>description</b> :
     * <p>You can also call this operation to configure failed nodes and rerun nodes.</p>
     * 
     * @param request the request parameters of UpdateTaskConfig  UpdateTaskConfigRequest
     * @return UpdateTaskConfigResponse
     */
    CompletableFuture<UpdateTaskConfigResponse> updateTaskConfig(UpdateTaskConfigRequest request);

    /**
     * <b>description</b> :
     * <p>This operation can be used to update node content.</p>
     * 
     * @param request the request parameters of UpdateTaskContent  UpdateTaskContentRequest
     * @return UpdateTaskContentResponse
     */
    CompletableFuture<UpdateTaskContentResponse> updateTaskContent(UpdateTaskContentRequest request);

    /**
     * <b>description</b> :
     * <p>This API operation modifies the configuration content of a node.</p>
     * 
     * @param request the request parameters of UpdateTaskContentV2  UpdateTaskContentV2Request
     * @return UpdateTaskContentV2Response
     */
    CompletableFuture<UpdateTaskContentV2Response> updateTaskContentV2(UpdateTaskContentV2Request request);

    /**
     * @param request the request parameters of UpdateTaskFlowConstants  UpdateTaskFlowConstantsRequest
     * @return UpdateTaskFlowConstantsResponse
     */
    CompletableFuture<UpdateTaskFlowConstantsResponse> updateTaskFlowConstants(UpdateTaskFlowConstantsRequest request);

    /**
     * @param request the request parameters of UpdateTaskFlowCooperators  UpdateTaskFlowCooperatorsRequest
     * @return UpdateTaskFlowCooperatorsResponse
     */
    CompletableFuture<UpdateTaskFlowCooperatorsResponse> updateTaskFlowCooperators(UpdateTaskFlowCooperatorsRequest request);

    /**
     * <b>description</b> :
     * <h3>Before you begin</h3>
     * <p>The edges to be updated must meet the following requirements. Otherwise, the update fails:</p>
     * <ol>
     * <li>The specified edge exists in the task flow DAG specified by DagId. </li>
     * <li>The specified edge endpoints exist in the task flow DAG specified by DagId. </li>
     * <li>No cycle exists in the DAG after the update.</li>
     * </ol>
     * 
     * @param request the request parameters of UpdateTaskFlowEdges  UpdateTaskFlowEdgesRequest
     * @return UpdateTaskFlowEdgesResponse
     */
    CompletableFuture<UpdateTaskFlowEdgesResponse> updateTaskFlowEdges(UpdateTaskFlowEdgesRequest request);

    /**
     * @param request the request parameters of UpdateTaskFlowNameAndDesc  UpdateTaskFlowNameAndDescRequest
     * @return UpdateTaskFlowNameAndDescResponse
     */
    CompletableFuture<UpdateTaskFlowNameAndDescResponse> updateTaskFlowNameAndDesc(UpdateTaskFlowNameAndDescRequest request);

    /**
     * @param request the request parameters of UpdateTaskFlowNotification  UpdateTaskFlowNotificationRequest
     * @return UpdateTaskFlowNotificationResponse
     */
    CompletableFuture<UpdateTaskFlowNotificationResponse> updateTaskFlowNotification(UpdateTaskFlowNotificationRequest request);

    /**
     * <b>description</b> :
     * <p>Transfer restriction: The new task flow owner must be under the same tenant.</p>
     * 
     * @param request the request parameters of UpdateTaskFlowOwner  UpdateTaskFlowOwnerRequest
     * @return UpdateTaskFlowOwnerResponse
     */
    CompletableFuture<UpdateTaskFlowOwnerResponse> updateTaskFlowOwner(UpdateTaskFlowOwnerRequest request);

    /**
     * <b>description</b> :
     * <p>This is a full update operation. To make incremental changes, refer to <a href="https://help.aliyun.com/document_detail/466023.html">AddTaskFlowEdges</a>, <a href="https://help.aliyun.com/document_detail/466026.html">UpdateTaskFlowEdges</a>, and <a href="https://help.aliyun.com/document_detail/466021.html">DeleteTaskFlowEdgesByCondition</a>.</p>
     * 
     * @param request the request parameters of UpdateTaskFlowRelations  UpdateTaskFlowRelationsRequest
     * @return UpdateTaskFlowRelationsResponse
     */
    CompletableFuture<UpdateTaskFlowRelationsResponse> updateTaskFlowRelations(UpdateTaskFlowRelationsRequest request);

    /**
     * <b>description</b> :
     * <p>This operation updates the scheduling settings of a task flow in edit mode. You can configure <strong>timed scheduling</strong>, <strong>periodic scheduling</strong>, and <strong>event scheduling</strong>. <strong>Timed scheduling</strong> supports one-time or periodic scheduling. <strong>Event scheduling</strong> supports subscriptions to task flows and task flow nodes.<br>After the configuration is updated, republish and deploy the task flow. New task flow instances are then scheduled based on the updated scheduling settings.</p>
     * 
     * @param request the request parameters of UpdateTaskFlowSchedule  UpdateTaskFlowScheduleRequest
     * @return UpdateTaskFlowScheduleResponse
     */
    CompletableFuture<UpdateTaskFlowScheduleResponse> updateTaskFlowSchedule(UpdateTaskFlowScheduleRequest request);

    /**
     * @param request the request parameters of UpdateTaskFlowTimeVariables  UpdateTaskFlowTimeVariablesRequest
     * @return UpdateTaskFlowTimeVariablesResponse
     */
    CompletableFuture<UpdateTaskFlowTimeVariablesResponse> updateTaskFlowTimeVariables(UpdateTaskFlowTimeVariablesRequest request);

    /**
     * @param request the request parameters of UpdateTaskName  UpdateTaskNameRequest
     * @return UpdateTaskNameResponse
     */
    CompletableFuture<UpdateTaskNameResponse> updateTaskName(UpdateTaskNameRequest request);

    /**
     * <b>description</b> :
     * <p>Only single-instance SQL assignment, script code, and ECS remote command nodes have output variables.</p>
     * 
     * @param request the request parameters of UpdateTaskOutput  UpdateTaskOutputRequest
     * @return UpdateTaskOutputResponse
     */
    CompletableFuture<UpdateTaskOutputResponse> updateTaskOutput(UpdateTaskOutputRequest request);

    /**
     * @param request the request parameters of UpdateTaskTimeVariables  UpdateTaskTimeVariablesRequest
     * @return UpdateTaskTimeVariablesResponse
     */
    CompletableFuture<UpdateTaskTimeVariablesResponse> updateTaskTimeVariables(UpdateTaskTimeVariablesRequest request);

    /**
     * @param request the request parameters of UpdateUser  UpdateUserRequest
     * @return UpdateUserResponse
     */
    CompletableFuture<UpdateUserResponse> updateUser(UpdateUserRequest request);

    /**
     * @param request the request parameters of UpdateWorkFlowNode  UpdateWorkFlowNodeRequest
     * @return UpdateWorkFlowNodeResponse
     */
    CompletableFuture<UpdateWorkFlowNodeResponse> updateWorkFlowNode(UpdateWorkFlowNodeRequest request);

    /**
     * @param request the request parameters of UpdateWorkFlowTemplate  UpdateWorkFlowTemplateRequest
     * @return UpdateWorkFlowTemplateResponse
     */
    CompletableFuture<UpdateWorkFlowTemplateResponse> updateWorkFlowTemplate(UpdateWorkFlowTemplateRequest request);

    /**
     * @param request the request parameters of UpdateWorkspace  UpdateWorkspaceRequest
     * @return UpdateWorkspaceResponse
     */
    CompletableFuture<UpdateWorkspaceResponse> updateWorkspace(UpdateWorkspaceRequest request);

    /**
     * <b>description</b> :
     * <h2>Before you begin</h2>
     * <ul>
     * <li>A VPC is created.</li>
     * <li>Logon to the DMS console by using an Alibaba Cloud account or a privileged Resource Access Management (RAM) user, and grant DMS the permissions to access cloud resources (AliyunDMSProcessingDataRolePolicy).</li>
     * </ul>
     * 
     * @param request the request parameters of UpdateWorkspaceUser  UpdateWorkspaceUserRequest
     * @return UpdateWorkspaceUserResponse
     */
    CompletableFuture<UpdateWorkspaceUserResponse> updateWorkspaceUser(UpdateWorkspaceUserRequest request);

}
