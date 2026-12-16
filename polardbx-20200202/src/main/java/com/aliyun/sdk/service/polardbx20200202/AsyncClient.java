// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.polardbx20200202;

import com.aliyun.core.utils.SdkAutoCloseable;
import com.aliyun.sdk.service.polardbx20200202.models.*;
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
     * @param request the request parameters of AlignStoragePrimaryAzone  AlignStoragePrimaryAzoneRequest
     * @return AlignStoragePrimaryAzoneResponse
     */
    CompletableFuture<AlignStoragePrimaryAzoneResponse> alignStoragePrimaryAzone(AlignStoragePrimaryAzoneRequest request);

    /**
     * @param request the request parameters of AllocateColdDataVolume  AllocateColdDataVolumeRequest
     * @return AllocateColdDataVolumeResponse
     */
    CompletableFuture<AllocateColdDataVolumeResponse> allocateColdDataVolume(AllocateColdDataVolumeRequest request);

    /**
     * <b>description</b> :
     * <p>This operation confirms that no active connections exist before rolling back a task to ensure operational security.</p>
     * 
     * @param request the request parameters of AllocateContext0PublicConnection  AllocateContext0PublicConnectionRequest
     * @return AllocateContext0PublicConnectionResponse
     */
    CompletableFuture<AllocateContext0PublicConnectionResponse> allocateContext0PublicConnection(AllocateContext0PublicConnectionRequest request);

    /**
     * <b>description</b> :
     * <p>This operation verifies that no active connections exist before a rollback task to ensure operational security.</p>
     * 
     * @param request the request parameters of AllocateContextDBPublicConnection  AllocateContextDBPublicConnectionRequest
     * @return AllocateContextDBPublicConnectionResponse
     */
    CompletableFuture<AllocateContextDBPublicConnectionResponse> allocateContextDBPublicConnection(AllocateContextDBPublicConnectionRequest request);

    /**
     * @param request the request parameters of AllocateInstancePublicConnection  AllocateInstancePublicConnectionRequest
     * @return AllocateInstancePublicConnectionResponse
     */
    CompletableFuture<AllocateInstancePublicConnectionResponse> allocateInstancePublicConnection(AllocateInstancePublicConnectionRequest request);

    /**
     * <b>description</b> :
     * <p>This operation verifies that no active connections exist before rolling back a task to ensure operational security.</p>
     * 
     * @param request the request parameters of AllocateMem0PublicConnection  AllocateMem0PublicConnectionRequest
     * @return AllocateMem0PublicConnectionResponse
     */
    CompletableFuture<AllocateMem0PublicConnectionResponse> allocateMem0PublicConnection(AllocateMem0PublicConnectionRequest request);

    /**
     * <b>description</b> :
     * <p>Enables a public network connection for the Agent file service.</p>
     * 
     * @param request the request parameters of AllocatePxfsPublicConnection  AllocatePxfsPublicConnectionRequest
     * @return AllocatePxfsPublicConnectionResponse
     */
    CompletableFuture<AllocatePxfsPublicConnectionResponse> allocatePxfsPublicConnection(AllocatePxfsPublicConnectionRequest request);

    /**
     * @param request the request parameters of AttachColumnarInstance  AttachColumnarInstanceRequest
     * @return AttachColumnarInstanceResponse
     */
    CompletableFuture<AttachColumnarInstanceResponse> attachColumnarInstance(AttachColumnarInstanceRequest request);

    /**
     * @param request the request parameters of CancelActiveOperationTasks  CancelActiveOperationTasksRequest
     * @return CancelActiveOperationTasksResponse
     */
    CompletableFuture<CancelActiveOperationTasksResponse> cancelActiveOperationTasks(CancelActiveOperationTasksRequest request);

    /**
     * <b>description</b> :
     * <p>Note: </p>
     * <ul>
     * <li>The <strong>endpoint</strong> differs from other operations. Use <strong>polardbx.aliyuncs.com</strong> for Chinese regions and Singapore. For other regions, use <strong>polardbx.{region id}.aliyunc.com</strong>.</li>
     * <li>When testing this API operation, if a service unavailable error is returned, verify that the <strong>endpoint</strong> is correct. You can switch the <strong>service address</strong> to <strong>Dubai</strong> or <strong>India</strong> to change the <strong>endpoint</strong> to <strong>polardbx.aliyuncs.com</strong>.</li>
     * </ul>
     * 
     * @param request the request parameters of ChangeResourceGroup  ChangeResourceGroupRequest
     * @return ChangeResourceGroupResponse
     */
    CompletableFuture<ChangeResourceGroupResponse> changeResourceGroup(ChangeResourceGroupRequest request);

    /**
     * @param request the request parameters of CheckCloudResourceAuthorized  CheckCloudResourceAuthorizedRequest
     * @return CheckCloudResourceAuthorizedResponse
     */
    CompletableFuture<CheckCloudResourceAuthorizedResponse> checkCloudResourceAuthorized(CheckCloudResourceAuthorizedRequest request);

    /**
     * @param request the request parameters of CheckHealth  CheckHealthRequest
     * @return CheckHealthResponse
     */
    CompletableFuture<CheckHealthResponse> checkHealth(CheckHealthRequest request);

    /**
     * <b>description</b> :
     * <blockquote>
     * <ul>
     * <li>The SQL audit and analysis feature of PolarDB-X 2.0 is free of charge. However, Simple Log Service charges fees for storage space, read traffic, number of requests, data transformation, and data delivery. For more information about the SQL audit feature, see <a href="https://help.aliyun.com/document_detail/184619.html">Enable SQL audit and analysis</a>.</li>
     * </ul>
     * </blockquote>
     * 
     * @param request the request parameters of CheckSqlAuditSlsStatus  CheckSqlAuditSlsStatusRequest
     * @return CheckSqlAuditSlsStatusResponse
     */
    CompletableFuture<CheckSqlAuditSlsStatusResponse> checkSqlAuditSlsStatus(CheckSqlAuditSlsStatusRequest request);

    /**
     * @param request the request parameters of CloseEngineMigration  CloseEngineMigrationRequest
     * @return CloseEngineMigrationResponse
     */
    CompletableFuture<CloseEngineMigrationResponse> closeEngineMigration(CloseEngineMigrationRequest request);

    /**
     * <b>description</b> :
     * <p>Confirms that no active connections exist before a rollback task to ensure operation safety.</p>
     * 
     * @param request the request parameters of ConfirmNoConnection  ConfirmNoConnectionRequest
     * @return ConfirmNoConnectionResponse
     */
    CompletableFuture<ConfirmNoConnectionResponse> confirmNoConnection(ConfirmNoConnectionRequest request);

    /**
     * @param request the request parameters of CreateAccount  CreateAccountRequest
     * @return CreateAccountResponse
     */
    CompletableFuture<CreateAccountResponse> createAccount(CreateAccountRequest request);

    /**
     * @param request the request parameters of CreateBackup  CreateBackupRequest
     * @return CreateBackupResponse
     */
    CompletableFuture<CreateBackupResponse> createBackup(CreateBackupRequest request);

    /**
     * <b>description</b> :
     * <p>&lt;props=&quot;china&quot;&gt;For more information about instance accounts, see <a href="https://help.aliyun.com/document_detail/172163.html">Account management</a>.</p>
     * 
     * @param request the request parameters of CreateContext0  CreateContext0Request
     * @return CreateContext0Response
     */
    CompletableFuture<CreateContext0Response> createContext0(CreateContext0Request request);

    /**
     * <b>description</b> :
     * <p>&lt;props=&quot;china&quot;&gt;For more information about instance accounts, see <a href="https://help.aliyun.com/document_detail/172163.html">Account management</a>.</p>
     * 
     * @param request the request parameters of CreateContextDB  CreateContextDBRequest
     * @return CreateContextDBResponse
     */
    CompletableFuture<CreateContextDBResponse> createContextDB(CreateContextDBRequest request);

    /**
     * <b>description</b> :
     * <p>&lt;props=&quot;china&quot;&gt;For more information about instance accounts, see <a href="https://help.aliyun.com/document_detail/172163.html">Account management</a>.</p>
     * 
     * @param request the request parameters of CreateCustomEndpoint  CreateCustomEndpointRequest
     * @return CreateCustomEndpointResponse
     */
    CompletableFuture<CreateCustomEndpointResponse> createCustomEndpoint(CreateCustomEndpointRequest request);

    /**
     * @param request the request parameters of CreateDB  CreateDBRequest
     * @return CreateDBResponse
     */
    CompletableFuture<CreateDBResponse> createDB(CreateDBRequest request);

    /**
     * <b>description</b> :
     * <hr>
     * 
     * @param request the request parameters of CreateDBInstance  CreateDBInstanceRequest
     * @return CreateDBInstanceResponse
     */
    CompletableFuture<CreateDBInstanceResponse> createDBInstance(CreateDBInstanceRequest request);

    /**
     * <b>description</b> :
     * <p>The CreateDataImportTask operation creates a data import task. It supports importing SQL or CSV files stored in OSS or ECS, or directly passed files, into a destination database instance. By specifying the instance ID, database name, engine type, data source such as the OSS path, and import type, the system asynchronously or synchronously performs data write operations. This operation is applicable to scenarios such as data migration, initialization, and data backfilling. It returns a task ID for subsequent status query and management.</p>
     * 
     * @param request the request parameters of CreateDataImportTask  CreateDataImportTaskRequest
     * @return CreateDataImportTaskResponse
     */
    CompletableFuture<CreateDataImportTaskResponse> createDataImportTask(CreateDataImportTaskRequest request);

    /**
     * <b>description</b> :
     * <hr>
     * 
     * @param request the request parameters of CreateGatewayConsumerForPolarDBX  CreateGatewayConsumerForPolarDBXRequest
     * @return CreateGatewayConsumerForPolarDBXResponse
     */
    CompletableFuture<CreateGatewayConsumerForPolarDBXResponse> createGatewayConsumerForPolarDBX(CreateGatewayConsumerForPolarDBXRequest request);

    /**
     * @param request the request parameters of CreateGdnInstance  CreateGdnInstanceRequest
     * @return CreateGdnInstanceResponse
     */
    CompletableFuture<CreateGdnInstanceResponse> createGdnInstance(CreateGdnInstanceRequest request);

    /**
     * <b>description</b> :
     * <p>&lt;props=&quot;china&quot;&gt;For more information about instance accounts, see <a href="https://help.aliyun.com/document_detail/172163.html">Account management</a>.</p>
     * 
     * @param request the request parameters of CreateGdnStandbyMember  CreateGdnStandbyMemberRequest
     * @return CreateGdnStandbyMemberResponse
     */
    CompletableFuture<CreateGdnStandbyMemberResponse> createGdnStandbyMember(CreateGdnStandbyMemberRequest request);

    /**
     * <b>description</b> :
     * <p>&lt;props=&quot;china&quot;&gt;For more information about instance accounts, see <a href="https://help.aliyun.com/document_detail/172163.html">Account management</a>.</p>
     * 
     * @param request the request parameters of CreateMem0  CreateMem0Request
     * @return CreateMem0Response
     */
    CompletableFuture<CreateMem0Response> createMem0(CreateMem0Request request);

    /**
     * <b>description</b> :
     * <p>&lt;props=&quot;china&quot;&gt;For more information about instance accounts, see <a href="https://help.aliyun.com/document_detail/172163.html">Account management</a>.</p>
     * 
     * @param request the request parameters of CreateOpenSearch  CreateOpenSearchRequest
     * @return CreateOpenSearchResponse
     */
    CompletableFuture<CreateOpenSearchResponse> createOpenSearch(CreateOpenSearchRequest request);

    /**
     * <b>description</b> :
     * <p>&lt;props=&quot;china&quot;&gt;For more information about instance accounts, see <a href="https://help.aliyun.com/document_detail/172163.html">Account management</a>.</p>
     * 
     * @param request the request parameters of CreateOpenSearchAccount  CreateOpenSearchAccountRequest
     * @return CreateOpenSearchAccountResponse
     */
    CompletableFuture<CreateOpenSearchAccountResponse> createOpenSearchAccount(CreateOpenSearchAccountRequest request);

    /**
     * <b>description</b> :
     * <p>&lt;props=&quot;china&quot;&gt;For more information about instance accounts, see <a href="https://help.aliyun.com/document_detail/172163.html">Account management</a>.</p>
     * 
     * @param request the request parameters of CreateOpenSearchWhitelistGroup  CreateOpenSearchWhitelistGroupRequest
     * @return CreateOpenSearchWhitelistGroupResponse
     */
    CompletableFuture<CreateOpenSearchWhitelistGroupResponse> createOpenSearchWhitelistGroup(CreateOpenSearchWhitelistGroupRequest request);

    /**
     * <b>description</b> :
     * <hr>
     * 
     * @param request the request parameters of CreatePolardbxSupabaseInstance  CreatePolardbxSupabaseInstanceRequest
     * @return CreatePolardbxSupabaseInstanceResponse
     */
    CompletableFuture<CreatePolardbxSupabaseInstanceResponse> createPolardbxSupabaseInstance(CreatePolardbxSupabaseInstanceRequest request);

    /**
     * <b>description</b> :
     * <p>Creates an Agent file service instance.</p>
     * 
     * @param request the request parameters of CreatePxfs  CreatePxfsRequest
     * @return CreatePxfsResponse
     */
    CompletableFuture<CreatePxfsResponse> createPxfs(CreatePxfsRequest request);

    /**
     * <b>description</b> :
     * <p>Issues an access token for the Agent file service.</p>
     * 
     * @param request the request parameters of CreatePxfsAccessToken  CreatePxfsAccessTokenRequest
     * @return CreatePxfsAccessTokenResponse
     */
    CompletableFuture<CreatePxfsAccessTokenResponse> createPxfsAccessToken(CreatePxfsAccessTokenRequest request);

    /**
     * <b>description</b> :
     * <p>Creates an Agent file service tenant.</p>
     * 
     * @param request the request parameters of CreatePxfsTenant  CreatePxfsTenantRequest
     * @return CreatePxfsTenantResponse
     */
    CompletableFuture<CreatePxfsTenantResponse> createPxfsTenant(CreatePxfsTenantRequest request);

    /**
     * <b>description</b> :
     * <p>Creates a tenant identity for the Agent file service.</p>
     * 
     * @param request the request parameters of CreatePxfsUser  CreatePxfsUserRequest
     * @return CreatePxfsUserResponse
     */
    CompletableFuture<CreatePxfsUserResponse> createPxfsUser(CreatePxfsUserRequest request);

    /**
     * <b>description</b> :
     * <p>&lt;props=&quot;china&quot;&gt;For more information about instance accounts, see <a href="https://help.aliyun.com/document_detail/172163.html">Account management</a>.</p>
     * 
     * @param request the request parameters of CreatePxfuse  CreatePxfuseRequest
     * @return CreatePxfuseResponse
     */
    CompletableFuture<CreatePxfuseResponse> createPxfuse(CreatePxfuseRequest request);

    /**
     * <b>description</b> :
     * <p>Initiates a diagnostic task for the replication link during the data synchronization phase to check for anomalies such as latency, interruption, and data inconsistency.</p>
     * 
     * @param request the request parameters of CreateRplInspectionTask  CreateRplInspectionTaskRequest
     * @return CreateRplInspectionTaskResponse
     */
    CompletableFuture<CreateRplInspectionTaskResponse> createRplInspectionTask(CreateRplInspectionTaskRequest request);

    /**
     * @param request the request parameters of CreateSQLEvaluateTask  CreateSQLEvaluateTaskRequest
     * @return CreateSQLEvaluateTaskResponse
     */
    CompletableFuture<CreateSQLEvaluateTaskResponse> createSQLEvaluateTask(CreateSQLEvaluateTaskRequest request);

    /**
     * <b>description</b> :
     * <p>&lt;props=&quot;china&quot;&gt;For more information about instance accounts, see <a href="https://help.aliyun.com/document_detail/172163.html">Account management</a>.</p>
     * 
     * @param request the request parameters of CreateServiceAccount  CreateServiceAccountRequest
     * @return CreateServiceAccountResponse
     */
    CompletableFuture<CreateServiceAccountResponse> createServiceAccount(CreateServiceAccountRequest request);

    /**
     * @param request the request parameters of CreateStoragePool  CreateStoragePoolRequest
     * @return CreateStoragePoolResponse
     */
    CompletableFuture<CreateStoragePoolResponse> createStoragePool(CreateStoragePoolRequest request);

    /**
     * @param request the request parameters of CreateStructureImportTask  CreateStructureImportTaskRequest
     * @return CreateStructureImportTaskResponse
     */
    CompletableFuture<CreateStructureImportTaskResponse> createStructureImportTask(CreateStructureImportTaskRequest request);

    /**
     * <b>description</b> :
     * <hr>
     * 
     * @param request the request parameters of CreateSubCNInstance  CreateSubCNInstanceRequest
     * @return CreateSubCNInstanceResponse
     */
    CompletableFuture<CreateSubCNInstanceResponse> createSubCNInstance(CreateSubCNInstanceRequest request);

    /**
     * <b>description</b> :
     * <hr>
     * 
     * @param request the request parameters of CreateSupabaseNetType  CreateSupabaseNetTypeRequest
     * @return CreateSupabaseNetTypeResponse
     */
    CompletableFuture<CreateSupabaseNetTypeResponse> createSupabaseNetType(CreateSupabaseNetTypeRequest request);

    /**
     * @param request the request parameters of CreateSuperAccount  CreateSuperAccountRequest
     * @return CreateSuperAccountResponse
     */
    CompletableFuture<CreateSuperAccountResponse> createSuperAccount(CreateSuperAccountRequest request);

    /**
     * @param request the request parameters of CreateTransformOperation  CreateTransformOperationRequest
     * @return CreateTransformOperationResponse
     */
    CompletableFuture<CreateTransformOperationResponse> createTransformOperation(CreateTransformOperationRequest request);

    /**
     * @param request the request parameters of DeleteAccount  DeleteAccountRequest
     * @return DeleteAccountResponse
     */
    CompletableFuture<DeleteAccountResponse> deleteAccount(DeleteAccountRequest request);

    /**
     * <b>description</b> :
     * <p>Deletes the custom endpoint of a specified database instance and disables access to the domain name.</p>
     * 
     * @param request the request parameters of DeleteContext0  DeleteContext0Request
     * @return DeleteContext0Response
     */
    CompletableFuture<DeleteContext0Response> deleteContext0(DeleteContext0Request request);

    /**
     * <b>description</b> :
     * <p>Deletes the custom endpoint of a specified database instance and disables access to the domain name.</p>
     * 
     * @param request the request parameters of DeleteContextDB  DeleteContextDBRequest
     * @return DeleteContextDBResponse
     */
    CompletableFuture<DeleteContextDBResponse> deleteContextDB(DeleteContextDBRequest request);

    /**
     * <b>description</b> :
     * <p>Deletes the custom endpoint of a specified database instance and disables access through the domain name.</p>
     * 
     * @param request the request parameters of DeleteCustomEndpoint  DeleteCustomEndpointRequest
     * @return DeleteCustomEndpointResponse
     */
    CompletableFuture<DeleteCustomEndpointResponse> deleteCustomEndpoint(DeleteCustomEndpointRequest request);

    /**
     * @param request the request parameters of DeleteDB  DeleteDBRequest
     * @return DeleteDBResponse
     */
    CompletableFuture<DeleteDBResponse> deleteDB(DeleteDBRequest request);

    /**
     * @param request the request parameters of DeleteDBInstance  DeleteDBInstanceRequest
     * @return DeleteDBInstanceResponse
     */
    CompletableFuture<DeleteDBInstanceResponse> deleteDBInstance(DeleteDBInstanceRequest request);

    /**
     * <b>description</b> :
     * <p>Deletes a created assessment task and performs subsequent data import operations.</p>
     * 
     * @param request the request parameters of DeleteEvaluateAndImportTask  DeleteEvaluateAndImportTaskRequest
     * @return DeleteEvaluateAndImportTaskResponse
     */
    CompletableFuture<DeleteEvaluateAndImportTaskResponse> deleteEvaluateAndImportTask(DeleteEvaluateAndImportTaskRequest request);

    /**
     * @param request the request parameters of DeleteGdnInstance  DeleteGdnInstanceRequest
     * @return DeleteGdnInstanceResponse
     */
    CompletableFuture<DeleteGdnInstanceResponse> deleteGdnInstance(DeleteGdnInstanceRequest request);

    /**
     * <b>description</b> :
     * <p>Deletes the custom endpoint of a specified database instance and disables access to the domain name.</p>
     * 
     * @param request the request parameters of DeleteMem0  DeleteMem0Request
     * @return DeleteMem0Response
     */
    CompletableFuture<DeleteMem0Response> deleteMem0(DeleteMem0Request request);

    /**
     * <b>description</b> :
     * <p>Deletes the custom endpoint of a specified database instance and disables access to the domain name.</p>
     * 
     * @param request the request parameters of DeleteOpenSearch  DeleteOpenSearchRequest
     * @return DeleteOpenSearchResponse
     */
    CompletableFuture<DeleteOpenSearchResponse> deleteOpenSearch(DeleteOpenSearchRequest request);

    /**
     * <b>description</b> :
     * <p>&lt;props=&quot;china&quot;&gt;For more information about instance accounts, see <a href="https://help.aliyun.com/document_detail/172163.html">Account management</a>.</p>
     * 
     * @param request the request parameters of DeleteOpenSearchAccount  DeleteOpenSearchAccountRequest
     * @return DeleteOpenSearchAccountResponse
     */
    CompletableFuture<DeleteOpenSearchAccountResponse> deleteOpenSearchAccount(DeleteOpenSearchAccountRequest request);

    /**
     * <b>description</b> :
     * <ul>
     * <li>Binary log files are retained for 15 days by default.</li>
     * <li>The returned log list includes all log records whose end time is later than the query start time and whose start time is earlier than the query end time.</li>
     * <li>If DownloadLink is not NULL, you can use this URL to download the backup file. The URL is valid for two days after it is generated. Download the file before it expires.</li>
     * </ul>
     * 
     * @param request the request parameters of DeleteOpenSearchWhitelistGroup  DeleteOpenSearchWhitelistGroupRequest
     * @return DeleteOpenSearchWhitelistGroupResponse
     */
    CompletableFuture<DeleteOpenSearchWhitelistGroupResponse> deleteOpenSearchWhitelistGroup(DeleteOpenSearchWhitelistGroupRequest request);

    /**
     * <b>description</b> :
     * <hr>
     * 
     * @param request the request parameters of DeletePolardbxSupabaseInstance  DeletePolardbxSupabaseInstanceRequest
     * @return DeletePolardbxSupabaseInstanceResponse
     */
    CompletableFuture<DeletePolardbxSupabaseInstanceResponse> deletePolardbxSupabaseInstance(DeletePolardbxSupabaseInstanceRequest request);

    /**
     * <b>description</b> :
     * <p>Deletes an Agent file service instance.</p>
     * 
     * @param request the request parameters of DeletePxfs  DeletePxfsRequest
     * @return DeletePxfsResponse
     */
    CompletableFuture<DeletePxfsResponse> deletePxfs(DeletePxfsRequest request);

    /**
     * <b>description</b> :
     * <p>Deletes the tenant identity for the Agent file service.</p>
     * 
     * @param request the request parameters of DeletePxfsUser  DeletePxfsUserRequest
     * @return DeletePxfsUserResponse
     */
    CompletableFuture<DeletePxfsUserResponse> deletePxfsUser(DeletePxfsUserRequest request);

    /**
     * <b>description</b> :
     * <p>Deletes the custom endpoint of a specified database instance and disables access to the domain name.</p>
     * 
     * @param request the request parameters of DeletePxfuse  DeletePxfuseRequest
     * @return DeletePxfuseResponse
     */
    CompletableFuture<DeletePxfuseResponse> deletePxfuse(DeletePxfuseRequest request);

    /**
     * <b>description</b> :
     * <p>&lt;props=&quot;china&quot;&gt;For more information about instance accounts, see <a href="https://help.aliyun.com/document_detail/172163.html">Account management</a>.</p>
     * 
     * @param request the request parameters of DeleteServiceAccount  DeleteServiceAccountRequest
     * @return DeleteServiceAccountResponse
     */
    CompletableFuture<DeleteServiceAccountResponse> deleteServiceAccount(DeleteServiceAccountRequest request);

    /**
     * <b>description</b> :
     * <hr>
     * 
     * @param request the request parameters of DeleteSubCNInstance  DeleteSubCNInstanceRequest
     * @return DeleteSubCNInstanceResponse
     */
    CompletableFuture<DeleteSubCNInstanceResponse> deleteSubCNInstance(DeleteSubCNInstanceRequest request);

    /**
     * <b>description</b> :
     * <hr>
     * 
     * @param request the request parameters of DeleteSupabaseNetType  DeleteSupabaseNetTypeRequest
     * @return DeleteSupabaseNetTypeResponse
     */
    CompletableFuture<DeleteSupabaseNetTypeResponse> deleteSupabaseNetType(DeleteSupabaseNetTypeRequest request);

    /**
     * @param request the request parameters of DescribeAccountList  DescribeAccountListRequest
     * @return DescribeAccountListResponse
     */
    CompletableFuture<DescribeAccountListResponse> describeAccountList(DescribeAccountListRequest request);

    /**
     * @param request the request parameters of DescribeActiveOperationMaintainConf  DescribeActiveOperationMaintainConfRequest
     * @return DescribeActiveOperationMaintainConfResponse
     */
    CompletableFuture<DescribeActiveOperationMaintainConfResponse> describeActiveOperationMaintainConf(DescribeActiveOperationMaintainConfRequest request);

    /**
     * @param request the request parameters of DescribeActiveOperationTaskCount  DescribeActiveOperationTaskCountRequest
     * @return DescribeActiveOperationTaskCountResponse
     */
    CompletableFuture<DescribeActiveOperationTaskCountResponse> describeActiveOperationTaskCount(DescribeActiveOperationTaskCountRequest request);

    /**
     * @param request the request parameters of DescribeActiveOperationTasks  DescribeActiveOperationTasksRequest
     * @return DescribeActiveOperationTasksResponse
     */
    CompletableFuture<DescribeActiveOperationTasksResponse> describeActiveOperationTasks(DescribeActiveOperationTasksRequest request);

    /**
     * @param request the request parameters of DescribeArchiveTableList  DescribeArchiveTableListRequest
     * @return DescribeArchiveTableListResponse
     */
    CompletableFuture<DescribeArchiveTableListResponse> describeArchiveTableList(DescribeArchiveTableListRequest request);

    /**
     * @param request the request parameters of DescribeAvailableCrossRegions  DescribeAvailableCrossRegionsRequest
     * @return DescribeAvailableCrossRegionsResponse
     */
    CompletableFuture<DescribeAvailableCrossRegionsResponse> describeAvailableCrossRegions(DescribeAvailableCrossRegionsRequest request);

    /**
     * @param request the request parameters of DescribeBackupPolicy  DescribeBackupPolicyRequest
     * @return DescribeBackupPolicyResponse
     */
    CompletableFuture<DescribeBackupPolicyResponse> describeBackupPolicy(DescribeBackupPolicyRequest request);

    /**
     * @param request the request parameters of DescribeBackupSet  DescribeBackupSetRequest
     * @return DescribeBackupSetResponse
     */
    CompletableFuture<DescribeBackupSetResponse> describeBackupSet(DescribeBackupSetRequest request);

    /**
     * @param request the request parameters of DescribeBackupSetList  DescribeBackupSetListRequest
     * @return DescribeBackupSetListResponse
     */
    CompletableFuture<DescribeBackupSetListResponse> describeBackupSetList(DescribeBackupSetListRequest request);

    /**
     * <b>description</b> :
     * <ul>
     * <li>Binary log files are retained for 15 days by default.</li>
     * <li>The returned log list includes all log records whose end time is later than the query start time and whose start time is earlier than the query end time.</li>
     * <li>If DownloadLink is not NULL, you can download the backup file by using this URL. The URL is valid for two days after it is generated. Download the file before it expires.</li>
     * </ul>
     * 
     * @param request the request parameters of DescribeBinaryLogList  DescribeBinaryLogListRequest
     * @return DescribeBinaryLogListResponse
     */
    CompletableFuture<DescribeBinaryLogListResponse> describeBinaryLogList(DescribeBinaryLogListRequest request);

    /**
     * <b>description</b> :
     * <ul>
     * <li>Binary log files are retained for 15 days by default.</li>
     * <li>The returned log list includes all logs log record end time is after the query start time and log record start time is before the query end time.</li>
     * <li>When DownloadLink is not NULL, you can download the backup file from this URL. The URL is valid for 2 days after it is generated. Download the file before the expiration time.</li>
     * </ul>
     * 
     * @param request the request parameters of DescribeCdcClassList  DescribeCdcClassListRequest
     * @return DescribeCdcClassListResponse
     */
    CompletableFuture<DescribeCdcClassListResponse> describeCdcClassList(DescribeCdcClassListRequest request);

    /**
     * @param request the request parameters of DescribeCdcInfo  DescribeCdcInfoRequest
     * @return DescribeCdcInfoResponse
     */
    CompletableFuture<DescribeCdcInfoResponse> describeCdcInfo(DescribeCdcInfoRequest request);

    /**
     * <b>description</b> :
     * <ul>
     * <li>Binary log files are retained for 15 days by default.</li>
     * <li>The returned log list includes all log records whose end time is later than the query start time and whose start time is earlier than the query end time.</li>
     * <li>If DownloadLink is not NULL, you can download the backup file by using this URL. The URL is valid for two days after it is generated. Download the file before it expires.</li>
     * </ul>
     * 
     * @param request the request parameters of DescribeCdcVersionList  DescribeCdcVersionListRequest
     * @return DescribeCdcVersionListResponse
     */
    CompletableFuture<DescribeCdcVersionListResponse> describeCdcVersionList(DescribeCdcVersionListRequest request);

    /**
     * @param request the request parameters of DescribeCharacterSet  DescribeCharacterSetRequest
     * @return DescribeCharacterSetResponse
     */
    CompletableFuture<DescribeCharacterSetResponse> describeCharacterSet(DescribeCharacterSetRequest request);

    /**
     * @param request the request parameters of DescribeColdDataBasicInfo  DescribeColdDataBasicInfoRequest
     * @return DescribeColdDataBasicInfoResponse
     */
    CompletableFuture<DescribeColdDataBasicInfoResponse> describeColdDataBasicInfo(DescribeColdDataBasicInfoRequest request);

    /**
     * @param request the request parameters of DescribeColumnarClassList  DescribeColumnarClassListRequest
     * @return DescribeColumnarClassListResponse
     */
    CompletableFuture<DescribeColumnarClassListResponse> describeColumnarClassList(DescribeColumnarClassListRequest request);

    /**
     * @param request the request parameters of DescribeColumnarInfo  DescribeColumnarInfoRequest
     * @return DescribeColumnarInfoResponse
     */
    CompletableFuture<DescribeColumnarInfoResponse> describeColumnarInfo(DescribeColumnarInfoRequest request);

    /**
     * <b>description</b> :
     * <ul>
     * <li>Binary log files are retained for 15 days by default.</li>
     * <li>The returned log list includes all log records whose end time is later than the query start time and whose start time is earlier than the query end time.</li>
     * <li>If DownloadLink is not NULL, you can download the backup file by using this URL. The URL is valid for 2 days after it is generated. Download the file before it expires.</li>
     * </ul>
     * 
     * @param request the request parameters of DescribeColumnarVersionList  DescribeColumnarVersionListRequest
     * @return DescribeColumnarVersionListResponse
     */
    CompletableFuture<DescribeColumnarVersionListResponse> describeColumnarVersionList(DescribeColumnarVersionListRequest request);

    /**
     * @param request the request parameters of DescribeComponentPropeties  DescribeComponentPropetiesRequest
     * @return DescribeComponentPropetiesResponse
     */
    CompletableFuture<DescribeComponentPropetiesResponse> describeComponentPropeties(DescribeComponentPropetiesRequest request);

    /**
     * <b>description</b> :
     * <blockquote>
     * <ul>
     * <li>The SQL audit and analysis feature of PolarDB-X 2.0 is free of charge. However, Simple Log Service charges fees for storage space, read traffic, number of requests, data transformation, and data shipping. For more information about the SQL audit feature, see <a href="https://help.aliyun.com/document_detail/184619.html">Enable SQL audit and analysis</a>.</li>
     * </ul>
     * </blockquote>
     * 
     * @param request the request parameters of DescribeContext0Config  DescribeContext0ConfigRequest
     * @return DescribeContext0ConfigResponse
     */
    CompletableFuture<DescribeContext0ConfigResponse> describeContext0Config(DescribeContext0ConfigRequest request);

    /**
     * <b>description</b> :
     * <blockquote>
     * <ul>
     * <li>The SQL audit and analysis feature of PolarDB-X 2.0 is free of charge. However, Simple Log Service charges fees for storage space, read traffic, number of requests, data transformation, and data delivery. For more information about the SQL audit feature, see <a href="https://help.aliyun.com/document_detail/184619.html">Enable SQL audit and analysis</a>.</li>
     * </ul>
     * </blockquote>
     * 
     * @param request the request parameters of DescribeContext0Info  DescribeContext0InfoRequest
     * @return DescribeContext0InfoResponse
     */
    CompletableFuture<DescribeContext0InfoResponse> describeContext0Info(DescribeContext0InfoRequest request);

    /**
     * <b>description</b> :
     * <blockquote>
     * <ul>
     * <li>The SQL audit and analysis feature of PolarDB-X 2.0 is free of charge. However, Simple Log Service charges fees for storage space, read traffic, number of requests, data processing, and data shipping. For more information about the SQL audit feature, see <a href="https://help.aliyun.com/document_detail/184619.html">Enable SQL audit and analysis</a>.</li>
     * </ul>
     * </blockquote>
     * 
     * @param request the request parameters of DescribeContext0SecurityIps  DescribeContext0SecurityIpsRequest
     * @return DescribeContext0SecurityIpsResponse
     */
    CompletableFuture<DescribeContext0SecurityIpsResponse> describeContext0SecurityIps(DescribeContext0SecurityIpsRequest request);

    /**
     * <b>description</b> :
     * <blockquote>
     * <ul>
     * <li>The SQL audit and analysis feature of PolarDB-X 2.0 is free of charge. However, Simple Log Service charges fees for storage space, read traffic, number of requests, data transformation, and data shipping. For more information about the SQL audit feature, see <a href="https://help.aliyun.com/document_detail/184619.html">Enable SQL audit and analysis</a>.</li>
     * </ul>
     * </blockquote>
     * 
     * @param request the request parameters of DescribeContextDBConfig  DescribeContextDBConfigRequest
     * @return DescribeContextDBConfigResponse
     */
    CompletableFuture<DescribeContextDBConfigResponse> describeContextDBConfig(DescribeContextDBConfigRequest request);

    /**
     * <b>description</b> :
     * <blockquote>
     * <ul>
     * <li>The SQL audit and analysis feature of PolarDB-X 2.0 is free of charge. However, Simple Log Service charges fees for storage space, read traffic, number of requests, data transformation, and data shipping. For more information about the SQL audit feature, see <a href="https://help.aliyun.com/document_detail/184619.html">Enable SQL audit and analysis</a>.</li>
     * </ul>
     * </blockquote>
     * 
     * @param request the request parameters of DescribeContextDBInfo  DescribeContextDBInfoRequest
     * @return DescribeContextDBInfoResponse
     */
    CompletableFuture<DescribeContextDBInfoResponse> describeContextDBInfo(DescribeContextDBInfoRequest request);

    /**
     * <b>description</b> :
     * <blockquote>
     * <ul>
     * <li>The SQL audit and analysis feature of PolarDB-X 2.0 is free of charge. However, Simple Log Service charges fees for storage space, read traffic, number of requests, data transformation, and data delivery. For more information about the SQL audit feature, see <a href="https://help.aliyun.com/document_detail/184619.html">Enable SQL audit and analysis</a>.</li>
     * </ul>
     * </blockquote>
     * 
     * @param request the request parameters of DescribeContextDBSecurityIps  DescribeContextDBSecurityIpsRequest
     * @return DescribeContextDBSecurityIpsResponse
     */
    CompletableFuture<DescribeContextDBSecurityIpsResponse> describeContextDBSecurityIps(DescribeContextDBSecurityIpsRequest request);

    /**
     * <b>description</b> :
     * <p>Retrieves the list of custom endpoints configured by users to facilitate the management and viewing of private connections or VPC endpoint service settings.</p>
     * 
     * @param request the request parameters of DescribeCustomEndpointList  DescribeCustomEndpointListRequest
     * @return DescribeCustomEndpointListResponse
     */
    CompletableFuture<DescribeCustomEndpointListResponse> describeCustomEndpointList(DescribeCustomEndpointListRequest request);

    /**
     * <b>description</b> :
     * <p>This operation retrieves the list of custom endpoints configured by the user to facilitate the management and viewing of PrivateLink or VPC endpoint service settings.</p>
     * 
     * @param request the request parameters of DescribeDBInstanceAttribute  DescribeDBInstanceAttributeRequest
     * @return DescribeDBInstanceAttributeResponse
     */
    CompletableFuture<DescribeDBInstanceAttributeResponse> describeDBInstanceAttribute(DescribeDBInstanceAttributeRequest request);

    /**
     * @param request the request parameters of DescribeDBInstanceConfig  DescribeDBInstanceConfigRequest
     * @return DescribeDBInstanceConfigResponse
     */
    CompletableFuture<DescribeDBInstanceConfigResponse> describeDBInstanceConfig(DescribeDBInstanceConfigRequest request);

    /**
     * <b>description</b> :
     * <p>Retrieves a list of custom endpoints configured by the user to facilitate the management and viewing of private connections or VPC endpoint services.</p>
     * 
     * @param request the request parameters of DescribeDBInstanceEndpoint  DescribeDBInstanceEndpointRequest
     * @return DescribeDBInstanceEndpointResponse
     */
    CompletableFuture<DescribeDBInstanceEndpointResponse> describeDBInstanceEndpoint(DescribeDBInstanceEndpointRequest request);

    /**
     * @param request the request parameters of DescribeDBInstanceHA  DescribeDBInstanceHARequest
     * @return DescribeDBInstanceHAResponse
     */
    CompletableFuture<DescribeDBInstanceHAResponse> describeDBInstanceHA(DescribeDBInstanceHARequest request);

    /**
     * @param request the request parameters of DescribeDBInstanceSSL  DescribeDBInstanceSSLRequest
     * @return DescribeDBInstanceSSLResponse
     */
    CompletableFuture<DescribeDBInstanceSSLResponse> describeDBInstanceSSL(DescribeDBInstanceSSLRequest request);

    /**
     * @param request the request parameters of DescribeDBInstanceTDE  DescribeDBInstanceTDERequest
     * @return DescribeDBInstanceTDEResponse
     */
    CompletableFuture<DescribeDBInstanceTDEResponse> describeDBInstanceTDE(DescribeDBInstanceTDERequest request);

    /**
     * @param request the request parameters of DescribeDBInstanceTopology  DescribeDBInstanceTopologyRequest
     * @return DescribeDBInstanceTopologyResponse
     */
    CompletableFuture<DescribeDBInstanceTopologyResponse> describeDBInstanceTopology(DescribeDBInstanceTopologyRequest request);

    /**
     * @param request the request parameters of DescribeDBInstanceViaEndpoint  DescribeDBInstanceViaEndpointRequest
     * @return DescribeDBInstanceViaEndpointResponse
     */
    CompletableFuture<DescribeDBInstanceViaEndpointResponse> describeDBInstanceViaEndpoint(DescribeDBInstanceViaEndpointRequest request);

    /**
     * @param request the request parameters of DescribeDBInstances  DescribeDBInstancesRequest
     * @return DescribeDBInstancesResponse
     */
    CompletableFuture<DescribeDBInstancesResponse> describeDBInstances(DescribeDBInstancesRequest request);

    /**
     * <b>description</b> :
     * <p>Note: </p>
     * <ul>
     * <li>The <strong>endpoint</strong> for this operation is different from other operations. Use <strong>polardbx.aliyuncs.com</strong> for the Chinese mainland and Singapore regions, and use <strong>polardbx.{region id}.aliyunc.com</strong> for other regions.</li>
     * <li>If a &quot;service unavailable&quot; error occurs when debugging this API operation, check whether the <strong>endpoint</strong> is correct. You can switch the <strong>service address</strong> to <strong>Dubai</strong> or <strong>India</strong> to change the <strong>endpoint</strong> to <strong>polardbx.aliyuncs.com</strong>.</li>
     * </ul>
     * 
     * @param request the request parameters of DescribeDBNodePerformance  DescribeDBNodePerformanceRequest
     * @return DescribeDBNodePerformanceResponse
     */
    CompletableFuture<DescribeDBNodePerformanceResponse> describeDBNodePerformance(DescribeDBNodePerformanceRequest request);

    /**
     * @param request the request parameters of DescribeDataImportTaskInfo  DescribeDataImportTaskInfoRequest
     * @return DescribeDataImportTaskInfoResponse
     */
    CompletableFuture<DescribeDataImportTaskInfoResponse> describeDataImportTaskInfo(DescribeDataImportTaskInfoRequest request);

    /**
     * @param request the request parameters of DescribeDbList  DescribeDbListRequest
     * @return DescribeDbListResponse
     */
    CompletableFuture<DescribeDbListResponse> describeDbList(DescribeDbListRequest request);

    /**
     * @param request the request parameters of DescribeDistributeTableList  DescribeDistributeTableListRequest
     * @return DescribeDistributeTableListResponse
     */
    CompletableFuture<DescribeDistributeTableListResponse> describeDistributeTableList(DescribeDistributeTableListRequest request);

    /**
     * @param request the request parameters of DescribeEnabledCrossRegions  DescribeEnabledCrossRegionsRequest
     * @return DescribeEnabledCrossRegionsResponse
     */
    CompletableFuture<DescribeEnabledCrossRegionsResponse> describeEnabledCrossRegions(DescribeEnabledCrossRegionsRequest request);

    /**
     * @param request the request parameters of DescribeEvaluateAndImportTask  DescribeEvaluateAndImportTaskRequest
     * @return DescribeEvaluateAndImportTaskResponse
     */
    CompletableFuture<DescribeEvaluateAndImportTaskResponse> describeEvaluateAndImportTask(DescribeEvaluateAndImportTaskRequest request);

    /**
     * <b>description</b> :
     * <p>The CreateDataImportTask operation creates a data import task. It supports importing SQL or CSV files stored in OSS, on ECS instances, or directly passed in the request into a target database instance. By specifying the instance ID, database name, engine type, data source (such as the OSS path), and import type, the system asynchronously or synchronously writes data. This operation is suitable for scenarios such as data migration, initialization, and data backfilling. It returns a task ID for subsequent status query and management.</p>
     * 
     * @param request the request parameters of DescribeEvaluateAndImportTasks  DescribeEvaluateAndImportTasksRequest
     * @return DescribeEvaluateAndImportTasksResponse
     */
    CompletableFuture<DescribeEvaluateAndImportTasksResponse> describeEvaluateAndImportTasks(DescribeEvaluateAndImportTasksRequest request);

    /**
     * @param request the request parameters of DescribeEvents  DescribeEventsRequest
     * @return DescribeEventsResponse
     */
    CompletableFuture<DescribeEventsResponse> describeEvents(DescribeEventsRequest request);

    /**
     * @param request the request parameters of DescribeGdnInstances  DescribeGdnInstancesRequest
     * @return DescribeGdnInstancesResponse
     */
    CompletableFuture<DescribeGdnInstancesResponse> describeGdnInstances(DescribeGdnInstancesRequest request);

    /**
     * <b>description</b> :
     * <blockquote>
     * <ul>
     * <li>The SQL audit and analysis feature of PolarDB-X 2.0 is free of charge. However, Simple Log Service charges fees for storage space, read traffic, number of requests, data processing, and data shipping. For more information about the SQL audit feature, see <a href="https://help.aliyun.com/document_detail/184619.html">Enable SQL audit and analysis</a>.</li>
     * </ul>
     * </blockquote>
     * 
     * @param request the request parameters of DescribeMem0Info  DescribeMem0InfoRequest
     * @return DescribeMem0InfoResponse
     */
    CompletableFuture<DescribeMem0InfoResponse> describeMem0Info(DescribeMem0InfoRequest request);

    /**
     * <b>description</b> :
     * <blockquote>
     * <ul>
     * <li>The SQL audit and analysis feature of PolarDB-X 2.0 is free of charge. However, Log Service charges fees for storage space, read traffic, number of requests, data processing, and data shipping. For more information about the SQL audit feature, see <a href="https://help.aliyun.com/document_detail/184619.html">Enable SQL Audit and Analysis</a>.</li>
     * </ul>
     * </blockquote>
     * 
     * @param request the request parameters of DescribeMem0SecurityIps  DescribeMem0SecurityIpsRequest
     * @return DescribeMem0SecurityIpsResponse
     */
    CompletableFuture<DescribeMem0SecurityIpsResponse> describeMem0SecurityIps(DescribeMem0SecurityIpsRequest request);

    /**
     * @param request the request parameters of DescribeOpenBackupSet  DescribeOpenBackupSetRequest
     * @return DescribeOpenBackupSetResponse
     */
    CompletableFuture<DescribeOpenBackupSetResponse> describeOpenBackupSet(DescribeOpenBackupSetRequest request);

    /**
     * <b>description</b> :
     * <p>&lt;props=&quot;china&quot;&gt;For more information about instance accounts, see <a href="https://help.aliyun.com/document_detail/172163.html">Account management</a>.</p>
     * 
     * @param request the request parameters of DescribeOpenSearchAccountInfo  DescribeOpenSearchAccountInfoRequest
     * @return DescribeOpenSearchAccountInfoResponse
     */
    CompletableFuture<DescribeOpenSearchAccountInfoResponse> describeOpenSearchAccountInfo(DescribeOpenSearchAccountInfoRequest request);

    /**
     * <b>description</b> :
     * <p>During the data synchronization phase, initiates a diagnostic task for the replication task to check for anomalies such as latency, interruptions, and data inconsistency.</p>
     * 
     * @param request the request parameters of DescribeOpenSearchConnectionInfo  DescribeOpenSearchConnectionInfoRequest
     * @return DescribeOpenSearchConnectionInfoResponse
     */
    CompletableFuture<DescribeOpenSearchConnectionInfoResponse> describeOpenSearchConnectionInfo(DescribeOpenSearchConnectionInfoRequest request);

    /**
     * <b>description</b> :
     * <blockquote>
     * <ul>
     * <li>The SQL audit and analysis feature of PolarDB-X 2.0 is free of charge. However, Simple Log Service charges fees for storage space, read traffic, number of requests, data transformation, and data shipping. For more information about the SQL audit feature, see <a href="https://help.aliyun.com/document_detail/184619.html">Enable SQL audit and analysis</a>.</li>
     * </ul>
     * </blockquote>
     * 
     * @param request the request parameters of DescribeOpenSearchInfo  DescribeOpenSearchInfoRequest
     * @return DescribeOpenSearchInfoResponse
     */
    CompletableFuture<DescribeOpenSearchInfoResponse> describeOpenSearchInfo(DescribeOpenSearchInfoRequest request);

    /**
     * <b>description</b> :
     * <p>Retrieves a list of custom endpoints configured by the user to facilitate the management and viewing of private connection or VPC endpoint service settings.</p>
     * 
     * @param request the request parameters of DescribeOpenSearchInstances  DescribeOpenSearchInstancesRequest
     * @return DescribeOpenSearchInstancesResponse
     */
    CompletableFuture<DescribeOpenSearchInstancesResponse> describeOpenSearchInstances(DescribeOpenSearchInstancesRequest request);

    /**
     * <b>description</b> :
     * <p>This operation retrieves the list of virtual private clouds (VPCs) available under your account for instances, allowing you to select an appropriate network environment when creating or managing database instances.</p>
     * 
     * @param request the request parameters of DescribeOpenSearchNodes  DescribeOpenSearchNodesRequest
     * @return DescribeOpenSearchNodesResponse
     */
    CompletableFuture<DescribeOpenSearchNodesResponse> describeOpenSearchNodes(DescribeOpenSearchNodesRequest request);

    /**
     * <b>description</b> :
     * <p>&lt;props=&quot;china&quot;&gt;For more information about instance accounts, see <a href="https://help.aliyun.com/document_detail/172163.html">Account management</a>.</p>
     * 
     * @param request the request parameters of DescribeOpenSearchResourceUsage  DescribeOpenSearchResourceUsageRequest
     * @return DescribeOpenSearchResourceUsageResponse
     */
    CompletableFuture<DescribeOpenSearchResourceUsageResponse> describeOpenSearchResourceUsage(DescribeOpenSearchResourceUsageRequest request);

    /**
     * <b>description</b> :
     * <ul>
     * <li>Binary log files are retained for 15 days by default.</li>
     * <li>The returned log list includes all log records whose end time is later than the query start time and whose start time is earlier than the query end time.</li>
     * <li>If DownloadLink is not NULL, you can use this URL to download the backup file. The URL is valid for two days after it is generated. Download the file before it expires.</li>
     * </ul>
     * 
     * @param request the request parameters of DescribeOpenSearchTopology  DescribeOpenSearchTopologyRequest
     * @return DescribeOpenSearchTopologyResponse
     */
    CompletableFuture<DescribeOpenSearchTopologyResponse> describeOpenSearchTopology(DescribeOpenSearchTopologyRequest request);

    /**
     * <b>description</b> :
     * <ul>
     * <li>Binary log files are retained for 15 days by default.</li>
     * <li>The returned log list includes all log records whose end time is later than the query start time and whose start time is earlier than the query end time.</li>
     * <li>If DownloadLink is not NULL, you can download the backup file by using this URL. The URL is valid for two days after it is generated. Download the file before it expires.</li>
     * </ul>
     * 
     * @param request the request parameters of DescribeOpenSearchWhitelists  DescribeOpenSearchWhitelistsRequest
     * @return DescribeOpenSearchWhitelistsResponse
     */
    CompletableFuture<DescribeOpenSearchWhitelistsResponse> describeOpenSearchWhitelists(DescribeOpenSearchWhitelistsRequest request);

    /**
     * @param request the request parameters of DescribeParameterGroups  DescribeParameterGroupsRequest
     * @return DescribeParameterGroupsResponse
     */
    CompletableFuture<DescribeParameterGroupsResponse> describeParameterGroups(DescribeParameterGroupsRequest request);

    /**
     * @param request the request parameters of DescribeParameterTemplates  DescribeParameterTemplatesRequest
     * @return DescribeParameterTemplatesResponse
     */
    CompletableFuture<DescribeParameterTemplatesResponse> describeParameterTemplates(DescribeParameterTemplatesRequest request);

    /**
     * @param request the request parameters of DescribeParameters  DescribeParametersRequest
     * @return DescribeParametersResponse
     */
    CompletableFuture<DescribeParametersResponse> describeParameters(DescribeParametersRequest request);

    /**
     * @param request the request parameters of DescribePolarxDataNodes  DescribePolarxDataNodesRequest
     * @return DescribePolarxDataNodesResponse
     */
    CompletableFuture<DescribePolarxDataNodesResponse> describePolarxDataNodes(DescribePolarxDataNodesRequest request);

    /**
     * <b>description</b> :
     * <p>Queries the access token for the agent file service.</p>
     * 
     * @param request the request parameters of DescribePxfsAccessTokens  DescribePxfsAccessTokensRequest
     * @return DescribePxfsAccessTokensResponse
     */
    CompletableFuture<DescribePxfsAccessTokensResponse> describePxfsAccessTokens(DescribePxfsAccessTokensRequest request);

    /**
     * <b>description</b> :
     * <p>Queries the information of an Agent file service instance.</p>
     * 
     * @param request the request parameters of DescribePxfsInfo  DescribePxfsInfoRequest
     * @return DescribePxfsInfoResponse
     */
    CompletableFuture<DescribePxfsInfoResponse> describePxfsInfo(DescribePxfsInfoRequest request);

    /**
     * <b>description</b> :
     * <p>Queries the whitelist for the agent file service.</p>
     * 
     * @param request the request parameters of DescribePxfsSecurityIps  DescribePxfsSecurityIpsRequest
     * @return DescribePxfsSecurityIpsResponse
     */
    CompletableFuture<DescribePxfsSecurityIpsResponse> describePxfsSecurityIps(DescribePxfsSecurityIpsRequest request);

    /**
     * <b>description</b> :
     * <p>Queries the Agent file service tenant.</p>
     * 
     * @param request the request parameters of DescribePxfsTenant  DescribePxfsTenantRequest
     * @return DescribePxfsTenantResponse
     */
    CompletableFuture<DescribePxfsTenantResponse> describePxfsTenant(DescribePxfsTenantRequest request);

    /**
     * <b>description</b> :
     * <p>Queries the tenant identity of the Agent file service.</p>
     * 
     * @param request the request parameters of DescribePxfsUsers  DescribePxfsUsersRequest
     * @return DescribePxfsUsersResponse
     */
    CompletableFuture<DescribePxfsUsersResponse> describePxfsUsers(DescribePxfsUsersRequest request);

    /**
     * <b>description</b> :
     * <blockquote>
     * <ul>
     * <li>The SQL audit and analysis feature of PolarDB-X 2.0 is free of charge. However, Simple Log Service charges fees for storage space, read traffic, number of requests, data transformation, and data shipping. For more information about the SQL audit feature, see <a href="https://help.aliyun.com/document_detail/184619.html">Enable SQL audit and analysis</a>.</li>
     * </ul>
     * </blockquote>
     * 
     * @param request the request parameters of DescribePxfuseInfo  DescribePxfuseInfoRequest
     * @return DescribePxfuseInfoResponse
     */
    CompletableFuture<DescribePxfuseInfoResponse> describePxfuseInfo(DescribePxfuseInfoRequest request);

    /**
     * <b>description</b> :
     * <blockquote>
     * <ul>
     * <li>The SQL audit and analysis feature of PolarDB-X 2.0 is free of charge. However, Simple Log Service charges fees for storage space, read traffic, number of requests, data transformation, and data shipping. For more information about the SQL audit feature, see <a href="https://help.aliyun.com/document_detail/184619.html">Enable SQL audit and analysis</a>.</li>
     * </ul>
     * </blockquote>
     * 
     * @param request the request parameters of DescribePxfuseSecurityIps  DescribePxfuseSecurityIpsRequest
     * @return DescribePxfuseSecurityIpsResponse
     */
    CompletableFuture<DescribePxfuseSecurityIpsResponse> describePxfuseSecurityIps(DescribePxfuseSecurityIpsRequest request);

    /**
     * <b>description</b> :
     * <p>Retrieves the list of virtual private clouds (VPCs) available in your account for instances, so that you can select an appropriate network environment when creating or managing database instances.</p>
     * 
     * @param request the request parameters of DescribeRdsVpcs  DescribeRdsVpcsRequest
     * @return DescribeRdsVpcsResponse
     */
    CompletableFuture<DescribeRdsVpcsResponse> describeRdsVpcs(DescribeRdsVpcsRequest request);

    /**
     * <b>description</b> :
     * <p>Retrieves the list of virtual private clouds (VPCs) available in your account to help you select an appropriate network environment when you create or manage database instances.</p>
     * 
     * @param request the request parameters of DescribeRdsVswitches  DescribeRdsVswitchesRequest
     * @return DescribeRdsVswitchesResponse
     */
    CompletableFuture<DescribeRdsVswitchesResponse> describeRdsVswitches(DescribeRdsVswitchesRequest request);

    /**
     * @param request the request parameters of DescribeRegions  DescribeRegionsRequest
     * @return DescribeRegionsResponse
     */
    CompletableFuture<DescribeRegionsResponse> describeRegions(DescribeRegionsRequest request);

    /**
     * <b>description</b> :
     * <p>During the data synchronization phase, proactively initiates a diagnostic task for the replication task to check for anomalies such as latency, interruption, and data inconsistency.</p>
     * 
     * @param request the request parameters of DescribeRplInspectionTask  DescribeRplInspectionTaskRequest
     * @return DescribeRplInspectionTaskResponse
     */
    CompletableFuture<DescribeRplInspectionTaskResponse> describeRplInspectionTask(DescribeRplInspectionTaskRequest request);

    /**
     * @param request the request parameters of DescribeScaleOutMigrateTaskList  DescribeScaleOutMigrateTaskListRequest
     * @return DescribeScaleOutMigrateTaskListResponse
     */
    CompletableFuture<DescribeScaleOutMigrateTaskListResponse> describeScaleOutMigrateTaskList(DescribeScaleOutMigrateTaskListRequest request);

    /**
     * @param request the request parameters of DescribeSecurityIps  DescribeSecurityIpsRequest
     * @return DescribeSecurityIpsResponse
     */
    CompletableFuture<DescribeSecurityIpsResponse> describeSecurityIps(DescribeSecurityIpsRequest request);

    /**
     * <b>description</b> :
     * <p>&lt;props=&quot;china&quot;&gt;For more information about instance accounts, see <a href="https://help.aliyun.com/document_detail/172163.html">Account management</a>.</p>
     * 
     * @param request the request parameters of DescribeServiceAccount  DescribeServiceAccountRequest
     * @return DescribeServiceAccountResponse
     */
    CompletableFuture<DescribeServiceAccountResponse> describeServiceAccount(DescribeServiceAccountRequest request);

    /**
     * @param request the request parameters of DescribeShowStorageInfo  DescribeShowStorageInfoRequest
     * @return DescribeShowStorageInfoResponse
     */
    CompletableFuture<DescribeShowStorageInfoResponse> describeShowStorageInfo(DescribeShowStorageInfoRequest request);

    /**
     * @param request the request parameters of DescribeSlowLogRecords  DescribeSlowLogRecordsRequest
     * @return DescribeSlowLogRecordsResponse
     */
    CompletableFuture<DescribeSlowLogRecordsResponse> describeSlowLogRecords(DescribeSlowLogRecordsRequest request);

    /**
     * <b>description</b> :
     * <blockquote>
     * <ul>
     * <li>The SQL audit and analysis feature of PolarDB-X 2.0 is free of charge. However, Simple Log Service charges fees for storage space, read traffic, number of requests, data transformation, and data shipping. For more information about the SQL audit feature, see <a href="https://help.aliyun.com/document_detail/184619.html">Enable SQL audit and analysis</a>.</li>
     * </ul>
     * </blockquote>
     * 
     * @param request the request parameters of DescribeSqlAuditInfo  DescribeSqlAuditInfoRequest
     * @return DescribeSqlAuditInfoResponse
     */
    CompletableFuture<DescribeSqlAuditInfoResponse> describeSqlAuditInfo(DescribeSqlAuditInfoRequest request);

    /**
     * @param request the request parameters of DescribeSqlFlashbackTaskList  DescribeSqlFlashbackTaskListRequest
     * @return DescribeSqlFlashbackTaskListResponse
     */
    CompletableFuture<DescribeSqlFlashbackTaskListResponse> describeSqlFlashbackTaskList(DescribeSqlFlashbackTaskListRequest request);

    /**
     * @param request the request parameters of DescribeStoragePoolInfo  DescribeStoragePoolInfoRequest
     * @return DescribeStoragePoolInfoResponse
     */
    CompletableFuture<DescribeStoragePoolInfoResponse> describeStoragePoolInfo(DescribeStoragePoolInfoRequest request);

    /**
     * <b>description</b> :
     * <p>The CreateDataImportTask operation creates a data import task. It supports importing SQL or CSV files stored in OSS, on ECS instances, or directly passed in the request into a target database instance. By specifying the instance ID, database name, engine type, data source (such as the OSS path), and import type, the system asynchronously or synchronously performs data write operations. This operation is applicable to scenarios such as data migration, initialization, and data backfilling. It returns a task ID for subsequent status query and management.</p>
     * 
     * @param request the request parameters of DescribeStructureImportTaskInfo  DescribeStructureImportTaskInfoRequest
     * @return DescribeStructureImportTaskInfoResponse
     */
    CompletableFuture<DescribeStructureImportTaskInfoResponse> describeStructureImportTaskInfo(DescribeStructureImportTaskInfoRequest request);

    /**
     * <b>description</b> :
     * <ul>
     * <li>Binary log files are retained for 15 days by default.</li>
     * <li>The returned log list includes all logs whose log record end time is after the query start time and whose log record start time is before the query end time.</li>
     * <li>If DownloadLink is not NULL, you can use this URL to download the backup file. The URL is valid for 2 days after it is generated. Download the file before it expires.</li>
     * </ul>
     * 
     * @param request the request parameters of DescribeSupabaseApiKey  DescribeSupabaseApiKeyRequest
     * @return DescribeSupabaseApiKeyResponse
     */
    CompletableFuture<DescribeSupabaseApiKeyResponse> describeSupabaseApiKey(DescribeSupabaseApiKeyRequest request);

    /**
     * <b>description</b> :
     * <hr>
     * 
     * @param request the request parameters of DescribeSupabaseInstanceAttribute  DescribeSupabaseInstanceAttributeRequest
     * @return DescribeSupabaseInstanceAttributeResponse
     */
    CompletableFuture<DescribeSupabaseInstanceAttributeResponse> describeSupabaseInstanceAttribute(DescribeSupabaseInstanceAttributeRequest request);

    /**
     * <b>description</b> :
     * <p>Retrieves the list of custom endpoints configured by the user to facilitate the management and viewing of private connections or VPC endpoint service settings.</p>
     * 
     * @param request the request parameters of DescribeSupabaseInstances  DescribeSupabaseInstancesRequest
     * @return DescribeSupabaseInstancesResponse
     */
    CompletableFuture<DescribeSupabaseInstancesResponse> describeSupabaseInstances(DescribeSupabaseInstancesRequest request);

    /**
     * <b>description</b> :
     * <ul>
     * <li>Binary log files are retained for 15 days by default.</li>
     * <li>The returned log list includes all log records whose log record end time is after the query start time and whose log record start time is before the query end time.</li>
     * <li>If DownloadLink is not NULL, you can download the backup file by using this URL. The URL is valid for 2 days after it is generated. Download the file before it expires.</li>
     * </ul>
     * 
     * @param request the request parameters of DescribeSupabaseIpWhitelist  DescribeSupabaseIpWhitelistRequest
     * @return DescribeSupabaseIpWhitelistResponse
     */
    CompletableFuture<DescribeSupabaseIpWhitelistResponse> describeSupabaseIpWhitelist(DescribeSupabaseIpWhitelistRequest request);

    /**
     * @param request the request parameters of DescribeTags  DescribeTagsRequest
     * @return DescribeTagsResponse
     */
    CompletableFuture<DescribeTagsResponse> describeTags(DescribeTagsRequest request);

    /**
     * @param request the request parameters of DescribeTasks  DescribeTasksRequest
     * @return DescribeTasksResponse
     */
    CompletableFuture<DescribeTasksResponse> describeTasks(DescribeTasksRequest request);

    /**
     * @param request the request parameters of DescribeTransformStatus  DescribeTransformStatusRequest
     * @return DescribeTransformStatusResponse
     */
    CompletableFuture<DescribeTransformStatusResponse> describeTransformStatus(DescribeTransformStatusRequest request);

    /**
     * @param request the request parameters of DescribeUserEncryptionKeyList  DescribeUserEncryptionKeyListRequest
     * @return DescribeUserEncryptionKeyListResponse
     */
    CompletableFuture<DescribeUserEncryptionKeyListResponse> describeUserEncryptionKeyList(DescribeUserEncryptionKeyListRequest request);

    /**
     * <b>description</b> :
     * <p>&lt;props=&quot;china&quot;&gt;For more information about instance accounts, see <a href="https://help.aliyun.com/document_detail/172163.html">Account management</a>.</p>
     * 
     * @param request the request parameters of DisableOpenSearchPublicEndpoint  DisableOpenSearchPublicEndpointRequest
     * @return DisableOpenSearchPublicEndpointResponse
     */
    CompletableFuture<DisableOpenSearchPublicEndpointResponse> disableOpenSearchPublicEndpoint(DisableOpenSearchPublicEndpointRequest request);

    /**
     * @param request the request parameters of DisableRightsSeparation  DisableRightsSeparationRequest
     * @return DisableRightsSeparationResponse
     */
    CompletableFuture<DisableRightsSeparationResponse> disableRightsSeparation(DisableRightsSeparationRequest request);

    /**
     * <b>description</b> :
     * <blockquote>
     * <p>After the SQL audit and analysis feature is disabled, data is no longer written to Simple Log Service. However, you can still view historical data, which incurs storage and indexing fees. You can delete all data to deactivate Simple Log Service. After Simple Log Service is deactivated, no further fees are incurred. For more information about deactivating Simple Log Service, see <a href="https://help.aliyun.com/document_detail/90650.html">Deactivate Simple Log Service</a>.</p>
     * </blockquote>
     * 
     * @param request the request parameters of DisableSqlAudit  DisableSqlAuditRequest
     * @return DisableSqlAuditResponse
     */
    CompletableFuture<DisableSqlAuditResponse> disableSqlAudit(DisableSqlAuditRequest request);

    /**
     * <b>description</b> :
     * <p>&lt;props=&quot;china&quot;&gt;For more information about instance accounts, see <a href="https://help.aliyun.com/document_detail/172163.html">Account management</a>.</p>
     * 
     * @param request the request parameters of EnableOpenSearchPublicEndpoint  EnableOpenSearchPublicEndpointRequest
     * @return EnableOpenSearchPublicEndpointResponse
     */
    CompletableFuture<EnableOpenSearchPublicEndpointResponse> enableOpenSearchPublicEndpoint(EnableOpenSearchPublicEndpointRequest request);

    /**
     * @param request the request parameters of EnableRightsSeparation  EnableRightsSeparationRequest
     * @return EnableRightsSeparationResponse
     */
    CompletableFuture<EnableRightsSeparationResponse> enableRightsSeparation(EnableRightsSeparationRequest request);

    /**
     * <b>description</b> :
     * <blockquote>
     * <ul>
     * <li>The SQL audit and analysis feature of PolarDB-X 2.0 is free of charge. However, Simple Log Service charges fees for storage space, read traffic, number of requests, data transformation, and data shipping. For more information about the SQL audit feature, see <a href="https://help.aliyun.com/document_detail/184619.html">Enable SQL audit and analysis</a>.</li>
     * </ul>
     * </blockquote>
     * 
     * @param request the request parameters of EnableSqlAudit  EnableSqlAuditRequest
     * @return EnableSqlAuditResponse
     */
    CompletableFuture<EnableSqlAuditResponse> enableSqlAudit(EnableSqlAuditRequest request);

    /**
     * <b>description</b> :
     * <p>Deletes the custom endpoint of a specified database instance and disables access to the domain name.</p>
     * 
     * @param request the request parameters of ExecuteMetaQuery  ExecuteMetaQueryRequest
     * @return ExecuteMetaQueryResponse
     */
    CompletableFuture<ExecuteMetaQueryResponse> executeMetaQuery(ExecuteMetaQueryRequest request);

    /**
     * <b>description</b> :
     * <p>Queries the list of PXFS tenants under a specified PolarDB-X instance and returns the tenant quota, throttling, and usage information.</p>
     * 
     * @param request the request parameters of ListPxfsTenants  ListPxfsTenantsRequest
     * @return ListPxfsTenantsResponse
     */
    CompletableFuture<ListPxfsTenantsResponse> listPxfsTenants(ListPxfsTenantsRequest request);

    /**
     * @param request the request parameters of ListTagResources  ListTagResourcesRequest
     * @return ListTagResourcesResponse
     */
    CompletableFuture<ListTagResourcesResponse> listTagResources(ListTagResourcesRequest request);

    /**
     * @param request the request parameters of MigrateDBInstance  MigrateDBInstanceRequest
     * @return MigrateDBInstanceResponse
     */
    CompletableFuture<MigrateDBInstanceResponse> migrateDBInstance(MigrateDBInstanceRequest request);

    /**
     * @param request the request parameters of ModifyAccountDescription  ModifyAccountDescriptionRequest
     * @return ModifyAccountDescriptionResponse
     */
    CompletableFuture<ModifyAccountDescriptionResponse> modifyAccountDescription(ModifyAccountDescriptionRequest request);

    /**
     * @param request the request parameters of ModifyAccountPrivilege  ModifyAccountPrivilegeRequest
     * @return ModifyAccountPrivilegeResponse
     */
    CompletableFuture<ModifyAccountPrivilegeResponse> modifyAccountPrivilege(ModifyAccountPrivilegeRequest request);

    /**
     * @param request the request parameters of ModifyActiveOperationMaintainConf  ModifyActiveOperationMaintainConfRequest
     * @return ModifyActiveOperationMaintainConfResponse
     */
    CompletableFuture<ModifyActiveOperationMaintainConfResponse> modifyActiveOperationMaintainConf(ModifyActiveOperationMaintainConfRequest request);

    /**
     * @param request the request parameters of ModifyActiveOperationTasks  ModifyActiveOperationTasksRequest
     * @return ModifyActiveOperationTasksResponse
     */
    CompletableFuture<ModifyActiveOperationTasksResponse> modifyActiveOperationTasks(ModifyActiveOperationTasksRequest request);

    /**
     * <b>description</b> :
     * <hr>
     * 
     * @param request the request parameters of ModifyCdcClass  ModifyCdcClassRequest
     * @return ModifyCdcClassResponse
     */
    CompletableFuture<ModifyCdcClassResponse> modifyCdcClass(ModifyCdcClassRequest request);

    /**
     * <b>description</b> :
     * <hr>
     * 
     * @param request the request parameters of ModifyColumnarClass  ModifyColumnarClassRequest
     * @return ModifyColumnarClassResponse
     */
    CompletableFuture<ModifyColumnarClassResponse> modifyColumnarClass(ModifyColumnarClassRequest request);

    /**
     * <b>description</b> :
     * <hr>
     * 
     * @param request the request parameters of ModifyContext0SecurityIps  ModifyContext0SecurityIpsRequest
     * @return ModifyContext0SecurityIpsResponse
     */
    CompletableFuture<ModifyContext0SecurityIpsResponse> modifyContext0SecurityIps(ModifyContext0SecurityIpsRequest request);

    /**
     * <b>description</b> :
     * <hr>
     * 
     * @param request the request parameters of ModifyContextDBSecurityIps  ModifyContextDBSecurityIpsRequest
     * @return ModifyContextDBSecurityIpsResponse
     */
    CompletableFuture<ModifyContextDBSecurityIpsResponse> modifyContextDBSecurityIps(ModifyContextDBSecurityIpsRequest request);

    /**
     * <b>description</b> :
     * <p>In PolarDB-X, in addition to the default primary endpoint and read-only endpoint, you can create custom endpoints to implement more flexible read/write splitting, load balancing, or business isolation strategies. The ModifyCustomEndpoint operation allows you to dynamically adjust the attributes of these custom endpoints without restarting the instance.</p>
     * 
     * @param request the request parameters of ModifyCustomEndpoint  ModifyCustomEndpointRequest
     * @return ModifyCustomEndpointResponse
     */
    CompletableFuture<ModifyCustomEndpointResponse> modifyCustomEndpoint(ModifyCustomEndpointRequest request);

    /**
     * <b>description</b> :
     * <p>Deletes the custom endpoint of a specified database instance and disables access through the domain name.</p>
     * 
     * @param request the request parameters of ModifyCustomEndpointNet  ModifyCustomEndpointNetRequest
     * @return ModifyCustomEndpointNetResponse
     */
    CompletableFuture<ModifyCustomEndpointNetResponse> modifyCustomEndpointNet(ModifyCustomEndpointNetRequest request);

    /**
     * @param request the request parameters of ModifyDBInstanceClass  ModifyDBInstanceClassRequest
     * @return ModifyDBInstanceClassResponse
     */
    CompletableFuture<ModifyDBInstanceClassResponse> modifyDBInstanceClass(ModifyDBInstanceClassRequest request);

    /**
     * @param request the request parameters of ModifyDBInstanceConfig  ModifyDBInstanceConfigRequest
     * @return ModifyDBInstanceConfigResponse
     */
    CompletableFuture<ModifyDBInstanceConfigResponse> modifyDBInstanceConfig(ModifyDBInstanceConfigRequest request);

    /**
     * @param request the request parameters of ModifyDBInstanceConnectionString  ModifyDBInstanceConnectionStringRequest
     * @return ModifyDBInstanceConnectionStringResponse
     */
    CompletableFuture<ModifyDBInstanceConnectionStringResponse> modifyDBInstanceConnectionString(ModifyDBInstanceConnectionStringRequest request);

    /**
     * @param request the request parameters of ModifyDBInstanceDescription  ModifyDBInstanceDescriptionRequest
     * @return ModifyDBInstanceDescriptionResponse
     */
    CompletableFuture<ModifyDBInstanceDescriptionResponse> modifyDBInstanceDescription(ModifyDBInstanceDescriptionRequest request);

    /**
     * <b>description</b> :
     * <hr>
     * 
     * @param request the request parameters of ModifyDBInstanceMaintainTime  ModifyDBInstanceMaintainTimeRequest
     * @return ModifyDBInstanceMaintainTimeResponse
     */
    CompletableFuture<ModifyDBInstanceMaintainTimeResponse> modifyDBInstanceMaintainTime(ModifyDBInstanceMaintainTimeRequest request);

    /**
     * <b>description</b> :
     * <hr>
     * 
     * @param request the request parameters of ModifyDBInstanceVip  ModifyDBInstanceVipRequest
     * @return ModifyDBInstanceVipResponse
     */
    CompletableFuture<ModifyDBInstanceVipResponse> modifyDBInstanceVip(ModifyDBInstanceVipRequest request);

    /**
     * @param request the request parameters of ModifyDatabaseDescription  ModifyDatabaseDescriptionRequest
     * @return ModifyDatabaseDescriptionResponse
     */
    CompletableFuture<ModifyDatabaseDescriptionResponse> modifyDatabaseDescription(ModifyDatabaseDescriptionRequest request);

    /**
     * <b>description</b> :
     * <hr>
     * 
     * @param request the request parameters of ModifyEngineMigration  ModifyEngineMigrationRequest
     * @return ModifyEngineMigrationResponse
     */
    CompletableFuture<ModifyEngineMigrationResponse> modifyEngineMigration(ModifyEngineMigrationRequest request);

    /**
     * <b>description</b> :
     * <hr>
     * 
     * @param request the request parameters of ModifyMem0SecurityIps  ModifyMem0SecurityIpsRequest
     * @return ModifyMem0SecurityIpsResponse
     */
    CompletableFuture<ModifyMem0SecurityIpsResponse> modifyMem0SecurityIps(ModifyMem0SecurityIpsRequest request);

    /**
     * <b>description</b> :
     * <hr>
     * 
     * @param request the request parameters of ModifyOpenSearchAccessProtocol  ModifyOpenSearchAccessProtocolRequest
     * @return ModifyOpenSearchAccessProtocolResponse
     */
    CompletableFuture<ModifyOpenSearchAccessProtocolResponse> modifyOpenSearchAccessProtocol(ModifyOpenSearchAccessProtocolRequest request);

    /**
     * <b>description</b> :
     * <hr>
     * 
     * @param request the request parameters of ModifyOpenSearchClass  ModifyOpenSearchClassRequest
     * @return ModifyOpenSearchClassResponse
     */
    CompletableFuture<ModifyOpenSearchClassResponse> modifyOpenSearchClass(ModifyOpenSearchClassRequest request);

    /**
     * <b>description</b> :
     * <hr>
     * 
     * @param request the request parameters of ModifyOpenSearchWhitelistGroup  ModifyOpenSearchWhitelistGroupRequest
     * @return ModifyOpenSearchWhitelistGroupResponse
     */
    CompletableFuture<ModifyOpenSearchWhitelistGroupResponse> modifyOpenSearchWhitelistGroup(ModifyOpenSearchWhitelistGroupRequest request);

    /**
     * @param request the request parameters of ModifyParameter  ModifyParameterRequest
     * @return ModifyParameterResponse
     */
    CompletableFuture<ModifyParameterResponse> modifyParameter(ModifyParameterRequest request);

    /**
     * <b>description</b> :
     * <p>Modifies the whitelist for the Agent file service.</p>
     * 
     * @param request the request parameters of ModifyPxfsSecurityIps  ModifyPxfsSecurityIpsRequest
     * @return ModifyPxfsSecurityIpsResponse
     */
    CompletableFuture<ModifyPxfsSecurityIpsResponse> modifyPxfsSecurityIps(ModifyPxfsSecurityIpsRequest request);

    /**
     * <b>description</b> :
     * <p>Adjusts the storage capacity quota, file count quota, maximum request rate, and maximum write bandwidth of a specified PXFS tenant. Parameters that are not passed remain unchanged.</p>
     * 
     * @param request the request parameters of ModifyPxfsTenantQuota  ModifyPxfsTenantQuotaRequest
     * @return ModifyPxfsTenantQuotaResponse
     */
    CompletableFuture<ModifyPxfsTenantQuotaResponse> modifyPxfsTenantQuota(ModifyPxfsTenantQuotaRequest request);

    /**
     * <b>description</b> :
     * <hr>
     * 
     * @param request the request parameters of ModifyPxfuseSecurityIps  ModifyPxfuseSecurityIpsRequest
     * @return ModifyPxfuseSecurityIpsResponse
     */
    CompletableFuture<ModifyPxfuseSecurityIpsResponse> modifyPxfuseSecurityIps(ModifyPxfuseSecurityIpsRequest request);

    /**
     * @param request the request parameters of ModifySecurityIps  ModifySecurityIpsRequest
     * @return ModifySecurityIpsResponse
     */
    CompletableFuture<ModifySecurityIpsResponse> modifySecurityIps(ModifySecurityIpsRequest request);

    /**
     * <b>description</b> :
     * <hr>
     * 
     * @param request the request parameters of ModifySupabaseDashboardPassword  ModifySupabaseDashboardPasswordRequest
     * @return ModifySupabaseDashboardPasswordResponse
     */
    CompletableFuture<ModifySupabaseDashboardPasswordResponse> modifySupabaseDashboardPassword(ModifySupabaseDashboardPasswordRequest request);

    /**
     * <b>description</b> :
     * <hr>
     * 
     * @param request the request parameters of ModifySupabaseSecurityIPList  ModifySupabaseSecurityIPListRequest
     * @return ModifySupabaseSecurityIPListResponse
     */
    CompletableFuture<ModifySupabaseSecurityIPListResponse> modifySupabaseSecurityIPList(ModifySupabaseSecurityIPListRequest request);

    /**
     * @param request the request parameters of PreCheckSqlFlashbackTask  PreCheckSqlFlashbackTaskRequest
     * @return PreCheckSqlFlashbackTaskResponse
     */
    CompletableFuture<PreCheckSqlFlashbackTaskResponse> preCheckSqlFlashbackTask(PreCheckSqlFlashbackTaskRequest request);

    /**
     * <b>description</b> :
     * <hr>
     * 
     * @param request the request parameters of QueryColumnarLog  QueryColumnarLogRequest
     * @return QueryColumnarLogResponse
     */
    CompletableFuture<QueryColumnarLogResponse> queryColumnarLog(QueryColumnarLogRequest request);

    /**
     * <b>description</b> :
     * <hr>
     * 
     * @param request the request parameters of QueryColumnarLogSSE  QueryColumnarLogSSERequest
     * @return QueryColumnarLogSSEResponse
     */
    CompletableFuture<QueryColumnarLogSSEResponse> queryColumnarLogSSE(QueryColumnarLogSSERequest request);

    ResponseIterable<QueryColumnarLogSSEResponseBody> queryColumnarLogSSEWithResponseIterable(QueryColumnarLogSSERequest request);

    /**
     * <b>description</b> :
     * <p>Specify the target instance and <code>Key</code>. The API operation executes the corresponding read-only SHOW query based on the <code>Key</code>. To specify a database or table, pass the original name, and the API operation constructs the query. If you call this operation as a RAM user, you must have the <code>polardbx:QueryShow</code> permission on the target instance.
     * For Enterprise Edition, compute nodes are queried. For Standard Edition, the primary storage node is queried. Available query types, <code>Full</code> parameter support, and returned columns vary based on the version and kernel capabilities. If the target instance cannot execute the selected query, the API operation may return <code>UnsupportedCapability</code>.
     * Each pagination request triggers a new query. Real-time data such as sessions, locks, and transactions may change between calls. If a single query returns more than 5,000 rows or a single page exceeds 60 KiB, <code>MetaQueryResultExceeded</code> is returned. If a single page is too large, reduce <code>PageSize</code>.
     * The following table lists the default SQL statements executed. <code>{db}</code> and <code>{table}</code> are derived from <code>DatabaseName</code> and <code>TableName</code>, respectively. Queries that require a database name but do not specify it in the SQL statement are executed in the specified database. If <code>Full=true</code> is specified, the API operation uses <code>SHOW FULL</code>, and support is determined by the target kernel. <code>?</code> represents the bound variable name.</p>
     * <table>
     * <thead>
     * <tr>
     * <th>Key</th>
     * <th>Query content</th>
     * <th>Name parameters</th>
     * <th>Corresponding SQL</th>
     * </tr>
     * </thead>
     * <tbody><tr>
     * <td><code>DATABASES</code></td>
     * <td>Database list</td>
     * <td>None</td>
     * <td><code>SHOW DATABASES</code></td>
     * </tr>
     * <tr>
     * <td><code>CREATE_DATABASE</code></td>
     * <td>Database definition</td>
     * <td>Database name</td>
     * <td><code>SHOW CREATE DATABASE `{db}`</code></td>
     * </tr>
     * <tr>
     * <td><code>CREATE_TABLE</code></td>
     * <td>Table definition</td>
     * <td>Database name, table name</td>
     * <td><code>SHOW CREATE TABLE `{db}`.`{table}`</code></td>
     * </tr>
     * <tr>
     * <td><code>TABLES</code></td>
     * <td>List of tables and views in the database</td>
     * <td>Database name</td>
     * <td><code>SHOW TABLES FROM `{db}`</code></td>
     * </tr>
     * <tr>
     * <td><code>BROADCASTS</code></td>
     * <td>Broadcast table list</td>
     * <td>Database name</td>
     * <td><code>SHOW BROADCASTS</code></td>
     * </tr>
     * <tr>
     * <td><code>TABLEGROUP</code></td>
     * <td>Table group information</td>
     * <td>Database name</td>
     * <td><code>SHOW TABLEGROUP</code></td>
     * </tr>
     * <tr>
     * <td><code>TOPOLOGY</code></td>
     * <td>Physical topology of the table</td>
     * <td>Database name, table name</td>
     * <td><code>SHOW TOPOLOGY FROM `{db}`.`{table}`</code></td>
     * </tr>
     * <tr>
     * <td><code>TABLE_INFO</code></td>
     * <td>Detailed information of the table</td>
     * <td>Database name, table name</td>
     * <td><code>SHOW TABLE INFO `{db}`.`{table}`</code></td>
     * </tr>
     * <tr>
     * <td><code>STORAGE</code></td>
     * <td>Storage node information</td>
     * <td>None</td>
     * <td><code>SHOW STORAGE</code></td>
     * </tr>
     * <tr>
     * <td><code>DS</code></td>
     * <td>Data source information</td>
     * <td>None</td>
     * <td><code>SHOW DS</code></td>
     * </tr>
     * <tr>
     * <td><code>PROCESSLIST</code></td>
     * <td>Sessions and executing statements</td>
     * <td>None</td>
     * <td><code>SHOW PROCESSLIST</code></td>
     * </tr>
     * <tr>
     * <td><code>PHYSICAL_PROCESSLIST</code></td>
     * <td>Sessions on physical storage nodes</td>
     * <td>None</td>
     * <td><code>SHOW PHYSICAL_PROCESSLIST</code></td>
     * </tr>
     * <tr>
     * <td><code>TRANS</code></td>
     * <td>Active transactions</td>
     * <td>Database name</td>
     * <td><code>SHOW TRANS</code></td>
     * </tr>
     * <tr>
     * <td><code>COLUMNAR_TRANS</code></td>
     * <td>Column store transactions</td>
     * <td>Database name</td>
     * <td><code>SHOW COLUMNAR TRANS</code></td>
     * </tr>
     * <tr>
     * <td><code>LOCAL_DEADLOCKS</code></td>
     * <td>Local deadlocks</td>
     * <td>None</td>
     * <td><code>SHOW LOCAL DEADLOCKS</code></td>
     * </tr>
     * <tr>
     * <td><code>GLOBAL_DEADLOCKS</code></td>
     * <td>Global deadlocks</td>
     * <td>None</td>
     * <td><code>SHOW GLOBAL DEADLOCKS</code></td>
     * </tr>
     * <tr>
     * <td><code>METADATA_LOCK</code></td>
     * <td>Metadata locks of the table</td>
     * <td>Database name, table name</td>
     * <td><code>SHOW METADATA LOCK `{db}`.`{table}`</code></td>
     * </tr>
     * <tr>
     * <td><code>VARIABLES</code></td>
     * <td>Global variables</td>
     * <td>Variable name</td>
     * <td><code>SHOW GLOBAL VARIABLES</code>. If <code>VariableName</code> is specified, <code>SHOW GLOBAL VARIABLES WHERE Variable_name = ?</code> is executed.</td>
     * </tr>
     * <tr>
     * <td><code>STATS</code></td>
     * <td>Instance running statistics</td>
     * <td>None</td>
     * <td><code>SHOW STATS</code></td>
     * </tr>
     * <tr>
     * <td><code>DDL</code></td>
     * <td>DDL job list</td>
     * <td>Database name</td>
     * <td><code>SHOW DDL</code></td>
     * </tr>
     * <tr>
     * <td><code>DDL_RESULT</code></td>
     * <td>DDL job execution results</td>
     * <td>Database name</td>
     * <td><code>SHOW DDL RESULT</code></td>
     * </tr>
     * <tr>
     * <td><code>DDL_STATUS</code></td>
     * <td>DDL job execution status</td>
     * <td>Database name</td>
     * <td><code>SHOW DDL STATUS</code></td>
     * </tr>
     * <tr>
     * <td><code>CCL_RULES</code></td>
     * <td>Concurrency control rules</td>
     * <td>None</td>
     * <td><code>SHOW CCL_RULES</code></td>
     * </tr>
     * <tr>
     * <td><code>SEQUENCES</code></td>
     * <td>Sequence list</td>
     * <td>Database name</td>
     * <td><code>SHOW SEQUENCES</code></td>
     * </tr>
     * </tbody></table>
     * 
     * @param request the request parameters of QueryShow  QueryShowRequest
     * @return QueryShowResponse
     */
    CompletableFuture<QueryShowResponse> queryShow(QueryShowRequest request);

    /**
     * @param request the request parameters of RefreshImportMeta  RefreshImportMetaRequest
     * @return RefreshImportMetaResponse
     */
    CompletableFuture<RefreshImportMetaResponse> refreshImportMeta(RefreshImportMetaRequest request);

    /**
     * @param request the request parameters of ReleaseColdDataVolume  ReleaseColdDataVolumeRequest
     * @return ReleaseColdDataVolumeResponse
     */
    CompletableFuture<ReleaseColdDataVolumeResponse> releaseColdDataVolume(ReleaseColdDataVolumeRequest request);

    /**
     * <b>description</b> :
     * <p>This operation verifies that no active connections exist before a rollback task to ensure operational security.</p>
     * 
     * @param request the request parameters of ReleaseContext0PublicConnection  ReleaseContext0PublicConnectionRequest
     * @return ReleaseContext0PublicConnectionResponse
     */
    CompletableFuture<ReleaseContext0PublicConnectionResponse> releaseContext0PublicConnection(ReleaseContext0PublicConnectionRequest request);

    /**
     * <b>description</b> :
     * <p>This API operation verifies that no active connections exist before a rollback task to ensure operational security.</p>
     * 
     * @param request the request parameters of ReleaseContextDBPublicConnection  ReleaseContextDBPublicConnectionRequest
     * @return ReleaseContextDBPublicConnectionResponse
     */
    CompletableFuture<ReleaseContextDBPublicConnectionResponse> releaseContextDBPublicConnection(ReleaseContextDBPublicConnectionRequest request);

    /**
     * @param request the request parameters of ReleaseInstancePublicConnection  ReleaseInstancePublicConnectionRequest
     * @return ReleaseInstancePublicConnectionResponse
     */
    CompletableFuture<ReleaseInstancePublicConnectionResponse> releaseInstancePublicConnection(ReleaseInstancePublicConnectionRequest request);

    /**
     * <b>description</b> :
     * <p>This operation verifies that no active connections exist before a rollback task to ensure operational security.</p>
     * 
     * @param request the request parameters of ReleaseMem0PublicConnection  ReleaseMem0PublicConnectionRequest
     * @return ReleaseMem0PublicConnectionResponse
     */
    CompletableFuture<ReleaseMem0PublicConnectionResponse> releaseMem0PublicConnection(ReleaseMem0PublicConnectionRequest request);

    /**
     * <b>description</b> :
     * <p>Disables the public network connection for the Agent file service.</p>
     * 
     * @param request the request parameters of ReleasePxfsPublicConnection  ReleasePxfsPublicConnectionRequest
     * @return ReleasePxfsPublicConnectionResponse
     */
    CompletableFuture<ReleasePxfsPublicConnectionResponse> releasePxfsPublicConnection(ReleasePxfsPublicConnectionRequest request);

    /**
     * @param request the request parameters of ResetAccountPassword  ResetAccountPasswordRequest
     * @return ResetAccountPasswordResponse
     */
    CompletableFuture<ResetAccountPasswordResponse> resetAccountPassword(ResetAccountPasswordRequest request);

    /**
     * <b>description</b> :
     * <hr>
     * 
     * @param request the request parameters of ResetAccountPasswordRestrict  ResetAccountPasswordRestrictRequest
     * @return ResetAccountPasswordRestrictResponse
     */
    CompletableFuture<ResetAccountPasswordRestrictResponse> resetAccountPasswordRestrict(ResetAccountPasswordRestrictRequest request);

    /**
     * <b>description</b> :
     * <hr>
     * 
     * @param request the request parameters of ResetMem0AccountPassword  ResetMem0AccountPasswordRequest
     * @return ResetMem0AccountPasswordResponse
     */
    CompletableFuture<ResetMem0AccountPasswordResponse> resetMem0AccountPassword(ResetMem0AccountPasswordRequest request);

    /**
     * <b>description</b> :
     * <hr>
     * 
     * @param request the request parameters of ResetOpenSearchPassword  ResetOpenSearchPasswordRequest
     * @return ResetOpenSearchPasswordResponse
     */
    CompletableFuture<ResetOpenSearchPasswordResponse> resetOpenSearchPassword(ResetOpenSearchPasswordRequest request);

    /**
     * @param request the request parameters of RestartDBInstance  RestartDBInstanceRequest
     * @return RestartDBInstanceResponse
     */
    CompletableFuture<RestartDBInstanceResponse> restartDBInstance(RestartDBInstanceRequest request);

    /**
     * @param request the request parameters of RestartDataImportTask  RestartDataImportTaskRequest
     * @return RestartDataImportTaskResponse
     */
    CompletableFuture<RestartDataImportTaskResponse> restartDataImportTask(RestartDataImportTaskRequest request);

    /**
     * <b>description</b> :
     * <hr>
     * 
     * @param request the request parameters of RestartOpenSearch  RestartOpenSearchRequest
     * @return RestartOpenSearchResponse
     */
    CompletableFuture<RestartOpenSearchResponse> restartOpenSearch(RestartOpenSearchRequest request);

    /**
     * <b>description</b> :
     * <p>Restarts an Agent file service instance.</p>
     * 
     * @param request the request parameters of RestartPxfs  RestartPxfsRequest
     * @return RestartPxfsResponse
     */
    CompletableFuture<RestartPxfsResponse> restartPxfs(RestartPxfsRequest request);

    /**
     * <b>description</b> :
     * <hr>
     * 
     * @param request the request parameters of RestartSupabaseInstance  RestartSupabaseInstanceRequest
     * @return RestartSupabaseInstanceResponse
     */
    CompletableFuture<RestartSupabaseInstanceResponse> restartSupabaseInstance(RestartSupabaseInstanceRequest request);

    /**
     * <b>description</b> :
     * <hr>
     * 
     * @param request the request parameters of RestoreDBInstance  RestoreDBInstanceRequest
     * @return RestoreDBInstanceResponse
     */
    CompletableFuture<RestoreDBInstanceResponse> restoreDBInstance(RestoreDBInstanceRequest request);

    /**
     * <b>description</b> :
     * <p>Revokes an access token for the Agent file service.</p>
     * 
     * @param request the request parameters of RevokePxfsAccessToken  RevokePxfsAccessTokenRequest
     * @return RevokePxfsAccessTokenResponse
     */
    CompletableFuture<RevokePxfsAccessTokenResponse> revokePxfsAccessToken(RevokePxfsAccessTokenRequest request);

    /**
     * <b>description</b> :
     * <hr>
     * 
     * @param request the request parameters of ScaleInOpenSearch  ScaleInOpenSearchRequest
     * @return ScaleInOpenSearchResponse
     */
    CompletableFuture<ScaleInOpenSearchResponse> scaleInOpenSearch(ScaleInOpenSearchRequest request);

    /**
     * <b>description</b> :
     * <p>&lt;props=&quot;china&quot;&gt;For more information about instance accounts, see <a href="https://help.aliyun.com/document_detail/172163.html">Account management</a>.</p>
     * 
     * @param request the request parameters of ScaleOutOpenSearch  ScaleOutOpenSearchRequest
     * @return ScaleOutOpenSearchResponse
     */
    CompletableFuture<ScaleOutOpenSearchResponse> scaleOutOpenSearch(ScaleOutOpenSearchRequest request);

    /**
     * @param request the request parameters of SkipCurrentStep  SkipCurrentStepRequest
     * @return SkipCurrentStepResponse
     */
    CompletableFuture<SkipCurrentStepResponse> skipCurrentStep(SkipCurrentStepRequest request);

    /**
     * @param request the request parameters of StartSwitchDatabase  StartSwitchDatabaseRequest
     * @return StartSwitchDatabaseResponse
     */
    CompletableFuture<StartSwitchDatabaseResponse> startSwitchDatabase(StartSwitchDatabaseRequest request);

    /**
     * @param request the request parameters of StopDataImportTask  StopDataImportTaskRequest
     * @return StopDataImportTaskResponse
     */
    CompletableFuture<StopDataImportTaskResponse> stopDataImportTask(StopDataImportTaskRequest request);

    /**
     * @param request the request parameters of SubmitSqlFlashbackTask  SubmitSqlFlashbackTaskRequest
     * @return SubmitSqlFlashbackTaskResponse
     */
    CompletableFuture<SubmitSqlFlashbackTaskResponse> submitSqlFlashbackTask(SubmitSqlFlashbackTaskRequest request);

    /**
     * @param request the request parameters of SwitchDBInstanceHA  SwitchDBInstanceHARequest
     * @return SwitchDBInstanceHAResponse
     */
    CompletableFuture<SwitchDBInstanceHAResponse> switchDBInstanceHA(SwitchDBInstanceHARequest request);

    /**
     * @param request the request parameters of SwitchGdnMemberRole  SwitchGdnMemberRoleRequest
     * @return SwitchGdnMemberRoleResponse
     */
    CompletableFuture<SwitchGdnMemberRoleResponse> switchGdnMemberRole(SwitchGdnMemberRoleRequest request);

    /**
     * @param request the request parameters of TagResources  TagResourcesRequest
     * @return TagResourcesResponse
     */
    CompletableFuture<TagResourcesResponse> tagResources(TagResourcesRequest request);

    /**
     * @param request the request parameters of UntagResources  UntagResourcesRequest
     * @return UntagResourcesResponse
     */
    CompletableFuture<UntagResourcesResponse> untagResources(UntagResourcesRequest request);

    /**
     * @param request the request parameters of UpdateBackupPolicy  UpdateBackupPolicyRequest
     * @return UpdateBackupPolicyResponse
     */
    CompletableFuture<UpdateBackupPolicyResponse> updateBackupPolicy(UpdateBackupPolicyRequest request);

    /**
     * <b>description</b> :
     * <p>&lt;props=&quot;china&quot;&gt;For more information about instance accounts, see <a href="https://help.aliyun.com/document_detail/172163.html">Account management</a>.</p>
     * 
     * @param request the request parameters of UpdateCustinsParam  UpdateCustinsParamRequest
     * @return UpdateCustinsParamResponse
     */
    CompletableFuture<UpdateCustinsParamResponse> updateCustinsParam(UpdateCustinsParamRequest request);

    /**
     * @param request the request parameters of UpdateDBInstanceSSL  UpdateDBInstanceSSLRequest
     * @return UpdateDBInstanceSSLResponse
     */
    CompletableFuture<UpdateDBInstanceSSLResponse> updateDBInstanceSSL(UpdateDBInstanceSSLRequest request);

    /**
     * @param request the request parameters of UpdateDBInstanceTDE  UpdateDBInstanceTDERequest
     * @return UpdateDBInstanceTDEResponse
     */
    CompletableFuture<UpdateDBInstanceTDEResponse> updateDBInstanceTDE(UpdateDBInstanceTDERequest request);

    /**
     * @param request the request parameters of UpdatePolarDBXInstanceNode  UpdatePolarDBXInstanceNodeRequest
     * @return UpdatePolarDBXInstanceNodeResponse
     */
    CompletableFuture<UpdatePolarDBXInstanceNodeResponse> updatePolarDBXInstanceNode(UpdatePolarDBXInstanceNodeRequest request);

    /**
     * @param request the request parameters of UpgradeCDCVersion  UpgradeCDCVersionRequest
     * @return UpgradeCDCVersionResponse
     */
    CompletableFuture<UpgradeCDCVersionResponse> upgradeCDCVersion(UpgradeCDCVersionRequest request);

    /**
     * @param request the request parameters of UpgradeColumnarVersion  UpgradeColumnarVersionRequest
     * @return UpgradeColumnarVersionResponse
     */
    CompletableFuture<UpgradeColumnarVersionResponse> upgradeColumnarVersion(UpgradeColumnarVersionRequest request);

    /**
     * @param request the request parameters of UpgradeDBInstanceKernelVersion  UpgradeDBInstanceKernelVersionRequest
     * @return UpgradeDBInstanceKernelVersionResponse
     */
    CompletableFuture<UpgradeDBInstanceKernelVersionResponse> upgradeDBInstanceKernelVersion(UpgradeDBInstanceKernelVersionRequest request);

    /**
     * <b>description</b> :
     * <p>Upgrades the minor version of the Agent file service.</p>
     * 
     * @param request the request parameters of UpgradePxfsVersion  UpgradePxfsVersionRequest
     * @return UpgradePxfsVersionResponse
     */
    CompletableFuture<UpgradePxfsVersionResponse> upgradePxfsVersion(UpgradePxfsVersionRequest request);

}
