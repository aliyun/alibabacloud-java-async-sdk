// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.winnexo20260512;

import com.aliyun.core.http.*;
import com.aliyun.sdk.service.winnexo20260512.models.*;
import darabonba.core.sse.SSEHttpResponseHandler;
import darabonba.core.utils.*;
import com.aliyun.sdk.gateway.pop.*;
import darabonba.core.*;
import darabonba.core.async.*;
import darabonba.core.sync.*;
import darabonba.core.client.*;

import java.util.concurrent.CompletableFuture;


/**
 * <p>Main client.</p>
 */
public final class DefaultAsyncClient implements AsyncClient {

    protected final String product;
    protected final String version;
    protected final String endpointRule;
    protected final java.util.Map<String, String> endpointMap;
    protected final TeaRequest REQUEST;
    protected final TeaAsyncHandler handler;

    protected DefaultAsyncClient(ClientConfiguration configuration) {
        this.handler = new TeaAsyncHandler(configuration);
        this.product = "WinNexo";
        this.version = "2026-05-12";
        this.endpointRule = "regional";
        this.endpointMap = new java.util.HashMap<>();
        this.REQUEST = TeaRequest.create().setProduct(product).setEndpointRule(endpointRule).setEndpointMap(endpointMap).setVersion(version);
    }

    @Override
    public void close() {
        this.handler.close();
    }

    /**
     * <b>description</b> :
     * <p>Incrementally binds digital employees that the caller is authorized to use to the workspace. Already bound items are not included in the affected count.</p>
     * 
     * @param request the request parameters of AddCollaborationGroupAgents  AddCollaborationGroupAgentsRequest
     * @return AddCollaborationGroupAgentsResponse
     */
    @Override
    public CompletableFuture<AddCollaborationGroupAgentsResponse> addCollaborationGroupAgents(AddCollaborationGroupAgentsRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("AddCollaborationGroupAgents").setMethod(HttpMethod.POST).setPathRegex("/openapi/addCollaborationGroupAgents").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(AddCollaborationGroupAgentsResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<AddCollaborationGroupAgentsResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Adds real users in the current tenant as regular members in batches and returns the number of members that are actually added.</p>
     * 
     * @param request the request parameters of AddCollaborationGroupMembers  AddCollaborationGroupMembersRequest
     * @return AddCollaborationGroupMembersResponse
     */
    @Override
    public CompletableFuture<AddCollaborationGroupMembersResponse> addCollaborationGroupMembers(AddCollaborationGroupMembersRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("AddCollaborationGroupMembers").setMethod(HttpMethod.POST).setPathRegex("/openapi/addCollaborationGroupMembers").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(AddCollaborationGroupMembersResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<AddCollaborationGroupMembersResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <h2>Request description</h2>
     * <ul>
     * <li>This operation supports the batch addition of members by providing a user group ID and one or more user IDs.</li>
     * <li>Duplicate items in the user ID list do not cause faults. The system automatically processes the list to ensure that each user is added only once.</li>
     * <li>The invoker must have the required permissions to execute this operation.</li>
     * <li>This API operation is suitable for scenarios where you need to quickly manage team structures or adjust access control policy.</li>
     * </ul>
     * 
     * @param request the request parameters of AddUserGroupMembers  AddUserGroupMembersRequest
     * @return AddUserGroupMembersResponse
     */
    @Override
    public CompletableFuture<AddUserGroupMembersResponse> addUserGroupMembers(AddUserGroupMembersRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("AddUserGroupMembers").setMethod(HttpMethod.POST).setPathRegex("/openapi/addUserGroupMembers").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(AddUserGroupMembersResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<AddUserGroupMembersResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Invalidates to-do items in bulk by a list of IDs. No error is reported for completed or non-existent items to ensure idempotence.</p>
     * 
     * @param request the request parameters of BatchCancelTodos  BatchCancelTodosRequest
     * @return BatchCancelTodosResponse
     */
    @Override
    public CompletableFuture<BatchCancelTodosResponse> batchCancelTodos(BatchCancelTodosRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("BatchCancelTodos").setMethod(HttpMethod.POST).setPathRegex("/openapi/batchCancelTodos").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(BatchCancelTodosResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<BatchCancelTodosResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Schedules, pauses, resumes, or deletes work items in batches for valid members. A failure of a single item does not roll back other items.</p>
     * 
     * @param request the request parameters of BatchOperateWorkItems  BatchOperateWorkItemsRequest
     * @return BatchOperateWorkItemsResponse
     */
    @Override
    public CompletableFuture<BatchOperateWorkItemsResponse> batchOperateWorkItems(BatchOperateWorkItemsRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("BatchOperateWorkItems").setMethod(HttpMethod.POST).setPathRegex("/openapi/batchOperateWorkItems").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(BatchOperateWorkItemsResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<BatchOperateWorkItemsResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Idempotently removes favorites based on three independent dimensions: graphName, operatingObjectName, and objectType. A single request accepts an array of 1 to 200 items. Each item must be a non-empty string up to 128 characters in length. The server validates the input, preserves the original order, and removes duplicates. Requests are rejected if they contain non-string values, exceed the maximum length, or exceed the array limit. Deletion, item-level status updates, and the calculation of the remaining valid count are performed within the same transaction. To safely remove all favorites, you must also call ClearOperatingObjectFavorites to clear historical, missing, or permission-hidden records that are invisible in the list, and then read the data back to confirm that the total count is 0.</p>
     * 
     * @param request the request parameters of BatchRemoveOperatingObjectFavorites  BatchRemoveOperatingObjectFavoritesRequest
     * @return BatchRemoveOperatingObjectFavoritesResponse
     */
    @Override
    public CompletableFuture<BatchRemoveOperatingObjectFavoritesResponse> batchRemoveOperatingObjectFavorites(BatchRemoveOperatingObjectFavoritesRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("BatchRemoveOperatingObjectFavorites").setMethod(HttpMethod.POST).setPathRegex("/openapi/batchRemoveOperatingObjectFavorites").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(BatchRemoveOperatingObjectFavoritesResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<BatchRemoveOperatingObjectFavoritesResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Cancels to-do items. If the to-do item specified by todoId does not exist, a 404 error is returned. For batch cancellations by workItemId, the system makes a best effort to cancel the items.</p>
     * 
     * @param request the request parameters of CancelTodo  CancelTodoRequest
     * @return CancelTodoResponse
     */
    @Override
    public CompletableFuture<CancelTodoResponse> cancelTodo(CancelTodoRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("CancelTodo").setMethod(HttpMethod.POST).setPathRegex("/openapi/cancelTodo").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(CancelTodoResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<CancelTodoResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Requires the APP/VIEW permission for checking your own resources, and the APP/MANAGE permission for checking resources on behalf of others.</p>
     * 
     * @param request the request parameters of CheckAppResourcePermission  CheckAppResourcePermissionRequest
     * @return CheckAppResourcePermissionResponse
     */
    @Override
    public CompletableFuture<CheckAppResourcePermissionResponse> checkAppResourcePermission(CheckAppResourcePermissionRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("CheckAppResourcePermission").setMethod(HttpMethod.POST).setPathRegex("/openapi/checkAppResourcePermission").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(CheckAppResourcePermissionResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<CheckAppResourcePermissionResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Reuses constant-time service queries after authenticating applications in batches.</p>
     * 
     * @param request the request parameters of CheckAppResourcePermissionsBatch  CheckAppResourcePermissionsBatchRequest
     * @return CheckAppResourcePermissionsBatchResponse
     */
    @Override
    public CompletableFuture<CheckAppResourcePermissionsBatchResponse> checkAppResourcePermissionsBatch(CheckAppResourcePermissionsBatchRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("CheckAppResourcePermissionsBatch").setMethod(HttpMethod.POST).setPathRegex("/openapi/checkAppResourcePermissionsBatch").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(CheckAppResourcePermissionsBatchResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<CheckAppResourcePermissionsBatchResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * @param request the request parameters of CheckHealth  CheckHealthRequest
     * @return CheckHealthResponse
     */
    @Override
    public CompletableFuture<CheckHealthResponse> checkHealth(CheckHealthRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("CheckHealth").setMethod(HttpMethod.GET).setPathRegex("/openapi/checkHealth").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(CheckHealthResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<CheckHealthResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Manages personal or specified writing collaboration workspace memory based on the authenticated user. The workspace mode inherits active member permissions.</p>
     * 
     * @param request the request parameters of ClearAutoMemory  ClearAutoMemoryRequest
     * @return ClearAutoMemoryResponse
     */
    @Override
    public CompletableFuture<ClearAutoMemoryResponse> clearAutoMemory(ClearAutoMemoryRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("ClearAutoMemory").setMethod(HttpMethod.POST).setPathRegex("/openapi/clearAutoMemory").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(ClearAutoMemoryResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<ClearAutoMemoryResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Clears all persistent follow records of the current calling user based on three independent dimensions: graphName, operatingObjectName, and objectType. This includes historical, MISSING, and permission-hidden records that are invisible in lists. The operation does not return the IDs of invisible objects and verifies that the remaining physical records are zero within the same transaction.</p>
     * 
     * @param request the request parameters of ClearOperatingObjectFavorites  ClearOperatingObjectFavoritesRequest
     * @return ClearOperatingObjectFavoritesResponse
     */
    @Override
    public CompletableFuture<ClearOperatingObjectFavoritesResponse> clearOperatingObjectFavorites(ClearOperatingObjectFavoritesRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("ClearOperatingObjectFavorites").setMethod(HttpMethod.POST).setPathRegex("/openapi/clearOperatingObjectFavorites").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(ClearOperatingObjectFavoritesResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<ClearOperatingObjectFavoritesResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Closes to-do items in batches by workflow. This operation targets all PENDING to-do items of the specified workflow run in the workspace and is idempotent.</p>
     * 
     * @param request the request parameters of CloseWorkflowTodos  CloseWorkflowTodosRequest
     * @return CloseWorkflowTodosResponse
     */
    @Override
    public CompletableFuture<CloseWorkflowTodosResponse> closeWorkflowTodos(CloseWorkflowTodosRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("CloseWorkflowTodos").setMethod(HttpMethod.POST).setPathRegex("/openapi/closeWorkflowTodos").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(CloseWorkflowTodosResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<CloseWorkflowTodosResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Freezes the currently valid and completed direct model history of the source session for replication into a new work session, while retaining the source session. For hybrid sessions, the system performs a transform only on the direct history. Ordinary work history or old history with only display records is not included. The transform scope is not limited by directMaxHistoryRounds. The transform itself does not initiate a chat or run a skill. If you invoke the operation repeatedly for the same source session to query or continue the same transform, it produces at most one successful target. After success, the system always returns the original target, and subsequent messages in the source session do not trigger automatic synchronization. Only status=succeeded indicates that the target is ready for use. When the status is processing, continue to query using the same source sessionId. You cannot send messages to, fork, or share a target that is not yet ready. Returns SourceBusy if the source session is generating, NoConvertibleHistory if there is no valid model history, and ConvertedTargetUnavailable if a successful target has been deleted or its history cannot be recovered. The target is not rebuilt. Only ordinary sessions that are operable by the user and have work permissions are allowed. The system will deny restricted sources such as group_shared, task_follow_up, skill_follow_up, and skill_output_backfill. Backend view permissions do not grant transform rights.</p>
     * 
     * @param request the request parameters of ConvertDirectConversationToWork  ConvertDirectConversationToWorkRequest
     * @return ConvertDirectConversationToWorkResponse
     */
    @Override
    public CompletableFuture<ConvertDirectConversationToWorkResponse> convertDirectConversationToWork(ConvertDirectConversationToWorkRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("ConvertDirectConversationToWork").setMethod(HttpMethod.POST).setPathRegex("/openapi/convertDirectConversationToWork").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(ConvertDirectConversationToWorkResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<ConvertDirectConversationToWorkResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Retrieves the to-do badge counts for the current user, including the number of pending and unread items.</p>
     * 
     * @param request the request parameters of CountTodos  CountTodosRequest
     * @return CountTodosResponse
     */
    @Override
    public CompletableFuture<CountTodosResponse> countTodos(CountTodosRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("CountTodos").setMethod(HttpMethod.POST).setPathRegex("/openapi/countTodos").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(CountTodosResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<CountTodosResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Creates a digital employee based on business configurations and returns the digital employee ID. The creator is granted usage and management permissions, and can query the details by ID later.</p>
     * 
     * @param request the request parameters of CreateAgent  CreateAgentRequest
     * @return CreateAgentResponse
     */
    @Override
    public CompletableFuture<CreateAgentResponse> createAgent(CreateAgentRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("CreateAgent").setMethod(HttpMethod.POST).setPathRegex("/openapi/createAgent").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(CreateAgentResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<CreateAgentResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <h2>Request description</h2>
     * <p>Creates a platform announcement. The calling identity must be mapped to a real platform user in the system O&amp;M tenant and have the announcement management permission.</p>
     * <ul>
     * <li><code>priority</code>: the importance of the announcement. Valid values: URGENT, IMPORTANT, and GENERAL.</li>
     * <li><code>targetTenantIds</code> / <code>targetRoleCodes</code>: used only when the corresponding target mode is SPECIFIED. Pass the values as a JSON array.</li>
     * <li><code>effectiveStart</code> / <code>effectiveEnd</code>: the time in ISO 8601 format with a time zone.</li>
     * <li><code>publishNow</code>: if set to true, the announcement is published immediately after creation. Otherwise, it is saved as a draft.</li>
     * </ul>
     * 
     * @param request the request parameters of CreateAnnouncement  CreateAnnouncementRequest
     * @return CreateAnnouncementResponse
     */
    @Override
    public CompletableFuture<CreateAnnouncementResponse> createAnnouncement(CreateAnnouncementRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("CreateAnnouncement").setMethod(HttpMethod.POST).setPathRegex("/openapi/createAnnouncement").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(CreateAnnouncementResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<CreateAnnouncementResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Binds initial digital employees and optional human members. The creator automatically becomes the primary administrator, and the initial scope version is 0.</p>
     * 
     * @param request the request parameters of CreateCollaborationGroup  CreateCollaborationGroupRequest
     * @return CreateCollaborationGroupResponse
     */
    @Override
    public CompletableFuture<CreateCollaborationGroupResponse> createCollaborationGroup(CreateCollaborationGroupRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("CreateCollaborationGroup").setMethod(HttpMethod.POST).setPathRegex("/openapi/createCollaborationGroup").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(CreateCollaborationGroupResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<CreateCollaborationGroupResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * @param request the request parameters of CreateConversation  CreateConversationRequest
     * @return CreateConversationResponse
     */
    @Override
    public CompletableFuture<CreateConversationResponse> createConversation(CreateConversationRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("CreateConversation").setMethod(HttpMethod.POST).setPathRegex("/openapi/createConversation").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(CreateConversationResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<CreateConversationResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Registers a purely custom organization to subsequently push the department tree by using syncOrgStructure.
     *     Registration logic:
     *     1. Validates the corpId format (must start with a lowercase letter or digit, be 3 to 64 characters in length, and can contain hyphens).
     *     2. Delegates the registration to OrgSyncAuthorizedService, which performs permission validation and checks for uniqueness within the tenant.
     *     3. Returns the registration result.
     *     Note: Purely custom organizations support only department tree synchronization and do not support member relationship synchronization.</p>
     * 
     * @param request the request parameters of CreateCustomOrg  CreateCustomOrgRequest
     * @return CreateCustomOrgResponse
     */
    @Override
    public CompletableFuture<CreateCustomOrgResponse> createCustomOrg(CreateCustomOrgRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("CreateCustomOrg").setMethod(HttpMethod.POST).setPathRegex("/openapi/createCustomOrg").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(CreateCustomOrgResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<CreateCustomOrgResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Creates a free exploration work item and a group topic consistent with the page, and configures digital employees and the visibility scope. This operation does not send messages or execute automatically. It is not idempotent. If a timeout occurs, query queryWorkItemFeed first.</p>
     * 
     * @param request the request parameters of CreateFreeExplorationWorkItem  CreateFreeExplorationWorkItemRequest
     * @return CreateFreeExplorationWorkItemResponse
     */
    @Override
    public CompletableFuture<CreateFreeExplorationWorkItemResponse> createFreeExplorationWorkItem(CreateFreeExplorationWorkItemRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("CreateFreeExplorationWorkItem").setMethod(HttpMethod.POST).setPathRegex("/openapi/createFreeExplorationWorkItem").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(CreateFreeExplorationWorkItemResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<CreateFreeExplorationWorkItemResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Creates a semantic graph by using OpenAPI (synchronously creates a placeholder record with version 0.0.0) and binds a data source during creation.
     *     Content editing is performed by using the personal draft API, and official publishing is performed in the product console.
     *     Business orchestration:
     *     1. Permission verification: verifies semantic management permissions for personal tokens, and allows deployment or system-level tokens.
     *     2. Synchronously writes an active placeholder record to the database (schemaVersion is fixed to 0.0.0) and binds the data source. History is not written, and runtime reconstruction is not triggered.
     *     3. The graph content is subsequently edited through personal drafts and officially published in the console.
     *     Error codes:
     *     - ERR.GraphSchema.GraphNameInvalid: The graph name is invalid.
     *     - ERR.GraphSchema.GraphNameDuplicated: The graph name already exists.
     *     - ERR.GraphSchema.DisplayNameInvalid: The display name is invalid or duplicated.
     *     - ERR.GraphDataSource.*: The data source does not exist or cannot be bound because it is not of the RDB type.</p>
     * 
     * @param request the request parameters of CreateGraph  CreateGraphRequest
     * @return CreateGraphResponse
     */
    @Override
    public CompletableFuture<CreateGraphResponse> createGraph(CreateGraphRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("CreateGraph").setMethod(HttpMethod.POST).setPathRegex("/openapi/createGraph").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(CreateGraphResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<CreateGraphResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <h2>Request description</h2>
     * <ul>
     * <li>Connects a specified DingTalk group chat to the group knowledge base that the caller has joined.</li>
     * <li>The resource type is fixed to ALI_DING, the scope is fixed to GROUP, and the owning user is parsed from the gateway authentication identity.</li>
     * <li>groupId, chatId, and historyStartTime are required.</li>
     * <li>You can configure the subsequent synchronization frequency for updateFrequency by using preset or a five-part cron expression.</li>
     * <li>The server verifies the group membership of the caller, the directory permissions of the target group, and the uniqueness of the chatId within the scope.</li>
     * </ul>
     * 
     * @param request the request parameters of CreateGroupAliDingChat  CreateGroupAliDingChatRequest
     * @return CreateGroupAliDingChatResponse
     */
    @Override
    public CompletableFuture<CreateGroupAliDingChatResponse> createGroupAliDingChat(CreateGroupAliDingChatRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("CreateGroupAliDingChat").setMethod(HttpMethod.POST).setPathRegex("/openapi/createGroupAliDingChat").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(CreateGroupAliDingChatResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<CreateGroupAliDingChatResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Allows valid members to import documents into the physical directory of a workspace. Uses the fixed ALI_DING/Vacuum channel. You can query the document status after the asynchronous request is accepted.</p>
     * 
     * @param request the request parameters of CreateGroupAliDingDoc  CreateGroupAliDingDocRequest
     * @return CreateGroupAliDingDocResponse
     */
    @Override
    public CompletableFuture<CreateGroupAliDingDocResponse> createGroupAliDingDoc(CreateGroupAliDingDocRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("CreateGroupAliDingDoc").setMethod(HttpMethod.POST).setPathRegex("/openapi/createGroupAliDingDoc").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(CreateGroupAliDingDocResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<CreateGroupAliDingDocResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <h2>Request description</h2>
     * <ul>
     * <li>Connects a specified standard DingTalk group chat to the group knowledge base that the caller has joined.</li>
     * <li>The resource type is fixed to DINGTALK, the scope is fixed to GROUP, and the owning user is parsed from the gateway authentication identity.</li>
     * <li>groupId, chatId, and historyStartTime are required.</li>
     * <li>You can configure the subsequent synchronization frequency for updateFrequency by using preset or a five-part cron expression.</li>
     * <li>The server verifies the group member identity of the caller and the target group directory permissions. The same group chat can be created as different sources.</li>
     * </ul>
     * 
     * @param request the request parameters of CreateGroupDingtalkChat  CreateGroupDingtalkChatRequest
     * @return CreateGroupDingtalkChatResponse
     */
    @Override
    public CompletableFuture<CreateGroupDingtalkChatResponse> createGroupDingtalkChat(CreateGroupDingtalkChatRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("CreateGroupDingtalkChat").setMethod(HttpMethod.POST).setPathRegex("/openapi/createGroupDingtalkChat").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(CreateGroupDingtalkChatResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<CreateGroupDingtalkChatResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Valid workspace members can create physical subdirectories. If the parent directory is omitted or set to root, the internal root is used and created lazily on the first attempt. The parent directory must belong to the current workspace.</p>
     * 
     * @param request the request parameters of CreateGroupDirectory  CreateGroupDirectoryRequest
     * @return CreateGroupDirectoryResponse
     */
    @Override
    public CompletableFuture<CreateGroupDirectoryResponse> createGroupDirectory(CreateGroupDirectoryRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("CreateGroupDirectory").setMethod(HttpMethod.POST).setPathRegex("/openapi/createGroupDirectory").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(CreateGroupDirectoryResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<CreateGroupDirectoryResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>A trusted platform user acts as a Lark connector user. After workspace authentication is passed, data is collected asynchronously. The frontend queries the actual status by retrieving the details.</p>
     * 
     * @param request the request parameters of CreateGroupFeishuChat  CreateGroupFeishuChatRequest
     * @return CreateGroupFeishuChatResponse
     */
    @Override
    public CompletableFuture<CreateGroupFeishuChatResponse> createGroupFeishuChat(CreateGroupFeishuChatRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("CreateGroupFeishuChat").setMethod(HttpMethod.POST).setPathRegex("/openapi/createGroupFeishuChat").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(CreateGroupFeishuChatResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<CreateGroupFeishuChatResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <h2>Request description\n\nFixed to <code>ONLINE_DOC + FEISHU + GROUP</code>. <code>groupId</code> is required. If <code>directoryId</code> is omitted, the root directory of the group knowledge base is used. Group membership and directory write permissions are verified by the backend.</h2>
     * 
     * @param request the request parameters of CreateGroupFeishuDoc  CreateGroupFeishuDocRequest
     * @return CreateGroupFeishuDocResponse
     */
    @Override
    public CompletableFuture<CreateGroupFeishuDocResponse> createGroupFeishuDoc(CreateGroupFeishuDocRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("CreateGroupFeishuDoc").setMethod(HttpMethod.POST).setPathRegex("/openapi/createGroupFeishuDoc").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(CreateGroupFeishuDocResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<CreateGroupFeishuDocResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>First use getSourceUploadSignature to complete a local file PUT, then submit the fileRecordId of the current tenant\&quot;s own SOURCE/OSS. The file path and name are read by the server and fixed as FILE/LOCAL/GROUP. Writable members can write to the physical directory of the space; when directoryId is omitted or set to root, the space root is used. Returns the creation result; subsequent parsing status requires a query.</p>
     * 
     * @param request the request parameters of CreateGroupFile  CreateGroupFileRequest
     * @return CreateGroupFileResponse
     */
    @Override
    public CompletableFuture<CreateGroupFileResponse> createGroupFile(CreateGroupFileRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("CreateGroupFile").setMethod(HttpMethod.POST).setPathRegex("/openapi/createGroupFile").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(CreateGroupFileResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<CreateGroupFileResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Allows valid members to collect web pages into the physical directory of a workspace. Uses a fixed PUBLIC_URL or GROUP and the getGroupSource operation to query the backend status.</p>
     * 
     * @param request the request parameters of CreateGroupPublicUrl  CreateGroupPublicUrlRequest
     * @return CreateGroupPublicUrlResponse
     */
    @Override
    public CompletableFuture<CreateGroupPublicUrlResponse> createGroupPublicUrl(CreateGroupPublicUrlRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("CreateGroupPublicUrl").setMethod(HttpMethod.POST).setPathRegex("/openapi/createGroupPublicUrl").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(CreateGroupPublicUrlResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<CreateGroupPublicUrlResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Allows valid workspace members to upload plain text to a physical directory. The type is fixed to TEXT or GROUP. If directoryId or root is omitted, the workspace root is resolved. The body and final name follow the provider processing rules. The response returns the actual status and real directory, which does not indicate that the resolution is complete.</p>
     * 
     * @param request the request parameters of CreateGroupText  CreateGroupTextRequest
     * @return CreateGroupTextResponse
     */
    @Override
    public CompletableFuture<CreateGroupTextResponse> createGroupText(CreateGroupTextRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("CreateGroupText").setMethod(HttpMethod.POST).setPathRegex("/openapi/createGroupText").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(CreateGroupTextResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<CreateGroupTextResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <h2>Request description</h2>
     * <ul>
     * <li>This operation adds an Ali Ding online document to a specified enterprise knowledge base.</li>
     * <li>The caller must have the DEVELOPMENT_KB_MANAGE feature permission.</li>
     * <li>Set source_type to ONLINE_DOC, platform to ALI_DING, and scope to TENANT.</li>
     * <li>If directoryId is not provided, the document is bound to the root directory of the current digital employee by default. If provided, it must be a valid directory ID under the current tenant.</li>
     * <li>The filePublicUrl parameter is required and specifies the public access URL of the Ali Ding online document to be uploaded.</li>
     * <li>Optional parameters include operatingObjectName (digital employee name), description (resource description), knowledgeId (knowledge base ID), and sourceTags (resource tags).</li>
     * <li>A successful response returns information about the newly created resource, such as sourceId, name, status, directoryId, and creation time.</li>
     * </ul>
     * 
     * @param request the request parameters of CreateKnowledgeBaseAliDingDoc  CreateKnowledgeBaseAliDingDocRequest
     * @return CreateKnowledgeBaseAliDingDocResponse
     */
    @Override
    public CompletableFuture<CreateKnowledgeBaseAliDingDocResponse> createKnowledgeBaseAliDingDoc(CreateKnowledgeBaseAliDingDocRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("CreateKnowledgeBaseAliDingDoc").setMethod(HttpMethod.POST).setPathRegex("/openapi/createKnowledgeBaseAlidingDoc").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(CreateKnowledgeBaseAliDingDocResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<CreateKnowledgeBaseAliDingDocResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <h2>Request description</h2>
     * <ul>
     * <li>This operation allows users with the DEVELOPMENT_KB_MANAGE permission to create a new category for the enterprise knowledge base.</li>
     * <li>You can specify a parent category ID during creation. If not specified, the new category is mounted directly under the root directory of the enterprise knowledge base.</li>
     * <li>The system automatically checks for issues such as name conflicts and directory depth limits.</li>
     * <li>The tenant_id and user_id are obtained only through the authenticated identity. Even if provided in the request body, they are ignored.</li>
     * <li>Ensure that the provided parentDirectoryId, if any, belongs to the current tenant.</li>
     * </ul>
     * 
     * @param request the request parameters of CreateKnowledgeBaseDirectory  CreateKnowledgeBaseDirectoryRequest
     * @return CreateKnowledgeBaseDirectoryResponse
     */
    @Override
    public CompletableFuture<CreateKnowledgeBaseDirectoryResponse> createKnowledgeBaseDirectory(CreateKnowledgeBaseDirectoryRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("CreateKnowledgeBaseDirectory").setMethod(HttpMethod.POST).setPathRegex("/openapi/createKnowledgeBaseDirectory").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(CreateKnowledgeBaseDirectoryResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<CreateKnowledgeBaseDirectoryResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <h2>Request description\n\nFixed to <code>ONLINE_DOC + FEISHU + TENANT</code>. <code>directoryId</code> is required. To invoke this operation, you must have the enterprise knowledge base feature permissions and the knowledge base management permissions for the target knowledge base.</h2>
     * 
     * @param request the request parameters of CreateKnowledgeBaseFeishuDoc  CreateKnowledgeBaseFeishuDocRequest
     * @return CreateKnowledgeBaseFeishuDocResponse
     */
    @Override
    public CompletableFuture<CreateKnowledgeBaseFeishuDocResponse> createKnowledgeBaseFeishuDoc(CreateKnowledgeBaseFeishuDocRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("CreateKnowledgeBaseFeishuDoc").setMethod(HttpMethod.POST).setPathRegex("/openapi/createKnowledgeBaseFeishuDoc").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(CreateKnowledgeBaseFeishuDocResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<CreateKnowledgeBaseFeishuDocResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <h2>Request description</h2>
     * <ul>
     * <li>This operation uploads a file to the enterprise knowledge base.</li>
     * <li>You must have the DEVELOPMENT_KB_MANAGE feature permission to call this API operation.</li>
     * <li>When uploading a file, you must provide the Object Storage Service (OSS) persistence URL of the file (filePath).</li>
     * <li>Optional parameters include the public access URL and the original file name to improve the completeness of the file information.</li>
     * <li>If directoryId is specified, the file is placed in the specified directory of the enterprise knowledge base. Otherwise, the file is bound to the default root directory of the current digital employee.</li>
     * <li>You can use sourceTags to add tags to resources for subsequent management and retrieval.</li>
     * <li>This operation triggers billing for unstructured data parsing (UNSTRUCTURED_PARSE). Make sure that your account balance is sufficient.</li>
     * </ul>
     * 
     * @param request the request parameters of CreateKnowledgeBaseFile  CreateKnowledgeBaseFileRequest
     * @return CreateKnowledgeBaseFileResponse
     */
    @Override
    public CompletableFuture<CreateKnowledgeBaseFileResponse> createKnowledgeBaseFile(CreateKnowledgeBaseFileRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("CreateKnowledgeBaseFile").setMethod(HttpMethod.POST).setPathRegex("/openapi/createKnowledgeBaseFile").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(CreateKnowledgeBaseFileResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<CreateKnowledgeBaseFileResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <h2>Request description\n\nThe scope is fixed to <code>PUBLIC_URL + TENANT</code>, and the user is determined by the trusted OpenAPI identity. A successful creation only indicates that the request is accepted. You can invoke the getKnowledgeBaseSource operation to query the background ingestion status. The <code>directoryId</code> parameter is required, and the caller must have knowledge base management permissions for the target knowledge base.</h2>
     * 
     * @param request the request parameters of CreateKnowledgeBasePublicUrl  CreateKnowledgeBasePublicUrlRequest
     * @return CreateKnowledgeBasePublicUrlResponse
     */
    @Override
    public CompletableFuture<CreateKnowledgeBasePublicUrlResponse> createKnowledgeBasePublicUrl(CreateKnowledgeBasePublicUrlRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("CreateKnowledgeBasePublicUrl").setMethod(HttpMethod.POST).setPathRegex("/openapi/createKnowledgeBasePublicUrl").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(CreateKnowledgeBasePublicUrlResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<CreateKnowledgeBasePublicUrlResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <h2>Request description</h2>
     * <ul>
     * <li>This API operation is used to upload plain text information to an enterprise knowledge base. The invoker must have the corresponding management permissions.</li>
     * <li>The textContent field is required and represents the plain text content to be uploaded.</li>
     * <li>Optional parameters include the digital employee name (operatingObjectName) and resource description (description), which allow users to customize more details.</li>
     * <li>If directoryId is provided, the uploaded text is attached to the specified knowledge base folder. If not provided, it is attached to the root folder of the current digital employee by default.</li>
     * <li>You can use sourceTags to label resources, making it easier to manage and retrieve them later.</li>
     * <li>Before invoking this API operation, ensure that the identity verification method is correctly configured to authenticate via AK, BearerToken, or APP, and that you have the DEVELOPMENT_KB_MANAGE permission.</li>
     * </ul>
     * 
     * @param request the request parameters of CreateKnowledgeBaseText  CreateKnowledgeBaseTextRequest
     * @return CreateKnowledgeBaseTextResponse
     */
    @Override
    public CompletableFuture<CreateKnowledgeBaseTextResponse> createKnowledgeBaseText(CreateKnowledgeBaseTextRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("CreateKnowledgeBaseText").setMethod(HttpMethod.POST).setPathRegex("/openapi/createKnowledgeBaseText").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(CreateKnowledgeBaseTextResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<CreateKnowledgeBaseTextResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Creates an uploaded recording as an offline meeting resource in an enterprise knowledge base. The sourceType is fixed to VOICE_MEETING, the scope is fixed to TENANT, and the meeting mode is fixed to OFFLINE. You must specify the target enterprise knowledge base directory directoryId and have administrative permissions for the knowledge base. Personal directories, collaborative workspace directories, and directories of other tenants cannot be used as targets. Call GetSourceUploadSignature with scope=knowledge and PUT the file first, and then pass the returned fileUrl. OSS object keys supported by existing recording services are also compatible. The API itself does not transmit audio binaries. This API reuses the internal offline recording storage, metering and billing, and background transcription pipelines. The resource status returned upon creation does not indicate that transcription is complete. During the creation phase, a transcription task is submitted and the media duration is synchronously detected. The gateway timeout is 300,000 milliseconds. This API does not provide an idempotency key. If a request times out or the connection is disconnected, query the target knowledge base first to confirm whether the resource has been created to avoid duplicate resources or duplicate billing caused by direct retries. The identity is obtained from the unified authentication chain. Specifying the tenant, user, scope, sourceType, or settings in the request body is not accepted.</p>
     * 
     * @param request the request parameters of CreateKnowledgeBaseVoiceMeeting  CreateKnowledgeBaseVoiceMeetingRequest
     * @return CreateKnowledgeBaseVoiceMeetingResponse
     */
    @Override
    public CompletableFuture<CreateKnowledgeBaseVoiceMeetingResponse> createKnowledgeBaseVoiceMeeting(CreateKnowledgeBaseVoiceMeetingRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("CreateKnowledgeBaseVoiceMeeting").setMethod(HttpMethod.POST).setPathRegex("/openapi/createKnowledgeBaseVoiceMeeting").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(CreateKnowledgeBaseVoiceMeetingResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<CreateKnowledgeBaseVoiceMeetingResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <h2>Request description</h2>
     * <ul>
     * <li>Connects a specified Alibaba DingTalk group chat to the personal knowledge base of the current user.</li>
     * <li>The resource type is fixed to ALI_DING, the scope is fixed to PERSONAL, and the owning user is parsed from the gateway authentication identity.</li>
     * <li>historyStartTime is required and supports the YYYY-MM-DD or YYYY-MM-DD HH:MM:SS format.</li>
     * <li>updateFrequency allows you to configure the subsequent synchronization frequency by using a preset or a five-part cron expression.</li>
     * <li>chatId must be unique within the target personal scope.</li>
     * </ul>
     * 
     * @param request the request parameters of CreatePersonalAliDingChat  CreatePersonalAliDingChatRequest
     * @return CreatePersonalAliDingChatResponse
     */
    @Override
    public CompletableFuture<CreatePersonalAliDingChatResponse> createPersonalAliDingChat(CreatePersonalAliDingChatRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("CreatePersonalAliDingChat").setMethod(HttpMethod.POST).setPathRegex("/openapi/createPersonalAliDingChat").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(CreatePersonalAliDingChatResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<CreatePersonalAliDingChatResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <h2>Request description</h2>
     * <ul>
     * <li>This API is used to upload DingTalk meeting materials, such as audio and video files and Shanji links, to the My Resources section of a specified digital employee.</li>
     * <li>The source_type is fixed to ALI_DING_MEETING, and the scope is fixed to PERSONAL.</li>
     * <li>You must provide a public audio and video OSS URL (ossUrl) and the original Shanji link (shanjiUrl).</li>
     * <li>Optionally, you can specify the target personal directory ID (directoryId). If not specified, it is automatically bound to the default root directory of the current digital employee.</li>
     * <li>You can add a resource description (description) and meeting notes (notes). The meeting notes can be used for auxiliary analysis.</li>
     * <li>This operation requires appropriate authentication. It supports one of the following three authentication methods: AK, BearerToken, and APP.</li>
     * </ul>
     * 
     * @param request the request parameters of CreatePersonalAliDingMeeting  CreatePersonalAliDingMeetingRequest
     * @return CreatePersonalAliDingMeetingResponse
     */
    @Override
    public CompletableFuture<CreatePersonalAliDingMeetingResponse> createPersonalAliDingMeeting(CreatePersonalAliDingMeetingRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("CreatePersonalAliDingMeeting").setMethod(HttpMethod.POST).setPathRegex("/openapi/createPersonalAliDingMeeting").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(CreatePersonalAliDingMeetingResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<CreatePersonalAliDingMeetingResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <h2>Request description</h2>
     * <ul>
     * <li>This API is used to add a DingTalk online document to My Resources of a specified digital employee.</li>
     * <li>Fixed parameters include <code>source_type=ONLINE_DOC</code>, <code>platform=ALI_DING</code>, and <code>scope=PERSONAL</code>.</li>
     * <li>If <code>directoryId</code> is not provided, the document is attached to the root folder of the current digital employee by default. If it is provided, make sure that the folder belongs to the current user and exists under the current digital employee.</li>
     * <li>When you invoke the API, metering is started and logs of Related operations are recorded.</li>
     * <li>For security purposes, <code>tenant_id</code> and <code>user_id</code> are obtained only from the authentication identity. The values of these fields provided by the caller are ignored.</li>
     * <li>If any validation fails or the system fails to execute the request, an exception is thrown through the service, which is transformed into a POP error code and returned to the caller.</li>
     * </ul>
     * 
     * @param request the request parameters of CreatePersonalAlidingDoc  CreatePersonalAlidingDocRequest
     * @return CreatePersonalAlidingDocResponse
     */
    @Override
    public CompletableFuture<CreatePersonalAlidingDocResponse> createPersonalAlidingDoc(CreatePersonalAlidingDocRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("CreatePersonalAlidingDoc").setMethod(HttpMethod.POST).setPathRegex("/openapi/createPersonalAliDingDoc").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(CreatePersonalAlidingDocResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<CreatePersonalAlidingDocResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <h2>Request description</h2>
     * <ul>
     * <li>This API creates a DingTalk knowledge base and mounts it to the personal resource directory of a specified digital employee.</li>
     * <li>The platform parameter is fixed to ALI_DING, and the directory_type parameter is fixed to PERSONAL.</li>
     * <li>If directoryId is provided, the system verifies whether the directory exists and belongs to the current tenant and the personal type.</li>
     * <li>During creation, the root directory of the knowledge base is initialized with the status set to RUNNING. Background tasks are dispatched based on the provided synchronization configuration to pull the remote directory tree and create child nodes.</li>
     * <li>For security purposes, tenant_id and user_id are obtained only from the authenticated identity. These fields in the request body are ignored.</li>
     * <li>The synchronization configuration is optional. If enabled, a cron expression must be provided. If not provided or disabled, scheduled synchronization is not performed by default.</li>
     * <li>The knowledge base name can be customized. If not provided, it is automatically populated after background synchronization.</li>
     * <li>Multi-value object binding is supported. Related information is serialized and stored in the knowledge base metadata.</li>
     * </ul>
     * 
     * @param request the request parameters of CreatePersonalAlidingKnowledgeBase  CreatePersonalAlidingKnowledgeBaseRequest
     * @return CreatePersonalAlidingKnowledgeBaseResponse
     */
    @Override
    public CompletableFuture<CreatePersonalAlidingKnowledgeBaseResponse> createPersonalAlidingKnowledgeBase(CreatePersonalAlidingKnowledgeBaseRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("CreatePersonalAlidingKnowledgeBase").setMethod(HttpMethod.POST).setPathRegex("/openapi/createPersonalAliDingKnowledgeBase").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(CreatePersonalAlidingKnowledgeBaseResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<CreatePersonalAlidingKnowledgeBaseResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <h2>Request description</h2>
     * <ul>
     * <li>Integrates a specified regular DingTalk group chat into the personal knowledge base of the current user.</li>
     * <li>The resource type is fixed to DINGTALK, the scope is fixed to PERSONAL, and the owning user is parsed from the gateway authentication identity.</li>
     * <li>historyStartTime is required and supports the YYYY-MM-DD or YYYY-MM-DD HH:MM:SS format.</li>
     * <li>updateFrequency can be configured with a preset or a five-part cron expression for the subsequent synchronization frequency.</li>
     * <li>The same group chat can be created as different sources, and each source is isolated by sourceId.</li>
     * </ul>
     * 
     * @param request the request parameters of CreatePersonalDingtalkChat  CreatePersonalDingtalkChatRequest
     * @return CreatePersonalDingtalkChatResponse
     */
    @Override
    public CompletableFuture<CreatePersonalDingtalkChatResponse> createPersonalDingtalkChat(CreatePersonalDingtalkChatRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("CreatePersonalDingtalkChat").setMethod(HttpMethod.POST).setPathRegex("/openapi/createPersonalDingtalkChat").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(CreatePersonalDingtalkChatResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<CreatePersonalDingtalkChatResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * @deprecated OpenAPI CreatePersonalDingtalkMeeting is deprecated  * @description ## Request description
     * - This operation uploads a DingTalk meeting as a resource to the My Resources section of a specified digital employee.
     * - The source_type parameter is fixed to DINGTALK_MEETING, and the scope parameter is fixed to PERSONAL.
     * - If credentialId is not provided, the system default configurations are used.
     * - If directoryId is not specified, the resource is automatically attached to the default root folder of the current digital employee. If specified, it must be an existing personal folder of the invoker under the digital employee.
     * - The optional parameters description and notes are used to describe the resource and record meeting notes, respectively. The notes parameter is used for auxiliary analysis.
     * 
     * @param request the request parameters of CreatePersonalDingtalkMeeting  CreatePersonalDingtalkMeetingRequest
     * @return CreatePersonalDingtalkMeetingResponse
     */
    @Deprecated
    @Override
    public CompletableFuture<CreatePersonalDingtalkMeetingResponse> createPersonalDingtalkMeeting(CreatePersonalDingtalkMeetingRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("CreatePersonalDingtalkMeeting").setMethod(HttpMethod.POST).setPathRegex("/openapi/createPersonalDingtalkMeeting").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(CreatePersonalDingtalkMeetingResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<CreatePersonalDingtalkMeetingResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <h2>Request description</h2>
     * <ul>
     * <li>This API creates a meeting resource by using a standard DingTalk Minutes link. The collection method is fixed to the DWS corresponding to personal OAuth.</li>
     * <li><code>source_type</code> is fixed to <code>DINGTALK_MEETING</code>, and <code>scope</code> is fixed to <code>PERSONAL</code>.</li>
     * <li>You must provide a standard DingTalk Minutes link or taskUuid (<code>shanjiUrl</code>).</li>
     * <li>You can optionally specify the target personal folder ID (<code>directoryId</code>). If not specified, the default root folder of the current digital employee is used.</li>
     * <li>You can add a resource description (<code>description</code>) and meeting notes (<code>notes</code>).</li>
     * <li>This operation supports one of the following three authentication methods: AK, BearerToken, and APP.</li>
     * </ul>
     * 
     * @param request the request parameters of CreatePersonalDingtalkMinutes  CreatePersonalDingtalkMinutesRequest
     * @return CreatePersonalDingtalkMinutesResponse
     */
    @Override
    public CompletableFuture<CreatePersonalDingtalkMinutesResponse> createPersonalDingtalkMinutes(CreatePersonalDingtalkMinutesRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("CreatePersonalDingtalkMinutes").setMethod(HttpMethod.POST).setPathRegex("/openapi/createPersonalDingtalkMinutes").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(CreatePersonalDingtalkMinutesResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<CreatePersonalDingtalkMinutesResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <h2>Request description</h2>
     * <ul>
     * <li>This API creates a personal directory (category) under My Resources.</li>
     * <li>If parentDirectoryId is not provided, the system automatically uses or creates the default root directory of the current digital employee as the parent directory.</li>
     * <li>If parentDirectoryId is provided, it must be an existing personal directory of the current user under the current digital employee.</li>
     * <li>tenant_id and user_id are derived only from the authenticated identity. These fields are ignored if passed in the request body by the caller.</li>
     * </ul>
     * 
     * @param request the request parameters of CreatePersonalDirectory  CreatePersonalDirectoryRequest
     * @return CreatePersonalDirectoryResponse
     */
    @Override
    public CompletableFuture<CreatePersonalDirectoryResponse> createPersonalDirectory(CreatePersonalDirectoryRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("CreatePersonalDirectory").setMethod(HttpMethod.POST).setPathRegex("/openapi/createPersonalDirectory").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(CreatePersonalDirectoryResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<CreatePersonalDirectoryResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <h2>Request description</h2>
     * <p>This API uses the Lark application connection managed by the user corresponding to the current OpenAPI identity. It pulls the name and historical messages of the specified group chat through the built-in CLI of the project, and creates them in the user\&quot;s personal knowledge base.</p>
     * <ul>
     * <li>chatId: The Lark group chat ID, which must start with oc_.</li>
     * <li>directoryId (optional): The ID of the destination personal directory. If omitted, the default personal root directory of the current user is used.</li>
     * <li>historyStartTime (optional): The start time of historical messages. The YYYY-MM-DD or YYYY-MM-DD HH:MM:SS format is supported.</li>
     * <li>updateFrequency (optional): The scheduled synchronization configuration at the source level. Preset frequencies or a five-part cron expression are supported.</li>
     * <li>description, operatingObjectName, notes, and sourceTags: Optional source metadata.
     * Security constraints: The source type is fixed to FEISHU, and the knowledge scope is fixed to PERSONAL. The Lark connector user is determined by the POP trusted identity, and credentials or user IDs passed by the caller are not accepted.</li>
     * </ul>
     * 
     * @param request the request parameters of CreatePersonalFeishuChat  CreatePersonalFeishuChatRequest
     * @return CreatePersonalFeishuChatResponse
     */
    @Override
    public CompletableFuture<CreatePersonalFeishuChatResponse> createPersonalFeishuChat(CreatePersonalFeishuChatRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("CreatePersonalFeishuChat").setMethod(HttpMethod.POST).setPathRegex("/openapi/createPersonalFeishuChat").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(CreatePersonalFeishuChatResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<CreatePersonalFeishuChatResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <h2>Request description\n\nThe value is fixed to <code>ONLINE_DOC + FEISHU + PERSONAL</code>. The user of the Lark connector is determined by the trusted OpenAPI identity. If <code>directoryId</code> is omitted, the default personal root directory of the current user is used.</h2>
     * 
     * @param request the request parameters of CreatePersonalFeishuDoc  CreatePersonalFeishuDocRequest
     * @return CreatePersonalFeishuDocResponse
     */
    @Override
    public CompletableFuture<CreatePersonalFeishuDocResponse> createPersonalFeishuDoc(CreatePersonalFeishuDocRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("CreatePersonalFeishuDoc").setMethod(HttpMethod.POST).setPathRegex("/openapi/createPersonalFeishuDoc").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(CreatePersonalFeishuDocResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<CreatePersonalFeishuDocResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <h2>Request description</h2>
     * <p>This API uploads meeting records from Lark Minutes to the My Resources section of a specified digital worker. By providing required parameters such as the unique identifier of the Lark Minutes record (<code>minuteToken</code>) and the credential ID (<code>credentialId</code>), you can migrate and save the meeting content. If the target directory is not specified, the resource is bound to the root directory of the current digital worker by default.</p>
     * <ul>
     * <li><code>operatingObjectName</code>: the name of the digital worker that performs the operation.</li>
     * <li><code>name</code>: the display name of the uploaded resource in the system.</li>
     * <li><code>minuteToken</code>: the unique identifier of the meeting from the Lark Minutes platform.</li>
     * <li><code>credentialId</code>: the ID associated with specific authentication information, used to verify the validity of the request.</li>
     * <li><code>directoryId</code> (optional): the ID of the target personal directory where the resource is to be stored. If this field is omitted, the resource is automatically placed in the default location.</li>
     * <li><code>description</code> (optional): a short description or remark for the uploaded resource.
     * Precautions:</li>
     * <li>Ensure the validity of the provided <code>minuteToken</code> and <code>credentialId</code>.</li>
     * <li>When <code>directoryId</code> is specified, make sure it belongs to one of the available personal directories for the caller in the current digital worker environment.</li>
     * </ul>
     * 
     * @param request the request parameters of CreatePersonalFeishuMinute  CreatePersonalFeishuMinuteRequest
     * @return CreatePersonalFeishuMinuteResponse
     */
    @Override
    public CompletableFuture<CreatePersonalFeishuMinuteResponse> createPersonalFeishuMinute(CreatePersonalFeishuMinuteRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("CreatePersonalFeishuMinute").setMethod(HttpMethod.POST).setPathRegex("/openapi/createPersonalFeishuMinute").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(CreatePersonalFeishuMinuteResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<CreatePersonalFeishuMinuteResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <h2>Request description</h2>
     * <ul>
     * <li>This API uploads a file to the &quot;My Resources&quot; section of a specified digital employee.</li>
     * <li><code>source_type</code> is fixed to <code>FILE</code>, <code>scope</code> is fixed to <code>PERSONAL</code>, and <code>platform</code> is fixed to <code>LOCAL</code>.</li>
     * <li>An OSS persistence address (<code>filePath</code>) must be provided for the file. Other information such as the public access URL and original file name is optional.</li>
     * <li>If the destination directory ID (<code>directoryId</code>) is not specified, the file is automatically attached to the default root directory of the current digital employee. If it is specified, ensure that the directory belongs to the personal directory of the invoker.</li>
     * <li>Multiple authentication methods such as AK, BearerToken, and APP are supported to authenticate securely.</li>
     * <li>The operation type is write (<code>write</code>), and operation logs are recorded for subsequent auditing.</li>
     * </ul>
     * 
     * @param request the request parameters of CreatePersonalFile  CreatePersonalFileRequest
     * @return CreatePersonalFileResponse
     */
    @Override
    public CompletableFuture<CreatePersonalFileResponse> createPersonalFile(CreatePersonalFileRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("CreatePersonalFile").setMethod(HttpMethod.POST).setPathRegex("/openapi/createPersonalFile").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(CreatePersonalFileResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<CreatePersonalFileResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <h2>Request description\n\nThe type is fixed to PUBLIC_URL + PERSONAL, and the user is determined by the trusted OpenAPI identity. A creation request only indicates that the request is accepted. You can call the getSource operation to query the background collection status. If directoryId is omitted, the default personal root directory of the current user is used.</h2>
     * 
     * @param request the request parameters of CreatePersonalPublicUrl  CreatePersonalPublicUrlRequest
     * @return CreatePersonalPublicUrlResponse
     */
    @Override
    public CompletableFuture<CreatePersonalPublicUrlResponse> createPersonalPublicUrl(CreatePersonalPublicUrlRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("CreatePersonalPublicUrl").setMethod(HttpMethod.POST).setPathRegex("/openapi/createPersonalPublicUrl").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(CreatePersonalPublicUrlResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<CreatePersonalPublicUrlResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <h2>Request description</h2>
     * <ul>
     * <li>This API adds plain text content to the personal resources of a specified digital employee.</li>
     * <li><code>source_type</code> is fixed to <code>TEXT</code>, and <code>scope</code> is fixed to <code>PERSONAL</code>.</li>
     * <li>If <code>directoryId</code> is not provided, the content is bound to the root directory of the current digital employee by default. If provided, it must be an existing personal directory of the caller under the digital employee.</li>
     * <li><code>tenant_id</code> and <code>user_id</code> can only be obtained from the authentication identity information. Passing these parameters in the request body will be ignored.</li>
     * <li>Metering is started and a corresponding <code>billing_id</code> is generated during the call.</li>
     * <li>The text content is written to <code>unstructured_docs</code>, and an initial resource record is generated.</li>
     * <li>Any validation or execution failure throws a <code>RobjectException</code>, which is converted into a POP error code by the global middleware and returned to the caller.</li>
     * </ul>
     * 
     * @param request the request parameters of CreatePersonalText  CreatePersonalTextRequest
     * @return CreatePersonalTextResponse
     */
    @Override
    public CompletableFuture<CreatePersonalTextResponse> createPersonalText(CreatePersonalTextRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("CreatePersonalText").setMethod(HttpMethod.POST).setPathRegex("/openapi/createPersonalText").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(CreatePersonalTextResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<CreatePersonalTextResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <h2>Request description</h2>
     * <ul>
     * <li>This API operation uploads an audio file of an offline meeting to My Resources of a specified digital employee.</li>
     * <li>The source_type parameter is fixed to VOICE_MEETING, the scope parameter is fixed to PERSONAL, and the voice_meeting_type parameter is fixed to OFFLINE.</li>
     * <li>If directoryId is not provided in the request body, the resource is automatically bound to the default root directory. If directoryId is provided, it must be an existing personal directory of the current user under the current digital employee.</li>
     * <li>Calling this API operation starts a background process to transcribe the audio file and returns the information about the newly created resource.</li>
     * <li>For security purposes, tenant_id and user_id are obtained only from the authenticated identity. Even if these fields are included in the request body, they are ignored.</li>
     * <li>Any validation or execution failure throws an RobjectException, which is converted into a POP error code by the global middleware.</li>
     * </ul>
     * 
     * @param request the request parameters of CreatePersonalVoiceMeeting  CreatePersonalVoiceMeetingRequest
     * @return CreatePersonalVoiceMeetingResponse
     */
    @Override
    public CompletableFuture<CreatePersonalVoiceMeetingResponse> createPersonalVoiceMeeting(CreatePersonalVoiceMeetingRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("CreatePersonalVoiceMeeting").setMethod(HttpMethod.POST).setPathRegex("/openapi/createPersonalVoiceMeeting").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(CreatePersonalVoiceMeetingResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<CreatePersonalVoiceMeetingResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <h2>Request description</h2>
     * <ul>
     * <li>This API operation is used to upload files to the enterprise knowledge base.</li>
     * <li>You must have the DEVELOPMENT_KB_MANAGE feature permission to call this API operation.</li>
     * <li>When uploading a file, you must provide the OSS persistence address of the file (filePath).</li>
     * <li>Optional parameters include the public access URL of the file and the original file name to enhance the completeness of the file information.</li>
     * <li>If directoryId is specified, the file is placed in the corresponding enterprise knowledge base directory. Otherwise, the file is bound to the default root directory of the current digital employee by default.</li>
     * <li>You can add tags to resources by using sourceTags for subsequent management and retrieval.</li>
     * <li>This operation triggers a billing statement (UNSTRUCTURED_PARSE). Make sure that your account balance is sufficient.</li>
     * </ul>
     * 
     * @param request the request parameters of CreateScheduledTask  CreateScheduledTaskRequest
     * @return CreateScheduledTaskResponse
     */
    @Override
    public CompletableFuture<CreateScheduledTaskResponse> createScheduledTask(CreateScheduledTaskRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("CreateScheduledTask").setMethod(HttpMethod.POST).setPathRegex("/openapi/createScheduledTask").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(CreateScheduledTaskResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<CreateScheduledTaskResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Follow-up questions are supported only for general analysis, thumbs-up and thumbs-down analysis, and credit consumption. After the request is accepted, use the execution ID and turn ID to query the response.</p>
     * 
     * @param request the request parameters of CreateSessionScanMessage  CreateSessionScanMessageRequest
     * @return CreateSessionScanMessageResponse
     */
    @Override
    public CompletableFuture<CreateSessionScanMessageResponse> createSessionScanMessage(CreateSessionScanMessageRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("CreateSessionScanMessage").setMethod(HttpMethod.POST).setPathRegex("/openapi/createSessionScanMessage").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(CreateSessionScanMessageResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<CreateSessionScanMessageResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Saves a manual or scheduled task. A manual task can be submitted for immediate first execution, while a scheduled task returns its enabled status and next run time.</p>
     * 
     * @param request the request parameters of CreateSessionScanTask  CreateSessionScanTaskRequest
     * @return CreateSessionScanTaskResponse
     */
    @Override
    public CompletableFuture<CreateSessionScanTaskResponse> createSessionScanTask(CreateSessionScanTaskRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("CreateSessionScanTask").setMethod(HttpMethod.POST).setPathRegex("/openapi/createSessionScanTask").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(CreateSessionScanTaskResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<CreateSessionScanTaskResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Creating an enterprise knowledge base root directory requires the knowledge base management feature permission. Creating a subdirectory requires the management permission of the associated knowledge base. The newly added digital employee association and version summary fields are supported only for standard enterprise knowledge base root directories and cannot be submitted together with a non-null parentId. The directory creation and these configurations are atomically saved in the same operation. After the directory is created, you can use the returned directoryId to call GetKnowledgeBaseConfiguration or the intelligent index configuration API. This API does not have an idempotency key. If a timeout occurs, verify the creation result first to avoid duplicate creations.</p>
     * 
     * @param request the request parameters of CreateTenantDirectory  CreateTenantDirectoryRequest
     * @return CreateTenantDirectoryResponse
     */
    @Override
    public CompletableFuture<CreateTenantDirectoryResponse> createTenantDirectory(CreateTenantDirectoryRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("CreateTenantDirectory").setMethod(HttpMethod.POST).setPathRegex("/openapi/createTenantDirectory").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(CreateTenantDirectoryResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<CreateTenantDirectoryResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Creates a to-do item. The sourceType parameter only accepts OPEN_API. The existence of assignees is not verified. The caller must ensure the correct mapping.</p>
     * 
     * @param request the request parameters of CreateTodo  CreateTodoRequest
     * @return CreateTodoResponse
     */
    @Override
    public CompletableFuture<CreateTodoResponse> createTodo(CreateTodoRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("CreateTodo").setMethod(HttpMethod.POST).setPathRegex("/openapi/createTodo").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(CreateTodoResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<CreateTodoResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Creates a user.
     *     Business orchestration:
     *     1. Parses roleCodes into role_ids (validates system role enumerations).
     *     2. Checks whether the user already exists (used to return the isNewUser flag).
     *     3. Calls UserManagementService.add_tenant_member to create the user or add the user to the tenant (the password must be passed as an RSA ciphertext by the caller).
     *     4. Returns the creation result (including the isNewUser flag).
     *     Error codes:
     *     - ERR.User.DeactivatedInTenant: The user is deactivated in the tenant. Use updateUser to resume the user.
     *     - ERR.User.AlreadyInTenant: The user is already an active member of the tenant.
     *     - ERR.User.DisplayNameDuplicateInTenant: The display name is duplicated in the tenant.</p>
     * 
     * @param request the request parameters of CreateUser  CreateUserRequest
     * @return CreateUserResponse
     */
    @Override
    public CompletableFuture<CreateUserResponse> createUser(CreateUserRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("CreateUser").setMethod(HttpMethod.POST).setPathRegex("/openapi/createUser").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(CreateUserResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<CreateUserResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <h2>Operation description</h2>
     * <p>You can use this operation to create a new user group in a specified tenant. The user group name must be unique under the same parent node. If the <code>parentId</code> parameter is not provided, the user group is created under the root node by default. Additionally, you can optionally add a description for the new user group.</p>
     * <h3>Precautions</h3>
     * <ul>
     * <li>As a common parameter, <code>tenantId</code> can be explicitly passed by using the <code>--tenant-id</code> option in winnexo-cli.</li>
     * <li>After the user group is created, the returned details of the new user group include but are not limited to the user group ID, name, and level.</li>
     * </ul>
     * 
     * @param request the request parameters of CreateUserGroup  CreateUserGroupRequest
     * @return CreateUserGroupResponse
     */
    @Override
    public CompletableFuture<CreateUserGroupResponse> createUserGroup(CreateUserGroupRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("CreateUserGroup").setMethod(HttpMethod.POST).setPathRegex("/openapi/createUserGroup").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(CreateUserGroupResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<CreateUserGroupResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <h2>Request description</h2>
     * <ul>
     * <li>This operation creates a WINNEXO user in the specified tenant and allows you to set system roles and user groups for the user at the same time.</li>
     * <li>The <code>accountId</code> parameter serves as the logon account for the user and must be unique.</li>
     * <li>The <code>displayName</code> parameter specifies the display name of the user, which must be unique within the tenant and cannot exceed 100 characters in length.</li>
     * <li>The optional <code>roleCodes</code> parameter allows you to specify a list of roles for the user. By default, the <code>APPLICATION_USER</code> role is assigned.</li>
     * <li>The <code>userGroupIds</code> parameter allows you to add up to 100 user group IDs to the new user. Make sure that these user groups belong to the same tenant.</li>
     * <li>The password must be encrypted by using the RSA-OAEP-SHA256 algorithm and submitted in Base64 format.</li>
     * <li>This API operation can be called over HTTPS and requires the request body to be in JSON format.</li>
     * <li>For security authentication, AccessKey (AK), bearer token, and application authentication methods are supported.</li>
     * </ul>
     * 
     * @param request the request parameters of CreateUserWithGroups  CreateUserWithGroupsRequest
     * @return CreateUserWithGroupsResponse
     */
    @Override
    public CompletableFuture<CreateUserWithGroupsResponse> createUserWithGroups(CreateUserWithGroupsRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("CreateUserWithGroups").setMethod(HttpMethod.POST).setPathRegex("/openapi/createUserWithGroups").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(CreateUserWithGroupsResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<CreateUserWithGroupsResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Creates a Workflow work item and copies the template execution snapshot. Only the WORKFLOW type is accepted.</p>
     * 
     * @param request the request parameters of CreateWorkItem  CreateWorkItemRequest
     * @return CreateWorkItemResponse
     */
    @Override
    public CompletableFuture<CreateWorkItemResponse> createWorkItem(CreateWorkItemRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("CreateWorkItem").setMethod(HttpMethod.POST).setPathRegex("/openapi/createWorkItem").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(CreateWorkItemResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<CreateWorkItemResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Combines creation and scheduling without bypassing work item permissions or run admission controls.</p>
     * 
     * @param request the request parameters of CreateWorkflowInstance  CreateWorkflowInstanceRequest
     * @return CreateWorkflowInstanceResponse
     */
    @Override
    public CompletableFuture<CreateWorkflowInstanceResponse> createWorkflowInstance(CreateWorkflowInstanceRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("CreateWorkflowInstance").setMethod(HttpMethod.POST).setPathRegex("/openapi/createWorkflowInstance").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(CreateWorkflowInstanceResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<CreateWorkflowInstanceResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Creates a new workflow template. Templates with the same name are not overwritten.</p>
     * 
     * @param request the request parameters of CreateWorkflowTemplate  CreateWorkflowTemplateRequest
     * @return CreateWorkflowTemplateResponse
     */
    @Override
    public CompletableFuture<CreateWorkflowTemplateResponse> createWorkflowTemplate(CreateWorkflowTemplateRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("CreateWorkflowTemplate").setMethod(HttpMethod.POST).setPathRegex("/openapi/createWorkflowTemplate").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(CreateWorkflowTemplateResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<CreateWorkflowTemplateResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Generates an editable draft version of a workflow template for storage management administrators. If the selected version is a draft, it is returned as-is, which is idempotent and does not create a new version. If the selected version is committed, a replication of its content is used for content generation to produce a draft with the version number incremented by one. The effective version remains unchanged. You can subsequently pass the returned version to UpdateWorkflowTemplate to save or commit it.</p>
     * 
     * @param request the request parameters of CreateWorkflowTemplateDraftVersion  CreateWorkflowTemplateDraftVersionRequest
     * @return CreateWorkflowTemplateDraftVersionResponse
     */
    @Override
    public CompletableFuture<CreateWorkflowTemplateDraftVersionResponse> createWorkflowTemplateDraftVersion(CreateWorkflowTemplateDraftVersionRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("CreateWorkflowTemplateDraftVersion").setMethod(HttpMethod.POST).setPathRegex("/openapi/createWorkflowTemplateDraftVersion").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(CreateWorkflowTemplateDraftVersionResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<CreateWorkflowTemplateDraftVersionResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Deletes a digital employee and their exclusive associations by ID. This operation physically deletes the record. If a deleted ID is requested again, a resource not found error is returned. The caller must be a valid member of the current tenant. Otherwise, ERR.Robject.Auth.PermissionDenied is returned.</p>
     * 
     * @param request the request parameters of DeleteAgent  DeleteAgentRequest
     * @return DeleteAgentResponse
     */
    @Override
    public CompletableFuture<DeleteAgentResponse> deleteAgent(DeleteAgentRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("DeleteAgent").setMethod(HttpMethod.POST).setPathRegex("/openapi/deleteAgent").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(DeleteAgentResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<DeleteAgentResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Deletes the CodeAgent sandbox resources associated with the specified session. This operation only cleans up resources on the CodeAgent side and does not delete session records or chat messages on the WINNEXO platform.</p>
     * 
     * @param request the request parameters of DeleteAgentSession  DeleteAgentSessionRequest
     * @return DeleteAgentSessionResponse
     */
    @Override
    public CompletableFuture<DeleteAgentSessionResponse> deleteAgentSession(DeleteAgentSessionRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("DeleteAgentSession").setMethod(HttpMethod.POST).setPathRegex("/openapi/deleteAgentSession").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(DeleteAgentSessionResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<DeleteAgentSessionResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Invokes the original atomic deletion capability after passing MANAGE verification on a per-application basis.</p>
     * 
     * @param request the request parameters of DeleteAppResourcePermissions  DeleteAppResourcePermissionsRequest
     * @return DeleteAppResourcePermissionsResponse
     */
    @Override
    public CompletableFuture<DeleteAppResourcePermissionsResponse> deleteAppResourcePermissions(DeleteAppResourcePermissionsRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("DeleteAppResourcePermissions").setMethod(HttpMethod.POST).setPathRegex("/openapi/deleteAppResourcePermissions").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(DeleteAppResourcePermissionsResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<DeleteAppResourcePermissionsResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <h2>Request description</h2>
     * <ul>
     * <li>This API is used to upload a file to the &quot;My Resources&quot; section of a specified digital employee.</li>
     * <li><code>source_type</code> is fixed to <code>FILE</code>, <code>scope</code> is fixed to <code>PERSONAL</code>, and <code>platform</code> is fixed to <code>LOCAL</code>.</li>
     * <li>An OSS persistence address (<code>filePath</code>) must be provided for the file. Other information, such as the public access URL and original file name, is optional.</li>
     * <li>If the target folder ID (<code>directoryId</code>) is not specified, the file is automatically attached to the default root folder of the current digital employee. If it is specified, ensure that the folder belongs to the personal folder of the invoker.</li>
     * <li>Security authentication is supported. You can authenticate through multiple methods, such as AK, BearerToken, and APP.</li>
     * <li>The operation type is write (<code>write</code>), and operation logs are recorded for subsequent auditing.</li>
     * </ul>
     * 
     * @param request the request parameters of DeleteChatSession  DeleteChatSessionRequest
     * @return DeleteChatSessionResponse
     */
    @Override
    public CompletableFuture<DeleteChatSessionResponse> deleteChatSession(DeleteChatSessionRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("DeleteChatSession").setMethod(HttpMethod.DELETE).setPathRegex("/openapi/deleteChatSession").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(DeleteChatSessionResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<DeleteChatSessionResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <h2>Request description</h2>
     * <ul>
     * <li><code>tenantId</code> is obtained only from the authenticated identity. Any value passed by the caller is ignored.</li>
     * <li><code>sourceId</code> is passed in the request body. The registered path is the flat <code>/openapi/deleteSource</code> and does not contain the <code>{sourceId}</code> path template. Do not append the resource ID as a path segment. The gateway routes requests based on exact matches of flat URIs and returns <code>InvalidAction.NotFound</code> if the path is modified.</li>
     * <li>Deletion is an irreversible operation. The parsing results and bindings associated with the resource also become invalid.</li>
     * </ul>
     * 
     * @param request the request parameters of DeleteSource  DeleteSourceRequest
     * @return DeleteSourceResponse
     */
    @Override
    public CompletableFuture<DeleteSourceResponse> deleteSource(DeleteSourceRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("DeleteSource").setMethod(HttpMethod.POST).setPathRegex("/openapi/deleteSource").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(DeleteSourceResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<DeleteSourceResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <h2>Request description</h2>
     * <ul>
     * <li>This operation allows you to delete a specific enterprise knowledge base directory.</li>
     * <li>You can set the <code>deleteMode</code> parameter to select different deletion strategies, including rejecting deletion (reject), recursive deletion (recursive), or moving the directory to the root directory (move_to_root).</li>
     * <li>If <code>deleteMode</code> is not provided, the default behavior is to reject deletion.</li>
     * <li>The enterprise directory boundary is verified before the deletion operation.</li>
     * </ul>
     * 
     * @param request the request parameters of DeleteTenantDirectory  DeleteTenantDirectoryRequest
     * @return DeleteTenantDirectoryResponse
     */
    @Override
    public CompletableFuture<DeleteTenantDirectoryResponse> deleteTenantDirectory(DeleteTenantDirectoryRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("DeleteTenantDirectory").setMethod(HttpMethod.POST).setPathRegex("/openapi/deleteTenantDirectory").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(DeleteTenantDirectoryResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<DeleteTenantDirectoryResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Deletes a non-processing work item as a valid member and cascades the cleanup of to-do items, node topics, and runtimes.</p>
     * 
     * @param request the request parameters of DeleteWorkItem  DeleteWorkItemRequest
     * @return DeleteWorkItemResponse
     */
    @Override
    public CompletableFuture<DeleteWorkItemResponse> deleteWorkItem(DeleteWorkItemRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("DeleteWorkItem").setMethod(HttpMethod.POST).setPathRegex("/openapi/deleteWorkItem").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(DeleteWorkItemResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<DeleteWorkItemResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Physically deletes a workflow template and its steps for active members without performing work item dependency validation.</p>
     * 
     * @param request the request parameters of DeleteWorkflowTemplate  DeleteWorkflowTemplateRequest
     * @return DeleteWorkflowTemplateResponse
     */
    @Override
    public CompletableFuture<DeleteWorkflowTemplateResponse> deleteWorkflowTemplate(DeleteWorkflowTemplateRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("DeleteWorkflowTemplate").setMethod(HttpMethod.POST).setPathRegex("/openapi/deleteWorkflowTemplate").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(DeleteWorkflowTemplateResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<DeleteWorkflowTemplateResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>A workspace administrator deletes a specified version of a workflow template. Only inactive versions can be deleted. The system denies requests to delete the active version or the last version of the template with a 409 error. After deletion, a list of the remaining versions is returned.</p>
     * 
     * @param request the request parameters of DeleteWorkflowTemplateVersion  DeleteWorkflowTemplateVersionRequest
     * @return DeleteWorkflowTemplateVersionResponse
     */
    @Override
    public CompletableFuture<DeleteWorkflowTemplateVersionResponse> deleteWorkflowTemplateVersion(DeleteWorkflowTemplateVersionRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("DeleteWorkflowTemplateVersion").setMethod(HttpMethod.POST).setPathRegex("/openapi/deleteWorkflowTemplateVersion").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(DeleteWorkflowTemplateVersionResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<DeleteWorkflowTemplateVersionResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Idempotently disables session sharing for sessions owned by the current caller. Previous sharing links are immediately invalidated.</p>
     * 
     * @param request the request parameters of DisableConversationShare  DisableConversationShareRequest
     * @return DisableConversationShareResponse
     */
    @Override
    public CompletableFuture<DisableConversationShareResponse> disableConversationShare(DisableConversationShareRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("DisableConversationShare").setMethod(HttpMethod.POST).setPathRegex("/openapi/disableConversationShare").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(DisableConversationShareResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<DisableConversationShareResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Idempotently disables sharing for an output item owned by the current caller. Existing share links become invalid immediately. You can locate the output item by outputItemId, or precisely by sessionId and outputItemName.</p>
     * 
     * @param request the request parameters of DisableOutputItemShare  DisableOutputItemShareRequest
     * @return DisableOutputItemShareResponse
     */
    @Override
    public CompletableFuture<DisableOutputItemShareResponse> disableOutputItemShare(DisableOutputItemShareRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("DisableOutputItemShare").setMethod(HttpMethod.POST).setPathRegex("/openapi/disableOutputItemShare").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(DisableOutputItemShareResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<DisableOutputItemShareResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Disables the INSTANCE token of a user.
     *     Business logic:
     *     1. Retrieves user_id from identity (caller_type=user is enforced).
     *     2. Constructs an AuthContext and delegates permission verification to UserTokenAuthorizedService.
     *     3. Calls disable_token (ACTIVE → INACTIVE).
     *     4. Returns disabled=True.
     *     Idempotence: If no ACTIVE token exists, deactivate_all affects 0 rows and does not return an error.</p>
     * 
     * @param request the request parameters of DisableToken  DisableTokenRequest
     * @return DisableTokenResponse
     */
    @Override
    public CompletableFuture<DisableTokenResponse> disableToken(DisableTokenRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("DisableToken").setMethod(HttpMethod.POST).setPathRegex("/openapi/disableToken").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(DisableTokenResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<DisableTokenResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Enables sharing for a session owned by the current calling user and returns the share link. The first time sharing is enabled, a snapshot of the currently shareable messages is taken. Subsequent enabling retains the original link.</p>
     * 
     * @param request the request parameters of EnableConversationShare  EnableConversationShareRequest
     * @return EnableConversationShareResponse
     */
    @Override
    public CompletableFuture<EnableConversationShareResponse> enableConversationShare(EnableConversationShareRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("EnableConversationShare").setMethod(HttpMethod.POST).setPathRegex("/openapi/enableConversationShare").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(EnableConversationShareResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<EnableConversationShareResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Enables sharing for output item details owned by the current calling user and returns a share link. You can locate the output item by outputItemId, or precisely locate it by using sessionId and outputItemName. If both methods are provided, outputItemId takes precedence.</p>
     * 
     * @param request the request parameters of EnableOutputItemShare  EnableOutputItemShareRequest
     * @return EnableOutputItemShareResponse
     */
    @Override
    public CompletableFuture<EnableOutputItemShareResponse> enableOutputItemShare(EnableOutputItemShareRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("EnableOutputItemShare").setMethod(HttpMethod.POST).setPathRegex("/openapi/enableOutputItemShare").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(EnableOutputItemShareResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<EnableOutputItemShareResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Enables the INSTANCE token for a user (idempotent).
     *     Business logic:
     *     1. Retrieves user_id from identity (caller_type=user is required).
     *     2. Constructs an AuthContext and delegates permission verification to UserTokenAuthorizedService.
     *     3. Calls enable_token:
     *        - If an ACTIVE token exists, returns idempotently (only the masked value is returned, and the plaintext is not issued again).
     *        - If an INACTIVE token exists, reactivates it (returns the plaintext).
     *        - If no token exists, creates one (returns the plaintext).
     *     Security constraint: The token plaintext is returned only once when the token is first enabled. Subsequent idempotent calls do not return the plaintext.</p>
     * 
     * @param request the request parameters of EnableToken  EnableTokenRequest
     * @return EnableTokenResponse
     */
    @Override
    public CompletableFuture<EnableTokenResponse> enableToken(EnableTokenRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("EnableToken").setMethod(HttpMethod.POST).setPathRegex("/openapi/enableToken").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(EnableTokenResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<EnableTokenResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * @param request the request parameters of ExecuteScheduledTask  ExecuteScheduledTaskRequest
     * @return ExecuteScheduledTaskResponse
     */
    @Override
    public CompletableFuture<ExecuteScheduledTaskResponse> executeScheduledTask(ExecuteScheduledTaskRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("ExecuteScheduledTask").setMethod(HttpMethod.POST).setPathRegex("/openapi/executeScheduledTask").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(ExecuteScheduledTaskResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<ExecuteScheduledTaskResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Exports a simplified template definition that can be re-imported by valid members.</p>
     * 
     * @param request the request parameters of ExportWorkflowTemplate  ExportWorkflowTemplateRequest
     * @return ExportWorkflowTemplateResponse
     */
    @Override
    public CompletableFuture<ExportWorkflowTemplateResponse> exportWorkflowTemplate(ExportWorkflowTemplateRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("ExportWorkflowTemplate").setMethod(HttpMethod.POST).setPathRegex("/openapi/exportWorkflowTemplate").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(ExportWorkflowTemplateResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<ExportWorkflowTemplateResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Generates a non-persistent template draft by calling a large language model (LLM) as a valid member and consumes the LLM quota of the tenant.</p>
     * 
     * @param request the request parameters of GenerateWorkflowTemplateDraft  GenerateWorkflowTemplateDraftRequest
     * @return GenerateWorkflowTemplateDraftResponse
     */
    @Override
    public CompletableFuture<GenerateWorkflowTemplateDraftResponse> generateWorkflowTemplateDraft(GenerateWorkflowTemplateDraftRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("GenerateWorkflowTemplateDraft").setMethod(HttpMethod.POST).setPathRegex("/openapi/generateWorkflowTemplateDraft").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(GenerateWorkflowTemplateDraftResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<GenerateWorkflowTemplateDraftResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Queries the configuration details of a digital worker by ID or technical name. When querying by technical name, you can specify a graph name to distinguish historical records with the same name.</p>
     * 
     * @param request the request parameters of GetAgent  GetAgentRequest
     * @return GetAgentResponse
     */
    @Override
    public CompletableFuture<GetAgentResponse> getAgent(GetAgentRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("GetAgent").setMethod(HttpMethod.POST).setPathRegex("/openapi/getAgent").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(GetAgentResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<GetAgentResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Queries the operation logs of a workflow agent.</p>
     * 
     * @param request the request parameters of GetAgentWorkLog  GetAgentWorkLogRequest
     * @return GetAgentWorkLogResponse
     */
    @Override
    public CompletableFuture<GetAgentWorkLogResponse> getAgentWorkLog(GetAgentWorkLogRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("GetAgentWorkLog").setMethod(HttpMethod.POST).setPathRegex("/openapi/getAgentWorkLog").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(GetAgentWorkLogResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<GetAgentWorkLogResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <h2>Request description</h2>
     * <ul>
     * <li>For use only with the Winnexo lightweight workspace.</li>
     * <li>Retrieves the title, meeting summary, to-do items, and full transcription based on the DingTalk meeting minutes ID.</li>
     * <li>Does not download audio or video. The entire operation fails if any content fails to be read.</li>
     * </ul>
     * 
     * @param request the request parameters of GetAliDingMinutesContent  GetAliDingMinutesContentRequest
     * @return GetAliDingMinutesContentResponse
     */
    @Override
    public CompletableFuture<GetAliDingMinutesContentResponse> getAliDingMinutesContent(GetAliDingMinutesContentRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("GetAliDingMinutesContent").setMethod(HttpMethod.POST).setPathRegex("/openapi/getAliDingMinutesContent").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(GetAliDingMinutesContentResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<GetAliDingMinutesContentResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <h2>Request description</h2>
     * <ul>
     * <li>This API uploads a file to the My Resources section of a specified digital employee.</li>
     * <li>The <code>source_type</code> parameter is fixed to <code>FILE</code>, the <code>scope</code> parameter is fixed to <code>PERSONAL</code>, and the <code>platform</code> parameter is fixed to <code>LOCAL</code>.</li>
     * <li>You must provide an OSS persistence URL (<code>filePath</code>) for the file. Other information, such as the public access URL and original file name, is optional.</li>
     * <li>If you do not specify a target folder ID (<code>directoryId</code>), the file is automatically attached to the default root folder of the current digital employee. If you specify a folder ID, make sure that the folder belongs to the personal folder of the invoker.</li>
     * <li>This API supports security authentication and uses multiple methods (such as AK, BearerToken, and APP) to authenticate requests.</li>
     * <li>The operation type is write (<code>write</code>), and operation logs are recorded for subsequent auditing.</li>
     * </ul>
     * 
     * @param request the request parameters of GetChatSession  GetChatSessionRequest
     * @return GetChatSessionResponse
     */
    @Override
    public CompletableFuture<GetChatSessionResponse> getChatSession(GetChatSessionRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("GetChatSession").setMethod(HttpMethod.GET).setPathRegex("/openapi/getChatSession").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(GetChatSessionResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<GetChatSessionResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Queries the basic information, digital worker list, and visible business scope of the workspace for version confirmation and rereading after conflicts.</p>
     * 
     * @param request the request parameters of GetCollaborationGroup  GetCollaborationGroupRequest
     * @return GetCollaborationGroupResponse
     */
    @Override
    public CompletableFuture<GetCollaborationGroupResponse> getCollaborationGroup(GetCollaborationGroupRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("GetCollaborationGroup").setMethod(HttpMethod.POST).setPathRegex("/openapi/getCollaborationGroup").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(GetCollaborationGroupResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<GetCollaborationGroupResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Returns the graphs, core object types, direct associates, two-hop associates, analysis views, and property candidates required to configure the business scope. This operation is read-only and can only be queried by storage management administrators. The invoker must be a valid member of the current tenant. Otherwise, ERR.Robject.Auth.PermissionDenied is returned.</p>
     * 
     * @param request the request parameters of GetCollaborationGroupBusinessScopeOptions  GetCollaborationGroupBusinessScopeOptionsRequest
     * @return GetCollaborationGroupBusinessScopeOptionsResponse
     */
    @Override
    public CompletableFuture<GetCollaborationGroupBusinessScopeOptionsResponse> getCollaborationGroupBusinessScopeOptions(GetCollaborationGroupBusinessScopeOptionsRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("GetCollaborationGroupBusinessScopeOptions").setMethod(HttpMethod.POST).setPathRegex("/openapi/getCollaborationGroupBusinessScopeOptions").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(GetCollaborationGroupBusinessScopeOptionsResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<GetCollaborationGroupBusinessScopeOptionsResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Retrieves the body, preview URL, or short-term download URL of a file generated by a digital employee conversation. This operation supports USER_OUTPUT_ITEM file references in workflow nodes. The caller must pass permission verification for the tenant, space member, and file source. You do not need to register the file as a work item artifact. This operation does not accept artifactId.</p>
     * 
     * @param request the request parameters of GetCollaborationGroupOutputItemPreview  GetCollaborationGroupOutputItemPreviewRequest
     * @return GetCollaborationGroupOutputItemPreviewResponse
     */
    @Override
    public CompletableFuture<GetCollaborationGroupOutputItemPreviewResponse> getCollaborationGroupOutputItemPreview(GetCollaborationGroupOutputItemPreviewRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("GetCollaborationGroupOutputItemPreview").setMethod(HttpMethod.POST).setPathRegex("/openapi/getCollaborationGroupOutputItemPreview").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(GetCollaborationGroupOutputItemPreviewResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<GetCollaborationGroupOutputItemPreviewResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>This OpenAPI operation retrieves the full Schema YAML by merging the active schema with the user\&quot;s personal draft (personal token only).
     *     Workflow:
     *     1. Identity verification in the draft domain (personal token only; deployment or system-level tokens are rejected) and semantic view permission check.
     *     2. Returns the full active YAML if no personal draft exists (underlying short path); returns the merged full YAML if a draft exists for editor display and pre-publish preview.
     *     Error codes:
     *     - ERR.User.TokenUserOnly: Personal drafts support only user tokens.
     *     - ERR.GraphSchema.*: The graph does not exist.</p>
     * 
     * @param request the request parameters of GetGraphDraftAssembled  GetGraphDraftAssembledRequest
     * @return GetGraphDraftAssembledResponse
     */
    @Override
    public CompletableFuture<GetGraphDraftAssembledResponse> getGraphDraftAssembled(GetGraphDraftAssembledRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("GetGraphDraftAssembled").setMethod(HttpMethod.POST).setPathRegex("/openapi/getGraphDraftAssembled").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(GetGraphDraftAssembledResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<GetGraphDraftAssembledResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Reads the active schema_content and securely trims it based on the READ permissions for semantic resources of the token user.</p>
     * 
     * @param request the request parameters of GetGraphSchema  GetGraphSchemaRequest
     * @return GetGraphSchemaResponse
     */
    @Override
    public CompletableFuture<GetGraphSchemaResponse> getGraphSchema(GetGraphSchemaRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("GetGraphSchema").setMethod(HttpMethod.POST).setPathRegex("/openapi/getGraphSchema").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(GetGraphSchemaResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<GetGraphSchemaResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Retrieves the complete active schema of a graph from the management perspective through OpenAPI. This operation does not perform resource-level permission trimming and requires semantic view permissions at the entry point.
     *     The graphStatus and hasDraft fields reflect the personal draft and publish status from the perspective of the current caller.
     *     Deployment or system-level tokens do not have personal identities, so hasDraft is always false.
     *     Error codes:
     *     - ERR.GraphSchema.GraphSchemaNotFound: The graph does not exist.</p>
     * 
     * @param request the request parameters of GetGraphSchemaDetail  GetGraphSchemaDetailRequest
     * @return GetGraphSchemaDetailResponse
     */
    @Override
    public CompletableFuture<GetGraphSchemaDetailResponse> getGraphSchemaDetail(GetGraphSchemaDetailRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("GetGraphSchemaDetail").setMethod(HttpMethod.POST).setPathRegex("/openapi/getGraphSchemaDetail").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(GetGraphSchemaDetailResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<GetGraphSchemaDetailResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Queries visible materials in a specified space in read-only mode. Unauthorized and invalid references are rejected, and the space directory is not initialized.</p>
     * 
     * @param request the request parameters of GetGroupSource  GetGroupSourceRequest
     * @return GetGroupSourceResponse
     */
    @Override
    public CompletableFuture<GetGroupSourceResponse> getGroupSource(GetGroupSourceRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("GetGroupSource").setMethod(HttpMethod.POST).setPathRegex("/openapi/getGroupSource").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(GetGroupSourceResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<GetGroupSourceResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <h2>Request description</h2>
     * <ul>
     * <li>This API queries the expiration time of the latest standard package instance created for a specified tenant.</li>
     * <li>If no relevant standard package instance is found, the <code>found</code> field returns <code>False</code>.</li>
     * <li>You can specify the tenant ID to query by using the <code>tenantId</code> parameter. By default, the tenant ID of the caller is used.</li>
     * <li>The request method is POST, and the request must be sent over HTTPS.</li>
     * <li>Valid authentication information, such as an AccessKey pair, bearer token, or application credential, is required to complete the request.</li>
     * </ul>
     * 
     * @param request the request parameters of GetInstanceExpireTime  GetInstanceExpireTimeRequest
     * @return GetInstanceExpireTimeResponse
     */
    @Override
    public CompletableFuture<GetInstanceExpireTimeResponse> getInstanceExpireTime(GetInstanceExpireTimeRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("GetInstanceExpireTime").setMethod(HttpMethod.POST).setPathRegex("/openapi/getInstanceExpireTime").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(GetInstanceExpireTimeResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<GetInstanceExpireTimeResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Requires the platform user identity of the current tenant and knowledge base management permissions for the target knowledge base. Read-only content permissions are insufficient to call this operation. Only the root folder of a standard enterprise self-managed knowledge base is supported. Personal spaces, group knowledge bases, any subdirectory, and special knowledge bases are not supported. This operation does not create configurations. If the Settings for ALL were not explicitly configured historically for the associate pattern, SPECIFIED is returned. The meaning of an empty list must be interpreted in conjunction with the pattern. The historical default value for the version summary is false. To modify these configurations, call UpdateTenantDirectory. To read LLM Wiki configurations, call GetKnowledgeBaseSmartIndexConfiguration.</p>
     * 
     * @param request the request parameters of GetKnowledgeBaseConfiguration  GetKnowledgeBaseConfigurationRequest
     * @return GetKnowledgeBaseConfigurationResponse
     */
    @Override
    public CompletableFuture<GetKnowledgeBaseConfigurationResponse> getKnowledgeBaseConfiguration(GetKnowledgeBaseConfigurationRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("GetKnowledgeBaseConfiguration").setMethod(HttpMethod.POST).setPathRegex("/openapi/getKnowledgeBaseConfiguration").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(GetKnowledgeBaseConfigurationResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<GetKnowledgeBaseConfigurationResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Requires an active member identity in the current tenant. Target knowledge base management or users with visibility permissions to the knowledge base content can read it. Only the root folder of a standard enterprise knowledge base is supported. If not configured, it returns enabled=false, revision=0, and lifecycle=DISABLED, without creating a configuration, node, or bill. Read the revision before updating to use as the expectedRevision for UpdateKnowledgeBaseSmartIndexConfiguration. After updating, you can use this operation to query the asynchronous build and cleanup status.</p>
     * 
     * @param request the request parameters of GetKnowledgeBaseSmartIndexConfiguration  GetKnowledgeBaseSmartIndexConfigurationRequest
     * @return GetKnowledgeBaseSmartIndexConfigurationResponse
     */
    @Override
    public CompletableFuture<GetKnowledgeBaseSmartIndexConfigurationResponse> getKnowledgeBaseSmartIndexConfiguration(GetKnowledgeBaseSmartIndexConfigurationRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("GetKnowledgeBaseSmartIndexConfiguration").setMethod(HttpMethod.POST).setPathRegex("/openapi/getKnowledgeBaseSmartIndexConfiguration").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(GetKnowledgeBaseSmartIndexConfigurationResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<GetKnowledgeBaseSmartIndexConfigurationResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <h2>Request description</h2>
     * <ul>
     * <li>This API operation is used to retrieve the details of a specific knowledge entry in the enterprise knowledge base.</li>
     * <li>To call this operation, you must have the DEVELOPMENT_KB_VIEW feature permission.</li>
     * <li>The knowledge entry details include but are not limited to the knowledge type, name, and description.</li>
     * <li>You must provide the sourceId parameter in the request to identify the knowledge entry to query.</li>
     * <li>The tenantId parameter is optional. By default, the tenant ID of the caller is used.</li>
     * <li>Authentication is supported through AK, BearerToken, or APP.</li>
     * <li>Security constraint: tenant_id and user_id can only be derived from the authenticated identity.</li>
     * </ul>
     * 
     * @param request the request parameters of GetKnowledgeBaseSource  GetKnowledgeBaseSourceRequest
     * @return GetKnowledgeBaseSourceResponse
     */
    @Override
    public CompletableFuture<GetKnowledgeBaseSourceResponse> getKnowledgeBaseSource(GetKnowledgeBaseSourceRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("GetKnowledgeBaseSource").setMethod(HttpMethod.POST).setPathRegex("/openapi/getKnowledgeBaseSource").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(GetKnowledgeBaseSourceResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<GetKnowledgeBaseSourceResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Manages memory for personal or specified writing collaboration workspaces based on the authenticated user. The workspace mode inherits the permissions of active members.</p>
     * 
     * @param request the request parameters of GetMemoryAutoExtractionSwitch  GetMemoryAutoExtractionSwitchRequest
     * @return GetMemoryAutoExtractionSwitchResponse
     */
    @Override
    public CompletableFuture<GetMemoryAutoExtractionSwitchResponse> getMemoryAutoExtractionSwitch(GetMemoryAutoExtractionSwitchRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("GetMemoryAutoExtractionSwitch").setMethod(HttpMethod.POST).setPathRegex("/openapi/getMemoryAutoExtractionSwitch").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(GetMemoryAutoExtractionSwitchResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<GetMemoryAutoExtractionSwitchResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Manages personal memories or memories in a specified writing collaboration workspace based on the authenticated user. In workspace mode, the permissions of active members are applied.</p>
     * 
     * @param request the request parameters of GetMemoryDetail  GetMemoryDetailRequest
     * @return GetMemoryDetailResponse
     */
    @Override
    public CompletableFuture<GetMemoryDetailResponse> getMemoryDetail(GetMemoryDetailRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("GetMemoryDetail").setMethod(HttpMethod.POST).setPathRegex("/openapi/getMemoryDetail").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(GetMemoryDetailResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<GetMemoryDetailResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Queries the complete details of an instance node.</p>
     * 
     * @param request the request parameters of GetNodeDetail  GetNodeDetailRequest
     * @return GetNodeDetailResponse
     */
    @Override
    public CompletableFuture<GetNodeDetailResponse> getNodeDetail(GetNodeDetailRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("GetNodeDetail").setMethod(HttpMethod.POST).setPathRegex("/openapi/getNodeDetail").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(GetNodeDetailResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<GetNodeDetailResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <h2>Request description</h2>
     * <ul>
     * <li>This API operation is used to upload files to the enterprise knowledge base.</li>
     * <li>You must have the DEVELOPMENT_KB_MANAGE feature permission to call this API operation.</li>
     * <li>When uploading a file, you must provide the OSS persistence address of the file (filePath).</li>
     * <li>Optional parameters include the public access URL and original file name of the file to enhance the completeness of the file information.</li>
     * <li>If directoryId is specified, the file is placed in the corresponding enterprise knowledge base directory. Otherwise, the file is bound to the default root directory of the current digital employee by default.</li>
     * <li>You can use sourceTags to add tags to resources for subsequent management and retrieval.</li>
     * <li>This operation triggers a billing bill (UNSTRUCTURED_PARSE). Make sure that your account balance is sufficient.</li>
     * </ul>
     * 
     * @param request the request parameters of GetScheduledTaskConversationRecords  GetScheduledTaskConversationRecordsRequest
     * @return GetScheduledTaskConversationRecordsResponse
     */
    @Override
    public CompletableFuture<GetScheduledTaskConversationRecordsResponse> getScheduledTaskConversationRecords(GetScheduledTaskConversationRecordsRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("GetScheduledTaskConversationRecords").setMethod(HttpMethod.GET).setPathRegex("/openapi/getScheduledTaskConversationRecords").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(GetScheduledTaskConversationRecordsResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<GetScheduledTaskConversationRecordsResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <h2>Request description</h2>
     * <ul>
     * <li>This API operation is used to upload files to the enterprise knowledge base.</li>
     * <li>You must have the DEVELOPMENT_KB_MANAGE feature permission to call this API operation.</li>
     * <li>When uploading a file, you must provide the OSS persistence address of the file (filePath).</li>
     * <li>Optional parameters include the public access URL of the file and the original file name to enhance the completeness of the file information.</li>
     * <li>If directoryId is specified, the file is placed in the corresponding enterprise knowledge base directory. Otherwise, the file is bound to the default root directory of the current digital employee by default.</li>
     * <li>You can add tags to resources by using sourceTags for subsequent management and retrieval.</li>
     * <li>This operation starts a billing bill (UNSTRUCTURED_PARSE). Make sure that your account balance is sufficient.</li>
     * </ul>
     * 
     * @param request the request parameters of GetScheduledTaskExecutionDetail  GetScheduledTaskExecutionDetailRequest
     * @return GetScheduledTaskExecutionDetailResponse
     */
    @Override
    public CompletableFuture<GetScheduledTaskExecutionDetailResponse> getScheduledTaskExecutionDetail(GetScheduledTaskExecutionDetailRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("GetScheduledTaskExecutionDetail").setMethod(HttpMethod.GET).setPathRegex("/openapi/getScheduledTaskExecutionDetail").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(GetScheduledTaskExecutionDetailResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<GetScheduledTaskExecutionDetailResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <h2>Request description</h2>
     * <ul>
     * <li>This API operation uploads files to the enterprise knowledge base.</li>
     * <li>You must have the <code>DEVELOPMENT_KB_MANAGE</code> feature permission to call this API operation.</li>
     * <li>You must provide the OSS persistence address (<code>filePath</code>) of the file when uploading a file.</li>
     * <li>Optional parameters include the public access URL and original file name to improve the completeness of file information.</li>
     * <li>If you specify <code>directoryId</code>, the file is placed in the specified enterprise knowledge base directory. Otherwise, the file is bound to the default root directory of the current digital employee.</li>
     * <li>You can use <code>sourceTags</code> to add tags to resources for subsequent management and retrieval.</li>
     * <li>This operation generates a bill (UNSTRUCTURED_PARSE). Make sure that your account balance is sufficient.</li>
     * </ul>
     * 
     * @param request the request parameters of GetScheduledTaskExecutionRecords  GetScheduledTaskExecutionRecordsRequest
     * @return GetScheduledTaskExecutionRecordsResponse
     */
    @Override
    public CompletableFuture<GetScheduledTaskExecutionRecordsResponse> getScheduledTaskExecutionRecords(GetScheduledTaskExecutionRecordsRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("GetScheduledTaskExecutionRecords").setMethod(HttpMethod.GET).setPathRegex("/openapi/getScheduledTaskExecutionRecords").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(GetScheduledTaskExecutionRecordsResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<GetScheduledTaskExecutionRecordsResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Queries the channels and methods available to the current user for scheduled task push notifications.</p>
     * 
     * @param request the request parameters of GetScheduledTaskPushOptions  GetScheduledTaskPushOptionsRequest
     * @return GetScheduledTaskPushOptionsResponse
     */
    @Override
    public CompletableFuture<GetScheduledTaskPushOptionsResponse> getScheduledTaskPushOptions(GetScheduledTaskPushOptionsRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("GetScheduledTaskPushOptions").setMethod(HttpMethod.POST).setPathRegex("/openapi/getScheduledTaskPushOptions").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(GetScheduledTaskPushOptionsResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<GetScheduledTaskPushOptionsResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * @deprecated OpenAPI GetScheduledTaskUnderstandDetail is deprecated  * @description ## Request description
     * - This operation uploads files to the enterprise knowledge base.
     * - You must have the DEVELOPMENT_KB_MANAGE feature permission to call this API.
     * - When uploading a file, you must provide the OSS persistence address of the file (filePath).
     * - Optional parameters include the public access URL and original file name of the file to enhance the completeness of the file information.
     * - If directoryId is specified, the file is placed in the corresponding enterprise knowledge base directory. Otherwise, the file is bound to the default root directory of the current digital employee.
     * - You can use sourceTags to add tags to resources for subsequent management and retrieval.
     * - This operation triggers a bill (UNSTRUCTURED_PARSE). Make sure that your account balance is sufficient.
     * 
     * @param request the request parameters of GetScheduledTaskUnderstandDetail  GetScheduledTaskUnderstandDetailRequest
     * @return GetScheduledTaskUnderstandDetailResponse
     */
    @Deprecated
    @Override
    public CompletableFuture<GetScheduledTaskUnderstandDetailResponse> getScheduledTaskUnderstandDetail(GetScheduledTaskUnderstandDetailRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("GetScheduledTaskUnderstandDetail").setMethod(HttpMethod.GET).setPathRegex("/openapi/getScheduledTaskUnderstandDetail").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(GetScheduledTaskUnderstandDetailResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<GetScheduledTaskUnderstandDetailResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Queries the status, progress, and whether follow-up questions are allowed for a specified execution.</p>
     * 
     * @param request the request parameters of GetSessionScanExecution  GetSessionScanExecutionRequest
     * @return GetSessionScanExecutionResponse
     */
    @Override
    public CompletableFuture<GetSessionScanExecutionResponse> getSessionScanExecution(GetSessionScanExecutionRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("GetSessionScanExecution").setMethod(HttpMethod.GET).setPathRegex("/openapi/getSessionScanExecution").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(GetSessionScanExecutionResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<GetSessionScanExecutionResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Retrieves semantic optimization suggestions accessible to the user in a paginated format. For custom analysis, returns the initial report by default or the response for a specified turn.</p>
     * 
     * @param request the request parameters of GetSessionScanResult  GetSessionScanResultRequest
     * @return GetSessionScanResultResponse
     */
    @Override
    public CompletableFuture<GetSessionScanResultResponse> getSessionScanResult(GetSessionScanResultRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("GetSessionScanResult").setMethod(HttpMethod.GET).setPathRegex("/openapi/getSessionScanResult").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(GetSessionScanResultResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<GetSessionScanResultResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Retrieves the current version, full configuration, and available operations of a task for confirmation before editing or running.</p>
     * 
     * @param request the request parameters of GetSessionScanTask  GetSessionScanTaskRequest
     * @return GetSessionScanTaskResponse
     */
    @Override
    public CompletableFuture<GetSessionScanTaskResponse> getSessionScanTask(GetSessionScanTaskRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("GetSessionScanTask").setMethod(HttpMethod.GET).setPathRegex("/openapi/getSessionScanTask").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(GetSessionScanTaskResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<GetSessionScanTaskResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <h2>Request description</h2>
     * <p>Queries skill details by SkillCode or SkillName, including metadata, input parameter schema, and SKILL.md summary.</p>
     * <ul>
     * <li><strong>TenantId</strong>: Optional common parameter. Passed through to the backend header by the gateway. If not provided, the default tenant of the current caller is used.</li>
     * <li><strong>SkillCode</strong>: Mutually exclusive with SkillName. If both are provided, SkillCode takes precedence.</li>
     * <li><strong>SkillName</strong>: Mutually exclusive with SkillCode. Returns <code>ERR.SkillHub.SkillNameAmbiguous</code> if the name is not unique within the tenant.</li>
     * <li><strong>ViewMode</strong>: Optional. <code>draft</code> (draft/edit view) or <code>published</code> (published view, default).</li>
     * <li><strong>IncludeSkillFiles</strong>: Optional. Specifies whether to return the complete skill file tree (SKILL.md / scripts / templates). Default value: <code>false</code>.</li>
     * </ul>
     * 
     * @param request the request parameters of GetSkill  GetSkillRequest
     * @return GetSkillResponse
     */
    @Override
    public CompletableFuture<GetSkillResponse> getSkill(GetSkillRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("GetSkill").setMethod(HttpMethod.POST).setPathRegex("/openapi/getSkill").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(GetSkillResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<GetSkillResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <h2>Request description</h2>
     * <p>Queries the current status and result of an asynchronous task by using RunId.</p>
     * <ul>
     * <li><strong>State machine</strong>: Running (PENDING/RUNNING) → Succeeded / Failed / Cancelled</li>
     * <li><strong>TenantId</strong>: Optional common parameter passed through by the gateway. The backend verifies that RunId belongs to the current tenant. Otherwise, ERR.SkillHub.RunNotFound is returned to prevent existence leakage.</li>
     * <li><strong>IncludeLogs</strong>: Optional. Specifies whether to return execution logs. Default value: false.
     * If the execution succeeds, Result.Content[] is an array of MCP-style content blocks (Text / File / Image).</li>
     * </ul>
     * 
     * @param request the request parameters of GetSkillRun  GetSkillRunRequest
     * @return GetSkillRunResponse
     */
    @Override
    public CompletableFuture<GetSkillRunResponse> getSkillRun(GetSkillRunRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("GetSkillRun").setMethod(HttpMethod.POST).setPathRegex("/openapi/getSkillRun").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(GetSkillRunResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<GetSkillRunResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <h2>Request description</h2>
     * <ul>
     * <li>The tenant_id parameter is derived only from the authenticated identity. If passed in the request body, it is ignored.</li>
     * <li>The response does not expose audit fields such as creator or modifier. The unstructured_docs[].content field is not returned by default to avoid large response payloads.</li>
     * <li>Set the includeDetails parameter to true to retrieve additional details, including settings, notes, structuredTables, and unstructuredDocs.</li>
     * </ul>
     * 
     * @param request the request parameters of GetSource  GetSourceRequest
     * @return GetSourceResponse
     */
    @Override
    public CompletableFuture<GetSourceResponse> getSource(GetSourceRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("GetSource").setMethod(HttpMethod.POST).setPathRegex("/openapi/getSource").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(GetSourceResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<GetSourceResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <h2>Request description</h2>
     * <p>This API generates a signed URL for uploading files directly to Alibaba Cloud Object Storage Service (OSS) based on provided information such as the file name. Users can upload files directly to the specified OSS location without routing through an intermediate server, which improves efficiency and security.</p>
     * <ul>
     * <li><strong>Security constraints</strong>: The tenant_id and user_id are derived solely from the authenticated identity. Even if provided in the request body, they are ignored.</li>
     * <li><strong>Default value</strong>: If the expires parameter is not specified, the default expiration time is 3600 seconds (1 hour).</li>
     * <li><strong>Content-Type</strong>: If contentType is not provided, the system attempts to automatically infer the file type.</li>
     * <li><strong>Scope</strong>: The scope parameter defines whether the data source belongs to a personal or enterprise knowledge base. By default, this parameter may not need to be set.</li>
     * </ul>
     * 
     * @param request the request parameters of GetSourceUploadSignature  GetSourceUploadSignatureRequest
     * @return GetSourceUploadSignatureResponse
     */
    @Override
    public CompletableFuture<GetSourceUploadSignatureResponse> getSourceUploadSignature(GetSourceUploadSignatureRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("GetSourceUploadSignature").setMethod(HttpMethod.POST).setPathRegex("/openapi/getSourceUploadSignature").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(GetSourceUploadSignatureResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<GetSourceUploadSignatureResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Queries to-do items without triggering the read status side effect. Specify one of the following parameters: todoId, workItemId, or messageId. The priority order is todoId &gt; workItemId &gt; messageId.</p>
     * 
     * @param request the request parameters of GetTodo  GetTodoRequest
     * @return GetTodoResponse
     */
    @Override
    public CompletableFuture<GetTodoResponse> getTodo(GetTodoRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("GetTodo").setMethod(HttpMethod.POST).setPathRegex("/openapi/getTodo").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(GetTodoResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<GetTodoResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Queries the details of a to-do item. If the current caller is a pending assignee, the readAt field is automatically populated to mark the item as read.</p>
     * 
     * @param request the request parameters of GetTodoDetail  GetTodoDetailRequest
     * @return GetTodoDetailResponse
     */
    @Override
    public CompletableFuture<GetTodoDetailResponse> getTodoDetail(GetTodoDetailRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("GetTodoDetail").setMethod(HttpMethod.POST).setPathRegex("/openapi/getTodoDetail").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(GetTodoDetailResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<GetTodoDetailResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Retrieves the INSTANCE token for a user and ensures that it is in an active state (idempotent).
     *     Business logic:
     *     1. Obtains user_id from identity (caller_type=user is enforced).
     *     2. Constructs an AuthContext and delegates permission verification to UserTokenAuthorizedService.
     *     3. Calls ensure_active_token:
     *        - If an ACTIVE token exists, returns the token in plaintext as-is (no reset, no key rotation).
     *        - If an INACTIVE token exists, automatically re-enables it and returns the plaintext.
     *        - If no token exists (or only expired RESET records exist), creates a new token and returns the plaintext.
     *     Difference from EnableToken: When an ACTIVE token already exists, EnableToken returns only the masked value. This operation guarantees that a usable plaintext credential is returned without destroying the existing token.</p>
     * 
     * @param request the request parameters of GetTokenEnsureEnable  GetTokenEnsureEnableRequest
     * @return GetTokenEnsureEnableResponse
     */
    @Override
    public CompletableFuture<GetTokenEnsureEnableResponse> getTokenEnsureEnable(GetTokenEnsureEnableRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("GetTokenEnsureEnable").setMethod(HttpMethod.POST).setPathRegex("/openapi/getTokenEnsureEnable").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(GetTokenEnsureEnableResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<GetTokenEnsureEnableResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Queries the INSTANCE token status of a user.
     *     Business logic:
     *     1. Retrieves user_id from identity (caller_type=user is required).
     *     2. Constructs an AuthContext and delegates permission verification to UserTokenAuthorizedService.
     *     3. Queries the ACTIVE INSTANCE token.
     *     4. If the token exists, returns enabled=True with the masked value and creation time.
     *     5. If the token does not exist, returns enabled=False.</p>
     * 
     * @param request the request parameters of GetTokenInfo  GetTokenInfoRequest
     * @return GetTokenInfoResponse
     */
    @Override
    public CompletableFuture<GetTokenInfoResponse> getTokenInfo(GetTokenInfoRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("GetTokenInfo").setMethod(HttpMethod.POST).setPathRegex("/openapi/getTokenInfo").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(GetTokenInfoResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<GetTokenInfoResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Queries user details by using OpenAPI.
     *     Business orchestration:
     *     1. Locate the user by wnUserId or accountId.
     *     2. Query the mapping information of the user in the current tenant, including the status, join time, and last logon time.
     *     3. Query the list of roles assigned to the user in the current tenant.
     *     4. Query the list of user groups to which the user belongs in the current tenant.
     *     5. Assemble the response.
     *     Error codes:
     *     - ERR.User.NotFound: The user does not exist.
     *     - ERR.User.NotInTenant: The user does not belong to the current tenant.</p>
     * 
     * @param request the request parameters of GetUser  GetUserRequest
     * @return GetUserResponse
     */
    @Override
    public CompletableFuture<GetUserResponse> getUser(GetUserRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("GetUser").setMethod(HttpMethod.POST).setPathRegex("/openapi/getUser").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(GetUserResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<GetUserResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <h2>Request description</h2>
     * <ul>
     * <li>This API retrieves the credit usage details of the current logged-on user, including the credit limit, consumed credits, and remaining credits.</li>
     * <li>The data is sourced from the real-time Redis cache to ensure the immediacy of the information.</li>
     * <li>You can specify a tenant ID to query the credit usage of users under a specific tenant. By default, the default tenant of the caller is used.</li>
     * <li>You can optionally provide RequestId as a request identifier, but it is not required.</li>
     * </ul>
     * 
     * @param request the request parameters of GetUserCreditUsage  GetUserCreditUsageRequest
     * @return GetUserCreditUsageResponse
     */
    @Override
    public CompletableFuture<GetUserCreditUsageResponse> getUserCreditUsage(GetUserCreditUsageRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("GetUserCreditUsage").setMethod(HttpMethod.POST).setPathRegex("/openapi/getUserCreditUsage").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(GetUserCreditUsageResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<GetUserCreditUsageResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <h2>Request description</h2>
     * <ul>
     * <li>This operation retrieves the details of a specified user group, including the basic information of the user group, parent user group information, list of direct child user groups, and list of direct members.</li>
     * <li><code>userGroupId</code> is a required parameter and must be provided in the request body.</li>
     * <li><code>tenantId</code> is an optional parameter and can be passed as a query string.</li>
     * <li>The operation supports multiple authentication methods, including AK, BearerToken, and APP authentication.</li>
     * <li>The content type for both requests and responses is <code>application/json</code>.</li>
     * <li>Make sure you have the required permissions, such as <code>winnexo:GetUserGroup</code>, to successfully call this operation.</li>
     * </ul>
     * 
     * @param request the request parameters of GetUserGroup  GetUserGroupRequest
     * @return GetUserGroupResponse
     */
    @Override
    public CompletableFuture<GetUserGroupResponse> getUserGroup(GetUserGroupRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("GetUserGroup").setMethod(HttpMethod.POST).setPathRegex("/openapi/getUserGroup").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(GetUserGroupResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<GetUserGroupResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <ul>
     * <li>This operation returns the detailed information of the current authenticated user.</li>
     * <li>If the tenant information is invalid, the corresponding error message is returned.</li>
     * <li><code>tenantId</code> is an optional parameter. If it is not provided, the default tenant ID of the caller is used.</li>
     * <li>The returned data includes the user profile (such as the username and avatar URL), role preference settings, and details of all affiliated tenants.</li>
     * <li>Note that if the currently logged-on tenant is a system tenant (that is, <code>tenantId=10000</code>), it is explicitly identified in the response.</li>
     * </ul>
     * 
     * @param request the request parameters of GetUserInfo  GetUserInfoRequest
     * @return GetUserInfoResponse
     */
    @Override
    public CompletableFuture<GetUserInfoResponse> getUserInfo(GetUserInfoRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("GetUserInfo").setMethod(HttpMethod.GET).setPathRegex("/openapi/getUserInfo").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(GetUserInfoResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<GetUserInfoResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Retrieves the details of a work item visible to valid members in the current collaboration space.</p>
     * 
     * @param request the request parameters of GetWorkItem  GetWorkItemRequest
     * @return GetWorkItemResponse
     */
    @Override
    public CompletableFuture<GetWorkItemResponse> getWorkItem(GetWorkItemRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("GetWorkItem").setMethod(HttpMethod.POST).setPathRegex("/openapi/getWorkItem").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(GetWorkItemResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<GetWorkItemResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Redirects to the short-term signed download URL of an artifact with an HTTP 302 status code after validating the caller\&quot;s work item permissions.</p>
     * 
     * @param request the request parameters of GetWorkItemArtifactAccess  GetWorkItemArtifactAccessRequest
     * @return GetWorkItemArtifactAccessResponse
     */
    @Override
    public CompletableFuture<GetWorkItemArtifactAccessResponse> getWorkItemArtifactAccess(GetWorkItemArtifactAccessRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("GetWorkItemArtifactAccess").setMethod(HttpMethod.GET).setPathRegex("/openapi/getWorkItemArtifactAccess").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(GetWorkItemArtifactAccessResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<GetWorkItemArtifactAccessResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Redirects to the short-term preview URL of the specified attachment with an HTTP 302 status code after validating the caller\&quot;s work item permissions.</p>
     * 
     * @param request the request parameters of GetWorkItemAttachmentAccess  GetWorkItemAttachmentAccessRequest
     * @return GetWorkItemAttachmentAccessResponse
     */
    @Override
    public CompletableFuture<GetWorkItemAttachmentAccessResponse> getWorkItemAttachmentAccess(GetWorkItemAttachmentAccessRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("GetWorkItemAttachmentAccess").setMethod(HttpMethod.GET).setPathRegex("/openapi/getWorkItemAttachmentAccess").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(GetWorkItemAttachmentAccessResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<GetWorkItemAttachmentAccessResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * @param request the request parameters of GetWorkItemAudit  GetWorkItemAuditRequest
     * @return GetWorkItemAuditResponse
     */
    @Override
    public CompletableFuture<GetWorkItemAuditResponse> getWorkItemAudit(GetWorkItemAuditRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("GetWorkItemAudit").setMethod(HttpMethod.POST).setPathRegex("/openapi/getWorkItemAudit").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(GetWorkItemAuditResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<GetWorkItemAuditResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Queries the run summaries of each node in a work item.</p>
     * 
     * @param request the request parameters of GetWorkItemRunSummaries  GetWorkItemRunSummariesRequest
     * @return GetWorkItemRunSummariesResponse
     */
    @Override
    public CompletableFuture<GetWorkItemRunSummariesResponse> getWorkItemRunSummaries(GetWorkItemRunSummariesRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("GetWorkItemRunSummaries").setMethod(HttpMethod.POST).setPathRegex("/openapi/getWorkItemRunSummaries").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(GetWorkItemRunSummariesResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<GetWorkItemRunSummariesResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Reads the instance based on the current member and work item visibility.</p>
     * 
     * @param request the request parameters of GetWorkflowInstance  GetWorkflowInstanceRequest
     * @return GetWorkflowInstanceResponse
     */
    @Override
    public CompletableFuture<GetWorkflowInstanceResponse> getWorkflowInstance(GetWorkflowInstanceRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("GetWorkflowInstance").setMethod(HttpMethod.POST).setPathRegex("/openapi/getWorkflowInstance").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(GetWorkflowInstanceResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<GetWorkflowInstanceResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * @param request the request parameters of GetWorkflowNodeConfiguration  GetWorkflowNodeConfigurationRequest
     * @return GetWorkflowNodeConfigurationResponse
     */
    @Override
    public CompletableFuture<GetWorkflowNodeConfigurationResponse> getWorkflowNodeConfiguration(GetWorkflowNodeConfigurationRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("GetWorkflowNodeConfiguration").setMethod(HttpMethod.POST).setPathRegex("/openapi/getWorkflowNodeConfiguration").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(GetWorkflowNodeConfigurationResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<GetWorkflowNodeConfigurationResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Retrieves the current configuration of a workflow template in a collaboration space as a valid member.</p>
     * 
     * @param request the request parameters of GetWorkflowTemplate  GetWorkflowTemplateRequest
     * @return GetWorkflowTemplateResponse
     */
    @Override
    public CompletableFuture<GetWorkflowTemplateResponse> getWorkflowTemplate(GetWorkflowTemplateRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("GetWorkflowTemplate").setMethod(HttpMethod.POST).setPathRegex("/openapi/getWorkflowTemplate").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(GetWorkflowTemplateResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<GetWorkflowTemplateResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Grants authorization to an authorized user or user group to use a specified digital worker.
     *     Business logic:
     *     1. Constructs an AuthContext from the identity.
     *     2. Validates mutual exclusivity in the request body: either userIds or userGroupIds must be specified.
     *     3. Delegates execution to AgentAuthorizationAuthorizedService.grant_authorization.
     *     4. Performs pre-checks: MANAGE permission and agent existence. The AuthorizedService layer executes this, performing authentication before proceeding to expose the existence.
     *     5. Updates existing authorization records, including expire_date and permissions.</p>
     * 
     * @param request the request parameters of GrantAgentUsers  GrantAgentUsersRequest
     * @return GrantAgentUsersResponse
     */
    @Override
    public CompletableFuture<GrantAgentUsersResponse> grantAgentUsers(GrantAgentUsersRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("GrantAgentUsers").setMethod(HttpMethod.POST).setPathRegex("/openapi/grantAgentUsers").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(GrantAgentUsersResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<GrantAgentUsersResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Imports a portable template in JSON format and creates a new template, regardless of whether a template with the same name already exists.</p>
     * 
     * @param request the request parameters of ImportWorkflowTemplate  ImportWorkflowTemplateRequest
     * @return ImportWorkflowTemplateResponse
     */
    @Override
    public CompletableFuture<ImportWorkflowTemplateResponse> importWorkflowTemplate(ImportWorkflowTemplateRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("ImportWorkflowTemplate").setMethod(HttpMethod.POST).setPathRegex("/openapi/importWorkflowTemplate").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(ImportWorkflowTemplateResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<ImportWorkflowTemplateResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <h2>Request description</h2>
     * <p>Uses paging to query published platform announcements that are effective within the current database time window. The identity used to invoke the operation must be a real user with the announcement viewing permission in the system O&amp;M tenant.</p>
     * 
     * @param request the request parameters of ListActiveAnnouncements  ListActiveAnnouncementsRequest
     * @return ListActiveAnnouncementsResponse
     */
    @Override
    public CompletableFuture<ListActiveAnnouncementsResponse> listActiveAnnouncements(ListActiveAnnouncementsRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("ListActiveAnnouncements").setMethod(HttpMethod.POST).setPathRegex("/openapi/listActiveAnnouncements").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(ListActiveAnnouncementsResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<ListActiveAnnouncementsResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <h2>Request description</h2>
     * <ul>
     * <li>This operation supports two modes. If directoryId is empty or set to \&quot;root\&quot;, it returns the top-level list of the knowledge base. If directoryId has a specific value, it performs a drill-down operation and returns the subdirectories and resources under the specified directory.</li>
     * <li>tenantId is a common parameter. If you do not specify this parameter, the tenant ID of the caller is used by default.</li>
     * <li>In drill-down mode (when directoryId is not empty), you can use the sourceTypes parameter to filter resources of specific types.</li>
     * <li>You can customize the sort field (sortField) and sort order (sortOrder). Invalid values are reset to the default settings.</li>
     * <li>The search feature applies only when retrieving the top-level list and supports only fuzzy matching for names or descriptions.</li>
     * <li>For security purposes, tenant_id is strictly obtained from the authentication identity and cannot be passed in the request body.</li>
     * </ul>
     * 
     * @param request the request parameters of ListAdminKnowledgeBases  ListAdminKnowledgeBasesRequest
     * @return ListAdminKnowledgeBasesResponse
     */
    @Override
    public CompletableFuture<ListAdminKnowledgeBasesResponse> listAdminKnowledgeBases(ListAdminKnowledgeBasesRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("ListAdminKnowledgeBases").setMethod(HttpMethod.POST).setPathRegex("/openapi/listAdminKnowledgeBases").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(ListAdminKnowledgeBasesResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<ListAdminKnowledgeBasesResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Queries the enterprise public connections visible to the current user and the connections bound to a specified digital worker. Query separately for multiple workers. After selecting an available connection, send the connection code and the applicable environment identifier with the message.</p>
     * 
     * @param request the request parameters of ListAgentConnections  ListAgentConnectionsRequest
     * @return ListAgentConnectionsResponse
     */
    @Override
    public CompletableFuture<ListAgentConnectionsResponse> listAgentConnections(ListAgentConnectionsRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("ListAgentConnections").setMethod(HttpMethod.POST).setPathRegex("/openapi/listAgentConnections").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(ListAgentConnectionsResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<ListAgentConnectionsResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Queries all digital employees of a tenant, including deactivated ones.
     *     Business logic:
     *     1. Constructs an AuthContext from the identity.
     *     2. Delegates to AgentAuthorizationAuthorizedService.list_agents to perform permission verification (APPLICATION_AGENT_VIEW).
     *     3. Returns the rich fields of all digital employees of the tenant (operatingObjectName, displayName, authMode, and isActive).
     *     4. System-level tokens are automatically allowed through ctx.skip_permission.
     *     Difference from listAuthorizedAgents: This operation returns all digital employees of the tenant (including deactivated ones and without authorization filtering), and carries rich fields such as displayName and isActive for display on the management end.</p>
     * 
     * @param request the request parameters of ListAgents  ListAgentsRequest
     * @return ListAgentsResponse
     */
    @Override
    public CompletableFuture<ListAgentsResponse> listAgents(ListAgentsRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("ListAgents").setMethod(HttpMethod.POST).setPathRegex("/openapi/listAgents").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(ListAgentsResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<ListAgentsResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <h2>Request description</h2>
     * <ul>
     * <li>For use only with the Winnexo lightweight workspace.</li>
     * <li>Uses the existing time, direction, and pageSize time watermark protocol to read messages in a specified group chat.</li>
     * <li>Does not add start and end time ranges. The response does not include DWS raw objects, attachment locators, or temporary download URLs.</li>
     * </ul>
     * 
     * @param request the request parameters of ListAliDingGroupMessages  ListAliDingGroupMessagesRequest
     * @return ListAliDingGroupMessagesResponse
     */
    @Override
    public CompletableFuture<ListAliDingGroupMessagesResponse> listAliDingGroupMessages(ListAliDingGroupMessagesRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("ListAliDingGroupMessages").setMethod(HttpMethod.POST).setPathRegex("/openapi/listAliDingGroupMessages").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(ListAliDingGroupMessagesResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<ListAliDingGroupMessagesResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <h2>Request description</h2>
     * <ul>
     * <li>For use only with the Winnexo lightweight workspace.</li>
     * <li>Queries DingTalk meeting transcripts that the current platform user has permission to access, based on the startTime and endTime provided by the caller.</li>
     * <li>The time must include a time zone. The API does not use recentDays and does not determine the time range on behalf of the caller.</li>
     * </ul>
     * 
     * @param request the request parameters of ListAliDingMinutes  ListAliDingMinutesRequest
     * @return ListAliDingMinutesResponse
     */
    @Override
    public CompletableFuture<ListAliDingMinutesResponse> listAliDingMinutes(ListAliDingMinutesRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("ListAliDingMinutes").setMethod(HttpMethod.POST).setPathRegex("/openapi/listAliDingMinutes").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(ListAliDingMinutesResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<ListAliDingMinutesResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Paginates authorization records by secure application prefix after APP/MANAGE authorization.</p>
     * 
     * @param request the request parameters of ListAppResourcePermissionRecords  ListAppResourcePermissionRecordsRequest
     * @return ListAppResourcePermissionRecordsResponse
     */
    @Override
    public CompletableFuture<ListAppResourcePermissionRecordsResponse> listAppResourcePermissionRecords(ListAppResourcePermissionRecordsRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("ListAppResourcePermissionRecords").setMethod(HttpMethod.POST).setPathRegex("/openapi/listAppResourcePermissionRecords").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(ListAppResourcePermissionRecordsResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<ListAppResourcePermissionRecordsResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Enforces the application prefix. The VIEW permission is required for querying your own resources, and the MANAGE permission is required for querying resources on behalf of others.</p>
     * 
     * @param request the request parameters of ListAppResourceUserPermissions  ListAppResourceUserPermissionsRequest
     * @return ListAppResourceUserPermissionsResponse
     */
    @Override
    public CompletableFuture<ListAppResourceUserPermissionsResponse> listAppResourceUserPermissions(ListAppResourceUserPermissionsRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("ListAppResourceUserPermissions").setMethod(HttpMethod.POST).setPathRegex("/openapi/listAppResourceUserPermissions").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(ListAppResourceUserPermissionsResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<ListAppResourceUserPermissionsResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Queries a list of agent names for which the current caller (or a specified target user) has the specified permissions (USE or MANAGE).
     *     Business logic:
     *     1. Constructs an AuthContext from the identity.
     *     2. Delegates the query to AgentAuthorizationAuthorizedService.list_authorized_agents.
     *     3. Returns all active agents in the tenant when skip_permission is set to True.
     *     4. Filters results for regular users based on authorization records and auth_mode.
     *     5. Requires the APPLICATION_AGENT_VIEW permission when targetUserId is passed to query on behalf of another user, and restricts the query to the current tenant.
     *        Throws a USER_NOT_IN_TENANT error if the target user is not a member of the current tenant, instead of silently returning an empty list.</p>
     * 
     * @param request the request parameters of ListAuthorizedAgents  ListAuthorizedAgentsRequest
     * @return ListAuthorizedAgentsResponse
     */
    @Override
    public CompletableFuture<ListAuthorizedAgentsResponse> listAuthorizedAgents(ListAuthorizedAgentsRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("ListAuthorizedAgents").setMethod(HttpMethod.POST).setPathRegex("/openapi/listAuthorizedAgents").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(ListAuthorizedAgentsResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<ListAuthorizedAgentsResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Queries the list of users and user groups authorized for a specific digital employee.
     * Business logic:</p>
     * <ol>
     * <li>Constructs an AuthContext from the identity.</li>
     * <li>Delegates the query execution to AgentAuthorizationAuthorizedService.list_authorized_users.</li>
     * <li>Performs permission verification at the AuthorizedService layer by using @require_permission(APPLICATION_AGENT_VIEW).</li>
     * <li>Displays only records with MANAGE permissions when auth_mode is set to ALL_USERS.</li>
     * </ol>
     * 
     * @param request the request parameters of ListAuthorizedUsers  ListAuthorizedUsersRequest
     * @return ListAuthorizedUsersResponse
     */
    @Override
    public CompletableFuture<ListAuthorizedUsersResponse> listAuthorizedUsers(ListAuthorizedUsersRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("ListAuthorizedUsers").setMethod(HttpMethod.POST).setPathRegex("/openapi/listAuthorizedUsers").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(ListAuthorizedUsersResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<ListAuthorizedUsersResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Queries published business actions visible to the current user. Supports joint matching with multiple digital employees, where matched items take priority. This query does not execute actions. After an action is selected, the action ID, published version, and name are sent along with the chat message.</p>
     * 
     * @param request the request parameters of ListAvailableBusinessActions  ListAvailableBusinessActionsRequest
     * @return ListAvailableBusinessActionsResponse
     */
    @Override
    public CompletableFuture<ListAvailableBusinessActionsResponse> listAvailableBusinessActions(ListAvailableBusinessActionsRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("ListAvailableBusinessActions").setMethod(HttpMethod.POST).setPathRegex("/openapi/listAvailableBusinessActions").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(ListAvailableBusinessActionsResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<ListAvailableBusinessActionsResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Enumerates all available organization synchronization configurations under the current tenant.
     *     Returns a list of configs in a unified format, covering four platform types:
     *     - <strong>wecom</strong>: Retrieves active WeCom SSO configurations from SsoProviderRegistry.
     *     - <strong>saml</strong>: Retrieves active SAML SSO configurations from SsoProviderRegistry, using idpEntityId as the corpId.
     *     - <strong>oauth2</strong>: Retrieves active OAuth2 SSO configurations from SsoProviderRegistry, using clientId as the corpId.
     *     - <strong>custom</strong>: Queries the database for purely custom organizations registered under the tenant.
     *     The client distinguishes processing logic based on the returned platformType. The corpId is a required parameter for subsequent synchronization API operations.</p>
     * 
     * @param request the request parameters of ListAvailableConfigs  ListAvailableConfigsRequest
     * @return ListAvailableConfigsResponse
     */
    @Override
    public CompletableFuture<ListAvailableConfigsResponse> listAvailableConfigs(ListAvailableConfigsRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("ListAvailableConfigs").setMethod(HttpMethod.POST).setPathRegex("/openapi/listAvailableConfigs").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(ListAvailableConfigsResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<ListAvailableConfigsResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <h2>Operation description</h2>
     * <ul>
     * <li>This operation queries a list of bills based on specified conditions.</li>
     * <li>You can filter bills by tenant, user, operation type, status, time range, business source, and other conditions.</li>
     * <li>Returns paginated bill data. The default number of entries per page is 20.</li>
     * <li>You can specify whether to filter out bills with zero credit consumption. By default, these bills are filtered out.</li>
     * <li>You must provide necessary authentication information, such as an AccessKey pair, bearer token, or application authentication, when you make a request.</li>
     * </ul>
     * 
     * @param request the request parameters of ListBilling  ListBillingRequest
     * @return ListBillingResponse
     */
    @Override
    public CompletableFuture<ListBillingResponse> listBilling(ListBillingRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("ListBilling").setMethod(HttpMethod.POST).setPathRegex("/openapi/listBilling").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(ListBillingResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<ListBillingResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Reads the connected DingTalk, AliDing, or WeCom group chat sources, paginated in ascending order by send time and message record ID. Each message includes the original text, as well as document content, image descriptions, or audio and video transcriptions arranged in the order they appear within the message. The caller must have read permissions for the source. Reading does not trigger attachment parsing. Pagination provides a real-time view, and historical backfilling may change pagination positions. Attachment content is provided by the Document Agent. For unparsed items, found=false and the local processing status are returned. Upstream failures return errors.</p>
     * 
     * @param request the request parameters of ListChatMessageContents  ListChatMessageContentsRequest
     * @return ListChatMessageContentsResponse
     */
    @Override
    public CompletableFuture<ListChatMessageContentsResponse> listChatMessageContents(ListChatMessageContentsRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("ListChatMessageContents").setMethod(HttpMethod.POST).setPathRegex("/openapi/listChatMessageContents").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(ListChatMessageContentsResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<ListChatMessageContentsResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <h2>Request description</h2>
     * <ul>
     * <li>This API supports filtering and sorting by multiple parameters, including tenant ID, page size, pagination token, keyword search, digital employee name, and update time range.</li>
     * <li>By default, the results are sorted in descending order by the <code>UpdatedAt</code> field.</li>
     * <li>If an invalid <code>NextToken</code> is provided or the <code>PageSize</code> exceeds the allowed range (1-100), the API returns a 400 error.</li>
     * </ul>
     * 
     * @param request the request parameters of ListChatSessions  ListChatSessionsRequest
     * @return ListChatSessionsResponse
     */
    @Override
    public CompletableFuture<ListChatSessionsResponse> listChatSessions(ListChatSessionsRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("ListChatSessions").setMethod(HttpMethod.GET).setPathRegex("/openapi/listChatSessions").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(ListChatSessionsResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<ListChatSessionsResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Queries active members of a specified workspace by using paging and supports searching by member display name. The caller must be an active member of the workspace in the current tenant. The isActive field indicates the enabling status of the tenant account and does not represent the employment status.</p>
     * 
     * @param request the request parameters of ListCollaborationGroupMembers  ListCollaborationGroupMembersRequest
     * @return ListCollaborationGroupMembersResponse
     */
    @Override
    public CompletableFuture<ListCollaborationGroupMembersResponse> listCollaborationGroupMembers(ListCollaborationGroupMembersRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("ListCollaborationGroupMembers").setMethod(HttpMethod.POST).setPathRegex("/openapi/listCollaborationGroupMembers").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(ListCollaborationGroupMembersResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<ListCollaborationGroupMembersResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Performs a paging query for the collaboration spaces that the user who invokes the operation has validly joined in the current tenant. Supports searching by space name. Only ACTIVE spaces are returned. An identity used to invoke the operation that is associated with a platform user is required, and deployment credentials without a user identity are not supported.</p>
     * 
     * @param request the request parameters of ListCollaborationGroups  ListCollaborationGroupsRequest
     * @return ListCollaborationGroupsResponse
     */
    @Override
    public CompletableFuture<ListCollaborationGroupsResponse> listCollaborationGroups(ListCollaborationGroupsRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("ListCollaborationGroups").setMethod(HttpMethod.POST).setPathRegex("/openapi/listCollaborationGroups").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(ListCollaborationGroupsResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<ListCollaborationGroupsResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Queries the personal draft changes of the current user in a specified graph by using OpenAPI (personal token only).
     *     Business orchestration:
     *     1. Draft domain identity verification (personal token only; deployment or system-level tokens are rejected) and semantic view permission verification.
     *     2. Returns the active drafts of the current user, including online change risks. In permission revocation scenarios, the underlying system automatically cleans up drafts without permissions (existing behavior).
     *     Online risk aggregation (riskCode and riskMessage) is serialized as a JSON string.
     *     Error codes:
     *     - ERR.User.TokenUserOnly: Personal drafts support only user tokens.
     *     - ERR.GraphSchema.*: The graph does not exist.</p>
     * 
     * @param request the request parameters of ListGraphDraftResources  ListGraphDraftResourcesRequest
     * @return ListGraphDraftResourcesResponse
     */
    @Override
    public CompletableFuture<ListGraphDraftResourcesResponse> listGraphDraftResources(ListGraphDraftResourcesRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("ListGraphDraftResources").setMethod(HttpMethod.POST).setPathRegex("/openapi/listGraphDraftResources").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(ListGraphDraftResourcesResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<ListGraphDraftResourcesResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Lists graphs from the management perspective in OpenAPI, including those in draft or publishing status.
     * Returns tenant-level active graphs. The graphStatus parameter has three states: PUBLISHED, DEVELOPING (the current user has an active draft), and
     * PUBLISHING (the current user is publishing). Deployment or system-level tokens do not have personal identities, so hasDraft is always false.
     * The keyword parameter matches graphName or displayName in a case-insensitive manner. If semanticTags is specified, graphs that match any of the specified tags are retained.</p>
     * 
     * @param request the request parameters of ListGraphSchemas  ListGraphSchemasRequest
     * @return ListGraphSchemasResponse
     */
    @Override
    public CompletableFuture<ListGraphSchemasResponse> listGraphSchemas(ListGraphSchemasRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("ListGraphSchemas").setMethod(HttpMethod.POST).setPathRegex("/openapi/listGraphSchemas").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(ListGraphSchemasResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<ListGraphSchemasResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Lists the published graphs under an identity tenant.
     *     The CLI mapping is <code>winnexo graph list</code>. <code>tenantId</code> is a required common parameter and is not included in the request body.
     *     The returned <code>graphName</code> can be directly used in <code>querySemanticKnowledge</code>. This query is consistent with the existing frontend graph list and does not filter by digital employee permissions. Specific semantic queries still verify the agent USE permission.
     *     Database exceptions are directly handled by the unified 5xx error handling and are not masked as a successful empty list.</p>
     * 
     * @param request the request parameters of ListGraphs  ListGraphsRequest
     * @return ListGraphsResponse
     */
    @Override
    public CompletableFuture<ListGraphsResponse> listGraphs(ListGraphsRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("ListGraphs").setMethod(HttpMethod.POST).setPathRegex("/openapi/listGraphs").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(ListGraphsResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<ListGraphsResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Allows valid members to list the root directory and all its descendant directories, including visible referenced directories marked as read-only. Results are not paginated and do not include resources. For the initial query, the internal root is initialized by using the existing service.</p>
     * 
     * @param request the request parameters of ListGroupDirectories  ListGroupDirectoriesRequest
     * @return ListGroupDirectoriesResponse
     */
    @Override
    public CompletableFuture<ListGroupDirectoriesResponse> listGroupDirectories(ListGroupDirectoriesRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("ListGroupDirectories").setMethod(HttpMethod.POST).setPathRegex("/openapi/listGroupDirectories").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(ListGroupDirectoriesResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<ListGroupDirectoriesResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Corresponds to the list-resources operation of the workspace. Valid members query direct child directories and resources based on the directory visibility scope. The results are paginated uniformly, with directories listed first, and include read-only references. If the directory is omitted or set to /root, the existing root initialization is used. If sourceTypes has a value, only resources are returned. The sourceStatus parameter follows the existing behavior where physical directories are retained and direct reference directories are not returned.</p>
     * 
     * @param request the request parameters of ListGroupDirectory  ListGroupDirectoryRequest
     * @return ListGroupDirectoryResponse
     */
    @Override
    public CompletableFuture<ListGroupDirectoryResponse> listGroupDirectory(ListGroupDirectoryRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("ListGroupDirectory").setMethod(HttpMethod.POST).setPathRegex("/openapi/listGroupDirectory").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(ListGroupDirectoryResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<ListGroupDirectoryResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Queries the in-site visible messages of an IM group bound to a Winnexo conversation by conversation ID. The caller must have member permissions for the corresponding workspace to read the complete history or paginate from the latest messages to older ones.</p>
     * 
     * @param request the request parameters of ListImGroupConversationMessages  ListImGroupConversationMessagesRequest
     * @return ListImGroupConversationMessagesResponse
     */
    @Override
    public CompletableFuture<ListImGroupConversationMessagesResponse> listImGroupConversationMessages(ListImGroupConversationMessagesRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("ListImGroupConversationMessages").setMethod(HttpMethod.GET).setPathRegex("/openapi/listImGroupConversationMessages").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(ListImGroupConversationMessagesResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<ListImGroupConversationMessagesResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Queries the node list of an instance.</p>
     * 
     * @param request the request parameters of ListInstanceNodes  ListInstanceNodesRequest
     * @return ListInstanceNodesResponse
     */
    @Override
    public CompletableFuture<ListInstanceNodesResponse> listInstanceNodes(ListInstanceNodesRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("ListInstanceNodes").setMethod(HttpMethod.POST).setPathRegex("/openapi/listInstanceNodes").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(ListInstanceNodesResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<ListInstanceNodesResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <h2>Request description</h2>
     * <ul>
     * <li>This API retrieves the category list (subdirectory tree) of an enterprise knowledge base. You must have the knowledge base view permission.</li>
     * <li>If the directoryId parameter is not provided, all category trees under the root directory of the enterprise knowledge base are returned. If directoryId is provided, the subdirectory tree with this directory as the root is returned.</li>
     * <li>You can use the sortField and sortOrder parameters to sort the results. By default, the results are sorted in descending order of creation time.</li>
     * <li>Security constraints: The tenant_id and user_id parameters are obtained only from the authenticated identity, and the caller must have the DEVELOPMENT_KB_VIEW feature permission.</li>
     * </ul>
     * 
     * @param request the request parameters of ListKnowledgeBaseDirectories  ListKnowledgeBaseDirectoriesRequest
     * @return ListKnowledgeBaseDirectoriesResponse
     */
    @Override
    public CompletableFuture<ListKnowledgeBaseDirectoriesResponse> listKnowledgeBaseDirectories(ListKnowledgeBaseDirectoriesRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("ListKnowledgeBaseDirectories").setMethod(HttpMethod.POST).setPathRegex("/openapi/listKnowledgeBaseDirectories").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(ListKnowledgeBaseDirectoriesResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<ListKnowledgeBaseDirectoriesResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Queries bound sources precisely by the graphName, objectType, and objectId triplet. The target object must exist and be readable by the current user. The identity is derived from the unified authentication chain. Specifying a user, tenant, or scope in the request body is not accepted.
     * Queries only TENANT resources visible to the current user within the current tenant. The knowledge base root, directory ancestors, and source content ACLs must all pass validation. Uses content visibility semantics. It does not require knowledge base management permissions and does not bypass content ACLs due to management permissions. For multi-directory bindings, only legally readable directories are displayed.
     * Does not return group, orphaned, or internally hidden knowledge assets. Binding filtering, resource permissions, hidden filtering, and deduplication all occur before total count calculation and pagination. The totalCount does not include invisible resources. Multiple bindings of the same source are counted only once, regardless of the processing status.
     * Returns sources, totalCount, page, and pageSize upon success. Returns an empty list and 0 if no matches are found. Returns an empty list and the actual authorized total count for out-of-bounds pages. Returns only basic resource fields. It does not return settings, signed URLs, or other object bindings. Pagination is based on real-time queries and does not provide cross-request snapshots.</p>
     * 
     * @param request the request parameters of ListKnowledgeBaseSourcesByObject  ListKnowledgeBaseSourcesByObjectRequest
     * @return ListKnowledgeBaseSourcesByObjectResponse
     */
    @Override
    public CompletableFuture<ListKnowledgeBaseSourcesByObjectResponse> listKnowledgeBaseSourcesByObject(ListKnowledgeBaseSourcesByObjectRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("ListKnowledgeBaseSourcesByObject").setMethod(HttpMethod.POST).setPathRegex("/openapi/listKnowledgeBaseSourcesByObject").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(ListKnowledgeBaseSourcesByObjectResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<ListKnowledgeBaseSourcesByObjectResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Queries the digital employees that the current caller is authorized to manage. This operation supports filtering by keyword, activation status, and graph, and sorts the results by technical name and digital employee ID. Null values for optional fields are treated as omitted, and pagination uses default values. The caller must be a valid member of the current tenant. Otherwise, the ERR.Robject.Auth.PermissionDenied error is returned.</p>
     * 
     * @param request the request parameters of ListManagedAgents  ListManagedAgentsRequest
     * @return ListManagedAgentsResponse
     */
    @Override
    public CompletableFuture<ListManagedAgentsResponse> listManagedAgents(ListManagedAgentsRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("ListManagedAgents").setMethod(HttpMethod.POST).setPathRegex("/openapi/listManagedAgents").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(ListManagedAgentsResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<ListManagedAgentsResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Queries subscriptions based on three independent dimensions: graphName, operatingObjectName, and objectType. Supports primary objects and explicit first-level associated objects. Uses opaque cursor pagination and is not limited by the 1,000-item display window of the subscription panel.</p>
     * 
     * @param request the request parameters of ListOperatingObjectFavorites  ListOperatingObjectFavoritesRequest
     * @return ListOperatingObjectFavoritesResponse
     */
    @Override
    public CompletableFuture<ListOperatingObjectFavoritesResponse> listOperatingObjectFavorites(ListOperatingObjectFavoritesRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("ListOperatingObjectFavorites").setMethod(HttpMethod.POST).setPathRegex("/openapi/listOperatingObjectFavorites").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(ListOperatingObjectFavoritesResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<ListOperatingObjectFavoritesResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>If collaborationGroupId is not provided, queries the personal outputs of the current caller. If provided, queries the outputs of the specified collaboration workspace and verifies the real-time access permissions of the current workspace members and source resources. The caller identity and tenant permissions are determined by the authentication context.
     * The sessionId parameter requires an exact match for a regular session, skill session, or node execution session. The tags parameter requires all specified labels to match simultaneously. The bizId parameter requires an exact match for the business ID of the file registration or associated workflow instance. The new conditions are combined with the existing operatingObjectName, itemType, keyword, and sharedOnly conditions using the AND operator, and are executed before counting and paging.
     * Tags and business IDs are derived from file registrations or workflow instance associations. Unregistered tags or business IDs are not inferred from titles. Pagination defaults to page 1 with 20 items per page, up to a maximum of 100 items, sorted in descending order by update time. The response structure remains compatible with the original API operation.
     * For versioned files, the latest published version is returned by default without expanding historical versions. This API operation does not currently support querying specific versions. Pagination and the total count are still based on the primary output records, deduplicated by outputId, and are not counted by the number of files or historical versions.
     * For versioned files, fileInfo.path is a time-sensitive download link attached to the published version and content revisions selected during the query. Downloads do not perform an automatic switchover to other versions published later. Invoke this API operation again to obtain a new link after the current one expires. Historical files that have not yet formed a published version may not return download information.</p>
     * 
     * @param request the request parameters of ListOutputFiles  ListOutputFilesRequest
     * @return ListOutputFilesResponse
     */
    @Override
    public CompletableFuture<ListOutputFilesResponse> listOutputFiles(ListOutputFilesRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("ListOutputFiles").setMethod(HttpMethod.POST).setPathRegex("/openapi/listOutputFiles").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(ListOutputFilesResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<ListOutputFilesResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <h2>Request description</h2>
     * <ul>
     * <li>This API drills down to query the subdirectories and resources in the My Resources directory.</li>
     * <li>When directoryId is set to \&quot;root\&quot;, the service automatically parses and returns the content in the default root directory of the current digital employee. If a specific directory ID is provided, the service returns the subdirectories and resources in that directory.</li>
     * <li>Security constraint: tenant_id and user_id must be derived from the authenticated identity information. These fields provided in the request body are ignored.</li>
     * <li>You can use the sourceTypes parameter to filter resources of specific types. When this parameter is specified, only resources that match the specified types are returned, and subdirectories are excluded.</li>
     * <li>Results can be sorted in ascending or descending order by the name, gmt_create, or gmt_modified field.</li>
     * <li>Pagination allows you to specify the number of items per page (up to 100) and the current page number.</li>
     * </ul>
     * 
     * @param request the request parameters of ListPersonalDirectoryContents  ListPersonalDirectoryContentsRequest
     * @return ListPersonalDirectoryContentsResponse
     */
    @Override
    public CompletableFuture<ListPersonalDirectoryContentsResponse> listPersonalDirectoryContents(ListPersonalDirectoryContentsRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("ListPersonalDirectoryContents").setMethod(HttpMethod.POST).setPathRegex("/openapi/listPersonalDirectoryContents").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(ListPersonalDirectoryContentsResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<ListPersonalDirectoryContentsResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Queries the bound sources based on the graphName, objectType, and objectId triplet. The target object must exist and be readable by the current user. The identity is derived from the unified authentication chain. The request body does not accept specified users, tenants, or scopes.
     * Queries only PERSONAL resources created by the current user within the current tenant and located under their valid personal directory tree. The directory root does not depend on the name. All directory ancestors must belong to the same tenant, have the same owner, and be of the personal type.
     * Does not return group, orphaned, or internally hidden knowledge assets. Binding filtering, resource permissions, hidden filtering, and deduplication occur before the total count calculation and pagination. The totalCount does not include invisible resources. Multiple bindings of the same source are counted only once, regardless of the processing status.
     * Returns sources, totalCount, page, and pageSize upon success. Returns an empty list and 0 if no match is found. Returns an empty list and the actual authorized total count for out-of-bounds pages. Returns only basic resource fields. Does not return settings, signed URLs, or other object bindings. Pagination is a real-time query and does not provide cross-request snapshots.</p>
     * 
     * @param request the request parameters of ListPersonalSourcesByObject  ListPersonalSourcesByObjectRequest
     * @return ListPersonalSourcesByObjectResponse
     */
    @Override
    public CompletableFuture<ListPersonalSourcesByObjectResponse> listPersonalSourcesByObject(ListPersonalSourcesByObjectRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("ListPersonalSourcesByObject").setMethod(HttpMethod.POST).setPathRegex("/openapi/listPersonalSourcesByObject").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(ListPersonalSourcesByObjectResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<ListPersonalSourcesByObjectResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Queries the list of built-in system roles.
     *     Business logic:
     *     1. Constructs an AuthContext from the identity.
     *     2. Delegates to UserManagementAuthorizedService.list_system_roles to perform permission verification (PLATFORM_USER_VIEW).
     *     3. Renders role names and descriptions based on the Accept-Language header in the request.
     *     4. Returns a fixed list of 7 built-in system roles.
     *     The returned roleCode field can be directly used for the roleCodes parameter in createUser or updateUser.</p>
     * 
     * @param request the request parameters of ListRoles  ListRolesRequest
     * @return ListRolesResponse
     */
    @Override
    public CompletableFuture<ListRolesResponse> listRoles(ListRolesRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("ListRoles").setMethod(HttpMethod.POST).setPathRegex("/openapi/listRoles").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(ListRolesResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<ListRolesResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <h2>Request description</h2>
     * <ul>
     * <li>This API operation is used to upload files to the enterprise knowledge base.</li>
     * <li>You must have the <code>DEVELOPMENT_KB_MANAGE</code> feature permission to call this API.</li>
     * <li>When uploading a file, you must provide the OSS persistence address of the file (<code>filePath</code>).</li>
     * <li>Optional parameters include the public access URL and original file name to enhance the completeness of file information.</li>
     * <li>If <code>directoryId</code> is specified, the file is placed in the corresponding enterprise knowledge base directory. Otherwise, it is bound to the default root directory of the current digital employee by default.</li>
     * <li>You can use <code>sourceTags</code> to add tags to resources for subsequent management and retrieval.</li>
     * <li>This operation triggers a billing statement (UNSTRUCTURED_PARSE). Make sure your account balance is sufficient.</li>
     * </ul>
     * 
     * @param request the request parameters of ListScheduledTasks  ListScheduledTasksRequest
     * @return ListScheduledTasksResponse
     */
    @Override
    public CompletableFuture<ListScheduledTasksResponse> listScheduledTasks(ListScheduledTasksRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("ListScheduledTasks").setMethod(HttpMethod.GET).setPathRegex("/openapi/listScheduledTasks").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(ListScheduledTasksResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<ListScheduledTasksResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Lists execution records in descending order of creation time with pagination. You can filter records by task definition.</p>
     * 
     * @param request the request parameters of ListSessionScanExecutions  ListSessionScanExecutionsRequest
     * @return ListSessionScanExecutionsResponse
     */
    @Override
    public CompletableFuture<ListSessionScanExecutionsResponse> listSessionScanExecutions(ListSessionScanExecutionsRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("ListSessionScanExecutions").setMethod(HttpMethod.GET).setPathRegex("/openapi/listSessionScanExecutions").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(ListSessionScanExecutionsResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<ListSessionScanExecutionsResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Retrieves the conversation history and unaccepted failed turns of a specified custom analysis execution by cursor.</p>
     * 
     * @param request the request parameters of ListSessionScanMessages  ListSessionScanMessagesRequest
     * @return ListSessionScanMessagesResponse
     */
    @Override
    public CompletableFuture<ListSessionScanMessagesResponse> listSessionScanMessages(ListSessionScanMessagesRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("ListSessionScanMessages").setMethod(HttpMethod.GET).setPathRegex("/openapi/listSessionScanMessages").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(ListSessionScanMessagesResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<ListSessionScanMessagesResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Lists the tasks of the current tenant in descending order of update time with pagination and allows filtering by execution mode.</p>
     * 
     * @param request the request parameters of ListSessionScanTasks  ListSessionScanTasksRequest
     * @return ListSessionScanTasksResponse
     */
    @Override
    public CompletableFuture<ListSessionScanTasksResponse> listSessionScanTasks(ListSessionScanTasksRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("ListSessionScanTasks").setMethod(HttpMethod.GET).setPathRegex("/openapi/listSessionScanTasks").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(ListSessionScanTasksResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<ListSessionScanTasksResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <h2>Request description</h2>
     * <p>This API retrieves a list of all skills visible to the current tenant. It supports filtering by digital worker binding relationship, skill source, tags, and keywords, and supports pagination.</p>
     * <h3>Request parameters</h3>
     * <ul>
     * <li><strong>TenantId</strong>: Optional. Common parameter. Passed through to the backend header by the gateway. If not specified, the default tenant of the current caller is used.</li>
     * <li><strong>FilterType</strong>: Optional. The skill filtering dimension. Valid values: <code>ALL</code> (all published skills), <code>BUILTIN</code> (published built-in skills), <code>CUSTOM</code> (published custom skills), and <code>DRAFT</code> (drafts, including published skills with unpublished changes). Default value: <code>ALL</code>.</li>
     * <li><strong>Tags</strong>: Optional. Filters by tags. A match occurs if any tag in the array is hit.</li>
     * <li><strong>Keyword</strong>: Optional. Performs fuzzy matching by skill name or description.</li>
     * <li><strong>Page</strong>: Optional. The page number. Minimum value: 1. Default value: 1.</li>
     * <li><strong>PageSize</strong>: Optional. The number of entries per page. Valid values: 1 to 100. Default value: 20.</li>
     * <li><strong>OperatingObjectName</strong>: Optional. The name of the digital worker. If specified, filters by binding relationship. Must be used together with BindStatus.</li>
     * <li><strong>BindStatus</strong>: Optional. The binding status. Valid values: <code>BOUND</code> (bound) and <code>UNBOUND</code> (unbound global skills).</li>
     * </ul>
     * <h3>Response parameters</h3>
     * <p>The response includes the skill list <code>items</code>, the total count <code>total</code>, the current page <code>page</code>, and the number of entries per page <code>pageSize</code>.</p>
     * 
     * @param request the request parameters of ListSkills  ListSkillsRequest
     * @return ListSkillsResponse
     */
    @Override
    public CompletableFuture<ListSkillsResponse> listSkills(ListSkillsRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("ListSkills").setMethod(HttpMethod.POST).setPathRegex("/openapi/listSkills").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(ListSkillsResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<ListSkillsResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Performs a paged query with paging to retrieve sources and usage statistics. Returns only the data for the current query purpose without other report sections. For enterprises, only knowledge base super administrators are allowed. For a single workspace, storage management administrators or the SUPER_ADMIN of the current tenant platform are allowed. For all workspaces, only the platform SUPER_ADMIN is allowed. This feature is not available for individual users, and group credentials cannot be used across workspaces. The time refers to the reporting and ingestion time, which is left-closed and right-open, with a maximum span of 366 days. Knowledge bases are filtered based on the current attach. The three API operations do not guarantee the same snapshot across requests.</p>
     * 
     * @param request the request parameters of ListSourceUsageStatistics  ListSourceUsageStatisticsRequest
     * @return ListSourceUsageStatisticsResponse
     */
    @Override
    public CompletableFuture<ListSourceUsageStatisticsResponse> listSourceUsageStatistics(ListSourceUsageStatisticsRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("ListSourceUsageStatistics").setMethod(HttpMethod.POST).setPathRegex("/openapi/listSourceUsageStatistics").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(ListSourceUsageStatisticsResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<ListSourceUsageStatisticsResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <h2>Request description</h2>
     * <ul>
     * <li>This API performs a paged query of folder contents and resources in an enterprise knowledge base with paging support.</li>
     * <li>It supports filtering and sorting by multiple parameters, such as directoryId, page, pageSize, sortField, and sortOrder.</li>
     * <li>The sourceTypes parameter allows you to filter by resource type. Separate multiple types with commas.</li>
     * <li>If directoryId is not provided or is set to root, the root folder list of the knowledge base is queried by default.</li>
     * <li>The default sorting field is name, and the default sorting order is ascending (asc).</li>
     * </ul>
     * 
     * @param request the request parameters of ListTenantDirectory  ListTenantDirectoryRequest
     * @return ListTenantDirectoryResponse
     */
    @Override
    public CompletableFuture<ListTenantDirectoryResponse> listTenantDirectory(ListTenantDirectoryRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("ListTenantDirectory").setMethod(HttpMethod.POST).setPathRegex("/openapi/listTenantDirectory").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(ListTenantDirectoryResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<ListTenantDirectoryResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Performs a paging query for the to-do list of the current user. Filters within a group use union, and filters across groups use intersection. If no filters are specified, all items are returned.</p>
     * 
     * @param request the request parameters of ListTodos  ListTodosRequest
     * @return ListTodosResponse
     */
    @Override
    public CompletableFuture<ListTodosResponse> listTodos(ListTodosRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("ListTodos").setMethod(HttpMethod.POST).setPathRegex("/openapi/listTodos").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(ListTodosResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<ListTodosResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <h2>Request description</h2>
     * <p>This operation queries the complete user group hierarchy for a specified tenant, including the basic information of each user group and the list of its direct child user groups. You can use the <code>tenantId</code> parameter to specify the ID of the tenant that you want to query. If you do not specify this parameter, the tenant ID of the caller is used by default.</p>
     * <h3>Considerations</h3>
     * <ul>
     * <li>This operation returns only the number of direct members and the number of direct child user groups. It does not include information about indirect members or child groups.</li>
     * <li>The external synchronization status field is empty when data is normal. It is populated only when data is out of sync between an external system, such as WeCom, and the internal system.</li>
     * </ul>
     * 
     * @param request the request parameters of ListUserGroups  ListUserGroupsRequest
     * @return ListUserGroupsResponse
     */
    @Override
    public CompletableFuture<ListUserGroupsResponse> listUserGroups(ListUserGroupsRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("ListUserGroups").setMethod(HttpMethod.POST).setPathRegex("/openapi/listUserGroups").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(ListUserGroupsResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<ListUserGroupsResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <h2>Request description</h2>
     * <ul>
     * <li>This operation returns the subdirectories and READY resources of a specified directory based on the frontend criteria of the enterprise knowledge base.</li>
     * <li>The user identity and directory visibility scope are derived from the OpenAPI authentication context.</li>
     * <li>If sourceTypes is specified, only resources are returned. The keyword parameter only searches the current directory level.</li>
     * </ul>
     * 
     * @param request the request parameters of ListUserVisibleKnowledgeBaseContents  ListUserVisibleKnowledgeBaseContentsRequest
     * @return ListUserVisibleKnowledgeBaseContentsResponse
     */
    @Override
    public CompletableFuture<ListUserVisibleKnowledgeBaseContentsResponse> listUserVisibleKnowledgeBaseContents(ListUserVisibleKnowledgeBaseContentsRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("ListUserVisibleKnowledgeBaseContents").setMethod(HttpMethod.POST).setPathRegex("/openapi/listUserVisibleKnowledgeBaseContents").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(ListUserVisibleKnowledgeBaseContentsResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<ListUserVisibleKnowledgeBaseContentsResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <h2>Request description</h2>
     * <ul>
     * <li>This operation queries the visible enterprise knowledge bases for the platform user mapped by the OpenAPI authentication identity.</li>
     * <li>Both the tenant and user identities are determined by the authentication context. Callers cannot expand the visibility scope through business parameters.</li>
     * <li><code>tenantId</code> is an optional common parameter. <code>keyword</code> can be used to filter by knowledge base name or description.</li>
     * </ul>
     * 
     * @param request the request parameters of ListUserVisibleKnowledgeBases  ListUserVisibleKnowledgeBasesRequest
     * @return ListUserVisibleKnowledgeBasesResponse
     */
    @Override
    public CompletableFuture<ListUserVisibleKnowledgeBasesResponse> listUserVisibleKnowledgeBases(ListUserVisibleKnowledgeBasesRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("ListUserVisibleKnowledgeBases").setMethod(HttpMethod.POST).setPathRegex("/openapi/listUserVisibleKnowledgeBases").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(ListUserVisibleKnowledgeBasesResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<ListUserVisibleKnowledgeBasesResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Performs a paging query for the list of tenant members by using OpenAPI.
     *     Business orchestration:
     *     1. Parse filter conditions (roleCodes → role_ids).
     *     2. Invoke UserTenantMappingRepository.query_paged_tenant_members to perform a paging query.
     *     3. Convert role_id in the result to roleCode and assemble the response.
     *     Error codes:
     *     - Throws a fault when the roleCode parameter is invalid.</p>
     * 
     * @param request the request parameters of ListUsers  ListUsersRequest
     * @return ListUsersResponse
     */
    @Override
    public CompletableFuture<ListUsersResponse> listUsers(ListUsersRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("ListUsers").setMethod(HttpMethod.POST).setPathRegex("/openapi/listUsers").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(ListUsersResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<ListUsersResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <h2>Request description</h2>
     * <ul>
     * <li>This operation queries all subdirectories and resources under a specified knowledge base directory for a specific digital employee.</li>
     * <li>The user must have the USE permission on the target digital employee, and the digital employee must have access to the directory and its subdirectories specified in the request.</li>
     * <li>You must provide the digital employee name (operatingObjectName) and the ID of the directory to query (directoryId) in the request. Other parameters such as pagination information and sorting methods are optional.</li>
     * <li>The response includes a list of subdirectories and resources under the directory, and supports pagination by page number.</li>
     * <li>The sourceStatus field is fixed to filter resources in the READY state.</li>
     * <li>For security purposes, tenant_id and user_id are obtained only from the authenticated identity. Even if the caller passes them in the request body, they are ignored.</li>
     * </ul>
     * 
     * @param request the request parameters of ListVisibleKnowledgeBaseContents  ListVisibleKnowledgeBaseContentsRequest
     * @return ListVisibleKnowledgeBaseContentsResponse
     */
    @Override
    public CompletableFuture<ListVisibleKnowledgeBaseContentsResponse> listVisibleKnowledgeBaseContents(ListVisibleKnowledgeBaseContentsRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("ListVisibleKnowledgeBaseContents").setMethod(HttpMethod.POST).setPathRegex("/openapi/listVisibleKnowledgeBaseContents").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(ListVisibleKnowledgeBaseContentsResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<ListVisibleKnowledgeBaseContentsResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <h2>Request description</h2>
     * <ul>
     * <li>This API operation retrieves the list of top-level directories in the knowledge base that are visible to a specified digital employee (operation object) within the enterprise.</li>
     * </ul>
     * 
     * @param request the request parameters of ListVisibleKnowledgeBases  ListVisibleKnowledgeBasesRequest
     * @return ListVisibleKnowledgeBasesResponse
     */
    @Override
    public CompletableFuture<ListVisibleKnowledgeBasesResponse> listVisibleKnowledgeBases(ListVisibleKnowledgeBasesRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("ListVisibleKnowledgeBases").setMethod(HttpMethod.POST).setPathRegex("/openapi/listVisibleKnowledgeBases").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(ListVisibleKnowledgeBasesResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<ListVisibleKnowledgeBasesResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Lists all historical artifacts of a work item that authorized members can access.</p>
     * 
     * @param request the request parameters of ListWorkItemArtifacts  ListWorkItemArtifactsRequest
     * @return ListWorkItemArtifactsResponse
     */
    @Override
    public CompletableFuture<ListWorkItemArtifactsResponse> listWorkItemArtifacts(ListWorkItemArtifactsRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("ListWorkItemArtifacts").setMethod(HttpMethod.POST).setPathRegex("/openapi/listWorkItemArtifacts").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(ListWorkItemArtifactsResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<ListWorkItemArtifactsResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Lists work items visible to valid members in the current workspace with pagination. Supports both page/pageSize and nextToken/maxResults parameters, with token-based pagination taking precedence.</p>
     * 
     * @param request the request parameters of ListWorkItems  ListWorkItemsRequest
     * @return ListWorkItemsResponse
     */
    @Override
    public CompletableFuture<ListWorkItemsResponse> listWorkItems(ListWorkItemsRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("ListWorkItems").setMethod(HttpMethod.POST).setPathRegex("/openapi/listWorkItems").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(ListWorkItemsResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<ListWorkItemsResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Reuses the detail projection to avoid mixing the work item list with the instance status.</p>
     * 
     * @param request the request parameters of ListWorkflowInstances  ListWorkflowInstancesRequest
     * @return ListWorkflowInstancesResponse
     */
    @Override
    public CompletableFuture<ListWorkflowInstancesResponse> listWorkflowInstances(ListWorkflowInstancesRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("ListWorkflowInstances").setMethod(HttpMethod.POST).setPathRegex("/openapi/listWorkflowInstances").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(ListWorkflowInstancesResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<ListWorkflowInstancesResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Queries all versions of a workflow template for valid members. Returns draft and submitted versions in descending order of version number, and marks the unique effective version.</p>
     * 
     * @param request the request parameters of ListWorkflowTemplateVersions  ListWorkflowTemplateVersionsRequest
     * @return ListWorkflowTemplateVersionsResponse
     */
    @Override
    public CompletableFuture<ListWorkflowTemplateVersionsResponse> listWorkflowTemplateVersions(ListWorkflowTemplateVersionsRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("ListWorkflowTemplateVersions").setMethod(HttpMethod.POST).setPathRegex("/openapi/listWorkflowTemplateVersions").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(ListWorkflowTemplateVersionsResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<ListWorkflowTemplateVersionsResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Searches for valid templates in the current collaboration workspace with pagination for valid members. Both page/pageSize and nextToken/maxResults are supported, but the token takes precedence.</p>
     * 
     * @param request the request parameters of ListWorkflowTemplates  ListWorkflowTemplatesRequest
     * @return ListWorkflowTemplatesResponse
     */
    @Override
    public CompletableFuture<ListWorkflowTemplatesResponse> listWorkflowTemplates(ListWorkflowTemplatesRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("ListWorkflowTemplates").setMethod(HttpMethod.POST).setPathRegex("/openapi/listWorkflowTemplates").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(ListWorkflowTemplatesResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<ListWorkflowTemplatesResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Marks to-do items as read for the current user. The markAllRead parameter takes precedence over todoIds. If both are empty, no error is returned.</p>
     * 
     * @param request the request parameters of MarkTodosRead  MarkTodosReadRequest
     * @return MarkTodosReadResponse
     */
    @Override
    public CompletableFuture<MarkTodosReadResponse> markTodosRead(MarkTodosReadRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("MarkTodosRead").setMethod(HttpMethod.POST).setPathRegex("/openapi/markTodosRead").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(MarkTodosReadResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<MarkTodosReadResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Only active members who created the resource or storage management administrators can shift a resource within the physical folder tree of the same workspace. The source and target must be valid and distinct folder IDs, and the resource must reside in the source folder. Referenced resources are read-only. The sourceId is preserved and not re-parsed. A successful local attach does not guarantee downstream path synchronization. Duplicate requests may report that the resource is not in the source folder. Query the location first.</p>
     * 
     * @param request the request parameters of MoveGroupResource  MoveGroupResourceRequest
     * @return MoveGroupResourceResponse
     */
    @Override
    public CompletableFuture<MoveGroupResourceResponse> moveGroupResource(MoveGroupResourceRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("MoveGroupResource").setMethod(HttpMethod.POST).setPathRegex("/openapi/moveGroupResource").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(MoveGroupResourceResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<MoveGroupResourceResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <h2>Request description</h2>
     * <ul>
     * <li><strong>Authentication process</strong>:<ol>
     * <li>Basic authentication is handled uniformly by the root router (<code>request.state.openapi_identity</code>).</li>
     * <li>This handler verifies the <code>DEVELOPMENT_KB_MANAGE</code> feature permission.</li>
     * </ol>
     * </li>
     * <li><strong>Operation steps</strong>:<ol>
     * <li>Check that the source directory and target directory are not the same.</li>
     * <li>Confirm that the target directory exists.</li>
     * <li>Verify that the resource to be moved is actually located in the source directory.</li>
     * <li>Update the directory binding relationship of the resource.</li>
     * <li>Make a best-effort attempt to update <code>source.settings[&quot;knowledge_id&quot;]</code> to the target knowledge base ID.</li>
     * <li>Make a best-effort attempt to notify DocumentAgent to synchronize <code>knowledge_id</code> and <code>update_time</code>.</li>
     * </ol>
     * </li>
     * <li><strong>Security constraints</strong>:<ul>
     * <li><code>tenant_id</code> and <code>user_id</code> must come from the authenticated identity.</li>
     * <li>The caller must have KB management permissions.</li>
     * </ul>
     * </li>
     * </ul>
     * 
     * @param request the request parameters of MoveKnowledgeBaseResource  MoveKnowledgeBaseResourceRequest
     * @return MoveKnowledgeBaseResourceResponse
     */
    @Override
    public CompletableFuture<MoveKnowledgeBaseResourceResponse> moveKnowledgeBaseResource(MoveKnowledgeBaseResourceRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("MoveKnowledgeBaseResource").setMethod(HttpMethod.POST).setPathRegex("/openapi/moveKnowledgeBaseResource").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(MoveKnowledgeBaseResourceResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<MoveKnowledgeBaseResourceResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <h2>Request description</h2>
     * <ul>
     * <li><strong>The source directory and the destination directory cannot be the same</strong>. Otherwise, the <code>ERR.Robject.UserDirectory.InvalidOperation</code> error is returned.</li>
     * <li><strong>The destination directory must exist</strong>. Otherwise, the <code>ERR.Robject.UserDirectory.DirectoryNotFound</code> error is returned.</li>
     * <li><strong>The resource to be moved must exist in the source directory</strong>. Otherwise, the <code>ERR.Robject.UserDirectory.ResourceNotInDirectory</code> error is returned.</li>
     * <li>After the resource is moved, the system attempts to notify DocumentAgent to update the new path (source_path) of the resource. This step is best-effort. Even if it fails, the overall success status of the operation is not affected, and only an error log is recorded.</li>
     * <li>For security purposes, the value of tenant_id can only be obtained from the authenticated identity information.</li>
     * </ul>
     * 
     * @param request the request parameters of MoveResource  MoveResourceRequest
     * @return MoveResourceResponse
     */
    @Override
    public CompletableFuture<MoveResourceResponse> moveResource(MoveResourceRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("MoveResource").setMethod(HttpMethod.POST).setPathRegex("/openapi/moveResource").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(MoveResourceResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<MoveResourceResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <h2>Request description</h2>
     * <p>Takes a platform announcement offline idempotently based on the announcement ID. Returns <code>changed=true</code> when a PUBLISHED announcement is taken offline for the first time. Returns <code>changed=false</code> if the announcement is already offline or expired.
     * The calling identity must belong to the system O&amp;M tenant and have announcement management permissions.</p>
     * 
     * @param request the request parameters of OfflineAnnouncement  OfflineAnnouncementRequest
     * @return OfflineAnnouncementResponse
     */
    @Override
    public CompletableFuture<OfflineAnnouncementResponse> offlineAnnouncement(OfflineAnnouncementRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("OfflineAnnouncement").setMethod(HttpMethod.POST).setPathRegex("/openapi/offlineAnnouncement").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(OfflineAnnouncementResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<OfflineAnnouncementResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Pauses the entire workflow bound to a work item by an active member.</p>
     * 
     * @param request the request parameters of PauseWorkItem  PauseWorkItemRequest
     * @return PauseWorkItemResponse
     */
    @Override
    public CompletableFuture<PauseWorkItemResponse> pauseWorkItem(PauseWorkItemRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("PauseWorkItem").setMethod(HttpMethod.POST).setPathRegex("/openapi/pauseWorkItem").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(PauseWorkItemResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<PauseWorkItemResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Valid members can preview physical or referenced materials in a specified workspace. Read access is denied for cross-workspace, unreferenced, or invisible materials.</p>
     * 
     * @param request the request parameters of PreviewGroupSource  PreviewGroupSourceRequest
     * @return PreviewGroupSourceResponse
     */
    @Override
    public CompletableFuture<PreviewGroupSourceResponse> previewGroupSource(PreviewGroupSourceRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("PreviewGroupSource").setMethod(HttpMethod.POST).setPathRegex("/openapi/previewGroupSource").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(PreviewGroupSourceResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<PreviewGroupSourceResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <h2>Request description</h2>
     * <ul>
     * <li>This operation previews the content of a specified knowledge item in an enterprise knowledge base.</li>
     * <li>You must have the <code>DEVELOPMENT_KB_VIEW</code> feature permission to call this API operation.</li>
     * <li><code>sourceId</code> is a required parameter used to identify the knowledge item to preview.</li>
     * <li>The optional <code>tenantId</code> parameter allows you to specify a tenant ID. If not provided, the default tenant ID of the caller is used.</li>
     * <li>Multiple preview types are supported, including but not limited to images, audio, video, and text.</li>
     * </ul>
     * 
     * @param request the request parameters of PreviewKnowledgeBaseSource  PreviewKnowledgeBaseSourceRequest
     * @return PreviewKnowledgeBaseSourceResponse
     */
    @Override
    public CompletableFuture<PreviewKnowledgeBaseSourceResponse> previewKnowledgeBaseSource(PreviewKnowledgeBaseSourceRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("PreviewKnowledgeBaseSource").setMethod(HttpMethod.POST).setPathRegex("/openapi/previewKnowledgeBaseSource").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(PreviewKnowledgeBaseSourceResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<PreviewKnowledgeBaseSourceResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Previews the outputs that the current calling user has permission to access based on the output item ID. This operation supports managed versions, archived history, unversioned history, and non-file outputs such as emails and slide decks. If a short-term preview or download URL is returned, you must call this operation again after the URL expires.</p>
     * 
     * @param request the request parameters of PreviewOutputFile  PreviewOutputFileRequest
     * @return PreviewOutputFileResponse
     */
    @Override
    public CompletableFuture<PreviewOutputFileResponse> previewOutputFile(PreviewOutputFileRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("PreviewOutputFile").setMethod(HttpMethod.POST).setPathRegex("/openapi/previewOutputFile").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(PreviewOutputFileResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<PreviewOutputFileResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <h2>Request description</h2>
     * <ul>
     * <li>This operation allows users to preview only resources in their own personal directory.</li>
     * <li>The authentication process includes basic authentication and data source ownership verification to ensure that requesters can access only the knowledge in their personal directory.</li>
     * <li>You must provide the unique identifier of the knowledge, sourceId, in the request. The system queries and returns the corresponding preview information based on this ID and the tenant information of the user.</li>
     * <li>Multiple preview types are supported, such as images, audio, and video. The system returns the corresponding preview URL or direct content display based on the type.</li>
     * </ul>
     * 
     * @param request the request parameters of PreviewPersonalSource  PreviewPersonalSourceRequest
     * @return PreviewPersonalSourceResponse
     */
    @Override
    public CompletableFuture<PreviewPersonalSourceResponse> previewPersonalSource(PreviewPersonalSourceRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("PreviewPersonalSource").setMethod(HttpMethod.POST).setPathRegex("/openapi/previewPersonalSource").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(PreviewPersonalSourceResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<PreviewPersonalSourceResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <h2>Request description</h2>
     * <ul>
     * <li>This API is used to perform a paged query for related primary object data with paging based on a given operating object name (such as customer_1).</li>
     * <li>Supports searching by keyword and allows you to configure the Settings for whether to return only objects marked as favorites.</li>
     * <li>You can use complex filter conditions to further filter the results, including but not limited to logical operators such as equal to, not equal to, greater than, and less than.</li>
     * <li>If the primary object type is not configured, an empty result set is returned.</li>
     * <li>The data included in the request undergoes authentication and filtering to ensure security and accuracy.</li>
     * </ul>
     * 
     * @param request the request parameters of QueryPrimaryObjectData  QueryPrimaryObjectDataRequest
     * @return QueryPrimaryObjectDataResponse
     */
    @Override
    public CompletableFuture<QueryPrimaryObjectDataResponse> queryPrimaryObjectData(QueryPrimaryObjectDataRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("QueryPrimaryObjectData").setMethod(HttpMethod.POST).setPathRegex("/openapi/queryPrimaryObjectData").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(QueryPrimaryObjectDataResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<QueryPrimaryObjectDataResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Exposes only the schema_knowledge semantic recall capability of smart-query. The CLI maps to <code>winnexo semantic query</code>. The <code>tenantId</code> is passed as a common parameter, and the <code>userId</code> is read only from the token identity. Overriding it in the request body is prohibited. The service validates the ownership of <code>graphName + agentName</code>, the active graph, the agent enablement status, and the USE permissions of the current user. If an agent with the same name exists across graphs, the operation fails and closes, and then <code>outputs=[schema_knowledge]</code> is fixed.</p>
     * 
     * @param request the request parameters of QuerySemanticKnowledge  QuerySemanticKnowledgeRequest
     * @return QuerySemanticKnowledgeResponse
     */
    @Override
    public CompletableFuture<QuerySemanticKnowledgeResponse> querySemanticKnowledge(QuerySemanticKnowledgeRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("QuerySemanticKnowledge").setMethod(HttpMethod.POST).setPathRegex("/openapi/querySemanticKnowledge").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(QuerySemanticKnowledgeResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<QuerySemanticKnowledgeResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Queries the overview of source retrieve and usage. Returns only the data for the current query purpose without other report sections. For enterprises, only knowledge base super administrators are allowed. For a single workspace, storage management administrators or the SUPER_ADMIN of the current tenant platform are allowed. For all workspaces, only the platform SUPER_ADMIN is allowed. This feature is not available for individual users, and group credentials cannot be used across workspaces. The time range is based on the reporting and ingestion time, which is left-closed and right-open, with a maximum span of 366 days. Knowledge bases are filtered based on the current attach. The three APIs do not guarantee the same snapshot across requests.</p>
     * 
     * @param request the request parameters of QuerySourceUsageSummary  QuerySourceUsageSummaryRequest
     * @return QuerySourceUsageSummaryResponse
     */
    @Override
    public CompletableFuture<QuerySourceUsageSummaryResponse> querySourceUsageSummary(QuerySourceUsageSummaryRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("QuerySourceUsageSummary").setMethod(HttpMethod.POST).setPathRegex("/openapi/querySourceUsageSummary").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(QuerySourceUsageSummaryResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<QuerySourceUsageSummaryResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Queries the source retrieve and usage time trends. Returns only the data for the current query purpose without attaching other report sections. For enterprises, only knowledge base super administrators are allowed. For a single workspace, storage management administrators or the SUPER_ADMIN of the current tenant platform are allowed. For all workspaces, only the platform SUPER_ADMIN is allowed. This feature is not available for individual users, and group credentials cannot be used across workspaces. The time refers to the reported ingestion time, which is left-closed and right-open, with a maximum span of 366 days. Knowledge bases are filtered based on current bindings. The three APIs do not guarantee the same snapshot across requests.</p>
     * 
     * @param request the request parameters of QuerySourceUsageTrend  QuerySourceUsageTrendRequest
     * @return QuerySourceUsageTrendResponse
     */
    @Override
    public CompletableFuture<QuerySourceUsageTrendResponse> querySourceUsageTrend(QuerySourceUsageTrendRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("QuerySourceUsageTrend").setMethod(HttpMethod.POST).setPathRegex("/openapi/querySourceUsageTrend").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(QuerySourceUsageTrendResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<QuerySourceUsageTrendResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Queries the execution status and results of an organization synchronization task based on the task ID.
     *     Task status transitions: PENDING → RUNNING → COMPLETED / FAILED / TIMEOUT / CANCELED.
     *     Recommended client polling interval: 3 to 5 seconds.</p>
     * 
     * @param request the request parameters of QuerySyncResult  QuerySyncResultRequest
     * @return QuerySyncResultResponse
     */
    @Override
    public CompletableFuture<QuerySyncResultResponse> querySyncResult(QuerySyncResultRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("QuerySyncResult").setMethod(HttpMethod.POST).setPathRegex("/openapi/querySyncResult").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(QuerySyncResultResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<QuerySyncResultResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Queries the grouped view of the work item feed for valid members by using server-side cursor pagination.</p>
     * 
     * @param request the request parameters of QueryWorkItemFeed  QueryWorkItemFeedRequest
     * @return QueryWorkItemFeedResponse
     */
    @Override
    public CompletableFuture<QueryWorkItemFeedResponse> queryWorkItemFeed(QueryWorkItemFeedRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("QueryWorkItemFeed").setMethod(HttpMethod.POST).setPathRegex("/openapi/queryWorkItemFeed").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(QueryWorkItemFeedResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<QueryWorkItemFeedResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <h2>Request description</h2>
     * <p>Invokes an LLM to generate 0 to 3 next-step recommendations, such as follow-up questions or recommended skills to execute, based on the most recent N messages in a session and the skills attached to the agent.</p>
     * <ul>
     * <li><code>sessionId</code>: The session ID. This parameter is required. You can only specify a session that the current authentication user has permissions to access.</li>
     * <li><code>recentMessageCount</code>: The number of recent messages used to assemble the contextual information. Valid values: 1 to 30. Default value: 10, which is approximately 5 rounds of user and assistant conversations.</li>
     * <li><code>customPrompt</code>: The custom recommendation instruction, which can be up to 10,000 characters in length. This instruction is injected into the default recommendation template before the output format constraints. The output is still subject to the JSON format and type constraints of the template.</li>
     * <li><code>outputType</code>: The output type filter. Valid values: followUpOnly for follow-up recommendations only (default), skillOnly for skill recommendations only, and both for generating both types.
     * Unlike internal endpoints, OpenAPI API calls are not restricted by the next-step recommendation toggle in user personal settings and always execute recommendation generation.</li>
     * </ul>
     * 
     * @param request the request parameters of RecommendNextActions  RecommendNextActionsRequest
     * @return RecommendNextActionsResponse
     */
    @Override
    public CompletableFuture<RecommendNextActionsResponse> recommendNextActions(RecommendNextActionsRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("RecommendNextActions").setMethod(HttpMethod.POST).setPathRegex("/openapi/recommendNextActions").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(RecommendNextActionsResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<RecommendNextActionsResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Checks the MANAGE permissions for all applications and then performs an atomic batch registration.</p>
     * 
     * @param request the request parameters of RegisterAppResourcePermissions  RegisterAppResourcePermissionsRequest
     * @return RegisterAppResourcePermissionsResponse
     */
    @Override
    public CompletableFuture<RegisterAppResourcePermissionsResponse> registerAppResourcePermissions(RegisterAppResourcePermissionsRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("RegisterAppResourcePermissions").setMethod(HttpMethod.POST).setPathRegex("/openapi/registerAppResourcePermissions").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(RegisterAppResourcePermissionsResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<RegisterAppResourcePermissionsResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Removes the bindings of digital employees in the workspace and retains the graph employees required by the configured business scope.</p>
     * 
     * @param request the request parameters of RemoveCollaborationGroupAgents  RemoveCollaborationGroupAgentsRequest
     * @return RemoveCollaborationGroupAgentsResponse
     */
    @Override
    public CompletableFuture<RemoveCollaborationGroupAgentsResponse> removeCollaborationGroupAgents(RemoveCollaborationGroupAgentsRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("RemoveCollaborationGroupAgents").setMethod(HttpMethod.POST).setPathRegex("/openapi/removeCollaborationGroupAgents").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(RemoveCollaborationGroupAgentsResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<RemoveCollaborationGroupAgentsResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Removes human members in batches. Primary administrators and the caller are protected.</p>
     * 
     * @param request the request parameters of RemoveCollaborationGroupMembers  RemoveCollaborationGroupMembersRequest
     * @return RemoveCollaborationGroupMembersResponse
     */
    @Override
    public CompletableFuture<RemoveCollaborationGroupMembersResponse> removeCollaborationGroupMembers(RemoveCollaborationGroupMembersRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("RemoveCollaborationGroupMembers").setMethod(HttpMethod.POST).setPathRegex("/openapi/removeCollaborationGroupMembers").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(RemoveCollaborationGroupMembersResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<RemoveCollaborationGroupMembersResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Removes a user from a tenant through OpenAPI.
     *     Business orchestration:
     *     1. Obtain the tenant_id from the identity.
     *     2. Call delete_user_from_tenant (which includes built-in protection for the last super administrator).
     *     3. Return a success response.
     *     This operation performs the following actions:
     *     - Removes all role associations of the user within the tenant.
     *     - Removes all user group associations of the user within the tenant.
     *     - Revokes all digital employee usage authorizations of the user within the tenant.
     *     - Deletes the user-tenant mapping.</p>
     * 
     * @param request the request parameters of RemoveUser  RemoveUserRequest
     * @return RemoveUserResponse
     */
    @Override
    public CompletableFuture<RemoveUserResponse> removeUser(RemoveUserRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("RemoveUser").setMethod(HttpMethod.POST).setPathRegex("/openapi/removeUser").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(RemoveUserResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<RemoveUserResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <h2>Request description</h2>
     * <ul>
     * <li>This API operation removes the direct membership of one or more users from a specified user group by using the user group ID and user IDs.</li>
     * <li>The <code>userIds</code> parameter accepts an array of integers, which represents the list of platform user IDs to be removed.</li>
     * <li>If a user to be removed is not a direct member of the user group, the final result count is not affected.</li>
     * <li>After the API operation is called, the actual number of removed members and the number of members before the request are returned.</li>
     * <li>This operation requires the corresponding permissions and is recorded in ActionTrail.</li>
     * </ul>
     * 
     * @param request the request parameters of RemoveUserGroupMembers  RemoveUserGroupMembersRequest
     * @return RemoveUserGroupMembersResponse
     */
    @Override
    public CompletableFuture<RemoveUserGroupMembersResponse> removeUserGroupMembers(RemoveUserGroupMembersRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("RemoveUserGroupMembers").setMethod(HttpMethod.POST).setPathRegex("/openapi/removeUserGroupMembers").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(RemoveUserGroupMembersResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<RemoveUserGroupMembersResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <h2>Request description</h2>
     * <ul>
     * <li>This operation allows users with the required permissions to modify the name of a specific data source in an enterprise knowledge base.</li>
     * <li>You must provide the ID of the data source to be modified (<code>sourceId</code>) and the new name (<code>newName</code>).</li>
     * <li>The modification operation only updates the name field of the data source and does not trigger other processing workflows.</li>
     * <li>After the system successfully executes the operation, it publishes a <code>SOURCE_CHANGED</code> event for the frontend to refresh the display, and attempts to notify DocumentAgent for synchronization of the latest source_name information. However, a failed step does not affect the completion status of the main workflow.</li>
     * <li>If the provided <code>sourceId</code> does not exist, the error code <code>ERR.Robject.Source.NotFound</code> is returned.</li>
     * <li>To invoke this API, you must have the <code>DEVELOPMENT_KB_MANAGE</code> feature permission.</li>
     * <li>The system supports identity verification. You can authenticate through AccessKey, Bearer token, or APP methods.</li>
     * </ul>
     * 
     * @param request the request parameters of RenameKnowledgeBaseSource  RenameKnowledgeBaseSourceRequest
     * @return RenameKnowledgeBaseSourceResponse
     */
    @Override
    public CompletableFuture<RenameKnowledgeBaseSourceResponse> renameKnowledgeBaseSource(RenameKnowledgeBaseSourceRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("RenameKnowledgeBaseSource").setMethod(HttpMethod.POST).setPathRegex("/openapi/renameKnowledgeBaseSource").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(RenameKnowledgeBaseSourceResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<RenameKnowledgeBaseSourceResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <h2>Request description</h2>
     * <ul>
     * <li>This API only updates the <code>name</code> field of the data source and does not trigger <code>process_source</code>.</li>
     * <li>Upon success, a <code>SOURCE_CHANGED</code> event is published for the frontend to refresh the display.</li>
     * <li>The system makes a best-effort attempt to notify DocumentAgent to synchronize the new <code>source_name</code>. Even if the synchronization fails, the main process is not blocked.</li>
     * <li>If the specified data source does not exist, an <code>ERR.Robject.Source.NotFound</code> error is thrown and uniformly converted to a POP error code by the global middleware.</li>
     * <li>Security constraint: <code>tenant_id</code> and <code>user_id</code> must be derived from the authenticated identity.</li>
     * </ul>
     * 
     * @param request the request parameters of RenameSource  RenameSourceRequest
     * @return RenameSourceResponse
     */
    @Override
    public CompletableFuture<RenameSourceResponse> renameSource(RenameSourceRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("RenameSource").setMethod(HttpMethod.POST).setPathRegex("/openapi/renameSource").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(RenameSourceResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<RenameSourceResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Valid members who are the creator or a storage management administrator can reparse physical materials. Referenced materials are read-only. This operation is asynchronous by default. The forceSync parameter only makes the request wait for completion and does not force a re-fetch. If the online document remains unchanged, the system may return the result directly.</p>
     * 
     * @param request the request parameters of ReparseGroupSource  ReparseGroupSourceRequest
     * @return ReparseGroupSourceResponse
     */
    @Override
    public CompletableFuture<ReparseGroupSourceResponse> reparseGroupSource(ReparseGroupSourceRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("ReparseGroupSource").setMethod(HttpMethod.POST).setPathRegex("/openapi/reparseGroupSource").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(ReparseGroupSourceResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<ReparseGroupSourceResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <h2>Request description</h2>
     * <p>This operation reparses a specified data source and supports synchronous or asynchronous execution. You must provide the data source ID in the request and can optionally specify whether to synchronously wait for the reparsing to complete. By default, the request is processed asynchronously in a queue. You can also specify the tenant ID by using the <code>tenantId</code> parameter, which is optional.</p>
     * <ul>
     * <li><strong>forceSync</strong>: If you set this parameter to <code>true</code>, the operation synchronously waits for the reparsing to complete. Default value: <code>false</code>, which indicates that the request is processed asynchronously.</li>
     * <li>If the service returns <code>None</code>, it is converted into a <code>SourceNotFound</code> exception. Other exceptions are handled by the global exception chain of OpenAPI.</li>
     * </ul>
     * 
     * @param request the request parameters of ReparseSource  ReparseSourceRequest
     * @return ReparseSourceResponse
     */
    @Override
    public CompletableFuture<ReparseSourceResponse> reparseSource(ReparseSourceRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("ReparseSource").setMethod(HttpMethod.POST).setPathRegex("/openapi/reparseSource").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(ReparseSourceResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<ReparseSourceResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Valid members who are the creator or storage management administrators can replace physical group materials. References are read-only. Upload the new file first and then commit the upload result. This applies only to FILE types. The source ID is retained and parse is triggered. This operation is asynchronous by default. A no-op result may occur after the write operation, returning an execute error instead of a not-found error.</p>
     * 
     * @param request the request parameters of ReplaceGroupSourceFile  ReplaceGroupSourceFileRequest
     * @return ReplaceGroupSourceFileResponse
     */
    @Override
    public CompletableFuture<ReplaceGroupSourceFileResponse> replaceGroupSourceFile(ReplaceGroupSourceFileRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("ReplaceGroupSourceFile").setMethod(HttpMethod.POST).setPathRegex("/openapi/replaceGroupSourceFile").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(ReplaceGroupSourceFileResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<ReplaceGroupSourceFileResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Replaces all mutable user and user group administrators of the knowledge base. Omitting the parameter or passing an empty array clears the corresponding mutable principals. The creator of a standard enterprise knowledge base is retained. Only the root folder of the knowledge base is supported. For help library configurations, only platform super administrators or knowledge base super administrators are allowed.</p>
     * 
     * @param request the request parameters of ReplaceKnowledgeBaseAdmins  ReplaceKnowledgeBaseAdminsRequest
     * @return ReplaceKnowledgeBaseAdminsResponse
     */
    @Override
    public CompletableFuture<ReplaceKnowledgeBaseAdminsResponse> replaceKnowledgeBaseAdmins(ReplaceKnowledgeBaseAdminsRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("ReplaceKnowledgeBaseAdmins").setMethod(HttpMethod.POST).setPathRegex("/openapi/replaceKnowledgeBaseAdmins").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(ReplaceKnowledgeBaseAdminsResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<ReplaceKnowledgeBaseAdminsResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <h2>Request description</h2>
     * <p>This API allows you to update a specific FILE-type data source in a self-managed enterprise knowledge base and triggers the system to re-parse the data source by providing a new file path and a public access URL. It supports synchronous or asynchronous execution. In synchronous mode, the client waits until the parsing process is complete.</p>
     * <ul>
     * <li>The <strong>forceSync</strong> parameter specifies whether to process the request synchronously. The default value is <code>false</code>, which means asynchronous processing.</li>
     * <li>If <strong>fileName</strong> is not provided or is empty, the newly uploaded file retains the original file name.</li>
     * <li>You must ensure that the provided <strong>filePath</strong> and <strong>filePublicUrl</strong> are valid and point to the same file entity.</li>
     * </ul>
     * 
     * @param request the request parameters of ReplaceKnowledgeBaseSourceFile  ReplaceKnowledgeBaseSourceFileRequest
     * @return ReplaceKnowledgeBaseSourceFileResponse
     */
    @Override
    public CompletableFuture<ReplaceKnowledgeBaseSourceFileResponse> replaceKnowledgeBaseSourceFile(ReplaceKnowledgeBaseSourceFileRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("ReplaceKnowledgeBaseSourceFile").setMethod(HttpMethod.POST).setPathRegex("/openapi/replaceKnowledgeBaseSourceFile").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(ReplaceKnowledgeBaseSourceFileResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<ReplaceKnowledgeBaseSourceFileResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Only TENANT resources can be modified: the current user must have administrative ACLs for all enterprise knowledge bases that are actually bound to the resource. Write permissions cannot be obtained by verifying only a single knowledge base.
     * The identity is obtained from the unified authentication chain. Users, tenants, or scopes in the request body are not accepted. The resource must be within the current tenant. This operation does not support GROUP, mixed personal and enterprise directory bindings, broken-link directories, or internal assets of system or external knowledge bases.
     * The objectBindings parameter performs a full replacement and supports up to 20 items. An empty array clears all bindings, and the clear operation also checks the write permissions of the resource. A non-empty list verifies the object type, object existence, and the current user\&quot;s object row read permissions grouped by graphName. Multiple graphs are supported, and normalized object bindings are returned.
     * The local binding replacement is completed in the same transaction, and then DocumentAgent is synchronously notified to update semantics.object_bindings. The gateway timeout is 300,000 milliseconds. If the synchronization fails, an error is returned, and the local bindings may have already been committed. You can retry with the same binding list. This operation does not provide cross-service transactions.</p>
     * 
     * @param request the request parameters of ReplaceKnowledgeBaseSourceObjectBindings  ReplaceKnowledgeBaseSourceObjectBindingsRequest
     * @return ReplaceKnowledgeBaseSourceObjectBindingsResponse
     */
    @Override
    public CompletableFuture<ReplaceKnowledgeBaseSourceObjectBindingsResponse> replaceKnowledgeBaseSourceObjectBindings(ReplaceKnowledgeBaseSourceObjectBindingsRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("ReplaceKnowledgeBaseSourceObjectBindings").setMethod(HttpMethod.POST).setPathRegex("/openapi/replaceKnowledgeBaseSourceObjectBindings").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(ReplaceKnowledgeBaseSourceObjectBindingsResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<ReplaceKnowledgeBaseSourceObjectBindingsResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Manages personal or specified writing workspace memory based on the authenticated user. The workspace mode inherits the permissions of active members.</p>
     * 
     * @param request the request parameters of ReplaceManualMemory  ReplaceManualMemoryRequest
     * @return ReplaceManualMemoryResponse
     */
    @Override
    public CompletableFuture<ReplaceManualMemoryResponse> replaceManualMemory(ReplaceManualMemoryRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("ReplaceManualMemory").setMethod(HttpMethod.POST).setPathRegex("/openapi/replaceManualMemory").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(ReplaceManualMemoryResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<ReplaceManualMemoryResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * @deprecated OpenAPI ReplaceObjectBindings is deprecated  * @description ## Request description
     * This API fully replaces the object bindings of a specific data source (deleting existing bindings first, and then inserting new ones). If an empty list is passed, all bindings are cleared.
     * - **Security constraints**: `tenant_id` and `user_id` must be derived from the authenticated identity.
     * - **Error handling**: If the specified data source does not exist, an `ERR.Robject.InvalidParameter` error is thrown and converted to a POP error code by the global middleware.
     * - **Synchronous notification**: After a successful replacement, a best-effort synchronous notification is sent to DocumentAgent to update `semantics.object_bindings`. However, failures are only logged and do not block the main process.
     * 
     * @param request the request parameters of ReplaceObjectBindings  ReplaceObjectBindingsRequest
     * @return ReplaceObjectBindingsResponse
     */
    @Deprecated
    @Override
    public CompletableFuture<ReplaceObjectBindingsResponse> replaceObjectBindings(ReplaceObjectBindingsRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("ReplaceObjectBindings").setMethod(HttpMethod.POST).setPathRegex("/openapi/replaceObjectBindings").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(ReplaceObjectBindingsResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<ReplaceObjectBindingsResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Only PERSONAL resources can be modified. The current user must be both the creator of the resource and the owner of all actual bound directories, and the directory ownership must match the resource scope. Identity is obtained from the unified authentication chain. Users, tenants, or scopes in the request body are not accepted. The resource must be within the current tenant. This operation does not support GROUP, mixed personal and enterprise directory bindings, broken-link directories, or internal assets of system or external knowledge bases. The objectBindings parameter performs a full replacement and supports up to 20 items. An empty array clears all bindings, and the clear operation also checks the write permissions of the resource. A non-empty list validates the object type, object existence, and the current user\&quot;s object row read permissions grouped by graphName. Multiple graphs are supported, and normalized object bindings are returned. Local binding replacement is completed in the same transaction, followed by a synchronous notification to DocumentAgent to update semantics.object_bindings. The gateway timeout is 300,000 milliseconds. If the synchronization fails, an error is returned, and the local bindings may have already been committed. You can retry with the same binding list. This operation does not provide cross-service transactions.</p>
     * 
     * @param request the request parameters of ReplacePersonalSourceObjectBindings  ReplacePersonalSourceObjectBindingsRequest
     * @return ReplacePersonalSourceObjectBindingsResponse
     */
    @Override
    public CompletableFuture<ReplacePersonalSourceObjectBindingsResponse> replacePersonalSourceObjectBindings(ReplacePersonalSourceObjectBindingsRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("ReplacePersonalSourceObjectBindings").setMethod(HttpMethod.POST).setPathRegex("/openapi/replacePersonalSourceObjectBindings").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(ReplacePersonalSourceObjectBindingsResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<ReplacePersonalSourceObjectBindingsResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <h2>Request description</h2>
     * <ul>
     * <li>This API operation replaces a personal FILE resource created by the current platform user and triggers the system to reparse the file.</li>
     * <li>The <code>tenant_id</code>, operator, and creator constraints only read the authenticated identity. Requests are rejected when the platform user is missing to prevent bypassing ownership verification.</li>
     * <li>If the server returns <code>None</code>, it is converted to a <code>NotFound</code> exception. Other exceptions are handled by the OpenAPI global exception chain.</li>
     * <li>This API operation supports synchronous or asynchronous waiting for reparsing to complete. By default, it uses asynchronous queuing, which is controlled by setting the <code>forceSync</code> parameter.</li>
     * </ul>
     * 
     * @param request the request parameters of ReplaceSourceFile  ReplaceSourceFileRequest
     * @return ReplaceSourceFileResponse
     */
    @Override
    public CompletableFuture<ReplaceSourceFileResponse> replaceSourceFile(ReplaceSourceFileRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("ReplaceSourceFile").setMethod(HttpMethod.POST).setPathRegex("/openapi/replaceSourceFile").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(ReplaceSourceFileResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<ReplaceSourceFileResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Reruns a failed workflow node.</p>
     * 
     * @param request the request parameters of RerunNodeAI  RerunNodeAIRequest
     * @return RerunNodeAIResponse
     */
    @Override
    public CompletableFuture<RerunNodeAIResponse> rerunNodeAI(RerunNodeAIRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("RerunNodeAI").setMethod(HttpMethod.POST).setPathRegex("/openapi/rerunNodeAI").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(RerunNodeAIResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<RerunNodeAIResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Reruns a workflow from a specified node of a work item. This operation retains the existing business permissions and status checks. Acceptance of the command does not indicate that the asynchronous execution is complete.</p>
     * 
     * @param request the request parameters of RerunWorkflowNode  RerunWorkflowNodeRequest
     * @return RerunWorkflowNodeResponse
     */
    @Override
    public CompletableFuture<RerunWorkflowNodeResponse> rerunWorkflowNode(RerunWorkflowNodeRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("RerunWorkflowNode").setMethod(HttpMethod.POST).setPathRegex("/openapi/rerunWorkflowNode").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(RerunWorkflowNodeResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<RerunWorkflowNodeResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Resets a user password through OpenAPI.
     *     Service orchestration:
     *     1. Call UserManagementService.reset_member_password and pass in password_encrypted (required).
     *        → The service internally performs RSA decryption, complexity validation, bcrypt hashing, and data writing.
     *     2. Return the reset result.
     *     Error codes:
     *     - ERR.User.NotFound: The user does not exist.
     *     - ERR.User.NotInTenant: The user does not belong to the current tenant.
     *     - ERR.User.WinnexoPasswordRequired: The user has no password credentials (not of the WINNEXO type).</p>
     * 
     * @param request the request parameters of ResetPassword  ResetPasswordRequest
     * @return ResetPasswordResponse
     */
    @Override
    public CompletableFuture<ResetPasswordResponse> resetPassword(ResetPasswordRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("ResetPassword").setMethod(HttpMethod.POST).setPathRegex("/openapi/resetPassword").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(ResetPasswordResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<ResetPasswordResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Resets the token of a user.
     *     Business logic:
     *     1. Retrieves user_id from identity (caller_type=user is required).
     *     2. Constructs an AuthContext and delegates permission verification to UserTokenAuthorizedService.
     *     3. Calls reset_token:
     *        - Changes the old ACTIVE token to RESET (permanently invalidated).
     *        - Generates a new ACTIVE token.
     *     4. Returns the new token in plaintext and the masked value.
     *     Note: After the reset, the old token is permanently invalidated and cannot be recovered. The new token in plaintext is returned only in this response.</p>
     * 
     * @param request the request parameters of ResetToken  ResetTokenRequest
     * @return ResetTokenResponse
     */
    @Override
    public CompletableFuture<ResetTokenResponse> resetToken(ResetTokenRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("ResetToken").setMethod(HttpMethod.POST).setPathRegex("/openapi/resetToken").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(ResetTokenResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<ResetTokenResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Resets the workflow node configuration to the default values.</p>
     * 
     * @param request the request parameters of ResetWorkflowNodeConfiguration  ResetWorkflowNodeConfigurationRequest
     * @return ResetWorkflowNodeConfigurationResponse
     */
    @Override
    public CompletableFuture<ResetWorkflowNodeConfigurationResponse> resetWorkflowNodeConfiguration(ResetWorkflowNodeConfigurationRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("ResetWorkflowNodeConfiguration").setMethod(HttpMethod.POST).setPathRegex("/openapi/resetWorkflowNodeConfiguration").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(ResetWorkflowNodeConfigurationResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<ResetWorkflowNodeConfigurationResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>The short-term signed download URL for a work item artifact in valid member resolution.</p>
     * 
     * @param request the request parameters of ResolveWorkItemArtifactAccess  ResolveWorkItemArtifactAccessRequest
     * @return ResolveWorkItemArtifactAccessResponse
     */
    @Override
    public CompletableFuture<ResolveWorkItemArtifactAccessResponse> resolveWorkItemArtifactAccess(ResolveWorkItemArtifactAccessRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("ResolveWorkItemArtifactAccess").setMethod(HttpMethod.POST).setPathRegex("/openapi/resolveWorkItemArtifactAccess").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(ResolveWorkItemArtifactAccessResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<ResolveWorkItemArtifactAccessResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Retrieves the short-term preview URL for an input attachment of a work item in valid member parsing.</p>
     * 
     * @param request the request parameters of ResolveWorkItemAttachmentAccess  ResolveWorkItemAttachmentAccessRequest
     * @return ResolveWorkItemAttachmentAccessResponse
     */
    @Override
    public CompletableFuture<ResolveWorkItemAttachmentAccessResponse> resolveWorkItemAttachmentAccess(ResolveWorkItemAttachmentAccessRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("ResolveWorkItemAttachmentAccess").setMethod(HttpMethod.POST).setPathRegex("/openapi/resolveWorkItemAttachmentAccess").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(ResolveWorkItemAttachmentAccessResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<ResolveWorkItemAttachmentAccessResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Resumes a work item from the pause point of the current plan.</p>
     * 
     * @param request the request parameters of ResumeWorkItem  ResumeWorkItemRequest
     * @return ResumeWorkItemResponse
     */
    @Override
    public CompletableFuture<ResumeWorkItemResponse> resumeWorkItem(ResumeWorkItemRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("ResumeWorkItem").setMethod(HttpMethod.POST).setPathRegex("/openapi/resumeWorkItem").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(ResumeWorkItemResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<ResumeWorkItemResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <h2>Operation description</h2>
     * <p>This API retrieves and retries data sources with a FAILED status in the specified user\&quot;s personal directory, including all its subdirectories. The request returns immediately, and the actual retry task is executed asynchronously in the background. Note that only resources created by and accessible to the current logged-in user can be retried.</p>
     * <h3>Security and permissions</h3>
     * <ul>
     * <li>This operation requires appropriate RAM permissions.</li>
     * <li>You can only operate on resources within the tenant to which the current user belongs.</li>
     * <li>Ensure that tenantId and userId are from verified identity information.</li>
     * </ul>
     * <h3>Precautions</h3>
     * <ul>
     * <li>directoryId is a required parameter that specifies the target directory to check and retry failed data sources.</li>
     * <li>If tenantId is not provided, the caller\&quot;s tenant ID is used by default.</li>
     * <li>The API supports multiple authentication methods, including AK, BearerToken, and APP authentication.</li>
     * </ul>
     * 
     * @param request the request parameters of RetryDirectoryFailedSources  RetryDirectoryFailedSourcesRequest
     * @return RetryDirectoryFailedSourcesResponse
     */
    @Override
    public CompletableFuture<RetryDirectoryFailedSourcesResponse> retryDirectoryFailedSources(RetryDirectoryFailedSourcesRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("RetryDirectoryFailedSources").setMethod(HttpMethod.POST).setPathRegex("/openapi/retryDirectoryFailedSources").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(RetryDirectoryFailedSourcesResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<RetryDirectoryFailedSourcesResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <h2>Request description</h2>
     * <p>This API retrieves and retries all data sources in the FAILED state under a specified enterprise knowledge base directory, including its subdirectories. The request returns immediately, and the actual retry operation is executed asynchronously in the background.</p>
     * <ul>
     * <li><strong>Authentication</strong>: In addition to basic authentication, the <code>DEVELOPMENT_KB_MANAGE</code> permission is required.</li>
     * <li><strong>Security constraints</strong>: Only callers with the corresponding tenant and user identity are allowed access, and KB management permissions are required. Administrators can initiate retries for failed resources of any user.</li>
     * <li><strong>Parameters</strong>:<ul>
     * <li><code>directoryId</code> (Required): The ID of the enterprise knowledge base directory to check and retry failed data sources.</li>
     * <li><code>tenantId</code> (Optional): The tenant ID. By default, the default tenant of the caller is used.</li>
     * </ul>
     * </li>
     * <li><strong>Response</strong>: Upon success, returns the number and details of data sources that have been enqueued for retry.</li>
     * </ul>
     * 
     * @param request the request parameters of RetryKnowledgeBaseFailedSources  RetryKnowledgeBaseFailedSourcesRequest
     * @return RetryKnowledgeBaseFailedSourcesResponse
     */
    @Override
    public CompletableFuture<RetryKnowledgeBaseFailedSourcesResponse> retryKnowledgeBaseFailedSources(RetryKnowledgeBaseFailedSourcesRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("RetryKnowledgeBaseFailedSources").setMethod(HttpMethod.POST).setPathRegex("/openapi/retryKnowledgeBaseFailedSources").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(RetryKnowledgeBaseFailedSourcesResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<RetryKnowledgeBaseFailedSourcesResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Revokes a single semantic resource draft through OpenAPI (personal token only).
     *     Workflow:
     *     1. Verifies identity in the draft domain (personal tokens only; deployment or system-level tokens are rejected) and checks semantic management permissions.
     *     2. If graphName is provided, verifies the consistency of draft ownership to prevent accidental deletion across graphs. If the draft no longer exists, returns reverted=false (idempotent semantics, no error is reported).
     *     Error codes:
     *     - ERR.User.TokenUserOnly: Personal drafts support only user tokens.
     *     - ERR.Robject.Global.InvalidParameter: The draftChangeId does not belong to the specified graph.</p>
     * 
     * @param request the request parameters of RevertGraphDraftResource  RevertGraphDraftResourceRequest
     * @return RevertGraphDraftResourceResponse
     */
    @Override
    public CompletableFuture<RevertGraphDraftResourceResponse> revertGraphDraftResource(RevertGraphDraftResourceRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("RevertGraphDraftResource").setMethod(HttpMethod.POST).setPathRegex("/openapi/revertGraphDraftResource").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(RevertGraphDraftResourceResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<RevertGraphDraftResourceResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Revokes the permissions of users or user groups to use a specified agent.
     *     Business logic:
     *     1. Construct an AuthContext from the identity.
     *     2. Validate mutual exclusivity in the request body: either userIds or userGroupIds must be specified.
     *     3. Delegate the execution to AgentAuthorizationAuthorizedService.revoke_authorization.
     *     4. Perform pre-validation for the MANAGE permission and agent existence. This is executed by the AuthorizedService layer, which authenticates the request before exposing the existence of the agent.
     *     5. After direct authorization is revoked for a user, the user may still be authorized through a user group.</p>
     * 
     * @param request the request parameters of RevokeAgentUsers  RevokeAgentUsersRequest
     * @return RevokeAgentUsersResponse
     */
    @Override
    public CompletableFuture<RevokeAgentUsersResponse> revokeAgentUsers(RevokeAgentUsersRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("RevokeAgentUsers").setMethod(HttpMethod.POST).setPathRegex("/openapi/revokeAgentUsers").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(RevokeAgentUsersResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<RevokeAgentUsersResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Performs an asynchronous commit for a scan with the current configuration. You can use the returned execute ID to query the progress.</p>
     * 
     * @param request the request parameters of RunSessionScanTask  RunSessionScanTaskRequest
     * @return RunSessionScanTaskResponse
     */
    @Override
    public CompletableFuture<RunSessionScanTaskResponse> runSessionScanTask(RunSessionScanTaskRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("RunSessionScanTask").setMethod(HttpMethod.POST).setPathRegex("/openapi/runSessionScanTask").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(RunSessionScanTaskResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<RunSessionScanTaskResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <h2>Request description</h2>
     * <p>This operation supports only the asynchronous mode. After a request is submitted, the system immediately returns <code>RunId</code> and <code>Status=Running</code>. The client polls for the final result by using <code>GetSkillRun</code>.</p>
     * <ul>
     * <li><strong>TenantId</strong>: an optional common parameter. The gateway passes this parameter through to the backend header.</li>
     * <li><strong>SkillCode</strong> or <strong>SkillName</strong>: specify one of the two parameters. <strong>SkillCode</strong> takes precedence. If <strong>SkillName</strong> is not unique, <code>ERR.SkillHub.SkillNameAmbiguous</code> is returned.</li>
     * <li><strong>Arguments</strong>: required. The input parameter object of the skill. The structure is described by the inputConfig returned by <code>GetSkill</code>.</li>
     * <li><strong>ClientToken</strong>: an optional idempotency key. In the current version, this parameter is only recorded in the task metadata and is not used for strict idempotent deduplication.
     * Note: The synchronous mode (Async=false), Stream, and CallbackUrl are not supported in the first phase and will be available in subsequent versions.</li>
     * </ul>
     * 
     * @param request the request parameters of RunSkill  RunSkillRequest
     * @return RunSkillResponse
     */
    @Override
    public CompletableFuture<RunSkillResponse> runSkill(RunSkillRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("RunSkill").setMethod(HttpMethod.POST).setPathRegex("/openapi/runSkill").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(RunSkillResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<RunSkillResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Saves personal semantic drafts in batches. Only personal tokens are supported.
     *     Business orchestration:
     *     1. Identity verification in the draft domain (only personal tokens are supported; deployment or system-level tokens are rejected) and semantic management permission verification.
     *     2. saveMode dispatch: FULL_YAML (default) performs differential saving of the full YAML for the entire graph. This includes discarding invalid drafts and verifying write permissions for the order collection. PARTIAL_YAML performs partial YAML saving within the scope specified by draftChangeIds.
     *     3. The diff baseline is always read from the online active version by the backend. The base parameter in the request is not trusted.
     *     Error codes:
     *     - ERR.User.TokenUserOnly: Personal drafts support only user tokens.
     *     - ERR.Robject.Global.InvalidParameter: The saveMode parameter is invalid, or draftChangeIds is not provided for PARTIAL_YAML.
     *     - ERR.GraphSchema.<em>: The graph does not exist, YAML structure verification fails, or the self-managed physical table contract is invalid.
     *     - ERR.Robject.Global.BusinessStateConflict: The involved resources are being published.
     *     - ERR.Robject.Permission.</em>: Write permission verification for the order collection fails.</p>
     * 
     * @param request the request parameters of SaveGraphDraftBatchDefine  SaveGraphDraftBatchDefineRequest
     * @return SaveGraphDraftBatchDefineResponse
     */
    @Override
    public CompletableFuture<SaveGraphDraftBatchDefineResponse> saveGraphDraftBatchDefine(SaveGraphDraftBatchDefineRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("SaveGraphDraftBatchDefine").setMethod(HttpMethod.POST).setPathRegex("/openapi/saveGraphDraftBatchDefine").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(SaveGraphDraftBatchDefineResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<SaveGraphDraftBatchDefineResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Saves a single semantic resource draft (personal token only).
     *     Business orchestration:
     *     1. Verifies the draft domain identity (only personal tokens are supported; deployment or system-level tokens are rejected) and semantic management permissions.
     *     2. Delegates the save operation to the personal draft service (the source is fixed to YAML), which includes underlying resource-level write permission verification. If the content is identical to the online version, the database write is skipped, and the summary field returns null.
     *     Error codes:
     *     - ERR.User.TokenUserOnly: Personal drafts support only user tokens.
     *     - ERR.Robject.Global.InvalidParameter: The resourceType or elementType combination is invalid.
     *     - ERR.GraphSchema.*: The graph does not exist, or resource naming and ownership verification failed.
     *     - ERR.Robject.Global.ResourceNotFound: The resource does not exist, or other underlying verification failed.</p>
     * 
     * @param request the request parameters of SaveGraphDraftResource  SaveGraphDraftResourceRequest
     * @return SaveGraphDraftResourceResponse
     */
    @Override
    public CompletableFuture<SaveGraphDraftResourceResponse> saveGraphDraftResource(SaveGraphDraftResourceRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("SaveGraphDraftResource").setMethod(HttpMethod.POST).setPathRegex("/openapi/saveGraphDraftResource").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(SaveGraphDraftResourceResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<SaveGraphDraftResourceResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <h2>Request description</h2>
     * <ul>
     * <li>Saves specified group deliverables to the material directory of the same collaboration group.</li>
     * <li>Supports two modes: link (maintains deliverable association) and copy (creates an independent snapshot).</li>
     * <li>The caller must be a platform user and a member of the target group. The caller can archive group deliverables visible to them, including those created by other members.</li>
     * <li>If directoryId is not provided, the default material directory of the target group is used.</li>
     * <li>A single batch can process up to 50 deliverables. All entries are validated together before saving. If any entry does not exist, is invisible, or cannot be operated on, the entire batch fails.</li>
     * <li>After passing the unified validation, entries are saved one by one. The response results maintain the same order as itemIds. The failure of a single entry does not affect other entries.</li>
     * </ul>
     * 
     * @param request the request parameters of SaveGroupOutputFileToGroupResource  SaveGroupOutputFileToGroupResourceRequest
     * @return SaveGroupOutputFileToGroupResourceResponse
     */
    @Override
    public CompletableFuture<SaveGroupOutputFileToGroupResourceResponse> saveGroupOutputFileToGroupResource(SaveGroupOutputFileToGroupResourceRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("SaveGroupOutputFileToGroupResource").setMethod(HttpMethod.POST).setPathRegex("/openapi/saveGroupOutputFileToGroupResource").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(SaveGroupOutputFileToGroupResourceResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<SaveGroupOutputFileToGroupResourceResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <h2>Request description</h2>
     * <ul>
     * <li>Saves the specified group deliverables to the personal knowledge base of the current operator.</li>
     * <li>Supports two modes: link (maintains deliverable association) and copy (creates an independent snapshot).</li>
     * <li>The caller must be a member of the target group associated with a platform user. Regular members can only archive deliverables they created. Group administrators can archive deliverables created by other members that are visible to them. Personal ownership is always determined by the gateway authentication identity.</li>
     * <li>If directoryId is not provided, the default personal directory of the current operator is used.</li>
     * <li>A single batch can process up to 50 deliverables. All entries are validated together before saving. If any entry does not exist, is invisible, or cannot be operated on, the entire batch fails.</li>
     * <li>After passing the unified validation, entries are saved one by one. The response results maintain the same order as itemIds. The failure of a single entry does not affect other entries.</li>
     * </ul>
     * 
     * @param request the request parameters of SaveGroupOutputFileToPersonalResource  SaveGroupOutputFileToPersonalResourceRequest
     * @return SaveGroupOutputFileToPersonalResourceResponse
     */
    @Override
    public CompletableFuture<SaveGroupOutputFileToPersonalResourceResponse> saveGroupOutputFileToPersonalResource(SaveGroupOutputFileToPersonalResourceRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("SaveGroupOutputFileToPersonalResource").setMethod(HttpMethod.POST).setPathRegex("/openapi/saveGroupOutputFileToPersonalResource").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(SaveGroupOutputFileToPersonalResourceResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<SaveGroupOutputFileToPersonalResourceResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <h2>Request description</h2>
     * <ul>
     * <li>This API saves a batch of output details as personal resources for a user.</li>
     * <li>Two save modes are supported: <code>link</code> and <code>copy</code>. If <code>link</code> is selected, edits to the output are synchronized to the resource. If <code>copy</code> is selected, a snapshot is created with no limit on the number of copies.</li>
     * <li>The <code>tenant_id</code> and <code>user_id</code> are derived exclusively from the authenticated identity.</li>
     * <li>If the <code>operating_object</code> values in the batch are inconsistent and <code>directoryId</code> is not provided, the entire batch request fails upfront.</li>
     * <li>The processing result of a single record does not affect the results of other records. Failure information for individual records is returned in the response.</li>
     * <li>A batch operation supports up to 50 records.</li>
     * <li>For upfront failures of the entire batch, the global exception middleware returns a POP-compatible error format.</li>
     * </ul>
     * 
     * @param request the request parameters of SaveOutputFileToResource  SaveOutputFileToResourceRequest
     * @return SaveOutputFileToResourceResponse
     */
    @Override
    public CompletableFuture<SaveOutputFileToResourceResponse> saveOutputFileToResource(SaveOutputFileToResourceRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("SaveOutputFileToResource").setMethod(HttpMethod.POST).setPathRegex("/openapi/saveOutputFileToResource").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(SaveOutputFileToResourceResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<SaveOutputFileToResourceResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Idempotently schedules work items for valid members and materializes a fixed plan.</p>
     * 
     * @param request the request parameters of ScheduleWorkItem  ScheduleWorkItemRequest
     * @return ScheduleWorkItemResponse
     */
    @Override
    public CompletableFuture<ScheduleWorkItemResponse> scheduleWorkItem(ScheduleWorkItemRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("ScheduleWorkItem").setMethod(HttpMethod.POST).setPathRegex("/openapi/scheduleWorkItem").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(ScheduleWorkItemResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<ScheduleWorkItemResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <h2>Request description</h2>
     * <ul>
     * <li>Only for use in the Winnexo lightweight workspace.</li>
     * <li>Searches DingTalk group chats visible to the current platform user by keyword with pagination.</li>
     * <li>The response does not include DWS raw objects.</li>
     * </ul>
     * 
     * @param request the request parameters of SearchAliDingGroupChats  SearchAliDingGroupChatsRequest
     * @return SearchAliDingGroupChatsResponse
     */
    @Override
    public CompletableFuture<SearchAliDingGroupChatsResponse> searchAliDingGroupChats(SearchAliDingGroupChatsRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("SearchAliDingGroupChats").setMethod(HttpMethod.POST).setPathRegex("/openapi/searchAliDingGroupChats").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(SearchAliDingGroupChatsResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<SearchAliDingGroupChatsResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Asynchronously sends a session message.</p>
     * 
     * @param request the request parameters of SendAsyncChatMessage  SendAsyncChatMessageRequest
     * @return SendAsyncChatMessageResponse
     */
    @Override
    public CompletableFuture<SendAsyncChatMessageResponse> sendAsyncChatMessage(SendAsyncChatMessageRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("SendAsyncChatMessage").setMethod(HttpMethod.POST).setPathRegex("/openapi/sendAsyncChatMessage").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(SendAsyncChatMessageResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<SendAsyncChatMessageResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <h2>Request description</h2>
     * <ul>
     * <li>This API is used to upload a file to My Resources of a specified digital employee.</li>
     * <li><code>source_type</code> is fixed to <code>FILE</code>, <code>scope</code> is fixed to <code>PERSONAL</code>, and <code>platform</code> is fixed to <code>LOCAL</code>.</li>
     * <li>The file must be provided with an OSS persistence address (<code>filePath</code>). Other information such as the public access URL and original file name is optional.</li>
     * <li>If the target folder ID (<code>directoryId</code>) is not specified, the file is automatically attached to the default root folder of the current digital employee. If specified, ensure that the folder belongs to the invoker\&quot;s personal folder.</li>
     * <li>Security authentication is supported through multiple authentication methods (AK, BearerToken, and APP) to authenticate requests.</li>
     * <li>The operation type is write (<code>write</code>), and operation logs are recorded for subsequent auditing.</li>
     * </ul>
     * 
     * @param request the request parameters of SendChatMessage  SendChatMessageRequest
     * @return SendChatMessageResponse
     */
    @Override
    public CompletableFuture<SendChatMessageResponse> sendChatMessage(SendChatMessageRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("SendChatMessage").setMethod(HttpMethod.POST).setPathRegex("/openapi/sendChatMessage").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(SendChatMessageResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<SendChatMessageResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    @Override
    public <ReturnT> CompletableFuture<ReturnT> sendChatMessageWithAsyncResponseHandler(SendChatMessageRequest request, AsyncResponseHandler<SendChatMessageResponse, ReturnT> responseHandler) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("SendChatMessage").setMethod(HttpMethod.POST).setPathRegex("/openapi/sendChatMessage").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withResponseHandler(responseHandler).withOutput(SendChatMessageResponse.create());
            return this.handler.execute(params)
                    .thenCompose((output) -> CompletableFuture.completedFuture(responseHandler.transform((SendChatMessageResponse)output)));
        } catch (Exception e) {
            CompletableFuture<ReturnT> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    @Override
    public ResponseIterable<SendChatMessageResponseBody> sendChatMessageWithResponseIterable(SendChatMessageRequest request) {
        this.handler.validateRequestModel(request);
        TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.SSE).setAction("SendChatMessage").setMethod(HttpMethod.POST).setPathRegex("/openapi/sendChatMessage").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
        SendChatMessageResponseBodyIterator iterator = SendChatMessageResponseBodyIterator.create();
        ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withHttpResponseHandler(new SSEHttpResponseHandler(iterator));
        this.handler.execute(params);
        return new ResponseIterable<>(iterator);
    }

    /**
     * <b>description</b> :
     * <p>Sends a text message to an existing free exploration session within the current tenant and a specified collaboration space. Returns a message submission receipt immediately, and the AI reply is generated asynchronously in the background. The caller must be associated with a platform user and have the permission to send messages to topics. You must specify at least one of workItemId and conversationId. If both are specified, they must point to the same session. This operation does not create a new session and does not support workflow node topics or Master topics.</p>
     * 
     * @param request the request parameters of SendWorkItemMessage  SendWorkItemMessageRequest
     * @return SendWorkItemMessageResponse
     */
    @Override
    public CompletableFuture<SendWorkItemMessageResponse> sendWorkItemMessage(SendWorkItemMessageRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("SendWorkItemMessage").setMethod(HttpMethod.POST).setPathRegex("/openapi/sendWorkItemMessage").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(SendWorkItemMessageResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<SendWorkItemMessageResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Saves the business scope in bulk based on the scope version, verifies the permissions of the creator and the configurator, and synchronizes row and column permission mappings.</p>
     * 
     * @param request the request parameters of SetCollaborationGroupBusinessScope  SetCollaborationGroupBusinessScopeRequest
     * @return SetCollaborationGroupBusinessScopeResponse
     */
    @Override
    public CompletableFuture<SetCollaborationGroupBusinessScopeResponse> setCollaborationGroupBusinessScope(SetCollaborationGroupBusinessScopeRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("SetCollaborationGroupBusinessScope").setMethod(HttpMethod.POST).setPathRegex("/openapi/setCollaborationGroupBusinessScope").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(SetCollaborationGroupBusinessScopeResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<SetCollaborationGroupBusinessScopeResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Configures the Settings for the read access scope of a knowledge base, folder, or resource. To invoke this operation, you must have knowledge base management permissions on the target knowledge base, because knowledge base management permissions do not automatically grant read access to the content.</p>
     * 
     * @param request the request parameters of SetKnowledgeBaseVisibility  SetKnowledgeBaseVisibilityRequest
     * @return SetKnowledgeBaseVisibilityResponse
     */
    @Override
    public CompletableFuture<SetKnowledgeBaseVisibilityResponse> setKnowledgeBaseVisibility(SetKnowledgeBaseVisibilityRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("SetKnowledgeBaseVisibility").setMethod(HttpMethod.POST).setPathRegex("/openapi/setKnowledgeBaseVisibility").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(SetKnowledgeBaseVisibilityResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<SetKnowledgeBaseVisibilityResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Pins a work item for a valid member.</p>
     * 
     * @param request the request parameters of SetWorkItemPinned  SetWorkItemPinnedRequest
     * @return SetWorkItemPinnedResponse
     */
    @Override
    public CompletableFuture<SetWorkItemPinnedResponse> setWorkItemPinned(SetWorkItemPinnedRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("SetWorkItemPinned").setMethod(HttpMethod.POST).setPathRegex("/openapi/setWorkItemPinned").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(SetWorkItemPinnedResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<SetWorkItemPinnedResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Configures the effective version Settings of a workflow template. Only commit versions are allowed, and each template can have only one effective version. Before taking effect, the version is revalidated by the storage management administrator against current workspace members, digital workers, and capabilities. Existing work items use their own execute snapshots and remain unaffected</p>
     * 
     * @param request the request parameters of SetWorkflowTemplateEffectiveVersion  SetWorkflowTemplateEffectiveVersionRequest
     * @return SetWorkflowTemplateEffectiveVersionResponse
     */
    @Override
    public CompletableFuture<SetWorkflowTemplateEffectiveVersionResponse> setWorkflowTemplateEffectiveVersion(SetWorkflowTemplateEffectiveVersionRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("SetWorkflowTemplateEffectiveVersion").setMethod(HttpMethod.POST).setPathRegex("/openapi/setWorkflowTemplateEffectiveVersion").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(SetWorkflowTemplateEffectiveVersionResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<SetWorkflowTemplateEffectiveVersionResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * @param request the request parameters of StopChatMessage  StopChatMessageRequest
     * @return StopChatMessageResponse
     */
    @Override
    public CompletableFuture<StopChatMessageResponse> stopChatMessage(StopChatMessageRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("StopChatMessage").setMethod(HttpMethod.POST).setPathRegex("/openapi/stopChatMessage").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(StopChatMessageResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<StopChatMessageResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Subscribes to the session message stream.</p>
     * 
     * @param request the request parameters of StreamChatMessage  StreamChatMessageRequest
     * @return StreamChatMessageResponse
     */
    @Override
    public CompletableFuture<StreamChatMessageResponse> streamChatMessage(StreamChatMessageRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("StreamChatMessage").setMethod(HttpMethod.GET).setPathRegex("/openapi/streamChatMessage/{messageId}").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(StreamChatMessageResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<StreamChatMessageResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    @Override
    public <ReturnT> CompletableFuture<ReturnT> streamChatMessageWithAsyncResponseHandler(StreamChatMessageRequest request, AsyncResponseHandler<StreamChatMessageResponse, ReturnT> responseHandler) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("StreamChatMessage").setMethod(HttpMethod.GET).setPathRegex("/openapi/streamChatMessage/{messageId}").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withResponseHandler(responseHandler).withOutput(StreamChatMessageResponse.create());
            return this.handler.execute(params)
                    .thenCompose((output) -> CompletableFuture.completedFuture(responseHandler.transform((StreamChatMessageResponse)output)));
        } catch (Exception e) {
            CompletableFuture<ReturnT> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    @Override
    public ResponseIterable<StreamChatMessageResponseBody> streamChatMessageWithResponseIterable(StreamChatMessageRequest request) {
        this.handler.validateRequestModel(request);
        TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.SSE).setAction("StreamChatMessage").setMethod(HttpMethod.GET).setPathRegex("/openapi/streamChatMessage/{messageId}").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
        StreamChatMessageResponseBodyIterator iterator = StreamChatMessageResponseBodyIterator.create();
        ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withHttpResponseHandler(new SSEHttpResponseHandler(iterator));
        this.handler.execute(params);
        return new ResponseIterable<>(iterator);
    }

    /**
     * <b>description</b> :
     * <p>Submits answers to a to-do task. Repeated submissions by the same user are idempotent and return the first result. If another user completes the task first, a 409 AlreadyCompleted error is returned.</p>
     * 
     * @param request the request parameters of SubmitTodo  SubmitTodoRequest
     * @return SubmitTodoResponse
     */
    @Override
    public CompletableFuture<SubmitTodoResponse> submitTodo(SubmitTodoRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("SubmitTodo").setMethod(HttpMethod.POST).setPathRegex("/openapi/submitTodo").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(SubmitTodoResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<SubmitTodoResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Submits a text message to an existing writable session of a specified workflow node and returns a receipt after the message is queued. The caller must have permissions to view the node and send messages. You can query the node details to track the background execution process.</p>
     * 
     * @param request the request parameters of SubmitWorkflowNodeMessage  SubmitWorkflowNodeMessageRequest
     * @return SubmitWorkflowNodeMessageResponse
     */
    @Override
    public CompletableFuture<SubmitWorkflowNodeMessageResponse> submitWorkflowNodeMessage(SubmitWorkflowNodeMessageRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("SubmitWorkflowNodeMessage").setMethod(HttpMethod.POST).setPathRegex("/openapi/submitWorkflowNodeMessage").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(SubmitWorkflowNodeMessageResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<SubmitWorkflowNodeMessageResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Receives the department tree and member relationships pushed by the client, and creates an asynchronous synchronization task.
     *     Processing flow:
     *     1. Validates platformType (only saml, oauth2, and custom are allowed).
     *     2. Validates the data volume limit (departments + members &lt;= 50000).
     *     3. Validates the compatibility between syncMembers and platformType.
     *     4. SAML/OAuth2 scenarios: parses or automatically derives ssoSettingsId.
     *     5. Custom scenario: validates that corpId has been registered through createCustomOrg.
     *     6. Delegates to OrgSyncAuthorizedService to create the task (includes permission validation).
     *     7. Returns taskId for polling.</p>
     * 
     * @param request the request parameters of SyncOrgStructure  SyncOrgStructureRequest
     * @return SyncOrgStructureResponse
     */
    @Override
    public CompletableFuture<SyncOrgStructureResponse> syncOrgStructure(SyncOrgStructureRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("SyncOrgStructure").setMethod(HttpMethod.POST).setPathRegex("/openapi/syncOrgStructure").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(SyncOrgStructureResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<SyncOrgStructureResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Terminates the current workflow instance.</p>
     * 
     * @param request the request parameters of TerminateInstance  TerminateInstanceRequest
     * @return TerminateInstanceResponse
     */
    @Override
    public CompletableFuture<TerminateInstanceResponse> terminateInstance(TerminateInstanceRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("TerminateInstance").setMethod(HttpMethod.POST).setPathRegex("/openapi/terminateInstance").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(TerminateInstanceResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<TerminateInstanceResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <h2>Request description</h2>
     * <ul>
     * <li><strong>Precheck</strong>:<ol>
     * <li>When adding a favorite: The system checks whether the primary object is already favorited to prevent duplicates, and authenticates whether the primary object exists.</li>
     * <li>When removing a favorite: This is an idempotent operation. The system returns <code>success=true</code> regardless of whether the user has previously favorited the object.</li>
     * </ol>
     * </li>
     * <li><strong>Security</strong>: Supports AK, Bearer token, and APP authentication methods.</li>
     * <li><strong>Request frequency limit</strong>: You can send up to 100 requests per second.</li>
     * <li><strong>Response logging</strong>: The response log record feature is enabled.</li>
     * <li><strong>Tenant relevance</strong>: This API is associated with a specific tenant. By default, the tenant ID used to invoke the API is that of the caller.</li>
     * <li><strong>Operation type</strong>: Write operation.</li>
     * <li><strong>Backend service</strong>: Requests are forwarded to an internal service for processing. The timeout period is 3 seconds.</li>
     * </ul>
     * 
     * @param request the request parameters of TogglePrimaryObjectFavorite  TogglePrimaryObjectFavoriteRequest
     * @return TogglePrimaryObjectFavoriteResponse
     */
    @Override
    public CompletableFuture<TogglePrimaryObjectFavoriteResponse> togglePrimaryObjectFavorite(TogglePrimaryObjectFavoriteRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("TogglePrimaryObjectFavorite").setMethod(HttpMethod.POST).setPathRegex("/openapi/togglePrimaryObjectFavorite").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(TogglePrimaryObjectFavoriteResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<TogglePrimaryObjectFavoriteResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Transfers a to-do task to specified users. The operator is excluded from the target users, and atomic validation is performed for the entire task.</p>
     * 
     * @param request the request parameters of TransferTodo  TransferTodoRequest
     * @return TransferTodoResponse
     */
    @Override
    public CompletableFuture<TransferTodoResponse> transferTodo(TransferTodoRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("TransferTodo").setMethod(HttpMethod.POST).setPathRegex("/openapi/transferTodo").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(TransferTodoResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<TransferTodoResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Modifies the configuration by digital employee ID. Unprovided fields retain their original values. You can pass an empty array to remove bindings of a specified category.</p>
     * 
     * @param request the request parameters of UpdateAgent  UpdateAgentRequest
     * @return UpdateAgentResponse
     */
    @Override
    public CompletableFuture<UpdateAgentResponse> updateAgent(UpdateAgentRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("UpdateAgent").setMethod(HttpMethod.POST).setPathRegex("/openapi/updateAgent").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(UpdateAgentResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<UpdateAgentResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Switches the authorization mode for digital employee usage permissions.
     *     Business logic:
     *     1. Constructs an AuthContext from the identity.
     *     2. Delegates the execution to AgentAuthorizationAuthorizedService.update_auth_mode.
     *     3. Pre-checks: MANAGE permission and agent existence (executed by the AuthorizedService layer, authenticating before exposing existence).
     *     4. SPECIFIED_USERS: Requires explicit authorization for usage.
     *     5. ALL_USERS: All users can use it without authorization (management permissions are not affected).</p>
     * 
     * @param request the request parameters of UpdateAgentAuthMode  UpdateAgentAuthModeRequest
     * @return UpdateAgentAuthModeResponse
     */
    @Override
    public CompletableFuture<UpdateAgentAuthModeResponse> updateAgentAuthMode(UpdateAgentAuthModeRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("UpdateAgentAuthMode").setMethod(HttpMethod.POST).setPathRegex("/openapi/updateAgentAuthMode").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(UpdateAgentAuthModeResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<UpdateAgentAuthModeResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Updates a session.</p>
     * 
     * @param request the request parameters of UpdateChatSession  UpdateChatSessionRequest
     * @return UpdateChatSessionResponse
     */
    @Override
    public CompletableFuture<UpdateChatSessionResponse> updateChatSession(UpdateChatSessionRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("UpdateChatSession").setMethod(HttpMethod.POST).setPathRegex("/openapi/updateChatSession").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(UpdateChatSessionResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<UpdateChatSessionResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Edits the name and goal based on the workspace version. Omitted fields retain their existing values. Pass an empty string for the goal to clear it.</p>
     * 
     * @param request the request parameters of UpdateCollaborationGroup  UpdateCollaborationGroupRequest
     * @return UpdateCollaborationGroupResponse
     */
    @Override
    public CompletableFuture<UpdateCollaborationGroupResponse> updateCollaborationGroup(UpdateCollaborationGroupRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("UpdateCollaborationGroup").setMethod(HttpMethod.POST).setPathRegex("/openapi/updateCollaborationGroup").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(UpdateCollaborationGroupResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<UpdateCollaborationGroupResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Replaces the entire list of bound digital employees based on the workspace version. Bound digital employees omitted from the list are unbound.</p>
     * 
     * @param request the request parameters of UpdateCollaborationGroupAgents  UpdateCollaborationGroupAgentsRequest
     * @return UpdateCollaborationGroupAgentsResponse
     */
    @Override
    public CompletableFuture<UpdateCollaborationGroupAgentsResponse> updateCollaborationGroupAgents(UpdateCollaborationGroupAgentsRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("UpdateCollaborationGroupAgents").setMethod(HttpMethod.POST).setPathRegex("/openapi/updateCollaborationGroupAgents").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(UpdateCollaborationGroupAgentsResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<UpdateCollaborationGroupAgentsResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <h2>Request description</h2>
     * <p>This API operation updates the personal directory information of a specified user, including the name, description, and parent directory. When making a request, ensure that the directory corresponding to the provided directoryId exists and belongs to the current user. Additionally, if the name or path of the directory is changed, the system automatically and recursively updates the paths of all subdirectories to maintain consistency. Note that when adjusting the parent directory, you must ensure the validity of the new parent directory. Specifically, the new parent directory cannot be the directory itself or cause a circular reference.</p>
     * <ul>
     * <li><strong>Security constraints</strong>: The tenant_id and user_id must be derived from the authenticated identity.</li>
     * <li><strong>Permission requirements</strong>: Performing this operation requires the corresponding Resource Access Management (RAM) permissions.</li>
     * <li><strong>Request parameters</strong>:<ul>
     * <li>directoryId: Required. The unique identifier of the directory to be updated.</li>
     * <li>name: Optional. The new name of the directory.</li>
     * <li>description: Optional. The new description of the directory.</li>
     * <li>parentId: Optional. The ID of the new parent directory.</li>
     * <li>path: Optional. If specified, the paths of the current directory and all its subdirectories are updated in a cascading manner.</li>
     * </ul>
     * </li>
     * </ul>
     * 
     * @param request the request parameters of UpdateDirectory  UpdateDirectoryRequest
     * @return UpdateDirectoryResponse
     */
    @Override
    public CompletableFuture<UpdateDirectoryResponse> updateDirectory(UpdateDirectoryRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("UpdateDirectory").setMethod(HttpMethod.POST).setPathRegex("/openapi/updateDirectory").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(UpdateDirectoryResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<UpdateDirectoryResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Quickly updates the metadata (displayName or businessProfile) of a graph through OpenAPI and synchronously updates the active record.
     *     You must specify at least one of displayName and businessProfile. Otherwise, the ERR.GraphSchema.QuickUpdateNoFieldsToUpdate error is returned.
     *     Error codes:
     *     - ERR.GraphSchema.QuickUpdateNoFieldsToUpdate: No updatable fields are specified.
     *     - ERR.GraphSchema.GraphNameInvalid: The graph name is invalid.
     *     - ERR.GraphSchema.GraphSchemaNotFound: The graph does not exist.
     *     - ERR.GraphSchema.DisplayNameInvalid: The display name is invalid or duplicate.</p>
     * 
     * @param request the request parameters of UpdateGraphInfo  UpdateGraphInfoRequest
     * @return UpdateGraphInfoResponse
     */
    @Override
    public CompletableFuture<UpdateGraphInfoResponse> updateGraphInfo(UpdateGraphInfoRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("UpdateGraphInfo").setMethod(HttpMethod.POST).setPathRegex("/openapi/updateGraphInfo").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(UpdateGraphInfoResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<UpdateGraphInfoResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Only the folder creator or a workspace administrator with storage management permissions who is an active member can modify the folder. Internal root folders and referenced folders cannot be modified. An empty character string clears the description, while null or an omitted value leaves it unchanged. At least one of the name or description parameters must be non-null.</p>
     * 
     * @param request the request parameters of UpdateGroupDirectory  UpdateGroupDirectoryRequest
     * @return UpdateGroupDirectoryResponse
     */
    @Override
    public CompletableFuture<UpdateGroupDirectoryResponse> updateGroupDirectory(UpdateGroupDirectoryRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("UpdateGroupDirectory").setMethod(HttpMethod.POST).setPathRegex("/openapi/updateGroupDirectory").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(UpdateGroupDirectoryResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<UpdateGroupDirectoryResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Valid members who are the creator or workspace administrators with storage management permissions can edit physical materials. References are read-only. TEXT and local txt/md formats are generally supported. Leading and trailing whitespaces are removed from TEXT. Existing materials with skip_parse continue to follow the parsing exemption and local file name extension rules.</p>
     * 
     * @param request the request parameters of UpdateGroupSourceContent  UpdateGroupSourceContentRequest
     * @return UpdateGroupSourceContentResponse
     */
    @Override
    public CompletableFuture<UpdateGroupSourceContentResponse> updateGroupSourceContent(UpdateGroupSourceContentRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("UpdateGroupSourceContent").setMethod(HttpMethod.POST).setPathRegex("/openapi/updateGroupSourceContent").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(UpdateGroupSourceContentResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<UpdateGroupSourceContentResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <h2>Request description</h2>
     * <ul>
     * <li>This operation is used to modify a directory in the enterprise knowledge base.</li>
     * <li>You must have the <code>DEVELOPMENT_KB_MANAGE</code> feature permission to call this API operation.</li>
     * <li>The <code>tenantId</code> parameter is optional. If it is not provided, the tenant ID of the caller is used by default.</li>
     * <li>The <code>directoryId</code> of the directory to be modified is required. The <code>name</code>, <code>description</code>, and <code>parentDirectoryId</code> parameters are optional. If they are not provided, these fields remain unchanged.</li>
     * <li>When a new <code>parentDirectoryId</code> is specified, the system checks whether the new parent directory belongs to the current tenant and does not cause circular reference issues.</li>
     * <li>For security, this API operation supports multiple authentication methods (AK, BearerToken, and APP) and enables RAM permission control and operation auditing.</li>
     * </ul>
     * 
     * @param request the request parameters of UpdateKnowledgeBaseDirectory  UpdateKnowledgeBaseDirectoryRequest
     * @return UpdateKnowledgeBaseDirectoryResponse
     */
    @Override
    public CompletableFuture<UpdateKnowledgeBaseDirectoryResponse> updateKnowledgeBaseDirectory(UpdateKnowledgeBaseDirectoryRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("UpdateKnowledgeBaseDirectory").setMethod(HttpMethod.POST).setPathRegex("/openapi/updateKnowledgeBaseDirectory").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(UpdateKnowledgeBaseDirectoryResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<UpdateKnowledgeBaseDirectoryResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Requires an active member identity in the current tenant and knowledge base management permissions for the target knowledge base. Invoke GetKnowledgeBaseSmartIndexConfiguration first to obtain the revision, and use expectedRevision to prevent concurrent overwrites. This operation performs a full save. Omitting cronExpression changes the schedule to manual. To retain the original schedule, you must commit both cronExpression and timezone. Switching from disabled to enabled creates a new artifact directory, an asynchronous full build task, and a bill. If the quota pre-check fails, the system will deny the enabling request. Keeping it enabled only updates the schedule and does not proactively trigger new builds. You cannot toggle the switch when you execute the task. If artifacts exist when disabled, asynchronous cleanup is initiated, and you cannot re-enable it until cleanup is complete. A successful save does not indicate that the build or billing is complete. The revision increments by 1 after each successful save. In case of a timeout, read the actual result first and do not blindly replay requests with old versions.</p>
     * 
     * @param request the request parameters of UpdateKnowledgeBaseSmartIndexConfiguration  UpdateKnowledgeBaseSmartIndexConfigurationRequest
     * @return UpdateKnowledgeBaseSmartIndexConfigurationResponse
     */
    @Override
    public CompletableFuture<UpdateKnowledgeBaseSmartIndexConfigurationResponse> updateKnowledgeBaseSmartIndexConfiguration(UpdateKnowledgeBaseSmartIndexConfigurationRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("UpdateKnowledgeBaseSmartIndexConfiguration").setMethod(HttpMethod.POST).setPathRegex("/openapi/updateKnowledgeBaseSmartIndexConfiguration").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(UpdateKnowledgeBaseSmartIndexConfigurationResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<UpdateKnowledgeBaseSmartIndexConfigurationResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <h2>Request description</h2>
     * <p>This operation allows you to update the content of a specified data source in an enterprise knowledge base and choose whether to wait synchronously for the parsing to complete. By setting the <code>forceSync</code> parameter, you can control whether the parsing process is executed synchronously or asynchronously. The default value is asynchronous processing.</p>
     * <ul>
     * <li><strong>Note</strong>: When the <code>content</code> field is an empty string, the original content is cleared.</li>
     * <li><strong>Permission requirements</strong>: To call this operation, you must have the corresponding RAM operation permission (<code>winnexo:UpdateKnowledgeBaseSourceContent</code>).</li>
     * </ul>
     * 
     * @param request the request parameters of UpdateKnowledgeBaseSourceContent  UpdateKnowledgeBaseSourceContentRequest
     * @return UpdateKnowledgeBaseSourceContentResponse
     */
    @Override
    public CompletableFuture<UpdateKnowledgeBaseSourceContentResponse> updateKnowledgeBaseSourceContent(UpdateKnowledgeBaseSourceContentRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("UpdateKnowledgeBaseSourceContent").setMethod(HttpMethod.POST).setPathRegex("/openapi/updateKnowledgeBaseSourceContent").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(UpdateKnowledgeBaseSourceContentResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<UpdateKnowledgeBaseSourceContentResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <h2>Request description</h2>
     * <ul>
     * <li>This API operation is used to update the labels of a specific data source in an enterprise knowledge base.</li>
     * <li>Knowledge base management permissions are required to invoke this API operation.</li>
     * <li>The sourceTags parameter accepts a list of JSON character strings, such as <code>[&quot;tagA&quot;, &quot;tagB&quot;]</code>. If <code>null</code> is passed, all existing labels are cleared.</li>
     * <li>The update operation only affects the sourceTags and gmt_modified fields and does not trigger the process_source flow.</li>
     * <li>If the specified data source does not exist, an ERR.Robject.Source.NotFound fault is thrown.</li>
     * <li>This API operation uses AK, BearerToken, or APP to authenticate identities.</li>
     * <li>When invoking this API operation, ensure that tenant_id and user_id are derived from valid authentication identity information.</li>
     * </ul>
     * 
     * @param request the request parameters of UpdateKnowledgeBaseSourceTags  UpdateKnowledgeBaseSourceTagsRequest
     * @return UpdateKnowledgeBaseSourceTagsResponse
     */
    @Override
    public CompletableFuture<UpdateKnowledgeBaseSourceTagsResponse> updateKnowledgeBaseSourceTags(UpdateKnowledgeBaseSourceTagsRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("UpdateKnowledgeBaseSourceTags").setMethod(HttpMethod.POST).setPathRegex("/openapi/updateKnowledgeBaseSourceTags").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(UpdateKnowledgeBaseSourceTagsResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<UpdateKnowledgeBaseSourceTagsResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Manages personal or specified writing collaborative workspace memory based on the authenticated user. The workspace mode inherits the permissions of active members.</p>
     * 
     * @param request the request parameters of UpdateMemoryAutoExtractionSwitch  UpdateMemoryAutoExtractionSwitchRequest
     * @return UpdateMemoryAutoExtractionSwitchResponse
     */
    @Override
    public CompletableFuture<UpdateMemoryAutoExtractionSwitchResponse> updateMemoryAutoExtractionSwitch(UpdateMemoryAutoExtractionSwitchRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("UpdateMemoryAutoExtractionSwitch").setMethod(HttpMethod.POST).setPathRegex("/openapi/updateMemoryAutoExtractionSwitch").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(UpdateMemoryAutoExtractionSwitchResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<UpdateMemoryAutoExtractionSwitchResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Updates a scheduled task.</p>
     * 
     * @param request the request parameters of UpdateScheduledTask  UpdateScheduledTaskRequest
     * @return UpdateScheduledTaskResponse
     */
    @Override
    public CompletableFuture<UpdateScheduledTaskResponse> updateScheduledTask(UpdateScheduledTaskRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("UpdateScheduledTask").setMethod(HttpMethod.PUT).setPathRegex("/openapi/updateScheduledTask").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(UpdateScheduledTaskResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<UpdateScheduledTaskResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Replaces the configuration of a manual task by version without affecting historical execution records or triggering a run.</p>
     * 
     * @param request the request parameters of UpdateSessionScanTask  UpdateSessionScanTaskRequest
     * @return UpdateSessionScanTaskResponse
     */
    @Override
    public CompletableFuture<UpdateSessionScanTaskResponse> updateSessionScanTask(UpdateSessionScanTaskRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("UpdateSessionScanTask").setMethod(HttpMethod.POST).setPathRegex("/openapi/updateSessionScanTask").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(UpdateSessionScanTaskResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<UpdateSessionScanTaskResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Updates the sharing status and scope of a session or output item. Only output items support refreshing the sharing link. For session targets, use sessionId. For output targets, use outputItemId or a combination of sessionId and outputItemName.</p>
     * 
     * @param request the request parameters of UpdateShare  UpdateShareRequest
     * @return UpdateShareResponse
     */
    @Override
    public CompletableFuture<UpdateShareResponse> updateShare(UpdateShareRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("UpdateShare").setMethod(HttpMethod.POST).setPathRegex("/openapi/updateShare").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(UpdateShareResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<UpdateShareResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <h2>Request description</h2>
     * <ul>
     * <li>This API updates the content of a specified data source within a tenant and triggers synchronous or asynchronous re-parsing of the data source as needed.</li>
     * <li><code>tenant_id</code> and <code>user_id</code> are used only for authentication and do not participate in actual business logic processing.</li>
     * <li>When the provided content is an empty string, the system performs the operation according to the existing service contract.</li>
     * <li>If the specified data source does not exist, a standard NotFound error is returned. Other exceptions are handled by the global exception chain.</li>
     * <li>You can set the <code>forceSync</code> parameter to specify whether to wait for the parsing process to complete. By default, the task is enqueued asynchronously.</li>
     * </ul>
     * 
     * @param request the request parameters of UpdateSourceContent  UpdateSourceContentRequest
     * @return UpdateSourceContentResponse
     */
    @Override
    public CompletableFuture<UpdateSourceContentResponse> updateSourceContent(UpdateSourceContentRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("UpdateSourceContent").setMethod(HttpMethod.POST).setPathRegex("/openapi/updateSourceContent").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(UpdateSourceContentResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<UpdateSourceContentResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Requires management permissions on the target knowledge base. For a standard enterprise root directory, directory information, digital employee associations, and version summaries can be saved simultaneously. If validation or writing fails, the entire operation is rolled back. When modifying configurations, you cannot pass a non-null parentId to move the directory to a subdirectory. Omitted or null configuration fields retain their original values. false and empty arrays are treated as explicit configuration values. Smart indexes are saved separately by calling UpdateKnowledgeBaseSmartIndexConfiguration. The two calls do not form a cross-API transaction.</p>
     * 
     * @param request the request parameters of UpdateTenantDirectory  UpdateTenantDirectoryRequest
     * @return UpdateTenantDirectoryResponse
     */
    @Override
    public CompletableFuture<UpdateTenantDirectoryResponse> updateTenantDirectory(UpdateTenantDirectoryRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("UpdateTenantDirectory").setMethod(HttpMethod.POST).setPathRegex("/openapi/updateTenantDirectory").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(UpdateTenantDirectoryResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<UpdateTenantDirectoryResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Modifies user information.
     *     Workflow:
     *     1. Parse roleCodes into role_ids.
     *     2. If isActive changes, switch the status first, including protection for the last super administrator.
     *     3. Call update_tenant_member to modify other fields such as displayName, roleCodes, and userGroupIds.
     *     4. Return HTTP 200 if all steps succeed.
     *     Execution sequence:
     *     - The isActive status change is written before other fields. The two steps are not in the same transaction.
     *     - If validation fails, such as protection for the last super administrator, an exception is thrown and subsequent steps are not executed.
     *     - If the isActive change is persisted to the database but a subsequent step throws an exception, the isActive change is not rolled back.</p>
     * 
     * @param request the request parameters of UpdateUser  UpdateUserRequest
     * @return UpdateUserResponse
     */
    @Override
    public CompletableFuture<UpdateUserResponse> updateUser(UpdateUserRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("UpdateUser").setMethod(HttpMethod.POST).setPathRegex("/openapi/updateUser").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(UpdateUserResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<UpdateUserResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <h2>Request description</h2>
     * <p>This operation supports atomic updates to user group information, including but not limited to the user group name, description, and its position in the organizational structure (by setting a new parent user group ID or moving it to the root node). Note that when attempting to move a user group to the root node, you must not provide a non-null <code>parentId</code> value at the same time. Additionally, if you do not want to modify certain fields (such as <code>userGroupName</code> or <code>description</code>), you can omit these parameters.</p>
     * 
     * @param request the request parameters of UpdateUserGroup  UpdateUserGroupRequest
     * @return UpdateUserGroupResponse
     */
    @Override
    public CompletableFuture<UpdateUserGroupResponse> updateUserGroup(UpdateUserGroupRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("UpdateUserGroup").setMethod(HttpMethod.POST).setPathRegex("/openapi/updateUserGroup").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(UpdateUserGroupResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<UpdateUserGroupResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <h2>Request description</h2>
     * <ul>
     * <li>This API allows callers to update some or all optional fields of a specified user. Fields that are not provided retain their original values.</li>
     * <li>You can specify the tenant ID by using the tenantId parameter. If this parameter is omitted, the default tenant of the caller is used.</li>
     * <li>After a successful update, the response body contains the complete user information object.</li>
     * <li>This API requires authentication and supports three security schemes: AK, BearerToken, and APP.</li>
     * <li>The API consumes JSON format and is available only over HTTPS.</li>
     * <li>Note: The profileRoleInfo field is valid only when the user role is set to Others. It is used to describe the specific role information of the user.</li>
     * </ul>
     * 
     * @param request the request parameters of UpdateUserInfo  UpdateUserInfoRequest
     * @return UpdateUserInfoResponse
     */
    @Override
    public CompletableFuture<UpdateUserInfoResponse> updateUserInfo(UpdateUserInfoRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("UpdateUserInfo").setMethod(HttpMethod.POST).setPathRegex("/openapi/updateUserInfo").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(UpdateUserInfoResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<UpdateUserInfoResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Updates a work item using optimistic versioning. If workflowTemplateIds is not specified, the existing bindings are retained.</p>
     * 
     * @param request the request parameters of UpdateWorkItem  UpdateWorkItemRequest
     * @return UpdateWorkItemResponse
     */
    @Override
    public CompletableFuture<UpdateWorkItemResponse> updateWorkItem(UpdateWorkItemRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("UpdateWorkItem").setMethod(HttpMethod.POST).setPathRegex("/openapi/updateWorkItem").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(UpdateWorkItemResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<UpdateWorkItemResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * @param request the request parameters of UpdateWorkflowNodeConfiguration  UpdateWorkflowNodeConfigurationRequest
     * @return UpdateWorkflowNodeConfigurationResponse
     */
    @Override
    public CompletableFuture<UpdateWorkflowNodeConfigurationResponse> updateWorkflowNodeConfiguration(UpdateWorkflowNodeConfigurationRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("UpdateWorkflowNodeConfiguration").setMethod(HttpMethod.POST).setPathRegex("/openapi/updateWorkflowNodeConfiguration").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(UpdateWorkflowNodeConfigurationResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<UpdateWorkflowNodeConfigurationResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Updates a workflow template by overwriting it with valid members. The last save takes effect.</p>
     * 
     * @param request the request parameters of UpdateWorkflowTemplate  UpdateWorkflowTemplateRequest
     * @return UpdateWorkflowTemplateResponse
     */
    @Override
    public CompletableFuture<UpdateWorkflowTemplateResponse> updateWorkflowTemplate(UpdateWorkflowTemplateRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("UpdateWorkflowTemplate").setMethod(HttpMethod.POST).setPathRegex("/openapi/updateWorkflowTemplate").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(UpdateWorkflowTemplateResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<UpdateWorkflowTemplateResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Submits a local attachment by using standard Base64 encoding with a maximum decoding limit of 50 MiB on the application side, and returns the session file record ID.</p>
     * 
     * @param request the request parameters of UploadChatFileByBase64  UploadChatFileByBase64Request
     * @return UploadChatFileByBase64Response
     */
    @Override
    public CompletableFuture<UploadChatFileByBase64Response> uploadChatFileByBase64(UploadChatFileByBase64Request request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("UploadChatFileByBase64").setMethod(HttpMethod.POST).setPathRegex("/openapi/uploadChatFileByBase64").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(UploadChatFileByBase64Response.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<UploadChatFileByBase64Response> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

}
