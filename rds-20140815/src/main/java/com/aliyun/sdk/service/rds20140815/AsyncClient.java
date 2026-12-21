// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.rds20140815;

import com.aliyun.core.utils.SdkAutoCloseable;
import com.aliyun.sdk.service.rds20140815.models.*;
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
     * @param request the request parameters of AcceptRCInquiredSystemEvent  AcceptRCInquiredSystemEventRequest
     * @return AcceptRCInquiredSystemEventResponse
     */
    CompletableFuture<AcceptRCInquiredSystemEventResponse> acceptRCInquiredSystemEvent(AcceptRCInquiredSystemEventRequest request);

    /**
     * <b>description</b> :
     * <h3>Supported engines</h3>
     * <ul>
     * <li>ApsaraDB RDS for PostgreSQL</li>
     * </ul>
     * <h3>Related documentation</h3>
     * <blockquote>
     * <p>Notice: Before you call this operation, read the documentation carefully to fully understand the prerequisites and impacts.
     * <a href="https://help.aliyun.com/document_detail/365562.html">One-click cloud migration</a></p>
     * </blockquote>
     * 
     * @param request the request parameters of ActivateMigrationTargetInstance  ActivateMigrationTargetInstanceRequest
     * @return ActivateMigrationTargetInstanceResponse
     */
    CompletableFuture<ActivateMigrationTargetInstanceResponse> activateMigrationTargetInstance(ActivateMigrationTargetInstanceRequest request);

    /**
     * <b>description</b> :
     * <p>By default, instances with local disks are not allowed to join a deployment set, and the error UNSUPPORTED_DBINSTANCE_OPERATEION is returned. To add such an instance, contact the development team and ask the administrator to add the UID to the whitelist. This restriction does not apply to cloud disk instances. Forcibly adding an instance to a deployment set may cause the instance to restart. Proceed with caution.</p>
     * 
     * @param request the request parameters of AddRCInstancesToDeploymentSet  AddRCInstancesToDeploymentSetRequest
     * @return AddRCInstancesToDeploymentSetResponse
     */
    CompletableFuture<AddRCInstancesToDeploymentSetResponse> addRCInstancesToDeploymentSet(AddRCInstancesToDeploymentSetRequest request);

    /**
     * <b>description</b> :
     * <h3>Supported engines</h3>
     * <ul>
     * <li>ApsaraDB RDS for MySQL</li>
     * <li>ApsaraDB RDS for PostgreSQL</li>
     * <li>ApsaraDB RDS for SQL Server</li>
     * <li>ApsaraDB RDS for MariaDB</li>
     * </ul>
     * <h3>Precautions</h3>
     * <ul>
     * <li>Each tag consists of a tag key (TagKey) and a tag value (TagValue). TagKey cannot be empty, but TagValue can be empty.</li>
     * <li>The values of TagKey and TagValue cannot start with aliyun.</li>
     * <li>TagKey and TagValue are case-insensitive.</li>
     * <li>TagKey can be up to 64 characters in length, and TagValue can be up to 128 characters in length.</li>
     * <li>You can bind up to 10 tags to each instance, and the TagKeys bound to an instance must be unique. If you bind a tag with a duplicate TagKey, the newly bound tag overwrites the previously bound tag.</li>
     * </ul>
     * 
     * @param request the request parameters of AddTagsToResource  AddTagsToResourceRequest
     * @return AddTagsToResourceResponse
     */
    CompletableFuture<AddTagsToResourceResponse> addTagsToResource(AddTagsToResourceRequest request);

    /**
     * <b>description</b> :
     * <p>The time range is a half-open interval with a time zone. GroupBy, Measures, TimeBucket, Filter, and OrderBy use complete JSON values. Do not pass the Field parameter for COUNT. For other functions, the function must be allowed for the current field. The unit of the execution duration field exec_latency_us is microseconds. The result Records are dynamically decoded based on Columns. NextToken maintains a fixed snapshot and cannot be reused across different conditions. NodeId filters based on the current topology. Watermarks, scan budgets, and response budgets must be interpreted separately.</p>
     * <h3>Request example</h3>
     * <p>The following is a desensitized request shape, not an actual call receipt. Replace the instance, template ID, and time window.</p>
     * <pre><code class="language-json">{
     *   &quot;Action&quot;: &quot;AggregateAuditLogs&quot;,
     *   &quot;RegionId&quot;: &quot;cn-beijing&quot;,
     *   &quot;DBInstanceId&quot;: &quot;rm-example&quot;,
     *   &quot;StartTime&quot;: &quot;2026-12-01T00:00:00Z&quot;,
     *   &quot;EndTime&quot;: &quot;2026-12-01T01:00:00Z&quot;,
     *   &quot;GroupBy&quot;: [
     *     &quot;account&quot;
     *   ],
     *   &quot;Measures&quot;: [
     *     {
     *       &quot;Function&quot;: &quot;COUNT&quot;,
     *       &quot;Alias&quot;: &quot;execution_count&quot;
     *     }
     *   ]
     * }
     * </code></pre>
     * 
     * @param request the request parameters of AggregateAuditLogs  AggregateAuditLogsRequest
     * @return AggregateAuditLogsResponse
     */
    CompletableFuture<AggregateAuditLogsResponse> aggregateAuditLogs(AggregateAuditLogsRequest request);

    /**
     * <b>description</b> :
     * <h3>Supported engines</h3>
     * <ul>
     * <li>ApsaraDB RDS for MySQL</li>
     * <li>ApsaraDB RDS for PostgreSQL</li>
     * <li>ApsaraDB RDS for SQL Server</li>
     * <li>ApsaraDB RDS for MariaDB</li>
     * </ul>
     * <h3>Related documentation</h3>
     * <blockquote>
     * <p>Notice: Before you call this operation, carefully read the feature documentation to ensure that you fully understand the prerequisites and the impacts of the operation.</notice></p>
     * </blockquote>
     * <ul>
     * <li><a href="https://help.aliyun.com/document_detail/26128.html">Allocate a public endpoint for an ApsaraDB RDS for MySQL instance</a></li>
     * <li><a href="https://help.aliyun.com/document_detail/97738.html">Allocate a public endpoint for an ApsaraDB RDS for PostgreSQL instance</a></li>
     * <li><a href="https://help.aliyun.com/document_detail/97736.html">Allocate a public endpoint for an ApsaraDB RDS for SQL Server instance</a></li>
     * <li><a href="https://help.aliyun.com/document_detail/97740.html">Allocate a public endpoint for an ApsaraDB RDS for MariaDB instance</a></li>
     * </ul>
     * 
     * @param request the request parameters of AllocateInstancePublicConnection  AllocateInstancePublicConnectionRequest
     * @return AllocateInstancePublicConnectionResponse
     */
    CompletableFuture<AllocateInstancePublicConnectionResponse> allocateInstancePublicConnection(AllocateInstancePublicConnectionRequest request);

    /**
     * <b>description</b> :
     * <h3>Supported engines</h3>
     * <ul>
     * <li>ApsaraDB RDS for MySQL</li>
     * <li>ApsaraDB RDS for SQL Server</li>
     * </ul>
     * <h3>Feature description</h3>
     * <p>You can create a unified read-only endpoint for a primary ApsaraDB RDS for SQL Server instance that has read-only instances. Creating this endpoint does not affect the existing access endpoints of the primary and read-only instances, or normal requests for internal and public endpoints.</p>
     * <h3>Prerequisites</h3>
     * <p>When you call this operation, the instance must meet the following conditions. Otherwise, the operation will fail:</p>
     * <ul>
     * <li>The ApsaraDB RDS for MySQL instance uses a shared database proxy.</li>
     * <li>The instance is in the Running state.</li>
     * <li>The instance has read-only instances.</li>
     * <li>The instance does not have any ongoing DTS migration tasks.</li>
     * <li>The instance runs one of the following editions:<ul>
     * <li>ApsaraDB RDS for SQL Server Cluster Edition</li>
     * <li>ApsaraDB RDS for MySQL 5.7 High-availability Edition (local SSDs)</li>
     * <li>ApsaraDB RDS for MySQL 5.6</li>
     * </ul>
     * </li>
     * </ul>
     * 
     * @param request the request parameters of AllocateReadWriteSplittingConnection  AllocateReadWriteSplittingConnectionRequest
     * @return AllocateReadWriteSplittingConnectionResponse
     */
    CompletableFuture<AllocateReadWriteSplittingConnectionResponse> allocateReadWriteSplittingConnection(AllocateReadWriteSplittingConnectionRequest request);

    /**
     * <b>description</b> :
     * <h3>Supported DPI engines</h3>
     * <ul>
     * <li>ApsaraDB RDS for MySQL</li>
     * <li>ApsaraDB RDS for SQL Server</li>
     * </ul>
     * <h3>Related feature documentation</h3>
     * <ul>
     * <li><a href="https://help.aliyun.com/document_detail/2844223.html">Introduction to RDS Custom for MySQL</a></li>
     * <li><a href="https://help.aliyun.com/document_detail/2864363.html">Introduction to RDS Custom for SQL Server</a></li>
     * </ul>
     * <h3>Precautions</h3>
     * <p>If public IP addresses are enabled for the RDS Custom instance, automatic release of the enabled public IP addresses occurs after you attach an EIP to the instance.</p>
     * 
     * @param request the request parameters of AssociateEipAddressWithRCInstance  AssociateEipAddressWithRCInstanceRequest
     * @return AssociateEipAddressWithRCInstanceResponse
     */
    CompletableFuture<AssociateEipAddressWithRCInstanceResponse> associateEipAddressWithRCInstance(AssociateEipAddressWithRCInstanceRequest request);

    /**
     * <b>description</b> :
     * <p>When you call this operation, take note of the following items:</p>
     * <ul>
     * <li>The cloud disk must be in the Available state.</li>
     * <li>When you attach a data cloud disk:<ul>
     * <li>The destination RDS Custom instance must be in the Running or Stopped state.</li>
     * <li>If the cloud disk was purchased separately, its billing method must be pay-as-you-go.</li>
     * <li>If a system cloud disk detached from an RDS Custom instance is attached as a data cloud disk, its billing method is not restricted.</li>
     * <li>Once an elastic ephemeral disk is detached, it can only be reattached to its original instance.</li>
     * </ul>
     * </li>
     * <li>When you attach a system cloud disk:<ul>
     * <li>The destination RDS Custom instance must be the source instance from which the system cloud disk was detached.</li>
     * <li>The destination RDS Custom instance must be in the Stopped state.</li>
     * <li>You must specify the logon credentials for the instance.</li>
     * <li>Elastic ephemeral disks cannot be attached as system cloud disks.</li>
     * </ul>
     * </li>
     * </ul>
     * 
     * @param request the request parameters of AttachRCDisk  AttachRCDiskRequest
     * @return AttachRCDiskResponse
     */
    CompletableFuture<AttachRCDiskResponse> attachRCDisk(AttachRCDiskRequest request);

    /**
     * @param request the request parameters of AttachRCInstances  AttachRCInstancesRequest
     * @return AttachRCInstancesResponse
     */
    CompletableFuture<AttachRCInstancesResponse> attachRCInstances(AttachRCInstancesRequest request);

    /**
     * <b>description</b> :
     * <h3>Supported engines</h3>
     * <ul>
     * <li>RDS MySQL</li>
     * <li>RDS PostgreSQL</li>
     * <li>RDS SQL Server</li>
     * </ul>
     * 
     * @param request the request parameters of AttachWhitelistTemplateToInstance  AttachWhitelistTemplateToInstanceRequest
     * @return AttachWhitelistTemplateToInstanceResponse
     */
    CompletableFuture<AttachWhitelistTemplateToInstanceResponse> attachWhitelistTemplateToInstance(AttachWhitelistTemplateToInstanceRequest request);

    /**
     * @param request the request parameters of AuthorizeBackupEncryption  AuthorizeBackupEncryptionRequest
     * @return AuthorizeBackupEncryptionResponse
     */
    CompletableFuture<AuthorizeBackupEncryptionResponse> authorizeBackupEncryption(AuthorizeBackupEncryptionRequest request);

    /**
     * @param request the request parameters of AuthorizeRCSecurityGroupPermission  AuthorizeRCSecurityGroupPermissionRequest
     * @return AuthorizeRCSecurityGroupPermissionResponse
     */
    CompletableFuture<AuthorizeRCSecurityGroupPermissionResponse> authorizeRCSecurityGroupPermission(AuthorizeRCSecurityGroupPermissionRequest request);

    /**
     * <b>description</b> :
     * <h3>Supported engines</h3>
     * <ul>
     * <li>ApsaraDB RDS for MySQL</li>
     * <li>ApsaraDB RDS for SQL Server</li>
     * </ul>
     * <h3>Description</h3>
     * <p>When <a href="https://help.aliyun.com/document_detail/51073.html">read/write splitting</a> is enabled, this operation calculates the system-assigned weights. For custom read weights, refer to <a href="https://help.aliyun.com/document_detail/610423.html">DescribeDBInstanceNetInfo</a>.</p>
     * <h3>Prerequisites</h3>
     * <p>When you call this operation, the instance must meet the following requirements. Otherwise, the operation fails:</p>
     * <ul>
     * <li>The MySQL instance uses the shared database proxy.</li>
     * <li>The instance runs one of the following editions:<ul>
     * <li>MySQL 5.7 High-availability Edition (with local SSDs)</li>
     * <li>MySQL 5.6</li>
     * <li>SQL Server Cluster Edition</li>
     * </ul>
     * </li>
     * </ul>
     * 
     * @param request the request parameters of CalculateDBInstanceWeight  CalculateDBInstanceWeightRequest
     * @return CalculateDBInstanceWeightResponse
     */
    CompletableFuture<CalculateDBInstanceWeightResponse> calculateDBInstanceWeight(CalculateDBInstanceWeightRequest request);

    /**
     * <b>description</b> :
     * <h3>Applicable database engines</h3>
     * <ul>
     * <li>ApsaraDB RDS for MySQL</li>
     * <li>ApsaraDB RDS for PostgreSQL</li>
     * <li>ApsaraDB RDS for SQL Server</li>
     * <li>ApsaraDB RDS for MariaDB</li>
     * </ul>
     * <h3>Related documentation</h3>
     * <blockquote>
     * <p>Notice: Before you call this operation, read the feature documentation carefully to ensure that you fully understand the prerequisites and the impacts of the operation.</p>
     * </blockquote>
     * <ul>
     * <li><a href="https://help.aliyun.com/document_detail/104183.html">Scheduled events for ApsaraDB RDS for MySQL</a></li>
     * <li><a href="https://help.aliyun.com/document_detail/104452.html">Scheduled events for ApsaraDB RDS for PostgreSQL</a></li>
     * <li><a href="https://help.aliyun.com/document_detail/104451.html">Scheduled events for ApsaraDB RDS for SQL Server</a></li>
     * <li><a href="https://help.aliyun.com/document_detail/104454.html">Scheduled events for ApsaraDB RDS for MariaDB</a></li>
     * </ul>
     * <h3>Limits</h3>
     * <p>A task cannot be canceled in the following scenarios:</p>
     * <ul>
     * <li>The allowCancel parameter is set to 0.</li>
     * <li>The current time is later than the task start time.</li>
     * <li>The task status is not 3 (Pending).</li>
     * </ul>
     * 
     * @param request the request parameters of CancelActiveOperationTasks  CancelActiveOperationTasksRequest
     * @return CancelActiveOperationTasksResponse
     */
    CompletableFuture<CancelActiveOperationTasksResponse> cancelActiveOperationTasks(CancelActiveOperationTasksRequest request);

    /**
     * <b>description</b> :
     * <h3>Supported engines</h3>
     * <ul>
     * <li>RDS MySQL</li>
     * <li>RDS PostgreSQL</li>
     * <li>RDS SQL Server</li>
     * <li>RDS MariaDB</li>
     * </ul>
     * 
     * @param request the request parameters of CheckAccountNameAvailable  CheckAccountNameAvailableRequest
     * @return CheckAccountNameAvailableResponse
     */
    CompletableFuture<CheckAccountNameAvailableResponse> checkAccountNameAvailable(CheckAccountNameAvailableRequest request);

    /**
     * @param request the request parameters of CheckBackupEncryptionAuthorized  CheckBackupEncryptionAuthorizedRequest
     * @return CheckBackupEncryptionAuthorizedResponse
     */
    CompletableFuture<CheckBackupEncryptionAuthorizedResponse> checkBackupEncryptionAuthorized(CheckBackupEncryptionAuthorizedRequest request);

    /**
     * <b>description</b> :
     * <h3>Supported engines</h3>
     * <ul>
     * <li>ApsaraDB RDS for MySQL</li>
     * <li>ApsaraDB RDS for PostgreSQL</li>
     * <li>ApsaraDB RDS for SQL Server</li>
     * <li>ApsaraDB RDS for MariaDB</li>
     * </ul>
     * 
     * @param request the request parameters of CheckCloudResourceAuthorized  CheckCloudResourceAuthorizedRequest
     * @return CheckCloudResourceAuthorizedResponse
     */
    CompletableFuture<CheckCloudResourceAuthorizedResponse> checkCloudResourceAuthorized(CheckCloudResourceAuthorizedRequest request);

    /**
     * <b>description</b> :
     * <h3>Supported engines</h3>
     * <ul>
     * <li>ApsaraDB RDS for MySQL</li>
     * <li>ApsaraDB RDS for PostgreSQL</li>
     * <li>ApsaraDB RDS for SQL Server</li>
     * </ul>
     * <h3>Related feature documentation</h3>
     * <blockquote>
     * <p>Notice: Before you use this operation, carefully read the feature documentation to ensure that you fully understand the prerequisites and the impacts of using this operation.</notice></p>
     * </blockquote>
     * <ul>
     * <li><a href="https://help.aliyun.com/document_detail/120824.html">Cross-region backup for ApsaraDB RDS for MySQL</a>, <a href="https://help.aliyun.com/document_detail/120875.html">Cross-region restoration for ApsaraDB RDS for MySQL</a></li>
     * <li><a href="https://help.aliyun.com/document_detail/206671.html">Cross-region backup for ApsaraDB RDS for PostgreSQL</a>, <a href="https://help.aliyun.com/document_detail/206662.html">Cross-region restoration for ApsaraDB RDS for PostgreSQL</a></li>
     * <li><a href="https://help.aliyun.com/document_detail/187923.html">Cross-region backup for ApsaraDB RDS for SQL Server</a>, <a href="https://help.aliyun.com/document_detail/187924.html">Cross-region restoration for ApsaraDB RDS for SQL Server</a></li>
     * </ul>
     * 
     * @param request the request parameters of CheckCreateDdrDBInstance  CheckCreateDdrDBInstanceRequest
     * @return CheckCreateDdrDBInstanceResponse
     */
    CompletableFuture<CheckCreateDdrDBInstanceResponse> checkCreateDdrDBInstance(CheckCreateDdrDBInstanceRequest request);

    /**
     * <b>description</b> :
     * <h3>Supported engines</h3>
     * <ul>
     * <li>RDS MySQL</li>
     * <li>RDS PostgreSQL</li>
     * <li>RDS SQL Server</li>
     * <li>RDS MariaDB</li>
     * </ul>
     * 
     * @param request the request parameters of CheckDBNameAvailable  CheckDBNameAvailableRequest
     * @return CheckDBNameAvailableResponse
     */
    CompletableFuture<CheckDBNameAvailableResponse> checkDBNameAvailable(CheckDBNameAvailableRequest request);

    /**
     * <b>description</b> :
     * <h3>Supported engines</h3>
     * <ul>
     * <li>ApsaraDB RDS for MySQL</li>
     * <li>ApsaraDB RDS for PostgreSQL</li>
     * <li>ApsaraDB RDS for SQL Server</li>
     * <li>ApsaraDB RDS for MariaDB</li>
     * </ul>
     * 
     * @param request the request parameters of CheckInstanceExist  CheckInstanceExistRequest
     * @return CheckInstanceExistResponse
     */
    CompletableFuture<CheckInstanceExistResponse> checkInstanceExist(CheckInstanceExistRequest request);

    /**
     * @param request the request parameters of CheckRdsCustomInit  CheckRdsCustomInitRequest
     * @return CheckRdsCustomInitResponse
     */
    CompletableFuture<CheckRdsCustomInitResponse> checkRdsCustomInit(CheckRdsCustomInitRequest request);

    /**
     * @param request the request parameters of CheckRegionSupportBackupEncryption  CheckRegionSupportBackupEncryptionRequest
     * @return CheckRegionSupportBackupEncryptionResponse
     */
    CompletableFuture<CheckRegionSupportBackupEncryptionResponse> checkRegionSupportBackupEncryption(CheckRegionSupportBackupEncryptionRequest request);

    /**
     * <b>description</b> :
     * <h3>Applicable engines</h3>
     * <ul>
     * <li>ApsaraDB RDS for PostgreSQL</li>
     * </ul>
     * 
     * @param request the request parameters of CheckServiceLinkedRole  CheckServiceLinkedRoleRequest
     * @return CheckServiceLinkedRoleResponse
     */
    CompletableFuture<CheckServiceLinkedRoleResponse> checkServiceLinkedRole(CheckServiceLinkedRoleRequest request);

    /**
     * <b>description</b> :
     * <h3>Supported engines</h3>
     * <ul>
     * <li>ApsaraDB RDS for MySQL</li>
     * <li>ApsaraDB RDS for PostgreSQL</li>
     * <li>ApsaraDB RDS for SQL Server</li>
     * <li>ApsaraDB RDS for MariaDB</li>
     * </ul>
     * <h3>Related documentation</h3>
     * <blockquote>
     * <p>Notice: Before you call this operation, read the documentation to fully understand the prerequisites and impacts.</notice></p>
     * </blockquote>
     * <ul>
     * <li><a href="https://help.aliyun.com/document_detail/96147.html">Restore data for an ApsaraDB RDS for MySQL instance</a></li>
     * <li><a href="https://help.aliyun.com/document_detail/96776.html">Restore data for an ApsaraDB RDS for PostgreSQL instance</a></li>
     * <li><a href="https://help.aliyun.com/document_detail/95722.html">Restore data for an ApsaraDB RDS for SQL Server instance</a></li>
     * <li><a href="https://help.aliyun.com/document_detail/97151.html">Restore data for an ApsaraDB RDS for MariaDB instance</a></li>
     * </ul>
     * 
     * @param request the request parameters of CloneDBInstance  CloneDBInstanceRequest
     * @return CloneDBInstanceResponse
     */
    CompletableFuture<CloneDBInstanceResponse> cloneDBInstance(CloneDBInstanceRequest request);

    /**
     * <b>description</b> :
     * <h3>Supported engines</h3>
     * <ul>
     * <li>ApsaraDB RDS for MySQL</li>
     * <li>ApsaraDB RDS for PostgreSQL</li>
     * </ul>
     * <h3>Related documentation</h3>
     * <blockquote>
     * <p>Notice: Before you call this operation, carefully read the feature documentation to ensure that you fully understand the prerequisites and impacts of this operation.</notice></p>
     * </blockquote>
     * <ul>
     * <li><a href="https://help.aliyun.com/document_detail/130565.html">Use parameter templates in ApsaraDB RDS for MySQL</a></li>
     * <li><a href="https://help.aliyun.com/document_detail/457176.html">Use parameter templates in ApsaraDB RDS for PostgreSQL</a></li>
     * </ul>
     * 
     * @param request the request parameters of CloneParameterGroup  CloneParameterGroupRequest
     * @return CloneParameterGroupResponse
     */
    CompletableFuture<CloneParameterGroupResponse> cloneParameterGroup(CloneParameterGroupRequest request);

    /**
     * <b>description</b> :
     * <h3>Applicable engines</h3>
     * <ul>
     * <li>ApsaraDB RDS for MySQL</li>
     * <li>ApsaraDB RDS for PostgreSQL</li>
     * <li>ApsaraDB RDS for SQL Server</li>
     * <li>ApsaraDB RDS for MariaDB</li>
     * </ul>
     * <h3>Feature description</h3>
     * <p>You can first call <a href="https://help.aliyun.com/document_detail/610443.html">QueryNotify</a> to query notifications, and then call this operation to mark a notification as confirmed, indicating that you have acknowledged the content of the notification.</p>
     * 
     * @param request the request parameters of ConfirmNotify  ConfirmNotifyRequest
     * @return ConfirmNotifyResponse
     */
    CompletableFuture<ConfirmNotifyResponse> confirmNotify(ConfirmNotifyRequest request);

    /**
     * @param request the request parameters of CopyDatabase  CopyDatabaseRequest
     * @return CopyDatabaseResponse
     */
    CompletableFuture<CopyDatabaseResponse> copyDatabase(CopyDatabaseRequest request);

    /**
     * <b>description</b> :
     * <h3>Supported engine</h3>
     * <p>ApsaraDB RDS for SQL Server.</p>
     * <h3>Related documentation</h3>
     * <blockquote>
     * <p>Notice: Before you call this operation, read the documentation to understand the prerequisites and impacts.
     * <a href="https://help.aliyun.com/document_detail/95702.html">Copy databases between ApsaraDB RDS for SQL Server instances</a></p>
     * </blockquote>
     * <h3>Limits</h3>
     * <ul>
     * <li>The source and target instances must belong to the same Alibaba Cloud account.</li>
     * <li>The target instance <strong>must not contain</strong> a database that has the same name as the database to be copied from the source instance.</li>
     * <li>The available storage space of the target instance <strong>must be greater than</strong> the space occupied by the database to be copied in the source instance. If the storage space is insufficient, <a href="https://help.aliyun.com/document_detail/95665.html">scale up the storage capacity</a> promptly.</li>
     * <li>The source and target instances must be deployed in the same region. They can be deployed in different zones but must have the same network type.</li>
     * <li>The source and target instances do not support the <a href="https://help.aliyun.com/document_detail/603466.html">serverless instance</a> type. To migrate a serverless instance, <a href="https://help.aliyun.com/document_detail/210947.html">use DTS</a>.</li>
     * <li>When you call this operation, you <strong>must specify</strong> either the BackupId or RestoreTime parameter. If neither is specified, an error is returned.</li>
     * </ul>
     * 
     * @param request the request parameters of CopyDatabaseBetweenInstances  CopyDatabaseBetweenInstancesRequest
     * @return CopyDatabaseBetweenInstancesResponse
     */
    CompletableFuture<CopyDatabaseBetweenInstancesResponse> copyDatabaseBetweenInstances(CopyDatabaseBetweenInstancesRequest request);

    /**
     * <b>description</b> :
     * <h3>Supported engines</h3>
     * <ul>
     * <li>ApsaraDB RDS for MySQL</li>
     * <li>ApsaraDB RDS for PostgreSQL</li>
     * <li>ApsaraDB RDS for SQL Server</li>
     * <li>ApsaraDB RDS for MariaDB</li>
     * </ul>
     * <h3>Related documentation</h3>
     * <blockquote>
     * <p>Notice: Before you call this operation, read the documentation to understand the prerequisites and impacts.</notice></p>
     * </blockquote>
     * <ul>
     * <li><a href="https://help.aliyun.com/document_detail/96089.html">Create an ApsaraDB RDS for MySQL account</a></li>
     * <li><a href="https://help.aliyun.com/document_detail/96753.html">Create an ApsaraDB RDS for PostgreSQL account</a></li>
     * <li><a href="https://help.aliyun.com/document_detail/95810.html">Create an ApsaraDB RDS for SQL Server account</a></li>
     * <li><a href="https://help.aliyun.com/document_detail/97132.html">Create an ApsaraDB RDS for MariaDB account</a></li>
     * </ul>
     * 
     * @param request the request parameters of CreateAccount  CreateAccountRequest
     * @return CreateAccountResponse
     */
    CompletableFuture<CreateAccountResponse> createAccount(CreateAccountRequest request);

    /**
     * <b>description</b> :
     * <p>Creates an asynchronous export task. For network retries of the same logical request, reuse the ClientToken. If parameters are modified, use a new token. After the ExportId is returned, call DescribeAuditLogExport to check the status. PENDING or RUNNING does not indicate completion. The file can be downloaded only when the status is SUCCESS and a DownloadUrl is provided. Supported formats include CSV, JSONL, and PARQUET. The actual downloaded file is a compressed artifact and must be decompressed and parsed based on its content. The scan budget differs from the file size, and narrowing the time window on the same day does not guarantee a decrease in the estimated cost. A failure does not result in a false success or a partial download.</p>
     * <h3>Request example</h3>
     * <p>The following is a desensitized request structure, not an actual call receipt. Replace the instance ID, template ID, and time window.</p>
     * <pre><code class="language-json">{
     *   &quot;Action&quot;: &quot;CreateAuditLogExport&quot;,
     *   &quot;RegionId&quot;: &quot;cn-beijing&quot;,
     *   &quot;DBInstanceId&quot;: &quot;rm-example&quot;,
     *   &quot;StartTime&quot;: &quot;2026-12-01T00:00:00Z&quot;,
     *   &quot;EndTime&quot;: &quot;2026-12-01T01:00:00Z&quot;,
     *   &quot;ClientToken&quot;: &quot;example-export-request-1&quot;,
     *   &quot;ExportFormat&quot;: &quot;CSV&quot;
     * }
     * </code></pre>
     * 
     * @param request the request parameters of CreateAuditLogExport  CreateAuditLogExportRequest
     * @return CreateAuditLogExportResponse
     */
    CompletableFuture<CreateAuditLogExportResponse> createAuditLogExport(CreateAuditLogExportRequest request);

    /**
     * <b>description</b> :
     * <h3>Supported database engines</h3>
     * <ul>
     * <li>ApsaraDB RDS for MySQL</li>
     * <li>ApsaraDB RDS for PostgreSQL</li>
     * <li>ApsaraDB RDS for SQL Server</li>
     * <li>ApsaraDB RDS for MariaDB</li>
     * </ul>
     * <h3>Feature description</h3>
     * <p>This operation calls the built-in backup feature of ApsaraDB RDS. You can also use Database Backup (DBS). For more information, &lt;props=&quot;china&quot;&gt;see <a href="https://help.aliyun.com/document_detail/2841997.html">DBS API overview</a>&lt;props=&quot;intl&quot;&gt;see <a href="https://help.aliyun.com/document_detail/2402073.html">DBS API overview</a>.</p>
     * <h3>Precautions</h3>
     * <p>When you invoke this operation, the instance must meet the following conditions. Otherwise, the operation will be failed:</p>
     * <ul>
     * <li>The instance status is Running.</li>
     * <li>No backup nodes are being executed.</li>
     * <li>You can create up to 20 backup sets for a single instance per day. There is no limit on the number of backup sets that can be created per day for MySQL DPI engine instances.</li>
     * </ul>
     * <h3>Related documentation</h3>
     * <ul>
     * <li><a href="https://help.aliyun.com/document_detail/378074.html">Back up an ApsaraDB RDS for MySQL instance</a></li>
     * <li><a href="https://help.aliyun.com/document_detail/96772.html">Back up an ApsaraDB RDS for PostgreSQL instance</a></li>
     * <li><a href="https://help.aliyun.com/document_detail/95717.html">Back up an ApsaraDB RDS for SQL Server instance</a></li>
     * <li><a href="https://help.aliyun.com/document_detail/97147.html">Back up an ApsaraDB RDS for MariaDB instance</a></li>
     * </ul>
     * 
     * @param request the request parameters of CreateBackup  CreateBackupRequest
     * @return CreateBackupResponse
     */
    CompletableFuture<CreateBackupResponse> createBackup(CreateBackupRequest request);

    /**
     * <b>description</b> :
     * <h3>Applicable engines</h3>
     * <ul>
     * <li>ApsaraDB RDS for PostgreSQL</li>
     * </ul>
     * <h3>Related feature documentation</h3>
     * <blockquote>
     * <p>Notice: Before you call this operation, read the feature documentation carefully to fully understand the prerequisites and impacts of this operation.
     * <a href="https://help.aliyun.com/document_detail/365562.html">One-click cloud migration</a></p>
     * </blockquote>
     * 
     * @param request the request parameters of CreateCloudMigrationPrecheckTask  CreateCloudMigrationPrecheckTaskRequest
     * @return CreateCloudMigrationPrecheckTaskResponse
     */
    CompletableFuture<CreateCloudMigrationPrecheckTaskResponse> createCloudMigrationPrecheckTask(CreateCloudMigrationPrecheckTaskRequest request);

    /**
     * <b>description</b> :
     * <h3>Supported engines</h3>
     * <ul>
     * <li>ApsaraDB RDS for PostgreSQL</li>
     * </ul>
     * <h3>Related feature documentation</h3>
     * <blockquote>
     * <p>Notice: Before you call this operation, read the feature documentation carefully to fully understand the prerequisites and the impact of this operation.
     * <a href="https://help.aliyun.com/document_detail/365562.html">One-click cloud migration</a></p>
     * </blockquote>
     * 
     * @param request the request parameters of CreateCloudMigrationTask  CreateCloudMigrationTaskRequest
     * @return CreateCloudMigrationTaskResponse
     */
    CompletableFuture<CreateCloudMigrationTaskResponse> createCloudMigrationTask(CreateCloudMigrationTaskRequest request);

    /**
     * <b>description</b> :
     * <h3>Supported engines</h3>
     * <ul>
     * <li>ApsaraDB RDS for MySQL</li>
     * <li>ApsaraDB RDS for PostgreSQL</li>
     * <li>ApsaraDB RDS for SQL Server</li>
     * <li>ApsaraDB RDS for MariaDB</li>
     * </ul>
     * <h3>Related documentation</h3>
     * <blockquote>
     * <p>Warning: This API operation incurs fees. Read the related documentation carefully before you call this operation.
     * If an error occurs when you call the API operation, you can search for the error message to identify the cause.</p>
     * </blockquote>
     * <ul>
     * <li><a href="https://help.aliyun.com/document_detail/148036.html">Create an ApsaraDB RDS for MySQL instance</a></li>
     * <li><a href="https://help.aliyun.com/document_detail/412231.html">Create an ApsaraDB RDS for MySQL Serverless instance</a></li>
     * <li><a href="https://help.aliyun.com/document_detail/148038.html">Create an ApsaraDB RDS for PostgreSQL instance</a></li>
     * <li><a href="https://help.aliyun.com/document_detail/607753.html">Create an ApsaraDB RDS for PostgreSQL Serverless instance</a></li>
     * <li><a href="https://help.aliyun.com/document_detail/428615.html">Create a Babelfish for ApsaraDB RDS for PostgreSQL instance</a></li>
     * <li><a href="https://help.aliyun.com/document_detail/148037.html">Create an ApsaraDB RDS for SQL Server instance</a></li>
     * <li><a href="https://help.aliyun.com/document_detail/603465.html">Create an ApsaraDB RDS for SQL Server Serverless instance</a></li>
     * <li><a href="https://help.aliyun.com/document_detail/148040.html">Create an ApsaraDB RDS for MariaDB instance</a></li>
     * </ul>
     * 
     * @param request the request parameters of CreateDBInstance  CreateDBInstanceRequest
     * @return CreateDBInstanceResponse
     */
    CompletableFuture<CreateDBInstanceResponse> createDBInstance(CreateDBInstanceRequest request);

    /**
     * <b>description</b> :
     * <h3>Supported engines</h3>
     * <p>&lt;props=&quot;china&quot;&gt;</p>
     * <ul>
     * <li>ApsaraDB RDS for MySQL</li>
     * <li>ApsaraDB RDS for PostgreSQL
     * &lt;props=&quot;intl&quot;&gt;ApsaraDB RDS for MySQL</li>
     * </ul>
     * <h3>Related documentation</h3>
     * <blockquote>
     * <p>Notice: Before you call this operation, carefully read the documentation to fully understand the prerequisites and the impacts of the operation.</notice>
     * &lt;props=&quot;china&quot;&gt;</p>
     * </blockquote>
     * <ul>
     * <li>ApsaraDB RDS for MySQL: <a href="https://help.aliyun.com/document_detail/464132.html">Add a cluster read-only endpoint</a></li>
     * <li>ApsaraDB RDS for PostgreSQL: <a href="https://help.aliyun.com/document_detail/96788.html">Add a cluster read-only endpoint</a>
     * &lt;props=&quot;intl&quot;&gt;
     * <a href="https://help.aliyun.com/document_detail/464132.html">Add a cluster read-only endpoint</a></li>
     * </ul>
     * 
     * @param request the request parameters of CreateDBInstanceEndpoint  CreateDBInstanceEndpointRequest
     * @return CreateDBInstanceEndpointResponse
     */
    CompletableFuture<CreateDBInstanceEndpointResponse> createDBInstanceEndpoint(CreateDBInstanceEndpointRequest request);

    /**
     * <b>description</b> :
     * <h3>Supported engines</h3>
     * <p>&lt;props=&quot;china&quot;&gt;</p>
     * <ul>
     * <li>ApsaraDB RDS for MySQL</li>
     * <li>ApsaraDB RDS for PostgreSQL
     * &lt;props=&quot;intl&quot;&gt;ApsaraDB RDS for MySQL</li>
     * </ul>
     * <h3>Precautions</h3>
     * <ul>
     * <li>You can create a public endpoint for an endpoint only when the endpoint does not have a public endpoint.</li>
     * <li>Configurations such as traffic distribution weights are the same as those of the internal endpoint. Each endpoint can have only one public endpoint and one internal endpoint.</li>
     * </ul>
     * 
     * @param request the request parameters of CreateDBInstanceEndpointAddress  CreateDBInstanceEndpointAddressRequest
     * @return CreateDBInstanceEndpointAddressResponse
     */
    CompletableFuture<CreateDBInstanceEndpointAddressResponse> createDBInstanceEndpointAddress(CreateDBInstanceEndpointAddressRequest request);

    /**
     * <b>description</b> :
     * <h3>Supported database engines</h3>
     * <ul>
     * <li>ApsaraDB RDS for MySQL</li>
     * <li>ApsaraDB RDS for PostgreSQL</li>
     * <li>ApsaraDB RDS for SQL Server</li>
     * <li>ApsaraDB RDS for MariaDB</li>
     * </ul>
     * <h3>Related feature documentation</h3>
     * <blockquote>
     * <p>Warning: This API operation incurs fees. Read the related feature documentation carefully before you proceed.</p>
     * </blockquote>
     * <ul>
     * <li><a href="https://help.aliyun.com/document_detail/96065.html">Rebuild an instance from the recycle bin for ApsaraDB RDS for MySQL</a></li>
     * <li><a href="https://help.aliyun.com/document_detail/96752.html">Rebuild an instance from the recycle bin for ApsaraDB RDS for PostgreSQL</a></li>
     * <li><a href="https://help.aliyun.com/document_detail/95669.html">Rebuild an instance from the recycle bin for ApsaraDB RDS for SQL Server</a></li>
     * <li><a href="https://help.aliyun.com/document_detail/97131.html">Rebuild an instance from the recycle bin for ApsaraDB RDS for MariaDB</a></li>
     * </ul>
     * 
     * @param request the request parameters of CreateDBInstanceForRebuild  CreateDBInstanceForRebuildRequest
     * @return CreateDBInstanceForRebuildResponse
     */
    CompletableFuture<CreateDBInstanceForRebuildResponse> createDBInstanceForRebuild(CreateDBInstanceForRebuildRequest request);

    /**
     * @param request the request parameters of CreateDBInstanceReplication  CreateDBInstanceReplicationRequest
     * @return CreateDBInstanceReplicationResponse
     */
    CompletableFuture<CreateDBInstanceReplicationResponse> createDBInstanceReplication(CreateDBInstanceReplicationRequest request);

    /**
     * <b>description</b> :
     * <h3>Supported engines</h3>
     * <p>ApsaraDB RDS for SQL Server</p>
     * <h3>Related documentation</h3>
     * <p><a href="https://help.aliyun.com/document_detail/2392322.html">Configure security group rules for ApsaraDB RDS for SQL Server</a></p>
     * 
     * @param request the request parameters of CreateDBInstanceSecurityGroupRule  CreateDBInstanceSecurityGroupRuleRequest
     * @return CreateDBInstanceSecurityGroupRuleResponse
     */
    CompletableFuture<CreateDBInstanceSecurityGroupRuleResponse> createDBInstanceSecurityGroupRule(CreateDBInstanceSecurityGroupRuleRequest request);

    /**
     * <b>description</b> :
     * <h3>Supported engines</h3>
     * <p>&lt;props=&quot;china&quot;&gt;</p>
     * <ul>
     * <li>ApsaraDB RDS for MySQL</li>
     * <li>ApsaraDB RDS for PostgreSQL
     * &lt;props=&quot;intl&quot;&gt;ApsaraDB RDS for MySQL</li>
     * </ul>
     * <h3>Related documentation</h3>
     * <blockquote>
     * <p>Notice: Before you call this operation, read the related documentation to fully understand the prerequisites and impacts of this operation.
     * &lt;props=&quot;china&quot;&gt;</p>
     * </blockquote>
     * <ul>
     * <li>ApsaraDB RDS for MySQL: <a href="https://help.aliyun.com/document_detail/464129.html">Add nodes to an ApsaraDB RDS for MySQL Cluster Edition instance</a></li>
     * <li>ApsaraDB RDS for PostgreSQL: <a href="https://help.aliyun.com/document_detail/2778876.html">Add nodes to an ApsaraDB RDS for PostgreSQL Cluster Edition instance</a>
     * &lt;props=&quot;intl&quot;&gt;
     * <a href="https://help.aliyun.com/document_detail/464129.html">Add nodes to an ApsaraDB RDS for MySQL Cluster Edition instance</a></li>
     * </ul>
     * 
     * @param request the request parameters of CreateDBNodes  CreateDBNodesRequest
     * @return CreateDBNodesResponse
     */
    CompletableFuture<CreateDBNodesResponse> createDBNodes(CreateDBNodesRequest request);

    /**
     * <b>description</b> :
     * <h3>Supported database engines</h3>
     * <ul>
     * <li>ApsaraDB RDS for MySQL</li>
     * <li>ApsaraDB RDS for PostgreSQL</li>
     * </ul>
     * <h3>Related feature documentation</h3>
     * <blockquote>
     * <p>Notice: Before you call this operation, read the feature documentation to ensure that you fully understand the prerequisites and impacts of the operation.</notice></p>
     * </blockquote>
     * <ul>
     * <li><a href="https://help.aliyun.com/document_detail/184921.html">Create internal and public database proxy endpoints for an ApsaraDB RDS for MySQL instance</a></li>
     * <li><a href="https://help.aliyun.com/document_detail/418274.html">Create internal and public database proxy endpoints for an ApsaraDB RDS for PostgreSQL instance</a></li>
     * </ul>
     * 
     * @param request the request parameters of CreateDBProxyEndpointAddress  CreateDBProxyEndpointAddressRequest
     * @return CreateDBProxyEndpointAddressResponse
     */
    CompletableFuture<CreateDBProxyEndpointAddressResponse> createDBProxyEndpointAddress(CreateDBProxyEndpointAddressRequest request);

    /**
     * <b>description</b> :
     * <h3>Supported engines</h3>
     * <ul>
     * <li>ApsaraDB RDS for MySQL</li>
     * <li>ApsaraDB RDS for PostgreSQL</li>
     * <li>ApsaraDB RDS for SQL Server</li>
     * <li>ApsaraDB RDS for MariaDB</li>
     * </ul>
     * <h3>Related documentation</h3>
     * <blockquote>
     * <p>Notice: Before you call this operation, read the documentation carefully to fully understand the prerequisites and the impacts of the operation.</notice></p>
     * </blockquote>
     * <ul>
     * <li><a href="https://help.aliyun.com/document_detail/96105.html">Create a database on an ApsaraDB RDS for MySQL instance</a></li>
     * <li><a href="https://help.aliyun.com/document_detail/96758.html">Create a database on an ApsaraDB RDS for PostgreSQL instance</a></li>
     * <li><a href="https://help.aliyun.com/document_detail/95698.html">Create a database on an ApsaraDB RDS for SQL Server instance</a></li>
     * <li><a href="https://help.aliyun.com/document_detail/97136.html">Create a database on an ApsaraDB RDS for MariaDB instance</a></li>
     * </ul>
     * 
     * @param request the request parameters of CreateDatabase  CreateDatabaseRequest
     * @return CreateDatabaseResponse
     */
    CompletableFuture<CreateDatabaseResponse> createDatabase(CreateDatabaseRequest request);

    /**
     * <b>description</b> :
     * <h3>Recommendations</h3>
     * <p>Before restoration, call the CheckCreateDdrDBInstance operation to check whether the cross-region backup set of the destination ApsaraDB RDS instance can be used for cross-region restoration.</p>
     * <h3>Supported engines</h3>
     * <ul>
     * <li>ApsaraDB RDS for MySQL</li>
     * <li>ApsaraDB RDS for PostgreSQL</li>
     * <li>ApsaraDB RDS for SQL Server</li>
     * </ul>
     * <h3>Related documentation</h3>
     * <blockquote>
     * <p>Notice: Before you call this operation, read the documentation carefully to fully understand the prerequisites and impacts.</p>
     * </blockquote>
     * <ul>
     * <li><a href="https://help.aliyun.com/document_detail/120824.html">Cross-region backup for ApsaraDB RDS for MySQL</a></li>
     * <li><a href="https://help.aliyun.com/document_detail/206671.html">Cross-region backup for ApsaraDB RDS for PostgreSQL</a></li>
     * <li><a href="https://help.aliyun.com/document_detail/187923.html">Cross-region backup for ApsaraDB RDS for SQL Server</a></li>
     * </ul>
     * 
     * @param request the request parameters of CreateDdrInstance  CreateDdrInstanceRequest
     * @return CreateDdrInstanceResponse
     */
    CompletableFuture<CreateDdrInstanceResponse> createDdrInstance(CreateDdrInstanceRequest request);

    /**
     * <b>description</b> :
     * <h3>Supported engines</h3>
     * <ul>
     * <li>ApsaraDB RDS for MySQL
     * &lt;props=&quot;china&quot;&gt;</li>
     * </ul>
     * <h3>Related documentation</h3>
     * <blockquote>
     * <p>Notice: Before you call this operation, read the documentation to fully understand the prerequisites and impacts.</notice>
     * <a href="https://help.aliyun.com/document_detail/328592.html">Create and release a global active database cluster</a></p>
     * </blockquote>
     * 
     * @param request the request parameters of CreateGADInstance  CreateGADInstanceRequest
     * @return CreateGADInstanceResponse
     */
    CompletableFuture<CreateGADInstanceResponse> createGADInstance(CreateGADInstanceRequest request);

    /**
     * <b>description</b> :
     * <h3>Supported engines</h3>
     * <ul>
     * <li>ApsaraDB RDS for MySQL</li>
     * </ul>
     * <h3>Related documentation</h3>
     * <blockquote>
     * <p>Notice: Before you call this operation, carefully read the documentation to fully understand the prerequisites and impacts.</notice>
     * &lt;props=&quot;china&quot;&gt;<a href="https://help.aliyun.com/document_detail/331851.html">Add or remove unit nodes</a></p>
     * </blockquote>
     * 
     * @param request the request parameters of CreateGadInstanceMember  CreateGadInstanceMemberRequest
     * @return CreateGadInstanceMemberResponse
     */
    CompletableFuture<CreateGadInstanceMemberResponse> createGadInstanceMember(CreateGadInstanceMemberRequest request);

    /**
     * <b>description</b> :
     * <p>Creates a data import task to import data to an ApsaraDB RDS for MySQL instance that uses native replication.</p>
     * 
     * @param request the request parameters of CreateImportTask  CreateImportTaskRequest
     * @return CreateImportTaskResponse
     */
    CompletableFuture<CreateImportTaskResponse> createImportTask(CreateImportTaskRequest request);

    /**
     * <b>description</b> :
     * <h2>Request description</h2>
     * <ul>
     * <li>Before you invoke this operation, make sure that column encryption is activated in the DAS Security Center.</li>
     * <li>If you receive the ColumnEncryptionErrorCode.NOT_PURCHASED error message when invoking this operation, go to the Database Autonomy Service (DAS) Security Center to purchase and activate column encryption.</li>
     * </ul>
     * 
     * @param request the request parameters of CreateMaskingRules  CreateMaskingRulesRequest
     * @return CreateMaskingRulesResponse
     */
    CompletableFuture<CreateMaskingRulesResponse> createMaskingRules(CreateMaskingRulesRequest request);

    /**
     * <b>description</b> :
     * <h3>Applicable DPI engine</h3>
     * <p>ApsaraDB RDS for SQL Server</p>
     * <h3>Before you begin</h3>
     * <p><a href="https://help.aliyun.com/document_detail/100019.html">Self-managed SQL Server backup data is uploaded to OSS</a>.</p>
     * <h3>Limits</h3>
     * <ul>
     * <li>Cross-account data migration is not supported. For example, you cannot migrate backup files from OSS under Alibaba Cloud Account A to an ApsaraDB RDS for SQL Server instance under Alibaba Cloud Account B.</li>
     * <li>To migrate data across accounts, first <a href="https://help.aliyun.com/document_detail/2401486.html">perform data replication from the OSS of source Account A to the OSS bucket of destination Account B</a>. Ensure that the OSS data and the ApsaraDB RDS for SQL Server instance belong to the same Alibaba Cloud account before you use the operation described in this topic to create a migration node.</li>
     * </ul>
     * <h3>Related feature documentation</h3>
     * <blockquote>
     * <p>Notice: Before you call this operation, read the feature documentation carefully to fully understand the <strong>prerequisites</strong>, <strong>preparations</strong>, and impacts of this operation.
     * <a href="https://help.aliyun.com/document_detail/100019.html">Migrate a SQL Server instance to the cloud</a></p>
     * </blockquote>
     * 
     * @param request the request parameters of CreateMigrateTask  CreateMigrateTaskRequest
     * @return CreateMigrateTaskResponse
     */
    CompletableFuture<CreateMigrateTaskResponse> createMigrateTask(CreateMigrateTaskRequest request);

    /**
     * <b>description</b> :
     * <h3>Supported database engines</h3>
     * <ul>
     * <li>ApsaraDB RDS for SQL Server</li>
     * </ul>
     * <h3>Related documentation</h3>
     * <blockquote>
     * <p>Notice: Before you call this operation, read the documentation carefully to fully understand the prerequisites and impacts.
     * This operation migrates backup data to the cloud. Read the following documents before you call this operation:</p>
     * </blockquote>
     * <ul>
     * <li><a href="https://help.aliyun.com/document_detail/95737.html">Migrate full backup data to the cloud (SQL Server 2008 R2)</a></li>
     * <li><a href="https://help.aliyun.com/document_detail/95738.html">Migrate full backup data to the cloud (SQL Server 2012, 2014, 2016, 2017, and 2019)</a></li>
     * <li><a href="https://help.aliyun.com/document_detail/95736.html">Migrate incremental backup data to the cloud (SQL Server 2012, 2014, 2016, 2017, and 2019)</a></li>
     * </ul>
     * 
     * @param request the request parameters of CreateOnlineDatabaseTask  CreateOnlineDatabaseTaskRequest
     * @return CreateOnlineDatabaseTaskResponse
     */
    CompletableFuture<CreateOnlineDatabaseTaskResponse> createOnlineDatabaseTask(CreateOnlineDatabaseTaskRequest request);

    /**
     * <b>description</b> :
     * <h3>Supported engine</h3>
     * <p>ApsaraDB RDS for MySQL</p>
     * <h3>Related documentation</h3>
     * <blockquote>
     * <p>Notice: Before you call this operation, carefully read the feature documentation to ensure that you fully understand the prerequisites and the impacts of the operation.
     * <a href="https://help.aliyun.com/document_detail/464130.html">Delete nodes from an ApsaraDB RDS for MySQL Cluster Edition instance</a></p>
     * </blockquote>
     * 
     * @param request the request parameters of CreateOrderForDeleteDBNodes  CreateOrderForDeleteDBNodesRequest
     * @return CreateOrderForDeleteDBNodesResponse
     */
    CompletableFuture<CreateOrderForDeleteDBNodesResponse> createOrderForDeleteDBNodes(CreateOrderForDeleteDBNodesRequest request);

    /**
     * <b>description</b> :
     * <h3>Supported database engines</h3>
     * <ul>
     * <li>ApsaraDB RDS for MySQL</li>
     * <li>ApsaraDB RDS for PostgreSQL</li>
     * </ul>
     * <h3>Related documentation</h3>
     * <blockquote>
     * <p>Notice: Before you call this operation, read the documentation carefully to fully understand the prerequisites and impacts.</p>
     * </blockquote>
     * <ul>
     * <li><a href="https://help.aliyun.com/document_detail/130565.html">Use parameter templates in ApsaraDB RDS for MySQL</a></li>
     * <li><a href="https://help.aliyun.com/document_detail/457176.html">Use parameter templates in ApsaraDB RDS for PostgreSQL</a></li>
     * </ul>
     * 
     * @param request the request parameters of CreateParameterGroup  CreateParameterGroupRequest
     * @return CreateParameterGroupResponse
     */
    CompletableFuture<CreateParameterGroupResponse> createParameterGroup(CreateParameterGroupRequest request);

    /**
     * <b>description</b> :
     * <p>&lt;props=&quot;china&quot;&gt;You can join the RDS PostgreSQL extension communication DingTalk group (103525002795) for consultation, communication, and feedback to obtain more information about extensions.</p>
     * <h3>Applicable engines</h3>
     * <p>ApsaraDB RDS for PostgreSQL</p>
     * <h3>Related documentation</h3>
     * <blockquote>
     * <p>Notice: Before you use this operation, carefully read the feature documentation to ensure that you fully understand the prerequisites and the impact of using this operation.
     * <a href="https://help.aliyun.com/document_detail/2402409.html">Manage extensions</a></p>
     * </blockquote>
     * <h3>Precautions</h3>
     * <p>You can only install extensions that are supported by the major engine version of the instance. Otherwise, the installation fails.</p>
     * <ul>
     * <li>For the supported extensions, see <a href="https://help.aliyun.com/document_detail/142340.html">Supported extensions</a>.</li>
     * <li>You can call the <a href="https://help.aliyun.com/document_detail/610394.html">DescribeDBInstanceAttribute</a> operation to query the major engine version of the instance.</li>
     * </ul>
     * 
     * @param request the request parameters of CreatePostgresExtensions  CreatePostgresExtensionsRequest
     * @return CreatePostgresExtensionsResponse
     */
    CompletableFuture<CreatePostgresExtensionsResponse> createPostgresExtensions(CreatePostgresExtensionsRequest request);

    /**
     * @param request the request parameters of CreateRCDeploymentSet  CreateRCDeploymentSetRequest
     * @return CreateRCDeploymentSetResponse
     */
    CompletableFuture<CreateRCDeploymentSetResponse> createRCDeploymentSet(CreateRCDeploymentSetRequest request);

    /**
     * <b>description</b> :
     * <ul>
     * <li>Supported cloud disk types: ultra disk, standard SSD, ESSD, and premium performance disk (default).</li>
     * <li>When the billing method of the cloud disk is subscription (<strong>Prepaid</strong>), you must specify the instance ID of a subscription instance (<strong>InstanceId</strong>) to which the cloud disk is mounted. The expiration time of the cloud disk is the same as that of the mounted instance.</li>
     * <li>You can create a pay-as-you-go (<strong>Postpaid</strong>) cloud disk separately without mounting it to an instance. You can also mount it to an instance of any billing method during creation as needed.</li>
     * <li>The types and quantities of cloud disks that can be mounted vary based on instance specifications.</li>
     * </ul>
     * 
     * @param request the request parameters of CreateRCDisk  CreateRCDiskRequest
     * @return CreateRCDiskResponse
     */
    CompletableFuture<CreateRCDiskResponse> createRCDisk(CreateRCDiskRequest request);

    /**
     * <b>description</b> :
     * <h3>Supported engines</h3>
     * <ul>
     * <li>ApsaraDB RDS for MySQL</li>
     * <li>ApsaraDB RDS for SQL Server</li>
     * </ul>
     * <h3>Related documentation</h3>
     * <ul>
     * <li><a href="https://help.aliyun.com/document_detail/2844223.html">Introduction to RDS Custom for MySQL</a></li>
     * <li><a href="https://help.aliyun.com/document_detail/2864363.html">Introduction to RDS Custom for SQL Server</a></li>
     * </ul>
     * <h3>Usage methods</h3>
     * <ul>
     * <li>Method 1: Create a custom image from a snapshot of the <strong>system cloud disk</strong>. Specify both SnapshotId and ImageName.</li>
     * <li>Method 2: Create a custom image from an RDS Custom instance. Specify both InstanceId and ImageName.</li>
     * </ul>
     * 
     * @param request the request parameters of CreateRCImage  CreateRCImageRequest
     * @return CreateRCImageResponse
     */
    CompletableFuture<CreateRCImageResponse> createRCImage(CreateRCImageRequest request);

    /**
     * @param request the request parameters of CreateRCNodePool  CreateRCNodePoolRequest
     * @return CreateRCNodePoolResponse
     */
    CompletableFuture<CreateRCNodePoolResponse> createRCNodePool(CreateRCNodePoolRequest request);

    /**
     * <b>description</b> :
     * <p>You cannot create a snapshot for a specified cloud disk in the following scenarios:</p>
     * <ul>
     * <li>The cloud disk has reached the limit of 256 manual snapshots.</li>
     * <li>The previous snapshot is still being created.</li>
     * <li>The instance on which the cloud disk is mounted has never been started.</li>
     * <li>The instance on which the cloud disk is mounted is not in the <strong>Stopped</strong> or <strong>Running</strong> state.
     * Note the following when you create a snapshot:</li>
     * <li>If the snapshot is still being created, you cannot use it to create a custom image by calling the CreateImage operation.</li>
     * <li>If the cloud disk is mounted on an RDS Custom instance, do not change the instance status during snapshot creation.</li>
     * <li>You can create snapshots for cloud disks in the <strong>Expired</strong> state. If a cloud disk reaches its expiration and release time exactly when a snapshot is being created, the snapshot in the <strong>Creating</strong> state is deleted along with the cloud disk.</li>
     * </ul>
     * 
     * @param request the request parameters of CreateRCSnapshot  CreateRCSnapshotRequest
     * @return CreateRCSnapshotResponse
     */
    CompletableFuture<CreateRCSnapshotResponse> createRCSnapshot(CreateRCSnapshotRequest request);

    /**
     * <b>description</b> :
     * <h3>Supported engines</h3>
     * <ul>
     * <li>ApsaraDB RDS for MySQL</li>
     * <li>ApsaraDB RDS for PostgreSQL</li>
     * <li>ApsaraDB RDS for SQL Server</li>
     * </ul>
     * <h3>Related feature documentation</h3>
     * <blockquote>
     * <p>Notice: Before you call this operation, carefully read the feature documentation to ensure that you fully understand the prerequisites and the impacts of the operation.</p>
     * </blockquote>
     * <ul>
     * <li><a href="https://help.aliyun.com/document_detail/56991.html">Create a read-only instance for ApsaraDB RDS for MySQL</a></li>
     * <li><a href="https://help.aliyun.com/document_detail/2950002.html">Create a DuckDB-based analytical instance for ApsaraDB RDS for MySQL</a></li>
     * <li><a href="https://help.aliyun.com/document_detail/108959.html">Create a read-only instance for ApsaraDB RDS for PostgreSQL</a></li>
     * <li><a href="https://help.aliyun.com/document_detail/2977241.html">Create a DuckDB-based analytical instance for ApsaraDB RDS for PostgreSQL</a></li>
     * <li><a href="https://help.aliyun.com/document_detail/99005.html">Create a read-only instance for ApsaraDB RDS for SQL Server</a></li>
     * </ul>
     * 
     * @param request the request parameters of CreateReadOnlyDBInstance  CreateReadOnlyDBInstanceRequest
     * @return CreateReadOnlyDBInstanceResponse
     */
    CompletableFuture<CreateReadOnlyDBInstanceResponse> createReadOnlyDBInstance(CreateReadOnlyDBInstanceRequest request);

    /**
     * <b>description</b> :
     * <h3>Supported engines</h3>
     * <ul>
     * <li>ApsaraDB RDS for PostgreSQL</li>
     * <li>ApsaraDB RDS for SQL Server<blockquote>
     * <p>Parameter requirements vary by engine. Specify parameters as required.</p>
     * </blockquote>
     * </li>
     * </ul>
     * 
     * @param request the request parameters of CreateReplicationLink  CreateReplicationLinkRequest
     * @return CreateReplicationLinkResponse
     */
    CompletableFuture<CreateReplicationLinkResponse> createReplicationLink(CreateReplicationLinkRequest request);

    /**
     * <b>description</b> :
     * <h3>Supported engines</h3>
     * <ul>
     * <li>ApsaraDB RDS for MySQL</li>
     * </ul>
     * 
     * @param request the request parameters of CreateSecret  CreateSecretRequest
     * @return CreateSecretResponse
     */
    CompletableFuture<CreateSecretResponse> createSecret(CreateSecretRequest request);

    /**
     * <b>description</b> :
     * <h3>Supported database engines</h3>
     * <ul>
     * <li>ApsaraDB RDS for MySQL</li>
     * <li>ApsaraDB RDS for PostgreSQL</li>
     * </ul>
     * <h3>Related documentation</h3>
     * <blockquote>
     * <p>Notice: Before calling this operation, read the documentation carefully to fully understand the prerequisites and the impact of this operation.
     * <a href="https://help.aliyun.com/document_detail/342840.html">Service-linked roles</a></p>
     * </blockquote>
     * 
     * @param request the request parameters of CreateServiceLinkedRole  CreateServiceLinkedRoleRequest
     * @return CreateServiceLinkedRoleResponse
     */
    CompletableFuture<CreateServiceLinkedRoleResponse> createServiceLinkedRole(CreateServiceLinkedRoleRequest request);

    /**
     * <b>description</b> :
     * <h3>Applicable engine</h3>
     * <p>ApsaraDB RDS for SQL Server 2008 R2 (Premium Local SSDs)</p>
     * <h3>Related documentation</h3>
     * <blockquote>
     * <p>Notice: Before you call this operation, read the related documentation to fully understand the prerequisites and impacts.
     * <a href="https://help.aliyun.com/document_detail/95724.html">Restore SQL Server data by using a temporary instance</a></p>
     * </blockquote>
     * 
     * @param request the request parameters of CreateTempDBInstance  CreateTempDBInstanceRequest
     * @return CreateTempDBInstanceResponse
     */
    CompletableFuture<CreateTempDBInstanceResponse> createTempDBInstance(CreateTempDBInstanceRequest request);

    /**
     * @param request the request parameters of CreateYouhuiForOrder  CreateYouhuiForOrderRequest
     * @return CreateYouhuiForOrderResponse
     */
    CompletableFuture<CreateYouhuiForOrderResponse> createYouhuiForOrder(CreateYouhuiForOrderRequest request);

    /**
     * <b>description</b> :
     * <h3>Supported engines</h3>
     * <ul>
     * <li>ApsaraDB RDS for SQL Server</li>
     * </ul>
     * 
     * @param request the request parameters of DeleteADSetting  DeleteADSettingRequest
     * @return DeleteADSettingResponse
     */
    CompletableFuture<DeleteADSettingResponse> deleteADSetting(DeleteADSettingRequest request);

    /**
     * <b>description</b> :
     * <h3>Supported engines</h3>
     * <ul>
     * <li>ApsaraDB RDS for MySQL</li>
     * <li>ApsaraDB RDS for PostgreSQL</li>
     * <li>ApsaraDB RDS for SQL Server</li>
     * <li>ApsaraDB RDS for MariaDB</li>
     * </ul>
     * <h3>Related documentation</h3>
     * <p><notice>Before you call this operation, read the documentation carefully to ensure that you fully understand the prerequisites and impacts.</notice></p>
     * <ul>
     * <li><a href="https://help.aliyun.com/document_detail/96104.html">Delete a database account for ApsaraDB RDS for MySQL</a></li>
     * <li><a href="https://help.aliyun.com/document_detail/147649.html">Delete a database account for ApsaraDB RDS for PostgreSQL</a></li>
     * <li><a href="https://help.aliyun.com/document_detail/95694.html">Delete a database account for ApsaraDB RDS for SQL Server</a></li>
     * <li><a href="https://help.aliyun.com/document_detail/97135.html">Delete a database account for ApsaraDB RDS for MariaDB</a></li>
     * </ul>
     * 
     * @param request the request parameters of DeleteAccount  DeleteAccountRequest
     * @return DeleteAccountResponse
     */
    CompletableFuture<DeleteAccountResponse> deleteAccount(DeleteAccountRequest request);

    /**
     * <b>description</b> :
     * <h3>Supported engines</h3>
     * <ul>
     * <li>ApsaraDB RDS for MySQL</li>
     * <li>ApsaraDB RDS for PostgreSQL<blockquote>
     * <p>Only High-availability Edition instances are supported.</p>
     * </blockquote>
     * </li>
     * </ul>
     * <h3>Feature description</h3>
     * <p>Invoking this operation to delete data backup files only deletes the backup sets of the instance itself. It does not delete the backup sets of associated instances, such as read-only, disaster recovery, or clone instances.</p>
     * <h3>Precautions</h3>
     * <p>When you invoke this operation, the instance must meet the following conditions. Otherwise, the operation fails:</p>
     * <ul>
     * <li>The instance is in the Running state.</li>
     * <li>If log backup is disabled, the ApsaraDB RDS instance does not support point-in-time recovery. In this case, you can delete any data backup file that was generated more than 7 days ago.</li>
     * <li>If log backup is enabled and the log backup retention period is shorter than the data backup retention period, you can delete data backup files that exceed the log backup retention period.</li>
     * </ul>
     * 
     * @param request the request parameters of DeleteBackup  DeleteBackupRequest
     * @return DeleteBackupResponse
     */
    CompletableFuture<DeleteBackupResponse> deleteBackup(DeleteBackupRequest request);

    /**
     * <b>description</b> :
     * <h3>Supported engines</h3>
     * <p>ApsaraDB RDS for SQL Server</p>
     * <blockquote>
     * <p><strong>This operation is not supported for new users</strong>. You can use other methods to <a href="https://help.aliyun.com/document_detail/95718.html">reduce or save backup storage costs</a>. Users who were previously added to the whitelist can still use this operation. Before you delete backup files, make sure that the backup sets are available. Deleted backup files cannot be recovered.</p>
     * </blockquote>
     * 
     * @param request the request parameters of DeleteBackupFile  DeleteBackupFileRequest
     * @return DeleteBackupFileResponse
     */
    CompletableFuture<DeleteBackupFileResponse> deleteBackupFile(DeleteBackupFileRequest request);

    /**
     * <b>description</b> :
     * <h3>Supported engines</h3>
     * <ul>
     * <li>ApsaraDB RDS for MySQL</li>
     * <li>ApsaraDB RDS for PostgreSQL</li>
     * <li>ApsaraDB RDS for SQL Server</li>
     * <li>ApsaraDB RDS for MariaDB</li>
     * </ul>
     * <h3>Related documentation</h3>
     * <blockquote>
     * <p>Notice: Before you call this operation, read the documentation carefully to fully understand the prerequisites and the impacts of this operation.</p>
     * </blockquote>
     * <ul>
     * <li><a href="https://help.aliyun.com/document_detail/96057.html">Release an ApsaraDB RDS for MySQL instance</a></li>
     * <li><a href="https://help.aliyun.com/document_detail/96749.html">Release an ApsaraDB RDS for PostgreSQL instance</a></li>
     * <li><a href="https://help.aliyun.com/document_detail/95662.html">Release an ApsaraDB RDS for SQL Server instance</a></li>
     * <li><a href="https://help.aliyun.com/document_detail/97128.html">Release an ApsaraDB RDS for MariaDB instance</a></li>
     * </ul>
     * 
     * @param request the request parameters of DeleteDBInstance  DeleteDBInstanceRequest
     * @return DeleteDBInstanceResponse
     */
    CompletableFuture<DeleteDBInstanceResponse> deleteDBInstance(DeleteDBInstanceRequest request);

    /**
     * <b>description</b> :
     * <h3>Supported engines</h3>
     * <p>&lt;props=&quot;china&quot;&gt;</p>
     * <ul>
     * <li>ApsaraDB RDS for MySQL</li>
     * <li>ApsaraDB RDS for PostgreSQL
     * &lt;props=&quot;intl&quot;&gt;ApsaraDB RDS for MySQL</li>
     * </ul>
     * <h3>Related documentation</h3>
     * <blockquote>
     * <p>Notice: Before you call this operation, read the documentation to understand the prerequisites and impacts.</notice>
     * &lt;props=&quot;china&quot;&gt;</p>
     * </blockquote>
     * <ul>
     * <li>ApsaraDB RDS for MySQL: <a href="https://help.aliyun.com/document_detail/464133.html">Delete the cluster read-only endpoint</a></li>
     * <li>ApsaraDB RDS for PostgreSQL: <a href="https://help.aliyun.com/document_detail/96788.html">Delete the cluster read-only endpoint</a>
     * &lt;props=&quot;intl&quot;&gt;
     * ApsaraDB RDS for MySQL: <a href="https://help.aliyun.com/document_detail/464133.html">Delete the cluster read-only endpoint</a></li>
     * </ul>
     * 
     * @param request the request parameters of DeleteDBInstanceEndpoint  DeleteDBInstanceEndpointRequest
     * @return DeleteDBInstanceEndpointResponse
     */
    CompletableFuture<DeleteDBInstanceEndpointResponse> deleteDBInstanceEndpoint(DeleteDBInstanceEndpointRequest request);

    /**
     * <b>description</b> :
     * <h3>Supported engines</h3>
     * <p>&lt;props=&quot;china&quot;&gt;</p>
     * <ul>
     * <li>ApsaraDB RDS for MySQL</li>
     * <li>ApsaraDB RDS for PostgreSQL
     * &lt;props=&quot;intl&quot;&gt;ApsaraDB RDS for MySQL</li>
     * </ul>
     * <h3>Precautions</h3>
     * <p>Currently, you can only delete the public endpoint of an endpoint. To delete the internal endpoint, delete the endpoint directly.</p>
     * 
     * @param request the request parameters of DeleteDBInstanceEndpointAddress  DeleteDBInstanceEndpointAddressRequest
     * @return DeleteDBInstanceEndpointAddressResponse
     */
    CompletableFuture<DeleteDBInstanceEndpointAddressResponse> deleteDBInstanceEndpointAddress(DeleteDBInstanceEndpointAddressRequest request);

    /**
     * @param request the request parameters of DeleteDBInstanceReplication  DeleteDBInstanceReplicationRequest
     * @return DeleteDBInstanceReplicationResponse
     */
    CompletableFuture<DeleteDBInstanceReplicationResponse> deleteDBInstanceReplication(DeleteDBInstanceReplicationRequest request);

    /**
     * <b>description</b> :
     * <h3>Supported engines</h3>
     * <p>ApsaraDB RDS for SQL Server</p>
     * <h3>Related documentation</h3>
     * <p><a href="https://help.aliyun.com/document_detail/2392322.html">Configure security group rules for ApsaraDB RDS for SQL Server</a></p>
     * 
     * @param request the request parameters of DeleteDBInstanceSecurityGroupRule  DeleteDBInstanceSecurityGroupRuleRequest
     * @return DeleteDBInstanceSecurityGroupRuleResponse
     */
    CompletableFuture<DeleteDBInstanceSecurityGroupRuleResponse> deleteDBInstanceSecurityGroupRule(DeleteDBInstanceSecurityGroupRuleRequest request);

    /**
     * <b>description</b> :
     * <h3>Supported engines</h3>
     * <p>&lt;props=&quot;china&quot;&gt;</p>
     * <ul>
     * <li>ApsaraDB RDS for MySQL</li>
     * <li>ApsaraDB RDS for PostgreSQL
     * &lt;props=&quot;intl&quot;&gt;ApsaraDB RDS for MySQL</li>
     * </ul>
     * <h3>Related documentation</h3>
     * <blockquote>
     * <p>Notice: Before you call this operation, carefully read the documentation to ensure that you fully understand the prerequisites and impacts of this operation.
     * &lt;props=&quot;china&quot;&gt;</p>
     * </blockquote>
     * <ul>
     * <li>ApsaraDB RDS for MySQL: <a href="https://help.aliyun.com/document_detail/464130.html">Delete a node from an ApsaraDB RDS for MySQL Cluster Edition instance</a></li>
     * <li>ApsaraDB RDS for PostgreSQL: <a href="https://help.aliyun.com/document_detail/2778876.html">Delete a node from an ApsaraDB RDS for PostgreSQL Cluster Edition instance</a>
     * &lt;props=&quot;intl&quot;&gt;
     * <a href="https://help.aliyun.com/document_detail/464130.html">Delete a node from an ApsaraDB RDS for MySQL Cluster Edition instance</a></li>
     * </ul>
     * 
     * @param request the request parameters of DeleteDBNodes  DeleteDBNodesRequest
     * @return DeleteDBNodesResponse
     */
    CompletableFuture<DeleteDBNodesResponse> deleteDBNodes(DeleteDBNodesRequest request);

    /**
     * <b>description</b> :
     * <h3>Supported engines</h3>
     * <ul>
     * <li>ApsaraDB RDS for MySQL</li>
     * <li>ApsaraDB RDS for PostgreSQL</li>
     * </ul>
     * <h3>Related documentation</h3>
     * <blockquote>
     * <p>Notice: Before you call this operation, read the feature documentation to fully understand the prerequisites and impacts.</notice></p>
     * </blockquote>
     * <ul>
     * <li><a href="https://help.aliyun.com/document_detail/184921.html">Configure a database proxy endpoint for ApsaraDB RDS for MySQL</a></li>
     * <li><a href="https://help.aliyun.com/document_detail/418274.html">Configure a database proxy endpoint for ApsaraDB RDS for PostgreSQL</a></li>
     * </ul>
     * 
     * @param request the request parameters of DeleteDBProxyEndpointAddress  DeleteDBProxyEndpointAddressRequest
     * @return DeleteDBProxyEndpointAddressResponse
     */
    CompletableFuture<DeleteDBProxyEndpointAddressResponse> deleteDBProxyEndpointAddress(DeleteDBProxyEndpointAddressRequest request);

    /**
     * <b>description</b> :
     * <h3>Supported engines</h3>
     * <ul>
     * <li>ApsaraDB RDS for MySQL</li>
     * <li>ApsaraDB RDS for PostgreSQL</li>
     * <li>ApsaraDB RDS for SQL Server</li>
     * <li>ApsaraDB RDS for MariaDB</li>
     * </ul>
     * <h3>Related documentation</h3>
     * <blockquote>
     * <p>Notice: Before you call this operation, carefully read the documentation to fully understand the prerequisites and impacts.</p>
     * </blockquote>
     * <ul>
     * <li><a href="https://help.aliyun.com/document_detail/96106.html">Delete a database for ApsaraDB RDS for MySQL</a></li>
     * <li><a href="https://help.aliyun.com/document_detail/96759.html">Delete a database for ApsaraDB RDS for PostgreSQL</a></li>
     * <li><a href="https://help.aliyun.com/document_detail/95699.html">Delete a database for ApsaraDB RDS for SQL Server</a></li>
     * <li><a href="https://help.aliyun.com/document_detail/97137.html">Delete a database for ApsaraDB RDS for MariaDB</a></li>
     * </ul>
     * 
     * @param request the request parameters of DeleteDatabase  DeleteDatabaseRequest
     * @return DeleteDatabaseResponse
     */
    CompletableFuture<DeleteDatabaseResponse> deleteDatabase(DeleteDatabaseRequest request);

    /**
     * <b>description</b> :
     * <h3>Supported engines</h3>
     * <ul>
     * <li>ApsaraDB RDS for MySQL</li>
     * </ul>
     * <h3>Precautions</h3>
     * <ul>
     * <li>After an ApsaraDB RDS global active database cluster is released, it cannot be recovered. Proceed with caution.</li>
     * <li>Deleting an ApsaraDB RDS global active database cluster removes all nodes and DTS synchronization tasks under the cluster, but does not release the corresponding ApsaraDB RDS for MySQL instances. If you no longer need these instances, you can call the <a href="https://help.aliyun.com/document_detail/26229.html">DeleteDBInstance</a> operation to manually release the instances.</li>
     * </ul>
     * 
     * @param request the request parameters of DeleteGadInstance  DeleteGadInstanceRequest
     * @return DeleteGadInstanceResponse
     */
    CompletableFuture<DeleteGadInstanceResponse> deleteGadInstance(DeleteGadInstanceRequest request);

    /**
     * <b>description</b> :
     * <h2>Request description</h2>
     * <ul>
     * <li>Before you invoke this operation, make sure that the column encryption service is enabled in the DAS Security Center.</li>
     * <li>If you receive the ColumnEncryptionErrorCode.NOT_PURCHASED error message when you invoke this operation, go to the Database Autonomy Service (DAS) Security Center to purchase and enable the column encryption service.</li>
     * </ul>
     * 
     * @param request the request parameters of DeleteMaskingRules  DeleteMaskingRulesRequest
     * @return DeleteMaskingRulesResponse
     */
    CompletableFuture<DeleteMaskingRulesResponse> deleteMaskingRules(DeleteMaskingRulesRequest request);

    /**
     * <b>description</b> :
     * <h3>Supported engines</h3>
     * <ul>
     * <li>ApsaraDB RDS for MySQL</li>
     * <li>ApsaraDB RDS for PostgreSQL</li>
     * </ul>
     * <h3>Related documentation</h3>
     * <blockquote>
     * <p>Notice: Before you call this operation, read the documentation to understand the prerequisites and impacts.</p>
     * </blockquote>
     * <ul>
     * <li><a href="https://help.aliyun.com/document_detail/130565.html">Use parameter templates in ApsaraDB RDS for MySQL</a></li>
     * <li><a href="https://help.aliyun.com/document_detail/457176.html">Use parameter templates in ApsaraDB RDS for PostgreSQL</a></li>
     * </ul>
     * 
     * @param request the request parameters of DeleteParameterGroup  DeleteParameterGroupRequest
     * @return DeleteParameterGroupResponse
     */
    CompletableFuture<DeleteParameterGroupResponse> deleteParameterGroup(DeleteParameterGroupRequest request);

    /**
     * <b>description</b> :
     * <h3>Applicable engines</h3>
     * <ul>
     * <li>RDS MySQL</li>
     * <li>RDS PostgreSQL</li>
     * </ul>
     * <h3>Related documentation</h3>
     * <blockquote>
     * <p>Notice: Before you call this API operation, read the feature documentation to ensure that you fully understand the prerequisites and impacts.</p>
     * </blockquote>
     * <ul>
     * <li><a href="https://help.aliyun.com/document_detail/96063.html">Configure instance parameters for ApsaraDB RDS for MySQL</a></li>
     * <li><a href="https://help.aliyun.com/document_detail/96751.html">Configure instance parameters for ApsaraDB RDS for PostgreSQL</a></li>
     * </ul>
     * 
     * @param request the request parameters of DeleteParameterTimedScheduleTask  DeleteParameterTimedScheduleTaskRequest
     * @return DeleteParameterTimedScheduleTaskResponse
     */
    CompletableFuture<DeleteParameterTimedScheduleTaskResponse> deleteParameterTimedScheduleTask(DeleteParameterTimedScheduleTaskRequest request);

    /**
     * <b>description</b> :
     * <p>&lt;props=&quot;china&quot;&gt;You can join the RDS PostgreSQL extension communication DingTalk group (103525002795) for consultation, communication, and feedback to obtain more information about extensions.</p>
     * <h3>Supported database engines</h3>
     * <p>ApsaraDB RDS for PostgreSQL</p>
     * <h3>Related documentation</h3>
     * <blockquote>
     * <p>Notice: Before you call this operation, carefully read the feature documentation to ensure that you fully understand the prerequisites and the impact of this operation.
     * <a href="https://help.aliyun.com/document_detail/2402409.html">Manage extensions</a></p>
     * </blockquote>
     * 
     * @param request the request parameters of DeletePostgresExtensions  DeletePostgresExtensionsRequest
     * @return DeletePostgresExtensionsResponse
     */
    CompletableFuture<DeletePostgresExtensionsResponse> deletePostgresExtensions(DeletePostgresExtensionsRequest request);

    /**
     * @param request the request parameters of DeleteRCClusterNodes  DeleteRCClusterNodesRequest
     * @return DeleteRCClusterNodesResponse
     */
    CompletableFuture<DeleteRCClusterNodesResponse> deleteRCClusterNodes(DeleteRCClusterNodesRequest request);

    /**
     * @param request the request parameters of DeleteRCDeploymentSet  DeleteRCDeploymentSetRequest
     * @return DeleteRCDeploymentSetResponse
     */
    CompletableFuture<DeleteRCDeploymentSetResponse> deleteRCDeploymentSet(DeleteRCDeploymentSetRequest request);

    /**
     * <b>description</b> :
     * <p>When you call this operation, note the following items:</p>
     * <ul>
     * <li>Manual snapshots of the cloud disk are retained.</li>
     * <li>The cloud disk must be in the Available state when it is released.</li>
     * <li>If the cloud disk with the specified ID does not exist, the request is ignored.</li>
     * </ul>
     * 
     * @param request the request parameters of DeleteRCDisk  DeleteRCDiskRequest
     * @return DeleteRCDiskResponse
     */
    CompletableFuture<DeleteRCDiskResponse> deleteRCDisk(DeleteRCDiskRequest request);

    /**
     * @param request the request parameters of DeleteRCInstance  DeleteRCInstanceRequest
     * @return DeleteRCInstanceResponse
     */
    CompletableFuture<DeleteRCInstanceResponse> deleteRCInstance(DeleteRCInstanceRequest request);

    /**
     * <b>description</b> :
     * <p>After the instances are released, the physical resources used by the instances are reclaimed, and all related data is lost and cannot be recovered.</p>
     * 
     * @param request the request parameters of DeleteRCInstances  DeleteRCInstancesRequest
     * @return DeleteRCInstancesResponse
     */
    CompletableFuture<DeleteRCInstancesResponse> deleteRCInstances(DeleteRCInstancesRequest request);

    /**
     * @param request the request parameters of DeleteRCNodePool  DeleteRCNodePoolRequest
     * @return DeleteRCNodePoolResponse
     */
    CompletableFuture<DeleteRCNodePoolResponse> deleteRCNodePool(DeleteRCNodePoolRequest request);

    /**
     * <b>description</b> :
     * <p>When you invoke this operation, note the following items:</p>
     * <ul>
     * <li>If the specified snapshot ID does not exist, the request is ignored.</li>
     * <li>If the snapshot has been used to create a custom image, the delete operation cannot be executed. You must delete the created custom image before you can continue to delete the snapshot.</li>
     * <li>If the snapshot has been used to create a cloud disk and the <code>Force</code> parameter is not specified or <code>Force=false</code>, the snapshot cannot be directly deleted. If you are sure you want to delete the snapshot, set <code>Force=true</code> to force delete it. After the snapshot is force deleted, the corresponding cloud disk cannot undergo initialization again.</li>
     * </ul>
     * 
     * @param request the request parameters of DeleteRCSnapshot  DeleteRCSnapshotRequest
     * @return DeleteRCSnapshotResponse
     */
    CompletableFuture<DeleteRCSnapshotResponse> deleteRCSnapshot(DeleteRCSnapshotRequest request);

    /**
     * @param request the request parameters of DeleteRCVCluster  DeleteRCVClusterRequest
     * @return DeleteRCVClusterResponse
     */
    CompletableFuture<DeleteRCVClusterResponse> deleteRCVCluster(DeleteRCVClusterRequest request);

    /**
     * <b>description</b> :
     * <h3>Supported engines</h3>
     * <ul>
     * <li>ApsaraDB RDS for PostgreSQL</li>
     * <li>ApsaraDB RDS for SQL Server</li>
     * </ul>
     * 
     * @param request the request parameters of DeleteReplicationLink  DeleteReplicationLinkRequest
     * @return DeleteReplicationLinkResponse
     */
    CompletableFuture<DeleteReplicationLinkResponse> deleteReplicationLink(DeleteReplicationLinkRequest request);

    /**
     * @param request the request parameters of DeleteSecret  DeleteSecretRequest
     * @return DeleteSecretResponse
     */
    CompletableFuture<DeleteSecretResponse> deleteSecret(DeleteSecretRequest request);

    /**
     * <b>description</b> :
     * <h3>Supported engines</h3>
     * <ul>
     * <li>ApsaraDB RDS for PostgreSQL</li>
     * </ul>
     * <h3>Precautions</h3>
     * <p>You can delete a replication slot only when its status (SlotStatus) is <strong>INACTIVE</strong>. You can call the DescribeSlots operation to query the status of the replication slot.</p>
     * 
     * @param request the request parameters of DeleteSlot  DeleteSlotRequest
     * @return DeleteSlotResponse
     */
    CompletableFuture<DeleteSlotResponse> deleteSlot(DeleteSlotRequest request);

    /**
     * <b>description</b> :
     * <h3>Supported engines</h3>
     * <ul>
     * <li>ApsaraDB RDS for MySQL</li>
     * </ul>
     * <h3>Description</h3>
     * <ul>
     * <li>A user backup is a full backup of a self-managed MySQL database. You can restore the user backup to the cloud. For more information, see <a href="https://help.aliyun.com/document_detail/251779.html">Migrate full data from a self-managed MySQL 5.7 database to the cloud</a>.</li>
     * <li>This operation only deletes the specified user backup from the ApsaraDB RDS console and does not affect the original backup file in OSS. After the deletion, you can call the ImportUserBackupFile operation to re-import the user backup.</li>
     * </ul>
     * 
     * @param request the request parameters of DeleteUserBackupFile  DeleteUserBackupFileRequest
     * @return DeleteUserBackupFileResponse
     */
    CompletableFuture<DeleteUserBackupFileResponse> deleteUserBackupFile(DeleteUserBackupFileRequest request);

    /**
     * <b>description</b> :
     * <h3>Supported engines</h3>
     * <ul>
     * <li>ApsaraDB RDS for MySQL</li>
     * </ul>
     * 
     * @param request the request parameters of DescibeImportsFromDatabase  DescibeImportsFromDatabaseRequest
     * @return DescibeImportsFromDatabaseResponse
     */
    CompletableFuture<DescibeImportsFromDatabaseResponse> descibeImportsFromDatabase(DescibeImportsFromDatabaseRequest request);

    /**
     * <b>description</b> :
     * <h3>Applicable engines</h3>
     * <ul>
     * <li>ApsaraDB RDS for SQL Server</li>
     * </ul>
     * 
     * @param request the request parameters of DescribeADInfo  DescribeADInfoRequest
     * @return DescribeADInfoResponse
     */
    CompletableFuture<DescribeADInfoResponse> describeADInfo(DescribeADInfoRequest request);

    /**
     * <b>description</b> :
     * <h2>Request description</h2>
     * <ul>
     * <li>Before you invoke this operation, make sure that you have activated the column encryption service in the DAS Security Center.</li>
     * <li>If you receive the error message ColumnEncryptionErrorCode.NOT_PURCHASED when invoking the operation, go to the Database Autonomy Service (DAS) Security Center to purchase and activate the column encryption service before use.</li>
     * </ul>
     * 
     * @param request the request parameters of DescribeAccountMaskingPrivilege  DescribeAccountMaskingPrivilegeRequest
     * @return DescribeAccountMaskingPrivilegeResponse
     */
    CompletableFuture<DescribeAccountMaskingPrivilegeResponse> describeAccountMaskingPrivilege(DescribeAccountMaskingPrivilegeRequest request);

    /**
     * <b>description</b> :
     * <h3>Supported engines</h3>
     * <ul>
     * <li>ApsaraDB RDS for MySQL</li>
     * <li>ApsaraDB RDS for PostgreSQL</li>
     * <li>ApsaraDB RDS for SQL Server</li>
     * <li>ApsaraDB RDS for MariaDB</li>
     * </ul>
     * 
     * @param request the request parameters of DescribeAccounts  DescribeAccountsRequest
     * @return DescribeAccountsResponse
     */
    CompletableFuture<DescribeAccountsResponse> describeAccounts(DescribeAccountsRequest request);

    /**
     * <b>description</b> :
     * <h3>Applicable engines</h3>
     * <ul>
     * <li>ApsaraDB RDS for MySQL</li>
     * <li>ApsaraDB RDS for PostgreSQL</li>
     * <li>ApsaraDB RDS for SQL Server</li>
     * <li>ApsaraDB RDS for MariaDB</li>
     * </ul>
     * 
     * @param request the request parameters of DescribeActionEventPolicy  DescribeActionEventPolicyRequest
     * @return DescribeActionEventPolicyResponse
     */
    CompletableFuture<DescribeActionEventPolicyResponse> describeActionEventPolicy(DescribeActionEventPolicyRequest request);

    /**
     * @param request the request parameters of DescribeActiveOperationMaintainConf  DescribeActiveOperationMaintainConfRequest
     * @return DescribeActiveOperationMaintainConfResponse
     */
    CompletableFuture<DescribeActiveOperationMaintainConfResponse> describeActiveOperationMaintainConf(DescribeActiveOperationMaintainConfRequest request);

    /**
     * <b>description</b> :
     * <h3>Supported engines</h3>
     * <ul>
     * <li>ApsaraDB RDS for MySQL</li>
     * <li>ApsaraDB RDS for PostgreSQL</li>
     * <li>ApsaraDB RDS for SQL Server</li>
     * <li>ApsaraDB RDS for MariaDB</li>
     * </ul>
     * <h3>Related documentation</h3>
     * <blockquote>
     * <p>Notice: Before you call this operation, carefully read the feature documentation to ensure that you fully understand the prerequisites and the impacts of the operation.</p>
     * </blockquote>
     * <ul>
     * <li><a href="https://help.aliyun.com/document_detail/104183.html">Scheduled events for ApsaraDB RDS for MySQL</a></li>
     * <li><a href="https://help.aliyun.com/document_detail/104452.html">Scheduled events for ApsaraDB RDS for PostgreSQL</a></li>
     * <li><a href="https://help.aliyun.com/document_detail/104451.html">Scheduled events for ApsaraDB RDS for SQL Server</a></li>
     * <li><a href="https://help.aliyun.com/document_detail/104454.html">Scheduled events for ApsaraDB RDS for MariaDB</a></li>
     * </ul>
     * 
     * @param request the request parameters of DescribeActiveOperationTasks  DescribeActiveOperationTasksRequest
     * @return DescribeActiveOperationTasksResponse
     */
    CompletableFuture<DescribeActiveOperationTasksResponse> describeActiveOperationTasks(DescribeActiveOperationTasksRequest request);

    /**
     * <b>description</b> :
     * <h3>Supported engines</h3>
     * <ul>
     * <li>ApsaraDB RDS for MySQL</li>
     * <li>ApsaraDB RDS for PostgreSQL</li>
     * <li>ApsaraDB RDS for SQL Server</li>
     * </ul>
     * 
     * @param request the request parameters of DescribeAllWhitelistTemplate  DescribeAllWhitelistTemplateRequest
     * @return DescribeAllWhitelistTemplateResponse
     */
    CompletableFuture<DescribeAllWhitelistTemplateResponse> describeAllWhitelistTemplate(DescribeAllWhitelistTemplateRequest request);

    /**
     * <b>description</b> :
     * <h3>Supported engines</h3>
     * <p>ApsaraDB RDS for MySQL</p>
     * <h3>Related documentation</h3>
     * <p>&lt;props=&quot;china&quot;&gt;<a href="https://help.aliyun.com/document_detail/155180.html">Create and view MySQL analytical instances</a></p>
     * 
     * @param request the request parameters of DescribeAnalyticdbByPrimaryDBInstance  DescribeAnalyticdbByPrimaryDBInstanceRequest
     * @return DescribeAnalyticdbByPrimaryDBInstanceResponse
     */
    CompletableFuture<DescribeAnalyticdbByPrimaryDBInstanceResponse> describeAnalyticdbByPrimaryDBInstance(DescribeAnalyticdbByPrimaryDBInstanceRequest request);

    /**
     * <b>description</b> :
     * <p>The watermark indicates the range of data that has been discovered or committed, and does not guarantee end-to-end zero data loss from the source to the data lake. If CompleteThrough does not cover the end time of the request, an empty query result does not mean that no SQL statements exist in the entire time window. Time is interpreted in the ISO 8601 format with a time zone.</p>
     * <h3>Request example</h3>
     * <p>The following is a redacted request structure, not an actual API response. Replace the instance ID, template ID, and time window.</p>
     * <pre><code class="language-json">{
     *   &quot;Action&quot;: &quot;DescribeAuditDataFreshness&quot;,
     *   &quot;RegionId&quot;: &quot;cn-beijing&quot;,
     *   &quot;DBInstanceId&quot;: &quot;rm-example&quot;
     * }
     * </code></pre>
     * 
     * @param request the request parameters of DescribeAuditDataFreshness  DescribeAuditDataFreshnessRequest
     * @return DescribeAuditDataFreshnessResponse
     */
    CompletableFuture<DescribeAuditDataFreshnessResponse> describeAuditDataFreshness(DescribeAuditDataFreshnessRequest request);

    /**
     * <b>description</b> :
     * <p>Query the ExportId returned by the create operation for the same instance. Continue limited polling when the status is PENDING or RUNNING. Use the short-lived DownloadUrl only when the status is SUCCESS. Read the fault or initiate an appropriate request if the status is FAILED or EXPIRED. Refresh the URL before downloading, and do not persist or log it. FileSize indicates the number of bytes of the downloaded artifact, not the audit scan volume or billing storage volume.</p>
     * <h3>Request example</h3>
     * <p>The following is a desensitized request structure, not an actual invoke receipt. Replace the instance ID, template ID, and time window.</p>
     * <pre><code class="language-json">{
     *   &quot;Action&quot;: &quot;DescribeAuditLogExport&quot;,
     *   &quot;RegionId&quot;: &quot;cn-beijing&quot;,
     *   &quot;DBInstanceId&quot;: &quot;rm-example&quot;,
     *   &quot;ExportId&quot;: &quot;example&quot;
     * }
     * </code></pre>
     * 
     * @param request the request parameters of DescribeAuditLogExport  DescribeAuditLogExportRequest
     * @return DescribeAuditLogExportResponse
     */
    CompletableFuture<DescribeAuditLogExportResponse> describeAuditLogExport(DescribeAuditLogExportRequest request);

    /**
     * <b>description</b> :
     * <p>Reads the current schema for the same instance and identity before constructing a query. A readable field is not necessarily filterable, sortable, groupable, or aggregatable. Refer to the capabilities of each column and the Max* limits. Re-read the schema when the version changes instead of fixing an old schemaVersion. NodeId applies only to QueryAuditLogs and AggregateAuditLogs. It attributes data based on the current node topology and does not trace historical ownership.</p>
     * <h3>Request example</h3>
     * <p>The following is a desensitized request structure, not an actual call receipt. Replace the instance ID, template ID, and time window.</p>
     * <pre><code class="language-json">{
     *   &quot;Action&quot;: &quot;DescribeAuditLogSchema&quot;,
     *   &quot;RegionId&quot;: &quot;cn-beijing&quot;,
     *   &quot;DBInstanceId&quot;: &quot;rm-example&quot;
     * }
     * </code></pre>
     * 
     * @param request the request parameters of DescribeAuditLogSchema  DescribeAuditLogSchemaRequest
     * @return DescribeAuditLogSchemaResponse
     */
    CompletableFuture<DescribeAuditLogSchemaResponse> describeAuditLogSchema(DescribeAuditLogSchemaRequest request);

    /**
     * <b>description</b> :
     * <p>Use the RDS endpoint in the region where the instance resides. The instance region affects the quote, and the site to which the calling account belongs determines the pricing center and currency. The China site returns Chinese Yuan (CNY), and the international site returns US Dollars (USD). Use the currency and unit price returned by the API operation. Do not determine the currency based on the browser language or manually convert quotes across different sites.
     * If AssumedStorageGB is specified, the estimation is calculated based on the specified capacity. If omitted, the estimation is calculated based on the billable storage volume from the latest sample. EstimateHours defaults to 24 hours. Estimated cost = Storage volume (GB) × List price per GB per hour × Number of hours, where 1 GB equals 2^30 bytes. For example, if the storage volume remains at 1.5 GB and the list price is 0.00025 CNY/GB/hour, the estimated cost for 720 hours is 0.27 CNY. The estimation does not place an order or activate the service. The actual cost is subject to the bill.
     * If PriceStatus is UNAVAILABLE, the unit price is temporarily unavailable. Do not display it as zero or switch the pricing center. The retrieved usage data remains valid. If UsageStatus is PENDING, it indicates that the usage is pending collection. In this case, if no capacity is specified, EstimateSource is NONE, and the API operation does not return an estimated amount. Pending collection does not mean the usage is zero. This API operation already returns usage information, so there is no need to call DescribeAuditStorageUsage again in the same display scenario.
     * The API operation verifies instance ownership based on the identity of the caller. You do not need to pass callerUid or callerBid.</p>
     * 
     * @param request the request parameters of DescribeAuditStoragePrice  DescribeAuditStoragePriceRequest
     * @return DescribeAuditStoragePriceResponse
     */
    CompletableFuture<DescribeAuditStoragePriceResponse> describeAuditStoragePrice(DescribeAuditStoragePriceRequest request);

    /**
     * <b>description</b> :
     * <p>The valid region is determined by the host of the region-specific endpoint of ApsaraDB RDS. The RegionId parameter with the same name in the query cannot override the host. The SDK must select the endpoint that corresponds to the region of the instance. This operation reads the most recent fully sealed sample and does not trigger a new scan. When the status is PENDING, the capacity and time are unknown and must not be displayed as 0. When the status is STALE, the old values are retained and marked as delayed. StorageBytes and BillableStorageBytes are measured in bytes, and time fields are measured in UNIX seconds. When Billable is false, the billable usage can be a true 0. The usage is not the bill amount.</p>
     * <h3>Request example</h3>
     * <p>The following is a desensitized request structure, not an actual call receipt. Replace the instance ID, template ID, and time window.</p>
     * <pre><code class="language-json">{
     *   &quot;Action&quot;: &quot;DescribeAuditStorageUsage&quot;,
     *   &quot;DBInstanceId&quot;: &quot;rm-example&quot;
     * }
     * </code></pre>
     * 
     * @param request the request parameters of DescribeAuditStorageUsage  DescribeAuditStorageUsageRequest
     * @return DescribeAuditStorageUsageResponse
     */
    CompletableFuture<DescribeAuditStorageUsageResponse> describeAuditStorageUsage(DescribeAuditStorageUsageRequest request);

    /**
     * <b>description</b> :
     * <h3>Applicable engines</h3>
     * <ul>
     * <li>ApsaraDB RDS for MySQL</li>
     * <li>ApsaraDB RDS for PostgreSQL</li>
     * <li>ApsaraDB RDS for SQL Server</li>
     * <li>ApsaraDB RDS for MariaDB</li>
     * </ul>
     * 
     * @param request the request parameters of DescribeAvailableClasses  DescribeAvailableClassesRequest
     * @return DescribeAvailableClassesResponse
     */
    CompletableFuture<DescribeAvailableClassesResponse> describeAvailableClasses(DescribeAvailableClassesRequest request);

    /**
     * <b>description</b> :
     * <h3>Supported engines</h3>
     * <ul>
     * <li>RDS MySQL</li>
     * <li>RDS PostgreSQL</li>
     * <li>RDS SQL Server</li>
     * </ul>
     * <h3>Related documentation</h3>
     * <blockquote>
     * <p>Notice: Before you call this operation, read the documentation to fully understand the prerequisites and impacts.</p>
     * </blockquote>
     * <ul>
     * <li><a href="https://help.aliyun.com/document_detail/120824.html">Cross-region backup for RDS MySQL</a></li>
     * <li><a href="https://help.aliyun.com/document_detail/206671.html">Cross-region backup for RDS PostgreSQL</a></li>
     * <li><a href="https://help.aliyun.com/document_detail/187923.html">Cross-region backup for RDS SQL Server</a></li>
     * </ul>
     * 
     * @param request the request parameters of DescribeAvailableCrossRegion  DescribeAvailableCrossRegionRequest
     * @return DescribeAvailableCrossRegionResponse
     */
    CompletableFuture<DescribeAvailableCrossRegionResponse> describeAvailableCrossRegion(DescribeAvailableCrossRegionRequest request);

    /**
     * <b>description</b> :
     * <h3>Supported engines</h3>
     * <ul>
     * <li>ApsaraDB RDS for PostgreSQL</li>
     * </ul>
     * <h3>Related feature documentation</h3>
     * <blockquote>
     * <p>Notice: Before you call this operation, read the feature documentation carefully to fully understand the prerequisites and the impact of the operation.</notice>
     * <a href="https://help.aliyun.com/document_detail/299200.html">View enhanced monitoring</a>.</p>
     * </blockquote>
     * 
     * @param request the request parameters of DescribeAvailableMetrics  DescribeAvailableMetricsRequest
     * @return DescribeAvailableMetricsResponse
     */
    CompletableFuture<DescribeAvailableMetricsResponse> describeAvailableMetrics(DescribeAvailableMetricsRequest request);

    /**
     * <b>description</b> :
     * <blockquote>
     * <p>To view the restorable time range of a regular backup file, see DescribeBackups.</p>
     * </blockquote>
     * <h3>Supported database engines</h3>
     * <p>ApsaraDB RDS for MySQL (instances with Premium Local SSDs)</p>
     * <h3>Related documentation</h3>
     * <blockquote>
     * <p>Notice: Before you call this operation, read the documentation carefully to fully understand the prerequisites and the impact of this operation.
     * <a href="https://help.aliyun.com/document_detail/120824.html">Cross-region backup for ApsaraDB RDS for MySQL</a></p>
     * </blockquote>
     * 
     * @param request the request parameters of DescribeAvailableRecoveryTime  DescribeAvailableRecoveryTimeRequest
     * @return DescribeAvailableRecoveryTimeResponse
     */
    CompletableFuture<DescribeAvailableRecoveryTimeResponse> describeAvailableRecoveryTime(DescribeAvailableRecoveryTimeRequest request);

    /**
     * <b>description</b> :
     * <h3>Supported engines</h3>
     * <ul>
     * <li>ApsaraDB RDS for MySQL</li>
     * <li>ApsaraDB RDS for PostgreSQL<blockquote>
     * <p>This operation is only used to query available zone resources and is not used for the sales of ApsaraDB RDS for PostgreSQL in the console. The purchase page may have slightly different parameter values based on actual sales strategies. When making a purchase, refer to the <a href="https://rdsbuy.console.aliyun.com/create/rds/PostgreSQL">purchase page</a>.</p>
     * </blockquote>
     * </li>
     * <li>ApsaraDB RDS for SQL Server</li>
     * <li>ApsaraDB RDS for MariaDB</li>
     * </ul>
     * 
     * @param request the request parameters of DescribeAvailableZones  DescribeAvailableZonesRequest
     * @return DescribeAvailableZonesResponse
     */
    CompletableFuture<DescribeAvailableZonesResponse> describeAvailableZones(DescribeAvailableZonesRequest request);

    /**
     * @param request the request parameters of DescribeBackupDatabase  DescribeBackupDatabaseRequest
     * @return DescribeBackupDatabaseResponse
     */
    CompletableFuture<DescribeBackupDatabaseResponse> describeBackupDatabase(DescribeBackupDatabaseRequest request);

    /**
     * <b>description</b> :
     * <h3>Supported engines</h3>
     * <ul>
     * <li>ApsaraDB RDS for MySQL</li>
     * <li>ApsaraDB RDS for PostgreSQL</li>
     * <li>ApsaraDB RDS for SQL Server</li>
     * <li>ApsaraDB RDS for MariaDB</li>
     * </ul>
     * 
     * @param request the request parameters of DescribeBackupPolicy  DescribeBackupPolicyRequest
     * @return DescribeBackupPolicyResponse
     */
    CompletableFuture<DescribeBackupPolicyResponse> describeBackupPolicy(DescribeBackupPolicyRequest request);

    /**
     * <b>description</b> :
     * <h3>Supported database engines</h3>
     * <ul>
     * <li>ApsaraDB RDS for MySQL</li>
     * <li>ApsaraDB RDS for PostgreSQL</li>
     * <li>ApsaraDB RDS for SQL Server</li>
     * <li>ApsaraDB RDS for MariaDB</li>
     * </ul>
     * 
     * @param request the request parameters of DescribeBackupTasks  DescribeBackupTasksRequest
     * @return DescribeBackupTasksResponse
     */
    CompletableFuture<DescribeBackupTasksResponse> describeBackupTasks(DescribeBackupTasksRequest request);

    /**
     * <b>description</b> :
     * <h3>Supported engines</h3>
     * <ul>
     * <li>ApsaraDB RDS for MySQL</li>
     * <li>ApsaraDB RDS for PostgreSQL</li>
     * <li>ApsaraDB RDS for SQL Server</li>
     * <li>ApsaraDB RDS for MariaDB</li>
     * </ul>
     * 
     * @param request the request parameters of DescribeBackups  DescribeBackupsRequest
     * @return DescribeBackupsResponse
     */
    CompletableFuture<DescribeBackupsResponse> describeBackups(DescribeBackupsRequest request);

    /**
     * <b>description</b> :
     * <h3>Supported DPI engine</h3>
     * <ul>
     * <li>ApsaraDB RDS for MySQL</li>
     * <li>ApsaraDB RDS for PostgreSQL</li>
     * <li>ApsaraDB RDS for MariaDB</li>
     * </ul>
     * <h3>Precautions</h3>
     * <ul>
     * <li>If <strong>DownloadLink</strong> is NULL, ApsaraDB RDS does not provide a download URL.</li>
     * <li>If <strong>DownloadLink</strong> is not NULL, you can download the backup file by using the URL. The URL has expiration time Settings of <strong>LinkExpiredTime</strong>. Download the file before it expires.</li>
     * <li>When downloading backup files through Resource Access Management (RAM) users, authorization is required for the Resource Access Management (RAM) users. For details, see <a href="https://help.aliyun.com/document_detail/100043.html">Grant the permissions to download backup files to a read-only RAM user</a>.</li>
     * <li>The returned log list includes any log record whose end time is later than the query start time and whose start time is earlier than the query end time.</li>
     * </ul>
     * 
     * @param request the request parameters of DescribeBinlogFiles  DescribeBinlogFilesRequest
     * @return DescribeBinlogFilesResponse
     */
    CompletableFuture<DescribeBinlogFilesResponse> describeBinlogFiles(DescribeBinlogFilesRequest request);

    /**
     * <b>description</b> :
     * <h3>Supported engines</h3>
     * <ul>
     * <li>ApsaraDB RDS for MySQL</li>
     * <li>ApsaraDB RDS for PostgreSQL</li>
     * <li>ApsaraDB RDS for SQL Server</li>
     * <li>ApsaraDB RDS for MariaDB</li>
     * </ul>
     * 
     * @param request the request parameters of DescribeCharacterSetName  DescribeCharacterSetNameRequest
     * @return DescribeCharacterSetNameResponse
     */
    CompletableFuture<DescribeCharacterSetNameResponse> describeCharacterSetName(DescribeCharacterSetNameRequest request);

    /**
     * <b>description</b> :
     * <h3>Applicable engines</h3>
     * <ul>
     * <li>ApsaraDB RDS for MySQL</li>
     * <li>ApsaraDB RDS for PostgreSQL</li>
     * <li>ApsaraDB RDS for SQL Server</li>
     * <li>ApsaraDB RDS for MariaDB</li>
     * </ul>
     * 
     * @param request the request parameters of DescribeClassDetails  DescribeClassDetailsRequest
     * @return DescribeClassDetailsResponse
     */
    CompletableFuture<DescribeClassDetailsResponse> describeClassDetails(DescribeClassDetailsRequest request);

    /**
     * <b>description</b> :
     * <h3>Supported engines</h3>
     * <ul>
     * <li>RDS PostgreSQL</li>
     * </ul>
     * 
     * @param request the request parameters of DescribeCloudMigrationPrecheckResult  DescribeCloudMigrationPrecheckResultRequest
     * @return DescribeCloudMigrationPrecheckResultResponse
     */
    CompletableFuture<DescribeCloudMigrationPrecheckResultResponse> describeCloudMigrationPrecheckResult(DescribeCloudMigrationPrecheckResultRequest request);

    /**
     * <b>description</b> :
     * <h3>Supported engines</h3>
     * <ul>
     * <li>ApsaraDB RDS for PostgreSQL</li>
     * </ul>
     * 
     * @param request the request parameters of DescribeCloudMigrationResult  DescribeCloudMigrationResultRequest
     * @return DescribeCloudMigrationResultResponse
     */
    CompletableFuture<DescribeCloudMigrationResultResponse> describeCloudMigrationResult(DescribeCloudMigrationResultRequest request);

    /**
     * <b>description</b> :
     * <h3>Supported engines</h3>
     * <p>ApsaraDB RDS for SQL Server.</p>
     * 
     * @param request the request parameters of DescribeCollationTimeZones  DescribeCollationTimeZonesRequest
     * @return DescribeCollationTimeZonesResponse
     */
    CompletableFuture<DescribeCollationTimeZonesResponse> describeCollationTimeZones(DescribeCollationTimeZonesRequest request);

    /**
     * <b>description</b> :
     * <h3>Supported engines</h3>
     * <p>ApsaraDB RDS for PostgreSQL</p>
     * <h3>Related feature documentation</h3>
     * <p><a href="https://help.aliyun.com/document_detail/2928780.html">Committed Serverless</a></p>
     * 
     * @param request the request parameters of DescribeComputeBurstConfig  DescribeComputeBurstConfigRequest
     * @return DescribeComputeBurstConfigResponse
     */
    CompletableFuture<DescribeComputeBurstConfigResponse> describeComputeBurstConfig(DescribeComputeBurstConfigRequest request);

    /**
     * <b>description</b> :
     * <h3>Supported engines</h3>
     * <ul>
     * <li>ApsaraDB RDS for MySQL</li>
     * <li>ApsaraDB RDS for PostgreSQL</li>
     * <li>ApsaraDB RDS for SQL Server</li>
     * </ul>
     * <h3>Related documentation</h3>
     * <blockquote>
     * <p>Notice: Before you call this operation, carefully read the feature documentation to ensure that you fully understand the prerequisites and impacts of this operation.</p>
     * </blockquote>
     * <ul>
     * <li><a href="https://help.aliyun.com/document_detail/120824.html">Cross-region backups for ApsaraDB RDS for MySQL</a></li>
     * <li><a href="https://help.aliyun.com/document_detail/206671.html">Cross-region backups for ApsaraDB RDS for PostgreSQL</a></li>
     * <li><a href="https://help.aliyun.com/document_detail/187923.html">Cross-region backups for ApsaraDB RDS for SQL Server</a></li>
     * </ul>
     * 
     * @param request the request parameters of DescribeCrossBackupMetaList  DescribeCrossBackupMetaListRequest
     * @return DescribeCrossBackupMetaListResponse
     */
    CompletableFuture<DescribeCrossBackupMetaListResponse> describeCrossBackupMetaList(DescribeCrossBackupMetaListRequest request);

    /**
     * <b>description</b> :
     * <h3>Supported engines</h3>
     * <ul>
     * <li>ApsaraDB RDS for MySQL</li>
     * <li>ApsaraDB RDS for PostgreSQL</li>
     * <li>ApsaraDB RDS for SQL Server</li>
     * </ul>
     * <h3>Related documentation</h3>
     * <blockquote>
     * <p>Notice: Before you call this operation, read the documentation to fully understand the prerequisites and impacts.</p>
     * </blockquote>
     * <ul>
     * <li><a href="https://help.aliyun.com/document_detail/120824.html">Cross-region backup for ApsaraDB RDS for MySQL</a></li>
     * <li><a href="https://help.aliyun.com/document_detail/206671.html">Cross-region backup for ApsaraDB RDS for PostgreSQL</a></li>
     * <li><a href="https://help.aliyun.com/document_detail/187923.html">Cross-region backup for ApsaraDB RDS for SQL Server</a></li>
     * </ul>
     * 
     * @param request the request parameters of DescribeCrossRegionBackupDBInstance  DescribeCrossRegionBackupDBInstanceRequest
     * @return DescribeCrossRegionBackupDBInstanceResponse
     */
    CompletableFuture<DescribeCrossRegionBackupDBInstanceResponse> describeCrossRegionBackupDBInstance(DescribeCrossRegionBackupDBInstanceRequest request);

    /**
     * <b>description</b> :
     * <h3>Supported engines</h3>
     * <ul>
     * <li>ApsaraDB RDS for MySQL (The <a href="https://help.aliyun.com/document_detail/69795.html">storage type</a> must be <strong>premium local SSDs</strong>. Cloud disks are not supported.)</li>
     * <li>ApsaraDB RDS for PostgreSQL</li>
     * <li>ApsaraDB RDS for SQL Server</li>
     * </ul>
     * <h3>Related feature documentation</h3>
     * <blockquote>
     * <p>Notice: Before you call this operation, read the feature documentation to fully understand the prerequisites and impacts.</p>
     * </blockquote>
     * <ul>
     * <li><a href="https://help.aliyun.com/document_detail/120824.html">Cross-region backup for ApsaraDB RDS for MySQL</a></li>
     * <li><a href="https://help.aliyun.com/document_detail/187923.html">Cross-region backup for ApsaraDB RDS for SQL Server</a></li>
     * <li><a href="https://help.aliyun.com/document_detail/206671.html">Cross-region backup for ApsaraDB RDS for PostgreSQL</a><blockquote>
     * <p>To query cross-region log backup files, see DescribeCrossRegionLogBackupFiles.</p>
     * </blockquote>
     * </li>
     * </ul>
     * 
     * @param request the request parameters of DescribeCrossRegionBackups  DescribeCrossRegionBackupsRequest
     * @return DescribeCrossRegionBackupsResponse
     */
    CompletableFuture<DescribeCrossRegionBackupsResponse> describeCrossRegionBackups(DescribeCrossRegionBackupsRequest request);

    /**
     * <b>description</b> :
     * <h3>Supported engines</h3>
     * <ul>
     * <li>ApsaraDB RDS for MySQL (the <a href="https://help.aliyun.com/document_detail/69795.html">storage type</a> must be <strong>Premium Local SSDs</strong>. Cloud disks are not supported.)</li>
     * <li>ApsaraDB RDS for PostgreSQL</li>
     * <li>ApsaraDB RDS for SQL Server</li>
     * </ul>
     * <h3>Related documentation</h3>
     * <blockquote>
     * <p>Notice: Before you call this operation, carefully read the feature documentation to ensure that you fully understand the prerequisites and the impacts of the operation.</p>
     * </blockquote>
     * <ul>
     * <li><a href="https://help.aliyun.com/document_detail/120824.html">Cross-region backup for ApsaraDB RDS for MySQL</a></li>
     * <li><a href="https://help.aliyun.com/document_detail/187923.html">Cross-region backup for ApsaraDB RDS for SQL Server</a></li>
     * <li><a href="https://help.aliyun.com/document_detail/206671.html">Cross-region backup for ApsaraDB RDS for PostgreSQL</a><blockquote>
     * <p>To query cross-region data backup files, see DescribeCrossRegionBackups.</p>
     * </blockquote>
     * </li>
     * </ul>
     * 
     * @param request the request parameters of DescribeCrossRegionLogBackupFiles  DescribeCrossRegionLogBackupFilesRequest
     * @return DescribeCrossRegionLogBackupFilesResponse
     */
    CompletableFuture<DescribeCrossRegionLogBackupFilesResponse> describeCrossRegionLogBackupFiles(DescribeCrossRegionLogBackupFilesRequest request);

    /**
     * @param request the request parameters of DescribeCurrentModifyOrder  DescribeCurrentModifyOrderRequest
     * @return DescribeCurrentModifyOrderResponse
     */
    CompletableFuture<DescribeCurrentModifyOrderResponse> describeCurrentModifyOrder(DescribeCurrentModifyOrderRequest request);

    /**
     * @param request the request parameters of DescribeCustinsResourceInfo  DescribeCustinsResourceInfoRequest
     * @return DescribeCustinsResourceInfoResponse
     */
    CompletableFuture<DescribeCustinsResourceInfoResponse> describeCustinsResourceInfo(DescribeCustinsResourceInfoRequest request);

    /**
     * <b>description</b> :
     * <h3>Supported engines</h3>
     * <ul>
     * <li>ApsaraDB RDS for MySQL</li>
     * <li>ApsaraDB RDS for PostgreSQL</li>
     * <li>ApsaraDB RDS for SQL Server</li>
     * <li>ApsaraDB RDS for MariaDB</li>
     * </ul>
     * 
     * @param request the request parameters of DescribeDBInstanceAttribute  DescribeDBInstanceAttributeRequest
     * @return DescribeDBInstanceAttributeResponse
     */
    CompletableFuture<DescribeDBInstanceAttributeResponse> describeDBInstanceAttribute(DescribeDBInstanceAttributeRequest request);

    /**
     * <b>description</b> :
     * <h3>Supported engines</h3>
     * <ul>
     * <li>RDS MySQL</li>
     * <li>RDS PostgreSQL</li>
     * <li>RDS SQL Server</li>
     * <li>RDS MariaDB</li>
     * </ul>
     * 
     * @param request the request parameters of DescribeDBInstanceByTags  DescribeDBInstanceByTagsRequest
     * @return DescribeDBInstanceByTagsResponse
     */
    CompletableFuture<DescribeDBInstanceByTagsResponse> describeDBInstanceByTags(DescribeDBInstanceByTagsRequest request);

    /**
     * <b>description</b> :
     * <h2>Request description</h2>
     * <ul>
     * <li>Before you invoke this operation, make sure that column encryption is enabled in the DAS Security Center.</li>
     * <li>If you receive the <code>ColumnEncryptionErrorCode.NOT_PURCHASED</code> error message when you invoke this operation, go to the Database Autonomy Service (DAS) Security Center to purchase and enable column encryption.</li>
     * </ul>
     * 
     * @param request the request parameters of DescribeDBInstanceCLS  DescribeDBInstanceCLSRequest
     * @return DescribeDBInstanceCLSResponse
     */
    CompletableFuture<DescribeDBInstanceCLSResponse> describeDBInstanceCLS(DescribeDBInstanceCLSRequest request);

    /**
     * @param request the request parameters of DescribeDBInstanceConnectivity  DescribeDBInstanceConnectivityRequest
     * @return DescribeDBInstanceConnectivityResponse
     */
    CompletableFuture<DescribeDBInstanceConnectivityResponse> describeDBInstanceConnectivity(DescribeDBInstanceConnectivityRequest request);

    /**
     * <b>description</b> :
     * <h3>Supported engine</h3>
     * <p>ApsaraDB RDS for SQL Server.</p>
     * 
     * @param request the request parameters of DescribeDBInstanceDetail  DescribeDBInstanceDetailRequest
     * @return DescribeDBInstanceDetailResponse
     */
    CompletableFuture<DescribeDBInstanceDetailResponse> describeDBInstanceDetail(DescribeDBInstanceDetailRequest request);

    /**
     * <b>description</b> :
     * <h3>Supported engines</h3>
     * <ul>
     * <li>ApsaraDB RDS for MySQL</li>
     * <li>ApsaraDB RDS for PostgreSQL</li>
     * <li>ApsaraDB RDS for SQL Server</li>
     * </ul>
     * 
     * @param request the request parameters of DescribeDBInstanceEncryptionKey  DescribeDBInstanceEncryptionKeyRequest
     * @return DescribeDBInstanceEncryptionKeyResponse
     */
    CompletableFuture<DescribeDBInstanceEncryptionKeyResponse> describeDBInstanceEncryptionKey(DescribeDBInstanceEncryptionKeyRequest request);

    /**
     * <b>description</b> :
     * <h3>Supported engines</h3>
     * <p>&lt;props=&quot;china&quot;&gt;</p>
     * <ul>
     * <li>ApsaraDB RDS for MySQL</li>
     * <li>ApsaraDB RDS for PostgreSQL
     * &lt;props=&quot;intl&quot;&gt;ApsaraDB RDS for MySQL</li>
     * </ul>
     * 
     * @param request the request parameters of DescribeDBInstanceEndpoints  DescribeDBInstanceEndpointsRequest
     * @return DescribeDBInstanceEndpointsResponse
     */
    CompletableFuture<DescribeDBInstanceEndpointsResponse> describeDBInstanceEndpoints(DescribeDBInstanceEndpointsRequest request);

    /**
     * <b>description</b> :
     * <h3>Supported engines</h3>
     * <ul>
     * <li>ApsaraDB RDS for MySQL</li>
     * <li>ApsaraDB RDS for PostgreSQL</li>
     * <li>ApsaraDB RDS for SQL Server</li>
     * </ul>
     * <h3>Related documentation</h3>
     * <blockquote>
     * <p>Notice: Before you call this operation, read the documentation carefully to fully understand the prerequisites and impacts.</p>
     * </blockquote>
     * <ul>
     * <li><a href="https://help.aliyun.com/document_detail/96055.html">Query the data replication mode of an ApsaraDB RDS for MySQL instance</a></li>
     * <li><a href="https://help.aliyun.com/document_detail/151265.html">Query the data replication mode of an ApsaraDB RDS for PostgreSQL instance</a></li>
     * <li><a href="https://help.aliyun.com/document_detail/415433.html">Query the data replication mode of an ApsaraDB RDS for SQL Server instance</a></li>
     * </ul>
     * 
     * @param request the request parameters of DescribeDBInstanceHAConfig  DescribeDBInstanceHAConfigRequest
     * @return DescribeDBInstanceHAConfigResponse
     */
    CompletableFuture<DescribeDBInstanceHAConfigResponse> describeDBInstanceHAConfig(DescribeDBInstanceHAConfigRequest request);

    /**
     * <b>description</b> :
     * <h3>Supported engines</h3>
     * <ul>
     * <li>ApsaraDB RDS for MySQL</li>
     * <li>ApsaraDB RDS for PostgreSQL</li>
     * <li>ApsaraDB RDS for SQL Server</li>
     * <li>ApsaraDB RDS for MariaDB</li>
     * </ul>
     * 
     * @param request the request parameters of DescribeDBInstanceIPArrayList  DescribeDBInstanceIPArrayListRequest
     * @return DescribeDBInstanceIPArrayListResponse
     */
    CompletableFuture<DescribeDBInstanceIPArrayListResponse> describeDBInstanceIPArrayList(DescribeDBInstanceIPArrayListRequest request);

    /**
     * <b>description</b> :
     * <h3>Supported engines</h3>
     * <p>ApsaraDB RDS for SQL Server</p>
     * <h3>Before you begin</h3>
     * <ul>
     * <li>Instance edition: Basic Edition, High-availability Edition (2012 and later), or Cluster Edition.</li>
     * <li>Instance type: General-purpose or dedicated (shared instances are not supported).</li>
     * <li>Instance creation time: Basic Edition instances must be created on or after September 2, 2022. You can view the instance creation time in the Running Status section of the Basic Information page.</li>
     * </ul>
     * <h3>Related documentation</h3>
     * <blockquote>
     * <p>Notice: Before you call this operation, carefully read the feature documentation to ensure that you fully understand the prerequisites and the impacts of the operation.</notice></p>
     * </blockquote>
     * <ul>
     * <li><a href="https://help.aliyun.com/document_detail/124321.html">Configure a distributed transaction whitelist</a></li>
     * <li><a href="https://help.aliyun.com/document_detail/124188.html">Migrate Kingdee K/3 WISE to Alibaba Cloud: Best practices for distributed transactions between ECS and ApsaraDB RDS for SQL Server</a></li>
     * </ul>
     * 
     * @param request the request parameters of DescribeDBInstanceIpHostname  DescribeDBInstanceIpHostnameRequest
     * @return DescribeDBInstanceIpHostnameResponse
     */
    CompletableFuture<DescribeDBInstanceIpHostnameResponse> describeDBInstanceIpHostname(DescribeDBInstanceIpHostnameRequest request);

    /**
     * <b>description</b> :
     * <h3>Supported engines</h3>
     * <ul>
     * <li>ApsaraDB RDS for PostgreSQL</li>
     * </ul>
     * <h3>Related documentation</h3>
     * <blockquote>
     * <p>Notice: Before you call this operation, read the feature documentation to fully understand the prerequisites and impacts.
     * <a href="https://help.aliyun.com/document_detail/299200.html">Enhanced monitoring</a>.</p>
     * </blockquote>
     * 
     * @param request the request parameters of DescribeDBInstanceMetrics  DescribeDBInstanceMetricsRequest
     * @return DescribeDBInstanceMetricsResponse
     */
    CompletableFuture<DescribeDBInstanceMetricsResponse> describeDBInstanceMetrics(DescribeDBInstanceMetricsRequest request);

    /**
     * <b>description</b> :
     * <h3>Supported engines</h3>
     * <ul>
     * <li>RDS MySQL</li>
     * <li>RDS SQL Server</li>
     * <li>RDS MariaDB</li>
     * </ul>
     * 
     * @param request the request parameters of DescribeDBInstanceMonitor  DescribeDBInstanceMonitorRequest
     * @return DescribeDBInstanceMonitorResponse
     */
    CompletableFuture<DescribeDBInstanceMonitorResponse> describeDBInstanceMonitor(DescribeDBInstanceMonitorRequest request);

    /**
     * <b>description</b> :
     * <h3>Supported engines</h3>
     * <ul>
     * <li>ApsaraDB RDS for MySQL</li>
     * <li>ApsaraDB RDS for PostgreSQL</li>
     * <li>ApsaraDB RDS for SQL Server</li>
     * <li>ApsaraDB RDS for MariaDB</li>
     * </ul>
     * 
     * @param request the request parameters of DescribeDBInstanceNetInfo  DescribeDBInstanceNetInfoRequest
     * @return DescribeDBInstanceNetInfoResponse
     */
    CompletableFuture<DescribeDBInstanceNetInfoResponse> describeDBInstanceNetInfo(DescribeDBInstanceNetInfoRequest request);

    /**
     * <b>description</b> :
     * <h3>Applicable engines</h3>
     * <ul>
     * <li>ApsaraDB RDS for MySQL</li>
     * <li>ApsaraDB RDS for PostgreSQL</li>
     * <li>ApsaraDB RDS for SQL Server</li>
     * <li>ApsaraDB RDS for MariaDB</li>
     * </ul>
     * 
     * @param request the request parameters of DescribeDBInstanceNetInfoForChannel  DescribeDBInstanceNetInfoForChannelRequest
     * @return DescribeDBInstanceNetInfoForChannelResponse
     */
    CompletableFuture<DescribeDBInstanceNetInfoForChannelResponse> describeDBInstanceNetInfoForChannel(DescribeDBInstanceNetInfoForChannelRequest request);

    /**
     * <b>description</b> :
     * <h3>Applicable engines</h3>
     * <ul>
     * <li>ApsaraDB RDS for MySQL</li>
     * <li>ApsaraDB RDS for PostgreSQL</li>
     * <li>ApsaraDB RDS for SQL Server</li>
     * <li>ApsaraDB RDS for MariaDB</li>
     * </ul>
     * 
     * @param request the request parameters of DescribeDBInstancePerformance  DescribeDBInstancePerformanceRequest
     * @return DescribeDBInstancePerformanceResponse
     */
    CompletableFuture<DescribeDBInstancePerformanceResponse> describeDBInstancePerformance(DescribeDBInstancePerformanceRequest request);

    /**
     * @deprecated OpenAPI DescribeDBInstancePromoteActivity is deprecated  * @description This operation is deprecated: **the operation can still be called normally, but Alibaba Cloud no longer maintains it**.
     * 
     * @param request the request parameters of DescribeDBInstancePromoteActivity  DescribeDBInstancePromoteActivityRequest
     * @return DescribeDBInstancePromoteActivityResponse
     */
    @Deprecated
    CompletableFuture<DescribeDBInstancePromoteActivityResponse> describeDBInstancePromoteActivity(DescribeDBInstancePromoteActivityRequest request);

    /**
     * <b>description</b> :
     * <h3>Applicable engine</h3>
     * <p>RDS MySQL</p>
     * <h3>Description</h3>
     * <p>This operation queries the MySQL shared database proxy. To query the dedicated dedicated proxy of an ApsaraDB RDS for MySQL instance, see <a href="https://help.aliyun.com/document_detail/610506.html">DescribeDBProxy</a>.</p>
     * <h3>Before you begin</h3>
     * <p>Before you call this operation, make sure that the ApsaraDB RDS for MySQL instance uses a <strong>shared database proxy</strong>. Otherwise, the operation fails.</p>
     * 
     * @param request the request parameters of DescribeDBInstanceProxyConfiguration  DescribeDBInstanceProxyConfigurationRequest
     * @return DescribeDBInstanceProxyConfigurationResponse
     */
    CompletableFuture<DescribeDBInstanceProxyConfigurationResponse> describeDBInstanceProxyConfiguration(DescribeDBInstanceProxyConfigurationRequest request);

    /**
     * <b>description</b> :
     * <h3>Applicable engine</h3>
     * <p>ApsaraDB RDS for MySQL</p>
     * <h3>Related feature documentation</h3>
     * <blockquote>
     * <p>Notice: Before you call this operation, read the feature documentation to fully understand the prerequisites and impacts.</notice>
     * <a href="https://help.aliyun.com/document_detail/2856487.html">Native replication instances in ApsaraDB RDS for MySQL</a></p>
     * </blockquote>
     * 
     * @param request the request parameters of DescribeDBInstanceReplication  DescribeDBInstanceReplicationRequest
     * @return DescribeDBInstanceReplicationResponse
     */
    CompletableFuture<DescribeDBInstanceReplicationResponse> describeDBInstanceReplication(DescribeDBInstanceReplicationRequest request);

    /**
     * <b>description</b> :
     * <h3>Supported engines</h3>
     * <ul>
     * <li>ApsaraDB RDS for MySQL</li>
     * <li>ApsaraDB RDS for PostgreSQL</li>
     * <li>ApsaraDB RDS for SQL Server</li>
     * </ul>
     * <h3>Related feature documentation</h3>
     * <ul>
     * <li><a href="https://help.aliyun.com/document_detail/96120.html">Configure SSL encryption for an ApsaraDB RDS for MySQL instance</a></li>
     * <li><a href="https://help.aliyun.com/document_detail/229518.html">Configure SSL encryption for an ApsaraDB RDS for PostgreSQL instance</a></li>
     * <li><a href="https://help.aliyun.com/document_detail/95715.html">Configure SSL encryption for an ApsaraDB RDS for SQL Server instance</a></li>
     * </ul>
     * 
     * @param request the request parameters of DescribeDBInstanceSSL  DescribeDBInstanceSSLRequest
     * @return DescribeDBInstanceSSLResponse
     */
    CompletableFuture<DescribeDBInstanceSSLResponse> describeDBInstanceSSL(DescribeDBInstanceSSLRequest request);

    /**
     * <b>description</b> :
     * <h3>Supported engines</h3>
     * <p>ApsaraDB RDS for SQL Server</p>
     * <h3>Related documentation</h3>
     * <p><a href="https://help.aliyun.com/document_detail/2392322.html">Configure security group rules for an ApsaraDB RDS for SQL Server instance</a></p>
     * 
     * @param request the request parameters of DescribeDBInstanceSecurityGroupRule  DescribeDBInstanceSecurityGroupRuleRequest
     * @return DescribeDBInstanceSecurityGroupRuleResponse
     */
    CompletableFuture<DescribeDBInstanceSecurityGroupRuleResponse> describeDBInstanceSecurityGroupRule(DescribeDBInstanceSecurityGroupRuleRequest request);

    /**
     * <b>description</b> :
     * <p>This operation queries the primary/secondary switchover logs of an instance. It applies to ApsaraDB RDS for MySQL high availability instances, three-node MySQL Enterprise instances, ApsaraDB RDS for SQL Server instances, ApsaraDB RDS for PostgreSQL instances, and ApsaraDB RDS for PPAS instances.</p>
     * 
     * @param request the request parameters of DescribeDBInstanceSwitchLog  DescribeDBInstanceSwitchLogRequest
     * @return DescribeDBInstanceSwitchLogResponse
     */
    CompletableFuture<DescribeDBInstanceSwitchLogResponse> describeDBInstanceSwitchLog(DescribeDBInstanceSwitchLogRequest request);

    /**
     * <b>description</b> :
     * <h3>Supported engines</h3>
     * <ul>
     * <li>ApsaraDB RDS for MySQL</li>
     * <li>ApsaraDB RDS for PostgreSQL</li>
     * <li>ApsaraDB RDS for SQL Server</li>
     * </ul>
     * 
     * @param request the request parameters of DescribeDBInstanceTDE  DescribeDBInstanceTDERequest
     * @return DescribeDBInstanceTDEResponse
     */
    CompletableFuture<DescribeDBInstanceTDEResponse> describeDBInstanceTDE(DescribeDBInstanceTDERequest request);

    /**
     * <b>description</b> :
     * <h3>Supported engines</h3>
     * <ul>
     * <li>ApsaraDB RDS for MySQL</li>
     * <li>ApsaraDB RDS for PostgreSQL</li>
     * <li>ApsaraDB RDS for SQL Server</li>
     * <li>ApsaraDB RDS for MariaDB</li>
     * </ul>
     * 
     * @param request the request parameters of DescribeDBInstances  DescribeDBInstancesRequest
     * @return DescribeDBInstancesResponse
     */
    CompletableFuture<DescribeDBInstancesResponse> describeDBInstances(DescribeDBInstancesRequest request);

    /**
     * @deprecated OpenAPI DescribeDBInstancesAsCsv is deprecated, please use Rds::2014-08-15::DescribeDBInstances instead.  * @description This operation is deprecated: **You can still call this operation, but Alibaba Cloud no longer maintains it**. Use the **DescribeDBInstances** operation instead.
     * 
     * @param request the request parameters of DescribeDBInstancesAsCsv  DescribeDBInstancesAsCsvRequest
     * @return DescribeDBInstancesAsCsvResponse
     */
    @Deprecated
    CompletableFuture<DescribeDBInstancesAsCsvResponse> describeDBInstancesAsCsv(DescribeDBInstancesAsCsvRequest request);

    /**
     * <b>description</b> :
     * <h3>Supported engines</h3>
     * <ul>
     * <li>ApsaraDB RDS for MySQL</li>
     * <li>ApsaraDB RDS for PostgreSQL</li>
     * <li>ApsaraDB RDS for SQL Server</li>
     * <li>ApsaraDB RDS for MariaDB</li>
     * </ul>
     * 
     * @param request the request parameters of DescribeDBInstancesByExpireTime  DescribeDBInstancesByExpireTimeRequest
     * @return DescribeDBInstancesByExpireTimeResponse
     */
    CompletableFuture<DescribeDBInstancesByExpireTimeResponse> describeDBInstancesByExpireTime(DescribeDBInstancesByExpireTimeRequest request);

    /**
     * @param request the request parameters of DescribeDBInstancesByPerformance  DescribeDBInstancesByPerformanceRequest
     * @return DescribeDBInstancesByPerformanceResponse
     */
    CompletableFuture<DescribeDBInstancesByPerformanceResponse> describeDBInstancesByPerformance(DescribeDBInstancesByPerformanceRequest request);

    /**
     * @deprecated OpenAPI DescribeDBInstancesForClone is deprecated, please use Rds::2014-08-15::DescribeDBInstances instead.  * @description This operation is deprecated: **the operation remains callable, but Alibaba Cloud no longer maintains it**. Use the [DescribeDBInstances](https://help.aliyun.com/document_detail/610396.html) operation to query instance details.
     * 
     * @param request the request parameters of DescribeDBInstancesForClone  DescribeDBInstancesForCloneRequest
     * @return DescribeDBInstancesForCloneResponse
     */
    @Deprecated
    CompletableFuture<DescribeDBInstancesForCloneResponse> describeDBInstancesForClone(DescribeDBInstancesForCloneRequest request);

    /**
     * <b>description</b> :
     * <h3>Applicable engines</h3>
     * <ul>
     * <li>ApsaraDB RDS for MySQL</li>
     * <li>ApsaraDB RDS for PostgreSQL</li>
     * </ul>
     * <h3>Feature description</h3>
     * <p>This operation queries the details of minor engine versions before you purchase or upgrade an ApsaraDB RDS for MySQL or ApsaraDB RDS for PostgreSQL instance. This helps you select a minor engine version based on your business requirements.</p>
     * 
     * @param request the request parameters of DescribeDBMiniEngineVersions  DescribeDBMiniEngineVersionsRequest
     * @return DescribeDBMiniEngineVersionsResponse
     */
    CompletableFuture<DescribeDBMiniEngineVersionsResponse> describeDBMiniEngineVersions(DescribeDBMiniEngineVersionsRequest request);

    /**
     * <b>description</b> :
     * <h3>Supported engines</h3>
     * <ul>
     * <li>ApsaraDB RDS for MySQL</li>
     * <li>ApsaraDB RDS for PostgreSQL</li>
     * </ul>
     * 
     * @param request the request parameters of DescribeDBProxy  DescribeDBProxyRequest
     * @return DescribeDBProxyResponse
     */
    CompletableFuture<DescribeDBProxyResponse> describeDBProxy(DescribeDBProxyRequest request);

    /**
     * <b>description</b> :
     * <h3>Supported engines</h3>
     * <ul>
     * <li>RDS MySQL</li>
     * <li>RDS PostgreSQL</li>
     * </ul>
     * 
     * @param request the request parameters of DescribeDBProxyEndpoint  DescribeDBProxyEndpointRequest
     * @return DescribeDBProxyEndpointResponse
     */
    CompletableFuture<DescribeDBProxyEndpointResponse> describeDBProxyEndpoint(DescribeDBProxyEndpointRequest request);

    /**
     * <b>description</b> :
     * <h3>Supported engines</h3>
     * <ul>
     * <li>ApsaraDB RDS for MySQL</li>
     * <li>ApsaraDB RDS for PostgreSQL<blockquote>
     * <p>Starting from October 17, 2023, ApsaraDB RDS for MySQL Cluster Edition gradually provides a free dedicated dedicated proxy service with one proxy node in each unit. For more information, see <a href="https://help.aliyun.com/document_detail/2555466.html">Promotion: Free dedicated dedicated proxy service with one proxy node for ApsaraDB RDS for MySQL Cluster Edition</a>.</p>
     * </blockquote>
     * </li>
     * </ul>
     * <h3>Related feature documentation</h3>
     * <blockquote>
     * <p>Notice: Before you call this operation, read the feature documentation carefully to fully understand the prerequisites and the impact of this operation.</p>
     * </blockquote>
     * <ul>
     * <li><a href="https://help.aliyun.com/document_detail/194241.html">View monitoring data for ApsaraDB RDS for MySQL</a></li>
     * <li><a href="https://help.aliyun.com/document_detail/418275.html">View monitoring data for ApsaraDB RDS for PostgreSQL</a></li>
     * </ul>
     * 
     * @param request the request parameters of DescribeDBProxyPerformance  DescribeDBProxyPerformanceRequest
     * @return DescribeDBProxyPerformanceResponse
     */
    CompletableFuture<DescribeDBProxyPerformanceResponse> describeDBProxyPerformance(DescribeDBProxyPerformanceRequest request);

    /**
     * <b>description</b> :
     * <h3>Supported engines</h3>
     * <p>ApsaraDB RDS for SQL Server</p>
     * <h3>Related feature documentation</h3>
     * <blockquote>
     * <p>Notice: Before you call this operation, read the feature documentation to fully understand the prerequisites and impacts.
     * <a href="https://help.aliyun.com/document_detail/124321.html">Configure a distributed transaction whitelist for SQL Server</a></p>
     * </blockquote>
     * 
     * @param request the request parameters of DescribeDTCSecurityIpHostsForSQLServer  DescribeDTCSecurityIpHostsForSQLServerRequest
     * @return DescribeDTCSecurityIpHostsForSQLServerResponse
     */
    CompletableFuture<DescribeDTCSecurityIpHostsForSQLServerResponse> describeDTCSecurityIpHostsForSQLServer(DescribeDTCSecurityIpHostsForSQLServerRequest request);

    /**
     * <b>description</b> :
     * <h3>Supported database engines</h3>
     * <ul>
     * <li>ApsaraDB RDS for MySQL</li>
     * <li>ApsaraDB RDS for PostgreSQL</li>
     * <li>ApsaraDB RDS for SQL Server</li>
     * <li>ApsaraDB RDS for MariaDB</li>
     * </ul>
     * 
     * @param request the request parameters of DescribeDatabases  DescribeDatabasesRequest
     * @return DescribeDatabasesResponse
     */
    CompletableFuture<DescribeDatabasesResponse> describeDatabases(DescribeDatabasesRequest request);

    /**
     * <b>description</b> :
     * <p>The dedicated cluster feature manages instances in batches as clusters. You can create multiple dedicated clusters in a region. Each dedicated cluster contains multiple hosts, and each host contains multiple instances. For more information, see <a href="https://help.aliyun.com/document_detail/141455.html">Overview of dedicated clusters</a>.</p>
     * 
     * @param request the request parameters of DescribeDedicatedHostGroups  DescribeDedicatedHostGroupsRequest
     * @return DescribeDedicatedHostGroupsResponse
     */
    CompletableFuture<DescribeDedicatedHostGroupsResponse> describeDedicatedHostGroups(DescribeDedicatedHostGroupsRequest request);

    /**
     * <b>description</b> :
     * <p>The dedicated cluster feature manages instances in batches as clusters. You can create multiple dedicated clusters in a region. Each dedicated cluster contains multiple hosts, and each host contains multiple instances. For more information, see <a href="https://help.aliyun.com/document_detail/141455.html">Overview of dedicated clusters</a>.</p>
     * 
     * @param request the request parameters of DescribeDedicatedHosts  DescribeDedicatedHostsRequest
     * @return DescribeDedicatedHostsResponse
     */
    CompletableFuture<DescribeDedicatedHostsResponse> describeDedicatedHosts(DescribeDedicatedHostsRequest request);

    /**
     * <b>description</b> :
     * <h3>Supported DPI engines</h3>
     * <p>ApsaraDB RDS for MySQL</p>
     * <h3>Related feature documentation</h3>
     * <blockquote>
     * <p>Notice: Before you call this operation, read the related feature documentation to understand the prerequisites and impacts.
     * <a href="https://help.aliyun.com/document_detail/2836955.html">Settings for the backup data retention policy for released instances</a></p>
     * </blockquote>
     * 
     * @param request the request parameters of DescribeDetachedBackups  DescribeDetachedBackupsRequest
     * @return DescribeDetachedBackupsResponse
     */
    CompletableFuture<DescribeDetachedBackupsResponse> describeDetachedBackups(DescribeDetachedBackupsRequest request);

    /**
     * <b>description</b> :
     * <h3>Supported engines</h3>
     * <ul>
     * <li>RDS MySQL</li>
     * <li>RDS PostgreSQL</li>
     * <li>RDS SQL Server</li>
     * <li>RDS MariaDB</li>
     * </ul>
     * 
     * @param request the request parameters of DescribeErrorLogs  DescribeErrorLogsRequest
     * @return DescribeErrorLogsResponse
     */
    CompletableFuture<DescribeErrorLogsResponse> describeErrorLogs(DescribeErrorLogsRequest request);

    /**
     * <b>description</b> :
     * <h3>Supported engines</h3>
     * <ul>
     * <li>ApsaraDB RDS for MySQL</li>
     * <li>ApsaraDB RDS for PostgreSQL</li>
     * <li>ApsaraDB RDS for SQL Server</li>
     * <li>ApsaraDB RDS for MariaDB</li>
     * </ul>
     * <h3>Related documentation</h3>
     * <blockquote>
     * <p>Notice: Before you call this operation, read the documentation carefully to fully understand the prerequisites and the impacts of the operation.</p>
     * </blockquote>
     * <ul>
     * <li><a href="https://help.aliyun.com/document_detail/468953.html">Historical events for ApsaraDB RDS for MySQL</a></li>
     * <li><a href="https://help.aliyun.com/document_detail/2569306.html">Historical events for ApsaraDB RDS for PostgreSQL</a></li>
     * <li><a href="https://help.aliyun.com/document_detail/2571444.html">Historical events for ApsaraDB RDS for SQL Server</a></li>
     * <li><a href="https://help.aliyun.com/document_detail/2571339.html">Historical events for ApsaraDB RDS for MariaDB</a></li>
     * </ul>
     * 
     * @param request the request parameters of DescribeEvents  DescribeEventsRequest
     * @return DescribeEventsResponse
     */
    CompletableFuture<DescribeEventsResponse> describeEvents(DescribeEventsRequest request);

    /**
     * <b>description</b> :
     * <h3>Applicable engines</h3>
     * <ul>
     * <li>ApsaraDB RDS for MySQL</li>
     * </ul>
     * 
     * @param request the request parameters of DescribeGadInstances  DescribeGadInstancesRequest
     * @return DescribeGadInstancesResponse
     */
    CompletableFuture<DescribeGadInstancesResponse> describeGadInstances(DescribeGadInstancesRequest request);

    /**
     * <b>description</b> :
     * <h3>Supported engines</h3>
     * <ul>
     * <li>ApsaraDB RDS for MySQL</li>
     * <li>ApsaraDB RDS for PostgreSQL</li>
     * <li>ApsaraDB RDS for SQL Server</li>
     * <li>ApsaraDB RDS for MariaDB</li>
     * </ul>
     * <h3>Related documentation</h3>
     * <p><a href="https://help.aliyun.com/document_detail/207467.html">What is the availability detection method</a></p>
     * 
     * @param request the request parameters of DescribeHADiagnoseConfig  DescribeHADiagnoseConfigRequest
     * @return DescribeHADiagnoseConfigResponse
     */
    CompletableFuture<DescribeHADiagnoseConfigResponse> describeHADiagnoseConfig(DescribeHADiagnoseConfigRequest request);

    /**
     * <b>description</b> :
     * <h3>Supported engines</h3>
     * <ul>
     * <li>ApsaraDB RDS for MySQL</li>
     * <li>ApsaraDB RDS for PostgreSQL</li>
     * <li>ApsaraDB RDS for SQL Server</li>
     * <li>ApsaraDB RDS for MariaDB</li>
     * </ul>
     * 
     * @param request the request parameters of DescribeHASwitchConfig  DescribeHASwitchConfigRequest
     * @return DescribeHASwitchConfigResponse
     */
    CompletableFuture<DescribeHASwitchConfigResponse> describeHASwitchConfig(DescribeHASwitchConfigRequest request);

    /**
     * @param request the request parameters of DescribeHistoryEvents  DescribeHistoryEventsRequest
     * @return DescribeHistoryEventsResponse
     */
    CompletableFuture<DescribeHistoryEventsResponse> describeHistoryEvents(DescribeHistoryEventsRequest request);

    /**
     * @param request the request parameters of DescribeHistoryEventsStat  DescribeHistoryEventsStatRequest
     * @return DescribeHistoryEventsStatResponse
     */
    CompletableFuture<DescribeHistoryEventsStatResponse> describeHistoryEventsStat(DescribeHistoryEventsStatRequest request);

    /**
     * <b>description</b> :
     * <h3>Supported engines</h3>
     * <ul>
     * <li>ApsaraDB RDS for MySQL</li>
     * <li>ApsaraDB RDS for PostgreSQL</li>
     * <li>ApsaraDB RDS for SQL Server</li>
     * </ul>
     * <h3>Related feature documentation</h3>
     * <blockquote>
     * <p>Notice: Before you call this operation, read the feature documentation to ensure that you fully understand the prerequisites and impacts.</notice></p>
     * </blockquote>
     * <ul>
     * <li><a href="https://help.aliyun.com/document_detail/474275.html">ApsaraDB RDS for MySQL task list</a></li>
     * <li><a href="https://help.aliyun.com/document_detail/474537.html">ApsaraDB RDS for PostgreSQL task list</a></li>
     * <li><a href="https://help.aliyun.com/document_detail/614826.html">ApsaraDB RDS for SQL Server task list</a></li>
     * </ul>
     * 
     * @param request the request parameters of DescribeHistoryTasks  DescribeHistoryTasksRequest
     * @return DescribeHistoryTasksResponse
     */
    CompletableFuture<DescribeHistoryTasksResponse> describeHistoryTasks(DescribeHistoryTasksRequest request);

    /**
     * @param request the request parameters of DescribeHistoryTasksStat  DescribeHistoryTasksStatRequest
     * @return DescribeHistoryTasksStatResponse
     */
    CompletableFuture<DescribeHistoryTasksStatResponse> describeHistoryTasksStat(DescribeHistoryTasksStatRequest request);

    /**
     * @param request the request parameters of DescribeHostGroupElasticStrategyParameters  DescribeHostGroupElasticStrategyParametersRequest
     * @return DescribeHostGroupElasticStrategyParametersResponse
     */
    CompletableFuture<DescribeHostGroupElasticStrategyParametersResponse> describeHostGroupElasticStrategyParameters(DescribeHostGroupElasticStrategyParametersRequest request);

    /**
     * <b>description</b> :
     * <h3>Supported engines</h3>
     * <ul>
     * <li>ApsaraDB RDS for SQL Server</li>
     * </ul>
     * <h3>Before you begin</h3>
     * <ul>
     * <li>The ApsaraDB RDS instance must meet the following requirements:<ul>
     * <li>Region: This feature is supported in all regions except China (Zhangjiakou).</li>
     * <li>Instance edition: Basic Edition, High-availability Edition (2012 or later), and Cluster Edition.</li>
     * <li>Instance type: general-purpose and dedicated. Shared instances are not supported.</li>
     * <li>Network type: VPC. To change the network type, refer to <a href="https://help.aliyun.com/document_detail/95707.html">Change the network type</a>.</li>
     * <li>Creation time: Instances of the High-availability Edition and Cluster Edition must be created on or after January 1, 2021. Instances of the Basic Edition must be created on or after September 2, 2022. You can view the <strong>creation time</strong> of an instance in the <strong>Running Status</strong> section of the <strong>Basic Information</strong> page.</li>
     * </ul>
     * </li>
     * <li>The logon account must be an <strong>Alibaba Cloud account</strong>.</li>
     * </ul>
     * <h3>Related documentation</h3>
     * <blockquote>
     * <p>Notice: Before you call this operation, carefully read the feature documentation to ensure that you fully understand the prerequisites and the impacts of this operation.
     * <a href="https://help.aliyun.com/document_detail/354862.html">Create a host account and log on</a></p>
     * </blockquote>
     * 
     * @param request the request parameters of DescribeHostWebShell  DescribeHostWebShellRequest
     * @return DescribeHostWebShellResponse
     */
    CompletableFuture<DescribeHostWebShellResponse> describeHostWebShell(DescribeHostWebShellRequest request);

    /**
     * <b>description</b> :
     * <p>Queries the details of a data import task.</p>
     * 
     * @param request the request parameters of DescribeImportTask  DescribeImportTaskRequest
     * @return DescribeImportTaskResponse
     */
    CompletableFuture<DescribeImportTaskResponse> describeImportTask(DescribeImportTaskRequest request);

    /**
     * <b>description</b> :
     * <p>Queries the precheck details of an import task.</p>
     * 
     * @param request the request parameters of DescribeImportTaskValidation  DescribeImportTaskValidationRequest
     * @return DescribeImportTaskValidationResponse
     */
    CompletableFuture<DescribeImportTaskValidationResponse> describeImportTaskValidation(DescribeImportTaskValidationRequest request);

    /**
     * <b>description</b> :
     * <h3>Supported engines</h3>
     * <ul>
     * <li>ApsaraDB RDS for MySQL</li>
     * <li>ApsaraDB RDS for PostgreSQL</li>
     * <li>ApsaraDB RDS for SQL Server</li>
     * <li>ApsaraDB RDS for MariaDB</li>
     * </ul>
     * 
     * @param request the request parameters of DescribeInstanceAutoRenewalAttribute  DescribeInstanceAutoRenewalAttributeRequest
     * @return DescribeInstanceAutoRenewalAttributeResponse
     */
    CompletableFuture<DescribeInstanceAutoRenewalAttributeResponse> describeInstanceAutoRenewalAttribute(DescribeInstanceAutoRenewalAttributeRequest request);

    /**
     * <b>description</b> :
     * <h3>Supported engines</h3>
     * <ul>
     * <li>ApsaraDB RDS for MySQL</li>
     * <li>ApsaraDB RDS for PostgreSQL</li>
     * <li>ApsaraDB RDS for SQL Server</li>
     * </ul>
     * <h3>Related documentation</h3>
     * <blockquote>
     * <p>Notice: Before you call this operation, read the documentation to fully understand the prerequisites and impacts.</notice></p>
     * </blockquote>
     * <ul>
     * <li><a href="https://help.aliyun.com/document_detail/120824.html">Cross-region backup for ApsaraDB RDS for MySQL</a></li>
     * <li><a href="https://help.aliyun.com/document_detail/206671.html">Cross-region backup for ApsaraDB RDS for PostgreSQL</a></li>
     * <li><a href="https://help.aliyun.com/document_detail/187923.html">Cross-region backup for ApsaraDB RDS for SQL Server</a></li>
     * </ul>
     * 
     * @param request the request parameters of DescribeInstanceCrossBackupPolicy  DescribeInstanceCrossBackupPolicyRequest
     * @return DescribeInstanceCrossBackupPolicyResponse
     */
    CompletableFuture<DescribeInstanceCrossBackupPolicyResponse> describeInstanceCrossBackupPolicy(DescribeInstanceCrossBackupPolicyRequest request);

    /**
     * <b>description</b> :
     * <h3>Supported engines</h3>
     * <ul>
     * <li>ApsaraDB RDS for MySQL</li>
     * <li>ApsaraDB RDS for PostgreSQL</li>
     * <li>ApsaraDB RDS for SQL Server</li>
     * <li>ApsaraDB RDS for MariaDB</li>
     * </ul>
     * 
     * @param request the request parameters of DescribeInstanceKeywords  DescribeInstanceKeywordsRequest
     * @return DescribeInstanceKeywordsResponse
     */
    CompletableFuture<DescribeInstanceKeywordsResponse> describeInstanceKeywords(DescribeInstanceKeywordsRequest request);

    /**
     * <b>description</b> :
     * <h3>Supported engines</h3>
     * <ul>
     * <li>RDS MySQL</li>
     * <li>RDS PostgreSQL</li>
     * <li>RDS SQL Server</li>
     * </ul>
     * 
     * @param request the request parameters of DescribeInstanceLinkedWhitelistTemplate  DescribeInstanceLinkedWhitelistTemplateRequest
     * @return DescribeInstanceLinkedWhitelistTemplateResponse
     */
    CompletableFuture<DescribeInstanceLinkedWhitelistTemplateResponse> describeInstanceLinkedWhitelistTemplate(DescribeInstanceLinkedWhitelistTemplateRequest request);

    /**
     * <b>description</b> :
     * <p>If DBInstanceNames is not specified, the discovery mode within the account and region is used. By default, ACTIVE instances are filtered, and pagination is based on MaxResults and NextToken. In the specified instance mode, up to 100 instances can be queried at a time. PageCount and status counts reflect the results of the current page or the current specified set. The discovery mode does not provide the account-wide TotalCount. Pagination is a dynamic list and does not guarantee a point-in-time snapshot. Changing the query conditions clears the cursor. The ErrorCode for each item must not be ignored.</p>
     * <h3>Request example</h3>
     * <p>The following is a desensitized request structure, not an actual call receipt. Replace the instance ID, template ID, and time window.</p>
     * <pre><code class="language-json">{
     *   &quot;Action&quot;: &quot;DescribeIntelligentAuditConfigs&quot;
     * }
     * </code></pre>
     * 
     * @param request the request parameters of DescribeIntelligentAuditConfigs  DescribeIntelligentAuditConfigsRequest
     * @return DescribeIntelligentAuditConfigsResponse
     */
    CompletableFuture<DescribeIntelligentAuditConfigsResponse> describeIntelligentAuditConfigs(DescribeIntelligentAuditConfigsRequest request);

    /**
     * <b>description</b> :
     * <h3>Supported engines</h3>
     * <ul>
     * <li>ApsaraDB RDS for MySQL</li>
     * <li>ApsaraDB RDS for PostgreSQL</li>
     * <li>ApsaraDB RDS for SQL Server</li>
     * </ul>
     * 
     * @param request the request parameters of DescribeKmsAssociateResources  DescribeKmsAssociateResourcesRequest
     * @return DescribeKmsAssociateResourcesResponse
     */
    CompletableFuture<DescribeKmsAssociateResourcesResponse> describeKmsAssociateResources(DescribeKmsAssociateResourcesRequest request);

    /**
     * <b>description</b> :
     * <h3>Supported engines</h3>
     * <ul>
     * <li>ApsaraDB RDS for MySQL</li>
     * <li>ApsaraDB RDS for PostgreSQL</li>
     * <li>ApsaraDB RDS for MariaDB</li>
     * </ul>
     * 
     * @param request the request parameters of DescribeLocalAvailableRecoveryTime  DescribeLocalAvailableRecoveryTimeRequest
     * @return DescribeLocalAvailableRecoveryTimeResponse
     */
    CompletableFuture<DescribeLocalAvailableRecoveryTimeResponse> describeLocalAvailableRecoveryTime(DescribeLocalAvailableRecoveryTimeRequest request);

    /**
     * <b>description</b> :
     * <h3>Supported engines</h3>
     * <p>ApsaraDB RDS for SQL Server</p>
     * <blockquote>
     * <p>To view log files of other engines, call DescribeBinlogFiles.</p>
     * </blockquote>
     * 
     * @param request the request parameters of DescribeLogBackupFiles  DescribeLogBackupFilesRequest
     * @return DescribeLogBackupFilesResponse
     */
    CompletableFuture<DescribeLogBackupFilesResponse> describeLogBackupFiles(DescribeLogBackupFilesRequest request);

    /**
     * @param request the request parameters of DescribeMarketingActivity  DescribeMarketingActivityRequest
     * @return DescribeMarketingActivityResponse
     */
    CompletableFuture<DescribeMarketingActivityResponse> describeMarketingActivity(DescribeMarketingActivityRequest request);

    /**
     * <b>description</b> :
     * <h2>Request description</h2>
     * <ul>
     * <li>Before you invoke this operation, ensure that the column encryption service is activated in the DAS Security Center.</li>
     * <li>If you receive the ColumnEncryptionErrorCode.NOT_PURCHASED error message when you invoke this operation, go to the Database Autonomy Service (DAS) Security Center to purchase and activate the column encryption service.</li>
     * </ul>
     * 
     * @param request the request parameters of DescribeMaskingRules  DescribeMaskingRulesRequest
     * @return DescribeMaskingRulesResponse
     */
    CompletableFuture<DescribeMaskingRulesResponse> describeMaskingRules(DescribeMaskingRulesRequest request);

    /**
     * <b>description</b> :
     * <h3>Supported engines</h3>
     * <p>ApsaraDB RDS for MySQL</p>
     * <blockquote>
     * <p>Only MySQL 8.0, 5.7, and 5.6 High-availability Edition instances with local SSDs are supported.</p>
     * </blockquote>
     * <h3>Feature description</h3>
     * <p>Before you call the <a href="https://help.aliyun.com/document_detail/131510.html">RestoreTable</a> operation to <a href="https://help.aliyun.com/document_detail/103175.html">restore an individual database and table of an ApsaraDB RDS for MySQL instance</a>, you can call this operation to query the information about databases and tables that can be restored.</p>
     * 
     * @param request the request parameters of DescribeMetaList  DescribeMetaListRequest
     * @return DescribeMetaListResponse
     */
    CompletableFuture<DescribeMetaListResponse> describeMetaList(DescribeMetaListRequest request);

    /**
     * <b>description</b> :
     * <h3>Supported engines</h3>
     * <ul>
     * <li>ApsaraDB RDS for SQL Server</li>
     * </ul>
     * 
     * @param request the request parameters of DescribeMigrateTaskById  DescribeMigrateTaskByIdRequest
     * @return DescribeMigrateTaskByIdResponse
     */
    CompletableFuture<DescribeMigrateTaskByIdResponse> describeMigrateTaskById(DescribeMigrateTaskByIdRequest request);

    /**
     * <b>description</b> :
     * <h3>Supported engines</h3>
     * <ul>
     * <li>ApsaraDB RDS for SQL Server</li>
     * </ul>
     * <h3>Description</h3>
     * <p>This operation queries the backup data migration tasks of an instance within the last week.</p>
     * <h3>Precautions</h3>
     * <ul>
     * <li>The source backup file for migrating backup data to the cloud must be a full backup file.</li>
     * <li>ApsaraDB RDS for SQL Server 2017 Cluster Edition instances are not supported.</li>
     * </ul>
     * 
     * @param request the request parameters of DescribeMigrateTasks  DescribeMigrateTasksRequest
     * @return DescribeMigrateTasksResponse
     */
    CompletableFuture<DescribeMigrateTasksResponse> describeMigrateTasks(DescribeMigrateTasksRequest request);

    /**
     * <b>description</b> :
     * <h3>Applicable engine</h3>
     * <p>ApsaraDB RDS for PostgreSQL.</p>
     * 
     * @param request the request parameters of DescribeModifyPGHbaConfigLog  DescribeModifyPGHbaConfigLogRequest
     * @return DescribeModifyPGHbaConfigLogResponse
     */
    CompletableFuture<DescribeModifyPGHbaConfigLogResponse> describeModifyPGHbaConfigLog(DescribeModifyPGHbaConfigLogRequest request);

    /**
     * <b>description</b> :
     * <h3>Supported engines</h3>
     * <ul>
     * <li>ApsaraDB RDS for MySQL</li>
     * <li>ApsaraDB RDS for PostgreSQL</li>
     * <li>ApsaraDB RDS for SQL Server</li>
     * <li>ApsaraDB RDS for MariaDB</li>
     * </ul>
     * 
     * @param request the request parameters of DescribeModifyParameterLog  DescribeModifyParameterLogRequest
     * @return DescribeModifyParameterLogResponse
     */
    CompletableFuture<DescribeModifyParameterLogResponse> describeModifyParameterLog(DescribeModifyParameterLogRequest request);

    /**
     * <b>description</b> :
     * <h3>Supported engines</h3>
     * <ul>
     * <li>ApsaraDB RDS for MySQL</li>
     * <li>ApsaraDB RDS for PostgreSQL</li>
     * <li>ApsaraDB RDS for SQL Server</li>
     * </ul>
     * <h3>Related feature documentation</h3>
     * <blockquote>
     * <p>Notice: Before calling this operation, read the feature documentation carefully to ensure that you fully understand the prerequisites and the impacts of this operation.</p>
     * </blockquote>
     * <ul>
     * <li><a href="https://help.aliyun.com/document_detail/96102.html">Authorize a service account for ApsaraDB RDS for MySQL</a></li>
     * <li><a href="https://help.aliyun.com/document_detail/146887.html">Authorize a service account for ApsaraDB RDS for PostgreSQL</a></li>
     * <li><a href="https://help.aliyun.com/document_detail/95693.html">Authorize a service account for ApsaraDB RDS for SQL Server</a></li>
     * </ul>
     * 
     * @param request the request parameters of DescribeOperatorPermission  DescribeOperatorPermissionRequest
     * @return DescribeOperatorPermissionResponse
     */
    CompletableFuture<DescribeOperatorPermissionResponse> describeOperatorPermission(DescribeOperatorPermissionRequest request);

    /**
     * <b>description</b> :
     * <h3>Applicable engines</h3>
     * <ul>
     * <li>ApsaraDB RDS for SQL Server</li>
     * </ul>
     * <h3>Precautions</h3>
     * <p>This operation does not support ApsaraDB RDS for SQL Server 2017 Enterprise instances and 2019 Enterprise instances.</p>
     * 
     * @param request the request parameters of DescribeOssDownloads  DescribeOssDownloadsRequest
     * @return DescribeOssDownloadsResponse
     */
    CompletableFuture<DescribeOssDownloadsResponse> describeOssDownloads(DescribeOssDownloadsRequest request);

    /**
     * <b>description</b> :
     * <h3>Applicable engine</h3>
     * <p>ApsaraDB RDS for PostgreSQL.</p>
     * 
     * @param request the request parameters of DescribePGHbaConfig  DescribePGHbaConfigRequest
     * @return DescribePGHbaConfigResponse
     */
    CompletableFuture<DescribePGHbaConfigResponse> describePGHbaConfig(DescribePGHbaConfigRequest request);

    /**
     * <b>description</b> :
     * <h3>Supported database engines</h3>
     * <ul>
     * <li>ApsaraDB RDS for MySQL</li>
     * <li>ApsaraDB RDS for PostgreSQL</li>
     * </ul>
     * <h3>Related documentation</h3>
     * <blockquote>
     * <p>Notice: Before you call this operation, read the documentation carefully to fully understand the prerequisites and the impact of this operation.</p>
     * </blockquote>
     * <ul>
     * <li><a href="https://help.aliyun.com/document_detail/130565.html">Use parameter templates for ApsaraDB RDS for MySQL</a></li>
     * <li><a href="https://help.aliyun.com/document_detail/457176.html">Use parameter templates for ApsaraDB RDS for PostgreSQL</a></li>
     * </ul>
     * 
     * @param request the request parameters of DescribeParameterGroup  DescribeParameterGroupRequest
     * @return DescribeParameterGroupResponse
     */
    CompletableFuture<DescribeParameterGroupResponse> describeParameterGroup(DescribeParameterGroupRequest request);

    /**
     * <b>description</b> :
     * <h3>Supported engines</h3>
     * <ul>
     * <li>ApsaraDB RDS for MySQL</li>
     * <li>ApsaraDB RDS for PostgreSQL</li>
     * </ul>
     * <h3>Related documentation</h3>
     * <blockquote>
     * <p>Notice: Before you call this operation, read the documentation to fully understand the prerequisites and the impacts of the operation.</p>
     * </blockquote>
     * <ul>
     * <li><a href="https://help.aliyun.com/document_detail/130565.html">Use parameter templates in ApsaraDB RDS for MySQL</a></li>
     * <li><a href="https://help.aliyun.com/document_detail/457176.html">Use parameter templates in ApsaraDB RDS for PostgreSQL</a></li>
     * </ul>
     * 
     * @param request the request parameters of DescribeParameterGroups  DescribeParameterGroupsRequest
     * @return DescribeParameterGroupsResponse
     */
    CompletableFuture<DescribeParameterGroupsResponse> describeParameterGroups(DescribeParameterGroupsRequest request);

    /**
     * <b>description</b> :
     * <h3>Supported engines</h3>
     * <ul>
     * <li>RDS MySQL</li>
     * <li>RDS PostgreSQL</li>
     * <li>RDS SQL Server</li>
     * <li>RDS MariaDB</li>
     * </ul>
     * 
     * @param request the request parameters of DescribeParameterTemplates  DescribeParameterTemplatesRequest
     * @return DescribeParameterTemplatesResponse
     */
    CompletableFuture<DescribeParameterTemplatesResponse> describeParameterTemplates(DescribeParameterTemplatesRequest request);

    /**
     * <b>description</b> :
     * <h3>Supported engines</h3>
     * <ul>
     * <li>ApsaraDB RDS for MySQL</li>
     * <li>ApsaraDB RDS for PostgreSQL</li>
     * </ul>
     * <h3>Related feature documentation</h3>
     * <blockquote>
     * <p>Notice: Before you call this operation, carefully read the feature documentation to fully understand the prerequisites and impacts.</p>
     * </blockquote>
     * <ul>
     * <li><a href="https://help.aliyun.com/document_detail/96063.html">Configure instance parameters for ApsaraDB RDS for MySQL</a></li>
     * <li><a href="https://help.aliyun.com/document_detail/96751.html">Configure instance parameters for ApsaraDB RDS for PostgreSQL</a></li>
     * </ul>
     * 
     * @param request the request parameters of DescribeParameterTimedScheduleTask  DescribeParameterTimedScheduleTaskRequest
     * @return DescribeParameterTimedScheduleTaskResponse
     */
    CompletableFuture<DescribeParameterTimedScheduleTaskResponse> describeParameterTimedScheduleTask(DescribeParameterTimedScheduleTaskRequest request);

    /**
     * <b>description</b> :
     * <h3>Supported engines</h3>
     * <ul>
     * <li>RDS MySQL</li>
     * <li>RDS PostgreSQL</li>
     * <li>RDS SQL Server</li>
     * <li>RDS MariaDB</li>
     * </ul>
     * 
     * @param request the request parameters of DescribeParameters  DescribeParametersRequest
     * @return DescribeParametersResponse
     */
    CompletableFuture<DescribeParametersResponse> describeParameters(DescribeParametersRequest request);

    /**
     * <b>description</b> :
     * <p>&lt;props=&quot;china&quot;&gt;You can join the RDS PostgreSQL extension DingTalk group (103525002795) for consultation, discussion, and feedback to obtain more information about extensions.</p>
     * <h3>Supported engines</h3>
     * <p>ApsaraDB RDS for PostgreSQL</p>
     * <h3>Related documentation</h3>
     * <blockquote>
     * <p>Notice: Before you call this operation, read the feature documentation to ensure that you fully understand the prerequisites and impacts.
     * <a href="https://help.aliyun.com/document_detail/2402409.html">Manage extensions</a></p>
     * </blockquote>
     * 
     * @param request the request parameters of DescribePostgresExtensions  DescribePostgresExtensionsRequest
     * @return DescribePostgresExtensionsResponse
     */
    CompletableFuture<DescribePostgresExtensionsResponse> describePostgresExtensions(DescribePostgresExtensionsRequest request);

    /**
     * <b>description</b> :
     * <h3>Applicable engines</h3>
     * <ul>
     * <li>ApsaraDB RDS for MySQL</li>
     * <li>ApsaraDB RDS for PostgreSQL</li>
     * <li>ApsaraDB RDS for SQL Server</li>
     * <li>ApsaraDB RDS for MariaDB</li>
     * </ul>
     * 
     * @param request the request parameters of DescribePrice  DescribePriceRequest
     * @return DescribePriceResponse
     */
    CompletableFuture<DescribePriceResponse> describePrice(DescribePriceRequest request);

    /**
     * @param request the request parameters of DescribeQuickSaleConfig  DescribeQuickSaleConfigRequest
     * @return DescribeQuickSaleConfigResponse
     */
    CompletableFuture<DescribeQuickSaleConfigResponse> describeQuickSaleConfig(DescribeQuickSaleConfigRequest request);

    /**
     * @param request the request parameters of DescribeRCAvailableResource  DescribeRCAvailableResourceRequest
     * @return DescribeRCAvailableResourceResponse
     */
    CompletableFuture<DescribeRCAvailableResourceResponse> describeRCAvailableResource(DescribeRCAvailableResourceRequest request);

    /**
     * @param request the request parameters of DescribeRCCloudAssistantStatus  DescribeRCCloudAssistantStatusRequest
     * @return DescribeRCCloudAssistantStatusResponse
     */
    CompletableFuture<DescribeRCCloudAssistantStatusResponse> describeRCCloudAssistantStatus(DescribeRCCloudAssistantStatusRequest request);

    /**
     * <b>description</b> :
     * <p>The KubeConfig file is used to configure access credentials for an ACK cluster on the client side, including the identity and authentication data required to access the target cluster. When you use kubectl for cluster management, you must use the KubeConfig file to establish a connection. Properly manage the KubeConfig credentials and revoke them promptly when they are no longer needed to prevent security risks such as data leaks caused by credential exposure.</p>
     * 
     * @param request the request parameters of DescribeRCClusterConfig  DescribeRCClusterConfigRequest
     * @return DescribeRCClusterConfigResponse
     */
    CompletableFuture<DescribeRCClusterConfigResponse> describeRCClusterConfig(DescribeRCClusterConfigRequest request);

    /**
     * @param request the request parameters of DescribeRCClusterNodes  DescribeRCClusterNodesRequest
     * @return DescribeRCClusterNodesResponse
     */
    CompletableFuture<DescribeRCClusterNodesResponse> describeRCClusterNodes(DescribeRCClusterNodesRequest request);

    /**
     * @param request the request parameters of DescribeRCClusters  DescribeRCClustersRequest
     * @return DescribeRCClustersResponse
     */
    CompletableFuture<DescribeRCClustersResponse> describeRCClusters(DescribeRCClustersRequest request);

    /**
     * @param request the request parameters of DescribeRCDeploymentSets  DescribeRCDeploymentSetsRequest
     * @return DescribeRCDeploymentSetsResponse
     */
    CompletableFuture<DescribeRCDeploymentSetsResponse> describeRCDeploymentSets(DescribeRCDeploymentSetsRequest request);

    /**
     * @param request the request parameters of DescribeRCDisks  DescribeRCDisksRequest
     * @return DescribeRCDisksResponse
     */
    CompletableFuture<DescribeRCDisksResponse> describeRCDisks(DescribeRCDisksRequest request);

    /**
     * @param request the request parameters of DescribeRCElasticScaling  DescribeRCElasticScalingRequest
     * @return DescribeRCElasticScalingResponse
     */
    CompletableFuture<DescribeRCElasticScalingResponse> describeRCElasticScaling(DescribeRCElasticScalingRequest request);

    /**
     * @param request the request parameters of DescribeRCImageList  DescribeRCImageListRequest
     * @return DescribeRCImageListResponse
     */
    CompletableFuture<DescribeRCImageListResponse> describeRCImageList(DescribeRCImageListRequest request);

    /**
     * @param request the request parameters of DescribeRCInstanceAttribute  DescribeRCInstanceAttributeRequest
     * @return DescribeRCInstanceAttributeResponse
     */
    CompletableFuture<DescribeRCInstanceAttributeResponse> describeRCInstanceAttribute(DescribeRCInstanceAttributeRequest request);

    /**
     * <b>description</b> :
     * <h3>Applicable engine</h3>
     * <p>RDS SQL Server</p>
     * <h3>Related documentation</h3>
     * <p><a href="https://help.aliyun.com/document_detail/2864363.html">Introduction to RDS Custom</a>
     * &lt;props=&quot;china&quot;&gt;</p>
     * <blockquote>
     * <p>A DDoS attack, short for Distributed Denial of Service attack, is a common network security attack method. This form of attack primarily consumes the resources of a network or network device through malicious traffic, causing websites or online services to become unavailable. For the causes of DDoS attacks, common DDoS attack types, and methods to identify and defend against DDoS attacks, see <a href="https://www.aliyun.com/getting-started/what-is/what-is-ddos">DDoS attacks</a>.</p>
     * </blockquote>
     * 
     * @param request the request parameters of DescribeRCInstanceDdosCount  DescribeRCInstanceDdosCountRequest
     * @return DescribeRCInstanceDdosCountResponse
     */
    CompletableFuture<DescribeRCInstanceDdosCountResponse> describeRCInstanceDdosCount(DescribeRCInstanceDdosCountRequest request);

    /**
     * @param request the request parameters of DescribeRCInstanceHistoryEvents  DescribeRCInstanceHistoryEventsRequest
     * @return DescribeRCInstanceHistoryEventsResponse
     */
    CompletableFuture<DescribeRCInstanceHistoryEventsResponse> describeRCInstanceHistoryEvents(DescribeRCInstanceHistoryEventsRequest request);

    /**
     * <b>description</b> :
     * <h3>Applicable engine</h3>
     * <p>RDS SQL Server</p>
     * <h3>Related feature documentation</h3>
     * <p><a href="https://help.aliyun.com/document_detail/2864363.html">Introduction to RDS Custom</a></p>
     * <blockquote>
     * <p>If an <a href="https://help.aliyun.com/document_detail/63643.html">Anti-DDoS Origin</a> instance protects one or more assets that are assigned public IP addresses, you can invoke this operation to query the DDoS mitigation information of RDS Custom for SQL Server instances and the details of the associated Anti-DDoS Origin instances within the current Alibaba Cloud account. The information includes the basic DDoS mitigation thresholds, traffic scrubbing thresholds, DDoS mitigation status of the assets, instance IDs, and instance mitigation status.</p>
     * </blockquote>
     * 
     * @param request the request parameters of DescribeRCInstanceIpAddress  DescribeRCInstanceIpAddressRequest
     * @return DescribeRCInstanceIpAddressResponse
     */
    CompletableFuture<DescribeRCInstanceIpAddressResponse> describeRCInstanceIpAddress(DescribeRCInstanceIpAddressRequest request);

    /**
     * @param request the request parameters of DescribeRCInstanceTypeFamilies  DescribeRCInstanceTypeFamiliesRequest
     * @return DescribeRCInstanceTypeFamiliesResponse
     */
    CompletableFuture<DescribeRCInstanceTypeFamiliesResponse> describeRCInstanceTypeFamilies(DescribeRCInstanceTypeFamiliesRequest request);

    /**
     * @param request the request parameters of DescribeRCInstanceTypes  DescribeRCInstanceTypesRequest
     * @return DescribeRCInstanceTypesResponse
     */
    CompletableFuture<DescribeRCInstanceTypesResponse> describeRCInstanceTypes(DescribeRCInstanceTypesRequest request);

    /**
     * <b>description</b> :
     * <p>The VNC logon URL is time-sensitive and valid for 15 seconds. If the URL is not used within 15 seconds after a successful API call, it automatically expires. You must call the API operation again to obtain a new URL.</p>
     * 
     * @param request the request parameters of DescribeRCInstanceVncUrl  DescribeRCInstanceVncUrlRequest
     * @return DescribeRCInstanceVncUrlResponse
     */
    CompletableFuture<DescribeRCInstanceVncUrlResponse> describeRCInstanceVncUrl(DescribeRCInstanceVncUrlRequest request);

    /**
     * @param request the request parameters of DescribeRCInstances  DescribeRCInstancesRequest
     * @return DescribeRCInstancesResponse
     */
    CompletableFuture<DescribeRCInstancesResponse> describeRCInstances(DescribeRCInstancesRequest request);

    /**
     * @param request the request parameters of DescribeRCInvocationResults  DescribeRCInvocationResultsRequest
     * @return DescribeRCInvocationResultsResponse
     */
    CompletableFuture<DescribeRCInvocationResultsResponse> describeRCInvocationResults(DescribeRCInvocationResultsRequest request);

    /**
     * @param request the request parameters of DescribeRCMetricList  DescribeRCMetricListRequest
     * @return DescribeRCMetricListResponse
     */
    CompletableFuture<DescribeRCMetricListResponse> describeRCMetricList(DescribeRCMetricListRequest request);

    /**
     * @param request the request parameters of DescribeRCNetworkInterfaces  DescribeRCNetworkInterfacesRequest
     * @return DescribeRCNetworkInterfacesResponse
     */
    CompletableFuture<DescribeRCNetworkInterfacesResponse> describeRCNetworkInterfaces(DescribeRCNetworkInterfacesRequest request);

    /**
     * @param request the request parameters of DescribeRCNodePool  DescribeRCNodePoolRequest
     * @return DescribeRCNodePoolResponse
     */
    CompletableFuture<DescribeRCNodePoolResponse> describeRCNodePool(DescribeRCNodePoolRequest request);

    /**
     * @param request the request parameters of DescribeRCResourcesModification  DescribeRCResourcesModificationRequest
     * @return DescribeRCResourcesModificationResponse
     */
    CompletableFuture<DescribeRCResourcesModificationResponse> describeRCResourcesModification(DescribeRCResourcesModificationRequest request);

    /**
     * @param request the request parameters of DescribeRCSecurityGroupList  DescribeRCSecurityGroupListRequest
     * @return DescribeRCSecurityGroupListResponse
     */
    CompletableFuture<DescribeRCSecurityGroupListResponse> describeRCSecurityGroupList(DescribeRCSecurityGroupListRequest request);

    /**
     * @param request the request parameters of DescribeRCSecurityGroupPermission  DescribeRCSecurityGroupPermissionRequest
     * @return DescribeRCSecurityGroupPermissionResponse
     */
    CompletableFuture<DescribeRCSecurityGroupPermissionResponse> describeRCSecurityGroupPermission(DescribeRCSecurityGroupPermissionRequest request);

    /**
     * @param request the request parameters of DescribeRCSnapshots  DescribeRCSnapshotsRequest
     * @return DescribeRCSnapshotsResponse
     */
    CompletableFuture<DescribeRCSnapshotsResponse> describeRCSnapshots(DescribeRCSnapshotsRequest request);

    /**
     * @param request the request parameters of DescribeRCVCluster  DescribeRCVClusterRequest
     * @return DescribeRCVClusterResponse
     */
    CompletableFuture<DescribeRCVClusterResponse> describeRCVCluster(DescribeRCVClusterRequest request);

    /**
     * @deprecated OpenAPI DescribeRdsResourceSettings is deprecated  * @description This API operation is deprecated. You can still call this operation, but Alibaba Cloud no longer maintains it.
     * 
     * @param request the request parameters of DescribeRdsResourceSettings  DescribeRdsResourceSettingsRequest
     * @return DescribeRdsResourceSettingsResponse
     */
    @Deprecated
    CompletableFuture<DescribeRdsResourceSettingsResponse> describeRdsResourceSettings(DescribeRdsResourceSettingsRequest request);

    /**
     * <b>description</b> :
     * <h3>Applicable engines</h3>
     * <ul>
     * <li>ApsaraDB RDS for MySQL</li>
     * <li>ApsaraDB RDS for PostgreSQL</li>
     * </ul>
     * 
     * @param request the request parameters of DescribeReadDBInstanceDelay  DescribeReadDBInstanceDelayRequest
     * @return DescribeReadDBInstanceDelayResponse
     */
    CompletableFuture<DescribeReadDBInstanceDelayResponse> describeReadDBInstanceDelay(DescribeReadDBInstanceDelayRequest request);

    /**
     * <b>description</b> :
     * <h3>Applicable engines</h3>
     * <ul>
     * <li>ApsaraDB RDS for MySQL</li>
     * <li>ApsaraDB RDS for PostgreSQL</li>
     * <li>ApsaraDB RDS for SQL Server</li>
     * <li>ApsaraDB RDS for MariaDB</li>
     * </ul>
     * 
     * @param request the request parameters of DescribeRegionInfos  DescribeRegionInfosRequest
     * @return DescribeRegionInfosResponse
     */
    CompletableFuture<DescribeRegionInfosResponse> describeRegionInfos(DescribeRegionInfosRequest request);

    /**
     * <b>description</b> :
     * <h3>Supported engines</h3>
     * <ul>
     * <li>ApsaraDB RDS for MySQL</li>
     * <li>ApsaraDB RDS for PostgreSQL</li>
     * <li>ApsaraDB RDS for SQL Server</li>
     * <li>ApsaraDB RDS for MariaDB</li>
     * </ul>
     * 
     * @param request the request parameters of DescribeRegions  DescribeRegionsRequest
     * @return DescribeRegionsResponse
     */
    CompletableFuture<DescribeRegionsResponse> describeRegions(DescribeRegionsRequest request);

    /**
     * <b>description</b> :
     * <h3>Supported engines</h3>
     * <ul>
     * <li>ApsaraDB RDS for MySQL</li>
     * <li>ApsaraDB RDS for PostgreSQL</li>
     * <li>ApsaraDB RDS for SQL Server</li>
     * <li>ApsaraDB RDS for MariaDB</li>
     * </ul>
     * 
     * @param request the request parameters of DescribeRenewalPrice  DescribeRenewalPriceRequest
     * @return DescribeRenewalPriceResponse
     */
    CompletableFuture<DescribeRenewalPriceResponse> describeRenewalPrice(DescribeRenewalPriceRequest request);

    /**
     * <b>description</b> :
     * <h3>Applicable engines</h3>
     * <ul>
     * <li>ApsaraDB RDS for PostgreSQL</li>
     * </ul>
     * 
     * @param request the request parameters of DescribeReplicationLinkLogs  DescribeReplicationLinkLogsRequest
     * @return DescribeReplicationLinkLogsResponse
     */
    CompletableFuture<DescribeReplicationLinkLogsResponse> describeReplicationLinkLogs(DescribeReplicationLinkLogsRequest request);

    /**
     * @param request the request parameters of DescribeResourceDetails  DescribeResourceDetailsRequest
     * @return DescribeResourceDetailsResponse
     */
    CompletableFuture<DescribeResourceDetailsResponse> describeResourceDetails(DescribeResourceDetailsRequest request);

    /**
     * <b>description</b> :
     * <h3>Supported engines</h3>
     * <ul>
     * <li>ApsaraDB RDS for MySQL</li>
     * <li>ApsaraDB RDS for PostgreSQL</li>
     * <li>ApsaraDB RDS for SQL Server</li>
     * <li>ApsaraDB RDS for MariaDB</li>
     * </ul>
     * 
     * @param request the request parameters of DescribeResourceUsage  DescribeResourceUsageRequest
     * @return DescribeResourceUsageResponse
     */
    CompletableFuture<DescribeResourceUsageResponse> describeResourceUsage(DescribeResourceUsageRequest request);

    /**
     * <b>description</b> :
     * <p>Obtain the complete TemplateId from the current instance list. IncludeSQL and IncludeAnomalyEvidence default to false. Request sensitive information only on demand. The 7-day metrics and fact coverage are explained separately. Legacy cumulative, 30-day, or percentile fields may not be returned, and missing values are not padded with zeros. ProfileStatus and ProfileTaskId are used to read back profiling tasks. A profile is not an execution plan or verified business semantics. Dynamic profile container members may be returned as JSON strings.</p>
     * <h3>Request example</h3>
     * <p>The following is a desensitized request shape, not an actual call receipt. Replace the instance, template ID, and time window.</p>
     * <pre><code class="language-json">{
     *   &quot;Action&quot;: &quot;DescribeSQLCatalogTemplate&quot;,
     *   &quot;RegionId&quot;: &quot;cn-beijing&quot;,
     *   &quot;DBInstanceId&quot;: &quot;rm-example&quot;,
     *   &quot;TemplateId&quot;: &quot;t2_aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa&quot;
     * }
     * </code></pre>
     * 
     * @param request the request parameters of DescribeSQLCatalogTemplate  DescribeSQLCatalogTemplateRequest
     * @return DescribeSQLCatalogTemplateResponse
     */
    CompletableFuture<DescribeSQLCatalogTemplateResponse> describeSQLCatalogTemplate(DescribeSQLCatalogTemplateRequest request);

    /**
     * <b>description</b> :
     * <p>In normal mode, this operation returns the catalog facts for the last 7 calendar days, with a default page size of 100 and a maximum of 500. Based on generation and watermark interpretation, if the NextToken becomes invalid, the query restarts from the first page. When WindowAnalysis is set to true, a specified positive time window of up to 7 days is used, MaxResults ranges from 1 to 10, and NextToken, SQLType, SortOrder, and TableKeyword are prohibited. The WindowMetrics in this mode differ from the 7-day fields. Window trends select a fixed Top 5 with up to 1,000 data points. In normal mode, trends are based on existing calendar day facts, and uncovered periods cannot be padded with zeros. The SQL text is not returned by default. For details, call DescribeSQLCatalogTemplate as needed.</p>
     * <h3>Request example</h3>
     * <p>The following is a desensitized request structure, not an actual call receipt. Replace the instance ID, template ID, and time window.</p>
     * <pre><code class="language-json">{
     *   &quot;Action&quot;: &quot;DescribeSQLCatalogTemplates&quot;,
     *   &quot;RegionId&quot;: &quot;cn-beijing&quot;,
     *   &quot;DBInstanceId&quot;: &quot;rm-example&quot;
     * }
     * </code></pre>
     * 
     * @param request the request parameters of DescribeSQLCatalogTemplates  DescribeSQLCatalogTemplatesRequest
     * @return DescribeSQLCatalogTemplatesResponse
     */
    CompletableFuture<DescribeSQLCatalogTemplatesResponse> describeSQLCatalogTemplates(DescribeSQLCatalogTemplatesRequest request);

    /**
     * <b>description</b> :
     * <p>This API operation is deprecated. It can still be called, but Alibaba Cloud no longer maintains it. Use the <a href="https://help.aliyun.com/document_detail/2778837.html">DescribeSqlLogConfig</a> API operation instead.</p>
     * 
     * @param request the request parameters of DescribeSQLCollectorPolicy  DescribeSQLCollectorPolicyRequest
     * @return DescribeSQLCollectorPolicyResponse
     */
    CompletableFuture<DescribeSQLCollectorPolicyResponse> describeSQLCollectorPolicy(DescribeSQLCollectorPolicyRequest request);

    /**
     * <b>description</b> :
     * <p>This operation is deprecated. You can still call this operation, but Alibaba Cloud no longer maintains it. Use the <a href="https://help.aliyun.com/document_detail/2778837.html">DescribeSqlLogConfig</a> operation instead.</p>
     * 
     * @param request the request parameters of DescribeSQLCollectorRetention  DescribeSQLCollectorRetentionRequest
     * @return DescribeSQLCollectorRetentionResponse
     */
    CompletableFuture<DescribeSQLCollectorRetentionResponse> describeSQLCollectorRetention(DescribeSQLCollectorRetentionRequest request);

    /**
     * <b>description</b> :
     * <h3>Supported database engines</h3>
     * <ul>
     * <li>ApsaraDB RDS for MySQL</li>
     * <li>ApsaraDB RDS for PostgreSQL</li>
     * <li>ApsaraDB RDS for SQL Server<blockquote>
     * <p>Only SQL Server 2008 R2 is supported.</p>
     * </blockquote>
     * </li>
     * </ul>
     * <h3>Precautions</h3>
     * <ul>
     * <li>This operation does not support querying the SQL Explorer list for the trial edition of SQL Explorer on ApsaraDB RDS for MySQL instances.</li>
     * <li>This operation does not support querying SQL Explorer log files that are manually exported from the console. It only supports querying SQL Explorer files generated by calling the <a href="https://help.aliyun.com/document_detail/610533.html">DescribeSQLLogRecords</a> operation with the <strong>Form</strong> request parameter set to <strong>File</strong>.</li>
     * <li>Exported files are retained for only 2 days.<blockquote>
     * <p>If DAS Enterprise Edition V2 or Enterprise Edition V3 is activated and its SQL Explorer and audit features are used, exported files are retained for 7 days. You can call the <a href="https://help.aliyun.com/document_detail/2778837.html">DescribeSqlLogConfig</a> operation to query the activated Enterprise Edition information.</p>
     * </blockquote>
     * </li>
     * </ul>
     * 
     * @param request the request parameters of DescribeSQLLogFiles  DescribeSQLLogFilesRequest
     * @return DescribeSQLLogFilesResponse
     */
    CompletableFuture<DescribeSQLLogFilesResponse> describeSQLLogFiles(DescribeSQLLogFilesRequest request);

    /**
     * <b>description</b> :
     * <p>This API operation has stopped maintenance: Normal invocation of this API operation is still supported, but Alibaba Cloud no longer provides maintenance for this API operation. We recommend that you use the <a href="https://help.aliyun.com/document_detail/2360999.html">GetDasSQLLogHotData</a> operation instead.</p>
     * <h3>Precautions</h3>
     * <ul>
     * <li>You can invoke this API operation up to 1,000 times per minute per user (including the Alibaba Cloud account and Resource Access Management (RAM) users), regardless of whether the invocation succeeded or failed.</li>
     * <li>This API operation does not support querying SQL Explorer logs for the SQL Explorer trial edition of MySQL instances.</li>
     * <li>When this API operation generates an audit file (the <strong>Form</strong> request parameter is set to <strong>File</strong>), it records up to 1 million log entries and does not support filtering logs by keyword.</li>
     * </ul>
     * 
     * @param request the request parameters of DescribeSQLLogRecords  DescribeSQLLogRecordsRequest
     * @return DescribeSQLLogRecordsResponse
     */
    CompletableFuture<DescribeSQLLogRecordsResponse> describeSQLLogRecords(DescribeSQLLogRecordsRequest request);

    /**
     * <b>description</b> :
     * <h3>Supported engines</h3>
     * <ul>
     * <li>RDS MySQL</li>
     * <li>RDS PostgreSQL</li>
     * <li>RDS SQL Server</li>
     * <li>RDS MariaDB</li>
     * </ul>
     * 
     * @param request the request parameters of DescribeSQLLogReportList  DescribeSQLLogReportListRequest
     * @return DescribeSQLLogReportListResponse
     */
    CompletableFuture<DescribeSQLLogReportListResponse> describeSQLLogReportList(DescribeSQLLogReportListRequest request);

    /**
     * <b>description</b> :
     * <p>Applicable engines:</p>
     * <ul>
     * <li>SQL Server (only SQL Server 2016 and earlier versions are supported)</li>
     * </ul>
     * 
     * @param request the request parameters of DescribeSQLServerUpgradeVersions  DescribeSQLServerUpgradeVersionsRequest
     * @return DescribeSQLServerUpgradeVersionsResponse
     */
    CompletableFuture<DescribeSQLServerUpgradeVersionsResponse> describeSQLServerUpgradeVersions(DescribeSQLServerUpgradeVersionsRequest request);

    /**
     * <b>description</b> :
     * <h3>Supported engines</h3>
     * <ul>
     * <li>RDS MySQL</li>
     * </ul>
     * 
     * @param request the request parameters of DescribeSecrets  DescribeSecretsRequest
     * @return DescribeSecretsResponse
     */
    CompletableFuture<DescribeSecretsResponse> describeSecrets(DescribeSecretsRequest request);

    /**
     * <b>description</b> :
     * <h3>Supported database engines</h3>
     * <ul>
     * <li>ApsaraDB RDS for MySQL</li>
     * <li>ApsaraDB RDS for PostgreSQL</li>
     * <li>ApsaraDB RDS for SQL Server</li>
     * </ul>
     * <h3>Related documentation</h3>
     * <blockquote>
     * <p>Notice: Before you call this operation, read the related documentation to understand the prerequisites and impacts.</p>
     * </blockquote>
     * <ul>
     * <li><a href="https://help.aliyun.com/document_detail/201042.html">Configure security groups for ApsaraDB RDS for MySQL</a></li>
     * <li><a href="https://help.aliyun.com/document_detail/206310.html">Configure security groups for ApsaraDB RDS for PostgreSQL</a></li>
     * <li><a href="https://help.aliyun.com/document_detail/2392322.html">Configure security groups for ApsaraDB RDS for SQL Server</a></li>
     * </ul>
     * 
     * @param request the request parameters of DescribeSecurityGroupConfiguration  DescribeSecurityGroupConfigurationRequest
     * @return DescribeSecurityGroupConfigurationResponse
     */
    CompletableFuture<DescribeSecurityGroupConfigurationResponse> describeSecurityGroupConfiguration(DescribeSecurityGroupConfigurationRequest request);

    /**
     * <b>description</b> :
     * <h3>Supported engines</h3>
     * <ul>
     * <li>ApsaraDB RDS for PostgreSQL</li>
     * </ul>
     * 
     * @param request the request parameters of DescribeSlots  DescribeSlotsRequest
     * @return DescribeSlotsResponse
     */
    CompletableFuture<DescribeSlotsResponse> describeSlots(DescribeSlotsRequest request);

    /**
     * <b>description</b> :
     * <h3>Supported engines</h3>
     * <ul>
     * <li>RDS MySQL</li>
     * <li>RDS PostgreSQL</li>
     * <li>RDS SQL Server</li>
     * <li>RDS MariaDB</li>
     * </ul>
     * <h3>Precautions</h3>
     * <ul>
     * <li>The response parameters of this API operation are updated every minute.</li>
     * <li>A delay may occur when you call this API operation to retrieve data. Wait patiently for the response.</li>
     * <li>Starting September 1, 2024, due to the optimization of the SQL template algorithm, the value of the SQLHash field will change when you call this API operation. For more information, see <a href="https://help.aliyun.com/document_detail/2845725.html">Notice: Optimization of the SQL template algorithm for slow SQL queries</a>.</li>
     * </ul>
     * 
     * @param request the request parameters of DescribeSlowLogRecords  DescribeSlowLogRecordsRequest
     * @return DescribeSlowLogRecordsResponse
     */
    CompletableFuture<DescribeSlowLogRecordsResponse> describeSlowLogRecords(DescribeSlowLogRecordsRequest request);

    /**
     * <b>description</b> :
     * <h3>Supported engines</h3>
     * <ul>
     * <li>ApsaraDB RDS for MySQL<blockquote>
     * <p>MySQL 5.7 Basic Edition is not supported.</p>
     * </blockquote>
     * </li>
     * <li>ApsaraDB RDS for SQL Server<blockquote>
     * <p>Only SQL Server 2008 R2 is supported.</p>
     * </blockquote>
     * </li>
     * <li>ApsaraDB RDS for MariaDB</li>
     * </ul>
     * <h3>Precautions</h3>
     * <ul>
     * <li>Slow query log statistics are not collected in real time. A delay of 6 to 8 hours may occur.</li>
     * <li>If the response is empty, check whether the StartTime and EndTime parameters meet the UTC format requirements. If they do, no slow query logs exist within the specified time range.</li>
     * <li>Starting September 1, 2024, the values of the <strong>SQLHash</strong> field will change due to the optimization of the SQL template algorithm when you call this operation. For more information, see <a href="~~2845725~~">[Notice] Optimization of the SQL template algorithm</a>.
     * <a href="~~2845725~~">[Notice] Optimization of the SQL template algorithm</a>
     * <a href="https://help.aliyun.com/document_detail/2845725.html">【通知】SQL模板化算法优化</a></li>
     * </ul>
     * 
     * @param request the request parameters of DescribeSlowLogs  DescribeSlowLogsRequest
     * @return DescribeSlowLogsResponse
     */
    CompletableFuture<DescribeSlowLogsResponse> describeSlowLogs(DescribeSlowLogsRequest request);

    /**
     * <b>description</b> :
     * <h3>Supported engine</h3>
     * <p>ApsaraDB RDS for SQL Server.</p>
     * 
     * @param request the request parameters of DescribeSupportOnlineResizeDisk  DescribeSupportOnlineResizeDiskRequest
     * @return DescribeSupportOnlineResizeDiskResponse
     */
    CompletableFuture<DescribeSupportOnlineResizeDiskResponse> describeSupportOnlineResizeDisk(DescribeSupportOnlineResizeDiskRequest request);

    /**
     * <b>description</b> :
     * <h3>Supported engines</h3>
     * <ul>
     * <li>ApsaraDB RDS for MySQL</li>
     * <li>ApsaraDB RDS for PostgreSQL</li>
     * <li>ApsaraDB RDS for SQL Server</li>
     * <li>ApsaraDB RDS for MariaDB</li>
     * </ul>
     * <h3>Precautions</h3>
     * <ul>
     * <li>If you specify an instance ID, all tags of the instance are queried, and other filter conditions become invalid.</li>
     * <li>If you specify only a tag key (TagKey) but not a tag value (TagValue) when querying tags, all results that match the tag key are returned. If you specify both a tag key and a tag value, only results that match both conditions are returned.</li>
     * </ul>
     * 
     * @param request the request parameters of DescribeTags  DescribeTagsRequest
     * @return DescribeTagsResponse
     */
    CompletableFuture<DescribeTagsResponse> describeTags(DescribeTagsRequest request);

    /**
     * <b>description</b> :
     * <h3>Supported engines</h3>
     * <p>ApsaraDB RDS for SQL Server</p>
     * <blockquote>
     * <p>For ApsaraDB RDS for MySQL and ApsaraDB RDS for PostgreSQL instances, use <a href="https://help.aliyun.com/document_detail/2627863.html">DescribeHistoryTasks</a> to query tasks.</p>
     * </blockquote>
     * 
     * @param request the request parameters of DescribeTasks  DescribeTasksRequest
     * @return DescribeTasksResponse
     */
    CompletableFuture<DescribeTasksResponse> describeTasks(DescribeTasksRequest request);

    /**
     * <b>description</b> :
     * <h3>Applicable engines</h3>
     * <p>ApsaraDB RDS for MySQL
     * ApsaraDB RDS for PostgreSQL</p>
     * <h3>Related documentation</h3>
     * <blockquote>
     * <p>Notice: Before you call this operation, read the documentation to understand the prerequisites and impacts.</p>
     * </blockquote>
     * <ul>
     * <li><a href="https://help.aliyun.com/document_detail/2794383.html">Pre-check reports for ApsaraDB RDS for MySQL major engine version upgrades</a></li>
     * <li><a href="https://help.aliyun.com/document_detail/203309.html">Upgrade the major engine version of an ApsaraDB RDS for PostgreSQL instance</a></li>
     * <li><a href="https://help.aliyun.com/document_detail/218391.html">Interpret pre-check reports for ApsaraDB RDS for PostgreSQL major engine version upgrades</a></li>
     * </ul>
     * 
     * @param request the request parameters of DescribeUpgradeMajorVersionPrecheckTask  DescribeUpgradeMajorVersionPrecheckTaskRequest
     * @return DescribeUpgradeMajorVersionPrecheckTaskResponse
     */
    CompletableFuture<DescribeUpgradeMajorVersionPrecheckTaskResponse> describeUpgradeMajorVersionPrecheckTask(DescribeUpgradeMajorVersionPrecheckTaskRequest request);

    /**
     * <b>description</b> :
     * <h3>Applicable engine</h3>
     * <p>ApsaraDB RDS for PostgreSQL.</p>
     * 
     * @param request the request parameters of DescribeUpgradeMajorVersionTasks  DescribeUpgradeMajorVersionTasksRequest
     * @return DescribeUpgradeMajorVersionTasksResponse
     */
    CompletableFuture<DescribeUpgradeMajorVersionTasksResponse> describeUpgradeMajorVersionTasks(DescribeUpgradeMajorVersionTasksRequest request);

    /**
     * @param request the request parameters of DescribeVSwitchList  DescribeVSwitchListRequest
     * @return DescribeVSwitchListResponse
     */
    CompletableFuture<DescribeVSwitchListResponse> describeVSwitchList(DescribeVSwitchListRequest request);

    /**
     * <b>description</b> :
     * <h3>Supported engines</h3>
     * <ul>
     * <li>RDS MySQL</li>
     * <li>RDS PostgreSQL</li>
     * <li>RDS SQL Server</li>
     * <li>RDS MariaDB</li>
     * </ul>
     * 
     * @param request the request parameters of DescribeVSwitches  DescribeVSwitchesRequest
     * @return DescribeVSwitchesResponse
     */
    CompletableFuture<DescribeVSwitchesResponse> describeVSwitches(DescribeVSwitchesRequest request);

    /**
     * @param request the request parameters of DescribeVpcs  DescribeVpcsRequest
     * @return DescribeVpcsResponse
     */
    CompletableFuture<DescribeVpcsResponse> describeVpcs(DescribeVpcsRequest request);

    /**
     * <b>description</b> :
     * <h3>Supported engines</h3>
     * <ul>
     * <li>RDS MySQL</li>
     * <li>RDS PostgreSQL</li>
     * <li>RDS SQL Server</li>
     * </ul>
     * 
     * @param request the request parameters of DescribeWhitelistTemplate  DescribeWhitelistTemplateRequest
     * @return DescribeWhitelistTemplateResponse
     */
    CompletableFuture<DescribeWhitelistTemplateResponse> describeWhitelistTemplate(DescribeWhitelistTemplateRequest request);

    /**
     * <b>description</b> :
     * <h3>Supported engines</h3>
     * <ul>
     * <li>ApsaraDB RDS for MySQL</li>
     * <li>ApsaraDB RDS for PostgreSQL</li>
     * <li>ApsaraDB RDS for SQL Server</li>
     * </ul>
     * 
     * @param request the request parameters of DescribeWhitelistTemplateLinkedInstance  DescribeWhitelistTemplateLinkedInstanceRequest
     * @return DescribeWhitelistTemplateLinkedInstanceResponse
     */
    CompletableFuture<DescribeWhitelistTemplateLinkedInstanceResponse> describeWhitelistTemplateLinkedInstance(DescribeWhitelistTemplateLinkedInstanceRequest request);

    /**
     * @param request the request parameters of DestroyDBInstance  DestroyDBInstanceRequest
     * @return DestroyDBInstanceResponse
     */
    CompletableFuture<DestroyDBInstanceResponse> destroyDBInstance(DestroyDBInstanceRequest request);

    /**
     * <b>description</b> :
     * <h3>Supported engines</h3>
     * <ul>
     * <li>ApsaraDB RDS for MySQL</li>
     * </ul>
     * <h3>Precautions</h3>
     * <p>Only unit nodes can be removed.</p>
     * 
     * @param request the request parameters of DetachGadInstanceMember  DetachGadInstanceMemberRequest
     * @return DetachGadInstanceMemberResponse
     */
    CompletableFuture<DetachGadInstanceMemberResponse> detachGadInstanceMember(DetachGadInstanceMemberRequest request);

    /**
     * @param request the request parameters of DetachRCDisk  DetachRCDiskRequest
     * @return DetachRCDiskResponse
     */
    CompletableFuture<DetachRCDiskResponse> detachRCDisk(DetachRCDiskRequest request);

    /**
     * <b>description</b> :
     * <h3>Supported engines</h3>
     * <ul>
     * <li>RDS MySQL</li>
     * <li>RDS PostgreSQL</li>
     * <li>RDS SQL Server</li>
     * </ul>
     * 
     * @param request the request parameters of DetachWhitelistTemplateToInstance  DetachWhitelistTemplateToInstanceRequest
     * @return DetachWhitelistTemplateToInstanceResponse
     */
    CompletableFuture<DetachWhitelistTemplateToInstanceResponse> detachWhitelistTemplateToInstance(DetachWhitelistTemplateToInstanceRequest request);

    /**
     * @param request the request parameters of EnableBackupEncryption  EnableBackupEncryptionRequest
     * @return EnableBackupEncryptionResponse
     */
    CompletableFuture<EnableBackupEncryptionResponse> enableBackupEncryption(EnableBackupEncryptionRequest request);

    /**
     * @param request the request parameters of EvaluateLocalExtendDisk  EvaluateLocalExtendDiskRequest
     * @return EvaluateLocalExtendDiskResponse
     */
    CompletableFuture<EvaluateLocalExtendDiskResponse> evaluateLocalExtendDisk(EvaluateLocalExtendDiskRequest request);

    /**
     * <b>description</b> :
     * <p>Submit 1 to 100 templates of the current instance at a time. If Force is set to false and a profile already exists, the system directly returns READY. Otherwise, the operation runs as an asynchronous task. Read the Status and TaskId of each item in Tasks, and then use DescribeSQLCatalogTemplate to retrieve ProfileStatus, ProfileTaskId, and ProfileVersion. The TaskId of a profile cannot be used in DescribeTaskInfo. If a failure occurs or the response is uncertain, query the details first instead of blindly creating a new task. AI profiles serve as analytical materials and do not indicate that the SQL has been optimized or that changes can be directly executed.</p>
     * <h3>Request example</h3>
     * <p>The following is a desensitized request structure, not an actual call receipt. Replace the instance ID, template ID, and time window.</p>
     * <pre><code class="language-json">{
     *   &quot;Action&quot;: &quot;GenerateSQLCatalogProfiles&quot;,
     *   &quot;RegionId&quot;: &quot;cn-beijing&quot;,
     *   &quot;DBInstanceId&quot;: &quot;rm-example&quot;,
     *   &quot;TemplateIds&quot;: [
     *     &quot;t2_aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa&quot;
     *   ]
     * }
     * </code></pre>
     * 
     * @param request the request parameters of GenerateSQLCatalogProfiles  GenerateSQLCatalogProfilesRequest
     * @return GenerateSQLCatalogProfilesResponse
     */
    CompletableFuture<GenerateSQLCatalogProfilesResponse> generateSQLCatalogProfiles(GenerateSQLCatalogProfilesRequest request);

    /**
     * <b>description</b> :
     * <h3>Applicable engine</h3>
     * <p>ApsaraDB RDS for MySQL.</p>
     * 
     * @param request the request parameters of GetDBInstanceTopology  GetDBInstanceTopologyRequest
     * @return GetDBInstanceTopologyResponse
     */
    CompletableFuture<GetDBInstanceTopologyResponse> getDBInstanceTopology(GetDBInstanceTopologyRequest request);

    /**
     * <b>description</b> :
     * <h3>Applicable engine</h3>
     * <p>ApsaraDB RDS for MySQL.</p>
     * 
     * @param request the request parameters of GetDbProxyInstanceSsl  GetDbProxyInstanceSslRequest
     * @return GetDbProxyInstanceSslResponse
     */
    CompletableFuture<GetDbProxyInstanceSslResponse> getDbProxyInstanceSsl(GetDbProxyInstanceSslRequest request);

    /**
     * <b>description</b> :
     * <h3>Supported engines</h3>
     * <ul>
     * <li>RDS MySQL</li>
     * <li>RDS PostgreSQL</li>
     * <li>RDS SQL Server</li>
     * <li>RDS MariaDB</li>
     * </ul>
     * <h3>Related documentation</h3>
     * <blockquote>
     * <p>Notice: Before you call this operation, read the documentation carefully to fully understand the prerequisites and the impact of this operation.</notice></p>
     * </blockquote>
     * <ul>
     * <li><a href="https://help.aliyun.com/document_detail/96101.html">Modify account permissions for RDS MySQL</a></li>
     * <li><a href="https://help.aliyun.com/document_detail/95692.html">Modify account permissions for RDS SQL Server</a></li>
     * <li><a href="https://help.aliyun.com/document_detail/97134.html">Modify account permissions for RDS MariaDB</a></li>
     * <li><a href="https://help.aliyun.com/document_detail/257684.html">Account permissions for RDS PostgreSQL</a></li>
     * </ul>
     * 
     * @param request the request parameters of GrantAccountPrivilege  GrantAccountPrivilegeRequest
     * @return GrantAccountPrivilegeResponse
     */
    CompletableFuture<GrantAccountPrivilegeResponse> grantAccountPrivilege(GrantAccountPrivilegeRequest request);

    /**
     * <b>description</b> :
     * <h3>Supported engines</h3>
     * <ul>
     * <li>ApsaraDB RDS for MySQL</li>
     * <li>ApsaraDB RDS for SQL Server</li>
     * </ul>
     * <h3>Related documentation</h3>
     * <blockquote>
     * <p>Notice: Before you call this operation, read the documentation carefully to ensure that you fully understand the prerequisites and impacts.</p>
     * </blockquote>
     * <ul>
     * <li><a href="https://help.aliyun.com/document_detail/96102.html">Authorize a service account for ApsaraDB RDS for MySQL</a></li>
     * <li><a href="https://help.aliyun.com/document_detail/95693.html">Authorize a service account for ApsaraDB RDS for SQL Server</a></li>
     * </ul>
     * 
     * @param request the request parameters of GrantOperatorPermission  GrantOperatorPermissionRequest
     * @return GrantOperatorPermissionResponse
     */
    CompletableFuture<GrantOperatorPermissionResponse> grantOperatorPermission(GrantOperatorPermissionRequest request);

    /**
     * <b>description</b> :
     * <h3>Supported engines</h3>
     * <ul>
     * <li>ApsaraDB RDS for MySQL</li>
     * </ul>
     * <h3>Feature description</h3>
     * <p>A user backup is a full backup of a self-managed MySQL database. You can restore user backups to the cloud.</p>
     * <h3>Precautions</h3>
     * <p><strong>To call this operation, you must meet the following conditions:</strong></p>
     * <ul>
     * <li>You have used XtraBackup to back up the self-managed MySQL 5.7 or 8.0 database, and the backup file name ends with <code>_qp.xb</code>. For more information, see <a href="https://help.aliyun.com/document_detail/251779.html">Migrate full data from a self-managed MySQL 5.7 or 8.0 database to the cloud</a>.</li>
     * <li>You have uploaded the backup file of the self-managed MySQL 5.7 or 8.0 database to an OSS bucket in the corresponding region. For more information, see <a href="https://help.aliyun.com/document_detail/251779.html">Migrate full data from a self-managed MySQL 5.7 or 8.0 database to the cloud</a>.</li>
     * </ul>
     * 
     * @param request the request parameters of ImportUserBackupFile  ImportUserBackupFileRequest
     * @return ImportUserBackupFileResponse
     */
    CompletableFuture<ImportUserBackupFileResponse> importUserBackupFile(ImportUserBackupFileRequest request);

    /**
     * @param request the request parameters of InstallRCCloudAssistant  InstallRCCloudAssistantRequest
     * @return InstallRCCloudAssistantResponse
     */
    CompletableFuture<InstallRCCloudAssistantResponse> installRCCloudAssistant(InstallRCCloudAssistantRequest request);

    /**
     * <b>description</b> :
     * <h3>Supported engines</h3>
     * <ul>
     * <li>ApsaraDB RDS for MySQL</li>
     * <li>ApsaraDB RDS for PostgreSQL</li>
     * <li>ApsaraDB RDS for SQL Server</li>
     * <li>ApsaraDB RDS for MariaDB</li>
     * </ul>
     * 
     * @param request the request parameters of ListClasses  ListClassesRequest
     * @return ListClassesResponse
     */
    CompletableFuture<ListClassesResponse> listClasses(ListClassesRequest request);

    /**
     * <b>description</b> :
     * <p>Lists data import tasks for native replication instances.</p>
     * 
     * @param request the request parameters of ListImportTasks  ListImportTasksRequest
     * @return ListImportTasksResponse
     */
    CompletableFuture<ListImportTasksResponse> listImportTasks(ListImportTasksRequest request);

    /**
     * @param request the request parameters of ListRCVClusters  ListRCVClustersRequest
     * @return ListRCVClustersResponse
     */
    CompletableFuture<ListRCVClustersResponse> listRCVClusters(ListRCVClustersRequest request);

    /**
     * <b>description</b> :
     * <h3>Applicable engines</h3>
     * <ul>
     * <li>ApsaraDB RDS for MySQL</li>
     * <li>ApsaraDB RDS for PostgreSQL</li>
     * <li>ApsaraDB RDS for SQL Server</li>
     * <li>ApsaraDB RDS for MariaDB</li>
     * </ul>
     * 
     * @param request the request parameters of ListTagResources  ListTagResourcesRequest
     * @return ListTagResourcesResponse
     */
    CompletableFuture<ListTagResourcesResponse> listTagResources(ListTagResourcesRequest request);

    /**
     * <b>description</b> :
     * <h3>Supported engines</h3>
     * <ul>
     * <li>ApsaraDB RDS for MySQL</li>
     * </ul>
     * <h3>Description</h3>
     * <ul>
     * <li>A user backup is a full backup of a self-managed MySQL database. You can restore user backups to the cloud. For more information, see <a href="https://help.aliyun.com/document_detail/251779.html">Migrate full data from a self-managed MySQL 5.7 database to the cloud</a>.</li>
     * <li>When you call the <a href="https://help.aliyun.com/document_detail/26228.html">CreateDBInstance</a> operation to create an ApsaraDB RDS for MySQL instance for backup migration to the cloud, you can call this operation to query the user backup ID.</li>
     * <li>You can call the <a href="https://help.aliyun.com/document_detail/260266.html">ImportUserBackupFile</a> operation to import user backups to ApsaraDB RDS.</li>
     * </ul>
     * 
     * @param request the request parameters of ListUserBackupFiles  ListUserBackupFilesRequest
     * @return ListUserBackupFilesResponse
     */
    CompletableFuture<ListUserBackupFilesResponse> listUserBackupFiles(ListUserBackupFilesRequest request);

    /**
     * <b>description</b> :
     * <h3>Applicable engine</h3>
     * <p>ApsaraDB RDS for PostgreSQL</p>
     * <h3>Related feature documentation</h3>
     * <blockquote>
     * <p>Notice: Before you call this operation, read the feature documentation to understand the prerequisites and impacts.
     * <a href="https://help.aliyun.com/document_detail/147649.html">Lock an ApsaraDB RDS for PostgreSQL account</a></p>
     * </blockquote>
     * 
     * @param request the request parameters of LockAccount  LockAccountRequest
     * @return LockAccountResponse
     */
    CompletableFuture<LockAccountResponse> lockAccount(LockAccountRequest request);

    /**
     * <b>description</b> :
     * <h3>Applicable engines</h3>
     * <ul>
     * <li>ApsaraDB RDS for MySQL</li>
     * <li>ApsaraDB RDS for PostgreSQL</li>
     * <li>ApsaraDB RDS for SQL Server</li>
     * </ul>
     * <h3>Related documentation</h3>
     * <blockquote>
     * <p>Notice: Before you call this operation, carefully read the feature documentation to ensure that you fully understand the prerequisites and impacts.</notice></p>
     * </blockquote>
     * <ul>
     * <li><a href="https://help.aliyun.com/document_detail/96746.html">Migrate an ApsaraDB RDS for MySQL instance across zones</a></li>
     * <li><a href="https://help.aliyun.com/document_detail/96746.html">Migrate an ApsaraDB RDS for PostgreSQL instance across zones</a></li>
     * <li><a href="https://help.aliyun.com/document_detail/95658.html">Migrate an ApsaraDB RDS for SQL Server instance across zones</a></li>
     * </ul>
     * 
     * @param request the request parameters of MigrateConnectionToOtherZone  MigrateConnectionToOtherZoneRequest
     * @return MigrateConnectionToOtherZoneResponse
     */
    CompletableFuture<MigrateConnectionToOtherZoneResponse> migrateConnectionToOtherZone(MigrateConnectionToOtherZoneRequest request);

    /**
     * <b>description</b> :
     * <p>The dedicated cluster feature manages instances in batches in the form of clusters. You can create multiple dedicated clusters in a region. A dedicated cluster contains multiple hosts, and a host contains multiple instances. For more information, see <a href="https://help.aliyun.com/document_detail/141455.html">Dedicated cluster overview</a>.</p>
     * 
     * @param request the request parameters of MigrateDBInstance  MigrateDBInstanceRequest
     * @return MigrateDBInstanceResponse
     */
    CompletableFuture<MigrateDBInstanceResponse> migrateDBInstance(MigrateDBInstanceRequest request);

    /**
     * @param request the request parameters of MigrateDBNodes  MigrateDBNodesRequest
     * @return MigrateDBNodesResponse
     */
    CompletableFuture<MigrateDBNodesResponse> migrateDBNodes(MigrateDBNodesRequest request);

    /**
     * <b>description</b> :
     * <h3>Supported engines</h3>
     * <ul>
     * <li>RDS MySQL</li>
     * <li>RDS PostgreSQL</li>
     * </ul>
     * <h3>Related documentation</h3>
     * <blockquote>
     * <p>Notice: Before you call this operation, read the documentation carefully to fully understand the prerequisites and impacts.</p>
     * </blockquote>
     * <ul>
     * <li><a href="https://help.aliyun.com/document_detail/96117.html">Switch an ApsaraDB RDS for MySQL instance to the enhanced whitelist mode</a></li>
     * <li><a href="https://help.aliyun.com/document_detail/96767.html">Switch an ApsaraDB RDS for PostgreSQL instance to the enhanced whitelist mode</a></li>
     * </ul>
     * 
     * @param request the request parameters of MigrateSecurityIPMode  MigrateSecurityIPModeRequest
     * @return MigrateSecurityIPModeResponse
     */
    CompletableFuture<MigrateSecurityIPModeResponse> migrateSecurityIPMode(MigrateSecurityIPModeRequest request);

    /**
     * <b>description</b> :
     * <h3>Supported database engines</h3>
     * <ul>
     * <li>ApsaraDB RDS for MySQL</li>
     * <li>ApsaraDB RDS for PostgreSQL</li>
     * <li>ApsaraDB RDS for SQL Server</li>
     * </ul>
     * <h3>Related documentation</h3>
     * <blockquote>
     * <p>Notice: Before you call this operation, read the documentation to understand the prerequisites and impacts.</p>
     * </blockquote>
     * <ul>
     * <li><a href="https://help.aliyun.com/document_detail/96053.html">Migrate an ApsaraDB RDS for MySQL instance across zones</a></li>
     * <li><a href="https://help.aliyun.com/document_detail/96746.html">Migrate an ApsaraDB RDS for PostgreSQL instance across zones</a></li>
     * <li><a href="https://help.aliyun.com/document_detail/95658.html">Migrate an ApsaraDB RDS for SQL Server instance across zones</a></li>
     * </ul>
     * 
     * @param request the request parameters of MigrateToOtherZone  MigrateToOtherZoneRequest
     * @return MigrateToOtherZoneResponse
     */
    CompletableFuture<MigrateToOtherZoneResponse> migrateToOtherZone(MigrateToOtherZoneRequest request);

    /**
     * <b>description</b> :
     * <h3>Supported engines</h3>
     * <ul>
     * <li>ApsaraDB RDS for SQL Server</li>
     * </ul>
     * <h3>Related documentation</h3>
     * <blockquote>
     * <p>Notice: Before you call this operation, read the related documentation to understand the prerequisites and impacts.</p>
     * </blockquote>
     * <ul>
     * <li><a href="https://help.aliyun.com/document_detail/170734.html">Connect an ApsaraDB RDS for SQL Server instance to a self-managed AD domain</a></li>
     * </ul>
     * 
     * @param request the request parameters of ModifyADInfo  ModifyADInfoRequest
     * @return ModifyADInfoResponse
     */
    CompletableFuture<ModifyADInfoResponse> modifyADInfo(ModifyADInfoRequest request);

    /**
     * <b>description</b> :
     * <h3>Supported engines</h3>
     * <p>ApsaraDB RDS for SQL Server (Shared instances and SQL Server 2008 R2 instances are not supported)</p>
     * <blockquote>
     * <p>Before you call this operation, you must configure the account password policy for SQL Server. For more information, see <a href="https://help.aliyun.com/document_detail/2848321.html">ModifyAccountSecurityPolicy</a>.</p>
     * </blockquote>
     * <h3>Related documentation</h3>
     * <p><a href="https://help.aliyun.com/document_detail/2845728.html">Customize the account password policy for ApsaraDB RDS for SQL Server</a></p>
     * 
     * @param request the request parameters of ModifyAccountCheckPolicy  ModifyAccountCheckPolicyRequest
     * @return ModifyAccountCheckPolicyResponse
     */
    CompletableFuture<ModifyAccountCheckPolicyResponse> modifyAccountCheckPolicy(ModifyAccountCheckPolicyRequest request);

    /**
     * <b>description</b> :
     * <h3>Supported engines</h3>
     * <ul>
     * <li>ApsaraDB RDS for MySQL</li>
     * <li>ApsaraDB RDS for PostgreSQL</li>
     * <li>ApsaraDB RDS for SQL Server</li>
     * <li>ApsaraDB RDS for MariaDB</li>
     * </ul>
     * 
     * @param request the request parameters of ModifyAccountDescription  ModifyAccountDescriptionRequest
     * @return ModifyAccountDescriptionResponse
     */
    CompletableFuture<ModifyAccountDescriptionResponse> modifyAccountDescription(ModifyAccountDescriptionRequest request);

    /**
     * <b>description</b> :
     * <h2>Request description</h2>
     * <ul>
     * <li>Before you invoke this API operation, make sure that the column encryption service is enabled in the DAS Security Center.</li>
     * <li>If you receive the ColumnEncryptionErrorCode.NOT_PURCHASED error message when you invoke this API operation, go to the Database Autonomy Service (DAS) Security Center to purchase and enable the column encryption service.</li>
     * </ul>
     * 
     * @param request the request parameters of ModifyAccountMaskingPrivilege  ModifyAccountMaskingPrivilegeRequest
     * @return ModifyAccountMaskingPrivilegeResponse
     */
    CompletableFuture<ModifyAccountMaskingPrivilegeResponse> modifyAccountMaskingPrivilege(ModifyAccountMaskingPrivilegeRequest request);

    /**
     * <b>description</b> :
     * <h3>Supported DPI engine</h3>
     * <p>ApsaraDB RDS for SQL Server (shared instances and SQL Server 2008 R2 are not supported)</p>
     * <h3>Related feature documentation</h3>
     * <blockquote>
     * <p>Notice: Before you call this operation, read the feature documentation to understand the prerequisites and impacts.
     * <a href="https://help.aliyun.com/document_detail/95640.html">Custom account password policy for ApsaraDB RDS for SQL Server</a></p>
     * </blockquote>
     * 
     * @param request the request parameters of ModifyAccountSecurityPolicy  ModifyAccountSecurityPolicyRequest
     * @return ModifyAccountSecurityPolicyResponse
     */
    CompletableFuture<ModifyAccountSecurityPolicyResponse> modifyAccountSecurityPolicy(ModifyAccountSecurityPolicyRequest request);

    /**
     * <b>description</b> :
     * <h3>Supported database engines</h3>
     * <ul>
     * <li>ApsaraDB RDS for MySQL</li>
     * <li>ApsaraDB RDS for PostgreSQL</li>
     * <li>ApsaraDB RDS for SQL Server</li>
     * <li>ApsaraDB RDS for MariaDB</li>
     * </ul>
     * <h3>Related feature documentation</h3>
     * <blockquote>
     * <p>Notice: Before calling this operation, carefully read the feature documentation to ensure that you fully understand the prerequisites and impacts.</p>
     * </blockquote>
     * <ul>
     * <li><a href="https://help.aliyun.com/document_detail/129759.html">Event history for ApsaraDB RDS for MySQL</a></li>
     * <li><a href="https://help.aliyun.com/document_detail/131008.html">Event history for ApsaraDB RDS for PostgreSQL</a></li>
     * <li><a href="https://help.aliyun.com/document_detail/131013.html">Event history for ApsaraDB RDS for SQL Server</a></li>
     * <li><a href="https://help.aliyun.com/document_detail/131010.html">Event history for ApsaraDB RDS for MariaDB</a></li>
     * </ul>
     * 
     * @param request the request parameters of ModifyActionEventPolicy  ModifyActionEventPolicyRequest
     * @return ModifyActionEventPolicyResponse
     */
    CompletableFuture<ModifyActionEventPolicyResponse> modifyActionEventPolicy(ModifyActionEventPolicyRequest request);

    /**
     * <b>description</b> :
     * <h3>Supported database engines</h3>
     * <ul>
     * <li>ApsaraDB RDS for MySQL</li>
     * <li>ApsaraDB RDS for PostgreSQL</li>
     * <li>ApsaraDB RDS for SQL Server</li>
     * <li>ApsaraDB RDS for MariaDB</li>
     * </ul>
     * <h3>Related documentation</h3>
     * <blockquote>
     * <p>Notice: Before you call this operation, read the documentation to understand the prerequisites and impacts.</p>
     * </blockquote>
     * <ul>
     * <li><a href="https://help.aliyun.com/document_detail/104183.html">Scheduled events for ApsaraDB RDS for MySQL</a></li>
     * <li><a href="https://help.aliyun.com/document_detail/104452.html">Scheduled events for ApsaraDB RDS for PostgreSQL</a></li>
     * <li><a href="https://help.aliyun.com/document_detail/104451.html">Scheduled events for ApsaraDB RDS for SQL Server</a></li>
     * <li><a href="https://help.aliyun.com/document_detail/104454.html">Scheduled events for ApsaraDB RDS for MariaDB</a></li>
     * </ul>
     * 
     * @param request the request parameters of ModifyActiveOperationTasks  ModifyActiveOperationTasksRequest
     * @return ModifyActiveOperationTasksResponse
     */
    CompletableFuture<ModifyActiveOperationTasksResponse> modifyActiveOperationTasks(ModifyActiveOperationTasksRequest request);

    /**
     * <b>description</b> :
     * <h3>Supported engines</h3>
     * <ul>
     * <li>ApsaraDB RDS for MySQL</li>
     * <li>ApsaraDB RDS for PostgreSQL</li>
     * <li>ApsaraDB RDS for SQL Server</li>
     * <li>ApsaraDB RDS for MariaDB</li>
     * </ul>
     * <h3>Related feature documentation</h3>
     * <blockquote>
     * <p>Notice: Before you call this operation, carefully read the feature documentation to ensure that you fully understand the prerequisites and the impacts of the operation.</p>
     * </blockquote>
     * <ul>
     * <li><a href="https://help.aliyun.com/document_detail/98818.html">Automatic backup policy settings for ApsaraDB RDS for MySQL</a></li>
     * <li><a href="https://help.aliyun.com/document_detail/96772.html">Automatic backup policy settings for ApsaraDB RDS for PostgreSQL</a></li>
     * <li><a href="https://help.aliyun.com/document_detail/95717.html">Automatic backup policy settings for ApsaraDB RDS for SQL Server</a></li>
     * <li><a href="https://help.aliyun.com/document_detail/97147.html">Automatic backup policy settings for ApsaraDB RDS for MariaDB</a></li>
     * </ul>
     * 
     * @param request the request parameters of ModifyBackupPolicy  ModifyBackupPolicyRequest
     * @return ModifyBackupPolicyResponse
     */
    CompletableFuture<ModifyBackupPolicyResponse> modifyBackupPolicy(ModifyBackupPolicyRequest request);

    /**
     * <b>description</b> :
     * <h3>Supported engines</h3>
     * <p>ApsaraDB RDS for SQL Server</p>
     * <h3>Related feature documentation</h3>
     * <blockquote>
     * <p>Notice: Before you call this operation, read the feature documentation carefully to fully understand the prerequisites and impacts.
     * <a href="https://help.aliyun.com/document_detail/95717.html">Manually back up ApsaraDB RDS for SQL Server data</a></p>
     * </blockquote>
     * 
     * @param request the request parameters of ModifyBackupSetExpireTime  ModifyBackupSetExpireTimeRequest
     * @return ModifyBackupSetExpireTimeResponse
     */
    CompletableFuture<ModifyBackupSetExpireTimeResponse> modifyBackupSetExpireTime(ModifyBackupSetExpireTimeRequest request);

    /**
     * <b>description</b> :
     * <h3>Supported engine</h3>
     * <p>ApsaraDB RDS for SQL Server</p>
     * <h3>Related documentation</h3>
     * <blockquote>
     * <p>Notice: Before you call this operation, read the related documentation to fully understand the prerequisites and impacts of this operation.
     * <a href="https://help.aliyun.com/document_detail/95700.html">Modify the character set collation and time zone</a></p>
     * </blockquote>
     * 
     * @param request the request parameters of ModifyCollationTimeZone  ModifyCollationTimeZoneRequest
     * @return ModifyCollationTimeZoneResponse
     */
    CompletableFuture<ModifyCollationTimeZoneResponse> modifyCollationTimeZone(ModifyCollationTimeZoneRequest request);

    /**
     * <b>description</b> :
     * <h3>Applicable engine</h3>
     * <p>ApsaraDB RDS for PostgreSQL</p>
     * <h3>Related feature documentation</h3>
     * <p><a href="https://help.aliyun.com/document_detail/2928780.html">Provisioned Serverless</a></p>
     * 
     * @param request the request parameters of ModifyComputeBurstConfig  ModifyComputeBurstConfigRequest
     * @return ModifyComputeBurstConfigResponse
     */
    CompletableFuture<ModifyComputeBurstConfigResponse> modifyComputeBurstConfig(ModifyComputeBurstConfigRequest request);

    /**
     * @param request the request parameters of ModifyCustinsResource  ModifyCustinsResourceRequest
     * @return ModifyCustinsResourceResponse
     */
    CompletableFuture<ModifyCustinsResourceResponse> modifyCustinsResource(ModifyCustinsResourceRequest request);

    /**
     * <b>description</b> :
     * <h3>Applicable engines</h3>
     * <ul>
     * <li>ApsaraDB RDS for MySQL</li>
     * <li>ApsaraDB RDS for PostgreSQL</li>
     * <li>ApsaraDB RDS for SQL Server</li>
     * <li>ApsaraDB RDS for MariaDB</li>
     * </ul>
     * 
     * @param request the request parameters of ModifyDBDescription  ModifyDBDescriptionRequest
     * @return ModifyDBDescriptionResponse
     */
    CompletableFuture<ModifyDBDescriptionResponse> modifyDBDescription(ModifyDBDescriptionRequest request);

    /**
     * @param request the request parameters of ModifyDBInstance  ModifyDBInstanceRequest
     * @return ModifyDBInstanceResponse
     */
    CompletableFuture<ModifyDBInstanceResponse> modifyDBInstance(ModifyDBInstanceRequest request);

    /**
     * <b>description</b> :
     * <h3>Supported engines</h3>
     * <ul>
     * <li>ApsaraDB RDS for MySQL</li>
     * <li>ApsaraDB RDS for PostgreSQL</li>
     * <li>ApsaraDB RDS for SQL Server</li>
     * </ul>
     * <h3>Related documentation</h3>
     * <blockquote>
     * <p>Notice: Before you call this operation, carefully read the documentation to fully understand the prerequisites and impacts.</p>
     * </blockquote>
     * <ul>
     * <li><a href="https://help.aliyun.com/document_detail/96059.html">Modify the automatic upgrade settings for ApsaraDB RDS for MySQL</a></li>
     * <li><a href="https://help.aliyun.com/document_detail/146895.html">Modify the automatic upgrade settings for ApsaraDB RDS for PostgreSQL</a></li>
     * <li><a href="https://help.aliyun.com/document_detail/213582.html">Modify the automatic upgrade settings for ApsaraDB RDS for SQL Server</a></li>
     * </ul>
     * 
     * @param request the request parameters of ModifyDBInstanceAutoUpgradeMinorVersion  ModifyDBInstanceAutoUpgradeMinorVersionRequest
     * @return ModifyDBInstanceAutoUpgradeMinorVersionResponse
     */
    CompletableFuture<ModifyDBInstanceAutoUpgradeMinorVersionResponse> modifyDBInstanceAutoUpgradeMinorVersion(ModifyDBInstanceAutoUpgradeMinorVersionRequest request);

    /**
     * <b>description</b> :
     * <h2>Request description</h2>
     * <ul>
     * <li>Before you invoke this operation, make sure that the column encryption service is enabled in the DAS Security Center to encrypt columns.</li>
     * <li>If you receive an error message when invoking this operation, go to the Database Autonomy Service (DAS) Security Center to purchase and enable the column encryption service to encrypt columns.</li>
     * </ul>
     * 
     * @param request the request parameters of ModifyDBInstanceCLS  ModifyDBInstanceCLSRequest
     * @return ModifyDBInstanceCLSResponse
     */
    CompletableFuture<ModifyDBInstanceCLSResponse> modifyDBInstanceCLS(ModifyDBInstanceCLSRequest request);

    /**
     * <b>description</b> :
     * <h3>Supported engines</h3>
     * <ul>
     * <li>ApsaraDB RDS for PostgreSQL</li>
     * <li>ApsaraDB RDS for SQL Server<blockquote>
     * <p>Supported configuration items include <a href="https://help.aliyun.com/document_detail/2398301.html">PgBouncer for ApsaraDB RDS for PostgreSQL</a>, <a href="https://help.aliyun.com/document_detail/124822.html">cloud disk encryption for ApsaraDB RDS for PostgreSQL</a>, and <a href="https://help.aliyun.com/document_detail/135391.html">cloud disk encryption for ApsaraDB RDS for SQL Server</a>&lt;props=&quot;china&quot;&gt;, <a href="https://help.aliyun.com/document_detail/2618484.html">simple recovery model for ApsaraDB RDS for SQL Server</a>, and <a href="https://help.aliyun.com/document_detail/95645.html">error log cleanup for ApsaraDB RDS for SQL Server</a>.</p>
     * </blockquote>
     * </li>
     * </ul>
     * 
     * @param request the request parameters of ModifyDBInstanceConfig  ModifyDBInstanceConfigRequest
     * @return ModifyDBInstanceConfigResponse
     */
    CompletableFuture<ModifyDBInstanceConfigResponse> modifyDBInstanceConfig(ModifyDBInstanceConfigRequest request);

    /**
     * <b>description</b> :
     * <h3>Supported database engines</h3>
     * <ul>
     * <li>ApsaraDB RDS for MySQL</li>
     * <li>ApsaraDB RDS for PostgreSQL</li>
     * <li>ApsaraDB RDS for SQL Server</li>
     * <li>ApsaraDB RDS for MariaDB</li>
     * </ul>
     * <h3>Related documentation</h3>
     * <blockquote>
     * <p>Notice: Before you call this operation, read the feature documentation carefully to fully understand the prerequisites and impacts.</p>
     * </blockquote>
     * <ul>
     * <li><a href="https://help.aliyun.com/document_detail/96163.html">Modify the endpoint and port of an ApsaraDB RDS for MySQL instance</a></li>
     * <li><a href="https://help.aliyun.com/document_detail/96788.html">Modify the endpoint and port of an ApsaraDB RDS for PostgreSQL instance</a></li>
     * <li><a href="https://help.aliyun.com/document_detail/95740.html">Modify the endpoint and port of an ApsaraDB RDS for SQL Server instance</a></li>
     * <li><a href="https://help.aliyun.com/document_detail/97157.html">Modify the endpoint and port of an ApsaraDB RDS for MariaDB instance</a></li>
     * </ul>
     * 
     * @param request the request parameters of ModifyDBInstanceConnectionString  ModifyDBInstanceConnectionStringRequest
     * @return ModifyDBInstanceConnectionStringResponse
     */
    CompletableFuture<ModifyDBInstanceConnectionStringResponse> modifyDBInstanceConnectionString(ModifyDBInstanceConnectionStringRequest request);

    /**
     * <b>description</b> :
     * <h3>Supported engines</h3>
     * <ul>
     * <li>ApsaraDB RDS for MySQL</li>
     * </ul>
     * <h3>Related documentation</h3>
     * <blockquote>
     * <p>Notice: Before you call this operation, read the documentation to understand the prerequisites and impacts.</p>
     * </blockquote>
     * <ul>
     * <li><a href="https://help.aliyun.com/document_detail/96056.html">Delayed replication for read-only instances</a></li>
     * </ul>
     * 
     * @param request the request parameters of ModifyDBInstanceDelayedReplicationTime  ModifyDBInstanceDelayedReplicationTimeRequest
     * @return ModifyDBInstanceDelayedReplicationTimeResponse
     */
    CompletableFuture<ModifyDBInstanceDelayedReplicationTimeResponse> modifyDBInstanceDelayedReplicationTime(ModifyDBInstanceDelayedReplicationTimeRequest request);

    /**
     * <b>description</b> :
     * <h3>Supported database engines</h3>
     * <ul>
     * <li>ApsaraDB RDS for MySQL</li>
     * <li>ApsaraDB RDS for PostgreSQL</li>
     * <li>ApsaraDB RDS for SQL Server</li>
     * <li>ApsaraDB RDS for MariaDB</li>
     * </ul>
     * <h3>Related documentation</h3>
     * <blockquote>
     * <p>Notice: Before you call this operation, read the documentation carefully to fully understand the prerequisites and the impacts of this operation.</p>
     * </blockquote>
     * <ul>
     * <li><a href="https://help.aliyun.com/document_detail/414512.html">Enable and disable release protection for an ApsaraDB RDS for MySQL instance</a></li>
     * <li><a href="https://help.aliyun.com/document_detail/471512.html">Enable and disable release protection for an ApsaraDB RDS for PostgreSQL instance</a></li>
     * <li><a href="https://help.aliyun.com/document_detail/416209.html">Enable and disable release protection for an ApsaraDB RDS for SQL Server instance</a></li>
     * <li><a href="https://help.aliyun.com/document_detail/414512.html">Enable and disable release protection for an ApsaraDB RDS for MariaDB instance</a></li>
     * </ul>
     * 
     * @param request the request parameters of ModifyDBInstanceDeletionProtection  ModifyDBInstanceDeletionProtectionRequest
     * @return ModifyDBInstanceDeletionProtectionResponse
     */
    CompletableFuture<ModifyDBInstanceDeletionProtectionResponse> modifyDBInstanceDeletionProtection(ModifyDBInstanceDeletionProtectionRequest request);

    /**
     * <b>description</b> :
     * <h3>Supported engines</h3>
     * <ul>
     * <li>ApsaraDB RDS for MySQL</li>
     * <li>ApsaraDB RDS for PostgreSQL</li>
     * <li>ApsaraDB RDS for SQL Server</li>
     * <li>ApsaraDB RDS for MariaDB</li>
     * </ul>
     * 
     * @param request the request parameters of ModifyDBInstanceDescription  ModifyDBInstanceDescriptionRequest
     * @return ModifyDBInstanceDescriptionResponse
     */
    CompletableFuture<ModifyDBInstanceDescriptionResponse> modifyDBInstanceDescription(ModifyDBInstanceDescriptionRequest request);

    /**
     * <b>description</b> :
     * <h3>Supported engines</h3>
     * <p>&lt;props=&quot;china&quot;&gt;</p>
     * <ul>
     * <li>ApsaraDB RDS for MySQL</li>
     * <li>ApsaraDB RDS for PostgreSQL
     * &lt;props=&quot;intl&quot;&gt;ApsaraDB RDS for MySQL</li>
     * </ul>
     * 
     * @param request the request parameters of ModifyDBInstanceEndpoint  ModifyDBInstanceEndpointRequest
     * @return ModifyDBInstanceEndpointResponse
     */
    CompletableFuture<ModifyDBInstanceEndpointResponse> modifyDBInstanceEndpoint(ModifyDBInstanceEndpointRequest request);

    /**
     * <b>description</b> :
     * <h3>Supported database engines</h3>
     * <p>&lt;props=&quot;china&quot;&gt;</p>
     * <ul>
     * <li>ApsaraDB RDS for MySQL</li>
     * <li>ApsaraDB RDS for PostgreSQL
     * &lt;props=&quot;intl&quot;&gt;ApsaraDB RDS for MySQL</li>
     * </ul>
     * <h3>Precautions</h3>
     * <ul>
     * <li>You can modify the endpoint, including the connection strings and ports for both public and internal networks, as well as the VPC, vSwitch, and IP address for the internal network connection.</li>
     * <li>When modifying the endpoint, VpcId and VSwitchId must be treated as a pair. For an internal endpoint, you cannot specify VpcId, VSwitchId, and PrivateIpAddress at the same time as ConnectionStringPrefix and Port. However, you must specify at least one of these parameters.</li>
     * </ul>
     * 
     * @param request the request parameters of ModifyDBInstanceEndpointAddress  ModifyDBInstanceEndpointAddressRequest
     * @return ModifyDBInstanceEndpointAddressResponse
     */
    CompletableFuture<ModifyDBInstanceEndpointAddressResponse> modifyDBInstanceEndpointAddress(ModifyDBInstanceEndpointAddressRequest request);

    /**
     * <b>description</b> :
     * <h3>Supported engines</h3>
     * <ul>
     * <li>ApsaraDB RDS for MySQL</li>
     * <li>ApsaraDB RDS for PostgreSQL</li>
     * </ul>
     * <h3>Related documentation</h3>
     * <blockquote>
     * <p>Notice: Before you call this operation, read the documentation carefully to fully understand the prerequisites and the impact of this operation.</p>
     * </blockquote>
     * <ul>
     * <li><a href="https://help.aliyun.com/document_detail/96055.html">Modify the data replication mode of an ApsaraDB RDS for MySQL instance</a></li>
     * <li><a href="https://help.aliyun.com/document_detail/151265.html">Modify the data replication mode of an ApsaraDB RDS for PostgreSQL instance</a></li>
     * </ul>
     * 
     * @param request the request parameters of ModifyDBInstanceHAConfig  ModifyDBInstanceHAConfigRequest
     * @return ModifyDBInstanceHAConfigResponse
     */
    CompletableFuture<ModifyDBInstanceHAConfigResponse> modifyDBInstanceHAConfig(ModifyDBInstanceHAConfigRequest request);

    /**
     * <b>description</b> :
     * <h3>Supported engines</h3>
     * <ul>
     * <li>RDS MySQL</li>
     * <li>RDS PostgreSQL</li>
     * <li>RDS SQL Server</li>
     * <li>RDS MariaDB</li>
     * </ul>
     * <h3>Related documentation</h3>
     * <blockquote>
     * <p>Notice: Before you call this operation, read the related documentation to ensure that you fully understand the prerequisites and impacts.</p>
     * </blockquote>
     * <ul>
     * <li><a href="https://help.aliyun.com/document_detail/96052.html">Set the maintenance window for an ApsaraDB RDS for MySQL instance</a></li>
     * <li><a href="https://help.aliyun.com/document_detail/96799.html">Set the maintenance window for an ApsaraDB RDS for PostgreSQL instance</a></li>
     * <li><a href="https://help.aliyun.com/document_detail/95657.html">Set the maintenance window for an ApsaraDB RDS for SQL Server instance</a></li>
     * <li><a href="https://help.aliyun.com/document_detail/97473.html">Set the maintenance window for an ApsaraDB RDS for MariaDB instance</a></li>
     * </ul>
     * 
     * @param request the request parameters of ModifyDBInstanceMaintainTime  ModifyDBInstanceMaintainTimeRequest
     * @return ModifyDBInstanceMaintainTimeResponse
     */
    CompletableFuture<ModifyDBInstanceMaintainTimeResponse> modifyDBInstanceMaintainTime(ModifyDBInstanceMaintainTimeRequest request);

    /**
     * <b>description</b> :
     * <h3>Applicable engine</h3>
     * <ul>
     * <li>ApsaraDB RDS for PostgreSQL</li>
     * </ul>
     * <h3>Related documentation</h3>
     * <blockquote>
     * <p>Notice: Before you call this operation, read the documentation carefully to ensure that you fully understand the prerequisites and impacts.
     * <a href="https://help.aliyun.com/document_detail/299200.html">Enhanced monitoring</a>.</p>
     * </blockquote>
     * 
     * @param request the request parameters of ModifyDBInstanceMetrics  ModifyDBInstanceMetricsRequest
     * @return ModifyDBInstanceMetricsResponse
     */
    CompletableFuture<ModifyDBInstanceMetricsResponse> modifyDBInstanceMetrics(ModifyDBInstanceMetricsRequest request);

    /**
     * <b>description</b> :
     * <h3>Supported engines</h3>
     * <ul>
     * <li>ApsaraDB RDS for MySQL</li>
     * <li>ApsaraDB RDS for SQL Server</li>
     * </ul>
     * <h3>Precautions</h3>
     * <p>Second-level monitoring for ApsaraDB RDS for MySQL incurs additional fees. Make sure that you fully understand the <a href="https://help.aliyun.com/document_detail/45020.html">billing methods and pricing</a> of ApsaraDB RDS before you call this operation.</p>
     * <h3>Related feature documentation</h3>
     * <blockquote>
     * <p>Notice: Before you call this operation, carefully read the feature documentation to ensure that you fully understand the prerequisites and the impacts of the operation.</p>
     * </blockquote>
     * <ul>
     * <li><a href="https://help.aliyun.com/document_detail/96112.html">Set the monitoring frequency for ApsaraDB RDS for MySQL</a></li>
     * <li><a href="https://help.aliyun.com/document_detail/95710.html">Set the monitoring frequency for ApsaraDB RDS for SQL Server</a></li>
     * </ul>
     * 
     * @param request the request parameters of ModifyDBInstanceMonitor  ModifyDBInstanceMonitorRequest
     * @return ModifyDBInstanceMonitorResponse
     */
    CompletableFuture<ModifyDBInstanceMonitorResponse> modifyDBInstanceMonitor(ModifyDBInstanceMonitorRequest request);

    /**
     * <b>description</b> :
     * <h3>Applicable engines</h3>
     * <ul>
     * <li>RDS MySQL</li>
     * <li>RDS SQL Server</li>
     * </ul>
     * <h3>Related documentation</h3>
     * <ul>
     * <li><a href="https://help.aliyun.com/document_detail/96110.html">Temporary hybrid access solution for RDS MySQL</a></li>
     * <li><a href="https://help.aliyun.com/document_detail/95708.html">Temporary hybrid access solution for RDS SQL Server</a></li>
     * </ul>
     * 
     * @param request the request parameters of ModifyDBInstanceNetworkExpireTime  ModifyDBInstanceNetworkExpireTimeRequest
     * @return ModifyDBInstanceNetworkExpireTimeResponse
     */
    CompletableFuture<ModifyDBInstanceNetworkExpireTimeResponse> modifyDBInstanceNetworkExpireTime(ModifyDBInstanceNetworkExpireTimeRequest request);

    /**
     * <b>description</b> :
     * <h3>Supported database engines</h3>
     * <ul>
     * <li>ApsaraDB RDS for MySQL</li>
     * <li>ApsaraDB RDS for PostgreSQL</li>
     * <li>ApsaraDB RDS for SQL Server</li>
     * </ul>
     * <h3>Related documentation</h3>
     * <blockquote>
     * <p>Notice: Before you call this operation, read the related documentation to understand the prerequisites and impacts.</p>
     * </blockquote>
     * <ul>
     * <li><a href="https://help.aliyun.com/document_detail/96109.html">Change the network type of an ApsaraDB RDS for MySQL instance</a></li>
     * <li><a href="https://help.aliyun.com/document_detail/96761.html">Change the network type of an ApsaraDB RDS for PostgreSQL instance</a></li>
     * <li><a href="https://help.aliyun.com/document_detail/95707.html">Change the network type of an ApsaraDB RDS for SQL Server instance</a></li>
     * </ul>
     * 
     * @param request the request parameters of ModifyDBInstanceNetworkType  ModifyDBInstanceNetworkTypeRequest
     * @return ModifyDBInstanceNetworkTypeResponse
     */
    CompletableFuture<ModifyDBInstanceNetworkTypeResponse> modifyDBInstanceNetworkType(ModifyDBInstanceNetworkTypeRequest request);

    /**
     * <b>description</b> :
     * <h3>Supported engines</h3>
     * <ul>
     * <li>RDS MySQL</li>
     * <li>RDS PostgreSQL</li>
     * <li>RDS SQL Server</li>
     * <li>RDS MariaDB</li>
     * </ul>
     * <h3>Related feature documentation</h3>
     * <blockquote>
     * <p>Warning: This API operation involves billing changes. After the conversion, the instance is billed on a subscription basis. Estimate the costs in advance and carefully read the related feature documentation before proceeding.</p>
     * </blockquote>
     * <ul>
     * <li><a href="https://help.aliyun.com/document_detail/96048.html">Change the billing method of an RDS MySQL instance from pay-as-you-go to subscription</a></li>
     * <li><a href="https://help.aliyun.com/document_detail/96743.html">Change the billing method of an RDS PostgreSQL instance from pay-as-you-go to subscription</a></li>
     * <li><a href="https://help.aliyun.com/document_detail/95631.html">Change the billing method of an RDS SQL Server instance from pay-as-you-go to subscription</a></li>
     * <li><a href="https://help.aliyun.com/document_detail/97120.html">Change the billing method of an RDS MariaDB instance from pay-as-you-go to subscription</a></li>
     * </ul>
     * 
     * @param request the request parameters of ModifyDBInstancePayType  ModifyDBInstancePayTypeRequest
     * @return ModifyDBInstancePayTypeResponse
     */
    CompletableFuture<ModifyDBInstancePayTypeResponse> modifyDBInstancePayType(ModifyDBInstancePayTypeRequest request);

    /**
     * <b>description</b> :
     * <p>An ApsaraDB RDS for MySQL instance that has the native replication feature enabled must meet the following requirements:</p>
     * <ul>
     * <li>DPI engine version: MySQL 5.7</li>
     * <li>Edition: Basic Edition</li>
     * <li>Billing method: pay-as-you-go or subscription</li>
     * <li>Milvus version: 20240930 or later
     * For more information about native replication, see <a href="https://help.aliyun.com/document_detail/2856530.html">Native replication for ApsaraDB RDS</a>.</li>
     * </ul>
     * 
     * @param request the request parameters of ModifyDBInstanceReplicationSwitch  ModifyDBInstanceReplicationSwitchRequest
     * @return ModifyDBInstanceReplicationSwitchResponse
     */
    CompletableFuture<ModifyDBInstanceReplicationSwitchResponse> modifyDBInstanceReplicationSwitch(ModifyDBInstanceReplicationSwitchRequest request);

    /**
     * <b>description</b> :
     * <h3>Supported database engines</h3>
     * <ul>
     * <li>ApsaraDB RDS for MySQL</li>
     * <li>ApsaraDB RDS for PostgreSQL</li>
     * <li>ApsaraDB RDS for SQL Server</li>
     * </ul>
     * <h3>Related documentation</h3>
     * <blockquote>
     * <p>Notice: Before calling this operation, carefully read the feature documentation to ensure that you fully understand the prerequisites and the impacts of this operation.</p>
     * </blockquote>
     * <ul>
     * <li><a href="https://help.aliyun.com/document_detail/96120.html">Settings for Secure Sockets Layer (SSL) encryption in ApsaraDB RDS for MySQL</a></li>
     * <li><a href="https://help.aliyun.com/document_detail/229517.html">Settings for Secure Sockets Layer (SSL) encryption in ApsaraDB RDS for PostgreSQL</a></li>
     * <li><a href="https://help.aliyun.com/document_detail/95715.html">Settings for Secure Sockets Layer (SSL) encryption in ApsaraDB RDS for SQL Server</a></li>
     * </ul>
     * 
     * @param request the request parameters of ModifyDBInstanceSSL  ModifyDBInstanceSSLRequest
     * @return ModifyDBInstanceSSLResponse
     */
    CompletableFuture<ModifyDBInstanceSSLResponse> modifyDBInstanceSSL(ModifyDBInstanceSSLRequest request);

    /**
     * <b>description</b> :
     * <h3>Supported engines</h3>
     * <p>ApsaraDB RDS for SQL Server</p>
     * <h3>Related documentation</h3>
     * <p><a href="https://help.aliyun.com/document_detail/2392322.html">Configure security group rules for ApsaraDB RDS for SQL Server</a></p>
     * 
     * @param request the request parameters of ModifyDBInstanceSecurityGroupRule  ModifyDBInstanceSecurityGroupRuleRequest
     * @return ModifyDBInstanceSecurityGroupRuleResponse
     */
    CompletableFuture<ModifyDBInstanceSecurityGroupRuleResponse> modifyDBInstanceSecurityGroupRule(ModifyDBInstanceSecurityGroupRuleRequest request);

    /**
     * <b>description</b> :
     * <h3>Supported engines</h3>
     * <ul>
     * <li>ApsaraDB RDS for MySQL</li>
     * <li>ApsaraDB RDS for PostgreSQL</li>
     * <li>ApsaraDB RDS for SQL Server</li>
     * <li>ApsaraDB RDS for MariaDB</li>
     * </ul>
     * <h3>Billing</h3>
     * <p>This API operation involves <a href="https://help.aliyun.com/document_detail/57178.html">specification change fees</a>. Read the relevant feature documentation before you proceed.</p>
     * <h3>Related feature documentation</h3>
     * <ul>
     * <li><a href="https://help.aliyun.com/document_detail/96061.html">Change the specifications of an ApsaraDB RDS for MySQL instance</a></li>
     * <li><a href="https://help.aliyun.com/document_detail/96750.html">Change the specifications of an ApsaraDB RDS for PostgreSQL instance</a></li>
     * <li><a href="https://help.aliyun.com/document_detail/95665.html">Change the specifications of an ApsaraDB RDS for SQL Server instance</a></li>
     * <li><a href="https://help.aliyun.com/document_detail/97129.html">Change the specifications of an ApsaraDB RDS for MariaDB instance</a></li>
     * </ul>
     * 
     * @param request the request parameters of ModifyDBInstanceSpec  ModifyDBInstanceSpecRequest
     * @return ModifyDBInstanceSpecResponse
     */
    CompletableFuture<ModifyDBInstanceSpecResponse> modifyDBInstanceSpec(ModifyDBInstanceSpecRequest request);

    /**
     * <b>description</b> :
     * <h3>Supported engines</h3>
     * <ul>
     * <li>RDS MySQL</li>
     * <li>RDS PostgreSQL</li>
     * <li>RDS SQL Server</li>
     * </ul>
     * <h3>Related documentation</h3>
     * <blockquote>
     * <p>Notice: Before you call this operation, read the documentation carefully to fully understand the prerequisites and impacts.</notice></p>
     * </blockquote>
     * <ul>
     * <li><a href="https://help.aliyun.com/document_detail/96121.html">Configure TDE for ApsaraDB RDS for MySQL</a></li>
     * <li><a href="https://help.aliyun.com/document_detail/465652.html">Configure TDE for ApsaraDB RDS for PostgreSQL</a></li>
     * <li><a href="https://help.aliyun.com/document_detail/95716.html">Configure TDE for ApsaraDB RDS for SQL Server</a></li>
     * </ul>
     * 
     * @param request the request parameters of ModifyDBInstanceTDE  ModifyDBInstanceTDERequest
     * @return ModifyDBInstanceTDEResponse
     */
    CompletableFuture<ModifyDBInstanceTDEResponse> modifyDBInstanceTDE(ModifyDBInstanceTDERequest request);

    /**
     * <b>description</b> :
     * <h3>Applicable engines</h3>
     * <ul>
     * <li>ApsaraDB RDS for MySQL</li>
     * </ul>
     * <h3>Related documentation</h3>
     * <blockquote>
     * <p>Notice: Before you call this operation, read the feature documentation carefully to ensure that you fully understand the prerequisites and the impacts of the operation.</p>
     * </blockquote>
     * <ul>
     * <li><a href="https://help.aliyun.com/document_detail/2998661.html">Vector storage for ApsaraDB RDS for MySQL</a></li>
     * </ul>
     * 
     * @param request the request parameters of ModifyDBInstanceVectorSupportStatus  ModifyDBInstanceVectorSupportStatusRequest
     * @return ModifyDBInstanceVectorSupportStatusResponse
     */
    CompletableFuture<ModifyDBInstanceVectorSupportStatusResponse> modifyDBInstanceVectorSupportStatus(ModifyDBInstanceVectorSupportStatusRequest request);

    /**
     * <b>description</b> :
     * <h3>Supported engines</h3>
     * <ul>
     * <li>ApsaraDB RDS for MySQL</li>
     * </ul>
     * <h3>Related documentation</h3>
     * <p> <a href="https://help.aliyun.com/document_detail/2627998.html">Modify node configurations</a></p>
     * <blockquote>
     * <p>Warning: This API operation incurs fees. Read the related documentation carefully before you proceed.</p>
     * </blockquote>
     * 
     * @param request the request parameters of ModifyDBNode  ModifyDBNodeRequest
     * @return ModifyDBNodeResponse
     */
    CompletableFuture<ModifyDBNodeResponse> modifyDBNode(ModifyDBNodeRequest request);

    /**
     * <b>description</b> :
     * <h3>Supported DPI engines</h3>
     * <ul>
     * <li>ApsaraDB RDS for MySQL</li>
     * <li>ApsaraDB RDS for PostgreSQL<blockquote>
     * <p>Starting from October 17, 2023, ApsaraDB RDS for MySQL Cluster Edition gradually provides a free dedicated proxy service with one proxy node in each unit. For details, see <a href="https://help.aliyun.com/document_detail/2555466.html">Free dedicated proxy service with one proxy node for ApsaraDB RDS for MySQL Cluster Edition</a>.</p>
     * </blockquote>
     * </li>
     * </ul>
     * <h3>Related documentation</h3>
     * <blockquote>
     * <p>Notice: Before you invoke this operation, read the feature documentation carefully to fully understand the prerequisites and the impacts of this operation.</p>
     * </blockquote>
     * <ul>
     * <li><a href="https://help.aliyun.com/document_detail/197456.html">Enable database proxy for ApsaraDB RDS for MySQL</a></li>
     * <li><a href="https://help.aliyun.com/document_detail/418272.html">Enable database proxy for ApsaraDB RDS for PostgreSQL</a></li>
     * </ul>
     * 
     * @param request the request parameters of ModifyDBProxy  ModifyDBProxyRequest
     * @return ModifyDBProxyResponse
     */
    CompletableFuture<ModifyDBProxyResponse> modifyDBProxy(ModifyDBProxyRequest request);

    /**
     * <b>description</b> :
     * <h3>Supported engines</h3>
     * <ul>
     * <li>ApsaraDB RDS for MySQL</li>
     * <li>ApsaraDB RDS for PostgreSQL</li>
     * </ul>
     * <h3>Related documentation</h3>
     * <blockquote>
     * <p>Notice: Before you call this operation, carefully read the feature documentation to ensure that you fully understand the prerequisites and the impacts of this operation.</notice></p>
     * </blockquote>
     * <ul>
     * <li><a href="https://help.aliyun.com/document_detail/2621331.html">Configure the access policy for the database proxy endpoint of an ApsaraDB RDS for MySQL instance</a></li>
     * <li><a href="https://help.aliyun.com/document_detail/418273.html">Configure the access policy for the database proxy endpoint of an ApsaraDB RDS for PostgreSQL instance</a></li>
     * </ul>
     * 
     * @param request the request parameters of ModifyDBProxyEndpoint  ModifyDBProxyEndpointRequest
     * @return ModifyDBProxyEndpointResponse
     */
    CompletableFuture<ModifyDBProxyEndpointResponse> modifyDBProxyEndpoint(ModifyDBProxyEndpointRequest request);

    /**
     * <b>description</b> :
     * <h3>Supported database engines</h3>
     * <ul>
     * <li>ApsaraDB RDS for MySQL</li>
     * <li>ApsaraDB RDS for PostgreSQL</li>
     * </ul>
     * <h3>Related documentation</h3>
     * <blockquote>
     * <p>Notice: Before you call this operation, read the feature documentation to fully understand the prerequisites and impacts.</notice></p>
     * </blockquote>
     * <ul>
     * <li><a href="https://help.aliyun.com/document_detail/184921.html">Configure the database proxy endpoint for ApsaraDB RDS for MySQL</a></li>
     * <li><a href="https://help.aliyun.com/document_detail/418274.html">Configure the database proxy endpoint for ApsaraDB RDS for PostgreSQL</a></li>
     * </ul>
     * 
     * @param request the request parameters of ModifyDBProxyEndpointAddress  ModifyDBProxyEndpointAddressRequest
     * @return ModifyDBProxyEndpointAddressResponse
     */
    CompletableFuture<ModifyDBProxyEndpointAddressResponse> modifyDBProxyEndpointAddress(ModifyDBProxyEndpointAddressRequest request);

    /**
     * <b>description</b> :
     * <h3>Supported engines</h3>
     * <ul>
     * <li>ApsaraDB RDS for MySQL</li>
     * <li>ApsaraDB RDS for PostgreSQL<blockquote>
     * <p>Starting from October 17, 2023, ApsaraDB RDS for MySQL Cluster Edition gradually provides a free dedicated dedicated proxy service with one proxy instance across regions. For more information, see <a href="https://help.aliyun.com/document_detail/2555466.html">Free dedicated dedicated proxy service with one proxy instance for ApsaraDB RDS for MySQL Cluster Edition</a>.</p>
     * </blockquote>
     * </li>
     * </ul>
     * 
     * @param request the request parameters of ModifyDBProxyInstance  ModifyDBProxyInstanceRequest
     * @return ModifyDBProxyInstanceResponse
     */
    CompletableFuture<ModifyDBProxyInstanceResponse> modifyDBProxyInstance(ModifyDBProxyInstanceRequest request);

    /**
     * <b>description</b> :
     * <h3>Supported engines</h3>
     * <p>ApsaraDB RDS for SQL Server</p>
     * <h3>Related documentation</h3>
     * <blockquote>
     * <p>Notice: Before you call this operation, read the documentation to fully understand the prerequisites and the impacts of this operation.
     * <a href="https://help.aliyun.com/document_detail/124321.html">Set the distributed transaction whitelist</a></p>
     * </blockquote>
     * 
     * @param request the request parameters of ModifyDTCSecurityIpHostsForSQLServer  ModifyDTCSecurityIpHostsForSQLServerRequest
     * @return ModifyDTCSecurityIpHostsForSQLServerResponse
     */
    CompletableFuture<ModifyDTCSecurityIpHostsForSQLServerResponse> modifyDTCSecurityIpHostsForSQLServer(ModifyDTCSecurityIpHostsForSQLServerRequest request);

    /**
     * <b>description</b> :
     * <h3>Supported engines</h3>
     * <p>&lt;props=&quot;china&quot;&gt;</p>
     * <ul>
     * <li>ApsaraDB RDS for MySQL</li>
     * <li>ApsaraDB RDS for PostgreSQL</li>
     * <li>ApsaraDB RDS for SQL Server
     * &lt;props=&quot;intl&quot;&gt;</li>
     * <li>ApsaraDB RDS for MySQL</li>
     * <li>ApsaraDB RDS for PostgreSQL</li>
     * </ul>
     * <h3>Related documentation</h3>
     * <blockquote>
     * <p>Notice: Before you call this operation, read the documentation carefully to fully understand the prerequisites and impacts.
     * &lt;props=&quot;china&quot;&gt;</p>
     * </blockquote>
     * <ul>
     * <li><a href="https://help.aliyun.com/document_detail/173826.html">Automatic storage expansion for ApsaraDB RDS for MySQL</a></li>
     * <li><a href="https://help.aliyun.com/document_detail/432496.html">Automatic storage expansion for ApsaraDB RDS for PostgreSQL</a></li>
     * <li><a href="https://help.aliyun.com/document_detail/2573613.html">Automatic storage expansion for ApsaraDB RDS for SQL Server</a>
     * &lt;props=&quot;intl&quot;&gt;</li>
     * <li><a href="https://help.aliyun.com/document_detail/173826.html">Automatic storage expansion for ApsaraDB RDS for MySQL</a></li>
     * <li><a href="https://help.aliyun.com/document_detail/432496.html">Automatic storage expansion for ApsaraDB RDS for PostgreSQL</a></li>
     * </ul>
     * 
     * @param request the request parameters of ModifyDasInstanceConfig  ModifyDasInstanceConfigRequest
     * @return ModifyDasInstanceConfigResponse
     */
    CompletableFuture<ModifyDasInstanceConfigResponse> modifyDasInstanceConfig(ModifyDasInstanceConfigRequest request);

    /**
     * <b>description</b> :
     * <h3>Supported engines</h3>
     * <ul>
     * <li>ApsaraDB RDS for SQL Server</li>
     * </ul>
     * <h3>Related feature documentation</h3>
     * <p>This operation supports the following features: <a href="https://help.aliyun.com/document_detail/2401398.html">Modify the attributes of an SQL Server database</a> and <a href="https://help.aliyun.com/document_detail/2767189.html">Archive cloud disk data to OSS</a>. Before you use the data archiving to OSS feature by calling this operation, you must enable the data archiving feature in the console.</p>
     * <blockquote>
     * <p>Notice: Before you call this operation, read the feature documentation carefully to fully understand the prerequisites and the impacts of the operation.</p>
     * </blockquote>
     * 
     * @param request the request parameters of ModifyDatabaseConfig  ModifyDatabaseConfigRequest
     * @return ModifyDatabaseConfigResponse
     */
    CompletableFuture<ModifyDatabaseConfigResponse> modifyDatabaseConfig(ModifyDatabaseConfigRequest request);

    /**
     * <b>description</b> :
     * <h3>Supported database engine</h3>
     * <p>ApsaraDB RDS for MySQL</p>
     * <h3>Related feature documentation</h3>
     * <blockquote>
     * <p>Notice: Before you call this operation, read the feature documentation to understand the prerequisites and impacts.</notice>
     * <a href="https://help.aliyun.com/document_detail/188164.html">Configure database proxy SSL encryption for ApsaraDB RDS for MySQL</a></p>
     * </blockquote>
     * 
     * @param request the request parameters of ModifyDbProxyInstanceSsl  ModifyDbProxyInstanceSslRequest
     * @return ModifyDbProxyInstanceSslResponse
     */
    CompletableFuture<ModifyDbProxyInstanceSslResponse> modifyDbProxyInstanceSsl(ModifyDbProxyInstanceSslRequest request);

    /**
     * @param request the request parameters of ModifyEventInfo  ModifyEventInfoRequest
     * @return ModifyEventInfoResponse
     */
    CompletableFuture<ModifyEventInfoResponse> modifyEventInfo(ModifyEventInfoRequest request);

    /**
     * <b>description</b> :
     * <h3>Supported engines</h3>
     * <ul>
     * <li>ApsaraDB RDS for MySQL</li>
     * <li>ApsaraDB RDS for PostgreSQL</li>
     * <li>ApsaraDB RDS for SQL Server</li>
     * <li>ApsaraDB RDS for MariaDB</li>
     * </ul>
     * <h3>Related feature documentation</h3>
     * <blockquote>
     * <p>Notice: Before you call this operation, read the feature documentation carefully to fully understand the prerequisites and the impacts of this operation.
     * <a href="https://help.aliyun.com/document_detail/207467.html">What is the availability detection method</a>.</p>
     * </blockquote>
     * 
     * @param request the request parameters of ModifyHADiagnoseConfig  ModifyHADiagnoseConfigRequest
     * @return ModifyHADiagnoseConfigResponse
     */
    CompletableFuture<ModifyHADiagnoseConfigResponse> modifyHADiagnoseConfig(ModifyHADiagnoseConfigRequest request);

    /**
     * <b>description</b> :
     * <h3>Supported engines</h3>
     * <ul>
     * <li>ApsaraDB RDS for MySQL</li>
     * <li>ApsaraDB RDS for PostgreSQL</li>
     * <li>ApsaraDB RDS for SQL Server</li>
     * <li>ApsaraDB RDS for MariaDB</li>
     * </ul>
     * <h3>Related documentation</h3>
     * <blockquote>
     * <p>Notice: Before you call this operation, carefully read the feature documentation to ensure that you fully understand the prerequisites and the impacts of this operation.</p>
     * </blockquote>
     * <ul>
     * <li><a href="https://help.aliyun.com/document_detail/96054.html">Automatic primary/secondary switchover for ApsaraDB RDS for MySQL</a></li>
     * <li><a href="https://help.aliyun.com/document_detail/96747.html">Automatic primary/secondary switchover for ApsaraDB RDS for PostgreSQL</a></li>
     * <li><a href="https://help.aliyun.com/document_detail/95659.html">Automatic primary/secondary switchover for ApsaraDB RDS for SQL Server</a></li>
     * <li><a href="https://help.aliyun.com/document_detail/97127.html">Automatic primary/secondary switchover for ApsaraDB RDS for MariaDB</a></li>
     * </ul>
     * 
     * @param request the request parameters of ModifyHASwitchConfig  ModifyHASwitchConfigRequest
     * @return ModifyHASwitchConfigResponse
     */
    CompletableFuture<ModifyHASwitchConfigResponse> modifyHASwitchConfig(ModifyHASwitchConfigRequest request);

    /**
     * <b>description</b> :
     * <p>Modifies the data import task for an ApsaraDB RDS for MySQL instance that uses native replication.</p>
     * 
     * @param request the request parameters of ModifyImportTask  ModifyImportTaskRequest
     * @return ModifyImportTaskResponse
     */
    CompletableFuture<ModifyImportTaskResponse> modifyImportTask(ModifyImportTaskRequest request);

    /**
     * <b>description</b> :
     * <h3>Supported engines</h3>
     * <ul>
     * <li>ApsaraDB RDS for MySQL</li>
     * <li>ApsaraDB RDS for PostgreSQL</li>
     * <li>ApsaraDB RDS for SQL Server</li>
     * <li>ApsaraDB RDS for MariaDB</li>
     * </ul>
     * <h3>Related documentation</h3>
     * <blockquote>
     * <p>Warning: This API operation involves fees. Read the related documentation carefully before you call this operation.</warning></p>
     * </blockquote>
     * <ul>
     * <li><a href="https://help.aliyun.com/document_detail/96049.html">Auto-renewal for ApsaraDB RDS for MySQL</a></li>
     * <li><a href="https://help.aliyun.com/document_detail/96740.html">Auto-renewal for ApsaraDB RDS for PostgreSQL</a></li>
     * <li><a href="https://help.aliyun.com/document_detail/95635.html">Auto-renewal for ApsaraDB RDS for SQL Server</a></li>
     * <li><a href="https://help.aliyun.com/document_detail/97121.html">Auto-renewal for ApsaraDB RDS for MariaDB</a></li>
     * </ul>
     * 
     * @param request the request parameters of ModifyInstanceAutoRenewalAttribute  ModifyInstanceAutoRenewalAttributeRequest
     * @return ModifyInstanceAutoRenewalAttributeResponse
     */
    CompletableFuture<ModifyInstanceAutoRenewalAttributeResponse> modifyInstanceAutoRenewalAttribute(ModifyInstanceAutoRenewalAttributeRequest request);

    /**
     * <b>description</b> :
     * <h3>Supported database engines</h3>
     * <ul>
     * <li>ApsaraDB RDS for MySQL instances with local SSDs</li>
     * <li>ApsaraDB RDS for PostgreSQL</li>
     * <li>ApsaraDB RDS for SQL Server<blockquote>
     * <p>For ApsaraDB RDS for MySQL cloud disk instances, you can modify cross-region backup policies only in the console. This API operation is not supported.</p>
     * </blockquote>
     * </li>
     * </ul>
     * <h3>Related documentation</h3>
     * <blockquote>
     * <p>Notice: Before you call this operation, carefully read the feature documentation to ensure that you fully understand the prerequisites and the impacts of the operation.</p>
     * </blockquote>
     * <ul>
     * <li><a href="https://help.aliyun.com/document_detail/120824.html">Cross-region backup for ApsaraDB RDS for MySQL</a></li>
     * <li><a href="https://help.aliyun.com/document_detail/206671.html">Cross-region backup for ApsaraDB RDS for PostgreSQL</a></li>
     * <li><a href="https://help.aliyun.com/document_detail/187923.html">Cross-region backup for ApsaraDB RDS for SQL Server</a></li>
     * </ul>
     * 
     * @param request the request parameters of ModifyInstanceCrossBackupPolicy  ModifyInstanceCrossBackupPolicyRequest
     * @return ModifyInstanceCrossBackupPolicyResponse
     */
    CompletableFuture<ModifyInstanceCrossBackupPolicyResponse> modifyInstanceCrossBackupPolicy(ModifyInstanceCrossBackupPolicyRequest request);

    /**
     * <b>description</b> :
     * <p>Enabling or disabling SQL analysis and modifying the log retention period are asynchronous operations. A returned TaskId or PENDING status indicates that the request has been accepted. Call DescribeTaskInfo to query the task progress. After the task is completed, call DescribeIntelligentAuditConfigs to verify the configuration.
     * When you enable the feature through the API for the first time, the default retention period is 7 days if AuditRetentionDays is omitted. The console preselects 30 days in the pop-up window. When you modify an existing configuration, omitting this parameter retains the original settings. Before enabling the feature, confirm the billing method. The actual fees are subject to the bill. After the service is disabled, the handling of existing logs is subject to the product rules.</p>
     * <h3>Request example</h3>
     * <p>The following is a desensitized request shape, not an actual call receipt. Replace the instance ID, template ID, and time window.</p>
     * <pre><code class="language-json">{
     *   &quot;Action&quot;: &quot;ModifyIntelligentAudit&quot;,
     *   &quot;DBInstanceName&quot;: &quot;rm-example&quot;,
     *   &quot;AuditSwitch&quot;: &quot;enable&quot;
     * }
     * </code></pre>
     * 
     * @param request the request parameters of ModifyIntelligentAudit  ModifyIntelligentAuditRequest
     * @return ModifyIntelligentAuditResponse
     */
    CompletableFuture<ModifyIntelligentAuditResponse> modifyIntelligentAudit(ModifyIntelligentAuditRequest request);

    /**
     * <b>description</b> :
     * <h2>Request description</h2>
     * <ul>
     * <li>Before you invoke this operation, make sure that the Cloud Hardware Security Module (CloudHSM) column encryption feature is enabled in the DAS Security Center.</li>
     * <li>If you receive the error message ColumnEncryptionErrorCode.NOT_PURCHASED when invoking this operation, go to the Database Autonomy Service (DAS) Security Center to purchase and enable the Cloud Hardware Security Module (CloudHSM) column encryption feature.</li>
     * </ul>
     * 
     * @param request the request parameters of ModifyMaskingRules  ModifyMaskingRulesRequest
     * @return ModifyMaskingRulesResponse
     */
    CompletableFuture<ModifyMaskingRulesResponse> modifyMaskingRules(ModifyMaskingRulesRequest request);

    /**
     * <b>description</b> :
     * <h3>Supported engines</h3>
     * <p>ApsaraDB RDS for PostgreSQL</p>
     * <h3>Related documentation</h3>
     * <blockquote>
     * <p>Notice: Before you call this operation, carefully read the feature documentation to ensure that you fully understand the prerequisites and the impacts of the operation.</p>
     * </blockquote>
     * <ul>
     * <li><a href="https://help.aliyun.com/document_detail/349288.html">Connect an ApsaraDB RDS for PostgreSQL instance to a self-managed domain</a></li>
     * <li><a href="https://www.postgresql.org/docs/11/auth-pg-hba-conf.html">Introduction to PostgreSQL pg_hba.conf</a></li>
     * </ul>
     * 
     * @param request the request parameters of ModifyPGHbaConfig  ModifyPGHbaConfigRequest
     * @return ModifyPGHbaConfigResponse
     */
    CompletableFuture<ModifyPGHbaConfigResponse> modifyPGHbaConfig(ModifyPGHbaConfigRequest request);

    /**
     * <b>description</b> :
     * <h3>Supported engines</h3>
     * <ul>
     * <li>RDS MySQL</li>
     * <li>RDS PostgreSQL</li>
     * <li>RDS SQL Server</li>
     * <li>RDS MariaDB</li>
     * </ul>
     * <h3>Related documentation</h3>
     * <blockquote>
     * <p>Notice: Before you call this operation, read the documentation carefully to fully understand the prerequisites and the impacts of this operation.</notice></p>
     * </blockquote>
     * <ul>
     * <li><a href="https://help.aliyun.com/document_detail/96063.html">Configure the parameters of an RDS MySQL instance</a></li>
     * <li><a href="https://help.aliyun.com/document_detail/96751.html">Configure the parameters of an RDS PostgreSQL instance</a></li>
     * <li><a href="https://help.aliyun.com/document_detail/95667.html">Configure the parameters of an RDS SQL Server instance</a></li>
     * <li><a href="https://help.aliyun.com/document_detail/97130.html">Configure the parameters of an RDS MariaDB instance</a></li>
     * </ul>
     * 
     * @param request the request parameters of ModifyParameter  ModifyParameterRequest
     * @return ModifyParameterResponse
     */
    CompletableFuture<ModifyParameterResponse> modifyParameter(ModifyParameterRequest request);

    /**
     * <b>description</b> :
     * <h3>Supported engines</h3>
     * <ul>
     * <li>ApsaraDB RDS for MySQL</li>
     * <li>ApsaraDB RDS for PostgreSQL</li>
     * </ul>
     * <h3>Related documentation</h3>
     * <blockquote>
     * <p>Notice: Before you call this operation, carefully read the feature documentation to ensure that you fully understand the prerequisites and the impacts of this operation.</p>
     * </blockquote>
     * <ul>
     * <li><a href="https://help.aliyun.com/document_detail/130565.html">Use parameter templates in ApsaraDB RDS for MySQL</a></li>
     * <li><a href="https://help.aliyun.com/document_detail/457176.html">Use parameter templates in ApsaraDB RDS for PostgreSQL</a></li>
     * </ul>
     * 
     * @param request the request parameters of ModifyParameterGroup  ModifyParameterGroupRequest
     * @return ModifyParameterGroupResponse
     */
    CompletableFuture<ModifyParameterGroupResponse> modifyParameterGroup(ModifyParameterGroupRequest request);

    /**
     * <b>description</b> :
     * <h3>Applicable engines</h3>
     * <ul>
     * <li>ApsaraDB RDS for MySQL</li>
     * <li>ApsaraDB RDS for PostgreSQL</li>
     * </ul>
     * <h3>Related feature documentation</h3>
     * <blockquote>
     * <p>Notice: Before you call this operation, carefully read the feature documentation to ensure that you fully understand the prerequisites and the impacts of the operation.</p>
     * </blockquote>
     * <ul>
     * <li><a href="https://help.aliyun.com/document_detail/96063.html">Set the parameters of an ApsaraDB RDS for MySQL instance</a></li>
     * <li><a href="https://help.aliyun.com/document_detail/96751.html">Set the parameters of an ApsaraDB RDS for PostgreSQL instance</a></li>
     * </ul>
     * 
     * @param request the request parameters of ModifyParameterTimedScheduleTask  ModifyParameterTimedScheduleTaskRequest
     * @return ModifyParameterTimedScheduleTaskResponse
     */
    CompletableFuture<ModifyParameterTimedScheduleTaskResponse> modifyParameterTimedScheduleTask(ModifyParameterTimedScheduleTaskRequest request);

    /**
     * @param request the request parameters of ModifyRCDeploymentSetAttribute  ModifyRCDeploymentSetAttributeRequest
     * @return ModifyRCDeploymentSetAttributeResponse
     */
    CompletableFuture<ModifyRCDeploymentSetAttributeResponse> modifyRCDeploymentSetAttribute(ModifyRCDeploymentSetAttributeRequest request);

    /**
     * <b>description</b> :
     * <p>You can modify the attributes of a block storage device, such as its name, description, and release behavior with the instance, by specifying the DiskId parameter.</p>
     * 
     * @param request the request parameters of ModifyRCDiskAttribute  ModifyRCDiskAttributeRequest
     * @return ModifyRCDiskAttributeResponse
     */
    CompletableFuture<ModifyRCDiskAttributeResponse> modifyRCDiskAttribute(ModifyRCDiskAttributeRequest request);

    /**
     * @param request the request parameters of ModifyRCDiskChargeType  ModifyRCDiskChargeTypeRequest
     * @return ModifyRCDiskChargeTypeResponse
     */
    CompletableFuture<ModifyRCDiskChargeTypeResponse> modifyRCDiskChargeType(ModifyRCDiskChargeTypeRequest request);

    /**
     * <b>description</b> :
     * <blockquote>
     * <p>Notice: To minimize the impact on your business, perform Upgrade/Downgrade operations during off-peak hours.
     * When you invoke this operation, take note of the following items:</p>
     * </blockquote>
     * <ul>
     * <li>You can upgrade or downgrade the performance level (PL) of an ESSD, but you cannot downgrade it to PL0.</li>
     * <li>The ESSD must be in the In_Use or Available state.</li>
     * <li>If the ESSD is attached to an instance, the instance must be in the Running or Stopped state. The instance cannot be expired or have overdue payments.</li>
     * <li>The performance level (PL) of an ESSD is limited by its capacity. If you cannot upgrade the performance level (PL), expand the capacity and try again.</li>
     * </ul>
     * 
     * @param request the request parameters of ModifyRCDiskSpec  ModifyRCDiskSpecRequest
     * @return ModifyRCDiskSpecResponse
     */
    CompletableFuture<ModifyRCDiskSpecResponse> modifyRCDiskSpec(ModifyRCDiskSpecRequest request);

    /**
     * @param request the request parameters of ModifyRCElasticScaling  ModifyRCElasticScalingRequest
     * @return ModifyRCElasticScalingResponse
     */
    CompletableFuture<ModifyRCElasticScalingResponse> modifyRCElasticScaling(ModifyRCElasticScalingRequest request);

    /**
     * <b>description</b> :
     * <p>Before you call this operation, make sure that you fully understand the billing methods, pricing, and refund rules for downgrades of ApsaraDB RDS Custom instances.
     * When you call this operation, take note of the following items:</p>
     * <ul>
     * <li>You cannot change the instance type of an expired instance. You can try again after you renew the instance.</li>
     * <li>Only <strong>Standard Edition cloud disk instances</strong> support instance type changes.</li>
     * <li>When you upgrade or downgrade the instance type, take note of the following items:<ul>
     * <li>The instance must be in the <strong>Running</strong> or <strong>Stopped</strong> state.</li>
     * <li>The price difference for the downgrade is refunded to your original payment method. Vouchers that have been used are not refunded.</li>
     * </ul>
     * </li>
     * <li>Before you change the instance type or system cloud disk type, call the DescribeRCResourcesModification operation to query the available inventory in the destination zone.</li>
     * </ul>
     * 
     * @param request the request parameters of ModifyRCInstance  ModifyRCInstanceRequest
     * @return ModifyRCInstanceResponse
     */
    CompletableFuture<ModifyRCInstanceResponse> modifyRCInstance(ModifyRCInstanceRequest request);

    /**
     * @param request the request parameters of ModifyRCInstanceAttribute  ModifyRCInstanceAttributeRequest
     * @return ModifyRCInstanceAttributeResponse
     */
    CompletableFuture<ModifyRCInstanceAttributeResponse> modifyRCInstanceAttribute(ModifyRCInstanceAttributeRequest request);

    /**
     * <b>description</b> :
     * <h3>Precautions</h3>
     * <ul>
     * <li>Before you call this operation, make sure that you fully understand the billing methods and pricing of ApsaraDB RDS Custom, including subscription and pay-as-you-go.</li>
     * <li>Make sure that the target instance is in the <strong>Running</strong> or <strong>Stopped</strong> state, and your account has no overdue payments.</li>
     * <li>Make sure that the cloud disk is in the <strong>In_use</strong> state, and its billing method has not been modified in the last 15 minutes.</li>
     * <li>After you change the billing method, automatic deduction is enabled by default. Make sure that your account balance is sufficient. Otherwise, an abnormal order is generated, and you can only void the order.</li>
     * </ul>
     * <h3>Before you begin</h3>
     * <p>Refer to the corresponding feature documentation:</p>
     * <ul>
     * <li><a href="https://help.aliyun.com/document_detail/2878542.html">Change the billing method of an instance</a></li>
     * <li><a href="https://help.aliyun.com/document_detail/2878547.html">Change the billing method of a cloud disk</a></li>
     * </ul>
     * 
     * @param request the request parameters of ModifyRCInstanceChargeType  ModifyRCInstanceChargeTypeRequest
     * @return ModifyRCInstanceChargeTypeResponse
     */
    CompletableFuture<ModifyRCInstanceChargeTypeResponse> modifyRCInstanceChargeType(ModifyRCInstanceChargeTypeRequest request);

    /**
     * @param request the request parameters of ModifyRCInstanceDescription  ModifyRCInstanceDescriptionRequest
     * @return ModifyRCInstanceDescriptionResponse
     */
    CompletableFuture<ModifyRCInstanceDescriptionResponse> modifyRCInstanceDescription(ModifyRCInstanceDescriptionRequest request);

    /**
     * @param request the request parameters of ModifyRCInstanceKeyPair  ModifyRCInstanceKeyPairRequest
     * @return ModifyRCInstanceKeyPairResponse
     */
    CompletableFuture<ModifyRCInstanceKeyPairResponse> modifyRCInstanceKeyPair(ModifyRCInstanceKeyPairRequest request);

    /**
     * @param request the request parameters of ModifyRCInstanceNetworkSpec  ModifyRCInstanceNetworkSpecRequest
     * @return ModifyRCInstanceNetworkSpecResponse
     */
    CompletableFuture<ModifyRCInstanceNetworkSpecResponse> modifyRCInstanceNetworkSpec(ModifyRCInstanceNetworkSpecRequest request);

    /**
     * @param request the request parameters of ModifyRCInstanceVpcAttribute  ModifyRCInstanceVpcAttributeRequest
     * @return ModifyRCInstanceVpcAttributeResponse
     */
    CompletableFuture<ModifyRCInstanceVpcAttributeResponse> modifyRCInstanceVpcAttribute(ModifyRCInstanceVpcAttributeRequest request);

    /**
     * @param request the request parameters of ModifyRCSecurityGroupPermission  ModifyRCSecurityGroupPermissionRequest
     * @return ModifyRCSecurityGroupPermissionResponse
     */
    CompletableFuture<ModifyRCSecurityGroupPermissionResponse> modifyRCSecurityGroupPermission(ModifyRCSecurityGroupPermissionRequest request);

    /**
     * @param request the request parameters of ModifyRCVCluster  ModifyRCVClusterRequest
     * @return ModifyRCVClusterResponse
     */
    CompletableFuture<ModifyRCVClusterResponse> modifyRCVCluster(ModifyRCVClusterRequest request);

    /**
     * <b>description</b> :
     * <h3>Supported engines</h3>
     * <ul>
     * <li>ApsaraDB RDS for MySQL</li>
     * <li>ApsaraDB RDS for SQL Server</li>
     * </ul>
     * <h3>Before you begin</h3>
     * <p>When you invoke this operation, the instance must be active and meet the following requirements. Otherwise, the operation will fail:</p>
     * <ul>
     * <li>The MySQL instance uses the shared database proxy.</li>
     * <li>Read/write splitting is enabled for the MySQL instance.</li>
     * <li>The instance runs one of the following editions:<ul>
     * <li>MySQL 5.7 high availability series (with local SSDs)</li>
     * <li>MySQL 5.6</li>
     * <li>SQL Server Cluster Edition</li>
     * </ul>
     * </li>
     * </ul>
     * 
     * @param request the request parameters of ModifyReadWriteSplittingConnection  ModifyReadWriteSplittingConnectionRequest
     * @return ModifyReadWriteSplittingConnectionResponse
     */
    CompletableFuture<ModifyReadWriteSplittingConnectionResponse> modifyReadWriteSplittingConnection(ModifyReadWriteSplittingConnectionRequest request);

    /**
     * <b>description</b> :
     * <h3>Supported engines</h3>
     * <p>ApsaraDB RDS for MySQL</p>
     * <h3>Related documentation</h3>
     * <blockquote>
     * <p>Notice: Before you call this operation, read the documentation to understand the prerequisites and impacts.
     * <a href="https://help.aliyun.com/document_detail/96056.html">Delayed replication for ApsaraDB RDS for MySQL read-only instances</a></p>
     * </blockquote>
     * 
     * @param request the request parameters of ModifyReadonlyInstanceDelayReplicationTime  ModifyReadonlyInstanceDelayReplicationTimeRequest
     * @return ModifyReadonlyInstanceDelayReplicationTimeResponse
     */
    CompletableFuture<ModifyReadonlyInstanceDelayReplicationTimeResponse> modifyReadonlyInstanceDelayReplicationTime(ModifyReadonlyInstanceDelayReplicationTimeRequest request);

    /**
     * <b>description</b> :
     * <h3>Supported engines</h3>
     * <ul>
     * <li>ApsaraDB RDS for MySQL</li>
     * <li>ApsaraDB RDS for PostgreSQL</li>
     * <li>ApsaraDB RDS for SQL Server</li>
     * <li>ApsaraDB RDS for MariaDB</li>
     * </ul>
     * <h3>Related documentation</h3>
     * <blockquote>
     * <p>Notice: Before you call this operation, read the documentation carefully to fully understand the prerequisites and impacts.
     * <a href="https://help.aliyun.com/document_detail/94487.html">Transfer resources across resource groups</a></p>
     * </blockquote>
     * 
     * @param request the request parameters of ModifyResourceGroup  ModifyResourceGroupRequest
     * @return ModifyResourceGroupResponse
     */
    CompletableFuture<ModifyResourceGroupResponse> modifyResourceGroup(ModifyResourceGroupRequest request);

    /**
     * <b>description</b> :
     * <p>TemplateId, ManualProfile, Tags, and ExpectedProfileVersion are all required. Set ManualProfile to {} to clear the manual profile, and set Tags to [] to clear tags. A maximum of 20 tags are allowed. Each tag must be 1 to 64 UTF-8 bytes in length. The manual profile can be up to 16,384 UTF-8 bytes in length. Use the non-negative version that was recently read. If a conflict occurs, read the details first. A READY status indicates that the task is complete, while PROCESSING indicates that you still need to read the status back. Do not consider the modification complete simply because a TaskId is returned, and do not blindly overwrite modifications made by others with a new version.</p>
     * <h3>Request example</h3>
     * <p>The following is a desensitized request structure, not an actual call receipt. Replace the instance ID, template ID, and time window.</p>
     * <pre><code class="language-json">{
     *   &quot;Action&quot;: &quot;ModifySQLCatalogProfile&quot;,
     *   &quot;RegionId&quot;: &quot;cn-beijing&quot;,
     *   &quot;DBInstanceId&quot;: &quot;rm-example&quot;,
     *   &quot;TemplateId&quot;: &quot;t2_aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa&quot;,
     *   &quot;ManualProfile&quot;: {},
     *   &quot;Tags&quot;: [],
     *   &quot;ExpectedProfileVersion&quot;: 1
     * }
     * </code></pre>
     * 
     * @param request the request parameters of ModifySQLCatalogProfile  ModifySQLCatalogProfileRequest
     * @return ModifySQLCatalogProfileResponse
     */
    CompletableFuture<ModifySQLCatalogProfileResponse> modifySQLCatalogProfile(ModifySQLCatalogProfileRequest request);

    /**
     * <b>description</b> :
     * <p>This operation is deprecated. You can still call this operation, but Alibaba Cloud no longer maintains it. Use the <a href="https://help.aliyun.com/document_detail/2778835.html">ModifySqlLogConfig</a> operation instead.</p>
     * 
     * @param request the request parameters of ModifySQLCollectorPolicy  ModifySQLCollectorPolicyRequest
     * @return ModifySQLCollectorPolicyResponse
     */
    CompletableFuture<ModifySQLCollectorPolicyResponse> modifySQLCollectorPolicy(ModifySQLCollectorPolicyRequest request);

    /**
     * <b>description</b> :
     * <p>This operation is deprecated. You can still call this operation, but Alibaba Cloud no longer maintains it. Use the <a href="https://help.aliyun.com/document_detail/2778835.html">ModifySqlLogConfig</a> operation instead.</p>
     * 
     * @param request the request parameters of ModifySQLCollectorRetention  ModifySQLCollectorRetentionRequest
     * @return ModifySQLCollectorRetentionResponse
     */
    CompletableFuture<ModifySQLCollectorRetentionResponse> modifySQLCollectorRetention(ModifySQLCollectorRetentionRequest request);

    /**
     * <b>description</b> :
     * <h3>Supported engines</h3>
     * <ul>
     * <li>ApsaraDB RDS for MySQL</li>
     * <li>ApsaraDB RDS for PostgreSQL</li>
     * <li>ApsaraDB RDS for SQL Server</li>
     * </ul>
     * <h3>Related feature documentation</h3>
     * <blockquote>
     * <p>Notice: Before you use this operation, carefully read the feature documentation to ensure that you fully understand the prerequisites and the impacts of using this operation.</p>
     * </blockquote>
     * <ul>
     * <li><a href="https://help.aliyun.com/document_detail/201042.html">Configure security groups for an ApsaraDB RDS for MySQL instance</a></li>
     * <li><a href="https://help.aliyun.com/document_detail/206310.html">Configure security groups for an ApsaraDB RDS for PostgreSQL instance</a></li>
     * <li><a href="https://help.aliyun.com/document_detail/2392322.html">Configure security groups for an ApsaraDB RDS for SQL Server instance</a></li>
     * </ul>
     * 
     * @param request the request parameters of ModifySecurityGroupConfiguration  ModifySecurityGroupConfigurationRequest
     * @return ModifySecurityGroupConfigurationResponse
     */
    CompletableFuture<ModifySecurityGroupConfigurationResponse> modifySecurityGroupConfiguration(ModifySecurityGroupConfigurationRequest request);

    /**
     * <b>description</b> :
     * <h3>Supported engines</h3>
     * <ul>
     * <li>ApsaraDB RDS for MySQL</li>
     * <li>ApsaraDB RDS for PostgreSQL</li>
     * <li>ApsaraDB RDS for SQL Server</li>
     * <li>ApsaraDB RDS for MariaDB</li>
     * </ul>
     * <h3>Related feature documentation</h3>
     * <blockquote>
     * <p>Notice: Before you call this operation, carefully read the feature documentation to ensure that you fully understand the prerequisites and the impacts of this operation.</p>
     * </blockquote>
     * <ul>
     * <li><a href="https://help.aliyun.com/document_detail/96118.html">Configure an IP whitelist for an ApsaraDB RDS for MySQL instance</a></li>
     * <li><a href="https://help.aliyun.com/document_detail/43187.html">Configure an IP whitelist for an ApsaraDB RDS for PostgreSQL instance</a></li>
     * <li><a href="https://help.aliyun.com/document_detail/43186.html">Configure an IP whitelist for an ApsaraDB RDS for SQL Server instance</a></li>
     * <li><a href="https://help.aliyun.com/document_detail/90336.html">Configure an IP whitelist for an ApsaraDB RDS for MariaDB instance</a></li>
     * </ul>
     * 
     * @param request the request parameters of ModifySecurityIps  ModifySecurityIpsRequest
     * @return ModifySecurityIpsResponse
     */
    CompletableFuture<ModifySecurityIpsResponse> modifySecurityIps(ModifySecurityIpsRequest request);

    /**
     * @param request the request parameters of ModifyTaskInfo  ModifyTaskInfoRequest
     * @return ModifyTaskInfoResponse
     */
    CompletableFuture<ModifyTaskInfoResponse> modifyTaskInfo(ModifyTaskInfoRequest request);

    /**
     * <b>description</b> :
     * <h3>Supported engines</h3>
     * <ul>
     * <li>RDS MySQL</li>
     * <li>RDS PostgreSQL</li>
     * <li>RDS SQL Server</li>
     * </ul>
     * 
     * @param request the request parameters of ModifyWhitelistTemplate  ModifyWhitelistTemplateRequest
     * @return ModifyWhitelistTemplateResponse
     */
    CompletableFuture<ModifyWhitelistTemplateResponse> modifyWhitelistTemplate(ModifyWhitelistTemplateRequest request);

    /**
     * @param request the request parameters of PreCheckCreateOrderForDeleteDBNodes  PreCheckCreateOrderForDeleteDBNodesRequest
     * @return PreCheckCreateOrderForDeleteDBNodesResponse
     */
    CompletableFuture<PreCheckCreateOrderForDeleteDBNodesResponse> preCheckCreateOrderForDeleteDBNodes(PreCheckCreateOrderForDeleteDBNodesRequest request);

    /**
     * <b>description</b> :
     * <h3>Supported engines</h3>
     * <p>ApsaraDB RDS for PostgreSQL</p>
     * <h3>Related feature documentation</h3>
     * <p><a href="https://help.aliyun.com/document_detail/2977241.html">DuckDB-based analytical instances</a></p>
     * 
     * @param request the request parameters of PrecheckDuckDBDependency  PrecheckDuckDBDependencyRequest
     * @return PrecheckDuckDBDependencyResponse
     */
    CompletableFuture<PrecheckDuckDBDependencyResponse> precheckDuckDBDependency(PrecheckDuckDBDependencyRequest request);

    /**
     * <b>description</b> :
     * <h3>Supported engines</h3>
     * <ul>
     * <li>ApsaraDB RDS for MySQL</li>
     * <li>ApsaraDB RDS for SQL Server</li>
     * </ul>
     * <h3>Description</h3>
     * <p>ApsaraDB RDS instances automatically upload log backups. However, if the instance runs low on storage space, you can call this operation to manually upload log backups and release storage space in advance. After the upload, the system automatically clears duplicate local log backups.
     * This operation uploads local log backups to OSS. For ApsaraDB RDS for SQL Server, the transaction log is shrunk before the upload. After the upload, local log backups are cleared to release storage space.</p>
     * <h3>Precautions</h3>
     * <ul>
     * <li>Uploading log backups does not affect the data restoration feature.</li>
     * <li>This operation releases storage space, not backup space. Therefore, it does not reduce backup space usage.</li>
     * <li>The OSS bucket to which log backups are uploaded is provided by ApsaraDB RDS. You do not need to purchase it, and you cannot access this OSS bucket.</li>
     * </ul>
     * 
     * @param request the request parameters of PurgeDBInstanceLog  PurgeDBInstanceLogRequest
     * @return PurgeDBInstanceLogResponse
     */
    CompletableFuture<PurgeDBInstanceLogResponse> purgeDBInstanceLog(PurgeDBInstanceLogRequest request);

    /**
     * <b>description</b> :
     * <p>The time window is [StartTime, EndTime) with a time zone, and the end point is not included. Fields, Filter, and OrderBy are serialized as complete JSON values. Filter supports a single condition or one level of logical scalar subconditions, and does not support arbitrary recursive expressions. Records is a dynamic object, and its type is interpreted by Columns. NextToken is bound to a fixed snapshot and the original conditions, and only the token is changed during pagination. NodeId is the current customer-facing rn- node of the MySQL cluster, and historical ownership is not traced. The scan budget is independent of the result size. MaxResults or LIMIT does not prove that the scan is small.</p>
     * <h3>Request example</h3>
     * <p>The following is a desensitized request shape, not an actual call receipt. Replace the instance ID, template ID, and time window.</p>
     * <pre><code class="language-json">{
     *   &quot;Action&quot;: &quot;QueryAuditLogs&quot;,
     *   &quot;RegionId&quot;: &quot;cn-beijing&quot;,
     *   &quot;DBInstanceId&quot;: &quot;rm-example&quot;,
     *   &quot;StartTime&quot;: &quot;2026-12-01T00:00:00Z&quot;,
     *   &quot;EndTime&quot;: &quot;2026-12-01T01:00:00Z&quot;
     * }
     * </code></pre>
     * 
     * @param request the request parameters of QueryAuditLogs  QueryAuditLogsRequest
     * @return QueryAuditLogsResponse
     */
    CompletableFuture<QueryAuditLogsResponse> queryAuditLogs(QueryAuditLogsRequest request);

    /**
     * <b>description</b> :
     * <h3>Supported engines</h3>
     * <ul>
     * <li>ApsaraDB RDS for MySQL</li>
     * <li>ApsaraDB RDS for PostgreSQL</li>
     * <li>ApsaraDB RDS for SQL Server</li>
     * <li>ApsaraDB RDS for MariaDB</li>
     * </ul>
     * <h3>Feature description</h3>
     * <p>ApsaraDB RDS notifications are highlighted at the top of the ApsaraDB RDS console. These notifications include renewal reminders and instance creation failure reminders.
     * After you query notifications by calling this operation, you can call the <a href="https://help.aliyun.com/document_detail/610444.html">ConfirmNotify</a> operation to mark a notification as confirmed. This indicates that you have acknowledged the content of the notification.</p>
     * 
     * @param request the request parameters of QueryNotify  QueryNotifyRequest
     * @return QueryNotifyResponse
     */
    CompletableFuture<QueryNotifyResponse> queryNotify(QueryNotifyRequest request);

    /**
     * @param request the request parameters of QueryRecommendByCode  QueryRecommendByCodeRequest
     * @return QueryRecommendByCodeResponse
     */
    CompletableFuture<QueryRecommendByCodeResponse> queryRecommendByCode(QueryRecommendByCodeRequest request);

    /**
     * @param request the request parameters of RdsCustomInit  RdsCustomInitRequest
     * @return RdsCustomInitResponse
     */
    CompletableFuture<RdsCustomInitResponse> rdsCustomInit(RdsCustomInitRequest request);

    /**
     * @param request the request parameters of RebootRCInstance  RebootRCInstanceRequest
     * @return RebootRCInstanceResponse
     */
    CompletableFuture<RebootRCInstanceResponse> rebootRCInstance(RebootRCInstanceRequest request);

    /**
     * @param request the request parameters of RebootRCInstances  RebootRCInstancesRequest
     * @return RebootRCInstancesResponse
     */
    CompletableFuture<RebootRCInstancesResponse> rebootRCInstances(RebootRCInstancesRequest request);

    /**
     * <b>description</b> :
     * <p>The dedicated cluster feature manages instances in batches as clusters. You can create multiple dedicated clusters in a region. Each dedicated cluster contains multiple hosts, and each host contains multiple instances. For more information, see <a href="https://help.aliyun.com/document_detail/141455.html">Overview of dedicated clusters</a>.</p>
     * 
     * @param request the request parameters of RebuildDBInstance  RebuildDBInstanceRequest
     * @return RebuildDBInstanceResponse
     */
    CompletableFuture<RebuildDBInstanceResponse> rebuildDBInstance(RebuildDBInstanceRequest request);

    /**
     * <b>description</b> :
     * <h3>Supported engines</h3>
     * <ul>
     * <li>ApsaraDB RDS for PostgreSQL</li>
     * </ul>
     * 
     * @param request the request parameters of RebuildReplicationLink  RebuildReplicationLinkRequest
     * @return RebuildReplicationLinkResponse
     */
    CompletableFuture<RebuildReplicationLinkResponse> rebuildReplicationLink(RebuildReplicationLinkRequest request);

    /**
     * <b>description</b> :
     * <h3>Applicable engine</h3>
     * <p>ApsaraDB RDS for MySQL.</p>
     * 
     * @param request the request parameters of ReceiveDBInstance  ReceiveDBInstanceRequest
     * @return ReceiveDBInstanceResponse
     */
    CompletableFuture<ReceiveDBInstanceResponse> receiveDBInstance(ReceiveDBInstanceRequest request);

    /**
     * <b>description</b> :
     * <h3>Supported engines</h3>
     * <p>ApsaraDB RDS for SQL Server (instances of SQL Server 2012 or later) </p>
     * <h3>Related feature documentation</h3>
     * <blockquote>
     * <p>Notice: Before you call this operation, carefully read the feature documentation to ensure that you fully understand the prerequisites and the impacts of the operation.
     * <a href="https://help.aliyun.com/document_detail/95722.html">Restore SQL Server data</a></p>
     * </blockquote>
     * 
     * @param request the request parameters of RecoveryDBInstance  RecoveryDBInstanceRequest
     * @return RecoveryDBInstanceResponse
     */
    CompletableFuture<RecoveryDBInstanceResponse> recoveryDBInstance(RecoveryDBInstanceRequest request);

    /**
     * @param request the request parameters of RedeployRCInstance  RedeployRCInstanceRequest
     * @return RedeployRCInstanceResponse
     */
    CompletableFuture<RedeployRCInstanceResponse> redeployRCInstance(RedeployRCInstanceRequest request);

    /**
     * <b>description</b> :
     * <h3>Supported engines</h3>
     * <ul>
     * <li>ApsaraDB RDS for MySQL</li>
     * <li>ApsaraDB RDS for PostgreSQL</li>
     * <li>ApsaraDB RDS for SQL Server</li>
     * <li>ApsaraDB RDS for MariaDB</li>
     * </ul>
     * <h3>Related documentation</h3>
     * <ul>
     * <li><a href="https://help.aliyun.com/document_detail/26128.html">Release the public endpoint of an ApsaraDB RDS for MySQL instance</a></li>
     * <li><a href="https://help.aliyun.com/document_detail/97738.html">Release the public endpoint of an ApsaraDB RDS for PostgreSQL instance</a></li>
     * <li><a href="https://help.aliyun.com/document_detail/97736.html">Release the public endpoint of an ApsaraDB RDS for SQL Server instance</a></li>
     * <li><a href="https://help.aliyun.com/document_detail/97740.html">Release the public endpoint of an ApsaraDB RDS for MariaDB instance</a></li>
     * </ul>
     * 
     * @param request the request parameters of ReleaseInstanceConnection  ReleaseInstanceConnectionRequest
     * @return ReleaseInstanceConnectionResponse
     */
    CompletableFuture<ReleaseInstanceConnectionResponse> releaseInstanceConnection(ReleaseInstanceConnectionRequest request);

    /**
     * <b>description</b> :
     * <h3>Supported engines</h3>
     * <ul>
     * <li>RDS MySQL</li>
     * <li>RDS PostgreSQL</li>
     * <li>RDS SQL Server</li>
     * <li>RDS MariaDB</li>
     * </ul>
     * <h3>Related documentation</h3>
     * <blockquote>
     * <p>Notice: Before you call this operation, read the feature documentation to understand the prerequisites and impacts.</p>
     * </blockquote>
     * <ul>
     * <li><a href="https://help.aliyun.com/document_detail/26128.html">Release the public endpoint of an ApsaraDB RDS for MySQL instance</a></li>
     * <li><a href="https://help.aliyun.com/document_detail/97738.html">Release the public endpoint of an ApsaraDB RDS for PostgreSQL instance</a></li>
     * <li><a href="https://help.aliyun.com/document_detail/97736.html">Release the public endpoint of an ApsaraDB RDS for SQL Server instance</a></li>
     * <li><a href="https://help.aliyun.com/document_detail/97740.html">Release the public endpoint of an ApsaraDB RDS for MariaDB instance</a></li>
     * </ul>
     * 
     * @param request the request parameters of ReleaseInstancePublicConnection  ReleaseInstancePublicConnectionRequest
     * @return ReleaseInstancePublicConnectionResponse
     */
    CompletableFuture<ReleaseInstancePublicConnectionResponse> releaseInstancePublicConnection(ReleaseInstancePublicConnectionRequest request);

    /**
     * <b>description</b> :
     * <h3>Supported engines</h3>
     * <ul>
     * <li>ApsaraDB RDS for MySQL</li>
     * <li>ApsaraDB RDS for SQL Server</li>
     * </ul>
     * <h3>Before you begin</h3>
     * <p>When you call this operation, the instance must meet the following conditions. Otherwise, the operation fails:</p>
     * <ul>
     * <li>The MySQL instance uses the shared database proxy.</li>
     * <li>Read/write splitting is enabled for the instance.</li>
     * <li>The instance runs one of the following editions:<ul>
     * <li>MySQL 5.7 High-availability Edition (with local SSDs)</li>
     * <li>MySQL 5.6</li>
     * <li>SQL Server Cluster Edition</li>
     * </ul>
     * </li>
     * </ul>
     * 
     * @param request the request parameters of ReleaseReadWriteSplittingConnection  ReleaseReadWriteSplittingConnectionRequest
     * @return ReleaseReadWriteSplittingConnectionResponse
     */
    CompletableFuture<ReleaseReadWriteSplittingConnectionResponse> releaseReadWriteSplittingConnection(ReleaseReadWriteSplittingConnectionRequest request);

    /**
     * <b>description</b> :
     * <p>Removing an instance from a deployment set is a lossless operation and does not cause the instance to restart.</p>
     * 
     * @param request the request parameters of RemoveRCInstancesFromDeploymentSet  RemoveRCInstancesFromDeploymentSetRequest
     * @return RemoveRCInstancesFromDeploymentSetResponse
     */
    CompletableFuture<RemoveRCInstancesFromDeploymentSetResponse> removeRCInstancesFromDeploymentSet(RemoveRCInstancesFromDeploymentSetRequest request);

    /**
     * <b>description</b> :
     * <h3>Supported database engines</h3>
     * <ul>
     * <li>ApsaraDB RDS for MySQL</li>
     * <li>ApsaraDB RDS for PostgreSQL</li>
     * <li>ApsaraDB RDS for SQL Server</li>
     * <li>ApsaraDB RDS for MariaDB</li>
     * </ul>
     * <h3>Precautions</h3>
     * <ul>
     * <li>You can remove up to 10 tags at a time.</li>
     * <li>If a tag is removed from all instances to which it is attached, the tag is automatically deleted.</li>
     * <li>If you specify only a tag key (TagKey) without a tag value (TagValue) when removing tags, all tags that match the tag key are removed.</li>
     * <li>You must specify at least one tag key-value pair or a single tag key.</li>
     * </ul>
     * 
     * @param request the request parameters of RemoveTagsFromResource  RemoveTagsFromResourceRequest
     * @return RemoveTagsFromResourceResponse
     */
    CompletableFuture<RemoveTagsFromResourceResponse> removeTagsFromResource(RemoveTagsFromResourceRequest request);

    /**
     * <b>description</b> :
     * <h3>Supported database engines</h3>
     * <ul>
     * <li>ApsaraDB RDS for MySQL</li>
     * <li>ApsaraDB RDS for PostgreSQL</li>
     * <li>ApsaraDB RDS for SQL Server</li>
     * <li>ApsaraDB RDS for MariaDB</li>
     * </ul>
     * <h3>Related documentation</h3>
     * <blockquote>
     * <p>Warning: This API operation incurs fees. Read the related documentation carefully before proceeding.</p>
     * </blockquote>
     * <ul>
     * <li><a href="https://help.aliyun.com/document_detail/96050.html">Manually renew an ApsaraDB RDS for MySQL instance</a></li>
     * <li><a href="https://help.aliyun.com/document_detail/96741.html">Manually renew an ApsaraDB RDS for PostgreSQL instance</a></li>
     * <li><a href="https://help.aliyun.com/document_detail/95637.html">Manually renew an ApsaraDB RDS for SQL Server instance</a></li>
     * <li><a href="https://help.aliyun.com/document_detail/97122.html">Manually renew an ApsaraDB RDS for MariaDB instance</a></li>
     * </ul>
     * 
     * @param request the request parameters of RenewInstance  RenewInstanceRequest
     * @return RenewInstanceResponse
     */
    CompletableFuture<RenewInstanceResponse> renewInstance(RenewInstanceRequest request);

    /**
     * @param request the request parameters of RenewRCInstance  RenewRCInstanceRequest
     * @return RenewRCInstanceResponse
     */
    CompletableFuture<RenewRCInstanceResponse> renewRCInstance(RenewRCInstanceRequest request);

    /**
     * <b>description</b> :
     * <ul>
     * <li>The instance must be in the Stopped state.</li>
     * <li>Reinstalling the operating system causes data loss on the original system cloud disk. Proceed with caution.</li>
     * </ul>
     * 
     * @param request the request parameters of ReplaceRCInstanceSystemDisk  ReplaceRCInstanceSystemDiskRequest
     * @return ReplaceRCInstanceSystemDiskResponse
     */
    CompletableFuture<ReplaceRCInstanceSystemDiskResponse> replaceRCInstanceSystemDisk(ReplaceRCInstanceSystemDiskRequest request);

    /**
     * <b>description</b> :
     * <h3>Supported engines</h3>
     * <ul>
     * <li>RDS MySQL</li>
     * <li>RDS SQL Server</li>
     * <li>RDS MariaDB</li>
     * </ul>
     * <h3>Related documentation</h3>
     * <blockquote>
     * <p>Notice: Before you call this operation, read the documentation carefully to fully understand the prerequisites and impacts.
     * <a href="https://help.aliyun.com/document_detail/140724.html">Reset the permissions of a privileged account</a></p>
     * </blockquote>
     * 
     * @param request the request parameters of ResetAccount  ResetAccountRequest
     * @return ResetAccountResponse
     */
    CompletableFuture<ResetAccountResponse> resetAccount(ResetAccountRequest request);

    /**
     * <b>description</b> :
     * <h3>Supported engines</h3>
     * <ul>
     * <li>RDS MySQL</li>
     * <li>RDS PostgreSQL</li>
     * <li>RDS SQL Server</li>
     * <li>RDS MariaDB</li>
     * </ul>
     * <h3>Related documentation</h3>
     * <blockquote>
     * <p>Notice: Before you call this operation, read the related documentation to understand the prerequisites and impacts.</p>
     * </blockquote>
     * <ul>
     * <li><a href="https://help.aliyun.com/document_detail/96100.html">Reset the password of an ApsaraDB RDS for MySQL account</a></li>
     * <li><a href="https://help.aliyun.com/document_detail/96814.html">Reset the password of an ApsaraDB RDS for PostgreSQL account</a></li>
     * <li><a href="https://help.aliyun.com/document_detail/95691.html">Reset the password of an ApsaraDB RDS for SQL Server account</a></li>
     * <li><a href="https://help.aliyun.com/document_detail/97133.html">Reset the password of an ApsaraDB RDS for MariaDB account</a></li>
     * </ul>
     * 
     * @param request the request parameters of ResetAccountPassword  ResetAccountPasswordRequest
     * @return ResetAccountPasswordResponse
     */
    CompletableFuture<ResetAccountPasswordResponse> resetAccountPassword(ResetAccountPasswordRequest request);

    /**
     * <b>description</b> :
     * <p>Instances with local disks do not support storage space modifications.</p>
     * 
     * @param request the request parameters of ResizeRCInstanceDisk  ResizeRCInstanceDiskRequest
     * @return ResizeRCInstanceDiskResponse
     */
    CompletableFuture<ResizeRCInstanceDiskResponse> resizeRCInstanceDisk(ResizeRCInstanceDiskRequest request);

    /**
     * <b>description</b> :
     * <h3>Supported engines</h3>
     * <ul>
     * <li>RDS MySQL</li>
     * <li>RDS PostgreSQL</li>
     * <li>RDS SQL Server</li>
     * <li>RDS MariaDB</li>
     * </ul>
     * <h3>Related documentation</h3>
     * <blockquote>
     * <p>Notice: Before calling this operation, carefully read the related documentation to ensure that you fully understand the prerequisites and the impacts of the operation.</p>
     * </blockquote>
     * <ul>
     * <li><a href="https://help.aliyun.com/document_detail/96051.html">Restart an ApsaraDB RDS for MySQL instance</a></li>
     * <li><a href="https://help.aliyun.com/document_detail/96798.html">Restart an ApsaraDB RDS for PostgreSQL instance</a></li>
     * <li><a href="https://help.aliyun.com/document_detail/95656.html">Restart an ApsaraDB RDS for SQL Server instance</a></li>
     * <li><a href="https://help.aliyun.com/document_detail/97472.html">Restart an ApsaraDB RDS for MariaDB instance</a></li>
     * </ul>
     * 
     * @param request the request parameters of RestartDBInstance  RestartDBInstanceRequest
     * @return RestartDBInstanceResponse
     */
    CompletableFuture<RestartDBInstanceResponse> restartDBInstance(RestartDBInstanceRequest request);

    /**
     * <b>description</b> :
     * <blockquote>
     * <p>Before the restoration, you can call the CheckCreateDdrDBInstance operation to check whether an ApsaraDB RDS instance can be restored across regions by using a cross-region backup set.</p>
     * </blockquote>
     * <h3>Supported engines</h3>
     * <p>ApsaraDB RDS for MySQL</p>
     * <h3>Related documentation</h3>
     * <blockquote>
     * <p>Notice: Before you call this operation, read the documentation to fully understand the prerequisites and impacts.</notice></p>
     * </blockquote>
     * <ul>
     * <li><a href="https://help.aliyun.com/document_detail/120824.html">Cross-region backup for ApsaraDB RDS for MySQL</a></li>
     * <li><a href="https://help.aliyun.com/document_detail/120875.html">Cross-region restoration for ApsaraDB RDS for MySQL</a></li>
     * </ul>
     * 
     * @param request the request parameters of RestoreDdrTable  RestoreDdrTableRequest
     * @return RestoreDdrTableResponse
     */
    CompletableFuture<RestoreDdrTableResponse> restoreDdrTable(RestoreDdrTableRequest request);

    /**
     * <b>description</b> :
     * <h3>Supported engines</h3>
     * <ul>
     * <li>ApsaraDB RDS for MySQL</li>
     * <li>ApsaraDB RDS for PostgreSQL</li>
     * </ul>
     * <h3>Related documentation</h3>
     * <blockquote>
     * <p>Notice: Before you call this operation, carefully read the feature documentation to ensure that you fully understand the prerequisites and impacts of this operation.</notice></p>
     * </blockquote>
     * <ul>
     * <li><a href="https://help.aliyun.com/document_detail/103175.html">Restore databases and tables of an ApsaraDB RDS for MySQL instance</a></li>
     * <li><a href="https://help.aliyun.com/document_detail/613672.html">Restore specific databases of an ApsaraDB RDS for PostgreSQL instance</a></li>
     * </ul>
     * 
     * @param request the request parameters of RestoreTable  RestoreTableRequest
     * @return RestoreTableResponse
     */
    CompletableFuture<RestoreTableResponse> restoreTable(RestoreTableRequest request);

    /**
     * <b>description</b> :
     * <h3>Supported DPI engines</h3>
     * <ul>
     * <li>ApsaraDB RDS for MySQL</li>
     * <li>ApsaraDB RDS for SQL Server</li>
     * <li>ApsaraDB RDS for MariaDB</li>
     * </ul>
     * <h3>Before you begin</h3>
     * <ul>
     * <li>The instance status is Running.</li>
     * <li>The database is in the Running state.</li>
     * </ul>
     * <h3>Precautions</h3>
     * <ul>
     * <li>The revoked permissions include SELECT, INSERT, UPDATE, DELETE, CREATE, DROP, REFERENCES, INDEX, ALTER, CREATE TEMPORARY TABLES, LOCK TABLES, EXECUTE, CREATE VIEW, SHOW VIEW, CREATE ROUTINE, ALTER ROUTINE, EVENT, and TRIGGER.</li>
     * <li>This operation does not support ApsaraDB RDS for SQL Server 2017 Cluster Edition instances or ApsaraDB RDS for PostgreSQL instances.</li>
     * </ul>
     * 
     * @param request the request parameters of RevokeAccountPrivilege  RevokeAccountPrivilegeRequest
     * @return RevokeAccountPrivilegeResponse
     */
    CompletableFuture<RevokeAccountPrivilegeResponse> revokeAccountPrivilege(RevokeAccountPrivilegeRequest request);

    /**
     * <b>description</b> :
     * <h3>Supported engines</h3>
     * <ul>
     * <li>ApsaraDB RDS for MySQL</li>
     * <li>ApsaraDB RDS for PostgreSQL</li>
     * <li>ApsaraDB RDS for SQL Server</li>
     * </ul>
     * <h3>Related documentation</h3>
     * <blockquote>
     * <p>Notice: Before you call this operation, read the documentation to fully understand the prerequisites and impacts.</p>
     * </blockquote>
     * <ul>
     * <li><a href="https://help.aliyun.com/document_detail/96102.html">Grant permissions to service accounts for ApsaraDB RDS for MySQL</a></li>
     * <li><a href="https://help.aliyun.com/document_detail/146887.html">Grant permissions to service accounts for ApsaraDB RDS for PostgreSQL</a></li>
     * <li><a href="https://help.aliyun.com/document_detail/95693.html">Grant permissions to service accounts for ApsaraDB RDS for SQL Server</a></li>
     * </ul>
     * 
     * @param request the request parameters of RevokeOperatorPermission  RevokeOperatorPermissionRequest
     * @return RevokeOperatorPermissionResponse
     */
    CompletableFuture<RevokeOperatorPermissionResponse> revokeOperatorPermission(RevokeOperatorPermissionRequest request);

    /**
     * @param request the request parameters of RevokeRCSecurityGroupPermission  RevokeRCSecurityGroupPermissionRequest
     * @return RevokeRCSecurityGroupPermissionResponse
     */
    CompletableFuture<RevokeRCSecurityGroupPermissionResponse> revokeRCSecurityGroupPermission(RevokeRCSecurityGroupPermissionRequest request);

    /**
     * @param request the request parameters of RunRCCommand  RunRCCommandRequest
     * @return RunRCCommandResponse
     */
    CompletableFuture<RunRCCommandResponse> runRCCommand(RunRCCommandRequest request);

    /**
     * <b>description</b> :
     * <ul>
     * <li>Before you create an RDS Custom instance, submit a ticket to apply for adding your Alibaba Cloud account to the whitelist.</li>
     * <li>Only subscription RDS Custom instances are supported.</li>
     * <li>Supported regions include Beijing, Shanghai, Shenzhen, and Hangzhou.</li>
     * </ul>
     * 
     * @param request the request parameters of RunRCInstances  RunRCInstancesRequest
     * @return RunRCInstancesResponse
     */
    CompletableFuture<RunRCInstancesResponse> runRCInstances(RunRCInstancesRequest request);

    /**
     * @param request the request parameters of ShareRCDeploymentSet  ShareRCDeploymentSetRequest
     * @return ShareRCDeploymentSetResponse
     */
    CompletableFuture<ShareRCDeploymentSetResponse> shareRCDeploymentSet(ShareRCDeploymentSetRequest request);

    /**
     * <b>description</b> :
     * <h3>Supported engines</h3>
     * <ul>
     * <li>ApsaraDB RDS for MySQL</li>
     * <li>ApsaraDB RDS for PostgreSQL</li>
     * <li>ApsaraDB RDS for SQL Server</li>
     * </ul>
     * <h3>Related documentation</h3>
     * <blockquote>
     * <p>Notice: Before you call this operation, read the related documentation to fully understand the prerequisites and the impacts of this operation.
     * &lt;props=&quot;china&quot;&gt;</p>
     * </blockquote>
     * <ul>
     * <li><a href="https://help.aliyun.com/document_detail/427093.html">Start an ApsaraDB RDS for MySQL instance</a></li>
     * <li><a href="https://help.aliyun.com/document_detail/452314.html">Start an ApsaraDB RDS for PostgreSQL instance</a></li>
     * <li><a href="https://help.aliyun.com/document_detail/462504.html">Start an ApsaraDB RDS for SQL Server instance</a>
     * &lt;props=&quot;intl&quot;&gt;
     * <a href="https://help.aliyun.com/document_detail/462504.html">Start an ApsaraDB RDS for SQL Server instance</a></li>
     * </ul>
     * 
     * @param request the request parameters of StartDBInstance  StartDBInstanceRequest
     * @return StartDBInstanceResponse
     */
    CompletableFuture<StartDBInstanceResponse> startDBInstance(StartDBInstanceRequest request);

    /**
     * @param request the request parameters of StartRCInstance  StartRCInstanceRequest
     * @return StartRCInstanceResponse
     */
    CompletableFuture<StartRCInstanceResponse> startRCInstance(StartRCInstanceRequest request);

    /**
     * @param request the request parameters of StartRCInstances  StartRCInstancesRequest
     * @return StartRCInstancesResponse
     */
    CompletableFuture<StartRCInstancesResponse> startRCInstances(StartRCInstancesRequest request);

    /**
     * <b>description</b> :
     * <h3>Supported engines</h3>
     * <ul>
     * <li>ApsaraDB RDS for MySQL</li>
     * <li>ApsaraDB RDS for PostgreSQL</li>
     * <li>ApsaraDB RDS for SQL Server</li>
     * </ul>
     * <h3>Related documentation</h3>
     * <blockquote>
     * <p>Notice: Before you call this operation, read the documentation carefully to fully understand the prerequisites and impacts.
     * &lt;props=&quot;china&quot;&gt; </p>
     * </blockquote>
     * <ul>
     * <li><a href="https://help.aliyun.com/document_detail/427093.html">Pause an ApsaraDB RDS for MySQL instance</a></li>
     * <li><a href="https://help.aliyun.com/document_detail/452314.html">Pause an ApsaraDB RDS for PostgreSQL instance</a></li>
     * <li><a href="https://help.aliyun.com/document_detail/462504.html">Pause an ApsaraDB RDS for SQL Server instance</a>
     * &lt;props=&quot;intl&quot;&gt;
     * <a href="https://help.aliyun.com/document_detail/462504.html">Pause an ApsaraDB RDS for SQL Server instance</a></li>
     * </ul>
     * 
     * @param request the request parameters of StopDBInstance  StopDBInstanceRequest
     * @return StopDBInstanceResponse
     */
    CompletableFuture<StopDBInstanceResponse> stopDBInstance(StopDBInstanceRequest request);

    /**
     * @param request the request parameters of StopRCInstance  StopRCInstanceRequest
     * @return StopRCInstanceResponse
     */
    CompletableFuture<StopRCInstanceResponse> stopRCInstance(StopRCInstanceRequest request);

    /**
     * @param request the request parameters of StopRCInstances  StopRCInstancesRequest
     * @return StopRCInstancesResponse
     */
    CompletableFuture<StopRCInstancesResponse> stopRCInstances(StopRCInstancesRequest request);

    /**
     * <b>description</b> :
     * <h3>Supported engines</h3>
     * <ul>
     * <li>ApsaraDB RDS for MySQL</li>
     * <li>ApsaraDB RDS for PostgreSQL</li>
     * <li>ApsaraDB RDS for SQL Server</li>
     * <li>ApsaraDB RDS for MariaDB</li>
     * </ul>
     * <h3>Related documentation</h3>
     * <blockquote>
     * <p>Notice: Before you call this operation, read the following documentation and make sure that you fully understand the prerequisites and impacts of this operation.</p>
     * </blockquote>
     * <ul>
     * <li><a href="https://help.aliyun.com/document_detail/96054.html">Primary/secondary switchover for ApsaraDB RDS for MySQL</a></li>
     * <li><a href="https://help.aliyun.com/document_detail/96747.html">Primary/secondary switchover for ApsaraDB RDS for PostgreSQL</a></li>
     * <li><a href="https://help.aliyun.com/document_detail/95659.html">Primary/secondary switchover for ApsaraDB RDS for SQL Server</a></li>
     * <li><a href="https://help.aliyun.com/document_detail/97127.html">Primary/secondary switchover for ApsaraDB RDS for MariaDB</a></li>
     * </ul>
     * 
     * @param request the request parameters of SwitchDBInstanceHA  SwitchDBInstanceHARequest
     * @return SwitchDBInstanceHAResponse
     */
    CompletableFuture<SwitchDBInstanceHAResponse> switchDBInstanceHA(SwitchDBInstanceHARequest request);

    /**
     * <b>description</b> :
     * <h3>Supported DPI engines</h3>
     * <ul>
     * <li>ApsaraDB RDS for MySQL</li>
     * <li>ApsaraDB RDS for SQL Server</li>
     * </ul>
     * <h3>Before you begin</h3>
     * <ul>
     * <li>The instance has only an internal network endpoint or a public endpoint.</li>
     * <li>The instance status is Running.</li>
     * <li>The number of switches within the last 24 hours is less than 20.</li>
     * <li>The network type of the instance is classic network.</li>
     * </ul>
     * <h3>Precautions</h3>
     * <p>After the switch, the endpoints change. You must update the endpoints in your code and restart your application.</p>
     * 
     * @param request the request parameters of SwitchDBInstanceNetType  SwitchDBInstanceNetTypeRequest
     * @return SwitchDBInstanceNetTypeResponse
     */
    CompletableFuture<SwitchDBInstanceNetTypeResponse> switchDBInstanceNetType(SwitchDBInstanceNetTypeRequest request);

    /**
     * <b>description</b> :
     * <h3>Supported database engines</h3>
     * <ul>
     * <li>ApsaraDB RDS for MySQL</li>
     * <li>ApsaraDB RDS for PostgreSQL</li>
     * <li>ApsaraDB RDS for SQL Server</li>
     * </ul>
     * <h3>Related documentation</h3>
     * <blockquote>
     * <p>Notice: Before you call this operation, read the feature documentation carefully to ensure that you fully understand the prerequisites and the impacts of this operation.</notice></p>
     * </blockquote>
     * <ul>
     * <li><a href="https://help.aliyun.com/document_detail/137567.html">Switch the VPC and vSwitch of an ApsaraDB RDS for MySQL instance</a></li>
     * <li><a href="https://help.aliyun.com/document_detail/146885.html">Switch the vSwitch of an ApsaraDB RDS for PostgreSQL instance</a></li>
     * <li><a href="https://help.aliyun.com/document_detail/347675.html">Switch the VPC and vSwitch of an ApsaraDB RDS for SQL Server instance</a></li>
     * </ul>
     * 
     * @param request the request parameters of SwitchDBInstanceVpc  SwitchDBInstanceVpcRequest
     * @return SwitchDBInstanceVpcResponse
     */
    CompletableFuture<SwitchDBInstanceVpcResponse> switchDBInstanceVpc(SwitchDBInstanceVpcRequest request);

    /**
     * <b>description</b> :
     * <p>Supported engines:</p>
     * <ul>
     * <li>ApsaraDB RDS for PostgreSQL</li>
     * </ul>
     * 
     * @param request the request parameters of SwitchOverMajorVersionUpgrade  SwitchOverMajorVersionUpgradeRequest
     * @return SwitchOverMajorVersionUpgradeResponse
     */
    CompletableFuture<SwitchOverMajorVersionUpgradeResponse> switchOverMajorVersionUpgrade(SwitchOverMajorVersionUpgradeRequest request);

    /**
     * <b>description</b> :
     * <h3>Supported engine</h3>
     * <p>ApsaraDB RDS for SQL Server.</p>
     * 
     * @param request the request parameters of SwitchReplicationLink  SwitchReplicationLinkRequest
     * @return SwitchReplicationLinkResponse
     */
    CompletableFuture<SwitchReplicationLinkResponse> switchReplicationLink(SwitchReplicationLinkRequest request);

    /**
     * @param request the request parameters of SwitchToPrimaryInstance  SwitchToPrimaryInstanceRequest
     * @return SwitchToPrimaryInstanceResponse
     */
    CompletableFuture<SwitchToPrimaryInstanceResponse> switchToPrimaryInstance(SwitchToPrimaryInstanceRequest request);

    /**
     * @param request the request parameters of SyncRCKeyPair  SyncRCKeyPairRequest
     * @return SyncRCKeyPairResponse
     */
    CompletableFuture<SyncRCKeyPairResponse> syncRCKeyPair(SyncRCKeyPairRequest request);

    /**
     * @param request the request parameters of SyncRCSecurityGroup  SyncRCSecurityGroupRequest
     * @return SyncRCSecurityGroupResponse
     */
    CompletableFuture<SyncRCSecurityGroupResponse> syncRCSecurityGroup(SyncRCSecurityGroupRequest request);

    /**
     * <b>description</b> :
     * <h3>Supported database engines</h3>
     * <ul>
     * <li>ApsaraDB RDS for MySQL</li>
     * <li>ApsaraDB RDS for PostgreSQL</li>
     * <li>ApsaraDB RDS for SQL Server</li>
     * <li>ApsaraDB RDS for MariaDB</li>
     * </ul>
     * <h3>Related documentation</h3>
     * <blockquote>
     * <p>Notice: Before you call this operation, read the related documentation to fully understand the prerequisites and impacts.</p>
     * </blockquote>
     * <ul>
     * <li><a href="https://help.aliyun.com/document_detail/96149.html">Create tags for an ApsaraDB RDS for MySQL instance</a></li>
     * <li><a href="https://help.aliyun.com/document_detail/96777.html">Create tags for an ApsaraDB RDS for PostgreSQL instance</a></li>
     * <li><a href="https://help.aliyun.com/document_detail/95726.html">Create tags for an ApsaraDB RDS for SQL Server instance</a></li>
     * <li><a href="https://help.aliyun.com/document_detail/97152.html">Create tags for an ApsaraDB RDS for MariaDB instance</a></li>
     * </ul>
     * 
     * @param request the request parameters of TagResources  TagResourcesRequest
     * @return TagResourcesResponse
     */
    CompletableFuture<TagResourcesResponse> tagResources(TagResourcesRequest request);

    /**
     * <b>description</b> :
     * <h3>Supported engines</h3>
     * <ul>
     * <li>ApsaraDB RDS for SQL Server</li>
     * </ul>
     * 
     * @param request the request parameters of TerminateMigrateTask  TerminateMigrateTaskRequest
     * @return TerminateMigrateTaskResponse
     */
    CompletableFuture<TerminateMigrateTaskResponse> terminateMigrateTask(TerminateMigrateTaskRequest request);

    /**
     * <b>description</b> :
     * <h3>Supported engines</h3>
     * <ul>
     * <li>ApsaraDB RDS for MySQL</li>
     * <li>ApsaraDB RDS for PostgreSQL</li>
     * <li>ApsaraDB RDS for SQL Server</li>
     * <li>ApsaraDB RDS for MariaDB</li>
     * </ul>
     * <h3>Related documentation</h3>
     * <blockquote>
     * <p>Warning: This API operation incurs fees. Read the related documentation carefully before you proceed.</p>
     * </blockquote>
     * <ul>
     * <li><a href="https://help.aliyun.com/document_detail/96048.html">Change the billing method of an ApsaraDB RDS for MySQL instance from pay-as-you-go to subscription</a> and <a href="https://help.aliyun.com/document_detail/161875.html">Change the billing method of an ApsaraDB RDS for MySQL instance from subscription to pay-as-you-go</a></li>
     * <li><a href="https://help.aliyun.com/document_detail/96743.html">Change the billing method of an ApsaraDB RDS for PostgreSQL instance from pay-as-you-go to subscription</a> and <a href="https://help.aliyun.com/document_detail/162756.html">Change the billing method of an ApsaraDB RDS for PostgreSQL instance from subscription to pay-as-you-go</a></li>
     * <li><a href="https://help.aliyun.com/document_detail/95631.html">Change the billing method of an ApsaraDB RDS for SQL Server instance from pay-as-you-go to subscription</a> and <a href="https://help.aliyun.com/document_detail/162755.html">Change the billing method of an ApsaraDB RDS for SQL Server instance from subscription to pay-as-you-go</a></li>
     * <li><a href="https://help.aliyun.com/document_detail/97120.html">Change the billing method of an ApsaraDB RDS for MariaDB instance from pay-as-you-go to subscription</a> and <a href="https://help.aliyun.com/document_detail/169252.html">Change the billing method of an ApsaraDB RDS for MariaDB instance from subscription to pay-as-you-go</a></li>
     * </ul>
     * 
     * @param request the request parameters of TransformDBInstancePayType  TransformDBInstancePayTypeRequest
     * @return TransformDBInstancePayTypeResponse
     */
    CompletableFuture<TransformDBInstancePayTypeResponse> transformDBInstancePayType(TransformDBInstancePayTypeRequest request);

    /**
     * @param request the request parameters of UnassociateEipAddressWithRCInstance  UnassociateEipAddressWithRCInstanceRequest
     * @return UnassociateEipAddressWithRCInstanceResponse
     */
    CompletableFuture<UnassociateEipAddressWithRCInstanceResponse> unassociateEipAddressWithRCInstance(UnassociateEipAddressWithRCInstanceRequest request);

    /**
     * <b>description</b> :
     * <h3>Supported engine</h3>
     * <p>ApsaraDB RDS for PostgreSQL</p>
     * <h3>Related documentation</h3>
     * <blockquote>
     * <p>Notice: Before you call this operation, read the documentation carefully to fully understand the prerequisites and impacts.</notice>
     * <a href="https://help.aliyun.com/document_detail/147649.html">Lock an ApsaraDB RDS for PostgreSQL account</a></p>
     * </blockquote>
     * 
     * @param request the request parameters of UnlockAccount  UnlockAccountRequest
     * @return UnlockAccountResponse
     */
    CompletableFuture<UnlockAccountResponse> unlockAccount(UnlockAccountRequest request);

    /**
     * <b>description</b> :
     * <h3>Supported database engines</h3>
     * <ul>
     * <li>ApsaraDB RDS for MySQL</li>
     * <li>ApsaraDB RDS for PostgreSQL</li>
     * <li>ApsaraDB RDS for SQL Server</li>
     * <li>ApsaraDB RDS for MariaDB</li>
     * </ul>
     * <h3>Precautions</h3>
     * <ul>
     * <li>You can remove up to 20 tags at a time.</li>
     * <li>If a tag is removed from an instance and is not attached to any other instances, the tag is automatically deleted.</li>
     * </ul>
     * 
     * @param request the request parameters of UntagResources  UntagResourcesRequest
     * @return UntagResourcesResponse
     */
    CompletableFuture<UntagResourcesResponse> untagResources(UntagResourcesRequest request);

    /**
     * <b>description</b> :
     * <h3>Supported engines</h3>
     * <p>ApsaraDB RDS for MySQL</p>
     * <h3>Related documentation</h3>
     * <blockquote>
     * <p>Notice: Before you call this operation, carefully read the feature documentation to ensure that you fully understand the prerequisites and impacts.
     * <a href="https://help.aliyun.com/document_detail/2856487.html">Native replication instances of ApsaraDB RDS for MySQL</a></p>
     * </blockquote>
     * 
     * @param request the request parameters of UpdateDBInstanceReplication  UpdateDBInstanceReplicationRequest
     * @return UpdateDBInstanceReplicationResponse
     */
    CompletableFuture<UpdateDBInstanceReplicationResponse> updateDBInstanceReplication(UpdateDBInstanceReplicationRequest request);

    /**
     * <b>description</b> :
     * <p>&lt;props=&quot;china&quot;&gt;You can join the RDS PostgreSQL extension communication DingTalk group (103525002795) for consultation, communication, and feedback to obtain more information about extensions.</p>
     * <h3>Supported engines</h3>
     * <p>ApsaraDB RDS for PostgreSQL</p>
     * <h3>Related feature documentation</h3>
     * <blockquote>
     * <p>Notice: Before you call this operation, carefully read the feature documentation to ensure that you fully understand the prerequisites and the impact of the operation.
     * <a href="https://help.aliyun.com/document_detail/2402409.html">Manage extensions</a></p>
     * </blockquote>
     * 
     * @param request the request parameters of UpdatePostgresExtensions  UpdatePostgresExtensionsRequest
     * @return UpdatePostgresExtensionsResponse
     */
    CompletableFuture<UpdatePostgresExtensionsResponse> updatePostgresExtensions(UpdatePostgresExtensionsRequest request);

    /**
     * <b>description</b> :
     * <h3>Supported engines</h3>
     * <p>ApsaraDB RDS for MySQL</p>
     * <h3>Related documentation</h3>
     * <p>A user backup is a full backup of a self-managed MySQL database. You can restore user backups to the cloud. For more information, see <a href="https://help.aliyun.com/document_detail/251779.html">Migrate full data from self-managed MySQL 5.7 and 8.0 databases to the cloud</a>.</p>
     * <blockquote>
     * <p>Notice: Before you call this operation, read the related documentation carefully to fully understand the prerequisites and impacts.</p>
     * </blockquote>
     * 
     * @param request the request parameters of UpdateUserBackupFile  UpdateUserBackupFileRequest
     * @return UpdateUserBackupFileResponse
     */
    CompletableFuture<UpdateUserBackupFileResponse> updateUserBackupFile(UpdateUserBackupFileRequest request);

    /**
     * <b>description</b> :
     * <h3>Applicable engine</h3>
     * <p>ApsaraDB RDS for MySQL</p>
     * <h3>Related documentation</h3>
     * <blockquote>
     * <p>Notice: Before you call this operation, read the feature documentation to ensure that you fully understand the prerequisites and impacts of the operation.
     * <a href="https://help.aliyun.com/document_detail/96058.html">Upgrade the engine version of an ApsaraDB RDS for MySQL instance</a></p>
     * </blockquote>
     * 
     * @param request the request parameters of UpgradeDBInstanceEngineVersion  UpgradeDBInstanceEngineVersionRequest
     * @return UpgradeDBInstanceEngineVersionResponse
     */
    CompletableFuture<UpgradeDBInstanceEngineVersionResponse> upgradeDBInstanceEngineVersion(UpgradeDBInstanceEngineVersionRequest request);

    /**
     * <b>description</b> :
     * <h3>Supported database engines</h3>
     * <ul>
     * <li>ApsaraDB RDS for MySQL</li>
     * <li>ApsaraDB RDS for PostgreSQL</li>
     * <li>ApsaraDB RDS for SQL Server</li>
     * </ul>
     * <h3>Related documentation</h3>
     * <blockquote>
     * <p>Notice: Before you call this operation, read the related documentation to understand the prerequisites and impacts.</p>
     * </blockquote>
     * <ul>
     * <li><a href="https://help.aliyun.com/document_detail/96059.html">Upgrade the minor engine version of an ApsaraDB RDS for MySQL instance</a></li>
     * <li><a href="https://help.aliyun.com/document_detail/146895.html">Upgrade the minor engine version of an ApsaraDB RDS for PostgreSQL instance</a></li>
     * <li><a href="https://help.aliyun.com/document_detail/213582.html">Upgrade the minor engine version of an ApsaraDB RDS for SQL Server instance</a></li>
     * </ul>
     * 
     * @param request the request parameters of UpgradeDBInstanceKernelVersion  UpgradeDBInstanceKernelVersionRequest
     * @return UpgradeDBInstanceKernelVersionResponse
     */
    CompletableFuture<UpgradeDBInstanceKernelVersionResponse> upgradeDBInstanceKernelVersion(UpgradeDBInstanceKernelVersionRequest request);

    /**
     * <b>description</b> :
     * <h3>Applicable engine</h3>
     * <p>ApsaraDB RDS for PostgreSQL</p>
     * <h3>Related documentation</h3>
     * <p>This API operation involves fees. Read the related documentation carefully to fully understand the fees, prerequisites, and impacts before you call this operation.
     * <a href="https://help.aliyun.com/document_detail/203309.html">Upgrade the major engine version of an ApsaraDB RDS for PostgreSQL instance</a></p>
     * 
     * @param request the request parameters of UpgradeDBInstanceMajorVersion  UpgradeDBInstanceMajorVersionRequest
     * @return UpgradeDBInstanceMajorVersionResponse
     */
    CompletableFuture<UpgradeDBInstanceMajorVersionResponse> upgradeDBInstanceMajorVersion(UpgradeDBInstanceMajorVersionRequest request);

    /**
     * <b>description</b> :
     * <h3>Supported engines</h3>
     * <p>ApsaraDB RDS for MySQL
     * ApsaraDB RDS for PostgreSQL</p>
     * <h3>Related documentation</h3>
     * <blockquote>
     * <p>Notice: Before you call this operation, read the documentation carefully to ensure that you fully understand the prerequisites and impacts.</p>
     * </blockquote>
     * <ul>
     * <li><a href="https://help.aliyun.com/document_detail/2794383.html">Pre-upgrade check report for major engine version upgrades of ApsaraDB RDS for MySQL</a></li>
     * <li><a href="https://help.aliyun.com/document_detail/2879540.html">Upgrade the major engine version of an ApsaraDB RDS for PostgreSQL instance</a></li>
     * </ul>
     * 
     * @param request the request parameters of UpgradeDBInstanceMajorVersionPrecheck  UpgradeDBInstanceMajorVersionPrecheckRequest
     * @return UpgradeDBInstanceMajorVersionPrecheckResponse
     */
    CompletableFuture<UpgradeDBInstanceMajorVersionPrecheckResponse> upgradeDBInstanceMajorVersionPrecheck(UpgradeDBInstanceMajorVersionPrecheckRequest request);

    /**
     * <b>description</b> :
     * <h3>Supported engines</h3>
     * <ul>
     * <li>RDS MySQL</li>
     * <li>RDS PostgreSQL</li>
     * </ul>
     * <h3>Related feature documentation</h3>
     * <blockquote>
     * <p>Notice: Before you call this operation, read the feature documentation to fully understand the prerequisites and impacts.</p>
     * </blockquote>
     * <ul>
     * <li><a href="https://help.aliyun.com/document_detail/197465.html">Upgrade the minor engine version of the database proxy for ApsaraDB RDS for MySQL</a></li>
     * <li><a href="https://help.aliyun.com/document_detail/418469.html">Upgrade the minor engine version of the database proxy for ApsaraDB RDS for PostgreSQL</a></li>
     * </ul>
     * 
     * @param request the request parameters of UpgradeDBProxyInstanceKernelVersion  UpgradeDBProxyInstanceKernelVersionRequest
     * @return UpgradeDBProxyInstanceKernelVersionResponse
     */
    CompletableFuture<UpgradeDBProxyInstanceKernelVersionResponse> upgradeDBProxyInstanceKernelVersion(UpgradeDBProxyInstanceKernelVersionRequest request);

    /**
     * <b>description</b> :
     * <p>Prechecks a data import task for an ApsaraDB RDS for MySQL native replication instance.</p>
     * 
     * @param request the request parameters of ValidateImportTask  ValidateImportTaskRequest
     * @return ValidateImportTaskResponse
     */
    CompletableFuture<ValidateImportTaskResponse> validateImportTask(ValidateImportTaskRequest request);

}
