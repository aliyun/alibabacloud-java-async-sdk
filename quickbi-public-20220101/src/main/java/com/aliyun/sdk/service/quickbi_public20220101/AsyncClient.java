// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.quickbi_public20220101;

import com.aliyun.core.utils.SdkAutoCloseable;
import com.aliyun.sdk.service.quickbi_public20220101.models.*;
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
     * <blockquote>
     * <p>Note: This operation supports only the new row-column permission model of Quick BI. If you are still using the legacy row-column permissions, migrate to the new row-column permission model before you call this operation. To migrate to the new row-column permission model, go to <strong>Organization Management</strong> &gt; <strong>Security Configuration</strong> &gt; <strong>Row-Column Permission Upgrade</strong>, and click <strong>One-Click Upgrade</strong> to upgrade to the new row-level permissions.</p>
     * </blockquote>
     * 
     * @param request the request parameters of AddDataLevelPermissionRuleUsers  AddDataLevelPermissionRuleUsersRequest
     * @return AddDataLevelPermissionRuleUsersResponse
     */
    CompletableFuture<AddDataLevelPermissionRuleUsersResponse> addDataLevelPermissionRuleUsers(AddDataLevelPermissionRuleUsersRequest request);

    /**
     * <b>description</b> :
     * <blockquote>
     * <p>: This operation only supports the new row and column permission model of Quick BI. If you are still using the legacy row and column permissions, perform a one-click migration to the new row and column permission model before calling this operation. To perform a one-click migration to the new row and column permission model, go to <strong>Organization management</strong> &gt; <strong>Security configuration</strong> &gt; <strong>Row and column permission upgrade</strong>, and click <strong>One-click upgrade</strong> to upgrade to the new row-level permissions.</p>
     * </blockquote>
     * 
     * @param request the request parameters of AddDataLevelPermissionWhiteList  AddDataLevelPermissionWhiteListRequest
     * @return AddDataLevelPermissionWhiteListResponse
     */
    CompletableFuture<AddDataLevelPermissionWhiteListResponse> addDataLevelPermissionWhiteList(AddDataLevelPermissionWhiteListRequest request);

    /**
     * @param request the request parameters of AddDataSource  AddDataSourceRequest
     * @return AddDataSourceResponse
     */
    CompletableFuture<AddDataSourceResponse> addDataSource(AddDataSourceRequest request);

    /**
     * @param request the request parameters of AddShareReport  AddShareReportRequest
     * @return AddShareReportResponse
     */
    CompletableFuture<AddShareReportResponse> addShareReport(AddShareReportRequest request);

    /**
     * @param request the request parameters of AddUser  AddUserRequest
     * @return AddUserResponse
     */
    CompletableFuture<AddUserResponse> addUser(AddUserRequest request);

    /**
     * @param request the request parameters of AddUserGroupMember  AddUserGroupMemberRequest
     * @return AddUserGroupMemberResponse
     */
    CompletableFuture<AddUserGroupMemberResponse> addUserGroupMember(AddUserGroupMemberRequest request);

    /**
     * @param request the request parameters of AddUserGroupMembers  AddUserGroupMembersRequest
     * @return AddUserGroupMembersResponse
     */
    CompletableFuture<AddUserGroupMembersResponse> addUserGroupMembers(AddUserGroupMembersRequest request);

    /**
     * @param request the request parameters of AddUserTagMeta  AddUserTagMetaRequest
     * @return AddUserTagMetaResponse
     */
    CompletableFuture<AddUserTagMetaResponse> addUserTagMeta(AddUserTagMetaRequest request);

    /**
     * @param request the request parameters of AddUserToWorkspace  AddUserToWorkspaceRequest
     * @return AddUserToWorkspaceResponse
     */
    CompletableFuture<AddUserToWorkspaceResponse> addUserToWorkspace(AddUserToWorkspaceRequest request);

    /**
     * @param request the request parameters of AddWorksAuthorization  AddWorksAuthorizationRequest
     * @return AddWorksAuthorizationResponse
     */
    CompletableFuture<AddWorksAuthorizationResponse> addWorksAuthorization(AddWorksAuthorizationRequest request);

    /**
     * @param request the request parameters of AddWorkspaceUsers  AddWorkspaceUsersRequest
     * @return AddWorkspaceUsersResponse
     */
    CompletableFuture<AddWorkspaceUsersResponse> addWorkspaceUsers(AddWorkspaceUsersRequest request);

    /**
     * @param request the request parameters of AllotDatasetAccelerationTask  AllotDatasetAccelerationTaskRequest
     * @return AllotDatasetAccelerationTaskResponse
     */
    CompletableFuture<AllotDatasetAccelerationTaskResponse> allotDatasetAccelerationTask(AllotDatasetAccelerationTaskRequest request);

    /**
     * @param request the request parameters of AuthorizeMenu  AuthorizeMenuRequest
     * @return AuthorizeMenuResponse
     */
    CompletableFuture<AuthorizeMenuResponse> authorizeMenu(AuthorizeMenuRequest request);

    /**
     * @deprecated OpenAPI BatchAddFeishuUsers is deprecated  * @param request  the request parameters of BatchAddFeishuUsers  BatchAddFeishuUsersRequest
     * @return BatchAddFeishuUsersResponse
     */
    @Deprecated
    CompletableFuture<BatchAddFeishuUsersResponse> batchAddFeishuUsers(BatchAddFeishuUsersRequest request);

    /**
     * @param request the request parameters of CancelAuthorizationMenu  CancelAuthorizationMenuRequest
     * @return CancelAuthorizationMenuResponse
     */
    CompletableFuture<CancelAuthorizationMenuResponse> cancelAuthorizationMenu(CancelAuthorizationMenuRequest request);

    /**
     * @param request the request parameters of CancelCollection  CancelCollectionRequest
     * @return CancelCollectionResponse
     */
    CompletableFuture<CancelCollectionResponse> cancelCollection(CancelCollectionRequest request);

    /**
     * @param request the request parameters of CancelReportShare  CancelReportShareRequest
     * @return CancelReportShareResponse
     */
    CompletableFuture<CancelReportShareResponse> cancelReportShare(CancelReportShareRequest request);

    /**
     * @param request the request parameters of ChangeVisibilityModel  ChangeVisibilityModelRequest
     * @return ChangeVisibilityModelResponse
     */
    CompletableFuture<ChangeVisibilityModelResponse> changeVisibilityModel(ChangeVisibilityModelRequest request);

    /**
     * @param request the request parameters of CheckDatasetExisted  CheckDatasetExistedRequest
     * @return CheckDatasetExistedResponse
     */
    CompletableFuture<CheckDatasetExistedResponse> checkDatasetExisted(CheckDatasetExistedRequest request);

    /**
     * @param request the request parameters of CheckOrganizationMember  CheckOrganizationMemberRequest
     * @return CheckOrganizationMemberResponse
     */
    CompletableFuture<CheckOrganizationMemberResponse> checkOrganizationMember(CheckOrganizationMemberRequest request);

    /**
     * @param request the request parameters of CheckReadable  CheckReadableRequest
     * @return CheckReadableResponse
     */
    CompletableFuture<CheckReadableResponse> checkReadable(CheckReadableRequest request);

    /**
     * @param request the request parameters of ClearDynamicTagCache  ClearDynamicTagCacheRequest
     * @return ClearDynamicTagCacheResponse
     */
    CompletableFuture<ClearDynamicTagCacheResponse> clearDynamicTagCache(ClearDynamicTagCacheRequest request);

    /**
     * @param request the request parameters of CreateCubeBySql  CreateCubeBySqlRequest
     * @return CreateCubeBySqlResponse
     */
    CompletableFuture<CreateCubeBySqlResponse> createCubeBySql(CreateCubeBySqlRequest request);

    /**
     * @param request the request parameters of CreateDataset  CreateDatasetRequest
     * @return CreateDatasetResponse
     */
    CompletableFuture<CreateDatasetResponse> createDataset(CreateDatasetRequest request);

    /**
     * <b>description</b> :
     * <p>For more information, see <a href="https://help.aliyun.com/document_detail/391291.html">Security enhancement for data permission control and parameter passing in embedded reports</a>.</p>
     * 
     * @param request the request parameters of CreateTicket  CreateTicketRequest
     * @return CreateTicketResponse
     */
    CompletableFuture<CreateTicketResponse> createTicket(CreateTicketRequest request);

    /**
     * @param request the request parameters of CreateTicket4AiPro  CreateTicket4AiProRequest
     * @return CreateTicket4AiProResponse
     */
    CompletableFuture<CreateTicket4AiProResponse> createTicket4AiPro(CreateTicket4AiProRequest request);

    /**
     * @param request the request parameters of CreateTicket4Copilot  CreateTicket4CopilotRequest
     * @return CreateTicket4CopilotResponse
     */
    CompletableFuture<CreateTicket4CopilotResponse> createTicket4Copilot(CreateTicket4CopilotRequest request);

    /**
     * @param request the request parameters of CreateUserGroup  CreateUserGroupRequest
     * @return CreateUserGroupResponse
     */
    CompletableFuture<CreateUserGroupResponse> createUserGroup(CreateUserGroupRequest request);

    /**
     * @param request the request parameters of CreateWorkspace  CreateWorkspaceRequest
     * @return CreateWorkspaceResponse
     */
    CompletableFuture<CreateWorkspaceResponse> createWorkspace(CreateWorkspaceRequest request);

    /**
     * @param request the request parameters of DataInterpretation  DataInterpretationRequest
     * @return DataInterpretationResponse
     */
    CompletableFuture<DataInterpretationResponse> dataInterpretation(DataInterpretationRequest request);

    /**
     * @param request the request parameters of DataSetBlood  DataSetBloodRequest
     * @return DataSetBloodResponse
     */
    CompletableFuture<DataSetBloodResponse> dataSetBlood(DataSetBloodRequest request);

    /**
     * @param request the request parameters of DataSourceBlood  DataSourceBloodRequest
     * @return DataSourceBloodResponse
     */
    CompletableFuture<DataSourceBloodResponse> dataSourceBlood(DataSourceBloodRequest request);

    /**
     * @param request the request parameters of DelayTicketExpireTime  DelayTicketExpireTimeRequest
     * @return DelayTicketExpireTimeResponse
     */
    CompletableFuture<DelayTicketExpireTimeResponse> delayTicketExpireTime(DelayTicketExpireTimeRequest request);

    /**
     * @param request the request parameters of DeleteAuthorizationByUserId  DeleteAuthorizationByUserIdRequest
     * @return DeleteAuthorizationByUserIdResponse
     */
    CompletableFuture<DeleteAuthorizationByUserIdResponse> deleteAuthorizationByUserId(DeleteAuthorizationByUserIdRequest request);

    /**
     * <b>description</b> :
     * <blockquote>
     * <p>This API supports only the new row-level permission model of Quick BI. If you use the old row-level permissions, you must migrate to the new model before you call this API. To migrate, go to Organization Management &gt; Security Settings &gt; Upgrade to New Row-level Permissions and click <strong>One-click Upgrade</strong>.</p>
     * </blockquote>
     * 
     * @param request the request parameters of DeleteDataLevelPermissionRuleUsers  DeleteDataLevelPermissionRuleUsersRequest
     * @return DeleteDataLevelPermissionRuleUsersResponse
     */
    CompletableFuture<DeleteDataLevelPermissionRuleUsersResponse> deleteDataLevelPermissionRuleUsers(DeleteDataLevelPermissionRuleUsersRequest request);

    /**
     * <b>description</b> :
     * <blockquote>
     * <p>This operation supports only the new Quick BI row-level permission model. If you are using the old model, you must upgrade before you call this operation. To upgrade, go to Organization Management &gt; Security Configurations &gt; Upgrade Row-level Permissions and click <strong>Upgrade Now</strong>.</p>
     * </blockquote>
     * 
     * @param request the request parameters of DeleteDataLevelRuleConfig  DeleteDataLevelRuleConfigRequest
     * @return DeleteDataLevelRuleConfigResponse
     */
    CompletableFuture<DeleteDataLevelRuleConfigResponse> deleteDataLevelRuleConfig(DeleteDataLevelRuleConfigRequest request);

    /**
     * @param request the request parameters of DeleteTicket  DeleteTicketRequest
     * @return DeleteTicketResponse
     */
    CompletableFuture<DeleteTicketResponse> deleteTicket(DeleteTicketRequest request);

    /**
     * @param request the request parameters of DeleteUser  DeleteUserRequest
     * @return DeleteUserResponse
     */
    CompletableFuture<DeleteUserResponse> deleteUser(DeleteUserRequest request);

    /**
     * @param request the request parameters of DeleteUserFromWorkspace  DeleteUserFromWorkspaceRequest
     * @return DeleteUserFromWorkspaceResponse
     */
    CompletableFuture<DeleteUserFromWorkspaceResponse> deleteUserFromWorkspace(DeleteUserFromWorkspaceRequest request);

    /**
     * @param request the request parameters of DeleteUserGroup  DeleteUserGroupRequest
     * @return DeleteUserGroupResponse
     */
    CompletableFuture<DeleteUserGroupResponse> deleteUserGroup(DeleteUserGroupRequest request);

    /**
     * @param request the request parameters of DeleteUserGroupMember  DeleteUserGroupMemberRequest
     * @return DeleteUserGroupMemberResponse
     */
    CompletableFuture<DeleteUserGroupMemberResponse> deleteUserGroupMember(DeleteUserGroupMemberRequest request);

    /**
     * @param request the request parameters of DeleteUserGroupMembers  DeleteUserGroupMembersRequest
     * @return DeleteUserGroupMembersResponse
     */
    CompletableFuture<DeleteUserGroupMembersResponse> deleteUserGroupMembers(DeleteUserGroupMembersRequest request);

    /**
     * @param request the request parameters of DeleteUserTagMeta  DeleteUserTagMetaRequest
     * @return DeleteUserTagMetaResponse
     */
    CompletableFuture<DeleteUserTagMetaResponse> deleteUserTagMeta(DeleteUserTagMetaRequest request);

    /**
     * @param request the request parameters of GetDataSourceConnectionInfo  GetDataSourceConnectionInfoRequest
     * @return GetDataSourceConnectionInfoResponse
     */
    CompletableFuture<GetDataSourceConnectionInfoResponse> getDataSourceConnectionInfo(GetDataSourceConnectionInfoRequest request);

    /**
     * @param request the request parameters of GetMailTaskList  GetMailTaskListRequest
     * @return GetMailTaskListResponse
     */
    CompletableFuture<GetMailTaskListResponse> getMailTaskList(GetMailTaskListRequest request);

    /**
     * @param request the request parameters of GetMailTaskStatus  GetMailTaskStatusRequest
     * @return GetMailTaskStatusResponse
     */
    CompletableFuture<GetMailTaskStatusResponse> getMailTaskStatus(GetMailTaskStatusRequest request);

    /**
     * @param request the request parameters of GetPersonalICode  GetPersonalICodeRequest
     * @return GetPersonalICodeResponse
     */
    CompletableFuture<GetPersonalICodeResponse> getPersonalICode(GetPersonalICodeRequest request);

    /**
     * @param request the request parameters of GetUserGroupInfo  GetUserGroupInfoRequest
     * @return GetUserGroupInfoResponse
     */
    CompletableFuture<GetUserGroupInfoResponse> getUserGroupInfo(GetUserGroupInfoRequest request);

    /**
     * @param request the request parameters of GetWorksEmbedList  GetWorksEmbedListRequest
     * @return GetWorksEmbedListResponse
     */
    CompletableFuture<GetWorksEmbedListResponse> getWorksEmbedList(GetWorksEmbedListRequest request);

    /**
     * @param request the request parameters of IpWhiteListConfig  IpWhiteListConfigRequest
     * @return IpWhiteListConfigResponse
     */
    CompletableFuture<IpWhiteListConfigResponse> ipWhiteListConfig(IpWhiteListConfigRequest request);

    /**
     * @param request the request parameters of ListAccelerationOfWorkspace  ListAccelerationOfWorkspaceRequest
     * @return ListAccelerationOfWorkspaceResponse
     */
    CompletableFuture<ListAccelerationOfWorkspaceResponse> listAccelerationOfWorkspace(ListAccelerationOfWorkspaceRequest request);

    /**
     * <b>description</b> :
     * <p>For more information about the parameter description, see <a href="https://help.aliyun.com/document_detail/409330.html">Create an API data source.</a></p>
     * 
     * @param request the request parameters of ListApiDatasource  ListApiDatasourceRequest
     * @return ListApiDatasourceResponse
     */
    CompletableFuture<ListApiDatasourceResponse> listApiDatasource(ListApiDatasourceRequest request);

    /**
     * @param request the request parameters of ListAuthConfigByResource  ListAuthConfigByResourceRequest
     * @return ListAuthConfigByResourceResponse
     */
    CompletableFuture<ListAuthConfigByResourceResponse> listAuthConfigByResource(ListAuthConfigByResourceRequest request);

    /**
     * @param request the request parameters of ListByUserGroupId  ListByUserGroupIdRequest
     * @return ListByUserGroupIdResponse
     */
    CompletableFuture<ListByUserGroupIdResponse> listByUserGroupId(ListByUserGroupIdRequest request);

    /**
     * @param request the request parameters of ListCollections  ListCollectionsRequest
     * @return ListCollectionsResponse
     */
    CompletableFuture<ListCollectionsResponse> listCollections(ListCollectionsRequest request);

    /**
     * <b>description</b> :
     * <blockquote>
     * <p>: You can only Quick BI the new row-column permission model. If you are still using the old row-column permission model, migrate to the new row-column permission model before you call this operation. To migrate row-level permissions to the new row-level permission model, perform the following steps: Choose Organizations&gt; Security Configurations&gt; Upgrade Row-Level Permissions. On the Upgrade Row-Level Permissions page, click <strong>Upgrade</strong>.</p>
     * </blockquote>
     * 
     * @param request the request parameters of ListCubeDataLevelPermissionConfig  ListCubeDataLevelPermissionConfigRequest
     * @return ListCubeDataLevelPermissionConfigResponse
     */
    CompletableFuture<ListCubeDataLevelPermissionConfigResponse> listCubeDataLevelPermissionConfig(ListCubeDataLevelPermissionConfigRequest request);

    /**
     * <b>description</b> :
     * <blockquote>
     * <p>: This operation supports only the new row and column permission model of Quick BI. If you are still using the legacy row and column permissions, migrate to the new model before calling this operation. To migrate to the new row and column permission model: In Organization Management &gt; Security Configuration &gt; Row and Column Permission Upgrade, click <strong>One-Click Upgrade</strong> to upgrade to the new row-level permissions.</p>
     * </blockquote>
     * 
     * @param request the request parameters of ListDataLevelPermissionWhiteList  ListDataLevelPermissionWhiteListRequest
     * @return ListDataLevelPermissionWhiteListResponse
     */
    CompletableFuture<ListDataLevelPermissionWhiteListResponse> listDataLevelPermissionWhiteList(ListDataLevelPermissionWhiteListRequest request);

    /**
     * @param request the request parameters of ListDataSource  ListDataSourceRequest
     * @return ListDataSourceResponse
     */
    CompletableFuture<ListDataSourceResponse> listDataSource(ListDataSourceRequest request);

    /**
     * @param request the request parameters of ListDynamicTag  ListDynamicTagRequest
     * @return ListDynamicTagResponse
     */
    CompletableFuture<ListDynamicTagResponse> listDynamicTag(ListDynamicTagRequest request);

    /**
     * @param request the request parameters of ListFavoriteReports  ListFavoriteReportsRequest
     * @return ListFavoriteReportsResponse
     */
    CompletableFuture<ListFavoriteReportsResponse> listFavoriteReports(ListFavoriteReportsRequest request);

    /**
     * @param request the request parameters of ListOrganizationRoleUsers  ListOrganizationRoleUsersRequest
     * @return ListOrganizationRoleUsersResponse
     */
    CompletableFuture<ListOrganizationRoleUsersResponse> listOrganizationRoleUsers(ListOrganizationRoleUsersRequest request);

    /**
     * @param request the request parameters of ListOrganizationRoles  ListOrganizationRolesRequest
     * @return ListOrganizationRolesResponse
     */
    CompletableFuture<ListOrganizationRolesResponse> listOrganizationRoles(ListOrganizationRolesRequest request);

    /**
     * @param request the request parameters of ListPortalMenuAuthorization  ListPortalMenuAuthorizationRequest
     * @return ListPortalMenuAuthorizationResponse
     */
    CompletableFuture<ListPortalMenuAuthorizationResponse> listPortalMenuAuthorization(ListPortalMenuAuthorizationRequest request);

    /**
     * @param request the request parameters of ListPortalMenus  ListPortalMenusRequest
     * @return ListPortalMenusResponse
     */
    CompletableFuture<ListPortalMenusResponse> listPortalMenus(ListPortalMenusRequest request);

    /**
     * @param request the request parameters of ListRecentViewReports  ListRecentViewReportsRequest
     * @return ListRecentViewReportsResponse
     */
    CompletableFuture<ListRecentViewReportsResponse> listRecentViewReports(ListRecentViewReportsRequest request);

    /**
     * @param request the request parameters of ListSharedReports  ListSharedReportsRequest
     * @return ListSharedReportsResponse
     */
    CompletableFuture<ListSharedReportsResponse> listSharedReports(ListSharedReportsRequest request);

    /**
     * @param request the request parameters of ListUserGroupsByUserId  ListUserGroupsByUserIdRequest
     * @return ListUserGroupsByUserIdResponse
     */
    CompletableFuture<ListUserGroupsByUserIdResponse> listUserGroupsByUserId(ListUserGroupsByUserIdRequest request);

    /**
     * @param request the request parameters of ListWhitePortalMenu  ListWhitePortalMenuRequest
     * @return ListWhitePortalMenuResponse
     */
    CompletableFuture<ListWhitePortalMenuResponse> listWhitePortalMenu(ListWhitePortalMenuRequest request);

    /**
     * @param request the request parameters of ListWorkspaceRoleUsers  ListWorkspaceRoleUsersRequest
     * @return ListWorkspaceRoleUsersResponse
     */
    CompletableFuture<ListWorkspaceRoleUsersResponse> listWorkspaceRoleUsers(ListWorkspaceRoleUsersRequest request);

    /**
     * @param request the request parameters of ListWorkspaceRoles  ListWorkspaceRolesRequest
     * @return ListWorkspaceRolesResponse
     */
    CompletableFuture<ListWorkspaceRolesResponse> listWorkspaceRoles(ListWorkspaceRolesRequest request);

    /**
     * @param request the request parameters of ListWorkspaceUserRolesByUserId  ListWorkspaceUserRolesByUserIdRequest
     * @return ListWorkspaceUserRolesByUserIdResponse
     */
    CompletableFuture<ListWorkspaceUserRolesByUserIdResponse> listWorkspaceUserRolesByUserId(ListWorkspaceUserRolesByUserIdRequest request);

    /**
     * @param request the request parameters of ManualRunMailTask  ManualRunMailTaskRequest
     * @return ManualRunMailTaskResponse
     */
    CompletableFuture<ManualRunMailTaskResponse> manualRunMailTask(ManualRunMailTaskRequest request);

    /**
     * @param request the request parameters of ModifyAiproEmbedConfig  ModifyAiproEmbedConfigRequest
     * @return ModifyAiproEmbedConfigResponse
     */
    CompletableFuture<ModifyAiproEmbedConfigResponse> modifyAiproEmbedConfig(ModifyAiproEmbedConfigRequest request);

    /**
     * <b>description</b> :
     * <p>When you modify a query statement, you can modify only the top-level JsonObject. You cannot modify parameters that are nested in multiple layers. For more information about the parameters, see <a href="https://help.aliyun.com/document_detail/409330.html">Create an API data source</a>.</p>
     * 
     * @param request the request parameters of ModifyApiDatasourceParameters  ModifyApiDatasourceParametersRequest
     * @return ModifyApiDatasourceParametersResponse
     */
    CompletableFuture<ModifyApiDatasourceParametersResponse> modifyApiDatasourceParameters(ModifyApiDatasourceParametersRequest request);

    /**
     * @param request the request parameters of ModifyCopilotEmbedConfig  ModifyCopilotEmbedConfigRequest
     * @return ModifyCopilotEmbedConfigResponse
     */
    CompletableFuture<ModifyCopilotEmbedConfigResponse> modifyCopilotEmbedConfig(ModifyCopilotEmbedConfigRequest request);

    /**
     * @param request the request parameters of ModifyDashboardNl2sqlStatus  ModifyDashboardNl2sqlStatusRequest
     * @return ModifyDashboardNl2sqlStatusResponse
     */
    CompletableFuture<ModifyDashboardNl2sqlStatusResponse> modifyDashboardNl2sqlStatus(ModifyDashboardNl2sqlStatusRequest request);

    /**
     * @param request the request parameters of QueryAccelerationLogByCubeId  QueryAccelerationLogByCubeIdRequest
     * @return QueryAccelerationLogByCubeIdResponse
     */
    CompletableFuture<QueryAccelerationLogByCubeIdResponse> queryAccelerationLogByCubeId(QueryAccelerationLogByCubeIdRequest request);

    /**
     * @param request the request parameters of QueryAiproEmbedConfig  QueryAiproEmbedConfigRequest
     * @return QueryAiproEmbedConfigResponse
     */
    CompletableFuture<QueryAiproEmbedConfigResponse> queryAiproEmbedConfig(QueryAiproEmbedConfigRequest request);

    /**
     * @param request the request parameters of QueryApprovalInfo  QueryApprovalInfoRequest
     * @return QueryApprovalInfoResponse
     */
    CompletableFuture<QueryApprovalInfoResponse> queryApprovalInfo(QueryApprovalInfoRequest request);

    /**
     * @param request the request parameters of QueryAuditLog  QueryAuditLogRequest
     * @return QueryAuditLogResponse
     */
    CompletableFuture<QueryAuditLogResponse> queryAuditLog(QueryAuditLogRequest request);

    /**
     * @param request the request parameters of QueryComponentPerformance  QueryComponentPerformanceRequest
     * @return QueryComponentPerformanceResponse
     */
    CompletableFuture<QueryComponentPerformanceResponse> queryComponentPerformance(QueryComponentPerformanceRequest request);

    /**
     * @param request the request parameters of QueryCopilotEmbedConfig  QueryCopilotEmbedConfigRequest
     * @return QueryCopilotEmbedConfigResponse
     */
    CompletableFuture<QueryCopilotEmbedConfigResponse> queryCopilotEmbedConfig(QueryCopilotEmbedConfigRequest request);

    /**
     * @param request the request parameters of QueryCubeOptimization  QueryCubeOptimizationRequest
     * @return QueryCubeOptimizationResponse
     */
    CompletableFuture<QueryCubeOptimizationResponse> queryCubeOptimization(QueryCubeOptimizationRequest request);

    /**
     * @param request the request parameters of QueryCubePerformance  QueryCubePerformanceRequest
     * @return QueryCubePerformanceResponse
     */
    CompletableFuture<QueryCubePerformanceResponse> queryCubePerformance(QueryCubePerformanceRequest request);

    /**
     * @param request the request parameters of QueryDashboardNl2sql  QueryDashboardNl2sqlRequest
     * @return QueryDashboardNl2sqlResponse
     */
    CompletableFuture<QueryDashboardNl2sqlResponse> queryDashboardNl2sql(QueryDashboardNl2sqlRequest request);

    /**
     * <b>description</b> :
     * <h3>Before you begin</h3>
     * <p>You must first create a Data Service API by using the Data Service feature of Quick BI. For more information, see <a href="https://help.aliyun.com/document_detail/144980.html">Data Service</a>.</p>
     * <h3>Limits</h3>
     * <ul>
     * <li>The Data Service feature is available only to Professional Edition users.</li>
     * <li>For Data Service API calls, the API timeout period is 60s, and the queries per second (QPS) limit for a single API is 10.</li>
     * <li>If row-level permissions are enabled for the dataset referenced by a Data Service API, API calls are also intercepted by the row-level access policy.</li>
     * </ul>
     * 
     * @param request the request parameters of QueryData  QueryDataRequest
     * @return QueryDataResponse
     */
    CompletableFuture<QueryDataResponse> queryData(QueryDataRequest request);

    /**
     * @param request the request parameters of QueryDataRange  QueryDataRangeRequest
     * @return QueryDataRangeResponse
     */
    CompletableFuture<QueryDataRangeResponse> queryDataRange(QueryDataRangeRequest request);

    /**
     * @deprecated OpenAPI QueryDataService is deprecated, please use quickbi-public::2022-01-01::QueryData instead.  * @description #### Before you begin
     * You have created an API in Data Service of Quick BI. For more information, see [Data Service](https://help.aliyun.com/document_detail/144980.html).
     * #### Limits
     * * The Data Service feature is available only to Quick BI Professional Edition users. 
     * * When you invoke a Data Service API, the timeout period is 60 seconds, and the queries per second (QPS) limit for a single API is 10.
     * * If row-level permissions are enabled for the dataset referenced by a Data Service API, the invocation may be blocked by the row-level access policy.
     * 
     * @param request the request parameters of QueryDataService  QueryDataServiceRequest
     * @return QueryDataServiceResponse
     */
    @Deprecated
    CompletableFuture<QueryDataServiceResponse> queryDataService(QueryDataServiceRequest request);

    /**
     * @param request the request parameters of QueryDataServiceList  QueryDataServiceListRequest
     * @return QueryDataServiceListResponse
     */
    CompletableFuture<QueryDataServiceListResponse> queryDataServiceList(QueryDataServiceListRequest request);

    /**
     * <b>description</b> :
     * <p>The details include the associated data source, folder, and dataset model, which contains information such as dimensions, measures, physical fields, custom SQL text, and associations.</p>
     * 
     * @param request the request parameters of QueryDatasetDetailInfo  QueryDatasetDetailInfoRequest
     * @return QueryDatasetDetailInfoResponse
     */
    CompletableFuture<QueryDatasetDetailInfoResponse> queryDatasetDetailInfo(QueryDatasetDetailInfoRequest request);

    /**
     * @param request the request parameters of QueryDatasetInfo  QueryDatasetInfoRequest
     * @return QueryDatasetInfoResponse
     */
    CompletableFuture<QueryDatasetInfoResponse> queryDatasetInfo(QueryDatasetInfoRequest request);

    /**
     * @param request the request parameters of QueryDatasetList  QueryDatasetListRequest
     * @return QueryDatasetListResponse
     */
    CompletableFuture<QueryDatasetListResponse> queryDatasetList(QueryDatasetListRequest request);

    /**
     * @param request the request parameters of QueryDatasetSmartqStatus  QueryDatasetSmartqStatusRequest
     * @return QueryDatasetSmartqStatusResponse
     */
    CompletableFuture<QueryDatasetSmartqStatusResponse> queryDatasetSmartqStatus(QueryDatasetSmartqStatusRequest request);

    /**
     * <b>description</b> :
     * <blockquote>
     * <p>: This operation supports only the new row- and column-level permission model of Quick BI. If you are still using the legacy row- and column-level permissions, migrate to the new row- and column-level permission model before you call this operation. To migrate to the new model, go to <strong>Organization management</strong> &gt; <strong>Security settings</strong> &gt; <strong>Upgrade row- and column-level permissions to new version</strong>, and click <strong>One-click upgrade</strong>.</p>
     * </blockquote>
     * 
     * @param request the request parameters of QueryDatasetSwitchInfo  QueryDatasetSwitchInfoRequest
     * @return QueryDatasetSwitchInfoResponse
     */
    CompletableFuture<QueryDatasetSwitchInfoResponse> queryDatasetSwitchInfo(QueryDatasetSwitchInfoRequest request);

    /**
     * @param request the request parameters of QueryEmbeddedInfo  QueryEmbeddedInfoRequest
     * @return QueryEmbeddedInfoResponse
     */
    CompletableFuture<QueryEmbeddedInfoResponse> queryEmbeddedInfo(QueryEmbeddedInfoRequest request);

    /**
     * @param request the request parameters of QueryEmbeddedStatus  QueryEmbeddedStatusRequest
     * @return QueryEmbeddedStatusResponse
     */
    CompletableFuture<QueryEmbeddedStatusResponse> queryEmbeddedStatus(QueryEmbeddedStatusRequest request);

    /**
     * @param request the request parameters of QueryLastAccelerationEngineJob  QueryLastAccelerationEngineJobRequest
     * @return QueryLastAccelerationEngineJobResponse
     */
    CompletableFuture<QueryLastAccelerationEngineJobResponse> queryLastAccelerationEngineJob(QueryLastAccelerationEngineJobRequest request);

    /**
     * @param request the request parameters of QueryLlmCubeWithThemeListByUserId  QueryLlmCubeWithThemeListByUserIdRequest
     * @return QueryLlmCubeWithThemeListByUserIdResponse
     */
    CompletableFuture<QueryLlmCubeWithThemeListByUserIdResponse> queryLlmCubeWithThemeListByUserId(QueryLlmCubeWithThemeListByUserIdRequest request);

    /**
     * @param request the request parameters of QueryOrganizationRoleConfig  QueryOrganizationRoleConfigRequest
     * @return QueryOrganizationRoleConfigResponse
     */
    CompletableFuture<QueryOrganizationRoleConfigResponse> queryOrganizationRoleConfig(QueryOrganizationRoleConfigRequest request);

    /**
     * @param request the request parameters of QueryOrganizationWorkspaceList  QueryOrganizationWorkspaceListRequest
     * @return QueryOrganizationWorkspaceListResponse
     */
    CompletableFuture<QueryOrganizationWorkspaceListResponse> queryOrganizationWorkspaceList(QueryOrganizationWorkspaceListRequest request);

    /**
     * @deprecated OpenAPI QueryReadableResourcesListByUserId is deprecated, please use quickbi-public::2022-01-01::QueryReadableResourcesListByUserIdV2 instead.  * @param request  the request parameters of QueryReadableResourcesListByUserId  QueryReadableResourcesListByUserIdRequest
     * @return QueryReadableResourcesListByUserIdResponse
     */
    @Deprecated
    CompletableFuture<QueryReadableResourcesListByUserIdResponse> queryReadableResourcesListByUserId(QueryReadableResourcesListByUserIdRequest request);

    /**
     * @param request the request parameters of QueryReadableResourcesListByUserIdV2  QueryReadableResourcesListByUserIdV2Request
     * @return QueryReadableResourcesListByUserIdV2Response
     */
    CompletableFuture<QueryReadableResourcesListByUserIdV2Response> queryReadableResourcesListByUserIdV2(QueryReadableResourcesListByUserIdV2Request request);

    /**
     * @param request the request parameters of QueryReportPerformance  QueryReportPerformanceRequest
     * @return QueryReportPerformanceResponse
     */
    CompletableFuture<QueryReportPerformanceResponse> queryReportPerformance(QueryReportPerformanceRequest request);

    /**
     * @param request the request parameters of QueryShareList  QueryShareListRequest
     * @return QueryShareListResponse
     */
    CompletableFuture<QueryShareListResponse> queryShareList(QueryShareListRequest request);

    /**
     * @param request the request parameters of QuerySharesToUserList  QuerySharesToUserListRequest
     * @return QuerySharesToUserListResponse
     */
    CompletableFuture<QuerySharesToUserListResponse> querySharesToUserList(QuerySharesToUserListRequest request);

    /**
     * @param request the request parameters of QuerySmartqPermissionByCubeId  QuerySmartqPermissionByCubeIdRequest
     * @return QuerySmartqPermissionByCubeIdResponse
     */
    CompletableFuture<QuerySmartqPermissionByCubeIdResponse> querySmartqPermissionByCubeId(QuerySmartqPermissionByCubeIdRequest request);

    /**
     * @param request the request parameters of QueryTicketInfo  QueryTicketInfoRequest
     * @return QueryTicketInfoResponse
     */
    CompletableFuture<QueryTicketInfoResponse> queryTicketInfo(QueryTicketInfoRequest request);

    /**
     * @param request the request parameters of QueryUserByMobileAccount  QueryUserByMobileAccountRequest
     * @return QueryUserByMobileAccountResponse
     */
    CompletableFuture<QueryUserByMobileAccountResponse> queryUserByMobileAccount(QueryUserByMobileAccountRequest request);

    /**
     * @param request the request parameters of QueryUserCreditUsage  QueryUserCreditUsageRequest
     * @return QueryUserCreditUsageResponse
     */
    CompletableFuture<QueryUserCreditUsageResponse> queryUserCreditUsage(QueryUserCreditUsageRequest request);

    /**
     * @param request the request parameters of QueryUserGroupListByParentId  QueryUserGroupListByParentIdRequest
     * @return QueryUserGroupListByParentIdResponse
     */
    CompletableFuture<QueryUserGroupListByParentIdResponse> queryUserGroupListByParentId(QueryUserGroupListByParentIdRequest request);

    /**
     * @param request the request parameters of QueryUserGroupMember  QueryUserGroupMemberRequest
     * @return QueryUserGroupMemberResponse
     */
    CompletableFuture<QueryUserGroupMemberResponse> queryUserGroupMember(QueryUserGroupMemberRequest request);

    /**
     * @param request the request parameters of QueryUserInfoByAccount  QueryUserInfoByAccountRequest
     * @return QueryUserInfoByAccountResponse
     */
    CompletableFuture<QueryUserInfoByAccountResponse> queryUserInfoByAccount(QueryUserInfoByAccountRequest request);

    /**
     * @param request the request parameters of QueryUserInfoByUserId  QueryUserInfoByUserIdRequest
     * @return QueryUserInfoByUserIdResponse
     */
    CompletableFuture<QueryUserInfoByUserIdResponse> queryUserInfoByUserId(QueryUserInfoByUserIdRequest request);

    /**
     * @param request the request parameters of QueryUserList  QueryUserListRequest
     * @return QueryUserListResponse
     */
    CompletableFuture<QueryUserListResponse> queryUserList(QueryUserListRequest request);

    /**
     * @param request the request parameters of QueryUserRoleInfoInWorkspace  QueryUserRoleInfoInWorkspaceRequest
     * @return QueryUserRoleInfoInWorkspaceResponse
     */
    CompletableFuture<QueryUserRoleInfoInWorkspaceResponse> queryUserRoleInfoInWorkspace(QueryUserRoleInfoInWorkspaceRequest request);

    /**
     * @param request the request parameters of QueryUserTagMetaList  QueryUserTagMetaListRequest
     * @return QueryUserTagMetaListResponse
     */
    CompletableFuture<QueryUserTagMetaListResponse> queryUserTagMetaList(QueryUserTagMetaListRequest request);

    /**
     * @param request the request parameters of QueryUserTagValueList  QueryUserTagValueListRequest
     * @return QueryUserTagValueListResponse
     */
    CompletableFuture<QueryUserTagValueListResponse> queryUserTagValueList(QueryUserTagValueListRequest request);

    /**
     * @param request the request parameters of QueryWorks  QueryWorksRequest
     * @return QueryWorksResponse
     */
    CompletableFuture<QueryWorksResponse> queryWorks(QueryWorksRequest request);

    /**
     * @param request the request parameters of QueryWorksBloodRelationship  QueryWorksBloodRelationshipRequest
     * @return QueryWorksBloodRelationshipResponse
     */
    CompletableFuture<QueryWorksBloodRelationshipResponse> queryWorksBloodRelationship(QueryWorksBloodRelationshipRequest request);

    /**
     * @param request the request parameters of QueryWorksByOrganization  QueryWorksByOrganizationRequest
     * @return QueryWorksByOrganizationResponse
     */
    CompletableFuture<QueryWorksByOrganizationResponse> queryWorksByOrganization(QueryWorksByOrganizationRequest request);

    /**
     * @param request the request parameters of QueryWorksByWorkspace  QueryWorksByWorkspaceRequest
     * @return QueryWorksByWorkspaceResponse
     */
    CompletableFuture<QueryWorksByWorkspaceResponse> queryWorksByWorkspace(QueryWorksByWorkspaceRequest request);

    /**
     * @param request the request parameters of QueryWorkspaceRoleConfig  QueryWorkspaceRoleConfigRequest
     * @return QueryWorkspaceRoleConfigResponse
     */
    CompletableFuture<QueryWorkspaceRoleConfigResponse> queryWorkspaceRoleConfig(QueryWorkspaceRoleConfigRequest request);

    /**
     * @param request the request parameters of QueryWorkspaceUserList  QueryWorkspaceUserListRequest
     * @return QueryWorkspaceUserListResponse
     */
    CompletableFuture<QueryWorkspaceUserListResponse> queryWorkspaceUserList(QueryWorkspaceUserListRequest request);

    /**
     * @param request the request parameters of ResultCallback  ResultCallbackRequest
     * @return ResultCallbackResponse
     */
    CompletableFuture<ResultCallbackResponse> resultCallback(ResultCallbackRequest request);

    /**
     * @param request the request parameters of SaveFavorites  SaveFavoritesRequest
     * @return SaveFavoritesResponse
     */
    CompletableFuture<SaveFavoritesResponse> saveFavorites(SaveFavoritesRequest request);

    /**
     * <b>description</b> :
     * <blockquote>
     * <p>This interface only supports the new version of Quick BI\&quot;s row and column permission model. If you are still using the old row and column permissions, please migrate to the new row and column permission model before calling this interface. The steps to migrate to the new row and column permission model: In Organization Management --&gt; Security Configuration --&gt; Upgrade Row and Column Permissions to New Version, click <strong>One-Click Upgrade</strong> to upgrade to the new row-level permissions.</p>
     * </blockquote>
     * 
     * @param request the request parameters of SetDataLevelPermissionExtraConfig  SetDataLevelPermissionExtraConfigRequest
     * @return SetDataLevelPermissionExtraConfigResponse
     */
    CompletableFuture<SetDataLevelPermissionExtraConfigResponse> setDataLevelPermissionExtraConfig(SetDataLevelPermissionExtraConfigRequest request);

    /**
     * <b>description</b> :
     * <blockquote>
     * <p>This interface only supports the new row and column permission model of Quick BI. If you are still using the old row and column permissions, please migrate to the new row and column permission model before calling this interface. Steps to migrate to the new row and column permission model: In Organization Management --&gt; Security Configuration --&gt; Upgrade Row and Column Permissions to New Version, click <strong>One-Click Upgrade</strong> to upgrade to the new row-level permissions.</p>
     * </blockquote>
     * 
     * @param request the request parameters of SetDataLevelPermissionRuleConfig  SetDataLevelPermissionRuleConfigRequest
     * @return SetDataLevelPermissionRuleConfigResponse
     */
    CompletableFuture<SetDataLevelPermissionRuleConfigResponse> setDataLevelPermissionRuleConfig(SetDataLevelPermissionRuleConfigRequest request);

    /**
     * <b>description</b> :
     * <blockquote>
     * <p>: You can only Quick BI the new row-column permission model. If you are still using the old row-column permission model, migrate to the new row-column permission model before you call this operation. To migrate row-level permissions to the new row-level permission model, perform the following steps: Choose Organizations&gt; Security Configurations&gt; Upgrade Row-Level Permissions. On the Upgrade Row-Level Permissions page, click <strong>Upgrade</strong>.</p>
     * </blockquote>
     * 
     * @param request the request parameters of SetDataLevelPermissionWhiteList  SetDataLevelPermissionWhiteListRequest
     * @return SetDataLevelPermissionWhiteListResponse
     */
    CompletableFuture<SetDataLevelPermissionWhiteListResponse> setDataLevelPermissionWhiteList(SetDataLevelPermissionWhiteListRequest request);

    /**
     * @param request the request parameters of SetUserCreditLimit  SetUserCreditLimitRequest
     * @return SetUserCreditLimitResponse
     */
    CompletableFuture<SetUserCreditLimitResponse> setUserCreditLimit(SetUserCreditLimitRequest request);

    /**
     * @param request the request parameters of SmartqAuthTransfer  SmartqAuthTransferRequest
     * @return SmartqAuthTransferResponse
     */
    CompletableFuture<SmartqAuthTransferResponse> smartqAuthTransfer(SmartqAuthTransferRequest request);

    /**
     * <b>description</b> :
     * <p>Manages authorizations for Intelligent Q\&amp;A in batches. Granting an existing authorization is treated as a new grant operation. By default, an attempt to delete an authorization that does not exist is skipped and no audit log is recorded.</p>
     * 
     * @param request the request parameters of SmartqAuthorize  SmartqAuthorizeRequest
     * @return SmartqAuthorizeResponse
     */
    CompletableFuture<SmartqAuthorizeResponse> smartqAuthorize(SmartqAuthorizeRequest request);

    /**
     * <b>description</b> :
     * <p>Note: When a user is authorized to call this API, the user can query data as a specified user by passing in the userId parameter.</p>
     * 
     * @param request the request parameters of SmartqQueryAbility  SmartqQueryAbilityRequest
     * @return SmartqQueryAbilityResponse
     */
    CompletableFuture<SmartqQueryAbilityResponse> smartqQueryAbility(SmartqQueryAbilityRequest request);

    /**
     * @param request the request parameters of TransferUsergroup  TransferUsergroupRequest
     * @return TransferUsergroupResponse
     */
    CompletableFuture<TransferUsergroupResponse> transferUsergroup(TransferUsergroupRequest request);

    /**
     * @param request the request parameters of UpdateAuthorizationAttributes  UpdateAuthorizationAttributesRequest
     * @return UpdateAuthorizationAttributesResponse
     */
    CompletableFuture<UpdateAuthorizationAttributesResponse> updateAuthorizationAttributes(UpdateAuthorizationAttributesRequest request);

    /**
     * @param request the request parameters of UpdateCubeBySql  UpdateCubeBySqlRequest
     * @return UpdateCubeBySqlResponse
     */
    CompletableFuture<UpdateCubeBySqlResponse> updateCubeBySql(UpdateCubeBySqlRequest request);

    /**
     * <b>description</b> :
     * <blockquote>
     * <p>This API operation supports only the new row-level and column-level permission model in Quick BI. If you are using the old permission model, you must migrate to the new model before calling this operation. To migrate, navigate to Organization Management &gt; Security Configuration &gt; Upgrade to New Row-level and Column-level Permissions, and then click <strong>One-click Upgrade</strong>.</p>
     * </blockquote>
     * 
     * @param request the request parameters of UpdateDataLevelPermissionStatus  UpdateDataLevelPermissionStatusRequest
     * @return UpdateDataLevelPermissionStatusResponse
     */
    CompletableFuture<UpdateDataLevelPermissionStatusResponse> updateDataLevelPermissionStatus(UpdateDataLevelPermissionStatusRequest request);

    /**
     * @param request the request parameters of UpdateDataSource  UpdateDataSourceRequest
     * @return UpdateDataSourceResponse
     */
    CompletableFuture<UpdateDataSourceResponse> updateDataSource(UpdateDataSourceRequest request);

    /**
     * @param request the request parameters of UpdateDataSourceProperties  UpdateDataSourcePropertiesRequest
     * @return UpdateDataSourcePropertiesResponse
     */
    CompletableFuture<UpdateDataSourcePropertiesResponse> updateDataSourceProperties(UpdateDataSourcePropertiesRequest request);

    /**
     * @param request the request parameters of UpdateEmbeddedStatus  UpdateEmbeddedStatusRequest
     * @return UpdateEmbeddedStatusResponse
     */
    CompletableFuture<UpdateEmbeddedStatusResponse> updateEmbeddedStatus(UpdateEmbeddedStatusRequest request);

    /**
     * @param request the request parameters of UpdatePersonalICode  UpdatePersonalICodeRequest
     * @return UpdatePersonalICodeResponse
     */
    CompletableFuture<UpdatePersonalICodeResponse> updatePersonalICode(UpdatePersonalICodeRequest request);

    /**
     * @param request the request parameters of UpdateTicketNum  UpdateTicketNumRequest
     * @return UpdateTicketNumResponse
     */
    CompletableFuture<UpdateTicketNumResponse> updateTicketNum(UpdateTicketNumRequest request);

    /**
     * @param request the request parameters of UpdateUser  UpdateUserRequest
     * @return UpdateUserResponse
     */
    CompletableFuture<UpdateUserResponse> updateUser(UpdateUserRequest request);

    /**
     * @param request the request parameters of UpdateUserGroup  UpdateUserGroupRequest
     * @return UpdateUserGroupResponse
     */
    CompletableFuture<UpdateUserGroupResponse> updateUserGroup(UpdateUserGroupRequest request);

    /**
     * @param request the request parameters of UpdateUserTagMeta  UpdateUserTagMetaRequest
     * @return UpdateUserTagMetaResponse
     */
    CompletableFuture<UpdateUserTagMetaResponse> updateUserTagMeta(UpdateUserTagMetaRequest request);

    /**
     * @param request the request parameters of UpdateUserTagValue  UpdateUserTagValueRequest
     * @return UpdateUserTagValueResponse
     */
    CompletableFuture<UpdateUserTagValueResponse> updateUserTagValue(UpdateUserTagValueRequest request);

    /**
     * @param request the request parameters of UpdateWorkspaceUserRole  UpdateWorkspaceUserRoleRequest
     * @return UpdateWorkspaceUserRoleResponse
     */
    CompletableFuture<UpdateWorkspaceUserRoleResponse> updateWorkspaceUserRole(UpdateWorkspaceUserRoleRequest request);

    /**
     * @param request the request parameters of UpdateWorkspaceUsersRole  UpdateWorkspaceUsersRoleRequest
     * @return UpdateWorkspaceUsersRoleResponse
     */
    CompletableFuture<UpdateWorkspaceUsersRoleResponse> updateWorkspaceUsersRole(UpdateWorkspaceUsersRoleRequest request);

    /**
     * @param request the request parameters of WithdrawAllUserGroups  WithdrawAllUserGroupsRequest
     * @return WithdrawAllUserGroupsResponse
     */
    CompletableFuture<WithdrawAllUserGroupsResponse> withdrawAllUserGroups(WithdrawAllUserGroupsRequest request);

}
