// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.dlfnext20250310;

import com.aliyun.core.utils.SdkAutoCloseable;
import com.aliyun.sdk.service.dlfnext20250310.models.*;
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
     * @param request the request parameters of AlterCatalog  AlterCatalogRequest
     * @return AlterCatalogResponse
     */
    CompletableFuture<AlterCatalogResponse> alterCatalog(AlterCatalogRequest request);

    /**
     * @param request the request parameters of AlterDatabase  AlterDatabaseRequest
     * @return AlterDatabaseResponse
     */
    CompletableFuture<AlterDatabaseResponse> alterDatabase(AlterDatabaseRequest request);

    /**
     * <b>description</b> :
     * <p>Performs an asynchronous commit for a restore (TO_RESTORE) or storage class transform (TO_STANDARD, TO_IA, TO_ARCHIVE, or TO_COLD_ARCHIVE) action for a specified registered partition.
     * For automatic transitions between hot and cold partitions, configure lifecycle rules in the console to automatically execute them. This operation is primarily used to manually restore cold archive or archive partitions on demand before reading, or to occasionally adjust the storage class of a single partition.
     * If a partition was transitioned to archive or cold archive less than 2 days ago and requires early restoration, invoke RefreshPartitionStorage to confirm that archiving is complete (storageRefreshStatus is CONFIRMED) before initiating the restore.</p>
     * 
     * @param request the request parameters of AlterPartitionStorage  AlterPartitionStorageRequest
     * @return AlterPartitionStorageResponse
     */
    CompletableFuture<AlterPartitionStorageResponse> alterPartitionStorage(AlterPartitionStorageRequest request);

    /**
     * @param request the request parameters of AlterReceiver  AlterReceiverRequest
     * @return AlterReceiverResponse
     */
    CompletableFuture<AlterReceiverResponse> alterReceiver(AlterReceiverRequest request);

    /**
     * @param request the request parameters of AlterShare  AlterShareRequest
     * @return AlterShareResponse
     */
    CompletableFuture<AlterShareResponse> alterShare(AlterShareRequest request);

    /**
     * @param request the request parameters of AlterShareReceivers  AlterShareReceiversRequest
     * @return AlterShareReceiversResponse
     */
    CompletableFuture<AlterShareReceiversResponse> alterShareReceivers(AlterShareReceiversRequest request);

    /**
     * @param request the request parameters of AlterShareResources  AlterShareResourcesRequest
     * @return AlterShareResourcesResponse
     */
    CompletableFuture<AlterShareResourcesResponse> alterShareResources(AlterShareResourcesRequest request);

    /**
     * @param request the request parameters of AlterTable  AlterTableRequest
     * @return AlterTableResponse
     */
    CompletableFuture<AlterTableResponse> alterTable(AlterTableRequest request);

    /**
     * @param request the request parameters of AlterTableSchema  AlterTableSchemaRequest
     * @return AlterTableSchemaResponse
     */
    CompletableFuture<AlterTableSchemaResponse> alterTableSchema(AlterTableSchemaRequest request);

    /**
     * <b>description</b> :
     * <p>Submits a restore or storage class conversion action for a non-partitioned table. Valid actions include TO_RESTORE, TO_STANDARD, TO_IA, TO_ARCHIVE, and TO_COLD_ARCHIVE. If the table was converted to Archive or Cold Archive less than 2 days ago and needs to be restored in advance, call RefreshTableStorage to confirm that the archiving is complete (storageRefreshStatus is CONFIRMED) before initiating the restore.</p>
     * 
     * @param request the request parameters of AlterTableStorage  AlterTableStorageRequest
     * @return AlterTableStorageResponse
     */
    CompletableFuture<AlterTableStorageResponse> alterTableStorage(AlterTableStorageRequest request);

    /**
     * @param request the request parameters of BatchGrantPermissions  BatchGrantPermissionsRequest
     * @return BatchGrantPermissionsResponse
     */
    CompletableFuture<BatchGrantPermissionsResponse> batchGrantPermissions(BatchGrantPermissionsRequest request);

    /**
     * @param request the request parameters of BatchRevokePermissions  BatchRevokePermissionsRequest
     * @return BatchRevokePermissionsResponse
     */
    CompletableFuture<BatchRevokePermissionsResponse> batchRevokePermissions(BatchRevokePermissionsRequest request);

    /**
     * @param request the request parameters of CreateCatalog  CreateCatalogRequest
     * @return CreateCatalogResponse
     */
    CompletableFuture<CreateCatalogResponse> createCatalog(CreateCatalogRequest request);

    /**
     * @param request the request parameters of CreateDatabase  CreateDatabaseRequest
     * @return CreateDatabaseResponse
     */
    CompletableFuture<CreateDatabaseResponse> createDatabase(CreateDatabaseRequest request);

    /**
     * @param request the request parameters of CreateReceiver  CreateReceiverRequest
     * @return CreateReceiverResponse
     */
    CompletableFuture<CreateReceiverResponse> createReceiver(CreateReceiverRequest request);

    /**
     * @param request the request parameters of CreateRole  CreateRoleRequest
     * @return CreateRoleResponse
     */
    CompletableFuture<CreateRoleResponse> createRole(CreateRoleRequest request);

    /**
     * @param request the request parameters of CreateShare  CreateShareRequest
     * @return CreateShareResponse
     */
    CompletableFuture<CreateShareResponse> createShare(CreateShareRequest request);

    /**
     * @param request the request parameters of CreateTable  CreateTableRequest
     * @return CreateTableResponse
     */
    CompletableFuture<CreateTableResponse> createTable(CreateTableRequest request);

    /**
     * @param request the request parameters of DeleteRole  DeleteRoleRequest
     * @return DeleteRoleResponse
     */
    CompletableFuture<DeleteRoleResponse> deleteRole(DeleteRoleRequest request);

    /**
     * @param request the request parameters of DescribeRegions  DescribeRegionsRequest
     * @return DescribeRegionsResponse
     */
    CompletableFuture<DescribeRegionsResponse> describeRegions(DescribeRegionsRequest request);

    /**
     * @param request the request parameters of DropCatalog  DropCatalogRequest
     * @return DropCatalogResponse
     */
    CompletableFuture<DropCatalogResponse> dropCatalog(DropCatalogRequest request);

    /**
     * @param request the request parameters of DropDatabase  DropDatabaseRequest
     * @return DropDatabaseResponse
     */
    CompletableFuture<DropDatabaseResponse> dropDatabase(DropDatabaseRequest request);

    /**
     * @param request the request parameters of DropReceiver  DropReceiverRequest
     * @return DropReceiverResponse
     */
    CompletableFuture<DropReceiverResponse> dropReceiver(DropReceiverRequest request);

    /**
     * @param request the request parameters of DropShare  DropShareRequest
     * @return DropShareResponse
     */
    CompletableFuture<DropShareResponse> dropShare(DropShareRequest request);

    /**
     * @param request the request parameters of DropTable  DropTableRequest
     * @return DropTableResponse
     */
    CompletableFuture<DropTableResponse> dropTable(DropTableRequest request);

    /**
     * @param request the request parameters of GetAccessControlSettings  GetAccessControlSettingsRequest
     * @return GetAccessControlSettingsResponse
     */
    CompletableFuture<GetAccessControlSettingsResponse> getAccessControlSettings(GetAccessControlSettingsRequest request);

    /**
     * @param request the request parameters of GetCatalog  GetCatalogRequest
     * @return GetCatalogResponse
     */
    CompletableFuture<GetCatalogResponse> getCatalog(GetCatalogRequest request);

    /**
     * @param request the request parameters of GetCatalogById  GetCatalogByIdRequest
     * @return GetCatalogByIdResponse
     */
    CompletableFuture<GetCatalogByIdResponse> getCatalogById(GetCatalogByIdRequest request);

    /**
     * <b>description</b> :
     * <p>This operation returns the DLF data access role and KMS key policy authorization statement required to configure BYOK SSE KMS. The customer master key is configured at the catalog level through oss.sse.kms.key-id. When creating a table, you can enable SSE KMS for the table by setting the table property oss.sse.kms.enabled=true. Tables with KMS encryption enabled and tables without encryption can coexist under the same catalog.</p>
     * 
     * @param request the request parameters of GetCatalogKmsGrants  GetCatalogKmsGrantsRequest
     * @return GetCatalogKmsGrantsResponse
     */
    CompletableFuture<GetCatalogKmsGrantsResponse> getCatalogKmsGrants(GetCatalogKmsGrantsRequest request);

    /**
     * @param request the request parameters of GetCatalogSummary  GetCatalogSummaryRequest
     * @return GetCatalogSummaryResponse
     */
    CompletableFuture<GetCatalogSummaryResponse> getCatalogSummary(GetCatalogSummaryRequest request);

    /**
     * @param request the request parameters of GetCatalogSummaryTrend  GetCatalogSummaryTrendRequest
     * @return GetCatalogSummaryTrendResponse
     */
    CompletableFuture<GetCatalogSummaryTrendResponse> getCatalogSummaryTrend(GetCatalogSummaryTrendRequest request);

    /**
     * @param request the request parameters of GetCatalogToken  GetCatalogTokenRequest
     * @return GetCatalogTokenResponse
     */
    CompletableFuture<GetCatalogTokenResponse> getCatalogToken(GetCatalogTokenRequest request);

    /**
     * @param request the request parameters of GetDatabase  GetDatabaseRequest
     * @return GetDatabaseResponse
     */
    CompletableFuture<GetDatabaseResponse> getDatabase(GetDatabaseRequest request);

    /**
     * @param request the request parameters of GetDatabaseSummary  GetDatabaseSummaryRequest
     * @return GetDatabaseSummaryResponse
     */
    CompletableFuture<GetDatabaseSummaryResponse> getDatabaseSummary(GetDatabaseSummaryRequest request);

    /**
     * @param request the request parameters of GetIcebergNamespace  GetIcebergNamespaceRequest
     * @return GetIcebergNamespaceResponse
     */
    CompletableFuture<GetIcebergNamespaceResponse> getIcebergNamespace(GetIcebergNamespaceRequest request);

    /**
     * @param request the request parameters of GetIcebergTable  GetIcebergTableRequest
     * @return GetIcebergTableResponse
     */
    CompletableFuture<GetIcebergTableResponse> getIcebergTable(GetIcebergTableRequest request);

    /**
     * @param request the request parameters of GetQuery  GetQueryRequest
     * @return GetQueryResponse
     */
    CompletableFuture<GetQueryResponse> getQuery(GetQueryRequest request);

    /**
     * @param request the request parameters of GetReceiver  GetReceiverRequest
     * @return GetReceiverResponse
     */
    CompletableFuture<GetReceiverResponse> getReceiver(GetReceiverRequest request);

    /**
     * @param request the request parameters of GetRegionStatus  GetRegionStatusRequest
     * @return GetRegionStatusResponse
     */
    CompletableFuture<GetRegionStatusResponse> getRegionStatus(GetRegionStatusRequest request);

    /**
     * @param request the request parameters of GetRole  GetRoleRequest
     * @return GetRoleResponse
     */
    CompletableFuture<GetRoleResponse> getRole(GetRoleRequest request);

    /**
     * @param request the request parameters of GetShare  GetShareRequest
     * @return GetShareResponse
     */
    CompletableFuture<GetShareResponse> getShare(GetShareRequest request);

    /**
     * @param request the request parameters of GetTable  GetTableRequest
     * @return GetTableResponse
     */
    CompletableFuture<GetTableResponse> getTable(GetTableRequest request);

    /**
     * @param request the request parameters of GetTableCompaction  GetTableCompactionRequest
     * @return GetTableCompactionResponse
     */
    CompletableFuture<GetTableCompactionResponse> getTableCompaction(GetTableCompactionRequest request);

    /**
     * @param request the request parameters of GetTableSnapshot  GetTableSnapshotRequest
     * @return GetTableSnapshotResponse
     */
    CompletableFuture<GetTableSnapshotResponse> getTableSnapshot(GetTableSnapshotRequest request);

    /**
     * @param request the request parameters of GetTableSummary  GetTableSummaryRequest
     * @return GetTableSummaryResponse
     */
    CompletableFuture<GetTableSummaryResponse> getTableSummary(GetTableSummaryRequest request);

    /**
     * @param request the request parameters of GetTableToken  GetTableTokenRequest
     * @return GetTableTokenResponse
     */
    CompletableFuture<GetTableTokenResponse> getTableToken(GetTableTokenRequest request);

    /**
     * @param request the request parameters of GetUser  GetUserRequest
     * @return GetUserResponse
     */
    CompletableFuture<GetUserResponse> getUser(GetUserRequest request);

    /**
     * @param request the request parameters of GetVpcConfig  GetVpcConfigRequest
     * @return GetVpcConfigResponse
     */
    CompletableFuture<GetVpcConfigResponse> getVpcConfig(GetVpcConfigRequest request);

    /**
     * @param request the request parameters of GrantRoleToUsers  GrantRoleToUsersRequest
     * @return GrantRoleToUsersResponse
     */
    CompletableFuture<GrantRoleToUsersResponse> grantRoleToUsers(GrantRoleToUsersRequest request);

    /**
     * @param request the request parameters of ListCatalogs  ListCatalogsRequest
     * @return ListCatalogsResponse
     */
    CompletableFuture<ListCatalogsResponse> listCatalogs(ListCatalogsRequest request);

    /**
     * <b>description</b> :
     * <p>This operation returns the Data Lake Formation (DLF) data access role and Key Management Service (KMS) key policy authorization statements required to configure Bring Your Own Key (BYOK) server-side encryption (SSE) with KMS. The customer master key is configured at the catalog level by using the oss.sse.kms.key-id property. When you create a table, you can enable SSE-KMS for the table by setting the table property oss.sse.kms.enabled to true. Tables with KMS encryption enabled and tables without encryption can coexist in the same catalog.</p>
     * 
     * @param request the request parameters of ListDatabaseDetails  ListDatabaseDetailsRequest
     * @return ListDatabaseDetailsResponse
     */
    CompletableFuture<ListDatabaseDetailsResponse> listDatabaseDetails(ListDatabaseDetailsRequest request);

    /**
     * @param request the request parameters of ListDatabases  ListDatabasesRequest
     * @return ListDatabasesResponse
     */
    CompletableFuture<ListDatabasesResponse> listDatabases(ListDatabasesRequest request);

    /**
     * @param request the request parameters of ListFunctions  ListFunctionsRequest
     * @return ListFunctionsResponse
     */
    CompletableFuture<ListFunctionsResponse> listFunctions(ListFunctionsRequest request);

    /**
     * @param request the request parameters of ListIcebergNamespaceDetails  ListIcebergNamespaceDetailsRequest
     * @return ListIcebergNamespaceDetailsResponse
     */
    CompletableFuture<ListIcebergNamespaceDetailsResponse> listIcebergNamespaceDetails(ListIcebergNamespaceDetailsRequest request);

    /**
     * @param request the request parameters of ListIcebergSnapshots  ListIcebergSnapshotsRequest
     * @return ListIcebergSnapshotsResponse
     */
    CompletableFuture<ListIcebergSnapshotsResponse> listIcebergSnapshots(ListIcebergSnapshotsRequest request);

    /**
     * @param request the request parameters of ListIcebergTableDetails  ListIcebergTableDetailsRequest
     * @return ListIcebergTableDetailsResponse
     */
    CompletableFuture<ListIcebergTableDetailsResponse> listIcebergTableDetails(ListIcebergTableDetailsRequest request);

    /**
     * @param request the request parameters of ListPartitionSummaries  ListPartitionSummariesRequest
     * @return ListPartitionSummariesResponse
     */
    CompletableFuture<ListPartitionSummariesResponse> listPartitionSummaries(ListPartitionSummariesRequest request);

    /**
     * @param request the request parameters of ListPartitions  ListPartitionsRequest
     * @return ListPartitionsResponse
     */
    CompletableFuture<ListPartitionsResponse> listPartitions(ListPartitionsRequest request);

    /**
     * @param request the request parameters of ListPartitionsByNames  ListPartitionsByNamesRequest
     * @return ListPartitionsByNamesResponse
     */
    CompletableFuture<ListPartitionsByNamesResponse> listPartitionsByNames(ListPartitionsByNamesRequest request);

    /**
     * @param request the request parameters of ListPermissions  ListPermissionsRequest
     * @return ListPermissionsResponse
     */
    CompletableFuture<ListPermissionsResponse> listPermissions(ListPermissionsRequest request);

    /**
     * @param request the request parameters of ListProvidedShares  ListProvidedSharesRequest
     * @return ListProvidedSharesResponse
     */
    CompletableFuture<ListProvidedSharesResponse> listProvidedShares(ListProvidedSharesRequest request);

    /**
     * @param request the request parameters of ListReceivedShares  ListReceivedSharesRequest
     * @return ListReceivedSharesResponse
     */
    CompletableFuture<ListReceivedSharesResponse> listReceivedShares(ListReceivedSharesRequest request);

    /**
     * @param request the request parameters of ListReceivers  ListReceiversRequest
     * @return ListReceiversResponse
     */
    CompletableFuture<ListReceiversResponse> listReceivers(ListReceiversRequest request);

    /**
     * @param request the request parameters of ListRoleUsers  ListRoleUsersRequest
     * @return ListRoleUsersResponse
     */
    CompletableFuture<ListRoleUsersResponse> listRoleUsers(ListRoleUsersRequest request);

    /**
     * @param request the request parameters of ListRoles  ListRolesRequest
     * @return ListRolesResponse
     */
    CompletableFuture<ListRolesResponse> listRoles(ListRolesRequest request);

    /**
     * @param request the request parameters of ListShareReceivers  ListShareReceiversRequest
     * @return ListShareReceiversResponse
     */
    CompletableFuture<ListShareReceiversResponse> listShareReceivers(ListShareReceiversRequest request);

    /**
     * @param request the request parameters of ListShareResources  ListShareResourcesRequest
     * @return ListShareResourcesResponse
     */
    CompletableFuture<ListShareResourcesResponse> listShareResources(ListShareResourcesRequest request);

    /**
     * @param request the request parameters of ListSnapshots  ListSnapshotsRequest
     * @return ListSnapshotsResponse
     */
    CompletableFuture<ListSnapshotsResponse> listSnapshots(ListSnapshotsRequest request);

    /**
     * @param request the request parameters of ListTableDetails  ListTableDetailsRequest
     * @return ListTableDetailsResponse
     */
    CompletableFuture<ListTableDetailsResponse> listTableDetails(ListTableDetailsRequest request);

    /**
     * @param request the request parameters of ListTables  ListTablesRequest
     * @return ListTablesResponse
     */
    CompletableFuture<ListTablesResponse> listTables(ListTablesRequest request);

    /**
     * @param request the request parameters of ListUserRoles  ListUserRolesRequest
     * @return ListUserRolesResponse
     */
    CompletableFuture<ListUserRolesResponse> listUserRoles(ListUserRolesRequest request);

    /**
     * @param request the request parameters of ListUsers  ListUsersRequest
     * @return ListUsersResponse
     */
    CompletableFuture<ListUsersResponse> listUsers(ListUsersRequest request);

    /**
     * @param request the request parameters of ListViewDetails  ListViewDetailsRequest
     * @return ListViewDetailsResponse
     */
    CompletableFuture<ListViewDetailsResponse> listViewDetails(ListViewDetailsRequest request);

    /**
     * @param request the request parameters of ListViews  ListViewsRequest
     * @return ListViewsResponse
     */
    CompletableFuture<ListViewsResponse> listViews(ListViewsRequest request);

    /**
     * <b>description</b> :
     * <p>主动触发对指定登记分区底层数据文件实际存储状态的核验。
     * 常用于在分区刚转为归档（ARCHIVE）或冷归档（COLD_ARCHIVE）未满 2 天时提前确认归档完成以解除解冻等待限制，或在解冻等待（TO_RESTORE_WAITING）期间主动同步最新状态。
     * 核验为异步执行，请求受理成功后返回 HTTP 200（响应体为空 JSON 对象），可通过 ListPartitionsByNames 或 ListPartitions 查询分区的 storageRefreshStatus（PENDING 表示核验中、CONFIRMED 表示已确认一致、UNCONFIRMED 表示底层仍在沉降或解冻中、FAILED 表示核验失败）及最新存储状态。</p>
     * 
     * @param request the request parameters of RefreshPartitionStorage  RefreshPartitionStorageRequest
     * @return RefreshPartitionStorageResponse
     */
    CompletableFuture<RefreshPartitionStorageResponse> refreshPartitionStorage(RefreshPartitionStorageRequest request);

    /**
     * <b>description</b> :
     * <p>Proactively triggers the verification of the actual storage status of the underlying data files for non-partitioned internal tables whose storage types are managed at the table level. This operation is commonly used to confirm the completion of archiving in advance to initiate a restore operation when a table has been converted to ARCHIVE or COLD_ARCHIVE for less than two days, or to proactively synchronize the latest status during the TO_RESTORE_WAITING period. The verification is executed asynchronously. After the request is successfully accepted, an HTTP 200 status code is returned with an empty JSON object in the response body. You can call the GetTable operation to query the storageRefreshStatus of the table (PENDING indicates that the verification is in progress, CONFIRMED indicates that consistency is confirmed, UNCONFIRMED indicates that the underlying data is still transitioning or being restored, and FAILED indicates that the verification failed) and the latest storage status.</p>
     * 
     * @param request the request parameters of RefreshTableStorage  RefreshTableStorageRequest
     * @return RefreshTableStorageResponse
     */
    CompletableFuture<RefreshTableStorageResponse> refreshTableStorage(RefreshTableStorageRequest request);

    /**
     * @param request the request parameters of RefreshUserSync  RefreshUserSyncRequest
     * @return RefreshUserSyncResponse
     */
    CompletableFuture<RefreshUserSyncResponse> refreshUserSync(RefreshUserSyncRequest request);

    /**
     * @param request the request parameters of RevokeRoleFromUsers  RevokeRoleFromUsersRequest
     * @return RevokeRoleFromUsersResponse
     */
    CompletableFuture<RevokeRoleFromUsersResponse> revokeRoleFromUsers(RevokeRoleFromUsersRequest request);

    /**
     * @param request the request parameters of RollbackTable  RollbackTableRequest
     * @return RollbackTableResponse
     */
    CompletableFuture<RollbackTableResponse> rollbackTable(RollbackTableRequest request);

    /**
     * @param request the request parameters of SubmitQuery  SubmitQueryRequest
     * @return SubmitQueryResponse
     */
    CompletableFuture<SubmitQueryResponse> submitQuery(SubmitQueryRequest request);

    /**
     * @param request the request parameters of Subscribe  SubscribeRequest
     * @return SubscribeResponse
     */
    CompletableFuture<SubscribeResponse> subscribe(SubscribeRequest request);

    /**
     * @param request the request parameters of UntagResources  UntagResourcesRequest
     * @return UntagResourcesResponse
     */
    CompletableFuture<UntagResourcesResponse> untagResources(UntagResourcesRequest request);

    /**
     * @param request the request parameters of UpdateAccessControlSettings  UpdateAccessControlSettingsRequest
     * @return UpdateAccessControlSettingsResponse
     */
    CompletableFuture<UpdateAccessControlSettingsResponse> updateAccessControlSettings(UpdateAccessControlSettingsRequest request);

    /**
     * @param request the request parameters of UpdateRole  UpdateRoleRequest
     * @return UpdateRoleResponse
     */
    CompletableFuture<UpdateRoleResponse> updateRole(UpdateRoleRequest request);

    /**
     * @param request the request parameters of UpdateRoleUsers  UpdateRoleUsersRequest
     * @return UpdateRoleUsersResponse
     */
    CompletableFuture<UpdateRoleUsersResponse> updateRoleUsers(UpdateRoleUsersRequest request);

    /**
     * @param request the request parameters of UpdateVpcConfig  UpdateVpcConfigRequest
     * @return UpdateVpcConfigResponse
     */
    CompletableFuture<UpdateVpcConfigResponse> updateVpcConfig(UpdateVpcConfigRequest request);

    /**
     * <b>description</b> :
     * <p>This operation only validates whether the specified customer master key (CMK) can be used for BYOK SSE-KMS of the Catalog. It does not automatically enable encryption for all tables in the Catalog. The CMK is configured at the Catalog level through oss.sse.kms.key-id. When creating a table, set the table property oss.sse.kms.enabled=true to enable SSE-KMS for the specified table.</p>
     * 
     * @param request the request parameters of VerifyCatalogKms  VerifyCatalogKmsRequest
     * @return VerifyCatalogKmsResponse
     */
    CompletableFuture<VerifyCatalogKmsResponse> verifyCatalogKms(VerifyCatalogKmsRequest request);

}
