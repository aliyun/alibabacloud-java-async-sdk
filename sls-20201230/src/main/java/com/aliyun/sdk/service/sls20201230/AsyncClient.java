// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.sls20201230;

import com.aliyun.core.utils.SdkAutoCloseable;
import com.aliyun.sdk.service.sls20201230.models.*;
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
     * <li>The Host consists of the project name and the Simple Log Service endpoint. You must specify the project in the Host.</li>
     * <li>Create an AccessKey pair. For more information, see <a href="https://help.aliyun.com/document_detail/29009.html">AccessKey pair</a>.
     *  An AccessKey pair for an Alibaba Cloud account provides full access to all API operations. This poses a security risk. For security reasons, we recommend that you create and use a RAM user for API access or routine O\&amp;M. The RAM user must have the permissions to manage Simple Log Service resources. For more information, see <a href="https://help.aliyun.com/document_detail/47664.html">Create and authorize a RAM user</a>.</li>
     * <li>Identify the name and region of the project. For more information, see <a href="https://help.aliyun.com/document_detail/48984.html">Manage projects</a>.</li>
     * <li>Create a Logtail configuration and obtain its name. For more information, see <a href="https://help.aliyun.com/document_detail/29042.html">CreateConfig</a>.</li>
     * <li>Create a machine group and obtain its name. For more information, see <a href="https://help.aliyun.com/document_detail/29032.html">CreateMachineGroup</a>.</li>
     * </ul>
     * 
     * @param request the request parameters of ApplyConfigToMachineGroup  ApplyConfigToMachineGroupRequest
     * @return ApplyConfigToMachineGroupResponse
     */
    CompletableFuture<ApplyConfigToMachineGroupResponse> applyConfigToMachineGroup(ApplyConfigToMachineGroupRequest request);

    /**
     * <b>description</b> :
     * <p>The endpoint for this API operation can only be China (Shanghai) or Singapore.</p>
     * 
     * @param request the request parameters of CallAiTools  CallAiToolsRequest
     * @return CallAiToolsResponse
     */
    CompletableFuture<CallAiToolsResponse> callAiTools(CallAiToolsRequest request);

    /**
     * @param request the request parameters of ChangeResourceGroup  ChangeResourceGroupRequest
     * @return ChangeResourceGroupResponse
     */
    CompletableFuture<ChangeResourceGroupResponse> changeResourceGroup(ChangeResourceGroupRequest request);

    /**
     * <b>description</b> :
     * <h3>Operation description</h3>
     * <ul>
     * <li>The Host consists of the project name and the Simple Log Service endpoint. You must specify the project in the Host.</li>
     * <li>Consumers and the server-side establish a connection by sending heartbeats at fixed intervals. If no heartbeat is received within a specified period, the consumer is deleted.</li>
     * <li>An AccessKey pair is created and obtained. For more information, see <a href="https://help.aliyun.com/document_detail/29009.html">AccessKey pairs</a>.
     * The AccessKey pair of an Alibaba Cloud account has access permissions on all API operations, which poses high security risks. We strongly recommend that you create and use a Resource Access Management (RAM) user to invoke API operations or perform routine O&amp;M. The Resource Access Management (RAM) user must have access permissions for Operation logs and EPS resources of Simple Log Service. For more information, see <a href="https://help.aliyun.com/document_detail/47664.html">Create a Resource Access Management (RAM) user and grant authorization</a>.</li>
     * <li>You have identified the project name, region, and Logstore name for the logs you want to query. For more information, see <a href="https://help.aliyun.com/document_detail/48984.html">Manage projects</a> and <a href="https://help.aliyun.com/document_detail/48990.html">Manage Logstores</a>.</li>
     * <li>You have obtained the consumer group name. For more information, see <a href="https://help.aliyun.com/document_detail/74964.html">ListConsumerGroup</a>.</li>
     * </ul>
     * <h3>Authentication resources</h3>
     * <p>The following table lists the authorization information for this API operation. You can add this information to the Action element of a Resource Access Management (RAM) access policy statement to grant a Resource Access Management (RAM) user or RAM role the permissions to invoke this API operation.</p>
     * <table>
     * <thead>
     * <tr>
     * <th align="left">Action</th>
     * <th align="left">Resource</th>
     * </tr>
     * </thead>
     * <tbody><tr>
     * <td align="left"><code>log:ConsumerGroupHeartBeat</code></td>
     * <td align="left"><code>acs:log:${regionId}:${accountId}:project/{#ProjectName}/logstore/{#LogstoreName}/consumergroup/{#ConsumerGroupName}</code></td>
     * </tr>
     * </tbody></table>
     * 
     * @param request the request parameters of ConsumerGroupHeartBeat  ConsumerGroupHeartBeatRequest
     * @return ConsumerGroupHeartBeatResponse
     */
    CompletableFuture<ConsumerGroupHeartBeatResponse> consumerGroupHeartBeat(ConsumerGroupHeartBeatRequest request);

    /**
     * <b>description</b> :
     * <ul>
     * <li>If you do not specify a consumer, you must set <strong>forceSuccess</strong> to <strong>true</strong>. Otherwise, the checkpoint cannot be updated.</li>
     * <li>Host consists of a project name and a Simple Log Service endpoint. You must specify a project in Host.</li>
     * <li>An AccessKey pair is created and obtained. For more information, see <a href="https://help.aliyun.com/document_detail/29009.html">AccessKey pair</a>.
     * The AccessKey pair of an Alibaba Cloud account has permissions on all API operations. Using these credentials to perform operations in Simple Log Service is a high-risk operation. We recommend that you use a Resource Access Management (RAM) user to call API operations or perform routine O\&amp;M. To create a RAM user, log on to the RAM console. Make sure that the RAM user has the management permissions on Simple Log Service resources. For more information, see <a href="https://help.aliyun.com/document_detail/47664.html">Create a RAM user and authorize the RAM user to access Simple Log Service</a>.</li>
     * <li>The information that is required to query logs is obtained. The information includes the name of the project to which the logs belong, the region of the project, and the name of the Logstore to which the logs belong. For more information, see <a href="https://help.aliyun.com/document_detail/48984.html">Manage a project</a> and <a href="https://help.aliyun.com/document_detail/48990.html">Manage a Logstore</a>.</li>
     * </ul>
     * 
     * @param request the request parameters of ConsumerGroupUpdateCheckPoint  ConsumerGroupUpdateCheckPointRequest
     * @return ConsumerGroupUpdateCheckPointResponse
     */
    CompletableFuture<ConsumerGroupUpdateCheckPointResponse> consumerGroupUpdateCheckPoint(ConsumerGroupUpdateCheckPointRequest request);

    /**
     * @param request the request parameters of CreateAgentInstanceConfig  CreateAgentInstanceConfigRequest
     * @return CreateAgentInstanceConfigResponse
     */
    CompletableFuture<CreateAgentInstanceConfigResponse> createAgentInstanceConfig(CreateAgentInstanceConfigRequest request);

    /**
     * @param request the request parameters of CreateAlert  CreateAlertRequest
     * @return CreateAlertResponse
     */
    CompletableFuture<CreateAlertResponse> createAlert(CreateAlertRequest request);

    /**
     * <b>description</b> :
     * <p>The endpoint for this API operation can only be China (Shanghai) or Singapore.</p>
     * 
     * @param request the request parameters of CreateAnnotationDataSet  CreateAnnotationDataSetRequest
     * @return CreateAnnotationDataSetResponse
     */
    CompletableFuture<CreateAnnotationDataSetResponse> createAnnotationDataSet(CreateAnnotationDataSetRequest request);

    /**
     * <b>description</b> :
     * <p>The endpoint for this API operation can only be China East 2 (Shanghai) or Singapore.</p>
     * 
     * @param request the request parameters of CreateAnnotationLabel  CreateAnnotationLabelRequest
     * @return CreateAnnotationLabelResponse
     */
    CompletableFuture<CreateAnnotationLabelResponse> createAnnotationLabel(CreateAnnotationLabelRequest request);

    /**
     * <b>description</b> :
     * <h2>Request description</h2>
     * <ul>
     * <li>You can create up to 10 API keys in each project.</li>
     * <li>The <code>apiKeyName</code> must be unique within the project and cannot be modified after creation.</li>
     * <li>The <code>allowedStores</code> field cannot be empty and supports wildcard matching.</li>
     * <li>The system automatically generates the plaintext of the API key upon creation. You cannot customize it.</li>
     * </ul>
     * 
     * @param request the request parameters of CreateApiKey  CreateApiKeyRequest
     * @return CreateApiKeyResponse
     */
    CompletableFuture<CreateApiKeyResponse> createApiKey(CreateApiKeyRequest request);

    /**
     * @param request the request parameters of CreateAzureBlobIngestion  CreateAzureBlobIngestionRequest
     * @return CreateAzureBlobIngestionResponse
     */
    CompletableFuture<CreateAzureBlobIngestionResponse> createAzureBlobIngestion(CreateAzureBlobIngestionRequest request);

    /**
     * <b>description</b> :
     * <h2>Prerequisites</h2>
     * <ul>
     * <li>You must first create a DataAgent and obtain the session thread ID by calling CreateThread.</li>
     * </ul>
     * <h2>Streaming response</h2>
     * <ul>
     * <li>This operation is a streaming operation. The Content-Type of the response is text/event-stream. After the HTTP status code 200 is returned, events are continuously pushed until an event with the type stream_done is received.</li>
     * <li>The data field of each event is an independent JSON document rather than a replacement for the entire reply. Process the events in the order of arrival: text replies are provided as incremental fragments, and the execution processes of tools and sub-agents are provided as separate message events.</li>
     * </ul>
     * <h2>Two forms of faults</h2>
     * <ul>
     * <li>If a fault occurs before the first event arrives, a standard JSON fault response is returned with the corresponding HTTP status code.</li>
     * <li>If a fault occurs during the streaming output procedure, an event named error is received. The data field of the event contains an error field, and the HTTP status code remains 200. The client must perform simultaneous processing for both cases.</li>
     * </ul>
     * <h2>Three usages of action</h2>
     * <ul>
     * <li>create (default): Initiates a new round of conversation with messages.</li>
     * <li>reconnect: Reconnects to an unfinished conversation in the current thread without messages to continue receiving the output.</li>
     * <li>stop: Terminates the ongoing reply generation.</li>
     * </ul>
     * <h2>Scenarios requiring additional input</h2>
     * <ul>
     * <li>When the agent requires you to confirm or supplement information, an event with the type interactive is pushed. After completing the interaction on the client side, continue the session by sending a request with the action set to create and including the interaction results.</li>
     * </ul>
     * 
     * @param request the request parameters of CreateChat  CreateChatRequest
     * @return CreateChatResponse
     */
    CompletableFuture<CreateChatResponse> createChat(CreateChatRequest request);

<ReturnT> CompletableFuture<ReturnT> createChatWithAsyncResponseHandler(CreateChatRequest request, AsyncResponseHandler<CreateChatResponse, ReturnT> responseHandler);

    ResponseIterable<CreateChatResponseBody> createChatWithResponseIterable(CreateChatRequest request);

    /**
     * <b>description</b> :
     * <ul>
     * <li>The host consists of the project name and the Simple Log Service endpoint. You must specify the project in the host.</li>
     * <li>This operation is part of the upgraded custom domain name feature and is being gradually rolled out across regions. The actual availability is subject to the console display.</li>
     * <li>When you bind a custom domain name to a project for the first time, you must call this operation to obtain a verification token, add a corresponding TXT record at the DNS provider of the domain name to prove domain ownership, and then call the PutCname operation to complete the binding.</li>
     * <li>The token is valid for 72 hours and is stored per project and custom domain name. If you repeatedly call this operation for the same project and custom domain name within the 72-hour validity period, the system idempotently returns the same token and expiration time. If you call this operation again after the token expires, a new token is generated.</li>
     * <li>If the target custom domain name is already bound to the current project, calling this operation returns a <code>CnameAlreadyBound</code> error.</li>
     * </ul>
     * 
     * @param request the request parameters of CreateCnameToken  CreateCnameTokenRequest
     * @return CreateCnameTokenResponse
     */
    CompletableFuture<CreateCnameTokenResponse> createCnameToken(CreateCnameTokenRequest request);

    /**
     * <b>description</b> :
     * <h3><a href="#"></a>Usage notes</h3>
     * <ul>
     * <li>Host consists of a project name and a Simple Log Service endpoint. You must specify a project in Host.</li>
     * <li>An AccessKey pair is created and obtained. For more information, see <a href="https://help.aliyun.com/document_detail/29009.html">AccessKey pair</a>.
     * The AccessKey pair of an Alibaba Cloud account has permissions on all API operations. Using these credentials to perform operations in Simple Log Service is a high-risk operation. We recommend that you use a RAM user to call API operations or perform routine O\&amp;M. To create a RAM user, log on to the RAM console. Make sure that the RAM user has the management permissions on Simple Log Service resources. For more information, see <a href="https://help.aliyun.com/document_detail/47664.html">Create a RAM user and authorize the RAM user to access Log Service</a>.</li>
     * <li>The information that is required to query logs is obtained. The information includes the name of the project to which the logs belong, the region of the project, and the name of the Logstore to which the logs belong. For more information, see <a href="https://help.aliyun.com/document_detail/48984.html">Manage a project</a>.</li>
     * <li>You can create up to 100 Logtail configurations in a project.</li>
     * <li>The Logtail configuration is planned out. For more information, see <a href="https://help.aliyun.com/document_detail/29058.html">Logtail configurations</a>.</li>
     * </ul>
     * 
     * @param request the request parameters of CreateConfig  CreateConfigRequest
     * @return CreateConfigResponse
     */
    CompletableFuture<CreateConfigResponse> createConfig(CreateConfigRequest request);

    /**
     * <b>description</b> :
     * <h3>Usage notes</h3>
     * <ul>
     * <li>Host consists of a project name and a Simple Log Service endpoint. You must specify a project in Host.</li>
     * <li>You can create up to 30 consumer groups for a Logstore. The name of a consumer group must be unique in a project.</li>
     * <li>An AccessKey pair is created and obtained. For more information, see <a href="https://help.aliyun.com/document_detail/29009.html">AccessKey pair</a>.
     * The AccessKey pair of an Alibaba Cloud account has permissions on all API operations. Using these credentials to perform operations in Simple Log Service is a high-risk operation. We recommend that you use a Resource Access Management (RAM) user to call API operations or perform routine O\&amp;M. To create a RAM user, log on to the RAM console. Make sure that the RAM user has the management permissions on Simple Log Service resources. For more information, see <a href="https://help.aliyun.com/document_detail/47664.html">Create a RAM user and authorize the RAM user to access Simple Log Service</a>.</li>
     * <li>The information that is required to query logs is obtained. The information includes the name of the project to which the logs belong, the region of the project, and the name of the Logstore to which the logs belong. For more information, see <a href="https://help.aliyun.com/document_detail/48984.html">Manage a project</a> and <a href="https://help.aliyun.com/document_detail/48990.html">Manage a Logstore</a>.</li>
     * <li>Simple Log Service provides examples of both regular log consumption and consumer group-based log consumption by using Simple Log Service SDK for Java. For more information, see <a href="https://help.aliyun.com/document_detail/120035.html">Consume log data</a> and <a href="https://help.aliyun.com/document_detail/28998.html">Use consumer groups to consume data</a>.</li>
     * </ul>
     * <h3>Authentication resources</h3>
     * <p>The following table describes the authorization information that is required for this operation. You can add the information to the Action element of a RAM policy statement to grant a RAM user or a RAM role the permissions to call this operation.</p>
     * <table>
     * <thead>
     * <tr>
     * <th align="left">Action</th>
     * <th align="left">Resource</th>
     * </tr>
     * </thead>
     * <tbody><tr>
     * <td align="left"><code>log:CreateConsumerGroup</code></td>
     * <td align="left"><code>acs:log:{#regionId}:{#accountId}:project/{#ProjectName}/logstore/{#logstoreName}/consumergroup/{#ConsumerGroup}</code></td>
     * </tr>
     * </tbody></table>
     * 
     * @param request the request parameters of CreateConsumerGroup  CreateConsumerGroupRequest
     * @return CreateConsumerGroupResponse
     */
    CompletableFuture<CreateConsumerGroupResponse> createConsumerGroup(CreateConsumerGroupRequest request);

    /**
     * @param request the request parameters of CreateContextModel  CreateContextModelRequest
     * @return CreateContextModelResponse
     */
    CompletableFuture<CreateContextModelResponse> createContextModel(CreateContextModelRequest request);

    /**
     * <b>description</b> :
     * <h3><a href="#"></a>Usage notes</h3>
     * <ul>
     * <li>Host consists of a project name and a Simple Log Service endpoint. You must specify a project in Host.</li>
     * <li>An AccessKey pair is created and obtained. For more information, see <a href="https://help.aliyun.com/document_detail/29009.html">AccessKey pair</a>.
     * The AccessKey pair of an Alibaba Cloud account has permissions on all API operations. Using these credentials to perform operations in Simple Log Service is a high-risk operation. We recommend that you use a RAM user to call API operations or perform routine O\&amp;M. To create a RAM user, log on to the RAM console. Make sure that the RAM user has the management permissions on Simple Log Service resources. For more information, see <a href="https://help.aliyun.com/document_detail/47664.html">Create a RAM user and authorize the RAM user to access Simple Log Service</a>.</li>
     * <li>The information that is required to query logs is obtained. The information includes the name of the project to which the logs belong and the region of the project. For more information, see <a href="https://help.aliyun.com/document_detail/48984.html">Manage a project</a>.</li>
     * </ul>
     * 
     * @param request the request parameters of CreateDashboard  CreateDashboardRequest
     * @return CreateDashboardResponse
     */
    CompletableFuture<CreateDashboardResponse> createDashboard(CreateDashboardRequest request);

    /**
     * <b>description</b> :
     * <p>A DataAgent is an agent resource in Simple Log Service. It accesses data in your account by assuming the specified RAM role (roleArn) and uses the associated context models to understand your business metrics. It is used to answer natural language questions, perform analysis, and generate outputs.
     * Before you call this operation, make sure that:</p>
     * <ul>
     * <li>The RAM role specified by roleArn is authorized to be assumed by Simple Log Service. If you call this operation as a RAM user or by assuming a role, the caller must also have the ram:PassRole permission for the role.</li>
     * <li>The context models to be associated have been created in the same account.
     * When you create a DataAgent in an account for the first time, Simple Log Service automatically creates the service-linked role AliyunServiceRoleForSLSSemantic for the account and activates the DataAgent service. No additional operations are required. If the caller lacks the permission to create the service-linked role, the operation returns a 401 error. In this case, the Alibaba Cloud account must grant the ram:CreateServiceLinkedRole permission before you retry.</li>
     * </ul>
     * 
     * @param request the request parameters of CreateDataAgent  CreateDataAgentRequest
     * @return CreateDataAgentResponse
     */
    CompletableFuture<CreateDataAgentResponse> createDataAgent(CreateDataAgentRequest request);

    /**
     * <b>description</b> :
     * <p>Host consists of a project name and a Simple Log Service endpoint. You must specify a project in Host.</p>
     * 
     * @param request the request parameters of CreateDomain  CreateDomainRequest
     * @return CreateDomainResponse
     */
    CompletableFuture<CreateDomainResponse> createDomain(CreateDomainRequest request);

    /**
     * @param request the request parameters of CreateDownloadJob  CreateDownloadJobRequest
     * @return CreateDownloadJobResponse
     */
    CompletableFuture<CreateDownloadJobResponse> createDownloadJob(CreateDownloadJobRequest request);

    /**
     * @param request the request parameters of CreateETL  CreateETLRequest
     * @return CreateETLResponse
     */
    CompletableFuture<CreateETLResponse> createETL(CreateETLRequest request);

    /**
     * @param request the request parameters of CreateElasticsearchIngestion  CreateElasticsearchIngestionRequest
     * @return CreateElasticsearchIngestionResponse
     */
    CompletableFuture<CreateElasticsearchIngestionResponse> createElasticsearchIngestion(CreateElasticsearchIngestionRequest request);

    /**
     * @param request the request parameters of CreateGCSIngestion  CreateGCSIngestionRequest
     * @return CreateGCSIngestionResponse
     */
    CompletableFuture<CreateGCSIngestionResponse> createGCSIngestion(CreateGCSIngestionRequest request);

    /**
     * <b>description</b> :
     * <p>The Host consists of a Project name and a Simple Log Service endpoint. You must specify the Project in the Host.</p>
     * 
     * @param request the request parameters of CreateIndex  CreateIndexRequest
     * @return CreateIndexResponse
     */
    CompletableFuture<CreateIndexResponse> createIndex(CreateIndexRequest request);

    /**
     * @param request the request parameters of CreateKafkaIngestion  CreateKafkaIngestionRequest
     * @return CreateKafkaIngestionResponse
     */
    CompletableFuture<CreateKafkaIngestionResponse> createKafkaIngestion(CreateKafkaIngestionRequest request);

    /**
     * <b>description</b> :
     * <h3>Operation description</h3>
     * <ul>
     * <li>The host in the request syntax consists of the project name and the Simple Log Service endpoint. You must specify the project in the host. For more information about the format, see <a href="https://help.aliyun.com/document_detail/3181037.html">API request host description</a>.</li>
     * <li>Create and obtain an AccessKey pair. For more information, see <a href="https://help.aliyun.com/document_detail/29009.html">AccessKey pairs</a>.
     * The AccessKey pair of an Alibaba Cloud account has access permissions to all API operations. Using this AccessKey pair is highly risky. We recommend that you create and use a Resource Access Management (RAM) user to invoke API operations or perform routine O&amp;M. The RAM user must have permissions to perform operations on Simple Log Service resources. For more information, see <a href="https://help.aliyun.com/document_detail/47664.html">Create a RAM user and grant permissions</a>.</li>
     * <li>Identify the name and region of the project to which the logs you query belong. For more information about how to query, see <a href="https://help.aliyun.com/document_detail/48984.html">Manage projects</a>.</li>
     * <li>You can create up to 200 Logstores in a project.</li>
     * <li>Logs are deleted when the log retention period reaches the data retention period that you specify.</li>
     * </ul>
     * <h3>Authorization resources</h3>
     * <p>The following table lists the authorization information for this API operation. You can add this information to the Action element of a RAM policy statement to grant Resource Access Management (RAM) users or RAM roles the permissions to invoke this API operation.</p>
     * <table>
     * <thead>
     * <tr>
     * <th align="left">Action</th>
     * <th align="left">Resource</th>
     * </tr>
     * </thead>
     * <tbody><tr>
     * <td align="left"><code>log:CreateLogStore</code></td>
     * <td align="left"><code>acs:log:{#regionId}:{#accountId}:project/{#ProjectName}/logstore/{#LogstoreName}</code></td>
     * </tr>
     * </tbody></table>
     * 
     * @param request the request parameters of CreateLogStore  CreateLogStoreRequest
     * @return CreateLogStoreResponse
     */
    CompletableFuture<CreateLogStoreResponse> createLogStore(CreateLogStoreRequest request);

    /**
     * <b>description</b> :
     * <p>The host consists of the project name and the Simple Log Service endpoint. You must specify the project in the host.</p>
     * 
     * @param request the request parameters of CreateLogging  CreateLoggingRequest
     * @return CreateLoggingResponse
     */
    CompletableFuture<CreateLoggingResponse> createLogging(CreateLoggingRequest request);

    /**
     * @param request the request parameters of CreateLogtailPipelineConfig  CreateLogtailPipelineConfigRequest
     * @return CreateLogtailPipelineConfigResponse
     */
    CompletableFuture<CreateLogtailPipelineConfigResponse> createLogtailPipelineConfig(CreateLogtailPipelineConfigRequest request);

    /**
     * <b>description</b> :
     * <h3>Operation description</h3>
     * <p>The host consists of the project name and the Simple Log Service endpoint. You must specify the project in the host.</p>
     * 
     * @param request the request parameters of CreateMachineGroup  CreateMachineGroupRequest
     * @return CreateMachineGroupResponse
     */
    CompletableFuture<CreateMachineGroupResponse> createMachineGroup(CreateMachineGroupRequest request);

    /**
     * @param request the request parameters of CreateMaterializedView  CreateMaterializedViewRequest
     * @return CreateMaterializedViewResponse
     */
    CompletableFuture<CreateMaterializedViewResponse> createMaterializedView(CreateMaterializedViewRequest request);

    /**
     * <b>description</b> :
     * <ul>
     * <li>The host consists of the project name and the Simple Log Service endpoint. You must specify the project in the host.</li>
     * <li>An AccessKey pair is created and obtained. For more information, see <a href="https://help.aliyun.com/document_detail/29009.html">Obtain an AccessKey pair</a>.
     * The AccessKey pair of an Alibaba Cloud account has access permissions for all API operations, which poses high risks. We strongly recommend that you create and use a Resource Access Management (RAM) user to call API operations or perform routine O&amp;M. The Resource Access Management (RAM) user must have permissions to manage the Operation logs service EPS resource. For more information, see <a href="https://help.aliyun.com/document_detail/47664.html">Create a Resource Access Management (RAM) user and authorization</a>.</li>
     * <li>The name and region of the project to which the logs you want to query belong are identified. For more information, see <a href="https://help.aliyun.com/document_detail/48984.html">Manage projects</a>.</li>
     * </ul>
     * 
     * @param request the request parameters of CreateMaxComputeExport  CreateMaxComputeExportRequest
     * @return CreateMaxComputeExportResponse
     */
    CompletableFuture<CreateMaxComputeExportResponse> createMaxComputeExport(CreateMaxComputeExportRequest request);

    /**
     * <b>description</b> :
     * <p>A <a href="https://help.aliyun.com/document_detail/171723.html">Metricstore</a> is used to store <a href="https://help.aliyun.com/document_detail/174965.html">time series data</a>.</p>
     * <ul>
     * <li>The Host parameter in the request syntax consists of the project name and the Simple Log Service endpoint. Specify the project in the Host parameter.</li>
     * <li>An AccessKey pair is created and obtained. For more information, see <a href="https://help.aliyun.com/document_detail/29009.html">AccessKey pairs</a>.
     *  The AccessKey pair of an Alibaba Cloud account has permissions to call all API operations, which poses high risks. We strongly recommend that you create and use a RAM user to call API operations or perform routine O&amp;M. The RAM user must have permissions to manage Simple Log Service resources. For more information, see <a href="https://help.aliyun.com/document_detail/47664.html">Create a RAM user and grant permissions to the RAM user</a>.</li>
     * <li>You have identified the name and region of the project to which the logs you query belong. For more information, see <a href="https://help.aliyun.com/document_detail/48984.html">Manage a project</a>.</li>
     * <li>You can create up to 200 Logstores or Metricstores in a project.</li>
     * <li>Time series data is deleted when its storage duration reaches the configured data retention period.</li>
     * <li>A Logstore and a Metricstore in the same project cannot have the same name.</li>
     * </ul>
     * 
     * @param request the request parameters of CreateMetricStore  CreateMetricStoreRequest
     * @return CreateMetricStoreResponse
     */
    CompletableFuture<CreateMetricStoreResponse> createMetricStore(CreateMetricStoreRequest request);

    /**
     * @param request the request parameters of CreateOSSExport  CreateOSSExportRequest
     * @return CreateOSSExportResponse
     */
    CompletableFuture<CreateOSSExportResponse> createOSSExport(CreateOSSExportRequest request);

    /**
     * @param request the request parameters of CreateOSSHDFSExport  CreateOSSHDFSExportRequest
     * @return CreateOSSHDFSExportResponse
     */
    CompletableFuture<CreateOSSHDFSExportResponse> createOSSHDFSExport(CreateOSSHDFSExportRequest request);

    /**
     * @param request the request parameters of CreateOSSIngestion  CreateOSSIngestionRequest
     * @return CreateOSSIngestionResponse
     */
    CompletableFuture<CreateOSSIngestionResponse> createOSSIngestion(CreateOSSIngestionRequest request);

    /**
     * <b>description</b> :
     * <ul>
     * <li>The project name must be globally unique within an Alibaba Cloud region and cannot be modified after creation.</li>
     * <li>For the maximum number of projects that can be added to each Alibaba Cloud account, refer to <a href="https://help.aliyun.com/document_detail/86660.html">Basic resources</a>.</li>
     * </ul>
     * 
     * @param request the request parameters of CreateProject  CreateProjectRequest
     * @return CreateProjectResponse
     */
    CompletableFuture<CreateProjectResponse> createProject(CreateProjectRequest request);

    /**
     * @param request the request parameters of CreateResourceRecord  CreateResourceRecordRequest
     * @return CreateResourceRecordResponse
     */
    CompletableFuture<CreateResourceRecordResponse> createResourceRecord(CreateResourceRecordRequest request);

    /**
     * @param request the request parameters of CreateS3Ingestion  CreateS3IngestionRequest
     * @return CreateS3IngestionResponse
     */
    CompletableFuture<CreateS3IngestionResponse> createS3Ingestion(CreateS3IngestionRequest request);

    /**
     * <b>description</b> :
     * <h3>Usage notes</h3>
     * <ul>
     * <li>Host consists of a project name and a Simple Log Service endpoint. You must specify a project in Host.</li>
     * <li>An AccessKey pair is created and obtained. For more information, see <a href="https://help.aliyun.com/document_detail/29009.html">AccessKey pair</a>.
     * The AccessKey pair of an Alibaba Cloud account has permissions on all API operations. Using these credentials to perform operations in Simple Log Service is a high-risk operation. We recommend that you use a Resource Access Management (RAM) user to call API operations or perform routine O\&amp;M. To create a RAM user, log on to the RAM console. Make sure that the RAM user has the management permissions on Simple Log Service resources. For more information, see <a href="https://help.aliyun.com/document_detail/47664.html">Create a RAM user and authorize the RAM user to access Simple Log Service</a>.</li>
     * <li>The information that is required to query logs is obtained. The information includes the name of the project to which the logs belong, the region of the project, and the name of the Logstore to which the logs belong. For more information, see <a href="https://help.aliyun.com/document_detail/48984.html">Manage a project</a> and <a href="https://help.aliyun.com/document_detail/48990.html">Manage a Logstore</a>.</li>
     * <li>Limits are imposed when you use Simple Log Service to query logs. We recommend that you specify query statements and query time ranges based on the limits. For more information, see <a href="https://help.aliyun.com/document_detail/43772.html">Log search overview</a> and <a href="https://help.aliyun.com/document_detail/53608.html">Log analysis overview</a>.</li>
     * </ul>
     * <h3>Authentication resources</h3>
     * <p>The following table describes the authorization information that is required for this operation. You can add the information to the Action element of a RAM policy statement to grant a RAM user or a RAM role the permissions to call this operation.</p>
     * <table>
     * <thead>
     * <tr>
     * <th align="left">Action</th>
     * <th align="left">Resource</th>
     * </tr>
     * </thead>
     * <tbody><tr>
     * <td align="left"><code>log:CreateSavedSearch</code></td>
     * <td align="left"><code>acs:log:{#regionId}:{#accountId}:project/{#ProjectName}/savedsearch/{#SavedSearchName}</code></td>
     * </tr>
     * </tbody></table>
     * 
     * @param request the request parameters of CreateSavedSearch  CreateSavedSearchRequest
     * @return CreateSavedSearchResponse
     */
    CompletableFuture<CreateSavedSearchResponse> createSavedSearch(CreateSavedSearchRequest request);

    /**
     * @param request the request parameters of CreateScheduledSQL  CreateScheduledSQLRequest
     * @return CreateScheduledSQLResponse
     */
    CompletableFuture<CreateScheduledSQLResponse> createScheduledSQL(CreateScheduledSQLRequest request);

    /**
     * @param request the request parameters of CreateSourceModel  CreateSourceModelRequest
     * @return CreateSourceModelResponse
     */
    CompletableFuture<CreateSourceModelResponse> createSourceModel(CreateSourceModelRequest request);

    /**
     * <b>description</b> :
     * <p><em>Ensure that you understand the billing methods and <a href="https://help.aliyun.com/document_detail/223777.html">pricing</a> of Dedicated SQL before you use this operation.</em>*</p>
     * 
     * @param request the request parameters of CreateSqlInstance  CreateSqlInstanceRequest
     * @return CreateSqlInstanceResponse
     */
    CompletableFuture<CreateSqlInstanceResponse> createSqlInstance(CreateSqlInstanceRequest request);

    /**
     * @param request the request parameters of CreateStoreView  CreateStoreViewRequest
     * @return CreateStoreViewResponse
     */
    CompletableFuture<CreateStoreViewResponse> createStoreView(CreateStoreViewRequest request);

    /**
     * <b>description</b> :
     * <p>A thread is a continuous conversation context for a DataAgent. After creating a thread, you obtain a thread ID. You can include this ID in CreateChat to ask follow-up questions within the same context. You can create multiple threads under a single DataAgent, and the contexts of different threads are independent of each other. During creation, you can use variables to specify the Simple Log Service project and workspace that the thread focuses on, and use attributes to attach custom tags to the thread.</p>
     * 
     * @param request the request parameters of CreateThread  CreateThreadRequest
     * @return CreateThreadResponse
     */
    CompletableFuture<CreateThreadResponse> createThread(CreateThreadRequest request);

    /**
     * @param request the request parameters of CreateTicket  CreateTicketRequest
     * @return CreateTicketResponse
     */
    CompletableFuture<CreateTicketResponse> createTicket(CreateTicketRequest request);

    /**
     * @param request the request parameters of DeleteAgentInstanceConfig  DeleteAgentInstanceConfigRequest
     * @return DeleteAgentInstanceConfigResponse
     */
    CompletableFuture<DeleteAgentInstanceConfigResponse> deleteAgentInstanceConfig(DeleteAgentInstanceConfigRequest request);

    /**
     * @param request the request parameters of DeleteAlert  DeleteAlertRequest
     * @return DeleteAlertResponse
     */
    CompletableFuture<DeleteAlertResponse> deleteAlert(DeleteAlertRequest request);

    /**
     * <b>description</b> :
     * <p>The endpoint for this API operation can only be China (Shanghai) or Singapore.</p>
     * 
     * @param request the request parameters of DeleteAnnotationData  DeleteAnnotationDataRequest
     * @return DeleteAnnotationDataResponse
     */
    CompletableFuture<DeleteAnnotationDataResponse> deleteAnnotationData(DeleteAnnotationDataRequest request);

    /**
     * <b>description</b> :
     * <p>The endpoint for this API operation can only be China East 2 (Shanghai) or Singapore.</p>
     * 
     * @param request the request parameters of DeleteAnnotationDataSet  DeleteAnnotationDataSetRequest
     * @return DeleteAnnotationDataSetResponse
     */
    CompletableFuture<DeleteAnnotationDataSetResponse> deleteAnnotationDataSet(DeleteAnnotationDataSetRequest request);

    /**
     * <b>description</b> :
     * <p>The endpoint for this API operation can only be China East 2 (Shanghai) or Singapore.</p>
     * 
     * @param request the request parameters of DeleteAnnotationLabel  DeleteAnnotationLabelRequest
     * @return DeleteAnnotationLabelResponse
     */
    CompletableFuture<DeleteAnnotationLabelResponse> deleteAnnotationLabel(DeleteAnnotationLabelRequest request);

    /**
     * <b>description</b> :
     * <h2>Request description</h2>
     * <ul>
     * <li>This operation deletes an API key with a specified name from a project.</li>
     * <li>After deletion, the API key immediately becomes invalid and can no longer be used to write data.</li>
     * <li>Make the operation idempotent: return <code>204 No Content</code> even if the API key does not exist.</li>
     * </ul>
     * 
     * @param request the request parameters of DeleteApiKey  DeleteApiKeyRequest
     * @return DeleteApiKeyResponse
     */
    CompletableFuture<DeleteApiKeyResponse> deleteApiKey(DeleteApiKeyRequest request);

    /**
     * @param request the request parameters of DeleteAzureBlobIngestion  DeleteAzureBlobIngestionRequest
     * @return DeleteAzureBlobIngestionResponse
     */
    CompletableFuture<DeleteAzureBlobIngestionResponse> deleteAzureBlobIngestion(DeleteAzureBlobIngestionRequest request);

    /**
     * <b>description</b> :
     * <ul>
     * <li>The host consists of the project name and the Simple Log Service endpoint. You must specify the project in the host.</li>
     * <li>This operation is part of the upgraded custom domain name feature and is being gradually brought online in grayscale across regions. Check the console for the actual availability.</li>
     * <li>After the deletion succeeds, the system will purge the attach relationship between the custom domain name and the target project, along with the hosted HTTPS certificate. The global ownership undergoes automatic release, allowing other projects to re-authenticate and attach the domain name.</li>
     * <li>The deletion operation will only purge the attach relationship and certificate configurations on the Simple Log Service side. It does not automatically delete the CNAME or TXT parse records that you added at your DNS parse provider. To clean up these records, manually delete them in the corresponding DNS console.</li>
     * <li>To disable HTTPS certificate hosting for a custom domain name while retaining the domain name attach relationship, invoke the PutCname operation and change the Settings of <code>certificateConfiguration.deleteCertificate</code> to <code>true</code>. You do not need to invoke this operation.</li>
     * </ul>
     * 
     * @param request the request parameters of DeleteCname  DeleteCnameRequest
     * @return DeleteCnameResponse
     */
    CompletableFuture<DeleteCnameResponse> deleteCname(DeleteCnameRequest request);

    /**
     * <b>description</b> :
     * <p>This operation is available only at the following endpoints: China (Shanghai), Singapore, and cn-heyuan-acdr-1 (Heyuan Chinese Automotive Compliance Cloud).</p>
     * 
     * @param request the request parameters of DeleteCollectionPolicy  DeleteCollectionPolicyRequest
     * @return DeleteCollectionPolicyResponse
     */
    CompletableFuture<DeleteCollectionPolicyResponse> deleteCollectionPolicy(DeleteCollectionPolicyRequest request);

    /**
     * <b>description</b> :
     * <h3><a href="#"></a>Usage notes</h3>
     * <ul>
     * <li>Host consists of a project name and a Simple Log Service endpoint. You must specify a project in Host.</li>
     * <li>If a Logtail configuration is applied to a machine group, you cannot collect data from the machine group after you delete the Logtail configuration.</li>
     * <li>An AccessKey pair is created and obtained. For more information, see <a href="https://help.aliyun.com/document_detail/29009.html">AccessKey pair</a>.
     * The AccessKey pair of an Alibaba Cloud account has permissions on all API operations. Using these credentials to perform operations in Simple Log Service is a high-risk operation. We recommend that you use a RAM user to call API operations or perform routine O\&amp;M. To create a RAM user, log on to the RAM console. Make sure that the RAM user has the management permissions on Simple Log Service resources. For more information, see <a href="https://help.aliyun.com/document_detail/47664.html">Create a RAM user and authorize the RAM user to access Simple Log Service</a>.</li>
     * <li>The information that is required to query logs is obtained. The information includes the name of the project to which the logs belong and the region of the project. For more information, see <a href="https://help.aliyun.com/document_detail/48984.html">Manage a project</a>.</li>
     * <li>The name of the required Logtail configuration is obtained. For more information, see <a href="https://help.aliyun.com/document_detail/29043.html">ListConfig</a>.</li>
     * </ul>
     * 
     * @param request the request parameters of DeleteConfig  DeleteConfigRequest
     * @return DeleteConfigResponse
     */
    CompletableFuture<DeleteConfigResponse> deleteConfig(DeleteConfigRequest request);

    /**
     * @param request the request parameters of DeleteConsumeProcessor  DeleteConsumeProcessorRequest
     * @return DeleteConsumeProcessorResponse
     */
    CompletableFuture<DeleteConsumeProcessorResponse> deleteConsumeProcessor(DeleteConsumeProcessorRequest request);

    /**
     * <b>description</b> :
     * <h3>Usage notes</h3>
     * <ul>
     * <li>Host consists of a project name and a Simple Log Service endpoint. You must specify a project in Host.</li>
     * <li>An AccessKey pair is created and obtained. For more information, see <a href="https://help.aliyun.com/document_detail/29009.html">AccessKey pair</a>.
     * The AccessKey pair of an Alibaba Cloud account has permissions on all API operations. Using these credentials to perform operations in Simple Log Service is a high-risk operation. We recommend that you use a Resource Access Management (RAM) user to call API operations or perform routine O\&amp;M. To create a RAM user, log on to the RAM console. Make sure that the RAM user has the management permissions on Simple Log Service resources. For more information, see <a href="https://help.aliyun.com/document_detail/47664.html">Create a RAM user and authorize the RAM user to access Simple Log Service</a>.</li>
     * <li>The information that is required to query logs is obtained. The information includes the name of the project to which the logs belong, the region of the project, and the name of the Logstore to which the logs belong. For more information, see <a href="https://help.aliyun.com/document_detail/48984.html">Manage a project</a> and <a href="https://help.aliyun.com/document_detail/48990.html">Manage a Logstore</a>.</li>
     * <li>The name of the consumer group is obtained. For more information, see <a href="https://help.aliyun.com/document_detail/74964.html">ListConsumerGroup</a>.</li>
     * </ul>
     * <h3>Authentication resources</h3>
     * <p>The following table describes the authorization information that is required for this operation. You can add the information to the Action element of a RAM policy statement to grant a RAM user or a RAM role the permissions to call this operation.</p>
     * <table>
     * <thead>
     * <tr>
     * <th align="left">Action</th>
     * <th align="left">Resource</th>
     * </tr>
     * </thead>
     * <tbody><tr>
     * <td align="left"><code>log:DeleteConsumerGroup</code></td>
     * <td align="left"><code>acs:log:{#regionId}:{#accountId}:project/{#ProjectName}/logstore/{#logstoreName}/consumergroup/{#ConsumerGroup}</code></td>
     * </tr>
     * </tbody></table>
     * 
     * @param request the request parameters of DeleteConsumerGroup  DeleteConsumerGroupRequest
     * @return DeleteConsumerGroupResponse
     */
    CompletableFuture<DeleteConsumerGroupResponse> deleteConsumerGroup(DeleteConsumerGroupRequest request);

    /**
     * @param request the request parameters of DeleteContextModel  DeleteContextModelRequest
     * @return DeleteContextModelResponse
     */
    CompletableFuture<DeleteContextModelResponse> deleteContextModel(DeleteContextModelRequest request);

    /**
     * @param request the request parameters of DeleteContextModelElement  DeleteContextModelElementRequest
     * @return DeleteContextModelElementResponse
     */
    CompletableFuture<DeleteContextModelElementResponse> deleteContextModelElement(DeleteContextModelElementRequest request);

    /**
     * <b>description</b> :
     * <h3><a href="#"></a>Usage notes</h3>
     * <ul>
     * <li>Host consists of a project name and a Simple Log Service endpoint. You must specify a project in Host.</li>
     * <li>An AccessKey pair is created and obtained. For more information, see <a href="https://help.aliyun.com/document_detail/29009.html">AccessKey pair</a>.
     * The AccessKey pair of an Alibaba Cloud account has permissions on all API operations. Using these credentials to perform operations in Simple Log Service is a high-risk operation. We recommend that you use a RAM user to call API operations or perform routine O\&amp;M. To create a RAM user, log on to the RAM console. Make sure that the RAM user has the management permissions on Simple Log Service resources. For more information, see <a href="https://help.aliyun.com/document_detail/47664.html">Create a RAM user and authorize the RAM user to access Simple Log Service</a>.</li>
     * <li>The information that is required to query logs is obtained. The information includes the name of the project to which the logs belong and the region of the project. For more information, see <a href="https://help.aliyun.com/document_detail/48984.html">Manage a project</a>.</li>
     * </ul>
     * 
     * @param request the request parameters of DeleteDashboard  DeleteDashboardRequest
     * @return DeleteDashboardResponse
     */
    CompletableFuture<DeleteDashboardResponse> deleteDashboard(DeleteDashboardRequest request);

    /**
     * <b>description</b> :
     * <h2>Deletion is irreversible</h2>
     * <ul>
     * <li>After deletion, the configurations of the DataAgent, such as the display name, description, system prompt, assumed RAM role, and associated context model, cannot be recovered. If you need the same configurations later, call GetDataAgent to record the current configurations before deletion.</li>
     * </ul>
     * <h2>When the DataAgent does not exist</h2>
     * <ul>
     * <li>If the name in the path does not exist under the current account, the request fails and returns a resource not found error.</li>
     * </ul>
     * 
     * @param request the request parameters of DeleteDataAgent  DeleteDataAgentRequest
     * @return DeleteDataAgentResponse
     */
    CompletableFuture<DeleteDataAgentResponse> deleteDataAgent(DeleteDataAgentRequest request);

    /**
     * <b>description</b> :
     * <p>Host consists of a project name and a Simple Log Service endpoint. You must specify a project in Host.</p>
     * 
     * @param request the request parameters of DeleteDomain  DeleteDomainRequest
     * @return DeleteDomainResponse
     */
    CompletableFuture<DeleteDomainResponse> deleteDomain(DeleteDomainRequest request);

    /**
     * @param request the request parameters of DeleteDownloadJob  DeleteDownloadJobRequest
     * @return DeleteDownloadJobResponse
     */
    CompletableFuture<DeleteDownloadJobResponse> deleteDownloadJob(DeleteDownloadJobRequest request);

    /**
     * @param request the request parameters of DeleteETL  DeleteETLRequest
     * @return DeleteETLResponse
     */
    CompletableFuture<DeleteETLResponse> deleteETL(DeleteETLRequest request);

    /**
     * @param request the request parameters of DeleteElasticsearchIngestion  DeleteElasticsearchIngestionRequest
     * @return DeleteElasticsearchIngestionResponse
     */
    CompletableFuture<DeleteElasticsearchIngestionResponse> deleteElasticsearchIngestion(DeleteElasticsearchIngestionRequest request);

    /**
     * <b>description</b> :
     * <h3>Usage notes</h3>
     * <p>Host consists of a project name and a Simple Log Service endpoint. You must specify a project in Host.</p>
     * 
     * @param request the request parameters of DeleteIndex  DeleteIndexRequest
     * @return DeleteIndexResponse
     */
    CompletableFuture<DeleteIndexResponse> deleteIndex(DeleteIndexRequest request);

    /**
     * @param request the request parameters of DeleteIngestProcessor  DeleteIngestProcessorRequest
     * @return DeleteIngestProcessorResponse
     */
    CompletableFuture<DeleteIngestProcessorResponse> deleteIngestProcessor(DeleteIngestProcessorRequest request);

    /**
     * @param request the request parameters of DeleteKafkaIngestion  DeleteKafkaIngestionRequest
     * @return DeleteKafkaIngestionResponse
     */
    CompletableFuture<DeleteKafkaIngestionResponse> deleteKafkaIngestion(DeleteKafkaIngestionRequest request);

    /**
     * <b>description</b> :
     * <p>The host consists of the project name and the Simple Log Service endpoint. You must specify the project in the host.</p>
     * 
     * @param request the request parameters of DeleteLogStore  DeleteLogStoreRequest
     * @return DeleteLogStoreResponse
     */
    CompletableFuture<DeleteLogStoreResponse> deleteLogStore(DeleteLogStoreRequest request);

    /**
     * <b>description</b> :
     * <p>The host must be specified as a combination of the project name and the Simple Log Service endpoint.</p>
     * 
     * @param request the request parameters of DeleteLogging  DeleteLoggingRequest
     * @return DeleteLoggingResponse
     */
    CompletableFuture<DeleteLoggingResponse> deleteLogging(DeleteLoggingRequest request);

    /**
     * <b>description</b> :
     * <p>The Host is composed of the project name and the Log Service endpoint. You need to specify the project in the Host.</p>
     * 
     * @param request the request parameters of DeleteLogs  DeleteLogsRequest
     * @return DeleteLogsResponse
     */
    CompletableFuture<DeleteLogsResponse> deleteLogs(DeleteLogsRequest request);

    /**
     * <b>description</b> :
     * <p>The UK (London) region is supported. Supported regions are constantly updated.</p>
     * 
     * @param request the request parameters of DeleteLogtailPipelineConfig  DeleteLogtailPipelineConfigRequest
     * @return DeleteLogtailPipelineConfigResponse
     */
    CompletableFuture<DeleteLogtailPipelineConfigResponse> deleteLogtailPipelineConfig(DeleteLogtailPipelineConfigRequest request);

    /**
     * <b>description</b> :
     * <p>The host consists of the project name and the Simple Log Service endpoint. You must specify the project in the host.</p>
     * 
     * @param request the request parameters of DeleteMachineGroup  DeleteMachineGroupRequest
     * @return DeleteMachineGroupResponse
     */
    CompletableFuture<DeleteMachineGroupResponse> deleteMachineGroup(DeleteMachineGroupRequest request);

    /**
     * @param request the request parameters of DeleteMaterializedView  DeleteMaterializedViewRequest
     * @return DeleteMaterializedViewResponse
     */
    CompletableFuture<DeleteMaterializedViewResponse> deleteMaterializedView(DeleteMaterializedViewRequest request);

    /**
     * <b>description</b> :
     * <ul>
     * <li>The host consists of the project name and the Simple Log Service endpoint. You must specify the project in the host.</li>
     * <li>You have created and obtained an AccessKey pair. For more information, see <a href="https://help.aliyun.com/document_detail/29009.html">AccessKey pairs</a>.
     * The AccessKey pair of an Alibaba Cloud account has access permissions on all API operations, which poses high risks. Create and use a Resource Access Management (RAM) user to call API operations or perform routine O&amp;M. The Resource Access Management (RAM) user must have authorization to manage Operation logs and EPS resources of Simple Log Service. For more information, see <a href="https://help.aliyun.com/document_detail/47664.html">Create a Resource Access Management (RAM) user and grant authorization</a>.</li>
     * <li>You have identified the name and region of the project to which the logs you want to query belong. For more information, see <a href="https://help.aliyun.com/document_detail/48984.html">Manage projects</a>.</li>
     * </ul>
     * 
     * @param request the request parameters of DeleteMaxComputeExport  DeleteMaxComputeExportRequest
     * @return DeleteMaxComputeExportResponse
     */
    CompletableFuture<DeleteMaxComputeExportResponse> deleteMaxComputeExport(DeleteMaxComputeExportRequest request);

    /**
     * <b>description</b> :
     * <p>Metricstores are used to store metric data. For more information, see <a href="https://help.aliyun.com/document_detail/174965.html">Metric data</a>.</p>
     * <ul>
     * <li>You must specify an existing Metricstore.</li>
     * <li>Host consists of a project name and a Simple Log Service endpoint. You must specify a project in Host.</li>
     * <li>An AccessKey pair is created and obtained. For more information, see <a href="https://help.aliyun.com/document_detail/29009.html">AccessKey pair</a>.
     * The AccessKey pair of an Alibaba Cloud account has permissions on all API operations. Using these credentials to perform operations in Simple Log Service is a high-risk operation. We recommend that you use a Resource Access Management (RAM) user to call API operations or perform routine O\&amp;M. To create a RAM user, log on to the RAM console. Make sure that the RAM user has the management permissions on Simple Log Service resources. For more information, see <a href="https://help.aliyun.com/document_detail/47664.html">Create a RAM user and authorize the RAM user to access Simple Log Service</a>.</li>
     * <li>The information that is required to query metric data is obtained. The information includes the name of the project to which the metric data belong and the region of the project. For more information, see <a href="https://help.aliyun.com/document_detail/48984.html">Manage a project</a>.</li>
     * <li>You can create up to 200 Logstores or Metricstores in a project.</li>
     * <li>Metric data is automatically deleted when the retention period of the metric data ends.</li>
     * </ul>
     * 
     * @param request the request parameters of DeleteMetricStore  DeleteMetricStoreRequest
     * @return DeleteMetricStoreResponse
     */
    CompletableFuture<DeleteMetricStoreResponse> deleteMetricStore(DeleteMetricStoreRequest request);

    /**
     * @param request the request parameters of DeleteOSSExport  DeleteOSSExportRequest
     * @return DeleteOSSExportResponse
     */
    CompletableFuture<DeleteOSSExportResponse> deleteOSSExport(DeleteOSSExportRequest request);

    /**
     * @param request the request parameters of DeleteOSSHDFSExport  DeleteOSSHDFSExportRequest
     * @return DeleteOSSHDFSExportResponse
     */
    CompletableFuture<DeleteOSSHDFSExportResponse> deleteOSSHDFSExport(DeleteOSSHDFSExportRequest request);

    /**
     * @param request the request parameters of DeleteOSSIngestion  DeleteOSSIngestionRequest
     * @return DeleteOSSIngestionResponse
     */
    CompletableFuture<DeleteOSSIngestionResponse> deleteOSSIngestion(DeleteOSSIngestionRequest request);

    /**
     * <b>description</b> :
     * <h3>Operation description</h3>
     * <ul>
     * <li>The host consists of the project name and the Simple Log Service endpoint. You must specify the project name in the host.</li>
     * <li>An AccessKey pair is created and obtained. For more information, see <a href="https://help.aliyun.com/document_detail/29009.html">AccessKey pairs</a>.</li>
     * <li>After a project is deleted, all log data and configuration information managed by the project are released and cannot be recovered. Proceed with caution before deleting a project to avoid data loss.</li>
     * </ul>
     * 
     * @param request the request parameters of DeleteProject  DeleteProjectRequest
     * @return DeleteProjectResponse
     */
    CompletableFuture<DeleteProjectResponse> deleteProject(DeleteProjectRequest request);

    /**
     * <b>description</b> :
     * <h3>Operation description</h3>
     * <ul>
     * <li>The Host in the request syntax consists of the project name and the Simple Log Service endpoint. You must specify the project in the Host. For more information about the format, see <a href="https://help.aliyun.com/document_detail/3181037.html">API request Host description</a>.</li>
     * <li>An AccessKey pair is created and obtained. For more information, see <a href="https://help.aliyun.com/document_detail/29009.html">AccessKey pairs</a>.
     * The AccessKey pair of an Alibaba Cloud account has access permissions to all API operations, which poses high risks. Create and use a Resource Access Management (RAM) user to call API operations or perform routine O&amp;M. The Resource Access Management (RAM) user must have access permissions for the Simple Log Service EPS resource and Operation logs. For more information, see <a href="https://help.aliyun.com/document_detail/47664.html">Create a Resource Access Management (RAM) user and grant authorization</a>.</li>
     * <li>The name and region of the project to which the logs you want to query belong are identified. For more information, see <a href="https://help.aliyun.com/document_detail/48984.html">Manage projects</a>.</li>
     * </ul>
     * 
     * @param request the request parameters of DeleteProjectPolicy  DeleteProjectPolicyRequest
     * @return DeleteProjectPolicyResponse
     */
    CompletableFuture<DeleteProjectPolicyResponse> deleteProjectPolicy(DeleteProjectPolicyRequest request);

    /**
     * @param request the request parameters of DeleteResourceRecord  DeleteResourceRecordRequest
     * @return DeleteResourceRecordResponse
     */
    CompletableFuture<DeleteResourceRecordResponse> deleteResourceRecord(DeleteResourceRecordRequest request);

    /**
     * @param request the request parameters of DeleteS3Ingestion  DeleteS3IngestionRequest
     * @return DeleteS3IngestionResponse
     */
    CompletableFuture<DeleteS3IngestionResponse> deleteS3Ingestion(DeleteS3IngestionRequest request);

    /**
     * <b>description</b> :
     * <h3>Usage notes</h3>
     * <ul>
     * <li>Host consists of a project name and a Simple Log Service endpoint. You must specify a project in Host.</li>
     * <li>An AccessKey pair is created and obtained. For more information, see <a href="https://help.aliyun.com/document_detail/29009.html">AccessKey pair</a>.
     * The AccessKey pair of an Alibaba Cloud account has permissions on all API operations. Using these credentials to perform operations in Simple Log Service is a high-risk operation. We recommend that you use a Resource Access Management (RAM) user to call API operations or perform routine O\&amp;M. To create a RAM user, log on to the RAM console. Make sure that the RAM user has the management permissions on Simple Log Service resources. For more information, see <a href="https://help.aliyun.com/document_detail/47664.html">Create a RAM user and authorize the RAM user to access Simple Log Service</a>.</li>
     * <li>The information that is required to query logs is obtained. The information includes the name of the project to which the logs belong, the region of the project, and the name of the Logstore to which the logs belong. For more information, see <a href="https://help.aliyun.com/document_detail/48984.html">Manage a project</a> and <a href="https://help.aliyun.com/document_detail/48990.html">Manage a Logstore</a>.</li>
     * <li>After you delete a saved search, it cannot be restored. Proceed with caution.</li>
     * </ul>
     * <h3>Authentication resources</h3>
     * <p>The following table describes the authorization information that is required for this operation. You can add the information to the Action element of a RAM policy statement to grant a RAM user or a RAM role the permissions to call this operation.</p>
     * <table>
     * <thead>
     * <tr>
     * <th align="left">Action</th>
     * <th align="left">Resource</th>
     * </tr>
     * </thead>
     * <tbody><tr>
     * <td align="left"><code>log:DeleteSavedSearch</code></td>
     * <td align="left"><code>acs:log:{#regionId}:{#accountId}:project/{#ProjectName}/savedsearch/{#SavedSearchName}</code></td>
     * </tr>
     * </tbody></table>
     * 
     * @param request the request parameters of DeleteSavedSearch  DeleteSavedSearchRequest
     * @return DeleteSavedSearchResponse
     */
    CompletableFuture<DeleteSavedSearchResponse> deleteSavedSearch(DeleteSavedSearchRequest request);

    /**
     * @param request the request parameters of DeleteScheduledSQL  DeleteScheduledSQLRequest
     * @return DeleteScheduledSQLResponse
     */
    CompletableFuture<DeleteScheduledSQLResponse> deleteScheduledSQL(DeleteScheduledSQLRequest request);

    /**
     * @param request the request parameters of DeleteSourceModel  DeleteSourceModelRequest
     * @return DeleteSourceModelResponse
     */
    CompletableFuture<DeleteSourceModelResponse> deleteSourceModel(DeleteSourceModelRequest request);

    /**
     * @param request the request parameters of DeleteSourceModelElement  DeleteSourceModelElementRequest
     * @return DeleteSourceModelElementResponse
     */
    CompletableFuture<DeleteSourceModelElementResponse> deleteSourceModelElement(DeleteSourceModelElementRequest request);

    /**
     * @param request the request parameters of DeleteStoreView  DeleteStoreViewRequest
     * @return DeleteStoreViewResponse
     */
    CompletableFuture<DeleteStoreViewResponse> deleteStoreView(DeleteStoreViewRequest request);

    /**
     * <b>description</b> :
     * <p>After a session is deleted, it can no longer be queried by using GetThread or GetThreadData, and it cannot be recovered. Proceed with caution. Repeatedly calling this operation on the same session does not result in an error.</p>
     * 
     * @param request the request parameters of DeleteThread  DeleteThreadRequest
     * @return DeleteThreadResponse
     */
    CompletableFuture<DeleteThreadResponse> deleteThread(DeleteThreadRequest request);

    /**
     * @param request the request parameters of DescribeRegions  DescribeRegionsRequest
     * @return DescribeRegionsResponse
     */
    CompletableFuture<DescribeRegionsResponse> describeRegions(DescribeRegionsRequest request);

    /**
     * @param request the request parameters of DisableAlert  DisableAlertRequest
     * @return DisableAlertResponse
     */
    CompletableFuture<DisableAlertResponse> disableAlert(DisableAlertRequest request);

    /**
     * @param request the request parameters of DisableApiKey  DisableApiKeyRequest
     * @return DisableApiKeyResponse
     */
    CompletableFuture<DisableApiKeyResponse> disableApiKey(DisableApiKeyRequest request);

    /**
     * @param request the request parameters of DisableScheduledSQL  DisableScheduledSQLRequest
     * @return DisableScheduledSQLResponse
     */
    CompletableFuture<DisableScheduledSQLResponse> disableScheduledSQL(DisableScheduledSQLRequest request);

    /**
     * @param request the request parameters of EnableAlert  EnableAlertRequest
     * @return EnableAlertResponse
     */
    CompletableFuture<EnableAlertResponse> enableAlert(EnableAlertRequest request);

    /**
     * <b>description</b> :
     * <h2>Request description</h2>
     * <ul>
     * <li>This operation restores a specified API key from the disabled state to the enabled state.</li>
     * <li>After the API key is enabled, it can continue to be used to write data.</li>
     * </ul>
     * 
     * @param request the request parameters of EnableApiKey  EnableApiKeyRequest
     * @return EnableApiKeyResponse
     */
    CompletableFuture<EnableApiKeyResponse> enableApiKey(EnableApiKeyRequest request);

    /**
     * @param request the request parameters of EnableScheduledSQL  EnableScheduledSQLRequest
     * @return EnableScheduledSQLResponse
     */
    CompletableFuture<EnableScheduledSQLResponse> enableScheduledSQL(EnableScheduledSQLRequest request);

    /**
     * @param request the request parameters of GetAgentInstanceConfig  GetAgentInstanceConfigRequest
     * @return GetAgentInstanceConfigResponse
     */
    CompletableFuture<GetAgentInstanceConfigResponse> getAgentInstanceConfig(GetAgentInstanceConfigRequest request);

    /**
     * @param request the request parameters of GetAlert  GetAlertRequest
     * @return GetAlertResponse
     */
    CompletableFuture<GetAlertResponse> getAlert(GetAlertRequest request);

    /**
     * <b>description</b> :
     * <p>The endpoint for this API operation can only be China East 2 (Shanghai) or Singapore.</p>
     * 
     * @param request the request parameters of GetAnnotationData  GetAnnotationDataRequest
     * @return GetAnnotationDataResponse
     */
    CompletableFuture<GetAnnotationDataResponse> getAnnotationData(GetAnnotationDataRequest request);

    /**
     * <b>description</b> :
     * <p>The endpoint for this API operation can only be China (Shanghai) or Singapore.</p>
     * 
     * @param request the request parameters of GetAnnotationDataSet  GetAnnotationDataSetRequest
     * @return GetAnnotationDataSetResponse
     */
    CompletableFuture<GetAnnotationDataSetResponse> getAnnotationDataSet(GetAnnotationDataSetRequest request);

    /**
     * <b>description</b> :
     * <p>The endpoint for this API operation must be China East 2 (Shanghai) or Singapore.</p>
     * 
     * @param request the request parameters of GetAnnotationLabel  GetAnnotationLabelRequest
     * @return GetAnnotationLabelResponse
     */
    CompletableFuture<GetAnnotationLabelResponse> getAnnotationLabel(GetAnnotationLabelRequest request);

    /**
     * <b>description</b> :
     * <h2>Request description</h2>
     * <ul>
     * <li>This API retrieves the details of a specified API key by using <code>apiKeyName</code>.</li>
     * <li>The returned information includes the name, key, status, description, list of allowed logstores, creation time, and update time of the API key.</li>
     * <li><code>log:GetApiKey</code> is considered a sensitive permission. Exercise caution when calling this API.</li>
     * </ul>
     * 
     * @param request the request parameters of GetApiKey  GetApiKeyRequest
     * @return GetApiKeyResponse
     */
    CompletableFuture<GetApiKeyResponse> getApiKey(GetApiKeyRequest request);

    /**
     * <b>description</b> :
     * <p>Host consists of a project name and a Simple Log Service endpoint. You must specify a project in Host.</p>
     * 
     * @param request the request parameters of GetAppliedConfigs  GetAppliedConfigsRequest
     * @return GetAppliedConfigsResponse
     */
    CompletableFuture<GetAppliedConfigsResponse> getAppliedConfigs(GetAppliedConfigsRequest request);

    /**
     * <b>description</b> :
     * <p>Host consists of a project name and a Simple Log Service endpoint. You must specify a project in Host.</p>
     * 
     * @param request the request parameters of GetAppliedMachineGroups  GetAppliedMachineGroupsRequest
     * @return GetAppliedMachineGroupsResponse
     */
    CompletableFuture<GetAppliedMachineGroupsResponse> getAppliedMachineGroups(GetAppliedMachineGroupsRequest request);

    /**
     * <b>description</b> :
     * <p>After you submit an SQL request using the SubmitAsyncSql operation, you can use this operation to poll the execution status of the request. You can set the polling interval to 1 second or longer. When the query is complete, use the GetAsyncSql operation to retrieve the results in pages.</p>
     * 
     * @param request the request parameters of GetAsyncSql  GetAsyncSqlRequest
     * @return GetAsyncSqlResponse
     */
    CompletableFuture<GetAsyncSqlResponse> getAsyncSql(GetAsyncSqlRequest request);

    /**
     * @param request the request parameters of GetAzureBlobIngestion  GetAzureBlobIngestionRequest
     * @return GetAzureBlobIngestionResponse
     */
    CompletableFuture<GetAzureBlobIngestionResponse> getAzureBlobIngestion(GetAzureBlobIngestionRequest request);

    /**
     * <b>description</b> :
     * <p>Host consists of a project name and a Simple Log Service endpoint. You must specify a project in Host.</p>
     * 
     * @param request the request parameters of GetCheckPoint  GetCheckPointRequest
     * @return GetCheckPointResponse
     */
    CompletableFuture<GetCheckPointResponse> getCheckPoint(GetCheckPointRequest request);

    /**
     * <b>description</b> :
     * <ul>
     * <li>The host consists of the project name and the Simple Log Service endpoint. You must specify the project in the host.</li>
     * <li>This operation is part of the upgraded custom domain name feature and is being gradually rolled out across regions. Refer to the console for actual availability.</li>
     * <li>This operation only queries authentication tokens that were generated by calling CreateCnameToken and are still valid. It does not automatically create new tokens.</li>
     * <li>If no token has been created for the domain name, the token has exceeded the 72-hour validity period, or the token was consumed after being successfully bound, calling this operation returns a <code>404 CnameTokenNotFound</code> error.</li>
     * </ul>
     * 
     * @param request the request parameters of GetCnameToken  GetCnameTokenRequest
     * @return GetCnameTokenResponse
     */
    CompletableFuture<GetCnameTokenResponse> getCnameToken(GetCnameTokenRequest request);

    /**
     * <b>description</b> :
     * <p>This operation is available only at the following endpoints: China (Shanghai), Singapore, and cn-heyuan-acdr-1 (Heyuan Chinese Automotive Compliance Cloud).</p>
     * 
     * @param request the request parameters of GetCollectionPolicy  GetCollectionPolicyRequest
     * @return GetCollectionPolicyResponse
     */
    CompletableFuture<GetCollectionPolicyResponse> getCollectionPolicy(GetCollectionPolicyRequest request);

    /**
     * <b>description</b> :
     * <h3>Operation description</h3>
     * <ul>
     * <li>The host consists of the project name and the Simple Log Service endpoint. You must specify the project in the host.</li>
     * <li>You have created and obtained an AccessKey pair. For more information, see <a href="https://help.aliyun.com/document_detail/29009.html">AccessKey pairs</a>.
     * The AccessKey pair of an Alibaba Cloud account has access permissions for all API operations, which poses high risks. Create and use a RAM user to invoke API operations or perform routine O&amp;M. The RAM user must have permissions to perform operations on Simple Log Service resources. For more information, see <a href="https://help.aliyun.com/document_detail/47664.html">Create a RAM user and grant permissions</a>.</li>
     * <li>You have identified the name and region of the project to which the logs you want to query belong. For more information, see <a href="https://help.aliyun.com/document_detail/48984.html">Manage projects</a>.</li>
     * <li>You have obtained the name of the Logtail configuration. For more information, see <a href="https://help.aliyun.com/document_detail/29043.html">ListConfig</a>.</li>
     * </ul>
     * 
     * @param request the request parameters of GetConfig  GetConfigRequest
     * @return GetConfigResponse
     */
    CompletableFuture<GetConfigResponse> getConfig(GetConfigRequest request);

    /**
     * @param request the request parameters of GetConsumeProcessor  GetConsumeProcessorRequest
     * @return GetConsumeProcessorResponse
     */
    CompletableFuture<GetConsumeProcessorResponse> getConsumeProcessor(GetConsumeProcessorRequest request);

    /**
     * <b>description</b> :
     * <h3>Usage notes</h3>
     * <ul>
     * <li>You can specify a log as the start log. The time range of a contextual query is one day before and one day after the generation time of the start log.</li>
     * <li>Host consists of a project name and a Simple Log Service endpoint. You must specify a project in Host.</li>
     * <li>An AccessKey pair is created and obtained. For more information, see <a href="https://help.aliyun.com/document_detail/29009.html">AccessKey pair</a>.
     * The AccessKey pair of an Alibaba Cloud account has permissions on all API operations. Using these credentials to perform operations in Simple Log Service is a high-risk operation. We recommend that you use a Resource Access Management (RAM) user to call API operations or perform routine O\&amp;M. To create a RAM user, log on to the RAM console. Make sure that the RAM user has the management permissions on Simple Log Service resources. For more information, see <a href="https://help.aliyun.com/document_detail/47664.html">Create a RAM user and authorize the RAM user to access Simple Log Service</a>.</li>
     * <li>The information that is required to query logs is obtained. The information includes the name of the project to which the logs belong, the region of the project, and the name of the Logstore to which the logs belong. For more information, see <a href="https://help.aliyun.com/document_detail/48984.html">Manage a project</a> and <a href="https://help.aliyun.com/document_detail/48990.html">Manage a Logstore</a>.</li>
     * <li>Indexes are configured before you query logs. For more information, see <a href="https://help.aliyun.com/document_detail/90732.html">Create indexes</a>.</li>
     * <li>The values of the pack_id and pack_meta fields are obtained before you query logs. The fields are internal fields, and you can obtain the values by using the debugging feature of your browser in the Simple Log Service console.</li>
     * </ul>
     * <h3>Authentication resources</h3>
     * <p>The following table describes the authorization information that is required for this operation. You can add the information to the Action element of a RAM policy statement to grant a RAM user or a RAM role the permissions to call this operation.</p>
     * <table>
     * <thead>
     * <tr>
     * <th align="left">Action</th>
     * <th align="left">Resource</th>
     * </tr>
     * </thead>
     * <tbody><tr>
     * <td align="left"><code>log:GetLogStoreContextLogs</code></td>
     * <td align="left"><code>acs:log:{#regionId}:{#accountId}:project/{#ProjectName}/logstore/{#LogstoreName}</code></td>
     * </tr>
     * </tbody></table>
     * 
     * @param request the request parameters of GetContextLogs  GetContextLogsRequest
     * @return GetContextLogsResponse
     */
    CompletableFuture<GetContextLogsResponse> getContextLogs(GetContextLogsRequest request);

    /**
     * @param request the request parameters of GetContextModel  GetContextModelRequest
     * @return GetContextModelResponse
     */
    CompletableFuture<GetContextModelResponse> getContextModel(GetContextModelRequest request);

    /**
     * <b>description</b> :
     * <h3>Operation description</h3>
     * <ul>
     * <li>The host consists of the project name and the Simple Log Service endpoint. You must specify the project in the host.</li>
     * <li>You can use a cursor to obtain the position of a specific log. The relationships among the cursor, project, Logstore, and shard are as follows:<ul>
     * <li>A project contains multiple Logstores.</li>
     * <li>Each Logstore contains multiple shards.</li>
     * <li>You can use a cursor to obtain the position of a specific log.</li>
     * </ul>
     * </li>
     * </ul>
     * 
     * @param request the request parameters of GetCursor  GetCursorRequest
     * @return GetCursorResponse
     */
    CompletableFuture<GetCursorResponse> getCursor(GetCursorRequest request);

    /**
     * <b>description</b> :
     * <h3>Description</h3>
     * <ul>
     * <li>The host consists of a project name and a Simple Log Service endpoint. You must specify the project in the host.</li>
     * <li>Create and obtain an AccessKey pair. For more information, see <a href="https://help.aliyun.com/document_detail/29009.html">AccessKey pair</a>.
     * An AccessKey pair that belongs to an Alibaba Cloud account has access permissions on all API operations. Using this AccessKey pair poses a high security threat. For security, we recommend that you create and use a RAM user to call API operations or perform routine operations and maintenance (O\&amp;M). The RAM user must be granted the permissions to perform operations on Simple Log Service resources. For more information, see <a href="https://help.aliyun.com/document_detail/47664.html">Create and authorize a RAM user</a>.</li>
     * <li>Obtain the project name, the project\&quot;s region, and the logstore name. For more information, see <a href="https://help.aliyun.com/document_detail/48984.html">Manage a project</a> and <a href="https://help.aliyun.com/document_detail/48990.html">Manage a logstore</a>.</li>
     * </ul>
     * <h3>Authorization</h3>
     * <p>The following table describes the authorization information for this operation. Add this information to the Action element of a RAM policy to grant a RAM user or RAM role the permissions to call this API operation.</p>
     * <table>
     * <thead>
     * <tr>
     * <th>Action</th>
     * <th>Resource description in an authorization policy</th>
     * </tr>
     * </thead>
     * <tbody><tr>
     * <td><code>log:GetCursorOrData</code></td>
     * <td><code>acs:log:{#regionId}:{#accountId}:project/{#ProjectName}/logstore/{#LogstoreName}</code></td>
     * </tr>
     * </tbody></table>
     * 
     * @param request the request parameters of GetCursorTime  GetCursorTimeRequest
     * @return GetCursorTimeResponse
     */
    CompletableFuture<GetCursorTimeResponse> getCursorTime(GetCursorTimeRequest request);

    /**
     * <b>description</b> :
     * <h3><a href="#"></a>Usage notes</h3>
     * <ul>
     * <li>Host consists of a project name and a Simple Log Service endpoint. You must specify a project in Host.</li>
     * <li>An AccessKey pair is created and obtained. For more information, see <a href="https://help.aliyun.com/document_detail/29009.html">AccessKey pair</a>.
     * The AccessKey pair of an Alibaba Cloud account has permissions on all API operations. Using these credentials to perform operations in Simple Log Service is a high-risk operation. We recommend that you use a RAM user to call API operations or perform routine O\&amp;M. To create a RAM user, log on to the RAM console. Make sure that the RAM user has the management permissions on Simple Log Service resources. For more information, see <a href="https://help.aliyun.com/document_detail/47664.html">Create a RAM user and authorize the RAM user to access Simple Log Service</a>.</li>
     * <li>The information that is required to query logs is obtained. The information includes the name of the project to which the logs belong and the region of the project. For more information, see <a href="https://help.aliyun.com/document_detail/48984.html">Manage a project</a>.</li>
     * </ul>
     * 
     * @param request the request parameters of GetDashboard  GetDashboardRequest
     * @return GetDashboardResponse
     */
    CompletableFuture<GetDashboardResponse> getDashboard(GetDashboardRequest request);

    /**
     * <b>description</b> :
     * <p>Returns the complete configuration of a single DataAgent by name, including the assumed RAM role, associated context models, and system prompt. Returns a 404 error if the DataAgent does not exist.</p>
     * 
     * @param request the request parameters of GetDataAgent  GetDataAgentRequest
     * @return GetDataAgentResponse
     */
    CompletableFuture<GetDataAgentResponse> getDataAgent(GetDataAgentRequest request);

    /**
     * @param request the request parameters of GetDownloadJob  GetDownloadJobRequest
     * @return GetDownloadJobResponse
     */
    CompletableFuture<GetDownloadJobResponse> getDownloadJob(GetDownloadJobRequest request);

    /**
     * @param request the request parameters of GetETL  GetETLRequest
     * @return GetETLResponse
     */
    CompletableFuture<GetETLResponse> getETL(GetETLRequest request);

    /**
     * @param request the request parameters of GetElasticsearchIngestion  GetElasticsearchIngestionRequest
     * @return GetElasticsearchIngestionResponse
     */
    CompletableFuture<GetElasticsearchIngestionResponse> getElasticsearchIngestion(GetElasticsearchIngestionRequest request);

    /**
     * @param request the request parameters of GetGCSIngestion  GetGCSIngestionRequest
     * @return GetGCSIngestionResponse
     */
    CompletableFuture<GetGCSIngestionResponse> getGCSIngestion(GetGCSIngestionRequest request);

    /**
     * <b>description</b> :
     * <h3>Operation description</h3>
     * <ul>
     * <li>The Host in the request syntax consists of the project name and the Simple Log Service endpoint. You must specify the project in the Host.</li>
     * <li>An AccessKey pair is created and obtained. For more information, see <a href="https://help.aliyun.com/document_detail/29009.html">AccessKey pair</a>.
     *  The AccessKey pair of an Alibaba Cloud account has access permissions to all API operations, which poses high security risks. Create and use a Resource Access Management (RAM) user to invoke API operations or perform routine O&amp;M. The RAM user must have permissions to manage Simple Log Service resources (EPS resource), such as Operation logs. For more information, see <a href="https://help.aliyun.com/document_detail/47664.html">Create a RAM user and authorization</a>.</li>
     * <li>The name of the project, the region, and the name of the Logstore to which the logs belong are identified. For more information, see <a href="https://help.aliyun.com/document_detail/48984.html">Manage a project</a> and <a href="https://help.aliyun.com/document_detail/48990.html">Manage a Logstore</a>.</li>
     * <li>Indexes are configured before you query logs. For more information, see <a href="https://help.aliyun.com/document_detail/90732.html">Create indexes</a>.</li>
     * <li>The query parameter supports only query statements and does not support analytic statements. For more information about the detailed syntax and limits of query statements, see <a href="https://help.aliyun.com/document_detail/113274.html">Query overview</a>.</li>
     * <li>The subinterval division method in the response of this operation is always stable. If the time range of the query request remains unchanged, the subinterval division result in the response also remains unchanged.</li>
     * <li>When the number of logs involved in the query is extremely large, the Simple Log Service API cannot predict how many times this operation must be invoked to obtain the complete results. Therefore, check the progress status value in the returned result of each request to determine whether to repeatedly invoke this operation to obtain the final complete results. Each repeated invocation of this operation consumes the same number of query CUs.</li>
     * <li>The latency from when a log is written to a Logstore to when the log is queried by using the GetHistograms or GetLogs operation varies based on the written log type. Simple Log Service classifies logs into the following two types based on log UNIX timestamps:<ul>
     * <li>Real-time data: The time point in the log is within the range of (-180 seconds, 900 seconds] relative to the current server time. For example, if the log time is UTC 2014-09-25 12:03:00 and the server receives the log at UTC 2014-09-25 12:05:00, the log is processed as real-time data. The latency from when real-time data is written to when it can be queried in the LogSearch interface is 3 seconds.</li>
     * <li>Historical data: The time point in the log is within the range of [-7 × 86400 seconds, -180 seconds) relative to the current server time. For example, if the log time is UTC 2014-09-25 12:00:00 and the server receives the log at UTC 2014-09-25 12:05:00, the log is processed as historical data. This typically occurs in data backfill scenarios.
     *  The maximum latency from when real-time data is written to when it can be queried is 3 seconds. In 99.9% of cases, the query is completed within 1 second.<blockquote>
     * <p>Simple Log Service calculates the difference between the log time (field name: <strong>time</strong>) and the server receipt time (field name: <strong>tag</strong>:<strong>receive_time</strong>). If the difference is within the range of (-180 seconds, 900 seconds], the log is real-time data. If the difference is within the range of [-7 × 86400 seconds, -180 seconds), the log is historical data.</p>
     * </blockquote>
     * </li>
     * </ul>
     * </li>
     * <li>Simple Log Service provides an example of using GetHistograms in the Java SDK. For more information, see <a href="https://help.aliyun.com/document_detail/462234.html">Use GetHistograms to query log distribution</a>.</li>
     * </ul>
     * 
     * @param request the request parameters of GetHistograms  GetHistogramsRequest
     * @return GetHistogramsResponse
     */
    CompletableFuture<GetHistogramsResponse> getHistograms(GetHistogramsRequest request);

    /**
     * <b>description</b> :
     * <h3>Operation description</h3>
     * <ul>
     * <li>The Host in the request syntax consists of the project name and the Simple Log Service endpoint. You must specify the project in the Host.</li>
     * <li>An AccessKey pair is created and obtained. For more information, see <a href="https://help.aliyun.com/document_detail/29009.html">AccessKey pair</a>.
     * The AccessKey pair of an Alibaba Cloud account has access permissions to all API operations, which poses high security risks. Create and use a Resource Access Management (RAM) user to invoke API operations or perform routine O&amp;M. The RAM user must have the permissions to manage Operation logs and the EPS resource in Simple Log Service. For more information, see <a href="https://help.aliyun.com/document_detail/47664.html">Create a RAM user and grant authorization</a>.</li>
     * <li>You have identified the project name, region, and Logstore name for the logs you want to query. For more information, see <a href="https://help.aliyun.com/document_detail/48984.html">Manage projects</a> and <a href="https://help.aliyun.com/document_detail/48990.html">Manage Logstores</a>.</li>
     * </ul>
     * <h3>Authentication resources</h3>
     * <p>The following table lists the authentication resources and authorization information of this API operation. You can add this information to the Action element of a Resource Access Management (RAM) access policy statement to grant a Resource Access Management (RAM) user or a RAM role the permissions to invoke this API operation.</p>
     * <table>
     * <thead>
     * <tr>
     * <th align="left">Action</th>
     * <th align="left">Resource description in the authorization policy</th>
     * </tr>
     * </thead>
     * <tbody><tr>
     * <td align="left"><code>log:GetIndex</code></td>
     * <td align="left"><code>acs:log:{#regionId}:{#accountId}:project/{#ProjectName}/logstore/{#LogstoreName}</code></td>
     * </tr>
     * </tbody></table>
     * 
     * @param request the request parameters of GetIndex  GetIndexRequest
     * @return GetIndexResponse
     */
    CompletableFuture<GetIndexResponse> getIndex(GetIndexRequest request);

    /**
     * @param request the request parameters of GetIngestProcessor  GetIngestProcessorRequest
     * @return GetIngestProcessorResponse
     */
    CompletableFuture<GetIngestProcessorResponse> getIngestProcessor(GetIngestProcessorRequest request);

    /**
     * <b>description</b> :
     * <h2>Description</h2>
     * <ul>
     * <li>This API operation is used to query the details of a specific node instance in a project.</li>
     * <li>The <code>callerOwner</code> parameter is an optional options parameter that identifies the owner information of the invoker.</li>
     * <li>Ensure that the <code>projectName</code>, <code>jobName</code>, and <code>instanceId</code> parameters are correct to obtain the expected response.</li>
     * <li>This operation supports HTTP and HTTPS protocols and requires a valid AccessKey pair to authenticate.</li>
     * </ul>
     * 
     * @param request the request parameters of GetJobInstance  GetJobInstanceRequest
     * @return GetJobInstanceResponse
     */
    CompletableFuture<GetJobInstanceResponse> getJobInstance(GetJobInstanceRequest request);

    /**
     * <b>description</b> :
     * <h3>Operation description</h3>
     * <ul>
     * <li>The host consists of the project name and the Simple Log Service endpoint. You must specify the project in the host.</li>
     * <li>An AccessKey pair is created and obtained. For more information, see <a href="https://help.aliyun.com/document_detail/29009.html">AccessKey pair</a>.
     *  The AccessKey pair of an Alibaba Cloud account has the access permissions for all API operations, which poses high security risks. Create and use a Resource Access Management (RAM) user to call API operations or perform routine O&amp;M. The Resource Access Management (RAM) user must have the access permissions for Operation logs and the EPS resource. For more information, see <a href="https://help.aliyun.com/document_detail/47664.html">Create a Resource Access Management (RAM) user and authorization</a>.</li>
     * <li>You have identified the project name, region, and Logstore name for the logs you want to query. For more information, see <a href="https://help.aliyun.com/document_detail/48984.html">Manage projects</a> and <a href="https://help.aliyun.com/document_detail/48990.html">Manage Logstores</a>.</li>
     * </ul>
     * <h3>Authentication resources</h3>
     * <p>The following table lists the authorization information for this API operation. You can add this information to the Action element of a RAM access policy statement to grant a Resource Access Management (RAM) user or RAM role the permissions to invoke this API operation.</p>
     * <table>
     * <thead>
     * <tr>
     * <th align="left">Action</th>
     * <th align="left">Resource</th>
     * </tr>
     * </thead>
     * <tbody><tr>
     * <td align="left"><code>log:GetLogStore</code></td>
     * <td align="left"><code>acs:log:{#regionId}:{#accountId}:project/{#ProjectName}/logstore/{#LogstoreName}</code></td>
     * </tr>
     * </tbody></table>
     * 
     * @param request the request parameters of GetLogStore  GetLogStoreRequest
     * @return GetLogStoreResponse
     */
    CompletableFuture<GetLogStoreResponse> getLogStore(GetLogStoreRequest request);

    /**
     * <b>description</b> :
     * <ul>
     * <li>The <code>Host</code> in the request syntax consists of the Project name and the Log Service endpoint.</li>
     * <li>An AccessKey pair is available. For more information, see <a href="https://help.aliyun.com/document_detail/29009.html">AccessKey</a>.
     * The AccessKey of an Alibaba Cloud account has full permissions on all APIs and poses a high security risk. Use a RAM user to make API calls or perform routine operations. Grant the RAM user the required permissions to access Log Service resources. For more information, see <a href="https://help.aliyun.com/document_detail/47664.html">Create a RAM user and grant permissions</a>.</li>
     * <li>The Project name, region, and Logstore name are obtained. For more information, see <a href="https://help.aliyun.com/document_detail/48984.html">Manage Project</a> and <a href="https://help.aliyun.com/document_detail/48990.html">Manage Logstore</a>.</li>
     * </ul>
     * <h3>Authorization</h3>
     * <p>To grant a RAM user or RAM role the permission to call this operation, add the following Action to a RAM permission policy.</p>
     * <table>
     * <thead>
     * <tr>
     * <th align="left">Action</th>
     * <th align="left">Resource</th>
     * </tr>
     * </thead>
     * <tbody><tr>
     * <td align="left"><code>log:GetLogStoreConfig</code></td>
     * <td align="left"><code>acs:log:{#regionId}:{#accountId}:project/{#ProjectName}/logstore/{#LogstoreName}</code></td>
     * </tr>
     * </tbody></table>
     * 
     * @param request the request parameters of GetLogStoreConfig  GetLogStoreConfigRequest
     * @return GetLogStoreConfigResponse
     */
    CompletableFuture<GetLogStoreConfigResponse> getLogStoreConfig(GetLogStoreConfigRequest request);

    /**
     * @param request the request parameters of GetLogStoreMeteringMode  GetLogStoreMeteringModeRequest
     * @return GetLogStoreMeteringModeResponse
     */
    CompletableFuture<GetLogStoreMeteringModeResponse> getLogStoreMeteringMode(GetLogStoreMeteringModeRequest request);

    /**
     * <b>description</b> :
     * <p>Host consists of a project name and a Simple Log Service endpoint. You must specify a project in Host.</p>
     * 
     * @param request the request parameters of GetLogging  GetLoggingRequest
     * @return GetLoggingResponse
     */
    CompletableFuture<GetLoggingResponse> getLogging(GetLoggingRequest request);

    /**
     * <b>description</b> :
     * <h3>Operation description</h3>
     * <blockquote>
     * <p>Simple Log Service allows you to create scheduled SQL tasks. For more information, see <a href="https://help.aliyun.com/document_detail/286457.html">Create a scheduled SQL task</a>.</p>
     * </blockquote>
     * <ul>
     * <li>The Host in the request syntax consists of the project name and the Simple Log Service endpoint. You must specify the project in the Host.</li>
     * <li>An AccessKey pair is created and obtained. For more information, see <a href="https://help.aliyun.com/document_detail/2766629.html">AccessKey pair</a>.
     *  The AccessKey pair of an Alibaba Cloud account has access permissions on all API operations, which poses high risks. Create and use a RAM user to invoke API operations or perform routine O&amp;M. The RAM user must have permissions to manage Simple Log Service resources, including Operation logs. For more information, see <a href="https://help.aliyun.com/document_detail/47664.html">Create a RAM user and configure authorization</a>.</li>
     * <li>The name, region, and Logstore name of the project to which the logs you want to query belong are determined. For more information, see <a href="https://help.aliyun.com/document_detail/48984.html">Manage a project</a> and <a href="https://help.aliyun.com/document_detail/48990.html">Manage a Logstore</a>.</li>
     * <li>Simple Log Service has limits on log queries. Design appropriate query and analytic statements, and configure appropriate query time ranges. For more information, see <a href="https://help.aliyun.com/document_detail/43772.html">Limits on log queries</a> and <a href="https://help.aliyun.com/document_detail/53608.html">Limits on log analysis</a>.</li>
     * <li>Indexes are configured before you query logs. For more information, see <a href="https://help.aliyun.com/document_detail/90732.html">Create indexes</a>.</li>
     * <li>When the number of logs involved in a query changes significantly, the Simple Log Service API cannot predict how many times this operation must be invoked to obtain the complete results. Therefore, you must check the x-log-progress status value in the response of each request to determine whether you need to repeatedly invoke this operation to obtain the final complete results. Each repeated invocation of this operation consumes the same number of query CUs.</li>
     * <li>After logs are written to a Logstore, the latency for the Simple Log Service query operations (GetHistograms and GetLogs) to retrieve the logs varies based on the log type. Simple Log Service classifies logs into the following two types based on the log UNIX timestamp:<ul>
     * <li>Real-time data: The time point in the log is within the range of (current server time - 180 seconds, current server time + 900 seconds]. For example, if the log time is UTC 2014-09-25 12:03:00 and the server receives the log at UTC 2014-09-25 12:05:00, the log is processed as real-time data. This usually occurs in normal scenarios.</li>
     * <li>Historical data: The time point in the log is within the range of [current server time - 7 × 86400 seconds, current server time - 180 seconds). For example, if the log time is UTC 2014-09-25 12:00:00 and the server receives the log at UTC 2014-09-25 12:05:00, the log is processed as historical data. This usually occurs in data backfill scenarios.
     *  The latency from when real-time data is written to when it can be queried is about 3 seconds.<blockquote>
     * <p>Simple Log Service calculates the difference between the log time (field name: <strong>time</strong>) and the server receipt time (field name: <strong>tag</strong>:<strong>receive_time</strong>). If the difference is within the range of (-180 seconds, 900 seconds], the data is real-time data. If the difference is within the range of [-7 × 86400 seconds, -180 seconds), the data is historical data.</p>
     * </blockquote>
     * </li>
     * </ul>
     * </li>
     * <li>Simple Log Service provides GetLogs query examples for Java and Python SDKs. For more information, see <a href="https://help.aliyun.com/document_detail/407683.html">Java GetLogs example</a> and <a href="https://help.aliyun.com/document_detail/407684.html">Python GetLogs example</a>.</li>
     * </ul>
     * <h3>Authentication resources</h3>
     * <p>The following table lists the authorization information for this API operation. You can add this information to the Action element of a RAM policy statement to grant RAM users or RAM roles the permissions to invoke this API operation.</p>
     * <table>
     * <thead>
     * <tr>
     * <th align="left">Action</th>
     * <th align="left">Resource in authorization policy</th>
     * </tr>
     * </thead>
     * <tbody><tr>
     * <td align="left"><code>log:GetLogStoreLogs</code></td>
     * <td align="left"><code>acs:log:{#regionId}:{#accountId}:project/{#ProjectName}/logstore/{#LogstoreName}</code></td>
     * </tr>
     * </tbody></table>
     * 
     * @param request the request parameters of GetLogs  GetLogsRequest
     * @return GetLogsResponse
     */
    CompletableFuture<GetLogsResponse> getLogs(GetLogsRequest request);

    /**
     * <b>description</b> :
     * <ul>
     * <li>During the procedure, specify the compression method. Compression algorithms vary across different programming languages. For details, see the Accept-Encoding request parameter.</li>
     * <li>For more information, see <a href="https://help.aliyun.com/document_detail/2771313.html">GetLogs</a>.</li>
     * </ul>
     * <h3>Authentication resources</h3>
     * <p>The following table describes the authorization information for this API operation. You can add this information to the Action element of a RAM access policy statement to grant Resource Access Management (RAM) users or RAM roles the permissions to invoke this API operation.</p>
     * <table>
     * <thead>
     * <tr>
     * <th align="left">Action</th>
     * <th align="left">Resource</th>
     * </tr>
     * </thead>
     * <tbody><tr>
     * <td align="left"><code>log:GetLogStoreLogs</code></td>
     * <td align="left"><code>acs:log:{#regionId}:{#accountId}:project/{#ProjectName}/logstore/{#LogstoreName}</code></td>
     * </tr>
     * </tbody></table>
     * 
     * @param request the request parameters of GetLogsV2  GetLogsV2Request
     * @return GetLogsV2Response
     */
    CompletableFuture<GetLogsV2Response> getLogsV2(GetLogsV2Request request);

    /**
     * @param request the request parameters of GetLogtailPipelineConfig  GetLogtailPipelineConfigRequest
     * @return GetLogtailPipelineConfigResponse
     */
    CompletableFuture<GetLogtailPipelineConfigResponse> getLogtailPipelineConfig(GetLogtailPipelineConfigRequest request);

    /**
     * <b>description</b> :
     * <p>The endpoint for this API operation can only be China (Shanghai) or Singapore.
     * The following basic permissions are required:</p>
     * <pre><code>{
     *     &quot;Version&quot;: &quot;1&quot;,
     *     &quot;Statement&quot;: [
     *         {
     *             &quot;Action&quot;: [
     *                 &quot;log:Get*&quot;
     *             ],
     *             &quot;Resource&quot;: [
     *                 &quot;acs:log:*:*:mlservice/sls_builtin_*&quot;
     *             ],
     *             &quot;Effect&quot;: &quot;Allow&quot;
     *         }
     *     ]
     * }
     * </code></pre>
     * 
     * @param request the request parameters of GetMLServiceResults  GetMLServiceResultsRequest
     * @return GetMLServiceResultsResponse
     */
    CompletableFuture<GetMLServiceResultsResponse> getMLServiceResults(GetMLServiceResultsRequest request);

    /**
     * <b>description</b> :
     * <p>Host consists of a project name and a Simple Log Service endpoint. You must specify a project in Host.</p>
     * 
     * @param request the request parameters of GetMachineGroup  GetMachineGroupRequest
     * @return GetMachineGroupResponse
     */
    CompletableFuture<GetMachineGroupResponse> getMachineGroup(GetMachineGroupRequest request);

    /**
     * @param request the request parameters of GetMaterializedView  GetMaterializedViewRequest
     * @return GetMaterializedViewResponse
     */
    CompletableFuture<GetMaterializedViewResponse> getMaterializedView(GetMaterializedViewRequest request);

    /**
     * <b>description</b> :
     * <ul>
     * <li>The host consists of the project name and the Simple Log Service endpoint. You must specify the project in the host.</li>
     * <li>An AccessKey pair is created and obtained. For more information, see <a href="https://help.aliyun.com/document_detail/29009.html">AccessKey pairs</a>.
     * The AccessKey pair of an Alibaba Cloud account has access permissions to all API operations, which poses high risks. Create and use a Resource Access Management (RAM) user to call API operations or perform routine O&amp;M. The Resource Access Management (RAM) user must have the permissions to manage the EPS resource for Operation logs. For more information, see <a href="https://help.aliyun.com/document_detail/47664.html">Create a RAM user and authorization</a>.</li>
     * <li>You have identified the name and region of the project to which the logs you want to query belong. For more information, see <a href="https://help.aliyun.com/document_detail/48984.html">Manage projects</a>.</li>
     * </ul>
     * 
     * @param request the request parameters of GetMaxComputeExport  GetMaxComputeExportRequest
     * @return GetMaxComputeExportResponse
     */
    CompletableFuture<GetMaxComputeExportResponse> getMaxComputeExport(GetMaxComputeExportRequest request);

    /**
     * <b>description</b> :
     * <p>A <a href="https://help.aliyun.com/document_detail/171723.html">Metricstore</a> is used to store <a href="https://help.aliyun.com/document_detail/174965.html">time series data</a>.
     * This operation only queries the configurations of a Metricstore. To query time series data in a Metricstore, see <a href="https://help.aliyun.com/document_detail/174968.html">Query and analysis</a> and <a href="https://help.aliyun.com/document_detail/2771318.html">GetLogsV2</a>.</p>
     * <ul>
     * <li>You must specify an existing Metricstore for this operation.</li>
     * <li>The Host in the request syntax consists of the project name and the Simple Log Service endpoint. You must specify the project in the Host.</li>
     * <li>An AccessKey pair is created and obtained. For more information, see <a href="https://help.aliyun.com/document_detail/29009.html">AccessKey pairs</a>.
     *  The AccessKey pair of an Alibaba Cloud account has access permissions for all API operations, which poses high security risks. Create and use a Resource Access Management (RAM) user to call API operations or perform routine O&amp;M. The RAM user must have permissions to manage Simple Log Service resources, such as Operation logs and EPS resource. For more information, see <a href="https://help.aliyun.com/document_detail/47664.html">Create a RAM user and configure authorization</a>.</li>
     * <li>Identify the name and region of the project to which the logs you query belong. For more information, see <a href="https://help.aliyun.com/document_detail/48984.html">Manage projects</a>.</li>
     * <li>You can create up to 200 Logstores or Metricstores in a project.</li>
     * <li>Time series data is deleted when the data retention period expires.</li>
     * </ul>
     * 
     * @param request the request parameters of GetMetricStore  GetMetricStoreRequest
     * @return GetMetricStoreResponse
     */
    CompletableFuture<GetMetricStoreResponse> getMetricStore(GetMetricStoreRequest request);

    /**
     * <b>description</b> :
     * <p>A Metricstore supports two billing methods: <a href="https://help.aliyun.com/document_detail/48220.html">pay-by-feature</a> and <a href="https://help.aliyun.com/document_detail/2365756.html">pay-by-ingested-data</a>.</p>
     * <ul>
     * <li>This operation requires an existing Metricstore.</li>
     * <li>The Host in the request syntax consists of the project name and the Simple Log Service endpoint. You must specify the project in the Host.</li>
     * <li>An AccessKey pair is created and obtained. For more information, see <a href="https://help.aliyun.com/document_detail/29009.html">AccessKey pairs</a>.
     * The AccessKey pair of an Alibaba Cloud account has access permissions on all API operations, which poses high risks. Create and use a Resource Access Management (RAM) user to call API operations or perform routine O&amp;M. The RAM user must have permissions to manage Simple Log Service resources. For more information, see <a href="https://help.aliyun.com/document_detail/47664.html">Create a RAM user and grant permissions to the RAM user</a>.</li>
     * <li>You have identified the project name and region of the logs you query. For more information, see <a href="https://help.aliyun.com/document_detail/48984.html">Manage projects</a>.</li>
     * <li>Up to 200 Logstores or Metricstores can be created in a single project.</li>
     * <li>Time series data is deleted after the configured data retention period expires.</li>
     * </ul>
     * 
     * @param request the request parameters of GetMetricStoreMeteringMode  GetMetricStoreMeteringModeRequest
     * @return GetMetricStoreMeteringModeResponse
     */
    CompletableFuture<GetMetricStoreMeteringModeResponse> getMetricStoreMeteringMode(GetMetricStoreMeteringModeRequest request);

    /**
     * @param request the request parameters of GetOSSExport  GetOSSExportRequest
     * @return GetOSSExportResponse
     */
    CompletableFuture<GetOSSExportResponse> getOSSExport(GetOSSExportRequest request);

    /**
     * @param request the request parameters of GetOSSHDFSExport  GetOSSHDFSExportRequest
     * @return GetOSSHDFSExportResponse
     */
    CompletableFuture<GetOSSHDFSExportResponse> getOSSHDFSExport(GetOSSHDFSExportRequest request);

    /**
     * @param request the request parameters of GetOSSIngestion  GetOSSIngestionRequest
     * @return GetOSSIngestionResponse
     */
    CompletableFuture<GetOSSIngestionResponse> getOSSIngestion(GetOSSIngestionRequest request);

    /**
     * <b>description</b> :
     * <h3>Operation description</h3>
     * <p>The host in the request syntax consists of the project name and the Simple Log Service endpoint. You must specify the project in the host.</p>
     * 
     * @param request the request parameters of GetProject  GetProjectRequest
     * @return GetProjectResponse
     */
    CompletableFuture<GetProjectResponse> getProject(GetProjectRequest request);

    /**
     * <b>description</b> :
     * <h3>Operation description</h3>
     * <ul>
     * <li>The Host in the request syntax consists of the project name and the Simple Log Service endpoint. You must specify the project in the Host.</li>
     * <li>An AccessKey pair is created and obtained. For more information, see <a href="https://help.aliyun.com/document_detail/29009.html">AccessKey pairs</a>.
     * An Alibaba Cloud account AccessKey pair has access permissions on all API operations, which poses high risks. We strongly recommend that you create and use a Resource Access Management (RAM) user to call API operations or perform routine O&amp;M. The Resource Access Management (RAM) user must have the permissions to manage Simple Log Service Operation logs and the EPS resource. For more information, see <a href="https://help.aliyun.com/document_detail/47664.html">Create a Resource Access Management (RAM) user and authorization</a>.</li>
     * <li>The name and region of the project to which the logs belong are identified. For more information, see <a href="https://help.aliyun.com/document_detail/48984.html">Manage a project</a>.</li>
     * <li>Indexes are configured before you query logs. For more information, see <a href="https://help.aliyun.com/document_detail/90732.html">Create indexes</a>.</li>
     * <li>Simple Log Service has limits on log queries. Design appropriate query and analytic statements and use appropriate query time range Settings. For more information, see <a href="https://help.aliyun.com/document_detail/43772.html">Limits on log queries</a> and <a href="https://help.aliyun.com/document_detail/53608.html">Limits on log analysis</a>.</li>
     * <li>The query parameter is a standard SQL query statement.</li>
     * <li>The Logstore to be queried is specified in the FROM clause of the query statement. You can consider a Logstore as a table in SQL.</li>
     * <li>You must specify the time range to query in the SQL condition. The time range is specified by <strong>date</strong> (Timestamp type) or <strong>time</strong> (Integer type, in seconds).</li>
     * </ul>
     * <h3>Authentication resources</h3>
     * <p>The following table lists the authorization information for this API operation. You can add this information to the Action element of a RAM access policy statement to grant a Resource Access Management (RAM) user or RAM role the permissions to invoke this API operation.</p>
     * <table>
     * <thead>
     * <tr>
     * <th align="left">Action</th>
     * <th align="left">Resource</th>
     * </tr>
     * </thead>
     * <tbody><tr>
     * <td align="left"><code>log:GetProjectLogs</code></td>
     * <td align="left"><code>acs:log:{#regionId}:{#accountId}:project/{#ProjectName}</code></td>
     * </tr>
     * </tbody></table>
     * 
     * @param request the request parameters of GetProjectLogs  GetProjectLogsRequest
     * @return GetProjectLogsResponse
     */
    CompletableFuture<GetProjectLogsResponse> getProjectLogs(GetProjectLogsRequest request);

    /**
     * <b>description</b> :
     * <h3>Operation description</h3>
     * <ul>
     * <li>The host in the request syntax consists of the project name and the Simple Log Service endpoint. You must specify the project in the host. For more information about the format, see <a href="https://help.aliyun.com/document_detail/3181037.html">Host format in API requests</a>.</li>
     * <li>You have created and obtained an AccessKey pair. For more information, see <a href="https://help.aliyun.com/document_detail/29009.html">AccessKey pairs</a>.
     * The AccessKey pair of an Alibaba Cloud account has access permissions for all API operations, which poses high security risks. We strongly recommend that you create and use a Resource Access Management (RAM) user to call API operations or perform routine O&amp;M. The Resource Access Management (RAM) user must have the required authorization to manage Simple Log Service resources, such as Operation logs and EPS resource settings. For more information, see <a href="https://help.aliyun.com/document_detail/47664.html">Create a Resource Access Management (RAM) user and grant authorization</a>.</li>
     * <li>You have identified the name and region of the project whose logs you want to query. For more information, see <a href="https://help.aliyun.com/document_detail/48984.html">Manage projects</a>.</li>
     * </ul>
     * 
     * @param request the request parameters of GetProjectPolicy  GetProjectPolicyRequest
     * @return GetProjectPolicyResponse
     */
    CompletableFuture<GetProjectPolicyResponse> getProjectPolicy(GetProjectPolicyRequest request);

    /**
     * @param request the request parameters of GetResourceRecord  GetResourceRecordRequest
     * @return GetResourceRecordResponse
     */
    CompletableFuture<GetResourceRecordResponse> getResourceRecord(GetResourceRecordRequest request);

    /**
     * @param request the request parameters of GetS3Ingestion  GetS3IngestionRequest
     * @return GetS3IngestionResponse
     */
    CompletableFuture<GetS3IngestionResponse> getS3Ingestion(GetS3IngestionRequest request);

    /**
     * <b>description</b> :
     * <h3>Usage notes</h3>
     * <ul>
     * <li>Host consists of a project name and a Simple Log Service endpoint. You must specify a project in Host.</li>
     * <li>An AccessKey pair is created and obtained. For more information, see <a href="https://help.aliyun.com/document_detail/29009.html">AccessKey pair</a>.
     * The AccessKey pair of an Alibaba Cloud account has permissions on all API operations. Using these credentials to perform operations in Simple Log Service is a high-risk operation. We recommend that you use a Resource Access Management (RAM) user to call API operations or perform routine O\&amp;M. To create a RAM user, log on to the RAM console. Make sure that the RAM user has the management permissions on Simple Log Service resources. For more information, see <a href="https://help.aliyun.com/document_detail/47664.html">Create a RAM user and authorize the RAM user to access Simple Log Service</a>.</li>
     * <li>The information that is required to query logs is obtained. The information includes the name of the project to which the logs belong, the region of the project, and the name of the Logstore to which the logs belong. For more information, see <a href="https://help.aliyun.com/document_detail/48984.html">Manage a project</a> and <a href="https://help.aliyun.com/document_detail/48990.html">Manage a Logstore</a>.</li>
     * <li>You can call the ListSavedSearch operation to query the name of a saved search.</li>
     * </ul>
     * <h3>Authentication resources</h3>
     * <p>The following table describes the authorization information that is required for this operation. You can add the information to the Action element of a RAM policy statement to grant a RAM user or a RAM role the permissions to call this operation.</p>
     * <table>
     * <thead>
     * <tr>
     * <th align="left">Action</th>
     * <th align="left">Resource</th>
     * </tr>
     * </thead>
     * <tbody><tr>
     * <td align="left"><code>log:GetSavedSearch</code></td>
     * <td align="left"><code>acs:log:{#regionId}:{#accountId}:project/{#ProjectName}/savedsearch/{#SavedSearchName}</code></td>
     * </tr>
     * </tbody></table>
     * 
     * @param request the request parameters of GetSavedSearch  GetSavedSearchRequest
     * @return GetSavedSearchResponse
     */
    CompletableFuture<GetSavedSearchResponse> getSavedSearch(GetSavedSearchRequest request);

    /**
     * @param request the request parameters of GetScheduledSQL  GetScheduledSQLRequest
     * @return GetScheduledSQLResponse
     */
    CompletableFuture<GetScheduledSQLResponse> getScheduledSQL(GetScheduledSQLRequest request);

    /**
     * <b>description</b> :
     * <p>This operation requires an AccessKey pair. For more information, see <a href="https://help.aliyun.com/document_detail/29009.html">AccessKey pair</a>.
     * An AccessKey pair for an Alibaba Cloud account grants full access to all APIs. This poses a high security threat. Create and use a RAM user for API access or routine operations and maintenance (O\&amp;M). The RAM user must have permissions to operate Simple Log Service resources. For more information, see <a href="https://help.aliyun.com/document_detail/47664.html">Create and authorize a RAM user</a>.</p>
     * 
     * @param request the request parameters of GetSlsService  GetSlsServiceRequest
     * @return GetSlsServiceResponse
     */
    CompletableFuture<GetSlsServiceResponse> getSlsService(GetSlsServiceRequest request);

    /**
     * @param request the request parameters of GetSourceModelStatus  GetSourceModelStatusRequest
     * @return GetSourceModelStatusResponse
     */
    CompletableFuture<GetSourceModelStatusResponse> getSourceModelStatus(GetSourceModelStatusRequest request);

    /**
     * @param request the request parameters of GetSqlInstance  GetSqlInstanceRequest
     * @return GetSqlInstanceResponse
     */
    CompletableFuture<GetSqlInstanceResponse> getSqlInstance(GetSqlInstanceRequest request);

    /**
     * @param request the request parameters of GetStoreView  GetStoreViewRequest
     * @return GetStoreViewResponse
     */
    CompletableFuture<GetStoreViewResponse> getStoreView(GetStoreViewRequest request);

    /**
     * @param request the request parameters of GetStoreViewIndex  GetStoreViewIndexRequest
     * @return GetStoreViewIndexResponse
     */
    CompletableFuture<GetStoreViewIndexResponse> getStoreViewIndex(GetStoreViewIndexRequest request);

    /**
     * <b>description</b> :
     * <p>A thread is a continuous conversation context of a DataAgent. This operation returns only the basic information of the thread, including the title, status, custom attributes, associated Simple Log Service resources, and creation and update times. To obtain the conversation content of the thread, call GetThreadData. If the thread does not exist or has been deleted, a 404 error is returned.</p>
     * 
     * @param request the request parameters of GetThread  GetThreadRequest
     * @return GetThreadResponse
     */
    CompletableFuture<GetThreadResponse> getThread(GetThreadRequest request);

    /**
     * <b>description</b> :
     * <p>The session data is organized in the data array by conversation turn. Each element corresponds to a turn and contains the messages generated in that turn, along with the request ID and Tracing Analysis ID of the request that initiated the turn. The message structure is consistent with the messages returned in the stream of CreateChat. You can use callId and parentCallId to revert the execute hierarchy of the agent, use contents to obtain text content, use events to track node status changes, and use tools and agents to understand the execute procedure. For long sessions, use nextToken to read the data page by page.</p>
     * 
     * @param request the request parameters of GetThreadData  GetThreadDataRequest
     * @return GetThreadDataResponse
     */
    CompletableFuture<GetThreadDataResponse> getThreadData(GetThreadDataRequest request);

    /**
     * @param request the request parameters of ListAgentInstanceConfigs  ListAgentInstanceConfigsRequest
     * @return ListAgentInstanceConfigsResponse
     */
    CompletableFuture<ListAgentInstanceConfigsResponse> listAgentInstanceConfigs(ListAgentInstanceConfigsRequest request);

    /**
     * <b>description</b> :
     * <p>The endpoint for this API operation can only be China (Shanghai) or Singapore.</p>
     * 
     * @param request the request parameters of ListAiTools  ListAiToolsRequest
     * @return ListAiToolsResponse
     */
    CompletableFuture<ListAiToolsResponse> listAiTools(ListAiToolsRequest request);

    /**
     * @param request the request parameters of ListAlerts  ListAlertsRequest
     * @return ListAlertsResponse
     */
    CompletableFuture<ListAlertsResponse> listAlerts(ListAlertsRequest request);

    /**
     * <b>description</b> :
     * <p>The endpoint for this API operation can only be China East 2 (Shanghai) or Singapore.</p>
     * 
     * @param request the request parameters of ListAnnotationData  ListAnnotationDataRequest
     * @return ListAnnotationDataResponse
     */
    CompletableFuture<ListAnnotationDataResponse> listAnnotationData(ListAnnotationDataRequest request);

    /**
     * <b>description</b> :
     * <p>The endpoint for this API operation can only be China East 2 (Shanghai) or Singapore.</p>
     * 
     * @param request the request parameters of ListAnnotationDataSets  ListAnnotationDataSetsRequest
     * @return ListAnnotationDataSetsResponse
     */
    CompletableFuture<ListAnnotationDataSetsResponse> listAnnotationDataSets(ListAnnotationDataSetsRequest request);

    /**
     * <b>description</b> :
     * <p>The endpoint for this API operation can only be China East 2 (Shanghai) or Singapore.</p>
     * 
     * @param request the request parameters of ListAnnotationLabels  ListAnnotationLabelsRequest
     * @return ListAnnotationLabelsResponse
     */
    CompletableFuture<ListAnnotationLabelsResponse> listAnnotationLabels(ListAnnotationLabelsRequest request);

    /**
     * <b>description</b> :
     * <h2>Request description</h2>
     * <ul>
     * <li>You can use the <code>allowedStore</code> parameter to filter the returned API keys and return only the API keys that are allowed to write to a specified Logstore or Metricstore.</li>
     * <li>If you do not specify the <code>allowedStore</code> parameter, all API keys in the project are returned.</li>
     * <li>The <code>log:ListApiKeys</code> permission is considered a sensitive permission and must be granted with caution.</li>
     * </ul>
     * 
     * @param request the request parameters of ListApiKeys  ListApiKeysRequest
     * @return ListApiKeysResponse
     */
    CompletableFuture<ListApiKeysResponse> listApiKeys(ListApiKeysRequest request);

    /**
     * @param request the request parameters of ListAzureBlobIngestion  ListAzureBlobIngestionRequest
     * @return ListAzureBlobIngestionResponse
     */
    CompletableFuture<ListAzureBlobIngestionResponse> listAzureBlobIngestion(ListAzureBlobIngestionRequest request);

    /**
     * <b>description</b> :
     * <ul>
     * <li>The host consists of the project name and the Simple Log Service endpoint. You must specify the project in the host.</li>
     * <li>This operation is part of the upgraded custom domain name feature and is being gradually rolled out across regions. Refer to the console for actual availability.</li>
     * <li>This operation returns all custom domain names bound to the current project and the metadata of their hosted HTTPS certificates. The default upper limit is 10 per project. The response body is a JSON array. If no custom domain names are bound, an empty array <code>[]</code> is returned.</li>
     * <li>If a custom domain name does not host an HTTPS certificate, the corresponding record does not contain the <code>certificate</code> field. This operation returns only certificate metadata and does not return the plaintext or ciphertext of the private key.</li>
     * </ul>
     * 
     * @param request the request parameters of ListCname  ListCnameRequest
     * @return ListCnameResponse
     */
    CompletableFuture<ListCnameResponse> listCname(ListCnameRequest request);

    /**
     * <b>description</b> :
     * <p>This operation is available only at the following service endpoints: China (Shanghai), Singapore, and cn-heyuan-acdr-1 (Heyuan Chinese Automotive Compliance Cloud).</p>
     * 
     * @param request the request parameters of ListCollectionPolicies  ListCollectionPoliciesRequest
     * @return ListCollectionPoliciesResponse
     */
    CompletableFuture<ListCollectionPoliciesResponse> listCollectionPolicies(ListCollectionPoliciesRequest request);

    /**
     * <b>description</b> :
     * <h3><a href="#"></a>Usage notes</h3>
     * <ul>
     * <li>Host consists of a project name and a Simple Log Service endpoint. You must specify a project in Host.</li>
     * <li>An AccessKey pair is created and obtained. For more information, see <a href="https://help.aliyun.com/document_detail/29009.html">AccessKey pair</a>.
     * The AccessKey pair of an Alibaba Cloud account has permissions on all API operations. Using these credentials to perform operations in Simple Log Service is a high-risk operation. We recommend that you use a RAM user to call API operations or perform routine O\&amp;M. To create a RAM user, log on to the RAM console. Make sure that the RAM user has the management permissions on Simple Log Service resources. For more information, see <a href="https://help.aliyun.com/document_detail/47664.html">Create a RAM user and authorize the RAM user to access Simple Log Service</a>.</li>
     * <li>The information that is required to query logs is obtained. The information includes the name of the project to which the logs belong and the region of the project. For more information, see <a href="https://help.aliyun.com/document_detail/48984.html">Manage a project</a>.</li>
     * </ul>
     * 
     * @param request the request parameters of ListConfig  ListConfigRequest
     * @return ListConfigResponse
     */
    CompletableFuture<ListConfigResponse> listConfig(ListConfigRequest request);

    /**
     * @param request the request parameters of ListConsumeProcessors  ListConsumeProcessorsRequest
     * @return ListConsumeProcessorsResponse
     */
    CompletableFuture<ListConsumeProcessorsResponse> listConsumeProcessors(ListConsumeProcessorsRequest request);

    /**
     * <b>description</b> :
     * <h3>Operation description</h3>
     * <ul>
     * <li>The host consists of the project name and the Simple Log Service endpoint. You must specify the project in the host.</li>
     * <li>An AccessKey pair is created and obtained. For more information, see <a href="https://help.aliyun.com/document_detail/29009.html">AccessKey pairs</a>.
     * The AccessKey pair of an Alibaba Cloud account has access permissions to all API operations, which poses high risks. Create and use a Resource Access Management (RAM) user to invoke API operations or perform routine O&amp;M. The Resource Access Management (RAM) user must have permissions to manage the Simple Log Service EPS resource and Operation logs. For more information, see <a href="https://help.aliyun.com/document_detail/47664.html">Create a Resource Access Management (RAM) user and authorization</a>.</li>
     * <li>The name of the project to which the logs you want to query belong, the region, and the name of the Logstore are determined. For more information, see <a href="https://help.aliyun.com/document_detail/48984.html">Manage a project</a> and <a href="https://help.aliyun.com/document_detail/48990.html">Manage a Logstore</a>.</li>
     * </ul>
     * <h3>Authentication resources</h3>
     * <p>The following table lists the authorization information of the API operation. You can add the information to the Action element of a RAM access policy statement to grant a Resource Access Management (RAM) user or a RAM role the permissions to invoke this API operation.</p>
     * <table>
     * <thead>
     * <tr>
     * <th align="left">Action</th>
     * <th align="left">Resource</th>
     * </tr>
     * </thead>
     * <tbody><tr>
     * <td align="left"><code>log:ListConsumerGroup</code></td>
     * <td align="left"><code>acs:log:{#regionId}:{#accountId}:project/{#ProjectName}/logstore/{#LogstoreName}/consumergroup/*</code></td>
     * </tr>
     * </tbody></table>
     * 
     * @param request the request parameters of ListConsumerGroup  ListConsumerGroupRequest
     * @return ListConsumerGroupResponse
     */
    CompletableFuture<ListConsumerGroupResponse> listConsumerGroup(ListConsumerGroupRequest request);

    /**
     * <b>description</b> :
     * <h2>Request description</h2>
     * <ul>
     * <li>This operation queries ContextModel resources under the current account and returns them in descending order of update time.</li>
     * <li>Three types of filters are supported and can be combined (AND relationship): fuzzy filter by name (<code>name</code>), fuzzy filter by name, display name, or description (<code>keyword</code>), and exact reverse lookup by referenced project (<code>projectName</code>).</li>
     * <li>The pagination parameter <code>page</code> starts from 1. If <code>page</code> or <code>size</code> exceeds the valid range, the server truncates it to the boundary value without returning an error.</li>
     * </ul>
     * 
     * @param request the request parameters of ListContextModels  ListContextModelsRequest
     * @return ListContextModelsResponse
     */
    CompletableFuture<ListContextModelsResponse> listContextModels(ListContextModelsRequest request);

    /**
     * <b>description</b> :
     * <h3>Operation description</h3>
     * <ul>
     * <li>The Host in the request syntax consists of the Project name and the Simple Log Service endpoint. You must specify the Project in the Host.</li>
     * <li>An AccessKey pair has been created and obtained. For more information, see <a href="https://help.aliyun.com/document_detail/29009.html">AccessKey pair</a>.
     *  An Alibaba Cloud account AccessKey pair has access permissions on all API operations, which poses high security risks. We strongly recommend that you create and use a Resource Access Management (RAM) user for API access or routine O&amp;M. The RAM user must have permissions to operate Simple Log Service EPS resources. For more information, see <a href="https://help.aliyun.com/document_detail/47664.html">Create a RAM user and authorization</a>.</li>
     * <li>You have determined the name and region of the Project to which the logs you want to query belong. For information about how to query this information, see <a href="https://help.aliyun.com/document_detail/48984.html">Manage a Project</a>.</li>
     * </ul>
     * 
     * @param request the request parameters of ListDashboard  ListDashboardRequest
     * @return ListDashboardResponse
     */
    CompletableFuture<ListDashboardResponse> listDashboard(ListDashboardRequest request);

    /**
     * <b>description</b> :
     * <h2>Filtering</h2>
     * <ul>
     * <li>The keyword parameter performs case-insensitive substring matching against the name, display name, or description. The % and _ characters in the search term are treated as literals, not wildcards.</li>
     * </ul>
     * <h2>Sorting and pagination</h2>
     * <ul>
     * <li>Results are sorted by creation time in descending order.</li>
     * <li>Pagination uses the nextToken cursor. Pass the nextToken returned in the previous response to retrieve the next page. If the response does not contain a nextToken, there are no more pages. This value is an opaque string. Do not parse or construct it.</li>
     * <li>If maxResults exceeds the valid range, the server silently truncates it to the boundary value without returning an error.</li>
     * </ul>
     * 
     * @param request the request parameters of ListDataAgents  ListDataAgentsRequest
     * @return ListDataAgentsResponse
     */
    CompletableFuture<ListDataAgentsResponse> listDataAgents(ListDataAgentsRequest request);

    /**
     * <b>description</b> :
     * <ul>
     * <li>Host consists of a project name and a Simple Log Service endpoint. You must specify a project in Host.</li>
     * <li>Only one custom domain name can be bound to each project.</li>
     * </ul>
     * 
     * @param request the request parameters of ListDomains  ListDomainsRequest
     * @return ListDomainsResponse
     */
    CompletableFuture<ListDomainsResponse> listDomains(ListDomainsRequest request);

    /**
     * @param request the request parameters of ListDownloadJobs  ListDownloadJobsRequest
     * @return ListDownloadJobsResponse
     */
    CompletableFuture<ListDownloadJobsResponse> listDownloadJobs(ListDownloadJobsRequest request);

    /**
     * @param request the request parameters of ListETLs  ListETLsRequest
     * @return ListETLsResponse
     */
    CompletableFuture<ListETLsResponse> listETLs(ListETLsRequest request);

    /**
     * @param request the request parameters of ListElasticsearchIngestions  ListElasticsearchIngestionsRequest
     * @return ListElasticsearchIngestionsResponse
     */
    CompletableFuture<ListElasticsearchIngestionsResponse> listElasticsearchIngestions(ListElasticsearchIngestionsRequest request);

    /**
     * @param request the request parameters of ListGCSIngestions  ListGCSIngestionsRequest
     * @return ListGCSIngestionsResponse
     */
    CompletableFuture<ListGCSIngestionsResponse> listGCSIngestions(ListGCSIngestionsRequest request);

    /**
     * @param request the request parameters of ListIngestProcessors  ListIngestProcessorsRequest
     * @return ListIngestProcessorsResponse
     */
    CompletableFuture<ListIngestProcessorsResponse> listIngestProcessors(ListIngestProcessorsRequest request);

    /**
     * <b>description</b> :
     * <h2>请求说明</h2>
     * <ul>
     * <li>该接口支持通过<code>projectName</code>和<code>jobName</code>路径参数来定位具体的项目与作业。</li>
     * <li>可选查询参数包括：<code>callerOwner</code>, <code>state</code>, <code>offset</code>, <code>size</code>, <code>start</code>, <code>end</code>，用于进一步过滤或分页结果集。</li>
     * <li><code>offset</code> 和 <code>size</code> 参数用于控制返回结果的数量及起始位置，实现分页功能。</li>
     * <li><code>start</code> 和 <code>end</code> 参数允许用户按时间范围筛选实例记录。</li>
     * <li>调用者可以通过设置<code>state</code>参数来过滤特定状态下的作业实例。</li>
     * </ul>
     * 
     * @param request the request parameters of ListJobInstances  ListJobInstancesRequest
     * @return ListJobInstancesResponse
     */
    CompletableFuture<ListJobInstancesResponse> listJobInstances(ListJobInstancesRequest request);

    /**
     * <b>description</b> :
     * <h3>Usage notes</h3>
     * <ul>
     * <li>Host consists of a project name and a Simple Log Service endpoint. You must specify a project in Host.</li>
     * <li>An AccessKey pair is created and obtained. For more information, see <a href="https://help.aliyun.com/document_detail/29009.html">AccessKey pair</a>.
     * The AccessKey pair of an Alibaba Cloud account has permissions on all API operations. Using these credentials to perform operations in Simple Log Service is a high-risk operation. We recommend that you use a RAM user to call API operations or perform routine O\&amp;M. To create a RAM user, log on to the RAM console. Make sure that the RAM user has the management permissions on Simple Log Service resources. For more information, see <a href="https://help.aliyun.com/document_detail/47664.html">Create a RAM user and authorize the RAM user to access Simple Log Service</a>.</li>
     * <li>The information that is required to query logs is obtained. The information includes the name of the project to which the logs belong and the region of the project. For more information, see <a href="https://help.aliyun.com/document_detail/48984.html">Manage a project</a>.</li>
     * </ul>
     * <h3>Authentication resources</h3>
     * <p>The following table describes the authorization information that is required for this operation. You can add the information to the Action element of a RAM policy statement to grant a RAM user or a RAM role the permissions to call this operation.</p>
     * <table>
     * <thead>
     * <tr>
     * <th align="left">Action</th>
     * <th align="left">Resource</th>
     * </tr>
     * </thead>
     * <tbody><tr>
     * <td align="left"><code>log:ListLogStores</code></td>
     * <td align="left"><code>acs:log:{#regionId}:{#accountId}:project/{#ProjectName}/logstore/*</code></td>
     * </tr>
     * </tbody></table>
     * 
     * @param request the request parameters of ListLogStores  ListLogStoresRequest
     * @return ListLogStoresResponse
     */
    CompletableFuture<ListLogStoresResponse> listLogStores(ListLogStoresRequest request);

    /**
     * @param request the request parameters of ListLogtailPipelineConfig  ListLogtailPipelineConfigRequest
     * @return ListLogtailPipelineConfigResponse
     */
    CompletableFuture<ListLogtailPipelineConfigResponse> listLogtailPipelineConfig(ListLogtailPipelineConfigRequest request);

    /**
     * <b>description</b> :
     * <p>Host consists of a project name and a Simple Log Service endpoint. You must specify a project in Host.</p>
     * 
     * @param request the request parameters of ListMachineGroup  ListMachineGroupRequest
     * @return ListMachineGroupResponse
     */
    CompletableFuture<ListMachineGroupResponse> listMachineGroup(ListMachineGroupRequest request);

    /**
     * <b>description</b> :
     * <p>The Host consists of a project name and a Simple Log Service endpoint. You must specify the project in the Host.</p>
     * 
     * @param request the request parameters of ListMachines  ListMachinesRequest
     * @return ListMachinesResponse
     */
    CompletableFuture<ListMachinesResponse> listMachines(ListMachinesRequest request);

    /**
     * @param request the request parameters of ListMaterializedViews  ListMaterializedViewsRequest
     * @return ListMaterializedViewsResponse
     */
    CompletableFuture<ListMaterializedViewsResponse> listMaterializedViews(ListMaterializedViewsRequest request);

    /**
     * <b>description</b> :
     * <ul>
     * <li>The host consists of the project name and the Simple Log Service endpoint. You must specify the project in the host.</li>
     * <li>An AccessKey pair is created and obtained. For more information, see <a href="https://help.aliyun.com/document_detail/29009.html">AccessKey pairs</a>.
     * The AccessKey pair of an Alibaba Cloud account has access permissions to all API operations, which poses high risks. Create and use a Resource Access Management (RAM) user to call API operations or perform routine O&amp;M. The Resource Access Management (RAM) user must have access permissions to manage the Simple Log Service EPS resource and Operation logs. For more information, see <a href="https://help.aliyun.com/document_detail/47664.html">Create a Resource Access Management (RAM) user and grant authorization</a>.</li>
     * <li>You have identified the name and region of the project to which the logs you want to query belong. For more information, see <a href="https://help.aliyun.com/document_detail/48984.html">Manage a project</a>.</li>
     * </ul>
     * 
     * @param request the request parameters of ListMaxComputeExports  ListMaxComputeExportsRequest
     * @return ListMaxComputeExportsResponse
     */
    CompletableFuture<ListMaxComputeExportsResponse> listMaxComputeExports(ListMaxComputeExportsRequest request);

    /**
     * <b>description</b> :
     * <ul>
     * <li>Host consists of a project name and a Simple Log Service endpoint. You must specify a project in Host.</li>
     * <li>An AccessKey pair is created and obtained. For more information, see <a href="https://help.aliyun.com/document_detail/29009.html">AccessKey pair</a>.
     * The AccessKey pair of an Alibaba Cloud account has permissions on all API operations. Using these credentials to perform operations in Simple Log Service is a high-risk operation. We recommend that you use a Resource Access Management (RAM) user to call API operations or perform routine O\&amp;M. To create a RAM user, log on to the RAM console. Make sure that the RAM user has the management permissions on Simple Log Service resources. For more information, see <a href="https://help.aliyun.com/document_detail/47664.html">Create a RAM user and authorize the RAM user to access Simple Log Service</a>.</li>
     * <li>The information that is required to query metric data is obtained. The information includes the name of the project to which the metric data belong and the region of the project. For more information, see <a href="https://help.aliyun.com/document_detail/48984.html">Manage a project</a>.</li>
     * </ul>
     * 
     * @param request the request parameters of ListMetricStores  ListMetricStoresRequest
     * @return ListMetricStoresResponse
     */
    CompletableFuture<ListMetricStoresResponse> listMetricStores(ListMetricStoresRequest request);

    /**
     * @param request the request parameters of ListNextResourceRecord  ListNextResourceRecordRequest
     * @return ListNextResourceRecordResponse
     */
    CompletableFuture<ListNextResourceRecordResponse> listNextResourceRecord(ListNextResourceRecordRequest request);

    /**
     * @param request the request parameters of ListOSSExports  ListOSSExportsRequest
     * @return ListOSSExportsResponse
     */
    CompletableFuture<ListOSSExportsResponse> listOSSExports(ListOSSExportsRequest request);

    /**
     * @param request the request parameters of ListOSSHDFSExports  ListOSSHDFSExportsRequest
     * @return ListOSSHDFSExportsResponse
     */
    CompletableFuture<ListOSSHDFSExportsResponse> listOSSHDFSExports(ListOSSHDFSExportsRequest request);

    /**
     * @param request the request parameters of ListOSSIngestions  ListOSSIngestionsRequest
     * @return ListOSSIngestionsResponse
     */
    CompletableFuture<ListOSSIngestionsResponse> listOSSIngestions(ListOSSIngestionsRequest request);

    /**
     * <b>description</b> :
     * <h3>Operation description</h3>
     * <p>The host consists of the project name and the Simple Log Service endpoint. You must specify the project in the host.</p>
     * 
     * @param request the request parameters of ListProject  ListProjectRequest
     * @return ListProjectResponse
     */
    CompletableFuture<ListProjectResponse> listProject(ListProjectRequest request);

    /**
     * @param request the request parameters of ListResourceRecord  ListResourceRecordRequest
     * @return ListResourceRecordResponse
     */
    CompletableFuture<ListResourceRecordResponse> listResourceRecord(ListResourceRecordRequest request);

    /**
     * @param request the request parameters of ListS3Ingestions  ListS3IngestionsRequest
     * @return ListS3IngestionsResponse
     */
    CompletableFuture<ListS3IngestionsResponse> listS3Ingestions(ListS3IngestionsRequest request);

    /**
     * <b>description</b> :
     * <h3>Usage notes</h3>
     * <p>Host consists of a project name and a Simple Log Service endpoint. You must specify a project in Host.</p>
     * 
     * @param request the request parameters of ListSavedSearch  ListSavedSearchRequest
     * @return ListSavedSearchResponse
     */
    CompletableFuture<ListSavedSearchResponse> listSavedSearch(ListSavedSearchRequest request);

    /**
     * @param request the request parameters of ListScheduledSQLs  ListScheduledSQLsRequest
     * @return ListScheduledSQLsResponse
     */
    CompletableFuture<ListScheduledSQLsResponse> listScheduledSQLs(ListScheduledSQLsRequest request);

    /**
     * @param request the request parameters of ListShards  ListShardsRequest
     * @return ListShardsResponse
     */
    CompletableFuture<ListShardsResponse> listShards(ListShardsRequest request);

    /**
     * <b>description</b> :
     * <h2>Request description</h2>
     * <ul>
     * <li>This operation queries cross-region SourceModel resources in the current account.</li>
     * <li>It supports exact filtering by region and project name, and supports paging.</li>
     * </ul>
     * 
     * @param request the request parameters of ListSourceModels  ListSourceModelsRequest
     * @return ListSourceModelsResponse
     */
    CompletableFuture<ListSourceModelsResponse> listSourceModels(ListSourceModelsRequest request);

    /**
     * @param request the request parameters of ListStoreViews  ListStoreViewsRequest
     * @return ListStoreViewsResponse
     */
    CompletableFuture<ListStoreViewsResponse> listStoreViews(ListStoreViewsRequest request);

    /**
     * <b>description</b> :
     * <h3>Usage notes</h3>
     * <ul>
     * <li>Host consists of a project name and a Simple Log Service endpoint. You must specify a project in Host.</li>
     * <li>An AccessKey pair is created and obtained. For more information, see <a href="https://help.aliyun.com/document_detail/29009.html">AccessKey pair</a>.
     * The AccessKey pair of an Alibaba Cloud account has permissions on all API operations. Using these credentials to perform operations in Simple Log Service is a high-risk operation. We recommend that you use a Resource Access Management (RAM) user to call API operations or perform routine O\&amp;M. To create a RAM user, log on to the RAM console. Make sure that the RAM user has the management permissions on Simple Log Service resources. For more information, see <a href="https://help.aliyun.com/document_detail/47664.html">Create a RAM user and authorize the RAM user to access Simple Log Service</a>.</li>
     * <li>The information that is required to query logs is obtained. The information includes the name of the project to which the logs belong and the region of the project. For more information, see <a href="https://help.aliyun.com/document_detail/48984.html">Manage a project</a></li>
     * <li>For more information, see <a href="https://help.aliyun.com/document_detail/29049.html">Authorization rules</a>. The following types of resources are supported: project, Logstore, dashboard, machine group, and Logtail configuration.</li>
     * </ul>
     * <h3>Authentication resources</h3>
     * <p>The following table describes the authorization information that is required for this operation. You can add the information to the Action element of a RAM policy statement to grant a RAM user or a RAM role the permissions to call this operation.</p>
     * <table>
     * <thead>
     * <tr>
     * <th align="left">Action</th>
     * <th align="left">Resource</th>
     * </tr>
     * </thead>
     * <tbody><tr>
     * <td align="left"><code>log:ListTagResources</code></td>
     * <td align="left">The resource format varies based on the resource type.-<code>acs:log:{#regionId}:{#accountId}:project/{#ProjectName}</code>-<code>acs:log:${regionName}:${accountId}:project/${projectName}/logstore/${logstoreName}</code>-<code>acs:log:${regionName}:${accountId}:project/${projectName}/dashboard/${dashboardName}</code>-<code>acs:log:${regionName}:${accountId}:project/${projectName}/machinegroup/${machineGroupName}</code>-<code>acs:log:${regionName}:${accountId}:project/${projectName}/logtailconfig/${logtailConfigName}</code></td>
     * </tr>
     * </tbody></table>
     * 
     * @param request the request parameters of ListTagResources  ListTagResourcesRequest
     * @return ListTagResourcesResponse
     */
    CompletableFuture<ListTagResourcesResponse> listTagResources(ListTagResourcesRequest request);

    /**
     * <b>description</b> :
     * <p>A thread is a continuous conversation context for a DataAgent. A DataAgent can have multiple threads. This operation queries the list of threads under a specified DataAgent. You can use this operation to resume historical threads, continue unfinished conversations, or clean up unnecessary threads. Each returned thread includes information such as the creation time, update time, status, and version number. To retrieve the thread content, call GetThreadData.</p>
     * 
     * @param request the request parameters of ListThreads  ListThreadsRequest
     * @return ListThreadsResponse
     */
    CompletableFuture<ListThreadsResponse> listThreads(ListThreadsRequest request);

    /**
     * <b>description</b> :
     * <h3>Operation description</h3>
     * <ul>
     * <li>The host consists of the project name and the Simple Log Service endpoint. You must specify the project in the host. For more information about the format, see <a href="https://help.aliyun.com/document_detail/3181037.html">API request host description</a>.</li>
     * <li>Each shard has a range, which is an MD5 left-closed and right-open interval <code>[BeginKey,EndKey)</code>. Shard statuses include readwrite (read/write) and readonly (read-only). You can split and merge shards. For more information, see <a href="https://help.aliyun.com/document_detail/28976.html">Partition (shard)</a>.</li>
     * <li>An AccessKey pair is created and obtained. For more information, see <a href="https://help.aliyun.com/document_detail/29009.html">AccessKey pairs</a>.
     * The AccessKey pair of an Alibaba Cloud account has the access permissions to all API operations, which poses high security risks. Create and use a Resource Access Management (RAM) user to call API operations or perform routine O&amp;M. The Resource Access Management (RAM) user must have the access permissions for Operation logs and the Simple Log Service EPS resource. For more information, see <a href="https://help.aliyun.com/document_detail/47664.html">Create a RAM user and grant authorization</a>.</li>
     * <li>You have identified the project name, region, and Logstore name for the logs you want to query. For more information, see <a href="https://help.aliyun.com/document_detail/48984.html">Manage projects</a> and <a href="https://help.aliyun.com/document_detail/48990.html">Manage Logstores</a>.</li>
     * </ul>
     * 
     * @param request the request parameters of MergeShard  MergeShardRequest
     * @return MergeShardResponse
     */
    CompletableFuture<MergeShardResponse> mergeShard(MergeShardRequest request);

    /**
     * <b>description</b> :
     * <p>An AccessKey pair is required. For more information, see<a href="https://help.aliyun.com/document_detail/29009.html">AccessKey pair</a>.
     * The AccessKey pair of an Alibaba Cloud account has permissions on all API operations, which is high risk. We recommend that you create and use a RAM user to call API operations or perform routine O\&amp;M. The RAM user must have permissions to manage Simple Log Service resources. For more information, see<a href="https://help.aliyun.com/document_detail/47664.html">Create a RAM user and authorize the RAM user</a>.</p>
     * 
     * @param request the request parameters of OpenSlsService  OpenSlsServiceRequest
     * @return OpenSlsServiceResponse
     */
    CompletableFuture<OpenSlsServiceResponse> openSlsService(OpenSlsServiceRequest request);

    /**
     * <b>description</b> :
     * <blockquote>
     * <p>Warning: The OpenAPI SDK does not support this operation. Use the <a href="https://help.aliyun.com/document_detail/29063.html">Simple Log Service SDK</a> instead.</p>
     * </blockquote>
     * <ul>
     * <li>You must specify a shard when retrieving logs.</li>
     * <li>Only data in <a href="https://help.aliyun.com/document_detail/29055.html">Protocol Buffer</a> format is supported.</li>
     * <li>The Host in the request syntax consists of the project name and the Simple Log Service endpoint. Specify the project in the Host.</li>
     * </ul>
     * 
     * @param request the request parameters of PullLogs  PullLogsRequest
     * @return PullLogsResponse
     */
    CompletableFuture<PullLogsResponse> pullLogs(PullLogsRequest request);

    /**
     * <b>description</b> :
     * <p>The endpoint for this API operation can only be China East 2 (Shanghai) or Singapore.</p>
     * 
     * @param request the request parameters of PutAnnotationData  PutAnnotationDataRequest
     * @return PutAnnotationDataResponse
     */
    CompletableFuture<PutAnnotationDataResponse> putAnnotationData(PutAnnotationDataRequest request);

    /**
     * <b>description</b> :
     * <ul>
     * <li>The host consists of the project name and the Simple Log Service endpoint. You must specify the project in the host.</li>
     * <li>This operation is part of the upgraded custom domain name feature and is being gradually brought online in grayscale across regions. For specific availability, refer to the console.</li>
     * <li><strong>Attach a domain name for the first time</strong>: A single project supports up to 10 custom domain names by default. A custom domain name can be attached to only one project globally. Cross-project or cross-region duplicate attachments are not supported. To migrate a domain name, invoke DeleteCname to remove the attachment from the original project first. Before the first attachment, you must invoke CreateCnameToken to obtain an authenticate token and add a TXT record for <code>_dnsauth.&lt;domain&gt;</code> at your DNS parse service provider. The authenticate token is automatically consumed and invalidated after the attachment succeeds.</li>
     * <li><strong>Update the certificate for an existing domain name</strong>: When you invoke this operation again for a custom domain name already attached to the current project, you do not need to re-authenticate DNS ownership. You can directly update or purge the HTTPS certificate configuration.</li>
     * <li><strong><code>certificateConfiguration</code> supports four mutually exclusive operation patterns</strong>:<ul>
     * <li>Retain existing configurations: Do not pass <code>certificateConfiguration</code>, or pass it without any operation fields and with <code>deleteCertificate</code> not set to <code>true</code>. For first-time attachments, no certificate is managed (HTTP only). For existing domain names, the existing managed certificate is retained.</li>
     * <li>Associate an Alibaba Cloud Certificate Management Service certificate: Pass only <code>certIdentifier</code>. The certificate must belong to the Alibaba Cloud account where the target project resides.</li>
     * <li>Manually upload a local certificate and private key: Pass both the <code>publicKey</code> and <code>privateKey</code> in PEM encoding. Manual upload is supported only through OpenAPI.</li>
     * <li>Purge the managed certificate (shutdown HTTPS): Pass only <code>&quot;deleteCertificate&quot;: true</code> to purge the managed certificate and shutdown HTTPS, while retaining the attachment between the domain name and the project.</li>
     * </ul>
     * </li>
     * <li><strong>Certificate authenticate rules</strong>: Only PEM encoding, password-free private keys and RSA or ECDSA (P-256, P-384, P-521 curves) algorithms are supported. The size of the certificate and private key must not exceed 20 KB each. The certificate must be within its validity period, and the domain name attached to the certificate (DNS SAN is authenticated first. If unavailable, Common Name is authenticated) must be an exact match for <code>domain</code> or satisfy single-level wildcard matching.</li>
     * </ul>
     * 
     * @param request the request parameters of PutCname  PutCnameRequest
     * @return PutCnameResponse
     */
    CompletableFuture<PutCnameResponse> putCname(PutCnameRequest request);

    /**
     * @param request the request parameters of PutConsumeProcessor  PutConsumeProcessorRequest
     * @return PutConsumeProcessorResponse
     */
    CompletableFuture<PutConsumeProcessorResponse> putConsumeProcessor(PutConsumeProcessorRequest request);

    /**
     * @param request the request parameters of PutIngestProcessor  PutIngestProcessorRequest
     * @return PutIngestProcessorResponse
     */
    CompletableFuture<PutIngestProcessorResponse> putIngestProcessor(PutIngestProcessorRequest request);

    /**
     * <b>description</b> :
     * <h3>Operation description</h3>
     * <ul>
     * <li>The Host in the request syntax consists of the project name and the Simple Log Service endpoint. You must specify the project in the Host.</li>
     * <li>An AccessKey pair is created and obtained. For more information, see <a href="https://help.aliyun.com/document_detail/29009.html">AccessKey pairs</a>.
     *  The AccessKey pair of an Alibaba Cloud account has access permissions to all API operations, which poses high risks. We strongly recommend that you create and use a Resource Access Management (RAM) user to call API operations or perform routine O&amp;M. The RAM user must have the permissions to manage Simple Log Service resources, including Operation logs and EPS resource. For more information, see <a href="https://help.aliyun.com/document_detail/47664.html">Create a RAM user and grant permissions</a>.</li>
     * <li>You have identified the name of the project to which the logs you query belong, the region, and the name of the Logstore. For information about how to query, see <a href="https://help.aliyun.com/document_detail/48984.html">Manage a project</a> and <a href="https://help.aliyun.com/document_detail/48990.html">Manage a Logstore</a>.</li>
     * </ul>
     * <h3>Authentication resources</h3>
     * <p>The following table lists the authorization information for this API operation. You can add this information to the Action element of a RAM policy statement to grant a RAM user or a RAM role the permissions to call this API operation.</p>
     * <table>
     * <thead>
     * <tr>
     * <th align="left">Action</th>
     * <th align="left">Resource</th>
     * </tr>
     * </thead>
     * <tbody><tr>
     * <td align="left"><code>log:PutLogStoreConfig</code></td>
     * <td align="left"><code>acs:log:{#regionId}:{#accountId}:project/{#ProjectName}/logstore/{#LogstoreName}</code></td>
     * </tr>
     * </tbody></table>
     * 
     * @param request the request parameters of PutLogStoreConfig  PutLogStoreConfigRequest
     * @return PutLogStoreConfigResponse
     */
    CompletableFuture<PutLogStoreConfigResponse> putLogStoreConfig(PutLogStoreConfigRequest request);

    /**
     * <b>description</b> :
     * <blockquote>
     * <ul>
     * <li>OpenAPI SDKs do not support this operation. Use the <a href="https://help.aliyun.com/document_detail/29063.html">Simple Log Service SDK</a> instead.</li>
     * </ul>
     * </blockquote>
     * <ul>
     * <li>The server checks the format of the log data written by each PutLogs request. If any log entry in the log data is not in compliance, the entire request fails and no log data is written.</li>
     * <li>Only log data in <a href="https://help.aliyun.com/document_detail/29055.html">Protocol Buffers (PB) format</a> is supported. The log data is presented in the form of a log group.</li>
     * <li>Two modes are available for writing log data:<ul>
     * <li><strong>Load balancing mode (LoadBalance)</strong>: Automatically distributes the write load across all writable shards in the Logstore. This mode provides high write availability and is suitable for data consumption scenarios where strict ordering is not required. Request syntax:<pre><code class="language-plaintext">POST /logstores/logstoreName/shards/lb HTTP/1.1
     * Authorization: LOG yourAccessKeyId:yourSignature
     * Content-Type: application/x-protobuf
     * Content-Length: Content Length
     * Content-MD5: Content MD5
     * Date: GMT Date
     * Host: ProjectName.Endpoint
     * x-log-apiversion: 0.6.0
     * x-log-bodyrawsize: BodyRawSize
     * x-log-compresstype: lz4
     * x-log-signaturemethod: hmac-sha1
     * &lt;Compressed log data in PB format&gt;
     * </code></pre>
     * </li>
     * <li><strong>Key-based shard routing mode (KeyHash)</strong>: Adds a key field to the URL parameters to determine which shard the data is written to. This parameter is optional. If no Settings are specified, the system automatically switches to the load balancing write mode. For example, you can hash the name of a producer (such as an instance) to a specific shard to ensure that the data written to and consumed from the shard is strictly ordered. During the shard merging and splitting process, a key is strictly guaranteed to exist in only one shard at any given time. Request syntax:<pre><code class="language-plaintext">POST /logstores/logstoreName/shards/route?key=14d2f850ad6ea48e46e4547edbbb27e0
     * Authorization: LOG yourAccessKeyId:yourSignature
     * Content-Type: application/x-protobuf
     * Content-Length: Content Length
     * Content-MD5: Content MD5
     * Date: GMT Date
     * Host: ProjectName.Endpoint
     * x-log-apiversion: 0.6.0
     * x-log-bodyrawsize: BodyRawSize
     * x-log-compresstype: lz4
     * x-log-signaturemethod: hmac-sha1
     * &lt;Compressed log data in PB format&gt;
     * </code></pre>
     * </li>
     * </ul>
     * </li>
     * <li>The maximum size of raw log data that can be written in a single PutLogs request is 10 MB. We recommend that the value part of each log entry in a log group does not exceed 1 MB. Earlier SDK versions may have different limits. Upgrade to the latest version to resolve such issues.</li>
     * <li>The SDK reference provides examples of using PutLogs with SDKs such as the Java and Python SDKs.
     * PB data</li>
     * </ul>
     * <hr>
     * <p>The data fields of compressed log data in PB format are described as follows. For details, see <a href="https://help.aliyun.com/document_detail/29054.html">Data model</a> and <a href="https://help.aliyun.com/document_detail/29055.html">Data encoding methods</a>.</p>
     * <ul>
     * <li>Log.<table>
     * <thead>
     * <tr>
     * <th><strong>Parameter</strong></th>
     * <th><strong>Type</strong></th>
     * <th><strong>Required</strong></th>
     * <th><strong>Description</strong></th>
     * </tr>
     * </thead>
     * <tbody><tr>
     * <td>Time</td>
     * <td>Integer</td>
     * <td>Yes</td>
     * <td>The log time. The value is a UNIX timestamp that represents the number of seconds that have elapsed since 00:00:00 UTC on January 1, 1970.</td>
     * </tr>
     * <tr>
     * <td>Contents</td>
     * <td>List</td>
     * <td>Yes</td>
     * <td>The list of log fields. The list must contain at least one element. For more information about the element type, see the Content table below.</td>
     * </tr>
     * </tbody></table>
     * </li>
     * <li>Content.<table>
     * <thead>
     * <tr>
     * <th><strong>Parameter</strong></th>
     * <th><strong>Type</strong></th>
     * <th><strong>Required</strong></th>
     * <th><strong>Description</strong></th>
     * </tr>
     * </thead>
     * <tbody><tr>
     * <td>Key</td>
     * <td>String</td>
     * <td>Yes</td>
     * <td>The custom key name.</td>
     * </tr>
     * <tr>
     * <td>Value</td>
     * <td>String</td>
     * <td>Yes</td>
     * <td>The value corresponding to the custom key.</td>
     * </tr>
     * </tbody></table>
     * </li>
     * <li>LogTag.<table>
     * <thead>
     * <tr>
     * <th><strong>Parameter</strong></th>
     * <th><strong>Type</strong></th>
     * <th><strong>Required</strong></th>
     * <th><strong>Description</strong></th>
     * </tr>
     * </thead>
     * <tbody><tr>
     * <td>Key</td>
     * <td>String</td>
     * <td>Yes</td>
     * <td>The custom key name.</td>
     * </tr>
     * <tr>
     * <td>Value</td>
     * <td>String</td>
     * <td>Yes</td>
     * <td>The value corresponding to the custom key.</td>
     * </tr>
     * </tbody></table>
     * </li>
     * <li>LogGroup.<table>
     * <thead>
     * <tr>
     * <th><strong>Parameter</strong></th>
     * <th><strong>Type</strong></th>
     * <th><strong>Required</strong></th>
     * <th><strong>Description</strong></th>
     * </tr>
     * </thead>
     * <tbody><tr>
     * <td>Logs</td>
     * <td>List</td>
     * <td>Yes</td>
     * <td>The list of logs. For more information about each element, see the Log table.</td>
     * </tr>
     * <tr>
     * <td>Topic</td>
     * <td>String</td>
     * <td>No</td>
     * <td>The log topic. This is a custom field used to distinguish log data with different characteristics.</td>
     * </tr>
     * <tr>
     * <td>Source</td>
     * <td>String</td>
     * <td>No</td>
     * <td>The source of the log. For example, the IP address of the machine that generated the log.</td>
     * </tr>
     * <tr>
     * <td>LogTags</td>
     * <td>List</td>
     * <td>Yes</td>
     * <td>The list of log tags. For more information about each element, see LogTag.</td>
     * </tr>
     * </tbody></table>
     * </li>
     * </ul>
     * 
     * @param request the request parameters of PutLogs  PutLogsRequest
     * @return PutLogsResponse
     */
    CompletableFuture<PutLogsResponse> putLogs(PutLogsRequest request);

    /**
     * <b>description</b> :
     * <h3>Operation description</h3>
     * <ul>
     * <li>The Host in the request syntax consists of the project name and the Simple Log Service endpoint. You must specify the project in the Host. For more information about the format, see <a href="https://help.aliyun.com/document_detail/3181037.html">API request Host description</a>.</li>
     * <li>Create and obtain an AccessKey pair. For more information, see <a href="https://help.aliyun.com/document_detail/29009.html">AccessKey pairs</a>.
     *  The AccessKey pair of an Alibaba Cloud account has access permissions for all API operations, which poses high security risks. Create and use a Resource Access Management (RAM) user to call API operations or perform routine O&amp;M. The Resource Access Management (RAM) user must have permissions to manage Simple Log Service EPS resources. For more information, see <a href="https://help.aliyun.com/document_detail/47664.html">Create a RAM user and grant permissions to the RAM user</a>.</li>
     * <li>Identify the project name, region, and Logstore name for the logs you want to query. For more information, see <a href="https://help.aliyun.com/document_detail/48984.html">Manage projects</a> and <a href="https://help.aliyun.com/document_detail/48990.html">Manage Logstores</a>.</li>
     * <li>A project policy is an authorization policy provided by Simple Log Service. You can use a project policy to authorize other users to access specified Simple Log Service resources.<ul>
     * <li>Before configuring a project policy by using policy syntax, understand the categorization of Simple Log Service actions, resources, and conditions. For more information, see <a href="https://help.aliyun.com/document_detail/128139.html">Resource Access Management</a>.</li>
     * <li>When configuring a project policy, if you select an anonymous account (<em>) for the authorized user and do not specify a condition, the project policy takes effect for all users except the project owner. If you select an anonymous account (</em>) for the authorized user and specify a condition, the project policy takes effect for all users, including the project owner.</li>
     * <li>You can add multiple project policies, but the total size of all project policies cannot exceed 16 KB.</li>
     * </ul>
     * </li>
     * </ul>
     * 
     * @param request the request parameters of PutProjectPolicy  PutProjectPolicyRequest
     * @return PutProjectPolicyResponse
     */
    CompletableFuture<PutProjectPolicyResponse> putProjectPolicy(PutProjectPolicyRequest request);

    /**
     * @param request the request parameters of PutProjectTransferAcceleration  PutProjectTransferAccelerationRequest
     * @return PutProjectTransferAccelerationResponse
     */
    CompletableFuture<PutProjectTransferAccelerationResponse> putProjectTransferAcceleration(PutProjectTransferAccelerationRequest request);

    /**
     * <b>description</b> :
     * <h3>Operation description</h3>
     * <ul>
     * <li>Make sure that you have obtained the project name, region, and Logstore name for the logs. For more information, see <a href="https://help.aliyun.com/document_detail/48984.html">Manage a project</a> and <a href="https://help.aliyun.com/document_detail/48990.html">Manage a Logstore</a>.</li>
     * <li>This operation is applicable to scenarios where logs are collected from web pages or clients.</li>
     * <li>When you use Web Tracking to collect logs, a single request can write only one log entry. For more information, see <a href="https://help.aliyun.com/document_detail/31752.html">Use Web Tracking to collect logs</a>.</li>
     * <li>For scenarios with a large volume of logs, you can call the PutWebTracking operation to combine multiple log entries into a single request.</li>
     * <li>Before using the PutWebTracking operation to write logs, you must enable Web Tracking for the Logstore. For more information, see <a href="https://help.aliyun.com/document_detail/31752.html">Use Web Tracking to collect logs</a>.</li>
     * <li>This operation does not support writing log data for multiple topics at the same time.</li>
     * <li>Calling this operation enables anonymous write access to the Logstore over the Internet. Requests are not authenticated and do not require an AccessKey pair, which may result in dirty data.</li>
     * </ul>
     * 
     * @param request the request parameters of PutWebtracking  PutWebtrackingRequest
     * @return PutWebtrackingResponse
     */
    CompletableFuture<PutWebtrackingResponse> putWebtracking(PutWebtrackingRequest request);

    /**
     * @param request the request parameters of QueryContextModel  QueryContextModelRequest
     * @return QueryContextModelResponse
     */
    CompletableFuture<QueryContextModelResponse> queryContextModel(QueryContextModelRequest request);

    /**
     * @param request the request parameters of QuerySourceModel  QuerySourceModelRequest
     * @return QuerySourceModelResponse
     */
    CompletableFuture<QuerySourceModelResponse> querySourceModel(QuerySourceModelRequest request);

    /**
     * @param request the request parameters of RefreshToken  RefreshTokenRequest
     * @return RefreshTokenResponse
     */
    CompletableFuture<RefreshTokenResponse> refreshToken(RefreshTokenRequest request);

    /**
     * @param request the request parameters of RegenerateSourceModel  RegenerateSourceModelRequest
     * @return RegenerateSourceModelResponse
     */
    CompletableFuture<RegenerateSourceModelResponse> regenerateSourceModel(RegenerateSourceModelRequest request);

    /**
     * <b>description</b> :
     * <p>Host consists of a project name and a Simple Log Service endpoint. You must specify a project in Host.</p>
     * 
     * @param request the request parameters of RemoveConfigFromMachineGroup  RemoveConfigFromMachineGroupRequest
     * @return RemoveConfigFromMachineGroupResponse
     */
    CompletableFuture<RemoveConfigFromMachineGroupResponse> removeConfigFromMachineGroup(RemoveConfigFromMachineGroupRequest request);

    /**
     * <b>description</b> :
     * <h3>Usage notes</h3>
     * <ul>
     * <li>Host consists of a project name and a Simple Log Service endpoint. You must specify a project in Host.</li>
     * <li>Each shard has an MD5 hash range, and each range is a left-closed, right-open interval. The interval is in the <code>[BeginKey,EndKey)</code> format. A shard can be in the readwrite or readonly state. You can split a shard and merge shards. For more information, see <a href="https://help.aliyun.com/document_detail/28976.html">Shard</a>.</li>
     * </ul>
     * 
     * @param request the request parameters of SplitShard  SplitShardRequest
     * @return SplitShardResponse
     */
    CompletableFuture<SplitShardResponse> splitShard(SplitShardRequest request);

    /**
     * @param request the request parameters of StartAzureBlobIngestion  StartAzureBlobIngestionRequest
     * @return StartAzureBlobIngestionResponse
     */
    CompletableFuture<StartAzureBlobIngestionResponse> startAzureBlobIngestion(StartAzureBlobIngestionRequest request);

    /**
     * @param request the request parameters of StartETL  StartETLRequest
     * @return StartETLResponse
     */
    CompletableFuture<StartETLResponse> startETL(StartETLRequest request);

    /**
     * @param request the request parameters of StartElasticsearchIngestion  StartElasticsearchIngestionRequest
     * @return StartElasticsearchIngestionResponse
     */
    CompletableFuture<StartElasticsearchIngestionResponse> startElasticsearchIngestion(StartElasticsearchIngestionRequest request);

    /**
     * @param request the request parameters of StartGCSIngestion  StartGCSIngestionRequest
     * @return StartGCSIngestionResponse
     */
    CompletableFuture<StartGCSIngestionResponse> startGCSIngestion(StartGCSIngestionRequest request);

    /**
     * <b>description</b> :
     * <ul>
     * <li>The host consists of the project name and the Simple Log Service endpoint. You must specify the project in the host.</li>
     * <li>You have created and obtained an AccessKey pair. For more information, see <a href="https://help.aliyun.com/document_detail/29009.html">AccessKey pairs</a>.
     * The AccessKey pair of an Alibaba Cloud account has access permissions for all API operations, which poses high risks. Create and use a Resource Access Management (RAM) user to call API operations or perform routine O&amp;M. The Resource Access Management (RAM) user must have the permissions to manage Operation logs and the EPS resource of Simple Log Service. For more information, see <a href="https://help.aliyun.com/document_detail/47664.html">Create a Resource Access Management (RAM) user and authorization</a>.</li>
     * <li>You have identified the name and region of the project that contains the logs you want to query. For more information, see <a href="https://help.aliyun.com/document_detail/48984.html">Manage projects</a>.</li>
     * </ul>
     * 
     * @param request the request parameters of StartMaxComputeExport  StartMaxComputeExportRequest
     * @return StartMaxComputeExportResponse
     */
    CompletableFuture<StartMaxComputeExportResponse> startMaxComputeExport(StartMaxComputeExportRequest request);

    /**
     * @param request the request parameters of StartOSSExport  StartOSSExportRequest
     * @return StartOSSExportResponse
     */
    CompletableFuture<StartOSSExportResponse> startOSSExport(StartOSSExportRequest request);

    /**
     * @param request the request parameters of StartOSSHDFSExport  StartOSSHDFSExportRequest
     * @return StartOSSHDFSExportResponse
     */
    CompletableFuture<StartOSSHDFSExportResponse> startOSSHDFSExport(StartOSSHDFSExportRequest request);

    /**
     * @param request the request parameters of StartOSSIngestion  StartOSSIngestionRequest
     * @return StartOSSIngestionResponse
     */
    CompletableFuture<StartOSSIngestionResponse> startOSSIngestion(StartOSSIngestionRequest request);

    /**
     * @param request the request parameters of StopAzureBlobIngestion  StopAzureBlobIngestionRequest
     * @return StopAzureBlobIngestionResponse
     */
    CompletableFuture<StopAzureBlobIngestionResponse> stopAzureBlobIngestion(StopAzureBlobIngestionRequest request);

    /**
     * @param request the request parameters of StopETL  StopETLRequest
     * @return StopETLResponse
     */
    CompletableFuture<StopETLResponse> stopETL(StopETLRequest request);

    /**
     * @param request the request parameters of StopElasticsearchIngestion  StopElasticsearchIngestionRequest
     * @return StopElasticsearchIngestionResponse
     */
    CompletableFuture<StopElasticsearchIngestionResponse> stopElasticsearchIngestion(StopElasticsearchIngestionRequest request);

    void stopElasticsearchIngestionWithResponseIterable(StopElasticsearchIngestionRequest request);

    /**
     * @param request the request parameters of StopGCSIngestion  StopGCSIngestionRequest
     * @return StopGCSIngestionResponse
     */
    CompletableFuture<StopGCSIngestionResponse> stopGCSIngestion(StopGCSIngestionRequest request);

    /**
     * <b>description</b> :
     * <ul>
     * <li>The host consists of the project name and the Simple Log Service endpoint. You must specify the project in the host.</li>
     * <li>An AccessKey pair is created and obtained. For more information, see <a href="https://help.aliyun.com/document_detail/29009.html">AccessKey pairs</a>.
     * The AccessKey pair of an Alibaba Cloud account has the access permissions to all API operations, which poses high security risks. Create and use a Resource Access Management (RAM) user to call API operations or perform routine O&amp;M. The Resource Access Management (RAM) user must be granted authorization to operate Simple Log Service resources. For more information, see <a href="https://help.aliyun.com/document_detail/47664.html">Create a Resource Access Management (RAM) user and grant authorization</a>.</li>
     * <li>The name and region of the project to which the logs belong are identified. For more information about how to query, see <a href="https://help.aliyun.com/document_detail/48984.html">Manage Project</a>.</li>
     * </ul>
     * 
     * @param request the request parameters of StopMaxComputeExport  StopMaxComputeExportRequest
     * @return StopMaxComputeExportResponse
     */
    CompletableFuture<StopMaxComputeExportResponse> stopMaxComputeExport(StopMaxComputeExportRequest request);

    /**
     * @param request the request parameters of StopOSSExport  StopOSSExportRequest
     * @return StopOSSExportResponse
     */
    CompletableFuture<StopOSSExportResponse> stopOSSExport(StopOSSExportRequest request);

    /**
     * @param request the request parameters of StopOSSHDFSExport  StopOSSHDFSExportRequest
     * @return StopOSSHDFSExportResponse
     */
    CompletableFuture<StopOSSHDFSExportResponse> stopOSSHDFSExport(StopOSSHDFSExportRequest request);

    /**
     * @param request the request parameters of StopOSSIngestion  StopOSSIngestionRequest
     * @return StopOSSIngestionResponse
     */
    CompletableFuture<StopOSSIngestionResponse> stopOSSIngestion(StopOSSIngestionRequest request);

    /**
     * @param request the request parameters of SubmitAsyncSql  SubmitAsyncSqlRequest
     * @return SubmitAsyncSqlResponse
     */
    CompletableFuture<SubmitAsyncSqlResponse> submitAsyncSql(SubmitAsyncSqlRequest request);

    /**
     * <b>description</b> :
     * <h3>Usage notes</h3>
     * <ul>
     * <li>Host consists of a project name and a Simple Log Service endpoint. You must specify a project in Host.</li>
     * <li>An AccessKey pair is created and obtained. For more information, see <a href="https://help.aliyun.com/document_detail/29009.html">AccessKey pair</a>.
     * The AccessKey pair of an Alibaba Cloud account has permissions on all API operations. Using these credentials to perform operations in Simple Log Service is a high-risk operation. We recommend that you use a Resource Access Management (RAM) user to call API operations or perform routine O\&amp;M. To create a RAM user, log on to the RAM console. Make sure that the RAM user has the management permissions on Simple Log Service resources. For more information, see <a href="https://help.aliyun.com/document_detail/47664.html">Create a RAM user and authorize the RAM user to access Simple Log Service</a>.</li>
     * <li>The information that is required to query logs is obtained. The information includes the name of the project to which the logs belong and the region of the project. For more information, see <a href="https://help.aliyun.com/document_detail/48984.html">Manage a project</a></li>
     * <li>For more information, see <a href="https://help.aliyun.com/document_detail/29049.html">Authorization rules</a>. The following types of resources are supported: project, Logstore, dashboard, machine group, and Logtail configuration.</li>
     * </ul>
     * <h3>Authentication resources</h3>
     * <p>The following table describes the authorization information that is required for this operation. You can add the information to the Action element of a RAM policy statement to grant a RAM user or a RAM role the permissions to call this operation.</p>
     * <table>
     * <thead>
     * <tr>
     * <th align="left">Action</th>
     * <th align="left">Resource</th>
     * </tr>
     * </thead>
     * <tbody><tr>
     * <td align="left"><code>log:TagResources</code></td>
     * <td align="left">The resource format varies based on the resource type.-<code>acs:log:{#regionId}:{#accountId}:project/{#ProjectName}</code>-<code>acs:log:${regionName}:${accountId}:project/${projectName}/logstore/${logstoreName}</code>-<code>acs:log:${regionName}:${accountId}:project/${projectName}/dashboard/${dashboardName}</code>-<code>acs:log:${regionName}:${accountId}:project/${projectName}/machinegroup/${machineGroupName}</code>-<code>acs:log:${regionName}:${accountId}:project/${projectName}/logtailconfig/${logtailConfigName}</code></td>
     * </tr>
     * </tbody></table>
     * 
     * @param request the request parameters of TagResources  TagResourcesRequest
     * @return TagResourcesResponse
     */
    CompletableFuture<TagResourcesResponse> tagResources(TagResourcesRequest request);

    /**
     * <b>description</b> :
     * <h3>Operation description</h3>
     * <ul>
     * <li>The Host in the request syntax consists of the project name and the Simple Log Service endpoint. You must specify the project in the Host.</li>
     * <li>An AccessKey pair is created and obtained. For more information, see <a href="https://help.aliyun.com/document_detail/29009.html">AccessKey pairs</a>.
     * The AccessKey pair of an Alibaba Cloud account has access permissions to all API operations, which poses high risks. We strongly recommend that you create and use a Resource Access Management (RAM) user to call API operations or perform routine O&amp;M. The RAM user must have permissions to perform operations on Simple Log Service resources. For more information, see <a href="https://help.aliyun.com/document_detail/47664.html">Create a RAM user and grant permissions</a>.</li>
     * <li>The name and region of the project to which the logs you want to query belong are determined. For more information, see <a href="https://help.aliyun.com/document_detail/48984.html">Manage a project</a>.</li>
     * <li>For authentication rules, see <a href="https://help.aliyun.com/document_detail/29049.html">Authentication overview</a>. Supported resources include project, logstore, dashboard, machineGroup, and logtailConfig.</li>
     * </ul>
     * <h3>Authentication resources</h3>
     * <p>The following table lists the authorization information for this API operation. You can add this information to the Action element of a RAM access policy statement to grant a RAM user or RAM role the permissions to invoke this API operation.</p>
     * <table>
     * <thead>
     * <tr>
     * <th align="left">Action</th>
     * <th align="left">Resource format in authorization policies</th>
     * </tr>
     * </thead>
     * <tbody><tr>
     * <td align="left"><code>log:UntagResources</code></td>
     * <td align="left"></td>
     * </tr>
     * <tr>
     * <td align="left">Different resource types correspond to different formats.</td>
     * <td align="left"></td>
     * </tr>
     * <tr>
     * <td align="left">-<code>acs:log:{#regionId}:{#accountId}:project/{#ProjectName}</code></td>
     * <td align="left"></td>
     * </tr>
     * <tr>
     * <td align="left">-<code>acs:log:${regionName}:${accountId}:project/${projectName}/logstore/${logstoreName} </code></td>
     * <td align="left"></td>
     * </tr>
     * <tr>
     * <td align="left">-<code>acs:log:${regionName}:${accountId}:project/${projectName}/dashboard/${dashboardName}</code></td>
     * <td align="left"></td>
     * </tr>
     * <tr>
     * <td align="left">-<code>acs:log:${regionName}:${accountId}:project/${projectName}/machinegroup/${machineGroupName}</code></td>
     * <td align="left"></td>
     * </tr>
     * <tr>
     * <td align="left">-<code>acs:log:${regionName}:${accountId}:project/${projectName}/logtailconfig/${logtailConfigName}</code></td>
     * <td align="left"></td>
     * </tr>
     * </tbody></table>
     * 
     * @param request the request parameters of UntagResources  UntagResourcesRequest
     * @return UntagResourcesResponse
     */
    CompletableFuture<UntagResourcesResponse> untagResources(UntagResourcesRequest request);

    /**
     * @param request the request parameters of UpdateAgentInstanceConfig  UpdateAgentInstanceConfigRequest
     * @return UpdateAgentInstanceConfigResponse
     */
    CompletableFuture<UpdateAgentInstanceConfigResponse> updateAgentInstanceConfig(UpdateAgentInstanceConfigRequest request);

    /**
     * @param request the request parameters of UpdateAlert  UpdateAlertRequest
     * @return UpdateAlertResponse
     */
    CompletableFuture<UpdateAlertResponse> updateAlert(UpdateAlertRequest request);

    /**
     * <b>description</b> :
     * <p>The endpoint for this API operation can only be China (Shanghai) or Singapore.</p>
     * 
     * @param request the request parameters of UpdateAnnotationDataSet  UpdateAnnotationDataSetRequest
     * @return UpdateAnnotationDataSetResponse
     */
    CompletableFuture<UpdateAnnotationDataSetResponse> updateAnnotationDataSet(UpdateAnnotationDataSetRequest request);

    /**
     * <b>description</b> :
     * <p>The endpoint for this API operation can only be China East 2 (Shanghai) or Singapore.</p>
     * 
     * @param request the request parameters of UpdateAnnotationLabel  UpdateAnnotationLabelRequest
     * @return UpdateAnnotationLabelResponse
     */
    CompletableFuture<UpdateAnnotationLabelResponse> updateAnnotationLabel(UpdateAnnotationLabelRequest request);

    /**
     * <b>description</b> :
     * <h2>Request notes</h2>
     * <ul>
     * <li><code>apiKeyName</code> cannot be modified.</li>
     * <li><code>allowedStores</code> cannot be empty.</li>
     * <li>The update takes effect immediately.</li>
     * <li>You can update the resources even if the API key is in the Disabled state.</li>
     * <li>This API operation is not used to rotate the plaintext of an API key.</li>
     * </ul>
     * 
     * @param request the request parameters of UpdateApiKey  UpdateApiKeyRequest
     * @return UpdateApiKeyResponse
     */
    CompletableFuture<UpdateApiKeyResponse> updateApiKey(UpdateApiKeyRequest request);

    /**
     * @param request the request parameters of UpdateAzureBlobIngestion  UpdateAzureBlobIngestionRequest
     * @return UpdateAzureBlobIngestionResponse
     */
    CompletableFuture<UpdateAzureBlobIngestionResponse> updateAzureBlobIngestion(UpdateAzureBlobIngestionRequest request);

    /**
     * <b>description</b> :
     * <h3><a href="#"></a>Usage notes</h3>
     * <ul>
     * <li>Host consists of a project name and a Simple Log Service endpoint. You must specify a project in Host.</li>
     * <li>After you update a Logtail configuration that is applied to a machine group, the new configuration immediately takes effect.</li>
     * <li>An AccessKey pair is created and obtained. For more information, see <a href="https://help.aliyun.com/document_detail/29009.html">AccessKey pair</a>.
     * The AccessKey pair of an Alibaba Cloud account has permissions on all API operations. Using these credentials to perform operations in Simple Log Service is a high-risk operation. We recommend that you use a RAM user to call API operations or perform routine O\&amp;M. To create a RAM user, log on to the RAM console. Make sure that the RAM user has the management permissions on Simple Log Service resources. For more information, see <a href="https://help.aliyun.com/document_detail/47664.html">Create a RAM user and authorize the RAM user to access Simple Log Service</a>.</li>
     * <li>The information that is required to query logs is obtained. The information includes the name of the project to which the logs belong and the region of the project. For more information, see <a href="https://help.aliyun.com/document_detail/48984.html">Manage a project</a>.</li>
     * <li>The Logtail configuration is planned out. For more information, see <a href="https://help.aliyun.com/document_detail/29058.html">Logtail configurations</a>.</li>
     * </ul>
     * 
     * @param request the request parameters of UpdateConfig  UpdateConfigRequest
     * @return UpdateConfigResponse
     */
    CompletableFuture<UpdateConfigResponse> updateConfig(UpdateConfigRequest request);

    /**
     * <b>description</b> :
     * <h3>Usage notes</h3>
     * <ul>
     * <li>Host consists of a project name and a Simple Log Service endpoint. You must specify a project in Host.</li>
     * <li>An AccessKey pair is created and obtained. For more information, see <a href="https://help.aliyun.com/document_detail/29009.html">AccessKey pair</a>.
     * The AccessKey pair of an Alibaba Cloud account has permissions on all API operations. Using these credentials to perform operations in Simple Log Service is a high-risk operation. We recommend that you use a Resource Access Management (RAM) user to call API operations or perform routine O\&amp;M. To create a RAM user, log on to the RAM console. Make sure that the RAM user has the management permissions on Simple Log Service resources. For more information, see <a href="https://help.aliyun.com/document_detail/47664.html">Create a RAM user and authorize the RAM user to access Simple Log Service</a>.</li>
     * <li>The information that is required to query logs is obtained. The information includes the name of the project to which the logs belong, the region of the project, and the name of the Logstore to which the logs belong. For more information, see <a href="https://help.aliyun.com/document_detail/48984.html">Manage a project</a> and <a href="https://help.aliyun.com/document_detail/48990.html">Manage a Logstore</a>.</li>
     * </ul>
     * <h3>Authentication resources</h3>
     * <p>The following table describes the authorization information that is required for this operation. You can add the information to the Action element of a RAM policy statement to grant a RAM user or a RAM role the permissions to call this operation.</p>
     * <table>
     * <thead>
     * <tr>
     * <th align="left">Action</th>
     * <th align="left">Resource</th>
     * </tr>
     * </thead>
     * <tbody><tr>
     * <td align="left"><code>log:UpdateConsumerGroup</code></td>
     * <td align="left"><code>acs:log:{#regionId}:{#accountId}:project/{#ProjectName}/logstore/{#logstoreName}/consumergroup/{#ConsumerGroup}</code></td>
     * </tr>
     * </tbody></table>
     * 
     * @param request the request parameters of UpdateConsumerGroup  UpdateConsumerGroupRequest
     * @return UpdateConsumerGroupResponse
     */
    CompletableFuture<UpdateConsumerGroupResponse> updateConsumerGroup(UpdateConsumerGroupRequest request);

    /**
     * @param request the request parameters of UpdateContextModel  UpdateContextModelRequest
     * @return UpdateContextModelResponse
     */
    CompletableFuture<UpdateContextModelResponse> updateContextModel(UpdateContextModelRequest request);

    /**
     * <b>description</b> :
     * <h3>Operation description</h3>
     * <p>The host consists of the project name and the Simple Log Service endpoint. You must specify the project in the host.</p>
     * 
     * @param request the request parameters of UpdateDashboard  UpdateDashboardRequest
     * @return UpdateDashboardResponse
     */
    CompletableFuture<UpdateDashboardResponse> updateDashboard(UpdateDashboardRequest request);

    /**
     * <b>description</b> :
     * <h2>Full replacement, not partial update</h2>
     * <ul>
     * <li>Optional fields omitted in the request body are reset to empty values instead of retaining their original values. For example, if you only want to modify the description, you must still submit the original values of displayName and systemPrompt. Otherwise, they will be cleared.</li>
     * <li>Call GetDataAgent to retrieve the current configuration, modify it, and then submit the full replacement.</li>
     * </ul>
     * <h2>Required fields</h2>
     * <ul>
     * <li>contextModels and roleArn are required. If they are missing, a 400 error is returned. contextModels must be associated with at least one context model.</li>
     * </ul>
     * <h2>Unmodifiable name</h2>
     * <ul>
     * <li>The name in the path is only used to locate the resource and cannot be modified. To change the name, delete the DataAgent and create a new one.</li>
     * </ul>
     * <h2>PassRole permission</h2>
     * <ul>
     * <li>When you call this operation as a RAM user or by assuming a role, the caller must have the ram:PassRole permission on the role specified by roleArn. Otherwise, a 401 error is returned.</li>
     * </ul>
     * 
     * @param request the request parameters of UpdateDataAgent  UpdateDataAgentRequest
     * @return UpdateDataAgentResponse
     */
    CompletableFuture<UpdateDataAgentResponse> updateDataAgent(UpdateDataAgentRequest request);

    /**
     * @param request the request parameters of UpdateETL  UpdateETLRequest
     * @return UpdateETLResponse
     */
    CompletableFuture<UpdateETLResponse> updateETL(UpdateETLRequest request);

    /**
     * @param request the request parameters of UpdateElasticsearchIngestion  UpdateElasticsearchIngestionRequest
     * @return UpdateElasticsearchIngestionResponse
     */
    CompletableFuture<UpdateElasticsearchIngestionResponse> updateElasticsearchIngestion(UpdateElasticsearchIngestionRequest request);

    /**
     * @param request the request parameters of UpdateGCSIngestion  UpdateGCSIngestionRequest
     * @return UpdateGCSIngestionResponse
     */
    CompletableFuture<UpdateGCSIngestionResponse> updateGCSIngestion(UpdateGCSIngestionRequest request);

    /**
     * <b>description</b> :
     * <h3>Operation description</h3>
     * <p>The Host consists of the project name and the Simple Log Service endpoint. You must specify the project in the Host.</p>
     * 
     * @param request the request parameters of UpdateIndex  UpdateIndexRequest
     * @return UpdateIndexResponse
     */
    CompletableFuture<UpdateIndexResponse> updateIndex(UpdateIndexRequest request);

    /**
     * <b>description</b> :
     * <h3>Operation description</h3>
     * <ul>
     * <li>Before updating a Logstore, call the GetLogStore operation to obtain the current Logstore configuration. Modify the configuration as needed and pass it as parameters to the UpdateLogStore operation.</li>
     * <li>The Host in the request syntax consists of the project name and the Simple Log Service endpoint. Specify the project in the Host.</li>
     * <li>An AccessKey pair has been created and obtained. For more information, see <a href="https://help.aliyun.com/document_detail/29009.html">AccessKey pair</a>.
     *  An Alibaba Cloud account AccessKey pair has access permissions on all API operations. This poses a high security risk. We recommend that you create and use a Resource Access Management (RAM) user to call API operations or perform routine O&amp;M. The RAM user must have the required permissions on Simple Log Service EPS resources. For more information, see <a href="https://help.aliyun.com/document_detail/47664.html">Create a RAM user and authorization</a>.</li>
     * <li>You have determined the project name, region, and Logstore name for the logs you want to query. For more information, see <a href="https://help.aliyun.com/document_detail/48984.html">Manage a project</a> and <a href="https://help.aliyun.com/document_detail/48990.html">Manage a Logstore</a>.
     * Operation logs are generated when you call this operation.</li>
     * </ul>
     * <h3>Authentication resources</h3>
     * <p>The following table lists the authorization information for this API operation. You can add the information to the Action element in a RAM access policy statement to grant a Resource Access Management (RAM) user or RAM role the permissions to invoke this API operation.</p>
     * <table>
     * <thead>
     * <tr>
     * <th align="left">Action</th>
     * <th align="left">Resource</th>
     * </tr>
     * </thead>
     * <tbody><tr>
     * <td align="left"><code>log:UpdateLogStore</code></td>
     * <td align="left"><code>acs:log:{#regionId}:{#accountId}:project/{#ProjectName}/logstore/{#LogstoreName}</code></td>
     * </tr>
     * </tbody></table>
     * 
     * @param request the request parameters of UpdateLogStore  UpdateLogStoreRequest
     * @return UpdateLogStoreResponse
     */
    CompletableFuture<UpdateLogStoreResponse> updateLogStore(UpdateLogStoreRequest request);

    /**
     * <b>description</b> :
     * <h2>Limits</h2>
     * <p>After you select an encryption mechanism for data encryption for the first time, you cannot secret key encryption mechanism. You also cannot secret key encryption algorithm or encryption type. You can only enable or disable the encryption feature by using the enable parameter.
     * For example, if you select the service key provided by Simple Log Service as the encryption mechanism for the first time, you cannot change it to Bring Your Own Key (BYOK) later.</p>
     * <h2>Create an encryption configuration.</h2>
     * <h3>Encrypt data by using the service key provided by Simple Log Service</h3>
     * <p>No additional operations are required. Simple Log Service manages encryption and keys.
     * When you create an encryption configuration, you must specify the enable and encryptType parameters.</p>
     * <h3>Encrypt data by using Bring Your Own Key (BYOK)</h3>
     * <p>You must create a KMS master key first. Simple Log Service uses the key provided by the user to encrypt logs.
     * When you create an encryption configuration, you must specify the enable, encryptType, and userCmkInfo parameters.</p>
     * <h2>Enable or disable log encryption</h2>
     * <p>After you create an encryption configuration for the first time, you cannot change the encryption mechanism. However, you can enable or disable log encryption by using the enable parameter.</p>
     * 
     * @param request the request parameters of UpdateLogStoreEncryption  UpdateLogStoreEncryptionRequest
     * @return UpdateLogStoreEncryptionResponse
     */
    CompletableFuture<UpdateLogStoreEncryptionResponse> updateLogStoreEncryption(UpdateLogStoreEncryptionRequest request);

    /**
     * @param request the request parameters of UpdateLogStoreMeteringMode  UpdateLogStoreMeteringModeRequest
     * @return UpdateLogStoreMeteringModeResponse
     */
    CompletableFuture<UpdateLogStoreMeteringModeResponse> updateLogStoreMeteringMode(UpdateLogStoreMeteringModeRequest request);

    /**
     * @param request the request parameters of UpdateLogStoreProcessor  UpdateLogStoreProcessorRequest
     * @return UpdateLogStoreProcessorResponse
     */
    CompletableFuture<UpdateLogStoreProcessorResponse> updateLogStoreProcessor(UpdateLogStoreProcessorRequest request);

    /**
     * <b>description</b> :
     * <p>The host consists of the project name and the Simple Log Service endpoint. You must specify the project in the host.</p>
     * 
     * @param request the request parameters of UpdateLogging  UpdateLoggingRequest
     * @return UpdateLoggingResponse
     */
    CompletableFuture<UpdateLoggingResponse> updateLogging(UpdateLoggingRequest request);

    /**
     * <b>description</b> :
     * <p>The Host consists of the Project name and the Log Service endpoint. You need to specify the Project in the Host.</p>
     * 
     * @param request the request parameters of UpdateLogs  UpdateLogsRequest
     * @return UpdateLogsResponse
     */
    CompletableFuture<UpdateLogsResponse> updateLogs(UpdateLogsRequest request);

    /**
     * @param request the request parameters of UpdateLogtailPipelineConfig  UpdateLogtailPipelineConfigRequest
     * @return UpdateLogtailPipelineConfigResponse
     */
    CompletableFuture<UpdateLogtailPipelineConfigResponse> updateLogtailPipelineConfig(UpdateLogtailPipelineConfigRequest request);

    /**
     * <b>description</b> :
     * <h3>Operation description</h3>
     * <ul>
     * <li>The host consists of the project name and the Simple Log Service endpoint. You must specify the project name in the host.</li>
     * <li>An AccessKey pair is created and obtained. For more information, see <a href="https://help.aliyun.com/document_detail/29009.html">AccessKey pair</a>.
     * The AccessKey pair of an Alibaba Cloud account has access permissions for all API operations, which poses high security risks. Create and use a RAM user for API access or routine O&amp;M. The RAM user must have permissions to manage Simple Log Service EPS resources. For more information, see <a href="https://help.aliyun.com/document_detail/47664.html">Create a RAM user and grant permissions</a>.</li>
     * <li>Identify the name and region of the project to which the logs you want to query belong. For more information, see <a href="https://help.aliyun.com/document_detail/48984.html">Manage a project</a>.</li>
     * </ul>
     * <h3>Authentication resources</h3>
     * <p>The following table lists the authorization information for this API operation. You can add this information to the Action element of a RAM access policy statement to grant RAM users or RAM roles the permissions to call this API operation.</p>
     * <table>
     * <thead>
     * <tr>
     * <th align="left">Action</th>
     * <th align="left">Resource</th>
     * </tr>
     * </thead>
     * <tbody><tr>
     * <td align="left"><code>log:UpdateMachineGroup</code></td>
     * <td align="left"><code>acs:log:{#regionId}:{#accountId}:project/{#ProjectName}/machinegroup/{#MachineGroupName}</code></td>
     * </tr>
     * </tbody></table>
     * 
     * @param request the request parameters of UpdateMachineGroup  UpdateMachineGroupRequest
     * @return UpdateMachineGroupResponse
     */
    CompletableFuture<UpdateMachineGroupResponse> updateMachineGroup(UpdateMachineGroupRequest request);

    /**
     * <b>description</b> :
     * <p>In the request syntax, the Host consists of the project name and the Simple Log Service endpoint. You must specify the project in the Host.</p>
     * 
     * @param request the request parameters of UpdateMachineGroupMachine  UpdateMachineGroupMachineRequest
     * @return UpdateMachineGroupMachineResponse
     */
    CompletableFuture<UpdateMachineGroupMachineResponse> updateMachineGroupMachine(UpdateMachineGroupMachineRequest request);

    /**
     * @param request the request parameters of UpdateMaterializedView  UpdateMaterializedViewRequest
     * @return UpdateMaterializedViewResponse
     */
    CompletableFuture<UpdateMaterializedViewResponse> updateMaterializedView(UpdateMaterializedViewRequest request);

    /**
     * <b>description</b> :
     * <ul>
     * <li>The host consists of the project name and the Simple Log Service endpoint. You must specify the project in the host.</li>
     * <li>An AccessKey pair is created and obtained. For more information, see <a href="https://help.aliyun.com/document_detail/29009.html">AccessKey pairs</a>.
     * The AccessKey pair of an Alibaba Cloud account has access permissions to all API operations. Using the AccessKey pair to perform operations is highly risky. Create and use a Resource Access Management (RAM) user to call API operations or perform routine O&amp;M. The RAM user must have permissions for Operation logs and EPS resources. For more information, see <a href="https://help.aliyun.com/document_detail/47664.html">Create a RAM user and grant authorization</a>.</li>
     * <li>The name and region of the project to which the logs you want to query belong are determined. For more information, see <a href="https://help.aliyun.com/document_detail/48984.html">Manage a project</a>.</li>
     * </ul>
     * 
     * @param request the request parameters of UpdateMaxComputeExport  UpdateMaxComputeExportRequest
     * @return UpdateMaxComputeExportResponse
     */
    CompletableFuture<UpdateMaxComputeExportResponse> updateMaxComputeExport(UpdateMaxComputeExportRequest request);

    /**
     * <b>description</b> :
     * <p>A <a href="https://help.aliyun.com/document_detail/171723.html">Metricstore</a> is used to store <a href="https://help.aliyun.com/document_detail/174965.html">time series data</a>.</p>
     * <ul>
     * <li>You must specify an existing Metricstore for this operation.</li>
     * <li>The Host in the request syntax consists of the project name and the Simple Log Service endpoint. You must specify the project in the Host.</li>
     * <li>An AccessKey pair is created and obtained. For more information, see <a href="https://help.aliyun.com/document_detail/29009.html">AccessKey pairs</a>.
     * The AccessKey pair of an Alibaba Cloud account has access permissions to all API operations, which poses high security risks. Create and use a Resource Access Management (RAM) user to call API operations or perform routine O&amp;M. The Resource Access Management (RAM) user must be granted authorization and access permissions for Operation logs and the Simple Log Service EPS resource. For more information, see <a href="https://help.aliyun.com/document_detail/47664.html">Create a Resource Access Management (RAM) user and grant authorization</a>.</li>
     * <li>The name and region of the project to which the logs belong are identified. For more information about how to query the information, see <a href="https://help.aliyun.com/document_detail/48984.html">Manage a project</a>.</li>
     * <li>You can create up to 200 Logstores or Metricstores in a project.</li>
     * <li>Time series data is deleted after the specified data retention period expires.</li>
     * </ul>
     * 
     * @param request the request parameters of UpdateMetricStore  UpdateMetricStoreRequest
     * @return UpdateMetricStoreResponse
     */
    CompletableFuture<UpdateMetricStoreResponse> updateMetricStore(UpdateMetricStoreRequest request);

    /**
     * <b>description</b> :
     * <p>A Metricstore supports two billing methods: <a href="https://help.aliyun.com/document_detail/48220.html">pay-by-feature</a> and <a href="https://help.aliyun.com/document_detail/2365756.html">pay-by-ingested-data</a> (billing based on data volume).</p>
     * <ul>
     * <li>This operation requires you to specify an existing Metricstore.</li>
     * <li>The Host in the request syntax consists of the project name and the Simple Log Service endpoint. You must specify the project in the Host.</li>
     * <li>You have created and obtained an AccessKey pair. For more information, see <a href="https://help.aliyun.com/document_detail/29009.html">AccessKey pairs</a>.
     * The AccessKey pair of an Alibaba Cloud account has access to all API operations, which poses high security risks. We strongly recommend that you create and use a RAM user to call API operations or perform routine O&amp;M. The RAM user must be granted the permissions to manage Simple Log Service resources. For more information, see <a href="https://help.aliyun.com/document_detail/47664.html">Create a RAM user and grant permissions</a>.</li>
     * <li>You have identified the name and region of the project to which the logs you want to query belong. For more information, see <a href="https://help.aliyun.com/document_detail/48984.html">Manage a project</a>.</li>
     * </ul>
     * 
     * @param request the request parameters of UpdateMetricStoreMeteringMode  UpdateMetricStoreMeteringModeRequest
     * @return UpdateMetricStoreMeteringModeResponse
     */
    CompletableFuture<UpdateMetricStoreMeteringModeResponse> updateMetricStoreMeteringMode(UpdateMetricStoreMeteringModeRequest request);

    /**
     * @param request the request parameters of UpdateMetricStoreProcessor  UpdateMetricStoreProcessorRequest
     * @return UpdateMetricStoreProcessorResponse
     */
    CompletableFuture<UpdateMetricStoreProcessorResponse> updateMetricStoreProcessor(UpdateMetricStoreProcessorRequest request);

    /**
     * @param request the request parameters of UpdateOSSExport  UpdateOSSExportRequest
     * @return UpdateOSSExportResponse
     */
    CompletableFuture<UpdateOSSExportResponse> updateOSSExport(UpdateOSSExportRequest request);

    /**
     * @param request the request parameters of UpdateOSSHDFSExport  UpdateOSSHDFSExportRequest
     * @return UpdateOSSHDFSExportResponse
     */
    CompletableFuture<UpdateOSSHDFSExportResponse> updateOSSHDFSExport(UpdateOSSHDFSExportRequest request);

    /**
     * @param request the request parameters of UpdateOSSIngestion  UpdateOSSIngestionRequest
     * @return UpdateOSSIngestionResponse
     */
    CompletableFuture<UpdateOSSIngestionResponse> updateOSSIngestion(UpdateOSSIngestionRequest request);

    /**
     * <b>description</b> :
     * <h3>Usage notes</h3>
     * <ul>
     * <li>The Host parameter consists of a project name and a Simple Log Service endpoint. You must specify a project in the Host parameter.</li>
     * <li>Make sure that you have an AccessKey pair. For more information, see <a href="https://help.aliyun.com/document_detail/29009.html">AccessKey pair</a>.
     * An AccessKey pair for an Alibaba Cloud account has permissions on all API operations, which poses a high security risk. For security, we recommend that you create and use a Resource Access Management (RAM) user to make API calls or perform routine O\&amp;M. The RAM user must have permissions to operate on Simple Log Service resources. For more information, see <a href="https://help.aliyun.com/document_detail/47664.html">Create a RAM user and grant permissions</a>.</li>
     * </ul>
     * <h3>Authorization resources</h3>
     * <p>The following table describes the authorization information for this operation. Add this information to the Action element of a RAM policy statement to grant a RAM user or RAM role the permissions to call this operation.</p>
     * <table>
     * <thead>
     * <tr>
     * <th>Action</th>
     * <th>Resource</th>
     * </tr>
     * </thead>
     * <tbody><tr>
     * <td><code>log:UpdateProject</code></td>
     * <td><code>acs:log:{#regionId}:{#accountId}:project/{#ProjectName}</code></td>
     * </tr>
     * </tbody></table>
     * 
     * @param request the request parameters of UpdateProject  UpdateProjectRequest
     * @return UpdateProjectResponse
     */
    CompletableFuture<UpdateProjectResponse> updateProject(UpdateProjectRequest request);

    /**
     * @param request the request parameters of UpdateResourceRecord  UpdateResourceRecordRequest
     * @return UpdateResourceRecordResponse
     */
    CompletableFuture<UpdateResourceRecordResponse> updateResourceRecord(UpdateResourceRecordRequest request);

    /**
     * <b>description</b> :
     * <h3>Usage notes</h3>
     * <ul>
     * <li>Host consists of a project name and a Simple Log Service endpoint. You must specify a project in Host.</li>
     * <li>An AccessKey pair is created and obtained. For more information, see <a href="https://help.aliyun.com/document_detail/29009.html">AccessKey pair</a>.
     * The AccessKey pair of an Alibaba Cloud account has permissions on all API operations. Using these credentials to perform operations in Simple Log Service is a high-risk operation. We recommend that you use a Resource Access Management (RAM) user to call API operations or perform routine O\&amp;M. To create a RAM user, log on to the RAM console. Make sure that the RAM user has the management permissions on Simple Log Service resources. For more information, see <a href="https://help.aliyun.com/document_detail/47664.html">Create a RAM user and authorize the RAM user to access Simple Log Service</a>.</li>
     * <li>The information that is required to query logs is obtained. The information includes the name of the project to which the logs belong, the region of the project, and the name of the Logstore to which the logs belong. For more information, see <a href="https://help.aliyun.com/document_detail/48984.html">Manage a project</a> and <a href="https://help.aliyun.com/document_detail/48990.html">Manage a Logstore</a>.</li>
     * <li>Limits are imposed when you use Simple Log Service to query logs. We recommend that you specify query statements and query time ranges based on the limits. For more information, see <a href="https://help.aliyun.com/document_detail/43772.html">Log search overview</a> and <a href="https://help.aliyun.com/document_detail/53608.html">Log analysis overview</a>.</li>
     * </ul>
     * <h3>Authentication resources</h3>
     * <p>The following table describes the authorization information that is required for this operation. You can add the information to the Action element of a RAM policy statement to grant a RAM user or a RAM role the permissions to call this operation.</p>
     * <table>
     * <thead>
     * <tr>
     * <th align="left">Action</th>
     * <th align="left">Resource</th>
     * </tr>
     * </thead>
     * <tbody><tr>
     * <td align="left"><code>log:UpdateSavedSearch</code></td>
     * <td align="left"><code>acs:log:{#regionId}:{#accountId}:project/{#ProjectName}/savedsearch/{#SavedSearchName}</code></td>
     * </tr>
     * </tbody></table>
     * 
     * @param request the request parameters of UpdateSavedSearch  UpdateSavedSearchRequest
     * @return UpdateSavedSearchResponse
     */
    CompletableFuture<UpdateSavedSearchResponse> updateSavedSearch(UpdateSavedSearchRequest request);

    /**
     * @param request the request parameters of UpdateScheduledSQL  UpdateScheduledSQLRequest
     * @return UpdateScheduledSQLResponse
     */
    CompletableFuture<UpdateScheduledSQLResponse> updateScheduledSQL(UpdateScheduledSQLRequest request);

    /**
     * <b>description</b> :
     * <p><em>Before you call this operation, make sure that you understand the billing methods and <a href="https://help.aliyun.com/document_detail/223777.html">pricing</a> for Dedicated SQL.</em>*</p>
     * 
     * @param request the request parameters of UpdateSqlInstance  UpdateSqlInstanceRequest
     * @return UpdateSqlInstanceResponse
     */
    CompletableFuture<UpdateSqlInstanceResponse> updateSqlInstance(UpdateSqlInstanceRequest request);

    /**
     * @param request the request parameters of UpdateStoreView  UpdateStoreViewRequest
     * @return UpdateStoreViewResponse
     */
    CompletableFuture<UpdateStoreViewResponse> updateStoreView(UpdateStoreViewRequest request);

    /**
     * <b>description</b> :
     * <p>You can use this operation to modify the title, status, and custom attributes of a thread. The Simple Log Service project and workspace (variables) associated with the thread during creation cannot be modified by using this operation. The message content in the thread cannot be modified here. To query historical messages, call GetThreadData. To delete a thread, call DeleteThread.</p>
     * 
     * @param request the request parameters of UpdateThread  UpdateThreadRequest
     * @return UpdateThreadResponse
     */
    CompletableFuture<UpdateThreadResponse> updateThread(UpdateThreadRequest request);

    /**
     * <b>description</b> :
     * <p>The endpoint for this API operation can only be China East 2 (Shanghai), Singapore, or Heyuan Dedicated Cloud for Automotive Compliance (cn-heyuan-acdr-1).</p>
     * 
     * @param request the request parameters of UpsertCollectionPolicy  UpsertCollectionPolicyRequest
     * @return UpsertCollectionPolicyResponse
     */
    CompletableFuture<UpsertCollectionPolicyResponse> upsertCollectionPolicy(UpsertCollectionPolicyRequest request);

    /**
     * @param request the request parameters of UpsertContextModel  UpsertContextModelRequest
     * @return UpsertContextModelResponse
     */
    CompletableFuture<UpsertContextModelResponse> upsertContextModel(UpsertContextModelRequest request);

    /**
     * @param request the request parameters of UpsertResourceRecord  UpsertResourceRecordRequest
     * @return UpsertResourceRecordResponse
     */
    CompletableFuture<UpsertResourceRecordResponse> upsertResourceRecord(UpsertResourceRecordRequest request);

    /**
     * @param request the request parameters of UpsertSourceModel  UpsertSourceModelRequest
     * @return UpsertSourceModelResponse
     */
    CompletableFuture<UpsertSourceModelResponse> upsertSourceModel(UpsertSourceModelRequest request);

}
