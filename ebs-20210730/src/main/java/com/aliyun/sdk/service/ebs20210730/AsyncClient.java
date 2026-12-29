// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.ebs20210730;

import com.aliyun.core.utils.SdkAutoCloseable;
import com.aliyun.sdk.service.ebs20210730.models.*;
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
     * <h2>Operation description</h2>
     * <ul>
     * <li>For the regions supported by the consistency replication group feature, see <a href="https://help.aliyun.com/document_detail/314563.html">Overview of asynchronous replication for cloud disks</a>.</li>
     * <li>You can add a replication pair to a consistency replication group only if the data replication direction of the replication pair is the same as that of the consistency replication group. Specifically, the production region, production zone, disaster recovery region, and disaster recovery zone must be identical.</li>
     * <li>Both the replication pair to be added and the consistency replication group must be in the <strong>Created</strong> (<code>created</code>) or <strong>Stopped</strong> (<code>stopped</code>) state.</li>
     * <li>A single consistency replication group supports a maximum of 17 replication pairs.</li>
     * <li>After a replication pair is added to a consistency replication group, the original recovery point objective (RPO) of the replication pair becomes invalid, and the replication pair operates based on the RPO of the consistency replication group.</li>
     * </ul>
     * 
     * @param request the request parameters of AddDiskReplicaPair  AddDiskReplicaPairRequest
     * @return AddDiskReplicaPairResponse
     */
    CompletableFuture<AddDiskReplicaPairResponse> addDiskReplicaPair(AddDiskReplicaPairRequest request);

    /**
     * @param request the request parameters of ApplyLensService  ApplyLensServiceRequest
     * @return ApplyLensServiceResponse
     */
    CompletableFuture<ApplyLensServiceResponse> applyLensService(ApplyLensServiceRequest request);

    /**
     * @param request the request parameters of BindEnterpriseSnapshotPolicy  BindEnterpriseSnapshotPolicyRequest
     * @return BindEnterpriseSnapshotPolicyResponse
     */
    CompletableFuture<BindEnterpriseSnapshotPolicyResponse> bindEnterpriseSnapshotPolicy(BindEnterpriseSnapshotPolicyRequest request);

    /**
     * @param request the request parameters of CancelLensService  CancelLensServiceRequest
     * @return CancelLensServiceResponse
     */
    CompletableFuture<CancelLensServiceResponse> cancelLensService(CancelLensServiceRequest request);

    /**
     * @param request the request parameters of ChangeResourceGroup  ChangeResourceGroupRequest
     * @return ChangeResourceGroupResponse
     */
    CompletableFuture<ChangeResourceGroupResponse> changeResourceGroup(ChangeResourceGroupRequest request);

    /**
     * <b>description</b> :
     * <h2>Operation description</h2>
     * <p>This operation cleans up disaster recovery drills started on the secondary disk of a replication pair and attempts to delete the automatically created drill cloud disks.
     * Before you call this operation, prepare an asynchronous replication pair with replication started:</p>
     * <ol>
     * <li>Create a primary disk and a secondary disk. Asynchronous replication currently supports only ESSD cloud disks. You can call the CreateDisk operation of ECS to create cloud disks. The secondary disk must reside in a different region from the primary disk.</li>
     * <li>Call CreateDiskReplicaPair to create an asynchronous replication relationship by specifying the primary disk, the secondary disk, and their regions and active zones.</li>
     * <li>Call StartDiskReplicaPair to start asynchronous replication.</li>
     * <li>Call StartPairDrill to start a disaster recovery drill on the secondary disk and obtain the drill ID (DrillId) from the response.
     * After you call this operation, you can call DescribePairDrills to query the drill status.</li>
     * </ol>
     * 
     * @param request the request parameters of ClearPairDrill  ClearPairDrillRequest
     * @return ClearPairDrillResponse
     */
    CompletableFuture<ClearPairDrillResponse> clearPairDrill(ClearPairDrillRequest request);

    /**
     * <b>description</b> :
     * <h2>Operation description</h2>
     * <p>This operation cleans up disaster recovery drills started for the secondary cloud disks of a consistent replication group and attempts to delete the cloud disks resulting from automatic creation for the drills.
     * Before invoking this operation, prepare a consistent replication group with replication started:</p>
     * <ol>
     * <li>Create a primary cloud disk and a secondary cloud disk. Asynchronous replication currently supports only ESSD cloud disks. You can invoke the CreateDisk operation of ECS to create cloud disks. The secondary cloud disk must reside in a different region from the primary cloud disk.</li>
     * <li>Invoke CreateDiskReplicaPair to create an asynchronous replication relationship.</li>
     * <li>Invoke CreateDiskReplicaGroup to create a consistent replication group.</li>
     * <li>Invoke AddDiskReplicaPair to add the asynchronous replication relationship to the consistent replication group. Both the replication pair and the consistent replication group must be in the Created or Stopped state, and the data replication direction must be the same.</li>
     * <li>Invoke StartDiskReplicaGroup to start asynchronous replication for the replication pairs in the replication group.</li>
     * <li>Invoke StartReplicaGroupDrill to start disaster recovery drills for the consistent replication group and obtain the drill ID (DrillId) from the response.
     * You can invoke DescribeDiskReplicaGroups to query the replication group ID and invoke DescribeReplicaGroupDrills to query the drill ID.</li>
     * </ol>
     * 
     * @param request the request parameters of ClearReplicaGroupDrill  ClearReplicaGroupDrillRequest
     * @return ClearReplicaGroupDrillResponse
     */
    CompletableFuture<ClearReplicaGroupDrillResponse> clearReplicaGroupDrill(ClearReplicaGroupDrillRequest request);

    /**
     * @param request the request parameters of CreateApp  CreateAppRequest
     * @return CreateAppResponse
     */
    CompletableFuture<CreateAppResponse> createApp(CreateAppRequest request);

    /**
     * <b>description</b> :
     * <h2>Operation description</h2>
     * <ul>
     * <li>A dedicated block storage cluster is a block storage service that is physically isolated from other public cloud block storage clusters. The owner has exclusive access to all resources in the cluster.&lt;props=&quot;china&quot;&gt;For more information, see <a href="https://help.aliyun.com/document_detail/208883.html">What is a dedicated block storage cluster?</a>.</li>
     * <li>Cloud disks created in a dedicated block storage cluster can only be mounted to ECS instances in the same zone. Before you create a dedicated block storage cluster, plan the region and zone to which the resources belong.</li>
     * <li>Dedicated block storage clusters are divided into basic and premium types. When you create a cluster, select the appropriate cluster performance type based on your actual needs.</li>
     * <li>Creating a dedicated block storage cluster incurs fees.&lt;props=&quot;china&quot;&gt;For more information, see <a href="https://help.aliyun.com/document_detail/208884.html">Billing</a>.</li>
     * </ul>
     * 
     * @param request the request parameters of CreateDedicatedBlockStorageCluster  CreateDedicatedBlockStorageClusterRequest
     * @return CreateDedicatedBlockStorageClusterResponse
     */
    CompletableFuture<CreateDedicatedBlockStorageClusterResponse> createDedicatedBlockStorageCluster(CreateDedicatedBlockStorageClusterRequest request);

    /**
     * <b>description</b> :
     * <h2>Operation description</h2>
     * <p>This operation creates a performance diagnostics report (DiagnoseType set to Performance) for an existing cloud disk.
     * The diagnostic target is specified by ResourceType and ResourceId: set ResourceType to Disk and pass the cloud disk ID to ResourceId. You can create a cloud disk by calling the CreateDisk operation of ECS, and query the cloud disk ID by calling the DescribeDisks operation of ECS.
     * ResourceId and ResourceType must be specified at the same time. If you specify only DiagnoseType and the region ID without specifying these two parameters, the operation returns InvalidParameter.Conflict. You can query the generated diagnostic report by calling the DescribeDiagnoseReport operation.</p>
     * 
     * @param request the request parameters of CreateDiagnoseReport  CreateDiagnoseReportRequest
     * @return CreateDiagnoseReportResponse
     */
    CompletableFuture<CreateDiagnoseReportResponse> createDiagnoseReport(CreateDiagnoseReportRequest request);

    /**
     * @param request the request parameters of CreateDiskPool  CreateDiskPoolRequest
     * @return CreateDiskPoolResponse
     */
    CompletableFuture<CreateDiskPoolResponse> createDiskPool(CreateDiskPoolRequest request);

    /**
     * <b>description</b> :
     * <h2>Operation description</h2>
     * <p>Consistent replication groups allow you to centrally manage and operate asynchronous replication across multiple cloud disks in disaster recovery scenarios for business systems. They also ensure that data on multiple cloud disks within the same replication group can be restored to the same point in time, providing instance-level or multi-instance-level disaster recovery protection.
     * When you create a consistent replication group, take note of the following items:</p>
     * <ul>
     * <li>For the regions where consistent replication groups are supported, see <a href="https://help.aliyun.com/document_detail/314563.html">Overview of asynchronous replication for cloud disks</a>.</li>
     * <li>Consistent replication groups support asynchronous disaster recovery across zones within the same region or across regions.</li>
     * <li>You can add a replication pair to a consistent replication group only if the data replication direction of the replication pair is the same as that of the consistent replication group. This means the production region, production zone, disaster recovery region, and disaster recovery zone must be identical.</li>
     * <li>After a replication pair is added to a consistent replication group, the original recovery point objective (RPO) of the replication pair becomes invalid, and replication is performed based on the RPO of the consistent replication group.</li>
     * </ul>
     * 
     * @param request the request parameters of CreateDiskReplicaGroup  CreateDiskReplicaGroupRequest
     * @return CreateDiskReplicaGroupResponse
     */
    CompletableFuture<CreateDiskReplicaGroupResponse> createDiskReplicaGroup(CreateDiskReplicaGroupRequest request);

    /**
     * <b>description</b> :
     * <h2>Operation description</h2>
     * <p>&lt;props=&quot;china&quot;&gt;Asynchronous replication for cloud disks is a feature that implements cross-region data protection based on the data replication capability of block storage. This feature allows you to asynchronously replicate data from one cloud disk to another cloud disk in a different region to implement cross-region disaster recovery and backup for stored data. You can use this feature to build disaster recovery capabilities for critical workloads, protect database data, and improve business continuity. For more information about the precautions and billing of this feature, see <a href="https://help.aliyun.com/document_detail/314563.html">Asynchronous replication overview</a>. In addition, the asynchronous replication feature charges bandwidth fees based on the subscription billing method and also supports charging traffic fees to the payer based on the pay-as-you-go billing method.
     * &lt;props=&quot;intl&quot;&gt;Asynchronous replication for cloud disks is a feature that implements cross-region data protection based on the data replication capability of block storage. This feature allows you to asynchronously replicate data from one cloud disk to another cloud disk in a different region to implement cross-region disaster recovery and backup for stored data. You can use this feature to build disaster recovery capabilities for critical workloads, protect database data, and improve business continuity. In addition, the asynchronous replication feature charges bandwidth fees based on the subscription billing method.
     * Currently, the asynchronous replication feature supports only Enhanced SSDs (ESSDs), and cloud disk features are subject to certain limits.
     * Before you create an asynchronous replication relationship, take note of the following items:</p>
     * <ul>
     * <li>The source cloud disk (primary disk in the replication relationship) that requires disaster recovery is prepared, and the destination cloud disk (secondary disk in the replication relationship) is created. You can call the <a href="https://help.aliyun.com/document_detail/25513.html">CreateDisk</a> operation to create a cloud disk.</li>
     * <li>The region of the secondary disk must be different from that of the primary disk. For more information about the regions supported by the asynchronous replication feature, see <a href="https://help.aliyun.com/document_detail/314563.html">Asynchronous replication overview</a>.</li>
     * <li>Calling this operation only creates an asynchronous replication relationship between the primary and secondary disks. After the relationship is created, you must call the <a href="https://help.aliyun.com/document_detail/354205.html">StartDiskReplicaPair</a> operation to activate the asynchronous replication feature. This enables cross-region asynchronous replication of data from the primary disk to the secondary disk on a periodic basis.</li>
     * </ul>
     * 
     * @param request the request parameters of CreateDiskReplicaPair  CreateDiskReplicaPairRequest
     * @return CreateDiskReplicaPairResponse
     */
    CompletableFuture<CreateDiskReplicaPairResponse> createDiskReplicaPair(CreateDiskReplicaPairRequest request);

    /**
     * @param request the request parameters of CreateEnterpriseSnapshotPolicy  CreateEnterpriseSnapshotPolicyRequest
     * @return CreateEnterpriseSnapshotPolicyResponse
     */
    CompletableFuture<CreateEnterpriseSnapshotPolicyResponse> createEnterpriseSnapshotPolicy(CreateEnterpriseSnapshotPolicyRequest request);

    /**
     * @param request the request parameters of DeleteApp  DeleteAppRequest
     * @return DeleteAppResponse
     */
    CompletableFuture<DeleteAppResponse> deleteApp(DeleteAppRequest request);

    /**
     * @param request the request parameters of DeleteDiskPool  DeleteDiskPoolRequest
     * @return DeleteDiskPoolResponse
     */
    CompletableFuture<DeleteDiskPoolResponse> deleteDiskPool(DeleteDiskPoolRequest request);

    /**
     * <b>description</b> :
     * <h2>Operation description</h2>
     * <ul>
     * <li>For the regions supported by the consistency replication group feature, see <a href="https://help.aliyun.com/document_detail/314563.html">Overview of asynchronous replication for cloud disks</a>.</li>
     * <li>Before deleting a consistency replication group, ensure that all replication pairs are removed from the group.</li>
     * <li>The consistency replication group must be in the <strong>Created</strong> (<code>created</code>), <strong>Creation Failed</strong> (<code>create_failed</code>), <strong>Stopped</strong> (<code>stopped</code>), <strong>Failover Completed</strong> (<code>failovered</code>), <strong>Deleting</strong> (<code>deleting</code>), <strong>Deletion Failed</strong> (<code>delete_failed</code>), or <strong>Invalid</strong> (<code>invalid</code>) state.</li>
     * </ul>
     * 
     * @param request the request parameters of DeleteDiskReplicaGroup  DeleteDiskReplicaGroupRequest
     * @return DeleteDiskReplicaGroupResponse
     */
    CompletableFuture<DeleteDiskReplicaGroupResponse> deleteDiskReplicaGroup(DeleteDiskReplicaGroupRequest request);

    /**
     * <b>description</b> :
     * <h2>Operation description</h2>
     * <ul>
     * <li>For the regions supported by the asynchronous replication feature, see <a href="https://help.aliyun.com/document_detail/314563.html">Overview of cloud disk asynchronous replication</a>.</li>
     * <li>You can delete an asynchronous replication relationship only when it is in the <strong>Stopped</strong> (<code>stopped</code>), <strong>Invalid</strong> (<code>invalid</code>), or <strong>Failovered</strong> (<code>failovered</code>) state. Deleting an asynchronous replication relationship removes only the relationship. The cloud disk resources corresponding to the primary and secondary disks are retained.</li>
     * <li>You must perform the deletion operation in the region where the primary disk resides. After the asynchronous replication relationship is deleted, the restrictions on the primary and secondary disks are lifted. For example, you can perform operations such as mounting, reading, writing, and resizing on the secondary disk.</li>
     * </ul>
     * 
     * @param request the request parameters of DeleteDiskReplicaPair  DeleteDiskReplicaPairRequest
     * @return DeleteDiskReplicaPairResponse
     */
    CompletableFuture<DeleteDiskReplicaPairResponse> deleteDiskReplicaPair(DeleteDiskReplicaPairRequest request);

    /**
     * @param request the request parameters of DeleteEnterpriseSnapshotPolicy  DeleteEnterpriseSnapshotPolicyRequest
     * @return DeleteEnterpriseSnapshotPolicyResponse
     */
    CompletableFuture<DeleteEnterpriseSnapshotPolicyResponse> deleteEnterpriseSnapshotPolicy(DeleteEnterpriseSnapshotPolicyRequest request);

    /**
     * <b>description</b> :
     * <h2>Operation description</h2>
     * <p>Queries the tag keys and values of the cloud disks and snapshots contained in user-defined applications. You can use filterTagKey to narrow the query scope.</p>
     * 
     * @param request the request parameters of DescribeApps  DescribeAppsRequest
     * @return DescribeAppsResponse
     */
    CompletableFuture<DescribeAppsResponse> describeApps(DescribeAppsRequest request);

    /**
     * <b>description</b> :
     * <ul>
     * <li>You can use one of the following methods to view the returned data:<ul>
     * <li>Method 1: Set the query token by using <code>NextToken</code>. The value is the <code>NextToken</code> parameter value returned from the previous call to DescribeDisks. Then, set the maximum number of entries per page by using <code>MaxResults</code>.</li>
     * <li>Method 2: Set the number of entries per page by using <code>PageSize</code>, and then set the page number by using <code>PageNumber</code>.
     * You can use only one of the preceding methods. Use Method 1 when a large number of entries are returned. If <code>NextToken</code> is specified, the <code>PageSize</code> and <code>PageNumber</code> request parameters become invalid, and the <code>TotalCount</code> value in the response is invalid.</li>
     * </ul>
     * </li>
     * <li>A cloud disk with the multi-attach feature enabled can be attached to multiple instances. You can view all attachment information of the cloud disk based on the <code>Attachment</code> list in the response.
     * When you invoke API operations by using Cloud Assistant CLI, request parameter values of different data types must meet format requirements. For more information, see <a href="https://help.aliyun.com/document_detail/110340.html">CLI parameter formats</a>.</li>
     * </ul>
     * 
     * @param request the request parameters of DescribeDedicatedBlockStorageClusterDisks  DescribeDedicatedBlockStorageClusterDisksRequest
     * @return DescribeDedicatedBlockStorageClusterDisksResponse
     */
    CompletableFuture<DescribeDedicatedBlockStorageClusterDisksResponse> describeDedicatedBlockStorageClusterDisks(DescribeDedicatedBlockStorageClusterDisksRequest request);

    /**
     * <b>description</b> :
     * <h2>Operation description</h2>
     * <blockquote>
     * <p>The dedicated block storage cluster feature is currently supported in the China (Heyuan), Indonesia (Jakarta), and China (Shenzhen) regions.</p>
     * </blockquote>
     * <ul>
     * <li>Request parameters act as filters and use the logical AND operator. If a parameter is empty, the filter does not take effect.</li>
     * <li>When performing a paging query, we recommend that you use the MaxResults and NextToken parameters. Instructions: When querying the first page of a paging query, you only need to configure the Settings for MaxResults to limit the number of returned entries. The NextToken value in the response serves as the token for querying subsequent pages. When querying subsequent pages, set the NextToken parameter to the NextToken value obtained from the previous response, and configure the Settings for MaxResults to limit the number of returned entries.</li>
     * </ul>
     * 
     * @param request the request parameters of DescribeDedicatedBlockStorageClusters  DescribeDedicatedBlockStorageClustersRequest
     * @return DescribeDedicatedBlockStorageClustersResponse
     */
    CompletableFuture<DescribeDedicatedBlockStorageClustersResponse> describeDedicatedBlockStorageClusters(DescribeDedicatedBlockStorageClustersRequest request);

    /**
     * @param request the request parameters of DescribeDiagnoseReport  DescribeDiagnoseReportRequest
     * @return DescribeDiagnoseReportResponse
     */
    CompletableFuture<DescribeDiagnoseReportResponse> describeDiagnoseReport(DescribeDiagnoseReportRequest request);

    /**
     * <b>description</b> :
     * <h2>Operation description</h2>
     * <ul>
     * <li>A single query returns a maximum of 400 data entries. The value of <code>(EndTime - StartTime) / Period</code> cannot exceed 400.</li>
     * <li>A single query can retrieve monitoring data from the last three days. The time specified by <code>StartTime</code> cannot be more than three days earlier than the current time.</li>
     * </ul>
     * 
     * @param request the request parameters of DescribeDiskMonitorData  DescribeDiskMonitorDataRequest
     * @return DescribeDiskMonitorDataResponse
     */
    CompletableFuture<DescribeDiskMonitorDataResponse> describeDiskMonitorData(DescribeDiskMonitorDataRequest request);

    /**
     * <b>description</b> :
     * <h2>Description</h2>
     * <p>To perform a paged query, you can use the MaxResults and NextToken parameters.
     * When you query the first page, set <code>MaxResults</code> to specify the number of entries to return. The <code>NextToken</code> value in the response is the token used to query subsequent pages. To query a subsequent page, set <code>NextToken</code> to the value from the previous response and set MaxResults to specify the number of entries for the current page.</p>
     * 
     * @param request the request parameters of DescribeDiskReplicaGroups  DescribeDiskReplicaGroupsRequest
     * @return DescribeDiskReplicaGroupsResponse
     */
    CompletableFuture<DescribeDiskReplicaGroupsResponse> describeDiskReplicaGroups(DescribeDiskReplicaGroupsRequest request);

    /**
     * @param request the request parameters of DescribeDiskReplicaPairProgress  DescribeDiskReplicaPairProgressRequest
     * @return DescribeDiskReplicaPairProgressResponse
     */
    CompletableFuture<DescribeDiskReplicaPairProgressResponse> describeDiskReplicaPairProgress(DescribeDiskReplicaPairProgressRequest request);

    /**
     * <b>description</b> :
     * <h2>Description</h2>
     * <ul>
     * <li>For information about the regions that support asynchronous replication, see <a href="https://help.aliyun.com/document_detail/314563.html">Overview of asynchronous replication for disks</a>.</li>
     * <li>If the primary or secondary disk of an asynchronous replication pair is in the specified region, the query returns information about that replication pair.</li>
     * <li>To perform a paged query, use the MaxResults and NextToken parameters. For the first page, set MaxResults to limit the number of entries returned. The <code>NextToken</code> value in the response is the token for the next page. For subsequent pages, set <code>NextToken</code> to the value from the previous response and set <code>MaxResults</code> to limit the number of entries.</li>
     * </ul>
     * 
     * @param request the request parameters of DescribeDiskReplicaPairs  DescribeDiskReplicaPairsRequest
     * @return DescribeDiskReplicaPairsResponse
     */
    CompletableFuture<DescribeDiskReplicaPairsResponse> describeDiskReplicaPairs(DescribeDiskReplicaPairsRequest request);

    /**
     * @param request the request parameters of DescribeEnterpriseSnapshotPolicy  DescribeEnterpriseSnapshotPolicyRequest
     * @return DescribeEnterpriseSnapshotPolicyResponse
     */
    CompletableFuture<DescribeEnterpriseSnapshotPolicyResponse> describeEnterpriseSnapshotPolicy(DescribeEnterpriseSnapshotPolicyRequest request);

    /**
     * @param request the request parameters of DescribeEvents  DescribeEventsRequest
     * @return DescribeEventsResponse
     */
    CompletableFuture<DescribeEventsResponse> describeEvents(DescribeEventsRequest request);

    /**
     * @param request the request parameters of DescribeLensMonitorDisks  DescribeLensMonitorDisksRequest
     * @return DescribeLensMonitorDisksResponse
     */
    CompletableFuture<DescribeLensMonitorDisksResponse> describeLensMonitorDisks(DescribeLensMonitorDisksRequest request);

    /**
     * @param request the request parameters of DescribeLensServiceStatus  DescribeLensServiceStatusRequest
     * @return DescribeLensServiceStatusResponse
     */
    CompletableFuture<DescribeLensServiceStatusResponse> describeLensServiceStatus(DescribeLensServiceStatusRequest request);

    /**
     * @param request the request parameters of DescribeMetricData  DescribeMetricDataRequest
     * @return DescribeMetricDataResponse
     */
    CompletableFuture<DescribeMetricDataResponse> describeMetricData(DescribeMetricDataRequest request);

    /**
     * @param request the request parameters of DescribePairDrills  DescribePairDrillsRequest
     * @return DescribePairDrillsResponse
     */
    CompletableFuture<DescribePairDrillsResponse> describePairDrills(DescribePairDrillsRequest request);

    /**
     * @param request the request parameters of DescribeRegions  DescribeRegionsRequest
     * @return DescribeRegionsResponse
     */
    CompletableFuture<DescribeRegionsResponse> describeRegions(DescribeRegionsRequest request);

    /**
     * @param request the request parameters of DescribeReplicaGroupDrills  DescribeReplicaGroupDrillsRequest
     * @return DescribeReplicaGroupDrillsResponse
     */
    CompletableFuture<DescribeReplicaGroupDrillsResponse> describeReplicaGroupDrills(DescribeReplicaGroupDrillsRequest request);

    /**
     * @param request the request parameters of DescribeSolutionInstanceConfiguration  DescribeSolutionInstanceConfigurationRequest
     * @return DescribeSolutionInstanceConfigurationResponse
     */
    CompletableFuture<DescribeSolutionInstanceConfigurationResponse> describeSolutionInstanceConfiguration(DescribeSolutionInstanceConfigurationRequest request);

    /**
     * <b>description</b> :
     * <h2>Interface Description</h2>
     * <p>Query the tag key-value pairs of user\&quot;s cloud disk and snapshot. The search scope can be narrowed down by using filterTagKey.</p>
     * 
     * @param request the request parameters of DescribeUserTagKeys  DescribeUserTagKeysRequest
     * @return DescribeUserTagKeysResponse
     */
    CompletableFuture<DescribeUserTagKeysResponse> describeUserTagKeys(DescribeUserTagKeysRequest request);

    /**
     * <b>description</b> :
     * <h2>Interface Description</h2>
     * <blockquote>
     * <p>The dedicated block storage cluster feature is currently supported in the following regions: South China 2 (Heyuan), Indonesia (Jakarta), and South China 1 (Shenzhen).</p>
     * </blockquote>
     * <ul>
     * <li>The request parameters act as a filter, with a logical AND relationship. If any parameter is empty, the filter does not take effect.</li>
     * <li>For paginated queries, it is recommended to use the MaxResults and NextToken parameters. Usage instructions: When querying the first page, set only MaxResults to limit the number of returned entries. The NextToken in the response will serve as the token for querying subsequent pages. When querying subsequent pages, set the NextToken parameter to the value obtained from the previous response, and set MaxResults to limit the number of returned entries.</li>
     * </ul>
     * 
     * @param request the request parameters of DescribeUserTagValues  DescribeUserTagValuesRequest
     * @return DescribeUserTagValuesResponse
     */
    CompletableFuture<DescribeUserTagValuesResponse> describeUserTagValues(DescribeUserTagValuesRequest request);

    /**
     * <b>description</b> :
     * <h2><a href="#"></a>Usage notes</h2>
     * <ul>
     * <li>For information about the regions in which the replication pair-consistent group feature is available, see <a href="https://help.aliyun.com/document_detail/314563.html">Overview</a>.</li>
     * <li>The replication pair-consistent group must be in the <strong>One-time Syncing</strong> (<code>manual_syncing</code>), <strong>Syncing</strong> (<code>syncing</code>), <strong>Normal</strong> (<code>normal</code>), <strong>Stopping</strong> (<code>stopping</code>), <strong>Stop Failed</strong> (<code>stop_failed</code>), <strong>Stopped</strong> (<code>stopped</code>), <strong>In Failover</strong> (<code>failovering</code>), <strong>Failover Failed</strong> (<code>failover_failed</code>), or <strong>Failovered</strong> (<code>failovered</code>) state.</li>
     * <li>After a failover is performed, the replication pair-consistent group enters the <strong>Failovered</strong> (<code>failovered</code>) state.</li>
     * <li>Before you perform a failover, make sure that the first full data synchronization is completed between the primary site and secondary site.</li>
     * </ul>
     * 
     * @param request the request parameters of FailoverDiskReplicaGroup  FailoverDiskReplicaGroupRequest
     * @return FailoverDiskReplicaGroupResponse
     */
    CompletableFuture<FailoverDiskReplicaGroupResponse> failoverDiskReplicaGroup(FailoverDiskReplicaGroupRequest request);

    /**
     * <b>description</b> :
     * <h2><a href="#"></a>Usage notes</h2>
     * <ul>
     * <li>For information about the regions in which async replication is available, see <a href="https://help.aliyun.com/document_detail/314563.html">Overview</a>.</li>
     * <li>The replication pair for which you want to enable failover cannot be in the <strong>Invalid</strong> (<code>invalid</code>) or <strong>Deleted</strong> (<code>deleted</code>) state.</li>
     * <li>After a failover is performed, the replication pair enters the <strong>Failovered</strong> (<code>failovered</code>) state.</li>
     * </ul>
     * 
     * @param request the request parameters of FailoverDiskReplicaPair  FailoverDiskReplicaPairRequest
     * @return FailoverDiskReplicaPairResponse
     */
    CompletableFuture<FailoverDiskReplicaPairResponse> failoverDiskReplicaPair(FailoverDiskReplicaPairRequest request);

    /**
     * @param request the request parameters of GetDiskPool  GetDiskPoolRequest
     * @return GetDiskPoolResponse
     */
    CompletableFuture<GetDiskPoolResponse> getDiskPool(GetDiskPoolRequest request);

    /**
     * @param request the request parameters of GetReport  GetReportRequest
     * @return GetReportResponse
     */
    CompletableFuture<GetReportResponse> getReport(GetReportRequest request);

    /**
     * @param request the request parameters of ListDiskPools  ListDiskPoolsRequest
     * @return ListDiskPoolsResponse
     */
    CompletableFuture<ListDiskPoolsResponse> listDiskPools(ListDiskPoolsRequest request);

    /**
     * @param request the request parameters of ListReplicaEdgeSupported  ListReplicaEdgeSupportedRequest
     * @return ListReplicaEdgeSupportedResponse
     */
    CompletableFuture<ListReplicaEdgeSupportedResponse> listReplicaEdgeSupported(ListReplicaEdgeSupportedRequest request);

    /**
     * @param request the request parameters of ListReports  ListReportsRequest
     * @return ListReportsResponse
     */
    CompletableFuture<ListReportsResponse> listReports(ListReportsRequest request);

    /**
     * <b>description</b> :
     * <h2>Operation description</h2>
     * <p>Specify at least one of the following parameters in the request to identify the resources to query:</p>
     * <ul>
     * <li><code>ResourceId.N</code></li>
     * <li><code>Tag.N</code> (<code>Tag.N.Key</code> and <code>Tag.N.Value</code>)
     * If you specify both <code>Tag.N</code> and <code>ResourceId.N</code>, the response includes only the EBS resources that meet both conditions.</li>
     * </ul>
     * 
     * @param request the request parameters of ListTagResources  ListTagResourcesRequest
     * @return ListTagResourcesResponse
     */
    CompletableFuture<ListTagResourcesResponse> listTagResources(ListTagResourcesRequest request);

    /**
     * @param request the request parameters of ModifyApp  ModifyAppRequest
     * @return ModifyAppResponse
     */
    CompletableFuture<ModifyAppResponse> modifyApp(ModifyAppRequest request);

    /**
     * <b>description</b> :
     * <p>You can call this operation to modify the information of a dedicated block storage cluster. The information includes the name and description of the cluster.</p>
     * 
     * @param request the request parameters of ModifyDedicatedBlockStorageClusterAttribute  ModifyDedicatedBlockStorageClusterAttributeRequest
     * @return ModifyDedicatedBlockStorageClusterAttributeResponse
     */
    CompletableFuture<ModifyDedicatedBlockStorageClusterAttributeResponse> modifyDedicatedBlockStorageClusterAttribute(ModifyDedicatedBlockStorageClusterAttributeRequest request);

    /**
     * @param request the request parameters of ModifyDiskPoolAttribute  ModifyDiskPoolAttributeRequest
     * @return ModifyDiskPoolAttributeResponse
     */
    CompletableFuture<ModifyDiskPoolAttributeResponse> modifyDiskPoolAttribute(ModifyDiskPoolAttributeRequest request);

    /**
     * <b>description</b> :
     * <h2>Operation description</h2>
     * <ul>
     * <li>For the regions supported by the replication group feature, see <a href="https://help.aliyun.com/document_detail/314563.html">Overview of asynchronous replication for cloud disks</a>.</li>
     * <li>The replication group must be in the <strong>Created</strong> (<code>created</code>) or <strong>Stopped</strong> (<code>stopped</code>) state.</li>
     * </ul>
     * 
     * @param request the request parameters of ModifyDiskReplicaGroup  ModifyDiskReplicaGroupRequest
     * @return ModifyDiskReplicaGroupResponse
     */
    CompletableFuture<ModifyDiskReplicaGroupResponse> modifyDiskReplicaGroup(ModifyDiskReplicaGroupRequest request);

    /**
     * <b>description</b> :
     * <h2>Description</h2>
     * <ul>
     * <li>For information about the regions that support the asynchronous replication feature, see <a href="https://help.aliyun.com/document_detail/314563.html">Overview of asynchronous replication</a>.</li>
     * <li>You can modify the name or description of a replication pair only when the pair is in the <strong>Created</strong> (<code>created</code>) or <strong>Stopped</strong> (<code>stopped</code>) state.</li>
     * </ul>
     * 
     * @param request the request parameters of ModifyDiskReplicaPair  ModifyDiskReplicaPairRequest
     * @return ModifyDiskReplicaPairResponse
     */
    CompletableFuture<ModifyDiskReplicaPairResponse> modifyDiskReplicaPair(ModifyDiskReplicaPairRequest request);

    /**
     * @param request the request parameters of QueryDedicatedBlockStorageClusterDiskThroughputStatus  QueryDedicatedBlockStorageClusterDiskThroughputStatusRequest
     * @return QueryDedicatedBlockStorageClusterDiskThroughputStatusResponse
     */
    CompletableFuture<QueryDedicatedBlockStorageClusterDiskThroughputStatusResponse> queryDedicatedBlockStorageClusterDiskThroughputStatus(QueryDedicatedBlockStorageClusterDiskThroughputStatusRequest request);

    /**
     * <b>description</b> :
     * <p>Period is the interval between returned data points. If Period is set to 60 (minute interval), a maximum of 1,440 data points are returned. If Period is set to 3600 (hour interval), a maximum of 744 data points are returned. If Period is set to 86400 (day interval), a maximum of 366 data points are returned.</p>
     * 
     * @param request the request parameters of QueryDedicatedBlockStorageClusterInventoryData  QueryDedicatedBlockStorageClusterInventoryDataRequest
     * @return QueryDedicatedBlockStorageClusterInventoryDataResponse
     */
    CompletableFuture<QueryDedicatedBlockStorageClusterInventoryDataResponse> queryDedicatedBlockStorageClusterInventoryData(QueryDedicatedBlockStorageClusterInventoryDataRequest request);

    /**
     * <b>description</b> :
     * <h2><a href="#"></a>Usage notes</h2>
     * <ul>
     * <li>For information about the regions in which the replication pair-consistent group feature is available, see <a href="https://help.aliyun.com/document_detail/314563.html">Overview</a>.</li>
     * <li>The replication pair-consistent group from which you want to remove a replication pair must be in the <strong>Created</strong> (<code>created</code>), <strong>Stopped</strong> (<code>stopped</code>), or <strong>Invalid</strong> (<code>invalid</code>) state.</li>
     * </ul>
     * 
     * @param request the request parameters of RemoveDiskReplicaPair  RemoveDiskReplicaPairRequest
     * @return RemoveDiskReplicaPairResponse
     */
    CompletableFuture<RemoveDiskReplicaPairResponse> removeDiskReplicaPair(RemoveDiskReplicaPairRequest request);

    /**
     * <b>description</b> :
     * <h2>Operation description</h2>
     * <ul>
     * <li>For the regions supported by the consistent replication group feature, refer to <a href="https://help.aliyun.com/document_detail/314563.html">Overview of cloud disk asynchronous replication</a>.</li>
     * <li>The consistent replication group must be in the <strong>Fault switch completed</strong> (<code>failovered</code>) state. You can invoke the <code>FailoverDiskReplicaGroup</code> operation to enable the fault switch feature.</li>
     * <li>If the consistent replication group is not in the <code>failovered</code> state, you must complete the following prerequisite operations in order before you invoke this operation:<ol>
     * <li>Invoke the ECS CreateDisk operation to create a primary cloud disk and a secondary cloud disk. Asynchronous replication currently supports only ESSD standard SSDs, and the secondary cloud disk must reside in a different region from the primary cloud disk.</li>
     * <li>Invoke the CreateDiskReplicaPair operation to create an asynchronous replication relationship for the two cloud disks.</li>
     * <li>Invoke the AddDiskReplicaPair operation to add the replication pair to the consistent replication group. Both the replication pair and the consistent replication group must be in the <strong>Created</strong> (<code>created</code>) or <strong>Stopped</strong> (<code>stopped</code>) state, and the data replication direction must be the same.</li>
     * <li>Invoke the StartDiskReplicaGroup operation to start asynchronous replication and wait for the initial data synchronization to complete.</li>
     * <li>Invoke the FailoverDiskReplicaGroup operation to execute a fault switch and transition the consistent replication group to the <strong>Fault switch completed</strong> (<code>failovered</code>) state.
     * You can check the Status field returned by <a href="https://help.aliyun.com/document_detail/426614.html">DescribeDiskReplicaGroups</a> to confirm whether the current state has reached <code>failovered</code>.</li>
     * </ol>
     * </li>
     * <li>Before reverse replication, the primary cloud disk at the production site must be uninstalled from its associated ECS instance, meaning it must be in the unmounted state. You can invoke the <a href="https://help.aliyun.com/document_detail/25516.html">DetachDisk</a> operation to uninstall the cloud disk.</li>
     * <li>After you enable the reverse replication feature, you must invoke the <code>StartDiskReplicaGroup</code> operation again to start asynchronous replication before data can be replicated from cloud disks at the original disaster recovery site to cloud disks at the original production site.</li>
     * <li>By changing the Settings of the ReverseReplicate parameter to false, you can cancel the <strong>Fault switch completed</strong> (<code>failovered</code>) state and restore the original replication direction.</li>
     * </ul>
     * 
     * @param request the request parameters of ReprotectDiskReplicaGroup  ReprotectDiskReplicaGroupRequest
     * @return ReprotectDiskReplicaGroupResponse
     */
    CompletableFuture<ReprotectDiskReplicaGroupResponse> reprotectDiskReplicaGroup(ReprotectDiskReplicaGroupRequest request);

    /**
     * <b>description</b> :
     * <h2><a href="#"></a>Usage notes</h2>
     * <ul>
     * <li>For information about the regions in which async replication is available, see <a href="https://help.aliyun.com/document_detail/314563.html">Overview</a>.</li>
     * <li>The replication pair for which you want to enable reverse replication must be in the <strong>Failovered</strong> (<code>failovered</code>) state. You can call the <a href="https://help.aliyun.com/document_detail/354358.html">FailoverDiskReplicaPair</a> operation to enable failover.</li>
     * <li>The primary disk must be detached from its associated Elastic Compute Service (ECS) instance and is in the Unattached state. You can call the <a href="https://help.aliyun.com/document_detail/25516.html">DetachDisk</a> operation to detach the disk.</li>
     * <li>After you enable reverse replication, you must call the <a href="https://help.aliyun.com/document_detail/354205.html">StartDiskReplicaPair</a> operation again to activate the replication pair before data can be replicated from the original secondary disk to the original primary disk.</li>
     * <li>You can set the ReverseReplicate parameter to false to cancel the <strong>Failovered</strong> (<code>failovered</code>) state and restore the original replication direction.</li>
     * </ul>
     * 
     * @param request the request parameters of ReprotectDiskReplicaPair  ReprotectDiskReplicaPairRequest
     * @return ReprotectDiskReplicaPairResponse
     */
    CompletableFuture<ReprotectDiskReplicaPairResponse> reprotectDiskReplicaPair(ReprotectDiskReplicaPairRequest request);

    /**
     * <b>description</b> :
     * <p>接口限制：</p>
     * <ul>
     * <li>吞吐下限：取值范围：60
     * ~ 单盘最大吞吐量；更多信息，请参见<a href="https://help.aliyun.com/document_detail/25382.html">云盘性能</a>。</li>
     * <li>吞吐上限：受限于<a href="https://help.aliyun.com/document_detail/368372.html">AutoPL云盘</a>规格限制。</li>
     * <li>云盘限制：规格AutoPL，是running状态的弹性型专属存储集群下的云盘，云盘状态需要是 In_use（使用中）或者Available（待挂载）。</li>
     * </ul>
     * 
     * @param request the request parameters of SetDedicatedBlockStorageClusterDiskThroughput  SetDedicatedBlockStorageClusterDiskThroughputRequest
     * @return SetDedicatedBlockStorageClusterDiskThroughputResponse
     */
    CompletableFuture<SetDedicatedBlockStorageClusterDiskThroughputResponse> setDedicatedBlockStorageClusterDiskThroughput(SetDedicatedBlockStorageClusterDiskThroughputRequest request);

    /**
     * <b>description</b> :
     * <h2>Operation description</h2>
     * <ul>
     * <li>For the regions where the replication pair-consistent group feature is supported, refer to <a href="https://help.aliyun.com/document_detail/314563.html">Overview of asynchronous replication for cloud disks</a>.</li>
     * <li>When you use automatic synchronization (that is, the <code>OneShot</code> setting is <code>false</code>), the replication pair-consistent group must be in the <strong>Created</strong> (<code>created</code>), <strong>Synchronizing</strong> (<code>syncing</code>), <strong>Normal</strong> (<code>normal</code>), or <strong>Stopped</strong> (<code>stopped</code>) state.</li>
     * <li>When you use single synchronization (that is, the <code>OneShot</code> setting is <code>true</code>), the replication pair-consistent group must be in the <strong>Created</strong> (<code>created</code>), <strong>Manual synchronizing</strong> (<code>manual_syncing</code>), or <strong>Stopped</strong> (<code>stopped</code>) state. The interval between two single synchronization operations must be greater than half of the RPO.</li>
     * <li>After a replication pair-consistent group is started, the system automatically performs the first asynchronous replication operation. During this operation, the replication pair-consistent group is in the <strong>Initial synchronizing</strong> (<code>initial_syncing</code>) state, and the system performs data replication to copy all data from the primary cloud disk to the secondary cloud disk.</li>
     * </ul>
     * 
     * @param request the request parameters of StartDiskReplicaGroup  StartDiskReplicaGroupRequest
     * @return StartDiskReplicaGroupResponse
     */
    CompletableFuture<StartDiskReplicaGroupResponse> startDiskReplicaGroup(StartDiskReplicaGroupRequest request);

    /**
     * <b>description</b> :
     * <h2><a href="#"></a>Usage notes</h2>
     * <ul>
     * <li>For information about the regions in which async replication is available, see <a href="https://help.aliyun.com/document_detail/314563.html">Overview</a>.</li>
     * <li>Only replication pairs that are in the <strong>Created</strong> (<code>created</code>) or <strong>Stopped</strong> (<code>stopped</code>) state can be activated.</li>
     * <li>After a replication pair is activated, it enters the <strong>Initial Syncing</strong> (<code>initial_syncing</code>) state and the system performs the first asynchronous replication to replicate all data from the primary disk to the secondary disk.</li>
     * </ul>
     * 
     * @param request the request parameters of StartDiskReplicaPair  StartDiskReplicaPairRequest
     * @return StartDiskReplicaPairResponse
     */
    CompletableFuture<StartDiskReplicaPairResponse> startDiskReplicaPair(StartDiskReplicaPairRequest request);

    /**
     * <b>description</b> :
     * <p>After the disaster recovery drill is complete on the secondary disk, a pay-as-you-go drill disk that has the same capacity and category as the secondary disk is created in the zone where the secondary disk resides. The drill disk contains last-recovery-point data that can be used to test the completeness and correctness of applications.</p>
     * 
     * @param request the request parameters of StartPairDrill  StartPairDrillRequest
     * @return StartPairDrillResponse
     */
    CompletableFuture<StartPairDrillResponse> startPairDrill(StartPairDrillRequest request);

    /**
     * <b>description</b> :
     * <p>After the disaster recovery drill is complete on secondary disks, a pay-as-you-go drill disk is created in the zone where the secondary disk of each replication pair resides. The latest-recovery-point data is restored to the drill disks to test the completeness and correctness of applications.</p>
     * 
     * @param request the request parameters of StartReplicaGroupDrill  StartReplicaGroupDrillRequest
     * @return StartReplicaGroupDrillResponse
     */
    CompletableFuture<StartReplicaGroupDrillResponse> startReplicaGroupDrill(StartReplicaGroupDrillRequest request);

    /**
     * <b>description</b> :
     * <h2><a href="#"></a>Usage notes</h2>
     * <ul>
     * <li>For information about the regions in which the replication pair-consistent group feature is available, see <a href="https://help.aliyun.com/document_detail/314563.html">Overview</a>.</li>
     * <li>The replication pair-consistent group that you want to stop must be in the <strong>One-time Syncing</strong> (<code>manual_syncing</code>), <strong>Syncing</strong> (<code>syncing</code>), <strong>Normal</strong> (<code>normal</code>), <strong>Stopping</strong> (<code>stopping</code>), <strong>Stop Failed</strong> (<code>stop_failed</code>), or <strong>Stopped</strong> (<code>stopped</code>) state.</li>
     * <li>When a replication pair-consistent group is stopped, it enters the <strong>Stopped</strong> (<code>stopped</code>) state. If a replication pair-consistent group cannot be stopped, the state of the group remains unchanged or changes to <strong>Stop Failed</strong> (<code>stop_failed</code>). In this case, try again later.</li>
     * </ul>
     * 
     * @param request the request parameters of StopDiskReplicaGroup  StopDiskReplicaGroupRequest
     * @return StopDiskReplicaGroupResponse
     */
    CompletableFuture<StopDiskReplicaGroupResponse> stopDiskReplicaGroup(StopDiskReplicaGroupRequest request);

    /**
     * <b>description</b> :
     * <h2><a href="#"></a>Usage notes</h2>
     * <ul>
     * <li>For information about the regions in which async replication is available, see <a href="https://help.aliyun.com/document_detail/314563.html">Overview</a>.</li>
     * <li>Only replication pairs that are in the <strong>Initial Syncing</strong> (<code>initial_syncing</code>), <strong>Syncing</strong> (<code>syncing</code>), <strong>One-time Syncing</strong> (<code>manual_syncing</code>), or <strong>Normal</strong> (<code>normal</code>) state can be stopped. When a replication pair is stopped, it enters the Stopped (<code>stopped</code>) state. The secondary disk rolls back to the point in time when the last async replication was complete and drops all the data that is being replicated from the primary disk.</li>
     * </ul>
     * 
     * @param request the request parameters of StopDiskReplicaPair  StopDiskReplicaPairRequest
     * @return StopDiskReplicaPairResponse
     */
    CompletableFuture<StopDiskReplicaPairResponse> stopDiskReplicaPair(StopDiskReplicaPairRequest request);

    /**
     * <b>description</b> :
     * <h2>Operation description</h2>
     * <p>Before binding tags, Alibaba Cloud verifies the number of existing tags on the resource. If the limit is exceeded, an error message is returned. For more information, see <a href="https://help.aliyun.com/document_detail/25412.html">Limits</a>.</p>
     * 
     * @param request the request parameters of TagResources  TagResourcesRequest
     * @return TagResourcesResponse
     */
    CompletableFuture<TagResourcesResponse> tagResources(TagResourcesRequest request);

    /**
     * @param request the request parameters of UnbindEnterpriseSnapshotPolicy  UnbindEnterpriseSnapshotPolicyRequest
     * @return UnbindEnterpriseSnapshotPolicyResponse
     */
    CompletableFuture<UnbindEnterpriseSnapshotPolicyResponse> unbindEnterpriseSnapshotPolicy(UnbindEnterpriseSnapshotPolicyRequest request);

    /**
     * <b>description</b> :
     * <h2>Operation description</h2>
     * <ul>
     * <li>You can remove up to 20 tags at a time.</li>
     * <li>If a tag is not bound to any instances after it is removed, the tag is deleted.</li>
     * </ul>
     * 
     * @param request the request parameters of UntagResources  UntagResourcesRequest
     * @return UntagResourcesResponse
     */
    CompletableFuture<UntagResourcesResponse> untagResources(UntagResourcesRequest request);

    /**
     * @param request the request parameters of UpdateDiskPool  UpdateDiskPoolRequest
     * @return UpdateDiskPoolResponse
     */
    CompletableFuture<UpdateDiskPoolResponse> updateDiskPool(UpdateDiskPoolRequest request);

    /**
     * @param request the request parameters of UpdateEnterpriseSnapshotPolicy  UpdateEnterpriseSnapshotPolicyRequest
     * @return UpdateEnterpriseSnapshotPolicyResponse
     */
    CompletableFuture<UpdateEnterpriseSnapshotPolicyResponse> updateEnterpriseSnapshotPolicy(UpdateEnterpriseSnapshotPolicyRequest request);

    /**
     * @param request the request parameters of UpdateSolutionInstanceAttribute  UpdateSolutionInstanceAttributeRequest
     * @return UpdateSolutionInstanceAttributeResponse
     */
    CompletableFuture<UpdateSolutionInstanceAttributeResponse> updateSolutionInstanceAttribute(UpdateSolutionInstanceAttributeRequest request);

}
