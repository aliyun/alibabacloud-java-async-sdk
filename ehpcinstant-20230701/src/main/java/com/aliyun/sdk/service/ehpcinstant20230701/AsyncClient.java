// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.ehpcinstant20230701;

import com.aliyun.core.utils.SdkAutoCloseable;
import com.aliyun.sdk.service.ehpcinstant20230701.models.*;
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
     * @param request the request parameters of AddImage  AddImageRequest
     * @return AddImageResponse
     */
    CompletableFuture<AddImageResponse> addImage(AddImageRequest request);

    /**
     * <b>description</b> :
     * <p><em>Make sure that you fully understand the billing methods and <a href="https://www.alibabacloud.com/help/en/e-hpc/e-hpc-instant/product-overview/billing-overview">pricing</a> of E-HPC Instant before you call this operation.</em>*</p>
     * 
     * @param request the request parameters of CreateActionPlan  CreateActionPlanRequest
     * @return CreateActionPlanResponse
     */
    CompletableFuture<CreateActionPlanResponse> createActionPlan(CreateActionPlanRequest request);

    /**
     * @param request the request parameters of CreateFirewallPolicy  CreateFirewallPolicyRequest
     * @return CreateFirewallPolicyResponse
     */
    CompletableFuture<CreateFirewallPolicyResponse> createFirewallPolicy(CreateFirewallPolicyRequest request);

    /**
     * @param request the request parameters of CreateJob  CreateJobRequest
     * @return CreateJobResponse
     */
    CompletableFuture<CreateJobResponse> createJob(CreateJobRequest request);

    /**
     * @param request the request parameters of CreateJobTemplate  CreateJobTemplateRequest
     * @return CreateJobTemplateResponse
     */
    CompletableFuture<CreateJobTemplateResponse> createJobTemplate(CreateJobTemplateRequest request);

    /**
     * @param request the request parameters of CreatePool  CreatePoolRequest
     * @return CreatePoolResponse
     */
    CompletableFuture<CreatePoolResponse> createPool(CreatePoolRequest request);

    /**
     * @param request the request parameters of CreateSchedulingPolicy  CreateSchedulingPolicyRequest
     * @return CreateSchedulingPolicyResponse
     */
    CompletableFuture<CreateSchedulingPolicyResponse> createSchedulingPolicy(CreateSchedulingPolicyRequest request);

    /**
     * @param request the request parameters of CreateVpcConnection  CreateVpcConnectionRequest
     * @return CreateVpcConnectionResponse
     */
    CompletableFuture<CreateVpcConnectionResponse> createVpcConnection(CreateVpcConnectionRequest request);

    /**
     * <b>description</b> :
     * <p><em>Make sure that you fully understand E-HPC Instnat billing methods and <a href="https://help.aliyun.com/zh/e-hpc/e-hpc-instant/product-overview/billing-overview?spm=a2c4g.11186623.help-menu-57664.d_0_2_0.5fdd28422y6UvO">prices</a>.</em>*
     * This operation stops all Instant jobs that are managed by ActionPlanId.</p>
     * 
     * @param request the request parameters of DeleteActionPlan  DeleteActionPlanRequest
     * @return DeleteActionPlanResponse
     */
    CompletableFuture<DeleteActionPlanResponse> deleteActionPlan(DeleteActionPlanRequest request);

    /**
     * @param request the request parameters of DeleteFirewallPolicy  DeleteFirewallPolicyRequest
     * @return DeleteFirewallPolicyResponse
     */
    CompletableFuture<DeleteFirewallPolicyResponse> deleteFirewallPolicy(DeleteFirewallPolicyRequest request);

    /**
     * @param request the request parameters of DeleteJobRecords  DeleteJobRecordsRequest
     * @return DeleteJobRecordsResponse
     */
    CompletableFuture<DeleteJobRecordsResponse> deleteJobRecords(DeleteJobRecordsRequest request);

    /**
     * @param request the request parameters of DeleteJobTemplate  DeleteJobTemplateRequest
     * @return DeleteJobTemplateResponse
     */
    CompletableFuture<DeleteJobTemplateResponse> deleteJobTemplate(DeleteJobTemplateRequest request);

    /**
     * @param request the request parameters of DeleteJobs  DeleteJobsRequest
     * @return DeleteJobsResponse
     */
    CompletableFuture<DeleteJobsResponse> deleteJobs(DeleteJobsRequest request);

    /**
     * @param request the request parameters of DeletePool  DeletePoolRequest
     * @return DeletePoolResponse
     */
    CompletableFuture<DeletePoolResponse> deletePool(DeletePoolRequest request);

    /**
     * @param request the request parameters of DeleteSchedulingPolicy  DeleteSchedulingPolicyRequest
     * @return DeleteSchedulingPolicyResponse
     */
    CompletableFuture<DeleteSchedulingPolicyResponse> deleteSchedulingPolicy(DeleteSchedulingPolicyRequest request);

    /**
     * @param request the request parameters of DeleteVpcConnection  DeleteVpcConnectionRequest
     * @return DeleteVpcConnectionResponse
     */
    CompletableFuture<DeleteVpcConnectionResponse> deleteVpcConnection(DeleteVpcConnectionRequest request);

    /**
     * @param request the request parameters of DescribeFirewallPolicy  DescribeFirewallPolicyRequest
     * @return DescribeFirewallPolicyResponse
     */
    CompletableFuture<DescribeFirewallPolicyResponse> describeFirewallPolicy(DescribeFirewallPolicyRequest request);

    /**
     * @param request the request parameters of DescribeJobMetricData  DescribeJobMetricDataRequest
     * @return DescribeJobMetricDataResponse
     */
    CompletableFuture<DescribeJobMetricDataResponse> describeJobMetricData(DescribeJobMetricDataRequest request);

    /**
     * @param request the request parameters of DescribeJobMetricLast  DescribeJobMetricLastRequest
     * @return DescribeJobMetricLastResponse
     */
    CompletableFuture<DescribeJobMetricLastResponse> describeJobMetricLast(DescribeJobMetricLastRequest request);

    /**
     * @param request the request parameters of DescribeJobResults  DescribeJobResultsRequest
     * @return DescribeJobResultsResponse
     */
    CompletableFuture<DescribeJobResultsResponse> describeJobResults(DescribeJobResultsRequest request);

    /**
     * @param request the request parameters of DescribeSchedulingPolicy  DescribeSchedulingPolicyRequest
     * @return DescribeSchedulingPolicyResponse
     */
    CompletableFuture<DescribeSchedulingPolicyResponse> describeSchedulingPolicy(DescribeSchedulingPolicyRequest request);

    /**
     * @param request the request parameters of GetActionPlan  GetActionPlanRequest
     * @return GetActionPlanResponse
     */
    CompletableFuture<GetActionPlanResponse> getActionPlan(GetActionPlanRequest request);

    /**
     * @param request the request parameters of GetAppVersions  GetAppVersionsRequest
     * @return GetAppVersionsResponse
     */
    CompletableFuture<GetAppVersionsResponse> getAppVersions(GetAppVersionsRequest request);

    /**
     * @param request the request parameters of GetImage  GetImageRequest
     * @return GetImageResponse
     */
    CompletableFuture<GetImageResponse> getImage(GetImageRequest request);

    /**
     * @param request the request parameters of GetJob  GetJobRequest
     * @return GetJobResponse
     */
    CompletableFuture<GetJobResponse> getJob(GetJobRequest request);

    /**
     * @param request the request parameters of GetJobRecordDuration  GetJobRecordDurationRequest
     * @return GetJobRecordDurationResponse
     */
    CompletableFuture<GetJobRecordDurationResponse> getJobRecordDuration(GetJobRecordDurationRequest request);

    /**
     * @param request the request parameters of GetJobTemplate  GetJobTemplateRequest
     * @return GetJobTemplateResponse
     */
    CompletableFuture<GetJobTemplateResponse> getJobTemplate(GetJobTemplateRequest request);

    /**
     * @param request the request parameters of GetPool  GetPoolRequest
     * @return GetPoolResponse
     */
    CompletableFuture<GetPoolResponse> getPool(GetPoolRequest request);

    /**
     * @param request the request parameters of ListActionPlanActivities  ListActionPlanActivitiesRequest
     * @return ListActionPlanActivitiesResponse
     */
    CompletableFuture<ListActionPlanActivitiesResponse> listActionPlanActivities(ListActionPlanActivitiesRequest request);

    /**
     * @param request the request parameters of ListActionPlans  ListActionPlansRequest
     * @return ListActionPlansResponse
     */
    CompletableFuture<ListActionPlansResponse> listActionPlans(ListActionPlansRequest request);

    /**
     * <b>description</b> :
     * <p>Queries the executor information of a job.</p>
     * 
     * @param request the request parameters of ListExecutorEvents  ListExecutorEventsRequest
     * @return ListExecutorEventsResponse
     */
    CompletableFuture<ListExecutorEventsResponse> listExecutorEvents(ListExecutorEventsRequest request);

    /**
     * @param request the request parameters of ListExecutors  ListExecutorsRequest
     * @return ListExecutorsResponse
     */
    CompletableFuture<ListExecutorsResponse> listExecutors(ListExecutorsRequest request);

    /**
     * @param request the request parameters of ListFirewallPolicies  ListFirewallPoliciesRequest
     * @return ListFirewallPoliciesResponse
     */
    CompletableFuture<ListFirewallPoliciesResponse> listFirewallPolicies(ListFirewallPoliciesRequest request);

    /**
     * @param request the request parameters of ListImages  ListImagesRequest
     * @return ListImagesResponse
     */
    CompletableFuture<ListImagesResponse> listImages(ListImagesRequest request);

    /**
     * <b>description</b> :
     * <p>Queries the executor information of a job.</p>
     * 
     * @param request the request parameters of ListJobExecutors  ListJobExecutorsRequest
     * @return ListJobExecutorsResponse
     */
    CompletableFuture<ListJobExecutorsResponse> listJobExecutors(ListJobExecutorsRequest request);

    /**
     * @param request the request parameters of ListJobTemplates  ListJobTemplatesRequest
     * @return ListJobTemplatesResponse
     */
    CompletableFuture<ListJobTemplatesResponse> listJobTemplates(ListJobTemplatesRequest request);

    /**
     * @param request the request parameters of ListJobs  ListJobsRequest
     * @return ListJobsResponse
     */
    CompletableFuture<ListJobsResponse> listJobs(ListJobsRequest request);

    /**
     * @param request the request parameters of ListPools  ListPoolsRequest
     * @return ListPoolsResponse
     */
    CompletableFuture<ListPoolsResponse> listPools(ListPoolsRequest request);

    /**
     * @param request the request parameters of ListSchedulingPolicies  ListSchedulingPoliciesRequest
     * @return ListSchedulingPoliciesResponse
     */
    CompletableFuture<ListSchedulingPoliciesResponse> listSchedulingPolicies(ListSchedulingPoliciesRequest request);

    /**
     * @param request the request parameters of ListTagResources  ListTagResourcesRequest
     * @return ListTagResourcesResponse
     */
    CompletableFuture<ListTagResourcesResponse> listTagResources(ListTagResourcesRequest request);

    /**
     * @param request the request parameters of ListVpcConnections  ListVpcConnectionsRequest
     * @return ListVpcConnectionsResponse
     */
    CompletableFuture<ListVpcConnectionsResponse> listVpcConnections(ListVpcConnectionsRequest request);

    /**
     * @param request the request parameters of RemoveImage  RemoveImageRequest
     * @return RemoveImageResponse
     */
    CompletableFuture<RemoveImageResponse> removeImage(RemoveImageRequest request);

    /**
     * @param request the request parameters of SynchronizeApp  SynchronizeAppRequest
     * @return SynchronizeAppResponse
     */
    CompletableFuture<SynchronizeAppResponse> synchronizeApp(SynchronizeAppRequest request);

    /**
     * @param request the request parameters of TagResources  TagResourcesRequest
     * @return TagResourcesResponse
     */
    CompletableFuture<TagResourcesResponse> tagResources(TagResourcesRequest request);

    /**
     * @param request the request parameters of UnTagResources  UnTagResourcesRequest
     * @return UnTagResourcesResponse
     */
    CompletableFuture<UnTagResourcesResponse> unTagResources(UnTagResourcesRequest request);

    /**
     * @param request the request parameters of UpdateActionPlan  UpdateActionPlanRequest
     * @return UpdateActionPlanResponse
     */
    CompletableFuture<UpdateActionPlanResponse> updateActionPlan(UpdateActionPlanRequest request);

    /**
     * @param request the request parameters of UpdateFirewallPolicy  UpdateFirewallPolicyRequest
     * @return UpdateFirewallPolicyResponse
     */
    CompletableFuture<UpdateFirewallPolicyResponse> updateFirewallPolicy(UpdateFirewallPolicyRequest request);

    /**
     * @param request the request parameters of UpdateJobRecordDuration  UpdateJobRecordDurationRequest
     * @return UpdateJobRecordDurationResponse
     */
    CompletableFuture<UpdateJobRecordDurationResponse> updateJobRecordDuration(UpdateJobRecordDurationRequest request);

    /**
     * @param request the request parameters of UpdateJobTemplate  UpdateJobTemplateRequest
     * @return UpdateJobTemplateResponse
     */
    CompletableFuture<UpdateJobTemplateResponse> updateJobTemplate(UpdateJobTemplateRequest request);

    /**
     * @param request the request parameters of UpdatePool  UpdatePoolRequest
     * @return UpdatePoolResponse
     */
    CompletableFuture<UpdatePoolResponse> updatePool(UpdatePoolRequest request);

    /**
     * @param request the request parameters of UpdateSchedulingPolicy  UpdateSchedulingPolicyRequest
     * @return UpdateSchedulingPolicyResponse
     */
    CompletableFuture<UpdateSchedulingPolicyResponse> updateSchedulingPolicy(UpdateSchedulingPolicyRequest request);

}
