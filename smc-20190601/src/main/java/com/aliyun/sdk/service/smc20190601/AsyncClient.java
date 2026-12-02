// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.smc20190601;

import com.aliyun.core.utils.SdkAutoCloseable;
import com.aliyun.sdk.service.smc20190601.models.*;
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
     * <p>A migration source can be associated with only one workgroup.</p>
     * 
     * @param request the request parameters of AssociateSourceServers  AssociateSourceServersRequest
     * @return AssociateSourceServersResponse
     */
    CompletableFuture<AssociateSourceServersResponse> associateSourceServers(AssociateSourceServersRequest request);

    /**
     * <b>description</b> :
     * <p>If you need an activation code to import a migration source, call this operation to create one.</p>
     * 
     * @param request the request parameters of CreateAccessToken  CreateAccessTokenRequest
     * @return CreateAccessTokenResponse
     */
    CompletableFuture<CreateAccessTokenResponse> createAccessToken(CreateAccessTokenRequest request);

    /**
     * <b>description</b> :
     * <p>For more information about the limits and effects of cross-zone migration, see <a href="https://help.aliyun.com/document_detail/476797.html">Cross-zone migration</a>.</p>
     * 
     * @param request the request parameters of CreateCrossZoneMigrationJob  CreateCrossZoneMigrationJobRequest
     * @return CreateCrossZoneMigrationJobResponse
     */
    CompletableFuture<CreateCrossZoneMigrationJobResponse> createCrossZoneMigrationJob(CreateCrossZoneMigrationJobRequest request);

    /**
     * <b>description</b> :
     * <h2>Operation description</h2>
     * <ul>
     * <li>You can only create a migration task for a migration source that is in the Available state.</li>
     * <li>Each migration source can be associated with only one migration task that is not in the Finished state. Unfinished states include Ready, Running, Stopped, Waiting, InError, and Expired.</li>
     * <li>Each Alibaba Cloud account can create up to 1,000 migration tasks.</li>
     * <li>If the migration target type is Image, you must specify the ImageName, SystemDiskSize, and DataDisk parameters.</li>
     * <li>If you migrate data over a VPC internal network, the VSwitchId parameter is required and the VpcId parameter is optional.</li>
     * <li>The migration target of a migration source can be a Docker container image, which enables low-cost migration of containerized applications.</li>
     * </ul>
     * 
     * @param request the request parameters of CreateReplicationJob  CreateReplicationJobRequest
     * @return CreateReplicationJobResponse
     */
    CompletableFuture<CreateReplicationJobResponse> createReplicationJob(CreateReplicationJobRequest request);

    /**
     * <b>description</b> :
     * <ul>
     * <li>Each Alibaba Cloud account can create up to 50 workgroups.</li>
     * <li>A workgroup can be associated with up to 50 migration sources.</li>
     * <li>A migration source can be associated with only one workgroup.</li>
     * </ul>
     * 
     * @param request the request parameters of CreateWorkgroup  CreateWorkgroupRequest
     * @return CreateWorkgroupResponse
     */
    CompletableFuture<CreateWorkgroupResponse> createWorkgroup(CreateWorkgroupRequest request);

    /**
     * <b>description</b> :
     * <h2>Description</h2>
     * <ul>
     * <li>The incremental migration job must be in the Waiting state.</li>
     * <li>When you call this operation, the incremental migration job stops running periodically. The SyncData parameter determines the next action. If SyncData is <code>false</code>, no more data is migrated. If <code>SyncData</code> is <code>true</code>, a final full data migration is performed. The job is then completed after the intermediate resources are automatically released.</li>
     * </ul>
     * 
     * @param request the request parameters of CutOverReplicationJob  CutOverReplicationJobRequest
     * @return CutOverReplicationJobResponse
     */
    CompletableFuture<CutOverReplicationJobResponse> cutOverReplicationJob(CutOverReplicationJobRequest request);

    /**
     * <b>description</b> :
     * <p>You can delete an activation code when it is no longer needed for importing migration sources or has expired.</p>
     * 
     * @param request the request parameters of DeleteAccessToken  DeleteAccessTokenRequest
     * @return DeleteAccessTokenResponse
     */
    CompletableFuture<DeleteAccessTokenResponse> deleteAccessToken(DeleteAccessTokenRequest request);

    /**
     * <b>description</b> :
     * <h2>Operation description</h2>
     * <ul>
     * <li>Deleted migration nodes cannot be recovered.</li>
     * <li>After a migration node is deleted, automatic release of created related resources, such as intermediate instances, is triggered.</li>
     * </ul>
     * 
     * @param request the request parameters of DeleteReplicationJob  DeleteReplicationJobRequest
     * @return DeleteReplicationJobResponse
     */
    CompletableFuture<DeleteReplicationJobResponse> deleteReplicationJob(DeleteReplicationJobRequest request);

    /**
     * <b>description</b> :
     * <h2>Operation description</h2>
     * <ul>
     * <li>You cannot delete a migration source if it is associated with a migration task in the Running state.</li>
     * <li>If a migration source is associated with a migration task in a state other than Running, you must set <code>Force=true</code> to delete the migration source.</li>
     * </ul>
     * 
     * @param request the request parameters of DeleteSourceServer  DeleteSourceServerRequest
     * @return DeleteSourceServerResponse
     */
    CompletableFuture<DeleteSourceServerResponse> deleteSourceServer(DeleteSourceServerRequest request);

    /**
     * <b>description</b> :
     * <p>Before deleting a workgroup, you must delete or dissociate the migration sources in the workgroup. Otherwise, the workgroup cannot be deleted. For more information, see <a href="https://help.aliyun.com/document_detail/2402124.html">Delete a migration source</a>.</p>
     * 
     * @param request the request parameters of DeleteWorkgroup  DeleteWorkgroupRequest
     * @return DeleteWorkgroupResponse
     */
    CompletableFuture<DeleteWorkgroupResponse> deleteWorkgroup(DeleteWorkgroupRequest request);

    /**
     * <b>description</b> :
     * <h2>Operation description</h2>
     * <ul>
     * <li>Request parameters act as filters and are connected by logical AND operators. If a parameter is left empty, the filter does not take effect.</li>
     * <li>The migration destination of a migration source can be a Docker container image, which enables low-cost migration of containerized applications. For more information about Docker container images, see <a href="https://help.aliyun.com/document_detail/60744.html">Container Registry</a>.</li>
     * </ul>
     * 
     * @param request the request parameters of DescribeReplicationJobs  DescribeReplicationJobsRequest
     * @return DescribeReplicationJobsResponse
     */
    CompletableFuture<DescribeReplicationJobsResponse> describeReplicationJobs(DescribeReplicationJobsRequest request);

    /**
     * <b>description</b> :
     * <h2>Operation description</h2>
     * <p>Request parameters act as filters and are connected by the logical AND operator. If a parameter is left empty, the filter does not take effect.</p>
     * 
     * @param request the request parameters of DescribeSourceServers  DescribeSourceServersRequest
     * @return DescribeSourceServersResponse
     */
    CompletableFuture<DescribeSourceServersResponse> describeSourceServers(DescribeSourceServersRequest request);

    /**
     * @param request the request parameters of DescribeWorkgroups  DescribeWorkgroupsRequest
     * @return DescribeWorkgroupsResponse
     */
    CompletableFuture<DescribeWorkgroupsResponse> describeWorkgroups(DescribeWorkgroupsRequest request);

    /**
     * <b>description</b> :
     * <p>If you suspect that an activation code is compromised, call this operation to disable it. A disabled activation code cannot be used to register new migration sources. Existing migration sources are not affected.</p>
     * 
     * @param request the request parameters of DisableAccessToken  DisableAccessTokenRequest
     * @return DisableAccessTokenResponse
     */
    CompletableFuture<DisableAccessTokenResponse> disableAccessToken(DisableAccessTokenRequest request);

    /**
     * @param request the request parameters of DisassociateSourceServers  DisassociateSourceServersRequest
     * @return DisassociateSourceServersResponse
     */
    CompletableFuture<DisassociateSourceServersResponse> disassociateSourceServers(DisassociateSourceServersRequest request);

    /**
     * <b>description</b> :
     * <p>Queries the created activation codes and their usage.
     * The status of an activation code can be activated, unactivated, or expired.</p>
     * 
     * @param request the request parameters of ListAccessTokens  ListAccessTokensRequest
     * @return ListAccessTokensResponse
     */
    CompletableFuture<ListAccessTokensResponse> listAccessTokens(ListAccessTokensRequest request);

    /**
     * @param request the request parameters of ListTagResources  ListTagResourcesRequest
     * @return ListTagResourcesResponse
     */
    CompletableFuture<ListTagResourcesResponse> listTagResources(ListTagResourcesRequest request);

    /**
     * <b>description</b> :
     * <h2>Operation description</h2>
     * <p>Before you modify a migration task, read the following precautions:</p>
     * <ul>
     * <li>You can modify the <code>Name</code> and <code>Description</code> parameters throughout the lifecycle of the migration task.</li>
     * <li>You can modify the <code>Frequency</code> and <code>MaxNumberOfImageToKeep</code> parameters only before the migration task is executed or when the task is in the <code>Waiting</code> state.</li>
     * <li>You can modify other parameters only before the migration task is executed.</li>
     * </ul>
     * 
     * @param request the request parameters of ModifyReplicationJobAttribute  ModifyReplicationJobAttributeRequest
     * @return ModifyReplicationJobAttributeResponse
     */
    CompletableFuture<ModifyReplicationJobAttributeResponse> modifyReplicationJobAttribute(ModifyReplicationJobAttributeRequest request);

    /**
     * <b>description</b> :
     * <h2>Description</h2>
     * <p>You can modify the name and description of a migration source regardless of its status.</p>
     * 
     * @param request the request parameters of ModifySourceServerAttribute  ModifySourceServerAttributeRequest
     * @return ModifySourceServerAttributeResponse
     */
    CompletableFuture<ModifySourceServerAttributeResponse> modifySourceServerAttribute(ModifySourceServerAttributeRequest request);

    /**
     * @param request the request parameters of ModifyWorkgroupAttribute  ModifyWorkgroupAttributeRequest
     * @return ModifyWorkgroupAttributeResponse
     */
    CompletableFuture<ModifyWorkgroupAttributeResponse> modifyWorkgroupAttribute(ModifyWorkgroupAttributeRequest request);

    /**
     * <b>description</b> :
     * <h2>Operation description</h2>
     * <p>You can call this API operation to start a migration task only when the task is in the <strong>Ready</strong>, <strong>Stopped</strong>, or <strong>InError</strong> state.</p>
     * 
     * @param request the request parameters of StartReplicationJob  StartReplicationJobRequest
     * @return StartReplicationJobResponse
     */
    CompletableFuture<StartReplicationJobResponse> startReplicationJob(StartReplicationJobRequest request);

    /**
     * <b>description</b> :
     * <h2>Operation description</h2>
     * <p>You can use this API operation to stop a migration task only when it is in the Running and Syncing state.</p>
     * 
     * @param request the request parameters of StopReplicationJob  StopReplicationJobRequest
     * @return StopReplicationJobResponse
     */
    CompletableFuture<StopReplicationJobResponse> stopReplicationJob(StopReplicationJobRequest request);

    /**
     * <b>description</b> :
     * <h2>Operation description</h2>
     * <p>You can attach up to 20 tags to each SMC resource.
     * Before attaching tags, Alibaba Cloud checks the number of existing tags on the resource. If the limit is exceeded, an error message is returned.</p>
     * 
     * @param request the request parameters of TagResources  TagResourcesRequest
     * @return TagResourcesResponse
     */
    CompletableFuture<TagResourcesResponse> tagResources(TagResourcesRequest request);

    /**
     * <b>description</b> :
     * <p>If tags are no longer in use, you can use this operation to detach and delete tags from migration sources and migration tasks.</p>
     * 
     * @param request the request parameters of UntagResources  UntagResourcesRequest
     * @return UntagResourcesResponse
     */
    CompletableFuture<UntagResourcesResponse> untagResources(UntagResourcesRequest request);

}
