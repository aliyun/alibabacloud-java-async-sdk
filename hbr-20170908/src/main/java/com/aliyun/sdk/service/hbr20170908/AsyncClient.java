// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.hbr20170908;

import com.aliyun.core.utils.SdkAutoCloseable;
import com.aliyun.sdk.service.hbr20170908.models.*;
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
     * @param request the request parameters of AddContainerCluster  AddContainerClusterRequest
     * @return AddContainerClusterResponse
     */
    CompletableFuture<AddContainerClusterResponse> addContainerCluster(AddContainerClusterRequest request);

    /**
     * @param request the request parameters of AddCrossAccount  AddCrossAccountRequest
     * @return AddCrossAccountResponse
     */
    CompletableFuture<AddCrossAccountResponse> addCrossAccount(AddCrossAccountRequest request);

    /**
     * <b>description</b> :
     * <ul>
     * <li>For the on-premises NAS backup feature, the supported data source type is on-premises NAS (COMMON_NAS).</li>
     * <li>For the CPFS backup feature, the supported data source types are Cloud Parallel File Storage (CPFS), CPFS for AI (BMCPFS), and other large-scale file systems (COMMON_FILE_SYSTEM).</li>
     * <li>For the archiving feature, the supported data source types are on-premises NAS (COMMON_NAS), HDFS (HDFS), and S3 (S3).</li>
     * </ul>
     * 
     * @param request the request parameters of AddDataSource  AddDataSourceRequest
     * @return AddDataSourceResponse
     */
    CompletableFuture<AddDataSourceResponse> addDataSource(AddDataSourceRequest request);

    /**
     * @param request the request parameters of BrowseFiles  BrowseFilesRequest
     * @return BrowseFilesResponse
     */
    CompletableFuture<BrowseFilesResponse> browseFiles(BrowseFilesRequest request);

    /**
     * @param request the request parameters of CancelBackupJob  CancelBackupJobRequest
     * @return CancelBackupJobResponse
     */
    CompletableFuture<CancelBackupJobResponse> cancelBackupJob(CancelBackupJobRequest request);

    /**
     * @param request the request parameters of CancelRestoreJob  CancelRestoreJobRequest
     * @return CancelRestoreJobResponse
     */
    CompletableFuture<CancelRestoreJobResponse> cancelRestoreJob(CancelRestoreJobRequest request);

    /**
     * <b>description</b> :
     * <ul>
     * <li>In Cloud Backup, you can use resource groups to conveniently manage resources such as backup vaults, backup clients, and SAP HANA instances.</li>
     * <li>A resource is a cloud service entity that you create in Alibaba Cloud, such as an ECS instance, a backup vault, or an SAP HANA instance.</li>
     * <li>A resource group is a mechanism for grouping and managing resources within an Alibaba Cloud account. Resource groups help you resolve the complexities of grouping resources for multiple projects or applications and managing user authorizations within a single cloud account.</li>
     * </ul>
     * 
     * @param request the request parameters of ChangeResourceGroup  ChangeResourceGroupRequest
     * @return ChangeResourceGroupResponse
     */
    CompletableFuture<ChangeResourceGroupResponse> changeResourceGroup(ChangeResourceGroupRequest request);

    /**
     * @param request the request parameters of CheckRole  CheckRoleRequest
     * @return CheckRoleResponse
     */
    CompletableFuture<CheckRoleResponse> checkRole(CheckRoleRequest request);

    /**
     * @param request the request parameters of CreateBackupJob  CreateBackupJobRequest
     * @return CreateBackupJobResponse
     */
    CompletableFuture<CreateBackupJobResponse> createBackupJob(CreateBackupJobRequest request);

    /**
     * <b>description</b> :
     * <blockquote>
     * <p>Notice: </p>
     * </blockquote>
     * <ul>
     * <li>To use features such as ECS File Backup Essential Edition, cloud disk backup, container backup, Tablestore backup free trial, archiving, or data synchronization, call this operation.</li>
     * <li>To use the 30-day free trial of NAS backup or OSS backup, call the CreateTrialBackupPlan operation.</li>
     * <li>To use standard capabilities of ECS File Backup Standard Edition, local file backup, ECS full-copy backup, NAS backup, OSS backup, or CPFS backup, call the CreatePolicyV2 and CreatePolicyBindings operations.</li>
     * <li>A backup plan associates a data source with a backup policy and other information required for backup. After a backup plan is executed, a backup job is generated to record the backup progress and result. If the backup job succeeds, a backup snapshot is generated. You can use the backup snapshot to create a restore job.</li>
     * <li>A backup plan supports only one data source.</li>
     * <li>A backup plan supports only a single backup cycle policy with a fixed interval.</li>
     * <li>A backup plan can back up data to only one vault.</li>
     * </ul>
     * 
     * @param request the request parameters of CreateBackupPlan  CreateBackupPlanRequest
     * @return CreateBackupPlanResponse
     */
    CompletableFuture<CreateBackupPlanResponse> createBackupPlan(CreateBackupPlanRequest request);

    /**
     * <b>description</b> :
     * <p>Before calling this operation, make sure that you fully understand the Billable methods and pricing of Cloud Backup. For more information, see <a href="https://help.aliyun.com/document_detail/89062.html">Billable methods and billable items</a>.</p>
     * 
     * @param request the request parameters of CreateClients  CreateClientsRequest
     * @return CreateClientsResponse
     */
    CompletableFuture<CreateClientsResponse> createClients(CreateClientsRequest request);

    /**
     * <b>description</b> :
     * <ul>
     * <li>A backup plan associates a data source with a backup policy and other information required for backups. After a backup plan is executed, a backup job is generated to record the backup progress and results. If the backup job succeeds, a backup snapshot is generated. You can use the backup snapshot to create a restore job.</li>
     * <li>A backup plan supports only one data source.</li>
     * <li>A backup plan supports only a single backup cycle policy with a fixed time interval.</li>
     * <li>A backup plan can back up data to only one backup vault.</li>
     * </ul>
     * 
     * @param request the request parameters of CreateHanaBackupPlan  CreateHanaBackupPlanRequest
     * @return CreateHanaBackupPlanResponse
     */
    CompletableFuture<CreateHanaBackupPlanResponse> createHanaBackupPlan(CreateHanaBackupPlanRequest request);

    /**
     * <b>description</b> :
     * <p>Registering an SAP HANA instance requires configuring the SAP HANA connection information. After the instance is registered, Cloud Backup installs a backup client on the nodes of the SAP HANA instance.</p>
     * 
     * @param request the request parameters of CreateHanaInstance  CreateHanaInstanceRequest
     * @return CreateHanaInstanceResponse
     */
    CompletableFuture<CreateHanaInstanceResponse> createHanaInstance(CreateHanaInstanceRequest request);

    /**
     * <b>description</b> :
     * <p>Calls CreateHanaRestore to restore a specified database to a specified state. Proceed with caution. For more information, see <a href="https://help.aliyun.com/document_detail/101178.html">Restore SAP HANA</a>.</p>
     * 
     * @param request the request parameters of CreateHanaRestore  CreateHanaRestoreRequest
     * @return CreateHanaRestoreResponse
     */
    CompletableFuture<CreateHanaRestoreResponse> createHanaRestore(CreateHanaRestoreRequest request);

    /**
     * <b>description</b> :
     * <ul>
     * <li>Each call supports binding only data sources of the same type to the same policy.</li>
     * <li>An ECS instance can be bound to only one policy.</li>
     * </ul>
     * 
     * @param request the request parameters of CreatePolicyBindings  CreatePolicyBindingsRequest
     * @return CreatePolicyBindingsResponse
     */
    CompletableFuture<CreatePolicyBindingsResponse> createPolicyBindings(CreatePolicyBindingsRequest request);

    /**
     * <b>description</b> :
     * <p>A backup policy records the information required for backups. After a backup policy is executed, a backup job is generated to record the backup progress and results. If the backup job succeeds, a backup snapshot is generated. You can use the backup snapshot to create a restore job.</p>
     * <ul>
     * <li>A backup policy supports multiple data sources, including NAS backup, OSS backup, ECS instance backup, ECS File Backup Standard Edition, local file backup, Tablestore backup, and CPFS backup.</li>
     * <li>A backup policy supports only a single backup cycle policy with a fixed interval.</li>
     * <li>A backup policy can back up data to only one backup vault.</li>
     * </ul>
     * 
     * @param request the request parameters of CreatePolicyV2  CreatePolicyV2Request
     * @return CreatePolicyV2Response
     */
    CompletableFuture<CreatePolicyV2Response> createPolicyV2(CreatePolicyV2Request request);

    /**
     * <b>description</b> :
     * <p>After the backup vault is created, its status is INITIALIZING, and an initialization task is automatically initiated. After the task succeeds, the vault status changes to CREATED.
     * Call this operation in the region where the replication target vault is located (VaultRegionId).</p>
     * 
     * @param request the request parameters of CreateReplicationVault  CreateReplicationVaultRequest
     * @return CreateReplicationVaultResponse
     */
    CompletableFuture<CreateReplicationVaultResponse> createReplicationVault(CreateReplicationVaultRequest request);

    /**
     * <b>description</b> :
     * <ul>
     * <li>Creates a restore job based on the selected snapshot and restore destination.</li>
     * <li>The data source type must match the data source type of the restore destination.</li>
     * </ul>
     * 
     * @param request the request parameters of CreateRestoreJob  CreateRestoreJobRequest
     * @return CreateRestoreJobResponse
     */
    CompletableFuture<CreateRestoreJobResponse> createRestoreJob(CreateRestoreJobRequest request);

    /**
     * <b>description</b> :
     * <ol>
     * <li>You can use the return values of this operation to upload files directly to the Object Storage Service (OSS) bucket of the service by using a form. </li>
     * <li>For more information about how to upload files to OSS by using a form, refer to the OSS documentation.</li>
     * <li>The service periodically purges files uploaded to OSS.</li>
     * </ol>
     * 
     * @param request the request parameters of CreateTempFileUploadUrl  CreateTempFileUploadUrlRequest
     * @return CreateTempFileUploadUrlResponse
     */
    CompletableFuture<CreateTempFileUploadUrlResponse> createTempFileUploadUrl(CreateTempFileUploadUrlRequest request);

    /**
     * <b>description</b> :
     * <ul>
     * <li>Each Alibaba Cloud account can create up to 100 backup vaults.</li>
     * <li>After a backup vault is created, its status is INITIALIZING, and an initialization task is automatically initiated. After the task succeeds, the status of the backup vault changes to CREATED. Only then can the vault be used for backup jobs.<blockquote>
     * <p>Notice: Before you call this operation, make sure that you fully understand the billing methods and &lt;props=&quot;china&quot;&gt;<a href="https://www.aliyun.com/price/detail/hbr?">pricing</a>&lt;props=&quot;intl&quot;&gt;<a href="https://www.alibabacloud.com/zh/product/hybrid-backup-recovery/pricing?">pricing</a> of Cloud Backup.</notice></p>
     * </blockquote>
     * </li>
     * </ul>
     * 
     * @param request the request parameters of CreateVault  CreateVaultRequest
     * @return CreateVaultResponse
     */
    CompletableFuture<CreateVaultResponse> createVault(CreateVaultRequest request);

    /**
     * <b>description</b> :
     * <p>Call this operation in the region where the replication target vault is located.
     * Make sure that you fully understand the billing methods and pricing of Cloud Backup before you call this operation.</p>
     * 
     * @param request the request parameters of CreateVaultReplication  CreateVaultReplicationRequest
     * @return CreateVaultReplicationResponse
     */
    CompletableFuture<CreateVaultReplicationResponse> createVaultReplication(CreateVaultReplicationRequest request);

    /**
     * @deprecated OpenAPI DeleteAirEcsInstance is deprecated  * @param request  the request parameters of DeleteAirEcsInstance  DeleteAirEcsInstanceRequest
     * @return DeleteAirEcsInstanceResponse
     */
    @Deprecated
    CompletableFuture<DeleteAirEcsInstanceResponse> deleteAirEcsInstance(DeleteAirEcsInstanceRequest request);

    /**
     * <b>description</b> :
     * <ul>
     * <li>You cannot delete an active client that has received a heartbeat within the past hour. Use UninstallBackupClients to uninstall the client and change its state to inactive.</li>
     * <li>This operation cascade deletes resources associated with the client, including:<ul>
     * <li>Backup plans</li>
     * <li>Backup jobs</li>
     * <li>Snapshots</li>
     * </ul>
     * </li>
     * </ul>
     * 
     * @param request the request parameters of DeleteBackupClient  DeleteBackupClientRequest
     * @return DeleteBackupClientResponse
     */
    CompletableFuture<DeleteBackupClientResponse> deleteBackupClient(DeleteBackupClientRequest request);

    /**
     * <b>description</b> :
     * <p>Deletes only the resources associated with a backup client, including backup plans, backup jobs, and snapshots, without deleting the backup client itself.</p>
     * 
     * @param request the request parameters of DeleteBackupClientResource  DeleteBackupClientResourceRequest
     * @return DeleteBackupClientResourceResponse
     */
    CompletableFuture<DeleteBackupClientResourceResponse> deleteBackupClientResource(DeleteBackupClientResourceRequest request);

    /**
     * <b>description</b> :
     * <ul>
     * <li>Deleting a backup plan performs a cascade delete on the associated backup jobs.</li>
     * <li>Deleting a backup plan does not delete existing snapshot files.</li>
     * </ul>
     * 
     * @param request the request parameters of DeleteBackupPlan  DeleteBackupPlanRequest
     * @return DeleteBackupPlanResponse
     */
    CompletableFuture<DeleteBackupPlanResponse> deleteBackupPlan(DeleteBackupPlanRequest request);

    /**
     * @param request the request parameters of DeleteClient  DeleteClientRequest
     * @return DeleteClientResponse
     */
    CompletableFuture<DeleteClientResponse> deleteClient(DeleteClientRequest request);

    /**
     * @param request the request parameters of DeleteContainerCluster  DeleteContainerClusterRequest
     * @return DeleteContainerClusterResponse
     */
    CompletableFuture<DeleteContainerClusterResponse> deleteContainerCluster(DeleteContainerClusterRequest request);

    /**
     * @param request the request parameters of DeleteCrossAccount  DeleteCrossAccountRequest
     * @return DeleteCrossAccountResponse
     */
    CompletableFuture<DeleteCrossAccountResponse> deleteCrossAccount(DeleteCrossAccountRequest request);

    /**
     * <b>description</b> :
     * <p>备份计划关联了数据源与备份策略以及其他备份所需的信息。备份计划执行后会产生备份任务，记载备份进度与备份结果。如果备份任务成功，会产生一个备份快照。可以使用备份快照创建恢复任务。 一个备份计划仅支持一种数据源。 一个备份计划仅支持单个固定时间间隔的备份周期策略。 一个备份计划仅能向一个备份仓库进行备份。</p>
     * 
     * @param request the request parameters of DeleteHanaBackupPlan  DeleteHanaBackupPlanRequest
     * @return DeleteHanaBackupPlanResponse
     */
    CompletableFuture<DeleteHanaBackupPlanResponse> deleteHanaBackupPlan(DeleteHanaBackupPlanRequest request);

    /**
     * <b>description</b> :
     * <p>Deleting an instance deletes existing backup data and causes running backup and restore jobs to fail. Before you delete an instance, make sure that you no longer need the backup data of the instance and that no backup or restore jobs are running on the instance. In addition, you must enter the SID to confirm the deletion. The SID must match the HANA instance, start with a letter, and be exactly 3 characters in length. For more information, see <a href="https://answers.sap.com/questions/555192/how-to-find-sid-user-and-instance-number-of-hana-d.html?">How to find SID</a>.</p>
     * 
     * @param request the request parameters of DeleteHanaInstance  DeleteHanaInstanceRequest
     * @return DeleteHanaInstanceResponse
     */
    CompletableFuture<DeleteHanaInstanceResponse> deleteHanaInstance(DeleteHanaInstanceRequest request);

    /**
     * @param request the request parameters of DeletePolicyBinding  DeletePolicyBindingRequest
     * @return DeletePolicyBindingResponse
     */
    CompletableFuture<DeletePolicyBindingResponse> deletePolicyBinding(DeletePolicyBindingRequest request);

    /**
     * <b>description</b> :
     * <p>Deletes a policy and disassociates it from all data sources bound to the policy. Proceed with caution.</p>
     * 
     * @param request the request parameters of DeletePolicyV2  DeletePolicyV2Request
     * @return DeletePolicyV2Response
     */
    CompletableFuture<DeletePolicyV2Response> deletePolicyV2(DeletePolicyV2Request request);

    /**
     * @param request the request parameters of DeleteSnapshot  DeleteSnapshotRequest
     * @return DeleteSnapshotResponse
     */
    CompletableFuture<DeleteSnapshotResponse> deleteSnapshot(DeleteSnapshotRequest request);

    /**
     * @param request the request parameters of DeleteUdmDisk  DeleteUdmDiskRequest
     * @return DeleteUdmDiskResponse
     */
    CompletableFuture<DeleteUdmDiskResponse> deleteUdmDisk(DeleteUdmDiskRequest request);

    /**
     * @param request the request parameters of DeleteUdmEcsInstance  DeleteUdmEcsInstanceRequest
     * @return DeleteUdmEcsInstanceResponse
     */
    CompletableFuture<DeleteUdmEcsInstanceResponse> deleteUdmEcsInstance(DeleteUdmEcsInstanceRequest request);

    /**
     * <b>description</b> :
     * <ul>
     * <li>You cannot delete a vault that was created within the last 2 hours and is in the INITIALIZING state.</li>
     * <li>Resources associated with the backup vault are also deleted, including legacy file clients, backup plans, backup jobs, snapshots, and restore jobs.</li>
     * </ul>
     * 
     * @param request the request parameters of DeleteVault  DeleteVaultRequest
     * @return DeleteVaultResponse
     */
    CompletableFuture<DeleteVaultResponse> deleteVault(DeleteVaultRequest request);

    /**
     * <b>description</b> :
     * <p>Call this operation in the region where the replication target vault is located.</p>
     * 
     * @param request the request parameters of DeleteVaultReplication  DeleteVaultReplicationRequest
     * @return DeleteVaultReplicationResponse
     */
    CompletableFuture<DeleteVaultReplicationResponse> deleteVaultReplication(DeleteVaultReplicationRequest request);

    /**
     * @param request the request parameters of DescribeBackupClients  DescribeBackupClientsRequest
     * @return DescribeBackupClientsResponse
     */
    CompletableFuture<DescribeBackupClientsResponse> describeBackupClients(DescribeBackupClientsRequest request);

    /**
     * @param request the request parameters of DescribeBackupJobs2  DescribeBackupJobs2Request
     * @return DescribeBackupJobs2Response
     */
    CompletableFuture<DescribeBackupJobs2Response> describeBackupJobs2(DescribeBackupJobs2Request request);

    /**
     * @param request the request parameters of DescribeBackupPlans  DescribeBackupPlansRequest
     * @return DescribeBackupPlansResponse
     */
    CompletableFuture<DescribeBackupPlansResponse> describeBackupPlans(DescribeBackupPlansRequest request);

    /**
     * <b>description</b> :
     * <p>This operation is applicable only to SAP HANA backup. For Cloud Backup clients of other data sources, call the DescribeBackupClients operation.</p>
     * 
     * @param request the request parameters of DescribeClients  DescribeClientsRequest
     * @return DescribeClientsResponse
     */
    CompletableFuture<DescribeClientsResponse> describeClients(DescribeClientsRequest request);

    /**
     * <b>description</b> :
     * <p>Used only for integration with Container Service for Kubernetes (ACK).</p>
     * 
     * @param request the request parameters of DescribeContainerCluster  DescribeContainerClusterRequest
     * @return DescribeContainerClusterResponse
     */
    CompletableFuture<DescribeContainerClusterResponse> describeContainerCluster(DescribeContainerClusterRequest request);

    /**
     * @param request the request parameters of DescribeContainerResource  DescribeContainerResourceRequest
     * @return DescribeContainerResourceResponse
     */
    CompletableFuture<DescribeContainerResourceResponse> describeContainerResource(DescribeContainerResourceRequest request);

    /**
     * @param request the request parameters of DescribeCrossAccounts  DescribeCrossAccountsRequest
     * @return DescribeCrossAccountsResponse
     */
    CompletableFuture<DescribeCrossAccountsResponse> describeCrossAccounts(DescribeCrossAccountsRequest request);

    /**
     * @param request the request parameters of DescribeDataSources  DescribeDataSourcesRequest
     * @return DescribeDataSourcesResponse
     */
    CompletableFuture<DescribeDataSourcesResponse> describeDataSources(DescribeDataSourcesRequest request);

    /**
     * @param request the request parameters of DescribeFeatureTrialInfo  DescribeFeatureTrialInfoRequest
     * @return DescribeFeatureTrialInfoResponse
     */
    CompletableFuture<DescribeFeatureTrialInfoResponse> describeFeatureTrialInfo(DescribeFeatureTrialInfoRequest request);

    /**
     * @param request the request parameters of DescribeHanaBackupPlans  DescribeHanaBackupPlansRequest
     * @return DescribeHanaBackupPlansResponse
     */
    CompletableFuture<DescribeHanaBackupPlansResponse> describeHanaBackupPlans(DescribeHanaBackupPlansRequest request);

    /**
     * <b>description</b> :
     * <p>To query the backup retention period of a database, call DescribeHanaRetentionSetting.</p>
     * 
     * @param request the request parameters of DescribeHanaBackupSetting  DescribeHanaBackupSettingRequest
     * @return DescribeHanaBackupSettingResponse
     */
    CompletableFuture<DescribeHanaBackupSettingResponse> describeHanaBackupSetting(DescribeHanaBackupSettingRequest request);

    /**
     * <b>description</b> :
     * <p>After you call DescribeHanaBackupsAsync to query SAP HANA backups that meet the specified conditions, call the DescribeTask operation to query the final result.</p>
     * 
     * @param request the request parameters of DescribeHanaBackupsAsync  DescribeHanaBackupsAsyncRequest
     * @return DescribeHanaBackupsAsyncResponse
     */
    CompletableFuture<DescribeHanaBackupsAsyncResponse> describeHanaBackupsAsync(DescribeHanaBackupsAsyncRequest request);

    /**
     * <b>description</b> :
     * <p>After you register an SAP HANA instance and install a backup client, you can call this operation to query SAP HANA database information. To start or stop a database, call the StartHanaDatabaseAsync or StopHanaDatabaseAsync operation.</p>
     * 
     * @param request the request parameters of DescribeHanaDatabases  DescribeHanaDatabasesRequest
     * @return DescribeHanaDatabasesResponse
     */
    CompletableFuture<DescribeHanaDatabasesResponse> describeHanaDatabases(DescribeHanaDatabasesRequest request);

    /**
     * @param request the request parameters of DescribeHanaInstances  DescribeHanaInstancesRequest
     * @return DescribeHanaInstancesResponse
     */
    CompletableFuture<DescribeHanaInstancesResponse> describeHanaInstances(DescribeHanaInstancesRequest request);

    /**
     * @param request the request parameters of DescribeHanaRestores  DescribeHanaRestoresRequest
     * @return DescribeHanaRestoresResponse
     */
    CompletableFuture<DescribeHanaRestoresResponse> describeHanaRestores(DescribeHanaRestoresRequest request);

    /**
     * <b>description</b> :
     * <ul>
     * <li>To query the backup parameters of a database, call DescribeHanaBackupSetting.</li>
     * <li>After the backup retention period of SAP HANA expires, Cloud Backup automatically clears expired BACKINT backups, catalog records related to file backups, and data. The cleared data cannot be recovered. Configure the backup retention period based on your business requirements.</li>
     * </ul>
     * 
     * @param request the request parameters of DescribeHanaRetentionSetting  DescribeHanaRetentionSettingRequest
     * @return DescribeHanaRetentionSettingResponse
     */
    CompletableFuture<DescribeHanaRetentionSettingResponse> describeHanaRetentionSetting(DescribeHanaRetentionSettingRequest request);

    /**
     * @param request the request parameters of DescribeOtsTableSnapshots  DescribeOtsTableSnapshotsRequest
     * @return DescribeOtsTableSnapshotsResponse
     */
    CompletableFuture<DescribeOtsTableSnapshotsResponse> describeOtsTableSnapshots(DescribeOtsTableSnapshotsRequest request);

    /**
     * @param request the request parameters of DescribePoliciesV2  DescribePoliciesV2Request
     * @return DescribePoliciesV2Response
     */
    CompletableFuture<DescribePoliciesV2Response> describePoliciesV2(DescribePoliciesV2Request request);

    /**
     * @param request the request parameters of DescribePolicyBindings  DescribePolicyBindingsRequest
     * @return DescribePolicyBindingsResponse
     */
    CompletableFuture<DescribePolicyBindingsResponse> describePolicyBindings(DescribePolicyBindingsRequest request);

    /**
     * @param request the request parameters of DescribeRecoverableOtsInstances  DescribeRecoverableOtsInstancesRequest
     * @return DescribeRecoverableOtsInstancesResponse
     */
    CompletableFuture<DescribeRecoverableOtsInstancesResponse> describeRecoverableOtsInstances(DescribeRecoverableOtsInstancesRequest request);

    /**
     * @param request the request parameters of DescribeRegions  DescribeRegionsRequest
     * @return DescribeRegionsResponse
     */
    CompletableFuture<DescribeRegionsResponse> describeRegions(DescribeRegionsRequest request);

    /**
     * @param request the request parameters of DescribeRestoreJobs2  DescribeRestoreJobs2Request
     * @return DescribeRestoreJobs2Response
     */
    CompletableFuture<DescribeRestoreJobs2Response> describeRestoreJobs2(DescribeRestoreJobs2Request request);

    /**
     * @param request the request parameters of DescribeTask  DescribeTaskRequest
     * @return DescribeTaskResponse
     */
    CompletableFuture<DescribeTaskResponse> describeTask(DescribeTaskRequest request);

    /**
     * @param request the request parameters of DescribeUdmSnapshots  DescribeUdmSnapshotsRequest
     * @return DescribeUdmSnapshotsResponse
     */
    CompletableFuture<DescribeUdmSnapshotsResponse> describeUdmSnapshots(DescribeUdmSnapshotsRequest request);

    /**
     * @param request the request parameters of DescribeVaultReplicationRegions  DescribeVaultReplicationRegionsRequest
     * @return DescribeVaultReplicationRegionsResponse
     */
    CompletableFuture<DescribeVaultReplicationRegionsResponse> describeVaultReplicationRegions(DescribeVaultReplicationRegionsRequest request);

    /**
     * @param request the request parameters of DescribeVaults  DescribeVaultsRequest
     * @return DescribeVaultsResponse
     */
    CompletableFuture<DescribeVaultsResponse> describeVaults(DescribeVaultsRequest request);

    /**
     * @deprecated OpenAPI DetachNasFileSystem is deprecated  * @description - A successful response indicates that the internal mount point has been deleted.
     * - After you create a backup plan for an Alibaba Cloud NAS file system, Cloud Backup automatically creates an internal mount point for the file system. You must call this operation to delete the mount point. In the NAS file system, the **Status** of this mount point is displayed as **This mount point is created by an internal Alibaba Cloud service and cannot be managed at this time. Service name: Cloud Backup**.
     * 
     * @param request the request parameters of DetachNasFileSystem  DetachNasFileSystemRequest
     * @return DetachNasFileSystemResponse
     */
    @Deprecated
    CompletableFuture<DetachNasFileSystemResponse> detachNasFileSystem(DetachNasFileSystemRequest request);

    /**
     * <b>description</b> :
     * <p>If the call is successful, the backup plan is disabled. The value of the Disabled parameter is then returned as true in the response of the DescribeBackupPlans operation.</p>
     * 
     * @param request the request parameters of DisableBackupPlan  DisableBackupPlanRequest
     * @return DisableBackupPlanResponse
     */
    CompletableFuture<DisableBackupPlanResponse> disableBackupPlan(DisableBackupPlanRequest request);

    /**
     * <b>description</b> :
     * <p>To enable the backup plan again, call the EnableHanaBackupPlan operation.</p>
     * 
     * @param request the request parameters of DisableHanaBackupPlan  DisableHanaBackupPlanRequest
     * @return DisableHanaBackupPlanResponse
     */
    CompletableFuture<DisableHanaBackupPlanResponse> disableHanaBackupPlan(DisableHanaBackupPlanRequest request);

    /**
     * <b>description</b> :
     * <p>If the call is successful, the backup plan is enabled. The plan then executes backups according to its policy. In the response of the DescribeBackupPlans operation, the value of the Disabled parameter is false.</p>
     * 
     * @param request the request parameters of EnableBackupPlan  EnableBackupPlanRequest
     * @return EnableBackupPlanResponse
     */
    CompletableFuture<EnableBackupPlanResponse> enableBackupPlan(EnableBackupPlanRequest request);

    /**
     * <b>description</b> :
     * <p>To pause a backup plan, call DisableHanaBackupPlan.</p>
     * 
     * @param request the request parameters of EnableHanaBackupPlan  EnableHanaBackupPlanRequest
     * @return EnableHanaBackupPlanResponse
     */
    CompletableFuture<EnableHanaBackupPlanResponse> enableHanaBackupPlan(EnableHanaBackupPlanRequest request);

    /**
     * @param request the request parameters of ExecuteBackupPlan  ExecuteBackupPlanRequest
     * @return ExecuteBackupPlanResponse
     */
    CompletableFuture<ExecuteBackupPlanResponse> executeBackupPlan(ExecuteBackupPlanRequest request);

    /**
     * @param request the request parameters of ExecutePolicyV2  ExecutePolicyV2Request
     * @return ExecutePolicyV2Response
     */
    CompletableFuture<ExecutePolicyV2Response> executePolicyV2(ExecutePolicyV2Request request);

    /**
     * @param request the request parameters of GenerateRamPolicy  GenerateRamPolicyRequest
     * @return GenerateRamPolicyResponse
     */
    CompletableFuture<GenerateRamPolicyResponse> generateRamPolicy(GenerateRamPolicyRequest request);

    /**
     * @param request the request parameters of GetBasicStatistics  GetBasicStatisticsRequest
     * @return GetBasicStatisticsResponse
     */
    CompletableFuture<GetBasicStatisticsResponse> getBasicStatistics(GetBasicStatisticsRequest request);

    /**
     * @param request the request parameters of GetSnapshotErrorFileDownloadLink  GetSnapshotErrorFileDownloadLinkRequest
     * @return GetSnapshotErrorFileDownloadLinkResponse
     */
    CompletableFuture<GetSnapshotErrorFileDownloadLinkResponse> getSnapshotErrorFileDownloadLink(GetSnapshotErrorFileDownloadLinkRequest request);

    /**
     * @param request the request parameters of GetTempFileDownloadLink  GetTempFileDownloadLinkRequest
     * @return GetTempFileDownloadLinkResponse
     */
    CompletableFuture<GetTempFileDownloadLinkResponse> getTempFileDownloadLink(GetTempFileDownloadLinkRequest request);

    /**
     * @param request the request parameters of GetTrialInfo  GetTrialInfoRequest
     * @return GetTrialInfoResponse
     */
    CompletableFuture<GetTrialInfoResponse> getTrialInfo(GetTrialInfoRequest request);

    /**
     * <b>description</b> :
     * <ul>
     * <li>This operation creates a background asynchronous task that calls Cloud Assistant to install the backup client on ECS instances.</li>
     * <li>You can obtain the task result by calling <a href="https://help.aliyun.com/document_detail/431265.html">DescribeTask</a>.</li>
     * <li>The task timeout period is 15 minutes. Query the task result for the first time 60 seconds after the task is created, and then query the result every 30 seconds.</li>
     * </ul>
     * 
     * @param request the request parameters of InstallBackupClients  InstallBackupClientsRequest
     * @return InstallBackupClientsResponse
     */
    CompletableFuture<InstallBackupClientsResponse> installBackupClients(InstallBackupClientsRequest request);

    /**
     * @param request the request parameters of ListProtectedResources  ListProtectedResourcesRequest
     * @return ListProtectedResourcesResponse
     */
    CompletableFuture<ListProtectedResourcesResponse> listProtectedResources(ListProtectedResourcesRequest request);

    /**
     * @param request the request parameters of ListSnapshots  ListSnapshotsRequest
     * @return ListSnapshotsResponse
     */
    CompletableFuture<ListSnapshotsResponse> listSnapshots(ListSnapshotsRequest request);

    /**
     * @param request the request parameters of OpenHbrService  OpenHbrServiceRequest
     * @return OpenHbrServiceResponse
     */
    CompletableFuture<OpenHbrServiceResponse> openHbrService(OpenHbrServiceRequest request);

    /**
     * <b>description</b> :
     * <blockquote>
     * <p>Warning: Deleting a data source may result in data loss or make the data unqueryable. Make sure that all backup data and backup plans associated with the data source are completely cleaned up before you delete the data source.</p>
     * </blockquote>
     * 
     * @param request the request parameters of RemoveDataSource  RemoveDataSourceRequest
     * @return RemoveDataSourceResponse
     */
    CompletableFuture<RemoveDataSourceResponse> removeDataSource(RemoveDataSourceRequest request);

    /**
     * @param request the request parameters of SearchHistoricalSnapshots  SearchHistoricalSnapshotsRequest
     * @return SearchHistoricalSnapshotsResponse
     */
    CompletableFuture<SearchHistoricalSnapshotsResponse> searchHistoricalSnapshots(SearchHistoricalSnapshotsRequest request);

    /**
     * <b>description</b> :
     * <p>To stop the database, call StopHanaDatabaseAsync.</p>
     * 
     * @param request the request parameters of StartHanaDatabaseAsync  StartHanaDatabaseAsyncRequest
     * @return StartHanaDatabaseAsyncResponse
     */
    CompletableFuture<StartHanaDatabaseAsyncResponse> startHanaDatabaseAsync(StartHanaDatabaseAsyncRequest request);

    /**
     * <b>description</b> :
     * <p>To start the database, call StartHanaDatabaseAsync.</p>
     * 
     * @param request the request parameters of StopHanaDatabaseAsync  StopHanaDatabaseAsyncRequest
     * @return StopHanaDatabaseAsyncResponse
     */
    CompletableFuture<StopHanaDatabaseAsyncResponse> stopHanaDatabaseAsync(StopHanaDatabaseAsyncRequest request);

    /**
     * <b>description</b> :
     * <ul>
     * <li>This operation creates a background asynchronous task that calls Cloud Assistant to uninstall the backup client from the ECS instances.</li>
     * <li>You can call the DescribeTask operation to query the task result.</li>
     * <li>The task timeout period is 15 minutes. Wait 30 seconds after the task is created before you query the result for the first time, and then query the result every 30 seconds.</li>
     * </ul>
     * 
     * @param request the request parameters of UninstallBackupClients  UninstallBackupClientsRequest
     * @return UninstallBackupClientsResponse
     */
    CompletableFuture<UninstallBackupClientsResponse> uninstallBackupClients(UninstallBackupClientsRequest request);

    /**
     * <b>description</b> :
     * <p>Uninstalls a specified HBR backup client. To reinstall the client, call the CreateClients operation.</p>
     * 
     * @param request the request parameters of UninstallClient  UninstallClientRequest
     * @return UninstallClientResponse
     */
    CompletableFuture<UninstallClientResponse> uninstallClient(UninstallClientRequest request);

    /**
     * @param request the request parameters of UpdateBackupPlan  UpdateBackupPlanRequest
     * @return UpdateBackupPlanResponse
     */
    CompletableFuture<UpdateBackupPlanResponse> updateBackupPlan(UpdateBackupPlanRequest request);

    /**
     * <b>description</b> :
     * <p>Applies to both legacy and new clients.</p>
     * 
     * @param request the request parameters of UpdateClientSettings  UpdateClientSettingsRequest
     * @return UpdateClientSettingsResponse
     */
    CompletableFuture<UpdateClientSettingsResponse> updateClientSettings(UpdateClientSettingsRequest request);

    /**
     * @param request the request parameters of UpdateContainerCluster  UpdateContainerClusterRequest
     * @return UpdateContainerClusterResponse
     */
    CompletableFuture<UpdateContainerClusterResponse> updateContainerCluster(UpdateContainerClusterRequest request);

    /**
     * @param request the request parameters of UpdateDataSource  UpdateDataSourceRequest
     * @return UpdateDataSourceResponse
     */
    CompletableFuture<UpdateDataSourceResponse> updateDataSource(UpdateDataSourceRequest request);

    /**
     * <b>description</b> :
     * <ul>
     * <li>A backup plan associates a data source with a backup policy and other information required for backups. After a backup plan is executed, a backup job is generated to record the backup progress and results. If the backup job succeeds, a backup snapshot is generated. You can use the backup snapshot to create a restore job. </li>
     * <li>A backup plan supports only one data source. </li>
     * <li>A backup plan supports only a single backup cycle policy with a fixed interval.</li>
     * <li>A backup plan can back up data to only one backup vault.</li>
     * </ul>
     * 
     * @param request the request parameters of UpdateHanaBackupPlan  UpdateHanaBackupPlanRequest
     * @return UpdateHanaBackupPlanResponse
     */
    CompletableFuture<UpdateHanaBackupPlanResponse> updateHanaBackupPlan(UpdateHanaBackupPlanRequest request);

    /**
     * <b>description</b> :
     * <p>To update the retention period for database backups, call UpdateHanaRetentionSetting.</p>
     * 
     * @param request the request parameters of UpdateHanaBackupSetting  UpdateHanaBackupSettingRequest
     * @return UpdateHanaBackupSettingResponse
     */
    CompletableFuture<UpdateHanaBackupSettingResponse> updateHanaBackupSetting(UpdateHanaBackupSettingRequest request);

    /**
     * @param request the request parameters of UpdateHanaInstance  UpdateHanaInstanceRequest
     * @return UpdateHanaInstanceResponse
     */
    CompletableFuture<UpdateHanaInstanceResponse> updateHanaInstance(UpdateHanaInstanceRequest request);

    /**
     * <b>description</b> :
     * <ul>
     * <li>To update the backup parameters of a database, call UpdateHanaBackupSetting.</li>
     * <li>After the backup retention period of SAP HANA expires, Cloud Backup automatically clears expired BACKINT backups, catalog records related to file backups, and data. The cleared data cannot be recovered. Carefully configure the backup retention period based on your business requirements.</li>
     * </ul>
     * 
     * @param request the request parameters of UpdateHanaRetentionSetting  UpdateHanaRetentionSettingRequest
     * @return UpdateHanaRetentionSettingResponse
     */
    CompletableFuture<UpdateHanaRetentionSettingResponse> updateHanaRetentionSetting(UpdateHanaRetentionSettingRequest request);

    /**
     * @param request the request parameters of UpdatePolicyBinding  UpdatePolicyBindingRequest
     * @return UpdatePolicyBindingResponse
     */
    CompletableFuture<UpdatePolicyBindingResponse> updatePolicyBinding(UpdatePolicyBindingRequest request);

    /**
     * <b>description</b> :
     * <p>Modifications to a policy take effect on all associated data sources. Proceed with caution.</p>
     * 
     * @param request the request parameters of UpdatePolicyV2  UpdatePolicyV2Request
     * @return UpdatePolicyV2Response
     */
    CompletableFuture<UpdatePolicyV2Response> updatePolicyV2(UpdatePolicyV2Request request);

    /**
     * @param request the request parameters of UpdateSnapshotExpireTime  UpdateSnapshotExpireTimeRequest
     * @return UpdateSnapshotExpireTimeResponse
     */
    CompletableFuture<UpdateSnapshotExpireTimeResponse> updateSnapshotExpireTime(UpdateSnapshotExpireTimeRequest request);

    /**
     * @param request the request parameters of UpdateVault  UpdateVaultRequest
     * @return UpdateVaultResponse
     */
    CompletableFuture<UpdateVaultResponse> updateVault(UpdateVaultRequest request);

    /**
     * <b>description</b> :
     * <ul>
     * <li>This operation creates a background asynchronous task that calls Cloud Assistant to upgrade the backup client on the ECS instances.</li>
     * <li>You can call the DescribeTask operation to obtain the task result.</li>
     * <li>The task timeout period is 15 minutes.</li>
     * </ul>
     * 
     * @param request the request parameters of UpgradeBackupClients  UpgradeBackupClientsRequest
     * @return UpgradeBackupClientsResponse
     */
    CompletableFuture<UpgradeBackupClientsResponse> upgradeBackupClients(UpgradeBackupClientsRequest request);

    /**
     * <b>description</b> :
     * <p>This operation upgrades the backup client to the latest version. Once the upgrade succeeds, you cannot roll back the version of the backup client.</p>
     * 
     * @param request the request parameters of UpgradeClient  UpgradeClientRequest
     * @return UpgradeClientResponse
     */
    CompletableFuture<UpgradeClientResponse> upgradeClient(UpgradeClientRequest request);

}
