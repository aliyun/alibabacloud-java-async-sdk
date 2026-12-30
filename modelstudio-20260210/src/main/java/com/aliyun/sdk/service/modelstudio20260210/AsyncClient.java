// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.modelstudio20260210;

import com.aliyun.core.utils.SdkAutoCloseable;
import com.aliyun.sdk.service.modelstudio20260210.models.*;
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
     * @param request the request parameters of AddOrganizationMember  AddOrganizationMemberRequest
     * @return AddOrganizationMemberResponse
     */
    CompletableFuture<AddOrganizationMemberResponse> addOrganizationMember(AddOrganizationMemberRequest request);

    /**
     * @param request the request parameters of BatchAssignSeats  BatchAssignSeatsRequest
     * @return BatchAssignSeatsResponse
     */
    CompletableFuture<BatchAssignSeatsResponse> batchAssignSeats(BatchAssignSeatsRequest request);

    /**
     * @param request the request parameters of BatchRevokeSeats  BatchRevokeSeatsRequest
     * @return BatchRevokeSeatsResponse
     */
    CompletableFuture<BatchRevokeSeatsResponse> batchRevokeSeats(BatchRevokeSeatsRequest request);

    /**
     * @param request the request parameters of CreateApiKey  CreateApiKeyRequest
     * @return CreateApiKeyResponse
     */
    CompletableFuture<CreateApiKeyResponse> createApiKey(CreateApiKeyRequest request);

    /**
     * <b>description</b> :
     * <p>A user can have only one valid invitation link.
     * If the user already has a valid invitation link, this operation returns the existing link.
     * To create a new link, call the RevokeTokenPlanInviteLink operation to invalidate the current link.
     * This operation returns only the generated token. The invitation link is concatenated in the following format: <code>https://{host}/accept-invite?token=[token]&amp;orgId=[orgId]</code>.</p>
     * <ul>
     * <li>For the China site, the host is tokenplan-enterprise.bailian.aliyunportal.com.</li>
     * <li>For the international site, the host is tokenplan-enterprise.modelstudio.aliyunportal.com.</li>
     * </ul>
     * 
     * @param request the request parameters of CreateTokenPlanInviteLink  CreateTokenPlanInviteLinkRequest
     * @return CreateTokenPlanInviteLinkResponse
     */
    CompletableFuture<CreateTokenPlanInviteLinkResponse> createTokenPlanInviteLink(CreateTokenPlanInviteLinkRequest request);

    /**
     * @param request the request parameters of CreateTokenPlanKey  CreateTokenPlanKeyRequest
     * @return CreateTokenPlanKeyResponse
     */
    CompletableFuture<CreateTokenPlanKeyResponse> createTokenPlanKey(CreateTokenPlanKeyRequest request);

    /**
     * @param request the request parameters of CreateWorkspace  CreateWorkspaceRequest
     * @return CreateWorkspaceResponse
     */
    CompletableFuture<CreateWorkspaceResponse> createWorkspace(CreateWorkspaceRequest request);

    /**
     * @param request the request parameters of DeleteApiKey  DeleteApiKeyRequest
     * @return DeleteApiKeyResponse
     */
    CompletableFuture<DeleteApiKeyResponse> deleteApiKey(DeleteApiKeyRequest request);

    /**
     * <b>description</b> :
     * <p>You can delete a workspace only if it meets the following conditional requirements:</p>
     * <ol>
     * <li>The workspace is not the default workspace.</li>
     * <li>The workspace is not used to purchase other services, such as AMB.</li>
     * <li>The workspace is not granted to Resource Access Management (RAM) users or RAM roles in permission management.</li>
     * <li>No resources exist in the workspace, such as API keys, model deployments, or knowledge bases.</li>
     * </ol>
     * 
     * @param request the request parameters of DeleteWorkspace  DeleteWorkspaceRequest
     * @return DeleteWorkspaceResponse
     */
    CompletableFuture<DeleteWorkspaceResponse> deleteWorkspace(DeleteWorkspaceRequest request);

    /**
     * <b>description</b> :
     * <p>You cannot disable an API key repeatedly.</p>
     * 
     * @param request the request parameters of DisableApiKey  DisableApiKeyRequest
     * @return DisableApiKeyResponse
     */
    CompletableFuture<DisableApiKeyResponse> disableApiKey(DisableApiKeyRequest request);

    /**
     * <b>description</b> :
     * <p>This operation performs a shutdown of log delivery of audit logs or inference logs for all models in a specified workspace.</p>
     * <h3>Before you begin</h3>
     * <p>The identity used to invoke the operation must have access permissions to the target workspace. Before the shutdown of audit logs, you must first perform a shutdown of inference logs for the same workspace.</p>
     * <h3>Usage notes</h3>
     * <ul>
     * <li>Currently, only <code>resourceType=model</code> and <code>resourceId=all</code> are supported.</li>
     * <li>If both audit logs and inference logs are enabled, invoke this operation with <code>telemetryType=InferenceLog</code> first, and then invoke it with <code>telemetryType=AuditLog</code>.</li>
     * <li>Repeated invocations with the same configuration after shutdown do not update the configuration again. However, concurrent changes may still return a fault indicating that status changes are too frequent.</li>
     * <li>This operation performs a shutdown of the log delivery configuration. The retention of historical logs is managed by the data retention policy in Simple Log Service.</li>
     * <li>After a successful invocation, you can query the configuration by using <code>GetTelemetrySettings</code>. To re-enable the configuration, invoke <code>EnableTelemetry</code>.</li>
     * </ul>
     * 
     * @param request the request parameters of DisableTelemetry  DisableTelemetryRequest
     * @return DisableTelemetryResponse
     */
    CompletableFuture<DisableTelemetryResponse> disableTelemetry(DisableTelemetryRequest request);

    /**
     * <b>description</b> :
     * <p>You cannot enable an API key multiple times.</p>
     * 
     * @param request the request parameters of EnableApiKey  EnableApiKeyRequest
     * @return EnableApiKeyResponse
     */
    CompletableFuture<EnableApiKeyResponse> enableApiKey(EnableApiKeyRequest request);

    /**
     * <b>description</b> :
     * <p><em>Make sure that you fully understand the <a href="https://www.alibabacloud.com/help/en/sls/billing-overview/">Billable methods and pricing</a> of Simple Log Service before you invoke this operation.</em>*
     * This operation enables model log telemetry for a specified workspace and configures log delivery to a log storage instance after initialization.
     * The following telemetry types are supported:</p>
     * <ul>
     * <li><strong>Model audit logs</strong>: Records information such as the request identity, model name, duration, invocation status, and usage of model invocations.</li>
     * <li><strong>Model inference logs</strong>: Records the input and output information of model invocations.</li>
     * </ul>
     * <h3>Before you begin</h3>
     * <ol>
     * <li>Simple Log Service is activated, and the service-linked role for Simple Log Service is authorized.</li>
     * <li>The caller has access permissions to the target workspace.</li>
     * <li>You have called <code>InitTelemetryStoreInstance</code> to initialize the storage instance for the corresponding log type, and confirmed that <code>instanceStatus</code> is <code>Ready</code> by calling <code>GetTelemetryStoreInstance</code>.</li>
     * <li>Before enabling inference logs, you must first enable audit logs for the same workspace.
     * The mapping between the log types of this operation and the storage instance operations is as follows:<table>
     * <thead>
     * <tr>
     * <th><code>telemetryType</code> of this operation</th>
     * <th><code>serviceType</code> of the storage instance operation</th>
     * </tr>
     * </thead>
     * <tbody><tr>
     * <td><code>AuditLog</code></td>
     * <td><code>ModelAuditLog</code></td>
     * </tr>
     * <tr>
     * <td><code>InferenceLog</code></td>
     * <td><code>ModelInferenceLog</code></td>
     * </tr>
     * </tbody></table>
     * </li>
     * </ol>
     * <h3>Usage notes</h3>
     * <ul>
     * <li>Currently, log delivery can only be enabled for all models in the target workspace. <code>resourceType</code> must be set to <code>model</code>, and <code>resourceId</code> must be set to <code>all</code>.</li>
     * <li>You must call this operation separately to enable audit logs and inference logs.</li>
     * <li>Repeated calls with the same configuration that is already enabled do not update the configuration again. Concurrent changes may still return an error indicating that the status changes too frequently.</li>
     * <li>After a successful call, you can query the telemetry settings by calling <code>GetTelemetrySettings</code> and disable log delivery by calling <code>DisableTelemetry</code>.</li>
     * </ul>
     * 
     * @param request the request parameters of EnableTelemetry  EnableTelemetryRequest
     * @return EnableTelemetryResponse
     */
    CompletableFuture<EnableTelemetryResponse> enableTelemetry(EnableTelemetryRequest request);

    /**
     * @param request the request parameters of GetApiKey  GetApiKeyRequest
     * @return GetApiKeyResponse
     */
    CompletableFuture<GetApiKeyResponse> getApiKey(GetApiKeyRequest request);

    /**
     * @param request the request parameters of GetBillingOverview  GetBillingOverviewRequest
     * @return GetBillingOverviewResponse
     */
    CompletableFuture<GetBillingOverviewResponse> getBillingOverview(GetBillingOverviewRequest request);

    /**
     * @param request the request parameters of GetBillingTrend  GetBillingTrendRequest
     * @return GetBillingTrendResponse
     */
    CompletableFuture<GetBillingTrendResponse> getBillingTrend(GetBillingTrendRequest request);

    /**
     * <b>description</b> :
     * <p>Retrieves the details of a specified organization by using the organization ID.</p>
     * 
     * @param request the request parameters of GetOrganization  GetOrganizationRequest
     * @return GetOrganizationResponse
     */
    CompletableFuture<GetOrganizationResponse> getOrganization(GetOrganizationRequest request);

    /**
     * @param request the request parameters of GetOrganizationMemberSeatStats  GetOrganizationMemberSeatStatsRequest
     * @return GetOrganizationMemberSeatStatsResponse
     */
    CompletableFuture<GetOrganizationMemberSeatStatsResponse> getOrganizationMemberSeatStats(GetOrganizationMemberSeatStatsRequest request);

    /**
     * @param request the request parameters of GetSubscriptionSeatDetails  GetSubscriptionSeatDetailsRequest
     * @return GetSubscriptionSeatDetailsResponse
     */
    CompletableFuture<GetSubscriptionSeatDetailsResponse> getSubscriptionSeatDetails(GetSubscriptionSeatDetailsRequest request);

    /**
     * @param request the request parameters of GetSubscriptionStats  GetSubscriptionStatsRequest
     * @return GetSubscriptionStatsResponse
     */
    CompletableFuture<GetSubscriptionStatsResponse> getSubscriptionStats(GetSubscriptionStatsRequest request);

    /**
     * <b>description</b> :
     * <p>This operation queries the observability configurations for model audit logs or inference logs of the current account.</p>
     * <h3>Query scope</h3>
     * <ul>
     * <li>resourceType currently supports only <code>model</code>. resourceIds currently supports only <code>[&quot;all&quot;]</code>.</li>
     * <li>If a sub-workspace ID is used, only the configurations of that workspace are returned.</li>
     * <li>If a main workspace ID is used, configurations of multiple workspaces under the account may be returned. Refer to the workspaceId in each record.</li>
     * <li>Use telemetryType=AuditLog to query audit logs and telemetryType=InferenceLog to query inference logs.</li>
     * </ul>
     * <h3>Result description</h3>
     * <p>This operation returns the saved observability settings. It does not perform storage initialization or toggle operations, nor does it check the actual delivery status of Simple Log Service (SLS) or CloudMonitor (CMS) in real time. If no matching configuration is found, data: [] is returned. An empty array is not equivalent to returning a <code>disable</code> record.
     * telemetryStatus=<code>enable</code> indicates that the configuration is enabled, and <code>disable</code> indicates that the configuration is disabled. To verify the storage readiness, call GetTelemetryStoreInstance.</p>
     * 
     * @param request the request parameters of GetTelemetrySettings  GetTelemetrySettingsRequest
     * @return GetTelemetrySettingsResponse
     */
    CompletableFuture<GetTelemetrySettingsResponse> getTelemetrySettings(GetTelemetrySettingsRequest request);

    /**
     * <b>description</b> :
     * <p>Queries the activation status of Simple Log Service and the observability storage instance status for the log type associated with the current account. This operation does not create a new observability storage instance or enable log delivery for the workspace.</p>
     * <h3>Prerequisites and sharing scope</h3>
     * <ul>
     * <li>The caller has workspace access permissions and has completed the authorization of the service-linked role for Simple Log Service.</li>
     * <li>Model log storage instances are shared by account, current service region, and log type. The <code>workspaceId</code> is used for authentication and call context, and does not mean that each workspace has an independent storage instance.</li>
     * <li><code>serviceType=ModelAuditLog</code> corresponds to model audit logs. <code>ModelInferenceLog</code> corresponds to model inference logs.</li>
     * </ul>
     * <h3>Response status</h3>
     * <p>If Simple Log Service is not activated, the operation can still return <code>success=true</code> and <code>serviceOpenStatus=false</code>. In this case, the instance status and instance information may be empty. Activate Simple Log Service first.
     * If Simple Log Service is activated, determine the instance status based on <code>instanceStatus</code>:</p>
     * <table>
     * <thead>
     * <tr>
     * <th>instanceStatus</th>
     * <th>Meaning</th>
     * <th>Recommended action</th>
     * </tr>
     * </thead>
     * <tbody><tr>
     * <td><code>NotExist</code></td>
     * <td>No storage instance is found.</td>
     * <td>Call <code>InitTelemetryStoreInstance</code> to initialize the instance.</td>
     * </tr>
     * <tr>
     * <td><code>NotReady</code></td>
     * <td>The instance is being initialized or is temporarily unavailable for queries.</td>
     * <td>Retry the query later.</td>
     * </tr>
     * <tr>
     * <td><code>Ready</code></td>
     * <td>The storage instance is ready.</td>
     * <td>Call <code>EnableTelemetry</code> to enable log delivery.</td>
     * </tr>
     * <tr>
     * <td><code>success=true</code> only indicates that the current query is successful. It does not mean that the instance is ready or that log delivery is enabled. To check the log delivery switch, call <code>GetTelemetrySettings</code>.</td>
     * <td></td>
     * <td></td>
     * </tr>
     * </tbody></table>
     * 
     * @param request the request parameters of GetTelemetryStoreInstance  GetTelemetryStoreInstanceRequest
     * @return GetTelemetryStoreInstanceResponse
     */
    CompletableFuture<GetTelemetryStoreInstanceResponse> getTelemetryStoreInstance(GetTelemetryStoreInstanceRequest request);

    /**
     * <b>description</b> :
     * <p>Retrieves the account information from the TokenPlan management platform when logged on.</p>
     * 
     * @param request the request parameters of GetTokenPlanAccountDetail  GetTokenPlanAccountDetailRequest
     * @return GetTokenPlanAccountDetailResponse
     */
    CompletableFuture<GetTokenPlanAccountDetailResponse> getTokenPlanAccountDetail(GetTokenPlanAccountDetailRequest request);

    /**
     * <b>description</b> :
     * <p>This operation returns only the generated token and expiration time. The invitation link is concatenated in the following format: <code>https://{host}/accept-invite?token=[token]&amp;orgId=[orgId]</code>.</p>
     * <ul>
     * <li>For the China site, the host is tokenplan-enterprise.bailian.aliyunportal.com.</li>
     * <li>For the international site, the host is tokenplan-enterprise.modelstudio.aliyunportal.com.</li>
     * </ul>
     * 
     * @param request the request parameters of GetTokenPlanInviteLink  GetTokenPlanInviteLinkRequest
     * @return GetTokenPlanInviteLinkResponse
     */
    CompletableFuture<GetTokenPlanInviteLinkResponse> getTokenPlanInviteLink(GetTokenPlanInviteLinkRequest request);

    /**
     * @param request the request parameters of GetTokenPlanOrgInviteConfig  GetTokenPlanOrgInviteConfigRequest
     * @return GetTokenPlanOrgInviteConfigResponse
     */
    CompletableFuture<GetTokenPlanOrgInviteConfigResponse> getTokenPlanOrgInviteConfig(GetTokenPlanOrgInviteConfigRequest request);

    /**
     * <b>description</b> :
     * <p><em>Before you invoke this operation, make sure that you fully understand the <a href="https://www.alibabacloud.com/help/en/sls/billing-overview/">Billable methods and pricing</a> of Simple Log Service (SLS).</em>*
     * Initializes the observability storage instance for the specified log type of the current account. If the instance is ready, the current instance status is returned. If initialization is required, the corresponding storage resources are created or prepared. After initialization, you must invoke <code>EnableTelemetry</code> to enable log delivery for the workspace.</p>
     * <h3>Prerequisites and sharing scope</h3>
     * <ul>
     * <li>The caller has workspace access permissions and has completed the authorization of the service-linked role for Simple Log Service.</li>
     * <li>Activate Simple Log Service first. This operation does not activate Simple Log Service on your behalf.</li>
     * <li>Model log storage instances are shared by account, current service region, and log type. The <code>workspaceId</code> is used for authentication and call context, and does not mean that each workspace has an independent storage instance.</li>
     * <li><code>serviceType=ModelAuditLog</code> corresponds to model audit logs. <code>ModelInferenceLog</code> corresponds to model inference logs. The two log types must be initialized separately.</li>
     * </ul>
     * <h3>Status and What to do next</h3>
     * <p>If Simple Log Service is not activated, the operation can return a Normal response with <code>success=true</code> and <code>serviceOpenStatus=false</code>. The instance status and instance information may be empty. Activate Simple Log Service first.</p>
     * <table>
     * <thead>
     * <tr>
     * <th>instanceStatus</th>
     * <th>Meaning</th>
     * <th>Recommended operation</th>
     * </tr>
     * </thead>
     * <tbody><tr>
     * <td><code>NotExist</code></td>
     * <td>No storage instance is found.</td>
     * <td>Invoke <code>InitTelemetryStoreInstance</code> to initialize the instance.</td>
     * </tr>
     * <tr>
     * <td><code>NotReady</code></td>
     * <td>The instance is in initialization or is temporarily unqueryable.</td>
     * <td>Query again later.</td>
     * </tr>
     * <tr>
     * <td><code>Ready</code></td>
     * <td>The storage instance is ready.</td>
     * <td>Invoke <code>EnableTelemetry</code> to enable delivery.</td>
     * </tr>
     * <tr>
     * <td>Initialization may not be completed within a single invoke. If <code>NotReady</code> is returned, invoke <code>GetTelemetryStoreInstance</code> later to query the status, and then invoke <code>EnableTelemetry</code> after the status becomes <code>Ready</code>. If a ready instance already exists, repeated invokes return the existing instance status.</td>
     * <td></td>
     * <td></td>
     * </tr>
     * <tr>
     * <td><code>success=true</code> indicates that the current request is processed successfully. It does not indicate that the instance is ready or that log delivery for the workspace is enabled.</td>
     * <td></td>
     * <td></td>
     * </tr>
     * </tbody></table>
     * 
     * @param request the request parameters of InitTelemetryStoreInstance  InitTelemetryStoreInstanceRequest
     * @return InitTelemetryStoreInstanceResponse
     */
    CompletableFuture<InitTelemetryStoreInstanceResponse> initTelemetryStoreInstance(InitTelemetryStoreInstanceRequest request);

    /**
     * @param request the request parameters of ListApiKeys  ListApiKeysRequest
     * @return ListApiKeysResponse
     */
    CompletableFuture<ListApiKeysResponse> listApiKeys(ListApiKeysRequest request);

    /**
     * @param request the request parameters of ListModelLimits  ListModelLimitsRequest
     * @return ListModelLimitsResponse
     */
    CompletableFuture<ListModelLimitsResponse> listModelLimits(ListModelLimitsRequest request);

    /**
     * <b>description</b> :
     * <h2>Request description</h2>
     * <ul>
     * <li>Specify the workspace to query by using <code>workspaceId</code> (required and cannot be empty).</li>
     * <li>Uses token-based pagination: <code>nextToken</code> is a string offset and is not required for the first page. The default value of <code>maxResults</code> is 20. If the value exceeds the upper limit, the <code>InvalidParameter.maxResults</code> error is returned.</li>
     * <li><code>authorizationScope</code> controls the query dimension: <code>AUTHORIZED</code> specifies models that are authorized for the specified action, and <code>AUTHORIZABLE</code> specifies all authorizable directories.</li>
     * <li><code>modelAction</code> specifies the authorization action dimension. Currently, only <code>INFERENCE</code> is supported. If this parameter is left empty, the default value <code>INFERENCE</code> is used.</li>
     * <li><code>filter</code> supports filtering by <code>name</code> (fuzzy match for model and name) or <code>model</code> (exact match for a single model).</li>
     * <li>Returns <code>TokenBasedPage</code>, which contains the authorization status (inference, fine-tuning, and deployment) and throttling information for each model.</li>
     * </ul>
     * 
     * @param request the request parameters of ListModelPermissions  ListModelPermissionsRequest
     * @return ListModelPermissionsResponse
     */
    CompletableFuture<ListModelPermissionsResponse> listModelPermissions(ListModelPermissionsRequest request);

    /**
     * @param request the request parameters of ListModels  ListModelsRequest
     * @return ListModelsResponse
     */
    CompletableFuture<ListModelsResponse> listModels(ListModelsRequest request);

    /**
     * @param request the request parameters of ListOrganizationMembers  ListOrganizationMembersRequest
     * @return ListOrganizationMembersResponse
     */
    CompletableFuture<ListOrganizationMembersResponse> listOrganizationMembers(ListOrganizationMembersRequest request);

    /**
     * @param request the request parameters of ListSubscriptionSharedPackages  ListSubscriptionSharedPackagesRequest
     * @return ListSubscriptionSharedPackagesResponse
     */
    CompletableFuture<ListSubscriptionSharedPackagesResponse> listSubscriptionSharedPackages(ListSubscriptionSharedPackagesRequest request);

    /**
     * @param request the request parameters of ListWorkspaces  ListWorkspacesRequest
     * @return ListWorkspacesResponse
     */
    CompletableFuture<ListWorkspacesResponse> listWorkspaces(ListWorkspacesRequest request);

    /**
     * @param request the request parameters of QueryPayAsYouGoQuotaRule  QueryPayAsYouGoQuotaRuleRequest
     * @return QueryPayAsYouGoQuotaRuleResponse
     */
    CompletableFuture<QueryPayAsYouGoQuotaRuleResponse> queryPayAsYouGoQuotaRule(QueryPayAsYouGoQuotaRuleRequest request);

    /**
     * @param request the request parameters of RemoveOrganizationMember  RemoveOrganizationMemberRequest
     * @return RemoveOrganizationMemberResponse
     */
    CompletableFuture<RemoveOrganizationMemberResponse> removeOrganizationMember(RemoveOrganizationMemberRequest request);

    /**
     * <b>description</b> :
     * <p>Only the API key changes. The API key ID remains unchanged.</p>
     * 
     * @param request the request parameters of ResetApiKey  ResetApiKeyRequest
     * @return ResetApiKeyResponse
     */
    CompletableFuture<ResetApiKeyResponse> resetApiKey(ResetApiKeyRequest request);

    /**
     * @param request the request parameters of RevokeTokenPlanInviteLink  RevokeTokenPlanInviteLinkRequest
     * @return RevokeTokenPlanInviteLinkResponse
     */
    CompletableFuture<RevokeTokenPlanInviteLinkResponse> revokeTokenPlanInviteLink(RevokeTokenPlanInviteLinkRequest request);

    /**
     * <b>description</b> :
     * <p>Only the API key changes. The API key ID remains unchanged.</p>
     * 
     * @param request the request parameters of RotateTokenPlanKey  RotateTokenPlanKeyRequest
     * @return RotateTokenPlanKeyResponse
     */
    CompletableFuture<RotateTokenPlanKeyResponse> rotateTokenPlanKey(RotateTokenPlanKeyRequest request);

    /**
     * @param request the request parameters of SetPayAsYouGoQuotaRule  SetPayAsYouGoQuotaRuleRequest
     * @return SetPayAsYouGoQuotaRuleResponse
     */
    CompletableFuture<SetPayAsYouGoQuotaRuleResponse> setPayAsYouGoQuotaRule(SetPayAsYouGoQuotaRuleRequest request);

    /**
     * @param request the request parameters of SetTokenPlanOrgInviteConfig  SetTokenPlanOrgInviteConfigRequest
     * @return SetTokenPlanOrgInviteConfigResponse
     */
    CompletableFuture<SetTokenPlanOrgInviteConfigResponse> setTokenPlanOrgInviteConfig(SetTokenPlanOrgInviteConfigRequest request);

    /**
     * @param request the request parameters of UpdateApiKey  UpdateApiKeyRequest
     * @return UpdateApiKeyResponse
     */
    CompletableFuture<UpdateApiKeyResponse> updateApiKey(UpdateApiKeyRequest request);

    /**
     * @param request the request parameters of UpdateModelLimits  UpdateModelLimitsRequest
     * @return UpdateModelLimitsResponse
     */
    CompletableFuture<UpdateModelLimitsResponse> updateModelLimits(UpdateModelLimitsRequest request);

    /**
     * @param request the request parameters of UpdateModelPermissions  UpdateModelPermissionsRequest
     * @return UpdateModelPermissionsResponse
     */
    CompletableFuture<UpdateModelPermissionsResponse> updateModelPermissions(UpdateModelPermissionsRequest request);

    /**
     * @param request the request parameters of UpdateOrganization  UpdateOrganizationRequest
     * @return UpdateOrganizationResponse
     */
    CompletableFuture<UpdateOrganizationResponse> updateOrganization(UpdateOrganizationRequest request);

    /**
     * @param request the request parameters of UpdateOrganizationMember  UpdateOrganizationMemberRequest
     * @return UpdateOrganizationMemberResponse
     */
    CompletableFuture<UpdateOrganizationMemberResponse> updateOrganizationMember(UpdateOrganizationMemberRequest request);

}
