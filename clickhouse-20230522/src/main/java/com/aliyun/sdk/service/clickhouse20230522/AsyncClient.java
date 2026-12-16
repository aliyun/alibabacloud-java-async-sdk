// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.clickhouse20230522;

import com.aliyun.core.utils.SdkAutoCloseable;
import com.aliyun.sdk.service.clickhouse20230522.models.*;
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
     * @param request the request parameters of AttachWhitelistTemplateToInstance  AttachWhitelistTemplateToInstanceRequest
     * @return AttachWhitelistTemplateToInstanceResponse
     */
    CompletableFuture<AttachWhitelistTemplateToInstanceResponse> attachWhitelistTemplateToInstance(AttachWhitelistTemplateToInstanceRequest request);

    /**
     * @param request the request parameters of ChangeResourceGroup  ChangeResourceGroupRequest
     * @return ChangeResourceGroupResponse
     */
    CompletableFuture<ChangeResourceGroupResponse> changeResourceGroup(ChangeResourceGroupRequest request);

    /**
     * @param request the request parameters of CreateAccount  CreateAccountRequest
     * @return CreateAccountResponse
     */
    CompletableFuture<CreateAccountResponse> createAccount(CreateAccountRequest request);

    /**
     * @param request the request parameters of CreateBackupPolicy  CreateBackupPolicyRequest
     * @return CreateBackupPolicyResponse
     */
    CompletableFuture<CreateBackupPolicyResponse> createBackupPolicy(CreateBackupPolicyRequest request);

    /**
     * @param request the request parameters of CreateDB  CreateDBRequest
     * @return CreateDBResponse
     */
    CompletableFuture<CreateDBResponse> createDB(CreateDBRequest request);

    /**
     * @param request the request parameters of CreateDBInstance  CreateDBInstanceRequest
     * @return CreateDBInstanceResponse
     */
    CompletableFuture<CreateDBInstanceResponse> createDBInstance(CreateDBInstanceRequest request);

    /**
     * @param request the request parameters of CreateEndpoint  CreateEndpointRequest
     * @return CreateEndpointResponse
     */
    CompletableFuture<CreateEndpointResponse> createEndpoint(CreateEndpointRequest request);

    /**
     * @param request the request parameters of CreateLangfuseInstance  CreateLangfuseInstanceRequest
     * @return CreateLangfuseInstanceResponse
     */
    CompletableFuture<CreateLangfuseInstanceResponse> createLangfuseInstance(CreateLangfuseInstanceRequest request);

    /**
     * @param request the request parameters of CreateLangfuseOrg  CreateLangfuseOrgRequest
     * @return CreateLangfuseOrgResponse
     */
    CompletableFuture<CreateLangfuseOrgResponse> createLangfuseOrg(CreateLangfuseOrgRequest request);

    /**
     * @param request the request parameters of CreateLangfuseOrgMember  CreateLangfuseOrgMemberRequest
     * @return CreateLangfuseOrgMemberResponse
     */
    CompletableFuture<CreateLangfuseOrgMemberResponse> createLangfuseOrgMember(CreateLangfuseOrgMemberRequest request);

    /**
     * @param request the request parameters of CreateLangfuseProject  CreateLangfuseProjectRequest
     * @return CreateLangfuseProjectResponse
     */
    CompletableFuture<CreateLangfuseProjectResponse> createLangfuseProject(CreateLangfuseProjectRequest request);

    /**
     * @param request the request parameters of CreateLangfuseUser  CreateLangfuseUserRequest
     * @return CreateLangfuseUserResponse
     */
    CompletableFuture<CreateLangfuseUserResponse> createLangfuseUser(CreateLangfuseUserRequest request);

    /**
     * @param request the request parameters of CreateWhitelistTemplate  CreateWhitelistTemplateRequest
     * @return CreateWhitelistTemplateResponse
     */
    CompletableFuture<CreateWhitelistTemplateResponse> createWhitelistTemplate(CreateWhitelistTemplateRequest request);

    /**
     * @param request the request parameters of DeleteAccount  DeleteAccountRequest
     * @return DeleteAccountResponse
     */
    CompletableFuture<DeleteAccountResponse> deleteAccount(DeleteAccountRequest request);

    /**
     * @param request the request parameters of DeleteBackupPolicy  DeleteBackupPolicyRequest
     * @return DeleteBackupPolicyResponse
     */
    CompletableFuture<DeleteBackupPolicyResponse> deleteBackupPolicy(DeleteBackupPolicyRequest request);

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
     * @param request the request parameters of DeleteEndpoint  DeleteEndpointRequest
     * @return DeleteEndpointResponse
     */
    CompletableFuture<DeleteEndpointResponse> deleteEndpoint(DeleteEndpointRequest request);

    /**
     * @param request the request parameters of DeleteLangfuseInstance  DeleteLangfuseInstanceRequest
     * @return DeleteLangfuseInstanceResponse
     */
    CompletableFuture<DeleteLangfuseInstanceResponse> deleteLangfuseInstance(DeleteLangfuseInstanceRequest request);

    /**
     * @param request the request parameters of DeleteLangfuseOrg  DeleteLangfuseOrgRequest
     * @return DeleteLangfuseOrgResponse
     */
    CompletableFuture<DeleteLangfuseOrgResponse> deleteLangfuseOrg(DeleteLangfuseOrgRequest request);

    /**
     * @param request the request parameters of DeleteLangfuseOrgMembership  DeleteLangfuseOrgMembershipRequest
     * @return DeleteLangfuseOrgMembershipResponse
     */
    CompletableFuture<DeleteLangfuseOrgMembershipResponse> deleteLangfuseOrgMembership(DeleteLangfuseOrgMembershipRequest request);

    /**
     * @param request the request parameters of DeleteLangfuseProject  DeleteLangfuseProjectRequest
     * @return DeleteLangfuseProjectResponse
     */
    CompletableFuture<DeleteLangfuseProjectResponse> deleteLangfuseProject(DeleteLangfuseProjectRequest request);

    /**
     * @param request the request parameters of DeleteLangfuseUser  DeleteLangfuseUserRequest
     * @return DeleteLangfuseUserResponse
     */
    CompletableFuture<DeleteLangfuseUserResponse> deleteLangfuseUser(DeleteLangfuseUserRequest request);

    /**
     * @param request the request parameters of DeleteWhitelistTemplate  DeleteWhitelistTemplateRequest
     * @return DeleteWhitelistTemplateResponse
     */
    CompletableFuture<DeleteWhitelistTemplateResponse> deleteWhitelistTemplate(DeleteWhitelistTemplateRequest request);

    /**
     * @param request the request parameters of DescribeAccountAuthority  DescribeAccountAuthorityRequest
     * @return DescribeAccountAuthorityResponse
     */
    CompletableFuture<DescribeAccountAuthorityResponse> describeAccountAuthority(DescribeAccountAuthorityRequest request);

    /**
     * @param request the request parameters of DescribeAccounts  DescribeAccountsRequest
     * @return DescribeAccountsResponse
     */
    CompletableFuture<DescribeAccountsResponse> describeAccounts(DescribeAccountsRequest request);

    /**
     * @param request the request parameters of DescribeBackupPolicy  DescribeBackupPolicyRequest
     * @return DescribeBackupPolicyResponse
     */
    CompletableFuture<DescribeBackupPolicyResponse> describeBackupPolicy(DescribeBackupPolicyRequest request);

    /**
     * @param request the request parameters of DescribeBackups  DescribeBackupsRequest
     * @return DescribeBackupsResponse
     */
    CompletableFuture<DescribeBackupsResponse> describeBackups(DescribeBackupsRequest request);

    /**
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
     * @param request the request parameters of DescribeDBInstanceConfigChangeLog  DescribeDBInstanceConfigChangeLogRequest
     * @return DescribeDBInstanceConfigChangeLogResponse
     */
    CompletableFuture<DescribeDBInstanceConfigChangeLogResponse> describeDBInstanceConfigChangeLog(DescribeDBInstanceConfigChangeLogRequest request);

    /**
     * @param request the request parameters of DescribeDBInstanceDataSources  DescribeDBInstanceDataSourcesRequest
     * @return DescribeDBInstanceDataSourcesResponse
     */
    CompletableFuture<DescribeDBInstanceDataSourcesResponse> describeDBInstanceDataSources(DescribeDBInstanceDataSourcesRequest request);

    /**
     * @param request the request parameters of DescribeDBInstances  DescribeDBInstancesRequest
     * @return DescribeDBInstancesResponse
     */
    CompletableFuture<DescribeDBInstancesResponse> describeDBInstances(DescribeDBInstancesRequest request);

    /**
     * @param request the request parameters of DescribeEndpoints  DescribeEndpointsRequest
     * @return DescribeEndpointsResponse
     */
    CompletableFuture<DescribeEndpointsResponse> describeEndpoints(DescribeEndpointsRequest request);

    /**
     * @param request the request parameters of DescribeLangfuseEndpoints  DescribeLangfuseEndpointsRequest
     * @return DescribeLangfuseEndpointsResponse
     */
    CompletableFuture<DescribeLangfuseEndpointsResponse> describeLangfuseEndpoints(DescribeLangfuseEndpointsRequest request);

    /**
     * @param request the request parameters of DescribeLangfuseInstanceAttribute  DescribeLangfuseInstanceAttributeRequest
     * @return DescribeLangfuseInstanceAttributeResponse
     */
    CompletableFuture<DescribeLangfuseInstanceAttributeResponse> describeLangfuseInstanceAttribute(DescribeLangfuseInstanceAttributeRequest request);

    /**
     * @param request the request parameters of DescribeLangfuseOrgMemberships  DescribeLangfuseOrgMembershipsRequest
     * @return DescribeLangfuseOrgMembershipsResponse
     */
    CompletableFuture<DescribeLangfuseOrgMembershipsResponse> describeLangfuseOrgMemberships(DescribeLangfuseOrgMembershipsRequest request);

    /**
     * @param request the request parameters of DescribeLangfuseOrgs  DescribeLangfuseOrgsRequest
     * @return DescribeLangfuseOrgsResponse
     */
    CompletableFuture<DescribeLangfuseOrgsResponse> describeLangfuseOrgs(DescribeLangfuseOrgsRequest request);

    /**
     * @param request the request parameters of DescribeLangfuseProjectMemberships  DescribeLangfuseProjectMembershipsRequest
     * @return DescribeLangfuseProjectMembershipsResponse
     */
    CompletableFuture<DescribeLangfuseProjectMembershipsResponse> describeLangfuseProjectMemberships(DescribeLangfuseProjectMembershipsRequest request);

    /**
     * @param request the request parameters of DescribeLangfuseProjects  DescribeLangfuseProjectsRequest
     * @return DescribeLangfuseProjectsResponse
     */
    CompletableFuture<DescribeLangfuseProjectsResponse> describeLangfuseProjects(DescribeLangfuseProjectsRequest request);

    /**
     * @param request the request parameters of DescribeLangfuseSSOSettings  DescribeLangfuseSSOSettingsRequest
     * @return DescribeLangfuseSSOSettingsResponse
     */
    CompletableFuture<DescribeLangfuseSSOSettingsResponse> describeLangfuseSSOSettings(DescribeLangfuseSSOSettingsRequest request);

    /**
     * @param request the request parameters of DescribeLangfuseSecurityIPList  DescribeLangfuseSecurityIPListRequest
     * @return DescribeLangfuseSecurityIPListResponse
     */
    CompletableFuture<DescribeLangfuseSecurityIPListResponse> describeLangfuseSecurityIPList(DescribeLangfuseSecurityIPListRequest request);

    /**
     * @param request the request parameters of DescribeLangfuseUser  DescribeLangfuseUserRequest
     * @return DescribeLangfuseUserResponse
     */
    CompletableFuture<DescribeLangfuseUserResponse> describeLangfuseUser(DescribeLangfuseUserRequest request);

    /**
     * @param request the request parameters of DescribeLangfuseUsers  DescribeLangfuseUsersRequest
     * @return DescribeLangfuseUsersResponse
     */
    CompletableFuture<DescribeLangfuseUsersResponse> describeLangfuseUsers(DescribeLangfuseUsersRequest request);

    /**
     * <b>description</b> :
     * <blockquote>
     * <p>This operation supports only community-compatible edition clusters created after December 01, 2021.</p>
     * </blockquote>
     * 
     * @param request the request parameters of DescribeProcessList  DescribeProcessListRequest
     * @return DescribeProcessListResponse
     */
    CompletableFuture<DescribeProcessListResponse> describeProcessList(DescribeProcessListRequest request);

    /**
     * @param request the request parameters of DescribeRegions  DescribeRegionsRequest
     * @return DescribeRegionsResponse
     */
    CompletableFuture<DescribeRegionsResponse> describeRegions(DescribeRegionsRequest request);

    /**
     * @param request the request parameters of DescribeSecurityIPList  DescribeSecurityIPListRequest
     * @return DescribeSecurityIPListResponse
     */
    CompletableFuture<DescribeSecurityIPListResponse> describeSecurityIPList(DescribeSecurityIPListRequest request);

    /**
     * @param request the request parameters of DescribeSlowLogRecords  DescribeSlowLogRecordsRequest
     * @return DescribeSlowLogRecordsResponse
     */
    CompletableFuture<DescribeSlowLogRecordsResponse> describeSlowLogRecords(DescribeSlowLogRecordsRequest request);

    /**
     * @param request the request parameters of DescribeSlowLogTrend  DescribeSlowLogTrendRequest
     * @return DescribeSlowLogTrendResponse
     */
    CompletableFuture<DescribeSlowLogTrendResponse> describeSlowLogTrend(DescribeSlowLogTrendRequest request);

    /**
     * @param request the request parameters of DetachWhitelistTemplateToInstance  DetachWhitelistTemplateToInstanceRequest
     * @return DetachWhitelistTemplateToInstanceResponse
     */
    CompletableFuture<DetachWhitelistTemplateToInstanceResponse> detachWhitelistTemplateToInstance(DetachWhitelistTemplateToInstanceRequest request);

    /**
     * @param request the request parameters of GetWhitelistTemplate  GetWhitelistTemplateRequest
     * @return GetWhitelistTemplateResponse
     */
    CompletableFuture<GetWhitelistTemplateResponse> getWhitelistTemplate(GetWhitelistTemplateRequest request);

    /**
     * <b>description</b> :
     * <p>Make sure that you are familiar with the billing methods and <a href="https://help.aliyun.com/document_detail/167450.html">pricing</a> of ApsaraDB for ClickHouse before you call this operation.</p>
     * 
     * @param request the request parameters of KillProcess  KillProcessRequest
     * @return KillProcessResponse
     */
    CompletableFuture<KillProcessResponse> killProcess(KillProcessRequest request);

    /**
     * @param request the request parameters of ListClickHouseDBTimezones  ListClickHouseDBTimezonesRequest
     * @return ListClickHouseDBTimezonesResponse
     */
    CompletableFuture<ListClickHouseDBTimezonesResponse> listClickHouseDBTimezones(ListClickHouseDBTimezonesRequest request);

    /**
     * @param request the request parameters of ListInstanceLinkedWhitelistTemplates  ListInstanceLinkedWhitelistTemplatesRequest
     * @return ListInstanceLinkedWhitelistTemplatesResponse
     */
    CompletableFuture<ListInstanceLinkedWhitelistTemplatesResponse> listInstanceLinkedWhitelistTemplates(ListInstanceLinkedWhitelistTemplatesRequest request);

    /**
     * @param request the request parameters of ListWhitelistTemplates  ListWhitelistTemplatesRequest
     * @return ListWhitelistTemplatesResponse
     */
    CompletableFuture<ListWhitelistTemplatesResponse> listWhitelistTemplates(ListWhitelistTemplatesRequest request);

    /**
     * @param request the request parameters of ModifyAccountAuthority  ModifyAccountAuthorityRequest
     * @return ModifyAccountAuthorityResponse
     */
    CompletableFuture<ModifyAccountAuthorityResponse> modifyAccountAuthority(ModifyAccountAuthorityRequest request);

    /**
     * @param request the request parameters of ModifyAccountDescription  ModifyAccountDescriptionRequest
     * @return ModifyAccountDescriptionResponse
     */
    CompletableFuture<ModifyAccountDescriptionResponse> modifyAccountDescription(ModifyAccountDescriptionRequest request);

    /**
     * <b>description</b> :
     * <blockquote>
     * <p>ApsaraDB for ClickHouse clusters of versions 20.3, 20.8, and 21.8 support data backup.</p>
     * </blockquote>
     * 
     * @param request the request parameters of ModifyBackupPolicy  ModifyBackupPolicyRequest
     * @return ModifyBackupPolicyResponse
     */
    CompletableFuture<ModifyBackupPolicyResponse> modifyBackupPolicy(ModifyBackupPolicyRequest request);

    /**
     * @param request the request parameters of ModifyDBInstanceAttribute  ModifyDBInstanceAttributeRequest
     * @return ModifyDBInstanceAttributeResponse
     */
    CompletableFuture<ModifyDBInstanceAttributeResponse> modifyDBInstanceAttribute(ModifyDBInstanceAttributeRequest request);

    /**
     * <b>description</b> :
     * <p>Before you call this operation, make sure that you fully understand the billing methods and <a href="https://help.aliyun.com/document_detail/167450.html">pricing</a> of ApsaraDB for ClickHouse.</p>
     * 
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
     * @param request the request parameters of ModifyLangfuseLoginSettings  ModifyLangfuseLoginSettingsRequest
     * @return ModifyLangfuseLoginSettingsResponse
     */
    CompletableFuture<ModifyLangfuseLoginSettingsResponse> modifyLangfuseLoginSettings(ModifyLangfuseLoginSettingsRequest request);

    /**
     * @param request the request parameters of ModifyLangfuseOrgMembership  ModifyLangfuseOrgMembershipRequest
     * @return ModifyLangfuseOrgMembershipResponse
     */
    CompletableFuture<ModifyLangfuseOrgMembershipResponse> modifyLangfuseOrgMembership(ModifyLangfuseOrgMembershipRequest request);

    /**
     * @param request the request parameters of ModifyLangfuseProjectMembership  ModifyLangfuseProjectMembershipRequest
     * @return ModifyLangfuseProjectMembershipResponse
     */
    CompletableFuture<ModifyLangfuseProjectMembershipResponse> modifyLangfuseProjectMembership(ModifyLangfuseProjectMembershipRequest request);

    /**
     * @param request the request parameters of ModifyLangfuseSecurityIPList  ModifyLangfuseSecurityIPListRequest
     * @return ModifyLangfuseSecurityIPListResponse
     */
    CompletableFuture<ModifyLangfuseSecurityIPListResponse> modifyLangfuseSecurityIPList(ModifyLangfuseSecurityIPListRequest request);

    /**
     * @param request the request parameters of ModifyLangfuseUserAllowOrgCreation  ModifyLangfuseUserAllowOrgCreationRequest
     * @return ModifyLangfuseUserAllowOrgCreationResponse
     */
    CompletableFuture<ModifyLangfuseUserAllowOrgCreationResponse> modifyLangfuseUserAllowOrgCreation(ModifyLangfuseUserAllowOrgCreationRequest request);

    /**
     * @param request the request parameters of ModifySecurityIPList  ModifySecurityIPListRequest
     * @return ModifySecurityIPListResponse
     */
    CompletableFuture<ModifySecurityIPListResponse> modifySecurityIPList(ModifySecurityIPListRequest request);

    /**
     * @param request the request parameters of ResetAccountPassword  ResetAccountPasswordRequest
     * @return ResetAccountPasswordResponse
     */
    CompletableFuture<ResetAccountPasswordResponse> resetAccountPassword(ResetAccountPasswordRequest request);

    /**
     * @param request the request parameters of ResetLangfuseUserPassword  ResetLangfuseUserPasswordRequest
     * @return ResetLangfuseUserPasswordResponse
     */
    CompletableFuture<ResetLangfuseUserPasswordResponse> resetLangfuseUserPassword(ResetLangfuseUserPasswordRequest request);

    /**
     * @param request the request parameters of RestartDBInstance  RestartDBInstanceRequest
     * @return RestartDBInstanceResponse
     */
    CompletableFuture<RestartDBInstanceResponse> restartDBInstance(RestartDBInstanceRequest request);

    /**
     * @param request the request parameters of StartDBInstance  StartDBInstanceRequest
     * @return StartDBInstanceResponse
     */
    CompletableFuture<StartDBInstanceResponse> startDBInstance(StartDBInstanceRequest request);

    /**
     * @param request the request parameters of StopDBInstance  StopDBInstanceRequest
     * @return StopDBInstanceResponse
     */
    CompletableFuture<StopDBInstanceResponse> stopDBInstance(StopDBInstanceRequest request);

    /**
     * @param request the request parameters of UpdateWhitelistTemplate  UpdateWhitelistTemplateRequest
     * @return UpdateWhitelistTemplateResponse
     */
    CompletableFuture<UpdateWhitelistTemplateResponse> updateWhitelistTemplate(UpdateWhitelistTemplateRequest request);

    /**
     * @param request the request parameters of UpgradeMinorVersion  UpgradeMinorVersionRequest
     * @return UpgradeMinorVersionResponse
     */
    CompletableFuture<UpgradeMinorVersionResponse> upgradeMinorVersion(UpgradeMinorVersionRequest request);

}
