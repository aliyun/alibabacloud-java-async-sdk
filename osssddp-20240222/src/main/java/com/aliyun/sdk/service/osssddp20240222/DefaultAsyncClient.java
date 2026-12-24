// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.osssddp20240222;

import com.aliyun.core.http.*;
import com.aliyun.sdk.service.osssddp20240222.models.*;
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
        this.product = "OssSddp";
        this.version = "2024-02-22";
        this.endpointRule = "regional";
        this.endpointMap = new java.util.HashMap<>();
        this.REQUEST = TeaRequest.create().setProduct(product).setEndpointRule(endpointRule).setEndpointMap(endpointMap).setVersion(version);
    }

    @Override
    public void close() {
        this.handler.close();
    }

    /**
     * @param request the request parameters of GetSddpVersion  GetSddpVersionRequest
     * @return GetSddpVersionResponse
     */
    @Override
    public CompletableFuture<GetSddpVersionResponse> getSddpVersion(GetSddpVersionRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("GetSddpVersion").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(GetSddpVersionResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<GetSddpVersionResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * @param request the request parameters of SddpBatchCreateTasks  SddpBatchCreateTasksRequest
     * @return SddpBatchCreateTasksResponse
     */
    @Override
    public CompletableFuture<SddpBatchCreateTasksResponse> sddpBatchCreateTasks(SddpBatchCreateTasksRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("SddpBatchCreateTasks").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(SddpBatchCreateTasksResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<SddpBatchCreateTasksResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>角色不存在时 Exists 返回 false。可调用 SddpCreateServiceLinkedRole 创建角色。</p>
     * 
     * @param request the request parameters of SddpCheckServiceLinkedRole  SddpCheckServiceLinkedRoleRequest
     * @return SddpCheckServiceLinkedRoleResponse
     */
    @Override
    public CompletableFuture<SddpCheckServiceLinkedRoleResponse> sddpCheckServiceLinkedRole(SddpCheckServiceLinkedRoleRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("SddpCheckServiceLinkedRole").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(SddpCheckServiceLinkedRoleResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<SddpCheckServiceLinkedRoleResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>The caller must have the permissions to create the service-linked role. You can call SddpCheckServiceLinkedRole to check whether the role already exists.</p>
     * 
     * @param request the request parameters of SddpCreateServiceLinkedRole  SddpCreateServiceLinkedRoleRequest
     * @return SddpCreateServiceLinkedRoleResponse
     */
    @Override
    public CompletableFuture<SddpCreateServiceLinkedRoleResponse> sddpCreateServiceLinkedRole(SddpCreateServiceLinkedRoleRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("SddpCreateServiceLinkedRole").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(SddpCreateServiceLinkedRoleResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<SddpCreateServiceLinkedRoleResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>The scan configuration applies to the bucket specified in the request. If the bucket already has a task of this type, the operation returns the existing task ID. You can call SddpGetTask to query the task, or call SddpModifyTask to modify the scan scope and scheduling configuration.</p>
     * 
     * @param request the request parameters of SddpCreateTask  SddpCreateTaskRequest
     * @return SddpCreateTaskResponse
     */
    @Override
    public CompletableFuture<SddpCreateTaskResponse> sddpCreateTask(SddpCreateTaskRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("SddpCreateTask").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(SddpCreateTaskResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<SddpCreateTaskResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Deleting a task also clears its associated subtasks and execution records. If the bucket does not have a corresponding task, the API operation still returns a success response. To temporarily stop scheduling, use SddpUpdateTaskStatus.</p>
     * 
     * @param request the request parameters of SddpDeleteTask  SddpDeleteTaskRequest
     * @return SddpDeleteTaskResponse
     */
    @Override
    public CompletableFuture<SddpDeleteTaskResponse> sddpDeleteTask(SddpDeleteTaskRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("SddpDeleteTask").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(SddpDeleteTaskResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<SddpDeleteTaskResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>When submitting a task, specify BucketRegionId, BucketName, and ObjectKey, and omit ResultId. Save the returned ResultId and call this operation to query the results by using the same account, region, bucket, and object name. You can continue to query the results when State is PROCESSING, read Result when State is SUCCESS, and read ErrorMessage when State is FAILED. Result status records are retained for 24 hours.</p>
     * 
     * @param request the request parameters of SddpDetectOssObject  SddpDetectOssObjectRequest
     * @return SddpDetectOssObjectResponse
     */
    @Override
    public CompletableFuture<SddpDetectOssObjectResponse> sddpDetectOssObject(SddpDetectOssObjectRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("SddpDetectOssObject").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(SddpDetectOssObjectResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<SddpDetectOssObjectResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>This operation queries bucket metadata from OSS by using a service-linked role. Use the returned RegionId to call subsequent recognition task or dashboard operations.</p>
     * 
     * @param request the request parameters of SddpGetBucketInfo  SddpGetBucketInfoRequest
     * @return SddpGetBucketInfoResponse
     */
    @Override
    public CompletableFuture<SddpGetBucketInfoResponse> sddpGetBucketInfo(SddpGetBucketInfoRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("SddpGetBucketInfo").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(SddpGetBucketInfoResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<SddpGetBucketInfoResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Calculated based on the OSS recognition results in the specified region, where each object is subject to the latest recognition result. Usage is calculated in UTC+8, comparing the cumulative total of the current month with the previous full calendar month. The unit of textDetectSize is bytes, and the units of aiTextUsed and aiImageUsed are the number of calls. If available is false, the usage data is temporarily unavailable.</p>
     * 
     * @param request the request parameters of SddpGetBucketStatistics  SddpGetBucketStatisticsRequest
     * @return SddpGetBucketStatisticsResponse
     */
    @Override
    public CompletableFuture<SddpGetBucketStatisticsResponse> sddpGetBucketStatistics(SddpGetBucketStatisticsRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("SddpGetBucketStatistics").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(SddpGetBucketStatisticsResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<SddpGetBucketStatisticsResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Calculates data based on OSS recognition results in the specified region. Each object uses its latest recognition result. The aggregation scope is the specified region. Usage is calculated in UTC+8, comparing the cumulative total of the current month with the previous full calendar month. The unit of textDetectSize is bytes, and the units of aiTextUsed and aiImageUsed are API calls. If available is false, usage data is temporarily unavailable.</p>
     * 
     * @param request the request parameters of SddpGetDataDashboard  SddpGetDataDashboardRequest
     * @return SddpGetDataDashboardResponse
     */
    @Override
    public CompletableFuture<SddpGetDataDashboardResponse> sddpGetDataDashboard(SddpGetDataDashboardRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("SddpGetDataDashboard").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(SddpGetDataDashboardResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<SddpGetDataDashboardResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>You can obtain the object name by calling SddpListObjects. This operation reads existing results. To submit a new single-file recognition task, call SddpDetectOssObject.</p>
     * 
     * @param request the request parameters of SddpGetObject  SddpGetObjectRequest
     * @return SddpGetObjectResponse
     */
    @Override
    public CompletableFuture<SddpGetObjectResponse> sddpGetObject(SddpGetObjectRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("SddpGetObject").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(SddpGetObjectResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<SddpGetObjectResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Locates a recognition task by region and bucket. If no corresponding task has been created, the task details are empty. If an ID is provided, it must match the task of the specified bucket.</p>
     * 
     * @param request the request parameters of SddpGetTask  SddpGetTaskRequest
     * @return SddpGetTaskResponse
     */
    @Override
    public CompletableFuture<SddpGetTaskResponse> sddpGetTask(SddpGetTaskRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("SddpGetTask").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(SddpGetTaskResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<SddpGetTaskResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Returns the categories and recognition models in the built-in OSS template. You can use the model ID to call SddpUpdateTemplateRuleStatus to modify the model switch or the AI recognition switch.</p>
     * 
     * @param request the request parameters of SddpGetTemplate  SddpGetTemplateRequest
     * @return SddpGetTemplateResponse
     */
    @Override
    public CompletableFuture<SddpGetTemplateResponse> sddpGetTemplate(SddpGetTemplateRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("SddpGetTemplate").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(SddpGetTemplateResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<SddpGetTemplateResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>The authorization status is based on whether a recognition task exists for the bucket. Paused tasks still retain authorization. For newly created buckets, you can call SddpSyncAssets to trigger asset synchronization and then query the synchronized records.</p>
     * 
     * @param request the request parameters of SddpListBucketStatus  SddpListBucketStatusRequest
     * @return SddpListBucketStatusResponse
     */
    @Override
    public CompletableFuture<SddpListBucketStatusResponse> sddpListBucketStatus(SddpListBucketStatusRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("SddpListBucketStatus").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(SddpListBucketStatusResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<SddpListBucketStatusResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>根据指定地域的 OSS 识别结果计算，每个对象以最新一次识别结果为准。筛选在按 Bucket 聚合之后应用。分页偏移量（CurrentPage 减 1 后乘以 PageSize）不得超过 1000000。</p>
     * 
     * @param request the request parameters of SddpListDashboardBuckets  SddpListDashboardBucketsRequest
     * @return SddpListDashboardBucketsResponse
     */
    @Override
    public CompletableFuture<SddpListDashboardBucketsResponse> sddpListDashboardBuckets(SddpListDashboardBucketsRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("SddpListDashboardBuckets").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(SddpListDashboardBucketsResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<SddpListDashboardBucketsResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>将返回的 Code 用作 SddpListObjects 的 FileCategoryCode，可按文件分类筛选对象。</p>
     * 
     * @param request the request parameters of SddpListFileCategories  SddpListFileCategoriesRequest
     * @return SddpListFileCategoriesResponse
     */
    @Override
    public CompletableFuture<SddpListFileCategoriesResponse> sddpListFileCategories(SddpListFileCategoriesRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("SddpListFileCategories").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(SddpListFileCategoriesResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<SddpListFileCategoriesResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>The results are calculated based on the OSS recognition results in the specified region. Each object is subject to its latest recognition result. If no sort field is specified, the results are sorted in descending order of scan time, and objects with the same scan time are sorted in ascending order of object name. If Truncated is true, you can add 1 to CurrentPage to query the next page. The pagination offset, which is calculated by subtracting 1 from CurrentPage and then multiplying the result by PageSize, cannot exceed 1,000,000.</p>
     * 
     * @param request the request parameters of SddpListObjects  SddpListObjectsRequest
     * @return SddpListObjectsResponse
     */
    @Override
    public CompletableFuture<SddpListObjectsResponse> sddpListObjects(SddpListObjectsRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("SddpListObjects").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(SddpListObjectsResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<SddpListObjectsResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>The results are sorted in descending order of the number of buckets. If the number of buckets is the same, the results are sorted in ascending order of region ID. Regions that are not synchronized to asset records do not appear in the results.</p>
     * 
     * @param request the request parameters of SddpListRegion  SddpListRegionRequest
     * @return SddpListRegionResponse
     */
    @Override
    public CompletableFuture<SddpListRegionResponse> sddpListRegion(SddpListRegionRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("SddpListRegion").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(SddpListRegionResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<SddpListRegionResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * @param request the request parameters of SddpListTasks  SddpListTasksRequest
     * @return SddpListTasksResponse
     */
    @Override
    public CompletableFuture<SddpListTasksResponse> sddpListTasks(SddpListTasksRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("SddpListTasks").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(SddpListTasksResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<SddpListTasksResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>The bucket must already have an identification task. The request must include the complete periodic configuration and scan scope. To pause or resume the task, call SddpUpdateTaskStatus.</p>
     * 
     * @param request the request parameters of SddpModifyTask  SddpModifyTaskRequest
     * @return SddpModifyTaskResponse
     */
    @Override
    public CompletableFuture<SddpModifyTaskResponse> sddpModifyTask(SddpModifyTaskRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("SddpModifyTask").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(SddpModifyTaskResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<SddpModifyTaskResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Accepted indicates that the synchronization request is accepted. You can call SddpListRegion to view the regions of existing assets and then call SddpListBucketStatus to query the buckets in each region.</p>
     * 
     * @param request the request parameters of SddpSyncAssets  SddpSyncAssetsRequest
     * @return SddpSyncAssetsResponse
     */
    @Override
    public CompletableFuture<SddpSyncAssetsResponse> sddpSyncAssets(SddpSyncAssetsRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("SddpSyncAssets").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(SddpSyncAssetsResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<SddpSyncAssetsResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Pausing prevents subsequent periodic scheduling and stops subtasks that are still being created or running. After resumption, subsequent tasks continue to be scheduled based on the original cycle.</p>
     * 
     * @param request the request parameters of SddpUpdateTaskStatus  SddpUpdateTaskStatusRequest
     * @return SddpUpdateTaskStatusResponse
     */
    @Override
    public CompletableFuture<SddpUpdateTaskStatusResponse> sddpUpdateTaskStatus(SddpUpdateTaskStatusRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("SddpUpdateTaskStatus").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(SddpUpdateTaskStatusResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<SddpUpdateTaskStatusResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Use SddpGetTemplate to obtain the model ID whose CategoryType is 1. Specify at least one of Status and LlmStatus. If you specify only one of them, the other switch retains its existing settings.</p>
     * 
     * @param request the request parameters of SddpUpdateTemplateRuleStatus  SddpUpdateTemplateRuleStatusRequest
     * @return SddpUpdateTemplateRuleStatusResponse
     */
    @Override
    public CompletableFuture<SddpUpdateTemplateRuleStatusResponse> sddpUpdateTemplateRuleStatus(SddpUpdateTemplateRuleStatusRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("SddpUpdateTemplateRuleStatus").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(SddpUpdateTemplateRuleStatusResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<SddpUpdateTemplateRuleStatusResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * @param request the request parameters of UpgradeSddpVersion  UpgradeSddpVersionRequest
     * @return UpgradeSddpVersionResponse
     */
    @Override
    public CompletableFuture<UpgradeSddpVersionResponse> upgradeSddpVersion(UpgradeSddpVersionRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("UpgradeSddpVersion").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(UpgradeSddpVersionResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<UpgradeSddpVersionResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

}
