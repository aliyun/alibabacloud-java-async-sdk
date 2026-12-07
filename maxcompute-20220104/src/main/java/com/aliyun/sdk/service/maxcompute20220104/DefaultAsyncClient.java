// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.maxcompute20220104;

import com.aliyun.core.http.*;
import com.aliyun.sdk.service.maxcompute20220104.models.*;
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
        this.product = "MaxCompute";
        this.version = "2022-01-04";
        this.endpointRule = "regional";
        this.endpointMap = CommonUtil.buildMap(
            new TeaPair("ap-northeast-1", "maxcompute.aliyuncs.com"),
            new TeaPair("ap-northeast-2-pop", "maxcompute.aliyuncs.com"),
            new TeaPair("ap-south-1", "maxcompute.aliyuncs.com"),
            new TeaPair("ap-southeast-1", "maxcompute.aliyuncs.com"),
            new TeaPair("ap-southeast-2", "maxcompute.aliyuncs.com"),
            new TeaPair("ap-southeast-3", "maxcompute.aliyuncs.com"),
            new TeaPair("ap-southeast-5", "maxcompute.aliyuncs.com"),
            new TeaPair("cn-beijing", "maxcompute.aliyuncs.com"),
            new TeaPair("cn-beijing-finance-1", "maxcompute.aliyuncs.com"),
            new TeaPair("cn-beijing-finance-pop", "maxcompute.aliyuncs.com"),
            new TeaPair("cn-beijing-gov-1", "maxcompute.aliyuncs.com"),
            new TeaPair("cn-beijing-nu16-b01", "maxcompute.aliyuncs.com"),
            new TeaPair("cn-chengdu", "maxcompute.aliyuncs.com"),
            new TeaPair("cn-edge-1", "maxcompute.aliyuncs.com"),
            new TeaPair("cn-fujian", "maxcompute.aliyuncs.com"),
            new TeaPair("cn-haidian-cm12-c01", "maxcompute.aliyuncs.com"),
            new TeaPair("cn-hangzhou", "maxcompute.aliyuncs.com"),
            new TeaPair("cn-hangzhou-bj-b01", "maxcompute.aliyuncs.com"),
            new TeaPair("cn-hangzhou-finance", "maxcompute.aliyuncs.com"),
            new TeaPair("cn-hangzhou-internal-prod-1", "maxcompute.aliyuncs.com"),
            new TeaPair("cn-hangzhou-internal-test-1", "maxcompute.aliyuncs.com"),
            new TeaPair("cn-hangzhou-internal-test-2", "maxcompute.aliyuncs.com"),
            new TeaPair("cn-hangzhou-internal-test-3", "maxcompute.aliyuncs.com"),
            new TeaPair("cn-hangzhou-test-306", "maxcompute.aliyuncs.com"),
            new TeaPair("cn-hongkong", "maxcompute.aliyuncs.com"),
            new TeaPair("cn-hongkong-finance-pop", "maxcompute.aliyuncs.com"),
            new TeaPair("cn-huhehaote", "maxcompute.aliyuncs.com"),
            new TeaPair("cn-north-2-gov-1", "maxcompute.aliyuncs.com"),
            new TeaPair("cn-qingdao", "maxcompute.aliyuncs.com"),
            new TeaPair("cn-qingdao-nebula", "maxcompute.aliyuncs.com"),
            new TeaPair("cn-shanghai", "maxcompute.aliyuncs.com"),
            new TeaPair("cn-shanghai-et15-b01", "maxcompute.aliyuncs.com"),
            new TeaPair("cn-shanghai-et2-b01", "maxcompute.aliyuncs.com"),
            new TeaPair("cn-shanghai-finance-1", "maxcompute.aliyuncs.com"),
            new TeaPair("cn-shanghai-inner", "maxcompute.aliyuncs.com"),
            new TeaPair("cn-shanghai-internal-test-1", "maxcompute.aliyuncs.com"),
            new TeaPair("cn-shenzhen", "maxcompute.aliyuncs.com"),
            new TeaPair("cn-shenzhen-finance-1", "maxcompute.aliyuncs.com"),
            new TeaPair("cn-shenzhen-inner", "maxcompute.aliyuncs.com"),
            new TeaPair("cn-shenzhen-st4-d01", "maxcompute.aliyuncs.com"),
            new TeaPair("cn-shenzhen-su18-b01", "maxcompute.aliyuncs.com"),
            new TeaPair("cn-wuhan", "maxcompute.aliyuncs.com"),
            new TeaPair("cn-yushanfang", "maxcompute.aliyuncs.com"),
            new TeaPair("cn-zhangbei-na61-b01", "maxcompute.aliyuncs.com"),
            new TeaPair("cn-zhangjiakou", "maxcompute.aliyuncs.com"),
            new TeaPair("cn-zhangjiakou-na62-a01", "maxcompute.aliyuncs.com"),
            new TeaPair("cn-zhengzhou-nebula-1", "maxcompute.aliyuncs.com"),
            new TeaPair("eu-central-1", "maxcompute.aliyuncs.com"),
            new TeaPair("eu-west-1", "maxcompute.aliyuncs.com"),
            new TeaPair("eu-west-1-oxs", "maxcompute.aliyuncs.com"),
            new TeaPair("me-east-1", "maxcompute.aliyuncs.com"),
            new TeaPair("rus-west-1-pop", "maxcompute.aliyuncs.com"),
            new TeaPair("us-east-1", "maxcompute.aliyuncs.com"),
            new TeaPair("us-west-1", "maxcompute.aliyuncs.com")
        );
        this.REQUEST = TeaRequest.create().setProduct(product).setEndpointRule(endpointRule).setEndpointMap(endpointMap).setVersion(version);
    }

    @Override
    public void close() {
        this.handler.close();
    }

    /**
     * @param request the request parameters of AddImage  AddImageRequest
     * @return AddImageResponse
     */
    @Override
    public CompletableFuture<AddImageResponse> addImage(AddImageRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("AddImage").setMethod(HttpMethod.POST).setPathRegex("/api/v1/images").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(AddImageResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<AddImageResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * @param request the request parameters of AddMyFocusResource  AddMyFocusResourceRequest
     * @return AddMyFocusResourceResponse
     */
    @Override
    public CompletableFuture<AddMyFocusResourceResponse> addMyFocusResource(AddMyFocusResourceRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("AddMyFocusResource").setMethod(HttpMethod.POST).setPathRegex("/api/v1/myFocusResource").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(AddMyFocusResourceResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<AddMyFocusResourceResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * @param request the request parameters of AddTenantUsers  AddTenantUsersRequest
     * @return AddTenantUsersResponse
     */
    @Override
    public CompletableFuture<AddTenantUsersResponse> addTenantUsers(AddTenantUsersRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("AddTenantUsers").setMethod(HttpMethod.POST).setPathRegex("/api/v1/tenants/users").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(AddTenantUsersResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<AddTenantUsersResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * @param request the request parameters of ApplyAutoCluster  ApplyAutoClusterRequest
     * @return ApplyAutoClusterResponse
     */
    @Override
    public CompletableFuture<ApplyAutoClusterResponse> applyAutoCluster(ApplyAutoClusterRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("ApplyAutoCluster").setMethod(HttpMethod.PUT).setPathRegex("/api/v1/projects/{project}/tables/{table}/autoCluster").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(ApplyAutoClusterResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<ApplyAutoClusterResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Before calling this operation, ensure that you fully understand the &lt;props=&quot;china&quot;&gt;<a href="https://www.alibabacloud.com/help/en/maxcompute/product-overview/computing-pricing-1">billing methods and pricing</a>
     * &lt;props=&quot;intl&quot;&gt;<a href="https://www.alibabacloud.com/help/maxcompute/product-overview/computing-pricing-1">billing methods and pricing</a> of MaxCompute elastic reserved CUs.</p>
     * 
     * @param request the request parameters of ApplyComputeQuotaPlan  ApplyComputeQuotaPlanRequest
     * @return ApplyComputeQuotaPlanResponse
     */
    @Override
    public CompletableFuture<ApplyComputeQuotaPlanResponse> applyComputeQuotaPlan(ApplyComputeQuotaPlanRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("ApplyComputeQuotaPlan").setMethod(HttpMethod.PUT).setPathRegex("/api/v1/quotas/{nickname}/computeQuotaPlan/{planName}/apply").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(ApplyComputeQuotaPlanResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<ApplyComputeQuotaPlanResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * @param request the request parameters of CancelAgentChat  CancelAgentChatRequest
     * @return CancelAgentChatResponse
     */
    @Override
    public CompletableFuture<CancelAgentChatResponse> cancelAgentChat(CancelAgentChatRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("CancelAgentChat").setMethod(HttpMethod.POST).setPathRegex("/api/v1/ai/chat/cancel").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(CancelAgentChatResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<CancelAgentChatResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Invokes the MaxAgent intelligent service, which provides features such as product consultation, business data queries, and job diagnostics for MaxCompute. The API streams the infer procedure, reply messages, and artifact events of the agent by using Server-Sent Events (SSE). Multiple calls with the same chatId share the same conversation context. You can trigger Solutions workflows by using preset commands and commit structured confirmation information for trial runs or full execute by using workflowRequest.</p>
     * 
     * @param request the request parameters of ChatSse  ChatSseRequest
     * @return ChatSseResponse
     */
    @Override
    public CompletableFuture<ChatSseResponse> chatSse(ChatSseRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("ChatSse").setMethod(HttpMethod.GET).setPathRegex("/api/v1/ai/chat/sse").setBodyType(BodyType.STRING).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(ChatSseResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<ChatSseResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    @Override
    public <ReturnT> CompletableFuture<ReturnT> chatSseWithAsyncResponseHandler(ChatSseRequest request, AsyncResponseHandler<ChatSseResponse, ReturnT> responseHandler) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("ChatSse").setMethod(HttpMethod.GET).setPathRegex("/api/v1/ai/chat/sse").setBodyType(BodyType.STRING).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withResponseHandler(responseHandler).withOutput(ChatSseResponse.create());
            return this.handler.execute(params)
                    .thenCompose((output) -> CompletableFuture.completedFuture(responseHandler.transform((ChatSseResponse)output)));
        } catch (Exception e) {
            CompletableFuture<ReturnT> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    @Override
    public ResponseIterable<String> chatSseWithResponseIterable(ChatSseRequest request) {
        this.handler.validateRequestModel(request);
        TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.SSE).setAction("ChatSse").setMethod(HttpMethod.GET).setPathRegex("/api/v1/ai/chat/sse").setBodyType(BodyType.STRING).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
        ChatSseResponseBodyIterator iterator = ChatSseResponseBodyIterator.create();
        ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withHttpResponseHandler(new SSEHttpResponseHandler(iterator));
        this.handler.execute(params);
        return new ResponseIterable<>(iterator);
    }

    /**
     * @param request the request parameters of CheckRamRole  CheckRamRoleRequest
     * @return CheckRamRoleResponse
     */
    @Override
    public CompletableFuture<CheckRamRoleResponse> checkRamRole(CheckRamRoleRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("CheckRamRole").setMethod(HttpMethod.GET).setPathRegex("/api/v1/ramRole/{roleName}").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(CheckRamRoleResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<CheckRamRoleResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * @param request the request parameters of CheckTunnelAdditional  CheckTunnelAdditionalRequest
     * @return CheckTunnelAdditionalResponse
     */
    @Override
    public CompletableFuture<CheckTunnelAdditionalResponse> checkTunnelAdditional(CheckTunnelAdditionalRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("CheckTunnelAdditional").setMethod(HttpMethod.GET).setPathRegex("/api/v1/tunnel/additional/check").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(CheckTunnelAdditionalResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<CheckTunnelAdditionalResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Before you call this operation, make sure that you fully understand the &lt;props=&quot;china&quot;&gt;<a href="https://www.alibabacloud.com/help/en/maxcompute/product-overview/computing-pricing-1">billing methods and pricing</a>
     * &lt;props=&quot;intl&quot;&gt;<a href="https://www.alibabacloud.com/help/maxcompute/product-overview/computing-pricing-1">billing methods and pricing</a> of elastic reserved CUs in MaxCompute.</p>
     * <h2>Error codes and troubleshooting.</h2>
     * <h3><code>ILLEGAL_ARGUMENT</code> (HTTP 400)</h3>
     * <p><strong>Cause</strong> The level-2 quota CU configuration in the request failed validation.
     * <strong>Solution</strong> The sum of <code>minCU</code> for all level-2 quotas must equal the <code>minCU</code> of the level-1 quota, and the <code>maxCU</code> of each level-2 quota must be greater than or equal to its <code>minCU</code>. Modify the request based on the specific values in the <code>Message</code> and try again.</p>
     * <h3><code>QUOTA_PLAN_DUPLICATE</code> (HTTP 400)</h3>
     * <p><strong>Cause</strong> The sub-quota configuration of the plan to be created duplicates an existing plan.
     * <strong>Solution</strong> The <code>Message</code> provides the names of the existing plan and the plan to be created. Call <code>ListComputeQuotaPlan</code> to query the plans under the same quota and compare the corresponding sub-quota configurations. If an existing plan meets your requirements, you can reuse it. Changing only the plan name does not resolve the configuration duplication. After using <code>UpdateComputeSubQuota</code>, re-query the Default plan and compare again.</p>
     * 
     * @param request the request parameters of CreateComputeQuotaPlan  CreateComputeQuotaPlanRequest
     * @return CreateComputeQuotaPlanResponse
     */
    @Override
    public CompletableFuture<CreateComputeQuotaPlanResponse> createComputeQuotaPlan(CreateComputeQuotaPlanRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("CreateComputeQuotaPlan").setMethod(HttpMethod.POST).setPathRegex("/api/v1/quotas/{nickname}/computeQuotaPlan").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(CreateComputeQuotaPlanResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<CreateComputeQuotaPlanResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * @param request the request parameters of CreateCrossRegionReplication  CreateCrossRegionReplicationRequest
     * @return CreateCrossRegionReplicationResponse
     */
    @Override
    public CompletableFuture<CreateCrossRegionReplicationResponse> createCrossRegionReplication(CreateCrossRegionReplicationRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("CreateCrossRegionReplication").setMethod(HttpMethod.POST).setPathRegex("/api/v1/crossRegionReplications").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(CreateCrossRegionReplicationResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<CreateCrossRegionReplicationResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * @param request the request parameters of CreateDisasterRecovery  CreateDisasterRecoveryRequest
     * @return CreateDisasterRecoveryResponse
     */
    @Override
    public CompletableFuture<CreateDisasterRecoveryResponse> createDisasterRecovery(CreateDisasterRecoveryRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("CreateDisasterRecovery").setMethod(HttpMethod.POST).setPathRegex("/api/v1/disasterRecoveries").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(CreateDisasterRecoveryResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<CreateDisasterRecoveryResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Before you call this operation, make sure that you fully understand the &lt;props=&quot;china&quot;&gt;<a href="https://www.alibabacloud.com/help/en/maxcompute/product-overview/data-transfer-fees-hourly-billing">billing methods and pricing</a>&lt;props=&quot;intl&quot;&gt;<a href="https://www.alibabacloud.com/help/maxcompute/product-overview/data-transfer-fees-hourly-billing">billing methods and pricing</a> of exclusive resource groups and elastic reserved compute resources for Data Transmission Service.</p>
     * 
     * @param request the request parameters of CreateLivyServer  CreateLivyServerRequest
     * @return CreateLivyServerResponse
     */
    @Override
    public CompletableFuture<CreateLivyServerResponse> createLivyServer(CreateLivyServerRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("CreateLivyServer").setMethod(HttpMethod.POST).setPathRegex("/api/v1/livyserver").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(CreateLivyServerResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<CreateLivyServerResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * @param request the request parameters of CreateMaterializedView  CreateMaterializedViewRequest
     * @return CreateMaterializedViewResponse
     */
    @Override
    public CompletableFuture<CreateMaterializedViewResponse> createMaterializedView(CreateMaterializedViewRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("CreateMaterializedView").setMethod(HttpMethod.POST).setPathRegex("/api/v2/projects/{projectName}/materializedViews").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(CreateMaterializedViewResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<CreateMaterializedViewResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * @param request the request parameters of CreateMmsDataSource  CreateMmsDataSourceRequest
     * @return CreateMmsDataSourceResponse
     */
    @Override
    public CompletableFuture<CreateMmsDataSourceResponse> createMmsDataSource(CreateMmsDataSourceRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("CreateMmsDataSource").setMethod(HttpMethod.POST).setPathRegex("/api/v1/mms/datasources").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(CreateMmsDataSourceResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<CreateMmsDataSourceResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <h2>Error codes and troubleshooting</h2>
     * <h3><code>ILLEGAL_ARGUMENT</code> (HTTP 400)</h3>
     * <p><strong>Cause</strong> The JSON request body is missing or fails validation.
     * <strong>Solution</strong> Send a JSON object. If you do not need to limit the scan scope, use an empty object <code>{}</code>. If you specify <code>dbName</code> or <code>tableNames</code>, make sure that the former is a string and the latter is an array of strings.</p>
     * 
     * @param request the request parameters of CreateMmsFetchMetadataJob  CreateMmsFetchMetadataJobRequest
     * @return CreateMmsFetchMetadataJobResponse
     */
    @Override
    public CompletableFuture<CreateMmsFetchMetadataJobResponse> createMmsFetchMetadataJob(CreateMmsFetchMetadataJobRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("CreateMmsFetchMetadataJob").setMethod(HttpMethod.POST).setPathRegex("/api/v1/mms/datasources/{sourceId}/scans").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(CreateMmsFetchMetadataJobResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<CreateMmsFetchMetadataJobResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <h2>Error codes and troubleshooting</h2>
     * <h3><code>ILLEGAL_ARGUMENT</code> (HTTP 400)</h3>
     * <p><strong>Cause</strong> The migration job parameters failed validation. For example, the source objects referenced in <code>srcDbName</code> or <code>tables</code> are not within the visible scope of the current data source.
     * <strong>Solution</strong> If <code>Message</code> is a JSON string, parse the <code>errors</code> field to view the specific fields and causes. Verify the databases and tables based on <code>sourceId</code>. If necessary, use <code>ListMmsDbs</code> and <code>ListMmsTables</code> to query the currently visible objects, correct the parameters, and retry.</p>
     * 
     * @param request the request parameters of CreateMmsJob  CreateMmsJobRequest
     * @return CreateMmsJobResponse
     */
    @Override
    public CompletableFuture<CreateMmsJobResponse> createMmsJob(CreateMmsJobRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("CreateMmsJob").setMethod(HttpMethod.POST).setPathRegex("/api/v1/mms/datasources/{sourceId}/jobs").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(CreateMmsJobResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<CreateMmsJobResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Before you call this operation, make sure that you fully understand the &lt;props=&quot;china&quot;&gt;<a href="https://www.alibabacloud.com/help/en/maxcompute/product-overview/data-transfer-fees-hourly-billing">billing methods and pricing</a>
     * &lt;props=&quot;intl&quot;&gt;<a href="https://www.alibabacloud.com/help/maxcompute/product-overview/data-transfer-fees-hourly-billing">billing methods and pricing</a> of exclusive resource groups and elastic reserved compute resources for Data Transmission Service.</p>
     * <h2>Prerequisites</h2>
     * <p><code>srcDbName</code> must be the name of a database that has been imported under the data source <code>sourceId</code>. First, call UpdateMmsDataSource (<code>action=START</code>) to start the data source. Then, call CreateMmsFetchMetadataJob to trigger a metadata scan, and use GetMmsFetchMetadataJob to confirm that the scan is complete. After the scan results are imported, call ListMmsDbs to obtain the available <code>srcDbName</code>.</p>
     * <h2>Error codes and troubleshooting.</h2>
     * <h3><code>ILLEGAL_ARGUMENT</code> (HTTP 400)</h3>
     * <p><strong>Cause</strong> The parameters of the scheduled migration task failed validation. For example, <code>srcDbName</code> is missing, or the referenced database or table cannot be found in the specified data source.
     * <strong>Solution</strong> If <code>Message</code> is a JSON string, parse the <code>errors</code> field to locate the specific field. Check whether the database and table referenced by <code>srcDbName</code> have completed metadata import based on the preceding prerequisites, and then retry.</p>
     * 
     * @param request the request parameters of CreateMmsTimer  CreateMmsTimerRequest
     * @return CreateMmsTimerResponse
     */
    @Override
    public CompletableFuture<CreateMmsTimerResponse> createMmsTimer(CreateMmsTimerRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("CreateMmsTimer").setMethod(HttpMethod.POST).setPathRegex("/api/v1/mms/datasources/{sourceId}/timers").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(CreateMmsTimerResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<CreateMmsTimerResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * @param request the request parameters of CreateNetworkLink  CreateNetworkLinkRequest
     * @return CreateNetworkLinkResponse
     */
    @Override
    public CompletableFuture<CreateNetworkLinkResponse> createNetworkLink(CreateNetworkLinkRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("CreateNetworkLink").setMethod(HttpMethod.POST).setPathRegex("/api/v1/tenants/networklinks").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(CreateNetworkLinkResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<CreateNetworkLinkResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * @param request the request parameters of CreatePackage  CreatePackageRequest
     * @return CreatePackageResponse
     */
    @Override
    public CompletableFuture<CreatePackageResponse> createPackage(CreatePackageRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("CreatePackage").setMethod(HttpMethod.POST).setPathRegex("/api/v1/projects/{projectName}/packages").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(CreatePackageResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<CreatePackageResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * @param request the request parameters of CreateProject  CreateProjectRequest
     * @return CreateProjectResponse
     */
    @Override
    public CompletableFuture<CreateProjectResponse> createProject(CreateProjectRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("CreateProject").setMethod(HttpMethod.POST).setPathRegex("/api/v1/projects").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(CreateProjectResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<CreateProjectResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p><em>Before you call this operation, make sure that you fully understand the billing methods and <a href="https://www.aliyun.com/product/maxcompute/pricing?spm=5176.30275541.J_ZGek9Blx07Hclc3Ddt9dg.2.19502f3dPPfezu&scm=20140722.S_card@@%E4%BA%A7%E5%93%81@@143540.S_new~UND~card.ID_card@@%E4%BA%A7%E5%93%81@@143540-RL_MaxCompute-LOC_2024SPSearchCard-OR_ser-PAR1_213c994b17738148516424527d0d07-V_4-RE_new9-P0_0-P1_0">pricing</a> of MaxCompute.</em>*</p>
     * 
     * @param request the request parameters of CreateQuota  CreateQuotaRequest
     * @return CreateQuotaResponse
     */
    @Override
    public CompletableFuture<CreateQuotaResponse> createQuota(CreateQuotaRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("CreateQuota").setMethod(HttpMethod.POST).setPathRegex("/api/v1/quotas").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(CreateQuotaResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<CreateQuotaResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * @param request the request parameters of CreateQuotaPlan  CreateQuotaPlanRequest
     * @return CreateQuotaPlanResponse
     */
    @Override
    public CompletableFuture<CreateQuotaPlanResponse> createQuotaPlan(CreateQuotaPlanRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("CreateQuotaPlan").setMethod(HttpMethod.POST).setPathRegex("/api/v1/quotas/{nickname}/plans").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(CreateQuotaPlanResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<CreateQuotaPlanResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * @param request the request parameters of CreateQuotaRoutingRule  CreateQuotaRoutingRuleRequest
     * @return CreateQuotaRoutingRuleResponse
     */
    @Override
    public CompletableFuture<CreateQuotaRoutingRuleResponse> createQuotaRoutingRule(CreateQuotaRoutingRuleRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("CreateQuotaRoutingRule").setMethod(HttpMethod.POST).setPathRegex("/api/v1/quotaRoutingRules").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(CreateQuotaRoutingRuleResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<CreateQuotaRoutingRuleResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * @param request the request parameters of CreateRole  CreateRoleRequest
     * @return CreateRoleResponse
     */
    @Override
    public CompletableFuture<CreateRoleResponse> createRole(CreateRoleRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("CreateRole").setMethod(HttpMethod.POST).setPathRegex("/api/v1/projects/{projectName}/roles").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(CreateRoleResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<CreateRoleResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * @param request the request parameters of CreateSchema  CreateSchemaRequest
     * @return CreateSchemaResponse
     */
    @Override
    public CompletableFuture<CreateSchemaResponse> createSchema(CreateSchemaRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("CreateSchema").setMethod(HttpMethod.POST).setPathRegex("/api/v1/projects/{projectName}/schemas/{schemaName}").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(CreateSchemaResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<CreateSchemaResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p><em>Make sure that you fully understand the billing methods and <a href="https://www.aliyun.com/product/maxcompute/pricing?spm=5176.30275541.J_ZGek9Blx07Hclc3Ddt9dg.2.19502f3dPPfezu&scm=20140722.S_card@@%E4%BA%A7%E5%93%81@@143540.S_new~UND~card.ID_card@@%E4%BA%A7%E5%93%81@@143540-RL_MaxCompute-LOC_2024SPSearchCard-OR_ser-PAR1_213c994b17738148516424527d0d07-V_4-RE_new9-P0_0-P1_0">pricing</a> of MaxCompute before you use this operation.</em>*</p>
     * 
     * @param request the request parameters of CreateSparkSession  CreateSparkSessionRequest
     * @return CreateSparkSessionResponse
     */
    @Override
    public CompletableFuture<CreateSparkSessionResponse> createSparkSession(CreateSparkSessionRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("CreateSparkSession").setMethod(HttpMethod.POST).setPathRegex("/api/v1/livyserver/sparksessions").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(CreateSparkSessionResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<CreateSparkSessionResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * @param request the request parameters of CreateTenantRole  CreateTenantRoleRequest
     * @return CreateTenantRoleResponse
     */
    @Override
    public CompletableFuture<CreateTenantRoleResponse> createTenantRole(CreateTenantRoleRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("CreateTenantRole").setMethod(HttpMethod.POST).setPathRegex("/api/v1/tenants/roles/").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(CreateTenantRoleResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<CreateTenantRoleResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * @param request the request parameters of DeleteComputeQuotaPlan  DeleteComputeQuotaPlanRequest
     * @return DeleteComputeQuotaPlanResponse
     */
    @Override
    public CompletableFuture<DeleteComputeQuotaPlanResponse> deleteComputeQuotaPlan(DeleteComputeQuotaPlanRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("DeleteComputeQuotaPlan").setMethod(HttpMethod.DELETE).setPathRegex("/api/v1/quotas/{nickname}/computeQuotaPlan/{planName}").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(DeleteComputeQuotaPlanResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<DeleteComputeQuotaPlanResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * @param request the request parameters of DeleteCrossRegionReplication  DeleteCrossRegionReplicationRequest
     * @return DeleteCrossRegionReplicationResponse
     */
    @Override
    public CompletableFuture<DeleteCrossRegionReplicationResponse> deleteCrossRegionReplication(DeleteCrossRegionReplicationRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("DeleteCrossRegionReplication").setMethod(HttpMethod.DELETE).setPathRegex("/api/v1/crossRegionReplications/{projectName}").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(DeleteCrossRegionReplicationResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<DeleteCrossRegionReplicationResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * @param request the request parameters of DeleteDisasterRecovery  DeleteDisasterRecoveryRequest
     * @return DeleteDisasterRecoveryResponse
     */
    @Override
    public CompletableFuture<DeleteDisasterRecoveryResponse> deleteDisasterRecovery(DeleteDisasterRecoveryRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("DeleteDisasterRecovery").setMethod(HttpMethod.DELETE).setPathRegex("/api/v1/disasterRecoveries/{projectName}").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(DeleteDisasterRecoveryResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<DeleteDisasterRecoveryResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Before calling this operation, ensure that you fully understand the &lt;props=&quot;china&quot;&gt;<a href="https://www.alibabacloud.com/help/en/maxcompute/product-overview/data-transfer-fees-hourly-billing">billing methods and pricing</a>&lt;props=&quot;intl&quot;&gt;<a href="https://www.alibabacloud.com/help/maxcompute/product-overview/data-transfer-fees-hourly-billing">billing methods and pricing</a> of exclusive resource groups for Data Transmission Service and elastic reserved compute resources.</p>
     * 
     * @param request the request parameters of DeleteLivyServer  DeleteLivyServerRequest
     * @return DeleteLivyServerResponse
     */
    @Override
    public CompletableFuture<DeleteLivyServerResponse> deleteLivyServer(DeleteLivyServerRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("DeleteLivyServer").setMethod(HttpMethod.DELETE).setPathRegex("/api/v1/livyserver/{livyServerName}").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(DeleteLivyServerResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<DeleteLivyServerResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * @param request the request parameters of DeleteMaterializedView  DeleteMaterializedViewRequest
     * @return DeleteMaterializedViewResponse
     */
    @Override
    public CompletableFuture<DeleteMaterializedViewResponse> deleteMaterializedView(DeleteMaterializedViewRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("DeleteMaterializedView").setMethod(HttpMethod.DELETE).setPathRegex("/api/v2/projects/{projectName}/materializedViews/{name}").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(DeleteMaterializedViewResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<DeleteMaterializedViewResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * @param request the request parameters of DeleteMmsDataSource  DeleteMmsDataSourceRequest
     * @return DeleteMmsDataSourceResponse
     */
    @Override
    public CompletableFuture<DeleteMmsDataSourceResponse> deleteMmsDataSource(DeleteMmsDataSourceRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("DeleteMmsDataSource").setMethod(HttpMethod.DELETE).setPathRegex("/api/v1/mms/datasources/{sourceId}").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(DeleteMmsDataSourceResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<DeleteMmsDataSourceResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * @param request the request parameters of DeleteMmsJob  DeleteMmsJobRequest
     * @return DeleteMmsJobResponse
     */
    @Override
    public CompletableFuture<DeleteMmsJobResponse> deleteMmsJob(DeleteMmsJobRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("DeleteMmsJob").setMethod(HttpMethod.POST).setPathRegex("/api/v1/mms/datasources/{sourceId}/jobs/{jobId}").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(DeleteMmsJobResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<DeleteMmsJobResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Before you call this operation, make sure that you fully understand the &lt;props=&quot;china&quot;&gt;<a href="https://www.alibabacloud.com/help/en/maxcompute/product-overview/data-transfer-fees-hourly-billing">billing methods and pricing</a>&lt;props=&quot;intl&quot;&gt;<a href="https://www.alibabacloud.com/help/maxcompute/product-overview/data-transfer-fees-hourly-billing">billing methods and pricing</a> of exclusive resource groups and elastic reserved compute resources for Data Transmission.</p>
     * 
     * @param request the request parameters of DeleteMmsTimer  DeleteMmsTimerRequest
     * @return DeleteMmsTimerResponse
     */
    @Override
    public CompletableFuture<DeleteMmsTimerResponse> deleteMmsTimer(DeleteMmsTimerRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("DeleteMmsTimer").setMethod(HttpMethod.DELETE).setPathRegex("/api/v1/mms/datasources/{sourceId}/timers/{timerId}").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(DeleteMmsTimerResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<DeleteMmsTimerResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * @param request the request parameters of DeleteProject  DeleteProjectRequest
     * @return DeleteProjectResponse
     */
    @Override
    public CompletableFuture<DeleteProjectResponse> deleteProject(DeleteProjectRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("DeleteProject").setMethod(HttpMethod.DELETE).setPathRegex("/api/v1/projects/{projectName}").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(DeleteProjectResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<DeleteProjectResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * @param request the request parameters of DeleteQuotaPlan  DeleteQuotaPlanRequest
     * @return DeleteQuotaPlanResponse
     */
    @Override
    public CompletableFuture<DeleteQuotaPlanResponse> deleteQuotaPlan(DeleteQuotaPlanRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("DeleteQuotaPlan").setMethod(HttpMethod.DELETE).setPathRegex("/api/v1/quotas/{nickname}/plans/{planName}").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(DeleteQuotaPlanResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<DeleteQuotaPlanResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * @param request the request parameters of DeleteRole  DeleteRoleRequest
     * @return DeleteRoleResponse
     */
    @Override
    public CompletableFuture<DeleteRoleResponse> deleteRole(DeleteRoleRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("DeleteRole").setMethod(HttpMethod.DELETE).setPathRegex("/api/v1/projects/{projectName}/roles/{roleName}").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(DeleteRoleResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<DeleteRoleResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * @param request the request parameters of DeleteSchema  DeleteSchemaRequest
     * @return DeleteSchemaResponse
     */
    @Override
    public CompletableFuture<DeleteSchemaResponse> deleteSchema(DeleteSchemaRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("DeleteSchema").setMethod(HttpMethod.DELETE).setPathRegex("/api/v1/projects/{projectName}/schemas/{schemaName}").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(DeleteSchemaResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<DeleteSchemaResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * @param request the request parameters of DescribeRegions  DescribeRegionsRequest
     * @return DescribeRegionsResponse
     */
    @Override
    public CompletableFuture<DescribeRegionsResponse> describeRegions(DescribeRegionsRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("DescribeRegions").setMethod(HttpMethod.GET).setPathRegex("/api/v1/spi/regions").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(DescribeRegionsResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<DescribeRegionsResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * @param request the request parameters of ExistLxResources  ExistLxResourcesRequest
     * @return ExistLxResourcesResponse
     */
    @Override
    public CompletableFuture<ExistLxResourcesResponse> existLxResources(ExistLxResourcesRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("ExistLxResources").setMethod(HttpMethod.GET).setPathRegex("/api/v1/lxResources/{commodityCode}/exist").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(ExistLxResourcesResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<ExistLxResourcesResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * @param request the request parameters of GetAclAuthInfo  GetAclAuthInfoRequest
     * @return GetAclAuthInfoResponse
     */
    @Override
    public CompletableFuture<GetAclAuthInfoResponse> getAclAuthInfo(GetAclAuthInfoRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("GetAclAuthInfo").setMethod(HttpMethod.POST).setPathRegex("/api/v1/projects/{projectName}/auth").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(GetAclAuthInfoResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<GetAclAuthInfoResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * @param request the request parameters of GetAutoClusterEstimatedUtility  GetAutoClusterEstimatedUtilityRequest
     * @return GetAutoClusterEstimatedUtilityResponse
     */
    @Override
    public CompletableFuture<GetAutoClusterEstimatedUtilityResponse> getAutoClusterEstimatedUtility(GetAutoClusterEstimatedUtilityRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("GetAutoClusterEstimatedUtility").setMethod(HttpMethod.GET).setPathRegex("/api/v1/projects/autoCluster/estimatedUtility").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(GetAutoClusterEstimatedUtilityResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<GetAutoClusterEstimatedUtilityResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * @param request the request parameters of GetAutoClusterEstimatedUtilityByProject  GetAutoClusterEstimatedUtilityByProjectRequest
     * @return GetAutoClusterEstimatedUtilityByProjectResponse
     */
    @Override
    public CompletableFuture<GetAutoClusterEstimatedUtilityByProjectResponse> getAutoClusterEstimatedUtilityByProject(GetAutoClusterEstimatedUtilityByProjectRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("GetAutoClusterEstimatedUtilityByProject").setMethod(HttpMethod.GET).setPathRegex("/api/v1/projects/{project}/autoCluster/estimatedUtility").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(GetAutoClusterEstimatedUtilityByProjectResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<GetAutoClusterEstimatedUtilityByProjectResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * @param request the request parameters of GetAutoClusterInfo  GetAutoClusterInfoRequest
     * @return GetAutoClusterInfoResponse
     */
    @Override
    public CompletableFuture<GetAutoClusterInfoResponse> getAutoClusterInfo(GetAutoClusterInfoRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("GetAutoClusterInfo").setMethod(HttpMethod.GET).setPathRegex("/api/v1/projects/{project}/tables/{table}/autoCluster/info").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(GetAutoClusterInfoResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<GetAutoClusterInfoResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * @param request the request parameters of GetAutoClusterSuggestion  GetAutoClusterSuggestionRequest
     * @return GetAutoClusterSuggestionResponse
     */
    @Override
    public CompletableFuture<GetAutoClusterSuggestionResponse> getAutoClusterSuggestion(GetAutoClusterSuggestionRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("GetAutoClusterSuggestion").setMethod(HttpMethod.GET).setPathRegex("/api/v1/projects/{project}/tables/{table}/autoCluster/suggestion").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(GetAutoClusterSuggestionResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<GetAutoClusterSuggestionResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * @param request the request parameters of GetAutoClusterUtility  GetAutoClusterUtilityRequest
     * @return GetAutoClusterUtilityResponse
     */
    @Override
    public CompletableFuture<GetAutoClusterUtilityResponse> getAutoClusterUtility(GetAutoClusterUtilityRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("GetAutoClusterUtility").setMethod(HttpMethod.GET).setPathRegex("/api/v1/projects/autoCluster/utility").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(GetAutoClusterUtilityResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<GetAutoClusterUtilityResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * @param request the request parameters of GetAutoClusterUtilityByProject  GetAutoClusterUtilityByProjectRequest
     * @return GetAutoClusterUtilityByProjectResponse
     */
    @Override
    public CompletableFuture<GetAutoClusterUtilityByProjectResponse> getAutoClusterUtilityByProject(GetAutoClusterUtilityByProjectRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("GetAutoClusterUtilityByProject").setMethod(HttpMethod.GET).setPathRegex("/api/v1/projects/{project}/autoCluster/utility").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(GetAutoClusterUtilityByProjectResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<GetAutoClusterUtilityByProjectResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * @param request the request parameters of GetAutoMvDetail  GetAutoMvDetailRequest
     * @return GetAutoMvDetailResponse
     */
    @Override
    public CompletableFuture<GetAutoMvDetailResponse> getAutoMvDetail(GetAutoMvDetailRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("GetAutoMvDetail").setMethod(HttpMethod.GET).setPathRegex("/api/v2/projects/{project}/autoMv/{name}/detail").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(GetAutoMvDetailResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<GetAutoMvDetailResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * @param request the request parameters of GetAutoMvUtility  GetAutoMvUtilityRequest
     * @return GetAutoMvUtilityResponse
     */
    @Override
    public CompletableFuture<GetAutoMvUtilityResponse> getAutoMvUtility(GetAutoMvUtilityRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("GetAutoMvUtility").setMethod(HttpMethod.GET).setPathRegex("/api/v2/projects/autoMv/utility").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(GetAutoMvUtilityResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<GetAutoMvUtilityResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * @param request the request parameters of GetAutoMvUtilityByProject  GetAutoMvUtilityByProjectRequest
     * @return GetAutoMvUtilityByProjectResponse
     */
    @Override
    public CompletableFuture<GetAutoMvUtilityByProjectResponse> getAutoMvUtilityByProject(GetAutoMvUtilityByProjectRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("GetAutoMvUtilityByProject").setMethod(HttpMethod.GET).setPathRegex("/api/v2/projects/{project}/autoMv/utility").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(GetAutoMvUtilityByProjectResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<GetAutoMvUtilityByProjectResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * @param request the request parameters of GetAutoMvUtilityTrend  GetAutoMvUtilityTrendRequest
     * @return GetAutoMvUtilityTrendResponse
     */
    @Override
    public CompletableFuture<GetAutoMvUtilityTrendResponse> getAutoMvUtilityTrend(GetAutoMvUtilityTrendRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("GetAutoMvUtilityTrend").setMethod(HttpMethod.GET).setPathRegex("/api/v2/projects/autoMv/trend").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(GetAutoMvUtilityTrendResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<GetAutoMvUtilityTrendResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * @param request the request parameters of GetAutoMvUtilityTrendByProject  GetAutoMvUtilityTrendByProjectRequest
     * @return GetAutoMvUtilityTrendByProjectResponse
     */
    @Override
    public CompletableFuture<GetAutoMvUtilityTrendByProjectResponse> getAutoMvUtilityTrendByProject(GetAutoMvUtilityTrendByProjectRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("GetAutoMvUtilityTrendByProject").setMethod(HttpMethod.GET).setPathRegex("/api/v2/projects/{project}/autoMv/trend").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(GetAutoMvUtilityTrendByProjectResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<GetAutoMvUtilityTrendByProjectResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * @param request the request parameters of GetComputeEffectivePlan  GetComputeEffectivePlanRequest
     * @return GetComputeEffectivePlanResponse
     */
    @Override
    public CompletableFuture<GetComputeEffectivePlanResponse> getComputeEffectivePlan(GetComputeEffectivePlanRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("GetComputeEffectivePlan").setMethod(HttpMethod.GET).setPathRegex("/api/v1/quotas/{nickname}/computeEffectivePlan/").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(GetComputeEffectivePlanResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<GetComputeEffectivePlanResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * @param request the request parameters of GetComputeQuotaPlan  GetComputeQuotaPlanRequest
     * @return GetComputeQuotaPlanResponse
     */
    @Override
    public CompletableFuture<GetComputeQuotaPlanResponse> getComputeQuotaPlan(GetComputeQuotaPlanRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("GetComputeQuotaPlan").setMethod(HttpMethod.GET).setPathRegex("/api/v1/quotas/{nickname}/computeQuotaPlan/{planName}").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(GetComputeQuotaPlanResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<GetComputeQuotaPlanResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * @param request the request parameters of GetComputeQuotaSchedule  GetComputeQuotaScheduleRequest
     * @return GetComputeQuotaScheduleResponse
     */
    @Override
    public CompletableFuture<GetComputeQuotaScheduleResponse> getComputeQuotaSchedule(GetComputeQuotaScheduleRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("GetComputeQuotaSchedule").setMethod(HttpMethod.GET).setPathRegex("/api/v1/quotas/{nickname}/computeQuotaSchedule").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(GetComputeQuotaScheduleResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<GetComputeQuotaScheduleResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * @param request the request parameters of GetConversationMessages  GetConversationMessagesRequest
     * @return GetConversationMessagesResponse
     */
    @Override
    public CompletableFuture<GetConversationMessagesResponse> getConversationMessages(GetConversationMessagesRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("GetConversationMessages").setMethod(HttpMethod.GET).setPathRegex("/api/v1/ai/conversations/{conversationId}/messages").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(GetConversationMessagesResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<GetConversationMessagesResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * @param request the request parameters of GetCrossRegionReplicationTrends  GetCrossRegionReplicationTrendsRequest
     * @return GetCrossRegionReplicationTrendsResponse
     */
    @Override
    public CompletableFuture<GetCrossRegionReplicationTrendsResponse> getCrossRegionReplicationTrends(GetCrossRegionReplicationTrendsRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("GetCrossRegionReplicationTrends").setMethod(HttpMethod.GET).setPathRegex("/api/v1/crossRegionReplications/{projectName}/repTrends").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(GetCrossRegionReplicationTrendsResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<GetCrossRegionReplicationTrendsResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * @param request the request parameters of GetDiagnosisCount  GetDiagnosisCountRequest
     * @return GetDiagnosisCountResponse
     */
    @Override
    public CompletableFuture<GetDiagnosisCountResponse> getDiagnosisCount(GetDiagnosisCountRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("GetDiagnosisCount").setMethod(HttpMethod.GET).setPathRegex("/api/v1/jobinsight/count").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(GetDiagnosisCountResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<GetDiagnosisCountResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * @param request the request parameters of GetDisasterRecovery  GetDisasterRecoveryRequest
     * @return GetDisasterRecoveryResponse
     */
    @Override
    public CompletableFuture<GetDisasterRecoveryResponse> getDisasterRecovery(GetDisasterRecoveryRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("GetDisasterRecovery").setMethod(HttpMethod.GET).setPathRegex("/api/v1/disasterRecoveries/{projectName}").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(GetDisasterRecoveryResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<GetDisasterRecoveryResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * @param request the request parameters of GetEcsQuotaUsage  GetEcsQuotaUsageRequest
     * @return GetEcsQuotaUsageResponse
     */
    @Override
    public CompletableFuture<GetEcsQuotaUsageResponse> getEcsQuotaUsage(GetEcsQuotaUsageRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("GetEcsQuotaUsage").setMethod(HttpMethod.GET).setPathRegex("/api/v1/quotas/ecs/{nickname}/usage").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(GetEcsQuotaUsageResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<GetEcsQuotaUsageResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * @param request the request parameters of GetEffectivePlan  GetEffectivePlanRequest
     * @return GetEffectivePlanResponse
     */
    @Override
    public CompletableFuture<GetEffectivePlanResponse> getEffectivePlan(GetEffectivePlanRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("GetEffectivePlan").setMethod(HttpMethod.GET).setPathRegex("/api/v1/quotas/{nickname}/effectivePlan/").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(GetEffectivePlanResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<GetEffectivePlanResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * @param request the request parameters of GetErrorMsg  GetErrorMsgRequest
     * @return GetErrorMsgResponse
     */
    @Override
    public CompletableFuture<GetErrorMsgResponse> getErrorMsg(GetErrorMsgRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("GetErrorMsg").setMethod(HttpMethod.GET).setPathRegex("/api/v1/inner/logview/project/{project}/instance/{instance}/errorMsg").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(GetErrorMsgResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<GetErrorMsgResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * @param request the request parameters of GetExistUserResourceRegion  GetExistUserResourceRegionRequest
     * @return GetExistUserResourceRegionResponse
     */
    @Override
    public CompletableFuture<GetExistUserResourceRegionResponse> getExistUserResourceRegion(GetExistUserResourceRegionRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("GetExistUserResourceRegion").setMethod(HttpMethod.GET).setPathRegex("/api/v1/userResources/regions").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(GetExistUserResourceRegionResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<GetExistUserResourceRegionResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * @param request the request parameters of GetFunctionInfo  GetFunctionInfoRequest
     * @return GetFunctionInfoResponse
     */
    @Override
    public CompletableFuture<GetFunctionInfoResponse> getFunctionInfo(GetFunctionInfoRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("GetFunctionInfo").setMethod(HttpMethod.GET).setPathRegex("/api/v1/projects/{projectName}/functions/{functionName}").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(GetFunctionInfoResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<GetFunctionInfoResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * @param request the request parameters of GetFuxiSensor  GetFuxiSensorRequest
     * @return GetFuxiSensorResponse
     */
    @Override
    public CompletableFuture<GetFuxiSensorResponse> getFuxiSensor(GetFuxiSensorRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("GetFuxiSensor").setMethod(HttpMethod.GET).setPathRegex("/api/v1/inner/logview/project/{project}/instance/{instance}/fuxisensor").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(GetFuxiSensorResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<GetFuxiSensorResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * @param request the request parameters of GetIfSupportMultiAz  GetIfSupportMultiAzRequest
     * @return GetIfSupportMultiAzResponse
     */
    @Override
    public CompletableFuture<GetIfSupportMultiAzResponse> getIfSupportMultiAz(GetIfSupportMultiAzRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("GetIfSupportMultiAz").setMethod(HttpMethod.GET).setPathRegex("/api/v1/projects/multiAz/support").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(GetIfSupportMultiAzResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<GetIfSupportMultiAzResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * @param request the request parameters of GetImage  GetImageRequest
     * @return GetImageResponse
     */
    @Override
    public CompletableFuture<GetImageResponse> getImage(GetImageRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("GetImage").setMethod(HttpMethod.GET).setPathRegex("/api/v1/images/{name}").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(GetImageResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<GetImageResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * @param request the request parameters of GetJobAnalyzeQuotaDistribution  GetJobAnalyzeQuotaDistributionRequest
     * @return GetJobAnalyzeQuotaDistributionResponse
     */
    @Override
    public CompletableFuture<GetJobAnalyzeQuotaDistributionResponse> getJobAnalyzeQuotaDistribution(GetJobAnalyzeQuotaDistributionRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("GetJobAnalyzeQuotaDistribution").setMethod(HttpMethod.GET).setPathRegex("/api/v1/jobs/analyze/quota/distribution").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(GetJobAnalyzeQuotaDistributionResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<GetJobAnalyzeQuotaDistributionResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * @param request the request parameters of GetJobAnalyzeQuotaUsage  GetJobAnalyzeQuotaUsageRequest
     * @return GetJobAnalyzeQuotaUsageResponse
     */
    @Override
    public CompletableFuture<GetJobAnalyzeQuotaUsageResponse> getJobAnalyzeQuotaUsage(GetJobAnalyzeQuotaUsageRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("GetJobAnalyzeQuotaUsage").setMethod(HttpMethod.GET).setPathRegex("/api/v1/jobs/analyze/quota/usage").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(GetJobAnalyzeQuotaUsageResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<GetJobAnalyzeQuotaUsageResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * @param request the request parameters of GetJobCount  GetJobCountRequest
     * @return GetJobCountResponse
     */
    @Override
    public CompletableFuture<GetJobCountResponse> getJobCount(GetJobCountRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("GetJobCount").setMethod(HttpMethod.GET).setPathRegex("/api/v1/jobs/count").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(GetJobCountResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<GetJobCountResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * @param request the request parameters of GetJobInfo  GetJobInfoRequest
     * @return GetJobInfoResponse
     */
    @Override
    public CompletableFuture<GetJobInfoResponse> getJobInfo(GetJobInfoRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("GetJobInfo").setMethod(HttpMethod.GET).setPathRegex("/api/v1/jobs/{instanceId}/info").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(GetJobInfoResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<GetJobInfoResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * @param request the request parameters of GetJobLogView  GetJobLogViewRequest
     * @return GetJobLogViewResponse
     */
    @Override
    public CompletableFuture<GetJobLogViewResponse> getJobLogView(GetJobLogViewRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("GetJobLogView").setMethod(HttpMethod.GET).setPathRegex("/api/v1/jobs/{instanceId}/logView").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(GetJobLogViewResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<GetJobLogViewResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * @param request the request parameters of GetJobResourceUsage  GetJobResourceUsageRequest
     * @return GetJobResourceUsageResponse
     */
    @Override
    public CompletableFuture<GetJobResourceUsageResponse> getJobResourceUsage(GetJobResourceUsageRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("GetJobResourceUsage").setMethod(HttpMethod.GET).setPathRegex("/api/v1/jobs/resourceUsage").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(GetJobResourceUsageResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<GetJobResourceUsageResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * @param request the request parameters of GetJobSummaryByPreCompute  GetJobSummaryByPreComputeRequest
     * @return GetJobSummaryByPreComputeResponse
     */
    @Override
    public CompletableFuture<GetJobSummaryByPreComputeResponse> getJobSummaryByPreCompute(GetJobSummaryByPreComputeRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("GetJobSummaryByPreCompute").setMethod(HttpMethod.POST).setPathRegex("/api/v1/jobs/summarizeByPreCompute").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(GetJobSummaryByPreComputeResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<GetJobSummaryByPreComputeResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Before you call this operation, make sure that you fully understand the billing methods and pricing of exclusive resource groups and elastic reserved compute resources for data transfer &lt;props=&quot;china&quot;&gt;<a href="https://www.alibabacloud.com/help/en/maxcompute/product-overview/data-transfer-fees-hourly-billing">billing methods and pricing</a>
     * &lt;props=&quot;intl&quot;&gt;<a href="https://www.alibabacloud.com/help/maxcompute/product-overview/data-transfer-fees-hourly-billing">billing methods and pricing</a>.</p>
     * 
     * @param request the request parameters of GetLivyServer  GetLivyServerRequest
     * @return GetLivyServerResponse
     */
    @Override
    public CompletableFuture<GetLivyServerResponse> getLivyServer(GetLivyServerRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("GetLivyServer").setMethod(HttpMethod.GET).setPathRegex("/api/v1/livyserver/{livyServerName}").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(GetLivyServerResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<GetLivyServerResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Generates an offline Logview file for a specified MaxCompute instance and returns a presigned Object Storage Service (OSS) download URL.</p>
     * <h2>Procedure</h2>
     * <ol>
     * <li>Specify the project name by using the project path parameter, and specify the instance ID in the project by using the instance parameter.</li>
     * <li>Set useVpcEndpoint based on the download environment. If this parameter is not specified or is set to false, the default OSS endpoint is used. If it is set to true, the OSS VPC endpoint configured on the server is used. The download client must have network access to the selected endpoint.</li>
     * <li>Obtain the URL from the data field in the success response, and download the file within the validity period of the URL. The URL expires 10 minutes after it is generated. If the URL expires, call this operation again to obtain a new URL.</li>
     * </ol>
     * <h2>File and usage instructions</h2>
     * <ul>
     * <li>The downloaded file is named logview_detail_{project}_{instance}.txt, and the file content is offline Logview data in UTF-8 encoded JSON format. The specific data varies based on the instance task type and available information, and is not guaranteed to include execution results.</li>
     * <li>Each call rebuilds and uploads the offline Logview data. The same file object path is used for the same project and instance, and a subsequent upload overwrites the previous content.</li>
     * <li>This operation returns a download URL upon success and does not directly return a file stream. A success response identifies the request by using requestId and returns the download URL in data. httpCode, errorCode, and errorMsg are common response fields. These fields are not assigned values when this operation is successfully processed, but they are not guaranteed to be omitted from the response.</li>
     * <li>If useVpcEndpoint is set to true and the server does not have an OSS VPC endpoint configured, URL generation fails and does not automatically fall back to the default endpoint.</li>
     * <li>The sample URL in data is masked and is used only to illustrate the format. It cannot be used for actual downloads.</li>
     * </ul>
     * 
     * @param request the request parameters of GetLogviewDownloadUrl  GetLogviewDownloadUrlRequest
     * @return GetLogviewDownloadUrlResponse
     */
    @Override
    public CompletableFuture<GetLogviewDownloadUrlResponse> getLogviewDownloadUrl(GetLogviewDownloadUrlRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("GetLogviewDownloadUrl").setMethod(HttpMethod.GET).setPathRegex("/api/v1/logview/project/{project}/instance/{instance}/downloadUrl").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(GetLogviewDownloadUrlResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<GetLogviewDownloadUrlResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * @param request the request parameters of GetLogviewTableDownloadUrl  GetLogviewTableDownloadUrlRequest
     * @return GetLogviewTableDownloadUrlResponse
     */
    @Override
    public CompletableFuture<GetLogviewTableDownloadUrlResponse> getLogviewTableDownloadUrl(GetLogviewTableDownloadUrlRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("GetLogviewTableDownloadUrl").setMethod(HttpMethod.GET).setPathRegex("/api/v1/logview/project/{project}/instance/{instance}/logviewTable/downloadUrl").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(GetLogviewTableDownloadUrlResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<GetLogviewTableDownloadUrlResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * @param request the request parameters of GetMaterializedView  GetMaterializedViewRequest
     * @return GetMaterializedViewResponse
     */
    @Override
    public CompletableFuture<GetMaterializedViewResponse> getMaterializedView(GetMaterializedViewRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("GetMaterializedView").setMethod(HttpMethod.GET).setPathRegex("/api/v2/projects/{projectName}/materializedViews/{name}").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(GetMaterializedViewResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<GetMaterializedViewResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * @param request the request parameters of GetMaterializedViewsUtility  GetMaterializedViewsUtilityRequest
     * @return GetMaterializedViewsUtilityResponse
     */
    @Override
    public CompletableFuture<GetMaterializedViewsUtilityResponse> getMaterializedViewsUtility(GetMaterializedViewsUtilityRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("GetMaterializedViewsUtility").setMethod(HttpMethod.GET).setPathRegex("/api/v2/projects/materializedViewsUtility").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(GetMaterializedViewsUtilityResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<GetMaterializedViewsUtilityResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * @param request the request parameters of GetMaterializedViewsUtilityByProject  GetMaterializedViewsUtilityByProjectRequest
     * @return GetMaterializedViewsUtilityByProjectResponse
     */
    @Override
    public CompletableFuture<GetMaterializedViewsUtilityByProjectResponse> getMaterializedViewsUtilityByProject(GetMaterializedViewsUtilityByProjectRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("GetMaterializedViewsUtilityByProject").setMethod(HttpMethod.GET).setPathRegex("/api/v2/projects/{projectName}/materializedViewsUtility").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(GetMaterializedViewsUtilityByProjectResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<GetMaterializedViewsUtilityByProjectResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * @param request the request parameters of GetMatrixByParserTypeAndId  GetMatrixByParserTypeAndIdRequest
     * @return GetMatrixByParserTypeAndIdResponse
     */
    @Override
    public CompletableFuture<GetMatrixByParserTypeAndIdResponse> getMatrixByParserTypeAndId(GetMatrixByParserTypeAndIdRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("GetMatrixByParserTypeAndId").setMethod(HttpMethod.GET).setPathRegex("/api/v1/inner/logview/project/{project}/instance/{instance}/type/{parserType}/matrix/{matrixItem}").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(GetMatrixByParserTypeAndIdResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<GetMatrixByParserTypeAndIdResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * @param request the request parameters of GetMetric  GetMetricRequest
     * @return GetMetricResponse
     */
    @Override
    public CompletableFuture<GetMetricResponse> getMetric(GetMetricRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("GetMetric").setMethod(HttpMethod.GET).setPathRegex("/api/v1/observations/metric/{category}/{metric}").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(GetMetricResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<GetMetricResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * @param request the request parameters of GetMmsAsyncTask  GetMmsAsyncTaskRequest
     * @return GetMmsAsyncTaskResponse
     */
    @Override
    public CompletableFuture<GetMmsAsyncTaskResponse> getMmsAsyncTask(GetMmsAsyncTaskRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("GetMmsAsyncTask").setMethod(HttpMethod.GET).setPathRegex("/api/v1/mms/datasources/{sourceId}/asyncTasks/{asyncTaskId}").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(GetMmsAsyncTaskResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<GetMmsAsyncTaskResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * @param request the request parameters of GetMmsDataSource  GetMmsDataSourceRequest
     * @return GetMmsDataSourceResponse
     */
    @Override
    public CompletableFuture<GetMmsDataSourceResponse> getMmsDataSource(GetMmsDataSourceRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("GetMmsDataSource").setMethod(HttpMethod.GET).setPathRegex("/api/v1/mms/datasources/{sourceId}").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(GetMmsDataSourceResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<GetMmsDataSourceResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * @param request the request parameters of GetMmsDb  GetMmsDbRequest
     * @return GetMmsDbResponse
     */
    @Override
    public CompletableFuture<GetMmsDbResponse> getMmsDb(GetMmsDbRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("GetMmsDb").setMethod(HttpMethod.GET).setPathRegex("/api/v1/mms/datasources/{sourceId}/dbs/{dbId}").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(GetMmsDbResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<GetMmsDbResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * @param request the request parameters of GetMmsFetchMetadataJob  GetMmsFetchMetadataJobRequest
     * @return GetMmsFetchMetadataJobResponse
     */
    @Override
    public CompletableFuture<GetMmsFetchMetadataJobResponse> getMmsFetchMetadataJob(GetMmsFetchMetadataJobRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("GetMmsFetchMetadataJob").setMethod(HttpMethod.GET).setPathRegex("/api/v1/mms/datasources/{sourceId}/scans/{scanId}").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(GetMmsFetchMetadataJobResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<GetMmsFetchMetadataJobResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <h2>Error codes and troubleshooting</h2>
     * <h3><code>OBJECT_NOT_EXIST</code> (HTTP 404)</h3>
     * <p><strong>Cause</strong> The requested migration job is not found under the specified data source, or the job is not visible to the current caller.
     * <strong>Solution</strong> Verify the sourceId, and then call ListMmsJobs to query the visible jobs under the data source. Correct the jobId based on the job ID in the Message and retry.</p>
     * 
     * @param request the request parameters of GetMmsJob  GetMmsJobRequest
     * @return GetMmsJobResponse
     */
    @Override
    public CompletableFuture<GetMmsJobResponse> getMmsJob(GetMmsJobRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("GetMmsJob").setMethod(HttpMethod.GET).setPathRegex("/api/v1/mms/datasources/{sourceId}/jobs/{jobId}").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(GetMmsJobResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<GetMmsJobResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * @param request the request parameters of GetMmsNetworkBandwidth  GetMmsNetworkBandwidthRequest
     * @return GetMmsNetworkBandwidthResponse
     */
    @Override
    public CompletableFuture<GetMmsNetworkBandwidthResponse> getMmsNetworkBandwidth(GetMmsNetworkBandwidthRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("GetMmsNetworkBandwidth").setMethod(HttpMethod.GET).setPathRegex("/api/v1/mms/observation/networkBandwidth").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(GetMmsNetworkBandwidthResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<GetMmsNetworkBandwidthResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <h2>Error codes and troubleshooting</h2>
     * <h3><code>OBJECT_NOT_EXIST</code> (HTTP 404)</h3>
     * <p><strong>Cause</strong> The requested partition is not found under the specified data source, or the partition is invisible to the current caller.
     * <strong>Solution</strong> Verify the <code>sourceId</code> and <code>partitionId</code> values. Call <code>ListMmsPartitions</code> under the corresponding table to query visible partitions, and confirm the partition ID before querying.</p>
     * 
     * @param request the request parameters of GetMmsPartition  GetMmsPartitionRequest
     * @return GetMmsPartitionResponse
     */
    @Override
    public CompletableFuture<GetMmsPartitionResponse> getMmsPartition(GetMmsPartitionRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("GetMmsPartition").setMethod(HttpMethod.GET).setPathRegex("/api/v1/mms/datasources/{sourceId}/partitions/{partitionId}").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(GetMmsPartitionResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<GetMmsPartitionResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * @param request the request parameters of GetMmsTable  GetMmsTableRequest
     * @return GetMmsTableResponse
     */
    @Override
    public CompletableFuture<GetMmsTableResponse> getMmsTable(GetMmsTableRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("GetMmsTable").setMethod(HttpMethod.GET).setPathRegex("/api/v1/mms/datasources/{sourceId}/tables/{tableId}").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(GetMmsTableResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<GetMmsTableResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * @param request the request parameters of GetMmsTask  GetMmsTaskRequest
     * @return GetMmsTaskResponse
     */
    @Override
    public CompletableFuture<GetMmsTaskResponse> getMmsTask(GetMmsTaskRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("GetMmsTask").setMethod(HttpMethod.GET).setPathRegex("/api/v1/mms/datasources/{sourceId}/tasks/{taskId}").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(GetMmsTaskResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<GetMmsTaskResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Before calling this operation, make sure that you fully understand the &lt;props=&quot;china&quot;&gt;<a href="https://www.alibabacloud.com/help/en/maxcompute/product-overview/data-transfer-fees-hourly-billing">billing methods and pricing</a>
     * &lt;props=&quot;intl&quot;&gt;<a href="https://www.alibabacloud.com/help/maxcompute/product-overview/data-transfer-fees-hourly-billing">billing methods and pricing</a> of exclusive resource groups and elastic reserved compute resources for Data Transmission Service.</p>
     * <h2>Error codes and troubleshooting.</h2>
     * <h3><code>OBJECT_NOT_EXIST</code> (HTTP 404)</h3>
     * <p><strong>Cause</strong> The specified data source or scheduled task cannot be found in the current call scope.
     * <strong>Solution</strong> First, check Message to determine whether the missing item is a data source or a scheduled task. Use ListMmsDataSources to verify sourceId, and then use ListMmsTimers to verify timerId under the data source.</p>
     * 
     * @param request the request parameters of GetMmsTimer  GetMmsTimerRequest
     * @return GetMmsTimerResponse
     */
    @Override
    public CompletableFuture<GetMmsTimerResponse> getMmsTimer(GetMmsTimerRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("GetMmsTimer").setMethod(HttpMethod.GET).setPathRegex("/api/v1/mms/datasources/{sourceId}/timers/{timerId}").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(GetMmsTimerResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<GetMmsTimerResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * @param request the request parameters of GetMvRecommendation  GetMvRecommendationRequest
     * @return GetMvRecommendationResponse
     */
    @Override
    public CompletableFuture<GetMvRecommendationResponse> getMvRecommendation(GetMvRecommendationRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("GetMvRecommendation").setMethod(HttpMethod.GET).setPathRegex("/api/v2/mvRecommendations/{id}/projects").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(GetMvRecommendationResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<GetMvRecommendationResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * @param request the request parameters of GetMvRecommendationsUtility  GetMvRecommendationsUtilityRequest
     * @return GetMvRecommendationsUtilityResponse
     */
    @Override
    public CompletableFuture<GetMvRecommendationsUtilityResponse> getMvRecommendationsUtility(GetMvRecommendationsUtilityRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("GetMvRecommendationsUtility").setMethod(HttpMethod.GET).setPathRegex("/api/v2/projects/mvRecommendationsUtility").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(GetMvRecommendationsUtilityResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<GetMvRecommendationsUtilityResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * @param request the request parameters of GetMvRecommendationsUtilityByProject  GetMvRecommendationsUtilityByProjectRequest
     * @return GetMvRecommendationsUtilityByProjectResponse
     */
    @Override
    public CompletableFuture<GetMvRecommendationsUtilityByProjectResponse> getMvRecommendationsUtilityByProject(GetMvRecommendationsUtilityByProjectRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("GetMvRecommendationsUtilityByProject").setMethod(HttpMethod.GET).setPathRegex("/api/v2/projects/{projectName}/mvRecommendationsUtility").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(GetMvRecommendationsUtilityByProjectResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<GetMvRecommendationsUtilityByProjectResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * @param request the request parameters of GetNetworkLink  GetNetworkLinkRequest
     * @return GetNetworkLinkResponse
     */
    @Override
    public CompletableFuture<GetNetworkLinkResponse> getNetworkLink(GetNetworkLinkRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("GetNetworkLink").setMethod(HttpMethod.GET).setPathRegex("/api/v1/tenants/networklinks/{networkLinkName}").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(GetNetworkLinkResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<GetNetworkLinkResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * @param request the request parameters of GetOperationHistory  GetOperationHistoryRequest
     * @return GetOperationHistoryResponse
     */
    @Override
    public CompletableFuture<GetOperationHistoryResponse> getOperationHistory(GetOperationHistoryRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("GetOperationHistory").setMethod(HttpMethod.GET).setPathRegex("/api/v1/inner/logview/project/{project}/instance/{instance}/operationHistory").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(GetOperationHistoryResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<GetOperationHistoryResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * @param request the request parameters of GetPackage  GetPackageRequest
     * @return GetPackageResponse
     */
    @Override
    public CompletableFuture<GetPackageResponse> getPackage(GetPackageRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("GetPackage").setMethod(HttpMethod.GET).setPathRegex("/api/v1/projects/{projectName}/packages/{packageName}").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(GetPackageResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<GetPackageResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * @param request the request parameters of GetPeriodicTask  GetPeriodicTaskRequest
     * @return GetPeriodicTaskResponse
     */
    @Override
    public CompletableFuture<GetPeriodicTaskResponse> getPeriodicTask(GetPeriodicTaskRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("GetPeriodicTask").setMethod(HttpMethod.GET).setPathRegex("/api/v1/projects/{project}/periodicTasks/{name}").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(GetPeriodicTaskResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<GetPeriodicTaskResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * @param request the request parameters of GetProgress  GetProgressRequest
     * @return GetProgressResponse
     */
    @Override
    public CompletableFuture<GetProgressResponse> getProgress(GetProgressRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("GetProgress").setMethod(HttpMethod.GET).setPathRegex("/api/v1/mms/observation/progress").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(GetProgressResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<GetProgressResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * @param request the request parameters of GetProject  GetProjectRequest
     * @return GetProjectResponse
     */
    @Override
    public CompletableFuture<GetProjectResponse> getProject(GetProjectRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("GetProject").setMethod(HttpMethod.GET).setPathRegex("/api/v1/projects/{projectName}").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(GetProjectResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<GetProjectResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * @param request the request parameters of GetQuota  GetQuotaRequest
     * @return GetQuotaResponse
     */
    @Override
    public CompletableFuture<GetQuotaResponse> getQuota(GetQuotaRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("GetQuota").setMethod(HttpMethod.GET).setPathRegex("/api/v1/quotas/{nickname}").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(GetQuotaResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<GetQuotaResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * @param request the request parameters of GetQuotaPlan  GetQuotaPlanRequest
     * @return GetQuotaPlanResponse
     */
    @Override
    public CompletableFuture<GetQuotaPlanResponse> getQuotaPlan(GetQuotaPlanRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("GetQuotaPlan").setMethod(HttpMethod.GET).setPathRegex("/api/v1/quotas/{nickname}/plans/{planName}").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(GetQuotaPlanResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<GetQuotaPlanResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * @param request the request parameters of GetQuotaRoutingRule  GetQuotaRoutingRuleRequest
     * @return GetQuotaRoutingRuleResponse
     */
    @Override
    public CompletableFuture<GetQuotaRoutingRuleResponse> getQuotaRoutingRule(GetQuotaRoutingRuleRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("GetQuotaRoutingRule").setMethod(HttpMethod.GET).setPathRegex("/api/v1/quotaRoutingRules/{ruleName}").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(GetQuotaRoutingRuleResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<GetQuotaRoutingRuleResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * @param request the request parameters of GetQuotaSchedule  GetQuotaScheduleRequest
     * @return GetQuotaScheduleResponse
     */
    @Override
    public CompletableFuture<GetQuotaScheduleResponse> getQuotaSchedule(GetQuotaScheduleRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("GetQuotaSchedule").setMethod(HttpMethod.GET).setPathRegex("/api/v1/quotas/{nickname}/schedule").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(GetQuotaScheduleResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<GetQuotaScheduleResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * @param request the request parameters of GetQuotaUsage  GetQuotaUsageRequest
     * @return GetQuotaUsageResponse
     */
    @Override
    public CompletableFuture<GetQuotaUsageResponse> getQuotaUsage(GetQuotaUsageRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("GetQuotaUsage").setMethod(HttpMethod.GET).setPathRegex("/api/v1/quotas/{nickname}/usage").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(GetQuotaUsageResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<GetQuotaUsageResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * @param request the request parameters of GetResourceInfo  GetResourceInfoRequest
     * @return GetResourceInfoResponse
     */
    @Override
    public CompletableFuture<GetResourceInfoResponse> getResourceInfo(GetResourceInfoRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("GetResourceInfo").setMethod(HttpMethod.GET).setPathRegex("/api/v1/projects/{projectName}/resources/{resourceName}").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(GetResourceInfoResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<GetResourceInfoResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * @param request the request parameters of GetRoleAcl  GetRoleAclRequest
     * @return GetRoleAclResponse
     */
    @Override
    public CompletableFuture<GetRoleAclResponse> getRoleAcl(GetRoleAclRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("GetRoleAcl").setMethod(HttpMethod.GET).setPathRegex("/api/v1/projects/{projectName}/roles/{roleName}/roleAcl").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(GetRoleAclResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<GetRoleAclResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * @param request the request parameters of GetRoleAclOnObject  GetRoleAclOnObjectRequest
     * @return GetRoleAclOnObjectResponse
     */
    @Override
    public CompletableFuture<GetRoleAclOnObjectResponse> getRoleAclOnObject(GetRoleAclOnObjectRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("GetRoleAclOnObject").setMethod(HttpMethod.GET).setPathRegex("/api/v1/projects/{projectName}/roles/{roleName}/acl").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(GetRoleAclOnObjectResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<GetRoleAclOnObjectResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * @param request the request parameters of GetRolePolicy  GetRolePolicyRequest
     * @return GetRolePolicyResponse
     */
    @Override
    public CompletableFuture<GetRolePolicyResponse> getRolePolicy(GetRolePolicyRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("GetRolePolicy").setMethod(HttpMethod.GET).setPathRegex("/api/v1/projects/{projectName}/roles/{roleName}/policy").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(GetRolePolicyResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<GetRolePolicyResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * @param request the request parameters of GetRunningJobs  GetRunningJobsRequest
     * @return GetRunningJobsResponse
     */
    @Override
    public CompletableFuture<GetRunningJobsResponse> getRunningJobs(GetRunningJobsRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("GetRunningJobs").setMethod(HttpMethod.GET).setPathRegex("/api/v1/jobs/runningJobs").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(GetRunningJobsResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<GetRunningJobsResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * @param request the request parameters of GetSQLJobDiagnosis  GetSQLJobDiagnosisRequest
     * @return GetSQLJobDiagnosisResponse
     */
    @Override
    public CompletableFuture<GetSQLJobDiagnosisResponse> getSQLJobDiagnosis(GetSQLJobDiagnosisRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("GetSQLJobDiagnosis").setMethod(HttpMethod.GET).setPathRegex("/api/v1/jobinsight/sql").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(GetSQLJobDiagnosisResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<GetSQLJobDiagnosisResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Make sure that you fully understand the &lt;props=&quot;china&quot;&gt;<a href="https://www.alibabacloud.com/help/en/maxcompute/product-overview/data-transfer-fees-hourly-billing">billing methods and pricing</a>
     * &lt;props=&quot;intl&quot;&gt;<a href="https://www.alibabacloud.com/help/maxcompute/product-overview/data-transfer-fees-hourly-billing">billing methods and pricing</a> of exclusive resource groups and elastic reserved compute resources for Data Transmission Service before you call this API operation.</p>
     * 
     * @param request the request parameters of GetSparkSession  GetSparkSessionRequest
     * @return GetSparkSessionResponse
     */
    @Override
    public CompletableFuture<GetSparkSessionResponse> getSparkSession(GetSparkSessionRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("GetSparkSession").setMethod(HttpMethod.GET).setPathRegex("/api/v1/livyserver/sparksessions/{ticketId}").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(GetSparkSessionResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<GetSparkSessionResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * @param request the request parameters of GetSpeed  GetSpeedRequest
     * @return GetSpeedResponse
     */
    @Override
    public CompletableFuture<GetSpeedResponse> getSpeed(GetSpeedRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("GetSpeed").setMethod(HttpMethod.GET).setPathRegex("/api/v1/mms/observation/speed").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(GetSpeedResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<GetSpeedResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * @param request the request parameters of GetStorageAmountSummary  GetStorageAmountSummaryRequest
     * @return GetStorageAmountSummaryResponse
     */
    @Override
    public CompletableFuture<GetStorageAmountSummaryResponse> getStorageAmountSummary(GetStorageAmountSummaryRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("GetStorageAmountSummary").setMethod(HttpMethod.GET).setPathRegex("/api/v1/observations/analysis/storage/amount").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(GetStorageAmountSummaryResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<GetStorageAmountSummaryResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * @param request the request parameters of GetStorageSizeSummary  GetStorageSizeSummaryRequest
     * @return GetStorageSizeSummaryResponse
     */
    @Override
    public CompletableFuture<GetStorageSizeSummaryResponse> getStorageSizeSummary(GetStorageSizeSummaryRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("GetStorageSizeSummary").setMethod(HttpMethod.GET).setPathRegex("/api/v1/observations/analysis/storage/size").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(GetStorageSizeSummaryResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<GetStorageSizeSummaryResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * @param request the request parameters of GetStorageSuggestion  GetStorageSuggestionRequest
     * @return GetStorageSuggestionResponse
     */
    @Override
    public CompletableFuture<GetStorageSuggestionResponse> getStorageSuggestion(GetStorageSuggestionRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("GetStorageSuggestion").setMethod(HttpMethod.GET).setPathRegex("/api/v1/observations/analysis/storage/cost/info").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(GetStorageSuggestionResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<GetStorageSuggestionResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * @param request the request parameters of GetStorageSuggestionByProject  GetStorageSuggestionByProjectRequest
     * @return GetStorageSuggestionByProjectResponse
     */
    @Override
    public CompletableFuture<GetStorageSuggestionByProjectResponse> getStorageSuggestionByProject(GetStorageSuggestionByProjectRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("GetStorageSuggestionByProject").setMethod(HttpMethod.GET).setPathRegex("/api/v1/observations/analysis/storage/cost/{project}/info").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(GetStorageSuggestionByProjectResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<GetStorageSuggestionByProjectResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * @param request the request parameters of GetStorageSuggestionDownloadUrl  GetStorageSuggestionDownloadUrlRequest
     * @return GetStorageSuggestionDownloadUrlResponse
     */
    @Override
    public CompletableFuture<GetStorageSuggestionDownloadUrlResponse> getStorageSuggestionDownloadUrl(GetStorageSuggestionDownloadUrlRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("GetStorageSuggestionDownloadUrl").setMethod(HttpMethod.GET).setPathRegex("/api/v1/observations/analysis/storage/cost/{project}/downloadUrl").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(GetStorageSuggestionDownloadUrlResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<GetStorageSuggestionDownloadUrlResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * @param request the request parameters of GetStorageSuggestionEstimateInfo  GetStorageSuggestionEstimateInfoRequest
     * @return GetStorageSuggestionEstimateInfoResponse
     */
    @Override
    public CompletableFuture<GetStorageSuggestionEstimateInfoResponse> getStorageSuggestionEstimateInfo(GetStorageSuggestionEstimateInfoRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("GetStorageSuggestionEstimateInfo").setMethod(HttpMethod.GET).setPathRegex("/api/v1/observations/analysis/storage/cost/{project}/estimateInfo").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(GetStorageSuggestionEstimateInfoResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<GetStorageSuggestionEstimateInfoResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * @param request the request parameters of GetStorageSuggestionEstimateSummary  GetStorageSuggestionEstimateSummaryRequest
     * @return GetStorageSuggestionEstimateSummaryResponse
     */
    @Override
    public CompletableFuture<GetStorageSuggestionEstimateSummaryResponse> getStorageSuggestionEstimateSummary(GetStorageSuggestionEstimateSummaryRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("GetStorageSuggestionEstimateSummary").setMethod(HttpMethod.GET).setPathRegex("/api/v1/observations/analysis/storage/cost/{project}/estimateSummary").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(GetStorageSuggestionEstimateSummaryResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<GetStorageSuggestionEstimateSummaryResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * @param request the request parameters of GetStorageSuggestionSummary  GetStorageSuggestionSummaryRequest
     * @return GetStorageSuggestionSummaryResponse
     */
    @Override
    public CompletableFuture<GetStorageSuggestionSummaryResponse> getStorageSuggestionSummary(GetStorageSuggestionSummaryRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("GetStorageSuggestionSummary").setMethod(HttpMethod.GET).setPathRegex("/api/v1/observations/analysis/storage/cost/summary").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(GetStorageSuggestionSummaryResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<GetStorageSuggestionSummaryResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * @param request the request parameters of GetStorageSuggestionSummaryByProject  GetStorageSuggestionSummaryByProjectRequest
     * @return GetStorageSuggestionSummaryByProjectResponse
     */
    @Override
    public CompletableFuture<GetStorageSuggestionSummaryByProjectResponse> getStorageSuggestionSummaryByProject(GetStorageSuggestionSummaryByProjectRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("GetStorageSuggestionSummaryByProject").setMethod(HttpMethod.GET).setPathRegex("/api/v1/observations/analysis/storage/cost/{project}/summary").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(GetStorageSuggestionSummaryByProjectResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<GetStorageSuggestionSummaryByProjectResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * @param request the request parameters of GetStorageSummaryCompared  GetStorageSummaryComparedRequest
     * @return GetStorageSummaryComparedResponse
     */
    @Override
    public CompletableFuture<GetStorageSummaryComparedResponse> getStorageSummaryCompared(GetStorageSummaryComparedRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("GetStorageSummaryCompared").setMethod(HttpMethod.GET).setPathRegex("/api/v1/observations/analysis/storage/{type}/compared").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(GetStorageSummaryComparedResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<GetStorageSummaryComparedResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * @param request the request parameters of GetSubStatusHistory  GetSubStatusHistoryRequest
     * @return GetSubStatusHistoryResponse
     */
    @Override
    public CompletableFuture<GetSubStatusHistoryResponse> getSubStatusHistory(GetSubStatusHistoryRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("GetSubStatusHistory").setMethod(HttpMethod.GET).setPathRegex("/api/v1/inner/logview/project/{project}/instance/{instance}/subStatusHistory").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(GetSubStatusHistoryResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<GetSubStatusHistoryResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * @param request the request parameters of GetTableInfo  GetTableInfoRequest
     * @return GetTableInfoResponse
     */
    @Override
    public CompletableFuture<GetTableInfoResponse> getTableInfo(GetTableInfoRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("GetTableInfo").setMethod(HttpMethod.GET).setPathRegex("/api/v1/projects/{projectName}/tables/{tableName}").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(GetTableInfoResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<GetTableInfoResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * @param request the request parameters of GetTaskType  GetTaskTypeRequest
     * @return GetTaskTypeResponse
     */
    @Override
    public CompletableFuture<GetTaskTypeResponse> getTaskType(GetTaskTypeRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("GetTaskType").setMethod(HttpMethod.GET).setPathRegex("/api/v1/inner/logview/project/{project}/instance/{instance}/taskType").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(GetTaskTypeResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<GetTaskTypeResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * @param request the request parameters of GetTenant  GetTenantRequest
     * @return GetTenantResponse
     */
    @Override
    public CompletableFuture<GetTenantResponse> getTenant(GetTenantRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("GetTenant").setMethod(HttpMethod.GET).setPathRegex("/api/v1/tenants").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(GetTenantResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<GetTenantResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * @param request the request parameters of GetTenantRolePolicy  GetTenantRolePolicyRequest
     * @return GetTenantRolePolicyResponse
     */
    @Override
    public CompletableFuture<GetTenantRolePolicyResponse> getTenantRolePolicy(GetTenantRolePolicyRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("GetTenantRolePolicy").setMethod(HttpMethod.GET).setPathRegex("/api/v1/tenants/roles/{roleName}/policy").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(GetTenantRolePolicyResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<GetTenantRolePolicyResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * @param request the request parameters of GetTenantSetting  GetTenantSettingRequest
     * @return GetTenantSettingResponse
     */
    @Override
    public CompletableFuture<GetTenantSettingResponse> getTenantSetting(GetTenantSettingRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("GetTenantSetting").setMethod(HttpMethod.GET).setPathRegex("/api/v1/tenants/settings").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(GetTenantSettingResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<GetTenantSettingResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * @param request the request parameters of GetTenantUser  GetTenantUserRequest
     * @return GetTenantUserResponse
     */
    @Override
    public CompletableFuture<GetTenantUserResponse> getTenantUser(GetTenantUserRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("GetTenantUser").setMethod(HttpMethod.GET).setPathRegex("/api/v1/tenants/user").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(GetTenantUserResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<GetTenantUserResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * @param request the request parameters of GetTrustedProjects  GetTrustedProjectsRequest
     * @return GetTrustedProjectsResponse
     */
    @Override
    public CompletableFuture<GetTrustedProjectsResponse> getTrustedProjects(GetTrustedProjectsRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("GetTrustedProjects").setMethod(HttpMethod.GET).setPathRegex("/api/v1/projects/{projectName}/trustedProjects").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(GetTrustedProjectsResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<GetTrustedProjectsResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * @param request the request parameters of GetUserInfoByProject  GetUserInfoByProjectRequest
     * @return GetUserInfoByProjectResponse
     */
    @Override
    public CompletableFuture<GetUserInfoByProjectResponse> getUserInfoByProject(GetUserInfoByProjectRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("GetUserInfoByProject").setMethod(HttpMethod.GET).setPathRegex("/api/v1/projects/{projectName}/usersInfo/{userId}").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(GetUserInfoByProjectResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<GetUserInfoByProjectResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <h2>Error codes and troubleshooting</h2>
     * <h3><code>ILLEGAL_ARGUMENT</code> (HTTP 400)</h3>
     * <p><strong>Cause</strong>: The <code>instanceId</code> in the request did not pass the MaxQA job validation.
     * <strong>Solution</strong>: If you receive <code>invalid MaxQA job</code>, use <code>ListJobInfos</code> to verify the <code>instanceId</code> and job status. Confirm that the job to be stopped is the target job and is still running before you retry.</p>
     * 
     * @param request the request parameters of KillJobs  KillJobsRequest
     * @return KillJobsResponse
     */
    @Override
    public CompletableFuture<KillJobsResponse> killJobs(KillJobsRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("KillJobs").setMethod(HttpMethod.POST).setPathRegex("/api/v1/jobs/kill").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(KillJobsResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<KillJobsResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * @param request the request parameters of ListAllTenantRoles  ListAllTenantRolesRequest
     * @return ListAllTenantRolesResponse
     */
    @Override
    public CompletableFuture<ListAllTenantRolesResponse> listAllTenantRoles(ListAllTenantRolesRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("ListAllTenantRoles").setMethod(HttpMethod.GET).setPathRegex("/api/v1/tenants/roles").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(ListAllTenantRolesResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<ListAllTenantRolesResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * @param request the request parameters of ListArtifacts  ListArtifactsRequest
     * @return ListArtifactsResponse
     */
    @Override
    public CompletableFuture<ListArtifactsResponse> listArtifacts(ListArtifactsRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("ListArtifacts").setMethod(HttpMethod.GET).setPathRegex("/api/v1/ai/artifacts").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(ListArtifactsResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<ListArtifactsResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * @param request the request parameters of ListAutoClusterInfo  ListAutoClusterInfoRequest
     * @return ListAutoClusterInfoResponse
     */
    @Override
    public CompletableFuture<ListAutoClusterInfoResponse> listAutoClusterInfo(ListAutoClusterInfoRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("ListAutoClusterInfo").setMethod(HttpMethod.GET).setPathRegex("/api/v1/projects/autoCluster/info").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(ListAutoClusterInfoResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<ListAutoClusterInfoResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * @param request the request parameters of ListAutoClusterInfoByProject  ListAutoClusterInfoByProjectRequest
     * @return ListAutoClusterInfoByProjectResponse
     */
    @Override
    public CompletableFuture<ListAutoClusterInfoByProjectResponse> listAutoClusterInfoByProject(ListAutoClusterInfoByProjectRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("ListAutoClusterInfoByProject").setMethod(HttpMethod.GET).setPathRegex("/api/v1/projects/{project}/autoCluster/info").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(ListAutoClusterInfoByProjectResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<ListAutoClusterInfoByProjectResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * @param request the request parameters of ListAutoClusterJobInfo  ListAutoClusterJobInfoRequest
     * @return ListAutoClusterJobInfoResponse
     */
    @Override
    public CompletableFuture<ListAutoClusterJobInfoResponse> listAutoClusterJobInfo(ListAutoClusterJobInfoRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("ListAutoClusterJobInfo").setMethod(HttpMethod.GET).setPathRegex("/api/v1/projects/{project}/tables/{table}/autoCluster/jobInfo").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(ListAutoClusterJobInfoResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<ListAutoClusterJobInfoResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * @param request the request parameters of ListAutoClusterSuggestion  ListAutoClusterSuggestionRequest
     * @return ListAutoClusterSuggestionResponse
     */
    @Override
    public CompletableFuture<ListAutoClusterSuggestionResponse> listAutoClusterSuggestion(ListAutoClusterSuggestionRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("ListAutoClusterSuggestion").setMethod(HttpMethod.GET).setPathRegex("/api/v1/projects/autoCluster/suggestion").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(ListAutoClusterSuggestionResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<ListAutoClusterSuggestionResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * @param request the request parameters of ListAutoClusterSuggestionByProject  ListAutoClusterSuggestionByProjectRequest
     * @return ListAutoClusterSuggestionByProjectResponse
     */
    @Override
    public CompletableFuture<ListAutoClusterSuggestionByProjectResponse> listAutoClusterSuggestionByProject(ListAutoClusterSuggestionByProjectRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("ListAutoClusterSuggestionByProject").setMethod(HttpMethod.GET).setPathRegex("/api/v1/projects/{project}/autoCluster/suggestion").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(ListAutoClusterSuggestionByProjectResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<ListAutoClusterSuggestionByProjectResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * @param request the request parameters of ListAutoClusterSuggestionJobInfo  ListAutoClusterSuggestionJobInfoRequest
     * @return ListAutoClusterSuggestionJobInfoResponse
     */
    @Override
    public CompletableFuture<ListAutoClusterSuggestionJobInfoResponse> listAutoClusterSuggestionJobInfo(ListAutoClusterSuggestionJobInfoRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("ListAutoClusterSuggestionJobInfo").setMethod(HttpMethod.GET).setPathRegex("/api/v1/projects/{project}/tables/{table}/autoCluster/suggestion/jobInfo").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(ListAutoClusterSuggestionJobInfoResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<ListAutoClusterSuggestionJobInfoResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * @param request the request parameters of ListAutoMv  ListAutoMvRequest
     * @return ListAutoMvResponse
     */
    @Override
    public CompletableFuture<ListAutoMvResponse> listAutoMv(ListAutoMvRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("ListAutoMv").setMethod(HttpMethod.GET).setPathRegex("/api/v2/projects/autoMv/info").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(ListAutoMvResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<ListAutoMvResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * @param request the request parameters of ListAutoMvByProject  ListAutoMvByProjectRequest
     * @return ListAutoMvByProjectResponse
     */
    @Override
    public CompletableFuture<ListAutoMvByProjectResponse> listAutoMvByProject(ListAutoMvByProjectRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("ListAutoMvByProject").setMethod(HttpMethod.GET).setPathRegex("/api/v2/projects/{project}/autoMv/info").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(ListAutoMvByProjectResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<ListAutoMvByProjectResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * @param request the request parameters of ListAutoMvProjects  ListAutoMvProjectsRequest
     * @return ListAutoMvProjectsResponse
     */
    @Override
    public CompletableFuture<ListAutoMvProjectsResponse> listAutoMvProjects(ListAutoMvProjectsRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("ListAutoMvProjects").setMethod(HttpMethod.GET).setPathRegex("/api/v2/projects/autoMv/properties").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(ListAutoMvProjectsResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<ListAutoMvProjectsResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * @param request the request parameters of ListAvailableReplicationRegions  ListAvailableReplicationRegionsRequest
     * @return ListAvailableReplicationRegionsResponse
     */
    @Override
    public CompletableFuture<ListAvailableReplicationRegionsResponse> listAvailableReplicationRegions(ListAvailableReplicationRegionsRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("ListAvailableReplicationRegions").setMethod(HttpMethod.GET).setPathRegex("/api/v1/crossRegionReplications/{projectName}/availableReplicationRegions").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(ListAvailableReplicationRegionsResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<ListAvailableReplicationRegionsResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * @param request the request parameters of ListComputeMetricsByInstance  ListComputeMetricsByInstanceRequest
     * @return ListComputeMetricsByInstanceResponse
     */
    @Override
    public CompletableFuture<ListComputeMetricsByInstanceResponse> listComputeMetricsByInstance(ListComputeMetricsByInstanceRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("ListComputeMetricsByInstance").setMethod(HttpMethod.POST).setPathRegex("/api/v1/computeMetrics/listByInstance").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(ListComputeMetricsByInstanceResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<ListComputeMetricsByInstanceResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Queries the details of jobs by signature.</p>
     * 
     * @param request the request parameters of ListComputeMetricsBySignature  ListComputeMetricsBySignatureRequest
     * @return ListComputeMetricsBySignatureResponse
     */
    @Override
    public CompletableFuture<ListComputeMetricsBySignatureResponse> listComputeMetricsBySignature(ListComputeMetricsBySignatureRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("ListComputeMetricsBySignature").setMethod(HttpMethod.POST).setPathRegex("/api/v1/computeMetrics/listBySignature").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(ListComputeMetricsBySignatureResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<ListComputeMetricsBySignatureResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * @param request the request parameters of ListComputeQuotaPlan  ListComputeQuotaPlanRequest
     * @return ListComputeQuotaPlanResponse
     */
    @Override
    public CompletableFuture<ListComputeQuotaPlanResponse> listComputeQuotaPlan(ListComputeQuotaPlanRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("ListComputeQuotaPlan").setMethod(HttpMethod.GET).setPathRegex("/api/v1/quotas/{nickname}/computeQuotaPlan").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(ListComputeQuotaPlanResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<ListComputeQuotaPlanResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * @param request the request parameters of ListConversations  ListConversationsRequest
     * @return ListConversationsResponse
     */
    @Override
    public CompletableFuture<ListConversationsResponse> listConversations(ListConversationsRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("ListConversations").setMethod(HttpMethod.GET).setPathRegex("/api/v1/ai/conversations").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(ListConversationsResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<ListConversationsResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * @param request the request parameters of ListCrossRegionRepTables  ListCrossRegionRepTablesRequest
     * @return ListCrossRegionRepTablesResponse
     */
    @Override
    public CompletableFuture<ListCrossRegionRepTablesResponse> listCrossRegionRepTables(ListCrossRegionRepTablesRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("ListCrossRegionRepTables").setMethod(HttpMethod.GET).setPathRegex("/api/v1/crossRegionReplications/{projectName}/tables").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(ListCrossRegionRepTablesResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<ListCrossRegionRepTablesResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * @param request the request parameters of ListCrossRegionReplications  ListCrossRegionReplicationsRequest
     * @return ListCrossRegionReplicationsResponse
     */
    @Override
    public CompletableFuture<ListCrossRegionReplicationsResponse> listCrossRegionReplications(ListCrossRegionReplicationsRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("ListCrossRegionReplications").setMethod(HttpMethod.GET).setPathRegex("/api/v1/crossRegionReplications").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(ListCrossRegionReplicationsResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<ListCrossRegionReplicationsResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * @param request the request parameters of ListDisasterRecoveries  ListDisasterRecoveriesRequest
     * @return ListDisasterRecoveriesResponse
     */
    @Override
    public CompletableFuture<ListDisasterRecoveriesResponse> listDisasterRecoveries(ListDisasterRecoveriesRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("ListDisasterRecoveries").setMethod(HttpMethod.GET).setPathRegex("/api/v1/disasterRecoveries").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(ListDisasterRecoveriesResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<ListDisasterRecoveriesResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * @param request the request parameters of ListDisasterRecoveryAz  ListDisasterRecoveryAzRequest
     * @return ListDisasterRecoveryAzResponse
     */
    @Override
    public CompletableFuture<ListDisasterRecoveryAzResponse> listDisasterRecoveryAz(ListDisasterRecoveryAzRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("ListDisasterRecoveryAz").setMethod(HttpMethod.GET).setPathRegex("/api/v1/disasterRecoveries/{projectName}/az").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(ListDisasterRecoveryAzResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<ListDisasterRecoveryAzResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * @param request the request parameters of ListDisasterRecoveryPartitions  ListDisasterRecoveryPartitionsRequest
     * @return ListDisasterRecoveryPartitionsResponse
     */
    @Override
    public CompletableFuture<ListDisasterRecoveryPartitionsResponse> listDisasterRecoveryPartitions(ListDisasterRecoveryPartitionsRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("ListDisasterRecoveryPartitions").setMethod(HttpMethod.GET).setPathRegex("/api/v1/disasterRecoveries/{projectName}/tables/{tableName}/partitions").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(ListDisasterRecoveryPartitionsResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<ListDisasterRecoveryPartitionsResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * @param request the request parameters of ListDisasterRecoveryTables  ListDisasterRecoveryTablesRequest
     * @return ListDisasterRecoveryTablesResponse
     */
    @Override
    public CompletableFuture<ListDisasterRecoveryTablesResponse> listDisasterRecoveryTables(ListDisasterRecoveryTablesRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("ListDisasterRecoveryTables").setMethod(HttpMethod.GET).setPathRegex("/api/v1/disasterRecoveries/{projectName}/tables").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(ListDisasterRecoveryTablesResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<ListDisasterRecoveryTablesResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * @param request the request parameters of ListEndpointByRegion  ListEndpointByRegionRequest
     * @return ListEndpointByRegionResponse
     */
    @Override
    public CompletableFuture<ListEndpointByRegionResponse> listEndpointByRegion(ListEndpointByRegionRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("ListEndpointByRegion").setMethod(HttpMethod.GET).setPathRegex("/api/v1/endpoints").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(ListEndpointByRegionResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<ListEndpointByRegionResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * @param request the request parameters of ListFunctions  ListFunctionsRequest
     * @return ListFunctionsResponse
     */
    @Override
    public CompletableFuture<ListFunctionsResponse> listFunctions(ListFunctionsRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("ListFunctions").setMethod(HttpMethod.GET).setPathRegex("/api/v1/projects/{projectName}/functions").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(ListFunctionsResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<ListFunctionsResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * @param request the request parameters of ListImages  ListImagesRequest
     * @return ListImagesResponse
     */
    @Override
    public CompletableFuture<ListImagesResponse> listImages(ListImagesRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("ListImages").setMethod(HttpMethod.GET).setPathRegex("/api/v1/images").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(ListImagesResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<ListImagesResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Retrieves the projects that require cost analysis.</p>
     * 
     * @param request the request parameters of ListInstances  ListInstancesRequest
     * @return ListInstancesResponse
     */
    @Override
    public CompletableFuture<ListInstancesResponse> listInstances(ListInstancesRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("ListInstances").setMethod(HttpMethod.GET).setPathRegex("/api/v1/bills/instances").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(ListInstancesResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<ListInstancesResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * @param request the request parameters of ListJobInfos  ListJobInfosRequest
     * @return ListJobInfosResponse
     */
    @Override
    public CompletableFuture<ListJobInfosResponse> listJobInfos(ListJobInfosRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("ListJobInfos").setMethod(HttpMethod.POST).setPathRegex("/api/v1/jobs").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(ListJobInfosResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<ListJobInfosResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * @param request the request parameters of ListJobMetric  ListJobMetricRequest
     * @return ListJobMetricResponse
     */
    @Override
    public CompletableFuture<ListJobMetricResponse> listJobMetric(ListJobMetricRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("ListJobMetric").setMethod(HttpMethod.POST).setPathRegex("/api/v1/jobs/metric").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(ListJobMetricResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<ListJobMetricResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * @param request the request parameters of ListJobSnapshotInfos  ListJobSnapshotInfosRequest
     * @return ListJobSnapshotInfosResponse
     */
    @Override
    public CompletableFuture<ListJobSnapshotInfosResponse> listJobSnapshotInfos(ListJobSnapshotInfosRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("ListJobSnapshotInfos").setMethod(HttpMethod.POST).setPathRegex("/api/v1/jobs/snapshot").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(ListJobSnapshotInfosResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<ListJobSnapshotInfosResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * @param request the request parameters of ListLivyServer  ListLivyServerRequest
     * @return ListLivyServerResponse
     */
    @Override
    public CompletableFuture<ListLivyServerResponse> listLivyServer(ListLivyServerRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("ListLivyServer").setMethod(HttpMethod.GET).setPathRegex("/api/v1/livyserver").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(ListLivyServerResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<ListLivyServerResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * @param request the request parameters of ListMaterializedViewJobInfo  ListMaterializedViewJobInfoRequest
     * @return ListMaterializedViewJobInfoResponse
     */
    @Override
    public CompletableFuture<ListMaterializedViewJobInfoResponse> listMaterializedViewJobInfo(ListMaterializedViewJobInfoRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("ListMaterializedViewJobInfo").setMethod(HttpMethod.GET).setPathRegex("/api/v2/projects/{projectName}/materializedViews/{name}/jobs").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(ListMaterializedViewJobInfoResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<ListMaterializedViewJobInfoResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * @param request the request parameters of ListMaterializedViews  ListMaterializedViewsRequest
     * @return ListMaterializedViewsResponse
     */
    @Override
    public CompletableFuture<ListMaterializedViewsResponse> listMaterializedViews(ListMaterializedViewsRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("ListMaterializedViews").setMethod(HttpMethod.GET).setPathRegex("/api/v2/projects/{projectName}/materializedViews").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(ListMaterializedViewsResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<ListMaterializedViewsResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Before calling this API operation, make sure that you fully understand the &lt;props=&quot;china&quot;&gt;<a href="https://www.alibabacloud.com/help/en/maxcompute/product-overview/computing-pricing-1">billing methods and pricing</a>&lt;props=&quot;intl&quot;&gt;<a href="https://www.alibabacloud.com/help/maxcompute/product-overview/computing-pricing-1">billing methods and pricing</a> of MaxCompute elastic reserved CUs.</p>
     * 
     * @param request the request parameters of ListMmsDataSourceConfigItems  ListMmsDataSourceConfigItemsRequest
     * @return ListMmsDataSourceConfigItemsResponse
     */
    @Override
    public CompletableFuture<ListMmsDataSourceConfigItemsResponse> listMmsDataSourceConfigItems(ListMmsDataSourceConfigItemsRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("ListMmsDataSourceConfigItems").setMethod(HttpMethod.GET).setPathRegex("/api/v1/mms/configItems").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(ListMmsDataSourceConfigItemsResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<ListMmsDataSourceConfigItemsResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * @param request the request parameters of ListMmsDataSources  ListMmsDataSourcesRequest
     * @return ListMmsDataSourcesResponse
     */
    @Override
    public CompletableFuture<ListMmsDataSourcesResponse> listMmsDataSources(ListMmsDataSourcesRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("ListMmsDataSources").setMethod(HttpMethod.GET).setPathRegex("/api/v1/mms/datasources").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(ListMmsDataSourcesResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<ListMmsDataSourcesResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * @param request the request parameters of ListMmsDbs  ListMmsDbsRequest
     * @return ListMmsDbsResponse
     */
    @Override
    public CompletableFuture<ListMmsDbsResponse> listMmsDbs(ListMmsDbsRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("ListMmsDbs").setMethod(HttpMethod.GET).setPathRegex("/api/v1/mms/datasources/{sourceId}/dbs").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(ListMmsDbsResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<ListMmsDbsResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * @param request the request parameters of ListMmsJobs  ListMmsJobsRequest
     * @return ListMmsJobsResponse
     */
    @Override
    public CompletableFuture<ListMmsJobsResponse> listMmsJobs(ListMmsJobsRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("ListMmsJobs").setMethod(HttpMethod.GET).setPathRegex("/api/v1/mms/datasources/{sourceId}/jobs").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(ListMmsJobsResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<ListMmsJobsResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * @param request the request parameters of ListMmsPartitions  ListMmsPartitionsRequest
     * @return ListMmsPartitionsResponse
     */
    @Override
    public CompletableFuture<ListMmsPartitionsResponse> listMmsPartitions(ListMmsPartitionsRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("ListMmsPartitions").setMethod(HttpMethod.GET).setPathRegex("/api/v1/mms/datasources/{sourceId}/partitions").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(ListMmsPartitionsResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<ListMmsPartitionsResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * @param request the request parameters of ListMmsTables  ListMmsTablesRequest
     * @return ListMmsTablesResponse
     */
    @Override
    public CompletableFuture<ListMmsTablesResponse> listMmsTables(ListMmsTablesRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("ListMmsTables").setMethod(HttpMethod.GET).setPathRegex("/api/v1/mms/datasources/{sourceId}/tables").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(ListMmsTablesResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<ListMmsTablesResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * @param request the request parameters of ListMmsTaskLogs  ListMmsTaskLogsRequest
     * @return ListMmsTaskLogsResponse
     */
    @Override
    public CompletableFuture<ListMmsTaskLogsResponse> listMmsTaskLogs(ListMmsTaskLogsRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("ListMmsTaskLogs").setMethod(HttpMethod.GET).setPathRegex("/api/v1/mms/datasources/{sourceId}/tasks/{taskId}/logs").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(ListMmsTaskLogsResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<ListMmsTaskLogsResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * @param request the request parameters of ListMmsTasks  ListMmsTasksRequest
     * @return ListMmsTasksResponse
     */
    @Override
    public CompletableFuture<ListMmsTasksResponse> listMmsTasks(ListMmsTasksRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("ListMmsTasks").setMethod(HttpMethod.GET).setPathRegex("/api/v1/mms/datasources/{sourceId}/tasks").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(ListMmsTasksResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<ListMmsTasksResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Before calling this operation, ensure that you fully understand the &lt;props=&quot;china&quot;&gt;<a href="https://www.alibabacloud.com/help/zh/maxcompute/product-overview/data-transfer-fees-hourly-billing">billing methods and pricing</a>&lt;props=&quot;intl&quot;&gt;<a href="https://www.alibabacloud.com/help/en/maxcompute/product-overview/data-transfer-fees-hourly-billing">billing methods and pricing</a> of exclusive resource groups and elastic reserved compute resources for data transfer.</p>
     * 
     * @param request the request parameters of ListMmsTimerLogs  ListMmsTimerLogsRequest
     * @return ListMmsTimerLogsResponse
     */
    @Override
    public CompletableFuture<ListMmsTimerLogsResponse> listMmsTimerLogs(ListMmsTimerLogsRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("ListMmsTimerLogs").setMethod(HttpMethod.GET).setPathRegex("/api/v1/mms/datasources/{sourceId}/timers/{timerId}/logs").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(ListMmsTimerLogsResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<ListMmsTimerLogsResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Before you call this operation, make sure that you fully understand the &lt;props=&quot;china&quot;&gt;<a href="https://www.alibabacloud.com/help/zh/maxcompute/product-overview/data-transfer-fees-hourly-billing">billing methods and pricing</a>&lt;props=&quot;intl&quot;&gt;<a href="https://www.alibabacloud.com/help/en/maxcompute/product-overview/data-transfer-fees-hourly-billing">billing methods and pricing</a> of exclusive resource groups and elastic reserved compute resources for the data transmission service.</p>
     * 
     * @param request the request parameters of ListMmsTimers  ListMmsTimersRequest
     * @return ListMmsTimersResponse
     */
    @Override
    public CompletableFuture<ListMmsTimersResponse> listMmsTimers(ListMmsTimersRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("ListMmsTimers").setMethod(HttpMethod.GET).setPathRegex("/api/v1/mms/datasources/{sourceId}/timers").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(ListMmsTimersResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<ListMmsTimersResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * @param request the request parameters of ListMvRecommendationJobInfo  ListMvRecommendationJobInfoRequest
     * @return ListMvRecommendationJobInfoResponse
     */
    @Override
    public CompletableFuture<ListMvRecommendationJobInfoResponse> listMvRecommendationJobInfo(ListMvRecommendationJobInfoRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("ListMvRecommendationJobInfo").setMethod(HttpMethod.GET).setPathRegex("/api/v2/projects/{projectName}/mvRecommendations/{id}/jobs").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(ListMvRecommendationJobInfoResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<ListMvRecommendationJobInfoResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * @param request the request parameters of ListMvRecommendations  ListMvRecommendationsRequest
     * @return ListMvRecommendationsResponse
     */
    @Override
    public CompletableFuture<ListMvRecommendationsResponse> listMvRecommendations(ListMvRecommendationsRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("ListMvRecommendations").setMethod(HttpMethod.GET).setPathRegex("/api/v2/mvRecommendations/projects").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(ListMvRecommendationsResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<ListMvRecommendationsResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * @param request the request parameters of ListMvRecommendationsByProject  ListMvRecommendationsByProjectRequest
     * @return ListMvRecommendationsByProjectResponse
     */
    @Override
    public CompletableFuture<ListMvRecommendationsByProjectResponse> listMvRecommendationsByProject(ListMvRecommendationsByProjectRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("ListMvRecommendationsByProject").setMethod(HttpMethod.GET).setPathRegex("/api/v2/mvRecommendations/projects/{projectName}").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(ListMvRecommendationsByProjectResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<ListMvRecommendationsByProjectResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * @param request the request parameters of ListMyFocusResource  ListMyFocusResourceRequest
     * @return ListMyFocusResourceResponse
     */
    @Override
    public CompletableFuture<ListMyFocusResourceResponse> listMyFocusResource(ListMyFocusResourceRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("ListMyFocusResource").setMethod(HttpMethod.GET).setPathRegex("/api/v1/myFocusResource").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(ListMyFocusResourceResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<ListMyFocusResourceResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * @param request the request parameters of ListNetworkLinks  ListNetworkLinksRequest
     * @return ListNetworkLinksResponse
     */
    @Override
    public CompletableFuture<ListNetworkLinksResponse> listNetworkLinks(ListNetworkLinksRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("ListNetworkLinks").setMethod(HttpMethod.GET).setPathRegex("/api/v1/tenants/networklinks").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(ListNetworkLinksResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<ListNetworkLinksResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * @param request the request parameters of ListOutboundInternetAddress  ListOutboundInternetAddressRequest
     * @return ListOutboundInternetAddressResponse
     */
    @Override
    public CompletableFuture<ListOutboundInternetAddressResponse> listOutboundInternetAddress(ListOutboundInternetAddressRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("ListOutboundInternetAddress").setMethod(HttpMethod.GET).setPathRegex("/api/v1/projects/{projectName}/outboundInternetAddress").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(ListOutboundInternetAddressResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<ListOutboundInternetAddressResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * @param request the request parameters of ListPackages  ListPackagesRequest
     * @return ListPackagesResponse
     */
    @Override
    public CompletableFuture<ListPackagesResponse> listPackages(ListPackagesRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("ListPackages").setMethod(HttpMethod.GET).setPathRegex("/api/v1/projects/{projectName}/packages").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(ListPackagesResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<ListPackagesResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * @param request the request parameters of ListPeriodicTaskJobs  ListPeriodicTaskJobsRequest
     * @return ListPeriodicTaskJobsResponse
     */
    @Override
    public CompletableFuture<ListPeriodicTaskJobsResponse> listPeriodicTaskJobs(ListPeriodicTaskJobsRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("ListPeriodicTaskJobs").setMethod(HttpMethod.GET).setPathRegex("/api/v1/projects/{project}/periodicTasks/{name}/jobs").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(ListPeriodicTaskJobsResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<ListPeriodicTaskJobsResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * @param request the request parameters of ListPeriodicTasks  ListPeriodicTasksRequest
     * @return ListPeriodicTasksResponse
     */
    @Override
    public CompletableFuture<ListPeriodicTasksResponse> listPeriodicTasks(ListPeriodicTasksRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("ListPeriodicTasks").setMethod(HttpMethod.GET).setPathRegex("/api/v1/projects/{project}/periodicTasks").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(ListPeriodicTasksResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<ListPeriodicTasksResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * @param request the request parameters of ListProjectDrProgress  ListProjectDrProgressRequest
     * @return ListProjectDrProgressResponse
     */
    @Override
    public CompletableFuture<ListProjectDrProgressResponse> listProjectDrProgress(ListProjectDrProgressRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("ListProjectDrProgress").setMethod(HttpMethod.GET).setPathRegex("/api/v1/disasterRecoveriesProgress").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(ListProjectDrProgressResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<ListProjectDrProgressResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * @param request the request parameters of ListProjectMvRecommendations  ListProjectMvRecommendationsRequest
     * @return ListProjectMvRecommendationsResponse
     */
    @Override
    public CompletableFuture<ListProjectMvRecommendationsResponse> listProjectMvRecommendations(ListProjectMvRecommendationsRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("ListProjectMvRecommendations").setMethod(HttpMethod.GET).setPathRegex("/api/v2/projects/{projectName}/mvRecommendations").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(ListProjectMvRecommendationsResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<ListProjectMvRecommendationsResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * @param request the request parameters of ListProjectUsers  ListProjectUsersRequest
     * @return ListProjectUsersResponse
     */
    @Override
    public CompletableFuture<ListProjectUsersResponse> listProjectUsers(ListProjectUsersRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("ListProjectUsers").setMethod(HttpMethod.GET).setPathRegex("/api/v1/projects/{projectName}/users").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(ListProjectUsersResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<ListProjectUsersResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * @param request the request parameters of ListProjects  ListProjectsRequest
     * @return ListProjectsResponse
     */
    @Override
    public CompletableFuture<ListProjectsResponse> listProjects(ListProjectsRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("ListProjects").setMethod(HttpMethod.GET).setPathRegex("/api/v1/projects").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(ListProjectsResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<ListProjectsResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * @param request the request parameters of ListQuotaRoutingRules  ListQuotaRoutingRulesRequest
     * @return ListQuotaRoutingRulesResponse
     */
    @Override
    public CompletableFuture<ListQuotaRoutingRulesResponse> listQuotaRoutingRules(ListQuotaRoutingRulesRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("ListQuotaRoutingRules").setMethod(HttpMethod.GET).setPathRegex("/api/v1/quotaRoutingRules").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(ListQuotaRoutingRulesResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<ListQuotaRoutingRulesResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * @param request the request parameters of ListQuotas  ListQuotasRequest
     * @return ListQuotasResponse
     */
    @Override
    public CompletableFuture<ListQuotasResponse> listQuotas(ListQuotasRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("ListQuotas").setMethod(HttpMethod.GET).setPathRegex("/api/v1/quotas").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(ListQuotasResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<ListQuotasResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * @param request the request parameters of ListQuotasPlans  ListQuotasPlansRequest
     * @return ListQuotasPlansResponse
     */
    @Override
    public CompletableFuture<ListQuotasPlansResponse> listQuotasPlans(ListQuotasPlansRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("ListQuotasPlans").setMethod(HttpMethod.GET).setPathRegex("/api/v1/quotas/{nickname}/plans").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(ListQuotasPlansResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<ListQuotasPlansResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * @param request the request parameters of ListResourcePackage  ListResourcePackageRequest
     * @return ListResourcePackageResponse
     */
    @Override
    public CompletableFuture<ListResourcePackageResponse> listResourcePackage(ListResourcePackageRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("ListResourcePackage").setMethod(HttpMethod.GET).setPathRegex("/api/v1/resourcePackages/").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(ListResourcePackageResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<ListResourcePackageResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * @param request the request parameters of ListResources  ListResourcesRequest
     * @return ListResourcesResponse
     */
    @Override
    public CompletableFuture<ListResourcesResponse> listResources(ListResourcesRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("ListResources").setMethod(HttpMethod.GET).setPathRegex("/api/v1/projects/{projectName}/resources").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(ListResourcesResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<ListResourcesResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * @param request the request parameters of ListRoles  ListRolesRequest
     * @return ListRolesResponse
     */
    @Override
    public CompletableFuture<ListRolesResponse> listRoles(ListRolesRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("ListRoles").setMethod(HttpMethod.GET).setPathRegex("/api/v1/projects/{projectName}/roles").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(ListRolesResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<ListRolesResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * @param request the request parameters of ListSchemas  ListSchemasRequest
     * @return ListSchemasResponse
     */
    @Override
    public CompletableFuture<ListSchemasResponse> listSchemas(ListSchemasRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("ListSchemas").setMethod(HttpMethod.GET).setPathRegex("/api/v1/projects/{projectName}/schemas").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(ListSchemasResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<ListSchemasResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * @param request the request parameters of ListSimilarJobInfos  ListSimilarJobInfosRequest
     * @return ListSimilarJobInfosResponse
     */
    @Override
    public CompletableFuture<ListSimilarJobInfosResponse> listSimilarJobInfos(ListSimilarJobInfosRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("ListSimilarJobInfos").setMethod(HttpMethod.GET).setPathRegex("/api/v1/jobs/similarJobs").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(ListSimilarJobInfosResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<ListSimilarJobInfosResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * @param request the request parameters of ListStoragePartitionsInfo  ListStoragePartitionsInfoRequest
     * @return ListStoragePartitionsInfoResponse
     */
    @Override
    public CompletableFuture<ListStoragePartitionsInfoResponse> listStoragePartitionsInfo(ListStoragePartitionsInfoRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("ListStoragePartitionsInfo").setMethod(HttpMethod.GET).setPathRegex("/api/v1/observations/analysis/storage/projects/{project}/tables/{table}/partitionsInfo").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(ListStoragePartitionsInfoResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<ListStoragePartitionsInfoResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * @param request the request parameters of ListStorageProjectsInfo  ListStorageProjectsInfoRequest
     * @return ListStorageProjectsInfoResponse
     */
    @Override
    public CompletableFuture<ListStorageProjectsInfoResponse> listStorageProjectsInfo(ListStorageProjectsInfoRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("ListStorageProjectsInfo").setMethod(HttpMethod.GET).setPathRegex("/api/v1/observations/analysis/storage/projectsInfo").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(ListStorageProjectsInfoResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<ListStorageProjectsInfoResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * @param request the request parameters of ListStorageTablesInfo  ListStorageTablesInfoRequest
     * @return ListStorageTablesInfoResponse
     */
    @Override
    public CompletableFuture<ListStorageTablesInfoResponse> listStorageTablesInfo(ListStorageTablesInfoRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("ListStorageTablesInfo").setMethod(HttpMethod.GET).setPathRegex("/api/v1/observations/analysis/storage/projects/{project}/tablesInfo").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(ListStorageTablesInfoResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<ListStorageTablesInfoResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * @param request the request parameters of ListTablePartitions  ListTablePartitionsRequest
     * @return ListTablePartitionsResponse
     */
    @Override
    public CompletableFuture<ListTablePartitionsResponse> listTablePartitions(ListTablePartitionsRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("ListTablePartitions").setMethod(HttpMethod.GET).setPathRegex("/api/v1/projects/{projectName}/tables/{tableName}/partitions").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(ListTablePartitionsResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<ListTablePartitionsResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * @param request the request parameters of ListTables  ListTablesRequest
     * @return ListTablesResponse
     */
    @Override
    public CompletableFuture<ListTablesResponse> listTables(ListTablesRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("ListTables").setMethod(HttpMethod.GET).setPathRegex("/api/v1/projects/{projectName}/tables").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(ListTablesResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<ListTablesResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * @param request the request parameters of ListTagResources  ListTagResourcesRequest
     * @return ListTagResourcesResponse
     */
    @Override
    public CompletableFuture<ListTagResourcesResponse> listTagResources(ListTagResourcesRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("ListTagResources").setMethod(HttpMethod.GET).setPathRegex("/tags").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(ListTagResourcesResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<ListTagResourcesResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * @param request the request parameters of ListTenantObjectBindingsByAsync  ListTenantObjectBindingsByAsyncRequest
     * @return ListTenantObjectBindingsByAsyncResponse
     */
    @Override
    public CompletableFuture<ListTenantObjectBindingsByAsyncResponse> listTenantObjectBindingsByAsync(ListTenantObjectBindingsByAsyncRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("ListTenantObjectBindingsByAsync").setMethod(HttpMethod.GET).setPathRegex("/api/v1/tenants/objectBindingsByAsync").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(ListTenantObjectBindingsByAsyncResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<ListTenantObjectBindingsByAsyncResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * @param request the request parameters of ListTenantUsers  ListTenantUsersRequest
     * @return ListTenantUsersResponse
     */
    @Override
    public CompletableFuture<ListTenantUsersResponse> listTenantUsers(ListTenantUsersRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("ListTenantUsers").setMethod(HttpMethod.GET).setPathRegex("/api/v1/tenants/users").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(ListTenantUsersResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<ListTenantUsersResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * @param request the request parameters of ListTopJobInfo  ListTopJobInfoRequest
     * @return ListTopJobInfoResponse
     */
    @Override
    public CompletableFuture<ListTopJobInfoResponse> listTopJobInfo(ListTopJobInfoRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("ListTopJobInfo").setMethod(HttpMethod.GET).setPathRegex("/api/v1/observations/analysis/job/{metric}/topN").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(ListTopJobInfoResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<ListTopJobInfoResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * @param request the request parameters of ListUserResource  ListUserResourceRequest
     * @return ListUserResourceResponse
     */
    @Override
    public CompletableFuture<ListUserResourceResponse> listUserResource(ListUserResourceRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("ListUserResource").setMethod(HttpMethod.GET).setPathRegex("/api/v1/userResources/").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(ListUserResourceResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<ListUserResourceResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * @param request the request parameters of ListUsers  ListUsersRequest
     * @return ListUsersResponse
     */
    @Override
    public CompletableFuture<ListUsersResponse> listUsers(ListUsersRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("ListUsers").setMethod(HttpMethod.GET).setPathRegex("/api/v1/users").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(ListUsersResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<ListUsersResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * @param request the request parameters of ListUsersByRole  ListUsersByRoleRequest
     * @return ListUsersByRoleResponse
     */
    @Override
    public CompletableFuture<ListUsersByRoleResponse> listUsersByRole(ListUsersByRoleRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("ListUsersByRole").setMethod(HttpMethod.GET).setPathRegex("/api/v1/projects/{projectName}/roles/{roleName}/users").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(ListUsersByRoleResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<ListUsersByRoleResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * @param request the request parameters of ListUsersInfoByProject  ListUsersInfoByProjectRequest
     * @return ListUsersInfoByProjectResponse
     */
    @Override
    public CompletableFuture<ListUsersInfoByProjectResponse> listUsersInfoByProject(ListUsersInfoByProjectRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("ListUsersInfoByProject").setMethod(HttpMethod.GET).setPathRegex("/api/v1/projects/{projectName}/usersInfo").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(ListUsersInfoByProjectResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<ListUsersInfoByProjectResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * @param request the request parameters of ListVswZonesByRegion  ListVswZonesByRegionRequest
     * @return ListVswZonesByRegionResponse
     */
    @Override
    public CompletableFuture<ListVswZonesByRegionResponse> listVswZonesByRegion(ListVswZonesByRegionRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("ListVswZonesByRegion").setMethod(HttpMethod.GET).setPathRegex("/api/v1/listVswZonesByRegion").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(ListVswZonesByRegionResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<ListVswZonesByRegionResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Retrieves instances that require cost analysis.</p>
     * 
     * @param request the request parameters of LivyProxy  LivyProxyRequest
     * @return LivyProxyResponse
     */
    @Override
    public CompletableFuture<LivyProxyResponse> livyProxy(LivyProxyRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("LivyProxy").setMethod(HttpMethod.POST).setPathRegex("/api/v1/livyserver/{livyServerName}/livy-proxy").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(LivyProxyResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<LivyProxyResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * @param request the request parameters of MessageInfo  MessageInfoRequest
     * @return MessageInfoResponse
     */
    @Override
    public CompletableFuture<MessageInfoResponse> messageInfo(MessageInfoRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("MessageInfo").setMethod(HttpMethod.GET).setPathRegex("/api/v1/inner/logview/project/{project}/instance/{instance}/message").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(MessageInfoResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<MessageInfoResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * @param request the request parameters of OperateOdpsCatalog  OperateOdpsCatalogRequest
     * @return OperateOdpsCatalogResponse
     */
    @Override
    public CompletableFuture<OperateOdpsCatalogResponse> operateOdpsCatalog(OperateOdpsCatalogRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("OperateOdpsCatalog").setMethod(HttpMethod.POST).setPathRegex("/api/v1/odpsCatalogs").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(OperateOdpsCatalogResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<OperateOdpsCatalogResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * @param request the request parameters of PageQueryProjectUserInfo  PageQueryProjectUserInfoRequest
     * @return PageQueryProjectUserInfoResponse
     */
    @Override
    public CompletableFuture<PageQueryProjectUserInfoResponse> pageQueryProjectUserInfo(PageQueryProjectUserInfoRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("PageQueryProjectUserInfo").setMethod(HttpMethod.GET).setPathRegex("/api/v1/projects/{projectName}/userInfo/pageQuery").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(PageQueryProjectUserInfoResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<PageQueryProjectUserInfoResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * @param request the request parameters of PreviewTable  PreviewTableRequest
     * @return PreviewTableResponse
     */
    @Override
    public CompletableFuture<PreviewTableResponse> previewTable(PreviewTableRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("PreviewTable").setMethod(HttpMethod.POST).setPathRegex("/api/v1/projects/{projectName}/tables/{tableName}/rows").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(PreviewTableResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<PreviewTableResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * @param request the request parameters of QueryDataAnalysisGraph  QueryDataAnalysisGraphRequest
     * @return QueryDataAnalysisGraphResponse
     */
    @Override
    public CompletableFuture<QueryDataAnalysisGraphResponse> queryDataAnalysisGraph(QueryDataAnalysisGraphRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("QueryDataAnalysisGraph").setMethod(HttpMethod.POST).setPathRegex("/api/v1/ai/data-graphs/global-graph").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(QueryDataAnalysisGraphResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<QueryDataAnalysisGraphResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * @param request the request parameters of QueryParentTunnelMetric  QueryParentTunnelMetricRequest
     * @return QueryParentTunnelMetricResponse
     */
    @Override
    public CompletableFuture<QueryParentTunnelMetricResponse> queryParentTunnelMetric(QueryParentTunnelMetricRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("QueryParentTunnelMetric").setMethod(HttpMethod.POST).setPathRegex("/api/v1/observations/tunnel/{metric}/forParent").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(QueryParentTunnelMetricResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<QueryParentTunnelMetricResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * @param request the request parameters of QueryQuota  QueryQuotaRequest
     * @return QueryQuotaResponse
     */
    @Override
    public CompletableFuture<QueryQuotaResponse> queryQuota(QueryQuotaRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("QueryQuota").setMethod(HttpMethod.GET).setPathRegex("/api/v1/quotas/{nickname}/query").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(QueryQuotaResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<QueryQuotaResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * @param request the request parameters of QueryQuotaMetric  QueryQuotaMetricRequest
     * @return QueryQuotaMetricResponse
     */
    @Override
    public CompletableFuture<QueryQuotaMetricResponse> queryQuotaMetric(QueryQuotaMetricRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("QueryQuotaMetric").setMethod(HttpMethod.POST).setPathRegex("/api/v1/observations/quota/{metric}").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(QueryQuotaMetricResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<QueryQuotaMetricResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * @param request the request parameters of QueryStorageMetric  QueryStorageMetricRequest
     * @return QueryStorageMetricResponse
     */
    @Override
    public CompletableFuture<QueryStorageMetricResponse> queryStorageMetric(QueryStorageMetricRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("QueryStorageMetric").setMethod(HttpMethod.POST).setPathRegex("/api/v1/observations/storage/{metric}").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(QueryStorageMetricResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<QueryStorageMetricResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <h2>Request description</h2>
     * <ul>
     * <li>This API supports querying various Tunnel metrics, including slot usage (slot_usage), maximum slot limit (slot_max), throughput (throughput), throughput speed (throughput_speed), and request count (request).</li>
     * <li>startTime and endTime are required parameters, representing the start and end timestamps (in seconds) of the query time range, respectively.</li>
     * <li>The metric parameter is also required and is used to specify the exact metric type to query.</li>
     * <li>Depending on the metric value, additional filter parameters such as quotaNickname, project, tableList, operationList, codeList, groupList, and topN may be required to further refine the query conditions.</li>
     * <li>Note that for certain specific metric values (for example, when groupList includes table or ip), you must specify the related project (project) and other required parameters, and the system will forcibly return the Top N results.</li>
     * <li>The strategy parameter defines the data aggregation logic when the adaptive step size exceeds 60 seconds over a long time range. The default value is max.</li>
     * <li>Make sure all provided parameters meet the requirements listed in the documentation to avoid request failures.</li>
     * </ul>
     * 
     * @param request the request parameters of QueryTunnelMetric  QueryTunnelMetricRequest
     * @return QueryTunnelMetricResponse
     */
    @Override
    public CompletableFuture<QueryTunnelMetricResponse> queryTunnelMetric(QueryTunnelMetricRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("QueryTunnelMetric").setMethod(HttpMethod.POST).setPathRegex("/api/v1/observations/tunnel/{metric}").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(QueryTunnelMetricResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<QueryTunnelMetricResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <h2>Request description</h2>
     * <ul>
     * <li>This API supports querying various Tunnel metrics, including slot usage details (<code>slot_usage_detail</code>), throughput details (<code>throughput_detail</code>), and throughput summary (<code>throughput_summary</code>).</li>
     * <li>The <code>quotaNickname</code> and <code>project</code> parameters cannot be empty at the same time.</li>
     * <li>When <code>groupList</code> contains <code>table</code> or <code>ip</code>, the <code>project</code> parameter must be specified. If it contains <code>ip</code>, the <code>tableList</code> parameter must also be specified.</li>
     * <li><code>orderColumn</code> supports <code>maxValue</code>, <code>minValue</code>, <code>avgValue</code>, and <code>sumValue</code> (only applicable to <code>throughput_summary</code>). The default value is empty, which means no sorting is applied.</li>
     * <li>The default value of <code>ascOrder</code> is <code>false</code>, which indicates descending order.</li>
     * <li>The <code>limit</code> parameter defines the maximum number of returned results. The default value is 10, and the maximum value is 100.</li>
     * </ul>
     * 
     * @param request the request parameters of QueryTunnelMetricDetail  QueryTunnelMetricDetailRequest
     * @return QueryTunnelMetricDetailResponse
     */
    @Override
    public CompletableFuture<QueryTunnelMetricDetailResponse> queryTunnelMetricDetail(QueryTunnelMetricDetailRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("QueryTunnelMetricDetail").setMethod(HttpMethod.POST).setPathRegex("/api/v1/observations/tunnel/{metric}/detail").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(QueryTunnelMetricDetailResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<QueryTunnelMetricDetailResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * @param request the request parameters of RefreshSubUsers  RefreshSubUsersRequest
     * @return RefreshSubUsersResponse
     */
    @Override
    public CompletableFuture<RefreshSubUsersResponse> refreshSubUsers(RefreshSubUsersRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("RefreshSubUsers").setMethod(HttpMethod.PUT).setPathRegex("/api/v1/user/refreshSubUsers").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(RefreshSubUsersResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<RefreshSubUsersResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * @param request the request parameters of RemoveImage  RemoveImageRequest
     * @return RemoveImageResponse
     */
    @Override
    public CompletableFuture<RemoveImageResponse> removeImage(RemoveImageRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("RemoveImage").setMethod(HttpMethod.DELETE).setPathRegex("/api/v1/images/{name}").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(RemoveImageResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<RemoveImageResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * @param request the request parameters of RemoveMyFocusResource  RemoveMyFocusResourceRequest
     * @return RemoveMyFocusResourceResponse
     */
    @Override
    public CompletableFuture<RemoveMyFocusResourceResponse> removeMyFocusResource(RemoveMyFocusResourceRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("RemoveMyFocusResource").setMethod(HttpMethod.DELETE).setPathRegex("/api/v1/myFocusResource").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(RemoveMyFocusResourceResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<RemoveMyFocusResourceResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * @param request the request parameters of RemoveNetworkLink  RemoveNetworkLinkRequest
     * @return RemoveNetworkLinkResponse
     */
    @Override
    public CompletableFuture<RemoveNetworkLinkResponse> removeNetworkLink(RemoveNetworkLinkRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("RemoveNetworkLink").setMethod(HttpMethod.DELETE).setPathRegex("/api/v1/tenants/networklinks/{networkLinkName}").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(RemoveNetworkLinkResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<RemoveNetworkLinkResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * @param request the request parameters of RemoveQuotaRoutingRule  RemoveQuotaRoutingRuleRequest
     * @return RemoveQuotaRoutingRuleResponse
     */
    @Override
    public CompletableFuture<RemoveQuotaRoutingRuleResponse> removeQuotaRoutingRule(RemoveQuotaRoutingRuleRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("RemoveQuotaRoutingRule").setMethod(HttpMethod.DELETE).setPathRegex("/api/v1/quotaRoutingRules/{ruleName}").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(RemoveQuotaRoutingRuleResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<RemoveQuotaRoutingRuleResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * @param request the request parameters of RemoveTenantRole  RemoveTenantRoleRequest
     * @return RemoveTenantRoleResponse
     */
    @Override
    public CompletableFuture<RemoveTenantRoleResponse> removeTenantRole(RemoveTenantRoleRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("RemoveTenantRole").setMethod(HttpMethod.DELETE).setPathRegex("/api/v1/tenants/roles/{roleName}").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(RemoveTenantRoleResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<RemoveTenantRoleResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * @param request the request parameters of RemoveTenantUsers  RemoveTenantUsersRequest
     * @return RemoveTenantUsersResponse
     */
    @Override
    public CompletableFuture<RemoveTenantUsersResponse> removeTenantUsers(RemoveTenantUsersRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("RemoveTenantUsers").setMethod(HttpMethod.PUT).setPathRegex("/api/v1/tenants/users").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(RemoveTenantUsersResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<RemoveTenantUsersResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * @param request the request parameters of RespondAgentAction  RespondAgentActionRequest
     * @return RespondAgentActionResponse
     */
    @Override
    public CompletableFuture<RespondAgentActionResponse> respondAgentAction(RespondAgentActionRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("RespondAgentAction").setMethod(HttpMethod.POST).setPathRegex("/api/v1/ai/chat/respond").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(RespondAgentActionResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<RespondAgentActionResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <h2>Error codes and troubleshooting</h2>
     * <h3><code>OBJECT_NOT_EXIST</code> (HTTP 404)</h3>
     * <p><strong>Cause</strong> The migration job to be retried is not found under the specified data source, or the job is not visible to the current caller.
     * <strong>Solution</strong> Use <code>ListMmsJobs</code> to verify that the <code>jobId</code> belongs to the current <code>sourceId</code>. Check the job status and destination before calling the retry operation.</p>
     * 
     * @param request the request parameters of RetryMmsJob  RetryMmsJobRequest
     * @return RetryMmsJobResponse
     */
    @Override
    public CompletableFuture<RetryMmsJobResponse> retryMmsJob(RetryMmsJobRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("RetryMmsJob").setMethod(HttpMethod.POST).setPathRegex("/api/v1/mms/datasources/{sourceId}/jobs/{jobId}/retry").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(RetryMmsJobResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<RetryMmsJobResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Before calling this operation, ensure that you fully understand the &lt;props=&quot;china&quot;&gt;<a href="https://www.alibabacloud.com/help/en/maxcompute/product-overview/data-transfer-fees-hourly-billing">billing methods and pricing</a>&lt;props=&quot;intl&quot;&gt;<a href="https://www.alibabacloud.com/help/maxcompute/product-overview/data-transfer-fees-hourly-billing">billing methods and pricing</a> of exclusive resource groups and elastic reserved compute resources for the data transmission service.</p>
     * 
     * @param request the request parameters of RetryMmsTask  RetryMmsTaskRequest
     * @return RetryMmsTaskResponse
     */
    @Override
    public CompletableFuture<RetryMmsTaskResponse> retryMmsTask(RetryMmsTaskRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("RetryMmsTask").setMethod(HttpMethod.POST).setPathRegex("/api/v1/mms/datasources/{sourceId}/tasks/{taskId}/retry").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(RetryMmsTaskResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<RetryMmsTaskResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * @param request the request parameters of SaveLogview  SaveLogviewRequest
     * @return SaveLogviewResponse
     */
    @Override
    public CompletableFuture<SaveLogviewResponse> saveLogview(SaveLogviewRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("SaveLogview").setMethod(HttpMethod.GET).setPathRegex("/api/v1/inner/logview/project/{project}/instance/{instance}/save").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(SaveLogviewResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<SaveLogviewResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    @Override
    public <ReturnT> CompletableFuture<ReturnT> saveLogviewWithAsyncResponseHandler(SaveLogviewRequest request, AsyncResponseHandler<SaveLogviewResponse, ReturnT> responseHandler) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("SaveLogview").setMethod(HttpMethod.GET).setPathRegex("/api/v1/inner/logview/project/{project}/instance/{instance}/save").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withResponseHandler(responseHandler).withOutput(SaveLogviewResponse.create());
            return this.handler.execute(params)
                    .thenCompose((output) -> CompletableFuture.completedFuture(responseHandler.transform((SaveLogviewResponse)output)));
        } catch (Exception e) {
            CompletableFuture<ReturnT> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * @param request the request parameters of SetTableStorageTier  SetTableStorageTierRequest
     * @return SetTableStorageTierResponse
     */
    @Override
    public CompletableFuture<SetTableStorageTierResponse> setTableStorageTier(SetTableStorageTierRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("SetTableStorageTier").setMethod(HttpMethod.PUT).setPathRegex("/api/v1/projects/{projectName}/tables/storageTier").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(SetTableStorageTierResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<SetTableStorageTierResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <h2>Error codes and troubleshooting</h2>
     * <h3><code>OBJECT_NOT_EXIST</code> (HTTP 404)</h3>
     * <p><strong>Cause</strong> The specified data source or the migration job to be started cannot be found in the current call scope.
     * <strong>Solution</strong> Identify the object to check based on the <code>Message</code>. First, verify the <code>sourceId</code>, and then use <code>ListMmsJobs</code> to confirm that the <code>jobId</code> belongs to the data source.</p>
     * 
     * @param request the request parameters of StartMmsJob  StartMmsJobRequest
     * @return StartMmsJobResponse
     */
    @Override
    public CompletableFuture<StartMmsJobResponse> startMmsJob(StartMmsJobRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("StartMmsJob").setMethod(HttpMethod.POST).setPathRegex("/api/v1/mms/datasources/{sourceId}/jobs/{jobId}/start").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(StartMmsJobResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<StartMmsJobResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * @param request the request parameters of StopMmsJob  StopMmsJobRequest
     * @return StopMmsJobResponse
     */
    @Override
    public CompletableFuture<StopMmsJobResponse> stopMmsJob(StopMmsJobRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("StopMmsJob").setMethod(HttpMethod.POST).setPathRegex("/api/v1/mms/datasources/{sourceId}/jobs/{jobId}/stop").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(StopMmsJobResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<StopMmsJobResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Queries cost information by instance or billable item.</p>
     * 
     * @param request the request parameters of SumBills  SumBillsRequest
     * @return SumBillsResponse
     */
    @Override
    public CompletableFuture<SumBillsResponse> sumBills(SumBillsRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("SumBills").setMethod(HttpMethod.POST).setPathRegex("/api/v1/bills/sum").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(SumBillsResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<SumBillsResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Aggregates daily costs by instance or billing item.</p>
     * 
     * @param request the request parameters of SumBillsByDate  SumBillsByDateRequest
     * @return SumBillsByDateResponse
     */
    @Override
    public CompletableFuture<SumBillsByDateResponse> sumBillsByDate(SumBillsByDateRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("SumBillsByDate").setMethod(HttpMethod.POST).setPathRegex("/api/v1/bills/sumByDate").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(SumBillsByDateResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<SumBillsByDateResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Counts the number of usage records.</p>
     * 
     * @param request the request parameters of SumComputeMetricsByRecord  SumComputeMetricsByRecordRequest
     * @return SumComputeMetricsByRecordResponse
     */
    @Override
    public CompletableFuture<SumComputeMetricsByRecordResponse> sumComputeMetricsByRecord(SumComputeMetricsByRecordRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("SumComputeMetricsByRecord").setMethod(HttpMethod.POST).setPathRegex("/api/v1/computeMetrics/sumByRecord").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(SumComputeMetricsByRecordResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<SumComputeMetricsByRecordResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Queries the usage statistics of scan-based computing or CU-hour computing.</p>
     * 
     * @param request the request parameters of SumComputeMetricsByUsage  SumComputeMetricsByUsageRequest
     * @return SumComputeMetricsByUsageResponse
     */
    @Override
    public CompletableFuture<SumComputeMetricsByUsageResponse> sumComputeMetricsByUsage(SumComputeMetricsByUsageRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("SumComputeMetricsByUsage").setMethod(HttpMethod.POST).setPathRegex("/api/v1/computeMetrics/sumByUsage").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(SumComputeMetricsByUsageResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<SumComputeMetricsByUsageResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Queries the daily billing details by instance or billable item.</p>
     * 
     * @param request the request parameters of SumDailyBillsByItem  SumDailyBillsByItemRequest
     * @return SumDailyBillsByItemResponse
     */
    @Override
    public CompletableFuture<SumDailyBillsByItemResponse> sumDailyBillsByItem(SumDailyBillsByItemRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("SumDailyBillsByItem").setMethod(HttpMethod.POST).setPathRegex("/api/v1/dailyBills/sumByItem").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(SumDailyBillsByItemResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<SumDailyBillsByItemResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * @param request the request parameters of SumStorageMetricsByDate  SumStorageMetricsByDateRequest
     * @return SumStorageMetricsByDateResponse
     */
    @Override
    public CompletableFuture<SumStorageMetricsByDateResponse> sumStorageMetricsByDate(SumStorageMetricsByDateRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("SumStorageMetricsByDate").setMethod(HttpMethod.POST).setPathRegex("/api/v1/storageMetrics/sumByDate").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(SumStorageMetricsByDateResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<SumStorageMetricsByDateResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Queries the storage usage by storage type.</p>
     * 
     * @param request the request parameters of SumStorageMetricsByType  SumStorageMetricsByTypeRequest
     * @return SumStorageMetricsByTypeResponse
     */
    @Override
    public CompletableFuture<SumStorageMetricsByTypeResponse> sumStorageMetricsByType(SumStorageMetricsByTypeRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("SumStorageMetricsByType").setMethod(HttpMethod.POST).setPathRegex("/api/v1/storageMetrics/sumByType").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(SumStorageMetricsByTypeResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<SumStorageMetricsByTypeResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * @param request the request parameters of SwitchCrossRegionReplication  SwitchCrossRegionReplicationRequest
     * @return SwitchCrossRegionReplicationResponse
     */
    @Override
    public CompletableFuture<SwitchCrossRegionReplicationResponse> switchCrossRegionReplication(SwitchCrossRegionReplicationRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("SwitchCrossRegionReplication").setMethod(HttpMethod.POST).setPathRegex("/api/v1/crossRegionReplications/{projectName}/switch").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(SwitchCrossRegionReplicationResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<SwitchCrossRegionReplicationResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * @param request the request parameters of TagResources  TagResourcesRequest
     * @return TagResourcesResponse
     */
    @Override
    public CompletableFuture<TagResourcesResponse> tagResources(TagResourcesRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("TagResources").setMethod(HttpMethod.POST).setPathRegex("/tags").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(TagResourcesResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<TagResourcesResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <h2>Error codes and troubleshooting</h2>
     * <h3><code>OBJECT_NOT_EXIST</code> (HTTP 404)</h3>
     * <p><strong>Cause</strong> The specified data source or the scheduled task to be triggered cannot be found in the current call scope.
     * <strong>Solution</strong> Verify the <code>sourceId</code> based on the <code>Message</code>, and then call <code>ListMmsTimers</code> to query the visible <code>timerId</code> under the data source. Confirm the target task before triggering it.</p>
     * 
     * @param request the request parameters of TriggerMmsTimer  TriggerMmsTimerRequest
     * @return TriggerMmsTimerResponse
     */
    @Override
    public CompletableFuture<TriggerMmsTimerResponse> triggerMmsTimer(TriggerMmsTimerRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("TriggerMmsTimer").setMethod(HttpMethod.POST).setPathRegex("/api/v1/mms/datasources/{sourceId}/timers/{timerId}/trigger").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(TriggerMmsTimerResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<TriggerMmsTimerResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * @param request the request parameters of TriggerSQLJobDiagnosis  TriggerSQLJobDiagnosisRequest
     * @return TriggerSQLJobDiagnosisResponse
     */
    @Override
    public CompletableFuture<TriggerSQLJobDiagnosisResponse> triggerSQLJobDiagnosis(TriggerSQLJobDiagnosisRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("TriggerSQLJobDiagnosis").setMethod(HttpMethod.POST).setPathRegex("/api/v1/jobinsight/sql").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(TriggerSQLJobDiagnosisResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<TriggerSQLJobDiagnosisResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * @param request the request parameters of UntagResources  UntagResourcesRequest
     * @return UntagResourcesResponse
     */
    @Override
    public CompletableFuture<UntagResourcesResponse> untagResources(UntagResourcesRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("UntagResources").setMethod(HttpMethod.DELETE).setPathRegex("/tags").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(UntagResourcesResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<UntagResourcesResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * @param request the request parameters of UpdateAutoMvProject  UpdateAutoMvProjectRequest
     * @return UpdateAutoMvProjectResponse
     */
    @Override
    public CompletableFuture<UpdateAutoMvProjectResponse> updateAutoMvProject(UpdateAutoMvProjectRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("UpdateAutoMvProject").setMethod(HttpMethod.PUT).setPathRegex("/api/v2/projects/{project}/autoMv/properties").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(UpdateAutoMvProjectResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<UpdateAutoMvProjectResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * @param request the request parameters of UpdateComputePayAsYouGoQuota  UpdateComputePayAsYouGoQuotaRequest
     * @return UpdateComputePayAsYouGoQuotaResponse
     */
    @Override
    public CompletableFuture<UpdateComputePayAsYouGoQuotaResponse> updateComputePayAsYouGoQuota(UpdateComputePayAsYouGoQuotaRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("UpdateComputePayAsYouGoQuota").setMethod(HttpMethod.PUT).setPathRegex("/api/v1/quotas/PayAsYouGo/{nickname}").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(UpdateComputePayAsYouGoQuotaResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<UpdateComputePayAsYouGoQuotaResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Make sure that you fully understand the &lt;props=&quot;china&quot;&gt;<a href="https://www.alibabacloud.com/help/en/maxcompute/product-overview/computing-pricing-1">billing methods and pricing</a>&lt;props=&quot;intl&quot;&gt;<a href="https://www.alibabacloud.com/help/maxcompute/product-overview/computing-pricing-1">billing methods and pricing</a> of MaxCompute elastic reserved CUs before you call this operation.</p>
     * 
     * @param request the request parameters of UpdateComputeQuotaPlan  UpdateComputeQuotaPlanRequest
     * @return UpdateComputeQuotaPlanResponse
     */
    @Override
    public CompletableFuture<UpdateComputeQuotaPlanResponse> updateComputeQuotaPlan(UpdateComputeQuotaPlanRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("UpdateComputeQuotaPlan").setMethod(HttpMethod.PUT).setPathRegex("/api/v1/quotas/{nickname}/computeQuotaPlan").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(UpdateComputeQuotaPlanResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<UpdateComputeQuotaPlanResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Make sure that you fully understand the &lt;props=&quot;china&quot;&gt;<a href="https://www.alibabacloud.com/help/en/maxcompute/product-overview/computing-pricing-1">billing methods and pricing</a>&lt;props=&quot;intl&quot;&gt;<a href="https://www.alibabacloud.com/help/maxcompute/product-overview/computing-pricing-1">billing methods and pricing</a> of MaxCompute elastic reserved CUs before you call this operation.</p>
     * 
     * @param request the request parameters of UpdateComputeQuotaSchedule  UpdateComputeQuotaScheduleRequest
     * @return UpdateComputeQuotaScheduleResponse
     */
    @Override
    public CompletableFuture<UpdateComputeQuotaScheduleResponse> updateComputeQuotaSchedule(UpdateComputeQuotaScheduleRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("UpdateComputeQuotaSchedule").setMethod(HttpMethod.PUT).setPathRegex("/api/v1/quotas/{nickname}/computeQuotaSchedule").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(UpdateComputeQuotaScheduleResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<UpdateComputeQuotaScheduleResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Before you call this operation, make sure that you fully understand the &lt;props=&quot;china&quot;&gt;<a href="https://www.alibabacloud.com/help/en/maxcompute/product-overview/computing-pricing-1">billing methods and pricing</a>&lt;props=&quot;intl&quot;&gt;<a href="https://www.alibabacloud.com/help/maxcompute/product-overview/computing-pricing-1">billing methods and pricing</a> of MaxCompute elastic reserved CUs.</p>
     * 
     * @param request the request parameters of UpdateComputeSubQuota  UpdateComputeSubQuotaRequest
     * @return UpdateComputeSubQuotaResponse
     */
    @Override
    public CompletableFuture<UpdateComputeSubQuotaResponse> updateComputeSubQuota(UpdateComputeSubQuotaRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("UpdateComputeSubQuota").setMethod(HttpMethod.PUT).setPathRegex("/api/v1/quotas/{nickname}/computeSubQuota").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(UpdateComputeSubQuotaResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<UpdateComputeSubQuotaResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p><em>Before calling this operation, make sure that you fully understand the &lt;props=&quot;china&quot;&gt;<a href="https://www.alibabacloud.com/help/en/maxcompute/product-overview/billing-1">pay-as-you-go billing method and pricing</a>
     * &lt;props=&quot;intl&quot;&gt;<a href="https://www.alibabacloud.com/help/zh/maxcompute/product-overview/computing-pricing-pay-as-you-go">pay-as-you-go billing method and pricing</a> for Spark jobs.</em>*
     * If you set status to Terminated, this operation stops the Livy server. If you call this operation when the Livy server is in the Running state, the state is updated to Terminating and the system attempts to stop the Livy server asynchronously. If the Livy server is in the Failed, Terminating, or Terminated state, the stop request is ignored. If the Livy server is in any other state, a 400 Bad Request exception is thrown.
     * If you set status to Restarting, this operation restarts the Livy server. If you call this operation when the Livy server is in the Failed or Terminated state, the Livy server is restarted. If the Livy server is in any other state, a 400 Bad Request exception is thrown.</p>
     * 
     * @param request the request parameters of UpdateLivyServer  UpdateLivyServerRequest
     * @return UpdateLivyServerResponse
     */
    @Override
    public CompletableFuture<UpdateLivyServerResponse> updateLivyServer(UpdateLivyServerRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("UpdateLivyServer").setMethod(HttpMethod.PUT).setPathRegex("/api/v1/livyserver/{livyServerName}").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(UpdateLivyServerResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<UpdateLivyServerResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * @param request the request parameters of UpdateMmsDataSource  UpdateMmsDataSourceRequest
     * @return UpdateMmsDataSourceResponse
     */
    @Override
    public CompletableFuture<UpdateMmsDataSourceResponse> updateMmsDataSource(UpdateMmsDataSourceRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("UpdateMmsDataSource").setMethod(HttpMethod.PUT).setPathRegex("/api/v1/mms/datasources/{sourceId}").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(UpdateMmsDataSourceResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<UpdateMmsDataSourceResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Before calling this operation, make sure that you fully understand the &lt;props=&quot;china&quot;&gt;<a href="https://www.alibabacloud.com/help/en/maxcompute/product-overview/data-transfer-fees-hourly-billing">billing methods and pricing</a>
     * &lt;props=&quot;intl&quot;&gt;<a href="https://www.alibabacloud.com/help/maxcompute/product-overview/data-transfer-fees-hourly-billing">billing methods and pricing</a> of exclusive resource groups and elastic reserved compute resources for Data Transfer.</p>
     * <h2>Before you begin</h2>
     * <ol>
     * <li>Call CreateMmsDataSource to create a data source and obtain the <code>sourceId</code>.</li>
     * <li>Make sure that the data source is in the <code>STARTED</code> state. You can call UpdateMmsDataSource and set <code>action=START</code> to start the data source. CreateMmsFetchMetadataJob also automatically starts data sources that are not running when automatic start and stop is enabled.</li>
     * <li>Call CreateMmsFetchMetadataJob to initiate a metadata scan, and wait for the scan to complete by calling GetMmsFetchMetadataJob.</li>
     * <li>Call ListMmsDbs to query the database records generated by the scan and obtain the <code>dbId</code>, and then call this operation.
     * MMS does not provide the CreateMmsDb operation. Database records are automatically generated by metadata scans based on the databases in the actual data source.</li>
     * </ol>
     * <h2>Error codes and troubleshooting.</h2>
     * <h3><code>OBJECT_NOT_EXIST</code> (HTTP 404)</h3>
     * <p><strong>Cause</strong> The database to be updated cannot be found under the specified data source, or the database is not visible to the current caller.
     * <strong>Solution</strong> Verify the <code>sourceId</code>. Use <code>ListMmsDbs</code> to obtain the IDs of databases visible under this data source, and confirm the <code>dbId</code> before updating.</p>
     * 
     * @param request the request parameters of UpdateMmsDb  UpdateMmsDbRequest
     * @return UpdateMmsDbResponse
     */
    @Override
    public CompletableFuture<UpdateMmsDbResponse> updateMmsDb(UpdateMmsDbRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("UpdateMmsDb").setMethod(HttpMethod.PUT).setPathRegex("/api/v1/mms/datasources/{sourceId}/dbs/{dbId}").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(UpdateMmsDbResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<UpdateMmsDbResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Before you call this operation, make sure that you fully understand the &lt;props=&quot;china&quot;&gt;<a href="https://www.alibabacloud.com/help/en/maxcompute/product-overview/data-transfer-fees-hourly-billing">billing methods and pricing</a>
     * &lt;props=&quot;intl&quot;&gt;<a href="https://www.alibabacloud.com/help/maxcompute/product-overview/data-transfer-fees-hourly-billing">billing methods and pricing</a> of exclusive resource groups for data transmission and elastic reserved compute resources.</p>
     * <h2>Error codes and troubleshooting.</h2>
     * <h3><code>OBJECT_NOT_EXIST</code> (HTTP 404)</h3>
     * <p><strong>Cause</strong> The table to be updated is not found in the specified data source, or the table is invisible to the current caller.
     * <strong>Solution</strong> Check the <code>sourceId</code> and use <code>ListMmsTables</code> to obtain the visible <code>tableId</code>. If the table does not appear in the result, check whether the metadata scan of the corresponding database is complete, and then refresh the list.</p>
     * 
     * @param request the request parameters of UpdateMmsTable  UpdateMmsTableRequest
     * @return UpdateMmsTableResponse
     */
    @Override
    public CompletableFuture<UpdateMmsTableResponse> updateMmsTable(UpdateMmsTableRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("UpdateMmsTable").setMethod(HttpMethod.PUT).setPathRegex("/api/v1/mms/datasources/{sourceId}/tables/{tableId}").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(UpdateMmsTableResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<UpdateMmsTableResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Make sure that you fully understand the &lt;props=&quot;china&quot;&gt;<a href="https://www.alibabacloud.com/help/en/maxcompute/product-overview/data-transfer-fees-hourly-billing">billing methods and pricing</a>&lt;props=&quot;intl&quot;&gt;<a href="https://www.alibabacloud.com/help/maxcompute/product-overview/data-transfer-fees-hourly-billing">billing methods and pricing</a> of exclusive resource groups and elastic reserved compute resources for Data Transmission Service before you call this operation.</p>
     * <h2>Error codes and troubleshooting.</h2>
     * <h3><code>ILLEGAL_ARGUMENT</code> (HTTP 400)</h3>
     * <p><strong>Cause</strong> The structure or fields in the request body for updating tables failed validation.
     * <strong>Solution</strong> Include <code>dbName</code>, <code>tableNames</code>, and the <code>status</code> to be updated in the JSON request body. Check whether <code>dbName</code> and <code>tableNames</code> are complete, correct the request, and try again.</p>
     * 
     * @param request the request parameters of UpdateMmsTables  UpdateMmsTablesRequest
     * @return UpdateMmsTablesResponse
     */
    @Override
    public CompletableFuture<UpdateMmsTablesResponse> updateMmsTables(UpdateMmsTablesRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("UpdateMmsTables").setMethod(HttpMethod.PUT).setPathRegex("/api/v1/mms/datasources/{sourceId}/tables").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(UpdateMmsTablesResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<UpdateMmsTablesResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Before you call this operation, make sure that you fully understand the &lt;props=&quot;china&quot;&gt;<a href="https://www.alibabacloud.com/help/zh/maxcompute/product-overview/data-transfer-fees-hourly-billing">billing methods and pricing</a>&lt;props=&quot;intl&quot;&gt;<a href="https://www.alibabacloud.com/help/en/maxcompute/product-overview/data-transfer-fees-hourly-billing">billing methods and pricing</a> of dedicated resource groups and elastic reserved compute resources for Data Transmission Service.</p>
     * 
     * @param request the request parameters of UpdateMmsTimer  UpdateMmsTimerRequest
     * @return UpdateMmsTimerResponse
     */
    @Override
    public CompletableFuture<UpdateMmsTimerResponse> updateMmsTimer(UpdateMmsTimerRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("UpdateMmsTimer").setMethod(HttpMethod.PUT).setPathRegex("/api/v1/mms/datasources/{sourceId}/timers/{timerId}").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(UpdateMmsTimerResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<UpdateMmsTimerResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * @param request the request parameters of UpdateOutboundInternetAddress  UpdateOutboundInternetAddressRequest
     * @return UpdateOutboundInternetAddressResponse
     */
    @Override
    public CompletableFuture<UpdateOutboundInternetAddressResponse> updateOutboundInternetAddress(UpdateOutboundInternetAddressRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("UpdateOutboundInternetAddress").setMethod(HttpMethod.POST).setPathRegex("/api/v1/projects/{projectName}/outboundInternetAddress").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(UpdateOutboundInternetAddressResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<UpdateOutboundInternetAddressResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * @param request the request parameters of UpdatePackage  UpdatePackageRequest
     * @return UpdatePackageResponse
     */
    @Override
    public CompletableFuture<UpdatePackageResponse> updatePackage(UpdatePackageRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("UpdatePackage").setMethod(HttpMethod.PUT).setPathRegex("/api/v1/projects/{projectName}/packages/{packageName}").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(UpdatePackageResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<UpdatePackageResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * @param request the request parameters of UpdateProjectBasicMeta  UpdateProjectBasicMetaRequest
     * @return UpdateProjectBasicMetaResponse
     */
    @Override
    public CompletableFuture<UpdateProjectBasicMetaResponse> updateProjectBasicMeta(UpdateProjectBasicMetaRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("UpdateProjectBasicMeta").setMethod(HttpMethod.PUT).setPathRegex("/api/v1/projects/{projectName}/meta").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(UpdateProjectBasicMetaResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<UpdateProjectBasicMetaResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * @param request the request parameters of UpdateProjectDefaultQuota  UpdateProjectDefaultQuotaRequest
     * @return UpdateProjectDefaultQuotaResponse
     */
    @Override
    public CompletableFuture<UpdateProjectDefaultQuotaResponse> updateProjectDefaultQuota(UpdateProjectDefaultQuotaRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("UpdateProjectDefaultQuota").setMethod(HttpMethod.PUT).setPathRegex("/api/v1/projects/{projectName}/quota").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(UpdateProjectDefaultQuotaResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<UpdateProjectDefaultQuotaResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * @param request the request parameters of UpdateProjectIpWhiteList  UpdateProjectIpWhiteListRequest
     * @return UpdateProjectIpWhiteListResponse
     */
    @Override
    public CompletableFuture<UpdateProjectIpWhiteListResponse> updateProjectIpWhiteList(UpdateProjectIpWhiteListRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("UpdateProjectIpWhiteList").setMethod(HttpMethod.PUT).setPathRegex("/api/v1/projects/{projectName}/ipWhiteList").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(UpdateProjectIpWhiteListResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<UpdateProjectIpWhiteListResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * @param request the request parameters of UpdateProjectModelTier  UpdateProjectModelTierRequest
     * @return UpdateProjectModelTierResponse
     */
    @Override
    public CompletableFuture<UpdateProjectModelTierResponse> updateProjectModelTier(UpdateProjectModelTierRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("UpdateProjectModelTier").setMethod(HttpMethod.PUT).setPathRegex("/api/v1/projects/{projectName}/modelTier").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(UpdateProjectModelTierResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<UpdateProjectModelTierResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * @param request the request parameters of UpdateProjectSecurity  UpdateProjectSecurityRequest
     * @return UpdateProjectSecurityResponse
     */
    @Override
    public CompletableFuture<UpdateProjectSecurityResponse> updateProjectSecurity(UpdateProjectSecurityRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("UpdateProjectSecurity").setMethod(HttpMethod.PUT).setPathRegex("/api/v1/projects/{projectName}/security").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(UpdateProjectSecurityResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<UpdateProjectSecurityResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * @param request the request parameters of UpdateProjectStatus  UpdateProjectStatusRequest
     * @return UpdateProjectStatusResponse
     */
    @Override
    public CompletableFuture<UpdateProjectStatusResponse> updateProjectStatus(UpdateProjectStatusRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("UpdateProjectStatus").setMethod(HttpMethod.PUT).setPathRegex("/api/v1/projects/{projectName}/status").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(UpdateProjectStatusResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<UpdateProjectStatusResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * @param request the request parameters of UpdateProjectTrustedProjects  UpdateProjectTrustedProjectsRequest
     * @return UpdateProjectTrustedProjectsResponse
     */
    @Override
    public CompletableFuture<UpdateProjectTrustedProjectsResponse> updateProjectTrustedProjects(UpdateProjectTrustedProjectsRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("UpdateProjectTrustedProjects").setMethod(HttpMethod.PUT).setPathRegex("/api/v1/projects/{projectName}/trustedProjects").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(UpdateProjectTrustedProjectsResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<UpdateProjectTrustedProjectsResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * @param request the request parameters of UpdateQuotaPlan  UpdateQuotaPlanRequest
     * @return UpdateQuotaPlanResponse
     */
    @Override
    public CompletableFuture<UpdateQuotaPlanResponse> updateQuotaPlan(UpdateQuotaPlanRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("UpdateQuotaPlan").setMethod(HttpMethod.PUT).setPathRegex("/api/v1/quotas/{nickname}/plans/{planName}").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(UpdateQuotaPlanResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<UpdateQuotaPlanResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * @param request the request parameters of UpdateQuotaRoutingRule  UpdateQuotaRoutingRuleRequest
     * @return UpdateQuotaRoutingRuleResponse
     */
    @Override
    public CompletableFuture<UpdateQuotaRoutingRuleResponse> updateQuotaRoutingRule(UpdateQuotaRoutingRuleRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("UpdateQuotaRoutingRule").setMethod(HttpMethod.PUT).setPathRegex("/api/v1/quotaRoutingRules/{ruleName}").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(UpdateQuotaRoutingRuleResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<UpdateQuotaRoutingRuleResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * @param request the request parameters of UpdateQuotaSchedule  UpdateQuotaScheduleRequest
     * @return UpdateQuotaScheduleResponse
     */
    @Override
    public CompletableFuture<UpdateQuotaScheduleResponse> updateQuotaSchedule(UpdateQuotaScheduleRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("UpdateQuotaSchedule").setMethod(HttpMethod.PUT).setPathRegex("/api/v1/quotas/{nickname}/schedule").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(UpdateQuotaScheduleResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<UpdateQuotaScheduleResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * @param request the request parameters of UpdateTenantRolePolicy  UpdateTenantRolePolicyRequest
     * @return UpdateTenantRolePolicyResponse
     */
    @Override
    public CompletableFuture<UpdateTenantRolePolicyResponse> updateTenantRolePolicy(UpdateTenantRolePolicyRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("UpdateTenantRolePolicy").setMethod(HttpMethod.PUT).setPathRegex("/api/v1/tenants/roles/{roleName}/policy").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(UpdateTenantRolePolicyResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<UpdateTenantRolePolicyResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * @param request the request parameters of UpdateTenantRolesToUser  UpdateTenantRolesToUserRequest
     * @return UpdateTenantRolesToUserResponse
     */
    @Override
    public CompletableFuture<UpdateTenantRolesToUserResponse> updateTenantRolesToUser(UpdateTenantRolesToUserRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("UpdateTenantRolesToUser").setMethod(HttpMethod.PUT).setPathRegex("/api/v1/tenants/user/roles").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(UpdateTenantRolesToUserResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<UpdateTenantRolesToUserResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * @param request the request parameters of UpdateTenantSetting  UpdateTenantSettingRequest
     * @return UpdateTenantSettingResponse
     */
    @Override
    public CompletableFuture<UpdateTenantSettingResponse> updateTenantSetting(UpdateTenantSettingRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("UpdateTenantSetting").setMethod(HttpMethod.POST).setPathRegex("/api/v1/tenants/settings/{key}").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(UpdateTenantSettingResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<UpdateTenantSettingResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * @param request the request parameters of UpdateTenantUserRoles  UpdateTenantUserRolesRequest
     * @return UpdateTenantUserRolesResponse
     */
    @Override
    public CompletableFuture<UpdateTenantUserRolesResponse> updateTenantUserRoles(UpdateTenantUserRolesRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("UpdateTenantUserRoles").setMethod(HttpMethod.PUT).setPathRegex("/api/v1/tenants/user/roles/new").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(UpdateTenantUserRolesResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<UpdateTenantUserRolesResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * @param request the request parameters of UpdateUsersToRole  UpdateUsersToRoleRequest
     * @return UpdateUsersToRoleResponse
     */
    @Override
    public CompletableFuture<UpdateUsersToRoleResponse> updateUsersToRole(UpdateUsersToRoleRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("UpdateUsersToRole").setMethod(HttpMethod.PUT).setPathRegex("/api/v1/projects/{projectName}/roles/{roleName}/users").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(UpdateUsersToRoleResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<UpdateUsersToRoleResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

}
