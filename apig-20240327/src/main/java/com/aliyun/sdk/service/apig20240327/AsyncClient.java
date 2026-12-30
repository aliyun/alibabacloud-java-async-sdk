// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.apig20240327;

import com.aliyun.core.utils.SdkAutoCloseable;
import com.aliyun.sdk.service.apig20240327.models.*;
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
     * <p>This operation adds a quota rule based on consumers or consumer groups for an AI gateway. Note that this operation takes effect only for AI gateways of a version later than 2.1.21.</p>
     * <blockquote>
     * <p> Recommended call logic:</p>
     * <ul>
     * <li><ol>
     * <li>Perform a dry run to check for rule conflicts.</li>
     * </ol>
     * </li>
     * <li><ul>
     * <li>Set dryRun=true.</li>
     * </ul>
     * </li>
     * <li><ul>
     * <li>The response returns a conflict preview containing a conflictHash.</li>
     * </ul>
     * </li>
     * <li><ol start="2">
     * <li>Formally submit the request after confirmation.</li>
     * </ol>
     * </li>
     * <li><ul>
     * <li>If no conflicts exist: Set dryRun=false and overwrite=false.</li>
     * </ul>
     * </li>
     * <li><ul>
     * <li>If conflicts exist and you confirm to overwrite: Set dryRun=false, overwrite=true, and conflictHash=<the value returned in the previous step>.</li>
     * </ul>
     * </li>
     * </ul>
     * </blockquote>
     * 
     * @param request the request parameters of AddGatewayQuotaRule  AddGatewayQuotaRuleRequest
     * @return AddGatewayQuotaRuleResponse
     */
    CompletableFuture<AddGatewayQuotaRuleResponse> addGatewayQuotaRule(AddGatewayQuotaRuleRequest request);

    /**
     * @param request the request parameters of AddGatewaySecurityGroupRule  AddGatewaySecurityGroupRuleRequest
     * @return AddGatewaySecurityGroupRuleResponse
     */
    CompletableFuture<AddGatewaySecurityGroupRuleResponse> addGatewaySecurityGroupRule(AddGatewaySecurityGroupRuleRequest request);

    /**
     * @param request the request parameters of AuthorizeConsumerModelCardGrants  AuthorizeConsumerModelCardGrantsRequest
     * @return AuthorizeConsumerModelCardGrantsResponse
     */
    CompletableFuture<AuthorizeConsumerModelCardGrantsResponse> authorizeConsumerModelCardGrants(AuthorizeConsumerModelCardGrantsRequest request);

    /**
     * @param request the request parameters of BatchAddConsumerGroupConsumers  BatchAddConsumerGroupConsumersRequest
     * @return BatchAddConsumerGroupConsumersResponse
     */
    CompletableFuture<BatchAddConsumerGroupConsumersResponse> batchAddConsumerGroupConsumers(BatchAddConsumerGroupConsumersRequest request);

    /**
     * @param request the request parameters of BatchDeleteConsumerAuthorizationRule  BatchDeleteConsumerAuthorizationRuleRequest
     * @return BatchDeleteConsumerAuthorizationRuleResponse
     */
    CompletableFuture<BatchDeleteConsumerAuthorizationRuleResponse> batchDeleteConsumerAuthorizationRule(BatchDeleteConsumerAuthorizationRuleRequest request);

    /**
     * <b>description</b> :
     * <p>Built-in routes cannot be deleted. Non-built-in routes can be deleted only when they are unpublished (<code>NotDeployed</code>), failed to publish (<code>DeployFailed</code>), or failed to go offline (<code>UndeployFailed</code>). Published routes must be taken offline first. If a route is being published or taken offline, you must wait until the operation completes. If clearing the route configuration fails, the route is retained. The failure of a single deletion does not affect other routes in the same batch, and deleted routes are not rolled back.</p>
     * 
     * @param request the request parameters of BatchDeleteHttpApiRoutes  BatchDeleteHttpApiRoutesRequest
     * @return BatchDeleteHttpApiRoutesResponse
     */
    CompletableFuture<BatchDeleteHttpApiRoutesResponse> batchDeleteHttpApiRoutes(BatchDeleteHttpApiRoutesRequest request);

    /**
     * <b>description</b> :
     * <p>Batch requests are processed individually after passing route ownership validation. If the publishing of some routes fails, other successfully published routes remain valid.</p>
     * 
     * @param request the request parameters of BatchDeployHttpApiRoutes  BatchDeployHttpApiRoutesRequest
     * @return BatchDeployHttpApiRoutesResponse
     */
    CompletableFuture<BatchDeployHttpApiRoutesResponse> batchDeployHttpApiRoutes(BatchDeployHttpApiRoutesRequest request);

    /**
     * @param request the request parameters of BatchExportHttpApis  BatchExportHttpApisRequest
     * @return BatchExportHttpApisResponse
     */
    CompletableFuture<BatchExportHttpApisResponse> batchExportHttpApis(BatchExportHttpApisRequest request);

    /**
     * @param request the request parameters of BatchImportHttpApis  BatchImportHttpApisRequest
     * @return BatchImportHttpApisResponse
     */
    CompletableFuture<BatchImportHttpApisResponse> batchImportHttpApis(BatchImportHttpApisRequest request);

    /**
     * @param request the request parameters of BatchRemoveConsumerGroupConsumers  BatchRemoveConsumerGroupConsumersRequest
     * @return BatchRemoveConsumerGroupConsumersResponse
     */
    CompletableFuture<BatchRemoveConsumerGroupConsumersResponse> batchRemoveConsumerGroupConsumers(BatchRemoveConsumerGroupConsumersRequest request);

    /**
     * <b>description</b> :
     * <p>Routes that are already in the unpublished state (<code>NotDeployed</code>) are skipped. The undeployment can partially succeed, and the failure of a single route does not affect other routes in the same batch. Asynchronous calls return the acceptance results. For routes that return <code>Pending</code>, you can call <code>GetHttpApiRoute</code> to check the subsequent deployment status. To obtain the final results in the current response, set <code>async=false</code>.</p>
     * 
     * @param request the request parameters of BatchUndeployHttpApiRoutes  BatchUndeployHttpApiRoutesRequest
     * @return BatchUndeployHttpApiRoutesResponse
     */
    CompletableFuture<BatchUndeployHttpApiRoutesResponse> batchUndeployHttpApiRoutes(BatchUndeployHttpApiRoutesRequest request);

    /**
     * @param request the request parameters of BatchUpdateHttpApiOperation  BatchUpdateHttpApiOperationRequest
     * @return BatchUpdateHttpApiOperationResponse
     */
    CompletableFuture<BatchUpdateHttpApiOperationResponse> batchUpdateHttpApiOperation(BatchUpdateHttpApiOperationRequest request);

    /**
     * <b>description</b> :
     * <p>Converts a specified pay-as-you-go gateway to a subscription gateway in place. The conversion is fixed for one month and auto-renewal is disabled. A successful response only indicates that the order has been accepted. Payment and fulfillment are completed asynchronously.</p>
     * 
     * @param request the request parameters of ChangeGatewayChargeType  ChangeGatewayChargeTypeRequest
     * @return ChangeGatewayChargeTypeResponse
     */
    CompletableFuture<ChangeGatewayChargeTypeResponse> changeGatewayChargeType(ChangeGatewayChargeTypeRequest request);

    /**
     * <b>description</b> :
     * <p>Submits an order to upgrade or downgrade a running dedicated API gateway. Both pay-as-you-go and subscription billing methods are supported. Before you call this operation, make sure that you have the apig:ChangeGatewaySpec permission on the gateway and disable auto-scaling. The system determines whether to upgrade or downgrade based on the capacity difference between the current and target specifications. The order is automatically paid, which may result in additional charges, refunds, or changes to subsequent unit prices.
     * Each call is submitted independently. Disable automatic retries in the SDK. A response of Ok indicates that the transaction has been accepted. You can use data.orderId to query the order in the Order Center. If the order ID is missing, a call timeout occurs, a concurrent conflict occurs, or the acceptance result is unknown, query the order in the Order Center by gateway instance and submission time first, and retry only after confirming that no order was generated. Call GetGateway until the target specification is returned and the gateway status is Running to confirm that the specification change has taken effect.</p>
     * 
     * @param request the request parameters of ChangeGatewaySpec  ChangeGatewaySpecRequest
     * @return ChangeGatewaySpecResponse
     */
    CompletableFuture<ChangeGatewaySpecResponse> changeGatewaySpec(ChangeGatewaySpecRequest request);

    /**
     * @param request the request parameters of ChangeResourceGroup  ChangeResourceGroupRequest
     * @return ChangeResourceGroupResponse
     */
    CompletableFuture<ChangeResourceGroupResponse> changeResourceGroup(ChangeResourceGroupRequest request);

    /**
     * @param request the request parameters of CheckCommodityStatus  CheckCommodityStatusRequest
     * @return CheckCommodityStatusResponse
     */
    CompletableFuture<CheckCommodityStatusResponse> checkCommodityStatus(CheckCommodityStatusRequest request);

    /**
     * <b>description</b> :
     * <p>Creates a model card for model creation under an existing model provider of a specified AI gateway instance. The target gateway must exist, belong to the current account, and be of the AI gateway type. The modelProvider parameter must reference an existing model provider in the gateway.
     * The modelName must be unique within the same AI gateway instance and model provider. A single gateway instance supports up to 1,000 model cards. The credit parameter currently supports only the fixed type, and the billing unit is Credits per million tokens. If this parameter is not specified, the type defaults to fixed and all costs default to 0. Each item in availablePaths must include both path and type.</p>
     * 
     * @param request the request parameters of CreateAiModelCard  CreateAiModelCardRequest
     * @return CreateAiModelCardResponse
     */
    CompletableFuture<CreateAiModelCardResponse> createAiModelCard(CreateAiModelCardRequest request);

    /**
     * @param request the request parameters of CreateAiModelProvider  CreateAiModelProviderRequest
     * @return CreateAiModelProviderResponse
     */
    CompletableFuture<CreateAiModelProviderResponse> createAiModelProvider(CreateAiModelProviderRequest request);

    /**
     * @param request the request parameters of CreateAiModelSource  CreateAiModelSourceRequest
     * @return CreateAiModelSourceResponse
     */
    CompletableFuture<CreateAiModelSourceResponse> createAiModelSource(CreateAiModelSourceRequest request);

    /**
     * <b>description</b> :
     * <p>Confirm the pricing template from ListModelCards by using the provider and model name of the model source. When configuring multimodal unit prices for a dedicated Professional AI gateway, commit itemized unit prices in meta.usageWeights and explicitly set the three token unit prices for credit to 0 to avoid using the default catalog prices. The current DPI engine version must be 2.1.30 or later.</p>
     * 
     * @param request the request parameters of CreateAiModelSourceModel  CreateAiModelSourceModelRequest
     * @return CreateAiModelSourceModelResponse
     */
    CompletableFuture<CreateAiModelSourceModelResponse> createAiModelSourceModel(CreateAiModelSourceModelRequest request);

    /**
     * @param request the request parameters of CreateAndAttachPolicy  CreateAndAttachPolicyRequest
     * @return CreateAndAttachPolicyResponse
     */
    CompletableFuture<CreateAndAttachPolicyResponse> createAndAttachPolicy(CreateAndAttachPolicyRequest request);

    /**
     * @param request the request parameters of CreateChatSession  CreateChatSessionRequest
     * @return CreateChatSessionResponse
     */
    CompletableFuture<CreateChatSessionResponse> createChatSession(CreateChatSessionRequest request);

    /**
     * @param request the request parameters of CreateConsumer  CreateConsumerRequest
     * @return CreateConsumerResponse
     */
    CompletableFuture<CreateConsumerResponse> createConsumer(CreateConsumerRequest request);

    /**
     * @deprecated OpenAPI CreateConsumerAuthorizationRule is deprecated  * @description **[Deprecated]** This operation is deprecated. To create consumer authorization rules, use CreateConsumerAuthorizationRules (POST /v1/authorization-rules) instead. Move the consumerId from the original path to the authorizationRules array element in the request body, and specify the resourceType and resourceIdentifier for each authorized resource. Even if you create only one rule, you must pass an array containing a single element. After the rules are created, read the list of authorization rule IDs from data.consumerAuthorizationRuleIds.
     * 
     * @param request the request parameters of CreateConsumerAuthorizationRule  CreateConsumerAuthorizationRuleRequest
     * @return CreateConsumerAuthorizationRuleResponse
     */
    @Deprecated
    CompletableFuture<CreateConsumerAuthorizationRuleResponse> createConsumerAuthorizationRule(CreateConsumerAuthorizationRuleRequest request);

    /**
     * <b>description</b> :
     * <p>Prerequisites: Before creating a consumer authorization rule, you must prepare resources according to the following dependency chain (the parentheses indicate the corresponding creation API and ID passing relationship):
     * Gateway instance (CreateGateway → gatewayId, gw- prefix)
     * Environment (A default environment is automatically created after the gateway is created. You can also call CreateEnvironment → environmentId, env- prefix. The environment must be associated with the gatewayId from Step 1.)
     * HTTP API (CreateHttpApi → httpApiId, api- prefix)
     * Route and publish (CreateHttpApiRoute → routeId, hr- prefix, which belongs to the API from Step 3; then call DeployHttpApi to publish the route to the environment from Step 2. Unpublished routes cannot be authorized.)
     * Consumer (CreateConsumer → consumerId, cs- prefix; or consumer group consumerGroupId, csg- prefix. Specify either consumerId or consumerGroupId.)</p>
     * 
     * @param request the request parameters of CreateConsumerAuthorizationRules  CreateConsumerAuthorizationRulesRequest
     * @return CreateConsumerAuthorizationRulesResponse
     */
    CompletableFuture<CreateConsumerAuthorizationRulesResponse> createConsumerAuthorizationRules(CreateConsumerAuthorizationRulesRequest request);

    /**
     * @param request the request parameters of CreateConsumerGroup  CreateConsumerGroupRequest
     * @return CreateConsumerGroupResponse
     */
    CompletableFuture<CreateConsumerGroupResponse> createConsumerGroup(CreateConsumerGroupRequest request);

    /**
     * @param request the request parameters of CreateDeveloper  CreateDeveloperRequest
     * @return CreateDeveloperResponse
     */
    CompletableFuture<CreateDeveloperResponse> createDeveloper(CreateDeveloperRequest request);

    /**
     * @param request the request parameters of CreateDomain  CreateDomainRequest
     * @return CreateDomainResponse
     */
    CompletableFuture<CreateDomainResponse> createDomain(CreateDomainRequest request);

    /**
     * @deprecated OpenAPI CreateEnvironment is deprecated  * @param request  the request parameters of CreateEnvironment  CreateEnvironmentRequest
     * @return CreateEnvironmentResponse
     */
    @Deprecated
    CompletableFuture<CreateEnvironmentResponse> createEnvironment(CreateEnvironmentRequest request);

    /**
     * <b>description</b> :
     * <p>Creates a cloud-native API gateway instance. You can specify the instance edition, gateway type, node specifications, network access configuration, zones, and log configuration.</p>
     * 
     * @param request the request parameters of CreateGateway  CreateGatewayRequest
     * @return CreateGatewayResponse
     */
    CompletableFuture<CreateGatewayResponse> createGateway(CreateGatewayRequest request);

    /**
     * <b>description</b> :
     * <h2>Procedure</h2>
     * <p>This operation creates an export task for the consumption details of a consumer or consumer group under a specified gateway quota rule. The exported data is sourced from gateway access logs.</p>
     * <ol>
     * <li>Call this operation to obtain the taskId. A new task returns Pending, which indicates that the task is submitted and the file is not yet generated.</li>
     * <li>Call GetGatewayQuotaRuleSubjectUsageExportTask with the same gatewayId, ruleId, subjectId, and the returned taskId to poll the task status.</li>
     * <li>When the polled status is Success and the file has not expired, download the csv.gz file by using GetGatewayQuotaRuleSubjectUsageExportTask. If the status is Failed, troubleshoot the issue based on the errorMessage and recreate the task.</li>
     * </ol>
     * <h2>Limits</h2>
     * <ul>
     * <li>When you create a task, the quota rule must exist, and the target subject must be bound to the rule. Use a consumer ID for a consumer rule and a consumer group ID for a consumer group rule.</li>
     * <li>The details within the valid export time range depend on the delivery of gateway access logs. Enable log delivery first and ensure that the logs for the required time period are queryable.</li>
     * <li>The time span for a single export cannot exceed one rule period. A single export can contain up to 100,000 details. If the background statistics exceed this limit, the task fails. Narrow the time range and try again.</li>
     * <li>If the same user already has a Pending or Running task for the same gateway, rule, and subject in the current region within the last 10 minutes, repeated creation is rejected. Creation is also rejected if the total number of export tasks created within the last 10 minutes that are still Pending or Running reaches three. Wait for the existing tasks to complete. Idempotent retries with the same clientToken and parameters can reuse existing tasks.</li>
     * <li>The processing timeout for a task is 10 minutes from creation. If the task times out, it is processed as Failed. This is not a guarantee that the task will successfully complete within the time limit.</li>
     * <li>The export time range, metering dimension, and subject name are determined at creation. Subsequent queries do not recalculate these conditions. After a file is successfully generated, you can obtain the download link within 24 hours. The signed link generated for each query is valid for 10 minutes. The exact validity period is subject to the query result.</li>
     * </ul>
     * 
     * @param request the request parameters of CreateGatewayQuotaRuleSubjectUsageExportTask  CreateGatewayQuotaRuleSubjectUsageExportTaskRequest
     * @return CreateGatewayQuotaRuleSubjectUsageExportTaskResponse
     */
    CompletableFuture<CreateGatewayQuotaRuleSubjectUsageExportTaskResponse> createGatewayQuotaRuleSubjectUsageExportTask(CreateGatewayQuotaRuleSubjectUsageExportTaskRequest request);

    /**
     * @param request the request parameters of CreateHttpApi  CreateHttpApiRequest
     * @return CreateHttpApiResponse
     */
    CompletableFuture<CreateHttpApiResponse> createHttpApi(CreateHttpApiRequest request);

    /**
     * @param request the request parameters of CreateHttpApiOperation  CreateHttpApiOperationRequest
     * @return CreateHttpApiOperationResponse
     */
    CompletableFuture<CreateHttpApiOperationResponse> createHttpApiOperation(CreateHttpApiOperationRequest request);

    /**
     * @param request the request parameters of CreateHttpApiRoute  CreateHttpApiRouteRequest
     * @return CreateHttpApiRouteResponse
     */
    CompletableFuture<CreateHttpApiRouteResponse> createHttpApiRoute(CreateHttpApiRouteRequest request);

    /**
     * <b>description</b> :
     * <p>This operation supports creating multiple services.</p>
     * 
     * @param request the request parameters of CreateHttpApiVersion  CreateHttpApiVersionRequest
     * @return CreateHttpApiVersionResponse
     */
    CompletableFuture<CreateHttpApiVersionResponse> createHttpApiVersion(CreateHttpApiVersionRequest request);

    /**
     * @param request the request parameters of CreateLogicalModel  CreateLogicalModelRequest
     * @return CreateLogicalModelResponse
     */
    CompletableFuture<CreateLogicalModelResponse> createLogicalModel(CreateLogicalModelRequest request);

    /**
     * <b>description</b> :
     * <p>Only sources of the <strong>Container Service</strong> type are allowed to update Ingress listener configurations.</p>
     * 
     * @param request the request parameters of CreateMcpServer  CreateMcpServerRequest
     * @return CreateMcpServerResponse
     */
    CompletableFuture<CreateMcpServerResponse> createMcpServer(CreateMcpServerRequest request);

    /**
     * @param request the request parameters of CreateMigrationTask  CreateMigrationTaskRequest
     * @return CreateMigrationTaskResponse
     */
    CompletableFuture<CreateMigrationTaskResponse> createMigrationTask(CreateMigrationTaskRequest request);

    /**
     * @param request the request parameters of CreateModelApi  CreateModelApiRequest
     * @return CreateModelApiResponse
     */
    CompletableFuture<CreateModelApiResponse> createModelApi(CreateModelApiRequest request);

    /**
     * @param request the request parameters of CreateModelGroup  CreateModelGroupRequest
     * @return CreateModelGroupResponse
     */
    CompletableFuture<CreateModelGroupResponse> createModelGroup(CreateModelGroupRequest request);

    /**
     * @param request the request parameters of CreatePluginAttachment  CreatePluginAttachmentRequest
     * @return CreatePluginAttachmentResponse
     */
    CompletableFuture<CreatePluginAttachmentResponse> createPluginAttachment(CreatePluginAttachmentRequest request);

    /**
     * @param request the request parameters of CreatePluginClass  CreatePluginClassRequest
     * @return CreatePluginClassResponse
     */
    CompletableFuture<CreatePluginClassResponse> createPluginClass(CreatePluginClassRequest request);

    /**
     * @param request the request parameters of CreatePluginWorkspace  CreatePluginWorkspaceRequest
     * @return CreatePluginWorkspaceResponse
     */
    CompletableFuture<CreatePluginWorkspaceResponse> createPluginWorkspace(CreatePluginWorkspaceRequest request);

    /**
     * @param request the request parameters of CreatePolicy  CreatePolicyRequest
     * @return CreatePolicyResponse
     */
    CompletableFuture<CreatePolicyResponse> createPolicy(CreatePolicyRequest request);

    /**
     * @param request the request parameters of CreatePolicyAttachment  CreatePolicyAttachmentRequest
     * @return CreatePolicyAttachmentResponse
     */
    CompletableFuture<CreatePolicyAttachmentResponse> createPolicyAttachment(CreatePolicyAttachmentRequest request);

    /**
     * @param request the request parameters of CreatePortal  CreatePortalRequest
     * @return CreatePortalResponse
     */
    CompletableFuture<CreatePortalResponse> createPortal(CreatePortalRequest request);

    /**
     * <b>description</b> :
     * <p>Creates an API product with a specified name and type.</p>
     * 
     * @param request the request parameters of CreateProduct  CreateProductRequest
     * @return CreateProductResponse
     */
    CompletableFuture<CreateProductResponse> createProduct(CreateProductRequest request);

    /**
     * @param request the request parameters of CreateProductCategory  CreateProductCategoryRequest
     * @return CreateProductCategoryResponse
     */
    CompletableFuture<CreateProductCategoryResponse> createProductCategory(CreateProductCategoryRequest request);

    /**
     * @param request the request parameters of CreateProductRef  CreateProductRefRequest
     * @return CreateProductRefResponse
     */
    CompletableFuture<CreateProductRefResponse> createProductRef(CreateProductRefRequest request);

    /**
     * @param request the request parameters of CreateRiskCheckTask  CreateRiskCheckTaskRequest
     * @return CreateRiskCheckTaskResponse
     */
    CompletableFuture<CreateRiskCheckTaskResponse> createRiskCheckTask(CreateRiskCheckTaskRequest request);

    /**
     * <b>description</b> :
     * <h2>Before you begin</h2>
     * <p>Before calling this operation, you must prepare the following resources in Key Management Service (KMS):</p>
     * <ul>
     * <li>KMS instance: Create an instance in KMS and obtain the instance ID. Pass the instance ID as the kmsConfig.kmsInstanceId parameter.</li>
     * <li>KMS key: Create a key in the instance and obtain the key ID. Pass the key ID as the kmsConfig.kmsKeyId parameter.
     * When calling this operation, you must set secretSource to KMS and pass the preceding two identifiers in kmsConfig. After the secret is created, you can call ListSecrets to query the list of secrets under your account.</li>
     * </ul>
     * 
     * @param request the request parameters of CreateSecret  CreateSecretRequest
     * @return CreateSecretResponse
     */
    CompletableFuture<CreateSecretResponse> createSecret(CreateSecretRequest request);

    /**
     * <b>description</b> :
     * <p>This operation supports creating multiple services.</p>
     * 
     * @param request the request parameters of CreateService  CreateServiceRequest
     * @return CreateServiceResponse
     */
    CompletableFuture<CreateServiceResponse> createService(CreateServiceRequest request);

    /**
     * @param request the request parameters of CreateServiceVersion  CreateServiceVersionRequest
     * @return CreateServiceVersionResponse
     */
    CompletableFuture<CreateServiceVersionResponse> createServiceVersion(CreateServiceVersionRequest request);

    /**
     * <b>description</b> :
     * <p>Before you create a source, prepare the dependent resources for the source. For the K8S type, an existing Container Service for Kubernetes (ACK) cluster is required. You can call ListK8sClusterSources to query available clusters. For the MSE_NACOS type, an existing Microservices Engine (MSE) Nacos instance is required. You can call ListMseNacosSources to query available instances.</p>
     * 
     * @param request the request parameters of CreateSource  CreateSourceRequest
     * @return CreateSourceResponse
     */
    CompletableFuture<CreateSourceResponse> createSource(CreateSourceRequest request);

    /**
     * @param request the request parameters of DeleteAiModelCard  DeleteAiModelCardRequest
     * @return DeleteAiModelCardResponse
     */
    CompletableFuture<DeleteAiModelCardResponse> deleteAiModelCard(DeleteAiModelCardRequest request);

    /**
     * @param request the request parameters of DeleteAiModelProvider  DeleteAiModelProviderRequest
     * @return DeleteAiModelProviderResponse
     */
    CompletableFuture<DeleteAiModelProviderResponse> deleteAiModelProvider(DeleteAiModelProviderRequest request);

    /**
     * @param request the request parameters of DeleteAiModelSource  DeleteAiModelSourceRequest
     * @return DeleteAiModelSourceResponse
     */
    CompletableFuture<DeleteAiModelSourceResponse> deleteAiModelSource(DeleteAiModelSourceRequest request);

    /**
     * @param request the request parameters of DeleteAiModelSourceModel  DeleteAiModelSourceModelRequest
     * @return DeleteAiModelSourceModelResponse
     */
    CompletableFuture<DeleteAiModelSourceModelResponse> deleteAiModelSourceModel(DeleteAiModelSourceModelRequest request);

    /**
     * @param request the request parameters of DeleteConsumer  DeleteConsumerRequest
     * @return DeleteConsumerResponse
     */
    CompletableFuture<DeleteConsumerResponse> deleteConsumer(DeleteConsumerRequest request);

    /**
     * @deprecated OpenAPI DeleteConsumerAuthorizationRule is deprecated  * @description **[Deprecated]** This operation is deprecated. The route for this operation is not deployed at the APIG gateway layer. Calls to this operation return a gateway-level 404 error with an empty response body. To delete a consumer authorization rule, use RemoveConsumerAuthorizationRule instead. This alternative operation is reachable and returns a structured JSON response.
     * 
     * @param request the request parameters of DeleteConsumerAuthorizationRule  DeleteConsumerAuthorizationRuleRequest
     * @return DeleteConsumerAuthorizationRuleResponse
     */
    @Deprecated
    CompletableFuture<DeleteConsumerAuthorizationRuleResponse> deleteConsumerAuthorizationRule(DeleteConsumerAuthorizationRuleRequest request);

    /**
     * @param request the request parameters of DeleteConsumerGroup  DeleteConsumerGroupRequest
     * @return DeleteConsumerGroupResponse
     */
    CompletableFuture<DeleteConsumerGroupResponse> deleteConsumerGroup(DeleteConsumerGroupRequest request);

    /**
     * @param request the request parameters of DeleteDomain  DeleteDomainRequest
     * @return DeleteDomainResponse
     */
    CompletableFuture<DeleteDomainResponse> deleteDomain(DeleteDomainRequest request);

    /**
     * @deprecated OpenAPI DeleteEnvironment is deprecated  * @param request  the request parameters of DeleteEnvironment  DeleteEnvironmentRequest
     * @return DeleteEnvironmentResponse
     */
    @Deprecated
    CompletableFuture<DeleteEnvironmentResponse> deleteEnvironment(DeleteEnvironmentRequest request);

    /**
     * @param request the request parameters of DeleteGateway  DeleteGatewayRequest
     * @return DeleteGatewayResponse
     */
    CompletableFuture<DeleteGatewayResponse> deleteGateway(DeleteGatewayRequest request);

    /**
     * <b>description</b> :
     * <p>Deletes a quota rule based on an API consumer or API consumer group for an AI gateway. Note that this operation applies only to AI gateways of a version later than 2.1.19.</p>
     * 
     * @param request the request parameters of DeleteGatewayQuotaRule  DeleteGatewayQuotaRuleRequest
     * @return DeleteGatewayQuotaRuleResponse
     */
    CompletableFuture<DeleteGatewayQuotaRuleResponse> deleteGatewayQuotaRule(DeleteGatewayQuotaRuleRequest request);

    /**
     * @param request the request parameters of DeleteGatewaySecurityGroupRule  DeleteGatewaySecurityGroupRuleRequest
     * @return DeleteGatewaySecurityGroupRuleResponse
     */
    CompletableFuture<DeleteGatewaySecurityGroupRuleResponse> deleteGatewaySecurityGroupRule(DeleteGatewaySecurityGroupRuleRequest request);

    /**
     * <b>description</b> :
     * <p>Deletes a specified HTTP API. You can use the dryRun parameter to perform a dry run for deletion admission and use the clientToken parameter to ensure idempotence.</p>
     * 
     * @param request the request parameters of DeleteHttpApi  DeleteHttpApiRequest
     * @return DeleteHttpApiResponse
     */
    CompletableFuture<DeleteHttpApiResponse> deleteHttpApi(DeleteHttpApiRequest request);

    /**
     * @param request the request parameters of DeleteHttpApiOperation  DeleteHttpApiOperationRequest
     * @return DeleteHttpApiOperationResponse
     */
    CompletableFuture<DeleteHttpApiOperationResponse> deleteHttpApiOperation(DeleteHttpApiOperationRequest request);

    /**
     * @param request the request parameters of DeleteHttpApiRoute  DeleteHttpApiRouteRequest
     * @return DeleteHttpApiRouteResponse
     */
    CompletableFuture<DeleteHttpApiRouteResponse> deleteHttpApiRoute(DeleteHttpApiRouteRequest request);

    /**
     * @param request the request parameters of DeleteLogicalModel  DeleteLogicalModelRequest
     * @return DeleteLogicalModelResponse
     */
    CompletableFuture<DeleteLogicalModelResponse> deleteLogicalModel(DeleteLogicalModelRequest request);

    /**
     * @param request the request parameters of DeleteMcpServer  DeleteMcpServerRequest
     * @return DeleteMcpServerResponse
     */
    CompletableFuture<DeleteMcpServerResponse> deleteMcpServer(DeleteMcpServerRequest request);

    /**
     * @param request the request parameters of DeleteMigrationTask  DeleteMigrationTaskRequest
     * @return DeleteMigrationTaskResponse
     */
    CompletableFuture<DeleteMigrationTaskResponse> deleteMigrationTask(DeleteMigrationTaskRequest request);

    /**
     * <b>description</b> :
     * <p>When you delete a published new-version model API, the system automatically stops the service and cleans up the dedicated resources of the API. A successful response indicates that the request is accepted or is an idempotent replay of a completed deletion, but it does not indicate that all background steps are complete. Monitor the progress by checking the deleteStatus parameter of GetModelApi. Only a NotFound.ModelApi error explicitly indicates that the deletion is fully complete. The object is retained if the deletion is in progress or fails. Shared model sources, model groups, models, services, consumers, and keys are not deleted.</p>
     * 
     * @param request the request parameters of DeleteModelApi  DeleteModelApiRequest
     * @return DeleteModelApiResponse
     */
    CompletableFuture<DeleteModelApiResponse> deleteModelApi(DeleteModelApiRequest request);

    /**
     * @param request the request parameters of DeleteModelGroup  DeleteModelGroupRequest
     * @return DeleteModelGroupResponse
     */
    CompletableFuture<DeleteModelGroupResponse> deleteModelGroup(DeleteModelGroupRequest request);

    /**
     * @param request the request parameters of DeletePluginAttachment  DeletePluginAttachmentRequest
     * @return DeletePluginAttachmentResponse
     */
    CompletableFuture<DeletePluginAttachmentResponse> deletePluginAttachment(DeletePluginAttachmentRequest request);

    /**
     * @param request the request parameters of DeletePluginClass  DeletePluginClassRequest
     * @return DeletePluginClassResponse
     */
    CompletableFuture<DeletePluginClassResponse> deletePluginClass(DeletePluginClassRequest request);

    /**
     * @param request the request parameters of DeletePolicy  DeletePolicyRequest
     * @return DeletePolicyResponse
     */
    CompletableFuture<DeletePolicyResponse> deletePolicy(DeletePolicyRequest request);

    /**
     * @param request the request parameters of DeletePolicyAttachment  DeletePolicyAttachmentRequest
     * @return DeletePolicyAttachmentResponse
     */
    CompletableFuture<DeletePolicyAttachmentResponse> deletePolicyAttachment(DeletePolicyAttachmentRequest request);

    /**
     * @param request the request parameters of DeletePortal  DeletePortalRequest
     * @return DeletePortalResponse
     */
    CompletableFuture<DeletePortalResponse> deletePortal(DeletePortalRequest request);

    /**
     * <b>description</b> :
     * <p>Deletes an API product by product ID.</p>
     * 
     * @param request the request parameters of DeleteProduct  DeleteProductRequest
     * @return DeleteProductResponse
     */
    CompletableFuture<DeleteProductResponse> deleteProduct(DeleteProductRequest request);

    /**
     * @param request the request parameters of DeleteProductCategory  DeleteProductCategoryRequest
     * @return DeleteProductCategoryResponse
     */
    CompletableFuture<DeleteProductCategoryResponse> deleteProductCategory(DeleteProductCategoryRequest request);

    /**
     * @param request the request parameters of DeleteProductRef  DeleteProductRefRequest
     * @return DeleteProductRefResponse
     */
    CompletableFuture<DeleteProductRefResponse> deleteProductRef(DeleteProductRefRequest request);

    /**
     * <b>description</b> :
     * <p>This operation supports creating multiple services.</p>
     * 
     * @param request the request parameters of DeleteSecret  DeleteSecretRequest
     * @return DeleteSecretResponse
     */
    CompletableFuture<DeleteSecretResponse> deleteSecret(DeleteSecretRequest request);

    /**
     * @param request the request parameters of DeleteService  DeleteServiceRequest
     * @return DeleteServiceResponse
     */
    CompletableFuture<DeleteServiceResponse> deleteService(DeleteServiceRequest request);

    /**
     * @param request the request parameters of DeleteServiceVersion  DeleteServiceVersionRequest
     * @return DeleteServiceVersionResponse
     */
    CompletableFuture<DeleteServiceVersionResponse> deleteServiceVersion(DeleteServiceVersionRequest request);

    /**
     * @param request the request parameters of DeleteSource  DeleteSourceRequest
     * @return DeleteSourceResponse
     */
    CompletableFuture<DeleteSourceResponse> deleteSource(DeleteSourceRequest request);

    /**
     * <b>description</b> :
     * <p>Before deployment, the following prerequisites must be met in order: (1) A gateway is created. (2) An HTTP API is created and associated with the gateway (belongGatewayId). (3) A route is created and associated with an environment (environmentId). (4) The route is associated with the default subdomain of the environment. Associating only a custom dedicated domain name is not sufficient to trigger deployment. You must first call UpdateHttpApiRoute to add the default subdomain of the environment to the route.</p>
     * 
     * @param request the request parameters of DeployHttpApi  DeployHttpApiRequest
     * @return DeployHttpApiResponse
     */
    CompletableFuture<DeployHttpApiResponse> deployHttpApi(DeployHttpApiRequest request);

    /**
     * <b>description</b> :
     * <p>Before deployment, the MCP server must have domainIds configured through CreateMcpServer or UpdateMcpServer. Call GetMcpServer to verify the domain binding status.</p>
     * 
     * @param request the request parameters of DeployMcpServer  DeployMcpServerRequest
     * @return DeployMcpServerResponse
     */
    CompletableFuture<DeployMcpServerResponse> deployMcpServer(DeployMcpServerRequest request);

    /**
     * @param request the request parameters of DescribeRegions  DescribeRegionsRequest
     * @return DescribeRegionsResponse
     */
    CompletableFuture<DescribeRegionsResponse> describeRegions(DescribeRegionsRequest request);

    /**
     * @param request the request parameters of DetachAndDeletePolicy  DetachAndDeletePolicyRequest
     * @return DetachAndDeletePolicyResponse
     */
    CompletableFuture<DetachAndDeletePolicyResponse> detachAndDeletePolicy(DetachAndDeletePolicyRequest request);

    /**
     * <b>description</b> :
     * <p>The detection is performed by domain name. If a conflict occurs, you can identify the conflicting parties by using the resource IDs, route information, and matching rules in the result. This call only performs a dry run. During actual publishing, the system performs another check based on the gateway configuration at that time.</p>
     * 
     * @param request the request parameters of DetectHttpApiConflicts  DetectHttpApiConflictsRequest
     * @return DetectHttpApiConflictsResponse
     */
    CompletableFuture<DetectHttpApiConflictsResponse> detectHttpApiConflicts(DetectHttpApiConflictsRequest request);

    /**
     * @param request the request parameters of ExportHttpApi  ExportHttpApiRequest
     * @return ExportHttpApiResponse
     */
    CompletableFuture<ExportHttpApiResponse> exportHttpApi(ExportHttpApiRequest request);

    /**
     * <b>description</b> :
     * <p>First, set dryRun to true to view the affected services, routes, and traffic interruption risks, and then submit the request with the confirmation token. A force delete retains the original gateway services and routes. To invoke this operation, you must have the apig:ForceDeleteSource and apig:DeleteSource permissions on the target source. The preview also verifies the query permissions on the related sources, services, and routes.</p>
     * 
     * @param request the request parameters of ForceDeleteSource  ForceDeleteSourceRequest
     * @return ForceDeleteSourceResponse
     */
    CompletableFuture<ForceDeleteSourceResponse> forceDeleteSource(ForceDeleteSourceRequest request);

    /**
     * <b>description</b> :
     * <p>View the pricing template of the current model from mediaPricing and read the instance unit price from meta.usageWeights. Retain the required meta fields when updating. mediaPricing is for query purposes only.</p>
     * 
     * @param request the request parameters of GetAiModelCard  GetAiModelCardRequest
     * @return GetAiModelCardResponse
     */
    CompletableFuture<GetAiModelCardResponse> getAiModelCard(GetAiModelCardRequest request);

    /**
     * @param request the request parameters of GetAiModelProvider  GetAiModelProviderRequest
     * @return GetAiModelProviderResponse
     */
    CompletableFuture<GetAiModelProviderResponse> getAiModelProvider(GetAiModelProviderRequest request);

    /**
     * <b>description</b> :
     * <p>Queries the details of a specified AI model source, including the associated gateway, model provider, call name prefix, and number of models.</p>
     * 
     * @param request the request parameters of GetAiModelSource  GetAiModelSourceRequest
     * @return GetAiModelSourceResponse
     */
    CompletableFuture<GetAiModelSourceResponse> getAiModelSource(GetAiModelSourceRequest request);

    /**
     * @param request the request parameters of GetAiModelSourceEditImpact  GetAiModelSourceEditImpactRequest
     * @return GetAiModelSourceEditImpactResponse
     */
    CompletableFuture<GetAiModelSourceEditImpactResponse> getAiModelSourceEditImpact(GetAiModelSourceEditImpactRequest request);

    /**
     * <b>description</b> :
     * <p>Reads the unit price from meta.usageWeights. Queries ListModelCards by using modelProvider and the model name to obtain the standard template. If meta.mediaTemplate is bound, this template name is used. A pricingStatus of Ready indicates that the price of the current version is synchronized.</p>
     * 
     * @param request the request parameters of GetAiModelSourceModel  GetAiModelSourceModelRequest
     * @return GetAiModelSourceModelResponse
     */
    CompletableFuture<GetAiModelSourceModelResponse> getAiModelSourceModel(GetAiModelSourceModelRequest request);

    /**
     * @param request the request parameters of GetApiPathFieldConfig  GetApiPathFieldConfigRequest
     * @return GetApiPathFieldConfigResponse
     */
    CompletableFuture<GetApiPathFieldConfigResponse> getApiPathFieldConfig(GetApiPathFieldConfigRequest request);

    /**
     * @param request the request parameters of GetApiPathFieldTemplate  GetApiPathFieldTemplateRequest
     * @return GetApiPathFieldTemplateResponse
     */
    CompletableFuture<GetApiPathFieldTemplateResponse> getApiPathFieldTemplate(GetApiPathFieldTemplateRequest request);

    /**
     * @param request the request parameters of GetBatchExportTask  GetBatchExportTaskRequest
     * @return GetBatchExportTaskResponse
     */
    CompletableFuture<GetBatchExportTaskResponse> getBatchExportTask(GetBatchExportTaskRequest request);

    /**
     * @param request the request parameters of GetBatchImportTask  GetBatchImportTaskRequest
     * @return GetBatchImportTaskResponse
     */
    CompletableFuture<GetBatchImportTaskResponse> getBatchImportTask(GetBatchImportTaskRequest request);

    /**
     * <b>description</b> :
     * <p>Queries the details of a specified consumer, including the name, description, enabled status, validity period, identity authentication configuration, and associated consumer groups.</p>
     * 
     * @param request the request parameters of GetConsumer  GetConsumerRequest
     * @return GetConsumerResponse
     */
    CompletableFuture<GetConsumerResponse> getConsumer(GetConsumerRequest request);

    /**
     * <b>description</b> :
     * <p>Queries the access overview of a specified consumer, including access details across dimensions such as gateways, resources, models, and quotas.</p>
     * 
     * @param request the request parameters of GetConsumerAccessOverview  GetConsumerAccessOverviewRequest
     * @return GetConsumerAccessOverviewResponse
     */
    CompletableFuture<GetConsumerAccessOverviewResponse> getConsumerAccessOverview(GetConsumerAccessOverviewRequest request);

    /**
     * @deprecated OpenAPI GetConsumerAuthorizationRule is deprecated  * @description **[Deprecated]** This operation is deprecated. To query a single authorization rule for a specified consumer, use QueryConsumerAuthorizationRules (GET /v1/authorization-rules) instead. Pass the consumerId from the original path as a query parameter and set groupByApi to false. The new operation does not support direct queries by consumerAuthorizationRuleId. Use pageNumber and pageSize for pagination, and match the target rule by consumerAuthorizationRuleId in the data.items array of each page.
     * 
     * @param request the request parameters of GetConsumerAuthorizationRule  GetConsumerAuthorizationRuleRequest
     * @return GetConsumerAuthorizationRuleResponse
     */
    @Deprecated
    CompletableFuture<GetConsumerAuthorizationRuleResponse> getConsumerAuthorizationRule(GetConsumerAuthorizationRuleRequest request);

    /**
     * @param request the request parameters of GetConsumerGroup  GetConsumerGroupRequest
     * @return GetConsumerGroupResponse
     */
    CompletableFuture<GetConsumerGroupResponse> getConsumerGroup(GetConsumerGroupRequest request);

    /**
     * @param request the request parameters of GetDashboard  GetDashboardRequest
     * @return GetDashboardResponse
     */
    CompletableFuture<GetDashboardResponse> getDashboard(GetDashboardRequest request);

    /**
     * <b>description</b> :
     * <h2>Before you begin and call sequence</h2>
     * <p>This operation queries the account information of the currently logged-on developer. You must complete the following steps in order:</p>
     * <ol>
     * <li>Call CreatePortal to create a developer portal and obtain the portalId.</li>
     * <li>Call CreateDeveloper to register a developer account under the portal.</li>
     * <li>Call LoginDeveloper to log on to the developer account and obtain the accessToken.</li>
     * <li>Call this operation with the accessToken obtained in the previous step.
     * Related operations: CreatePortal, CreateDeveloper, and LoginDeveloper.</li>
     * </ol>
     * 
     * @param request the request parameters of GetDeveloper  GetDeveloperRequest
     * @return GetDeveloperResponse
     */
    CompletableFuture<GetDeveloperResponse> getDeveloper(GetDeveloperRequest request);

    /**
     * @param request the request parameters of GetDirectSupply  GetDirectSupplyRequest
     * @return GetDirectSupplyResponse
     */
    CompletableFuture<GetDirectSupplyResponse> getDirectSupply(GetDirectSupplyRequest request);

    /**
     * @param request the request parameters of GetDomain  GetDomainRequest
     * @return GetDomainResponse
     */
    CompletableFuture<GetDomainResponse> getDomain(GetDomainRequest request);

    /**
     * @deprecated OpenAPI GetEnvironment is deprecated  * @param request  the request parameters of GetEnvironment  GetEnvironmentRequest
     * @return GetEnvironmentResponse
     */
    @Deprecated
    CompletableFuture<GetEnvironmentResponse> getEnvironment(GetEnvironmentRequest request);

    /**
     * @param request the request parameters of GetGateway  GetGatewayRequest
     * @return GetGatewayResponse
     */
    CompletableFuture<GetGatewayResponse> getGateway(GetGatewayRequest request);

    /**
     * <b>description</b> :
     * <p>Queries the dynamic forwarding ExtProc gRPC service and port currently bound to the specified gateway. Returns bound=false if no service is bound.</p>
     * 
     * @param request the request parameters of GetGatewayDfpExtProcService  GetGatewayDfpExtProcServiceRequest
     * @return GetGatewayDfpExtProcServiceResponse
     */
    CompletableFuture<GetGatewayDfpExtProcServiceResponse> getGatewayDfpExtProcService(GetGatewayDfpExtProcServiceRequest request);

    /**
     * @param request the request parameters of GetGatewayElasticPolicy  GetGatewayElasticPolicyRequest
     * @return GetGatewayElasticPolicyResponse
     */
    CompletableFuture<GetGatewayElasticPolicyResponse> getGatewayElasticPolicy(GetGatewayElasticPolicyRequest request);

    /**
     * <b>description</b> :
     * <p>Queries a specific consumer quota rule on an AI gateway.</p>
     * 
     * @param request the request parameters of GetGatewayQuotaRule  GetGatewayQuotaRuleRequest
     * @return GetGatewayQuotaRuleResponse
     */
    CompletableFuture<GetGatewayQuotaRuleResponse> getGatewayQuotaRule(GetGatewayQuotaRuleRequest request);

    /**
     * <b>description</b> :
     * <p>This operation retrieves the usage details of a specific consumption subject under a quota rule. Note that this operation takes effect only for AI gateways of a version later than 2.1.19. Prerequisites: Before you call this operation, make sure that Simple Log Service (SLS) log delivery is enabled for the target gateway by calling UpdateGatewayFeature(name=log-config, value={&quot;enable&quot;:true}). Otherwise, the CloudProductInactive.LogDeliveryNotEnabled error is returned.</p>
     * 
     * @param request the request parameters of GetGatewayQuotaRuleSubjectUsage  GetGatewayQuotaRuleSubjectUsageRequest
     * @return GetGatewayQuotaRuleSubjectUsageResponse
     */
    CompletableFuture<GetGatewayQuotaRuleSubjectUsageResponse> getGatewayQuotaRuleSubjectUsage(GetGatewayQuotaRuleSubjectUsageRequest request);

    /**
     * <b>description</b> :
     * <h2>Call flow</h2>
     * <p>First, call CreateGatewayQuotaRuleSubjectUsageExportTask to create a task. Then, use the returned taskId along with the same gatewayId, ruleId, and subjectId to call this operation in the same region.</p>
     * <ul>
     * <li>Pending or Running: The task is not yet complete. You can query again after a period of time.</li>
     * <li>Success: Check result.fileExpired and result.downloadUrl. If the file has not expired and a link is returned, you can download the file.</li>
     * <li>Failed: Troubleshoot the issue based on errorMessage. To re-export, call the create operation with a new clientToken.</li>
     * </ul>
     * <h2>Download link and file validity period</h2>
     * <p>Each successful query for a task whose file has not expired generates a signed link valid for 10 minutes. Download the file promptly based on downloadUrlExpiredAt. If the link expires but the file has not reached fileExpiredAt, you can query again to obtain a new link. Re-querying does not regenerate the file or extend its 24-hour validity period.
     * After the file reaches fileExpiredAt, this operation no longer issues new links. It returns fileExpired=true and omits downloadUrl and downloadUrlExpiredAt. The task status remains Success. To export again, create a new task.</p>
     * <h2>Query scope and task progress</h2>
     * <p>This operation returns only export tasks that match the current user, region, gateway, rule, and subject path. If the path does not match or the task does not exist, a not found error is returned. Existing tasks are queried based on the information recorded at creation. The export conditions are not recalculated due to subsequent rule resets or subject name changes.
     * If a task remains in the Pending or Running state for more than 10 minutes after creation, the query treats it as a timeout failure. Determine completion based on the status field, not just totalCount or processedCount.</p>
     * 
     * @param request the request parameters of GetGatewayQuotaRuleSubjectUsageExportTask  GetGatewayQuotaRuleSubjectUsageExportTaskRequest
     * @return GetGatewayQuotaRuleSubjectUsageExportTaskResponse
     */
    CompletableFuture<GetGatewayQuotaRuleSubjectUsageExportTaskResponse> getGatewayQuotaRuleSubjectUsageExportTask(GetGatewayQuotaRuleSubjectUsageExportTaskRequest request);

    /**
     * <b>description</b> :
     * <p>Queries the usage, effective limits, and statistical scopes of nine resource quotas for a specified API gateway or AI gateway. This operation is read-only, and a successful response includes all nine items. Quota values for custom plug-ins are not displayed. The result is a current observation read independently from various sources and does not guarantee the success of adding new resources.</p>
     * 
     * @param request the request parameters of GetGatewayResourceQuotaUsage  GetGatewayResourceQuotaUsageRequest
     * @return GetGatewayResourceQuotaUsageResponse
     */
    CompletableFuture<GetGatewayResourceQuotaUsageResponse> getGatewayResourceQuotaUsage(GetGatewayResourceQuotaUsageRequest request);

    /**
     * <b>description</b> :
     * <p>Retrieves the Redis summary for the current half-open period of the configured metering policy for the dedicated Professional AI gateway of the current user. Only the total number of instances is supported. Time ranges, models, connections, or SLS destination filters are not accepted. A value of false for data_present indicates that no period data is available, and the value is not padded with zeros.</p>
     * 
     * @param request the request parameters of GetGatewayWebsocketUsage  GetGatewayWebsocketUsageRequest
     * @return GetGatewayWebsocketUsageResponse
     */
    CompletableFuture<GetGatewayWebsocketUsageResponse> getGatewayWebsocketUsage(GetGatewayWebsocketUsageRequest request);

    /**
     * @param request the request parameters of GetHiMarketConsumer  GetHiMarketConsumerRequest
     * @return GetHiMarketConsumerResponse
     */
    CompletableFuture<GetHiMarketConsumerResponse> getHiMarketConsumer(GetHiMarketConsumerRequest request);

    /**
     * @param request the request parameters of GetHiMarketConsumerCredential  GetHiMarketConsumerCredentialRequest
     * @return GetHiMarketConsumerCredentialResponse
     */
    CompletableFuture<GetHiMarketConsumerCredentialResponse> getHiMarketConsumerCredential(GetHiMarketConsumerCredentialRequest request);

    /**
     * <b>description</b> :
     * <p>Retrieves the details of a specified HTTP API, including basic information and configurations.</p>
     * 
     * @param request the request parameters of GetHttpApi  GetHttpApiRequest
     * @return GetHttpApiResponse
     */
    CompletableFuture<GetHttpApiResponse> getHttpApi(GetHttpApiRequest request);

    /**
     * @param request the request parameters of GetHttpApiOperation  GetHttpApiOperationRequest
     * @return GetHttpApiOperationResponse
     */
    CompletableFuture<GetHttpApiOperationResponse> getHttpApiOperation(GetHttpApiOperationRequest request);

    /**
     * @param request the request parameters of GetHttpApiRoute  GetHttpApiRouteRequest
     * @return GetHttpApiRouteResponse
     */
    CompletableFuture<GetHttpApiRouteResponse> getHttpApiRoute(GetHttpApiRouteRequest request);

    /**
     * @param request the request parameters of GetLogicalModel  GetLogicalModelRequest
     * @return GetLogicalModelResponse
     */
    CompletableFuture<GetLogicalModelResponse> getLogicalModel(GetLogicalModelRequest request);

    /**
     * @param request the request parameters of GetLogicalModelDeployment  GetLogicalModelDeploymentRequest
     * @return GetLogicalModelDeploymentResponse
     */
    CompletableFuture<GetLogicalModelDeploymentResponse> getLogicalModelDeployment(GetLogicalModelDeploymentRequest request);

    /**
     * <b>description</b> :
     * <p>This operation supports creating multiple services.</p>
     * 
     * @param request the request parameters of GetMcpServer  GetMcpServerRequest
     * @return GetMcpServerResponse
     */
    CompletableFuture<GetMcpServerResponse> getMcpServer(GetMcpServerRequest request);

    /**
     * @param request the request parameters of GetMigrationNamespacedServices  GetMigrationNamespacedServicesRequest
     * @return GetMigrationNamespacedServicesResponse
     */
    CompletableFuture<GetMigrationNamespacedServicesResponse> getMigrationNamespacedServices(GetMigrationNamespacedServicesRequest request);

    /**
     * @param request the request parameters of GetMigrationTask  GetMigrationTaskRequest
     * @return GetMigrationTaskResponse
     */
    CompletableFuture<GetMigrationTaskResponse> getMigrationTask(GetMigrationTaskRequest request);

    /**
     * <b>description</b> :
     * <p>During deletion, check the deleteStatus for Deleting or DeleteFailed and review the deployErrorMessage. The NotFound.ModelApi error is returned only after the target model API is completely deleted. Missing dependencies, permission errors, or storage errors do not indicate that the deletion is complete.</p>
     * 
     * @param request the request parameters of GetModelApi  GetModelApiRequest
     * @return GetModelApiResponse
     */
    CompletableFuture<GetModelApiResponse> getModelApi(GetModelApiRequest request);

    /**
     * @param request the request parameters of GetModelConcurrencyLimit  GetModelConcurrencyLimitRequest
     * @return GetModelConcurrencyLimitResponse
     */
    CompletableFuture<GetModelConcurrencyLimitResponse> getModelConcurrencyLimit(GetModelConcurrencyLimitRequest request);

    /**
     * @param request the request parameters of GetModelGroup  GetModelGroupRequest
     * @return GetModelGroupResponse
     */
    CompletableFuture<GetModelGroupResponse> getModelGroup(GetModelGroupRequest request);

    /**
     * @param request the request parameters of GetModelRequestRateLimit  GetModelRequestRateLimitRequest
     * @return GetModelRequestRateLimitResponse
     */
    CompletableFuture<GetModelRequestRateLimitResponse> getModelRequestRateLimit(GetModelRequestRateLimitRequest request);

    /**
     * @param request the request parameters of GetModelTokenRateLimit  GetModelTokenRateLimitRequest
     * @return GetModelTokenRateLimitResponse
     */
    CompletableFuture<GetModelTokenRateLimitResponse> getModelTokenRateLimit(GetModelTokenRateLimitRequest request);

    /**
     * @param request the request parameters of GetPluginAttachment  GetPluginAttachmentRequest
     * @return GetPluginAttachmentResponse
     */
    CompletableFuture<GetPluginAttachmentResponse> getPluginAttachment(GetPluginAttachmentRequest request);

    /**
     * @param request the request parameters of GetPluginClass  GetPluginClassRequest
     * @return GetPluginClassResponse
     */
    CompletableFuture<GetPluginClassResponse> getPluginClass(GetPluginClassRequest request);

    /**
     * @param request the request parameters of GetPluginWorkspace  GetPluginWorkspaceRequest
     * @return GetPluginWorkspaceResponse
     */
    CompletableFuture<GetPluginWorkspaceResponse> getPluginWorkspace(GetPluginWorkspaceRequest request);

    /**
     * @param request the request parameters of GetPolicy  GetPolicyRequest
     * @return GetPolicyResponse
     */
    CompletableFuture<GetPolicyResponse> getPolicy(GetPolicyRequest request);

    /**
     * @param request the request parameters of GetPolicyAttachment  GetPolicyAttachmentRequest
     * @return GetPolicyAttachmentResponse
     */
    CompletableFuture<GetPolicyAttachmentResponse> getPolicyAttachment(GetPolicyAttachmentRequest request);

    /**
     * @param request the request parameters of GetPortal  GetPortalRequest
     * @return GetPortalResponse
     */
    CompletableFuture<GetPortalResponse> getPortal(GetPortalRequest request);

    /**
     * @param request the request parameters of GetProduct  GetProductRequest
     * @return GetProductResponse
     */
    CompletableFuture<GetProductResponse> getProduct(GetProductRequest request);

    /**
     * @param request the request parameters of GetProductCategory  GetProductCategoryRequest
     * @return GetProductCategoryResponse
     */
    CompletableFuture<GetProductCategoryResponse> getProductCategory(GetProductCategoryRequest request);

    /**
     * @param request the request parameters of GetProductRef  GetProductRefRequest
     * @return GetProductRefResponse
     */
    CompletableFuture<GetProductRefResponse> getProductRef(GetProductRefRequest request);

    /**
     * @param request the request parameters of GetResourceOverview  GetResourceOverviewRequest
     * @return GetResourceOverviewResponse
     */
    CompletableFuture<GetResourceOverviewResponse> getResourceOverview(GetResourceOverviewRequest request);

    /**
     * @param request the request parameters of GetRiskNotification  GetRiskNotificationRequest
     * @return GetRiskNotificationResponse
     */
    CompletableFuture<GetRiskNotificationResponse> getRiskNotification(GetRiskNotificationRequest request);

    /**
     * <b>description</b> :
     * <p>This operation supports creating multiple services.</p>
     * 
     * @param request the request parameters of GetSecret  GetSecretRequest
     * @return GetSecretResponse
     */
    CompletableFuture<GetSecretResponse> getSecret(GetSecretRequest request);

    /**
     * <b>description</b> :
     * <p>The API supports creating multiple services.</p>
     * 
     * @param request the request parameters of GetSecretValue  GetSecretValueRequest
     * @return GetSecretValueResponse
     */
    CompletableFuture<GetSecretValueResponse> getSecretValue(GetSecretValueRequest request);

    /**
     * @param request the request parameters of GetService  GetServiceRequest
     * @return GetServiceResponse
     */
    CompletableFuture<GetServiceResponse> getService(GetServiceRequest request);

    /**
     * @param request the request parameters of GetSource  GetSourceRequest
     * @return GetSourceResponse
     */
    CompletableFuture<GetSourceResponse> getSource(GetSourceRequest request);

    /**
     * @param request the request parameters of GetTraceConfig  GetTraceConfigRequest
     * @return GetTraceConfigResponse
     */
    CompletableFuture<GetTraceConfigResponse> getTraceConfig(GetTraceConfigRequest request);

    /**
     * @param request the request parameters of HandleOidcCallback  HandleOidcCallbackRequest
     * @return HandleOidcCallbackResponse
     */
    CompletableFuture<HandleOidcCallbackResponse> handleOidcCallback(HandleOidcCallbackRequest request);

    /**
     * @param request the request parameters of ImportHttpApi  ImportHttpApiRequest
     * @return ImportHttpApiResponse
     */
    CompletableFuture<ImportHttpApiResponse> importHttpApi(ImportHttpApiRequest request);

    /**
     * @param request the request parameters of InitiateOidcAuth  InitiateOidcAuthRequest
     * @return InitiateOidcAuthResponse
     */
    CompletableFuture<InitiateOidcAuthResponse> initiateOidcAuth(InitiateOidcAuthRequest request);

    /**
     * @param request the request parameters of InstallPlugin  InstallPluginRequest
     * @return InstallPluginResponse
     */
    CompletableFuture<InstallPluginResponse> installPlugin(InstallPluginRequest request);

    /**
     * @param request the request parameters of InvokeAIAgent  InvokeAIAgentRequest
     * @return InvokeAIAgentResponse
     */
    CompletableFuture<InvokeAIAgentResponse> invokeAIAgent(InvokeAIAgentRequest request);

    ResponseIterable<InvokeAIAgentResponseBody> invokeAIAgentWithResponseIterable(InvokeAIAgentRequest request);

    /**
     * <b>description</b> :
     * <p>For each card in the list, mediaPricing provides metrics and optional tiers, while meta.usageWeights returns the configured itemized unit prices.</p>
     * 
     * @param request the request parameters of ListAiModelCards  ListAiModelCardsRequest
     * @return ListAiModelCardsResponse
     */
    CompletableFuture<ListAiModelCardsResponse> listAiModelCards(ListAiModelCardsRequest request);

    /**
     * @param request the request parameters of ListAiModelProviders  ListAiModelProvidersRequest
     * @return ListAiModelProvidersResponse
     */
    CompletableFuture<ListAiModelProvidersResponse> listAiModelProviders(ListAiModelProvidersRequest request);

    /**
     * <b>description</b> :
     * <p>Reads the configured itemized unit prices from the meta.usageWeights of each model card in the source. When pricingStatus is Pending, the prices are not yet synchronized. Use the version of the card when updating.</p>
     * 
     * @param request the request parameters of ListAiModelSourceModels  ListAiModelSourceModelsRequest
     * @return ListAiModelSourceModelsResponse
     */
    CompletableFuture<ListAiModelSourceModelsResponse> listAiModelSourceModels(ListAiModelSourceModelsRequest request);

    /**
     * @param request the request parameters of ListAiModelSources  ListAiModelSourcesRequest
     * @return ListAiModelSourcesResponse
     */
    CompletableFuture<ListAiModelSourcesResponse> listAiModelSources(ListAiModelSourcesRequest request);

    /**
     * @param request the request parameters of ListApiPathFieldTemplates  ListApiPathFieldTemplatesRequest
     * @return ListApiPathFieldTemplatesResponse
     */
    CompletableFuture<ListApiPathFieldTemplatesResponse> listApiPathFieldTemplates(ListApiPathFieldTemplatesRequest request);

    /**
     * @param request the request parameters of ListBatchExportTasks  ListBatchExportTasksRequest
     * @return ListBatchExportTasksResponse
     */
    CompletableFuture<ListBatchExportTasksResponse> listBatchExportTasks(ListBatchExportTasksRequest request);

    /**
     * @param request the request parameters of ListBatchImportTasks  ListBatchImportTasksRequest
     * @return ListBatchImportTasksResponse
     */
    CompletableFuture<ListBatchImportTasksResponse> listBatchImportTasks(ListBatchImportTasksRequest request);

    /**
     * @param request the request parameters of ListChatSessions  ListChatSessionsRequest
     * @return ListChatSessionsResponse
     */
    CompletableFuture<ListChatSessionsResponse> listChatSessions(ListChatSessionsRequest request);

    /**
     * @deprecated OpenAPI ListConsumerAuthorizationRules is deprecated  * @description This operation is deprecated. To query the list of consumer authorization rules, use QueryConsumerAuthorizationRules (GET /v1/authorization-rules) instead. Change consumerId in the original path to a query parameter with the same name, and use pageNumber and pageSize for pagination. Read the authorization rules for the current page from data.items, and read the total number of entries from data.totalSize.
     * 
     * @param request the request parameters of ListConsumerAuthorizationRules  ListConsumerAuthorizationRulesRequest
     * @return ListConsumerAuthorizationRulesResponse
     */
    @Deprecated
    CompletableFuture<ListConsumerAuthorizationRulesResponse> listConsumerAuthorizationRules(ListConsumerAuthorizationRulesRequest request);

    /**
     * @param request the request parameters of ListConsumerConsoleSummaries  ListConsumerConsoleSummariesRequest
     * @return ListConsumerConsoleSummariesResponse
     */
    CompletableFuture<ListConsumerConsoleSummariesResponse> listConsumerConsoleSummaries(ListConsumerConsoleSummariesRequest request);

    /**
     * @param request the request parameters of ListConsumerGroupConsumers  ListConsumerGroupConsumersRequest
     * @return ListConsumerGroupConsumersResponse
     */
    CompletableFuture<ListConsumerGroupConsumersResponse> listConsumerGroupConsumers(ListConsumerGroupConsumersRequest request);

    /**
     * <b>description</b> :
     * <p>Queries the quota rules directly bound to a specified consumer group without expanding the rules bound to individual consumers within the group. Returns an empty list if no direct binding exists.</p>
     * 
     * @param request the request parameters of ListConsumerGroupQuotaRules  ListConsumerGroupQuotaRulesRequest
     * @return ListConsumerGroupQuotaRulesResponse
     */
    CompletableFuture<ListConsumerGroupQuotaRulesResponse> listConsumerGroupQuotaRules(ListConsumerGroupQuotaRulesRequest request);

    /**
     * @param request the request parameters of ListConsumerGroups  ListConsumerGroupsRequest
     * @return ListConsumerGroupsResponse
     */
    CompletableFuture<ListConsumerGroupsResponse> listConsumerGroups(ListConsumerGroupsRequest request);

    /**
     * @param request the request parameters of ListConsumerModelCardGrants  ListConsumerModelCardGrantsRequest
     * @return ListConsumerModelCardGrantsResponse
     */
    CompletableFuture<ListConsumerModelCardGrantsResponse> listConsumerModelCardGrants(ListConsumerModelCardGrantsRequest request);

    /**
     * @param request the request parameters of ListConsumerQuotaRules  ListConsumerQuotaRulesRequest
     * @return ListConsumerQuotaRulesResponse
     */
    CompletableFuture<ListConsumerQuotaRulesResponse> listConsumerQuotaRules(ListConsumerQuotaRulesRequest request);

    /**
     * @param request the request parameters of ListConsumers  ListConsumersRequest
     * @return ListConsumersResponse
     */
    CompletableFuture<ListConsumersResponse> listConsumers(ListConsumersRequest request);

    /**
     * @param request the request parameters of ListDevelopers  ListDevelopersRequest
     * @return ListDevelopersResponse
     */
    CompletableFuture<ListDevelopersResponse> listDevelopers(ListDevelopersRequest request);

    /**
     * @param request the request parameters of ListDomains  ListDomainsRequest
     * @return ListDomainsResponse
     */
    CompletableFuture<ListDomainsResponse> listDomains(ListDomainsRequest request);

    /**
     * @deprecated OpenAPI ListEnvironments is deprecated  * @param request  the request parameters of ListEnvironments  ListEnvironmentsRequest
     * @return ListEnvironmentsResponse
     */
    @Deprecated
    CompletableFuture<ListEnvironmentsResponse> listEnvironments(ListEnvironmentsRequest request);

    /**
     * <b>description</b> :
     * <p>This operation supports creating multiple services.</p>
     * 
     * @param request the request parameters of ListExternalServices  ListExternalServicesRequest
     * @return ListExternalServicesResponse
     */
    CompletableFuture<ListExternalServicesResponse> listExternalServices(ListExternalServicesRequest request);

    /**
     * @param request the request parameters of ListGatewayAuthorizableSecurityGroups  ListGatewayAuthorizableSecurityGroupsRequest
     * @return ListGatewayAuthorizableSecurityGroupsResponse
     */
    CompletableFuture<ListGatewayAuthorizableSecurityGroupsResponse> listGatewayAuthorizableSecurityGroups(ListGatewayAuthorizableSecurityGroupsRequest request);

    /**
     * @param request the request parameters of ListGatewayAuthorizedSecurityGroupRules  ListGatewayAuthorizedSecurityGroupRulesRequest
     * @return ListGatewayAuthorizedSecurityGroupRulesResponse
     */
    CompletableFuture<ListGatewayAuthorizedSecurityGroupRulesResponse> listGatewayAuthorizedSecurityGroupRules(ListGatewayAuthorizedSecurityGroupRulesRequest request);

    /**
     * @param request the request parameters of ListGatewayErrorAccessLogs  ListGatewayErrorAccessLogsRequest
     * @return ListGatewayErrorAccessLogsResponse
     */
    CompletableFuture<ListGatewayErrorAccessLogsResponse> listGatewayErrorAccessLogs(ListGatewayErrorAccessLogsRequest request);

    /**
     * <b>description</b> :
     * <p>Queries the attribute parameter settings of a specified gateway and returns the configuration information of each parameter, such as the name, type, current value, and value range.</p>
     * 
     * @param request the request parameters of ListGatewayFeatures  ListGatewayFeaturesRequest
     * @return ListGatewayFeaturesResponse
     */
    CompletableFuture<ListGatewayFeaturesResponse> listGatewayFeatures(ListGatewayFeaturesRequest request);

    /**
     * @param request the request parameters of ListGatewayLoadBalancers  ListGatewayLoadBalancersRequest
     * @return ListGatewayLoadBalancersResponse
     */
    CompletableFuture<ListGatewayLoadBalancersResponse> listGatewayLoadBalancers(ListGatewayLoadBalancersRequest request);

    /**
     * <b>description</b> :
     * <p>Paginates results in descending order of operation time and record ID. The current add-on package retains all original operations when the cycle is reset. Original package records are not returned after a natural cycle transition or rebinding. An empty page is returned if no package currently exists.</p>
     * 
     * @param request the request parameters of ListGatewayQuotaRuleSubjectPackageOperations  ListGatewayQuotaRuleSubjectPackageOperationsRequest
     * @return ListGatewayQuotaRuleSubjectPackageOperationsResponse
     */
    CompletableFuture<ListGatewayQuotaRuleSubjectPackageOperationsResponse> listGatewayQuotaRuleSubjectPackageOperations(ListGatewayQuotaRuleSubjectPackageOperationsRequest request);

    /**
     * <b>description</b> :
     * <p>Queries the FinOps quota rules associated with a gateway.</p>
     * 
     * @param request the request parameters of ListGatewayQuotaRules  ListGatewayQuotaRulesRequest
     * @return ListGatewayQuotaRulesResponse
     */
    CompletableFuture<ListGatewayQuotaRulesResponse> listGatewayQuotaRules(ListGatewayQuotaRulesRequest request);

    /**
     * <b>description</b> :
     * <p>Retrieves historical events delivered by the current user\&quot;s dedicated Professional AI gateway to the user\&quot;s Simple Log Service (SLS). Standard user log delivery and corresponding indexes must be enabled. The query time range is a left-closed and right-open interval that spans no more than 31 days and cannot include future time. Uses maxResults and nextToken for cursor-based pagination. The results do not represent an online connection directory, and missing logs do not indicate that no calls occurred.</p>
     * 
     * @param request the request parameters of ListGatewayWebsocketEvents  ListGatewayWebsocketEventsRequest
     * @return ListGatewayWebsocketEventsResponse
     */
    CompletableFuture<ListGatewayWebsocketEventsResponse> listGatewayWebsocketEvents(ListGatewayWebsocketEventsRequest request);

    /**
     * @param request the request parameters of ListGateways  ListGatewaysRequest
     * @return ListGatewaysResponse
     */
    CompletableFuture<ListGatewaysResponse> listGateways(ListGatewaysRequest request);

    /**
     * @param request the request parameters of ListGlobalPolicies  ListGlobalPoliciesRequest
     * @return ListGlobalPoliciesResponse
     */
    CompletableFuture<ListGlobalPoliciesResponse> listGlobalPolicies(ListGlobalPoliciesRequest request);

    /**
     * @param request the request parameters of ListHiMarketConsumerSubscriptions  ListHiMarketConsumerSubscriptionsRequest
     * @return ListHiMarketConsumerSubscriptionsResponse
     */
    CompletableFuture<ListHiMarketConsumerSubscriptionsResponse> listHiMarketConsumerSubscriptions(ListHiMarketConsumerSubscriptionsRequest request);

    /**
     * @param request the request parameters of ListHiMarketConsumers  ListHiMarketConsumersRequest
     * @return ListHiMarketConsumersResponse
     */
    CompletableFuture<ListHiMarketConsumersResponse> listHiMarketConsumers(ListHiMarketConsumersRequest request);

    /**
     * <b>description</b> :
     * <p>Queries the API operations of a specified HTTP API. Supports filtering by request method, path prefix, and API operation name, and returns pagination information.</p>
     * 
     * @param request the request parameters of ListHttpApiOperations  ListHttpApiOperationsRequest
     * @return ListHttpApiOperationsResponse
     */
    CompletableFuture<ListHttpApiOperationsResponse> listHttpApiOperations(ListHttpApiOperationsRequest request);

    /**
     * @param request the request parameters of ListHttpApiRoutes  ListHttpApiRoutesRequest
     * @return ListHttpApiRoutesResponse
     */
    CompletableFuture<ListHttpApiRoutesResponse> listHttpApiRoutes(ListHttpApiRoutesRequest request);

    /**
     * @param request the request parameters of ListHttpApis  ListHttpApisRequest
     * @return ListHttpApisResponse
     */
    CompletableFuture<ListHttpApisResponse> listHttpApis(ListHttpApisRequest request);

    /**
     * @param request the request parameters of ListInstallableGateways  ListInstallableGatewaysRequest
     * @return ListInstallableGatewaysResponse
     */
    CompletableFuture<ListInstallableGatewaysResponse> listInstallableGateways(ListInstallableGatewaysRequest request);

    /**
     * @param request the request parameters of ListK8sClusterSources  ListK8sClusterSourcesRequest
     * @return ListK8sClusterSourcesResponse
     */
    CompletableFuture<ListK8sClusterSourcesResponse> listK8sClusterSources(ListK8sClusterSourcesRequest request);

    /**
     * @param request the request parameters of ListLogicalModels  ListLogicalModelsRequest
     * @return ListLogicalModelsResponse
     */
    CompletableFuture<ListLogicalModelsResponse> listLogicalModels(ListLogicalModelsRequest request);

    /**
     * @param request the request parameters of ListMcpProductTools  ListMcpProductToolsRequest
     * @return ListMcpProductToolsResponse
     */
    CompletableFuture<ListMcpProductToolsResponse> listMcpProductTools(ListMcpProductToolsRequest request);

    /**
     * <b>description</b> :
     * <p>This operation supports creating multiple services.</p>
     * 
     * @param request the request parameters of ListMcpServers  ListMcpServersRequest
     * @return ListMcpServersResponse
     */
    CompletableFuture<ListMcpServersResponse> listMcpServers(ListMcpServersRequest request);

    /**
     * @param request the request parameters of ListMigrationTasks  ListMigrationTasksRequest
     * @return ListMigrationTasksResponse
     */
    CompletableFuture<ListMigrationTasksResponse> listMigrationTasks(ListMigrationTasksRequest request);

    /**
     * @param request the request parameters of ListModelApis  ListModelApisRequest
     * @return ListModelApisResponse
     */
    CompletableFuture<ListModelApisResponse> listModelApis(ListModelApisRequest request);

    /**
     * <b>description</b> :
     * <p>Queries a list of model cards and returns the model name, provider identifier, source identifier, feature configuration, pricing information, available paths, and snapshots for each card. Supports filtering by model provider and gateway.</p>
     * 
     * @param request the request parameters of ListModelCards  ListModelCardsRequest
     * @return ListModelCardsResponse
     */
    CompletableFuture<ListModelCardsResponse> listModelCards(ListModelCardsRequest request);

    /**
     * @param request the request parameters of ListModelGroups  ListModelGroupsRequest
     * @return ListModelGroupsResponse
     */
    CompletableFuture<ListModelGroupsResponse> listModelGroups(ListModelGroupsRequest request);

    /**
     * @param request the request parameters of ListMseNacosSources  ListMseNacosSourcesRequest
     * @return ListMseNacosSourcesResponse
     */
    CompletableFuture<ListMseNacosSourcesResponse> listMseNacosSources(ListMseNacosSourcesRequest request);

    /**
     * @param request the request parameters of ListPluginAttachments  ListPluginAttachmentsRequest
     * @return ListPluginAttachmentsResponse
     */
    CompletableFuture<ListPluginAttachmentsResponse> listPluginAttachments(ListPluginAttachmentsRequest request);

    /**
     * <b>description</b> :
     * <p>This operation supports creating multiple services.</p>
     * 
     * @param request the request parameters of ListPluginClasses  ListPluginClassesRequest
     * @return ListPluginClassesResponse
     */
    CompletableFuture<ListPluginClassesResponse> listPluginClasses(ListPluginClassesRequest request);

    /**
     * <b>description</b> :
     * <p>Queries the list of Codeup organizations and the repositories under each organization for the current user, allowing custom plug-ins to select a hosted repository.</p>
     * 
     * @param request the request parameters of ListPluginRepositories  ListPluginRepositoriesRequest
     * @return ListPluginRepositoriesResponse
     */
    CompletableFuture<ListPluginRepositoriesResponse> listPluginRepositories(ListPluginRepositoriesRequest request);

    /**
     * @param request the request parameters of ListPluginWorkspace  ListPluginWorkspaceRequest
     * @return ListPluginWorkspaceResponse
     */
    CompletableFuture<ListPluginWorkspaceResponse> listPluginWorkspace(ListPluginWorkspaceRequest request);

    /**
     * @param request the request parameters of ListPlugins  ListPluginsRequest
     * @return ListPluginsResponse
     */
    CompletableFuture<ListPluginsResponse> listPlugins(ListPluginsRequest request);

    /**
     * <b>description</b> :
     * <p>Queries a list of policies. You can filter policies by mount point, environment, gateway, and system policy. Pagination information is returned.</p>
     * 
     * @param request the request parameters of ListPolicies  ListPoliciesRequest
     * @return ListPoliciesResponse
     */
    CompletableFuture<ListPoliciesResponse> listPolicies(ListPoliciesRequest request);

    /**
     * @param request the request parameters of ListPolicyClasses  ListPolicyClassesRequest
     * @return ListPolicyClassesResponse
     */
    CompletableFuture<ListPolicyClassesResponse> listPolicyClasses(ListPolicyClassesRequest request);

    /**
     * @param request the request parameters of ListPortalPublications  ListPortalPublicationsRequest
     * @return ListPortalPublicationsResponse
     */
    CompletableFuture<ListPortalPublicationsResponse> listPortalPublications(ListPortalPublicationsRequest request);

    /**
     * @param request the request parameters of ListPortals  ListPortalsRequest
     * @return ListPortalsResponse
     */
    CompletableFuture<ListPortalsResponse> listPortals(ListPortalsRequest request);

    /**
     * <b>description</b> :
     * <p>The API supports creating multiple services.</p>
     * 
     * @param request the request parameters of ListPrivateLinkSecurityGroups  ListPrivateLinkSecurityGroupsRequest
     * @return ListPrivateLinkSecurityGroupsResponse
     */
    CompletableFuture<ListPrivateLinkSecurityGroupsResponse> listPrivateLinkSecurityGroups(ListPrivateLinkSecurityGroupsRequest request);

    /**
     * @param request the request parameters of ListProductCategories  ListProductCategoriesRequest
     * @return ListProductCategoriesResponse
     */
    CompletableFuture<ListProductCategoriesResponse> listProductCategories(ListProductCategoriesRequest request);

    /**
     * @param request the request parameters of ListProductPublications  ListProductPublicationsRequest
     * @return ListProductPublicationsResponse
     */
    CompletableFuture<ListProductPublicationsResponse> listProductPublications(ListProductPublicationsRequest request);

    /**
     * @param request the request parameters of ListProductSubscriptions  ListProductSubscriptionsRequest
     * @return ListProductSubscriptionsResponse
     */
    CompletableFuture<ListProductSubscriptionsResponse> listProductSubscriptions(ListProductSubscriptionsRequest request);

    /**
     * @param request the request parameters of ListProducts  ListProductsRequest
     * @return ListProductsResponse
     */
    CompletableFuture<ListProductsResponse> listProducts(ListProductsRequest request);

    /**
     * @param request the request parameters of ListPublishableProducts  ListPublishableProductsRequest
     * @return ListPublishableProductsResponse
     */
    CompletableFuture<ListPublishableProductsResponse> listPublishableProducts(ListPublishableProductsRequest request);

    /**
     * @param request the request parameters of ListRiskCheckResults  ListRiskCheckResultsRequest
     * @return ListRiskCheckResultsResponse
     */
    CompletableFuture<ListRiskCheckResultsResponse> listRiskCheckResults(ListRiskCheckResultsRequest request);

    /**
     * <b>description</b> :
     * <p>The operation supports creating multiple services.</p>
     * 
     * @param request the request parameters of ListSecretReferences  ListSecretReferencesRequest
     * @return ListSecretReferencesResponse
     */
    CompletableFuture<ListSecretReferencesResponse> listSecretReferences(ListSecretReferencesRequest request);

    /**
     * <b>description</b> :
     * <p>The API operation supports creating multiple services.</p>
     * 
     * @param request the request parameters of ListSecrets  ListSecretsRequest
     * @return ListSecretsResponse
     */
    CompletableFuture<ListSecretsResponse> listSecrets(ListSecretsRequest request);

    /**
     * @param request the request parameters of ListServices  ListServicesRequest
     * @return ListServicesResponse
     */
    CompletableFuture<ListServicesResponse> listServices(ListServicesRequest request);

    /**
     * <b>description</b> :
     * <p>Queries the list of sources under a specified gateway. Supports filtering by source type and resource group, and returns pagination information and the association status of the sources.</p>
     * 
     * @param request the request parameters of ListSources  ListSourcesRequest
     * @return ListSourcesResponse
     */
    CompletableFuture<ListSourcesResponse> listSources(ListSourcesRequest request);

    /**
     * @param request the request parameters of ListSslCerts  ListSslCertsRequest
     * @return ListSslCertsResponse
     */
    CompletableFuture<ListSslCertsResponse> listSslCerts(ListSslCertsRequest request);

    /**
     * @param request the request parameters of ListSyncMCPServer  ListSyncMCPServerRequest
     * @return ListSyncMCPServerResponse
     */
    CompletableFuture<ListSyncMCPServerResponse> listSyncMCPServer(ListSyncMCPServerRequest request);

    /**
     * @param request the request parameters of ListTagResources  ListTagResourcesRequest
     * @return ListTagResourcesResponse
     */
    CompletableFuture<ListTagResourcesResponse> listTagResources(ListTagResourcesRequest request);

    /**
     * @param request the request parameters of ListZones  ListZonesRequest
     * @return ListZonesResponse
     */
    CompletableFuture<ListZonesResponse> listZones(ListZonesRequest request);

    /**
     * @param request the request parameters of LoginDeveloper  LoginDeveloperRequest
     * @return LoginDeveloperResponse
     */
    CompletableFuture<LoginDeveloperResponse> loginDeveloper(LoginDeveloperRequest request);

    /**
     * @param request the request parameters of LogoutDeveloper  LogoutDeveloperRequest
     * @return LogoutDeveloperResponse
     */
    CompletableFuture<LogoutDeveloperResponse> logoutDeveloper(LogoutDeveloperRequest request);

    /**
     * @param request the request parameters of PreviewAiModelSourceModelEndpoints  PreviewAiModelSourceModelEndpointsRequest
     * @return PreviewAiModelSourceModelEndpointsResponse
     */
    CompletableFuture<PreviewAiModelSourceModelEndpointsResponse> previewAiModelSourceModelEndpoints(PreviewAiModelSourceModelEndpointsRequest request);

    /**
     * @param request the request parameters of PreviewLogicalModelUpdate  PreviewLogicalModelUpdateRequest
     * @return PreviewLogicalModelUpdateResponse
     */
    CompletableFuture<PreviewLogicalModelUpdateResponse> previewLogicalModelUpdate(PreviewLogicalModelUpdateRequest request);

    /**
     * @param request the request parameters of PublishProduct  PublishProductRequest
     * @return PublishProductResponse
     */
    CompletableFuture<PublishProductResponse> publishProduct(PublishProductRequest request);

    /**
     * @param request the request parameters of QueryConsumerAuthorizationRules  QueryConsumerAuthorizationRulesRequest
     * @return QueryConsumerAuthorizationRulesResponse
     */
    CompletableFuture<QueryConsumerAuthorizationRulesResponse> queryConsumerAuthorizationRules(QueryConsumerAuthorizationRulesRequest request);

    /**
     * <b>description</b> :
     * <p>Adds quota only to the currently valid credit binding. Direct recharge example: {&quot;amount&quot;:&quot;20&quot;,&quot;clientToken&quot;:&quot;recharge-uuid-001&quot;}. Example for binding and period restriction during query: {&quot;amount&quot;:&quot;20&quot;,&quot;clientToken&quot;:&quot;recharge-uuid-002&quot;,&quot;rechargeContext&quot;:&quot;opaque-window-context&quot;}. Replace the example validation values with actual query values. If no validation value is provided and the period has expired or the binding has changed upon initial acceptance, the quota is added to the valid target at the time of acceptance. If a timeout occurs, retry with the original parameters and the original clientToken. A single accepted recharge increases the quota only once.</p>
     * 
     * @param request the request parameters of RechargeGatewayQuotaRuleSubjectPackage  RechargeGatewayQuotaRuleSubjectPackageRequest
     * @return RechargeGatewayQuotaRuleSubjectPackageResponse
     */
    CompletableFuture<RechargeGatewayQuotaRuleSubjectPackageResponse> rechargeGatewayQuotaRuleSubjectPackage(RechargeGatewayQuotaRuleSubjectPackageRequest request);

    /**
     * @param request the request parameters of RefreshPluginOAuthCode  RefreshPluginOAuthCodeRequest
     * @return RefreshPluginOAuthCodeResponse
     */
    CompletableFuture<RefreshPluginOAuthCodeResponse> refreshPluginOAuthCode(RefreshPluginOAuthCodeRequest request);

    /**
     * @param request the request parameters of RemoveConsumerAuthorizationRule  RemoveConsumerAuthorizationRuleRequest
     * @return RemoveConsumerAuthorizationRuleResponse
     */
    CompletableFuture<RemoveConsumerAuthorizationRuleResponse> removeConsumerAuthorizationRule(RemoveConsumerAuthorizationRuleRequest request);

    /**
     * <b>description</b> :
     * <p>This operation resets a quota throttling rule on a gateway. Note that this operation takes effect only on AI gateways of a version later than 2.1.21. The reset clears the historical usage of the consumption subjects associated with the rule.</p>
     * <blockquote>
     * <p>Recommended call logic:</p>
     * <ul>
     * <li><ol>
     * <li>Perform a dry run to check for rule conflicts.</li>
     * </ol>
     * </li>
     * <li><ul>
     * <li>Set dryRun=true.</li>
     * </ul>
     * </li>
     * <li><ul>
     * <li>The response returns a conflict preview that contains a conflictHash.</li>
     * </ul>
     * </li>
     * <li><ol start="2">
     * <li>Formally submit the request after confirmation.</li>
     * </ol>
     * </li>
     * <li><ul>
     * <li>If no conflicts exist: Set dryRun=false and overwrite=false.</li>
     * </ul>
     * </li>
     * <li><ul>
     * <li>If conflicts exist and you confirm to overwrite: Set dryRun=false, overwrite=true, and conflictHash=<the value returned in the previous step>.</li>
     * </ul>
     * </li>
     * </ul>
     * </blockquote>
     * 
     * @param request the request parameters of ResetGatewayQuotaRule  ResetGatewayQuotaRuleRequest
     * @return ResetGatewayQuotaRuleResponse
     */
    CompletableFuture<ResetGatewayQuotaRuleResponse> resetGatewayQuotaRule(ResetGatewayQuotaRuleRequest request);

    /**
     * @param request the request parameters of RestartGateway  RestartGatewayRequest
     * @return RestartGatewayResponse
     */
    CompletableFuture<RestartGatewayResponse> restartGateway(RestartGatewayRequest request);

    /**
     * @param request the request parameters of RetryLogicalModelDeployment  RetryLogicalModelDeploymentRequest
     * @return RetryLogicalModelDeploymentResponse
     */
    CompletableFuture<RetryLogicalModelDeploymentResponse> retryLogicalModelDeployment(RetryLogicalModelDeploymentRequest request);

    /**
     * <b>description</b> :
     * <p>Queries the currently active credentials for an AI service.</p>
     * 
     * @param request the request parameters of RevealServiceCredential  RevealServiceCredentialRequest
     * @return RevealServiceCredentialResponse
     */
    CompletableFuture<RevealServiceCredentialResponse> revealServiceCredential(RevealServiceCredentialRequest request);

    /**
     * @param request the request parameters of RevokeConsumerModelCardGrants  RevokeConsumerModelCardGrantsRequest
     * @return RevokeConsumerModelCardGrantsResponse
     */
    CompletableFuture<RevokeConsumerModelCardGrantsResponse> revokeConsumerModelCardGrants(RevokeConsumerModelCardGrantsRequest request);

    /**
     * @param request the request parameters of RunPluginPipeline  RunPluginPipelineRequest
     * @return RunPluginPipelineResponse
     */
    CompletableFuture<RunPluginPipelineResponse> runPluginPipeline(RunPluginPipelineRequest request);

    /**
     * @param request the request parameters of SubscribeProduct  SubscribeProductRequest
     * @return SubscribeProductResponse
     */
    CompletableFuture<SubscribeProductResponse> subscribeProduct(SubscribeProductRequest request);

    /**
     * <b>description</b> :
     * <h2>Before you begin</h2>
     * <p>Before you call this operation, complete the following preparations:</p>
     * <ol>
     * <li>Create a Nacos instance in Microservices Engine (MSE) and register an MCP server in the instance.</li>
     * <li>Call CreateSource to register a service source for the target gateway. Set the type parameter to MSE_NACOS and point it to the Nacos instance.</li>
     * <li>Call ListGateways to obtain the system default domain name ID (subDomainInfos[].domainId) of the gateway for the domainIds parameter.
     * After you complete the preceding steps, pass the gatewayId, domainIds, and namespace parameters to call this operation. This syncs the MCP servers in the specified namespace to the gateway.</li>
     * </ol>
     * 
     * @param request the request parameters of SyncMCPServers  SyncMCPServersRequest
     * @return SyncMCPServersResponse
     */
    CompletableFuture<SyncMCPServersResponse> syncMCPServers(SyncMCPServersRequest request);

    /**
     * @param request the request parameters of TagResources  TagResourcesRequest
     * @return TagResourcesResponse
     */
    CompletableFuture<TagResourcesResponse> tagResources(TagResourcesRequest request);

    /**
     * @param request the request parameters of UnDeployMcpServer  UnDeployMcpServerRequest
     * @return UnDeployMcpServerResponse
     */
    CompletableFuture<UnDeployMcpServerResponse> unDeployMcpServer(UnDeployMcpServerRequest request);

    /**
     * @param request the request parameters of UndeployHttpApi  UndeployHttpApiRequest
     * @return UndeployHttpApiResponse
     */
    CompletableFuture<UndeployHttpApiResponse> undeployHttpApi(UndeployHttpApiRequest request);

    /**
     * @param request the request parameters of UninstallPlugin  UninstallPluginRequest
     * @return UninstallPluginResponse
     */
    CompletableFuture<UninstallPluginResponse> uninstallPlugin(UninstallPluginRequest request);

    /**
     * @param request the request parameters of UnpublishProduct  UnpublishProductRequest
     * @return UnpublishProductResponse
     */
    CompletableFuture<UnpublishProductResponse> unpublishProduct(UnpublishProductRequest request);

    /**
     * @param request the request parameters of UntagResources  UntagResourcesRequest
     * @return UntagResourcesResponse
     */
    CompletableFuture<UntagResourcesResponse> untagResources(UntagResourcesRequest request);

    /**
     * <b>description</b> :
     * <p>This operation completely replaces the model card configuration. Before updating, call GetAiModelCard to retain the meta, features, and availablePaths that are still in use. Omitting meta clears the original multimodal unit prices and custom rules. When using meta.usageWeights, set the three token unit prices in credit to 0.</p>
     * 
     * @param request the request parameters of UpdateAiModelCard  UpdateAiModelCardRequest
     * @return UpdateAiModelCardResponse
     */
    CompletableFuture<UpdateAiModelCardResponse> updateAiModelCard(UpdateAiModelCardRequest request);

    /**
     * @param request the request parameters of UpdateAiModelProvider  UpdateAiModelProviderRequest
     * @return UpdateAiModelProviderResponse
     */
    CompletableFuture<UpdateAiModelProviderResponse> updateAiModelProvider(UpdateAiModelProviderRequest request);

    /**
     * @param request the request parameters of UpdateAiModelSource  UpdateAiModelSourceRequest
     * @return UpdateAiModelSourceResponse
     */
    CompletableFuture<UpdateAiModelSourceResponse> updateAiModelSource(UpdateAiModelSourceRequest request);

    /**
     * <b>description</b> :
     * <p>Use the version returned by GetAiModelSourceModel as expectedVersion. If meta is omitted, the original value is retained. If meta is submitted, it is replaced entirely. When adjusting prices, retain other metadata and custom rules, and confirm the synchronization status through pricingStatus.</p>
     * 
     * @param request the request parameters of UpdateAiModelSourceModel  UpdateAiModelSourceModelRequest
     * @return UpdateAiModelSourceModelResponse
     */
    CompletableFuture<UpdateAiModelSourceModelResponse> updateAiModelSourceModel(UpdateAiModelSourceModelRequest request);

    /**
     * <b>description</b> :
     * <p>Updates the name, description, and configuration of a specified policy, and mounts the policy to specified resources.</p>
     * 
     * @param request the request parameters of UpdateAndAttachPolicy  UpdateAndAttachPolicyRequest
     * @return UpdateAndAttachPolicyResponse
     */
    CompletableFuture<UpdateAndAttachPolicyResponse> updateAndAttachPolicy(UpdateAndAttachPolicyRequest request);

    /**
     * @param request the request parameters of UpdateAuthorizationRule  UpdateAuthorizationRuleRequest
     * @return UpdateAuthorizationRuleResponse
     */
    CompletableFuture<UpdateAuthorizationRuleResponse> updateAuthorizationRule(UpdateAuthorizationRuleRequest request);

    /**
     * @param request the request parameters of UpdateCategoryProducts  UpdateCategoryProductsRequest
     * @return UpdateCategoryProductsResponse
     */
    CompletableFuture<UpdateCategoryProductsResponse> updateCategoryProducts(UpdateCategoryProductsRequest request);

    /**
     * @param request the request parameters of UpdateConsumer  UpdateConsumerRequest
     * @return UpdateConsumerResponse
     */
    CompletableFuture<UpdateConsumerResponse> updateConsumer(UpdateConsumerRequest request);

    /**
     * @deprecated OpenAPI UpdateConsumerAuthorizationRule is deprecated  * @description This API operation has been replaced by UpdateAuthorizationRule. The new API path is /v1/authorization-rules/{consumerAuthorizationRuleId}. When you call the new API operation, you only need to provide consumerAuthorizationRuleId in the path and the resources array in the request body. The consumerId parameter is no longer required.
     * 
     * @param request the request parameters of UpdateConsumerAuthorizationRule  UpdateConsumerAuthorizationRuleRequest
     * @return UpdateConsumerAuthorizationRuleResponse
     */
    @Deprecated
    CompletableFuture<UpdateConsumerAuthorizationRuleResponse> updateConsumerAuthorizationRule(UpdateConsumerAuthorizationRuleRequest request);

    /**
     * @param request the request parameters of UpdateConsumerGroup  UpdateConsumerGroupRequest
     * @return UpdateConsumerGroupResponse
     */
    CompletableFuture<UpdateConsumerGroupResponse> updateConsumerGroup(UpdateConsumerGroupRequest request);

    /**
     * @param request the request parameters of UpdateDeveloperStatus  UpdateDeveloperStatusRequest
     * @return UpdateDeveloperStatusResponse
     */
    CompletableFuture<UpdateDeveloperStatusResponse> updateDeveloperStatus(UpdateDeveloperStatusRequest request);

    /**
     * <b>description</b> :
     * <p>Only sources of the <strong>container service</strong> type are allowed to update the listener Ingress configurations.</p>
     * 
     * @param request the request parameters of UpdateDomain  UpdateDomainRequest
     * @return UpdateDomainResponse
     */
    CompletableFuture<UpdateDomainResponse> updateDomain(UpdateDomainRequest request);

    /**
     * @deprecated OpenAPI UpdateEnvironment is deprecated  * @param request  the request parameters of UpdateEnvironment  UpdateEnvironmentRequest
     * @return UpdateEnvironmentResponse
     */
    @Deprecated
    CompletableFuture<UpdateEnvironmentResponse> updateEnvironment(UpdateEnvironmentRequest request);

    /**
     * @param request the request parameters of UpdateGatewayElasticPolicy  UpdateGatewayElasticPolicyRequest
     * @return UpdateGatewayElasticPolicyResponse
     */
    CompletableFuture<UpdateGatewayElasticPolicyResponse> updateGatewayElasticPolicy(UpdateGatewayElasticPolicyRequest request);

    /**
     * <b>description</b> :
     * <p>Updates the feature parameters of a specified gateway. You can specify the feature parameter to modify by its name and set its value.</p>
     * 
     * @param request the request parameters of UpdateGatewayFeature  UpdateGatewayFeatureRequest
     * @return UpdateGatewayFeatureResponse
     */
    CompletableFuture<UpdateGatewayFeatureResponse> updateGatewayFeature(UpdateGatewayFeatureRequest request);

    /**
     * @param request the request parameters of UpdateGatewayLoadBalancer  UpdateGatewayLoadBalancerRequest
     * @return UpdateGatewayLoadBalancerResponse
     */
    CompletableFuture<UpdateGatewayLoadBalancerResponse> updateGatewayLoadBalancer(UpdateGatewayLoadBalancerRequest request);

    /**
     * <b>description</b> :
     * <p>Updates the O&amp;M time window of a gateway. This feature is supported only by specific gateway types. If the current gateway does not support modifying the O&amp;M time window, the API returns 409 Conflict.GatewayNotSupportAutoMaintenance.</p>
     * 
     * @param request the request parameters of UpdateGatewayMaintenancePeriod  UpdateGatewayMaintenancePeriodRequest
     * @return UpdateGatewayMaintenancePeriodResponse
     */
    CompletableFuture<UpdateGatewayMaintenancePeriodResponse> updateGatewayMaintenancePeriod(UpdateGatewayMaintenancePeriodRequest request);

    /**
     * @deprecated OpenAPI UpdateGatewayName is deprecated  * @param request  the request parameters of UpdateGatewayName  UpdateGatewayNameRequest
     * @return UpdateGatewayNameResponse
     */
    @Deprecated
    CompletableFuture<UpdateGatewayNameResponse> updateGatewayName(UpdateGatewayNameRequest request);

    /**
     * <b>description</b> :
     * <p>This operation updates a quota rule on a gateway. Note that this operation takes effect only on AI gateways of versions later than 2.1.21. The update retains the historical usage of the consumers associated with the rule.</p>
     * <blockquote>
     * <p>Recommended call logic:</p>
     * <ul>
     * <li><ol>
     * <li>Perform a dry run to check for rule conflicts.</li>
     * </ol>
     * </li>
     * <li><ul>
     * <li>Set dryRun=true.</li>
     * </ul>
     * </li>
     * <li><ul>
     * <li>The response returns a conflict preview containing a conflictHash.</li>
     * </ul>
     * </li>
     * <li><ol start="2">
     * <li>Formally submit the request after confirmation.</li>
     * </ol>
     * </li>
     * <li><ul>
     * <li>No conflicts: Set dryRun=false and overwrite=false.</li>
     * </ul>
     * </li>
     * <li><ul>
     * <li>Conflicts exist and you confirm to overwrite: Set dryRun=false, overwrite=true, and conflictHash=<the value returned in the previous step>.</li>
     * </ul>
     * </li>
     * </ul>
     * </blockquote>
     * 
     * @param request the request parameters of UpdateGatewayQuotaRule  UpdateGatewayQuotaRuleRequest
     * @return UpdateGatewayQuotaRuleResponse
     */
    CompletableFuture<UpdateGatewayQuotaRuleResponse> updateGatewayQuotaRule(UpdateGatewayQuotaRuleRequest request);

    /**
     * <b>description</b> :
     * <p>This operation enables or disables a quota rule on a gateway. Note that this operation takes effect only for AI gateways of a version later than 2.1.21.</p>
     * 
     * @param request the request parameters of UpdateGatewayQuotaRuleStatus  UpdateGatewayQuotaRuleStatusRequest
     * @return UpdateGatewayQuotaRuleStatusResponse
     */
    CompletableFuture<UpdateGatewayQuotaRuleStatusResponse> updateGatewayQuotaRuleStatus(UpdateGatewayQuotaRuleStatusRequest request);

    /**
     * @param request the request parameters of UpdateHttpApi  UpdateHttpApiRequest
     * @return UpdateHttpApiResponse
     */
    CompletableFuture<UpdateHttpApiResponse> updateHttpApi(UpdateHttpApiRequest request);

    /**
     * @param request the request parameters of UpdateHttpApiOperation  UpdateHttpApiOperationRequest
     * @return UpdateHttpApiOperationResponse
     */
    CompletableFuture<UpdateHttpApiOperationResponse> updateHttpApiOperation(UpdateHttpApiOperationRequest request);

    /**
     * <b>description</b> :
     * <p>Updates the configurations of a specified HTTP API route, such as matching rules, backend services, domain names, and route-level policies.</p>
     * 
     * @param request the request parameters of UpdateHttpApiRoute  UpdateHttpApiRouteRequest
     * @return UpdateHttpApiRouteResponse
     */
    CompletableFuture<UpdateHttpApiRouteResponse> updateHttpApiRoute(UpdateHttpApiRouteRequest request);

    /**
     * @param request the request parameters of UpdateLogicalModel  UpdateLogicalModelRequest
     * @return UpdateLogicalModelResponse
     */
    CompletableFuture<UpdateLogicalModelResponse> updateLogicalModel(UpdateLogicalModelRequest request);

    /**
     * <b>description</b> :
     * <p>Only sources of the <strong>container service</strong> type are allowed to update the configurations of Ingress listeners.</p>
     * 
     * @param request the request parameters of UpdateMcpServer  UpdateMcpServerRequest
     * @return UpdateMcpServerResponse
     */
    CompletableFuture<UpdateMcpServerResponse> updateMcpServer(UpdateMcpServerRequest request);

    /**
     * @param request the request parameters of UpdateMigrationTask  UpdateMigrationTaskRequest
     * @return UpdateMigrationTaskResponse
     */
    CompletableFuture<UpdateMigrationTaskResponse> updateMigrationTask(UpdateMigrationTaskRequest request);

    /**
     * <b>description</b> :
     * <p>Updates the configuration of a specified model API, including the name, description, access prefix, domain names, inline policies, and model selection.</p>
     * 
     * @param request the request parameters of UpdateModelApi  UpdateModelApiRequest
     * @return UpdateModelApiResponse
     */
    CompletableFuture<UpdateModelApiResponse> updateModelApi(UpdateModelApiRequest request);

    /**
     * @param request the request parameters of UpdateModelConcurrencyLimit  UpdateModelConcurrencyLimitRequest
     * @return UpdateModelConcurrencyLimitResponse
     */
    CompletableFuture<UpdateModelConcurrencyLimitResponse> updateModelConcurrencyLimit(UpdateModelConcurrencyLimitRequest request);

    /**
     * @param request the request parameters of UpdateModelGroup  UpdateModelGroupRequest
     * @return UpdateModelGroupResponse
     */
    CompletableFuture<UpdateModelGroupResponse> updateModelGroup(UpdateModelGroupRequest request);

    /**
     * @param request the request parameters of UpdateModelRequestRateLimit  UpdateModelRequestRateLimitRequest
     * @return UpdateModelRequestRateLimitResponse
     */
    CompletableFuture<UpdateModelRequestRateLimitResponse> updateModelRequestRateLimit(UpdateModelRequestRateLimitRequest request);

    /**
     * @param request the request parameters of UpdateModelTokenRateLimit  UpdateModelTokenRateLimitRequest
     * @return UpdateModelTokenRateLimitResponse
     */
    CompletableFuture<UpdateModelTokenRateLimitResponse> updateModelTokenRateLimit(UpdateModelTokenRateLimitRequest request);

    /**
     * @param request the request parameters of UpdateNetworkAccess  UpdateNetworkAccessRequest
     * @return UpdateNetworkAccessResponse
     */
    CompletableFuture<UpdateNetworkAccessResponse> updateNetworkAccess(UpdateNetworkAccessRequest request);

    /**
     * @param request the request parameters of UpdatePluginAttachment  UpdatePluginAttachmentRequest
     * @return UpdatePluginAttachmentResponse
     */
    CompletableFuture<UpdatePluginAttachmentResponse> updatePluginAttachment(UpdatePluginAttachmentRequest request);

    /**
     * @param request the request parameters of UpdatePolicy  UpdatePolicyRequest
     * @return UpdatePolicyResponse
     */
    CompletableFuture<UpdatePolicyResponse> updatePolicy(UpdatePolicyRequest request);

    /**
     * @param request the request parameters of UpdatePortal  UpdatePortalRequest
     * @return UpdatePortalResponse
     */
    CompletableFuture<UpdatePortalResponse> updatePortal(UpdatePortalRequest request);

    /**
     * @param request the request parameters of UpdateProduct  UpdateProductRequest
     * @return UpdateProductResponse
     */
    CompletableFuture<UpdateProductResponse> updateProduct(UpdateProductRequest request);

    /**
     * @param request the request parameters of UpdateProductCategory  UpdateProductCategoryRequest
     * @return UpdateProductCategoryResponse
     */
    CompletableFuture<UpdateProductCategoryResponse> updateProductCategory(UpdateProductCategoryRequest request);

    /**
     * @param request the request parameters of UpdateRiskNotification  UpdateRiskNotificationRequest
     * @return UpdateRiskNotificationResponse
     */
    CompletableFuture<UpdateRiskNotificationResponse> updateRiskNotification(UpdateRiskNotificationRequest request);

    /**
     * <b>description</b> :
     * <p>Updates a secret. Only sources of the <strong>Container Service</strong> type are allowed to update Ingress listener configurations.</p>
     * 
     * @param request the request parameters of UpdateSecret  UpdateSecretRequest
     * @return UpdateSecretResponse
     */
    CompletableFuture<UpdateSecretResponse> updateSecret(UpdateSecretRequest request);

    /**
     * <b>description</b> :
     * <p>Updates the configuration of a specified service. Supports updating the service protocol, ports, health check configuration, AI service configuration, and upstream addresses.</p>
     * 
     * @param request the request parameters of UpdateService  UpdateServiceRequest
     * @return UpdateServiceResponse
     */
    CompletableFuture<UpdateServiceResponse> updateService(UpdateServiceRequest request);

    /**
     * @param request the request parameters of UpdateServiceVersion  UpdateServiceVersionRequest
     * @return UpdateServiceVersionResponse
     */
    CompletableFuture<UpdateServiceVersionResponse> updateServiceVersion(UpdateServiceVersionRequest request);

    /**
     * @param request the request parameters of UpgradeGateway  UpgradeGatewayRequest
     * @return UpgradeGatewayResponse
     */
    CompletableFuture<UpgradeGatewayResponse> upgradeGateway(UpgradeGatewayRequest request);

    /**
     * @param request the request parameters of VerifyMigrationTask  VerifyMigrationTaskRequest
     * @return VerifyMigrationTaskResponse
     */
    CompletableFuture<VerifyMigrationTaskResponse> verifyMigrationTask(VerifyMigrationTaskRequest request);

}
