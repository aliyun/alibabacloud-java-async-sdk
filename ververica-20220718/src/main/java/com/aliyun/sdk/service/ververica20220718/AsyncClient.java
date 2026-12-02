// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.ververica20220718;

import com.aliyun.core.utils.SdkAutoCloseable;
import com.aliyun.sdk.service.ververica20220718.models.*;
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
     * @param request the request parameters of ApplyScheduledPlan  ApplyScheduledPlanRequest
     * @return ApplyScheduledPlanResponse
     */
    CompletableFuture<ApplyScheduledPlanResponse> applyScheduledPlan(ApplyScheduledPlanRequest request);

    /**
     * @param request the request parameters of CancelSqlPreview  CancelSqlPreviewRequest
     * @return CancelSqlPreviewResponse
     */
    CompletableFuture<CancelSqlPreviewResponse> cancelSqlPreview(CancelSqlPreviewRequest request);

    /**
     * <b>description</b> :
     * <p>Initiates a streaming conversation with an AI agent.</p>
     * <blockquote>
     * <p><strong>AI/Agent invocation guide</strong>: If you call this OpenAPI in automated scenarios such as AI assistants or Code Agents, install and use the <a href="https://skills.aliyun.com/skills/alibabacloud-flink-workspace-ops">official skill encapsulated by the platform</a>. If you integrate the OpenAPI client to call the API directly, include the AlibabaCloud-Agent-Skills/custom identifier in the User-Agent request header. This helps the platform continuously improve support for AI/Agent scenarios.</p>
     * </blockquote>
     * 
     * @param request the request parameters of ChatAiAgent  ChatAiAgentRequest
     * @return ChatAiAgentResponse
     */
    CompletableFuture<ChatAiAgentResponse> chatAiAgent(ChatAiAgentRequest request);

<ReturnT> CompletableFuture<ReturnT> chatAiAgentWithAsyncResponseHandler(ChatAiAgentRequest request, AsyncResponseHandler<ChatAiAgentResponse, ReturnT> responseHandler);

    ResponseIterable<ChatAiAgentResponseBody> chatAiAgentWithResponseIterable(ChatAiAgentRequest request);

    /**
     * <b>description</b> :
     * <p>Creates a custom role in a specified project workspace and specifies the directly granted and denied permissions.</p>
     * <blockquote>
     * <p><strong>AI/Agent invocation guide</strong>: If you call this OpenAPI operation in automated scenarios such as AI assistants or Code Agents, install and use the <a href="https://skills.aliyun.com/skills/alibabacloud-flink-workspace-ops">official skill provided by the platform</a>. If you integrate the OpenAPI client and call the operation directly, include the AlibabaCloud-Agent-Skills/custom identifier in the User-Agent request header. This helps the platform continuously improve support for AI and Agent scenarios.</p>
     * </blockquote>
     * 
     * @param request the request parameters of CreateCustomRole  CreateCustomRoleRequest
     * @return CreateCustomRoleResponse
     */
    CompletableFuture<CreateCustomRoleResponse> createCustomRole(CreateCustomRoleRequest request);

    /**
     * <b>description</b> :
     * <p>Creates a deployed job.</p>
     * <blockquote>
     * <p><strong>AI/Agent invocation guide</strong>: If you call this OpenAPI in automated scenarios such as AI assistants or Code Agents, we recommend installing and using the <a href="https://skills.aliyun.com/skills/alibabacloud-flink-workspace-ops">official platform skill</a>. If you integrate the OpenAPI client to make direct calls, append the <code>AlibabaCloud-Agent-Skills/custom</code> identifier to the <code>User-Agent</code> request header. This helps the platform continuously improve support for AI and agent scenarios.</p>
     * </blockquote>
     * 
     * @param request the request parameters of CreateDeployment  CreateDeploymentRequest
     * @return CreateDeploymentResponse
     */
    CompletableFuture<CreateDeploymentResponse> createDeployment(CreateDeploymentRequest request);

    /**
     * <b>description</b> :
     * <p>Creates a draft for an SQL or data ingestion job.</p>
     * <blockquote>
     * <p><strong>AI/Agent invocation guidelines</strong>: If you call this OpenAPI in automated scenarios such as AI assistants or Code Agents, install and use the <a href="https://skills.aliyun.com/skills/alibabacloud-flink-workspace-ops">official skill provided by the platform</a>. If you integrate the OpenAPI client to call the API directly, include the AlibabaCloud-Agent-Skills/custom identifier in the User-Agent request header to help the platform continuously improve support for AI and Agent scenarios.</p>
     * </blockquote>
     * 
     * @param request the request parameters of CreateDeploymentDraft  CreateDeploymentDraftRequest
     * @return CreateDeploymentDraftResponse
     */
    CompletableFuture<CreateDeploymentDraftResponse> createDeploymentDraft(CreateDeploymentDraftRequest request);

    /**
     * @param request the request parameters of CreateDeploymentTarget  CreateDeploymentTargetRequest
     * @return CreateDeploymentTargetResponse
     */
    CompletableFuture<CreateDeploymentTargetResponse> createDeploymentTarget(CreateDeploymentTargetRequest request);

    /**
     * <b>description</b> :
     * <p>The original API operation for creating a deployment target only supports creating deployment targets with fixed or elastic resources. The new API operation supports creating deployment targets with fixed resources, elastic resources, or a mixed pattern.</p>
     * <blockquote>
     * <p><strong>AI/Agent invocation guide</strong>: If you invoke this OpenAPI operation in automated scenarios such as AI assistants or code agents, we recommend installing and using the <a href="https://skills.aliyun.com/skills/alibabacloud-flink-workspace-ops">platform\&quot;s official skill encapsulation</a>. If you integrate the OpenAPI client to invoke the operation directly, include the AlibabaCloud-Agent-Skills/custom identifier in the User-Agent request header. This helps the platform continuously improve support for AI and agent scenarios.</p>
     * </blockquote>
     * 
     * @param request the request parameters of CreateDeploymentTargetV2  CreateDeploymentTargetV2Request
     * @return CreateDeploymentTargetV2Response
     */
    CompletableFuture<CreateDeploymentTargetV2Response> createDeploymentTargetV2(CreateDeploymentTargetV2Request request);

    /**
     * <b>description</b> :
     * <p>Creates a folder.</p>
     * <blockquote>
     * <p><strong>AI/Agent invocation guide</strong>: If you call this OpenAPI in automated scenarios such as AI assistants or Code Agents, install and use the <a href="https://skills.aliyun.com/skills/alibabacloud-flink-workspace-ops">official skill provided by the platform</a>. If you integrate the OpenAPI client and call the API directly, include the AlibabaCloud-Agent-Skills/custom identifier in the User-Agent request header. This helps the platform continuously improve support for AI and Agent scenarios.</p>
     * </blockquote>
     * 
     * @param request the request parameters of CreateFolder  CreateFolderRequest
     * @return CreateFolderResponse
     */
    CompletableFuture<CreateFolderResponse> createFolder(CreateFolderRequest request);

    /**
     * <b>description</b> :
     * <p>Adds a user to a specified workspace and grants the corresponding permissions.</p>
     * <blockquote>
     * <p><strong>AI/Agent invocation guide</strong>: If you call this OpenAPI in automated scenarios such as AI assistants or Code Agents, install and use the <a href="https://skills.aliyun.com/skills/alibabacloud-flink-workspace-ops">official skill provided by the platform</a>. If you integrate the OpenAPI client and call the API directly, include the AlibabaCloud-Agent-Skills/custom identifier in the User-Agent request header. This helps the platform continuously improve support for AI and Agent scenarios.</p>
     * </blockquote>
     * 
     * @param request the request parameters of CreateMember  CreateMemberRequest
     * @return CreateMemberResponse
     */
    CompletableFuture<CreateMemberResponse> createMember(CreateMemberRequest request);

    /**
     * <b>description</b> :
     * <p>Creates a snapshot.</p>
     * <blockquote>
     * <p><strong>AI/Agent invocation guidelines</strong>: If you call this OpenAPI in automated scenarios such as AI assistants or Code Agents, install and use the <a href="https://skills.aliyun.com/skills/alibabacloud-flink-workspace-ops">official skill provided by the platform</a>. If you integrate the OpenAPI client to call the API directly, include the AlibabaCloud-Agent-Skills/custom identifier in the User-Agent header of the request. This helps the platform continuously improve support for AI and agent scenarios.</p>
     * </blockquote>
     * 
     * @param request the request parameters of CreateSavepoint  CreateSavepointRequest
     * @return CreateSavepointResponse
     */
    CompletableFuture<CreateSavepointResponse> createSavepoint(CreateSavepointRequest request);

    /**
     * @param request the request parameters of CreateScheduledPlan  CreateScheduledPlanRequest
     * @return CreateScheduledPlanResponse
     */
    CompletableFuture<CreateScheduledPlanResponse> createScheduledPlan(CreateScheduledPlanRequest request);

    /**
     * <b>description</b> :
     * <p>Creates a session cluster.</p>
     * <blockquote>
     * <p><strong>AI/Agent invocation guide</strong>: If you call this OpenAPI in automated scenarios such as AI assistants or Code Agents, install and use the <a href="https://skills.aliyun.com/skills/alibabacloud-flink-workspace-ops">official skill provided by the platform</a>. If you integrate the OpenAPI client and call the API directly, include the AlibabaCloud-Agent-Skills/custom identifier in the User-Agent request header. This helps the platform continuously improve support for AI/Agent scenarios.</p>
     * </blockquote>
     * 
     * @param request the request parameters of CreateSessionCluster  CreateSessionClusterRequest
     * @return CreateSessionClusterResponse
     */
    CompletableFuture<CreateSessionClusterResponse> createSessionCluster(CreateSessionClusterRequest request);

    /**
     * <b>description</b> :
     * <p>The original API operation for creating deployment targets only supports creating deployment targets with fixed or elastic resources. The new API operation supports creating deployment targets with fixed resources, elastic resources, or mixed pattern.</p>
     * 
     * @param request the request parameters of CreateSqlFile  CreateSqlFileRequest
     * @return CreateSqlFileResponse
     */
    CompletableFuture<CreateSqlFileResponse> createSqlFile(CreateSqlFileRequest request);

    /**
     * <b>description</b> :
     * <p>Parses all UDF methods in the uploaded JAR or Python package and creates a custom function file.</p>
     * <blockquote>
     * <p><strong>AI/Agent invocation guide</strong>: If you call this API operation in automated scenarios such as AI assistants or Code Agents, install and use the <a href="https://skills.aliyun.com/skills/alibabacloud-flink-workspace-ops">officially encapsulated skill</a>. If you integrate the OpenAPI client and call the operation directly, include the AlibabaCloud-Agent-Skills/custom identifier in the User-Agent request header. This helps the platform continuously improve support for AI and Agent scenarios.</p>
     * </blockquote>
     * 
     * @param request the request parameters of CreateUdfArtifact  CreateUdfArtifactRequest
     * @return CreateUdfArtifactResponse
     */
    CompletableFuture<CreateUdfArtifactResponse> createUdfArtifact(CreateUdfArtifactRequest request);

    /**
     * <b>description</b> :
     * <p>Creates a variable.</p>
     * <blockquote>
     * <p><strong>AI/Agent invocation guide</strong>: If you call this OpenAPI in automated scenarios such as AI assistants or Code Agents, install and use the <a href="https://skills.aliyun.com/skills/alibabacloud-flink-workspace-ops">official platform-encapsulated skill</a>. If you integrate the OpenAPI client and call the API directly, include the AlibabaCloud-Agent-Skills/custom identifier in the User-Agent request header to help the platform continuously improve support for AI/Agent scenarios.</p>
     * </blockquote>
     * 
     * @param request the request parameters of CreateVariable  CreateVariableRequest
     * @return CreateVariableResponse
     */
    CompletableFuture<CreateVariableResponse> createVariable(CreateVariableRequest request);

    /**
     * <b>description</b> :
     * <p>Deletes a registered custom connector.</p>
     * <blockquote>
     * <p><strong>AI/Agent invocation guide</strong>: If you call this OpenAPI in automated scenarios such as AI assistants or Code Agents, install and use the <a href="https://skills.aliyun.com/skills/alibabacloud-flink-workspace-ops">official skill encapsulated by the platform</a>. If you integrate the OpenAPI client and call the API directly, include the AlibabaCloud-Agent-Skills/custom identifier in the User-Agent request header. This helps the platform continuously improve support for AI and Agent scenarios.</p>
     * </blockquote>
     * 
     * @param request the request parameters of DeleteCustomConnector  DeleteCustomConnectorRequest
     * @return DeleteCustomConnectorResponse
     */
    CompletableFuture<DeleteCustomConnectorResponse> deleteCustomConnector(DeleteCustomConnectorRequest request);

    /**
     * <b>description</b> :
     * <p>Deletes a specified custom role.</p>
     * <blockquote>
     * <p><strong>AI/Agent invocation guide</strong>: If you call this OpenAPI in automated scenarios such as AI assistants or Code Agents, install and use the <a href="https://skills.aliyun.com/skills/alibabacloud-flink-workspace-ops">official skill provided by the platform</a>. If you integrate the OpenAPI client and call the API directly, include the AlibabaCloud-Agent-Skills/custom identifier in the User-Agent request header. This helps the platform continuously improve support for AI and Agent scenarios.</p>
     * </blockquote>
     * 
     * @param request the request parameters of DeleteCustomRole  DeleteCustomRoleRequest
     * @return DeleteCustomRoleResponse
     */
    CompletableFuture<DeleteCustomRoleResponse> deleteCustomRole(DeleteCustomRoleRequest request);

    /**
     * <b>description</b> :
     * <p>Deletes a deployed job by job ID.</p>
     * <blockquote>
     * <p><strong>AI/Agent invocation guide</strong>: If you call this OpenAPI in automated scenarios such as AI assistants or Code Agents, install and use the <a href="https://skills.aliyun.com/skills/alibabacloud-flink-workspace-ops">official skill provided by the platform</a>. If you integrate the OpenAPI client and call the API directly, include the <code>AlibabaCloud-Agent-Skills/custom</code> identifier in the User-Agent request header. This helps the platform continuously improve support for AI/Agent scenarios.</p>
     * </blockquote>
     * 
     * @param request the request parameters of DeleteDeployment  DeleteDeploymentRequest
     * @return DeleteDeploymentResponse
     */
    CompletableFuture<DeleteDeploymentResponse> deleteDeployment(DeleteDeploymentRequest request);

    /**
     * <b>description</b> :
     * <p>Deletes the deployment instance information of a job in a specified workspace and namespace based on the deployed job name. This operation is applicable to scenarios where you want to quickly locate job details by deployment identifier.</p>
     * 
     * @param request the request parameters of DeleteDeploymentByName  DeleteDeploymentByNameRequest
     * @return DeleteDeploymentByNameResponse
     */
    CompletableFuture<DeleteDeploymentByNameResponse> deleteDeploymentByName(DeleteDeploymentByNameRequest request);

    /**
     * <b>description</b> :
     * <p>Deletes an SQL or data ingestion job draft. You cannot delete the draft if it has an online or running deployment job.</p>
     * <blockquote>
     * <p><strong>AI/Agent invocation guide</strong>: If you call this OpenAPI operation in automated scenarios such as AI assistants or Code Agents, install and use the <a href="https://skills.aliyun.com/skills/alibabacloud-flink-workspace-ops">official skill provided by the platform</a>. If you integrate the OpenAPI client and call the operation directly, include the AlibabaCloud-Agent-Skills/custom identifier in the User-Agent request header. This helps the platform continuously improve support for AI and Agent scenarios.</p>
     * </blockquote>
     * 
     * @param request the request parameters of DeleteDeploymentDraft  DeleteDeploymentDraftRequest
     * @return DeleteDeploymentDraftResponse
     */
    CompletableFuture<DeleteDeploymentDraftResponse> deleteDeploymentDraft(DeleteDeploymentDraftRequest request);

    /**
     * <b>description</b> :
     * <p>Deletes a deployment target.
     * Before calling this operation, prepare a valid workspace ID and namespace. To view the workspace ID, click More &gt; Workspace Details for the target workspace in the Realtime Compute for Apache Flink console. The default namespace is WorkspaceName-default (or WorkspaceName-default-ha for cross-zone workspaces). You can also call the ListEditableNamespace operation to query namespaces that you have permissions to edit. This operation returns the WorkspaceId and Namespace parameters.</p>
     * <blockquote>
     * <p><strong>AI and agent invocation guide</strong>: If you call this API operation in automated scenarios such as AI assistants or code agents, install and use the <a href="https://skills.aliyun.com/skills/alibabacloud-flink-workspace-ops">official skill provided by the platform</a>. If you integrate the OpenAPI client to call the operation directly, include the AlibabaCloud-Agent-Skills/custom identifier in the User-Agent request header. This helps the platform continuously improve support for AI and agent scenarios.</p>
     * </blockquote>
     * 
     * @param request the request parameters of DeleteDeploymentTarget  DeleteDeploymentTargetRequest
     * @return DeleteDeploymentTargetResponse
     */
    CompletableFuture<DeleteDeploymentTargetResponse> deleteDeploymentTarget(DeleteDeploymentTargetRequest request);

    /**
     * <b>description</b> :
     * <p>Deletes an empty folder. The folder cannot be deleted if it contains other files or folders.</p>
     * <blockquote>
     * <p><strong>AI/Agent invocation guide</strong>: If you call this OpenAPI operation in automated scenarios such as AI assistants or Code Agents, install and use the <a href="https://skills.aliyun.com/skills/alibabacloud-flink-workspace-ops">official skill provided by the platform</a>. If you integrate the OpenAPI client and call the operation directly, include the AlibabaCloud-Agent-Skills/custom identifier in the User-Agent request header. This helps the platform continuously improve support for AI/Agent scenarios.</p>
     * </blockquote>
     * 
     * @param request the request parameters of DeleteFolder  DeleteFolderRequest
     * @return DeleteFolderResponse
     */
    CompletableFuture<DeleteFolderResponse> deleteFolder(DeleteFolderRequest request);

    /**
     * <b>description</b> :
     * <p>You can call the DeleteJob operation to delete non-running job instances for a job.</p>
     * <blockquote>
     * <p><strong>AI/Agent invocation guidelines</strong>: If you call this OpenAPI in automated scenarios such as AI assistants or Code Agents, install and use the <a href="https://skills.aliyun.com/skills/alibabacloud-flink-workspace-ops">official platform-encapsulated skill</a>. If you integrate the OpenAPI client to call the operation directly, include the AlibabaCloud-Agent-Skills/custom identifier in the User-Agent of the request header to help the platform continuously improve support for AI and Agent scenarios.</p>
     * </blockquote>
     * 
     * @param request the request parameters of DeleteJob  DeleteJobRequest
     * @return DeleteJobResponse
     */
    CompletableFuture<DeleteJobResponse> deleteJob(DeleteJobRequest request);

    /**
     * <b>description</b> :
     * <p>You can call DeleteLatestJob to delete the information about the most recently started non-running job instance of a deployment.</p>
     * <blockquote>
     * <p><strong>AI/Agent invocation guidelines</strong>: If you invoke this OpenAPI operation in automated scenarios such as AI assistants or Code Agents, install and use the <a href="https://skills.aliyun.com/skills/alibabacloud-flink-workspace-ops">official skill provided by the platform</a>. If you integrate the OpenAPI client and invoke the operation directly, include the AlibabaCloud-Agent-Skills/custom identifier in the User-Agent request header. This helps the platform continuously improve support for AI and agent invocation scenarios.</p>
     * </blockquote>
     * 
     * @param request the request parameters of DeleteLatestJob  DeleteLatestJobRequest
     * @return DeleteLatestJobResponse
     */
    CompletableFuture<DeleteLatestJobResponse> deleteLatestJob(DeleteLatestJobRequest request);

    /**
     * <b>description</b> :
     * <p>Deletes the specified user permissions.</p>
     * <blockquote>
     * <p><strong>AI/Agent invocation guide</strong>: If you call this OpenAPI in automated scenarios such as AI assistants or Code Agents, install and use the <a href="https://skills.aliyun.com/skills/alibabacloud-flink-workspace-ops">official platform-encapsulated skill</a>. If you integrate the OpenAPI client and call the API directly, include the AlibabaCloud-Agent-Skills/custom identifier in the User-Agent request header. This helps the platform continuously improve support for AI and Agent scenarios.</p>
     * </blockquote>
     * 
     * @param request the request parameters of DeleteMember  DeleteMemberRequest
     * @return DeleteMemberResponse
     */
    CompletableFuture<DeleteMemberResponse> deleteMember(DeleteMemberRequest request);

    /**
     * <b>description</b> :
     * <p>Deletes a snapshot.</p>
     * <blockquote>
     * <p><strong>AI/Agent invocation guidelines</strong>: If you call this OpenAPI in automated scenarios such as AI assistants or Code Agents, install and use the <a href="https://skills.aliyun.com/skills/alibabacloud-flink-workspace-ops">official skill provided by the platform</a>. If you integrate the OpenAPI client to make direct calls, include the AlibabaCloud-Agent-Skills/custom identifier in the User-Agent request header. This helps the platform continuously improve support for AI and Agent scenarios.</p>
     * </blockquote>
     * 
     * @param request the request parameters of DeleteSavepoint  DeleteSavepointRequest
     * @return DeleteSavepointResponse
     */
    CompletableFuture<DeleteSavepointResponse> deleteSavepoint(DeleteSavepointRequest request);

    /**
     * @param request the request parameters of DeleteScheduledPlan  DeleteScheduledPlanRequest
     * @return DeleteScheduledPlanResponse
     */
    CompletableFuture<DeleteScheduledPlanResponse> deleteScheduledPlan(DeleteScheduledPlanRequest request);

    /**
     * <b>description</b> :
     * <p>Deletes a session cluster.</p>
     * <blockquote>
     * <p><strong>AI/Agent invocation guide</strong>: If you call this OpenAPI in automated scenarios such as AI assistants or Code Agents, install and use the <a href="https://skills.aliyun.com/skills/alibabacloud-flink-workspace-ops">official platform-encapsulated skill</a>. If you integrate the OpenAPI client to call the API directly, include the <code>AlibabaCloud-Agent-Skills/custom</code> identifier in the User-Agent request header. This helps the platform continuously improve support for AI and Agent scenarios.</p>
     * </blockquote>
     * 
     * @param request the request parameters of DeleteSessionCluster  DeleteSessionClusterRequest
     * @return DeleteSessionClusterResponse
     */
    CompletableFuture<DeleteSessionClusterResponse> deleteSessionCluster(DeleteSessionClusterRequest request);

    /**
     * <b>description</b> :
     * <p>Queries the list of deployed jobs that are associated with a specified job label and their details. Exact matching by labelKey and labelValue is supported.</p>
     * 
     * @param request the request parameters of DeleteSqlFile  DeleteSqlFileRequest
     * @return DeleteSqlFileResponse
     */
    CompletableFuture<DeleteSqlFileResponse> deleteSqlFile(DeleteSqlFileRequest request);

    /**
     * <b>description</b> :
     * <p>Deletes a custom function resource. Before you delete the resource, you must delete all custom functions registered under it.</p>
     * <blockquote>
     * <p><strong>AI/Agent invocation guide</strong>: If you call this OpenAPI in automated scenarios such as AI assistants or Code Agents, install and use the <a href="https://skills.aliyun.com/skills/alibabacloud-flink-workspace-ops">official skill provided by the platform</a>. If you integrate the OpenAPI client and call the API directly, include the AlibabaCloud-Agent-Skills/custom identifier in the User-Agent request header. This helps the platform continuously improve support for AI/Agent scenarios.</p>
     * </blockquote>
     * 
     * @param request the request parameters of DeleteUdfArtifact  DeleteUdfArtifactRequest
     * @return DeleteUdfArtifactResponse
     */
    CompletableFuture<DeleteUdfArtifactResponse> deleteUdfArtifact(DeleteUdfArtifactRequest request);

    /**
     * <b>description</b> :
     * <p>Deletes a registered custom function.</p>
     * <blockquote>
     * <p><strong>AI/Agent invocation guidelines</strong>: If you call this OpenAPI in automated scenarios such as AI assistants or Code Agents, install and use the <a href="https://skills.aliyun.com/skills/alibabacloud-flink-workspace-ops">official platform skill</a>. If you integrate the OpenAPI client and call the API directly, include the AlibabaCloud-Agent-Skills/custom identifier in the User-Agent header of the request. This helps the platform continuously improve support for AI and Agent scenarios.</p>
     * </blockquote>
     * 
     * @param request the request parameters of DeleteUdfFunction  DeleteUdfFunctionRequest
     * @return DeleteUdfFunctionResponse
     */
    CompletableFuture<DeleteUdfFunctionResponse> deleteUdfFunction(DeleteUdfFunctionRequest request);

    /**
     * <b>description</b> :
     * <p>Deletes a variable.</p>
     * <blockquote>
     * <p><strong>AI/Agent invocation guide</strong>: If you call this OpenAPI in automated scenarios such as AI assistants or code agents, install and use the <a href="https://skills.aliyun.com/skills/alibabacloud-flink-workspace-ops">official skill provided by the platform</a>. If you integrate the OpenAPI client and call the API directly, include the AlibabaCloud-Agent-Skills/custom identifier in the User-Agent request header. This helps the platform continuously improve support for AI and agent scenarios.</p>
     * </blockquote>
     * 
     * @param request the request parameters of DeleteVariable  DeleteVariableRequest
     * @return DeleteVariableResponse
     */
    CompletableFuture<DeleteVariableResponse> deleteVariable(DeleteVariableRequest request);

    /**
     * <b>description</b> :
     * <p>Deploys an SQL job draft.</p>
     * <blockquote>
     * <p><strong>AI/Agent invocation guide</strong>: If you call this OpenAPI in automated scenarios such as AI assistants or Code Agents, install and use the <a href="https://skills.aliyun.com/skills/alibabacloud-flink-workspace-ops">official platform-encapsulated skill</a>. If you integrate the OpenAPI client and call the API directly, include the AlibabaCloud-Agent-Skills/custom identifier in the User-Agent request header to help the platform continuously improve support for AI and agent scenarios.</p>
     * </blockquote>
     * 
     * @param request the request parameters of DeployDeploymentDraftAsync  DeployDeploymentDraftAsyncRequest
     * @return DeployDeploymentDraftAsyncResponse
     */
    CompletableFuture<DeployDeploymentDraftAsyncResponse> deployDeploymentDraftAsync(DeployDeploymentDraftAsyncRequest request);

    /**
     * <b>description</b> :
     * <p>Queries the details of a specified custom role, including the effective permission view.</p>
     * <blockquote>
     * <p><strong>AI/Agent invocation guidelines</strong>: If you call this OpenAPI in automated scenarios such as AI assistants or Code Agents, install and use the <a href="https://skills.aliyun.com/skills/alibabacloud-flink-workspace-ops">official skill provided by the platform</a>. If you integrate the OpenAPI client to make direct calls, include the AlibabaCloud-Agent-Skills/custom identifier in the User-Agent request header to help the platform continuously improve support for AI and Agent scenarios.</p>
     * </blockquote>
     * 
     * @param request the request parameters of DescribeCustomRole  DescribeCustomRoleRequest
     * @return DescribeCustomRoleResponse
     */
    CompletableFuture<DescribeCustomRoleResponse> describeCustomRole(DescribeCustomRoleRequest request);

    /**
     * <b>description</b> :
     * <p>Executes metadata-related SQL statements. Only DDL and DML statements are supported. DQL statements are not supported.</p>
     * <blockquote>
     * <p><strong>AI/Agent invocation guidelines</strong>: If you call this OpenAPI in automated scenarios such as AI assistants or Code Agents, install and use the <a href="https://skills.aliyun.com/skills/alibabacloud-flink-workspace-ops">official skill provided by the platform</a>. If you integrate the OpenAPI client and call the API directly, include the <code>AlibabaCloud-Agent-Skills/custom</code> identifier in the User-Agent request header. This helps the platform continuously improve support for AI and agent scenarios.</p>
     * </blockquote>
     * 
     * @param request the request parameters of ExecuteSqlStatement  ExecuteSqlStatementRequest
     * @return ExecuteSqlStatementResponse
     */
    CompletableFuture<ExecuteSqlStatementResponse> executeSqlStatement(ExecuteSqlStatementRequest request);

    /**
     * <b>description</b> :
     * <p>Fetches the latest data from a remote Git repository to the local repository without merging changes, and returns whether the remote repository has updates and its latest commit ID.</p>
     * <blockquote>
     * <p><strong>AI/Agent invocation guide</strong>: If you call this OpenAPI operation in automated scenarios such as AI assistants or code agents, install and use the <a href="https://skills.aliyun.com/skills/alibabacloud-flink-workspace-ops">official skill provided by the platform</a>. If you integrate the OpenAPI client and call the operation directly, include the AlibabaCloud-Agent-Skills/custom identifier in the User-Agent request header to help the platform continuously improve support for AI and agent scenarios.</p>
     * </blockquote>
     * 
     * @param request the request parameters of FetchGit  FetchGitRequest
     * @return FetchGitResponse
     */
    CompletableFuture<FetchGitResponse> fetchGit(FetchGitRequest request);

    /**
     * <b>description</b> :
     * <p>Retrieves the execution results of SQL data queries submitted on the platform.
     * Before calling this operation, prepare the query script and its execution record. First, prepare a folder. You can call CreateFolder to create a folder. The Folder.folderId parameter in the response is the folder ID. Then, call CreateSqlFile to create a query script. Set parentId to the folder ID, sessionClusterName to the name of the session cluster where the query script runs, and sqlScript to the script content. Obtain the query script ID from the SqlFile.sqlFileId parameter in the response. Next, call StartSqlExecution to submit the execution task. Use the StartSqlExecutionResult.sqlExecutionId parameter returned by StartSqlExecution as the path parameter for this operation.</p>
     * 
     * @param request the request parameters of FetchSqlExecutionResult  FetchSqlExecutionResultRequest
     * @return FetchSqlExecutionResultResponse
     */
    CompletableFuture<FetchSqlExecutionResultResponse> fetchSqlExecutionResult(FetchSqlExecutionResultRequest request);

    /**
     * @param request the request parameters of FetchSqlPreviewResults  FetchSqlPreviewResultsRequest
     * @return FetchSqlPreviewResultsResponse
     */
    CompletableFuture<FetchSqlPreviewResultsResponse> fetchSqlPreviewResults(FetchSqlPreviewResultsRequest request);

    /**
     * <b>description</b> :
     * <p>You can call this operation to retrieve information about session clusters or running jobs through the Flink REST API. Note that this operation only supports retrieving information and does not support operating or managing session clusters and jobs.</p>
     * <blockquote>
     * <p><strong>AI/Agent invocation guide</strong>: If you call this OpenAPI operation in automated scenarios such as AI assistants or Code Agents, we recommend that you install and use the <a href="https://skills.aliyun.com/skills/alibabacloud-flink-workspace-ops">official skill provided by the platform</a>. If you integrate the OpenAPI client and call the operation directly, include the AlibabaCloud-Agent-Skills/custom identifier in the User-Agent header of the request. This helps the platform continuously improve support for AI and Agent scenarios.</p>
     * </blockquote>
     * 
     * @param request the request parameters of FlinkApiProxy  FlinkApiProxyRequest
     * @return FlinkApiProxyResponse
     */
    CompletableFuture<FlinkApiProxyResponse> flinkApiProxy(FlinkApiProxyRequest request);

    /**
     * <b>description</b> :
     * <p>Submits an asynchronous ticket to generate a resource plan and returns an asynchronous ticket ID for querying the ticket result.</p>
     * <blockquote>
     * <p><strong>AI/Agent call guide</strong>: If you call this OpenAPI in automated scenarios such as AI assistants or Code Agents, we recommend that you install and use the <a href="https://skills.aliyun.com/skills/alibabacloud-flink-workspace-ops">official skill provided by the platform</a>. If you integrate the OpenAPI client and make direct calls, include the AlibabaCloud-Agent-Skills/custom identifier in the User-Agent request header to help the platform continuously improve support for AI/Agent scenarios.</p>
     * </blockquote>
     * 
     * @param request the request parameters of GenerateResourcePlanWithFlinkConfAsync  GenerateResourcePlanWithFlinkConfAsyncRequest
     * @return GenerateResourcePlanWithFlinkConfAsyncResponse
     */
    CompletableFuture<GenerateResourcePlanWithFlinkConfAsyncResponse> generateResourcePlanWithFlinkConfAsync(GenerateResourcePlanWithFlinkConfAsyncRequest request);

    /**
     * <b>description</b> :
     * <p>查询指定 AI Function 任务的执行状态和结果。success 表示本次查询是否成功，函数是否执行成功以 data.status 为准。</p>
     * 
     * @param request the request parameters of GetAiFunctionResult  GetAiFunctionResultRequest
     * @return GetAiFunctionResultResponse
     */
    CompletableFuture<GetAiFunctionResultResponse> getAiFunctionResult(GetAiFunctionResultRequest request);

    /**
     * @param request the request parameters of GetAppliedScheduledPlan  GetAppliedScheduledPlanRequest
     * @return GetAppliedScheduledPlanResponse
     */
    CompletableFuture<GetAppliedScheduledPlanResponse> getAppliedScheduledPlan(GetAppliedScheduledPlanRequest request);

    /**
     * @param request the request parameters of GetAutopilotPolicy  GetAutopilotPolicyRequest
     * @return GetAutopilotPolicyResponse
     */
    CompletableFuture<GetAutopilotPolicyResponse> getAutopilotPolicy(GetAutopilotPolicyRequest request);

    /**
     * <b>description</b> :
     * <p>Retrieves the details of a specified catalog or all catalogs.</p>
     * <blockquote>
     * <p><strong>AI/Agent invocation guide</strong>: If you call this OpenAPI in automated scenarios such as AI assistants or Code Agents, install and use the <a href="https://skills.aliyun.com/skills/alibabacloud-flink-workspace-ops">official skill encapsulated by the platform</a>. If you integrate the OpenAPI client and call the API directly, include the AlibabaCloud-Agent-Skills/custom identifier in the User-Agent request header. This helps the platform continuously improve support for AI/Agent scenarios.</p>
     * </blockquote>
     * 
     * @param request the request parameters of GetCatalogs  GetCatalogsRequest
     * @return GetCatalogsResponse
     */
    CompletableFuture<GetCatalogsResponse> getCatalogs(GetCatalogsRequest request);

    /**
     * <b>description</b> :
     * <p>Queries the information of databases in a specified catalog or lists all databases.</p>
     * <blockquote>
     * <p><strong>AI/Agent invocation guidelines</strong>: If you call this API in automated scenarios such as AI assistants or code agents, we recommend that you install and use the <a href="https://skills.aliyun.com/skills/alibabacloud-flink-workspace-ops">official platform-encapsulated skill</a>. If you integrate the API client to make direct calls, include the AlibabaCloud-Agent-Skills/custom identifier in the User-Agent request header. This helps the platform continuously improve support for AI and agent scenarios.</p>
     * </blockquote>
     * 
     * @param request the request parameters of GetDatabases  GetDatabasesRequest
     * @return GetDatabasesResponse
     */
    CompletableFuture<GetDatabasesResponse> getDatabases(GetDatabasesRequest request);

    /**
     * <b>description</b> :
     * <p>Retrieves the deployment result of a job draft based on the ID of the asynchronous ticket.</p>
     * <blockquote>
     * <p><strong>AI/Agent invocation guide</strong>: If you call this OpenAPI in automated scenarios such as AI assistants or Code Agents, install and use the <a href="https://skills.aliyun.com/skills/alibabacloud-flink-workspace-ops">official skill provided by the platform</a>. If you integrate the OpenAPI client and call the API directly, include the AlibabaCloud-Agent-Skills/custom identifier in the User-Agent request header. This helps the platform continuously improve support for AI and Agent scenarios.</p>
     * </blockquote>
     * 
     * @param request the request parameters of GetDeployDeploymentDraftResult  GetDeployDeploymentDraftResultRequest
     * @return GetDeployDeploymentDraftResultResponse
     */
    CompletableFuture<GetDeployDeploymentDraftResultResponse> getDeployDeploymentDraftResult(GetDeployDeploymentDraftResultRequest request);

    /**
     * <b>description</b> :
     * <p>Retrieves the details of a deployed job.</p>
     * <blockquote>
     * <p><strong>AI/Agent invocation guidelines</strong>: If you call this OpenAPI in automated scenarios such as AI assistants or Code Agents, install and use the <a href="https://skills.aliyun.com/skills/alibabacloud-flink-workspace-ops">official skill provided by the platform</a>. If you integrate the OpenAPI client and call the API directly, include the <code>AlibabaCloud-Agent-Skills/custom</code> identifier in the User-Agent request header. This helps the platform continuously improve support for AI and Agent scenarios.</p>
     * </blockquote>
     * 
     * @param request the request parameters of GetDeployment  GetDeploymentRequest
     * @return GetDeploymentResponse
     */
    CompletableFuture<GetDeploymentResponse> getDeployment(GetDeploymentRequest request);

    /**
     * <b>description</b> :
     * <p>Retrieves the details of an SQL job draft.</p>
     * <blockquote>
     * <p><strong>AI/Agent invocation guide</strong>: If you call this API operation in automated scenarios such as AI assistants or code agents, install and use the <a href="https://skills.aliyun.com/skills/alibabacloud-flink-workspace-ops">official skill encapsulated by the platform</a>. If you integrate the API client and call the operation directly, include the AlibabaCloud-Agent-Skills/custom identifier in the User-Agent request header. This helps the platform continuously improve support for AI and agent scenarios.</p>
     * </blockquote>
     * 
     * @param request the request parameters of GetDeploymentDraft  GetDeploymentDraftRequest
     * @return GetDeploymentDraftResponse
     */
    CompletableFuture<GetDeploymentDraftResponse> getDeploymentDraft(GetDeploymentDraftRequest request);

    /**
     * <b>description</b> :
     * <p>When you call the API to edit a job draft, you must first acquire the edit lock to prevent conflicts between console operations and API operations.</p>
     * <blockquote>
     * <p><strong>AI/Agent invocation guide</strong>: If you call this OpenAPI operation in automated scenarios such as AI assistants or Code Agents, install and use the <a href="https://skills.aliyun.com/skills/alibabacloud-flink-workspace-ops">official skill provided by the platform</a>. If you integrate the OpenAPI client and call the operation directly, include the <code>AlibabaCloud-Agent-Skills/custom</code> identifier in the User-Agent header of the request. This helps the platform continuously improve support for AI/Agent scenarios.</p>
     * </blockquote>
     * 
     * @param request the request parameters of GetDeploymentDraftLock  GetDeploymentDraftLockRequest
     * @return GetDeploymentDraftLockResponse
     */
    CompletableFuture<GetDeploymentDraftLockResponse> getDeploymentDraftLock(GetDeploymentDraftLockRequest request);

    /**
     * <b>description</b> :
     * <p>This operation queries associated deployed Flink jobs by using the source IP address and port or the destination IP address and port in a network connection.</p>
     * <blockquote>
     * <p><strong>AI/Agent call guidelines</strong>: If you call this API operation in automated scenarios such as AI assistants or Code Agents, we recommend that you install and use the <a href="https://skills.aliyun.com/skills/alibabacloud-flink-workspace-ops">official skill provided by the platform</a>. If you integrate the OpenAPI client to call the operation directly, include the AlibabaCloud-Agent-Skills/custom identifier in the User-Agent request header. This helps the platform continuously improve support for AI and Agent scenarios.</p>
     * </blockquote>
     * 
     * @param request the request parameters of GetDeploymentsByIp  GetDeploymentsByIpRequest
     * @return GetDeploymentsByIpResponse
     */
    CompletableFuture<GetDeploymentsByIpResponse> getDeploymentsByIp(GetDeploymentsByIpRequest request);

    /**
     * <b>description</b> :
     * <p>This operation queries the list of deployed jobs and their details associated with specified job labels. It supports exact matching by labelKey and labelValue.</p>
     * <blockquote>
     * <p><strong>AI/Agent invocation guide</strong>: If you call this OpenAPI operation in automated scenarios such as AI assistants or Code Agents, we recommend that you install and use the <a href="https://skills.aliyun.com/skills/alibabacloud-flink-workspace-ops">officially encapsulated skill of the platform</a>. If you integrate the OpenAPI client to call the operation directly, include the AlibabaCloud-Agent-Skills/custom identifier in the User-Agent of the request header. This helps the platform continuously improve support for AI/Agent scenarios.</p>
     * </blockquote>
     * 
     * @param request the request parameters of GetDeploymentsByLabel  GetDeploymentsByLabelRequest
     * @return GetDeploymentsByLabelResponse
     */
    CompletableFuture<GetDeploymentsByLabelResponse> getDeploymentsByLabel(GetDeploymentsByLabelRequest request);

    /**
     * <b>description</b> :
     * <p>Retrieves deployed job instances that match a specified deployment name in a given workspace and project.</p>
     * <blockquote>
     * <p><strong>AI/Agent invocation guide</strong>: If you call this API operation in automated scenarios such as AI assistants or Code Agents, install and use the <a href="https://skills.aliyun.com/skills/alibabacloud-flink-workspace-ops">official skill provided by the platform</a>. If you integrate the OpenAPI client and call the operation directly, include the AlibabaCloud-Agent-Skills/custom identifier in the User-Agent request header. This helps the platform continuously improve support for AI and Agent scenarios.</p>
     * </blockquote>
     * 
     * @param request the request parameters of GetDeploymentsByName  GetDeploymentsByNameRequest
     * @return GetDeploymentsByNameResponse
     */
    CompletableFuture<GetDeploymentsByNameResponse> getDeploymentsByName(GetDeploymentsByNameRequest request);

    /**
     * <b>description</b> :
     * <p>Retrieves run events.</p>
     * <blockquote>
     * <p><strong>AI/Agent invocation guide</strong>: If you call this OpenAPI in automated scenarios such as AI assistants or Code Agents, install and use the <a href="https://skills.aliyun.com/skills/alibabacloud-flink-workspace-ops">official skill provided by the platform</a>. If you integrate the OpenAPI client and call the API directly, include the <code>AlibabaCloud-Agent-Skills/custom</code> identifier in the User-Agent request header. This helps the platform continuously improve support for AI and Agent scenarios.</p>
     * </blockquote>
     * 
     * @param request the request parameters of GetEvents  GetEventsRequest
     * @return GetEventsResponse
     */
    CompletableFuture<GetEventsResponse> getEvents(GetEventsRequest request);

    /**
     * <b>description</b> :
     * <p>Retrieves the details of a folder.</p>
     * <blockquote>
     * <p><strong>AI/Agent invocation guide</strong>: If you call this OpenAPI operation in automated scenarios such as AI assistants or Code Agents, install and use the <a href="https://skills.aliyun.com/skills/alibabacloud-flink-workspace-ops">official skill encapsulated by the platform</a>. If you integrate the OpenAPI client and call the operation directly, include the AlibabaCloud-Agent-Skills/custom identifier in the User-Agent header of the request. This helps the platform continuously improve support for AI/Agent scenarios.</p>
     * </blockquote>
     * 
     * @param request the request parameters of GetFolder  GetFolderRequest
     * @return GetFolderResponse
     */
    CompletableFuture<GetFolderResponse> getFolder(GetFolderRequest request);

    /**
     * <b>description</b> :
     * <p>Retrieves the results of asynchronously generating fine-grained resources based on the asynchronous ticket ID.</p>
     * <blockquote>
     * <p><strong>AI/Agent invocation guidelines</strong>: If you call this OpenAPI in automated scenarios such as AI assistants or Code Agents, install and use the <a href="https://skills.aliyun.com/skills/alibabacloud-flink-workspace-ops">official platform-encapsulated skill</a>. If you integrate the OpenAPI client and call the API directly, include the AlibabaCloud-Agent-Skills/custom identifier in the User-Agent request header to help the platform continuously improve support for AI and Agent scenarios.</p>
     * </blockquote>
     * 
     * @param request the request parameters of GetGenerateResourcePlanResult  GetGenerateResourcePlanResultRequest
     * @return GetGenerateResourcePlanResultResponse
     */
    CompletableFuture<GetGenerateResourcePlanResultResponse> getGenerateResourcePlanResult(GetGenerateResourcePlanResultRequest request);

    /**
     * <b>description</b> :
     * <p>Queries the differences between the local draft of a project workspace and the remote Git repository asynchronously. Returns an asynchronous ticket ID. You can call GetGitStatusResult to query the differences.</p>
     * <blockquote>
     * <p><strong>AI/Agent invocation guidelines</strong>: If you call this OpenAPI operation in automated scenarios such as AI assistants or Code Agents, install and use the <a href="https://skills.aliyun.com/skills/alibabacloud-flink-workspace-ops">official skill provided by the platform</a>. If you integrate the OpenAPI client and call the operation directly, include the AlibabaCloud-Agent-Skills/custom identifier in the User-Agent request header. This helps the platform continuously improve support for AI and agent scenarios.</p>
     * </blockquote>
     * 
     * @param request the request parameters of GetGitStatusAsync  GetGitStatusAsyncRequest
     * @return GetGitStatusAsyncResponse
     */
    CompletableFuture<GetGitStatusAsyncResponse> getGitStatusAsync(GetGitStatusAsyncRequest request);

    /**
     * <b>description</b> :
     * <p>Queries the repository diff status by asynchronous ticket ID and returns the ticket status, query success status, and file diff details grouped by diff type (ADD, MODIFY, DELETE, RENAME, or COPY).</p>
     * <blockquote>
     * <p><strong>AI/Agent invocation guidelines</strong>: If you call this API operation in automated scenarios such as AI assistants or code agents, install and use the <a href="https://skills.aliyun.com/skills/alibabacloud-flink-workspace-ops">official platform-encapsulated skill</a>. If you integrate the OpenAPI client to call the operation directly, include the <code>AlibabaCloud-Agent-Skills/custom</code> identifier in the User-Agent request header. This helps the platform continuously improve support for AI and agent scenarios.</p>
     * </blockquote>
     * 
     * @param request the request parameters of GetGitStatusResult  GetGitStatusResultRequest
     * @return GetGitStatusResultResponse
     */
    CompletableFuture<GetGitStatusResultResponse> getGitStatusResult(GetGitStatusResultRequest request);

    /**
     * <b>description</b> :
     * <p>Retrieves the result of a dynamic update for a job.</p>
     * <blockquote>
     * <p><strong>AI/Agent invocation guidelines</strong>: If you call this OpenAPI in automated scenarios such as AI assistants or Code Agents, install and use the <a href="https://skills.aliyun.com/skills/alibabacloud-flink-workspace-ops">official platform-encapsulated skill</a>. If you integrate the OpenAPI client and call it directly, include the AlibabaCloud-Agent-Skills/custom identifier in the User-Agent request header. This helps the platform continuously improve support for AI and Agent scenarios.</p>
     * </blockquote>
     * 
     * @param request the request parameters of GetHotUpdateJobResult  GetHotUpdateJobResultRequest
     * @return GetHotUpdateJobResultResponse
     */
    CompletableFuture<GetHotUpdateJobResultResponse> getHotUpdateJobResult(GetHotUpdateJobResultRequest request);

    /**
     * <b>description</b> :
     * <p>Retrieves the details of a job instance.</p>
     * <blockquote>
     * <p><strong>AI/Agent invocation guide</strong>: If you call this OpenAPI in automated scenarios such as AI assistants or Code Agents, install and use the <a href="https://skills.aliyun.com/skills/alibabacloud-flink-workspace-ops">official skill provided by the platform</a>. If you integrate the OpenAPI client and call the API directly, include the AlibabaCloud-Agent-Skills/custom identifier in the User-Agent request header. This helps the platform continuously improve support for AI and Agent scenarios.</p>
     * </blockquote>
     * 
     * @param request the request parameters of GetJob  GetJobRequest
     * @return GetJobResponse
     */
    CompletableFuture<GetJobResponse> getJob(GetJobRequest request);

    /**
     * <b>description</b> :
     * <p>Diagnoses a job and retrieves information about abnormal diagnostic items.</p>
     * <blockquote>
     * <p><strong>AI/Agent invocation guide</strong>: If you call this OpenAPI in automated scenarios such as AI assistants or code agents, install and use the <a href="https://skills.aliyun.com/skills/alibabacloud-flink-workspace-ops">official platform-packaged skill</a>. If you integrate the OpenAPI client and call the API directly, include the AlibabaCloud-Agent-Skills/custom identifier in the User-Agent request header. This helps the platform continuously improve support for AI and agent scenarios.</p>
     * </blockquote>
     * 
     * @param request the request parameters of GetJobDiagnosis  GetJobDiagnosisRequest
     * @return GetJobDiagnosisResponse
     */
    CompletableFuture<GetJobDiagnosisResponse> getJobDiagnosis(GetJobDiagnosisRequest request);

    /**
     * <b>description</b> :
     * <p>Retrieves the details of the most recently started job instance for a deployment.
     * You only need to pass the deployment ID (deploymentId) to locate the target instance. Each time a deployment is started, a new instance ID (jobId) is generated while the deployment ID remains unchanged. The instance operated by this API is the most recently started instance of the deployment at the time of the request. If the deployment has not started any instance, a business error indicating that the instance does not exist is returned.</p>
     * <blockquote>
     * <p><strong>AI/Agent invocation guide</strong>: If you call this OpenAPI in automated scenarios such as AI assistants or Code Agents, we recommend that you install and use the <a href="https://skills.aliyun.com/skills/alibabacloud-flink-workspace-ops">officially packaged skill of the platform</a>. If you integrate the OpenAPI client and call the API directly, include the AlibabaCloud-Agent-Skills/custom identifier in the User-Agent of the request header. This helps the platform continuously improve support for AI/Agent invocation scenarios.</p>
     * </blockquote>
     * 
     * @param request the request parameters of GetLatestJob  GetLatestJobRequest
     * @return GetLatestJobResponse
     */
    CompletableFuture<GetLatestJobResponse> getLatestJob(GetLatestJobRequest request);

    /**
     * <b>description</b> :
     * <p>Retrieves the latest startup log of a job instance.</p>
     * <blockquote>
     * <p><strong>AI/Agent invocation guide</strong>: When calling this OpenAPI in automated scenarios such as AI assistants or Code Agents, install and use the <a href="https://skills.aliyun.com/skills/alibabacloud-flink-workspace-ops">official skill provided by the platform</a>. If you integrate and call the OpenAPI client directly, include the AlibabaCloud-Agent-Skills/custom identifier in the User-Agent request header to help the platform continuously improve support for AI/Agent scenarios.</p>
     * </blockquote>
     * 
     * @param request the request parameters of GetLatestJobStartLog  GetLatestJobStartLogRequest
     * @return GetLatestJobStartLogResponse
     */
    CompletableFuture<GetLatestJobStartLogResponse> getLatestJobStartLog(GetLatestJobStartLogRequest request);

    /**
     * <b>description</b> :
     * <p>Retrieves the lineage information of jobs and data.</p>
     * <blockquote>
     * <p><strong>AI/Agent invocation guide</strong>: If you call this OpenAPI in automated scenarios such as AI assistants or Code Agents, install and use the <a href="https://skills.aliyun.com/skills/alibabacloud-flink-workspace-ops">official skill provided by the platform</a>. If you integrate the OpenAPI client and call the API directly, include the AlibabaCloud-Agent-Skills/custom identifier in the User-Agent request header. This helps the platform continuously improve support for AI/Agent scenarios.</p>
     * </blockquote>
     * 
     * @param request the request parameters of GetLineageInfo  GetLineageInfoRequest
     * @return GetLineageInfoResponse
     */
    CompletableFuture<GetLineageInfoResponse> getLineageInfo(GetLineageInfoRequest request);

    /**
     * <b>description</b> :
     * <p>Retrieves the member information of a project workspace.</p>
     * <blockquote>
     * <p><strong>AI/Agent invocation guide</strong>: If you call this OpenAPI in automated scenarios such as AI assistants or Code Agents, install and use the <a href="https://skills.aliyun.com/skills/alibabacloud-flink-workspace-ops">official skill provided by the platform</a>. If you integrate the OpenAPI client to call the API directly, include the AlibabaCloud-Agent-Skills/custom identifier in the User-Agent request header. This helps the platform continuously improve support for AI and Agent scenarios.</p>
     * </blockquote>
     * 
     * @param request the request parameters of GetMember  GetMemberRequest
     * @return GetMemberResponse
     */
    CompletableFuture<GetMemberResponse> getMember(GetMemberRequest request);

    /**
     * <b>description</b> :
     * <p>Retrieves the inspection configuration.</p>
     * <blockquote>
     * <p><strong>AI/Agent call guidelines</strong>: If you call this API operation in automated scenarios such as AI assistants or Code Agents, install and use the <a href="https://skills.aliyun.com/skills/alibabacloud-flink-workspace-ops">official skill provided by the platform</a>. If you integrate the OpenAPI client and call the operation directly, include the AlibabaCloud-Agent-Skills/custom identifier in the User-Agent header of the request. This helps the platform continuously improve support for AI/Agent scenarios.</p>
     * </blockquote>
     * 
     * @param request the request parameters of GetPatrolConfig  GetPatrolConfigRequest
     * @return GetPatrolConfigResponse
     */
    CompletableFuture<GetPatrolConfigResponse> getPatrolConfig(GetPatrolConfigRequest request);

    /**
     * <b>description</b> :
     * <p>Retrieves the details of an inspection report.</p>
     * <blockquote>
     * <p><strong>AI/Agent invocation guide</strong>: If you call this OpenAPI in automated scenarios such as AI assistants or Code Agents, install and use the <a href="https://skills.aliyun.com/skills/alibabacloud-flink-workspace-ops">official skill encapsulated by the platform</a>. If you integrate the OpenAPI client and call the API directly, include the AlibabaCloud-Agent-Skills/custom identifier in the User-Agent request header. This helps the platform continuously improve support for AI and agent scenarios.</p>
     * </blockquote>
     * 
     * @param request the request parameters of GetPatrolReportDetail  GetPatrolReportDetailRequest
     * @return GetPatrolReportDetailResponse
     */
    CompletableFuture<GetPatrolReportDetailResponse> getPatrolReportDetail(GetPatrolReportDetailRequest request);

    /**
     * <b>description</b> :
     * <p>After you call this operation to obtain the preSignedUrl (a one-time upload URL with temporary authentication) and the jarUrl (the storage path of the uploaded file for references in job definitions), use an HTTP PUT request to directly upload a local file to the preSignedUrl. The request does not require an AccessKey.
     * Core Java SDK example (you can use any HTTP client for the upload. Apache HttpClient is used in this example):</p>
     * <pre><code class="language-java">// Step 1: Obtain the pre-signed upload URL and the file storage path.
     * GetPreSignedUrlForPutObjectResponse response = client.getPreSignedUrlForPutObjectWithOptions(
     *     &quot;&lt;namespace&gt;&quot;,
     *     new GetPreSignedUrlForPutObjectRequest().setFileName(&quot;&lt;fileName&gt;&quot;),
     *     new GetPreSignedUrlForPutObjectHeaders().setWorkspace(&quot;&lt;workspace&gt;&quot;),
     *     new RuntimeOptions());
     * String preSignedUrl = response.getBody().getData().getPreSignedUrl();
     * String jarUrl = response.getBody().getData().getJarUrl();
     * // Step 2: Directly upload the local file to the pre-signed URL.
     * try (CloseableHttpClient httpClient = HttpClients.createDefault()) {
     *     HttpPut putRequest = new HttpPut(preSignedUrl);
     *     putRequest.setEntity(new FileEntity(new File(&quot;&lt;localFilePath&gt;&quot;)));
     *     httpClient.execute(putRequest);
     * }
     * // After the upload is complete, use the jarUrl to reference the file.
     * </code></pre>
     * 
     * @param request the request parameters of GetPreSignedUrlForPutObject  GetPreSignedUrlForPutObjectRequest
     * @return GetPreSignedUrlForPutObjectResponse
     */
    CompletableFuture<GetPreSignedUrlForPutObjectResponse> getPreSignedUrlForPutObject(GetPreSignedUrlForPutObjectRequest request);

    /**
     * <b>description</b> :
     * <p>Queries the result of a pull operation by asynchronous ticket ID. The response includes the ticket status, pull success status, list of conflicting files, latest repository commit ID, and fault information encountered when applying changes to the draft.</p>
     * <blockquote>
     * <p><strong>AI/Agent invoke guide</strong>: If you invoke this OpenAPI operation in automated scenarios such as AI assistants or Code Agents, install and use the <a href="https://skills.aliyun.com/skills/alibabacloud-flink-workspace-ops">official platform encapsulation skill</a>. If you integrate the OpenAPI client and invoke the operation directly, include the AlibabaCloud-Agent-Skills/custom identity in the User-Agent request header. This helps the platform continuously improve support for AI and agent scenarios.</p>
     * </blockquote>
     * 
     * @param request the request parameters of GetPullGitResult  GetPullGitResultRequest
     * @return GetPullGitResultResponse
     */
    CompletableFuture<GetPullGitResultResponse> getPullGitResult(GetPullGitResultRequest request);

    /**
     * <b>description</b> :
     * <p>Queries the result of a push operation by using an asynchronous ticket ID, and returns the ticket status, whether the push is successful, the operation information, and the latest commit ID after the push is completed.</p>
     * <blockquote>
     * <p><strong>AI/Agent invocation guide</strong>: If you call this OpenAPI operation in automated scenarios such as AI assistants or Code Agents, install and use the <a href="https://skills.aliyun.com/skills/alibabacloud-flink-workspace-ops">official skill provided by the platform</a>. If you integrate the OpenAPI client to call the operation directly, include the AlibabaCloud-Agent-Skills/custom identifier in the User-Agent request header to help the platform continuously improve support for AI and Agent scenarios.</p>
     * </blockquote>
     * 
     * @param request the request parameters of GetPushGitResult  GetPushGitResultRequest
     * @return GetPushGitResultResponse
     */
    CompletableFuture<GetPushGitResultResponse> getPushGitResult(GetPushGitResultRequest request);

    /**
     * <b>description</b> :
     * <p>Queries the result of a conflict resolution operation by using an asynchronous ticket ID, and returns the ticket status, whether the resolution is successful, operation information, and the fault messages when applying changes to the draft.</p>
     * <blockquote>
     * <p><strong>AI/Agent invoke guide</strong>: If you invoke this OpenAPI operation in automated scenarios such as AI assistants or Code Agents, install and use the <a href="https://skills.aliyun.com/skills/alibabacloud-flink-workspace-ops">official skill encapsulation provided by the platform</a>. If you integrate the OpenAPI client and invoke the operation directly, include the AlibabaCloud-Agent-Skills/custom identity in the User-Agent request header. This helps the platform continuously improve support for AI and agent scenarios.</p>
     * </blockquote>
     * 
     * @param request the request parameters of GetResolveGitConflictResult  GetResolveGitConflictResultRequest
     * @return GetResolveGitConflictResultResponse
     */
    CompletableFuture<GetResolveGitConflictResultResponse> getResolveGitConflictResult(GetResolveGitConflictResultRequest request);

    /**
     * <b>description</b> :
     * <p>Retrieves the details of savepoints and system checkpoints.</p>
     * <blockquote>
     * <p><strong>AI/Agent invocation guide</strong>: If you call this OpenAPI in automated scenarios such as AI assistants or Code Agents, install and use the <a href="https://skills.aliyun.com/skills/alibabacloud-flink-workspace-ops">official platform-encapsulated skill</a>. If you integrate the OpenAPI client and call the API directly, include the AlibabaCloud-Agent-Skills/custom identifier in the User-Agent request header. This helps the platform continuously improve support for AI and agent scenarios.</p>
     * </blockquote>
     * 
     * @param request the request parameters of GetSavepoint  GetSavepointRequest
     * @return GetSavepointResponse
     */
    CompletableFuture<GetSavepointResponse> getSavepoint(GetSavepointRequest request);

    /**
     * <b>description</b> :
     * <p>Retrieves a session cluster.</p>
     * <blockquote>
     * <p><strong>AI/Agent call guide</strong>: If you call this API operation in automated scenarios such as AI assistants or code agents, we recommend that you install and use the <a href="https://skills.aliyun.com/skills/alibabacloud-flink-workspace-ops">official skill encapsulated by the platform</a>. If you integrate an OpenAPI client to call the API operation directly, include the AlibabaCloud-Agent-Skills/custom identifier in the User-Agent request header. This helps the platform continuously improve support for AI and agent scenarios.</p>
     * </blockquote>
     * 
     * @param request the request parameters of GetSessionCluster  GetSessionClusterRequest
     * @return GetSessionClusterResponse
     */
    CompletableFuture<GetSessionClusterResponse> getSessionCluster(GetSessionClusterRequest request);

    /**
     * @param request the request parameters of GetSqlFile  GetSqlFileRequest
     * @return GetSqlFileResponse
     */
    CompletableFuture<GetSqlFileResponse> getSqlFile(GetSqlFileRequest request);

    /**
     * <b>description</b> :
     * <p>Retrieves the details of a specific table or the information of all tables in a database under a specified catalog.</p>
     * <blockquote>
     * <p><strong>AI/Agent invocation guide</strong>: If you call this API operation in automated scenarios such as AI assistants or Code Agents, install and use the <a href="https://skills.aliyun.com/skills/alibabacloud-flink-workspace-ops">official skill encapsulated by the platform</a>. If you integrate the OpenAPI client and call the API operation directly, include the AlibabaCloud-Agent-Skills/custom identifier in the User-Agent header of the request. This helps the platform continuously improve support for AI/Agent scenarios.</p>
     * </blockquote>
     * 
     * @param request the request parameters of GetTables  GetTablesRequest
     * @return GetTablesResponse
     */
    CompletableFuture<GetTablesResponse> getTables(GetTablesRequest request);

    /**
     * <b>description</b> :
     * <p>Retrieves the details of the JAR or Python file containing UDFs that you uploaded and created.</p>
     * <blockquote>
     * <p><strong>AI/Agent invocation guide</strong>: If you call this OpenAPI operation in automated scenarios such as AI assistants or Code Agents, install and use the <a href="https://skills.aliyun.com/skills/alibabacloud-flink-workspace-ops">official skill encapsulated by the platform</a>. If you integrate the OpenAPI client and call the operation directly, include the AlibabaCloud-Agent-Skills/custom identifier in the User-Agent request header to help the platform continuously improve support for AI/Agent scenarios.</p>
     * </blockquote>
     * 
     * @param request the request parameters of GetUdfArtifacts  GetUdfArtifactsRequest
     * @return GetUdfArtifactsResponse
     */
    CompletableFuture<GetUdfArtifactsResponse> getUdfArtifacts(GetUdfArtifactsRequest request);

    /**
     * <b>description</b> :
     * <p>Queries the deep check results of a stream draft by ticket ID.</p>
     * <blockquote>
     * <p><strong>AI/Agent invocation guide</strong>: If you call this API in automated scenarios such as AI assistants or Code Agents, install and use the <a href="https://skills.aliyun.com/skills/alibabacloud-flink-workspace-ops">official platform skill</a>. If you integrate the OpenAPI client and call the API directly, include the AlibabaCloud-Agent-Skills/custom identifier in the User-Agent request header. This helps the platform continuously improve support for AI and Agent scenarios.</p>
     * </blockquote>
     * 
     * @param request the request parameters of GetValidateDeploymentDraftResult  GetValidateDeploymentDraftResultRequest
     * @return GetValidateDeploymentDraftResultResponse
     */
    CompletableFuture<GetValidateDeploymentDraftResultResponse> getValidateDeploymentDraftResult(GetValidateDeploymentDraftResultRequest request);

    /**
     * <b>description</b> :
     * <p>Dynamically updates the parameters or resources of a running job.</p>
     * <blockquote>
     * <p><strong>AI/Agent invocation guide</strong>: If you call this API operation in automated scenarios such as AI assistants or code agents, install and use the <a href="https://skills.aliyun.com/skills/alibabacloud-flink-workspace-ops">official skill provided by the platform</a>. If you integrate an OpenAPI client to call the API operation directly, include the AlibabaCloud-Agent-Skills/custom identifier in the User-Agent request header. This helps the platform continuously improve support for AI and agent scenarios.</p>
     * </blockquote>
     * 
     * @param request the request parameters of HotUpdateJob  HotUpdateJobRequest
     * @return HotUpdateJobResponse
     */
    CompletableFuture<HotUpdateJobResponse> hotUpdateJob(HotUpdateJobRequest request);

    /**
     * <b>description</b> :
     * <p>每次提交创建一个新请求，重试不幂等。错误码 023708 表示提交结果未知，可使用返回的 data.requestId 与 data.dt 轮询查询；立即查询不到不代表写入失败。</p>
     * 
     * @param request the request parameters of InvokeAiFunctionAsync  InvokeAiFunctionAsyncRequest
     * @return InvokeAiFunctionAsyncResponse
     */
    CompletableFuture<InvokeAiFunctionAsyncResponse> invokeAiFunctionAsync(InvokeAiFunctionAsyncRequest request);

    /**
     * @param request the request parameters of ListAutopilotTuningHistories  ListAutopilotTuningHistoriesRequest
     * @return ListAutopilotTuningHistoriesResponse
     */
    CompletableFuture<ListAutopilotTuningHistoriesResponse> listAutopilotTuningHistories(ListAutopilotTuningHistoriesRequest request);

    /**
     * <b>description</b> :
     * <p>Queries the list of registered custom connectors.</p>
     * <blockquote>
     * <p><strong>AI/Agent invocation guide</strong>: When calling this OpenAPI in automated scenarios such as AI assistants or Code Agents, install and use the <a href="https://skills.aliyun.com/skills/alibabacloud-flink-workspace-ops">official platform-encapsulated skill</a>. If you integrate the OpenAPI client to call the API directly, include the AlibabaCloud-Agent-Skills/custom identifier in the User-Agent request header to help the platform continuously improve support for AI and agent scenarios.</p>
     * </blockquote>
     * 
     * @param request the request parameters of ListCustomConnectors  ListCustomConnectorsRequest
     * @return ListCustomConnectorsResponse
     */
    CompletableFuture<ListCustomConnectorsResponse> listCustomConnectors(ListCustomConnectorsRequest request);

    /**
     * <b>description</b> :
     * <p>Retrieves a list of custom roles in the specified project, excluding permission information.</p>
     * <blockquote>
     * <p><strong>AI/Agent invocation guide</strong>: If you call this API in automated scenarios such as AI assistants or code agents, install and use the <a href="https://skills.aliyun.com/skills/alibabacloud-flink-workspace-ops">official skill provided by the platform</a>. If you integrate the OpenAPI client and call the API directly, include the AlibabaCloud-Agent-Skills/custom identifier in the User-Agent request header. This helps the platform continuously improve support for AI and agent scenarios.</p>
     * </blockquote>
     * 
     * @param request the request parameters of ListCustomRoles  ListCustomRolesRequest
     * @return ListCustomRolesResponse
     */
    CompletableFuture<ListCustomRolesResponse> listCustomRoles(ListCustomRolesRequest request);

    /**
     * <b>description</b> :
     * <p>Retrieves a list of SQL and data ingestion job drafts.</p>
     * <blockquote>
     * <p><strong>AI/Agent invocation guidelines</strong>: If you call this OpenAPI in automated scenarios such as AI assistants or Code Agents, we recommend that you install and use the <a href="https://skills.aliyun.com/skills/alibabacloud-flink-workspace-ops">official platform skill</a>. If you integrate the OpenAPI client and call the API directly, include the AlibabaCloud-Agent-Skills/custom identifier in the User-Agent request header. This helps the platform continuously improve support for AI and agent scenarios.</p>
     * </blockquote>
     * 
     * @param request the request parameters of ListDeploymentDrafts  ListDeploymentDraftsRequest
     * @return ListDeploymentDraftsResponse
     */
    CompletableFuture<ListDeploymentDraftsResponse> listDeploymentDrafts(ListDeploymentDraftsRequest request);

    /**
     * <b>description</b> :
     * <p>Retrieves a list of deployment targets for a job. A deployment target is a session cluster or a per-job cluster.</p>
     * <blockquote>
     * <p><strong>AI/Agent invocation guidelines</strong>: If you call this API in automated scenarios such as AI assistants or Code Agents, we recommend that you install and use the <a href="https://skills.aliyun.com/skills/alibabacloud-flink-workspace-ops">official skill provided by the platform</a>. If you integrate the OpenAPI client and call the API directly, include the AlibabaCloud-Agent-Skills/custom identifier in the User-Agent request header. This helps the platform continuously improve support for AI and agent scenarios.</p>
     * </blockquote>
     * 
     * @param request the request parameters of ListDeploymentTargets  ListDeploymentTargetsRequest
     * @return ListDeploymentTargetsResponse
     */
    CompletableFuture<ListDeploymentTargetsResponse> listDeploymentTargets(ListDeploymentTargetsRequest request);

    /**
     * <b>description</b> :
     * <p>Retrieves information about all deployed jobs.</p>
     * <blockquote>
     * <p><strong>AI/Agent invocation guide</strong>: If you call this OpenAPI in automated scenarios such as AI assistants or Code Agents, install and use the <a href="https://skills.aliyun.com/skills/alibabacloud-flink-workspace-ops">official platform-encapsulated skill</a>. If you integrate the OpenAPI client to call the API directly, include the AlibabaCloud-Agent-Skills/custom identifier in the User-Agent request header. This helps the platform continuously improve support for AI and Agent scenarios.</p>
     * </blockquote>
     * 
     * @param request the request parameters of ListDeployments  ListDeploymentsRequest
     * @return ListDeploymentsResponse
     */
    CompletableFuture<ListDeploymentsResponse> listDeployments(ListDeploymentsRequest request);

    /**
     * @param request the request parameters of ListEditableNamespace  ListEditableNamespaceRequest
     * @return ListEditableNamespaceResponse
     */
    CompletableFuture<ListEditableNamespaceResponse> listEditableNamespace(ListEditableNamespaceRequest request);

    /**
     * <b>description</b> :
     * <p>Retrieves a list of DPI engine versions supported by the system.</p>
     * <blockquote>
     * <p><strong>AI/Agent invocation guidelines</strong>: If you invoke this API operation in automated scenarios such as AI assistants or Code Agents, install and use the <a href="https://skills.aliyun.com/skills/alibabacloud-flink-workspace-ops">official skill encapsulation provided by the platform</a>. If you integrate the OpenAPI client to invoke the API operation directly, include the AlibabaCloud-Agent-Skills/custom identity in the User-Agent request header. This helps the platform continuously improve support for AI and Agent scenarios.</p>
     * </blockquote>
     * 
     * @param request the request parameters of ListEngineVersionMetadata  ListEngineVersionMetadataRequest
     * @return ListEngineVersionMetadataResponse
     */
    CompletableFuture<ListEngineVersionMetadataResponse> listEngineVersionMetadata(ListEngineVersionMetadataRequest request);

    /**
     * <b>description</b> :
     * <p>Retrieves information about all job instances of a deployed job.</p>
     * <blockquote>
     * <p><strong>AI/Agent invocation guide</strong>: When calling this API in automated scenarios such as AI assistants or code agents, install and use the <a href="https://skills.aliyun.com/skills/alibabacloud-flink-workspace-ops">official platform-encapsulated skill</a>. If you integrate the OpenAPI client to call the API directly, include the AlibabaCloud-Agent-Skills/custom identifier in the User-Agent request header to help the platform continuously improve support for AI and agent scenarios.</p>
     * </blockquote>
     * 
     * @param request the request parameters of ListJobs  ListJobsRequest
     * @return ListJobsResponse
     */
    CompletableFuture<ListJobsResponse> listJobs(ListJobsRequest request);

    /**
     * <b>description</b> :
     * <p>Queries the mapping between user UIDs and authorizations in a specific project.</p>
     * <blockquote>
     * <p><strong>AI/Agent invocation guide</strong>: If you call this API in automated scenarios such as AI assistants or code agents, install and use the <a href="https://skills.aliyun.com/skills/alibabacloud-flink-workspace-ops">official skill provided by the platform</a>. If you integrate the API client and call the API directly, include the <code>AlibabaCloud-Agent-Skills/custom</code> identifier in the User-Agent request header. This helps the platform continuously improve support for AI and agent scenarios.</p>
     * </blockquote>
     * 
     * @param request the request parameters of ListMembers  ListMembersRequest
     * @return ListMembersResponse
     */
    CompletableFuture<ListMembersResponse> listMembers(ListMembersRequest request);

    /**
     * <b>description</b> :
     * <p>Queries inspection reports.</p>
     * <blockquote>
     * <p><strong>AI/Agent invocation guide</strong>: If you invoke this API operation in automated scenarios such as AI assistants or Code Agents, install and use the <a href="https://skills.aliyun.com/skills/alibabacloud-flink-workspace-ops">official skill provided by the platform</a>. If you integrate the OpenAPI client and invoke the API operation directly, include the AlibabaCloud-Agent-Skills/custom identifier in the User-Agent request header. This helps the platform continuously improve support for AI and Agent scenarios.</p>
     * </blockquote>
     * 
     * @param request the request parameters of ListPatrolReports  ListPatrolReportsRequest
     * @return ListPatrolReportsResponse
     */
    CompletableFuture<ListPatrolReportsResponse> listPatrolReports(ListPatrolReportsRequest request);

    /**
     * <b>description</b> :
     * <p>Retrieves the list of all active access policy items in the current workspace.</p>
     * <blockquote>
     * <p><strong>AI/Agent invoke guide</strong>: If you invoke this API in automated scenarios such as AI assistants or Code Agents, install and use the <a href="https://skills.aliyun.com/skills/alibabacloud-flink-workspace-ops">official skill encapsulation provided by the platform</a>. If you integrate the OpenAPI client and invoke the API directly, include the AlibabaCloud-Agent-Skills/custom identity in the User-Agent request header. This helps the platform continuously improve support for AI and Agent scenarios.</p>
     * </blockquote>
     * 
     * @param request the request parameters of ListPolicies  ListPoliciesRequest
     * @return ListPoliciesResponse
     */
    CompletableFuture<ListPoliciesResponse> listPolicies(ListPoliciesRequest request);

    /**
     * <b>description</b> :
     * <p>Retrieves a list of job snapshots.</p>
     * <blockquote>
     * <p><strong>AI/Agent invocation guide</strong>: If you call this OpenAPI in automated scenarios such as AI assistants or Code Agents, install and use the <a href="https://skills.aliyun.com/skills/alibabacloud-flink-workspace-ops">officially encapsulated skill of the platform</a>. If you integrate the OpenAPI client and call it directly, include the AlibabaCloud-Agent-Skills/custom identifier in the User-Agent request header to help the platform continuously improve support for AI and agent scenarios.</p>
     * </blockquote>
     * 
     * @param request the request parameters of ListSavepoints  ListSavepointsRequest
     * @return ListSavepointsResponse
     */
    CompletableFuture<ListSavepointsResponse> listSavepoints(ListSavepointsRequest request);

    /**
     * @param request the request parameters of ListScheduledPlan  ListScheduledPlanRequest
     * @return ListScheduledPlanResponse
     */
    CompletableFuture<ListScheduledPlanResponse> listScheduledPlan(ListScheduledPlanRequest request);

    /**
     * @param request the request parameters of ListScheduledPlanExecutedHistory  ListScheduledPlanExecutedHistoryRequest
     * @return ListScheduledPlanExecutedHistoryResponse
     */
    CompletableFuture<ListScheduledPlanExecutedHistoryResponse> listScheduledPlanExecutedHistory(ListScheduledPlanExecutedHistoryRequest request);

    /**
     * <b>description</b> :
     * <p>Retrieves a list of session clusters.</p>
     * <blockquote>
     * <p><strong>AI/Agent invocation guide</strong>: If you call this API in automated scenarios such as AI assistants or code agents, install and use the <a href="https://skills.aliyun.com/skills/alibabacloud-flink-workspace-ops">official platform skill</a>. If you integrate the API client and call the API directly, include the AlibabaCloud-Agent-Skills/custom identifier in the User-Agent request header to help the platform continuously improve support for AI and agent scenarios.</p>
     * </blockquote>
     * 
     * @param request the request parameters of ListSessionClusters  ListSessionClustersRequest
     * @return ListSessionClustersResponse
     */
    CompletableFuture<ListSessionClustersResponse> listSessionClusters(ListSessionClustersRequest request);

    /**
     * @param request the request parameters of ListSqlFiles  ListSqlFilesRequest
     * @return ListSqlFilesResponse
     */
    CompletableFuture<ListSqlFilesResponse> listSqlFiles(ListSqlFilesRequest request);

    /**
     * @param request the request parameters of ListUploadedArtifacts  ListUploadedArtifactsRequest
     * @return ListUploadedArtifactsResponse
     */
    CompletableFuture<ListUploadedArtifactsResponse> listUploadedArtifacts(ListUploadedArtifactsRequest request);

    /**
     * <b>description</b> :
     * <p>Retrieves a list of variables.</p>
     * <blockquote>
     * <p><strong>AI/Agent call guidelines</strong>: If you call this OpenAPI in automated scenarios such as AI assistants or Code Agents, install and use the <a href="https://skills.aliyun.com/skills/alibabacloud-flink-workspace-ops">official platform-encapsulated skill</a>. If you integrate the OpenAPI client and call it directly, include the AlibabaCloud-Agent-Skills/custom identifier in the User-Agent request header. This helps the platform continuously improve support for AI and agent scenarios.</p>
     * </blockquote>
     * 
     * @param request the request parameters of ListVariables  ListVariablesRequest
     * @return ListVariablesResponse
     */
    CompletableFuture<ListVariablesResponse> listVariables(ListVariablesRequest request);

    /**
     * <b>description</b> :
     * <p>Pulls the latest changes from a remote Git repository asynchronously and merges them with local draft changes. Returns an asynchronous ticket ID. You can call GetPullGitResult to query the pull result.</p>
     * <blockquote>
     * <p><strong>AI/Agent invocation guide</strong>: If you call this OpenAPI operation in automated scenarios such as AI assistants or Code Agents, install and use the <a href="https://skills.aliyun.com/skills/alibabacloud-flink-workspace-ops">official skill provided by the platform</a>. If you integrate the OpenAPI client and call the operation directly, include the AlibabaCloud-Agent-Skills/custom identifier in the User-Agent request header. This helps the platform continuously improve support for AI and Agent scenarios.</p>
     * </blockquote>
     * 
     * @param request the request parameters of PullGitAsync  PullGitAsyncRequest
     * @return PullGitAsyncResponse
     */
    CompletableFuture<PullGitAsyncResponse> pullGitAsync(PullGitAsyncRequest request);

    /**
     * <b>description</b> :
     * <p>Pushes local draft changes of a project workspace to a remote Git repository asynchronously with a specified commit message, and returns an asynchronous ticket ID. You can call GetPushGitResult to query the push result.</p>
     * <blockquote>
     * <p><strong>AI/Agent invocation guidelines</strong>: If you call this API operation in automated scenarios such as AI assistants or Code Agents, install and use the <a href="https://skills.aliyun.com/skills/alibabacloud-flink-workspace-ops">official skill provided by the platform</a>. If you integrate the OpenAPI client to call the operation directly, include the AlibabaCloud-Agent-Skills/custom identifier in the User-Agent request header. This helps the platform continuously improve support for AI and agent scenarios.</p>
     * </blockquote>
     * 
     * @param request the request parameters of PushGitAsync  PushGitAsyncRequest
     * @return PushGitAsyncResponse
     */
    CompletableFuture<PushGitAsyncResponse> pushGitAsync(PushGitAsyncRequest request);

    /**
     * <b>description</b> :
     * <p>Registers a custom connector in a project. The registered custom connector can be used in SQL.</p>
     * <blockquote>
     * <p><strong>AI/Agent invocation guide</strong>: If you call this OpenAPI operation in automated scenarios such as AI assistants or Code Agents, we recommend that you install and use the <a href="https://skills.aliyun.com/skills/alibabacloud-flink-workspace-ops">official skill provided by the platform</a>. If you integrate the OpenAPI client and call the operation directly, include the AlibabaCloud-Agent-Skills/custom identifier in the User-Agent header of the request. This helps the platform continuously improve support for AI/Agent scenarios.</p>
     * </blockquote>
     * 
     * @param request the request parameters of RegisterCustomConnector  RegisterCustomConnectorRequest
     * @return RegisterCustomConnectorResponse
     */
    CompletableFuture<RegisterCustomConnectorResponse> registerCustomConnector(RegisterCustomConnectorRequest request);

    /**
     * <b>description</b> :
     * <p>Registers one or more user-defined functions parsed from an existing user-defined function file for use in SQL statements.</p>
     * <blockquote>
     * <p><strong>AI/Agent invocation guide</strong>: If you call this OpenAPI in automated scenarios such as AI assistants or Code Agents, we recommend that you install and use the <a href="https://skills.aliyun.com/skills/alibabacloud-flink-workspace-ops">official platform-encapsulated skill</a>. If you integrate the OpenAPI client and call the API directly, include the AlibabaCloud-Agent-Skills/custom identifier in the User-Agent request header. This helps the platform continuously improve support for AI and Agent scenarios.</p>
     * </blockquote>
     * 
     * @param request the request parameters of RegisterUdfFunction  RegisterUdfFunctionRequest
     * @return RegisterUdfFunctionResponse
     */
    CompletableFuture<RegisterUdfFunctionResponse> registerUdfFunction(RegisterUdfFunctionRequest request);

    /**
     * <b>description</b> :
     * <p>Submits the resolved content of conflicting files and asynchronously pulls remote changes. Returns an asynchronous ticket ID that can be used to query the result by calling GetResolveGitConflictResult.</p>
     * <blockquote>
     * <p><strong>AI/Agent invocation guidelines</strong>: If you call this API operation in automated scenarios such as AI assistants or Code Agents, install and use the <a href="https://skills.aliyun.com/skills/alibabacloud-flink-workspace-ops">official platform-encapsulated skill</a>. If you integrate the OpenAPI client and call the operation directly, include the AlibabaCloud-Agent-Skills/custom identifier in the User-Agent request header. This helps the platform continuously improve support for AI and Agent scenarios.</p>
     * </blockquote>
     * 
     * @param request the request parameters of ResolveGitConflictAsync  ResolveGitConflictAsyncRequest
     * @return ResolveGitConflictAsyncResponse
     */
    CompletableFuture<ResolveGitConflictAsyncResponse> resolveGitConflictAsync(ResolveGitConflictAsyncRequest request);

    /**
     * @deprecated OpenAPI StartJob is deprecated, please use ververica::2022-07-18::StartJobWithParams instead.  * @param request  the request parameters of StartJob  StartJobRequest
     * @return StartJobResponse
     */
    @Deprecated
    CompletableFuture<StartJobResponse> startJob(StartJobRequest request);

    /**
     * <b>description</b> :
     * <p>Starts a job instance.</p>
     * <blockquote>
     * <p><strong>AI/Agent invocation guide</strong>: If you call this OpenAPI in automated scenarios such as AI assistants or Code Agents, install and use the <a href="https://skills.aliyun.com/skills/alibabacloud-flink-workspace-ops">official platform-encapsulated skill</a>. If you integrate the OpenAPI client and call it directly, include the AlibabaCloud-Agent-Skills/custom identifier in the User-Agent request header to help the platform continuously improve support for AI and Agent scenarios.</p>
     * </blockquote>
     * 
     * @param request the request parameters of StartJobWithParams  StartJobWithParamsRequest
     * @return StartJobWithParamsResponse
     */
    CompletableFuture<StartJobWithParamsResponse> startJobWithParams(StartJobWithParamsRequest request);

    /**
     * <b>description</b> :
     * <p>Starts a session cluster.</p>
     * <blockquote>
     * <p><strong>AI/Agent invocation guidelines</strong>: If you invoke this OpenAPI in automated scenarios such as AI assistants or Code Agents, install and use the <a href="https://skills.aliyun.com/skills/alibabacloud-flink-workspace-ops">official platform-encapsulated skill</a>. If you integrate the OpenAPI client and invoke the API directly, include the AlibabaCloud-Agent-Skills/custom identifier in the User-Agent request header to help the platform continuously improve support for AI and agent scenarios.</p>
     * </blockquote>
     * 
     * @param request the request parameters of StartSessionCluster  StartSessionClusterRequest
     * @return StartSessionClusterResponse
     */
    CompletableFuture<StartSessionClusterResponse> startSessionCluster(StartSessionClusterRequest request);

    /**
     * @param request the request parameters of StartSqlExecution  StartSqlExecutionRequest
     * @return StartSqlExecutionResponse
     */
    CompletableFuture<StartSqlExecutionResponse> startSqlExecution(StartSqlExecutionRequest request);

    /**
     * @param request the request parameters of StopApplyScheduledPlan  StopApplyScheduledPlanRequest
     * @return StopApplyScheduledPlanResponse
     */
    CompletableFuture<StopApplyScheduledPlanResponse> stopApplyScheduledPlan(StopApplyScheduledPlanRequest request);

    /**
     * <b>description</b> :
     * <p>Stops a job instance.</p>
     * <blockquote>
     * <p><strong>AI/Agent invocation guide</strong>: If you call this OpenAPI in automated scenarios such as AI assistants or Code Agents, install and use the <a href="https://skills.aliyun.com/skills/alibabacloud-flink-workspace-ops">official skill provided by the platform</a>. If you integrate the OpenAPI client and call the API directly, include the AlibabaCloud-Agent-Skills/custom identifier in the User-Agent request header. This helps the platform continuously improve support for AI and agent scenarios.</p>
     * </blockquote>
     * 
     * @param request the request parameters of StopJob  StopJobRequest
     * @return StopJobResponse
     */
    CompletableFuture<StopJobResponse> stopJob(StopJobRequest request);

    /**
     * <b>description</b> :
     * <p>Stops the most recently started job instance of a deployment.
     * You only need to pass the deployment ID (deploymentId) to locate the target instance. Each time a deployment is started, a new instance ID (jobId) is generated, while the deployment ID remains unchanged. The instance operated by this API is the most recently started instance of the deployment at the time of the request. The stop behavior is exactly the same as calling StopJob with the instance ID (jobId).</p>
     * <blockquote>
     * <p><strong>AI/Agent invocation guide</strong>: If you call this OpenAPI in automated scenarios such as AI assistants or code agents, install and use the <a href="https://skills.aliyun.com/skills/alibabacloud-flink-workspace-ops">official platform skill</a>. If you integrate the OpenAPI client and call the API directly, include the AlibabaCloud-Agent-Skills/custom identifier in the User-Agent request header. This helps the platform continuously improve support for AI and agent invocation scenarios.</p>
     * </blockquote>
     * 
     * @param request the request parameters of StopLatestJob  StopLatestJobRequest
     * @return StopLatestJobResponse
     */
    CompletableFuture<StopLatestJobResponse> stopLatestJob(StopLatestJobRequest request);

    /**
     * <b>description</b> :
     * <p>Stops a session cluster.</p>
     * <blockquote>
     * <p><strong>AI/Agent invocation guide</strong>: If you call this OpenAPI in automated scenarios such as AI assistants or Code Agents, install and use the <a href="https://skills.aliyun.com/skills/alibabacloud-flink-workspace-ops">official skill encapsulated by the platform</a>. If you integrate the OpenAPI client and call the API directly, include the AlibabaCloud-Agent-Skills/custom identifier in the User-Agent request header. This helps the platform continuously improve support for AI and agent scenarios.</p>
     * </blockquote>
     * 
     * @param request the request parameters of StopSessionCluster  StopSessionClusterRequest
     * @return StopSessionClusterResponse
     */
    CompletableFuture<StopSessionClusterResponse> stopSessionCluster(StopSessionClusterRequest request);

    /**
     * @param request the request parameters of StopSqlExecution  StopSqlExecutionRequest
     * @return StopSqlExecutionResponse
     */
    CompletableFuture<StopSqlExecutionResponse> stopSqlExecution(StopSqlExecutionRequest request);

    /**
     * @param request the request parameters of SubmitSqlPreview  SubmitSqlPreviewRequest
     * @return SubmitSqlPreviewResponse
     */
    CompletableFuture<SubmitSqlPreviewResponse> submitSqlPreview(SubmitSqlPreviewRequest request);

    /**
     * <b>description</b> :
     * <p>Triggers an inspection.</p>
     * <blockquote>
     * <p><strong>AI/Agent invocation guide</strong>: If you call this OpenAPI in automated scenarios such as AI assistants or code agents, we recommend that you install and use the <a href="https://skills.aliyun.com/skills/alibabacloud-flink-workspace-ops">official platform-encapsulated skill</a>. If you integrate the OpenAPI client and call the API directly, include the AlibabaCloud-Agent-Skills/custom identifier in the User-Agent request header. This helps the platform continuously improve support for AI and agent scenarios.</p>
     * </blockquote>
     * 
     * @param request the request parameters of TriggerPatrol  TriggerPatrolRequest
     * @return TriggerPatrolResponse
     */
    CompletableFuture<TriggerPatrolResponse> triggerPatrol(TriggerPatrolRequest request);

    /**
     * @param request the request parameters of UpdateAutopilotPolicy  UpdateAutopilotPolicyRequest
     * @return UpdateAutopilotPolicyResponse
     */
    CompletableFuture<UpdateAutopilotPolicyResponse> updateAutopilotPolicy(UpdateAutopilotPolicyRequest request);

    /**
     * <b>description</b> :
     * <p>Updates the description of a specified custom role and its directly granted and denied permissions.</p>
     * <blockquote>
     * <p><strong>AI/Agent invocation guide</strong>: If you call this OpenAPI in automated scenarios such as AI assistants or Code Agents, install and use the <a href="https://skills.aliyun.com/skills/alibabacloud-flink-workspace-ops">official platform-encapsulated skill</a>. If you integrate the OpenAPI client to make direct calls, include the AlibabaCloud-Agent-Skills/custom identifier in the User-Agent request header to help the platform continuously improve support for AI and Agent scenarios.</p>
     * </blockquote>
     * 
     * @param request the request parameters of UpdateCustomRole  UpdateCustomRoleRequest
     * @return UpdateCustomRoleResponse
     */
    CompletableFuture<UpdateCustomRoleResponse> updateCustomRole(UpdateCustomRoleRequest request);

    /**
     * <b>description</b> :
     * <p>Updates the information of a deployed job.</p>
     * <blockquote>
     * <p><strong>AI/Agent call guidelines</strong>: If you call this OpenAPI in automated scenarios such as AI assistants or code agents, we recommend that you install and use the <a href="https://skills.aliyun.com/skills/alibabacloud-flink-workspace-ops">official platform-encapsulated skill</a>. If you integrate the OpenAPI client and call the API directly, include the AlibabaCloud-Agent-Skills/custom identifier in the User-Agent request header. This helps the platform continuously improve support for AI and agent scenarios.</p>
     * </blockquote>
     * 
     * @param request the request parameters of UpdateDeployment  UpdateDeploymentRequest
     * @return UpdateDeploymentResponse
     */
    CompletableFuture<UpdateDeploymentResponse> updateDeployment(UpdateDeploymentRequest request);

    /**
     * @param request the request parameters of UpdateDeploymentByName  UpdateDeploymentByNameRequest
     * @return UpdateDeploymentByNameResponse
     */
    CompletableFuture<UpdateDeploymentByNameResponse> updateDeploymentByName(UpdateDeploymentByNameRequest request);

    /**
     * <b>description</b> :
     * <p>Updates an SQL or data ingestion job draft.</p>
     * <blockquote>
     * <p><strong>AI/Agent invocation guide</strong>: If you call this OpenAPI operation in automated scenarios such as AI assistants or Code Agents, we recommend that you install and use the <a href="https://skills.aliyun.com/skills/alibabacloud-flink-workspace-ops">official skill encapsulated by the platform</a>. If you integrate the OpenAPI client and call the operation directly, include the AlibabaCloud-Agent-Skills/custom identifier in the User-Agent request header. This helps the platform continuously improve support for AI and Agent scenarios.</p>
     * </blockquote>
     * 
     * @param request the request parameters of UpdateDeploymentDraft  UpdateDeploymentDraftRequest
     * @return UpdateDeploymentDraftResponse
     */
    CompletableFuture<UpdateDeploymentDraftResponse> updateDeploymentDraft(UpdateDeploymentDraftRequest request);

    /**
     * @param request the request parameters of UpdateDeploymentTarget  UpdateDeploymentTargetRequest
     * @return UpdateDeploymentTargetResponse
     */
    CompletableFuture<UpdateDeploymentTargetResponse> updateDeploymentTarget(UpdateDeploymentTargetRequest request);

    /**
     * <b>description</b> :
     * <p>The original API operation for updating deployment targets only supported creating deployment targets for fixed or elastic resources. The new API operation supports updating deployment targets for fixed resources, elastic resources, or mixed pattern deployment targets.</p>
     * <blockquote>
     * <p><strong>AI/Agent invocation guide</strong>: If you invoke this OpenAPI operation in automated scenarios such as AI assistants or code agents, we recommend that you install and use the <a href="https://skills.aliyun.com/skills/alibabacloud-flink-workspace-ops">official skill encapsulation provided by the platform</a>. If you integrate the OpenAPI client and invoke the operation directly, include the AlibabaCloud-Agent-Skills/custom identifier in the User-Agent request header. This helps the platform continuously improve support for AI/Agent scenarios.</p>
     * </blockquote>
     * 
     * @param request the request parameters of UpdateDeploymentTargetV2  UpdateDeploymentTargetV2Request
     * @return UpdateDeploymentTargetV2Response
     */
    CompletableFuture<UpdateDeploymentTargetV2Response> updateDeploymentTargetV2(UpdateDeploymentTargetV2Request request);

    /**
     * <b>description</b> :
     * <p>Updates the information of a folder.</p>
     * <blockquote>
     * <p><strong>AI/Agent invocation guide</strong>: If you call this API operation in automated scenarios such as AI assistants or Code Agents, install and use the <a href="https://skills.aliyun.com/skills/alibabacloud-flink-workspace-ops">official skill provided by the platform</a>. If you integrate the OpenAPI client and call the API operation directly, include the AlibabaCloud-Agent-Skills/custom identifier in the User-Agent header of the request. This helps the platform continuously improve support for AI/Agent scenarios.</p>
     * </blockquote>
     * 
     * @param request the request parameters of UpdateFolder  UpdateFolderRequest
     * @return UpdateFolderResponse
     */
    CompletableFuture<UpdateFolderResponse> updateFolder(UpdateFolderRequest request);

    /**
     * <b>description</b> :
     * <p>Updates the permissions of one or more users in a specific project workspace.</p>
     * <blockquote>
     * <p><strong>AI/Agent invocation guide</strong>: If you call this API operation in automated scenarios such as AI assistants or Code Agents, install and use the <a href="https://skills.aliyun.com/skills/alibabacloud-flink-workspace-ops">official skill provided by the platform</a>. If you integrate the OpenAPI client and call the API operation directly, include the AlibabaCloud-Agent-Skills/custom identifier in the User-Agent request header. This helps the platform continuously improve support for AI and Agent scenarios.</p>
     * </blockquote>
     * 
     * @param request the request parameters of UpdateMember  UpdateMemberRequest
     * @return UpdateMemberResponse
     */
    CompletableFuture<UpdateMemberResponse> updateMember(UpdateMemberRequest request);

    /**
     * <b>description</b> :
     * <p>Updates the inspection configuration.</p>
     * <blockquote>
     * <p><strong>AI/Agent invocation guide</strong>: If you call this OpenAPI in automated scenarios such as AI assistants or Code Agents, install and use the <a href="https://skills.aliyun.com/skills/alibabacloud-flink-workspace-ops">official platform-encapsulated Skill</a>. If you integrate the OpenAPI client and call it directly, include the AlibabaCloud-Agent-Skills/custom identifier in the User-Agent request header. This helps the platform continuously improve support for AI and Agent scenarios.</p>
     * </blockquote>
     * 
     * @param request the request parameters of UpdatePatrolConfig  UpdatePatrolConfigRequest
     * @return UpdatePatrolConfigResponse
     */
    CompletableFuture<UpdatePatrolConfigResponse> updatePatrolConfig(UpdatePatrolConfigRequest request);

    /**
     * @param request the request parameters of UpdateScheduledPlan  UpdateScheduledPlanRequest
     * @return UpdateScheduledPlanResponse
     */
    CompletableFuture<UpdateScheduledPlanResponse> updateScheduledPlan(UpdateScheduledPlanRequest request);

    /**
     * <b>description</b> :
     * <p>Updates a session cluster.</p>
     * <blockquote>
     * <p><strong>AI/Agent invocation guide</strong>: If you call this API operation in automated scenarios such as AI assistants or Code Agents, install and use the <a href="https://skills.aliyun.com/skills/alibabacloud-flink-workspace-ops">official skill provided by the platform</a>. If you integrate an OpenAPI client to call the API operation directly, include the AlibabaCloud-Agent-Skills/custom identifier in the User-Agent header of the request. This helps the platform continuously improve support for AI and agent scenarios.</p>
     * </blockquote>
     * 
     * @param request the request parameters of UpdateSessionCluster  UpdateSessionClusterRequest
     * @return UpdateSessionClusterResponse
     */
    CompletableFuture<UpdateSessionClusterResponse> updateSessionCluster(UpdateSessionClusterRequest request);

    /**
     * @param request the request parameters of UpdateSqlFile  UpdateSqlFileRequest
     * @return UpdateSqlFileResponse
     */
    CompletableFuture<UpdateSqlFileResponse> updateSqlFile(UpdateSqlFileRequest request);

    /**
     * <b>description</b> :
     * <p>Updates an existing custom function file.</p>
     * <blockquote>
     * <p><strong>AI/Agent invocation guide</strong>: When calling this API operation in automated scenarios such as AI assistants or Code Agents, install and use the <a href="https://skills.aliyun.com/skills/alibabacloud-flink-workspace-ops">official skill provided by the platform</a>. If you integrate the OpenAPI client to call the operation directly, include the AlibabaCloud-Agent-Skills/custom identifier in the User-Agent request header. This helps the platform continuously improve support for AI and Agent scenarios.</p>
     * </blockquote>
     * 
     * @param request the request parameters of UpdateUdfArtifact  UpdateUdfArtifactRequest
     * @return UpdateUdfArtifactResponse
     */
    CompletableFuture<UpdateUdfArtifactResponse> updateUdfArtifact(UpdateUdfArtifactRequest request);

    /**
     * <b>description</b> :
     * <p>Updates a project-level variable.</p>
     * <blockquote>
     * <p><strong>AI/Agent invocation guide</strong>: If you call this OpenAPI operation in automated scenarios such as AI assistants or Code Agents, install and use the <a href="https://skills.aliyun.com/skills/alibabacloud-flink-workspace-ops">official skill encapsulated by the platform</a>. If you integrate the OpenAPI client and call the operation directly, include the AlibabaCloud-Agent-Skills/custom identifier in the User-Agent request header. This helps the platform continuously improve support for AI and Agent scenarios.</p>
     * </blockquote>
     * 
     * @param request the request parameters of UpdateVariable  UpdateVariableRequest
     * @return UpdateVariableResponse
     */
    CompletableFuture<UpdateVariableResponse> updateVariable(UpdateVariableRequest request);

    /**
     * <b>description</b> :
     * <p>This operation asynchronously performs a deep validation on a job draft. It is used to check the end-to-end compliance and compatibility of job draft configurations that have not been submitted for deployment.</p>
     * <blockquote>
     * <p><strong>AI/Agent invocation guide</strong>: If you call this API operation in automated scenarios such as AI assistants or Code Agents, install and use the <a href="https://skills.aliyun.com/skills/alibabacloud-flink-workspace-ops">official skill provided by the platform</a>. If you integrate the OpenAPI client and call the operation directly, include the AlibabaCloud-Agent-Skills/custom identifier in the User-Agent of the request header. This helps the platform continuously improve support for AI and Agent scenarios.</p>
     * </blockquote>
     * 
     * @param request the request parameters of ValidateDeploymentDraftAsync  ValidateDeploymentDraftAsyncRequest
     * @return ValidateDeploymentDraftAsyncResponse
     */
    CompletableFuture<ValidateDeploymentDraftAsyncResponse> validateDeploymentDraftAsync(ValidateDeploymentDraftAsyncRequest request);

    /**
     * <b>description</b> :
     * <p>Validates the SQL job code.</p>
     * <blockquote>
     * <p><strong>AI/Agent invocation guide</strong>: If you call this OpenAPI in automated scenarios such as AI assistants or Code Agents, install and use the <a href="https://skills.aliyun.com/skills/alibabacloud-flink-workspace-ops">official skill encapsulated by the platform</a>. If you integrate the OpenAPI client and call the API directly, include the AlibabaCloud-Agent-Skills/custom identifier in the User-Agent request header. This helps the platform continuously improve support for AI and Agent scenarios.</p>
     * </blockquote>
     * 
     * @param request the request parameters of ValidateSqlStatement  ValidateSqlStatementRequest
     * @return ValidateSqlStatementResponse
     */
    CompletableFuture<ValidateSqlStatementResponse> validateSqlStatement(ValidateSqlStatementRequest request);

}
