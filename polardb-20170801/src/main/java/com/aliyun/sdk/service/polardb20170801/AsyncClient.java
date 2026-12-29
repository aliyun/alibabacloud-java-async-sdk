// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.polardb20170801;

import com.aliyun.core.utils.SdkAutoCloseable;
import com.aliyun.sdk.service.polardb20170801.models.*;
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
     * <b>description</b> :
     * <ul>
     * <li>Aborts an upgrade or migration task.<blockquote>
     * <p>Before you call this operation, create an upgrade task for the cluster by calling the <a href="https://help.aliyun.com/document_detail/98169.html">CreateDBCluster</a> operation and setting the <strong>CreationOption</strong> parameter to <strong>MigrationFromRDS</strong>. For more information, see <a href="https://help.aliyun.com/document_detail/121582.html">Upgrade an ApsaraDB RDS for MySQL instance to a PolarDB for MySQL cluster</a>.</p>
     * </blockquote>
     * </li>
     * </ul>
     * 
     * @param request the request parameters of AbortDBClusterMigration  AbortDBClusterMigrationRequest
     * @return AbortDBClusterMigrationResponse
     */
    CompletableFuture<AbortDBClusterMigrationResponse> abortDBClusterMigration(AbortDBClusterMigrationRequest request);

    /**
     * @param request the request parameters of AddEncryptionDBRolePrivilege  AddEncryptionDBRolePrivilegeRequest
     * @return AddEncryptionDBRolePrivilegeResponse
     */
    CompletableFuture<AddEncryptionDBRolePrivilegeResponse> addEncryptionDBRolePrivilege(AddEncryptionDBRolePrivilegeRequest request);

    /**
     * @param request the request parameters of AddFirewallRules  AddFirewallRulesRequest
     * @return AddFirewallRulesResponse
     */
    CompletableFuture<AddFirewallRulesResponse> addFirewallRules(AddFirewallRulesRequest request);

    /**
     * <b>description</b> :
     * <h2>Request description</h2>
     * <ul>
     * <li><code>ApplicationId</code> and <code>ServerName</code> are required query parameters.</li>
     * <li><code>ApplicationId</code> specifies the ID of the application program to operate on.</li>
     * <li><code>ServerName</code> specifies the name of the MCP server to add.</li>
     * <li>A successful response returns the request ID, message, status code, application program ID, and server name.</li>
     * <li>In case of a failed request, a 500 error code may be returned, along with a specific error message describing the fault.</li>
     * </ul>
     * 
     * @param request the request parameters of AddPolarClawMCPServer  AddPolarClawMCPServerRequest
     * @return AddPolarClawMCPServerResponse
     */
    CompletableFuture<AddPolarClawMCPServerResponse> addPolarClawMCPServer(AddPolarClawMCPServerRequest request);

    /**
     * <b>description</b> :
     * <p>Adds a transparent acceleration path for a PolarFS instance. Before calling this operation, ensure that a running PolarDB cluster, a valid OSS bucket in the same region, and a basic PolarFS instance with acceleration enabled are available. The bucket address format is {bucket-name}.oss-{regionId}-internal.aliyuncs.com. This operation is not applicable to cold instances or instances with acceleration disabled. You can call the DescribePolarFs and DescribePolarFsAttribute operations to verify the instance type and acceleration status.</p>
     * 
     * @param request the request parameters of AddPolarFsPathMapping  AddPolarFsPathMappingRequest
     * @return AddPolarFsPathMappingResponse
     */
    CompletableFuture<AddPolarFsPathMappingResponse> addPolarFsPathMapping(AddPolarFsPathMappingRequest request);

    /**
     * <b>description</b> :
     * <h2>Operation description</h2>
     * <ul>
     * <li>This operation adds a new PathPolicy (quota rule) to a specified Polarlakebase instance.</li>
     * <li>The <code>Quotas</code> parameter is a list. Each element represents a rule to be added. You can add up to 11 rules at a time.</li>
     * <li>Each rule must include the <code>Name</code> and <code>Include</code> fields. Other fields such as <code>Description</code> and <code>Exclude</code> are optional.</li>
     * <li>You must specify at least one of the following fields to define the quota limit: <code>SizeLimit</code>, <code>FileCountLimit</code>, <code>AccessTTL</code>, and <code>ChangeTTL</code>.</li>
     * <li>The <code>Priority</code> field specifies the priority of the rule. A larger value indicates a higher priority. Default value: 0.</li>
     * <li>The <code>Enabled</code> field specifies whether the rule takes effect immediately. Default value: true, which indicates that the rule takes effect immediately.</li>
     * </ul>
     * 
     * @param request the request parameters of AddPolarFsQuota  AddPolarFsQuotaRequest
     * @return AddPolarFsQuotaResponse
     */
    CompletableFuture<AddPolarFsQuotaResponse> addPolarFsQuota(AddPolarFsQuotaRequest request);

    /**
     * @param request the request parameters of AddPolarOSSAuthorizedAccount  AddPolarOSSAuthorizedAccountRequest
     * @return AddPolarOSSAuthorizedAccountResponse
     */
    CompletableFuture<AddPolarOSSAuthorizedAccountResponse> addPolarOSSAuthorizedAccount(AddPolarOSSAuthorizedAccountRequest request);

    /**
     * @param request the request parameters of AddSQLRateLimitingRules  AddSQLRateLimitingRulesRequest
     * @return AddSQLRateLimitingRulesResponse
     */
    CompletableFuture<AddSQLRateLimitingRulesResponse> addSQLRateLimitingRules(AddSQLRateLimitingRulesRequest request);

    /**
     * @param request the request parameters of AnswerKnowledgeBase  AnswerKnowledgeBaseRequest
     * @return AnswerKnowledgeBaseResponse
     */
    CompletableFuture<AnswerKnowledgeBaseResponse> answerKnowledgeBase(AnswerKnowledgeBaseRequest request);

    /**
     * <b>description</b> :
     * <p>Before you begin: This operation applies only to mem0 applications created by calling CreateApplication with MemApplicationSpec specified. Create a mem0 application, call CreateApplicationPrompt to create prompts, and then call this operation to apply prompt policies.</p>
     * 
     * @param request the request parameters of ApplyApplicationPrompts  ApplyApplicationPromptsRequest
     * @return ApplyApplicationPromptsResponse
     */
    CompletableFuture<ApplyApplicationPromptsResponse> applyApplicationPrompts(ApplyApplicationPromptsRequest request);

    /**
     * @param request the request parameters of ApplyLakebaseMountParameterGroup  ApplyLakebaseMountParameterGroupRequest
     * @return ApplyLakebaseMountParameterGroupResponse
     */
    CompletableFuture<ApplyLakebaseMountParameterGroupResponse> applyLakebaseMountParameterGroup(ApplyLakebaseMountParameterGroupRequest request);

    /**
     * @param request the request parameters of ApprovePolarClawDevicePair  ApprovePolarClawDevicePairRequest
     * @return ApprovePolarClawDevicePairResponse
     */
    CompletableFuture<ApprovePolarClawDevicePairResponse> approvePolarClawDevicePair(ApprovePolarClawDevicePairRequest request);

    /**
     * <b>description</b> :
     * <h2>Before you begin</h2>
     * <p>The Before you begin section specifies the following: (1) The application must be of the supabase type (ApplicationType=polardb_supabase). (2) PolarFS must be created by calling CreatePolarFs with CreationCategory set to cold. (3) PolarFS and the application must be in the same VPC, vSwitch, and zone. You can query this information by calling DescribeApplicationAttribute. A dependency chain example is provided: CreateApplication → DescribeApplicationAttribute → CreatePolarFs → AttachApplicationPolarFS.</p>
     * 
     * @param request the request parameters of AttachApplicationPolarFS  AttachApplicationPolarFSRequest
     * @return AttachApplicationPolarFSResponse
     */
    CompletableFuture<AttachApplicationPolarFSResponse> attachApplicationPolarFS(AttachApplicationPolarFSRequest request);

    /**
     * <b>description</b> :
     * <h2>Request description</h2>
     * <p>This API operation associates a PolarClaw agent (specified by AgentId) of a PolarClaw application (identified by ApplicationId) with a given communication channel (Channel). If necessary, you can also specify the account ID (ChannelAccountId) within the channel.</p>
     * 
     * @param request the request parameters of BindPolarClawAgent  BindPolarClawAgentRequest
     * @return BindPolarClawAgentResponse
     */
    CompletableFuture<BindPolarClawAgentResponse> bindPolarClawAgent(BindPolarClawAgentRequest request);

    /**
     * <b>description</b> :
     * <p>Resource Control is used to limit the CPU resources that can be used by specified users, databases, queries, or connections in a PolarDB for MySQL cluster. The current release supports creating, modifying, deleting, binding, and unbinding resource control rules, but does not support querying Resource Control CPU utilization.</p>
     * <h3>Limits</h3>
     * <ul>
     * <li>This feature applies only to PolarDB for MySQL Cluster Edition clusters that support Resource Control. PolarDB for MySQL Standard Edition is not supported.</li>
     * <li>The cluster kernel parameter loose_enable_resource_control must be set to ON.<blockquote>
     * <p>Notice: This is the notice content.</notice></p>
     * </blockquote>
     * </li>
     * </ul>
     * 
     * @param request the request parameters of BindResourceControl  BindResourceControlRequest
     * @return BindResourceControlResponse
     */
    CompletableFuture<BindResourceControlResponse> bindResourceControl(BindResourceControlRequest request);

    /**
     * @param request the request parameters of CancelActiveOperationTasks  CancelActiveOperationTasksRequest
     * @return CancelActiveOperationTasksResponse
     */
    CompletableFuture<CancelActiveOperationTasksResponse> cancelActiveOperationTasks(CancelActiveOperationTasksRequest request);

    /**
     * @param request the request parameters of CancelCronJobPolicyServerless  CancelCronJobPolicyServerlessRequest
     * @return CancelCronJobPolicyServerlessResponse
     */
    CompletableFuture<CancelCronJobPolicyServerlessResponse> cancelCronJobPolicyServerless(CancelCronJobPolicyServerlessRequest request);

    /**
     * <b>description</b> :
     * <h2>Request description</h2>
     * <ul>
     * <li>The <code>PolarFsInstanceId</code> parameter is required. It specifies the Polarlakebase instance for the operation.</li>
     * <li>The <code>FilePathIds</code> parameter is required. It accepts a string containing the IDs of the file paths for which you want to delete quota rules. Ensure that each ID is valid and belongs to the specified Polarlakebase instance.</li>
     * <li>A single API call can delete quotas for multiple file paths. However, limit the number of paths in a single request to avoid performance issues.</li>
     * </ul>
     * 
     * @param request the request parameters of CancelPolarFsFileQuota  CancelPolarFsFileQuotaRequest
     * @return CancelPolarFsFileQuotaResponse
     */
    CompletableFuture<CancelPolarFsFileQuotaResponse> cancelPolarFsFileQuota(CancelPolarFsFileQuotaRequest request);

    /**
     * @param request the request parameters of CancelScheduleTasks  CancelScheduleTasksRequest
     * @return CancelScheduleTasksResponse
     */
    CompletableFuture<CancelScheduleTasksResponse> cancelScheduleTasks(CancelScheduleTasksRequest request);

    /**
     * @param request the request parameters of CheckAccountName  CheckAccountNameRequest
     * @return CheckAccountNameResponse
     */
    CompletableFuture<CheckAccountNameResponse> checkAccountName(CheckAccountNameRequest request);

    /**
     * @param request the request parameters of CheckAccountNameZonal  CheckAccountNameZonalRequest
     * @return CheckAccountNameZonalResponse
     */
    CompletableFuture<CheckAccountNameZonalResponse> checkAccountNameZonal(CheckAccountNameZonalRequest request);

    /**
     * @param request the request parameters of CheckConnectionString  CheckConnectionStringRequest
     * @return CheckConnectionStringResponse
     */
    CompletableFuture<CheckConnectionStringResponse> checkConnectionString(CheckConnectionStringRequest request);

    /**
     * @param request the request parameters of CheckDBName  CheckDBNameRequest
     * @return CheckDBNameResponse
     */
    CompletableFuture<CheckDBNameResponse> checkDBName(CheckDBNameRequest request);

    /**
     * @param request the request parameters of CheckDBNameZonal  CheckDBNameZonalRequest
     * @return CheckDBNameZonalResponse
     */
    CompletableFuture<CheckDBNameZonalResponse> checkDBNameZonal(CheckDBNameZonalRequest request);

    /**
     * @param request the request parameters of CheckKMSAuthorized  CheckKMSAuthorizedRequest
     * @return CheckKMSAuthorizedResponse
     */
    CompletableFuture<CheckKMSAuthorizedResponse> checkKMSAuthorized(CheckKMSAuthorizedRequest request);

    /**
     * <b>description</b> :
     * <h2>Request description</h2>
     * <p>This operation performs a pre-check before uploading a skill to a PolarClaw instance.</p>
     * 
     * @param request the request parameters of CheckPolarClawSkill  CheckPolarClawSkillRequest
     * @return CheckPolarClawSkillResponse
     */
    CompletableFuture<CheckPolarClawSkillResponse> checkPolarClawSkill(CheckPolarClawSkillRequest request);

    /**
     * <b>description</b> :
     * <h2>Before you begin</h2>
     * <p>Before you call this operation, you must configure a quota for the target path specified by the Path parameter by using SetPolarFsFileQuota. Otherwise, the API returns a QuotaConsistencyCheck.Failed error.</p>
     * 
     * @param request the request parameters of CheckPolarFsQuotaConsistency  CheckPolarFsQuotaConsistencyRequest
     * @return CheckPolarFsQuotaConsistencyResponse
     */
    CompletableFuture<CheckPolarFsQuotaConsistencyResponse> checkPolarFsQuotaConsistency(CheckPolarFsQuotaConsistencyRequest request);

    /**
     * @param request the request parameters of CheckServiceLinkedRole  CheckServiceLinkedRoleRequest
     * @return CheckServiceLinkedRoleResponse
     */
    CompletableFuture<CheckServiceLinkedRoleResponse> checkServiceLinkedRole(CheckServiceLinkedRoleRequest request);

    /**
     * <b>description</b> :
     * <h2>Request description</h2>
     * <ul>
     * <li><code>PolarFsInstanceId</code> is required. It specifies the PolarDB instance for the operation.</li>
     * </ul>
     * 
     * @param request the request parameters of ClonePolarFsBasicSnapshot  ClonePolarFsBasicSnapshotRequest
     * @return ClonePolarFsBasicSnapshotResponse
     */
    CompletableFuture<ClonePolarFsBasicSnapshotResponse> clonePolarFsBasicSnapshot(ClonePolarFsBasicSnapshotRequest request);

    /**
     * <b>description</b> :
     * <p>Closes a PolarDB for AI task. Prerequisites: The category of the destination cluster must be Normal (SENormal is not supported), and the AI task must have been enabled by calling OpenAITask. Call DescribeAITaskStatus to confirm that Status is 1 before you close the task. For the paid DLNode path, you must first call CreateDBNodes and set DBNodeType to DLNode to create an AI node, and then call OpenAITask. For the free trial path, if a trial AI node is already available, you do not need to create an additional paid DLNode to close the task. However, you must still confirm that the task is enabled and its status is 1.</p>
     * <h2>Prerequisites</h2>
     * <p>Supplement the prerequisite workflow in the detailed description of CloseAITask (CreateDBNodes(DBNodeType=DLNode) → OpenAITask → CloseAITask). Explicitly state that the cluster must be of the Normal category and the AI task status must be Status=1 (which can be queried by calling DescribeAITaskStatus). Distinguish the applicability of this API between the free trial AI node path and the paid DLNode path.</p>
     * 
     * @param request the request parameters of CloseAITask  CloseAITaskRequest
     * @return CloseAITaskResponse
     */
    CompletableFuture<CloseAITaskResponse> closeAITask(CloseAITaskRequest request);

    /**
     * <b>description</b> :
     * <ul>
     * <li>Cancel the migration task before data migration.</li>
     * <li>Perform the migration task after data migration.<blockquote>
     * <p>Before you call this operation, ensure that a one-click upgrade task has been created for the cluster. You can call the <a href="https://help.aliyun.com/document_detail/98169.html">CreateDBCluster</a>Operation to create an upgrade task. Set the <strong>CreationOption</strong>Parameter to <strong>MigrationFromRDS</strong>. For more information, see <a href="https://help.aliyun.com/document_detail/121582.html">Create a PolarDB for MySQL cluster by using the Migration from RDS method</a>.</p>
     * </blockquote>
     * </li>
     * </ul>
     * 
     * @param request the request parameters of CloseDBClusterMigration  CloseDBClusterMigrationRequest
     * @return CloseDBClusterMigrationResponse
     */
    CompletableFuture<CloseDBClusterMigrationResponse> closeDBClusterMigration(CloseDBClusterMigrationRequest request);

    /**
     * @param request the request parameters of ContinueDBClusterMigration  ContinueDBClusterMigrationRequest
     * @return ContinueDBClusterMigrationResponse
     */
    CompletableFuture<ContinueDBClusterMigrationResponse> continueDBClusterMigration(ContinueDBClusterMigrationRequest request);

    /**
     * @param request the request parameters of CreateAIDBCluster  CreateAIDBClusterRequest
     * @return CreateAIDBClusterResponse
     */
    CompletableFuture<CreateAIDBClusterResponse> createAIDBCluster(CreateAIDBClusterRequest request);

    /**
     * @param request the request parameters of CreateAIDBClusterApiKey  CreateAIDBClusterApiKeyRequest
     * @return CreateAIDBClusterApiKeyResponse
     */
    CompletableFuture<CreateAIDBClusterApiKeyResponse> createAIDBClusterApiKey(CreateAIDBClusterApiKeyRequest request);

    /**
     * <b>description</b> :
     * <p>Before you call this operation, call CreateAIDBCluster to create a cluster with DBType set to polardb_ai, and then call EnableAIDBClusterDatasetService to enable the dataset service. Finally, call this operation to create a dataset.</p>
     * 
     * @param request the request parameters of CreateAIDBClusterDataset  CreateAIDBClusterDatasetRequest
     * @return CreateAIDBClusterDatasetResponse
     */
    CompletableFuture<CreateAIDBClusterDatasetResponse> createAIDBClusterDataset(CreateAIDBClusterDatasetRequest request);

    /**
     * @param request the request parameters of CreateAIDBClusterTask  CreateAIDBClusterTaskRequest
     * @return CreateAIDBClusterTaskResponse
     */
    CompletableFuture<CreateAIDBClusterTaskResponse> createAIDBClusterTask(CreateAIDBClusterTaskRequest request);

    /**
     * <b>description</b> :
     * <p>Creates a node for an AI cluster. This operation is applicable only to clusters whose AiNodeType is vnode or container. Clusters of the maas type are not supported. You can call the DescribeAIDBClusters operation to view the AiNodeType of the target cluster.</p>
     * 
     * @param request the request parameters of CreateAINodes  CreateAINodesRequest
     * @return CreateAINodesResponse
     */
    CompletableFuture<CreateAINodesResponse> createAINodes(CreateAINodesRequest request);

    /**
     * @param request the request parameters of CreateAccount  CreateAccountRequest
     * @return CreateAccountResponse
     */
    CompletableFuture<CreateAccountResponse> createAccount(CreateAccountRequest request);

    /**
     * @param request the request parameters of CreateAccountZonal  CreateAccountZonalRequest
     * @return CreateAccountZonalResponse
     */
    CompletableFuture<CreateAccountZonalResponse> createAccountZonal(CreateAccountZonalRequest request);

    /**
     * @param request the request parameters of CreateActivationCode  CreateActivationCodeRequest
     * @return CreateActivationCodeResponse
     */
    CompletableFuture<CreateActivationCodeResponse> createActivationCode(CreateActivationCodeRequest request);

    /**
     * @param request the request parameters of CreateAgenticDBBranch  CreateAgenticDBBranchRequest
     * @return CreateAgenticDBBranchResponse
     */
    CompletableFuture<CreateAgenticDBBranchResponse> createAgenticDBBranch(CreateAgenticDBBranchRequest request);

    /**
     * <b>description</b> :
     * <p>Before you begin: Call CreateDBCluster and specify AgenticDbType=dedicated and ServerlessType=AgileServerless to create an AgenticDB cluster and obtain the DBClusterId with the pagc- prefix. Then, call CreateAgenticDBTenant to create a tenant and obtain the TenantId. Finally, call this operation to create a project.</p>
     * 
     * @param request the request parameters of CreateAgenticDBProject  CreateAgenticDBProjectRequest
     * @return CreateAgenticDBProjectResponse
     */
    CompletableFuture<CreateAgenticDBProjectResponse> createAgenticDBProject(CreateAgenticDBProjectRequest request);

    /**
     * <b>description</b> :
     * <p>Creates an independent business tenant without creating an API key.
     * Before you begin: Call <a href="https://www.alibabacloud.com/help/en/polardb/api-polardb-2017-08-01-createdbcluster">CreateDBCluster</a> and set AgenticDbType to dedicated to create an AgenticDB cluster. Obtain the DBClusterId that starts with the pagc- prefix, and then use this ID to call this operation to create a tenant. The pc- prefix IDs of standard PolarDB clusters are not supported.</p>
     * 
     * @param request the request parameters of CreateAgenticDBTenant  CreateAgenticDBTenantRequest
     * @return CreateAgenticDBTenantResponse
     */
    CompletableFuture<CreateAgenticDBTenantResponse> createAgenticDBTenant(CreateAgenticDBTenantRequest request);

    /**
     * @param request the request parameters of CreateAgenticDBTenantApiKey  CreateAgenticDBTenantApiKeyRequest
     * @return CreateAgenticDBTenantApiKeyResponse
     */
    CompletableFuture<CreateAgenticDBTenantApiKeyResponse> createAgenticDBTenantApiKey(CreateAgenticDBTenantApiKeyRequest request);

    /**
     * @param request the request parameters of CreateApplication  CreateApplicationRequest
     * @return CreateApplicationResponse
     */
    CompletableFuture<CreateApplicationResponse> createApplication(CreateApplicationRequest request);

    /**
     * @param request the request parameters of CreateApplicationAgentRelation  CreateApplicationAgentRelationRequest
     * @return CreateApplicationAgentRelationResponse
     */
    CompletableFuture<CreateApplicationAgentRelationResponse> createApplicationAgentRelation(CreateApplicationAgentRelationRequest request);

    /**
     * @param request the request parameters of CreateApplicationBackup  CreateApplicationBackupRequest
     * @return CreateApplicationBackupResponse
     */
    CompletableFuture<CreateApplicationBackupResponse> createApplicationBackup(CreateApplicationBackupRequest request);

    /**
     * @param request the request parameters of CreateApplicationEndpointAddress  CreateApplicationEndpointAddressRequest
     * @return CreateApplicationEndpointAddressResponse
     */
    CompletableFuture<CreateApplicationEndpointAddressResponse> createApplicationEndpointAddress(CreateApplicationEndpointAddressRequest request);

    /**
     * @param request the request parameters of CreateApplicationPrompt  CreateApplicationPromptRequest
     * @return CreateApplicationPromptResponse
     */
    CompletableFuture<CreateApplicationPromptResponse> createApplicationPrompt(CreateApplicationPromptRequest request);

    /**
     * <b>description</b> :
     * <blockquote>
     * <ul>
     * <li>Each cluster can have up to three manually created backups at a time.</li>
     * <li>If the error message <code>Exceeding the daily backup times of this DB cluster</code> appears, it indicates that three manually created backups already exist in your cluster. <a href="https://help.aliyun.com/document_detail/98101.html">Delete a backup</a> before you call this operation.</li>
     * <li>After you call this operation, a backup task is created in the background. If the data volume is large, the task may take a long time to complete.</li>
     * </ul>
     * </blockquote>
     * 
     * @param request the request parameters of CreateBackup  CreateBackupRequest
     * @return CreateBackupResponse
     */
    CompletableFuture<CreateBackupResponse> createBackup(CreateBackupRequest request);

    /**
     * <b>description</b> :
     * <p>Prerequisites: Call CreateGwConsumerOrder first, providing GatewayId, PackageSpec, KeyCount, RegionId, and ExpireTime to obtain a CreditToken, and then call this operation to create consumers in batches. Before calling this operation, you must also obtain a valid ConsumerGroupId by calling DescribeConsumerGroups with GwClusterId and RegionId, and explicitly pass it in.</p>
     * 
     * @param request the request parameters of CreateBatchConsumer  CreateBatchConsumerRequest
     * @return CreateBatchConsumerResponse
     */
    CompletableFuture<CreateBatchConsumerResponse> createBatchConsumer(CreateBatchConsumerRequest request);

    /**
     * @param request the request parameters of CreateBatchTask  CreateBatchTaskRequest
     * @return CreateBatchTaskResponse
     */
    CompletableFuture<CreateBatchTaskResponse> createBatchTask(CreateBatchTaskRequest request);

    /**
     * @param request the request parameters of CreateBudgetPolicy  CreateBudgetPolicyRequest
     * @return CreateBudgetPolicyResponse
     */
    CompletableFuture<CreateBudgetPolicyResponse> createBudgetPolicy(CreateBudgetPolicyRequest request);

    /**
     * @param request the request parameters of CreateColdStorageInstance  CreateColdStorageInstanceRequest
     * @return CreateColdStorageInstanceResponse
     */
    CompletableFuture<CreateColdStorageInstanceResponse> createColdStorageInstance(CreateColdStorageInstanceRequest request);

    /**
     * @param request the request parameters of CreateConsumer  CreateConsumerRequest
     * @return CreateConsumerResponse
     */
    CompletableFuture<CreateConsumerResponse> createConsumer(CreateConsumerRequest request);

    /**
     * @param request the request parameters of CreateConsumerGroup  CreateConsumerGroupRequest
     * @return CreateConsumerGroupResponse
     */
    CompletableFuture<CreateConsumerGroupResponse> createConsumerGroup(CreateConsumerGroupRequest request);

    /**
     * @param request the request parameters of CreateCostRule  CreateCostRuleRequest
     * @return CreateCostRuleResponse
     */
    CompletableFuture<CreateCostRuleResponse> createCostRule(CreateCostRuleRequest request);

    /**
     * @param request the request parameters of CreateCronJobPolicyServerless  CreateCronJobPolicyServerlessRequest
     * @return CreateCronJobPolicyServerlessResponse
     */
    CompletableFuture<CreateCronJobPolicyServerlessResponse> createCronJobPolicyServerless(CreateCronJobPolicyServerlessRequest request);

    /**
     * <b>description</b> :
     * <p>A DBLink can connect two PolarDB for PostgreSQL (Compatible with Oracle) clusters, or connect a PolarDB for PostgreSQL (Compatible with Oracle) cluster to a self-managed PostgreSQL database on an ECS instance. You can use DBLink to query data across clusters.</p>
     * <blockquote>
     * <ul>
     * <li>You can create up to 10 DBLinks for a cluster.</li>
     * <li>A DBLink occupies one DBLink quota on both the source cluster and the destination cluster.</li>
     * <li>The source cluster and the destination cluster or destination ECS instance must be in the same region.</li>
     * </ul>
     * </blockquote>
     * 
     * @param request the request parameters of CreateDBCluster  CreateDBClusterRequest
     * @return CreateDBClusterResponse
     */
    CompletableFuture<CreateDBClusterResponse> createDBCluster(CreateDBClusterRequest request);

    /**
     * @param request the request parameters of CreateDBClusterEndpoint  CreateDBClusterEndpointRequest
     * @return CreateDBClusterEndpointResponse
     */
    CompletableFuture<CreateDBClusterEndpointResponse> createDBClusterEndpoint(CreateDBClusterEndpointRequest request);

    /**
     * <b>description</b> :
     * <p>Before you begin: This operation applies only to Edge Node Service (ENS) edge cloud clusters and is not applicable to standard PolarDB clusters. Currently, the CreateDBClusterZonal operation is unavailable. To create an edge cluster, apply through ENS or MyBase infrastructure, or call CreateDBCluster with CloudProvider set to ENS, and then call DescribeDBClustersZonal to obtain the edge cluster ID. Operation description: Prerequisites for edge cloud clusters: This API applies only to ENS edge cloud clusters and is not applicable to standard PolarDB clusters. It provides an overview of edge clouds, activation methods, and instructions on how to obtain the edge cluster ID, noting that the CreateDBClusterZonal API is currently unavailable and clusters must be created through alternative methods.</p>
     * 
     * @param request the request parameters of CreateDBClusterEndpointZonal  CreateDBClusterEndpointZonalRequest
     * @return CreateDBClusterEndpointZonalResponse
     */
    CompletableFuture<CreateDBClusterEndpointZonalResponse> createDBClusterEndpointZonal(CreateDBClusterEndpointZonalRequest request);

    /**
     * <b>description</b> :
     * <blockquote>
     * <p>You can create a public endpoint for the primary endpoint, the default cluster endpoint, or a custom cluster endpoint of a PolarDB cluster.</p>
     * </blockquote>
     * 
     * @param request the request parameters of CreateDBEndpointAddress  CreateDBEndpointAddressRequest
     * @return CreateDBEndpointAddressResponse
     */
    CompletableFuture<CreateDBEndpointAddressResponse> createDBEndpointAddress(CreateDBEndpointAddressRequest request);

    /**
     * <b>description</b> :
     * <p>A DBLink can connect two PolarDB for PostgreSQL (Compatible with Oracle) clusters, or connect a PolarDB for PostgreSQL (Compatible with Oracle) cluster and a self-managed PostgreSQL database on an ECS instance. You can use a DBLink to query data across clusters.</p>
     * <blockquote>
     * <ul>
     * <li>You can create up to 10 DBLinks for a cluster.</li>
     * <li>Both the source and destination clusters of a DBLink consume one DBLink quota.</li>
     * <li>The source cluster and the destination cluster or destination ECS instance must be in the same region.</li>
     * </ul>
     * </blockquote>
     * 
     * @param request the request parameters of CreateDBLink  CreateDBLinkRequest
     * @return CreateDBLinkResponse
     */
    CompletableFuture<CreateDBLinkResponse> createDBLink(CreateDBLinkRequest request);

    /**
     * @param request the request parameters of CreateDBNodes  CreateDBNodesRequest
     * @return CreateDBNodesResponse
     */
    CompletableFuture<CreateDBNodesResponse> createDBNodes(CreateDBNodesRequest request);

    /**
     * @param request the request parameters of CreateDataProcessJob  CreateDataProcessJobRequest
     * @return CreateDataProcessJobResponse
     */
    CompletableFuture<CreateDataProcessJobResponse> createDataProcessJob(CreateDataProcessJobRequest request);

    /**
     * @param request the request parameters of CreateDataProcessJobTemplate  CreateDataProcessJobTemplateRequest
     * @return CreateDataProcessJobTemplateResponse
     */
    CompletableFuture<CreateDataProcessJobTemplateResponse> createDataProcessJobTemplate(CreateDataProcessJobTemplateRequest request);

    /**
     * <b>description</b> :
     * <p>The cluster must meet the following conditions. Otherwise, the creation fails:</p>
     * <ul>
     * <li>The cluster is in the running state.</li>
     * <li>The lock mode of the cluster is normal.</li>
     * </ul>
     * 
     * @param request the request parameters of CreateDatabase  CreateDatabaseRequest
     * @return CreateDatabaseResponse
     */
    CompletableFuture<CreateDatabaseResponse> createDatabase(CreateDatabaseRequest request);

    /**
     * <b>description</b> :
     * <p>Prerequisites: DBClusterId must be the ID of a PolarDB on ENS cluster. You can call DescribeDBClustersZonal to query edge clusters in ENS-specific regions, or create an edge cluster by specifying CloudProvider=ENS in the CreateDBCluster operation, and then call CreateDatabaseZonal.</p>
     * <h2>Before you begin</h2>
     * <p>Append the complete dependency chain description for ENS cluster creation to the detailed_description of the CreateDatabaseZonal API. Specify that you must first create a VPC and a vSwitch in an edge region by using ENS product APIs, then create an ENS cluster, and finally call CreateDatabaseZonal.</p>
     * 
     * @param request the request parameters of CreateDatabaseZonal  CreateDatabaseZonalRequest
     * @return CreateDatabaseZonalResponse
     */
    CompletableFuture<CreateDatabaseZonalResponse> createDatabaseZonal(CreateDatabaseZonalRequest request);

    /**
     * @param request the request parameters of CreateExtensions  CreateExtensionsRequest
     * @return CreateExtensionsResponse
     */
    CompletableFuture<CreateExtensionsResponse> createExtensions(CreateExtensionsRequest request);

    /**
     * @param request the request parameters of CreateGateway  CreateGatewayRequest
     * @return CreateGatewayResponse
     */
    CompletableFuture<CreateGatewayResponse> createGateway(CreateGatewayRequest request);

    /**
     * <b>description</b> :
     * <blockquote>
     * <p>This API operation creates a Polarlakebase global database network (GDN). Note that this operation is different from creating a global database network for a PolarDB cluster by calling CreateGlobalDatabaseNetwork.</p>
     * </blockquote>
     * <h2>Before you begin</h2>
     * <p>Prerequisites: You must first create a Polarlakebase instance by calling CreatePolarFs, or query an existing instance by calling DescribePolarFs, and use the returned instance ID as the SourceId or DestinationId.</p>
     * 
     * @param request the request parameters of CreateGlobalDataNetwork  CreateGlobalDataNetworkRequest
     * @return CreateGlobalDataNetworkResponse
     */
    CompletableFuture<CreateGlobalDataNetworkResponse> createGlobalDataNetwork(CreateGlobalDataNetworkRequest request);

    /**
     * <b>description</b> :
     * <blockquote>
     * <p>A cluster can belong to only one GDN.</p>
     * </blockquote>
     * 
     * @param request the request parameters of CreateGlobalDatabaseNetwork  CreateGlobalDatabaseNetworkRequest
     * @return CreateGlobalDatabaseNetworkResponse
     */
    CompletableFuture<CreateGlobalDatabaseNetworkResponse> createGlobalDatabaseNetwork(CreateGlobalDatabaseNetworkRequest request);

    /**
     * @param request the request parameters of CreateGlobalSecurityIPGroup  CreateGlobalSecurityIPGroupRequest
     * @return CreateGlobalSecurityIPGroupResponse
     */
    CompletableFuture<CreateGlobalSecurityIPGroupResponse> createGlobalSecurityIPGroup(CreateGlobalSecurityIPGroupRequest request);

    /**
     * @param request the request parameters of CreateGwConsumerOrder  CreateGwConsumerOrderRequest
     * @return CreateGwConsumerOrderResponse
     */
    CompletableFuture<CreateGwConsumerOrderResponse> createGwConsumerOrder(CreateGwConsumerOrderRequest request);

    /**
     * @param request the request parameters of CreateInspectionTask  CreateInspectionTaskRequest
     * @return CreateInspectionTaskResponse
     */
    CompletableFuture<CreateInspectionTaskResponse> createInspectionTask(CreateInspectionTaskRequest request);

    /**
     * @param request the request parameters of CreateKBSyncLink  CreateKBSyncLinkRequest
     * @return CreateKBSyncLinkResponse
     */
    CompletableFuture<CreateKBSyncLinkResponse> createKBSyncLink(CreateKBSyncLinkRequest request);

    /**
     * @param request the request parameters of CreateKnowledgeBase  CreateKnowledgeBaseRequest
     * @return CreateKnowledgeBaseResponse
     */
    CompletableFuture<CreateKnowledgeBaseResponse> createKnowledgeBase(CreateKnowledgeBaseRequest request);

    /**
     * <b>description</b> :
     * <p>Prerequisites: You must activate the PrivateLink service in your current account before calling this operation. If the service is not activated, the operation returns the PrivateLinkService.NotOpen (400) error. You can check the activation status of the service in the PrivateLink console. Before creating a knowledge space, you must also prepare a VpcId, VSwitchId, SecurityGroupId, and OSSBucket. You can query VPCs and vSwitches by calling the DescribeVpcs and DescribeVSwitches operations of VPC, query security groups by calling the DescribeSecurityGroups operation of ECS, and query buckets by calling the ListBuckets operation of OSS. If the resources do not exist, create them in the corresponding services first.</p>
     * 
     * @param request the request parameters of CreateKnowledgeSpace  CreateKnowledgeSpaceRequest
     * @return CreateKnowledgeSpaceResponse
     */
    CompletableFuture<CreateKnowledgeSpaceResponse> createKnowledgeSpace(CreateKnowledgeSpaceRequest request);

    /**
     * @param request the request parameters of CreateLakebaseMountParameterGroup  CreateLakebaseMountParameterGroupRequest
     * @return CreateLakebaseMountParameterGroupResponse
     */
    CompletableFuture<CreateLakebaseMountParameterGroupResponse> createLakebaseMountParameterGroup(CreateLakebaseMountParameterGroupRequest request);

    /**
     * @param request the request parameters of CreateLakebaseS3Account  CreateLakebaseS3AccountRequest
     * @return CreateLakebaseS3AccountResponse
     */
    CompletableFuture<CreateLakebaseS3AccountResponse> createLakebaseS3Account(CreateLakebaseS3AccountRequest request);

    /**
     * @param request the request parameters of CreateModelApi  CreateModelApiRequest
     * @return CreateModelApiResponse
     */
    CompletableFuture<CreateModelApiResponse> createModelApi(CreateModelApiRequest request);

    /**
     * @param request the request parameters of CreateModelService  CreateModelServiceRequest
     * @return CreateModelServiceResponse
     */
    CompletableFuture<CreateModelServiceResponse> createModelService(CreateModelServiceRequest request);

    /**
     * @param request the request parameters of CreateNetworkChannel  CreateNetworkChannelRequest
     * @return CreateNetworkChannelResponse
     */
    CompletableFuture<CreateNetworkChannelResponse> createNetworkChannel(CreateNetworkChannelRequest request);

    /**
     * @param request the request parameters of CreateOrGetVirtualLicenseOrder  CreateOrGetVirtualLicenseOrderRequest
     * @return CreateOrGetVirtualLicenseOrderResponse
     */
    CompletableFuture<CreateOrGetVirtualLicenseOrderResponse> createOrGetVirtualLicenseOrder(CreateOrGetVirtualLicenseOrderRequest request);

    /**
     * <b>description</b> :
     * <p>Parameter templates allow you to manage cluster parameters in batches. You can use this feature to quickly apply parameter templates to PolarDB clusters. For more information, see <a href="https://help.aliyun.com/document_detail/207009.html">Use parameter templates</a>.</p>
     * <blockquote>
     * <p>This feature is available only for PolarDB for MySQL clusters.</p>
     * </blockquote>
     * 
     * @param request the request parameters of CreateParameterGroup  CreateParameterGroupRequest
     * @return CreateParameterGroupResponse
     */
    CompletableFuture<CreateParameterGroupResponse> createParameterGroup(CreateParameterGroupRequest request);

    /**
     * <b>description</b> :
     * <h2>Request description</h2>
     * <p>You can use this API to create a PolarClaw agent and optionally configure its <code>Emoji</code> and <code>Avatar</code>.</p>
     * 
     * @param request the request parameters of CreatePolarClawAgent  CreatePolarClawAgentRequest
     * @return CreatePolarClawAgentResponse
     */
    CompletableFuture<CreatePolarClawAgentResponse> createPolarClawAgent(CreatePolarClawAgentRequest request);

    /**
     * <b>description</b> :
     * <h2>Request description.</h2>
     * 
     * @param request the request parameters of CreatePolarClawChannel  CreatePolarClawChannelRequest
     * @return CreatePolarClawChannelResponse
     */
    CompletableFuture<CreatePolarClawChannelResponse> createPolarClawChannel(CreatePolarClawChannelRequest request);

    /**
     * <b>description</b> :
     * <h2>Request description</h2>
     * <p>This API allows you to define and create a new scheduled task (cron job). The task is triggered periodically based on a given schedule and carries specific messages or instructions. It supports advanced options such as customizing the execution frequency, time zone settings, and alert mechanisms for failures. In addition, you can configure detailed information such as the message content, destination channel, and recipients.</p>
     * 
     * @param request the request parameters of CreatePolarClawCronJob  CreatePolarClawCronJobRequest
     * @return CreatePolarClawCronJobResponse
     */
    CompletableFuture<CreatePolarClawCronJobResponse> createPolarClawCronJob(CreatePolarClawCronJobRequest request);

    /**
     * <b>description</b> :
     * <h2>Before you begin</h2>
     * <ul>
     * <li>A PolarClaw application is created: The skill will be uploaded to this application. You can call the DescribeApplications operation and set ApplicationTypes to polardb_polarclaw to query the application list and obtain the application ID.</li>
     * <li>The skill files are stored in an OSS bucket: The OSS bucket must exist and be in the same region as the application. You can specify the region of the bucket by using BucketRegionId.</li>
     * <li>OSSPrefix is the object prefix of the skill files in the bucket.</li>
     * </ul>
     * 
     * @param request the request parameters of CreatePolarClawSkill  CreatePolarClawSkillRequest
     * @return CreatePolarClawSkillResponse
     */
    CompletableFuture<CreatePolarClawSkillResponse> createPolarClawSkill(CreatePolarClawSkillRequest request);

    /**
     * @param request the request parameters of CreatePolarClawSkillTemplate  CreatePolarClawSkillTemplateRequest
     * @return CreatePolarClawSkillTemplateResponse
     */
    CompletableFuture<CreatePolarClawSkillTemplateResponse> createPolarClawSkillTemplate(CreatePolarClawSkillTemplateRequest request);

    /**
     * @param request the request parameters of CreatePolarFs  CreatePolarFsRequest
     * @return CreatePolarFsResponse
     */
    CompletableFuture<CreatePolarFsResponse> createPolarFs(CreatePolarFsRequest request);

    /**
     * <b>description</b> :
     * <h2>Request description</h2>
     * <ul>
     * <li><strong>Path</strong>: The absolute path of the folder to create.</li>
     * <li><strong>Recursive</strong>: Specifies whether to use recursion to create parent folders. Default value: <code>false</code>.</li>
     * <li>This operation supports creating single-level or multi-level folder structures in a specified PolarFS instance.</li>
     * <li>If the <code>Recursive</code> Settings are <code>true</code>, the automatic creation of all non-existent parent folders is enabled.</li>
     * <li>Ensure that you have sufficient permissions when creating a folder.</li>
     * </ul>
     * 
     * @param request the request parameters of CreatePolarFsObject  CreatePolarFsObjectRequest
     * @return CreatePolarFsObjectResponse
     */
    CompletableFuture<CreatePolarFsObjectResponse> createPolarFsObject(CreatePolarFsObjectRequest request);

    /**
     * @param request the request parameters of CreateRateLimitPolicy  CreateRateLimitPolicyRequest
     * @return CreateRateLimitPolicyResponse
     */
    CompletableFuture<CreateRateLimitPolicyResponse> createRateLimitPolicy(CreateRateLimitPolicyRequest request);

    /**
     * <b>description</b> :
     * <p>Resource Control limits the CPU resources available to specified users, databases, queries, or connections in a PolarDB for MySQL cluster. This release supports creating, modifying, deleting, binding, and unbinding resource control rules, but does not support querying Resource Control CPU utilization.</p>
     * <h3>Limits</h3>
     * <ul>
     * <li>This feature applies only to PolarDB for MySQL Cluster Edition clusters that support Resource Control. PolarDB for MySQL Standard Edition is not supported.</li>
     * <li>The cluster kernel parameter loose_enable_resource_control must be set to ON.</li>
     * <li>MaxCpu and CpuCount are two mutually exclusive CPU quota modes.</li>
     * <li>The maximum value of CpuCount is determined by the resource_control_cpu_count_limit kernel parameter of the target cluster.<blockquote>
     * <p>Notice: This is a notice.</notice></p>
     * </blockquote>
     * </li>
     * </ul>
     * 
     * @param request the request parameters of CreateResourceControl  CreateResourceControlRequest
     * @return CreateResourceControlResponse
     */
    CompletableFuture<CreateResourceControlResponse> createResourceControl(CreateResourceControlRequest request);

    /**
     * @param request the request parameters of CreateServiceLinkedRole  CreateServiceLinkedRoleRequest
     * @return CreateServiceLinkedRoleResponse
     */
    CompletableFuture<CreateServiceLinkedRoleResponse> createServiceLinkedRole(CreateServiceLinkedRoleRequest request);

    /**
     * @param request the request parameters of CreateStoragePlan  CreateStoragePlanRequest
     * @return CreateStoragePlanResponse
     */
    CompletableFuture<CreateStoragePlanResponse> createStoragePlan(CreateStoragePlanRequest request);

    /**
     * @param request the request parameters of DeleteAIDBCluster  DeleteAIDBClusterRequest
     * @return DeleteAIDBClusterResponse
     */
    CompletableFuture<DeleteAIDBClusterResponse> deleteAIDBCluster(DeleteAIDBClusterRequest request);

    /**
     * @param request the request parameters of DeleteAIDBClusterApiKey  DeleteAIDBClusterApiKeyRequest
     * @return DeleteAIDBClusterApiKeyResponse
     */
    CompletableFuture<DeleteAIDBClusterApiKeyResponse> deleteAIDBClusterApiKey(DeleteAIDBClusterApiKeyRequest request);

    /**
     * @param request the request parameters of DeleteAIDBClusterCustomModel  DeleteAIDBClusterCustomModelRequest
     * @return DeleteAIDBClusterCustomModelResponse
     */
    CompletableFuture<DeleteAIDBClusterCustomModelResponse> deleteAIDBClusterCustomModel(DeleteAIDBClusterCustomModelRequest request);

    /**
     * @param request the request parameters of DeleteAIDBClusterDataset  DeleteAIDBClusterDatasetRequest
     * @return DeleteAIDBClusterDatasetResponse
     */
    CompletableFuture<DeleteAIDBClusterDatasetResponse> deleteAIDBClusterDataset(DeleteAIDBClusterDatasetRequest request);

    /**
     * @param request the request parameters of DeleteAIDBClusterTask  DeleteAIDBClusterTaskRequest
     * @return DeleteAIDBClusterTaskResponse
     */
    CompletableFuture<DeleteAIDBClusterTaskResponse> deleteAIDBClusterTask(DeleteAIDBClusterTaskRequest request);

    /**
     * @param request the request parameters of DeleteAINodes  DeleteAINodesRequest
     * @return DeleteAINodesResponse
     */
    CompletableFuture<DeleteAINodesResponse> deleteAINodes(DeleteAINodesRequest request);

    /**
     * <b>description</b> :
     * <blockquote>
     * <p>The cluster must be in the running state for this operation to succeed.</p>
     * </blockquote>
     * 
     * @param request the request parameters of DeleteAccount  DeleteAccountRequest
     * @return DeleteAccountResponse
     */
    CompletableFuture<DeleteAccountResponse> deleteAccount(DeleteAccountRequest request);

    /**
     * <b>description</b> :
     * <p>Before you begin, call DescribeEdgeCloudRegion to query available edge zones and the CentralControlRegionId. Prepare a VPC and a vSwitch in the central control zone. Call CreateDBCluster and set CloudProvider to ENS, EnsRegionId, VPCId, and VSwitchId to create an edge cluster. Then, call CreateAccountZonal to create an account. After you complete these steps, call this operation by using the edge cluster ID and the account name.</p>
     * 
     * @param request the request parameters of DeleteAccountZonal  DeleteAccountZonalRequest
     * @return DeleteAccountZonalResponse
     */
    CompletableFuture<DeleteAccountZonalResponse> deleteAccountZonal(DeleteAccountZonalRequest request);

    /**
     * <b>description</b> :
     * <p>Before you begin: Call CreateDBCluster and set AgenticDbType to dedicated to create an AgenticDB cluster and obtain the DBClusterId with the pagc- prefix. Call CreateAgenticDBTenant to create a tenant. Call CreateAgenticDBProject to create a project and obtain the TenantId and ProjectId. Call CreateAgenticDBBranch to create a branch and obtain the BranchId. Finally, call this operation to delete the branch.</p>
     * 
     * @param request the request parameters of DeleteAgenticDBBranch  DeleteAgenticDBBranchRequest
     * @return DeleteAgenticDBBranchResponse
     */
    CompletableFuture<DeleteAgenticDBBranchResponse> deleteAgenticDBBranch(DeleteAgenticDBBranchRequest request);

    /**
     * @param request the request parameters of DeleteAgenticDBComputeCluster  DeleteAgenticDBComputeClusterRequest
     * @return DeleteAgenticDBComputeClusterResponse
     */
    CompletableFuture<DeleteAgenticDBComputeClusterResponse> deleteAgenticDBComputeCluster(DeleteAgenticDBComputeClusterRequest request);

    /**
     * <b>description</b> :
     * <p>Prerequisites: First, call CreateDBCluster and specify AgenticDbType=dedicated to create an AgenticDB cluster with the pagc- prefix. Then, call CreateAgenticDBTenant to create a tenant and obtain the TenantId. Next, call CreateAgenticDBProject to create a project and obtain the ProjectId. Finally, call this operation to delete the project.</p>
     * <h2>Prerequisites</h2>
     * <p>Complete prerequisite instructions, including how to create an AgenticDB cluster by using CreateDBCluster (AgenticDbType=dedicated), how to obtain a valid TenantId and ProjectId, and the dependencies among resources.</p>
     * 
     * @param request the request parameters of DeleteAgenticDBProject  DeleteAgenticDBProjectRequest
     * @return DeleteAgenticDBProjectResponse
     */
    CompletableFuture<DeleteAgenticDBProjectResponse> deleteAgenticDBProject(DeleteAgenticDBProjectRequest request);

    /**
     * <b>description</b> :
     * <p>You can delete only a tenant whose projects and branches have been completely cleaned up. After the tenant is deleted, all its API keys become invalid. This operation does not automatically clean up projects, branches, or storage.</p>
     * 
     * @param request the request parameters of DeleteAgenticDBTenant  DeleteAgenticDBTenantRequest
     * @return DeleteAgenticDBTenantResponse
     */
    CompletableFuture<DeleteAgenticDBTenantResponse> deleteAgenticDBTenant(DeleteAgenticDBTenantRequest request);

    /**
     * @param request the request parameters of DeleteAgenticDBTenantApiKey  DeleteAgenticDBTenantApiKeyRequest
     * @return DeleteAgenticDBTenantApiKeyResponse
     */
    CompletableFuture<DeleteAgenticDBTenantApiKeyResponse> deleteAgenticDBTenantApiKey(DeleteAgenticDBTenantApiKeyRequest request);

    /**
     * <b>description</b> :
     * <h2>Request description</h2>
     * <ul>
     * <li>This operation deletes an existing PolarDB application without affecting the associated PolarDB instance.</li>
     * <li>The deletion is irreversible. Proceed with caution.</li>
     * <li>Before you perform the deletion, make sure that all important data is backed up.</li>
     * </ul>
     * <h2>Before you begin</h2>
     * <p>The associated database cluster must be in the Running state. You can call DescribeDBClusterAttribute to check the DBClusterStatus field and confirm the cluster status before you delete the application. Note: The associated database cluster must be in the Running state. You can query the DBClusterStatus field by calling DescribeDBClusterAttribute to confirm the status.</p>
     * 
     * @param request the request parameters of DeleteApplication  DeleteApplicationRequest
     * @return DeleteApplicationResponse
     */
    CompletableFuture<DeleteApplicationResponse> deleteApplication(DeleteApplicationRequest request);

    /**
     * @param request the request parameters of DeleteApplicationEndpointAddress  DeleteApplicationEndpointAddressRequest
     * @return DeleteApplicationEndpointAddressResponse
     */
    CompletableFuture<DeleteApplicationEndpointAddressResponse> deleteApplicationEndpointAddress(DeleteApplicationEndpointAddressRequest request);

    /**
     * <b>description</b> :
     * <p>Prerequisites: First, place an order on the buy page or call CreateApplication with MemApplicationSpec to create an application with mem0 capabilities enabled. Then, call CreateApplicationPrompt to create a prompt and obtain the PromptId. Finally, call this operation. If CreateApplication does not currently support the automated creation of this type of application, complete the prerequisite application on the buy page.</p>
     * 
     * @param request the request parameters of DeleteApplicationPrompt  DeleteApplicationPromptRequest
     * @return DeleteApplicationPromptResponse
     */
    CompletableFuture<DeleteApplicationPromptResponse> deleteApplicationPrompt(DeleteApplicationPromptRequest request);

    /**
     * <b>description</b> :
     * <p>Before you call this operation, make sure that the cluster meets the following requirements:</p>
     * <ul>
     * <li>The cluster is in the Running state.</li>
     * <li>The backup sets are in the Success state.<blockquote>
     * <ul>
     * <li>You can call the <a href="https://help.aliyun.com/document_detail/98102.html">DescribeBackups</a> operation to query the status of backup sets.</li>
     * <li>After you delete the backup set file, the storage space that is occupied by the file is released. The released storage space is smaller than the size of the file because your snapshots share some data blocks</li>
     * </ul>
     * </blockquote>
     * </li>
     * </ul>
     * 
     * @param request the request parameters of DeleteBackup  DeleteBackupRequest
     * @return DeleteBackupResponse
     */
    CompletableFuture<DeleteBackupResponse> deleteBackup(DeleteBackupRequest request);

    /**
     * @param request the request parameters of DeleteBudgetPolicy  DeleteBudgetPolicyRequest
     * @return DeleteBudgetPolicyResponse
     */
    CompletableFuture<DeleteBudgetPolicyResponse> deleteBudgetPolicy(DeleteBudgetPolicyRequest request);

    /**
     * @param request the request parameters of DeleteConsumer  DeleteConsumerRequest
     * @return DeleteConsumerResponse
     */
    CompletableFuture<DeleteConsumerResponse> deleteConsumer(DeleteConsumerRequest request);

    /**
     * @param request the request parameters of DeleteConsumerGroup  DeleteConsumerGroupRequest
     * @return DeleteConsumerGroupResponse
     */
    CompletableFuture<DeleteConsumerGroupResponse> deleteConsumerGroup(DeleteConsumerGroupRequest request);

    /**
     * @param request the request parameters of DeleteCostRule  DeleteCostRuleRequest
     * @return DeleteCostRuleResponse
     */
    CompletableFuture<DeleteCostRuleResponse> deleteCostRule(DeleteCostRuleRequest request);

    /**
     * @param request the request parameters of DeleteDBCluster  DeleteDBClusterRequest
     * @return DeleteDBClusterResponse
     */
    CompletableFuture<DeleteDBClusterResponse> deleteDBCluster(DeleteDBClusterRequest request);

    /**
     * @param request the request parameters of DeleteDBClusterEndpoint  DeleteDBClusterEndpointRequest
     * @return DeleteDBClusterEndpointResponse
     */
    CompletableFuture<DeleteDBClusterEndpointResponse> deleteDBClusterEndpoint(DeleteDBClusterEndpointRequest request);

    /**
     * @param request the request parameters of DeleteDBClusterEndpointZonal  DeleteDBClusterEndpointZonalRequest
     * @return DeleteDBClusterEndpointZonalResponse
     */
    CompletableFuture<DeleteDBClusterEndpointZonalResponse> deleteDBClusterEndpointZonal(DeleteDBClusterEndpointZonalRequest request);

    /**
     * <b>description</b> :
     * <blockquote>
     * <ul>
     * <li>You can delete the public or classic network connectivity addresses of the primary endpoint, default cluster endpoint, and custom cluster endpoints of a PolarDB cluster. </li>
     * <li>Classic network connectivity addresses are supported only on the Alibaba Cloud China site. The Alibaba Cloud International site does not support classic network connectivity addresses. Therefore, you do not need to delete classic network connectivity addresses on the International site.</li>
     * </ul>
     * </blockquote>
     * <h2>Before you begin</h2>
     * <p>After you invoke the CreateDBEndpointAddress operation, wait for about 30 to 60 seconds for the endpoint to enter the ready state before you execute the deletion. Invoke the DescribeDBClusterEndpoints operation every 10 seconds to check the endpoint status. After you confirm that the endpoint is ready, invoke the DeleteDBEndpointAddress operation.</p>
     * 
     * @param request the request parameters of DeleteDBEndpointAddress  DeleteDBEndpointAddressRequest
     * @return DeleteDBEndpointAddressResponse
     */
    CompletableFuture<DeleteDBEndpointAddressResponse> deleteDBEndpointAddress(DeleteDBEndpointAddressRequest request);

    /**
     * <b>description</b> :
     * <p>Database links are supported only in PolarDB for PostgreSQL (Compatible with Oracle) clusters, specifically Oracle syntax-compatible 2.0 clusters created by calling the CreateDBCluster operation with DBType set to Oracle and DBVersion set to 14. Other engine specifications such as MySQL, standard PostgreSQL, and PolarDB Oracle SENormal are not supported. Usage notes: Database links are supported only in PolarDB for PostgreSQL (Compatible with Oracle) clusters, which correspond to Oracle syntax-compatible 2.0 clusters created by calling the CreateDBCluster operation with DBType set to Oracle and DBVersion set to 14. Other engine specifications such as MySQL, PostgreSQL, and PolarDB Oracle SENormal are not supported.</p>
     * 
     * @param request the request parameters of DeleteDBLink  DeleteDBLinkRequest
     * @return DeleteDBLinkResponse
     */
    CompletableFuture<DeleteDBLinkResponse> deleteDBLink(DeleteDBLinkRequest request);

    /**
     * <b>description</b> :
     * <p>Deletes a read-only node from a PolarDB cluster. Before you call this operation, the cluster must be in the Running state. You can call the DescribeDBClusters operation to query the DBClusterStatus parameter and check the cluster state. If the cluster is in a transitional state such as DBNodeCreating or DBNodeDeleting, wait until the cluster returns to the Running state before you call this operation.</p>
     * 
     * @param request the request parameters of DeleteDBNodes  DeleteDBNodesRequest
     * @return DeleteDBNodesResponse
     */
    CompletableFuture<DeleteDBNodesResponse> deleteDBNodes(DeleteDBNodesRequest request);

    /**
     * @param request the request parameters of DeleteDataProcessJobTemplate  DeleteDataProcessJobTemplateRequest
     * @return DeleteDataProcessJobTemplateResponse
     */
    CompletableFuture<DeleteDataProcessJobTemplateResponse> deleteDataProcessJobTemplate(DeleteDataProcessJobTemplateRequest request);

    /**
     * <b>description</b> :
     * <blockquote>
     * <ul>
     * <li>The cluster must be in the Running state and its lock mode must be Normal. Otherwise, the target database cannot be deleted.</li>
     * <li>The database deletion is performed asynchronously. If the database is large, the deletion may take a long time. A successful response only indicates that the deletion request was submitted. To check whether the database is deleted, query the cluster to verify whether the database still exists.</li>
     * </ul>
     * </blockquote>
     * 
     * @param request the request parameters of DeleteDatabase  DeleteDatabaseRequest
     * @return DeleteDatabaseResponse
     */
    CompletableFuture<DeleteDatabaseResponse> deleteDatabase(DeleteDatabaseRequest request);

    /**
     * @param request the request parameters of DeleteDatabaseZonal  DeleteDatabaseZonalRequest
     * @return DeleteDatabaseZonalResponse
     */
    CompletableFuture<DeleteDatabaseZonalResponse> deleteDatabaseZonal(DeleteDatabaseZonalRequest request);

    /**
     * @param request the request parameters of DeleteEncryptionDBRolePrivilege  DeleteEncryptionDBRolePrivilegeRequest
     * @return DeleteEncryptionDBRolePrivilegeResponse
     */
    CompletableFuture<DeleteEncryptionDBRolePrivilegeResponse> deleteEncryptionDBRolePrivilege(DeleteEncryptionDBRolePrivilegeRequest request);

    /**
     * @param request the request parameters of DeleteExtensions  DeleteExtensionsRequest
     * @return DeleteExtensionsResponse
     */
    CompletableFuture<DeleteExtensionsResponse> deleteExtensions(DeleteExtensionsRequest request);

    /**
     * @param request the request parameters of DeleteFirewallRules  DeleteFirewallRulesRequest
     * @return DeleteFirewallRulesResponse
     */
    CompletableFuture<DeleteFirewallRulesResponse> deleteFirewallRules(DeleteFirewallRulesRequest request);

    /**
     * @param request the request parameters of DeleteGateway  DeleteGatewayRequest
     * @return DeleteGatewayResponse
     */
    CompletableFuture<DeleteGatewayResponse> deleteGateway(DeleteGatewayRequest request);

    /**
     * <b>description</b> :
     * <blockquote>
     * <p>This API deletes the Global Data Network (GDN) for PolarFS. Do not confuse it with the DeleteGlobalDatabaseNetwork API, which applies to PolarDB clusters.</p>
     * </blockquote>
     * 
     * @param request the request parameters of DeleteGlobalDataNetwork  DeleteGlobalDataNetworkRequest
     * @return DeleteGlobalDataNetworkResponse
     */
    CompletableFuture<DeleteGlobalDataNetworkResponse> deleteGlobalDataNetwork(DeleteGlobalDataNetworkRequest request);

    /**
     * <b>description</b> :
     * <blockquote>
     * <p>You can delete a GDN only when it contains a single primary cluster.</p>
     * </blockquote>
     * <h2>Before you begin</h2>
     * <p>Prerequisites for the GDN status: The GDN must be in the active state before you delete it. You can check the GDNStatus field by calling the DescribeGlobalDatabaseNetwork operation to confirm the status. It typically takes a few minutes for the GDN to reach the active state after it is created.</p>
     * 
     * @param request the request parameters of DeleteGlobalDatabaseNetwork  DeleteGlobalDatabaseNetworkRequest
     * @return DeleteGlobalDatabaseNetworkResponse
     */
    CompletableFuture<DeleteGlobalDatabaseNetworkResponse> deleteGlobalDatabaseNetwork(DeleteGlobalDatabaseNetworkRequest request);

    /**
     * @param request the request parameters of DeleteGlobalSecurityIPGroup  DeleteGlobalSecurityIPGroupRequest
     * @return DeleteGlobalSecurityIPGroupResponse
     */
    CompletableFuture<DeleteGlobalSecurityIPGroupResponse> deleteGlobalSecurityIPGroup(DeleteGlobalSecurityIPGroupRequest request);

    /**
     * @param request the request parameters of DeleteKBSyncLink  DeleteKBSyncLinkRequest
     * @return DeleteKBSyncLinkResponse
     */
    CompletableFuture<DeleteKBSyncLinkResponse> deleteKBSyncLink(DeleteKBSyncLinkRequest request);

    /**
     * @param request the request parameters of DeleteKnowledgeBase  DeleteKnowledgeBaseRequest
     * @return DeleteKnowledgeBaseResponse
     */
    CompletableFuture<DeleteKnowledgeBaseResponse> deleteKnowledgeBase(DeleteKnowledgeBaseRequest request);

    /**
     * @param request the request parameters of DeleteKnowledgeBaseFile  DeleteKnowledgeBaseFileRequest
     * @return DeleteKnowledgeBaseFileResponse
     */
    CompletableFuture<DeleteKnowledgeBaseFileResponse> deleteKnowledgeBaseFile(DeleteKnowledgeBaseFileRequest request);

    /**
     * @param request the request parameters of DeleteLakebaseMountParameterGroup  DeleteLakebaseMountParameterGroupRequest
     * @return DeleteLakebaseMountParameterGroupResponse
     */
    CompletableFuture<DeleteLakebaseMountParameterGroupResponse> deleteLakebaseMountParameterGroup(DeleteLakebaseMountParameterGroupRequest request);

    /**
     * @param request the request parameters of DeleteLakebaseS3Account  DeleteLakebaseS3AccountRequest
     * @return DeleteLakebaseS3AccountResponse
     */
    CompletableFuture<DeleteLakebaseS3AccountResponse> deleteLakebaseS3Account(DeleteLakebaseS3AccountRequest request);

    /**
     * @param request the request parameters of DeleteMaskingRules  DeleteMaskingRulesRequest
     * @return DeleteMaskingRulesResponse
     */
    CompletableFuture<DeleteMaskingRulesResponse> deleteMaskingRules(DeleteMaskingRulesRequest request);

    /**
     * @param request the request parameters of DeleteModelApi  DeleteModelApiRequest
     * @return DeleteModelApiResponse
     */
    CompletableFuture<DeleteModelApiResponse> deleteModelApi(DeleteModelApiRequest request);

    /**
     * @param request the request parameters of DeleteModelService  DeleteModelServiceRequest
     * @return DeleteModelServiceResponse
     */
    CompletableFuture<DeleteModelServiceResponse> deleteModelService(DeleteModelServiceRequest request);

    /**
     * @param request the request parameters of DeleteNetworkChannel  DeleteNetworkChannelRequest
     * @return DeleteNetworkChannelResponse
     */
    CompletableFuture<DeleteNetworkChannelResponse> deleteNetworkChannel(DeleteNetworkChannelRequest request);

    /**
     * <b>description</b> :
     * <p>Parameter templates help you manage cluster parameters in batches. You can quickly apply a template to PolarDB clusters. For more information, see <a href="https://help.aliyun.com/document_detail/207009.html">Use parameter templates</a>.</p>
     * <blockquote>
     * <p>Deleting a parameter template does not affect PolarDB clusters to which the template has been applied.</p>
     * </blockquote>
     * 
     * @param request the request parameters of DeleteParameterGroup  DeleteParameterGroupRequest
     * @return DeleteParameterGroupResponse
     */
    CompletableFuture<DeleteParameterGroupResponse> deleteParameterGroup(DeleteParameterGroupRequest request);

    /**
     * <b>description</b> :
     * <h2>Request description</h2>
     * <ul>
     * <li>After this API is executed, it returns the ID of the successfully removed agent and the number of removed bindings.</li>
     * <li>Ensure that you know the target <code>AgentId</code> before calling this API. Otherwise, the operation may fail or affect unexpected agents.</li>
     * </ul>
     * 
     * @param request the request parameters of DeletePolarClawAgent  DeletePolarClawAgentRequest
     * @return DeletePolarClawAgentResponse
     */
    CompletableFuture<DeletePolarClawAgentResponse> deletePolarClawAgent(DeletePolarClawAgentRequest request);

    /**
     * <b>description</b> :
     * <h2>Description</h2>
     * <p>Use the <code>DeletePolarClawChannel</code> operation to delete a specified PolarClaw Channel. You can also uninstall the associated channel plugin. Before you delete the channel, back up all important data and ensure that no critical tasks are running on it.</p>
     * 
     * @param request the request parameters of DeletePolarClawChannel  DeletePolarClawChannelRequest
     * @return DeletePolarClawChannelResponse
     */
    CompletableFuture<DeletePolarClawChannelResponse> deletePolarClawChannel(DeletePolarClawChannelRequest request);

    /**
     * <b>description</b> :
     * <h2>Description</h2>
     * <p>To delete a PolarClaw cron job, provide its <code>ApplicationId</code> and <code>JobId</code>. Ensure that the IDs are correct to prevent accidental deletion of other jobs.
     * <strong>Note</strong>: This operation is irreversible. Proceed with caution.</p>
     * 
     * @param request the request parameters of DeletePolarClawCronJob  DeletePolarClawCronJobRequest
     * @return DeletePolarClawCronJobResponse
     */
    CompletableFuture<DeletePolarClawCronJobResponse> deletePolarClawCronJob(DeletePolarClawCronJobRequest request);

    /**
     * @param request the request parameters of DeletePolarClawSkill  DeletePolarClawSkillRequest
     * @return DeletePolarClawSkillResponse
     */
    CompletableFuture<DeletePolarClawSkillResponse> deletePolarClawSkill(DeletePolarClawSkillRequest request);

    /**
     * @param request the request parameters of DeletePolarFs  DeletePolarFsRequest
     * @return DeletePolarFsResponse
     */
    CompletableFuture<DeletePolarFsResponse> deletePolarFs(DeletePolarFsRequest request);

    /**
     * <b>description</b> :
     * <h2>Request description</h2>
     * <ul>
     * <li>The <code>PolarFsInstanceId</code> parameter is required and specifies the PolarFS instance to operate on.</li>
     * <li>The <code>DBClusterId</code> parameter is optional. If provided, it indicates that the operation is associated with a specific PolarDB cluster.</li>
     * <li>The <code>Objects</code> parameter is a required array of character strings that lists all object paths to be deleted.</li>
     * </ul>
     * 
     * @param request the request parameters of DeletePolarFsObjects  DeletePolarFsObjectsRequest
     * @return DeletePolarFsObjectsResponse
     */
    CompletableFuture<DeletePolarFsObjectsResponse> deletePolarFsObjects(DeletePolarFsObjectsRequest request);

    /**
     * @param request the request parameters of DeletePolarFsPathMapping  DeletePolarFsPathMappingRequest
     * @return DeletePolarFsPathMappingResponse
     */
    CompletableFuture<DeletePolarFsPathMappingResponse> deletePolarFsPathMapping(DeletePolarFsPathMappingRequest request);

    /**
     * <b>description</b> :
     * <h2>Request description</h2>
     * <ul>
     * <li>You must specify the <code>PolarFsInstanceId</code> parameter to identify the Polarlakebase instance.</li>
     * <li>The <code>Quotas</code> parameter is a list of quota rules to delete. Each rule is uniquely identified by its <code>Name</code> and <code>Id</code>. You can delete up to 21 rules in a single request.</li>
     * <li>For each quota rule, provide both the <code>Name</code> and <code>Id</code>. This information must match an existing rule.</li>
     * </ul>
     * 
     * @param request the request parameters of DeletePolarFsQuota  DeletePolarFsQuotaRequest
     * @return DeletePolarFsQuotaResponse
     */
    CompletableFuture<DeletePolarFsQuotaResponse> deletePolarFsQuota(DeletePolarFsQuotaRequest request);

    /**
     * @param request the request parameters of DeletePolarOSSAuthorizedAccount  DeletePolarOSSAuthorizedAccountRequest
     * @return DeletePolarOSSAuthorizedAccountResponse
     */
    CompletableFuture<DeletePolarOSSAuthorizedAccountResponse> deletePolarOSSAuthorizedAccount(DeletePolarOSSAuthorizedAccountRequest request);

    /**
     * @param request the request parameters of DeleteRateLimitPolicy  DeleteRateLimitPolicyRequest
     * @return DeleteRateLimitPolicyResponse
     */
    CompletableFuture<DeleteRateLimitPolicyResponse> deleteRateLimitPolicy(DeleteRateLimitPolicyRequest request);

    /**
     * <b>description</b> :
     * <p>Resource Control limits the CPU resources that specific users, databases, queries, or connections can use in a PolarDB for MySQL cluster. This release supports creating, modifying, deleting, binding, and unbinding resource control rules, but does not support querying Resource Control CPU utilization.</p>
     * <h3>Limits</h3>
     * <ul>
     * <li>This feature applies only to PolarDB for MySQL Cluster Edition clusters that support Resource Control. PolarDB for MySQL Standard Edition is not supported.</li>
     * <li>The cluster kernel parameter loose_enable_resource_control must be set to ON.<blockquote>
     * <p>Notice: This is a notice.</notice></p>
     * </blockquote>
     * </li>
     * </ul>
     * 
     * @param request the request parameters of DeleteResourceControl  DeleteResourceControlRequest
     * @return DeleteResourceControlResponse
     */
    CompletableFuture<DeleteResourceControlResponse> deleteResourceControl(DeleteResourceControlRequest request);

    /**
     * @param request the request parameters of DeleteSQLRateLimitingRules  DeleteSQLRateLimitingRulesRequest
     * @return DeleteSQLRateLimitingRulesResponse
     */
    CompletableFuture<DeleteSQLRateLimitingRulesResponse> deleteSQLRateLimitingRules(DeleteSQLRateLimitingRulesRequest request);

    /**
     * @param request the request parameters of DescribeAIAgentOrder  DescribeAIAgentOrderRequest
     * @return DescribeAIAgentOrderResponse
     */
    CompletableFuture<DescribeAIAgentOrderResponse> describeAIAgentOrder(DescribeAIAgentOrderRequest request);

    /**
     * @param request the request parameters of DescribeAIDBClusterApiKeys  DescribeAIDBClusterApiKeysRequest
     * @return DescribeAIDBClusterApiKeysResponse
     */
    CompletableFuture<DescribeAIDBClusterApiKeysResponse> describeAIDBClusterApiKeys(DescribeAIDBClusterApiKeysRequest request);

    /**
     * @param request the request parameters of DescribeAIDBClusterAttribute  DescribeAIDBClusterAttributeRequest
     * @return DescribeAIDBClusterAttributeResponse
     */
    CompletableFuture<DescribeAIDBClusterAttributeResponse> describeAIDBClusterAttribute(DescribeAIDBClusterAttributeRequest request);

    /**
     * @param request the request parameters of DescribeAIDBClusterDatasets  DescribeAIDBClusterDatasetsRequest
     * @return DescribeAIDBClusterDatasetsResponse
     */
    CompletableFuture<DescribeAIDBClusterDatasetsResponse> describeAIDBClusterDatasets(DescribeAIDBClusterDatasetsRequest request);

    /**
     * @param request the request parameters of DescribeAIDBClusterPerformance  DescribeAIDBClusterPerformanceRequest
     * @return DescribeAIDBClusterPerformanceResponse
     */
    CompletableFuture<DescribeAIDBClusterPerformanceResponse> describeAIDBClusterPerformance(DescribeAIDBClusterPerformanceRequest request);

    /**
     * @param request the request parameters of DescribeAIDBClusterResourceUsage  DescribeAIDBClusterResourceUsageRequest
     * @return DescribeAIDBClusterResourceUsageResponse
     */
    CompletableFuture<DescribeAIDBClusterResourceUsageResponse> describeAIDBClusterResourceUsage(DescribeAIDBClusterResourceUsageRequest request);

    /**
     * @param request the request parameters of DescribeAIDBClusterTaskAttribute  DescribeAIDBClusterTaskAttributeRequest
     * @return DescribeAIDBClusterTaskAttributeResponse
     */
    CompletableFuture<DescribeAIDBClusterTaskAttributeResponse> describeAIDBClusterTaskAttribute(DescribeAIDBClusterTaskAttributeRequest request);

    /**
     * @param request the request parameters of DescribeAIDBClusterTaskLogFiles  DescribeAIDBClusterTaskLogFilesRequest
     * @return DescribeAIDBClusterTaskLogFilesResponse
     */
    CompletableFuture<DescribeAIDBClusterTaskLogFilesResponse> describeAIDBClusterTaskLogFiles(DescribeAIDBClusterTaskLogFilesRequest request);

    /**
     * <b>description</b> :
     * <blockquote>
     * <p>For more information about the Milvus versions of PolarDB for MySQL clusters, see <a href="https://help.aliyun.com/document_detail/471239.html">Milvus version descriptions</a> and <a href="https://help.aliyun.com/document_detail/423884.html">Kernel release notes</a>.</p>
     * </blockquote>
     * <h2>Before you begin</h2>
     * <p>The Prerequisites section lists the complete dependency chain: 1) Call CreateAIDBCluster to create a training AIDB cluster. 2) Call CreateAIDBClusterTask to create a training task. 3) Wait for the task to enter the Running state and generate metric data.</p>
     * 
     * @param request the request parameters of DescribeAIDBClusterTaskMetrics  DescribeAIDBClusterTaskMetricsRequest
     * @return DescribeAIDBClusterTaskMetricsResponse
     */
    CompletableFuture<DescribeAIDBClusterTaskMetricsResponse> describeAIDBClusterTaskMetrics(DescribeAIDBClusterTaskMetricsRequest request);

    /**
     * <b>description</b> :
     * <h2>Operation description</h2>
     * <ul>
     * <li>This operation filters and returns a list of model operators based on the <code>RelativeDBClusterId</code> and <code>KubeType</code> parameters.</li>
     * <li>Note: Ensure that the <code>RelativeDBClusterId</code> you provide matches an existing PolarDB instance ID. Otherwise, the data cannot be retrieved.</li>
     * </ul>
     * 
     * @param request the request parameters of DescribeAIDBClusterTasks  DescribeAIDBClusterTasksRequest
     * @return DescribeAIDBClusterTasksResponse
     */
    CompletableFuture<DescribeAIDBClusterTasksResponse> describeAIDBClusterTasks(DescribeAIDBClusterTasksRequest request);

    /**
     * @param request the request parameters of DescribeAIDBClusters  DescribeAIDBClustersRequest
     * @return DescribeAIDBClustersResponse
     */
    CompletableFuture<DescribeAIDBClustersResponse> describeAIDBClusters(DescribeAIDBClustersRequest request);

    /**
     * @param request the request parameters of DescribeAITaskStatus  DescribeAITaskStatusRequest
     * @return DescribeAITaskStatusResponse
     */
    CompletableFuture<DescribeAITaskStatusResponse> describeAITaskStatus(DescribeAITaskStatusRequest request);

    /**
     * @param request the request parameters of DescribeAccounts  DescribeAccountsRequest
     * @return DescribeAccountsResponse
     */
    CompletableFuture<DescribeAccountsResponse> describeAccounts(DescribeAccountsRequest request);

    /**
     * @param request the request parameters of DescribeAccountsZonal  DescribeAccountsZonalRequest
     * @return DescribeAccountsZonalResponse
     */
    CompletableFuture<DescribeAccountsZonalResponse> describeAccountsZonal(DescribeAccountsZonalRequest request);

    /**
     * @param request the request parameters of DescribeActivationCodeDetails  DescribeActivationCodeDetailsRequest
     * @return DescribeActivationCodeDetailsResponse
     */
    CompletableFuture<DescribeActivationCodeDetailsResponse> describeActivationCodeDetails(DescribeActivationCodeDetailsRequest request);

    /**
     * @param request the request parameters of DescribeActivationCodes  DescribeActivationCodesRequest
     * @return DescribeActivationCodesResponse
     */
    CompletableFuture<DescribeActivationCodesResponse> describeActivationCodes(DescribeActivationCodesRequest request);

    /**
     * @param request the request parameters of DescribeActiveOperationMaintainConf  DescribeActiveOperationMaintainConfRequest
     * @return DescribeActiveOperationMaintainConfResponse
     */
    CompletableFuture<DescribeActiveOperationMaintainConfResponse> describeActiveOperationMaintainConf(DescribeActiveOperationMaintainConfRequest request);

    /**
     * @param request the request parameters of DescribeActiveOperationTask  DescribeActiveOperationTaskRequest
     * @return DescribeActiveOperationTaskResponse
     */
    CompletableFuture<DescribeActiveOperationTaskResponse> describeActiveOperationTask(DescribeActiveOperationTaskRequest request);

    /**
     * @param request the request parameters of DescribeActiveOperationTasks  DescribeActiveOperationTasksRequest
     * @return DescribeActiveOperationTasksResponse
     */
    CompletableFuture<DescribeActiveOperationTasksResponse> describeActiveOperationTasks(DescribeActiveOperationTasksRequest request);

    /**
     * @param request the request parameters of DescribeAgenticDBBranch  DescribeAgenticDBBranchRequest
     * @return DescribeAgenticDBBranchResponse
     */
    CompletableFuture<DescribeAgenticDBBranchResponse> describeAgenticDBBranch(DescribeAgenticDBBranchRequest request);

    /**
     * @param request the request parameters of DescribeAgenticDBBranchEndpoints  DescribeAgenticDBBranchEndpointsRequest
     * @return DescribeAgenticDBBranchEndpointsResponse
     */
    CompletableFuture<DescribeAgenticDBBranchEndpointsResponse> describeAgenticDBBranchEndpoints(DescribeAgenticDBBranchEndpointsRequest request);

    /**
     * <b>description</b> :
     * <p>Before you begin: Call CreateDBCluster and specify AgenticDbType=dedicated and ServerlessType=AgileServerless to create an AgenticDB cluster. Then, call CreateAgenticDBTenant to obtain the TenantId, call CreateAgenticDBProject to obtain the ProjectId, and call CreateAgenticDBBranch to create a branch. Finally, call DescribeAgenticDBBranchLineage by using the IDs of the cluster, tenant, project, and branch.</p>
     * 
     * @param request the request parameters of DescribeAgenticDBBranchLineage  DescribeAgenticDBBranchLineageRequest
     * @return DescribeAgenticDBBranchLineageResponse
     */
    CompletableFuture<DescribeAgenticDBBranchLineageResponse> describeAgenticDBBranchLineage(DescribeAgenticDBBranchLineageRequest request);

    /**
     * @param request the request parameters of DescribeAgenticDBBranchRestoreWindow  DescribeAgenticDBBranchRestoreWindowRequest
     * @return DescribeAgenticDBBranchRestoreWindowResponse
     */
    CompletableFuture<DescribeAgenticDBBranchRestoreWindowResponse> describeAgenticDBBranchRestoreWindow(DescribeAgenticDBBranchRestoreWindowRequest request);

    /**
     * @param request the request parameters of DescribeAgenticDBBranches  DescribeAgenticDBBranchesRequest
     * @return DescribeAgenticDBBranchesResponse
     */
    CompletableFuture<DescribeAgenticDBBranchesResponse> describeAgenticDBBranches(DescribeAgenticDBBranchesRequest request);

    /**
     * <b>description</b> :
     * <h2>Operation description</h2>
     * <ul>
     * <li>This operation supports filtering and returning the list of related model operators based on the <code>RelativeDBClusterId</code> and <code>KubeType</code> parameters.</li>
     * <li>Note: Ensure that the <code>RelativeDBClusterId</code> provided in the request matches an existing PolarDB instance ID. Otherwise, data cannot be retrieved correctly.</li>
     * </ul>
     * 
     * @param request the request parameters of DescribeAgenticDBClusters  DescribeAgenticDBClustersRequest
     * @return DescribeAgenticDBClustersResponse
     */
    CompletableFuture<DescribeAgenticDBClustersResponse> describeAgenticDBClusters(DescribeAgenticDBClustersRequest request);

    /**
     * @param request the request parameters of DescribeAgenticDBComputeClusters  DescribeAgenticDBComputeClustersRequest
     * @return DescribeAgenticDBComputeClustersResponse
     */
    CompletableFuture<DescribeAgenticDBComputeClustersResponse> describeAgenticDBComputeClusters(DescribeAgenticDBComputeClustersRequest request);

    /**
     * <b>description</b> :
     * <blockquote>
     * <p>This operation is applicable only to PolarDB for MySQL.</p>
     * </blockquote>
     * 
     * @param request the request parameters of DescribeAgenticDBPerformance  DescribeAgenticDBPerformanceRequest
     * @return DescribeAgenticDBPerformanceResponse
     */
    CompletableFuture<DescribeAgenticDBPerformanceResponse> describeAgenticDBPerformance(DescribeAgenticDBPerformanceRequest request);

    /**
     * @param request the request parameters of DescribeAgenticDBProject  DescribeAgenticDBProjectRequest
     * @return DescribeAgenticDBProjectResponse
     */
    CompletableFuture<DescribeAgenticDBProjectResponse> describeAgenticDBProject(DescribeAgenticDBProjectRequest request);

    /**
     * @param request the request parameters of DescribeAgenticDBProjectHistoryRetention  DescribeAgenticDBProjectHistoryRetentionRequest
     * @return DescribeAgenticDBProjectHistoryRetentionResponse
     */
    CompletableFuture<DescribeAgenticDBProjectHistoryRetentionResponse> describeAgenticDBProjectHistoryRetention(DescribeAgenticDBProjectHistoryRetentionRequest request);

    /**
     * <b>description</b> :
     * <p>Before you call this operation, complete the following steps in sequence. Create an AgenticDB cluster by calling CreateDBCluster and setting AgenticDbType to dedicated. Create a tenant by calling CreateAgenticDBTenant. Create a project by calling CreateAgenticDBProject. Finally, call this operation to query the list of projects.</p>
     * 
     * @param request the request parameters of DescribeAgenticDBProjects  DescribeAgenticDBProjectsRequest
     * @return DescribeAgenticDBProjectsResponse
     */
    CompletableFuture<DescribeAgenticDBProjectsResponse> describeAgenticDBProjects(DescribeAgenticDBProjectsRequest request);

    /**
     * <b>description</b> :
     * <p>This operation queries the tenant API keys of AgenticDB dedicated clusters (with the pagc- prefix) and standard PolarDB clusters that support AgenticDB tenant capabilities (with the pc- prefix).</p>
     * 
     * @param request the request parameters of DescribeAgenticDBTenantApiKeys  DescribeAgenticDBTenantApiKeysRequest
     * @return DescribeAgenticDBTenantApiKeysResponse
     */
    CompletableFuture<DescribeAgenticDBTenantApiKeysResponse> describeAgenticDBTenantApiKeys(DescribeAgenticDBTenantApiKeysRequest request);

    /**
     * @param request the request parameters of DescribeApikeyAttribute  DescribeApikeyAttributeRequest
     * @return DescribeApikeyAttributeResponse
     */
    CompletableFuture<DescribeApikeyAttributeResponse> describeApikeyAttribute(DescribeApikeyAttributeRequest request);

    /**
     * <b>description</b> :
     * <p>This API operation queries all relevant information about a specific PolarDB application, including but not limited to component details and endpoints.</p>
     * 
     * @param request the request parameters of DescribeApplicationAttribute  DescribeApplicationAttributeRequest
     * @return DescribeApplicationAttributeResponse
     */
    CompletableFuture<DescribeApplicationAttributeResponse> describeApplicationAttribute(DescribeApplicationAttributeRequest request);

    /**
     * @param request the request parameters of DescribeApplicationAvailableModels  DescribeApplicationAvailableModelsRequest
     * @return DescribeApplicationAvailableModelsResponse
     */
    CompletableFuture<DescribeApplicationAvailableModelsResponse> describeApplicationAvailableModels(DescribeApplicationAvailableModelsRequest request);

    /**
     * @param request the request parameters of DescribeApplicationAvailableVersion  DescribeApplicationAvailableVersionRequest
     * @return DescribeApplicationAvailableVersionResponse
     */
    CompletableFuture<DescribeApplicationAvailableVersionResponse> describeApplicationAvailableVersion(DescribeApplicationAvailableVersionRequest request);

    /**
     * @param request the request parameters of DescribeApplicationBackupPolicy  DescribeApplicationBackupPolicyRequest
     * @return DescribeApplicationBackupPolicyResponse
     */
    CompletableFuture<DescribeApplicationBackupPolicyResponse> describeApplicationBackupPolicy(DescribeApplicationBackupPolicyRequest request);

    /**
     * @param request the request parameters of DescribeApplicationBackups  DescribeApplicationBackupsRequest
     * @return DescribeApplicationBackupsResponse
     */
    CompletableFuture<DescribeApplicationBackupsResponse> describeApplicationBackups(DescribeApplicationBackupsRequest request);

    /**
     * @param request the request parameters of DescribeApplicationComponentPerformance  DescribeApplicationComponentPerformanceRequest
     * @return DescribeApplicationComponentPerformanceResponse
     */
    CompletableFuture<DescribeApplicationComponentPerformanceResponse> describeApplicationComponentPerformance(DescribeApplicationComponentPerformanceRequest request);

    /**
     * @param request the request parameters of DescribeApplicationLogs  DescribeApplicationLogsRequest
     * @return DescribeApplicationLogsResponse
     */
    CompletableFuture<DescribeApplicationLogsResponse> describeApplicationLogs(DescribeApplicationLogsRequest request);

    /**
     * @param request the request parameters of DescribeApplicationParameters  DescribeApplicationParametersRequest
     * @return DescribeApplicationParametersResponse
     */
    CompletableFuture<DescribeApplicationParametersResponse> describeApplicationParameters(DescribeApplicationParametersRequest request);

    /**
     * @param request the request parameters of DescribeApplicationPerformance  DescribeApplicationPerformanceRequest
     * @return DescribeApplicationPerformanceResponse
     */
    CompletableFuture<DescribeApplicationPerformanceResponse> describeApplicationPerformance(DescribeApplicationPerformanceRequest request);

    /**
     * <b>description</b> :
     * <p>Prerequisites: First, create a PostgreSQL cluster, and then call the CreateApplication operation to create an application with ApplicationType set to mem0. When creating the application, you must prepare a VPC, a vSwitch, and a security group. After obtaining the ApplicationId, call this operation to query application prompts. Call sequence: CreateDBCluster → CreateApplication → DescribeApplicationPrompts.</p>
     * 
     * @param request the request parameters of DescribeApplicationPrompts  DescribeApplicationPromptsRequest
     * @return DescribeApplicationPromptsResponse
     */
    CompletableFuture<DescribeApplicationPromptsResponse> describeApplicationPrompts(DescribeApplicationPromptsRequest request);

    /**
     * @param request the request parameters of DescribeApplicationSSL  DescribeApplicationSSLRequest
     * @return DescribeApplicationSSLResponse
     */
    CompletableFuture<DescribeApplicationSSLResponse> describeApplicationSSL(DescribeApplicationSSLRequest request);

    /**
     * @param request the request parameters of DescribeApplicationServerlessConf  DescribeApplicationServerlessConfRequest
     * @return DescribeApplicationServerlessConfResponse
     */
    CompletableFuture<DescribeApplicationServerlessConfResponse> describeApplicationServerlessConf(DescribeApplicationServerlessConfRequest request);

    /**
     * @param request the request parameters of DescribeApplicationSessionIds  DescribeApplicationSessionIdsRequest
     * @return DescribeApplicationSessionIdsResponse
     */
    CompletableFuture<DescribeApplicationSessionIdsResponse> describeApplicationSessionIds(DescribeApplicationSessionIdsRequest request);

    /**
     * <b>description</b> :
     * <p>The fields included in logs may vary by role. User messages may include content. Assistant messages may include the model, token usage, and cost statistics. Tool execution results may include the tool name and execution status. Cost statistics are returned as-is from the log source, and this operation does not perform currency conversion.</p>
     * 
     * @param request the request parameters of DescribeApplicationSessionLogs  DescribeApplicationSessionLogsRequest
     * @return DescribeApplicationSessionLogsResponse
     */
    CompletableFuture<DescribeApplicationSessionLogsResponse> describeApplicationSessionLogs(DescribeApplicationSessionLogsRequest request);

    /**
     * @param request the request parameters of DescribeApplicationUsage  DescribeApplicationUsageRequest
     * @return DescribeApplicationUsageResponse
     */
    CompletableFuture<DescribeApplicationUsageResponse> describeApplicationUsage(DescribeApplicationUsageRequest request);

    /**
     * @param request the request parameters of DescribeApplications  DescribeApplicationsRequest
     * @return DescribeApplicationsResponse
     */
    CompletableFuture<DescribeApplicationsResponse> describeApplications(DescribeApplicationsRequest request);

    /**
     * @param request the request parameters of DescribeAutoRenewAttribute  DescribeAutoRenewAttributeRequest
     * @return DescribeAutoRenewAttributeResponse
     */
    CompletableFuture<DescribeAutoRenewAttributeResponse> describeAutoRenewAttribute(DescribeAutoRenewAttributeRequest request);

    /**
     * @param request the request parameters of DescribeAvailableCrossRegions  DescribeAvailableCrossRegionsRequest
     * @return DescribeAvailableCrossRegionsResponse
     */
    CompletableFuture<DescribeAvailableCrossRegionsResponse> describeAvailableCrossRegions(DescribeAvailableCrossRegionsRequest request);

    /**
     * @param request the request parameters of DescribeAvailableModels  DescribeAvailableModelsRequest
     * @return DescribeAvailableModelsResponse
     */
    CompletableFuture<DescribeAvailableModelsResponse> describeAvailableModels(DescribeAvailableModelsRequest request);

    /**
     * <b>description</b> :
     * <p>Before you begin: Log backup must be enabled for the target cluster, and the required physical logs must be archived. First, call DescribeBackupLogs to query valid redo log backup IDs. Then, call this operation by using the cluster ID and the redo log backup IDs.</p>
     * 
     * @param request the request parameters of DescribeBackupLogDownloadLinks  DescribeBackupLogDownloadLinksRequest
     * @return DescribeBackupLogDownloadLinksResponse
     */
    CompletableFuture<DescribeBackupLogDownloadLinksResponse> describeBackupLogDownloadLinks(DescribeBackupLogDownloadLinksRequest request);

    /**
     * @param request the request parameters of DescribeBackupLogs  DescribeBackupLogsRequest
     * @return DescribeBackupLogsResponse
     */
    CompletableFuture<DescribeBackupLogsResponse> describeBackupLogs(DescribeBackupLogsRequest request);

    /**
     * @param request the request parameters of DescribeBackupPolicy  DescribeBackupPolicyRequest
     * @return DescribeBackupPolicyResponse
     */
    CompletableFuture<DescribeBackupPolicyResponse> describeBackupPolicy(DescribeBackupPolicyRequest request);

    /**
     * @param request the request parameters of DescribeBackupRegions  DescribeBackupRegionsRequest
     * @return DescribeBackupRegionsResponse
     */
    CompletableFuture<DescribeBackupRegionsResponse> describeBackupRegions(DescribeBackupRegionsRequest request);

    /**
     * @param request the request parameters of DescribeBackupTasks  DescribeBackupTasksRequest
     * @return DescribeBackupTasksResponse
     */
    CompletableFuture<DescribeBackupTasksResponse> describeBackupTasks(DescribeBackupTasksRequest request);

    /**
     * @param request the request parameters of DescribeBackups  DescribeBackupsRequest
     * @return DescribeBackupsResponse
     */
    CompletableFuture<DescribeBackupsResponse> describeBackups(DescribeBackupsRequest request);

    /**
     * @param request the request parameters of DescribeBatchTask  DescribeBatchTaskRequest
     * @return DescribeBatchTaskResponse
     */
    CompletableFuture<DescribeBatchTaskResponse> describeBatchTask(DescribeBatchTaskRequest request);

    /**
     * @param request the request parameters of DescribeBatchTasks  DescribeBatchTasksRequest
     * @return DescribeBatchTasksResponse
     */
    CompletableFuture<DescribeBatchTasksResponse> describeBatchTasks(DescribeBatchTasksRequest request);

    /**
     * @param request the request parameters of DescribeBudgetPolicies  DescribeBudgetPoliciesRequest
     * @return DescribeBudgetPoliciesResponse
     */
    CompletableFuture<DescribeBudgetPoliciesResponse> describeBudgetPolicies(DescribeBudgetPoliciesRequest request);

    /**
     * @param request the request parameters of DescribeBudgetUsage  DescribeBudgetUsageRequest
     * @return DescribeBudgetUsageResponse
     */
    CompletableFuture<DescribeBudgetUsageResponse> describeBudgetUsage(DescribeBudgetUsageRequest request);

    /**
     * @param request the request parameters of DescribeCharacterSetName  DescribeCharacterSetNameRequest
     * @return DescribeCharacterSetNameResponse
     */
    CompletableFuture<DescribeCharacterSetNameResponse> describeCharacterSetName(DescribeCharacterSetNameRequest request);

    /**
     * @param request the request parameters of DescribeClassList  DescribeClassListRequest
     * @return DescribeClassListResponse
     */
    CompletableFuture<DescribeClassListResponse> describeClassList(DescribeClassListRequest request);

    /**
     * @param request the request parameters of DescribeColdStorageInstance  DescribeColdStorageInstanceRequest
     * @return DescribeColdStorageInstanceResponse
     */
    CompletableFuture<DescribeColdStorageInstanceResponse> describeColdStorageInstance(DescribeColdStorageInstanceRequest request);

    /**
     * @param request the request parameters of DescribeConsumerGroups  DescribeConsumerGroupsRequest
     * @return DescribeConsumerGroupsResponse
     */
    CompletableFuture<DescribeConsumerGroupsResponse> describeConsumerGroups(DescribeConsumerGroupsRequest request);

    /**
     * @param request the request parameters of DescribeConsumers  DescribeConsumersRequest
     * @return DescribeConsumersResponse
     */
    CompletableFuture<DescribeConsumersResponse> describeConsumers(DescribeConsumersRequest request);

    /**
     * @param request the request parameters of DescribeCostRules  DescribeCostRulesRequest
     * @return DescribeCostRulesResponse
     */
    CompletableFuture<DescribeCostRulesResponse> describeCostRules(DescribeCostRulesRequest request);

    /**
     * @param request the request parameters of DescribeCronJobPolicyServerless  DescribeCronJobPolicyServerlessRequest
     * @return DescribeCronJobPolicyServerlessResponse
     */
    CompletableFuture<DescribeCronJobPolicyServerlessResponse> describeCronJobPolicyServerless(DescribeCronJobPolicyServerlessRequest request);

    /**
     * @param request the request parameters of DescribeCrossCloudLevels  DescribeCrossCloudLevelsRequest
     * @return DescribeCrossCloudLevelsResponse
     */
    CompletableFuture<DescribeCrossCloudLevelsResponse> describeCrossCloudLevels(DescribeCrossCloudLevelsRequest request);

    /**
     * @param request the request parameters of DescribeCrossCloudRegion  DescribeCrossCloudRegionRequest
     * @return DescribeCrossCloudRegionResponse
     */
    CompletableFuture<DescribeCrossCloudRegionResponse> describeCrossCloudRegion(DescribeCrossCloudRegionRequest request);

    /**
     * @param request the request parameters of DescribeCrossCloudRegionMappingToAliyun  DescribeCrossCloudRegionMappingToAliyunRequest
     * @return DescribeCrossCloudRegionMappingToAliyunResponse
     */
    CompletableFuture<DescribeCrossCloudRegionMappingToAliyunResponse> describeCrossCloudRegionMappingToAliyun(DescribeCrossCloudRegionMappingToAliyunRequest request);

    /**
     * @param request the request parameters of DescribeDBClusterAccessWhitelist  DescribeDBClusterAccessWhitelistRequest
     * @return DescribeDBClusterAccessWhitelistResponse
     */
    CompletableFuture<DescribeDBClusterAccessWhitelistResponse> describeDBClusterAccessWhitelist(DescribeDBClusterAccessWhitelistRequest request);

    /**
     * @param request the request parameters of DescribeDBClusterAttribute  DescribeDBClusterAttributeRequest
     * @return DescribeDBClusterAttributeResponse
     */
    CompletableFuture<DescribeDBClusterAttributeResponse> describeDBClusterAttribute(DescribeDBClusterAttributeRequest request);

    /**
     * @param request the request parameters of DescribeDBClusterAuditLogCollector  DescribeDBClusterAuditLogCollectorRequest
     * @return DescribeDBClusterAuditLogCollectorResponse
     */
    CompletableFuture<DescribeDBClusterAuditLogCollectorResponse> describeDBClusterAuditLogCollector(DescribeDBClusterAuditLogCollectorRequest request);

    /**
     * @param request the request parameters of DescribeDBClusterAvailableResources  DescribeDBClusterAvailableResourcesRequest
     * @return DescribeDBClusterAvailableResourcesResponse
     */
    CompletableFuture<DescribeDBClusterAvailableResourcesResponse> describeDBClusterAvailableResources(DescribeDBClusterAvailableResourcesRequest request);

    /**
     * @param request the request parameters of DescribeDBClusterBranches  DescribeDBClusterBranchesRequest
     * @return DescribeDBClusterBranchesResponse
     */
    CompletableFuture<DescribeDBClusterBranchesResponse> describeDBClusterBranches(DescribeDBClusterBranchesRequest request);

    /**
     * @param request the request parameters of DescribeDBClusterConnectivity  DescribeDBClusterConnectivityRequest
     * @return DescribeDBClusterConnectivityResponse
     */
    CompletableFuture<DescribeDBClusterConnectivityResponse> describeDBClusterConnectivity(DescribeDBClusterConnectivityRequest request);

    /**
     * <b>description</b> :
     * <h2>Operation description</h2>
     * <ul>
     * <li>This operation retrieves the key usage details of a PolarDB instance, including the key ID, status, and type.</li>
     * <li>The <code>DBClusterId</code> parameter is required and specifies the PolarDB instance ID to query.</li>
     * <li>Make sure that the relevant RAM roles and policy are correctly configured before you invoke this operation.</li>
     * </ul>
     * 
     * @param request the request parameters of DescribeDBClusterEncryptionKey  DescribeDBClusterEncryptionKeyRequest
     * @return DescribeDBClusterEncryptionKeyResponse
     */
    CompletableFuture<DescribeDBClusterEncryptionKeyResponse> describeDBClusterEncryptionKey(DescribeDBClusterEncryptionKeyRequest request);

    /**
     * @param request the request parameters of DescribeDBClusterEndpoints  DescribeDBClusterEndpointsRequest
     * @return DescribeDBClusterEndpointsResponse
     */
    CompletableFuture<DescribeDBClusterEndpointsResponse> describeDBClusterEndpoints(DescribeDBClusterEndpointsRequest request);

    /**
     * @param request the request parameters of DescribeDBClusterEndpointsZonal  DescribeDBClusterEndpointsZonalRequest
     * @return DescribeDBClusterEndpointsZonalResponse
     */
    CompletableFuture<DescribeDBClusterEndpointsZonalResponse> describeDBClusterEndpointsZonal(DescribeDBClusterEndpointsZonalRequest request);

    /**
     * <b>description</b> :
     * <ul>
     * <li>You can use this operation to query the status of a one-click migration from an ApsaraDB RDS for MySQL instance to a PolarDB for MySQL cluster. For more information, see <a href="https://help.aliyun.com/document_detail/121582.html">Upgrade an ApsaraDB RDS for MySQL instance to PolarDB for MySQL</a>.</li>
     * <li>Before you call this operation, you must create a one-click upgrade task for the cluster by calling the <a href="https://help.aliyun.com/document_detail/98169.html">CreateDBCluster</a> operation and setting the <strong>CreationOption</strong> parameter to <strong>MigrationFromRDS</strong>.</li>
     * </ul>
     * 
     * @param request the request parameters of DescribeDBClusterMigration  DescribeDBClusterMigrationRequest
     * @return DescribeDBClusterMigrationResponse
     */
    CompletableFuture<DescribeDBClusterMigrationResponse> describeDBClusterMigration(DescribeDBClusterMigrationRequest request);

    /**
     * @param request the request parameters of DescribeDBClusterModelEnhancement  DescribeDBClusterModelEnhancementRequest
     * @return DescribeDBClusterModelEnhancementResponse
     */
    CompletableFuture<DescribeDBClusterModelEnhancementResponse> describeDBClusterModelEnhancement(DescribeDBClusterModelEnhancementRequest request);

    /**
     * @param request the request parameters of DescribeDBClusterMonitor  DescribeDBClusterMonitorRequest
     * @return DescribeDBClusterMonitorResponse
     */
    CompletableFuture<DescribeDBClusterMonitorResponse> describeDBClusterMonitor(DescribeDBClusterMonitorRequest request);

    /**
     * @param request the request parameters of DescribeDBClusterNetInfo  DescribeDBClusterNetInfoRequest
     * @return DescribeDBClusterNetInfoResponse
     */
    CompletableFuture<DescribeDBClusterNetInfoResponse> describeDBClusterNetInfo(DescribeDBClusterNetInfoRequest request);

    /**
     * @param request the request parameters of DescribeDBClusterParameters  DescribeDBClusterParametersRequest
     * @return DescribeDBClusterParametersResponse
     */
    CompletableFuture<DescribeDBClusterParametersResponse> describeDBClusterParameters(DescribeDBClusterParametersRequest request);

    /**
     * <b>description</b> :
     * <p>If the monitoring frequency is 5 seconds:
     *     - When the query time range is less than or equal to 1 hour, the display granularity is 5 seconds.
     *     - When the query time range is less than or equal to 1 day, the display granularity is 1 minute.
     *     - When the query time range is less than or equal to 7 days, the display granularity is 10 minutes.
     *     - When the query time range is less than or equal to 30 days, the display granularity is 1 hour.
     *     - When the query time range is greater than 30 days, the display granularity is 1 day.</p>
     * <ul>
     * <li>If the monitoring frequency is 60 seconds:<ul>
     * <li>When the query time range is less than or equal to 1 day, the display granularity is 1 minute.</li>
     * <li>When the query time range is less than or equal to 7 days, the display granularity is 10 minutes.</li>
     * <li>When the query time range is less than or equal to 30 days, the display granularity is 1 hour.</li>
     * <li>When the query time range is greater than 30 days, the display granularity is 1 day.<blockquote>
     * <p>The default monitoring frequency is 60 seconds. You can call the <a href="https://help.aliyun.com/document_detail/159557.html">ModifyDBClusterMonitor</a> operation to set it to 5 seconds.</p>
     * </blockquote>
     * </li>
     * </ul>
     * </li>
     * </ul>
     * 
     * @param request the request parameters of DescribeDBClusterPerformance  DescribeDBClusterPerformanceRequest
     * @return DescribeDBClusterPerformanceResponse
     */
    CompletableFuture<DescribeDBClusterPerformanceResponse> describeDBClusterPerformance(DescribeDBClusterPerformanceRequest request);

    /**
     * @param request the request parameters of DescribeDBClusterPrice  DescribeDBClusterPriceRequest
     * @return DescribeDBClusterPriceResponse
     */
    CompletableFuture<DescribeDBClusterPriceResponse> describeDBClusterPrice(DescribeDBClusterPriceRequest request);

    /**
     * @param request the request parameters of DescribeDBClusterProxy  DescribeDBClusterProxyRequest
     * @return DescribeDBClusterProxyResponse
     */
    CompletableFuture<DescribeDBClusterProxyResponse> describeDBClusterProxy(DescribeDBClusterProxyRequest request);

    /**
     * @param request the request parameters of DescribeDBClusterSSL  DescribeDBClusterSSLRequest
     * @return DescribeDBClusterSSLResponse
     */
    CompletableFuture<DescribeDBClusterSSLResponse> describeDBClusterSSL(DescribeDBClusterSSLRequest request);

    /**
     * @param request the request parameters of DescribeDBClusterServerlessConf  DescribeDBClusterServerlessConfRequest
     * @return DescribeDBClusterServerlessConfResponse
     */
    CompletableFuture<DescribeDBClusterServerlessConfResponse> describeDBClusterServerlessConf(DescribeDBClusterServerlessConfRequest request);

    /**
     * @param request the request parameters of DescribeDBClusterTDE  DescribeDBClusterTDERequest
     * @return DescribeDBClusterTDEResponse
     */
    CompletableFuture<DescribeDBClusterTDEResponse> describeDBClusterTDE(DescribeDBClusterTDERequest request);

    /**
     * <b>description</b> :
     * <blockquote>
     * <p>For more information about the Milvus versions of PolarDB for MySQL clusters, see <a href="https://help.aliyun.com/document_detail/471239.html">Milvus version overview</a> and <a href="https://help.aliyun.com/document_detail/423884.html">Kernel release notes</a>.</p>
     * </blockquote>
     * 
     * @param request the request parameters of DescribeDBClusterVersion  DescribeDBClusterVersionRequest
     * @return DescribeDBClusterVersionResponse
     */
    CompletableFuture<DescribeDBClusterVersionResponse> describeDBClusterVersion(DescribeDBClusterVersionRequest request);

    /**
     * @param request the request parameters of DescribeDBClusterVersionZonal  DescribeDBClusterVersionZonalRequest
     * @return DescribeDBClusterVersionZonalResponse
     */
    CompletableFuture<DescribeDBClusterVersionZonalResponse> describeDBClusterVersionZonal(DescribeDBClusterVersionZonalRequest request);

    /**
     * @param request the request parameters of DescribeDBClusters  DescribeDBClustersRequest
     * @return DescribeDBClustersResponse
     */
    CompletableFuture<DescribeDBClustersResponse> describeDBClusters(DescribeDBClustersRequest request);

    /**
     * @param request the request parameters of DescribeDBClustersWithBackups  DescribeDBClustersWithBackupsRequest
     * @return DescribeDBClustersWithBackupsResponse
     */
    CompletableFuture<DescribeDBClustersWithBackupsResponse> describeDBClustersWithBackups(DescribeDBClustersWithBackupsRequest request);

    /**
     * @param request the request parameters of DescribeDBClustersZonal  DescribeDBClustersZonalRequest
     * @return DescribeDBClustersZonalResponse
     */
    CompletableFuture<DescribeDBClustersZonalResponse> describeDBClustersZonal(DescribeDBClustersZonalRequest request);

    /**
     * @param request the request parameters of DescribeDBInitializeVariable  DescribeDBInitializeVariableRequest
     * @return DescribeDBInitializeVariableResponse
     */
    CompletableFuture<DescribeDBInitializeVariableResponse> describeDBInitializeVariable(DescribeDBInitializeVariableRequest request);

    /**
     * @param request the request parameters of DescribeDBInstancePerformance  DescribeDBInstancePerformanceRequest
     * @return DescribeDBInstancePerformanceResponse
     */
    CompletableFuture<DescribeDBInstancePerformanceResponse> describeDBInstancePerformance(DescribeDBInstancePerformanceRequest request);

    /**
     * @param request the request parameters of DescribeDBInstances  DescribeDBInstancesRequest
     * @return DescribeDBInstancesResponse
     */
    CompletableFuture<DescribeDBInstancesResponse> describeDBInstances(DescribeDBInstancesRequest request);

    /**
     * <b>description</b> :
     * <p>Queries DBLink information. Currently, only PolarDB for PostgreSQL (Compatible with Oracle) clusters with Oracle syntax compatibility 2.0 (DBType=Oracle, DBVersion=14) are supported as sources. Other engines or versions may return InvalidEngine.Unsupported.</p>
     * 
     * @param request the request parameters of DescribeDBLinks  DescribeDBLinksRequest
     * @return DescribeDBLinksResponse
     */
    CompletableFuture<DescribeDBLinksResponse> describeDBLinks(DescribeDBLinksRequest request);

    /**
     * @param request the request parameters of DescribeDBLogFiles  DescribeDBLogFilesRequest
     * @return DescribeDBLogFilesResponse
     */
    CompletableFuture<DescribeDBLogFilesResponse> describeDBLogFiles(DescribeDBLogFilesRequest request);

    /**
     * @param request the request parameters of DescribeDBMiniEngineVersions  DescribeDBMiniEngineVersionsRequest
     * @return DescribeDBMiniEngineVersionsResponse
     */
    CompletableFuture<DescribeDBMiniEngineVersionsResponse> describeDBMiniEngineVersions(DescribeDBMiniEngineVersionsRequest request);

    /**
     * <b>description</b> :
     * <ul>
     * <li>If the monitoring frequency is 5 seconds:<ul>
     * <li>If the query time range is 1 hour or less, the data granularity is 5 seconds.</li>
     * <li>If the query time range is 1 day or less, the data granularity is 1 minute.</li>
     * <li>If the query time range is 7 days or less, the data granularity is 10 minutes.</li>
     * <li>If the query time range is 30 days or less, the data granularity is 1 hour.</li>
     * <li>If the query time range is more than 30 days, the data granularity is 1 day.</li>
     * </ul>
     * </li>
     * <li>If the monitoring frequency is 60 seconds:<ul>
     * <li>If the query time range is 1 day or less, the data granularity is 1 minute.</li>
     * <li>If the query time range is 7 days or less, the data granularity is 10 minutes.</li>
     * <li>If the query time range is 30 days or less, the data granularity is 1 hour.</li>
     * <li>If the query time range is more than 30 days, the data granularity is 1 day.<blockquote>
     * <p>The default monitoring frequency is 60 seconds. Call the <a href="https://help.aliyun.com/document_detail/159557.html">ModifyDBClusterMonitor</a> operation to set it to 5 seconds.</p>
     * </blockquote>
     * </li>
     * </ul>
     * </li>
     * </ul>
     * 
     * @param request the request parameters of DescribeDBNodePerformance  DescribeDBNodePerformanceRequest
     * @return DescribeDBNodePerformanceResponse
     */
    CompletableFuture<DescribeDBNodePerformanceResponse> describeDBNodePerformance(DescribeDBNodePerformanceRequest request);

    /**
     * @param request the request parameters of DescribeDBNodesParameters  DescribeDBNodesParametersRequest
     * @return DescribeDBNodesParametersResponse
     */
    CompletableFuture<DescribeDBNodesParametersResponse> describeDBNodesParameters(DescribeDBNodesParametersRequest request);

    /**
     * <b>description</b> :
     * <blockquote>
     * <p>This operation is applicable to PolarDB for MySQL and PolarDB for PostgreSQL. The performance metrics supported by different database engines may vary. For more information, see <a href="https://help.aliyun.com/document_detail/141787.html">Performance metrics</a>.</p>
     * </blockquote>
     * 
     * @param request the request parameters of DescribeDBProxyPerformance  DescribeDBProxyPerformanceRequest
     * @return DescribeDBProxyPerformanceResponse
     */
    CompletableFuture<DescribeDBProxyPerformanceResponse> describeDBProxyPerformance(DescribeDBProxyPerformanceRequest request);

    /**
     * @param request the request parameters of DescribeDasConfig  DescribeDasConfigRequest
     * @return DescribeDasConfigResponse
     */
    CompletableFuture<DescribeDasConfigResponse> describeDasConfig(DescribeDasConfigRequest request);

    /**
     * @param request the request parameters of DescribeDataProcessJobAttribute  DescribeDataProcessJobAttributeRequest
     * @return DescribeDataProcessJobAttributeResponse
     */
    CompletableFuture<DescribeDataProcessJobAttributeResponse> describeDataProcessJobAttribute(DescribeDataProcessJobAttributeRequest request);

    /**
     * @param request the request parameters of DescribeDataProcessJobTemplates  DescribeDataProcessJobTemplatesRequest
     * @return DescribeDataProcessJobTemplatesResponse
     */
    CompletableFuture<DescribeDataProcessJobTemplatesResponse> describeDataProcessJobTemplates(DescribeDataProcessJobTemplatesRequest request);

    /**
     * @param request the request parameters of DescribeDataProcessJobs  DescribeDataProcessJobsRequest
     * @return DescribeDataProcessJobsResponse
     */
    CompletableFuture<DescribeDataProcessJobsResponse> describeDataProcessJobs(DescribeDataProcessJobsRequest request);

    /**
     * @param request the request parameters of DescribeDatabases  DescribeDatabasesRequest
     * @return DescribeDatabasesResponse
     */
    CompletableFuture<DescribeDatabasesResponse> describeDatabases(DescribeDatabasesRequest request);

    /**
     * @param request the request parameters of DescribeDatabasesZonal  DescribeDatabasesZonalRequest
     * @return DescribeDatabasesZonalResponse
     */
    CompletableFuture<DescribeDatabasesZonalResponse> describeDatabasesZonal(DescribeDatabasesZonalRequest request);

    /**
     * @param request the request parameters of DescribeDbClusterAttributeZonal  DescribeDbClusterAttributeZonalRequest
     * @return DescribeDbClusterAttributeZonalResponse
     */
    CompletableFuture<DescribeDbClusterAttributeZonalResponse> describeDbClusterAttributeZonal(DescribeDbClusterAttributeZonalRequest request);

    /**
     * <b>description</b> :
     * <p>When you invoke this operation, the PolarDB cluster must be in the <strong>Released</strong> state, and you must have selected <strong>long-term retention (LTR) of all backups</strong> or <strong>long-term retention (LTR) of the last backup (automatic backup before deletion)</strong> when releasing the cluster. If all retained backup sets are manually deleted after the cluster is released, this operation can no longer query the cluster.</p>
     * <blockquote>
     * <p>You can invoke the <a href="https://help.aliyun.com/document_detail/98181.html">DescribeDBClusterAttribute</a> operation to query the cluster status.</p>
     * </blockquote>
     * <h2>Obtain the ID of a released cluster</h2>
     * <p>When you invoke CreateDBCluster to create a cluster, configure the Settings BackupRetentionPolicyOnClusterDeletion=ALL, and save the returned DBClusterId. After you invoke DeleteDBCluster to release the cluster, use the saved ID to invoke this operation. Filtering by DBClusterStatus=Deleted in DescribeDBClusters may not return released clusters. Therefore, save the ID before releasing the cluster.</p>
     * 
     * @param request the request parameters of DescribeDetachedBackups  DescribeDetachedBackupsRequest
     * @return DescribeDetachedBackupsResponse
     */
    CompletableFuture<DescribeDetachedBackupsResponse> describeDetachedBackups(DescribeDetachedBackupsRequest request);

    /**
     * @param request the request parameters of DescribeEdgeCloudRegion  DescribeEdgeCloudRegionRequest
     * @return DescribeEdgeCloudRegionResponse
     */
    CompletableFuture<DescribeEdgeCloudRegionResponse> describeEdgeCloudRegion(DescribeEdgeCloudRegionRequest request);

    /**
     * @param request the request parameters of DescribeEncryptionDBRolePrivilege  DescribeEncryptionDBRolePrivilegeRequest
     * @return DescribeEncryptionDBRolePrivilegeResponse
     */
    CompletableFuture<DescribeEncryptionDBRolePrivilegeResponse> describeEncryptionDBRolePrivilege(DescribeEncryptionDBRolePrivilegeRequest request);

    /**
     * @param request the request parameters of DescribeEncryptionDBSecret  DescribeEncryptionDBSecretRequest
     * @return DescribeEncryptionDBSecretResponse
     */
    CompletableFuture<DescribeEncryptionDBSecretResponse> describeEncryptionDBSecret(DescribeEncryptionDBSecretRequest request);

    /**
     * @param request the request parameters of DescribeExtensions  DescribeExtensionsRequest
     * @return DescribeExtensionsResponse
     */
    CompletableFuture<DescribeExtensionsResponse> describeExtensions(DescribeExtensionsRequest request);

    /**
     * @param request the request parameters of DescribeFileSystems  DescribeFileSystemsRequest
     * @return DescribeFileSystemsResponse
     */
    CompletableFuture<DescribeFileSystemsResponse> describeFileSystems(DescribeFileSystemsRequest request);

    /**
     * @param request the request parameters of DescribeFirewallRules  DescribeFirewallRulesRequest
     * @return DescribeFirewallRulesResponse
     */
    CompletableFuture<DescribeFirewallRulesResponse> describeFirewallRules(DescribeFirewallRulesRequest request);

    /**
     * @param request the request parameters of DescribeGatewayApikeyList  DescribeGatewayApikeyListRequest
     * @return DescribeGatewayApikeyListResponse
     */
    CompletableFuture<DescribeGatewayApikeyListResponse> describeGatewayApikeyList(DescribeGatewayApikeyListRequest request);

    /**
     * @param request the request parameters of DescribeGatewayAttribute  DescribeGatewayAttributeRequest
     * @return DescribeGatewayAttributeResponse
     */
    CompletableFuture<DescribeGatewayAttributeResponse> describeGatewayAttribute(DescribeGatewayAttributeRequest request);

    /**
     * @param request the request parameters of DescribeGatewayList  DescribeGatewayListRequest
     * @return DescribeGatewayListResponse
     */
    CompletableFuture<DescribeGatewayListResponse> describeGatewayList(DescribeGatewayListRequest request);

    /**
     * @param request the request parameters of DescribeGlobalDataNetworkList  DescribeGlobalDataNetworkListRequest
     * @return DescribeGlobalDataNetworkListResponse
     */
    CompletableFuture<DescribeGlobalDataNetworkListResponse> describeGlobalDataNetworkList(DescribeGlobalDataNetworkListRequest request);

    /**
     * @param request the request parameters of DescribeGlobalDatabaseNetwork  DescribeGlobalDatabaseNetworkRequest
     * @return DescribeGlobalDatabaseNetworkResponse
     */
    CompletableFuture<DescribeGlobalDatabaseNetworkResponse> describeGlobalDatabaseNetwork(DescribeGlobalDatabaseNetworkRequest request);

    /**
     * @param request the request parameters of DescribeGlobalDatabaseNetworks  DescribeGlobalDatabaseNetworksRequest
     * @return DescribeGlobalDatabaseNetworksResponse
     */
    CompletableFuture<DescribeGlobalDatabaseNetworksResponse> describeGlobalDatabaseNetworks(DescribeGlobalDatabaseNetworksRequest request);

    /**
     * @param request the request parameters of DescribeGlobalSecurityIPGroup  DescribeGlobalSecurityIPGroupRequest
     * @return DescribeGlobalSecurityIPGroupResponse
     */
    CompletableFuture<DescribeGlobalSecurityIPGroupResponse> describeGlobalSecurityIPGroup(DescribeGlobalSecurityIPGroupRequest request);

    /**
     * @param request the request parameters of DescribeGlobalSecurityIPGroupRelation  DescribeGlobalSecurityIPGroupRelationRequest
     * @return DescribeGlobalSecurityIPGroupRelationResponse
     */
    CompletableFuture<DescribeGlobalSecurityIPGroupRelationResponse> describeGlobalSecurityIPGroupRelation(DescribeGlobalSecurityIPGroupRelationRequest request);

    /**
     * <b>description</b> :
     * <blockquote>
     * <ul>
     * <li>This operation is supported only by PolarDB for MySQL.</li>
     * </ul>
     * </blockquote>
     * 
     * @param request the request parameters of DescribeHALogs  DescribeHALogsRequest
     * @return DescribeHALogsResponse
     */
    CompletableFuture<DescribeHALogsResponse> describeHALogs(DescribeHALogsRequest request);

    /**
     * @param request the request parameters of DescribeHistoryEvents  DescribeHistoryEventsRequest
     * @return DescribeHistoryEventsResponse
     */
    CompletableFuture<DescribeHistoryEventsResponse> describeHistoryEvents(DescribeHistoryEventsRequest request);

    /**
     * @param request the request parameters of DescribeHistoryEventsStat  DescribeHistoryEventsStatRequest
     * @return DescribeHistoryEventsStatResponse
     */
    CompletableFuture<DescribeHistoryEventsStatResponse> describeHistoryEventsStat(DescribeHistoryEventsStatRequest request);

    /**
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
     * @param request the request parameters of DescribeInspectionReportList  DescribeInspectionReportListRequest
     * @return DescribeInspectionReportListResponse
     */
    CompletableFuture<DescribeInspectionReportListResponse> describeInspectionReportList(DescribeInspectionReportListRequest request);

    /**
     * @param request the request parameters of DescribeInspectionTaskAttribute  DescribeInspectionTaskAttributeRequest
     * @return DescribeInspectionTaskAttributeResponse
     */
    CompletableFuture<DescribeInspectionTaskAttributeResponse> describeInspectionTaskAttribute(DescribeInspectionTaskAttributeRequest request);

    /**
     * @param request the request parameters of DescribeInspectionTaskList  DescribeInspectionTaskListRequest
     * @return DescribeInspectionTaskListResponse
     */
    CompletableFuture<DescribeInspectionTaskListResponse> describeInspectionTaskList(DescribeInspectionTaskListRequest request);

    /**
     * <b>description</b> :
     * <h2>Before you begin</h2>
     * <p>In the &quot;Before you begin&quot; or &quot;Usage process&quot; section, describe the complete dependency chain: first, call CreateInspectionTask (which requires SpaceId) to create an inspection task and obtain the TaskId. Then, call DescribeInspectionReportList (passing the TaskId) to obtain the ReportId. Finally, use this API to query the report details. Also, describe how to obtain the SpaceId.</p>
     * 
     * @param request the request parameters of DescribeInstanceReportAttribute  DescribeInstanceReportAttributeRequest
     * @return DescribeInstanceReportAttributeResponse
     */
    CompletableFuture<DescribeInstanceReportAttributeResponse> describeInstanceReportAttribute(DescribeInstanceReportAttributeRequest request);

    /**
     * @param request the request parameters of DescribeKBSyncLinkAttribute  DescribeKBSyncLinkAttributeRequest
     * @return DescribeKBSyncLinkAttributeResponse
     */
    CompletableFuture<DescribeKBSyncLinkAttributeResponse> describeKBSyncLinkAttribute(DescribeKBSyncLinkAttributeRequest request);

    /**
     * <b>description</b> :
     * <h2>Prerequisites</h2>
     * <p>This Prerequisites section describes the complete dependency chain for obtaining the KnowledgeBaseId. You must first create a knowledge base by calling CreateKnowledgeBase (which requires a KnowledgeSpaceId). The KnowledgeSpaceId must be created by calling CreateKnowledgeSpace (which requires cross-product resources such as VpcId, VSwitchId, SecurityGroupId, and OSSBucket). Refer to the documentation for each dependent API.</p>
     * 
     * @param request the request parameters of DescribeKBSyncLinks  DescribeKBSyncLinksRequest
     * @return DescribeKBSyncLinksResponse
     */
    CompletableFuture<DescribeKBSyncLinksResponse> describeKBSyncLinks(DescribeKBSyncLinksRequest request);

    /**
     * @param request the request parameters of DescribeKVCacheInstanceAttribute  DescribeKVCacheInstanceAttributeRequest
     * @return DescribeKVCacheInstanceAttributeResponse
     */
    CompletableFuture<DescribeKVCacheInstanceAttributeResponse> describeKVCacheInstanceAttribute(DescribeKVCacheInstanceAttributeRequest request);

    /**
     * @param request the request parameters of DescribeKVCacheInstances  DescribeKVCacheInstancesRequest
     * @return DescribeKVCacheInstancesResponse
     */
    CompletableFuture<DescribeKVCacheInstancesResponse> describeKVCacheInstances(DescribeKVCacheInstancesRequest request);

    /**
     * @param request the request parameters of DescribeKnowledgeBaseAnswer  DescribeKnowledgeBaseAnswerRequest
     * @return DescribeKnowledgeBaseAnswerResponse
     */
    CompletableFuture<DescribeKnowledgeBaseAnswerResponse> describeKnowledgeBaseAnswer(DescribeKnowledgeBaseAnswerRequest request);

    /**
     * @param request the request parameters of DescribeKnowledgeBaseAttribute  DescribeKnowledgeBaseAttributeRequest
     * @return DescribeKnowledgeBaseAttributeResponse
     */
    CompletableFuture<DescribeKnowledgeBaseAttributeResponse> describeKnowledgeBaseAttribute(DescribeKnowledgeBaseAttributeRequest request);

    /**
     * @param request the request parameters of DescribeKnowledgeBaseFileShards  DescribeKnowledgeBaseFileShardsRequest
     * @return DescribeKnowledgeBaseFileShardsResponse
     */
    CompletableFuture<DescribeKnowledgeBaseFileShardsResponse> describeKnowledgeBaseFileShards(DescribeKnowledgeBaseFileShardsRequest request);

    /**
     * @param request the request parameters of DescribeKnowledgeBaseFiles  DescribeKnowledgeBaseFilesRequest
     * @return DescribeKnowledgeBaseFilesResponse
     */
    CompletableFuture<DescribeKnowledgeBaseFilesResponse> describeKnowledgeBaseFiles(DescribeKnowledgeBaseFilesRequest request);

    /**
     * @param request the request parameters of DescribeKnowledgeBases  DescribeKnowledgeBasesRequest
     * @return DescribeKnowledgeBasesResponse
     */
    CompletableFuture<DescribeKnowledgeBasesResponse> describeKnowledgeBases(DescribeKnowledgeBasesRequest request);

    /**
     * @param request the request parameters of DescribeKnowledgeSpaceAttribute  DescribeKnowledgeSpaceAttributeRequest
     * @return DescribeKnowledgeSpaceAttributeResponse
     */
    CompletableFuture<DescribeKnowledgeSpaceAttributeResponse> describeKnowledgeSpaceAttribute(DescribeKnowledgeSpaceAttributeRequest request);

    /**
     * @param request the request parameters of DescribeLakebaseMountParameterGroup  DescribeLakebaseMountParameterGroupRequest
     * @return DescribeLakebaseMountParameterGroupResponse
     */
    CompletableFuture<DescribeLakebaseMountParameterGroupResponse> describeLakebaseMountParameterGroup(DescribeLakebaseMountParameterGroupRequest request);

    /**
     * @param request the request parameters of DescribeLakebaseMountParameterGroupChangeLogs  DescribeLakebaseMountParameterGroupChangeLogsRequest
     * @return DescribeLakebaseMountParameterGroupChangeLogsResponse
     */
    CompletableFuture<DescribeLakebaseMountParameterGroupChangeLogsResponse> describeLakebaseMountParameterGroupChangeLogs(DescribeLakebaseMountParameterGroupChangeLogsRequest request);

    /**
     * @param request the request parameters of DescribeLakebaseMountParameterGroups  DescribeLakebaseMountParameterGroupsRequest
     * @return DescribeLakebaseMountParameterGroupsResponse
     */
    CompletableFuture<DescribeLakebaseMountParameterGroupsResponse> describeLakebaseMountParameterGroups(DescribeLakebaseMountParameterGroupsRequest request);

    /**
     * @param request the request parameters of DescribeLakebaseMountParameterTemplateList  DescribeLakebaseMountParameterTemplateListRequest
     * @return DescribeLakebaseMountParameterTemplateListResponse
     */
    CompletableFuture<DescribeLakebaseMountParameterTemplateListResponse> describeLakebaseMountParameterTemplateList(DescribeLakebaseMountParameterTemplateListRequest request);

    /**
     * @param request the request parameters of DescribeLakebaseS3Account  DescribeLakebaseS3AccountRequest
     * @return DescribeLakebaseS3AccountResponse
     */
    CompletableFuture<DescribeLakebaseS3AccountResponse> describeLakebaseS3Account(DescribeLakebaseS3AccountRequest request);

    /**
     * @param request the request parameters of DescribeLicenseOrderDetails  DescribeLicenseOrderDetailsRequest
     * @return DescribeLicenseOrderDetailsResponse
     */
    CompletableFuture<DescribeLicenseOrderDetailsResponse> describeLicenseOrderDetails(DescribeLicenseOrderDetailsRequest request);

    /**
     * @param request the request parameters of DescribeLicenseOrders  DescribeLicenseOrdersRequest
     * @return DescribeLicenseOrdersResponse
     */
    CompletableFuture<DescribeLicenseOrdersResponse> describeLicenseOrders(DescribeLicenseOrdersRequest request);

    /**
     * @param request the request parameters of DescribeLocalAvailableRecoveryTime  DescribeLocalAvailableRecoveryTimeRequest
     * @return DescribeLocalAvailableRecoveryTimeResponse
     */
    CompletableFuture<DescribeLocalAvailableRecoveryTimeResponse> describeLocalAvailableRecoveryTime(DescribeLocalAvailableRecoveryTimeRequest request);

    /**
     * @param request the request parameters of DescribeLogBackupPolicy  DescribeLogBackupPolicyRequest
     * @return DescribeLogBackupPolicyResponse
     */
    CompletableFuture<DescribeLogBackupPolicyResponse> describeLogBackupPolicy(DescribeLogBackupPolicyRequest request);

    /**
     * @param request the request parameters of DescribeMaskingRules  DescribeMaskingRulesRequest
     * @return DescribeMaskingRulesResponse
     */
    CompletableFuture<DescribeMaskingRulesResponse> describeMaskingRules(DescribeMaskingRulesRequest request);

    /**
     * @param request the request parameters of DescribeMetaList  DescribeMetaListRequest
     * @return DescribeMetaListResponse
     */
    CompletableFuture<DescribeMetaListResponse> describeMetaList(DescribeMetaListRequest request);

    /**
     * @param request the request parameters of DescribeModelApis  DescribeModelApisRequest
     * @return DescribeModelApisResponse
     */
    CompletableFuture<DescribeModelApisResponse> describeModelApis(DescribeModelApisRequest request);

    /**
     * @param request the request parameters of DescribeModelClassList  DescribeModelClassListRequest
     * @return DescribeModelClassListResponse
     */
    CompletableFuture<DescribeModelClassListResponse> describeModelClassList(DescribeModelClassListRequest request);

    /**
     * @param request the request parameters of DescribeModelServices  DescribeModelServicesRequest
     * @return DescribeModelServicesResponse
     */
    CompletableFuture<DescribeModelServicesResponse> describeModelServices(DescribeModelServicesRequest request);

    /**
     * @param request the request parameters of DescribeModifyParameterLog  DescribeModifyParameterLogRequest
     * @return DescribeModifyParameterLogResponse
     */
    CompletableFuture<DescribeModifyParameterLogResponse> describeModifyParameterLog(DescribeModifyParameterLogRequest request);

    /**
     * @param request the request parameters of DescribeNetworkChannel  DescribeNetworkChannelRequest
     * @return DescribeNetworkChannelResponse
     */
    CompletableFuture<DescribeNetworkChannelResponse> describeNetworkChannel(DescribeNetworkChannelRequest request);

    /**
     * <b>description</b> :
     * <p>Parameter templates let you centrally manage parameters for multiple clusters. You can quickly apply a parameter template to PolarDB clusters. For more information, see <a href="https://help.aliyun.com/document_detail/207009.html">Use parameter templates</a>.</p>
     * <blockquote>
     * <p>This feature currently supports only PolarDB for MySQL clusters.</p>
     * </blockquote>
     * 
     * @param request the request parameters of DescribeParameterGroup  DescribeParameterGroupRequest
     * @return DescribeParameterGroupResponse
     */
    CompletableFuture<DescribeParameterGroupResponse> describeParameterGroup(DescribeParameterGroupRequest request);

    /**
     * <b>description</b> :
     * <p>Parameter templates allow you to manage cluster parameters in batches and quickly apply them to PolarDB clusters. For more information, see <a href="https://help.aliyun.com/document_detail/207009.html">Use parameter templates</a>.</p>
     * <blockquote>
     * <p>This feature is available only for PolarDB for MySQL clusters.</p>
     * </blockquote>
     * 
     * @param request the request parameters of DescribeParameterGroups  DescribeParameterGroupsRequest
     * @return DescribeParameterGroupsResponse
     */
    CompletableFuture<DescribeParameterGroupsResponse> describeParameterGroups(DescribeParameterGroupsRequest request);

    /**
     * @param request the request parameters of DescribeParameterTemplates  DescribeParameterTemplatesRequest
     * @return DescribeParameterTemplatesResponse
     */
    CompletableFuture<DescribeParameterTemplatesResponse> describeParameterTemplates(DescribeParameterTemplatesRequest request);

    /**
     * @param request the request parameters of DescribePendingMaintenanceAction  DescribePendingMaintenanceActionRequest
     * @return DescribePendingMaintenanceActionResponse
     */
    CompletableFuture<DescribePendingMaintenanceActionResponse> describePendingMaintenanceAction(DescribePendingMaintenanceActionRequest request);

    /**
     * @param request the request parameters of DescribePendingMaintenanceActions  DescribePendingMaintenanceActionsRequest
     * @return DescribePendingMaintenanceActionsResponse
     */
    CompletableFuture<DescribePendingMaintenanceActionsResponse> describePendingMaintenanceActions(DescribePendingMaintenanceActionsRequest request);

    /**
     * <b>description</b> :
     * <p>Prerequisites: Use Signature Version 3.0 to call GetPolarAgent to initiate a conversation and obtain the SessionId from the returned stream. Then, call this operation to query the chat history of the session.</p>
     * 
     * @param request the request parameters of DescribePolarAgentChatRecords  DescribePolarAgentChatRecordsRequest
     * @return DescribePolarAgentChatRecordsResponse
     */
    CompletableFuture<DescribePolarAgentChatRecordsResponse> describePolarAgentChatRecords(DescribePolarAgentChatRecordsRequest request);

    /**
     * @param request the request parameters of DescribePolarAgentSessionStatus  DescribePolarAgentSessionStatusRequest
     * @return DescribePolarAgentSessionStatusResponse
     */
    CompletableFuture<DescribePolarAgentSessionStatusResponse> describePolarAgentSessionStatus(DescribePolarAgentSessionStatusRequest request);

    /**
     * @param request the request parameters of DescribePolarAgentUserSessions  DescribePolarAgentUserSessionsRequest
     * @return DescribePolarAgentUserSessionsResponse
     */
    CompletableFuture<DescribePolarAgentUserSessionsResponse> describePolarAgentUserSessions(DescribePolarAgentUserSessionsRequest request);

    /**
     * @param request the request parameters of DescribePolarClawAgentFile  DescribePolarClawAgentFileRequest
     * @return DescribePolarClawAgentFileResponse
     */
    CompletableFuture<DescribePolarClawAgentFileResponse> describePolarClawAgentFile(DescribePolarClawAgentFileRequest request);

    /**
     * @param request the request parameters of DescribePolarClawAgentTools  DescribePolarClawAgentToolsRequest
     * @return DescribePolarClawAgentToolsResponse
     */
    CompletableFuture<DescribePolarClawAgentToolsResponse> describePolarClawAgentTools(DescribePolarClawAgentToolsRequest request);

    /**
     * @param request the request parameters of DescribePolarClawAgents  DescribePolarClawAgentsRequest
     * @return DescribePolarClawAgentsResponse
     */
    CompletableFuture<DescribePolarClawAgentsResponse> describePolarClawAgents(DescribePolarClawAgentsRequest request);

    /**
     * @param request the request parameters of DescribePolarClawChannels  DescribePolarClawChannelsRequest
     * @return DescribePolarClawChannelsResponse
     */
    CompletableFuture<DescribePolarClawChannelsResponse> describePolarClawChannels(DescribePolarClawChannelsRequest request);

    /**
     * <b>description</b> :
     * <h2>Request description</h2>
     * <ul>
     * <li>You can use this API operation to retrieve all scheduled jobs in a PolarClaw application, or filter specific jobs by using the JobIdList parameter.</li>
     * <li>If the JobIdList parameter is not provided, all scheduled jobs in the application are returned.
     * Before you begin: Call DescribeApplications to filter applications where ApplicationType is polardb_polarclaw, obtain the ApplicationId, and then call this operation to query scheduled jobs.</li>
     * </ul>
     * 
     * @param request the request parameters of DescribePolarClawCronJobs  DescribePolarClawCronJobsRequest
     * @return DescribePolarClawCronJobsResponse
     */
    CompletableFuture<DescribePolarClawCronJobsResponse> describePolarClawCronJobs(DescribePolarClawCronJobsRequest request);

    /**
     * <b>description</b> :
     * <p>Before you begin, call DescribeApplications to obtain the application ID where ApplicationType is set to polardb_polarclaw, and then use it as the ApplicationId parameter to call this operation.</p>
     * 
     * @param request the request parameters of DescribePolarClawMCPServers  DescribePolarClawMCPServersRequest
     * @return DescribePolarClawMCPServersResponse
     */
    CompletableFuture<DescribePolarClawMCPServersResponse> describePolarClawMCPServers(DescribePolarClawMCPServersRequest request);

    /**
     * <b>description</b> :
     * <h2>Request description</h2>
     * <ul>
     * <li>This API retrieves information about all plugins under a specified application, including built-in and user-installed plugins.</li>
     * <li>You can use the <code>PluginList</code> parameter to selectively request information about specific plugins. If this parameter is not provided, details of all plugins are returned.</li>
     * </ul>
     * 
     * @param request the request parameters of DescribePolarClawPlugins  DescribePolarClawPluginsRequest
     * @return DescribePolarClawPluginsResponse
     */
    CompletableFuture<DescribePolarClawPluginsResponse> describePolarClawPlugins(DescribePolarClawPluginsRequest request);

    /**
     * @param request the request parameters of DescribePolarClawSkillAssessment  DescribePolarClawSkillAssessmentRequest
     * @return DescribePolarClawSkillAssessmentResponse
     */
    CompletableFuture<DescribePolarClawSkillAssessmentResponse> describePolarClawSkillAssessment(DescribePolarClawSkillAssessmentRequest request);

    /**
     * @param request the request parameters of DescribePolarClawSkillDetail  DescribePolarClawSkillDetailRequest
     * @return DescribePolarClawSkillDetailResponse
     */
    CompletableFuture<DescribePolarClawSkillDetailResponse> describePolarClawSkillDetail(DescribePolarClawSkillDetailRequest request);

    /**
     * <b>description</b> :
     * <p>Queries the PolarClaw skill templates associated with a specified application. You must provide ApplicationId when calling this operation. If this parameter is not specified, InvalidApplicationId.Malformed is returned. The SkillTemplates field in the response is a list of templates, and Skills is a map of keys to strings. Each string can be parsed into an array of skill details, where each array element contains skillName and version.</p>
     * 
     * @param request the request parameters of DescribePolarClawSkillTemplate  DescribePolarClawSkillTemplateRequest
     * @return DescribePolarClawSkillTemplateResponse
     */
    CompletableFuture<DescribePolarClawSkillTemplateResponse> describePolarClawSkillTemplate(DescribePolarClawSkillTemplateRequest request);

    /**
     * @param request the request parameters of DescribePolarClawSkillTemplates  DescribePolarClawSkillTemplatesRequest
     * @return DescribePolarClawSkillTemplatesResponse
     */
    CompletableFuture<DescribePolarClawSkillTemplatesResponse> describePolarClawSkillTemplates(DescribePolarClawSkillTemplatesRequest request);

    /**
     * @param request the request parameters of DescribePolarClawSkills  DescribePolarClawSkillsRequest
     * @return DescribePolarClawSkillsResponse
     */
    CompletableFuture<DescribePolarClawSkillsResponse> describePolarClawSkills(DescribePolarClawSkillsRequest request);

    /**
     * @param request the request parameters of DescribePolarClawSkillsMarket  DescribePolarClawSkillsMarketRequest
     * @return DescribePolarClawSkillsMarketResponse
     */
    CompletableFuture<DescribePolarClawSkillsMarketResponse> describePolarClawSkillsMarket(DescribePolarClawSkillsMarketRequest request);

    /**
     * <b>description</b> :
     * <h2>Before you begin</h2>
     * <p>The TaskId is returned by asynchronous operation APIs such as LoginPolarClawChannel. The following is a complete call chain example: DescribeApplications → DescribePolarClawChannels → LoginPolarClawChannel → DescribePolarClawTask.</p>
     * 
     * @param request the request parameters of DescribePolarClawTask  DescribePolarClawTaskRequest
     * @return DescribePolarClawTaskResponse
     */
    CompletableFuture<DescribePolarClawTaskResponse> describePolarClawTask(DescribePolarClawTaskRequest request);

    /**
     * @param request the request parameters of DescribePolarFs  DescribePolarFsRequest
     * @return DescribePolarFsResponse
     */
    CompletableFuture<DescribePolarFsResponse> describePolarFs(DescribePolarFsRequest request);

    /**
     * @param request the request parameters of DescribePolarFsAttribute  DescribePolarFsAttributeRequest
     * @return DescribePolarFsAttributeResponse
     */
    CompletableFuture<DescribePolarFsAttributeResponse> describePolarFsAttribute(DescribePolarFsAttributeRequest request);

    /**
     * @param request the request parameters of DescribePolarFsMapping  DescribePolarFsMappingRequest
     * @return DescribePolarFsMappingResponse
     */
    CompletableFuture<DescribePolarFsMappingResponse> describePolarFsMapping(DescribePolarFsMappingRequest request);

    /**
     * <b>description</b> :
     * <h2>Request description</h2>
     * <ul>
     * <li>The <strong>Path</strong> parameter must be an absolute path.</li>
     * <li>The <strong>Recursive</strong> parameter defaults to <code>false</code>. If set to <code>true</code>, the contents of all subdirectories are listed recursively.</li>
     * <li>The <strong>Depth</strong> parameter limits the recursion depth. Default value: <code>1</code>.</li>
     * <li>The <strong>Filter</strong> parameter supports wildcards or regular expressions to filter results.</li>
     * </ul>
     * 
     * @param request the request parameters of DescribePolarFsObjects  DescribePolarFsObjectsRequest
     * @return DescribePolarFsObjectsResponse
     */
    CompletableFuture<DescribePolarFsObjectsResponse> describePolarFsObjects(DescribePolarFsObjectsRequest request);

    /**
     * <b>description</b> :
     * <p>Use Key to specify the metric group to query and Interval to specify the sampling granularity. The end time of the query must not be earlier than the start time, and the start time must not be later than the current time.</p>
     * 
     * @param request the request parameters of DescribePolarFsPerformance  DescribePolarFsPerformanceRequest
     * @return DescribePolarFsPerformanceResponse
     */
    CompletableFuture<DescribePolarFsPerformanceResponse> describePolarFsPerformance(DescribePolarFsPerformanceRequest request);

    /**
     * <b>description</b> :
     * <h2>Request description</h2>
     * <ul>
     * <li>This API operation is used to query all quota rules under a specific Polarlakebase instance. It supports fuzzy matching through the <code>QuotaNameMatch</code> and <code>PatternMatch</code> parameters.</li>
     * <li>The pagination feature is not yet publicly available and will be enabled after the kernel is ready. Currently, there is no pagination limit on the returned results.</li>
     * <li><code>PolarFsInstanceId</code> is a required parameter used to specify the Polarlakebase instance to query.</li>
     * <li>Optional parameters such as <code>QuotaNameMatch</code> and <code>PatternMatch</code> can be used to further filter the matching quota rules.</li>
     * <li>The returned data includes but is not limited to the total number of quota rules, the number of rules on the current page, and specific rule details (such as rule ID, name, description, and capacity limit).</li>
     * </ul>
     * 
     * @param request the request parameters of DescribePolarFsQuota  DescribePolarFsQuotaRequest
     * @return DescribePolarFsQuotaResponse
     */
    CompletableFuture<DescribePolarFsQuotaResponse> describePolarFsQuota(DescribePolarFsQuotaRequest request);

    /**
     * @param request the request parameters of DescribePolarFsQuotaList  DescribePolarFsQuotaListRequest
     * @return DescribePolarFsQuotaListResponse
     */
    CompletableFuture<DescribePolarFsQuotaListResponse> describePolarFsQuotaList(DescribePolarFsQuotaListRequest request);

    /**
     * <b>description</b> :
     * <p><em>Note:</em>*
     * This API operation is deprecated. Use <a href="https://help.aliyun.com/document_detail/2778837.html">Query the configurations of DAS Enterprise Edition</a> instead.</p>
     * 
     * @param request the request parameters of DescribePolarSQLCollectorPolicy  DescribePolarSQLCollectorPolicyRequest
     * @return DescribePolarSQLCollectorPolicyResponse
     */
    CompletableFuture<DescribePolarSQLCollectorPolicyResponse> describePolarSQLCollectorPolicy(DescribePolarSQLCollectorPolicyRequest request);

    /**
     * @param request the request parameters of DescribeRateLimitPolicy  DescribeRateLimitPolicyRequest
     * @return DescribeRateLimitPolicyResponse
     */
    CompletableFuture<DescribeRateLimitPolicyResponse> describeRateLimitPolicy(DescribeRateLimitPolicyRequest request);

    /**
     * @param request the request parameters of DescribeRdsVSwitchs  DescribeRdsVSwitchsRequest
     * @return DescribeRdsVSwitchsResponse
     */
    CompletableFuture<DescribeRdsVSwitchsResponse> describeRdsVSwitchs(DescribeRdsVSwitchsRequest request);

    /**
     * @param request the request parameters of DescribeRdsVpcs  DescribeRdsVpcsRequest
     * @return DescribeRdsVpcsResponse
     */
    CompletableFuture<DescribeRdsVpcsResponse> describeRdsVpcs(DescribeRdsVpcsRequest request);

    /**
     * @param request the request parameters of DescribeRegions  DescribeRegionsRequest
     * @return DescribeRegionsResponse
     */
    CompletableFuture<DescribeRegionsResponse> describeRegions(DescribeRegionsRequest request);

    /**
     * @param request the request parameters of DescribeReplicationSlots  DescribeReplicationSlotsRequest
     * @return DescribeReplicationSlotsResponse
     */
    CompletableFuture<DescribeReplicationSlotsResponse> describeReplicationSlots(DescribeReplicationSlotsRequest request);

    /**
     * @param request the request parameters of DescribeResourcePackages  DescribeResourcePackagesRequest
     * @return DescribeResourcePackagesResponse
     */
    CompletableFuture<DescribeResourcePackagesResponse> describeResourcePackages(DescribeResourcePackagesRequest request);

    /**
     * @param request the request parameters of DescribeSQLExplorerPolicy  DescribeSQLExplorerPolicyRequest
     * @return DescribeSQLExplorerPolicyResponse
     */
    CompletableFuture<DescribeSQLExplorerPolicyResponse> describeSQLExplorerPolicy(DescribeSQLExplorerPolicyRequest request);

    /**
     * @param request the request parameters of DescribeSQLExplorerRetention  DescribeSQLExplorerRetentionRequest
     * @return DescribeSQLExplorerRetentionResponse
     */
    CompletableFuture<DescribeSQLExplorerRetentionResponse> describeSQLExplorerRetention(DescribeSQLExplorerRetentionRequest request);

    /**
     * @param request the request parameters of DescribeSQLRateLimitingRules  DescribeSQLRateLimitingRulesRequest
     * @return DescribeSQLRateLimitingRulesResponse
     */
    CompletableFuture<DescribeSQLRateLimitingRulesResponse> describeSQLRateLimitingRules(DescribeSQLRateLimitingRulesRequest request);

    /**
     * @param request the request parameters of DescribeScheduleTasks  DescribeScheduleTasksRequest
     * @return DescribeScheduleTasksResponse
     */
    CompletableFuture<DescribeScheduleTasksResponse> describeScheduleTasks(DescribeScheduleTasksRequest request);

    /**
     * <b>description</b> :
     * <p>Queries the parameter modification history of PolarDB Search. Before you begin, ensure that the target cluster is a PolarDB for MySQL cluster and intelligent search (PolarSearch) is enabled. If PolarSearch is not enabled, log on to the PolarDB console, go to the cluster list, open the Basic Information page of the target cluster, click Add or Remove Node in the Database Nodes section, and add a search node. For more information, see <a href="https://www.alibabacloud.com/help/en/polardb/polardb-for-mysql/user-guide/guidelines-for-using-polarsearch">Guidelines for using PolarSearch</a>.</p>
     * 
     * @param request the request parameters of DescribeSearchModifyParameterLog  DescribeSearchModifyParameterLogRequest
     * @return DescribeSearchModifyParameterLogResponse
     */
    CompletableFuture<DescribeSearchModifyParameterLogResponse> describeSearchModifyParameterLog(DescribeSearchModifyParameterLogRequest request);

    /**
     * @param request the request parameters of DescribeSearchParameters  DescribeSearchParametersRequest
     * @return DescribeSearchParametersResponse
     */
    CompletableFuture<DescribeSearchParametersResponse> describeSearchParameters(DescribeSearchParametersRequest request);

    /**
     * <b>description</b> :
     * <p>Locates the associated Search cluster by using the DBClusterId of the parent PolarDB primary cluster. The DBClusterId parameter does not accept a Search cluster ID. Search Serverless is independent of DB Serverless. This operation does not affect the configurations, enabling status, or orders of the database. You cannot call this operation to manage Search Serverless for clusters that do not contain Search nodes.</p>
     * <ul>
     * <li>Switchs=1: Enabled. ScaleMin and ScaleMax indicate the current saved lower and upper limits of elastic PCUs for Search. The current sensitivity and CPU scale-up and scale-down thresholds are also returned.</li>
     * <li>Switchs=0: Disabled. ScaleMin returns 0, and ScaleMax returns the maximum allowed elastic PCUs for the instance, which serves as a configuration reference for enabling the feature and does not indicate that the feature is enabled. Advanced configuration fields may not be returned in this case.</li>
     * <li>TraditionalScaleMaxThreshold: The maximum allowed additional elastic PCUs for the current instance. This value is returned regardless of whether the feature is enabled or disabled, and can be used for validation when setting or modifying ScaleMax. The value is determined based on global configurations, customer UID policies, and instance configurations. Instance configurations take precedence over UID policies, and UID policies take precedence over global configurations.
     * The enabling status must be determined based on the Switchs parameter. ScaleMin, ScaleMax, and TraditionalScaleMaxThreshold do not represent the real-time PCU usage and do not include defined specifications. The query results do not indicate the execution progress of background tasks.</li>
     * </ul>
     * 
     * @param request the request parameters of DescribeSearchServerlessConf  DescribeSearchServerlessConfRequest
     * @return DescribeSearchServerlessConfResponse
     */
    CompletableFuture<DescribeSearchServerlessConfResponse> describeSearchServerlessConf(DescribeSearchServerlessConfRequest request);

    /**
     * @param request the request parameters of DescribeSharedBackups  DescribeSharedBackupsRequest
     * @return DescribeSharedBackupsResponse
     */
    CompletableFuture<DescribeSharedBackupsResponse> describeSharedBackups(DescribeSharedBackupsRequest request);

    /**
     * <b>description</b> :
     * <blockquote>
     * <ul>
     * <li><p>This operation is supported only for PolarDB for MySQL clusters.</p>
     * </li>
     * <li><p>For PolarDB for PostgreSQL and PolarDB for PostgreSQL (Oracle Compatible) clusters, use the <a href="https://help.aliyun.com/document_detail/2922426.html">DAS API to query slow log records</a>.</p>
     * </li>
     * <li><p>Starting September 1, 2024, the value of the <code>SQLHash</code> field will change due to an optimization of the SQL templating algorithm. For more information, see <a href="~~2845725~~">[Notice] Optimization of the templating algorithm for slow SQL queries</a>.</p>
     * </li>
     * </ul>
     * </blockquote>
     * 
     * @param request the request parameters of DescribeSlowLogRecords  DescribeSlowLogRecordsRequest
     * @return DescribeSlowLogRecordsResponse
     */
    CompletableFuture<DescribeSlowLogRecordsResponse> describeSlowLogRecords(DescribeSlowLogRecordsRequest request);

    /**
     * <b>description</b> :
     * <blockquote>
     * <ul>
     * <li>This operation is supported only by PolarDB for MySQL.</li>
     * <li>Starting September 1, 2024, the value of the SQLHash field will change when you call this operation due to the optimization of the SQL template algorithm. For more information, see <a href="https://help.aliyun.com/document_detail/2845725.html">Notice on the optimization of the SQL template algorithm for slow SQL queries</a>.</li>
     * </ul>
     * </blockquote>
     * 
     * @param request the request parameters of DescribeSlowLogs  DescribeSlowLogsRequest
     * @return DescribeSlowLogsResponse
     */
    CompletableFuture<DescribeSlowLogsResponse> describeSlowLogs(DescribeSlowLogsRequest request);

    /**
     * <b>description</b> :
     * <blockquote>
     * <p>This operation is supported only in regions where the endpoint is polardb.aliyuncs.com.</p>
     * </blockquote>
     * 
     * @param request the request parameters of DescribeStoragePlan  DescribeStoragePlanRequest
     * @return DescribeStoragePlanResponse
     */
    CompletableFuture<DescribeStoragePlanResponse> describeStoragePlan(DescribeStoragePlanRequest request);

    /**
     * <b>description</b> :
     * <p>You can view tasks generated by directly calling an API operation such as <a href="https://help.aliyun.com/document_detail/98169.html">CreateDBCluster</a>, or tasks generated when the system calls the corresponding API operation while you use a feature in the PolarDB console, such as <a href="https://help.aliyun.com/document_detail/58769.html">creating a cluster</a>.</p>
     * <ul>
     * <li>Currently, you can view only the progress details of tasks generated when creating a cluster, that is, when the <a href="https://help.aliyun.com/document_detail/98169.html">CreateDBCluster</a> operation is called and the <code>CreationOption</code> parameter is not set to <code>CreateGdnStandby</code>.</li>
     * </ul>
     * 
     * @param request the request parameters of DescribeTasks  DescribeTasksRequest
     * @return DescribeTasksResponse
     */
    CompletableFuture<DescribeTasksResponse> describeTasks(DescribeTasksRequest request);

    /**
     * @param request the request parameters of DescribeUpgradeReport  DescribeUpgradeReportRequest
     * @return DescribeUpgradeReportResponse
     */
    CompletableFuture<DescribeUpgradeReportResponse> describeUpgradeReport(DescribeUpgradeReportRequest request);

    /**
     * @param request the request parameters of DescribeUserEncryptionKeyList  DescribeUserEncryptionKeyListRequest
     * @return DescribeUserEncryptionKeyListResponse
     */
    CompletableFuture<DescribeUserEncryptionKeyListResponse> describeUserEncryptionKeyList(DescribeUserEncryptionKeyListRequest request);

    /**
     * @param request the request parameters of DescribeVSwitchList  DescribeVSwitchListRequest
     * @return DescribeVSwitchListResponse
     */
    CompletableFuture<DescribeVSwitchListResponse> describeVSwitchList(DescribeVSwitchListRequest request);

    /**
     * @param request the request parameters of DescribeVSwitches  DescribeVSwitchesRequest
     * @return DescribeVSwitchesResponse
     */
    CompletableFuture<DescribeVSwitchesResponse> describeVSwitches(DescribeVSwitchesRequest request);

    /**
     * @param request the request parameters of DescribeVpcs  DescribeVpcsRequest
     * @return DescribeVpcsResponse
     */
    CompletableFuture<DescribeVpcsResponse> describeVpcs(DescribeVpcsRequest request);

    /**
     * @param request the request parameters of DescribeZones  DescribeZonesRequest
     * @return DescribeZonesResponse
     */
    CompletableFuture<DescribeZonesResponse> describeZones(DescribeZonesRequest request);

    /**
     * @param request the request parameters of DisableDBClusterCTable  DisableDBClusterCTableRequest
     * @return DisableDBClusterCTableResponse
     */
    CompletableFuture<DisableDBClusterCTableResponse> disableDBClusterCTable(DisableDBClusterCTableRequest request);

    /**
     * @param request the request parameters of DisableDBClusterDocumentDB  DisableDBClusterDocumentDBRequest
     * @return DisableDBClusterDocumentDBResponse
     */
    CompletableFuture<DisableDBClusterDocumentDBResponse> disableDBClusterDocumentDB(DisableDBClusterDocumentDBRequest request);

    /**
     * @param request the request parameters of DisableDBClusterDynamoDB  DisableDBClusterDynamoDBRequest
     * @return DisableDBClusterDynamoDBResponse
     */
    CompletableFuture<DisableDBClusterDynamoDBResponse> disableDBClusterDynamoDB(DisableDBClusterDynamoDBRequest request);

    /**
     * <b>description</b> :
     * <h2>Before you begin</h2>
     * <p>Cluster status constraints: The cluster must be in the Running state. After Orca is enabled, you must wait for the status transition to complete (about 2 minutes) before calling this API operation. You can call the DescribeDBClusterAttribute operation to query DBClusterStatus.</p>
     * <h2>Before you begin</h2>
     * <p>Before you call this operation, make sure that Orca is enabled for the cluster by calling the EnableDBClusterOrca operation, and add the associated API link.</p>
     * 
     * @param request the request parameters of DisableDBClusterOrca  DisableDBClusterOrcaRequest
     * @return DisableDBClusterOrcaResponse
     */
    CompletableFuture<DisableDBClusterOrcaResponse> disableDBClusterOrca(DisableDBClusterOrcaRequest request);

    /**
     * @param request the request parameters of DisableDBClusterServerless  DisableDBClusterServerlessRequest
     * @return DisableDBClusterServerlessResponse
     */
    CompletableFuture<DisableDBClusterServerlessResponse> disableDBClusterServerless(DisableDBClusterServerlessRequest request);

    /**
     * <b>description</b> :
     * <h2>Description</h2>
     * <p>Call the<code>DisablePolarClawChannel</code> API to disable a PolarClaw channel for a specific application. Before you perform this operation, make sure you have the target channel ID and the application ID.</p>
     * 
     * @param request the request parameters of DisablePolarClawChannel  DisablePolarClawChannelRequest
     * @return DisablePolarClawChannelResponse
     */
    CompletableFuture<DisablePolarClawChannelResponse> disablePolarClawChannel(DisablePolarClawChannelRequest request);

    /**
     * @param request the request parameters of DisablePolarClawCronJob  DisablePolarClawCronJobRequest
     * @return DisablePolarClawCronJobResponse
     */
    CompletableFuture<DisablePolarClawCronJobResponse> disablePolarClawCronJob(DisablePolarClawCronJobRequest request);

    /**
     * @param request the request parameters of DisablePolarClawPlugin  DisablePolarClawPluginRequest
     * @return DisablePolarClawPluginResponse
     */
    CompletableFuture<DisablePolarClawPluginResponse> disablePolarClawPlugin(DisablePolarClawPluginRequest request);

    /**
     * <b>description</b> :
     * <p>Locates the associated Search cluster by using the DBClusterId of the parent PolarDB primary cluster. DBClusterId does not accept a Search cluster ID. Search Serverless is independent of DB Serverless. This operation does not affect the configuration, enabling status, or orders of the database. You cannot call this operation to manage Search Serverless for clusters that do not contain Search nodes.
     * The disable operation reclaims the additional elastic resources of Search nodes, while the defined specifications remain unchanged. Perform this operation during off-peak hours. A successful response does not indicate that the resources of all nodes have been immediately reclaimed.
     * This operation only disables Search Serverless and does not disable DB Serverless. If the console provides an entry to disable both the database and Search, you must call the disable operations for the database and Search separately. You can query the enabling status of Search Serverless by using the Switchs parameter of DescribeSearchServerlessConf.</p>
     * 
     * @param request the request parameters of DisableSearchServerless  DisableSearchServerlessRequest
     * @return DisableSearchServerlessResponse
     */
    CompletableFuture<DisableSearchServerlessResponse> disableSearchServerless(DisableSearchServerlessRequest request);

    /**
     * <b>description</b> :
     * <p>Instructions to invoke: prerequisites section: Specifies the resource type that DBClusterId must point to, the API used to create the resource, the ID format requirements, and the relationship and Scenarios of RelativeDBClusterId and DBClusterId.</p>
     * 
     * @param request the request parameters of EnableAIDBClusterDatasetService  EnableAIDBClusterDatasetServiceRequest
     * @return EnableAIDBClusterDatasetServiceResponse
     */
    CompletableFuture<EnableAIDBClusterDatasetServiceResponse> enableAIDBClusterDatasetService(EnableAIDBClusterDatasetServiceRequest request);

    /**
     * @param request the request parameters of EnableDBClusterCTable  EnableDBClusterCTableRequest
     * @return EnableDBClusterCTableResponse
     */
    CompletableFuture<EnableDBClusterCTableResponse> enableDBClusterCTable(EnableDBClusterCTableRequest request);

    /**
     * @param request the request parameters of EnableDBClusterDocumentDB  EnableDBClusterDocumentDBRequest
     * @return EnableDBClusterDocumentDBResponse
     */
    CompletableFuture<EnableDBClusterDocumentDBResponse> enableDBClusterDocumentDB(EnableDBClusterDocumentDBRequest request);

    /**
     * @param request the request parameters of EnableDBClusterDynamoDB  EnableDBClusterDynamoDBRequest
     * @return EnableDBClusterDynamoDBResponse
     */
    CompletableFuture<EnableDBClusterDynamoDBResponse> enableDBClusterDynamoDB(EnableDBClusterDynamoDBRequest request);

    /**
     * @param request the request parameters of EnableDBClusterOrca  EnableDBClusterOrcaRequest
     * @return EnableDBClusterOrcaResponse
     */
    CompletableFuture<EnableDBClusterOrcaResponse> enableDBClusterOrca(EnableDBClusterOrcaRequest request);

    /**
     * @param request the request parameters of EnableDBClusterServerless  EnableDBClusterServerlessRequest
     * @return EnableDBClusterServerlessResponse
     */
    CompletableFuture<EnableDBClusterServerlessResponse> enableDBClusterServerless(EnableDBClusterServerlessRequest request);

    /**
     * @param request the request parameters of EnableFirewallRules  EnableFirewallRulesRequest
     * @return EnableFirewallRulesResponse
     */
    CompletableFuture<EnableFirewallRulesResponse> enableFirewallRules(EnableFirewallRulesRequest request);

    /**
     * @param request the request parameters of EnablePolarClawChannel  EnablePolarClawChannelRequest
     * @return EnablePolarClawChannelResponse
     */
    CompletableFuture<EnablePolarClawChannelResponse> enablePolarClawChannel(EnablePolarClawChannelRequest request);

    /**
     * <b>description</b> :
     * <h2>Request</h2>
     * <p>This operation enables a cron job in a PolarClaw application to run tasks on a schedule. Specify the correct <code>ApplicationId</code> to associate the job with the target application.</p>
     * 
     * @param request the request parameters of EnablePolarClawCronJob  EnablePolarClawCronJobRequest
     * @return EnablePolarClawCronJobResponse
     */
    CompletableFuture<EnablePolarClawCronJobResponse> enablePolarClawCronJob(EnablePolarClawCronJobRequest request);

    /**
     * @param request the request parameters of EnablePolarClawPlugin  EnablePolarClawPluginRequest
     * @return EnablePolarClawPluginResponse
     */
    CompletableFuture<EnablePolarClawPluginResponse> enablePolarClawPlugin(EnablePolarClawPluginRequest request);

    /**
     * @param request the request parameters of EnableSQLRateLimitingRules  EnableSQLRateLimitingRulesRequest
     * @return EnableSQLRateLimitingRulesResponse
     */
    CompletableFuture<EnableSQLRateLimitingRulesResponse> enableSQLRateLimitingRules(EnableSQLRateLimitingRulesRequest request);

    /**
     * <b>description</b> :
     * <p>Locates the associated Search cluster by using the DBClusterId of the parent PolarDB primary cluster. The DBClusterId parameter does not accept a Search cluster ID. Search Serverless is independent of DB Serverless. This operation does not affect the configurations, enabling status, or orders of the database. You cannot call this operation to manage Search Serverless for clusters that do not contain Search nodes.
     * You must specify both ScaleMin and ScaleMax. The upper and lower limits specify the additional elastic PCUs outside the defined specifications and do not include the defined specifications.</p>
     * <ul>
     * <li>If both ScaleMin and ScaleMax are set to 0, the operation returns a success response without enabling Search Serverless. If Search Serverless is already enabled, this call does not disable it.</li>
     * <li>If the valid upper and lower limits are not both 0, the enabling operation is submitted. You can also specify the sensitivity, CPU scale-up threshold, and CPU scale-down threshold.</li>
     * <li>To modify the configurations after Search Serverless is enabled, call ModifySearchServerlessConf. To disable Search Serverless, call DisableSearchServerless.
     * A success response does not indicate that the node resources are immediately adjusted. You can call DescribeSearchServerlessConf to query the enabling status and configurations of Search Serverless.</li>
     * </ul>
     * 
     * @param request the request parameters of EnableSearchServerless  EnableSearchServerlessRequest
     * @return EnableSearchServerlessResponse
     */
    CompletableFuture<EnableSearchServerlessResponse> enableSearchServerless(EnableSearchServerlessRequest request);

    /**
     * @param request the request parameters of EvaluateRegionResource  EvaluateRegionResourceRequest
     * @return EvaluateRegionResourceResponse
     */
    CompletableFuture<EvaluateRegionResourceResponse> evaluateRegionResource(EvaluateRegionResourceRequest request);

    /**
     * @param request the request parameters of ExecuteCrossCloudOpenAPI  ExecuteCrossCloudOpenAPIRequest
     * @return ExecuteCrossCloudOpenAPIResponse
     */
    CompletableFuture<ExecuteCrossCloudOpenAPIResponse> executeCrossCloudOpenAPI(ExecuteCrossCloudOpenAPIRequest request);

    /**
     * @param request the request parameters of FailoverDBCluster  FailoverDBClusterRequest
     * @return FailoverDBClusterResponse
     */
    CompletableFuture<FailoverDBClusterResponse> failoverDBCluster(FailoverDBClusterRequest request);

    /**
     * <b>description</b> :
     * <p>Switches the primary node of an edge cloud cluster. This operation applies only to edge clusters deployed through MyBase or ENS infrastructure. You can call DescribeEdgeCloudRegion to query edge regions and call DescribeDBClustersZonal to obtain the edge cluster ID. For standard PolarDB clusters, use FailoverDBCluster.</p>
     * <h2>Before you begin</h2>
     * <p>Complete the prerequisites. Note that this API applies only to edge clusters deployed through MyBase or ENS, specify the method to obtain edge clusters, and state that standard clusters should use FailoverDBCluster.</p>
     * 
     * @param request the request parameters of FailoverDBClusterZonal  FailoverDBClusterZonalRequest
     * @return FailoverDBClusterZonalResponse
     */
    CompletableFuture<FailoverDBClusterZonalResponse> failoverDBClusterZonal(FailoverDBClusterZonalRequest request);

    /**
     * @param request the request parameters of GenerateUpgradeReportForSyncClone  GenerateUpgradeReportForSyncCloneRequest
     * @return GenerateUpgradeReportForSyncCloneResponse
     */
    CompletableFuture<GenerateUpgradeReportForSyncCloneResponse> generateUpgradeReportForSyncClone(GenerateUpgradeReportForSyncCloneRequest request);

    /**
     * <b>description</b> :
     * <p>Retrieves the token required for mounting a Lakebase tenant. Only PolarFS instances whose CreationCategory is basic (Basic Edition) are supported. The server verifies the instance category before calling the backend, and returns OperationDenied.PolarFsCategory for other categories. Before calling this operation, provide PolarFsInstanceId and specify the associated DBClusterId, mount subdirectory, and tenant identifier as needed.</p>
     * 
     * @param request the request parameters of GetLakebaseTenantToken  GetLakebaseTenantTokenRequest
     * @return GetLakebaseTenantTokenResponse
     */
    CompletableFuture<GetLakebaseTenantTokenResponse> getLakebaseTenantToken(GetLakebaseTenantTokenRequest request);

    /**
     * @param request the request parameters of GetPolarAgent  GetPolarAgentRequest
     * @return GetPolarAgentResponse
     */
    CompletableFuture<GetPolarAgentResponse> getPolarAgent(GetPolarAgentRequest request);

    ResponseIterable<GetPolarAgentResponseBody> getPolarAgentWithResponseIterable(GetPolarAgentRequest request);

    /**
     * @param request the request parameters of GetPolarClawConfig  GetPolarClawConfigRequest
     * @return GetPolarClawConfigResponse
     */
    CompletableFuture<GetPolarClawConfigResponse> getPolarClawConfig(GetPolarClawConfigRequest request);

    /**
     * <b>description</b> :
     * <h2>Request description</h2>
     * <p>This operation sets file quota rules for specific directories in a Polarlakebase instance. By configuring the <code>FilePathQuotas</code> parameter, you can specify the directories to which the quota rules apply and their related attributes. Note that when you use <code>FilePathId</code> to specify a directory, ensure that the path is an absolute path starting from the root directory rather than a mount point path. Additionally, you can use the <code>Strategy</code> parameter to control how the rules take effect on existing files. By default, the rules take effect only when no rules exist.</p>
     * <h3>Important notes</h3>
     * <ul>
     * <li>The maximum length of the <code>FilePathQuotas</code> list is 21.</li>
     * <li>To apply rules to multi-level subdirectories under <code>FilePathId</code>, set the <code>MaxDepth</code> parameter. To traverse to the deepest level, set this value to 0.</li>
     * </ul>
     * 
     * @param request the request parameters of GetPolarClawSkillRegion  GetPolarClawSkillRegionRequest
     * @return GetPolarClawSkillRegionResponse
     */
    CompletableFuture<GetPolarClawSkillRegionResponse> getPolarClawSkillRegion(GetPolarClawSkillRegionRequest request);

    /**
     * <b>description</b> :
     * <blockquote>
     * <ul>
     * <li>An account can be associated with one or more databases.</li>
     * <li>If the target account already has access permissions for the specified database, the request succeeds directly.</li>
     * <li>The cluster must be in the Running state. Otherwise, the operation failed.</li>
     * <li>Only PolarDB for MySQL is supported.</li>
     * <li>Privileged accounts have permissions on all databases in the cluster by default and do not require authorization.</li>
     * </ul>
     * </blockquote>
     * 
     * @param request the request parameters of GrantAccountPrivilege  GrantAccountPrivilegeRequest
     * @return GrantAccountPrivilegeResponse
     */
    CompletableFuture<GrantAccountPrivilegeResponse> grantAccountPrivilege(GrantAccountPrivilegeRequest request);

    /**
     * @param request the request parameters of GrantAccountPrivilegeZonal  GrantAccountPrivilegeZonalRequest
     * @return GrantAccountPrivilegeZonalResponse
     */
    CompletableFuture<GrantAccountPrivilegeZonalResponse> grantAccountPrivilegeZonal(GrantAccountPrivilegeZonalRequest request);

    /**
     * @param request the request parameters of InstallPolarClawPlugin  InstallPolarClawPluginRequest
     * @return InstallPolarClawPluginResponse
     */
    CompletableFuture<InstallPolarClawPluginResponse> installPolarClawPlugin(InstallPolarClawPluginRequest request);

    /**
     * @param request the request parameters of InstallPolarClawSkill  InstallPolarClawSkillRequest
     * @return InstallPolarClawSkillResponse
     */
    CompletableFuture<InstallPolarClawSkillResponse> installPolarClawSkill(InstallPolarClawSkillRequest request);

    /**
     * @param request the request parameters of ListLakebaseS3Accounts  ListLakebaseS3AccountsRequest
     * @return ListLakebaseS3AccountsResponse
     */
    CompletableFuture<ListLakebaseS3AccountsResponse> listLakebaseS3Accounts(ListLakebaseS3AccountsRequest request);

    /**
     * @param request the request parameters of ListOrders  ListOrdersRequest
     * @return ListOrdersResponse
     */
    CompletableFuture<ListOrdersResponse> listOrders(ListOrdersRequest request);

    /**
     * @param request the request parameters of ListPolarClawBindings  ListPolarClawBindingsRequest
     * @return ListPolarClawBindingsResponse
     */
    CompletableFuture<ListPolarClawBindingsResponse> listPolarClawBindings(ListPolarClawBindingsRequest request);

    /**
     * @param request the request parameters of ListPolarClawDevicePairs  ListPolarClawDevicePairsRequest
     * @return ListPolarClawDevicePairsResponse
     */
    CompletableFuture<ListPolarClawDevicePairsResponse> listPolarClawDevicePairs(ListPolarClawDevicePairsRequest request);

    /**
     * @param request the request parameters of ListTagResources  ListTagResourcesRequest
     * @return ListTagResourcesResponse
     */
    CompletableFuture<ListTagResourcesResponse> listTagResources(ListTagResourcesRequest request);

    /**
     * @param request the request parameters of ListTagResourcesForRegion  ListTagResourcesForRegionRequest
     * @return ListTagResourcesForRegionResponse
     */
    CompletableFuture<ListTagResourcesForRegionResponse> listTagResourcesForRegion(ListTagResourcesForRegionRequest request);

    /**
     * <b>description</b> :
     * <h2>Before you begin</h2>
     * <p>Prerequisites: You must obtain the application ID of an application whose ApplicationType is polardb_polarclaw by calling the DescribeApplications operation. The call chain is DescribeApplications(RegionId) → LoginPolarClawChannel(ApplicationId, ChannelId).</p>
     * 
     * @param request the request parameters of LoginPolarClawChannel  LoginPolarClawChannelRequest
     * @return LoginPolarClawChannelResponse
     */
    CompletableFuture<LoginPolarClawChannelResponse> loginPolarClawChannel(LoginPolarClawChannelRequest request);

    /**
     * @param request the request parameters of ManuallyStartDBCluster  ManuallyStartDBClusterRequest
     * @return ManuallyStartDBClusterResponse
     */
    CompletableFuture<ManuallyStartDBClusterResponse> manuallyStartDBCluster(ManuallyStartDBClusterRequest request);

    /**
     * @param request the request parameters of ModifyAIDBClusterDescription  ModifyAIDBClusterDescriptionRequest
     * @return ModifyAIDBClusterDescriptionResponse
     */
    CompletableFuture<ModifyAIDBClusterDescriptionResponse> modifyAIDBClusterDescription(ModifyAIDBClusterDescriptionRequest request);

    /**
     * @param request the request parameters of ModifyAIDBClusterModel  ModifyAIDBClusterModelRequest
     * @return ModifyAIDBClusterModelResponse
     */
    CompletableFuture<ModifyAIDBClusterModelResponse> modifyAIDBClusterModel(ModifyAIDBClusterModelRequest request);

    /**
     * <b>description</b> :
     * <h2>Before you begin</h2>
     * <p>Refer to the Prerequisites section in the API reference. Before you invoke ModifyAIDBClusterTask, you must create a training node and obtain the node ID by invoking CreateAIDBClusterTask.</p>
     * 
     * @param request the request parameters of ModifyAIDBClusterTask  ModifyAIDBClusterTaskRequest
     * @return ModifyAIDBClusterTaskResponse
     */
    CompletableFuture<ModifyAIDBClusterTaskResponse> modifyAIDBClusterTask(ModifyAIDBClusterTaskRequest request);

    /**
     * @param request the request parameters of ModifyAccountDescription  ModifyAccountDescriptionRequest
     * @return ModifyAccountDescriptionResponse
     */
    CompletableFuture<ModifyAccountDescriptionResponse> modifyAccountDescription(ModifyAccountDescriptionRequest request);

    /**
     * @param request the request parameters of ModifyAccountDescriptionZonal  ModifyAccountDescriptionZonalRequest
     * @return ModifyAccountDescriptionZonalResponse
     */
    CompletableFuture<ModifyAccountDescriptionZonalResponse> modifyAccountDescriptionZonal(ModifyAccountDescriptionZonalRequest request);

    /**
     * <b>description</b> :
     * <p>Modifies the lock status of an account. Prerequisites: The target cluster must be a PolarDB for PostgreSQL cluster (DBType=PostgreSQL) and its status must be Running (DBClusterStatus=Running). You can call the DescribeDBClusters operation to verify the engine type and status. Calling this operation on a MySQL cluster may return the InvalidDBType.Malformed error (HTTP 400). Calling this operation on a cluster in a non-Running state, such as Creating or Stopped, may return the OperationDenied.DBClusterStatus error (HTTP 403).</p>
     * 
     * @param request the request parameters of ModifyAccountLockState  ModifyAccountLockStateRequest
     * @return ModifyAccountLockStateResponse
     */
    CompletableFuture<ModifyAccountLockStateResponse> modifyAccountLockState(ModifyAccountLockStateRequest request);

    /**
     * @param request the request parameters of ModifyAccountPassword  ModifyAccountPasswordRequest
     * @return ModifyAccountPasswordResponse
     */
    CompletableFuture<ModifyAccountPasswordResponse> modifyAccountPassword(ModifyAccountPasswordRequest request);

    /**
     * @param request the request parameters of ModifyAccountPasswordZonal  ModifyAccountPasswordZonalRequest
     * @return ModifyAccountPasswordZonalResponse
     */
    CompletableFuture<ModifyAccountPasswordZonalResponse> modifyAccountPasswordZonal(ModifyAccountPasswordZonalRequest request);

    /**
     * @param request the request parameters of ModifyActiveOperationMaintainConf  ModifyActiveOperationMaintainConfRequest
     * @return ModifyActiveOperationMaintainConfResponse
     */
    CompletableFuture<ModifyActiveOperationMaintainConfResponse> modifyActiveOperationMaintainConf(ModifyActiveOperationMaintainConfRequest request);

    /**
     * @param request the request parameters of ModifyActiveOperationTasks  ModifyActiveOperationTasksRequest
     * @return ModifyActiveOperationTasksResponse
     */
    CompletableFuture<ModifyActiveOperationTasksResponse> modifyActiveOperationTasks(ModifyActiveOperationTasksRequest request);

    /**
     * @param request the request parameters of ModifyAgenticDBProjectHistoryRetention  ModifyAgenticDBProjectHistoryRetentionRequest
     * @return ModifyAgenticDBProjectHistoryRetentionResponse
     */
    CompletableFuture<ModifyAgenticDBProjectHistoryRetentionResponse> modifyAgenticDBProjectHistoryRetention(ModifyAgenticDBProjectHistoryRetentionRequest request);

    /**
     * @param request the request parameters of ModifyApplicationBackupPolicy  ModifyApplicationBackupPolicyRequest
     * @return ModifyApplicationBackupPolicyResponse
     */
    CompletableFuture<ModifyApplicationBackupPolicyResponse> modifyApplicationBackupPolicy(ModifyApplicationBackupPolicyRequest request);

    /**
     * @param request the request parameters of ModifyApplicationDescription  ModifyApplicationDescriptionRequest
     * @return ModifyApplicationDescriptionResponse
     */
    CompletableFuture<ModifyApplicationDescriptionResponse> modifyApplicationDescription(ModifyApplicationDescriptionRequest request);

    /**
     * @param request the request parameters of ModifyApplicationEndpointAddress  ModifyApplicationEndpointAddressRequest
     * @return ModifyApplicationEndpointAddressResponse
     */
    CompletableFuture<ModifyApplicationEndpointAddressResponse> modifyApplicationEndpointAddress(ModifyApplicationEndpointAddressRequest request);

    /**
     * @param request the request parameters of ModifyApplicationParameter  ModifyApplicationParameterRequest
     * @return ModifyApplicationParameterResponse
     */
    CompletableFuture<ModifyApplicationParameterResponse> modifyApplicationParameter(ModifyApplicationParameterRequest request);

    /**
     * @param request the request parameters of ModifyApplicationPrompt  ModifyApplicationPromptRequest
     * @return ModifyApplicationPromptResponse
     */
    CompletableFuture<ModifyApplicationPromptResponse> modifyApplicationPrompt(ModifyApplicationPromptRequest request);

    /**
     * @param request the request parameters of ModifyApplicationSSL  ModifyApplicationSSLRequest
     * @return ModifyApplicationSSLResponse
     */
    CompletableFuture<ModifyApplicationSSLResponse> modifyApplicationSSL(ModifyApplicationSSLRequest request);

    /**
     * <b>description</b> :
     * <p>Before you begin: This operation applies only to applications whose Category is set to serverless. You can call DescribeApplicationAttribute and check the Category field in the response to confirm the application type. Usage notes: This operation applies only to applications whose Category is set to serverless. You can check the Category field returned by the DescribeApplicationAttribute API operation to confirm the application type.</p>
     * 
     * @param request the request parameters of ModifyApplicationServerlessConf  ModifyApplicationServerlessConfRequest
     * @return ModifyApplicationServerlessConfResponse
     */
    CompletableFuture<ModifyApplicationServerlessConfResponse> modifyApplicationServerlessConf(ModifyApplicationServerlessConfRequest request);

    /**
     * @param request the request parameters of ModifyApplicationWhitelist  ModifyApplicationWhitelistRequest
     * @return ModifyApplicationWhitelistResponse
     */
    CompletableFuture<ModifyApplicationWhitelistResponse> modifyApplicationWhitelist(ModifyApplicationWhitelistRequest request);

    /**
     * <b>description</b> :
     * <p>Modifies the auto-renewal settings for a subscription PolarDB cluster. The target cluster must be a subscription cluster. For a pay-as-you-go cluster, you must first call the TransformDBClusterPayType operation to change the billing method before calling this operation. Usage notes: Prerequisites: If the cluster uses the pay-as-you-go billing method, you must first call the TransformDBClusterPayType operation to change the billing method. A call chain diagram is provided.</p>
     * 
     * @param request the request parameters of ModifyAutoRenewAttribute  ModifyAutoRenewAttributeRequest
     * @return ModifyAutoRenewAttributeResponse
     */
    CompletableFuture<ModifyAutoRenewAttributeResponse> modifyAutoRenewAttribute(ModifyAutoRenewAttributeRequest request);

    /**
     * <b>description</b> :
     * <blockquote>
     * <p>You can also modify the automatic backup policy of a PolarDB cluster in the console. For more information, see <a href="https://help.aliyun.com/document_detail/280422.html">Backup settings</a>.</p>
     * </blockquote>
     * 
     * @param request the request parameters of ModifyBackupPolicy  ModifyBackupPolicyRequest
     * @return ModifyBackupPolicyResponse
     */
    CompletableFuture<ModifyBackupPolicyResponse> modifyBackupPolicy(ModifyBackupPolicyRequest request);

    /**
     * @param request the request parameters of ModifyBudgetPolicy  ModifyBudgetPolicyRequest
     * @return ModifyBudgetPolicyResponse
     */
    CompletableFuture<ModifyBudgetPolicyResponse> modifyBudgetPolicy(ModifyBudgetPolicyRequest request);

    /**
     * @param request the request parameters of ModifyConsumer  ModifyConsumerRequest
     * @return ModifyConsumerResponse
     */
    CompletableFuture<ModifyConsumerResponse> modifyConsumer(ModifyConsumerRequest request);

    /**
     * @param request the request parameters of ModifyConsumerGroup  ModifyConsumerGroupRequest
     * @return ModifyConsumerGroupResponse
     */
    CompletableFuture<ModifyConsumerGroupResponse> modifyConsumerGroup(ModifyConsumerGroupRequest request);

    /**
     * @param request the request parameters of ModifyCostRule  ModifyCostRuleRequest
     * @return ModifyCostRuleResponse
     */
    CompletableFuture<ModifyCostRuleResponse> modifyCostRule(ModifyCostRuleRequest request);

    /**
     * @param request the request parameters of ModifyCronJobPolicyServerless  ModifyCronJobPolicyServerlessRequest
     * @return ModifyCronJobPolicyServerlessResponse
     */
    CompletableFuture<ModifyCronJobPolicyServerlessResponse> modifyCronJobPolicyServerless(ModifyCronJobPolicyServerlessRequest request);

    /**
     * @param request the request parameters of ModifyDBCluster  ModifyDBClusterRequest
     * @return ModifyDBClusterResponse
     */
    CompletableFuture<ModifyDBClusterResponse> modifyDBCluster(ModifyDBClusterRequest request);

    /**
     * @param request the request parameters of ModifyDBClusterAccessWhitelist  ModifyDBClusterAccessWhitelistRequest
     * @return ModifyDBClusterAccessWhitelistResponse
     */
    CompletableFuture<ModifyDBClusterAccessWhitelistResponse> modifyDBClusterAccessWhitelist(ModifyDBClusterAccessWhitelistRequest request);

    /**
     * @param request the request parameters of ModifyDBClusterAndNodesParameters  ModifyDBClusterAndNodesParametersRequest
     * @return ModifyDBClusterAndNodesParametersResponse
     */
    CompletableFuture<ModifyDBClusterAndNodesParametersResponse> modifyDBClusterAndNodesParameters(ModifyDBClusterAndNodesParametersRequest request);

    /**
     * <b>description</b> :
     * <p>Modifies the high-availability mode of a cluster. Before you begin: The target cluster must be a PolarDB for MySQL cluster (DBType=MySQL) with DeployUnit set to Advanced. This operation is not applicable to PostgreSQL or Oracle clusters. Before you call this operation, you can call DescribeDBClusterAttribute to verify the DBType, DeployUnit, HotStandbyCluster, and ZoneIds values.</p>
     * 
     * @param request the request parameters of ModifyDBClusterArch  ModifyDBClusterArchRequest
     * @return ModifyDBClusterArchResponse
     */
    CompletableFuture<ModifyDBClusterArchResponse> modifyDBClusterArch(ModifyDBClusterArchRequest request);

    /**
     * <b>description</b> :
     * <p><em>Note:</em>* This API has been deprecated and is no longer maintained. We recommend that you use <a href="https://help.aliyun.com/document_detail/2778835.html">Enable or configure DAS Enterprise Edition</a>.</p>
     * <blockquote>
     * <p>If DAS Enterprise Edition is available in the region of the cluster, calling this API to enable SQL Audit automatically enables the latest DAS Enterprise Edition available in that region. For information about database engines and regions supported by each DAS Enterprise Edition version, see <a href="https://help.aliyun.com/document_detail/156204.html">Supported database engines and regions for DAS Enterprise Edition</a>.</p>
     * </blockquote>
     * 
     * @param request the request parameters of ModifyDBClusterAuditLogCollector  ModifyDBClusterAuditLogCollectorRequest
     * @return ModifyDBClusterAuditLogCollectorResponse
     */
    CompletableFuture<ModifyDBClusterAuditLogCollectorResponse> modifyDBClusterAuditLogCollector(ModifyDBClusterAuditLogCollectorRequest request);

    /**
     * @param request the request parameters of ModifyDBClusterAutoUpgradeMinorVersion  ModifyDBClusterAutoUpgradeMinorVersionRequest
     * @return ModifyDBClusterAutoUpgradeMinorVersionResponse
     */
    CompletableFuture<ModifyDBClusterAutoUpgradeMinorVersionResponse> modifyDBClusterAutoUpgradeMinorVersion(ModifyDBClusterAutoUpgradeMinorVersionRequest request);

    /**
     * @param request the request parameters of ModifyDBClusterDeletion  ModifyDBClusterDeletionRequest
     * @return ModifyDBClusterDeletionResponse
     */
    CompletableFuture<ModifyDBClusterDeletionResponse> modifyDBClusterDeletion(ModifyDBClusterDeletionRequest request);

    /**
     * @param request the request parameters of ModifyDBClusterDescription  ModifyDBClusterDescriptionRequest
     * @return ModifyDBClusterDescriptionResponse
     */
    CompletableFuture<ModifyDBClusterDescriptionResponse> modifyDBClusterDescription(ModifyDBClusterDescriptionRequest request);

    /**
     * @param request the request parameters of ModifyDBClusterDescriptionZonal  ModifyDBClusterDescriptionZonalRequest
     * @return ModifyDBClusterDescriptionZonalResponse
     */
    CompletableFuture<ModifyDBClusterDescriptionZonalResponse> modifyDBClusterDescriptionZonal(ModifyDBClusterDescriptionZonalRequest request);

    /**
     * @param request the request parameters of ModifyDBClusterEndpoint  ModifyDBClusterEndpointRequest
     * @return ModifyDBClusterEndpointResponse
     */
    CompletableFuture<ModifyDBClusterEndpointResponse> modifyDBClusterEndpoint(ModifyDBClusterEndpointRequest request);

    /**
     * <b>description</b> :
     * <p>This operation applies only to edge cloud clusters. Before you call this operation, you must have applied for an edge cloud cluster through MyBase or ENS infrastructure. You can call DescribeEdgeCloudRegion to query edge cloud regions and call DescribeDBClustersZonal to obtain the edge cloud cluster ID. This operation does not apply to common PolarDB clusters.</p>
     * 
     * @param request the request parameters of ModifyDBClusterEndpointZonal  ModifyDBClusterEndpointZonalRequest
     * @return ModifyDBClusterEndpointZonalResponse
     */
    CompletableFuture<ModifyDBClusterEndpointZonalResponse> modifyDBClusterEndpointZonal(ModifyDBClusterEndpointZonalRequest request);

    /**
     * <b>description</b> :
     * <blockquote>
     * <p>Set the routine maintenance window for the cluster to a time during off-peak hours. Alibaba Cloud performs cluster maintenance during this window to minimize the impact on your business.</p>
     * </blockquote>
     * 
     * @param request the request parameters of ModifyDBClusterMaintainTime  ModifyDBClusterMaintainTimeRequest
     * @return ModifyDBClusterMaintainTimeResponse
     */
    CompletableFuture<ModifyDBClusterMaintainTimeResponse> modifyDBClusterMaintainTime(ModifyDBClusterMaintainTimeRequest request);

    /**
     * <b>description</b> :
     * <p>If you call this operation before the switchover, a switchover is performed.</p>
     * <ul>
     * <li>If you call this operation after the switchover is completed, a rollback is performed. <blockquote>
     * <p>When you call this operation, a one-click upgrade task must have been created for the cluster. To create a one-click upgrade task, call the <a href="https://help.aliyun.com/document_detail/98169.html">CreateDBCluster</a> operation and set the <strong>CreationOption</strong> parameter to <strong>MigrationFromRDS</strong>. For more information, see <a href="https://help.aliyun.com/document_detail/121582.html">Upgrade an ApsaraDB RDS for MySQL instance to a PolarDB for MySQL cluster with one click</a>.</p>
     * </blockquote>
     * </li>
     * </ul>
     * <h2>Before you begin</h2>
     * <p>Complete dependency chain: You must first create a migration cluster by calling CreateDBCluster with CreationOption set to MigrationFromRDS. This step requires that AliyunDTSDefaultRole has been authorized in the DTS console.</p>
     * 
     * @param request the request parameters of ModifyDBClusterMigration  ModifyDBClusterMigrationRequest
     * @return ModifyDBClusterMigrationResponse
     */
    CompletableFuture<ModifyDBClusterMigrationResponse> modifyDBClusterMigration(ModifyDBClusterMigrationRequest request);

    /**
     * @param request the request parameters of ModifyDBClusterMigrationEndpoint  ModifyDBClusterMigrationEndpointRequest
     * @return ModifyDBClusterMigrationEndpointResponse
     */
    CompletableFuture<ModifyDBClusterMigrationEndpointResponse> modifyDBClusterMigrationEndpoint(ModifyDBClusterMigrationEndpointRequest request);

    /**
     * <b>description</b> :
     * <p>  When the monitoring data is collected every 5 seconds:
     *     *   If the query time range is less than or equal to 1 hour, the data is displayed at intervals of 5 seconds.
     *     *   If the query time range is less than or equal to one day, the data is displayed at intervals of 1 minute.
     *     *   If the query time range is less than or equal to seven days, the data is displayed at intervals of 10 minutes.
     *     *   If the query time range is less than or equal to 30 days, the data is displayed at intervals of 1 hour.
     *     *   When the query time range is greater than 30 days, the data is displayed at intervals of 1 day.</p>
     * <ul>
     * <li>When the monitoring data is collected every 60 seconds:<ul>
     * <li>If the query time range is less than or equal to one day, the data is displayed at intervals of 1 minute.</li>
     * <li>If the query time range is less than or equal to seven days, the data is displayed at intervals of 10 minutes.</li>
     * <li>If the query time range is less than or equal to 30 days, the data is displayed at intervals of 1 hour.</li>
     * <li>When the query time range is greater than 30 days, the data is displayed at intervals of 1 day.</li>
     * </ul>
     * </li>
     * </ul>
     * 
     * @param request the request parameters of ModifyDBClusterMonitor  ModifyDBClusterMonitorRequest
     * @return ModifyDBClusterMonitorResponse
     */
    CompletableFuture<ModifyDBClusterMonitorResponse> modifyDBClusterMonitor(ModifyDBClusterMonitorRequest request);

    /**
     * <b>description</b> :
     * <p>PolarDB provides the parameter template feature. You can use parameter templates to centrally manage parameters and quickly apply them to clusters. For more information, see <a href="https://help.aliyun.com/document_detail/207009.html">Use parameter templates</a>.</p>
     * <blockquote>
     * <p>Currently, only PolarDB for MySQL supports the parameter template feature.</p>
     * </blockquote>
     * 
     * @param request the request parameters of ModifyDBClusterParameters  ModifyDBClusterParametersRequest
     * @return ModifyDBClusterParametersResponse
     */
    CompletableFuture<ModifyDBClusterParametersResponse> modifyDBClusterParameters(ModifyDBClusterParametersRequest request);

    /**
     * @param request the request parameters of ModifyDBClusterPrimaryZone  ModifyDBClusterPrimaryZoneRequest
     * @return ModifyDBClusterPrimaryZoneResponse
     */
    CompletableFuture<ModifyDBClusterPrimaryZoneResponse> modifyDBClusterPrimaryZone(ModifyDBClusterPrimaryZoneRequest request);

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
     * @param request the request parameters of ModifyDBClusterServerlessConf  ModifyDBClusterServerlessConfRequest
     * @return ModifyDBClusterServerlessConfResponse
     */
    CompletableFuture<ModifyDBClusterServerlessConfResponse> modifyDBClusterServerlessConf(ModifyDBClusterServerlessConfRequest request);

    /**
     * @param request the request parameters of ModifyDBClusterStoragePerformance  ModifyDBClusterStoragePerformanceRequest
     * @return ModifyDBClusterStoragePerformanceResponse
     */
    CompletableFuture<ModifyDBClusterStoragePerformanceResponse> modifyDBClusterStoragePerformance(ModifyDBClusterStoragePerformanceRequest request);

    /**
     * <b>description</b> :
     * <blockquote>
     * <p>You cannot scale down the storage space of PolarDB for PostgreSQL clusters.</p>
     * </blockquote>
     * 
     * @param request the request parameters of ModifyDBClusterStorageSpace  ModifyDBClusterStorageSpaceRequest
     * @return ModifyDBClusterStorageSpaceResponse
     */
    CompletableFuture<ModifyDBClusterStorageSpaceResponse> modifyDBClusterStorageSpace(ModifyDBClusterStorageSpaceRequest request);

    /**
     * <b>description</b> :
     * <blockquote>
     * <ul>
     * <li>You must activate KMS before you perform this operation. For more information, see <a href="https://help.aliyun.com/document_detail/153781.html">Purchase a dedicated KMS instance</a>.</li>
     * <li>TDE cannot be disabled after it is enabled.
     * Before you call this operation, call the OpenKmsService operation of KMS (version 2016-01-20) to activate KMS, and then call this operation to enable TDE for the cluster.</li>
     * </ul>
     * </blockquote>
     * 
     * @param request the request parameters of ModifyDBClusterTDE  ModifyDBClusterTDERequest
     * @return ModifyDBClusterTDEResponse
     */
    CompletableFuture<ModifyDBClusterTDEResponse> modifyDBClusterTDE(ModifyDBClusterTDERequest request);

    /**
     * @param request the request parameters of ModifyDBClusterVpc  ModifyDBClusterVpcRequest
     * @return ModifyDBClusterVpcResponse
     */
    CompletableFuture<ModifyDBClusterVpcResponse> modifyDBClusterVpc(ModifyDBClusterVpcRequest request);

    /**
     * @param request the request parameters of ModifyDBDescription  ModifyDBDescriptionRequest
     * @return ModifyDBDescriptionResponse
     */
    CompletableFuture<ModifyDBDescriptionResponse> modifyDBDescription(ModifyDBDescriptionRequest request);

    /**
     * @param request the request parameters of ModifyDBDescriptionZonal  ModifyDBDescriptionZonalRequest
     * @return ModifyDBDescriptionZonalResponse
     */
    CompletableFuture<ModifyDBDescriptionZonalResponse> modifyDBDescriptionZonal(ModifyDBDescriptionZonalRequest request);

    /**
     * <b>description</b> :
     * <h2>Before you begin</h2>
     * <p>This section describes the endpoint statuses that allow modifications, such as Active, and explains that the endpoint status is independent of the cluster status.</p>
     * 
     * @param request the request parameters of ModifyDBEndpointAddress  ModifyDBEndpointAddressRequest
     * @return ModifyDBEndpointAddressResponse
     */
    CompletableFuture<ModifyDBEndpointAddressResponse> modifyDBEndpointAddress(ModifyDBEndpointAddressRequest request);

    /**
     * @param request the request parameters of ModifyDBNodeClass  ModifyDBNodeClassRequest
     * @return ModifyDBNodeClassResponse
     */
    CompletableFuture<ModifyDBNodeClassResponse> modifyDBNodeClass(ModifyDBNodeClassRequest request);

    /**
     * @param request the request parameters of ModifyDBNodeConfig  ModifyDBNodeConfigRequest
     * @return ModifyDBNodeConfigResponse
     */
    CompletableFuture<ModifyDBNodeConfigResponse> modifyDBNodeConfig(ModifyDBNodeConfigRequest request);

    /**
     * @param request the request parameters of ModifyDBNodeDescription  ModifyDBNodeDescriptionRequest
     * @return ModifyDBNodeDescriptionResponse
     */
    CompletableFuture<ModifyDBNodeDescriptionResponse> modifyDBNodeDescription(ModifyDBNodeDescriptionRequest request);

    /**
     * @param request the request parameters of ModifyDBNodeHotReplicaMode  ModifyDBNodeHotReplicaModeRequest
     * @return ModifyDBNodeHotReplicaModeResponse
     */
    CompletableFuture<ModifyDBNodeHotReplicaModeResponse> modifyDBNodeHotReplicaMode(ModifyDBNodeHotReplicaModeRequest request);

    /**
     * @param request the request parameters of ModifyDBNodeRouterWeight  ModifyDBNodeRouterWeightRequest
     * @return ModifyDBNodeRouterWeightResponse
     */
    CompletableFuture<ModifyDBNodeRouterWeightResponse> modifyDBNodeRouterWeight(ModifyDBNodeRouterWeightRequest request);

    /**
     * @param request the request parameters of ModifyDBNodeSccMode  ModifyDBNodeSccModeRequest
     * @return ModifyDBNodeSccModeResponse
     */
    CompletableFuture<ModifyDBNodeSccModeResponse> modifyDBNodeSccMode(ModifyDBNodeSccModeRequest request);

    /**
     * @param request the request parameters of ModifyDBNodesClass  ModifyDBNodesClassRequest
     * @return ModifyDBNodesClassResponse
     */
    CompletableFuture<ModifyDBNodesClassResponse> modifyDBNodesClass(ModifyDBNodesClassRequest request);

    /**
     * @param request the request parameters of ModifyDBNodesParameters  ModifyDBNodesParametersRequest
     * @return ModifyDBNodesParametersResponse
     */
    CompletableFuture<ModifyDBNodesParametersResponse> modifyDBNodesParameters(ModifyDBNodesParametersRequest request);

    /**
     * @param request the request parameters of ModifyEncryptionDBRolePrivilege  ModifyEncryptionDBRolePrivilegeRequest
     * @return ModifyEncryptionDBRolePrivilegeResponse
     */
    CompletableFuture<ModifyEncryptionDBRolePrivilegeResponse> modifyEncryptionDBRolePrivilege(ModifyEncryptionDBRolePrivilegeRequest request);

    /**
     * @param request the request parameters of ModifyEncryptionDBSecret  ModifyEncryptionDBSecretRequest
     * @return ModifyEncryptionDBSecretResponse
     */
    CompletableFuture<ModifyEncryptionDBSecretResponse> modifyEncryptionDBSecret(ModifyEncryptionDBSecretRequest request);

    /**
     * @param request the request parameters of ModifyFirewallRules  ModifyFirewallRulesRequest
     * @return ModifyFirewallRulesResponse
     */
    CompletableFuture<ModifyFirewallRulesResponse> modifyFirewallRules(ModifyFirewallRulesRequest request);

    /**
     * @param request the request parameters of ModifyGlobalDatabaseNetwork  ModifyGlobalDatabaseNetworkRequest
     * @return ModifyGlobalDatabaseNetworkResponse
     */
    CompletableFuture<ModifyGlobalDatabaseNetworkResponse> modifyGlobalDatabaseNetwork(ModifyGlobalDatabaseNetworkRequest request);

    /**
     * @param request the request parameters of ModifyGlobalSecurityIPGroup  ModifyGlobalSecurityIPGroupRequest
     * @return ModifyGlobalSecurityIPGroupResponse
     */
    CompletableFuture<ModifyGlobalSecurityIPGroupResponse> modifyGlobalSecurityIPGroup(ModifyGlobalSecurityIPGroupRequest request);

    /**
     * @param request the request parameters of ModifyGlobalSecurityIPGroupName  ModifyGlobalSecurityIPGroupNameRequest
     * @return ModifyGlobalSecurityIPGroupNameResponse
     */
    CompletableFuture<ModifyGlobalSecurityIPGroupNameResponse> modifyGlobalSecurityIPGroupName(ModifyGlobalSecurityIPGroupNameRequest request);

    /**
     * @param request the request parameters of ModifyGlobalSecurityIPGroupRelation  ModifyGlobalSecurityIPGroupRelationRequest
     * @return ModifyGlobalSecurityIPGroupRelationResponse
     */
    CompletableFuture<ModifyGlobalSecurityIPGroupRelationResponse> modifyGlobalSecurityIPGroupRelation(ModifyGlobalSecurityIPGroupRelationRequest request);

    /**
     * @param request the request parameters of ModifyLakebaseMountParameterGroup  ModifyLakebaseMountParameterGroupRequest
     * @return ModifyLakebaseMountParameterGroupResponse
     */
    CompletableFuture<ModifyLakebaseMountParameterGroupResponse> modifyLakebaseMountParameterGroup(ModifyLakebaseMountParameterGroupRequest request);

    /**
     * @param request the request parameters of ModifyLakebaseS3AccountPolicy  ModifyLakebaseS3AccountPolicyRequest
     * @return ModifyLakebaseS3AccountPolicyResponse
     */
    CompletableFuture<ModifyLakebaseS3AccountPolicyResponse> modifyLakebaseS3AccountPolicy(ModifyLakebaseS3AccountPolicyRequest request);

    /**
     * @param request the request parameters of ModifyLogBackupPolicy  ModifyLogBackupPolicyRequest
     * @return ModifyLogBackupPolicyResponse
     */
    CompletableFuture<ModifyLogBackupPolicyResponse> modifyLogBackupPolicy(ModifyLogBackupPolicyRequest request);

    /**
     * @param request the request parameters of ModifyMaskingRules  ModifyMaskingRulesRequest
     * @return ModifyMaskingRulesResponse
     */
    CompletableFuture<ModifyMaskingRulesResponse> modifyMaskingRules(ModifyMaskingRulesRequest request);

    /**
     * @param request the request parameters of ModifyModelApi  ModifyModelApiRequest
     * @return ModifyModelApiResponse
     */
    CompletableFuture<ModifyModelApiResponse> modifyModelApi(ModifyModelApiRequest request);

    /**
     * @param request the request parameters of ModifyModelService  ModifyModelServiceRequest
     * @return ModifyModelServiceResponse
     */
    CompletableFuture<ModifyModelServiceResponse> modifyModelService(ModifyModelServiceRequest request);

    /**
     * @param request the request parameters of ModifyPendingMaintenanceAction  ModifyPendingMaintenanceActionRequest
     * @return ModifyPendingMaintenanceActionResponse
     */
    CompletableFuture<ModifyPendingMaintenanceActionResponse> modifyPendingMaintenanceAction(ModifyPendingMaintenanceActionRequest request);

    /**
     * <b>description</b> :
     * <blockquote>
     * <p>You can also modify the automatic backup policy of a PolarDB cluster in the console. For more information, see <a href="https://help.aliyun.com/document_detail/280422.html">Backup settings</a>.</p>
     * </blockquote>
     * 
     * @param request the request parameters of ModifyPolarClawSkill  ModifyPolarClawSkillRequest
     * @return ModifyPolarClawSkillResponse
     */
    CompletableFuture<ModifyPolarClawSkillResponse> modifyPolarClawSkill(ModifyPolarClawSkillRequest request);

    /**
     * @param request the request parameters of ModifyPolarFs  ModifyPolarFsRequest
     * @return ModifyPolarFsResponse
     */
    CompletableFuture<ModifyPolarFsResponse> modifyPolarFs(ModifyPolarFsRequest request);

    /**
     * @param request the request parameters of ModifyPolarFsInstanceDescription  ModifyPolarFsInstanceDescriptionRequest
     * @return ModifyPolarFsInstanceDescriptionResponse
     */
    CompletableFuture<ModifyPolarFsInstanceDescriptionResponse> modifyPolarFsInstanceDescription(ModifyPolarFsInstanceDescriptionRequest request);

    /**
     * @param request the request parameters of ModifyPolarFsMappingAuth  ModifyPolarFsMappingAuthRequest
     * @return ModifyPolarFsMappingAuthResponse
     */
    CompletableFuture<ModifyPolarFsMappingAuthResponse> modifyPolarFsMappingAuth(ModifyPolarFsMappingAuthRequest request);

    /**
     * @param request the request parameters of ModifyRateLimitPolicy  ModifyRateLimitPolicyRequest
     * @return ModifyRateLimitPolicyResponse
     */
    CompletableFuture<ModifyRateLimitPolicyResponse> modifyRateLimitPolicy(ModifyRateLimitPolicyRequest request);

    /**
     * <b>description</b> :
     * <p>Resource Control is used to limit the CPU resources available to specified users, databases, queries, or connections in a PolarDB for MySQL cluster. This release supports creating, modifying, deleting, binding, and unbinding resource control rules, but does not support querying Resource Control CPU utilization.</p>
     * <h3>Limits</h3>
     * <ul>
     * <li>Applies only to PolarDB for MySQL Cluster Edition clusters that support Resource Control. PolarDB for MySQL Standard Edition is not supported.</li>
     * <li>The cluster kernel parameter loose_enable_resource_control must be set to ON.</li>
     * <li>MaxCpu and CpuCount are two mutually exclusive CPU quota modes.</li>
     * <li>The maximum value of CpuCount is determined by the resource_control_cpu_count_limit kernel parameter of the target cluster.<blockquote>
     * <p>Notice: This is a notice.</notice></p>
     * </blockquote>
     * </li>
     * </ul>
     * 
     * @param request the request parameters of ModifyResourceControl  ModifyResourceControlRequest
     * @return ModifyResourceControlResponse
     */
    CompletableFuture<ModifyResourceControlResponse> modifyResourceControl(ModifyResourceControlRequest request);

    /**
     * @param request the request parameters of ModifyResourcePackage  ModifyResourcePackageRequest
     * @return ModifyResourcePackageResponse
     */
    CompletableFuture<ModifyResourcePackageResponse> modifyResourcePackage(ModifyResourcePackageRequest request);

    /**
     * @param request the request parameters of ModifySQLRateLimitingRules  ModifySQLRateLimitingRulesRequest
     * @return ModifySQLRateLimitingRulesResponse
     */
    CompletableFuture<ModifySQLRateLimitingRulesResponse> modifySQLRateLimitingRules(ModifySQLRateLimitingRulesRequest request);

    /**
     * @param request the request parameters of ModifyScheduleTask  ModifyScheduleTaskRequest
     * @return ModifyScheduleTaskResponse
     */
    CompletableFuture<ModifyScheduleTaskResponse> modifyScheduleTask(ModifyScheduleTaskRequest request);

    /**
     * @param request the request parameters of ModifySearchParameters  ModifySearchParametersRequest
     * @return ModifySearchParametersResponse
     */
    CompletableFuture<ModifySearchParametersResponse> modifySearchParameters(ModifySearchParametersRequest request);

    /**
     * <b>description</b> :
     * <p>Locates the associated Search cluster by using the DBClusterId of the parent PolarDB primary cluster. The DBClusterId parameter does not accept a Search cluster ID. Search serverless is independent of DB serverless. This operation does not synchronize with the configurations, enabling status, or orders of the database. You cannot call this operation to manage Search serverless for clusters that do not contain Search nodes.
     * Before you call this operation, you can determine the enabling status by checking the Switchs parameter returned by DescribeSearchServerlessConf. You cannot determine the status based only on the ScaleMin and ScaleMax parameters returned by the query.</p>
     * <ul>
     * <li>Enabled: Only the specified fields are modified. Unspecified fields retain their original configurations. If you explicitly specify both ScaleMin=0 and ScaleMax=0, the feature is disabled.</li>
     * <li>Disabled: If you explicitly specify both ScaleMin=0 and ScaleMax=0, a success response is returned and the feature remains disabled. If you specify valid upper and lower limits that are not both 0, the feature is enabled. In this case, you must specify both ScaleMin and ScaleMax.</li>
     * <li>When the feature is enabled, the sensitivity and CPU scale-up and scale-down thresholds specified in the current request are applied. If these parameters are not specified, the default values of the Search enabling process are used.
     * The upper and lower limits represent the additional elastic PCUs beyond the defined specifications. Specifying only one value as 0 does not mean shutdown. If the console requires synchronization of the advanced configurations between the database and Search, you must invoke the two sets of operations separately and specify the same values. This operation does not perform automatic synchronization for the database.
     * A success response does not indicate that the node resources have been immediately adjusted. You can query the configurations again later.</li>
     * </ul>
     * 
     * @param request the request parameters of ModifySearchServerlessConf  ModifySearchServerlessConfRequest
     * @return ModifySearchServerlessConfResponse
     */
    CompletableFuture<ModifySearchServerlessConfResponse> modifySearchServerlessConf(ModifySearchServerlessConfRequest request);

    /**
     * @param request the request parameters of ModifySecurityIps  ModifySecurityIpsRequest
     * @return ModifySecurityIpsResponse
     */
    CompletableFuture<ModifySecurityIpsResponse> modifySecurityIps(ModifySecurityIpsRequest request);

    /**
     * @param request the request parameters of ModifyTaskInfo  ModifyTaskInfoRequest
     * @return ModifyTaskInfoResponse
     */
    CompletableFuture<ModifyTaskInfoResponse> modifyTaskInfo(ModifyTaskInfoRequest request);

    /**
     * @param request the request parameters of MovePolarFsObjects  MovePolarFsObjectsRequest
     * @return MovePolarFsObjectsResponse
     */
    CompletableFuture<MovePolarFsObjectsResponse> movePolarFsObjects(MovePolarFsObjectsRequest request);

    /**
     * <b>description</b> :
     * <p>Enables PolarDB for AI tasks. Prerequisites: The target cluster must have AI nodes. If no AI node exists, call CreateAINodes to create one and then call DescribeAIDBClusters to verify. You can enable the free trial only once per cluster. If you call this operation again for a cluster that has already used the free trial, the OperationDenied.AiFreeDLProbation error may be returned. In this case, purchase AI nodes instead. If the DLNode is already activated, you do not need to call this operation again. Repeated calls may return the OperationDenied.AiOpenDLNode error. You can enable the free trial only once for each cluster. For clusters that have already used the free trial, purchase AI nodes by calling CreateAINodes. You do not need to call this operation again for clusters where AI is already activated. Call instructions: Before calling this operation, create AI nodes by calling CreateAINodes. You can call DescribeAIDBClusters to check whether the current cluster already has AI nodes.</p>
     * 
     * @param request the request parameters of OpenAITask  OpenAITaskRequest
     * @return OpenAITaskResponse
     */
    CompletableFuture<OpenAITaskResponse> openAITask(OpenAITaskRequest request);

    /**
     * @param request the request parameters of OperateApplication  OperateApplicationRequest
     * @return OperateApplicationResponse
     */
    CompletableFuture<OperateApplicationResponse> operateApplication(OperateApplicationRequest request);

    /**
     * @param request the request parameters of PatchPolarClawConfig  PatchPolarClawConfigRequest
     * @return PatchPolarClawConfigResponse
     */
    CompletableFuture<PatchPolarClawConfigResponse> patchPolarClawConfig(PatchPolarClawConfigRequest request);

    /**
     * @param request the request parameters of ReactivateDBClusterBackup  ReactivateDBClusterBackupRequest
     * @return ReactivateDBClusterBackupResponse
     */
    CompletableFuture<ReactivateDBClusterBackupResponse> reactivateDBClusterBackup(ReactivateDBClusterBackupRequest request);

    /**
     * @param request the request parameters of RefreshDBClusterStorageUsage  RefreshDBClusterStorageUsageRequest
     * @return RefreshDBClusterStorageUsageResponse
     */
    CompletableFuture<RefreshDBClusterStorageUsageResponse> refreshDBClusterStorageUsage(RefreshDBClusterStorageUsageRequest request);

    /**
     * @param request the request parameters of RefreshProxyLevel  RefreshProxyLevelRequest
     * @return RefreshProxyLevelResponse
     */
    CompletableFuture<RefreshProxyLevelResponse> refreshProxyLevel(RefreshProxyLevelRequest request);

    /**
     * @param request the request parameters of RegisterAIDBClusterCustomModel  RegisterAIDBClusterCustomModelRequest
     * @return RegisterAIDBClusterCustomModelResponse
     */
    CompletableFuture<RegisterAIDBClusterCustomModelResponse> registerAIDBClusterCustomModel(RegisterAIDBClusterCustomModelRequest request);

    /**
     * <b>description</b> :
     * <p>Registers an uploaded file to a knowledge base. Before you begin: activate the PrivateLink service, create a knowledge space and a knowledge base, upload the file to OSS, and then call this operation by using the knowledge base ID and the OSS object key of the file.</p>
     * <h2>Before you begin</h2>
     * <p>Note: The complete dependency chain is as follows: 1) Activate the PrivateLink service. 2) Call CreateKnowledgeSpace to create a knowledge space. 3) Call CreateKnowledgeBase to create a knowledge base. 4) Upload the file to the associated OSS bucket. Include links to the API operations for each step.</p>
     * 
     * @param request the request parameters of RegisterKnowledgeBaseFile  RegisterKnowledgeBaseFileRequest
     * @return RegisterKnowledgeBaseFileResponse
     */
    CompletableFuture<RegisterKnowledgeBaseFileResponse> registerKnowledgeBaseFile(RegisterKnowledgeBaseFileRequest request);

    /**
     * @param request the request parameters of RejectPolarClawDevicePair  RejectPolarClawDevicePairRequest
     * @return RejectPolarClawDevicePairResponse
     */
    CompletableFuture<RejectPolarClawDevicePairResponse> rejectPolarClawDevicePair(RejectPolarClawDevicePairRequest request);

    /**
     * @param request the request parameters of RemoveApplicationEnvironmentVariables  RemoveApplicationEnvironmentVariablesRequest
     * @return RemoveApplicationEnvironmentVariablesResponse
     */
    CompletableFuture<RemoveApplicationEnvironmentVariablesResponse> removeApplicationEnvironmentVariables(RemoveApplicationEnvironmentVariablesRequest request);

    /**
     * <b>description</b> :
     * <blockquote>
     * <p>The primary cluster in a GDN cannot be removed.</p>
     * </blockquote>
     * 
     * @param request the request parameters of RemoveDBClusterFromGDN  RemoveDBClusterFromGDNRequest
     * @return RemoveDBClusterFromGDNResponse
     */
    CompletableFuture<RemoveDBClusterFromGDNResponse> removeDBClusterFromGDN(RemoveDBClusterFromGDNRequest request);

    /**
     * <b>description</b> :
     * <p>Before calling this operation, the physical device must initiate pairing through the PolarClaw mobile app and be approved by calling ApprovePolarClawDevicePair to appear in the Paired list returned by ListPolarClawDevicePairs. Pairing initiation relies on the physical device and the mobile app and cannot be completed by using API calls alone.</p>
     * 
     * @param request the request parameters of RemovePolarClawDevicePair  RemovePolarClawDevicePairRequest
     * @return RemovePolarClawDevicePairResponse
     */
    CompletableFuture<RemovePolarClawDevicePairResponse> removePolarClawDevicePair(RemovePolarClawDevicePairRequest request);

    /**
     * @param request the request parameters of RemovePolarClawMCPServer  RemovePolarClawMCPServerRequest
     * @return RemovePolarClawMCPServerResponse
     */
    CompletableFuture<RemovePolarClawMCPServerResponse> removePolarClawMCPServer(RemovePolarClawMCPServerRequest request);

    /**
     * <b>description</b> :
     * <blockquote>
     * <ul>
     * <li><p>Only PolarDB for MySQL clusters support this operation.</p>
     * </li>
     * <li><p>If the privileged account of your cluster encounters exceptions, you can reset the permissions by using this operation. For example, the permissions are accidentally revoked.</p>
     * </li>
     * </ul>
     * </blockquote>
     * 
     * @param request the request parameters of ResetAccount  ResetAccountRequest
     * @return ResetAccountResponse
     */
    CompletableFuture<ResetAccountResponse> resetAccount(ResetAccountRequest request);

    /**
     * @param request the request parameters of ResetAccountPassword  ResetAccountPasswordRequest
     * @return ResetAccountPasswordResponse
     */
    CompletableFuture<ResetAccountPasswordResponse> resetAccountPassword(ResetAccountPasswordRequest request);

    /**
     * @param request the request parameters of ResetAccountZonal  ResetAccountZonalRequest
     * @return ResetAccountZonalResponse
     */
    CompletableFuture<ResetAccountZonalResponse> resetAccountZonal(ResetAccountZonalRequest request);

    /**
     * @param request the request parameters of ResetAgenticDBTenantApiKey  ResetAgenticDBTenantApiKeyRequest
     * @return ResetAgenticDBTenantApiKeyResponse
     */
    CompletableFuture<ResetAgenticDBTenantApiKeyResponse> resetAgenticDBTenantApiKey(ResetAgenticDBTenantApiKeyRequest request);

    /**
     * <b>description</b> :
     * <blockquote>
     * <ul>
     * <li>You can only reset the password of a privileged account in a PolarDB for MySQL cluster.</li>
     * <li>If the privileged account encounters issues, such as unexpected permission revocation (REVOKE), you can reset the permissions of the privileged account to restore normal access. Usage notes: The &quot;Before you begin&quot; section lists the complete dependency chain: 1) Create a PolarDB for MySQL cluster (CreateDBCluster, DBType=MySQL). 2) Create an associated PolarDB application for the cluster (CreateApplication, ApplicationType=polarclaw). 3) Wait until the application status changes to Activated (query by calling DescribeApplications). 4) Confirm that the application contains a privileged account whose password needs to be reset.</li>
     * </ul>
     * </blockquote>
     * 
     * @param request the request parameters of ResetApplicationAccountPassword  ResetApplicationAccountPasswordRequest
     * @return ResetApplicationAccountPasswordResponse
     */
    CompletableFuture<ResetApplicationAccountPasswordResponse> resetApplicationAccountPassword(ResetApplicationAccountPasswordRequest request);

    /**
     * @param request the request parameters of ResetConsumerApiKey  ResetConsumerApiKeyRequest
     * @return ResetConsumerApiKeyResponse
     */
    CompletableFuture<ResetConsumerApiKeyResponse> resetConsumerApiKey(ResetConsumerApiKeyRequest request);

    /**
     * @param request the request parameters of ResetGlobalDatabaseNetwork  ResetGlobalDatabaseNetworkRequest
     * @return ResetGlobalDatabaseNetworkResponse
     */
    CompletableFuture<ResetGlobalDatabaseNetworkResponse> resetGlobalDatabaseNetwork(ResetGlobalDatabaseNetworkRequest request);

    /**
     * @param request the request parameters of ResizeAIDBClusterModel  ResizeAIDBClusterModelRequest
     * @return ResizeAIDBClusterModelResponse
     */
    CompletableFuture<ResizeAIDBClusterModelResponse> resizeAIDBClusterModel(ResizeAIDBClusterModelRequest request);

    /**
     * @param request the request parameters of RestartAIDBCluster  RestartAIDBClusterRequest
     * @return RestartAIDBClusterResponse
     */
    CompletableFuture<RestartAIDBClusterResponse> restartAIDBCluster(RestartAIDBClusterRequest request);

    /**
     * @param request the request parameters of RestartDBCluster  RestartDBClusterRequest
     * @return RestartDBClusterResponse
     */
    CompletableFuture<RestartDBClusterResponse> restartDBCluster(RestartDBClusterRequest request);

    /**
     * @param request the request parameters of RestartDBLink  RestartDBLinkRequest
     * @return RestartDBLinkResponse
     */
    CompletableFuture<RestartDBLinkResponse> restartDBLink(RestartDBLinkRequest request);

    /**
     * <b>description</b> :
     * <p>Restarts a specified node in a PolarDB cluster. Before you begin: This operation applies only to nodes in non-serverless clusters. Nodes in clusters with ServerlessType set to AgileServerless are not supported. Before calling this operation, you can call DescribeDBClusters to query the ServerlessType and node ID of the cluster.</p>
     * 
     * @param request the request parameters of RestartDBNode  RestartDBNodeRequest
     * @return RestartDBNodeResponse
     */
    CompletableFuture<RestartDBNodeResponse> restartDBNode(RestartDBNodeRequest request);

    /**
     * <b>description</b> :
     * <h2>Before you begin</h2>
     * <p>This operation restarts a node in a PolarDB on ENS cluster. Edge clusters must be created by calling CreateDBCluster with CloudProvider set to ENS. You can call DescribeDBClustersZonal to query edge clusters and their nodes under the current account, and call DescribeEdgeCloudRegion to query available edge cloud regions, central control regions (CentralControlRegionId), and secondary edge cloud regions.</p>
     * <h2>Region information</h2>
     * <p>The RegionId parameter is not declared or forwarded in the specification of this operation. However, you must still specify a region when you invoke this operation through an SDK or an API call. Use the central control region ID returned by DescribeEdgeCloudRegion to complete endpoint routing. If no region is specified, the SDK cannot construct the correct area endpoint. If the development team confirms that this is a non-regionalized operation and region routing is not required when you invoke it, follow their conclusion.</p>
     * 
     * @param request the request parameters of RestartDBNodeZonal  RestartDBNodeZonalRequest
     * @return RestartDBNodeZonalResponse
     */
    CompletableFuture<RestartDBNodeZonalResponse> restartDBNodeZonal(RestartDBNodeZonalRequest request);

    /**
     * @param request the request parameters of RestartPolarClawGateway  RestartPolarClawGatewayRequest
     * @return RestartPolarClawGatewayResponse
     */
    CompletableFuture<RestartPolarClawGatewayResponse> restartPolarClawGateway(RestartPolarClawGatewayRequest request);

    /**
     * @param request the request parameters of RestoreApplicationByBackupSet  RestoreApplicationByBackupSetRequest
     * @return RestoreApplicationByBackupSetResponse
     */
    CompletableFuture<RestoreApplicationByBackupSetResponse> restoreApplicationByBackupSet(RestoreApplicationByBackupSetRequest request);

    /**
     * @param request the request parameters of RestoreTable  RestoreTableRequest
     * @return RestoreTableResponse
     */
    CompletableFuture<RestoreTableResponse> restoreTable(RestoreTableRequest request);

    /**
     * @param request the request parameters of RetrievalKnowledgeBase  RetrievalKnowledgeBaseRequest
     * @return RetrievalKnowledgeBaseResponse
     */
    CompletableFuture<RetrievalKnowledgeBaseResponse> retrievalKnowledgeBase(RetrievalKnowledgeBaseRequest request);

    /**
     * @param request the request parameters of RetryKnowledgeBaseFiles  RetryKnowledgeBaseFilesRequest
     * @return RetryKnowledgeBaseFilesResponse
     */
    CompletableFuture<RetryKnowledgeBaseFilesResponse> retryKnowledgeBaseFiles(RetryKnowledgeBaseFilesRequest request);

    /**
     * @param request the request parameters of RevokeAccountPrivilege  RevokeAccountPrivilegeRequest
     * @return RevokeAccountPrivilegeResponse
     */
    CompletableFuture<RevokeAccountPrivilegeResponse> revokeAccountPrivilege(RevokeAccountPrivilegeRequest request);

    /**
     * @param request the request parameters of RevokeAccountPrivilegeZonal  RevokeAccountPrivilegeZonalRequest
     * @return RevokeAccountPrivilegeZonalResponse
     */
    CompletableFuture<RevokeAccountPrivilegeZonalResponse> revokeAccountPrivilegeZonal(RevokeAccountPrivilegeZonalRequest request);

    /**
     * @param request the request parameters of RunPolarClawCronJob  RunPolarClawCronJobRequest
     * @return RunPolarClawCronJobResponse
     */
    CompletableFuture<RunPolarClawCronJobResponse> runPolarClawCronJob(RunPolarClawCronJobRequest request);

    /**
     * <b>description</b> :
     * <p>Retrieves memory data in a specified application.</p>
     * 
     * @param request the request parameters of SearchMemories  SearchMemoriesRequest
     * @return SearchMemoriesResponse
     */
    CompletableFuture<SearchMemoriesResponse> searchMemories(SearchMemoriesRequest request);

    /**
     * @param request the request parameters of SearchPolarClawSkills  SearchPolarClawSkillsRequest
     * @return SearchPolarClawSkillsResponse
     */
    CompletableFuture<SearchPolarClawSkillsResponse> searchPolarClawSkills(SearchPolarClawSkillsRequest request);

    /**
     * <b>description</b> :
     * <h2>Request description</h2>
     * <p>This operation sets file quota rules for specific directories in a Polarlakebase instance. By configuring the <code>FilePathQuotas</code> parameter, you can specify the exact directories to which the quota rules apply and their related attributes. Note that when you use <code>FilePathId</code> to specify a directory, make sure the path is an absolute path starting from the root directory, not a mount point path. In addition, you can use the <code>Strategy</code> parameter to control how the rules take effect on existing files. By default, the rules take effect only when they are missing.</p>
     * <h3>Important notes</h3>
     * <ul>
     * <li>The maximum length of the <code>FilePathQuotas</code> list is 21.</li>
     * <li>If you need to apply rules to multi-level subdirectories under <code>FilePathId</code>, set the <code>MaxDepth</code> parameter. To traverse to the deepest level, set this value to 0.</li>
     * </ul>
     * <h2>Before you begin</h2>
     * <p>The Prerequisites section clarifies the following: (1) Only PolarFS instances of the high_performance category are supported. The cold category is not supported. (2) You must first configure a quota policy by calling AddPolarFsQuota. (3) The complete dependency call chain is CreatePolarFs(high_performance) → AddPolarFsQuota → SetPolarFsFileQuota.</p>
     * 
     * @param request the request parameters of SetPolarFsFileQuota  SetPolarFsFileQuotaRequest
     * @return SetPolarFsFileQuotaResponse
     */
    CompletableFuture<SetPolarFsFileQuotaResponse> setPolarFsFileQuota(SetPolarFsFileQuotaRequest request);

    /**
     * <b>description</b> :
     * <h2>Before you begin</h2>
     * <p>This section describes the requirements for the number of GDN members, the GDN status, and the status of the destination secondary cluster.</p>
     * 
     * @param request the request parameters of SwitchOverGlobalDatabaseNetwork  SwitchOverGlobalDatabaseNetworkRequest
     * @return SwitchOverGlobalDatabaseNetworkResponse
     */
    CompletableFuture<SwitchOverGlobalDatabaseNetworkResponse> switchOverGlobalDatabaseNetwork(SwitchOverGlobalDatabaseNetworkRequest request);

    /**
     * @param request the request parameters of TagResources  TagResourcesRequest
     * @return TagResourcesResponse
     */
    CompletableFuture<TagResourcesResponse> tagResources(TagResourcesRequest request);

    /**
     * @param request the request parameters of TempModifyDBNode  TempModifyDBNodeRequest
     * @return TempModifyDBNodeResponse
     */
    CompletableFuture<TempModifyDBNodeResponse> tempModifyDBNode(TempModifyDBNodeRequest request);

    /**
     * <b>description</b> :
     * <blockquote>
     * <ul>
     * <li>PolarDB clusters support the subscription and pay-as-you-go billing methods. You can switch from subscription to pay-as-you-go or from pay-as-you-go to subscription based on your business requirements. For more information, see <a href="https://help.aliyun.com/document_detail/172886.html">Switch from subscription to pay-as-you-go</a> and <a href="https://help.aliyun.com/document_detail/84076.html">Switch from pay-as-you-go to subscription</a>.</li>
     * <li>If your Alibaba Cloud account balance is insufficient, the pay-as-you-go billing method cannot be switched to subscription.</li>
     * <li>When you switch from subscription to pay-as-you-go, the system automatically refunds the remaining balance of the fees that you have paid.</li>
     * </ul>
     * </blockquote>
     * 
     * @param request the request parameters of TransformDBClusterPayType  TransformDBClusterPayTypeRequest
     * @return TransformDBClusterPayTypeResponse
     */
    CompletableFuture<TransformDBClusterPayTypeResponse> transformDBClusterPayType(TransformDBClusterPayTypeRequest request);

    /**
     * @param request the request parameters of TriggerKnowledgeBaseSync  TriggerKnowledgeBaseSyncRequest
     * @return TriggerKnowledgeBaseSyncResponse
     */
    CompletableFuture<TriggerKnowledgeBaseSyncResponse> triggerKnowledgeBaseSync(TriggerKnowledgeBaseSyncRequest request);

    /**
     * <b>description</b> :
     * <h2>Request description</h2>
     * <p>Before calling this operation, use BindPolarClawAgent to establish a binding for the specified application, agent, and channel. This operation uses the same ApplicationId, AgentId, and Channel to remove the binding.</p>
     * 
     * @param request the request parameters of UnbindPolarClawAgent  UnbindPolarClawAgentRequest
     * @return UnbindPolarClawAgentResponse
     */
    CompletableFuture<UnbindPolarClawAgentResponse> unbindPolarClawAgent(UnbindPolarClawAgentRequest request);

    /**
     * <b>description</b> :
     * <p>Resource Control is used to limit the CPU resources available to specified users, databases, queries, or connections in a PolarDB for MySQL cluster. The current release supports creating, modifying, deleting, associating, and disassociating resource control rules, but does not support querying Resource Control CPU utilization.</p>
     * <h3>Limits</h3>
     * <ul>
     * <li>Applicable only to PolarDB for MySQL Cluster Edition clusters that support Resource Control. PolarDB for MySQL Standard Edition is not supported.</li>
     * <li>The cluster kernel parameter loose_enable_resource_control must be set to ON.<blockquote>
     * <p>Notice: This is a notice.</notice></p>
     * </blockquote>
     * </li>
     * </ul>
     * 
     * @param request the request parameters of UnbindResourceControl  UnbindResourceControlRequest
     * @return UnbindResourceControlResponse
     */
    CompletableFuture<UnbindResourceControlResponse> unbindResourceControl(UnbindResourceControlRequest request);

    /**
     * @param request the request parameters of UninstallPolarClawPlugin  UninstallPolarClawPluginRequest
     * @return UninstallPolarClawPluginResponse
     */
    CompletableFuture<UninstallPolarClawPluginResponse> uninstallPolarClawPlugin(UninstallPolarClawPluginRequest request);

    /**
     * <b>description</b> :
     * <h2>Request description</h2>
     * <ul>
     * <li>PolarFsInstanceId is required to identify the Polarlakebase instance to operate.</li>
     * <li>The FilePathIds parameter is also required. It accepts a list of file path IDs in string format, which correspond to the specific file paths whose quota rules are to be deleted. Ensure that each provided ID is valid and belongs to the specified Polarlakebase instance.</li>
     * <li>A single API call can process quota deletion requests for multiple file paths. However, control the request size to avoid performance issues.</li>
     * </ul>
     * 
     * @param request the request parameters of UninstallPolarClawSkills  UninstallPolarClawSkillsRequest
     * @return UninstallPolarClawSkillsResponse
     */
    CompletableFuture<UninstallPolarClawSkillsResponse> uninstallPolarClawSkills(UninstallPolarClawSkillsRequest request);

    /**
     * @param request the request parameters of UntagResources  UntagResourcesRequest
     * @return UntagResourcesResponse
     */
    CompletableFuture<UntagResourcesResponse> untagResources(UntagResourcesRequest request);

    /**
     * @param request the request parameters of UpdateApplicationEnvironmentVariables  UpdateApplicationEnvironmentVariablesRequest
     * @return UpdateApplicationEnvironmentVariablesResponse
     */
    CompletableFuture<UpdateApplicationEnvironmentVariablesResponse> updateApplicationEnvironmentVariables(UpdateApplicationEnvironmentVariablesRequest request);

    /**
     * @param request the request parameters of UpdateExtensions  UpdateExtensionsRequest
     * @return UpdateExtensionsResponse
     */
    CompletableFuture<UpdateExtensionsResponse> updateExtensions(UpdateExtensionsRequest request);

    /**
     * @param request the request parameters of UpdateKBSyncLink  UpdateKBSyncLinkRequest
     * @return UpdateKBSyncLinkResponse
     */
    CompletableFuture<UpdateKBSyncLinkResponse> updateKBSyncLink(UpdateKBSyncLinkRequest request);

    /**
     * @param request the request parameters of UpdateKnowledgeBase  UpdateKnowledgeBaseRequest
     * @return UpdateKnowledgeBaseResponse
     */
    CompletableFuture<UpdateKnowledgeBaseResponse> updateKnowledgeBase(UpdateKnowledgeBaseRequest request);

    /**
     * @param request the request parameters of UpdateKnowledgeBaseFileShardingStrategy  UpdateKnowledgeBaseFileShardingStrategyRequest
     * @return UpdateKnowledgeBaseFileShardingStrategyResponse
     */
    CompletableFuture<UpdateKnowledgeBaseFileShardingStrategyResponse> updateKnowledgeBaseFileShardingStrategy(UpdateKnowledgeBaseFileShardingStrategyRequest request);

    /**
     * @param request the request parameters of UpdateKnowledgeSpace  UpdateKnowledgeSpaceRequest
     * @return UpdateKnowledgeSpaceResponse
     */
    CompletableFuture<UpdateKnowledgeSpaceResponse> updateKnowledgeSpace(UpdateKnowledgeSpaceRequest request);

    /**
     * @param request the request parameters of UpdatePolarClawAgent  UpdatePolarClawAgentRequest
     * @return UpdatePolarClawAgentResponse
     */
    CompletableFuture<UpdatePolarClawAgentResponse> updatePolarClawAgent(UpdatePolarClawAgentRequest request);

    /**
     * @param request the request parameters of UpdatePolarClawAgentSkills  UpdatePolarClawAgentSkillsRequest
     * @return UpdatePolarClawAgentSkillsResponse
     */
    CompletableFuture<UpdatePolarClawAgentSkillsResponse> updatePolarClawAgentSkills(UpdatePolarClawAgentSkillsRequest request);

    /**
     * @param request the request parameters of UpdatePolarClawAgentTools  UpdatePolarClawAgentToolsRequest
     * @return UpdatePolarClawAgentToolsResponse
     */
    CompletableFuture<UpdatePolarClawAgentToolsResponse> updatePolarClawAgentTools(UpdatePolarClawAgentToolsRequest request);

    /**
     * @param request the request parameters of UpdatePolarClawCronJob  UpdatePolarClawCronJobRequest
     * @return UpdatePolarClawCronJobResponse
     */
    CompletableFuture<UpdatePolarClawCronJobResponse> updatePolarClawCronJob(UpdatePolarClawCronJobRequest request);

    /**
     * @param request the request parameters of UpdatePolarClawSkill  UpdatePolarClawSkillRequest
     * @return UpdatePolarClawSkillResponse
     */
    CompletableFuture<UpdatePolarClawSkillResponse> updatePolarClawSkill(UpdatePolarClawSkillRequest request);

    /**
     * @param request the request parameters of UpgradeApplicationVersion  UpgradeApplicationVersionRequest
     * @return UpgradeApplicationVersionResponse
     */
    CompletableFuture<UpgradeApplicationVersionResponse> upgradeApplicationVersion(UpgradeApplicationVersionRequest request);

    /**
     * <b>description</b> :
     * <blockquote>
     * <ul>
     * <li>Currently, only the revision version of a PolarDB for MySQL cluster can be upgraded, such as from 8.0.1.1.3 to 8.0.1.1.4.</li>
     * <li>Only Alibaba Cloud accounts can perform scheduled Milvus version upgrade tasks, which are executed within a specified time period. Resource Access Management (RAM) users cannot perform scheduled Milvus version upgrade tasks.</li>
     * </ul>
     * </blockquote>
     * <h2>Before you begin</h2>
     * <p>The DBClusterStatus of the target cluster must be Running. You can call the DescribeDBClusters operation to query the current status. If the cluster is in the Stopped state, call the ManuallyStartDBCluster operation to resume the cluster before you upgrade it.</p>
     * <h2>Before you begin</h2>
     * <p>The DBCluster must be in the Running state. You can query the status by checking the DBClusterStatus field returned by the DescribeDBClusters operation. If the cluster is in the Stopped state, call the ManuallyStartDBCluster operation to resume it.</p>
     * 
     * @param request the request parameters of UpgradeDBClusterVersion  UpgradeDBClusterVersionRequest
     * @return UpgradeDBClusterVersionResponse
     */
    CompletableFuture<UpgradeDBClusterVersionResponse> upgradeDBClusterVersion(UpgradeDBClusterVersionRequest request);

    /**
     * @param request the request parameters of UpgradeDBClusterVersionZonal  UpgradeDBClusterVersionZonalRequest
     * @return UpgradeDBClusterVersionZonalResponse
     */
    CompletableFuture<UpgradeDBClusterVersionZonalResponse> upgradeDBClusterVersionZonal(UpgradeDBClusterVersionZonalRequest request);

    /**
     * @param request the request parameters of UpgradePolarClawChannel  UpgradePolarClawChannelRequest
     * @return UpgradePolarClawChannelResponse
     */
    CompletableFuture<UpgradePolarClawChannelResponse> upgradePolarClawChannel(UpgradePolarClawChannelRequest request);

    /**
     * <b>description</b> :
     * <p>Upgrades a plug-in that is installed in a PolarClaw application.</p>
     * 
     * @param request the request parameters of UpgradePolarClawPlugin  UpgradePolarClawPluginRequest
     * @return UpgradePolarClawPluginResponse
     */
    CompletableFuture<UpgradePolarClawPluginResponse> upgradePolarClawPlugin(UpgradePolarClawPluginRequest request);

    /**
     * @param request the request parameters of UpgradePolarClawSkills  UpgradePolarClawSkillsRequest
     * @return UpgradePolarClawSkillsResponse
     */
    CompletableFuture<UpgradePolarClawSkillsResponse> upgradePolarClawSkills(UpgradePolarClawSkillsRequest request);

    /**
     * @param request the request parameters of VerifyAgenticDBTenantApiKey  VerifyAgenticDBTenantApiKeyRequest
     * @return VerifyAgenticDBTenantApiKeyResponse
     */
    CompletableFuture<VerifyAgenticDBTenantApiKeyResponse> verifyAgenticDBTenantApiKey(VerifyAgenticDBTenantApiKeyRequest request);

}
