// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.dms20250414;

import com.aliyun.core.utils.SdkAutoCloseable;
import com.aliyun.sdk.service.dms20250414.models.*;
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
     * <p>Enter the connection and authentication information for the data source. The connection is automatically tested before saving. If the test succeeds, the data source is created and metadata synchronization starts.</p>
     * 
     * @param request the request parameters of AddAgenticDataSource  AddAgenticDataSourceRequest
     * @return AddAgenticDataSourceResponse
     */
    CompletableFuture<AddAgenticDataSourceResponse> addAgenticDataSource(AddAgenticDataSourceRequest request);

    /**
     * @param request the request parameters of AddDataAgentMemory  AddDataAgentMemoryRequest
     * @return AddDataAgentMemoryResponse
     */
    CompletableFuture<AddDataAgentMemoryResponse> addDataAgentMemory(AddDataAgentMemoryRequest request);

    /**
     * @param request the request parameters of AddUserToDataAgentWorkspace  AddUserToDataAgentWorkspaceRequest
     * @return AddUserToDataAgentWorkspaceResponse
     */
    CompletableFuture<AddUserToDataAgentWorkspaceResponse> addUserToDataAgentWorkspace(AddUserToDataAgentWorkspaceRequest request);

    /**
     * @param request the request parameters of CheckDataAgentMemoryConfig  CheckDataAgentMemoryConfigRequest
     * @return CheckDataAgentMemoryConfigResponse
     */
    CompletableFuture<CheckDataAgentMemoryConfigResponse> checkDataAgentMemoryConfig(CheckDataAgentMemoryConfigRequest request);

    /**
     * <b>description</b> :
     * <p>Configure the airflow\.cfg file for DMS Airflow.</p>
     * 
     * @param request the request parameters of ConfigAirflow  ConfigAirflowRequest
     * @return ConfigAirflowResponse
     */
    CompletableFuture<ConfigAirflowResponse> configAirflow(ConfigAirflowRequest request);

    /**
     * @param request the request parameters of ConfigDataAgentMemory  ConfigDataAgentMemoryRequest
     * @return ConfigDataAgentMemoryResponse
     */
    CompletableFuture<ConfigDataAgentMemoryResponse> configDataAgentMemory(ConfigDataAgentMemoryRequest request);

    /**
     * @param request the request parameters of CreateAgent  CreateAgentRequest
     * @return CreateAgentResponse
     */
    CompletableFuture<CreateAgentResponse> createAgent(CreateAgentRequest request);

    /**
     * <b>description</b> :
     * <p>The credential is used to execute SQL statements through the data gateway (OneQuery) and can be restricted to the instance level or the database level.
     * Fixed properties of the credential:</p>
     * <ul>
     * <li>Validity period: 10 minutes after creation.</li>
     * <li>Maximum number of connections: 500.</li>
     * </ul>
     * 
     * @param request the request parameters of CreateAgenticSqlExecuteCredential  CreateAgenticSqlExecuteCredentialRequest
     * @return CreateAgenticSqlExecuteCredentialResponse
     */
    CompletableFuture<CreateAgenticSqlExecuteCredentialResponse> createAgenticSqlExecuteCredential(CreateAgenticSqlExecuteCredentialRequest request);

    /**
     * <b>description</b> :
     * <p>Creates an Airflow instance in a workspace.</p>
     * 
     * @param request the request parameters of CreateAirflow  CreateAirflowRequest
     * @return CreateAirflowResponse
     */
    CompletableFuture<CreateAirflowResponse> createAirflow(CreateAirflowRequest request);

    /**
     * @param request the request parameters of CreateAirflowLoginToken  CreateAirflowLoginTokenRequest
     * @return CreateAirflowLoginTokenResponse
     */
    CompletableFuture<CreateAirflowLoginTokenResponse> createAirflowLoginToken(CreateAirflowLoginTokenRequest request);

    /**
     * @param request the request parameters of CreateCustomAgent  CreateCustomAgentRequest
     * @return CreateCustomAgentResponse
     */
    CompletableFuture<CreateCustomAgentResponse> createCustomAgent(CreateCustomAgentRequest request);

    /**
     * @param request the request parameters of CreateDataAgentAccuracyTest  CreateDataAgentAccuracyTestRequest
     * @return CreateDataAgentAccuracyTestResponse
     */
    CompletableFuture<CreateDataAgentAccuracyTestResponse> createDataAgentAccuracyTest(CreateDataAgentAccuracyTestRequest request);

    /**
     * @param request the request parameters of CreateDataAgentFeedback  CreateDataAgentFeedbackRequest
     * @return CreateDataAgentFeedbackResponse
     */
    CompletableFuture<CreateDataAgentFeedbackResponse> createDataAgentFeedback(CreateDataAgentFeedbackRequest request);

    /**
     * @param request the request parameters of CreateDataAgentKnowledgeBase  CreateDataAgentKnowledgeBaseRequest
     * @return CreateDataAgentKnowledgeBaseResponse
     */
    CompletableFuture<CreateDataAgentKnowledgeBaseResponse> createDataAgentKnowledgeBase(CreateDataAgentKnowledgeBaseRequest request);

    /**
     * @param request the request parameters of CreateDataAgentSession  CreateDataAgentSessionRequest
     * @return CreateDataAgentSessionResponse
     */
    CompletableFuture<CreateDataAgentSessionResponse> createDataAgentSession(CreateDataAgentSessionRequest request);

    /**
     * @param request the request parameters of CreateDataAgentSkillMeta  CreateDataAgentSkillMetaRequest
     * @return CreateDataAgentSkillMetaResponse
     */
    CompletableFuture<CreateDataAgentSkillMetaResponse> createDataAgentSkillMeta(CreateDataAgentSkillMetaRequest request);

    /**
     * @param request the request parameters of CreateDataAgentTheme  CreateDataAgentThemeRequest
     * @return CreateDataAgentThemeResponse
     */
    CompletableFuture<CreateDataAgentThemeResponse> createDataAgentTheme(CreateDataAgentThemeRequest request);

    /**
     * @param request the request parameters of CreateDataAgentWorkspace  CreateDataAgentWorkspaceRequest
     * @return CreateDataAgentWorkspaceResponse
     */
    CompletableFuture<CreateDataAgentWorkspaceResponse> createDataAgentWorkspace(CreateDataAgentWorkspaceRequest request);

    /**
     * @param request the request parameters of CreateOneMetaSqlTemplate  CreateOneMetaSqlTemplateRequest
     * @return CreateOneMetaSqlTemplateResponse
     */
    CompletableFuture<CreateOneMetaSqlTemplateResponse> createOneMetaSqlTemplate(CreateOneMetaSqlTemplateRequest request);

    /**
     * <b>description</b> :
     * <p>After deletion, the data source can no longer establish connections and cannot be recovered by calling the enable API operation.</p>
     * 
     * @param request the request parameters of DeleteAgenticDataSource  DeleteAgenticDataSourceRequest
     * @return DeleteAgenticDataSourceResponse
     */
    CompletableFuture<DeleteAgenticDataSourceResponse> deleteAgenticDataSource(DeleteAgenticDataSourceRequest request);

    /**
     * <b>description</b> :
     * <p>After deletion, no new connections can be established for this data source, and it cannot be recovered by calling the enable operation.</p>
     * 
     * @param request the request parameters of DeleteAgenticVpcEndpoint  DeleteAgenticVpcEndpointRequest
     * @return DeleteAgenticVpcEndpointResponse
     */
    CompletableFuture<DeleteAgenticVpcEndpointResponse> deleteAgenticVpcEndpoint(DeleteAgenticVpcEndpointRequest request);

    /**
     * @param request the request parameters of DeleteAirflow  DeleteAirflowRequest
     * @return DeleteAirflowResponse
     */
    CompletableFuture<DeleteAirflowResponse> deleteAirflow(DeleteAirflowRequest request);

    /**
     * @param request the request parameters of DeleteCustomAgent  DeleteCustomAgentRequest
     * @return DeleteCustomAgentResponse
     */
    CompletableFuture<DeleteCustomAgentResponse> deleteCustomAgent(DeleteCustomAgentRequest request);

    /**
     * @param request the request parameters of DeleteDataAgent  DeleteDataAgentRequest
     * @return DeleteDataAgentResponse
     */
    CompletableFuture<DeleteDataAgentResponse> deleteDataAgent(DeleteDataAgentRequest request);

    /**
     * <b>description</b> :
     * <p>Deletes an accuracy test item.</p>
     * 
     * @param request the request parameters of DeleteDataAgentAccuracyTest  DeleteDataAgentAccuracyTestRequest
     * @return DeleteDataAgentAccuracyTestResponse
     */
    CompletableFuture<DeleteDataAgentAccuracyTestResponse> deleteDataAgentAccuracyTest(DeleteDataAgentAccuracyTestRequest request);

    /**
     * @param request the request parameters of DeleteDataAgentKnowledgeBase  DeleteDataAgentKnowledgeBaseRequest
     * @return DeleteDataAgentKnowledgeBaseResponse
     */
    CompletableFuture<DeleteDataAgentKnowledgeBaseResponse> deleteDataAgentKnowledgeBase(DeleteDataAgentKnowledgeBaseRequest request);

    /**
     * @param request the request parameters of DeleteDataAgentMcp  DeleteDataAgentMcpRequest
     * @return DeleteDataAgentMcpResponse
     */
    CompletableFuture<DeleteDataAgentMcpResponse> deleteDataAgentMcp(DeleteDataAgentMcpRequest request);

    /**
     * @param request the request parameters of DeleteDataAgentMemory  DeleteDataAgentMemoryRequest
     * @return DeleteDataAgentMemoryResponse
     */
    CompletableFuture<DeleteDataAgentMemoryResponse> deleteDataAgentMemory(DeleteDataAgentMemoryRequest request);

    /**
     * @param request the request parameters of DeleteDataAgentSkillMeta  DeleteDataAgentSkillMetaRequest
     * @return DeleteDataAgentSkillMetaResponse
     */
    CompletableFuture<DeleteDataAgentSkillMetaResponse> deleteDataAgentSkillMeta(DeleteDataAgentSkillMetaRequest request);

    /**
     * @param request the request parameters of DeleteDataAgentWorkspace  DeleteDataAgentWorkspaceRequest
     * @return DeleteDataAgentWorkspaceResponse
     */
    CompletableFuture<DeleteDataAgentWorkspaceResponse> deleteDataAgentWorkspace(DeleteDataAgentWorkspaceRequest request);

    /**
     * @param request the request parameters of DeleteDocument  DeleteDocumentRequest
     * @return DeleteDocumentResponse
     */
    CompletableFuture<DeleteDocumentResponse> deleteDocument(DeleteDocumentRequest request);

    /**
     * @param request the request parameters of DeleteDocumentChunks  DeleteDocumentChunksRequest
     * @return DeleteDocumentChunksResponse
     */
    CompletableFuture<DeleteDocumentChunksResponse> deleteDocumentChunks(DeleteDocumentChunksRequest request);

    /**
     * @param request the request parameters of DeleteFileUpload  DeleteFileUploadRequest
     * @return DeleteFileUploadResponse
     */
    CompletableFuture<DeleteFileUploadResponse> deleteFileUpload(DeleteFileUploadRequest request);

    /**
     * @param request the request parameters of DeleteOneMetaOssieModel  DeleteOneMetaOssieModelRequest
     * @return DeleteOneMetaOssieModelResponse
     */
    CompletableFuture<DeleteOneMetaOssieModelResponse> deleteOneMetaOssieModel(DeleteOneMetaOssieModelRequest request);

    /**
     * @param request the request parameters of DeleteOneMetaSqlTemplate  DeleteOneMetaSqlTemplateRequest
     * @return DeleteOneMetaSqlTemplateResponse
     */
    CompletableFuture<DeleteOneMetaSqlTemplateResponse> deleteOneMetaSqlTemplate(DeleteOneMetaSqlTemplateRequest request);

    /**
     * <b>description</b> :
     * <p>This operation permanently removes a specified code file or directory.</p>
     * 
     * @param request the request parameters of DeleteWorkspaceCode  DeleteWorkspaceCodeRequest
     * @return DeleteWorkspaceCodeResponse
     */
    CompletableFuture<DeleteWorkspaceCodeResponse> deleteWorkspaceCode(DeleteWorkspaceCodeRequest request);

    /**
     * @param request the request parameters of DescribeCustomAgent  DescribeCustomAgentRequest
     * @return DescribeCustomAgentResponse
     */
    CompletableFuture<DescribeCustomAgentResponse> describeCustomAgent(DescribeCustomAgentRequest request);

    /**
     * @param request the request parameters of DescribeCustomAgentMonitorMetrics  DescribeCustomAgentMonitorMetricsRequest
     * @return DescribeCustomAgentMonitorMetricsResponse
     */
    CompletableFuture<DescribeCustomAgentMonitorMetricsResponse> describeCustomAgentMonitorMetrics(DescribeCustomAgentMonitorMetricsRequest request);

    /**
     * @param request the request parameters of DescribeDataAgentMetrics  DescribeDataAgentMetricsRequest
     * @return DescribeDataAgentMetricsResponse
     */
    CompletableFuture<DescribeDataAgentMetricsResponse> describeDataAgentMetrics(DescribeDataAgentMetricsRequest request);

    /**
     * @param request the request parameters of DescribeDataAgentSession  DescribeDataAgentSessionRequest
     * @return DescribeDataAgentSessionResponse
     */
    CompletableFuture<DescribeDataAgentSessionResponse> describeDataAgentSession(DescribeDataAgentSessionRequest request);

    /**
     * @param request the request parameters of DescribeDataAgentSkillDownload  DescribeDataAgentSkillDownloadRequest
     * @return DescribeDataAgentSkillDownloadResponse
     */
    CompletableFuture<DescribeDataAgentSkillDownloadResponse> describeDataAgentSkillDownload(DescribeDataAgentSkillDownloadRequest request);

    /**
     * @param request the request parameters of DescribeDataAgentTheme  DescribeDataAgentThemeRequest
     * @return DescribeDataAgentThemeResponse
     */
    CompletableFuture<DescribeDataAgentThemeResponse> describeDataAgentTheme(DescribeDataAgentThemeRequest request);

    /**
     * @param request the request parameters of DescribeDataAgentUserPermissions  DescribeDataAgentUserPermissionsRequest
     * @return DescribeDataAgentUserPermissionsResponse
     */
    CompletableFuture<DescribeDataAgentUserPermissionsResponse> describeDataAgentUserPermissions(DescribeDataAgentUserPermissionsRequest request);

    /**
     * @param request the request parameters of DescribeDocument  DescribeDocumentRequest
     * @return DescribeDocumentResponse
     */
    CompletableFuture<DescribeDocumentResponse> describeDocument(DescribeDocumentRequest request);

    /**
     * @param request the request parameters of DescribeFileUploadSignature  DescribeFileUploadSignatureRequest
     * @return DescribeFileUploadSignatureResponse
     */
    CompletableFuture<DescribeFileUploadSignatureResponse> describeFileUploadSignature(DescribeFileUploadSignatureRequest request);

    /**
     * @param request the request parameters of DescribeKnowledgeBaseStats  DescribeKnowledgeBaseStatsRequest
     * @return DescribeKnowledgeBaseStatsResponse
     */
    CompletableFuture<DescribeKnowledgeBaseStatsResponse> describeKnowledgeBaseStats(DescribeKnowledgeBaseStatsRequest request);

    /**
     * @param request the request parameters of DescribeKnowledgeBaseUploadSignature  DescribeKnowledgeBaseUploadSignatureRequest
     * @return DescribeKnowledgeBaseUploadSignatureResponse
     */
    CompletableFuture<DescribeKnowledgeBaseUploadSignatureResponse> describeKnowledgeBaseUploadSignature(DescribeKnowledgeBaseUploadSignatureRequest request);

    /**
     * @param request the request parameters of DescribeSkillFileUploadSignature  DescribeSkillFileUploadSignatureRequest
     * @return DescribeSkillFileUploadSignatureResponse
     */
    CompletableFuture<DescribeSkillFileUploadSignatureResponse> describeSkillFileUploadSignature(DescribeSkillFileUploadSignatureRequest request);

    /**
     * @param request the request parameters of FileUploadCallback  FileUploadCallbackRequest
     * @return FileUploadCallbackResponse
     */
    CompletableFuture<FileUploadCallbackResponse> fileUploadCallback(FileUploadCallbackRequest request);

    /**
     * <b>description</b> :
     * <p>Specify the install token issued by IssueAgenticInstallToken to query the agent generated or reused after the token is redeemed. The request fails if the install token does not exist. If the token has not been redeemed, or the associated credential or agent does not exist, the API call succeeds but Data is empty.</p>
     * 
     * @param request the request parameters of GetAgenticAgentByInstallToken  GetAgenticAgentByInstallTokenRequest
     * @return GetAgenticAgentByInstallTokenResponse
     */
    CompletableFuture<GetAgenticAgentByInstallTokenResponse> getAgenticAgentByInstallToken(GetAgenticAgentByInstallTokenRequest request);

    /**
     * @param request the request parameters of GetAgenticCatalog  GetAgenticCatalogRequest
     * @return GetAgenticCatalogResponse
     */
    CompletableFuture<GetAgenticCatalogResponse> getAgenticCatalog(GetAgenticCatalogRequest request);

    /**
     * <b>description</b> :
     * <p>Queries the connection, authentication, status, and metadata catalog information of a specified data source under the current account. Only masked values are returned for passwords.</p>
     * 
     * @param request the request parameters of GetAgenticDataSource  GetAgenticDataSourceRequest
     * @return GetAgenticDataSourceResponse
     */
    CompletableFuture<GetAgenticDataSourceResponse> getAgenticDataSource(GetAgenticDataSourceRequest request);

    /**
     * @param request the request parameters of GetAgenticDatabase  GetAgenticDatabaseRequest
     * @return GetAgenticDatabaseResponse
     */
    CompletableFuture<GetAgenticDatabaseResponse> getAgenticDatabase(GetAgenticDatabaseRequest request);

    /**
     * @param request the request parameters of GetAgenticTableColumn  GetAgenticTableColumnRequest
     * @return GetAgenticTableColumnResponse
     */
    CompletableFuture<GetAgenticTableColumnResponse> getAgenticTableColumn(GetAgenticTableColumnRequest request);

    /**
     * @param request the request parameters of GetAgenticTableIndex  GetAgenticTableIndexRequest
     * @return GetAgenticTableIndexResponse
     */
    CompletableFuture<GetAgenticTableIndexResponse> getAgenticTableIndex(GetAgenticTableIndexRequest request);

    /**
     * @param request the request parameters of GetAirflow  GetAirflowRequest
     * @return GetAirflowResponse
     */
    CompletableFuture<GetAirflowResponse> getAirflow(GetAirflowRequest request);

    /**
     * <b>description</b> :
     * <h2>Request Description</h2>
     * <ul>
     * <li>The response is returned as an SSE stream, where each event follows the <code>SSEEvent</code> schema and contains meta-information such as the message level.</li>
     * <li>The <code>content</code> field in each SSE event may carry actual message text or a JSON object, depending on the value of <code>content_type</code>.</li>
     * </ul>
     * 
     * @param request the request parameters of GetChatContent  GetChatContentRequest
     * @return GetChatContentResponse
     */
    CompletableFuture<GetChatContentResponse> getChatContent(GetChatContentRequest request);

    ResponseIterable<GetChatContentResponseBody> getChatContentWithResponseIterable(GetChatContentRequest request);

    /**
     * @param request the request parameters of GetDataAgentMcp  GetDataAgentMcpRequest
     * @return GetDataAgentMcpResponse
     */
    CompletableFuture<GetDataAgentMcpResponse> getDataAgentMcp(GetDataAgentMcpRequest request);

    /**
     * @param request the request parameters of GetDataAgentSubAccountInfo  GetDataAgentSubAccountInfoRequest
     * @return GetDataAgentSubAccountInfoResponse
     */
    CompletableFuture<GetDataAgentSubAccountInfoResponse> getDataAgentSubAccountInfo(GetDataAgentSubAccountInfoRequest request);

    /**
     * <b>description</b> :
     * <p>Queries the model usage summary data of DataAgent analysis tasks within a specified time range, including the number of models used, total number of model calls, total tokens consumed, and peak TPM. This data is used to analyze and monitor the model resource consumption of DataAgent analysis tasks.</p>
     * 
     * @param request the request parameters of GetDataAgentTaskModelUsage  GetDataAgentTaskModelUsageRequest
     * @return GetDataAgentTaskModelUsageResponse
     */
    CompletableFuture<GetDataAgentTaskModelUsageResponse> getDataAgentTaskModelUsage(GetDataAgentTaskModelUsageRequest request);

    /**
     * <b>description</b> :
     * <p>Queries the time-series metrics of tokens per minute (TPM) for DataAgent analytical task model usage within a specified time range, and returns the number of tokens consumed in each statistical interval at a minute-level granularity to analyze the trend of model usage over time.</p>
     * 
     * @param request the request parameters of GetDataAgentTaskModelUsageMetrics  GetDataAgentTaskModelUsageMetricsRequest
     * @return GetDataAgentTaskModelUsageMetricsResponse
     */
    CompletableFuture<GetDataAgentTaskModelUsageMetricsResponse> getDataAgentTaskModelUsageMetrics(GetDataAgentTaskModelUsageMetricsRequest request);

    /**
     * @param request the request parameters of GetDataAgentThemeUploadSignature  GetDataAgentThemeUploadSignatureRequest
     * @return GetDataAgentThemeUploadSignatureResponse
     */
    CompletableFuture<GetDataAgentThemeUploadSignatureResponse> getDataAgentThemeUploadSignature(GetDataAgentThemeUploadSignatureRequest request);

    /**
     * @param request the request parameters of GetDataAgentWorkspaceInfo  GetDataAgentWorkspaceInfoRequest
     * @return GetDataAgentWorkspaceInfoResponse
     */
    CompletableFuture<GetDataAgentWorkspaceInfoResponse> getDataAgentWorkspaceInfo(GetDataAgentWorkspaceInfoRequest request);

    /**
     * @param request the request parameters of GetListMcpServerToolsResult  GetListMcpServerToolsResultRequest
     * @return GetListMcpServerToolsResultResponse
     */
    CompletableFuture<GetListMcpServerToolsResultResponse> getListMcpServerToolsResult(GetListMcpServerToolsResultRequest request);

    /**
     * @param request the request parameters of GetMyAgenticNotificationChannelAuthorizeUrl  GetMyAgenticNotificationChannelAuthorizeUrlRequest
     * @return GetMyAgenticNotificationChannelAuthorizeUrlResponse
     */
    CompletableFuture<GetMyAgenticNotificationChannelAuthorizeUrlResponse> getMyAgenticNotificationChannelAuthorizeUrl(GetMyAgenticNotificationChannelAuthorizeUrlRequest request);

    /**
     * @param request the request parameters of GetNotebookAndSubmitTask  GetNotebookAndSubmitTaskRequest
     * @return GetNotebookAndSubmitTaskResponse
     */
    CompletableFuture<GetNotebookAndSubmitTaskResponse> getNotebookAndSubmitTask(GetNotebookAndSubmitTaskRequest request);

    /**
     * @param request the request parameters of GetNotebookTaskStatus  GetNotebookTaskStatusRequest
     * @return GetNotebookTaskStatusResponse
     */
    CompletableFuture<GetNotebookTaskStatusResponse> getNotebookTaskStatus(GetNotebookTaskStatusRequest request);

    /**
     * @param request the request parameters of GetOneMetaOssieModel  GetOneMetaOssieModelRequest
     * @return GetOneMetaOssieModelResponse
     */
    CompletableFuture<GetOneMetaOssieModelResponse> getOneMetaOssieModel(GetOneMetaOssieModelRequest request);

    /**
     * <b>description</b> :
     * <p>When you call this operation, the service endpoint must match the region where the instance resides. Otherwise, the complete SQL window operation logs cannot be retrieved.</p>
     * 
     * @param request the request parameters of GetSqlConsoleOperationLog  GetSqlConsoleOperationLogRequest
     * @return GetSqlConsoleOperationLogResponse
     */
    CompletableFuture<GetSqlConsoleOperationLogResponse> getSqlConsoleOperationLog(GetSqlConsoleOperationLogRequest request);

    /**
     * <b>description</b> :
     * <p>Obtains the resource configuration limit information and the instance purchase status of the workspace.</p>
     * 
     * @param request the request parameters of GetWorkspaceCode  GetWorkspaceCodeRequest
     * @return GetWorkspaceCodeResponse
     */
    CompletableFuture<GetWorkspaceCodeResponse> getWorkspaceCode(GetWorkspaceCodeRequest request);

    /**
     * <b>description</b> :
     * <p>This operation retrieves the deployment configuration of a workspace. The configuration includes details such as repository and branch information, and directories to exclude.</p>
     * 
     * @param request the request parameters of GetWorkspaceCodePublishSetting  GetWorkspaceCodePublishSettingRequest
     * @return GetWorkspaceCodePublishSettingResponse
     */
    CompletableFuture<GetWorkspaceCodePublishSettingResponse> getWorkspaceCodePublishSetting(GetWorkspaceCodePublishSettingRequest request);

    /**
     * <b>description</b> :
     * <p>Retrieves the resource quotas and instance status for a workspace.</p>
     * 
     * @param request the request parameters of GetWorkspaceQuota  GetWorkspaceQuotaRequest
     * @return GetWorkspaceQuotaResponse
     */
    CompletableFuture<GetWorkspaceQuotaResponse> getWorkspaceQuota(GetWorkspaceQuotaRequest request);

    /**
     * @param request the request parameters of ImportOneMetaOssieModel  ImportOneMetaOssieModelRequest
     * @return ImportOneMetaOssieModelResponse
     */
    CompletableFuture<ImportOneMetaOssieModelResponse> importOneMetaOssieModel(ImportOneMetaOssieModelRequest request);

    /**
     * @param request the request parameters of InitWorkspaceSystemMcpServer  InitWorkspaceSystemMcpServerRequest
     * @return InitWorkspaceSystemMcpServerResponse
     */
    CompletableFuture<InitWorkspaceSystemMcpServerResponse> initWorkspaceSystemMcpServer(InitWorkspaceSystemMcpServerRequest request);

    /**
     * <b>description</b> :
     * <p>Imports an MCP into DataAgent.</p>
     * 
     * @param request the request parameters of InstallDataAgentMcp  InstallDataAgentMcpRequest
     * @return InstallDataAgentMcpResponse
     */
    CompletableFuture<InstallDataAgentMcpResponse> installDataAgentMcp(InstallDataAgentMcpRequest request);

    /**
     * @param request the request parameters of ListAgenticCatalog  ListAgenticCatalogRequest
     * @return ListAgenticCatalogResponse
     */
    CompletableFuture<ListAgenticCatalogResponse> listAgenticCatalog(ListAgenticCatalogRequest request);

    /**
     * <b>description</b> :
     * <p>You can filter data sources by type, status, endpoint, port, source, and connection target name. You can also perform a fuzzy search by name or endpoint. If multiple filter conditions are specified, the intersection of the conditions is used.</p>
     * 
     * @param request the request parameters of ListAgenticDataSources  ListAgenticDataSourcesRequest
     * @return ListAgenticDataSourcesResponse
     */
    CompletableFuture<ListAgenticDataSourcesResponse> listAgenticDataSources(ListAgenticDataSourcesRequest request);

    /**
     * @param request the request parameters of ListAgenticDatabase  ListAgenticDatabaseRequest
     * @return ListAgenticDatabaseResponse
     */
    CompletableFuture<ListAgenticDatabaseResponse> listAgenticDatabase(ListAgenticDatabaseRequest request);

    /**
     * @param request the request parameters of ListAgenticGlobalSqlExecutionHistories  ListAgenticGlobalSqlExecutionHistoriesRequest
     * @return ListAgenticGlobalSqlExecutionHistoriesResponse
     */
    CompletableFuture<ListAgenticGlobalSqlExecutionHistoriesResponse> listAgenticGlobalSqlExecutionHistories(ListAgenticGlobalSqlExecutionHistoriesRequest request);

    /**
     * <b>description</b> :
     * <p>This operation returns the enabled system default policies and the user policies of the current Alibaba Cloud account.</p>
     * <ul>
     * <li>System default policies are placed at the beginning of the list. Only policies in the ON (enabled) state are returned, and they are not filtered by PolicyStatus or IncludeArchived.</li>
     * <li>Page and Size are used to paginate user policies. Each call also returns up to Size enabled system default policies. Therefore, the number of entries in Data may be greater than Size, and the same system default policies may be repeatedly returned during pagination.</li>
     * <li>TotalCount is the sum of the number of all enabled system default policies and the number of user policies that meet the filter conditions.</li>
     * <li>You can use Readonly to distinguish between the two types of policies: true indicates a system default policy, and false indicates a user policy.</li>
     * </ul>
     * 
     * @param request the request parameters of ListAgenticSecurityPolicies  ListAgenticSecurityPoliciesRequest
     * @return ListAgenticSecurityPoliciesResponse
     */
    CompletableFuture<ListAgenticSecurityPoliciesResponse> listAgenticSecurityPolicies(ListAgenticSecurityPoliciesRequest request);

    /**
     * @param request the request parameters of ListAgenticSqlExecutionHistories  ListAgenticSqlExecutionHistoriesRequest
     * @return ListAgenticSqlExecutionHistoriesResponse
     */
    CompletableFuture<ListAgenticSqlExecutionHistoriesResponse> listAgenticSqlExecutionHistories(ListAgenticSqlExecutionHistoriesRequest request);

    /**
     * @param request the request parameters of ListAgenticTableBaseInfo  ListAgenticTableBaseInfoRequest
     * @return ListAgenticTableBaseInfoResponse
     */
    CompletableFuture<ListAgenticTableBaseInfoResponse> listAgenticTableBaseInfo(ListAgenticTableBaseInfoRequest request);

    /**
     * <b>description</b> :
     * <p>Lists the available Airflow versions.</p>
     * 
     * @param request the request parameters of ListAirflowVersions  ListAirflowVersionsRequest
     * @return ListAirflowVersionsResponse
     */
    CompletableFuture<ListAirflowVersionsResponse> listAirflowVersions(ListAirflowVersionsRequest request);

    /**
     * @param request the request parameters of ListAirflows  ListAirflowsRequest
     * @return ListAirflowsResponse
     */
    CompletableFuture<ListAirflowsResponse> listAirflows(ListAirflowsRequest request);

    /**
     * @param request the request parameters of ListCustomAgent  ListCustomAgentRequest
     * @return ListCustomAgentResponse
     */
    CompletableFuture<ListCustomAgentResponse> listCustomAgent(ListCustomAgentRequest request);

    /**
     * @param request the request parameters of ListCustomAgentMonitorSessions  ListCustomAgentMonitorSessionsRequest
     * @return ListCustomAgentMonitorSessionsResponse
     */
    CompletableFuture<ListCustomAgentMonitorSessionsResponse> listCustomAgentMonitorSessions(ListCustomAgentMonitorSessionsRequest request);

    /**
     * <b>description</b> :
     * <p>Lists the accuracy test configuration items that meet the specified conditions.</p>
     * 
     * @param request the request parameters of ListDataAgentAccuracyTestInstances  ListDataAgentAccuracyTestInstancesRequest
     * @return ListDataAgentAccuracyTestInstancesResponse
     */
    CompletableFuture<ListDataAgentAccuracyTestInstancesResponse> listDataAgentAccuracyTestInstances(ListDataAgentAccuracyTestInstancesRequest request);

    /**
     * <b>description</b> :
     * <p>Retrieves the execution results of a self-test task.</p>
     * 
     * @param request the request parameters of ListDataAgentAccuracyTestResults  ListDataAgentAccuracyTestResultsRequest
     * @return ListDataAgentAccuracyTestResultsResponse
     */
    CompletableFuture<ListDataAgentAccuracyTestResultsResponse> listDataAgentAccuracyTestResults(ListDataAgentAccuracyTestResultsRequest request);

    /**
     * <b>description</b> :
     * <p>Queries the running status of self-test nodes by using paging. If AccuracyTestInsId or AccuracyTestTaskId is empty, all test nodes are queried.</p>
     * 
     * @param request the request parameters of ListDataAgentAccuracyTestTasks  ListDataAgentAccuracyTestTasksRequest
     * @return ListDataAgentAccuracyTestTasksResponse
     */
    CompletableFuture<ListDataAgentAccuracyTestTasksResponse> listDataAgentAccuracyTestTasks(ListDataAgentAccuracyTestTasksRequest request);

    /**
     * @param request the request parameters of ListDataAgentMcp  ListDataAgentMcpRequest
     * @return ListDataAgentMcpResponse
     */
    CompletableFuture<ListDataAgentMcpResponse> listDataAgentMcp(ListDataAgentMcpRequest request);

    /**
     * @param request the request parameters of ListDataAgentMemory  ListDataAgentMemoryRequest
     * @return ListDataAgentMemoryResponse
     */
    CompletableFuture<ListDataAgentMemoryResponse> listDataAgentMemory(ListDataAgentMemoryRequest request);

    /**
     * @param request the request parameters of ListDataAgentSession  ListDataAgentSessionRequest
     * @return ListDataAgentSessionResponse
     */
    CompletableFuture<ListDataAgentSessionResponse> listDataAgentSession(ListDataAgentSessionRequest request);

    /**
     * @param request the request parameters of ListDataAgentSkillMeta  ListDataAgentSkillMetaRequest
     * @return ListDataAgentSkillMetaResponse
     */
    CompletableFuture<ListDataAgentSkillMetaResponse> listDataAgentSkillMeta(ListDataAgentSkillMetaRequest request);

    /**
     * @param request the request parameters of ListDataAgentTheme  ListDataAgentThemeRequest
     * @return ListDataAgentThemeResponse
     */
    CompletableFuture<ListDataAgentThemeResponse> listDataAgentTheme(ListDataAgentThemeRequest request);

    /**
     * @param request the request parameters of ListDataAgentWorkspace  ListDataAgentWorkspaceRequest
     * @return ListDataAgentWorkspaceResponse
     */
    CompletableFuture<ListDataAgentWorkspaceResponse> listDataAgentWorkspace(ListDataAgentWorkspaceRequest request);

    /**
     * @param request the request parameters of ListDataAgentWorkspaceMember  ListDataAgentWorkspaceMemberRequest
     * @return ListDataAgentWorkspaceMemberResponse
     */
    CompletableFuture<ListDataAgentWorkspaceMemberResponse> listDataAgentWorkspaceMember(ListDataAgentWorkspaceMemberRequest request);

    /**
     * @param request the request parameters of ListDataCenterDatabase  ListDataCenterDatabaseRequest
     * @return ListDataCenterDatabaseResponse
     */
    CompletableFuture<ListDataCenterDatabaseResponse> listDataCenterDatabase(ListDataCenterDatabaseRequest request);

    /**
     * @param request the request parameters of ListDataCenterTable  ListDataCenterTableRequest
     * @return ListDataCenterTableResponse
     */
    CompletableFuture<ListDataCenterTableResponse> listDataCenterTable(ListDataCenterTableRequest request);

    /**
     * @param request the request parameters of ListDocumentChunks  ListDocumentChunksRequest
     * @return ListDocumentChunksResponse
     */
    CompletableFuture<ListDocumentChunksResponse> listDocumentChunks(ListDocumentChunksRequest request);

    /**
     * @param request the request parameters of ListDocuments  ListDocumentsRequest
     * @return ListDocumentsResponse
     */
    CompletableFuture<ListDocumentsResponse> listDocuments(ListDocumentsRequest request);

    /**
     * @param request the request parameters of ListFileUpload  ListFileUploadRequest
     * @return ListFileUploadResponse
     */
    CompletableFuture<ListFileUploadResponse> listFileUpload(ListFileUploadRequest request);

    /**
     * @param request the request parameters of ListKnowledgeBases  ListKnowledgeBasesRequest
     * @return ListKnowledgeBasesResponse
     */
    CompletableFuture<ListKnowledgeBasesResponse> listKnowledgeBases(ListKnowledgeBasesRequest request);

    /**
     * @param request the request parameters of ListMyAgenticNotificationChannelConfigs  ListMyAgenticNotificationChannelConfigsRequest
     * @return ListMyAgenticNotificationChannelConfigsResponse
     */
    CompletableFuture<ListMyAgenticNotificationChannelConfigsResponse> listMyAgenticNotificationChannelConfigs(ListMyAgenticNotificationChannelConfigsRequest request);

    /**
     * @param request the request parameters of ListOneMetaOssieModels  ListOneMetaOssieModelsRequest
     * @return ListOneMetaOssieModelsResponse
     */
    CompletableFuture<ListOneMetaOssieModelsResponse> listOneMetaOssieModels(ListOneMetaOssieModelsRequest request);

    /**
     * @param request the request parameters of ListOneMetaSqlTemplates  ListOneMetaSqlTemplatesRequest
     * @return ListOneMetaSqlTemplatesResponse
     */
    CompletableFuture<ListOneMetaSqlTemplatesResponse> listOneMetaSqlTemplates(ListOneMetaSqlTemplatesRequest request);

    /**
     * <b>description</b> :
     * <p>This operation lists the code files and directories at a specified path in a workspace.</p>
     * 
     * @param request the request parameters of ListWorkspaceCode  ListWorkspaceCodeRequest
     * @return ListWorkspaceCodeResponse
     */
    CompletableFuture<ListWorkspaceCodeResponse> listWorkspaceCode(ListWorkspaceCodeRequest request);

    /**
     * @param request the request parameters of ModifyCustomAgent  ModifyCustomAgentRequest
     * @return ModifyCustomAgentResponse
     */
    CompletableFuture<ModifyCustomAgentResponse> modifyCustomAgent(ModifyCustomAgentRequest request);

    /**
     * <b>description</b> :
     * <p>Modifies the configuration of an MCP server.</p>
     * 
     * @param request the request parameters of ModifyDataAgentMcp  ModifyDataAgentMcpRequest
     * @return ModifyDataAgentMcpResponse
     */
    CompletableFuture<ModifyDataAgentMcpResponse> modifyDataAgentMcp(ModifyDataAgentMcpRequest request);

    /**
     * @param request the request parameters of ModifyDataAgentTheme  ModifyDataAgentThemeRequest
     * @return ModifyDataAgentThemeResponse
     */
    CompletableFuture<ModifyDataAgentThemeResponse> modifyDataAgentTheme(ModifyDataAgentThemeRequest request);

    /**
     * @param request the request parameters of OperateCustomAgent  OperateCustomAgentRequest
     * @return OperateCustomAgentResponse
     */
    CompletableFuture<OperateCustomAgentResponse> operateCustomAgent(OperateCustomAgentRequest request);

    /**
     * <b>description</b> :
     * <p>Redeploys an Airflow instance.</p>
     * 
     * @param request the request parameters of RedeployAirflow  RedeployAirflowRequest
     * @return RedeployAirflowResponse
     */
    CompletableFuture<RedeployAirflowResponse> redeployAirflow(RedeployAirflowRequest request);

    /**
     * @param request the request parameters of RemoveUserToDataAgentWorkspace  RemoveUserToDataAgentWorkspaceRequest
     * @return RemoveUserToDataAgentWorkspaceResponse
     */
    CompletableFuture<RemoveUserToDataAgentWorkspaceResponse> removeUserToDataAgentWorkspace(RemoveUserToDataAgentWorkspaceRequest request);

    /**
     * @param request the request parameters of ResetAgenticApiKey  ResetAgenticApiKeyRequest
     * @return ResetAgenticApiKeyResponse
     */
    CompletableFuture<ResetAgenticApiKeyResponse> resetAgenticApiKey(ResetAgenticApiKeyRequest request);

    /**
     * @param request the request parameters of RetrieveKnowledgeBase  RetrieveKnowledgeBaseRequest
     * @return RetrieveKnowledgeBaseResponse
     */
    CompletableFuture<RetrieveKnowledgeBaseResponse> retrieveKnowledgeBase(RetrieveKnowledgeBaseRequest request);

    /**
     * <b>description</b> :
     * <p>Publishes workspace code.</p>
     * 
     * @param request the request parameters of SaveWorkspaceCode  SaveWorkspaceCodeRequest
     * @return SaveWorkspaceCodeResponse
     */
    CompletableFuture<SaveWorkspaceCodeResponse> saveWorkspaceCode(SaveWorkspaceCodeRequest request);

    /**
     * @param request the request parameters of SearchAgenticCatalog  SearchAgenticCatalogRequest
     * @return SearchAgenticCatalogResponse
     */
    CompletableFuture<SearchAgenticCatalogResponse> searchAgenticCatalog(SearchAgenticCatalogRequest request);

    /**
     * @param request the request parameters of SearchAgenticDatabase  SearchAgenticDatabaseRequest
     * @return SearchAgenticDatabaseResponse
     */
    CompletableFuture<SearchAgenticDatabaseResponse> searchAgenticDatabase(SearchAgenticDatabaseRequest request);

    /**
     * <b>description</b> :
     * <h2>Request description</h2>
     * <ul>
     * <li>The default value of message_type is primary. Set this parameter to additional or cancel when you need to append information or cancel the session.</li>
     * <li>The reply_to field specifies the agent message to which this message responds. The default value is 0.</li>
     * <li>The question field is required when message_type is set to additional.</li>
     * <li>You can use quoted_message to quote previous messages from the user.</li>
     * </ul>
     * 
     * @param request the request parameters of SendChatMessage  SendChatMessageRequest
     * @return SendChatMessageResponse
     */
    CompletableFuture<SendChatMessageResponse> sendChatMessage(SendChatMessageRequest request);

    /**
     * <b>description</b> :
     * <p>Sets the default code deployment configuration for a workspace. This configuration includes the Git repository branch and the directories to exclude from deployment.</p>
     * 
     * @param request the request parameters of SetWorkspaceCodePublishSetting  SetWorkspaceCodePublishSettingRequest
     * @return SetWorkspaceCodePublishSettingResponse
     */
    CompletableFuture<SetWorkspaceCodePublishSettingResponse> setWorkspaceCodePublishSetting(SetWorkspaceCodePublishSettingRequest request);

    /**
     * <b>description</b> :
     * <p>Sets the workspace quota.</p>
     * 
     * @param request the request parameters of SetWorkspaceQuota  SetWorkspaceQuotaRequest
     * @return SetWorkspaceQuotaResponse
     */
    CompletableFuture<SetWorkspaceQuotaResponse> setWorkspaceQuota(SetWorkspaceQuotaRequest request);

    /**
     * <b>description</b> :
     * <p>Initiates an accuracy self-test task.</p>
     * 
     * @param request the request parameters of StartDataAgentAccuracyTestTask  StartDataAgentAccuracyTestTaskRequest
     * @return StartDataAgentAccuracyTestTaskResponse
     */
    CompletableFuture<StartDataAgentAccuracyTestTaskResponse> startDataAgentAccuracyTestTask(StartDataAgentAccuracyTestTaskRequest request);

    /**
     * @param request the request parameters of StartListMcpServerTools  StartListMcpServerToolsRequest
     * @return StartListMcpServerToolsResponse
     */
    CompletableFuture<StartListMcpServerToolsResponse> startListMcpServerTools(StartListMcpServerToolsRequest request);

    /**
     * <b>description</b> :
     * <p>Stops an accuracy self-test task.</p>
     * 
     * @param request the request parameters of StopDataAgentAccuracyTestTask  StopDataAgentAccuracyTestTaskRequest
     * @return StopDataAgentAccuracyTestTaskResponse
     */
    CompletableFuture<StopDataAgentAccuracyTestTaskResponse> stopDataAgentAccuracyTestTask(StopDataAgentAccuracyTestTaskRequest request);

    /**
     * <b>description</b> :
     * <p>Validates only the connection information passed in the current request without creating or modifying a data source. When testing an existing data source, you can pass DataSourceUuid to reuse the saved password.</p>
     * 
     * @param request the request parameters of TestAgenticDataSourceConnection  TestAgenticDataSourceConnectionRequest
     * @return TestAgenticDataSourceConnectionResponse
     */
    CompletableFuture<TestAgenticDataSourceConnectionResponse> testAgenticDataSourceConnection(TestAgenticDataSourceConnectionRequest request);

    /**
     * <b>description</b> :
     * <p>Only the parameters passed in the current request are modified. Unpassed parameters remain unchanged. The data source type cannot be modified.</p>
     * 
     * @param request the request parameters of UpdateAgenticDataSource  UpdateAgenticDataSourceRequest
     * @return UpdateAgenticDataSourceResponse
     */
    CompletableFuture<UpdateAgenticDataSourceResponse> updateAgenticDataSource(UpdateAgenticDataSourceRequest request);

    /**
     * <b>description</b> :
     * <p>Creates an Airflow instance in a workspace.</p>
     * 
     * @param request the request parameters of UpdateAirflow  UpdateAirflowRequest
     * @return UpdateAirflowResponse
     */
    CompletableFuture<UpdateAirflowResponse> updateAirflow(UpdateAirflowRequest request);

    /**
     * <b>description</b> :
     * <p>Updates an accuracy test item.</p>
     * 
     * @param request the request parameters of UpdateDataAgentAccuracyTest  UpdateDataAgentAccuracyTestRequest
     * @return UpdateDataAgentAccuracyTestResponse
     */
    CompletableFuture<UpdateDataAgentAccuracyTestResponse> updateDataAgentAccuracyTest(UpdateDataAgentAccuracyTestRequest request);

    /**
     * @param request the request parameters of UpdateDataAgentMemory  UpdateDataAgentMemoryRequest
     * @return UpdateDataAgentMemoryResponse
     */
    CompletableFuture<UpdateDataAgentMemoryResponse> updateDataAgentMemory(UpdateDataAgentMemoryRequest request);

    /**
     * @param request the request parameters of UpdateDataAgentSpaceInfo  UpdateDataAgentSpaceInfoRequest
     * @return UpdateDataAgentSpaceInfoResponse
     */
    CompletableFuture<UpdateDataAgentSpaceInfoResponse> updateDataAgentSpaceInfo(UpdateDataAgentSpaceInfoRequest request);

    /**
     * @param request the request parameters of UpdateDataAgentWorkspaceMemberRole  UpdateDataAgentWorkspaceMemberRoleRequest
     * @return UpdateDataAgentWorkspaceMemberRoleResponse
     */
    CompletableFuture<UpdateDataAgentWorkspaceMemberRoleResponse> updateDataAgentWorkspaceMemberRole(UpdateDataAgentWorkspaceMemberRoleRequest request);

    /**
     * @param request the request parameters of UpdateDocument  UpdateDocumentRequest
     * @return UpdateDocumentResponse
     */
    CompletableFuture<UpdateDocumentResponse> updateDocument(UpdateDocumentRequest request);

    /**
     * @param request the request parameters of UpdateKnowledgeBase  UpdateKnowledgeBaseRequest
     * @return UpdateKnowledgeBaseResponse
     */
    CompletableFuture<UpdateKnowledgeBaseResponse> updateKnowledgeBase(UpdateKnowledgeBaseRequest request);

    /**
     * @param request the request parameters of UpdateMyAgenticNotificationChannelConfig  UpdateMyAgenticNotificationChannelConfigRequest
     * @return UpdateMyAgenticNotificationChannelConfigResponse
     */
    CompletableFuture<UpdateMyAgenticNotificationChannelConfigResponse> updateMyAgenticNotificationChannelConfig(UpdateMyAgenticNotificationChannelConfigRequest request);

    /**
     * @param request the request parameters of UpdateOneMetaOssieModel  UpdateOneMetaOssieModelRequest
     * @return UpdateOneMetaOssieModelResponse
     */
    CompletableFuture<UpdateOneMetaOssieModelResponse> updateOneMetaOssieModel(UpdateOneMetaOssieModelRequest request);

    /**
     * @param request the request parameters of UpdateOneMetaSqlTemplate  UpdateOneMetaSqlTemplateRequest
     * @return UpdateOneMetaSqlTemplateResponse
     */
    CompletableFuture<UpdateOneMetaSqlTemplateResponse> updateOneMetaSqlTemplate(UpdateOneMetaSqlTemplateRequest request);

    /**
     * @param request the request parameters of UploadDocument  UploadDocumentRequest
     * @return UploadDocumentResponse
     */
    CompletableFuture<UploadDocumentResponse> uploadDocument(UploadDocumentRequest request);

    /**
     * @param request the request parameters of UpsertDocumentChunks  UpsertDocumentChunksRequest
     * @return UpsertDocumentChunksResponse
     */
    CompletableFuture<UpsertDocumentChunksResponse> upsertDocumentChunks(UpsertDocumentChunksRequest request);

    /**
     * <b>description</b> :
     * <p>Pass the <code>key</code> to view the execution log of the corresponding asynchronous task. Use this API for troubleshooting.</p>
     * 
     * @param request the request parameters of WorkspaceActionLog  WorkspaceActionLogRequest
     * @return WorkspaceActionLogResponse
     */
    CompletableFuture<WorkspaceActionLogResponse> workspaceActionLog(WorkspaceActionLogRequest request);

    /**
     * <b>description</b> :
     * <p>Provide the key returned by an asynchronous action, such as a deployment, to retrieve the task\&quot;s status.</p>
     * 
     * @param request the request parameters of WorkspaceActionStatus  WorkspaceActionStatusRequest
     * @return WorkspaceActionStatusResponse
     */
    CompletableFuture<WorkspaceActionStatusResponse> workspaceActionStatus(WorkspaceActionStatusRequest request);

    /**
     * <b>description</b> :
     * <p>Deploys the code in a workspace.</p>
     * 
     * @param request the request parameters of WorkspaceCodePublish  WorkspaceCodePublishRequest
     * @return WorkspaceCodePublishResponse
     */
    CompletableFuture<WorkspaceCodePublishResponse> workspaceCodePublish(WorkspaceCodePublishRequest request);

}
