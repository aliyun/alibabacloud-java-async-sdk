// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.osssddp20240222;

import com.aliyun.core.utils.SdkAutoCloseable;
import com.aliyun.sdk.service.osssddp20240222.models.*;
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
     * @param request the request parameters of GetSddpVersion  GetSddpVersionRequest
     * @return GetSddpVersionResponse
     */
    CompletableFuture<GetSddpVersionResponse> getSddpVersion(GetSddpVersionRequest request);

    /**
     * @param request the request parameters of SddpBatchCreateTasks  SddpBatchCreateTasksRequest
     * @return SddpBatchCreateTasksResponse
     */
    CompletableFuture<SddpBatchCreateTasksResponse> sddpBatchCreateTasks(SddpBatchCreateTasksRequest request);

    /**
     * <b>description</b> :
     * <p>If the role does not exist, Exists returns false. Call SddpCreateServiceLinkedRole to create the role.</p>
     * 
     * @param request the request parameters of SddpCheckServiceLinkedRole  SddpCheckServiceLinkedRoleRequest
     * @return SddpCheckServiceLinkedRoleResponse
     */
    CompletableFuture<SddpCheckServiceLinkedRoleResponse> sddpCheckServiceLinkedRole(SddpCheckServiceLinkedRoleRequest request);

    /**
     * <b>description</b> :
     * <p>The caller must have the permissions to create the service-linked role. You can call SddpCheckServiceLinkedRole to check whether the role already exists.</p>
     * 
     * @param request the request parameters of SddpCreateServiceLinkedRole  SddpCreateServiceLinkedRoleRequest
     * @return SddpCreateServiceLinkedRoleResponse
     */
    CompletableFuture<SddpCreateServiceLinkedRoleResponse> sddpCreateServiceLinkedRole(SddpCreateServiceLinkedRoleRequest request);

    /**
     * <b>description</b> :
     * <p>The scan configuration applies to the bucket specified in the request. If the bucket already has a task of this type, the operation returns the existing task ID. You can call SddpGetTask to query the task or call SddpModifyTask to modify the scan scope and scheduling configuration.</p>
     * 
     * @param request the request parameters of SddpCreateTask  SddpCreateTaskRequest
     * @return SddpCreateTaskResponse
     */
    CompletableFuture<SddpCreateTaskResponse> sddpCreateTask(SddpCreateTaskRequest request);

    /**
     * <b>description</b> :
     * <p>Deleting a task also clears associated subtasks and execution records. If the bucket does not have a corresponding task, the API operation still returns a success response. To temporarily suspend scheduling, use SddpUpdateTaskStatus.</p>
     * 
     * @param request the request parameters of SddpDeleteTask  SddpDeleteTaskRequest
     * @return SddpDeleteTaskResponse
     */
    CompletableFuture<SddpDeleteTaskResponse> sddpDeleteTask(SddpDeleteTaskRequest request);

    /**
     * <b>description</b> :
     * <p>When submitting a task, specify BucketRegionId, BucketName, and ObjectKey, and omit ResultId. Save the returned ResultId and call this operation to query the results by using the same account, region, bucket, and object name. You can continue to query the results when State is PROCESSING, read Result when State is SUCCESS, and read ErrorMessage when State is FAILED. Result status records are retained for 24 hours.</p>
     * 
     * @param request the request parameters of SddpDetectOssObject  SddpDetectOssObjectRequest
     * @return SddpDetectOssObjectResponse
     */
    CompletableFuture<SddpDetectOssObjectResponse> sddpDetectOssObject(SddpDetectOssObjectRequest request);

    /**
     * <b>description</b> :
     * <p>This operation queries bucket metadata from OSS by using a service-linked role. Use the returned RegionId to call subsequent recognition tasks or dashboard operations.</p>
     * 
     * @param request the request parameters of SddpGetBucketInfo  SddpGetBucketInfoRequest
     * @return SddpGetBucketInfoResponse
     */
    CompletableFuture<SddpGetBucketInfoResponse> sddpGetBucketInfo(SddpGetBucketInfoRequest request);

    /**
     * <b>description</b> :
     * <p>Calculated based on the OSS recognition results in the specified region, where each object is subject to its latest recognition result. Usage is calculated in UTC+8, comparing the cumulative usage of the current month with that of the previous full calendar month. The unit of textDetectSize is bytes, and the units of aiTextUsed and aiImageUsed are the number of calls. If available is false, the usage data is temporarily unavailable.</p>
     * 
     * @param request the request parameters of SddpGetBucketStatistics  SddpGetBucketStatisticsRequest
     * @return SddpGetBucketStatisticsResponse
     */
    CompletableFuture<SddpGetBucketStatisticsResponse> sddpGetBucketStatistics(SddpGetBucketStatisticsRequest request);

    /**
     * <b>description</b> :
     * <p>Calculates data based on OSS recognition results in the specified region. Each object is evaluated based on its latest recognition result. The aggregation scope is the specified region. Usage is calculated in UTC+8, comparing the cumulative usage of the current month with that of the previous full calendar month. The unit of textDetectSize is bytes. The units of aiTextUsed and aiImageUsed are API calls. If available is false, usage data is temporarily unavailable.</p>
     * 
     * @param request the request parameters of SddpGetDataDashboard  SddpGetDataDashboardRequest
     * @return SddpGetDataDashboardResponse
     */
    CompletableFuture<SddpGetDataDashboardResponse> sddpGetDataDashboard(SddpGetDataDashboardRequest request);

    /**
     * <b>description</b> :
     * <p>You can obtain the object name by calling SddpListObjects. This operation reads existing results. To submit a new single-file recognition task, call SddpDetectOssObject.</p>
     * 
     * @param request the request parameters of SddpGetObject  SddpGetObjectRequest
     * @return SddpGetObjectResponse
     */
    CompletableFuture<SddpGetObjectResponse> sddpGetObject(SddpGetObjectRequest request);

    /**
     * <b>description</b> :
     * <p>Locates a recognition task by region and bucket. If no corresponding task is created, the task details are empty. If an ID is provided, it must match the task of the specified bucket.</p>
     * 
     * @param request the request parameters of SddpGetTask  SddpGetTaskRequest
     * @return SddpGetTaskResponse
     */
    CompletableFuture<SddpGetTaskResponse> sddpGetTask(SddpGetTaskRequest request);

    /**
     * <b>description</b> :
     * <p>Returns the categories and recognition models in the fixed OSS template. You can call SddpUpdateTemplateRuleStatus by using a model ID to modify the model switch or the AI recognition switch.</p>
     * 
     * @param request the request parameters of SddpGetTemplate  SddpGetTemplateRequest
     * @return SddpGetTemplateResponse
     */
    CompletableFuture<SddpGetTemplateResponse> sddpGetTemplate(SddpGetTemplateRequest request);

    /**
     * <b>description</b> :
     * <p>The authorization status is based on whether an OSS identification task exists for the bucket. Paused tasks still retain authorization. For newly created buckets, you can call SddpSyncAssets to trigger asset synchronization and then query the synchronized records.</p>
     * 
     * @param request the request parameters of SddpListBucketStatus  SddpListBucketStatusRequest
     * @return SddpListBucketStatusResponse
     */
    CompletableFuture<SddpListBucketStatusResponse> sddpListBucketStatus(SddpListBucketStatusRequest request);

    /**
     * <b>description</b> :
     * <p>Calculates based on the OSS recognition results in the specified region. Each object is subject to its latest recognition result. Filters are applied after aggregation by bucket. The pagination offset, which is calculated by subtracting 1 from CurrentPage and then multiplying by PageSize, must not exceed 1,000,000.</p>
     * 
     * @param request the request parameters of SddpListDashboardBuckets  SddpListDashboardBucketsRequest
     * @return SddpListDashboardBucketsResponse
     */
    CompletableFuture<SddpListDashboardBucketsResponse> sddpListDashboardBuckets(SddpListDashboardBucketsRequest request);

    /**
     * <b>description</b> :
     * <p>Use the returned Code as the FileCategoryCode for SddpListObjects to filter objects by file category.</p>
     * 
     * @param request the request parameters of SddpListFileCategories  SddpListFileCategoriesRequest
     * @return SddpListFileCategoriesResponse
     */
    CompletableFuture<SddpListFileCategoriesResponse> sddpListFileCategories(SddpListFileCategoriesRequest request);

    /**
     * <b>description</b> :
     * <p>The results are calculated based on the OSS recognition results in the specified region. For each object, the latest recognition result prevails. If no sort field is specified, the results are sorted in descending order by scan time. Objects with the same scan time are sorted in ascending order by object name. If Truncated is true, you can add 1 to CurrentPage to query the next page. The pagination offset, which is calculated by subtracting 1 from CurrentPage and then multiplying the result by PageSize, must not exceed 1,000,000.</p>
     * 
     * @param request the request parameters of SddpListObjects  SddpListObjectsRequest
     * @return SddpListObjectsResponse
     */
    CompletableFuture<SddpListObjectsResponse> sddpListObjects(SddpListObjectsRequest request);

    /**
     * <b>description</b> :
     * <p>Results are sorted in descending order by bucket count. If the bucket count is the same, results are sorted in ascending order by region ID. Regions without synchronized asset records are not included in the results.</p>
     * 
     * @param request the request parameters of SddpListRegion  SddpListRegionRequest
     * @return SddpListRegionResponse
     */
    CompletableFuture<SddpListRegionResponse> sddpListRegion(SddpListRegionRequest request);

    /**
     * @param request the request parameters of SddpListTasks  SddpListTasksRequest
     * @return SddpListTasksResponse
     */
    CompletableFuture<SddpListTasksResponse> sddpListTasks(SddpListTasksRequest request);

    /**
     * <b>description</b> :
     * <p>The bucket must have an existing identification task. The request must include the complete periodic configuration and scan scope. To pause or resume the task, call SddpUpdateTaskStatus.</p>
     * 
     * @param request the request parameters of SddpModifyTask  SddpModifyTaskRequest
     * @return SddpModifyTaskResponse
     */
    CompletableFuture<SddpModifyTaskResponse> sddpModifyTask(SddpModifyTaskRequest request);

    /**
     * <b>description</b> :
     * <p>Accepted indicates that the synchronization request is accepted. You can call SddpListRegion to view the regions of existing assets, and then call SddpListBucketStatus to query the buckets in each region.</p>
     * 
     * @param request the request parameters of SddpSyncAssets  SddpSyncAssetsRequest
     * @return SddpSyncAssetsResponse
     */
    CompletableFuture<SddpSyncAssetsResponse> sddpSyncAssets(SddpSyncAssetsRequest request);

    /**
     * <b>description</b> :
     * <p>Pausing prevents subsequent periodic runs and stops subtasks that are still being created or running. After resumption, subsequent tasks continue to be scheduled based on the original cycle.</p>
     * 
     * @param request the request parameters of SddpUpdateTaskStatus  SddpUpdateTaskStatusRequest
     * @return SddpUpdateTaskStatusResponse
     */
    CompletableFuture<SddpUpdateTaskStatusResponse> sddpUpdateTaskStatus(SddpUpdateTaskStatusRequest request);

    /**
     * <b>description</b> :
     * <p>Call SddpGetTemplate to obtain the model ID whose CategoryType is 1. You must specify at least one of Status and LlmStatus. If you specify only one of them, the other switch retains its existing setting.</p>
     * 
     * @param request the request parameters of SddpUpdateTemplateRuleStatus  SddpUpdateTemplateRuleStatusRequest
     * @return SddpUpdateTemplateRuleStatusResponse
     */
    CompletableFuture<SddpUpdateTemplateRuleStatusResponse> sddpUpdateTemplateRuleStatus(SddpUpdateTemplateRuleStatusRequest request);

    /**
     * @param request the request parameters of UpgradeSddpVersion  UpgradeSddpVersionRequest
     * @return UpgradeSddpVersionResponse
     */
    CompletableFuture<UpgradeSddpVersionResponse> upgradeSddpVersion(UpgradeSddpVersionRequest request);

}
