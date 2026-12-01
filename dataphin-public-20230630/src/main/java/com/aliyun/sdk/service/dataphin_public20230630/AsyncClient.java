// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.dataphin_public20230630;

import com.aliyun.core.utils.SdkAutoCloseable;
import com.aliyun.sdk.service.dataphin_public20230630.models.*;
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
     * @param request the request parameters of AddDataServiceAppMember  AddDataServiceAppMemberRequest
     * @return AddDataServiceAppMemberResponse
     */
    CompletableFuture<AddDataServiceAppMemberResponse> addDataServiceAppMember(AddDataServiceAppMemberRequest request);

    /**
     * @param request the request parameters of AddDataServiceProjectMember  AddDataServiceProjectMemberRequest
     * @return AddDataServiceProjectMemberResponse
     */
    CompletableFuture<AddDataServiceProjectMemberResponse> addDataServiceProjectMember(AddDataServiceProjectMemberRequest request);

    /**
     * @param request the request parameters of AddProjectMember  AddProjectMemberRequest
     * @return AddProjectMemberResponse
     */
    CompletableFuture<AddProjectMemberResponse> addProjectMember(AddProjectMemberRequest request);

    /**
     * @param request the request parameters of AddRegisterLineage  AddRegisterLineageRequest
     * @return AddRegisterLineageResponse
     */
    CompletableFuture<AddRegisterLineageResponse> addRegisterLineage(AddRegisterLineageRequest request);

    /**
     * @param request the request parameters of AddTenantMembers  AddTenantMembersRequest
     * @return AddTenantMembersResponse
     */
    CompletableFuture<AddTenantMembersResponse> addTenantMembers(AddTenantMembersRequest request);

    /**
     * @param request the request parameters of AddTenantMembersBySourceUser  AddTenantMembersBySourceUserRequest
     * @return AddTenantMembersBySourceUserResponse
     */
    CompletableFuture<AddTenantMembersBySourceUserResponse> addTenantMembersBySourceUser(AddTenantMembersBySourceUserRequest request);

    /**
     * @param request the request parameters of AddUserGroupMember  AddUserGroupMemberRequest
     * @return AddUserGroupMemberResponse
     */
    CompletableFuture<AddUserGroupMemberResponse> addUserGroupMember(AddUserGroupMemberRequest request);

    /**
     * @param request the request parameters of ApplyDataServiceApi  ApplyDataServiceApiRequest
     * @return ApplyDataServiceApiResponse
     */
    CompletableFuture<ApplyDataServiceApiResponse> applyDataServiceApi(ApplyDataServiceApiRequest request);

    /**
     * @param request the request parameters of ApplyDataServiceApp  ApplyDataServiceAppRequest
     * @return ApplyDataServiceAppResponse
     */
    CompletableFuture<ApplyDataServiceAppResponse> applyDataServiceApp(ApplyDataServiceAppRequest request);

    /**
     * @param request the request parameters of ApplyResourcePermission  ApplyResourcePermissionRequest
     * @return ApplyResourcePermissionResponse
     */
    CompletableFuture<ApplyResourcePermissionResponse> applyResourcePermission(ApplyResourcePermissionRequest request);

    /**
     * @param request the request parameters of AssignQualityRuleOfAllRuleScopeSchedules  AssignQualityRuleOfAllRuleScopeSchedulesRequest
     * @return AssignQualityRuleOfAllRuleScopeSchedulesResponse
     */
    CompletableFuture<AssignQualityRuleOfAllRuleScopeSchedulesResponse> assignQualityRuleOfAllRuleScopeSchedules(AssignQualityRuleOfAllRuleScopeSchedulesRequest request);

    /**
     * @param request the request parameters of BatchCreateKgEntity  BatchCreateKgEntityRequest
     * @return BatchCreateKgEntityResponse
     */
    CompletableFuture<BatchCreateKgEntityResponse> batchCreateKgEntity(BatchCreateKgEntityRequest request);

    /**
     * @param request the request parameters of BatchCreateKgRelation  BatchCreateKgRelationRequest
     * @return BatchCreateKgRelationResponse
     */
    CompletableFuture<BatchCreateKgRelationResponse> batchCreateKgRelation(BatchCreateKgRelationRequest request);

    /**
     * @param request the request parameters of BatchHandoverAsset  BatchHandoverAssetRequest
     * @return BatchHandoverAssetResponse
     */
    CompletableFuture<BatchHandoverAssetResponse> batchHandoverAsset(BatchHandoverAssetRequest request);

    /**
     * @param request the request parameters of CheckComputeClusterConnectivityById  CheckComputeClusterConnectivityByIdRequest
     * @return CheckComputeClusterConnectivityByIdResponse
     */
    CompletableFuture<CheckComputeClusterConnectivityByIdResponse> checkComputeClusterConnectivityById(CheckComputeClusterConnectivityByIdRequest request);

    /**
     * @param request the request parameters of CheckComputeSourceConnectivity  CheckComputeSourceConnectivityRequest
     * @return CheckComputeSourceConnectivityResponse
     */
    CompletableFuture<CheckComputeSourceConnectivityResponse> checkComputeSourceConnectivity(CheckComputeSourceConnectivityRequest request);

    /**
     * @param request the request parameters of CheckComputeSourceConnectivityById  CheckComputeSourceConnectivityByIdRequest
     * @return CheckComputeSourceConnectivityByIdResponse
     */
    CompletableFuture<CheckComputeSourceConnectivityByIdResponse> checkComputeSourceConnectivityById(CheckComputeSourceConnectivityByIdRequest request);

    /**
     * @param request the request parameters of CheckDataSourceConnectivity  CheckDataSourceConnectivityRequest
     * @return CheckDataSourceConnectivityResponse
     */
    CompletableFuture<CheckDataSourceConnectivityResponse> checkDataSourceConnectivity(CheckDataSourceConnectivityRequest request);

    /**
     * @param request the request parameters of CheckDataSourceConnectivityById  CheckDataSourceConnectivityByIdRequest
     * @return CheckDataSourceConnectivityByIdResponse
     */
    CompletableFuture<CheckDataSourceConnectivityByIdResponse> checkDataSourceConnectivityById(CheckDataSourceConnectivityByIdRequest request);

    /**
     * <b>description</b> :
     * <p>Asynchronously initiates a data source connectivity check on a specified schedule resource group and immediately returns the check task ID in the Data field. You can poll the task result by calling GetCheckConnectivityJobByJobId. Difference from CheckDataSourceConnectivity: The check task of this operation is executed on the schedule resource group specified by the customer, which is applicable to scenarios where the network between the Dataphin server and the target data source is disconnected.</p>
     * 
     * @param request the request parameters of CheckDataSourceConnectivityOnResourceGroup  CheckDataSourceConnectivityOnResourceGroupRequest
     * @return CheckDataSourceConnectivityOnResourceGroupResponse
     */
    CompletableFuture<CheckDataSourceConnectivityOnResourceGroupResponse> checkDataSourceConnectivityOnResourceGroup(CheckDataSourceConnectivityOnResourceGroupRequest request);

    /**
     * @param request the request parameters of CheckProjectHasDependency  CheckProjectHasDependencyRequest
     * @return CheckProjectHasDependencyResponse
     */
    CompletableFuture<CheckProjectHasDependencyResponse> checkProjectHasDependency(CheckProjectHasDependencyRequest request);

    /**
     * @param request the request parameters of CheckResourcePermission  CheckResourcePermissionRequest
     * @return CheckResourcePermissionResponse
     */
    CompletableFuture<CheckResourcePermissionResponse> checkResourcePermission(CheckResourcePermissionRequest request);

    /**
     * @param request the request parameters of CreateAdHocFile  CreateAdHocFileRequest
     * @return CreateAdHocFileResponse
     */
    CompletableFuture<CreateAdHocFileResponse> createAdHocFile(CreateAdHocFileRequest request);

    /**
     * @param request the request parameters of CreateBasicProject  CreateBasicProjectRequest
     * @return CreateBasicProjectResponse
     */
    CompletableFuture<CreateBasicProjectResponse> createBasicProject(CreateBasicProjectRequest request);

    /**
     * @param request the request parameters of CreateBatchTask  CreateBatchTaskRequest
     * @return CreateBatchTaskResponse
     */
    CompletableFuture<CreateBatchTaskResponse> createBatchTask(CreateBatchTaskRequest request);

    /**
     * @param request the request parameters of CreateBatchTemplate  CreateBatchTemplateRequest
     * @return CreateBatchTemplateResponse
     */
    CompletableFuture<CreateBatchTemplateResponse> createBatchTemplate(CreateBatchTemplateRequest request);

    /**
     * @param request the request parameters of CreateBizEntity  CreateBizEntityRequest
     * @return CreateBizEntityResponse
     */
    CompletableFuture<CreateBizEntityResponse> createBizEntity(CreateBizEntityRequest request);

    /**
     * @param request the request parameters of CreateBizMetric  CreateBizMetricRequest
     * @return CreateBizMetricResponse
     */
    CompletableFuture<CreateBizMetricResponse> createBizMetric(CreateBizMetricRequest request);

    /**
     * @param request the request parameters of CreateBizUnit  CreateBizUnitRequest
     * @return CreateBizUnitResponse
     */
    CompletableFuture<CreateBizUnitResponse> createBizUnit(CreateBizUnitRequest request);

    /**
     * @param request the request parameters of CreateComputeCluster  CreateComputeClusterRequest
     * @return CreateComputeClusterResponse
     */
    CompletableFuture<CreateComputeClusterResponse> createComputeCluster(CreateComputeClusterRequest request);

    /**
     * @param request the request parameters of CreateComputeSource  CreateComputeSourceRequest
     * @return CreateComputeSourceResponse
     */
    CompletableFuture<CreateComputeSourceResponse> createComputeSource(CreateComputeSourceRequest request);

    /**
     * @param request the request parameters of CreateDataDomain  CreateDataDomainRequest
     * @return CreateDataDomainResponse
     */
    CompletableFuture<CreateDataDomainResponse> createDataDomain(CreateDataDomainRequest request);

    /**
     * @param request the request parameters of CreateDataServiceApi  CreateDataServiceApiRequest
     * @return CreateDataServiceApiResponse
     */
    CompletableFuture<CreateDataServiceApiResponse> createDataServiceApi(CreateDataServiceApiRequest request);

    /**
     * @param request the request parameters of CreateDataServiceApp  CreateDataServiceAppRequest
     * @return CreateDataServiceAppResponse
     */
    CompletableFuture<CreateDataServiceAppResponse> createDataServiceApp(CreateDataServiceAppRequest request);

    /**
     * @param request the request parameters of CreateDataServiceAppGroup  CreateDataServiceAppGroupRequest
     * @return CreateDataServiceAppGroupResponse
     */
    CompletableFuture<CreateDataServiceAppGroupResponse> createDataServiceAppGroup(CreateDataServiceAppGroupRequest request);

    /**
     * @param request the request parameters of CreateDataSource  CreateDataSourceRequest
     * @return CreateDataSourceResponse
     */
    CompletableFuture<CreateDataSourceResponse> createDataSource(CreateDataSourceRequest request);

    /**
     * <b>description</b> :
     * <h2>Request description</h2>
     * <ul>
     * <li>This API operation creates a dataset in a specified project.</li>
     * <li><code>ProjectId</code> is a required parameter that specifies the ID of the project in which to create the dataset.</li>
     * <li><code>CreateCommand</code> is a complex object that contains various configuration information required to create the dataset.</li>
     * <li><code>Name</code>, <code>Type</code>, <code>ContentType</code>, and <code>Scenario</code> are required fields that specify the dataset name, type, content type, and Scenarios, respectively.</li>
     * <li>You can configure <code>FileStorageConfig</code> and <code>MetadataStorageConfig</code> in <code>VersionConfig</code> based on your actual requirements.</li>
     * <li>If real-time metadata table configuration is required, provide the <code>RealtimeMetaTableConfig</code> information.</li>
     * <li>Make sure that all required fields are correctly filled in. Otherwise, the request is failed.</li>
     * </ul>
     * 
     * @param request the request parameters of CreateDataset  CreateDatasetRequest
     * @return CreateDatasetResponse
     */
    CompletableFuture<CreateDatasetResponse> createDataset(CreateDatasetRequest request);

    /**
     * @param request the request parameters of CreateDevProdProject  CreateDevProdProjectRequest
     * @return CreateDevProdProjectResponse
     */
    CompletableFuture<CreateDevProdProjectResponse> createDevProdProject(CreateDevProdProjectRequest request);

    /**
     * @param request the request parameters of CreateDirectory  CreateDirectoryRequest
     * @return CreateDirectoryResponse
     */
    CompletableFuture<CreateDirectoryResponse> createDirectory(CreateDirectoryRequest request);

    /**
     * @param request the request parameters of CreateKgEntity  CreateKgEntityRequest
     * @return CreateKgEntityResponse
     */
    CompletableFuture<CreateKgEntityResponse> createKgEntity(CreateKgEntityRequest request);

    /**
     * @param request the request parameters of CreateKgRelation  CreateKgRelationRequest
     * @return CreateKgRelationResponse
     */
    CompletableFuture<CreateKgRelationResponse> createKgRelation(CreateKgRelationRequest request);

    /**
     * @param request the request parameters of CreateNodeSupplement  CreateNodeSupplementRequest
     * @return CreateNodeSupplementResponse
     */
    CompletableFuture<CreateNodeSupplementResponse> createNodeSupplement(CreateNodeSupplementRequest request);

    /**
     * @param request the request parameters of CreatePipeline  CreatePipelineRequest
     * @return CreatePipelineResponse
     */
    CompletableFuture<CreatePipelineResponse> createPipeline(CreatePipelineRequest request);

    /**
     * @param request the request parameters of CreatePipelineByAsync  CreatePipelineByAsyncRequest
     * @return CreatePipelineByAsyncResponse
     */
    CompletableFuture<CreatePipelineByAsyncResponse> createPipelineByAsync(CreatePipelineByAsyncRequest request);

    /**
     * @param request the request parameters of CreatePipelineNode  CreatePipelineNodeRequest
     * @return CreatePipelineNodeResponse
     */
    CompletableFuture<CreatePipelineNodeResponse> createPipelineNode(CreatePipelineNodeRequest request);

    /**
     * @param request the request parameters of CreateRectifyFlow  CreateRectifyFlowRequest
     * @return CreateRectifyFlowResponse
     */
    CompletableFuture<CreateRectifyFlowResponse> createRectifyFlow(CreateRectifyFlowRequest request);

    /**
     * @param request the request parameters of CreateResource  CreateResourceRequest
     * @return CreateResourceResponse
     */
    CompletableFuture<CreateResourceResponse> createResource(CreateResourceRequest request);

    /**
     * <b>description</b> :
     * <p>Queries the details of published APIs based on the appKey.</p>
     * 
     * @param request the request parameters of CreateRowPermission  CreateRowPermissionRequest
     * @return CreateRowPermissionResponse
     */
    CompletableFuture<CreateRowPermissionResponse> createRowPermission(CreateRowPermissionRequest request);

    /**
     * @param request the request parameters of CreateScheduleMonitor  CreateScheduleMonitorRequest
     * @return CreateScheduleMonitorResponse
     */
    CompletableFuture<CreateScheduleMonitorResponse> createScheduleMonitor(CreateScheduleMonitorRequest request);

    /**
     * @param request the request parameters of CreateSecurityClassify  CreateSecurityClassifyRequest
     * @return CreateSecurityClassifyResponse
     */
    CompletableFuture<CreateSecurityClassifyResponse> createSecurityClassify(CreateSecurityClassifyRequest request);

    /**
     * @param request the request parameters of CreateSecurityClassifyCatalog  CreateSecurityClassifyCatalogRequest
     * @return CreateSecurityClassifyCatalogResponse
     */
    CompletableFuture<CreateSecurityClassifyCatalogResponse> createSecurityClassifyCatalog(CreateSecurityClassifyCatalogRequest request);

    /**
     * @param request the request parameters of CreateSecurityIdentifyResult  CreateSecurityIdentifyResultRequest
     * @return CreateSecurityIdentifyResultResponse
     */
    CompletableFuture<CreateSecurityIdentifyResultResponse> createSecurityIdentifyResult(CreateSecurityIdentifyResultRequest request);

    /**
     * @param request the request parameters of CreateSecurityLevel  CreateSecurityLevelRequest
     * @return CreateSecurityLevelResponse
     */
    CompletableFuture<CreateSecurityLevelResponse> createSecurityLevel(CreateSecurityLevelRequest request);

    /**
     * @param request the request parameters of CreateStandard  CreateStandardRequest
     * @return CreateStandardResponse
     */
    CompletableFuture<CreateStandardResponse> createStandard(CreateStandardRequest request);

    /**
     * @param request the request parameters of CreateStandardLookupTable  CreateStandardLookupTableRequest
     * @return CreateStandardLookupTableResponse
     */
    CompletableFuture<CreateStandardLookupTableResponse> createStandardLookupTable(CreateStandardLookupTableRequest request);

    /**
     * @param request the request parameters of CreateStandardMapping  CreateStandardMappingRequest
     * @return CreateStandardMappingResponse
     */
    CompletableFuture<CreateStandardMappingResponse> createStandardMapping(CreateStandardMappingRequest request);

    /**
     * @param request the request parameters of CreateStandardRelations  CreateStandardRelationsRequest
     * @return CreateStandardRelationsResponse
     */
    CompletableFuture<CreateStandardRelationsResponse> createStandardRelations(CreateStandardRelationsRequest request);

    /**
     * @param request the request parameters of CreateStandardSet  CreateStandardSetRequest
     * @return CreateStandardSetResponse
     */
    CompletableFuture<CreateStandardSetResponse> createStandardSet(CreateStandardSetRequest request);

    /**
     * @param request the request parameters of CreateStandardTemplate  CreateStandardTemplateRequest
     * @return CreateStandardTemplateResponse
     */
    CompletableFuture<CreateStandardTemplateResponse> createStandardTemplate(CreateStandardTemplateRequest request);

    /**
     * @param request the request parameters of CreateStandardWordRoot  CreateStandardWordRootRequest
     * @return CreateStandardWordRootResponse
     */
    CompletableFuture<CreateStandardWordRootResponse> createStandardWordRoot(CreateStandardWordRootRequest request);

    /**
     * @param request the request parameters of CreateStreamBatchJobMapping  CreateStreamBatchJobMappingRequest
     * @return CreateStreamBatchJobMappingResponse
     */
    CompletableFuture<CreateStreamBatchJobMappingResponse> createStreamBatchJobMapping(CreateStreamBatchJobMappingRequest request);

    /**
     * @param request the request parameters of CreateUdf  CreateUdfRequest
     * @return CreateUdfResponse
     */
    CompletableFuture<CreateUdfResponse> createUdf(CreateUdfRequest request);

    /**
     * @param request the request parameters of CreateUserGroup  CreateUserGroupRequest
     * @return CreateUserGroupResponse
     */
    CompletableFuture<CreateUserGroupResponse> createUserGroup(CreateUserGroupRequest request);

    /**
     * @param request the request parameters of CreateWorkFlowByJson  CreateWorkFlowByJsonRequest
     * @return CreateWorkFlowByJsonResponse
     */
    CompletableFuture<CreateWorkFlowByJsonResponse> createWorkFlowByJson(CreateWorkFlowByJsonRequest request);

    /**
     * @param request the request parameters of DeleteAdHocFile  DeleteAdHocFileRequest
     * @return DeleteAdHocFileResponse
     */
    CompletableFuture<DeleteAdHocFileResponse> deleteAdHocFile(DeleteAdHocFileRequest request);

    /**
     * @param request the request parameters of DeleteBatchTask  DeleteBatchTaskRequest
     * @return DeleteBatchTaskResponse
     */
    CompletableFuture<DeleteBatchTaskResponse> deleteBatchTask(DeleteBatchTaskRequest request);

    /**
     * @param request the request parameters of DeleteBizEntity  DeleteBizEntityRequest
     * @return DeleteBizEntityResponse
     */
    CompletableFuture<DeleteBizEntityResponse> deleteBizEntity(DeleteBizEntityRequest request);

    /**
     * @param request the request parameters of DeleteBizMetric  DeleteBizMetricRequest
     * @return DeleteBizMetricResponse
     */
    CompletableFuture<DeleteBizMetricResponse> deleteBizMetric(DeleteBizMetricRequest request);

    /**
     * @param request the request parameters of DeleteBizUnit  DeleteBizUnitRequest
     * @return DeleteBizUnitResponse
     */
    CompletableFuture<DeleteBizUnitResponse> deleteBizUnit(DeleteBizUnitRequest request);

    /**
     * @param request the request parameters of DeleteComputeCluster  DeleteComputeClusterRequest
     * @return DeleteComputeClusterResponse
     */
    CompletableFuture<DeleteComputeClusterResponse> deleteComputeCluster(DeleteComputeClusterRequest request);

    /**
     * @param request the request parameters of DeleteComputeSource  DeleteComputeSourceRequest
     * @return DeleteComputeSourceResponse
     */
    CompletableFuture<DeleteComputeSourceResponse> deleteComputeSource(DeleteComputeSourceRequest request);

    /**
     * @param request the request parameters of DeleteDataDomain  DeleteDataDomainRequest
     * @return DeleteDataDomainResponse
     */
    CompletableFuture<DeleteDataDomainResponse> deleteDataDomain(DeleteDataDomainRequest request);

    /**
     * @param request the request parameters of DeleteDataServiceApp  DeleteDataServiceAppRequest
     * @return DeleteDataServiceAppResponse
     */
    CompletableFuture<DeleteDataServiceAppResponse> deleteDataServiceApp(DeleteDataServiceAppRequest request);

    /**
     * @param request the request parameters of DeleteDataServiceAppGroup  DeleteDataServiceAppGroupRequest
     * @return DeleteDataServiceAppGroupResponse
     */
    CompletableFuture<DeleteDataServiceAppGroupResponse> deleteDataServiceAppGroup(DeleteDataServiceAppGroupRequest request);

    /**
     * @param request the request parameters of DeleteDataSource  DeleteDataSourceRequest
     * @return DeleteDataSourceResponse
     */
    CompletableFuture<DeleteDataSourceResponse> deleteDataSource(DeleteDataSourceRequest request);

    /**
     * @param request the request parameters of DeleteDataset  DeleteDatasetRequest
     * @return DeleteDatasetResponse
     */
    CompletableFuture<DeleteDatasetResponse> deleteDataset(DeleteDatasetRequest request);

    /**
     * @param request the request parameters of DeleteDirectory  DeleteDirectoryRequest
     * @return DeleteDirectoryResponse
     */
    CompletableFuture<DeleteDirectoryResponse> deleteDirectory(DeleteDirectoryRequest request);

    /**
     * @param request the request parameters of DeleteKgEntity  DeleteKgEntityRequest
     * @return DeleteKgEntityResponse
     */
    CompletableFuture<DeleteKgEntityResponse> deleteKgEntity(DeleteKgEntityRequest request);

    /**
     * @param request the request parameters of DeleteKgRelation  DeleteKgRelationRequest
     * @return DeleteKgRelationResponse
     */
    CompletableFuture<DeleteKgRelationResponse> deleteKgRelation(DeleteKgRelationRequest request);

    /**
     * @param request the request parameters of DeleteProject  DeleteProjectRequest
     * @return DeleteProjectResponse
     */
    CompletableFuture<DeleteProjectResponse> deleteProject(DeleteProjectRequest request);

    /**
     * @param request the request parameters of DeleteQualityRules  DeleteQualityRulesRequest
     * @return DeleteQualityRulesResponse
     */
    CompletableFuture<DeleteQualityRulesResponse> deleteQualityRules(DeleteQualityRulesRequest request);

    /**
     * @param request the request parameters of DeleteQualitySchedules  DeleteQualitySchedulesRequest
     * @return DeleteQualitySchedulesResponse
     */
    CompletableFuture<DeleteQualitySchedulesResponse> deleteQualitySchedules(DeleteQualitySchedulesRequest request);

    /**
     * @param request the request parameters of DeleteQualityTemplates  DeleteQualityTemplatesRequest
     * @return DeleteQualityTemplatesResponse
     */
    CompletableFuture<DeleteQualityTemplatesResponse> deleteQualityTemplates(DeleteQualityTemplatesRequest request);

    /**
     * @param request the request parameters of DeleteQualityWatches  DeleteQualityWatchesRequest
     * @return DeleteQualityWatchesResponse
     */
    CompletableFuture<DeleteQualityWatchesResponse> deleteQualityWatches(DeleteQualityWatchesRequest request);

    /**
     * @param request the request parameters of DeleteRegisterLineage  DeleteRegisterLineageRequest
     * @return DeleteRegisterLineageResponse
     */
    CompletableFuture<DeleteRegisterLineageResponse> deleteRegisterLineage(DeleteRegisterLineageRequest request);

    /**
     * @param request the request parameters of DeleteResource  DeleteResourceRequest
     * @return DeleteResourceResponse
     */
    CompletableFuture<DeleteResourceResponse> deleteResource(DeleteResourceRequest request);

    /**
     * @param request the request parameters of DeleteRowPermission  DeleteRowPermissionRequest
     * @return DeleteRowPermissionResponse
     */
    CompletableFuture<DeleteRowPermissionResponse> deleteRowPermission(DeleteRowPermissionRequest request);

    /**
     * @param request the request parameters of DeleteSecurityClassify  DeleteSecurityClassifyRequest
     * @return DeleteSecurityClassifyResponse
     */
    CompletableFuture<DeleteSecurityClassifyResponse> deleteSecurityClassify(DeleteSecurityClassifyRequest request);

    /**
     * @param request the request parameters of DeleteSecurityClassifyCatalog  DeleteSecurityClassifyCatalogRequest
     * @return DeleteSecurityClassifyCatalogResponse
     */
    CompletableFuture<DeleteSecurityClassifyCatalogResponse> deleteSecurityClassifyCatalog(DeleteSecurityClassifyCatalogRequest request);

    /**
     * @param request the request parameters of DeleteSecurityIdentifyResults  DeleteSecurityIdentifyResultsRequest
     * @return DeleteSecurityIdentifyResultsResponse
     */
    CompletableFuture<DeleteSecurityIdentifyResultsResponse> deleteSecurityIdentifyResults(DeleteSecurityIdentifyResultsRequest request);

    /**
     * @param request the request parameters of DeleteSecurityLevel  DeleteSecurityLevelRequest
     * @return DeleteSecurityLevelResponse
     */
    CompletableFuture<DeleteSecurityLevelResponse> deleteSecurityLevel(DeleteSecurityLevelRequest request);

    /**
     * @param request the request parameters of DeleteStandard  DeleteStandardRequest
     * @return DeleteStandardResponse
     */
    CompletableFuture<DeleteStandardResponse> deleteStandard(DeleteStandardRequest request);

    /**
     * @param request the request parameters of DeleteStandardInValidMapping  DeleteStandardInValidMappingRequest
     * @return DeleteStandardInValidMappingResponse
     */
    CompletableFuture<DeleteStandardInValidMappingResponse> deleteStandardInValidMapping(DeleteStandardInValidMappingRequest request);

    /**
     * @param request the request parameters of DeleteStandardLookupTable  DeleteStandardLookupTableRequest
     * @return DeleteStandardLookupTableResponse
     */
    CompletableFuture<DeleteStandardLookupTableResponse> deleteStandardLookupTable(DeleteStandardLookupTableRequest request);

    /**
     * @param request the request parameters of DeleteStandardRelations  DeleteStandardRelationsRequest
     * @return DeleteStandardRelationsResponse
     */
    CompletableFuture<DeleteStandardRelationsResponse> deleteStandardRelations(DeleteStandardRelationsRequest request);

    /**
     * @param request the request parameters of DeleteStandardSet  DeleteStandardSetRequest
     * @return DeleteStandardSetResponse
     */
    CompletableFuture<DeleteStandardSetResponse> deleteStandardSet(DeleteStandardSetRequest request);

    /**
     * @param request the request parameters of DeleteStandardValidMapping  DeleteStandardValidMappingRequest
     * @return DeleteStandardValidMappingResponse
     */
    CompletableFuture<DeleteStandardValidMappingResponse> deleteStandardValidMapping(DeleteStandardValidMappingRequest request);

    /**
     * @param request the request parameters of DeleteStandardWordRoot  DeleteStandardWordRootRequest
     * @return DeleteStandardWordRootResponse
     */
    CompletableFuture<DeleteStandardWordRootResponse> deleteStandardWordRoot(DeleteStandardWordRootRequest request);

    /**
     * @param request the request parameters of DeleteUdf  DeleteUdfRequest
     * @return DeleteUdfResponse
     */
    CompletableFuture<DeleteUdfResponse> deleteUdf(DeleteUdfRequest request);

    /**
     * @param request the request parameters of DeleteUserGroup  DeleteUserGroupRequest
     * @return DeleteUserGroupResponse
     */
    CompletableFuture<DeleteUserGroupResponse> deleteUserGroup(DeleteUserGroupRequest request);

    /**
     * @param request the request parameters of ExecKgCypher  ExecKgCypherRequest
     * @return ExecKgCypherResponse
     */
    CompletableFuture<ExecKgCypherResponse> execKgCypher(ExecKgCypherRequest request);

    /**
     * @param request the request parameters of ExecKgGremlin  ExecKgGremlinRequest
     * @return ExecKgGremlinResponse
     */
    CompletableFuture<ExecKgGremlinResponse> execKgGremlin(ExecKgGremlinRequest request);

    /**
     * @param request the request parameters of ExecuteAdHocTask  ExecuteAdHocTaskRequest
     * @return ExecuteAdHocTaskResponse
     */
    CompletableFuture<ExecuteAdHocTaskResponse> executeAdHocTask(ExecuteAdHocTaskRequest request);

    /**
     * @param request the request parameters of ExecuteDDL  ExecuteDDLRequest
     * @return ExecuteDDLResponse
     */
    CompletableFuture<ExecuteDDLResponse> executeDDL(ExecuteDDLRequest request);

    /**
     * @param request the request parameters of ExecuteManualNode  ExecuteManualNodeRequest
     * @return ExecuteManualNodeResponse
     */
    CompletableFuture<ExecuteManualNodeResponse> executeManualNode(ExecuteManualNodeRequest request);

    /**
     * @param request the request parameters of ExecuteTriggerNode  ExecuteTriggerNodeRequest
     * @return ExecuteTriggerNodeResponse
     */
    CompletableFuture<ExecuteTriggerNodeResponse> executeTriggerNode(ExecuteTriggerNodeRequest request);

    /**
     * @param request the request parameters of ExportKgSchema  ExportKgSchemaRequest
     * @return ExportKgSchemaResponse
     */
    CompletableFuture<ExportKgSchemaResponse> exportKgSchema(ExportKgSchemaRequest request);

    /**
     * @param request the request parameters of FixData  FixDataRequest
     * @return FixDataResponse
     */
    CompletableFuture<FixDataResponse> fixData(FixDataRequest request);

    /**
     * @param request the request parameters of GetAccountByRowPermissionId  GetAccountByRowPermissionIdRequest
     * @return GetAccountByRowPermissionIdResponse
     */
    CompletableFuture<GetAccountByRowPermissionIdResponse> getAccountByRowPermissionId(GetAccountByRowPermissionIdRequest request);

    /**
     * @param request the request parameters of GetAdHocFile  GetAdHocFileRequest
     * @return GetAdHocFileResponse
     */
    CompletableFuture<GetAdHocFileResponse> getAdHocFile(GetAdHocFileRequest request);

    /**
     * @param request the request parameters of GetAdHocTaskLog  GetAdHocTaskLogRequest
     * @return GetAdHocTaskLogResponse
     */
    CompletableFuture<GetAdHocTaskLogResponse> getAdHocTaskLog(GetAdHocTaskLogRequest request);

    /**
     * @param request the request parameters of GetAdHocTaskResult  GetAdHocTaskResultRequest
     * @return GetAdHocTaskResultResponse
     */
    CompletableFuture<GetAdHocTaskResultResponse> getAdHocTaskResult(GetAdHocTaskResultRequest request);

    /**
     * @param request the request parameters of GetAlertEvent  GetAlertEventRequest
     * @return GetAlertEventResponse
     */
    CompletableFuture<GetAlertEventResponse> getAlertEvent(GetAlertEventRequest request);

    /**
     * @param request the request parameters of GetApprovalTaskDetail  GetApprovalTaskDetailRequest
     * @return GetApprovalTaskDetailResponse
     */
    CompletableFuture<GetApprovalTaskDetailResponse> getApprovalTaskDetail(GetApprovalTaskDetailRequest request);

    /**
     * @param request the request parameters of GetAssetAttributes  GetAssetAttributesRequest
     * @return GetAssetAttributesResponse
     */
    CompletableFuture<GetAssetAttributesResponse> getAssetAttributes(GetAssetAttributesRequest request);

    /**
     * @param request the request parameters of GetAssetMappingRelations  GetAssetMappingRelationsRequest
     * @return GetAssetMappingRelationsResponse
     */
    CompletableFuture<GetAssetMappingRelationsResponse> getAssetMappingRelations(GetAssetMappingRelationsRequest request);

    /**
     * @param request the request parameters of GetAssetTypeAttributeCodes  GetAssetTypeAttributeCodesRequest
     * @return GetAssetTypeAttributeCodesResponse
     */
    CompletableFuture<GetAssetTypeAttributeCodesResponse> getAssetTypeAttributeCodes(GetAssetTypeAttributeCodesRequest request);

    /**
     * @param request the request parameters of GetBatchTaskInfo  GetBatchTaskInfoRequest
     * @return GetBatchTaskInfoResponse
     */
    CompletableFuture<GetBatchTaskInfoResponse> getBatchTaskInfo(GetBatchTaskInfoRequest request);

    /**
     * @param request the request parameters of GetBatchTaskInfoByVersion  GetBatchTaskInfoByVersionRequest
     * @return GetBatchTaskInfoByVersionResponse
     */
    CompletableFuture<GetBatchTaskInfoByVersionResponse> getBatchTaskInfoByVersion(GetBatchTaskInfoByVersionRequest request);

    /**
     * @param request the request parameters of GetBatchTaskUdfLineages  GetBatchTaskUdfLineagesRequest
     * @return GetBatchTaskUdfLineagesResponse
     */
    CompletableFuture<GetBatchTaskUdfLineagesResponse> getBatchTaskUdfLineages(GetBatchTaskUdfLineagesRequest request);

    /**
     * @param request the request parameters of GetBatchTaskVersions  GetBatchTaskVersionsRequest
     * @return GetBatchTaskVersionsResponse
     */
    CompletableFuture<GetBatchTaskVersionsResponse> getBatchTaskVersions(GetBatchTaskVersionsRequest request);

    /**
     * @param request the request parameters of GetBatchTemplateVersions  GetBatchTemplateVersionsRequest
     * @return GetBatchTemplateVersionsResponse
     */
    CompletableFuture<GetBatchTemplateVersionsResponse> getBatchTemplateVersions(GetBatchTemplateVersionsRequest request);

    /**
     * @param request the request parameters of GetBelongAssetMapping  GetBelongAssetMappingRequest
     * @return GetBelongAssetMappingResponse
     */
    CompletableFuture<GetBelongAssetMappingResponse> getBelongAssetMapping(GetBelongAssetMappingRequest request);

    /**
     * @param request the request parameters of GetBizEntityInfo  GetBizEntityInfoRequest
     * @return GetBizEntityInfoResponse
     */
    CompletableFuture<GetBizEntityInfoResponse> getBizEntityInfo(GetBizEntityInfoRequest request);

    /**
     * @param request the request parameters of GetBizEntityInfoByVersion  GetBizEntityInfoByVersionRequest
     * @return GetBizEntityInfoByVersionResponse
     */
    CompletableFuture<GetBizEntityInfoByVersionResponse> getBizEntityInfoByVersion(GetBizEntityInfoByVersionRequest request);

    /**
     * @param request the request parameters of GetBizMetricByName  GetBizMetricByNameRequest
     * @return GetBizMetricByNameResponse
     */
    CompletableFuture<GetBizMetricByNameResponse> getBizMetricByName(GetBizMetricByNameRequest request);

    /**
     * @param request the request parameters of GetBizUnitInfo  GetBizUnitInfoRequest
     * @return GetBizUnitInfoResponse
     */
    CompletableFuture<GetBizUnitInfoResponse> getBizUnitInfo(GetBizUnitInfoRequest request);

    /**
     * @param request the request parameters of GetCatalogAssetDetails  GetCatalogAssetDetailsRequest
     * @return GetCatalogAssetDetailsResponse
     */
    CompletableFuture<GetCatalogAssetDetailsResponse> getCatalogAssetDetails(GetCatalogAssetDetailsRequest request);

    /**
     * <b>description</b> :
     * <p>Queries the latest status and fault message of a data source connectivity check node by node ID. This operation is used to poll the asynchronous task returned by CheckDataSourceConnectivityOnResourceGroup. If the node does not exist, Data is empty.</p>
     * 
     * @param request the request parameters of GetCheckConnectivityJobByJobId  GetCheckConnectivityJobByJobIdRequest
     * @return GetCheckConnectivityJobByJobIdResponse
     */
    CompletableFuture<GetCheckConnectivityJobByJobIdResponse> getCheckConnectivityJobByJobId(GetCheckConnectivityJobByJobIdRequest request);

    /**
     * <b>description</b> :
     * <p>Queries the details of tested connectivity tasks for a data source ID.</p>
     * 
     * @param request the request parameters of GetCheckConnectivityJobs  GetCheckConnectivityJobsRequest
     * @return GetCheckConnectivityJobsResponse
     */
    CompletableFuture<GetCheckConnectivityJobsResponse> getCheckConnectivityJobs(GetCheckConnectivityJobsRequest request);

    /**
     * @param request the request parameters of GetClusterQueueInfoByEnv  GetClusterQueueInfoByEnvRequest
     * @return GetClusterQueueInfoByEnvResponse
     */
    CompletableFuture<GetClusterQueueInfoByEnvResponse> getClusterQueueInfoByEnv(GetClusterQueueInfoByEnvRequest request);

    /**
     * <b>description</b> :
     * <p>Queries the details of tested connectivity tasks based on the data source ID.</p>
     * 
     * @param request the request parameters of GetComputeCluster  GetComputeClusterRequest
     * @return GetComputeClusterResponse
     */
    CompletableFuture<GetComputeClusterResponse> getComputeCluster(GetComputeClusterRequest request);

    /**
     * @param request the request parameters of GetComputeSource  GetComputeSourceRequest
     * @return GetComputeSourceResponse
     */
    CompletableFuture<GetComputeSourceResponse> getComputeSource(GetComputeSourceRequest request);

    /**
     * <b>description</b> :
     * <p>Queries the details of a governance object based on the Query Governance project ID.</p>
     * 
     * @param request the request parameters of GetDataAssetsGovernObject  GetDataAssetsGovernObjectRequest
     * @return GetDataAssetsGovernObjectResponse
     */
    CompletableFuture<GetDataAssetsGovernObjectResponse> getDataAssetsGovernObject(GetDataAssetsGovernObjectRequest request);

    /**
     * @param request the request parameters of GetDataDomainInfo  GetDataDomainInfoRequest
     * @return GetDataDomainInfoResponse
     */
    CompletableFuture<GetDataDomainInfoResponse> getDataDomainInfo(GetDataDomainInfoRequest request);

    /**
     * @param request the request parameters of GetDataServiceApiCallSummary  GetDataServiceApiCallSummaryRequest
     * @return GetDataServiceApiCallSummaryResponse
     */
    CompletableFuture<GetDataServiceApiCallSummaryResponse> getDataServiceApiCallSummary(GetDataServiceApiCallSummaryRequest request);

    /**
     * @param request the request parameters of GetDataServiceApiCallTrend  GetDataServiceApiCallTrendRequest
     * @return GetDataServiceApiCallTrendResponse
     */
    CompletableFuture<GetDataServiceApiCallTrendResponse> getDataServiceApiCallTrend(GetDataServiceApiCallTrendRequest request);

    /**
     * @param request the request parameters of GetDataServiceApiDocument  GetDataServiceApiDocumentRequest
     * @return GetDataServiceApiDocumentResponse
     */
    CompletableFuture<GetDataServiceApiDocumentResponse> getDataServiceApiDocument(GetDataServiceApiDocumentRequest request);

    /**
     * @param request the request parameters of GetDataServiceApiErrorImpact  GetDataServiceApiErrorImpactRequest
     * @return GetDataServiceApiErrorImpactResponse
     */
    CompletableFuture<GetDataServiceApiErrorImpactResponse> getDataServiceApiErrorImpact(GetDataServiceApiErrorImpactRequest request);

    /**
     * @param request the request parameters of GetDataServiceApiGroups  GetDataServiceApiGroupsRequest
     * @return GetDataServiceApiGroupsResponse
     */
    CompletableFuture<GetDataServiceApiGroupsResponse> getDataServiceApiGroups(GetDataServiceApiGroupsRequest request);

    /**
     * @param request the request parameters of GetDataServiceApp  GetDataServiceAppRequest
     * @return GetDataServiceAppResponse
     */
    CompletableFuture<GetDataServiceAppResponse> getDataServiceApp(GetDataServiceAppRequest request);

    /**
     * @param request the request parameters of GetDataServiceAppAuthorizedUsers  GetDataServiceAppAuthorizedUsersRequest
     * @return GetDataServiceAppAuthorizedUsersResponse
     */
    CompletableFuture<GetDataServiceAppAuthorizedUsersResponse> getDataServiceAppAuthorizedUsers(GetDataServiceAppAuthorizedUsersRequest request);

    /**
     * @param request the request parameters of GetDataServiceAppGroups  GetDataServiceAppGroupsRequest
     * @return GetDataServiceAppGroupsResponse
     */
    CompletableFuture<GetDataServiceAppGroupsResponse> getDataServiceAppGroups(GetDataServiceAppGroupsRequest request);

    /**
     * @param request the request parameters of GetDataServiceAppMembers  GetDataServiceAppMembersRequest
     * @return GetDataServiceAppMembersResponse
     */
    CompletableFuture<GetDataServiceAppMembersResponse> getDataServiceAppMembers(GetDataServiceAppMembersRequest request);

    /**
     * @param request the request parameters of GetDataServiceAppsByGroupId  GetDataServiceAppsByGroupIdRequest
     * @return GetDataServiceAppsByGroupIdResponse
     */
    CompletableFuture<GetDataServiceAppsByGroupIdResponse> getDataServiceAppsByGroupId(GetDataServiceAppsByGroupIdRequest request);

    /**
     * @param request the request parameters of GetDataServiceAuthorizedAppsByGroupId  GetDataServiceAuthorizedAppsByGroupIdRequest
     * @return GetDataServiceAuthorizedAppsByGroupIdResponse
     */
    CompletableFuture<GetDataServiceAuthorizedAppsByGroupIdResponse> getDataServiceAuthorizedAppsByGroupId(GetDataServiceAuthorizedAppsByGroupIdRequest request);

    /**
     * @param request the request parameters of GetDataServiceAuthorizedProjects  GetDataServiceAuthorizedProjectsRequest
     * @return GetDataServiceAuthorizedProjectsResponse
     */
    CompletableFuture<GetDataServiceAuthorizedProjectsResponse> getDataServiceAuthorizedProjects(GetDataServiceAuthorizedProjectsRequest request);

    /**
     * @param request the request parameters of GetDataServiceMyProjects  GetDataServiceMyProjectsRequest
     * @return GetDataServiceMyProjectsResponse
     */
    CompletableFuture<GetDataServiceMyProjectsResponse> getDataServiceMyProjects(GetDataServiceMyProjectsRequest request);

    /**
     * @param request the request parameters of GetDataServiceProjectAddableUsers  GetDataServiceProjectAddableUsersRequest
     * @return GetDataServiceProjectAddableUsersResponse
     */
    CompletableFuture<GetDataServiceProjectAddableUsersResponse> getDataServiceProjectAddableUsers(GetDataServiceProjectAddableUsersRequest request);

    /**
     * @param request the request parameters of GetDataSourceDependencies  GetDataSourceDependenciesRequest
     * @return GetDataSourceDependenciesResponse
     */
    CompletableFuture<GetDataSourceDependenciesResponse> getDataSourceDependencies(GetDataSourceDependenciesRequest request);

    /**
     * <b>description</b> :
     * <p>Queries the details of tested connectivity tasks based on the data source ID.</p>
     * 
     * @param request the request parameters of GetDataset  GetDatasetRequest
     * @return GetDatasetResponse
     */
    CompletableFuture<GetDatasetResponse> getDataset(GetDatasetRequest request);

    /**
     * @param request the request parameters of GetDevObjectDependency  GetDevObjectDependencyRequest
     * @return GetDevObjectDependencyResponse
     */
    CompletableFuture<GetDevObjectDependencyResponse> getDevObjectDependency(GetDevObjectDependencyRequest request);

    /**
     * @param request the request parameters of GetDirectoryTree  GetDirectoryTreeRequest
     * @return GetDirectoryTreeResponse
     */
    CompletableFuture<GetDirectoryTreeResponse> getDirectoryTree(GetDirectoryTreeRequest request);

    /**
     * @param request the request parameters of GetFileStorageCredential  GetFileStorageCredentialRequest
     * @return GetFileStorageCredentialResponse
     */
    CompletableFuture<GetFileStorageCredentialResponse> getFileStorageCredential(GetFileStorageCredentialRequest request);

    /**
     * <b>description</b> :
     * <p>Queries the statistical granularity of an aggregate logical table. Recursive objects are referenced by ID. Logical tree node IDs are valid only within the currently returned tree.</p>
     * 
     * @param request the request parameters of GetGranularityBySummaryId  GetGranularityBySummaryIdRequest
     * @return GetGranularityBySummaryIdResponse
     */
    CompletableFuture<GetGranularityBySummaryIdResponse> getGranularityBySummaryId(GetGranularityBySummaryIdRequest request);

    /**
     * @param request the request parameters of GetInstanceDownStream  GetInstanceDownStreamRequest
     * @return GetInstanceDownStreamResponse
     */
    CompletableFuture<GetInstanceDownStreamResponse> getInstanceDownStream(GetInstanceDownStreamRequest request);

    /**
     * @param request the request parameters of GetInstanceUpDownStream  GetInstanceUpDownStreamRequest
     * @return GetInstanceUpDownStreamResponse
     */
    CompletableFuture<GetInstanceUpDownStreamResponse> getInstanceUpDownStream(GetInstanceUpDownStreamRequest request);

    /**
     * @param request the request parameters of GetKgAuthorizedWorkspaces  GetKgAuthorizedWorkspacesRequest
     * @return GetKgAuthorizedWorkspacesResponse
     */
    CompletableFuture<GetKgAuthorizedWorkspacesResponse> getKgAuthorizedWorkspaces(GetKgAuthorizedWorkspacesRequest request);

    /**
     * @param request the request parameters of GetKgEntity  GetKgEntityRequest
     * @return GetKgEntityResponse
     */
    CompletableFuture<GetKgEntityResponse> getKgEntity(GetKgEntityRequest request);

    /**
     * @param request the request parameters of GetKgNeighbor  GetKgNeighborRequest
     * @return GetKgNeighborResponse
     */
    CompletableFuture<GetKgNeighborResponse> getKgNeighbor(GetKgNeighborRequest request);

    /**
     * @param request the request parameters of GetKgRelation  GetKgRelationRequest
     * @return GetKgRelationResponse
     */
    CompletableFuture<GetKgRelationResponse> getKgRelation(GetKgRelationRequest request);

    /**
     * @param request the request parameters of GetKgSchemaPublishResult  GetKgSchemaPublishResultRequest
     * @return GetKgSchemaPublishResultResponse
     */
    CompletableFuture<GetKgSchemaPublishResultResponse> getKgSchemaPublishResult(GetKgSchemaPublishResultRequest request);

    /**
     * @param request the request parameters of GetLatestSubmitDetail  GetLatestSubmitDetailRequest
     * @return GetLatestSubmitDetailResponse
     */
    CompletableFuture<GetLatestSubmitDetailResponse> getLatestSubmitDetail(GetLatestSubmitDetailRequest request);

    /**
     * @param request the request parameters of GetLlmModelProviderByName  GetLlmModelProviderByNameRequest
     * @return GetLlmModelProviderByNameResponse
     */
    CompletableFuture<GetLlmModelProviderByNameResponse> getLlmModelProviderByName(GetLlmModelProviderByNameRequest request);

    /**
     * @param request the request parameters of GetLlmModelProviders  GetLlmModelProvidersRequest
     * @return GetLlmModelProvidersResponse
     */
    CompletableFuture<GetLlmModelProvidersResponse> getLlmModelProviders(GetLlmModelProvidersRequest request);

    /**
     * @param request the request parameters of GetMyRoles  GetMyRolesRequest
     * @return GetMyRolesResponse
     */
    CompletableFuture<GetMyRolesResponse> getMyRoles(GetMyRolesRequest request);

    /**
     * @param request the request parameters of GetMyTenants  GetMyTenantsRequest
     * @return GetMyTenantsResponse
     */
    CompletableFuture<GetMyTenantsResponse> getMyTenants(GetMyTenantsRequest request);

    /**
     * @param request the request parameters of GetNodeUpDownStream  GetNodeUpDownStreamRequest
     * @return GetNodeUpDownStreamResponse
     */
    CompletableFuture<GetNodeUpDownStreamResponse> getNodeUpDownStream(GetNodeUpDownStreamRequest request);

    /**
     * @param request the request parameters of GetOperationRecordById  GetOperationRecordByIdRequest
     * @return GetOperationRecordByIdResponse
     */
    CompletableFuture<GetOperationRecordByIdResponse> getOperationRecordById(GetOperationRecordByIdRequest request);

    /**
     * @param request the request parameters of GetOperationRecordDetail  GetOperationRecordDetailRequest
     * @return GetOperationRecordDetailResponse
     */
    CompletableFuture<GetOperationRecordDetailResponse> getOperationRecordDetail(GetOperationRecordDetailRequest request);

    /**
     * @param request the request parameters of GetOperationRecordRunCode  GetOperationRecordRunCodeRequest
     * @return GetOperationRecordRunCodeResponse
     */
    CompletableFuture<GetOperationRecordRunCodeResponse> getOperationRecordRunCode(GetOperationRecordRunCodeRequest request);

    /**
     * @param request the request parameters of GetOperationSubmitStatus  GetOperationSubmitStatusRequest
     * @return GetOperationSubmitStatusResponse
     */
    CompletableFuture<GetOperationSubmitStatusResponse> getOperationSubmitStatus(GetOperationSubmitStatusRequest request);

    /**
     * @param request the request parameters of GetPhysicalInstance  GetPhysicalInstanceRequest
     * @return GetPhysicalInstanceResponse
     */
    CompletableFuture<GetPhysicalInstanceResponse> getPhysicalInstance(GetPhysicalInstanceRequest request);

    /**
     * @param request the request parameters of GetPhysicalInstanceLog  GetPhysicalInstanceLogRequest
     * @return GetPhysicalInstanceLogResponse
     */
    CompletableFuture<GetPhysicalInstanceLogResponse> getPhysicalInstanceLog(GetPhysicalInstanceLogRequest request);

    /**
     * @param request the request parameters of GetPhysicalNode  GetPhysicalNodeRequest
     * @return GetPhysicalNodeResponse
     */
    CompletableFuture<GetPhysicalNodeResponse> getPhysicalNode(GetPhysicalNodeRequest request);

    /**
     * @param request the request parameters of GetPhysicalNodeByOutputName  GetPhysicalNodeByOutputNameRequest
     * @return GetPhysicalNodeByOutputNameResponse
     */
    CompletableFuture<GetPhysicalNodeByOutputNameResponse> getPhysicalNodeByOutputName(GetPhysicalNodeByOutputNameRequest request);

    /**
     * @param request the request parameters of GetPhysicalNodeContent  GetPhysicalNodeContentRequest
     * @return GetPhysicalNodeContentResponse
     */
    CompletableFuture<GetPhysicalNodeContentResponse> getPhysicalNodeContent(GetPhysicalNodeContentRequest request);

    /**
     * @param request the request parameters of GetPhysicalNodeOperationLog  GetPhysicalNodeOperationLogRequest
     * @return GetPhysicalNodeOperationLogResponse
     */
    CompletableFuture<GetPhysicalNodeOperationLogResponse> getPhysicalNodeOperationLog(GetPhysicalNodeOperationLogRequest request);

    /**
     * @param request the request parameters of GetPipelineAsyncResult  GetPipelineAsyncResultRequest
     * @return GetPipelineAsyncResultResponse
     */
    CompletableFuture<GetPipelineAsyncResultResponse> getPipelineAsyncResult(GetPipelineAsyncResultRequest request);

    /**
     * @param request the request parameters of GetPipelineById  GetPipelineByIdRequest
     * @return GetPipelineByIdResponse
     */
    CompletableFuture<GetPipelineByIdResponse> getPipelineById(GetPipelineByIdRequest request);

    /**
     * @param request the request parameters of GetProject  GetProjectRequest
     * @return GetProjectResponse
     */
    CompletableFuture<GetProjectResponse> getProject(GetProjectRequest request);

    /**
     * @param request the request parameters of GetProjectByName  GetProjectByNameRequest
     * @return GetProjectByNameResponse
     */
    CompletableFuture<GetProjectByNameResponse> getProjectByName(GetProjectByNameRequest request);

    /**
     * @param request the request parameters of GetProjectProduceUser  GetProjectProduceUserRequest
     * @return GetProjectProduceUserResponse
     */
    CompletableFuture<GetProjectProduceUserResponse> getProjectProduceUser(GetProjectProduceUserRequest request);

    /**
     * @param request the request parameters of GetProjectWhiteLists  GetProjectWhiteListsRequest
     * @return GetProjectWhiteListsResponse
     */
    CompletableFuture<GetProjectWhiteListsResponse> getProjectWhiteLists(GetProjectWhiteListsRequest request);

    /**
     * @param request the request parameters of GetQualityAlertOfAllRuleScopeByWatchId  GetQualityAlertOfAllRuleScopeByWatchIdRequest
     * @return GetQualityAlertOfAllRuleScopeByWatchIdResponse
     */
    CompletableFuture<GetQualityAlertOfAllRuleScopeByWatchIdResponse> getQualityAlertOfAllRuleScopeByWatchId(GetQualityAlertOfAllRuleScopeByWatchIdRequest request);

    /**
     * @param request the request parameters of GetQualityArchiveTableProgress  GetQualityArchiveTableProgressRequest
     * @return GetQualityArchiveTableProgressResponse
     */
    CompletableFuture<GetQualityArchiveTableProgressResponse> getQualityArchiveTableProgress(GetQualityArchiveTableProgressRequest request);

    /**
     * @param request the request parameters of GetQualityRule  GetQualityRuleRequest
     * @return GetQualityRuleResponse
     */
    CompletableFuture<GetQualityRuleResponse> getQualityRule(GetQualityRuleRequest request);

    /**
     * @param request the request parameters of GetQualityRuleTask  GetQualityRuleTaskRequest
     * @return GetQualityRuleTaskResponse
     */
    CompletableFuture<GetQualityRuleTaskResponse> getQualityRuleTask(GetQualityRuleTaskRequest request);

    /**
     * @param request the request parameters of GetQualityRuleTaskLog  GetQualityRuleTaskLogRequest
     * @return GetQualityRuleTaskLogResponse
     */
    CompletableFuture<GetQualityRuleTaskLogResponse> getQualityRuleTaskLog(GetQualityRuleTaskLogRequest request);

    /**
     * @param request the request parameters of GetQualitySchedule  GetQualityScheduleRequest
     * @return GetQualityScheduleResponse
     */
    CompletableFuture<GetQualityScheduleResponse> getQualitySchedule(GetQualityScheduleRequest request);

    /**
     * @param request the request parameters of GetQualitySchedulesByWatchId  GetQualitySchedulesByWatchIdRequest
     * @return GetQualitySchedulesByWatchIdResponse
     */
    CompletableFuture<GetQualitySchedulesByWatchIdResponse> getQualitySchedulesByWatchId(GetQualitySchedulesByWatchIdRequest request);

    /**
     * @param request the request parameters of GetQualityTemplate  GetQualityTemplateRequest
     * @return GetQualityTemplateResponse
     */
    CompletableFuture<GetQualityTemplateResponse> getQualityTemplate(GetQualityTemplateRequest request);

    /**
     * @param request the request parameters of GetQualityWatch  GetQualityWatchRequest
     * @return GetQualityWatchResponse
     */
    CompletableFuture<GetQualityWatchResponse> getQualityWatch(GetQualityWatchRequest request);

    /**
     * @param request the request parameters of GetQualityWatchByObjectId  GetQualityWatchByObjectIdRequest
     * @return GetQualityWatchByObjectIdResponse
     */
    CompletableFuture<GetQualityWatchByObjectIdResponse> getQualityWatchByObjectId(GetQualityWatchByObjectIdRequest request);

    /**
     * @param request the request parameters of GetQualityWatchTask  GetQualityWatchTaskRequest
     * @return GetQualityWatchTaskResponse
     */
    CompletableFuture<GetQualityWatchTaskResponse> getQualityWatchTask(GetQualityWatchTaskRequest request);

    /**
     * @param request the request parameters of GetQualityWatchTaskLog  GetQualityWatchTaskLogRequest
     * @return GetQualityWatchTaskLogResponse
     */
    CompletableFuture<GetQualityWatchTaskLogResponse> getQualityWatchTaskLog(GetQualityWatchTaskLogRequest request);

    /**
     * @param request the request parameters of GetQueueEngineVersionByEnv  GetQueueEngineVersionByEnvRequest
     * @return GetQueueEngineVersionByEnvResponse
     */
    CompletableFuture<GetQueueEngineVersionByEnvResponse> getQueueEngineVersionByEnv(GetQueueEngineVersionByEnvRequest request);

    /**
     * @param request the request parameters of GetRectifyFlow  GetRectifyFlowRequest
     * @return GetRectifyFlowResponse
     */
    CompletableFuture<GetRectifyFlowResponse> getRectifyFlow(GetRectifyFlowRequest request);

    /**
     * @param request the request parameters of GetResource  GetResourceRequest
     * @return GetResourceResponse
     */
    CompletableFuture<GetResourceResponse> getResource(GetResourceRequest request);

    /**
     * @param request the request parameters of GetResourceByVersion  GetResourceByVersionRequest
     * @return GetResourceByVersionResponse
     */
    CompletableFuture<GetResourceByVersionResponse> getResourceByVersion(GetResourceByVersionRequest request);

    /**
     * @param request the request parameters of GetRowPermissionByTableGuids  GetRowPermissionByTableGuidsRequest
     * @return GetRowPermissionByTableGuidsResponse
     */
    CompletableFuture<GetRowPermissionByTableGuidsResponse> getRowPermissionByTableGuids(GetRowPermissionByTableGuidsRequest request);

    /**
     * @param request the request parameters of GetSecurityClassify  GetSecurityClassifyRequest
     * @return GetSecurityClassifyResponse
     */
    CompletableFuture<GetSecurityClassifyResponse> getSecurityClassify(GetSecurityClassifyRequest request);

    /**
     * @param request the request parameters of GetSecurityIdentifyResult  GetSecurityIdentifyResultRequest
     * @return GetSecurityIdentifyResultResponse
     */
    CompletableFuture<GetSecurityIdentifyResultResponse> getSecurityIdentifyResult(GetSecurityIdentifyResultRequest request);

    /**
     * @param request the request parameters of GetSecurityLevel  GetSecurityLevelRequest
     * @return GetSecurityLevelResponse
     */
    CompletableFuture<GetSecurityLevelResponse> getSecurityLevel(GetSecurityLevelRequest request);

    /**
     * @param request the request parameters of GetSecuritySecretKey  GetSecuritySecretKeyRequest
     * @return GetSecuritySecretKeyResponse
     */
    CompletableFuture<GetSecuritySecretKeyResponse> getSecuritySecretKey(GetSecuritySecretKeyRequest request);

    /**
     * <b>description</b> :
     * <p>Queries the details of published APIs based on the appKey.</p>
     * 
     * @param request the request parameters of GetServerVersion  GetServerVersionRequest
     * @return GetServerVersionResponse
     */
    CompletableFuture<GetServerVersionResponse> getServerVersion(GetServerVersionRequest request);

    /**
     * @param request the request parameters of GetSourceTableMeta  GetSourceTableMetaRequest
     * @return GetSourceTableMetaResponse
     */
    CompletableFuture<GetSourceTableMetaResponse> getSourceTableMeta(GetSourceTableMetaRequest request);

    /**
     * @param request the request parameters of GetSparkLocalClientInfo  GetSparkLocalClientInfoRequest
     * @return GetSparkLocalClientInfoResponse
     */
    CompletableFuture<GetSparkLocalClientInfoResponse> getSparkLocalClientInfo(GetSparkLocalClientInfoRequest request);

    /**
     * @param request the request parameters of GetStandard  GetStandardRequest
     * @return GetStandardResponse
     */
    CompletableFuture<GetStandardResponse> getStandard(GetStandardRequest request);

    /**
     * @param request the request parameters of GetStandardLookupTable  GetStandardLookupTableRequest
     * @return GetStandardLookupTableResponse
     */
    CompletableFuture<GetStandardLookupTableResponse> getStandardLookupTable(GetStandardLookupTableRequest request);

    /**
     * @param request the request parameters of GetStandardSet  GetStandardSetRequest
     * @return GetStandardSetResponse
     */
    CompletableFuture<GetStandardSetResponse> getStandardSet(GetStandardSetRequest request);

    /**
     * @param request the request parameters of GetStandardStatistics  GetStandardStatisticsRequest
     * @return GetStandardStatisticsResponse
     */
    CompletableFuture<GetStandardStatisticsResponse> getStandardStatistics(GetStandardStatisticsRequest request);

    /**
     * @param request the request parameters of GetStandardTemplate  GetStandardTemplateRequest
     * @return GetStandardTemplateResponse
     */
    CompletableFuture<GetStandardTemplateResponse> getStandardTemplate(GetStandardTemplateRequest request);

    /**
     * @param request the request parameters of GetStandardWordRoot  GetStandardWordRootRequest
     * @return GetStandardWordRootResponse
     */
    CompletableFuture<GetStandardWordRootResponse> getStandardWordRoot(GetStandardWordRootRequest request);

    /**
     * @param request the request parameters of GetStreamJobs  GetStreamJobsRequest
     * @return GetStreamJobsResponse
     */
    CompletableFuture<GetStreamJobsResponse> getStreamJobs(GetStreamJobsRequest request);

    /**
     * <b>description</b> :
     * <p>Retrieves the full text of JobManager or TaskManager logs in the production environment.</p>
     * 
     * @param request the request parameters of GetStreamLogContent  GetStreamLogContentRequest
     * @return GetStreamLogContentResponse
     */
    CompletableFuture<GetStreamLogContentResponse> getStreamLogContent(GetStreamLogContentRequest request);

    /**
     * <b>description</b> :
     * <p>Retrieves a single start or stop operation record and the log content by querying the production environment.</p>
     * 
     * @param request the request parameters of GetStreamOpsRecord  GetStreamOpsRecordRequest
     * @return GetStreamOpsRecordResponse
     */
    CompletableFuture<GetStreamOpsRecordResponse> getStreamOpsRecord(GetStreamOpsRecordRequest request);

    /**
     * <b>description</b> :
     * <p>Queries the basic information and running status of a real-time task. The DEV and PROD environments are supported.</p>
     * 
     * @param request the request parameters of GetStreamTask  GetStreamTaskRequest
     * @return GetStreamTaskResponse
     */
    CompletableFuture<GetStreamTaskResponse> getStreamTask(GetStreamTaskRequest request);

    /**
     * @param request the request parameters of GetSupplementDagrun  GetSupplementDagrunRequest
     * @return GetSupplementDagrunResponse
     */
    CompletableFuture<GetSupplementDagrunResponse> getSupplementDagrun(GetSupplementDagrunRequest request);

    /**
     * @param request the request parameters of GetSupplementDagrunInstance  GetSupplementDagrunInstanceRequest
     * @return GetSupplementDagrunInstanceResponse
     */
    CompletableFuture<GetSupplementDagrunInstanceResponse> getSupplementDagrunInstance(GetSupplementDagrunInstanceRequest request);

    /**
     * @param request the request parameters of GetTable  GetTableRequest
     * @return GetTableResponse
     */
    CompletableFuture<GetTableResponse> getTable(GetTableRequest request);

    /**
     * @param request the request parameters of GetTableColumnLineageByTaskId  GetTableColumnLineageByTaskIdRequest
     * @return GetTableColumnLineageByTaskIdResponse
     */
    CompletableFuture<GetTableColumnLineageByTaskIdResponse> getTableColumnLineageByTaskId(GetTableColumnLineageByTaskIdRequest request);

    /**
     * @param request the request parameters of GetTableColumnLineages  GetTableColumnLineagesRequest
     * @return GetTableColumnLineagesResponse
     */
    CompletableFuture<GetTableColumnLineagesResponse> getTableColumnLineages(GetTableColumnLineagesRequest request);

    /**
     * @param request the request parameters of GetTableColumns  GetTableColumnsRequest
     * @return GetTableColumnsResponse
     */
    CompletableFuture<GetTableColumnsResponse> getTableColumns(GetTableColumnsRequest request);

    /**
     * @param request the request parameters of GetTableLineageByTaskId  GetTableLineageByTaskIdRequest
     * @return GetTableLineageByTaskIdResponse
     */
    CompletableFuture<GetTableLineageByTaskIdResponse> getTableLineageByTaskId(GetTableLineageByTaskIdRequest request);

    /**
     * @param request the request parameters of GetTableLineages  GetTableLineagesRequest
     * @return GetTableLineagesResponse
     */
    CompletableFuture<GetTableLineagesResponse> getTableLineages(GetTableLineagesRequest request);

    /**
     * @param request the request parameters of GetTransferInfo  GetTransferInfoRequest
     * @return GetTransferInfoResponse
     */
    CompletableFuture<GetTransferInfoResponse> getTransferInfo(GetTransferInfoRequest request);

    /**
     * @param request the request parameters of GetUdf  GetUdfRequest
     * @return GetUdfResponse
     */
    CompletableFuture<GetUdfResponse> getUdf(GetUdfRequest request);

    /**
     * @param request the request parameters of GetUdfByVersion  GetUdfByVersionRequest
     * @return GetUdfByVersionResponse
     */
    CompletableFuture<GetUdfByVersionResponse> getUdfByVersion(GetUdfByVersionRequest request);

    /**
     * @param request the request parameters of GetUserByAccessKey  GetUserByAccessKeyRequest
     * @return GetUserByAccessKeyResponse
     */
    CompletableFuture<GetUserByAccessKeyResponse> getUserByAccessKey(GetUserByAccessKeyRequest request);

    /**
     * @param request the request parameters of GetUserBySourceId  GetUserBySourceIdRequest
     * @return GetUserBySourceIdResponse
     */
    CompletableFuture<GetUserBySourceIdResponse> getUserBySourceId(GetUserBySourceIdRequest request);

    /**
     * @param request the request parameters of GetUserGroup  GetUserGroupRequest
     * @return GetUserGroupResponse
     */
    CompletableFuture<GetUserGroupResponse> getUserGroup(GetUserGroupRequest request);

    /**
     * @param request the request parameters of GetUsers  GetUsersRequest
     * @return GetUsersResponse
     */
    CompletableFuture<GetUsersResponse> getUsers(GetUsersRequest request);

    /**
     * @param request the request parameters of GrantDataServiceApi  GrantDataServiceApiRequest
     * @return GrantDataServiceApiResponse
     */
    CompletableFuture<GrantDataServiceApiResponse> grantDataServiceApi(GrantDataServiceApiRequest request);

    /**
     * @param request the request parameters of GrantResourcePermission  GrantResourcePermissionRequest
     * @return GrantResourcePermissionResponse
     */
    CompletableFuture<GrantResourcePermissionResponse> grantResourcePermission(GrantResourcePermissionRequest request);

    /**
     * @param request the request parameters of ImportKgSchema  ImportKgSchemaRequest
     * @return ImportKgSchemaResponse
     */
    CompletableFuture<ImportKgSchemaResponse> importKgSchema(ImportKgSchemaRequest request);

    /**
     * @param request the request parameters of ListAddableRoles  ListAddableRolesRequest
     * @return ListAddableRolesResponse
     */
    CompletableFuture<ListAddableRolesResponse> listAddableRoles(ListAddableRolesRequest request);

    /**
     * @param request the request parameters of ListAddableUsers  ListAddableUsersRequest
     * @return ListAddableUsersResponse
     */
    CompletableFuture<ListAddableUsersResponse> listAddableUsers(ListAddableUsersRequest request);

    /**
     * @param request the request parameters of ListAlertEvents  ListAlertEventsRequest
     * @return ListAlertEventsResponse
     */
    CompletableFuture<ListAlertEventsResponse> listAlertEvents(ListAlertEventsRequest request);

    /**
     * @param request the request parameters of ListAlertNotifications  ListAlertNotificationsRequest
     * @return ListAlertNotificationsResponse
     */
    CompletableFuture<ListAlertNotificationsResponse> listAlertNotifications(ListAlertNotificationsRequest request);

    /**
     * <b>description</b> :
     * <p>Queries the details of published APIs by AppKey.</p>
     * 
     * @param request the request parameters of ListApiByApp  ListApiByAppRequest
     * @return ListApiByAppResponse
     */
    CompletableFuture<ListApiByAppResponse> listApiByApp(ListApiByAppRequest request);

    /**
     * @param request the request parameters of ListApprovalTasksByUser  ListApprovalTasksByUserRequest
     * @return ListApprovalTasksByUserResponse
     */
    CompletableFuture<ListApprovalTasksByUserResponse> listApprovalTasksByUser(ListApprovalTasksByUserRequest request);

    /**
     * @param request the request parameters of ListAssetDirectories  ListAssetDirectoriesRequest
     * @return ListAssetDirectoriesResponse
     */
    CompletableFuture<ListAssetDirectoriesResponse> listAssetDirectories(ListAssetDirectoriesRequest request);

    /**
     * @param request the request parameters of ListAssetTopics  ListAssetTopicsRequest
     * @return ListAssetTopicsResponse
     */
    CompletableFuture<ListAssetTopicsResponse> listAssetTopics(ListAssetTopicsRequest request);

    /**
     * <b>description</b> :
     * <h2>Request description</h2>
     * <p>This API operation allows you to query the APIs authorized to an application by providing the tenant ID, the AppKey of the data service application, or a keyword in the application name. Paged queries are supported. The returned data includes the API ID, name, associated project, authorization validity period (for the development and production environments), permission type, and field lists for the production and development environments (including field or parameter name, parameter type, description, example value, and authorization status). Note that pagination parameters are required.</p>
     * 
     * @param request the request parameters of ListAuthorizedDataServiceApiDetails  ListAuthorizedDataServiceApiDetailsRequest
     * @return ListAuthorizedDataServiceApiDetailsResponse
     */
    CompletableFuture<ListAuthorizedDataServiceApiDetailsResponse> listAuthorizedDataServiceApiDetails(ListAuthorizedDataServiceApiDetailsRequest request);

    /**
     * @param request the request parameters of ListBatchTasks  ListBatchTasksRequest
     * @return ListBatchTasksResponse
     */
    CompletableFuture<ListBatchTasksResponse> listBatchTasks(ListBatchTasksRequest request);

    /**
     * @param request the request parameters of ListBatchTemplates  ListBatchTemplatesRequest
     * @return ListBatchTemplatesResponse
     */
    CompletableFuture<ListBatchTemplatesResponse> listBatchTemplates(ListBatchTemplatesRequest request);

    /**
     * @param request the request parameters of ListBizEntities  ListBizEntitiesRequest
     * @return ListBizEntitiesResponse
     */
    CompletableFuture<ListBizEntitiesResponse> listBizEntities(ListBizEntitiesRequest request);

    /**
     * @param request the request parameters of ListBizUnits  ListBizUnitsRequest
     * @return ListBizUnitsResponse
     */
    CompletableFuture<ListBizUnitsResponse> listBizUnits(ListBizUnitsRequest request);

    /**
     * @param request the request parameters of ListCatalogAssets  ListCatalogAssetsRequest
     * @return ListCatalogAssetsResponse
     */
    CompletableFuture<ListCatalogAssetsResponse> listCatalogAssets(ListCatalogAssetsRequest request);

    /**
     * <b>description</b> :
     * <p>Retrieves the list of clusters.</p>
     * 
     * @param request the request parameters of ListComputeClusters  ListComputeClustersRequest
     * @return ListComputeClustersResponse
     */
    CompletableFuture<ListComputeClustersResponse> listComputeClusters(ListComputeClustersRequest request);

    /**
     * @param request the request parameters of ListComputeSources  ListComputeSourcesRequest
     * @return ListComputeSourcesResponse
     */
    CompletableFuture<ListComputeSourcesResponse> listComputeSources(ListComputeSourcesRequest request);

    /**
     * @param request the request parameters of ListDataDomains  ListDataDomainsRequest
     * @return ListDataDomainsResponse
     */
    CompletableFuture<ListDataDomainsResponse> listDataDomains(ListDataDomainsRequest request);

    /**
     * @param request the request parameters of ListDataServiceApiCallStatistics  ListDataServiceApiCallStatisticsRequest
     * @return ListDataServiceApiCallStatisticsResponse
     */
    CompletableFuture<ListDataServiceApiCallStatisticsResponse> listDataServiceApiCallStatistics(ListDataServiceApiCallStatisticsRequest request);

    /**
     * @param request the request parameters of ListDataServiceApiCalls  ListDataServiceApiCallsRequest
     * @return ListDataServiceApiCallsResponse
     */
    CompletableFuture<ListDataServiceApiCallsResponse> listDataServiceApiCalls(ListDataServiceApiCallsRequest request);

    /**
     * @param request the request parameters of ListDataServiceApiImpacts  ListDataServiceApiImpactsRequest
     * @return ListDataServiceApiImpactsResponse
     */
    CompletableFuture<ListDataServiceApiImpactsResponse> listDataServiceApiImpacts(ListDataServiceApiImpactsRequest request);

    /**
     * @param request the request parameters of ListDataServiceApps  ListDataServiceAppsRequest
     * @return ListDataServiceAppsResponse
     */
    CompletableFuture<ListDataServiceAppsResponse> listDataServiceApps(ListDataServiceAppsRequest request);

    /**
     * @param request the request parameters of ListDataServiceAuthorizedApps  ListDataServiceAuthorizedAppsRequest
     * @return ListDataServiceAuthorizedAppsResponse
     */
    CompletableFuture<ListDataServiceAuthorizedAppsResponse> listDataServiceAuthorizedApps(ListDataServiceAuthorizedAppsRequest request);

    /**
     * @param request the request parameters of ListDataServiceMyApiPermissions  ListDataServiceMyApiPermissionsRequest
     * @return ListDataServiceMyApiPermissionsResponse
     */
    CompletableFuture<ListDataServiceMyApiPermissionsResponse> listDataServiceMyApiPermissions(ListDataServiceMyApiPermissionsRequest request);

    /**
     * @param request the request parameters of ListDataServiceMyAppPermissions  ListDataServiceMyAppPermissionsRequest
     * @return ListDataServiceMyAppPermissionsResponse
     */
    CompletableFuture<ListDataServiceMyAppPermissionsResponse> listDataServiceMyAppPermissions(ListDataServiceMyAppPermissionsRequest request);

    /**
     * @param request the request parameters of ListDataServicePublishedApis  ListDataServicePublishedApisRequest
     * @return ListDataServicePublishedApisResponse
     */
    CompletableFuture<ListDataServicePublishedApisResponse> listDataServicePublishedApis(ListDataServicePublishedApisRequest request);

    /**
     * @param request the request parameters of ListDataSourceWithConfig  ListDataSourceWithConfigRequest
     * @return ListDataSourceWithConfigResponse
     */
    CompletableFuture<ListDataSourceWithConfigResponse> listDataSourceWithConfig(ListDataSourceWithConfigRequest request);

    /**
     * <b>description</b> :
     * <h2>Request description</h2>
     * <p>This API allows you to retrieve dataset information in a specific project by providing the tenant ID, project ID, and other optional parameters such as keywords and type lists. Paged query is supported, and the returned data includes the basic information of the datasets and their version details. Note that <code>ProjectId</code> is required, while other parameters are optional and can be set as needed to filter the results.</p>
     * 
     * @param request the request parameters of ListDatasets  ListDatasetsRequest
     * @return ListDatasetsResponse
     */
    CompletableFuture<ListDatasetsResponse> listDatasets(ListDatasetsRequest request);

    /**
     * @param request the request parameters of ListFiles  ListFilesRequest
     * @return ListFilesResponse
     */
    CompletableFuture<ListFilesResponse> listFiles(ListFilesRequest request);

    /**
     * <b>description</b> :
     * <h2>Request description</h2>
     * <p>This API operation allows you to retrieve dataset information in a specific project by providing a tenant ID, a project ID, and other options such as keywords and type lists. Paged query and paging are supported. The returned data packet includes the basic information and version details of the datasets. Note that <code>ProjectId</code> is required, while other parameters are options and can be specified in the Settings to filter results as needed.</p>
     * 
     * @param request the request parameters of ListGovernObjects  ListGovernObjectsRequest
     * @return ListGovernObjectsResponse
     */
    CompletableFuture<ListGovernObjectsResponse> listGovernObjects(ListGovernObjectsRequest request);

    /**
     * @param request the request parameters of ListInstances  ListInstancesRequest
     * @return ListInstancesResponse
     */
    CompletableFuture<ListInstancesResponse> listInstances(ListInstancesRequest request);

    /**
     * @param request the request parameters of ListK8SResourceGroupIds  ListK8SResourceGroupIdsRequest
     * @return ListK8SResourceGroupIdsResponse
     */
    CompletableFuture<ListK8SResourceGroupIdsResponse> listK8SResourceGroupIds(ListK8SResourceGroupIdsRequest request);

    /**
     * @param request the request parameters of ListKgEntity  ListKgEntityRequest
     * @return ListKgEntityResponse
     */
    CompletableFuture<ListKgEntityResponse> listKgEntity(ListKgEntityRequest request);

    /**
     * @param request the request parameters of ListKgRelation  ListKgRelationRequest
     * @return ListKgRelationResponse
     */
    CompletableFuture<ListKgRelationResponse> listKgRelation(ListKgRelationRequest request);

    /**
     * @param request the request parameters of ListNodeDownStream  ListNodeDownStreamRequest
     * @return ListNodeDownStreamResponse
     */
    CompletableFuture<ListNodeDownStreamResponse> listNodeDownStream(ListNodeDownStreamRequest request);

    /**
     * @param request the request parameters of ListNodes  ListNodesRequest
     * @return ListNodesResponse
     */
    CompletableFuture<ListNodesResponse> listNodes(ListNodesRequest request);

    /**
     * @param request the request parameters of ListOperationRecord  ListOperationRecordRequest
     * @return ListOperationRecordResponse
     */
    CompletableFuture<ListOperationRecordResponse> listOperationRecord(ListOperationRecordRequest request);

    /**
     * @param request the request parameters of ListPipelines  ListPipelinesRequest
     * @return ListPipelinesResponse
     */
    CompletableFuture<ListPipelinesResponse> listPipelines(ListPipelinesRequest request);

    /**
     * @param request the request parameters of ListProjectMembers  ListProjectMembersRequest
     * @return ListProjectMembersResponse
     */
    CompletableFuture<ListProjectMembersResponse> listProjectMembers(ListProjectMembersRequest request);

    /**
     * <b>description</b> :
     * <p>Retrieves a list of project roles under a specified project type for a tenant. The roleType field in the returned role list identifies the role type:</p>
     * <ul>
     * <li>BUILD_IN: built-in role</li>
     * <li>CUSTOM: custom role
     * The ProjectType request parameter is required. Valid values: BASIC (basic mode project), DEV (development environment project), PROD (production environment project), and TAG (tag platform project).</li>
     * </ul>
     * 
     * @param request the request parameters of ListProjectRoles  ListProjectRolesRequest
     * @return ListProjectRolesResponse
     */
    CompletableFuture<ListProjectRolesResponse> listProjectRoles(ListProjectRolesRequest request);

    /**
     * @param request the request parameters of ListProjects  ListProjectsRequest
     * @return ListProjectsResponse
     */
    CompletableFuture<ListProjectsResponse> listProjects(ListProjectsRequest request);

    /**
     * @param request the request parameters of ListPublishRecords  ListPublishRecordsRequest
     * @return ListPublishRecordsResponse
     */
    CompletableFuture<ListPublishRecordsResponse> listPublishRecords(ListPublishRecordsRequest request);

    /**
     * @param request the request parameters of ListPythonModules  ListPythonModulesRequest
     * @return ListPythonModulesResponse
     */
    CompletableFuture<ListPythonModulesResponse> listPythonModules(ListPythonModulesRequest request);

    /**
     * @param request the request parameters of ListQualityArchiveTables  ListQualityArchiveTablesRequest
     * @return ListQualityArchiveTablesResponse
     */
    CompletableFuture<ListQualityArchiveTablesResponse> listQualityArchiveTables(ListQualityArchiveTablesRequest request);

    /**
     * @param request the request parameters of ListQualityRuleTasks  ListQualityRuleTasksRequest
     * @return ListQualityRuleTasksResponse
     */
    CompletableFuture<ListQualityRuleTasksResponse> listQualityRuleTasks(ListQualityRuleTasksRequest request);

    /**
     * @param request the request parameters of ListQualityRules  ListQualityRulesRequest
     * @return ListQualityRulesResponse
     */
    CompletableFuture<ListQualityRulesResponse> listQualityRules(ListQualityRulesRequest request);

    /**
     * @param request the request parameters of ListQualityTemplates  ListQualityTemplatesRequest
     * @return ListQualityTemplatesResponse
     */
    CompletableFuture<ListQualityTemplatesResponse> listQualityTemplates(ListQualityTemplatesRequest request);

    /**
     * @param request the request parameters of ListQualityWatchTasks  ListQualityWatchTasksRequest
     * @return ListQualityWatchTasksResponse
     */
    CompletableFuture<ListQualityWatchTasksResponse> listQualityWatchTasks(ListQualityWatchTasksRequest request);

    /**
     * @param request the request parameters of ListQualityWatches  ListQualityWatchesRequest
     * @return ListQualityWatchesResponse
     */
    CompletableFuture<ListQualityWatchesResponse> listQualityWatches(ListQualityWatchesRequest request);

    /**
     * @param request the request parameters of ListRectifyFlow  ListRectifyFlowRequest
     * @return ListRectifyFlowResponse
     */
    CompletableFuture<ListRectifyFlowResponse> listRectifyFlow(ListRectifyFlowRequest request);

    /**
     * @param request the request parameters of ListResourcePermissionOperationLog  ListResourcePermissionOperationLogRequest
     * @return ListResourcePermissionOperationLogResponse
     */
    CompletableFuture<ListResourcePermissionOperationLogResponse> listResourcePermissionOperationLog(ListResourcePermissionOperationLogRequest request);

    /**
     * @param request the request parameters of ListResourcePermissions  ListResourcePermissionsRequest
     * @return ListResourcePermissionsResponse
     */
    CompletableFuture<ListResourcePermissionsResponse> listResourcePermissions(ListResourcePermissionsRequest request);

    /**
     * @param request the request parameters of ListRowPermission  ListRowPermissionRequest
     * @return ListRowPermissionResponse
     */
    CompletableFuture<ListRowPermissionResponse> listRowPermission(ListRowPermissionRequest request);

    /**
     * @param request the request parameters of ListRowPermissionByUserId  ListRowPermissionByUserIdRequest
     * @return ListRowPermissionByUserIdResponse
     */
    CompletableFuture<ListRowPermissionByUserIdResponse> listRowPermissionByUserId(ListRowPermissionByUserIdRequest request);

    /**
     * @param request the request parameters of ListScheduleMonitor  ListScheduleMonitorRequest
     * @return ListScheduleMonitorResponse
     */
    CompletableFuture<ListScheduleMonitorResponse> listScheduleMonitor(ListScheduleMonitorRequest request);

    /**
     * @param request the request parameters of ListScheduleTemplates  ListScheduleTemplatesRequest
     * @return ListScheduleTemplatesResponse
     */
    CompletableFuture<ListScheduleTemplatesResponse> listScheduleTemplates(ListScheduleTemplatesRequest request);

    /**
     * @param request the request parameters of ListSecurityClassify  ListSecurityClassifyRequest
     * @return ListSecurityClassifyResponse
     */
    CompletableFuture<ListSecurityClassifyResponse> listSecurityClassify(ListSecurityClassifyRequest request);

    /**
     * @param request the request parameters of ListSecurityIdentifyRecords  ListSecurityIdentifyRecordsRequest
     * @return ListSecurityIdentifyRecordsResponse
     */
    CompletableFuture<ListSecurityIdentifyRecordsResponse> listSecurityIdentifyRecords(ListSecurityIdentifyRecordsRequest request);

    /**
     * @param request the request parameters of ListSecurityIdentifyResults  ListSecurityIdentifyResultsRequest
     * @return ListSecurityIdentifyResultsResponse
     */
    CompletableFuture<ListSecurityIdentifyResultsResponse> listSecurityIdentifyResults(ListSecurityIdentifyResultsRequest request);

    /**
     * @param request the request parameters of ListStandards  ListStandardsRequest
     * @return ListStandardsResponse
     */
    CompletableFuture<ListStandardsResponse> listStandards(ListStandardsRequest request);

    /**
     * <b>description</b> :
     * <p>Retrieves the list of historical running instances for a real-time task in the production environment.</p>
     * 
     * @param request the request parameters of ListStreamInstanceRecords  ListStreamInstanceRecordsRequest
     * @return ListStreamInstanceRecordsResponse
     */
    CompletableFuture<ListStreamInstanceRecordsResponse> listStreamInstanceRecords(ListStreamInstanceRecordsRequest request);

    /**
     * <b>description</b> :
     * <p>Retrieves the list of JobManager log files for a real-time task in the production environment.</p>
     * 
     * @param request the request parameters of ListStreamJobManagerLogs  ListStreamJobManagerLogsRequest
     * @return ListStreamJobManagerLogsResponse
     */
    CompletableFuture<ListStreamJobManagerLogsResponse> listStreamJobManagerLogs(ListStreamJobManagerLogsRequest request);

    /**
     * <b>description</b> :
     * <p>Retrieves a list of start and stop operation records for real-time tasks in the production environment.</p>
     * 
     * @param request the request parameters of ListStreamOpsRecords  ListStreamOpsRecordsRequest
     * @return ListStreamOpsRecordsResponse
     */
    CompletableFuture<ListStreamOpsRecordsResponse> listStreamOpsRecords(ListStreamOpsRecordsRequest request);

    /**
     * <b>description</b> :
     * <p>Retrieves the list of log files for a specified TaskManager in the production environment.</p>
     * 
     * @param request the request parameters of ListStreamTaskManagerLogs  ListStreamTaskManagerLogsRequest
     * @return ListStreamTaskManagerLogsResponse
     */
    CompletableFuture<ListStreamTaskManagerLogsResponse> listStreamTaskManagerLogs(ListStreamTaskManagerLogsRequest request);

    /**
     * <b>description</b> :
     * <p>Retrieves the list of TaskManagers for a real-time task in the production environment.</p>
     * 
     * @param request the request parameters of ListStreamTaskManagers  ListStreamTaskManagersRequest
     * @return ListStreamTaskManagersResponse
     */
    CompletableFuture<ListStreamTaskManagersResponse> listStreamTaskManagers(ListStreamTaskManagersRequest request);

    /**
     * @param request the request parameters of ListSubmitRecords  ListSubmitRecordsRequest
     * @return ListSubmitRecordsResponse
     */
    CompletableFuture<ListSubmitRecordsResponse> listSubmitRecords(ListSubmitRecordsRequest request);

    /**
     * @param request the request parameters of ListTables  ListTablesRequest
     * @return ListTablesResponse
     */
    CompletableFuture<ListTablesResponse> listTables(ListTablesRequest request);

    /**
     * @param request the request parameters of ListTenantMembers  ListTenantMembersRequest
     * @return ListTenantMembersResponse
     */
    CompletableFuture<ListTenantMembersResponse> listTenantMembers(ListTenantMembersRequest request);

    /**
     * <b>description</b> :
     * <p>Retrieves the list of tenant roles. The roleType field in the returned role list indicates the role type:</p>
     * <ul>
     * <li>BUILD_IN: built-in role.</li>
     * <li>CUSTOM: custom role (created by the tenant).
     * This operation does not require additional business request parameters. The tenantId parameter is automatically injected by the POP gateway context.</li>
     * </ul>
     * 
     * @param request the request parameters of ListTenantRoles  ListTenantRolesRequest
     * @return ListTenantRolesResponse
     */
    CompletableFuture<ListTenantRolesResponse> listTenantRoles(ListTenantRolesRequest request);

    /**
     * @param request the request parameters of ListUserGroupMembers  ListUserGroupMembersRequest
     * @return ListUserGroupMembersResponse
     */
    CompletableFuture<ListUserGroupMembersResponse> listUserGroupMembers(ListUserGroupMembersRequest request);

    /**
     * @param request the request parameters of ListUserGroups  ListUserGroupsRequest
     * @return ListUserGroupsResponse
     */
    CompletableFuture<ListUserGroupsResponse> listUserGroups(ListUserGroupsRequest request);

    /**
     * @param request the request parameters of ListUserProjects  ListUserProjectsRequest
     * @return ListUserProjectsResponse
     */
    CompletableFuture<ListUserProjectsResponse> listUserProjects(ListUserProjectsRequest request);

    /**
     * @param request the request parameters of ListUsers  ListUsersRequest
     * @return ListUsersResponse
     */
    CompletableFuture<ListUsersResponse> listUsers(ListUsersRequest request);

    /**
     * @param request the request parameters of OfflineBatchTask  OfflineBatchTaskRequest
     * @return OfflineBatchTaskResponse
     */
    CompletableFuture<OfflineBatchTaskResponse> offlineBatchTask(OfflineBatchTaskRequest request);

    /**
     * @param request the request parameters of OfflineBizEntity  OfflineBizEntityRequest
     * @return OfflineBizEntityResponse
     */
    CompletableFuture<OfflineBizEntityResponse> offlineBizEntity(OfflineBizEntityRequest request);

    /**
     * @param request the request parameters of OfflinePipeline  OfflinePipelineRequest
     * @return OfflinePipelineResponse
     */
    CompletableFuture<OfflinePipelineResponse> offlinePipeline(OfflinePipelineRequest request);

    /**
     * @param request the request parameters of OfflinePipelineByAsync  OfflinePipelineByAsyncRequest
     * @return OfflinePipelineByAsyncResponse
     */
    CompletableFuture<OfflinePipelineByAsyncResponse> offlinePipelineByAsync(OfflinePipelineByAsyncRequest request);

    /**
     * @param request the request parameters of OfflineStandard  OfflineStandardRequest
     * @return OfflineStandardResponse
     */
    CompletableFuture<OfflineStandardResponse> offlineStandard(OfflineStandardRequest request);

    /**
     * @param request the request parameters of OnlineBizEntity  OnlineBizEntityRequest
     * @return OnlineBizEntityResponse
     */
    CompletableFuture<OnlineBizEntityResponse> onlineBizEntity(OnlineBizEntityRequest request);

    /**
     * @param request the request parameters of OperateInstance  OperateInstanceRequest
     * @return OperateInstanceResponse
     */
    CompletableFuture<OperateInstanceResponse> operateInstance(OperateInstanceRequest request);

    /**
     * @param request the request parameters of ParseBatchTaskDependency  ParseBatchTaskDependencyRequest
     * @return ParseBatchTaskDependencyResponse
     */
    CompletableFuture<ParseBatchTaskDependencyResponse> parseBatchTaskDependency(ParseBatchTaskDependencyRequest request);

    /**
     * @param request the request parameters of PausePhysicalNode  PausePhysicalNodeRequest
     * @return PausePhysicalNodeResponse
     */
    CompletableFuture<PausePhysicalNodeResponse> pausePhysicalNode(PausePhysicalNodeRequest request);

    /**
     * @param request the request parameters of PublishDataServiceApi  PublishDataServiceApiRequest
     * @return PublishDataServiceApiResponse
     */
    CompletableFuture<PublishDataServiceApiResponse> publishDataServiceApi(PublishDataServiceApiRequest request);

    /**
     * @param request the request parameters of PublishKgSchema  PublishKgSchemaRequest
     * @return PublishKgSchemaResponse
     */
    CompletableFuture<PublishKgSchemaResponse> publishKgSchema(PublishKgSchemaRequest request);

    /**
     * @param request the request parameters of PublishObjectList  PublishObjectListRequest
     * @return PublishObjectListResponse
     */
    CompletableFuture<PublishObjectListResponse> publishObjectList(PublishObjectListRequest request);

    /**
     * @param request the request parameters of PublishStandard  PublishStandardRequest
     * @return PublishStandardResponse
     */
    CompletableFuture<PublishStandardResponse> publishStandard(PublishStandardRequest request);

    /**
     * @param request the request parameters of QueryPipelineSubmitResult  QueryPipelineSubmitResultRequest
     * @return QueryPipelineSubmitResultResponse
     */
    CompletableFuture<QueryPipelineSubmitResultResponse> queryPipelineSubmitResult(QueryPipelineSubmitResultRequest request);

    /**
     * @param request the request parameters of RemoveDataServiceAppMember  RemoveDataServiceAppMemberRequest
     * @return RemoveDataServiceAppMemberResponse
     */
    CompletableFuture<RemoveDataServiceAppMemberResponse> removeDataServiceAppMember(RemoveDataServiceAppMemberRequest request);

    /**
     * @param request the request parameters of RemoveProjectMember  RemoveProjectMemberRequest
     * @return RemoveProjectMemberResponse
     */
    CompletableFuture<RemoveProjectMemberResponse> removeProjectMember(RemoveProjectMemberRequest request);

    /**
     * @param request the request parameters of RemoveQualityRuleSchedules  RemoveQualityRuleSchedulesRequest
     * @return RemoveQualityRuleSchedulesResponse
     */
    CompletableFuture<RemoveQualityRuleSchedulesResponse> removeQualityRuleSchedules(RemoveQualityRuleSchedulesRequest request);

    /**
     * @param request the request parameters of RemoveScheduleMonitor  RemoveScheduleMonitorRequest
     * @return RemoveScheduleMonitorResponse
     */
    CompletableFuture<RemoveScheduleMonitorResponse> removeScheduleMonitor(RemoveScheduleMonitorRequest request);

    /**
     * @param request the request parameters of RemoveTenantMember  RemoveTenantMemberRequest
     * @return RemoveTenantMemberResponse
     */
    CompletableFuture<RemoveTenantMemberResponse> removeTenantMember(RemoveTenantMemberRequest request);

    /**
     * @param request the request parameters of RemoveUserGroupMember  RemoveUserGroupMemberRequest
     * @return RemoveUserGroupMemberResponse
     */
    CompletableFuture<RemoveUserGroupMemberResponse> removeUserGroupMember(RemoveUserGroupMemberRequest request);

    /**
     * @param request the request parameters of ReplaceProjectWhiteLists  ReplaceProjectWhiteListsRequest
     * @return ReplaceProjectWhiteListsResponse
     */
    CompletableFuture<ReplaceProjectWhiteListsResponse> replaceProjectWhiteLists(ReplaceProjectWhiteListsRequest request);

    /**
     * @param request the request parameters of ResetDataServiceAppSecret  ResetDataServiceAppSecretRequest
     * @return ResetDataServiceAppSecretResponse
     */
    CompletableFuture<ResetDataServiceAppSecretResponse> resetDataServiceAppSecret(ResetDataServiceAppSecretRequest request);

    /**
     * @param request the request parameters of ResumePhysicalNode  ResumePhysicalNodeRequest
     * @return ResumePhysicalNodeResponse
     */
    CompletableFuture<ResumePhysicalNodeResponse> resumePhysicalNode(ResumePhysicalNodeRequest request);

    /**
     * @param request the request parameters of RetryTransferOwnership  RetryTransferOwnershipRequest
     * @return RetryTransferOwnershipResponse
     */
    CompletableFuture<RetryTransferOwnershipResponse> retryTransferOwnership(RetryTransferOwnershipRequest request);

    /**
     * @param request the request parameters of ReviewRectifyFlow  ReviewRectifyFlowRequest
     * @return ReviewRectifyFlowResponse
     */
    CompletableFuture<ReviewRectifyFlowResponse> reviewRectifyFlow(ReviewRectifyFlowRequest request);

    /**
     * @param request the request parameters of RevokeDataServiceApi  RevokeDataServiceApiRequest
     * @return RevokeDataServiceApiResponse
     */
    CompletableFuture<RevokeDataServiceApiResponse> revokeDataServiceApi(RevokeDataServiceApiRequest request);

    /**
     * @param request the request parameters of RevokeResourcePermission  RevokeResourcePermissionRequest
     * @return RevokeResourcePermissionResponse
     */
    CompletableFuture<RevokeResourcePermissionResponse> revokeResourcePermission(RevokeResourcePermissionRequest request);

    /**
     * @param request the request parameters of SearchKgBySemantic  SearchKgBySemanticRequest
     * @return SearchKgBySemanticResponse
     */
    CompletableFuture<SearchKgBySemanticResponse> searchKgBySemantic(SearchKgBySemanticRequest request);

    /**
     * @param request the request parameters of StartPipelineIntegratedTask  StartPipelineIntegratedTaskRequest
     * @return StartPipelineIntegratedTaskResponse
     */
    CompletableFuture<StartPipelineIntegratedTaskResponse> startPipelineIntegratedTask(StartPipelineIntegratedTaskRequest request);

    /**
     * @param request the request parameters of StopAdHocTask  StopAdHocTaskRequest
     * @return StopAdHocTaskResponse
     */
    CompletableFuture<StopAdHocTaskResponse> stopAdHocTask(StopAdHocTaskRequest request);

    /**
     * @param request the request parameters of StopPipelineIntegratedTask  StopPipelineIntegratedTaskRequest
     * @return StopPipelineIntegratedTaskResponse
     */
    CompletableFuture<StopPipelineIntegratedTaskResponse> stopPipelineIntegratedTask(StopPipelineIntegratedTaskRequest request);

    /**
     * @param request the request parameters of SubmitAssetsOffShelve  SubmitAssetsOffShelveRequest
     * @return SubmitAssetsOffShelveResponse
     */
    CompletableFuture<SubmitAssetsOffShelveResponse> submitAssetsOffShelve(SubmitAssetsOffShelveRequest request);

    /**
     * @param request the request parameters of SubmitAssetsOnShelve  SubmitAssetsOnShelveRequest
     * @return SubmitAssetsOnShelveResponse
     */
    CompletableFuture<SubmitAssetsOnShelveResponse> submitAssetsOnShelve(SubmitAssetsOnShelveRequest request);

    /**
     * @param request the request parameters of SubmitBatchTask  SubmitBatchTaskRequest
     * @return SubmitBatchTaskResponse
     */
    CompletableFuture<SubmitBatchTaskResponse> submitBatchTask(SubmitBatchTaskRequest request);

    /**
     * @param request the request parameters of SubmitBatchTemplate  SubmitBatchTemplateRequest
     * @return SubmitBatchTemplateResponse
     */
    CompletableFuture<SubmitBatchTemplateResponse> submitBatchTemplate(SubmitBatchTemplateRequest request);

    /**
     * @param request the request parameters of SubmitPipelineAsync  SubmitPipelineAsyncRequest
     * @return SubmitPipelineAsyncResponse
     */
    CompletableFuture<SubmitPipelineAsyncResponse> submitPipelineAsync(SubmitPipelineAsyncRequest request);

    /**
     * @param request the request parameters of SubmitPipelineById  SubmitPipelineByIdRequest
     * @return SubmitPipelineByIdResponse
     */
    CompletableFuture<SubmitPipelineByIdResponse> submitPipelineById(SubmitPipelineByIdRequest request);

    /**
     * @param request the request parameters of SubmitQualityRuleTasks  SubmitQualityRuleTasksRequest
     * @return SubmitQualityRuleTasksResponse
     */
    CompletableFuture<SubmitQualityRuleTasksResponse> submitQualityRuleTasks(SubmitQualityRuleTasksRequest request);

    /**
     * @param request the request parameters of SubmitQualityWatchTasks  SubmitQualityWatchTasksRequest
     * @return SubmitQualityWatchTasksResponse
     */
    CompletableFuture<SubmitQualityWatchTasksResponse> submitQualityWatchTasks(SubmitQualityWatchTasksRequest request);

    /**
     * @param request the request parameters of SubmitRectifyFlowForReview  SubmitRectifyFlowForReviewRequest
     * @return SubmitRectifyFlowForReviewResponse
     */
    CompletableFuture<SubmitRectifyFlowForReviewResponse> submitRectifyFlowForReview(SubmitRectifyFlowForReviewRequest request);

    /**
     * <b>description</b> :
     * <p>Queries the details of published APIs based on the appKey.</p>
     * 
     * @param request the request parameters of SyncDepartment  SyncDepartmentRequest
     * @return SyncDepartmentResponse
     */
    CompletableFuture<SyncDepartmentResponse> syncDepartment(SyncDepartmentRequest request);

    /**
     * <b>description</b> :
     * <p>Synchronizes the department mapping relationships of users. You can set departments for a specified user or clear all departments set for the user by passing an empty list for departmentIdList.
     * Usage notes:</p>
     * <ul>
     * <li>If departmentIdList is null (not passed): An error is returned directly to prevent the caller from accidentally clearing the data.</li>
     * <li>If departmentIdList is an empty list []: All department mappings corresponding to the sourceUserId are explicitly cleared.</li>
     * <li>If departmentIdList is a non-empty list: A full overwrite is performed. All old department mappings of the user are deleted first, and then the departments in the new list are inserted.</li>
     * </ul>
     * 
     * @param request the request parameters of SyncDepartmentUser  SyncDepartmentUserRequest
     * @return SyncDepartmentUserResponse
     */
    CompletableFuture<SyncDepartmentUserResponse> syncDepartmentUser(SyncDepartmentUserRequest request);

    /**
     * @param request the request parameters of TransferOwnershipForAllObject  TransferOwnershipForAllObjectRequest
     * @return TransferOwnershipForAllObjectResponse
     */
    CompletableFuture<TransferOwnershipForAllObjectResponse> transferOwnershipForAllObject(TransferOwnershipForAllObjectRequest request);

    /**
     * @param request the request parameters of UpdateAdHocFile  UpdateAdHocFileRequest
     * @return UpdateAdHocFileResponse
     */
    CompletableFuture<UpdateAdHocFileResponse> updateAdHocFile(UpdateAdHocFileRequest request);

    /**
     * @param request the request parameters of UpdateAssetAttributes  UpdateAssetAttributesRequest
     * @return UpdateAssetAttributesResponse
     */
    CompletableFuture<UpdateAssetAttributesResponse> updateAssetAttributes(UpdateAssetAttributesRequest request);

    /**
     * @param request the request parameters of UpdateBasicProject  UpdateBasicProjectRequest
     * @return UpdateBasicProjectResponse
     */
    CompletableFuture<UpdateBasicProjectResponse> updateBasicProject(UpdateBasicProjectRequest request);

    /**
     * @param request the request parameters of UpdateBatchTask  UpdateBatchTaskRequest
     * @return UpdateBatchTaskResponse
     */
    CompletableFuture<UpdateBatchTaskResponse> updateBatchTask(UpdateBatchTaskRequest request);

    /**
     * @param request the request parameters of UpdateBatchTaskUdfLineages  UpdateBatchTaskUdfLineagesRequest
     * @return UpdateBatchTaskUdfLineagesResponse
     */
    CompletableFuture<UpdateBatchTaskUdfLineagesResponse> updateBatchTaskUdfLineages(UpdateBatchTaskUdfLineagesRequest request);

    /**
     * @param request the request parameters of UpdateBatchTemplate  UpdateBatchTemplateRequest
     * @return UpdateBatchTemplateResponse
     */
    CompletableFuture<UpdateBatchTemplateResponse> updateBatchTemplate(UpdateBatchTemplateRequest request);

    /**
     * @param request the request parameters of UpdateBizEntity  UpdateBizEntityRequest
     * @return UpdateBizEntityResponse
     */
    CompletableFuture<UpdateBizEntityResponse> updateBizEntity(UpdateBizEntityRequest request);

    /**
     * @param request the request parameters of UpdateBizMetric  UpdateBizMetricRequest
     * @return UpdateBizMetricResponse
     */
    CompletableFuture<UpdateBizMetricResponse> updateBizMetric(UpdateBizMetricRequest request);

    /**
     * @param request the request parameters of UpdateBizUnit  UpdateBizUnitRequest
     * @return UpdateBizUnitResponse
     */
    CompletableFuture<UpdateBizUnitResponse> updateBizUnit(UpdateBizUnitRequest request);

    /**
     * @param request the request parameters of UpdateComputeCluster  UpdateComputeClusterRequest
     * @return UpdateComputeClusterResponse
     */
    CompletableFuture<UpdateComputeClusterResponse> updateComputeCluster(UpdateComputeClusterRequest request);

    /**
     * @param request the request parameters of UpdateComputeSource  UpdateComputeSourceRequest
     * @return UpdateComputeSourceResponse
     */
    CompletableFuture<UpdateComputeSourceResponse> updateComputeSource(UpdateComputeSourceRequest request);

    /**
     * <b>description</b> :
     * <h2>Operation description</h2>
     * <ul>
     * <li>This API operation updates the status of existing issue checklists under a specific project.</li>
     * </ul>
     * 
     * @param request the request parameters of UpdateDataAssetsGovernObjectStatus  UpdateDataAssetsGovernObjectStatusRequest
     * @return UpdateDataAssetsGovernObjectStatusResponse
     */
    CompletableFuture<UpdateDataAssetsGovernObjectStatusResponse> updateDataAssetsGovernObjectStatus(UpdateDataAssetsGovernObjectStatusRequest request);

    /**
     * @param request the request parameters of UpdateDataDomain  UpdateDataDomainRequest
     * @return UpdateDataDomainResponse
     */
    CompletableFuture<UpdateDataDomainResponse> updateDataDomain(UpdateDataDomainRequest request);

    /**
     * @param request the request parameters of UpdateDataServiceApp  UpdateDataServiceAppRequest
     * @return UpdateDataServiceAppResponse
     */
    CompletableFuture<UpdateDataServiceAppResponse> updateDataServiceApp(UpdateDataServiceAppRequest request);

    /**
     * @param request the request parameters of UpdateDataServiceAppGroup  UpdateDataServiceAppGroupRequest
     * @return UpdateDataServiceAppGroupResponse
     */
    CompletableFuture<UpdateDataServiceAppGroupResponse> updateDataServiceAppGroup(UpdateDataServiceAppGroupRequest request);

    /**
     * @param request the request parameters of UpdateDataServiceAppMember  UpdateDataServiceAppMemberRequest
     * @return UpdateDataServiceAppMemberResponse
     */
    CompletableFuture<UpdateDataServiceAppMemberResponse> updateDataServiceAppMember(UpdateDataServiceAppMemberRequest request);

    /**
     * @param request the request parameters of UpdateDataSourceBasicInfo  UpdateDataSourceBasicInfoRequest
     * @return UpdateDataSourceBasicInfoResponse
     */
    CompletableFuture<UpdateDataSourceBasicInfoResponse> updateDataSourceBasicInfo(UpdateDataSourceBasicInfoRequest request);

    /**
     * @param request the request parameters of UpdateDataSourceConfig  UpdateDataSourceConfigRequest
     * @return UpdateDataSourceConfigResponse
     */
    CompletableFuture<UpdateDataSourceConfigResponse> updateDataSourceConfig(UpdateDataSourceConfigRequest request);

    /**
     * <b>description</b> :
     * <h2>Request description</h2>
     * <ul>
     * <li>This API operation updates the details of an existing dataset in a specific project.</li>
     * <li>You must specify the <code>ProjectId</code> and <code>UpdateCommand</code> parameters. The <code>UpdateCommand</code> parameter contains the specific fields of the dataset to be updated.</li>
     * <li>The <code>Id</code> field in <code>UpdateCommand</code> is required to identify the dataset to be updated.</li>
     * <li>Other fields such as <code>Name</code>, <code>Type</code>, and <code>DataCellId</code> are optional. Specify them as needed.</li>
     * <li><code>VersionConfig</code> and <code>RealtimeMetaTableConfig</code> provide more detailed configuration options, such as storage paths and table schemas. These are also optional.</li>
     * <li>Make sure that all provided ID values, such as <code>ProjectId</code>, <code>Id</code>, and <code>DataSourceId</code>, are valid and correctly associated in the system.</li>
     * </ul>
     * 
     * @param request the request parameters of UpdateDataset  UpdateDatasetRequest
     * @return UpdateDatasetResponse
     */
    CompletableFuture<UpdateDatasetResponse> updateDataset(UpdateDatasetRequest request);

    /**
     * @param request the request parameters of UpdateDevProdProject  UpdateDevProdProjectRequest
     * @return UpdateDevProdProjectResponse
     */
    CompletableFuture<UpdateDevProdProjectResponse> updateDevProdProject(UpdateDevProdProjectRequest request);

    /**
     * @param request the request parameters of UpdateFileDirectory  UpdateFileDirectoryRequest
     * @return UpdateFileDirectoryResponse
     */
    CompletableFuture<UpdateFileDirectoryResponse> updateFileDirectory(UpdateFileDirectoryRequest request);

    /**
     * @param request the request parameters of UpdateFileName  UpdateFileNameRequest
     * @return UpdateFileNameResponse
     */
    CompletableFuture<UpdateFileNameResponse> updateFileName(UpdateFileNameRequest request);

    /**
     * @param request the request parameters of UpdateKgEntity  UpdateKgEntityRequest
     * @return UpdateKgEntityResponse
     */
    CompletableFuture<UpdateKgEntityResponse> updateKgEntity(UpdateKgEntityRequest request);

    /**
     * @param request the request parameters of UpdateKgRelation  UpdateKgRelationRequest
     * @return UpdateKgRelationResponse
     */
    CompletableFuture<UpdateKgRelationResponse> updateKgRelation(UpdateKgRelationRequest request);

    /**
     * @param request the request parameters of UpdateNodeOpsOwner  UpdateNodeOpsOwnerRequest
     * @return UpdateNodeOpsOwnerResponse
     */
    CompletableFuture<UpdateNodeOpsOwnerResponse> updateNodeOpsOwner(UpdateNodeOpsOwnerRequest request);

    /**
     * @param request the request parameters of UpdatePipeline  UpdatePipelineRequest
     * @return UpdatePipelineResponse
     */
    CompletableFuture<UpdatePipelineResponse> updatePipeline(UpdatePipelineRequest request);

    /**
     * @param request the request parameters of UpdatePipelineByAsync  UpdatePipelineByAsyncRequest
     * @return UpdatePipelineByAsyncResponse
     */
    CompletableFuture<UpdatePipelineByAsyncResponse> updatePipelineByAsync(UpdatePipelineByAsyncRequest request);

    /**
     * @param request the request parameters of UpdateProjectMember  UpdateProjectMemberRequest
     * @return UpdateProjectMemberResponse
     */
    CompletableFuture<UpdateProjectMemberResponse> updateProjectMember(UpdateProjectMemberRequest request);

    /**
     * @param request the request parameters of UpdateQualityRuleSwitch  UpdateQualityRuleSwitchRequest
     * @return UpdateQualityRuleSwitchResponse
     */
    CompletableFuture<UpdateQualityRuleSwitchResponse> updateQualityRuleSwitch(UpdateQualityRuleSwitchRequest request);

    /**
     * @param request the request parameters of UpdateQualityWatchSwitch  UpdateQualityWatchSwitchRequest
     * @return UpdateQualityWatchSwitchResponse
     */
    CompletableFuture<UpdateQualityWatchSwitchResponse> updateQualityWatchSwitch(UpdateQualityWatchSwitchRequest request);

    /**
     * @param request the request parameters of UpdateResource  UpdateResourceRequest
     * @return UpdateResourceResponse
     */
    CompletableFuture<UpdateResourceResponse> updateResource(UpdateResourceRequest request);

    /**
     * @param request the request parameters of UpdateRowPermission  UpdateRowPermissionRequest
     * @return UpdateRowPermissionResponse
     */
    CompletableFuture<UpdateRowPermissionResponse> updateRowPermission(UpdateRowPermissionRequest request);

    /**
     * @param request the request parameters of UpdateScheduleMonitor  UpdateScheduleMonitorRequest
     * @return UpdateScheduleMonitorResponse
     */
    CompletableFuture<UpdateScheduleMonitorResponse> updateScheduleMonitor(UpdateScheduleMonitorRequest request);

    /**
     * @param request the request parameters of UpdateSecurityClassify  UpdateSecurityClassifyRequest
     * @return UpdateSecurityClassifyResponse
     */
    CompletableFuture<UpdateSecurityClassifyResponse> updateSecurityClassify(UpdateSecurityClassifyRequest request);

    /**
     * @param request the request parameters of UpdateSecurityClassifyCatalog  UpdateSecurityClassifyCatalogRequest
     * @return UpdateSecurityClassifyCatalogResponse
     */
    CompletableFuture<UpdateSecurityClassifyCatalogResponse> updateSecurityClassifyCatalog(UpdateSecurityClassifyCatalogRequest request);

    /**
     * @param request the request parameters of UpdateSecurityIdentifyResultStatus  UpdateSecurityIdentifyResultStatusRequest
     * @return UpdateSecurityIdentifyResultStatusResponse
     */
    CompletableFuture<UpdateSecurityIdentifyResultStatusResponse> updateSecurityIdentifyResultStatus(UpdateSecurityIdentifyResultStatusRequest request);

    /**
     * @param request the request parameters of UpdateSecurityLevel  UpdateSecurityLevelRequest
     * @return UpdateSecurityLevelResponse
     */
    CompletableFuture<UpdateSecurityLevelResponse> updateSecurityLevel(UpdateSecurityLevelRequest request);

    /**
     * @param request the request parameters of UpdateStandard  UpdateStandardRequest
     * @return UpdateStandardResponse
     */
    CompletableFuture<UpdateStandardResponse> updateStandard(UpdateStandardRequest request);

    /**
     * @param request the request parameters of UpdateStandardLookupTable  UpdateStandardLookupTableRequest
     * @return UpdateStandardLookupTableResponse
     */
    CompletableFuture<UpdateStandardLookupTableResponse> updateStandardLookupTable(UpdateStandardLookupTableRequest request);

    /**
     * @param request the request parameters of UpdateStandardMappingToInvalid  UpdateStandardMappingToInvalidRequest
     * @return UpdateStandardMappingToInvalidResponse
     */
    CompletableFuture<UpdateStandardMappingToInvalidResponse> updateStandardMappingToInvalid(UpdateStandardMappingToInvalidRequest request);

    /**
     * @param request the request parameters of UpdateStandardSet  UpdateStandardSetRequest
     * @return UpdateStandardSetResponse
     */
    CompletableFuture<UpdateStandardSetResponse> updateStandardSet(UpdateStandardSetRequest request);

    /**
     * @param request the request parameters of UpdateStandardTemplate  UpdateStandardTemplateRequest
     * @return UpdateStandardTemplateResponse
     */
    CompletableFuture<UpdateStandardTemplateResponse> updateStandardTemplate(UpdateStandardTemplateRequest request);

    /**
     * @param request the request parameters of UpdateStandardWordRoot  UpdateStandardWordRootRequest
     * @return UpdateStandardWordRootResponse
     */
    CompletableFuture<UpdateStandardWordRootResponse> updateStandardWordRoot(UpdateStandardWordRootRequest request);

    /**
     * @param request the request parameters of UpdateTenantComputeEngine  UpdateTenantComputeEngineRequest
     * @return UpdateTenantComputeEngineResponse
     */
    CompletableFuture<UpdateTenantComputeEngineResponse> updateTenantComputeEngine(UpdateTenantComputeEngineRequest request);

    /**
     * @param request the request parameters of UpdateTenantMember  UpdateTenantMemberRequest
     * @return UpdateTenantMemberResponse
     */
    CompletableFuture<UpdateTenantMemberResponse> updateTenantMember(UpdateTenantMemberRequest request);

    /**
     * @param request the request parameters of UpdateUdf  UpdateUdfRequest
     * @return UpdateUdfResponse
     */
    CompletableFuture<UpdateUdfResponse> updateUdf(UpdateUdfRequest request);

    /**
     * @param request the request parameters of UpdateUserGroup  UpdateUserGroupRequest
     * @return UpdateUserGroupResponse
     */
    CompletableFuture<UpdateUserGroupResponse> updateUserGroup(UpdateUserGroupRequest request);

    /**
     * @param request the request parameters of UpdateUserGroupSwitch  UpdateUserGroupSwitchRequest
     * @return UpdateUserGroupSwitchResponse
     */
    CompletableFuture<UpdateUserGroupSwitchResponse> updateUserGroupSwitch(UpdateUserGroupSwitchRequest request);

    /**
     * @param request the request parameters of UploadDataSourceFile  UploadDataSourceFileRequest
     * @return UploadDataSourceFileResponse
     */
    CompletableFuture<UploadDataSourceFileResponse> uploadDataSourceFile(UploadDataSourceFileRequest request);

    /**
     * @param request the request parameters of UpsertQualityArchiveTable  UpsertQualityArchiveTableRequest
     * @return UpsertQualityArchiveTableResponse
     */
    CompletableFuture<UpsertQualityArchiveTableResponse> upsertQualityArchiveTable(UpsertQualityArchiveTableRequest request);

    /**
     * @param request the request parameters of UpsertQualityRule  UpsertQualityRuleRequest
     * @return UpsertQualityRuleResponse
     */
    CompletableFuture<UpsertQualityRuleResponse> upsertQualityRule(UpsertQualityRuleRequest request);

    /**
     * @param request the request parameters of UpsertQualitySchedule  UpsertQualityScheduleRequest
     * @return UpsertQualityScheduleResponse
     */
    CompletableFuture<UpsertQualityScheduleResponse> upsertQualitySchedule(UpsertQualityScheduleRequest request);

    /**
     * @param request the request parameters of UpsertQualityTemplate  UpsertQualityTemplateRequest
     * @return UpsertQualityTemplateResponse
     */
    CompletableFuture<UpsertQualityTemplateResponse> upsertQualityTemplate(UpsertQualityTemplateRequest request);

    /**
     * @param request the request parameters of UpsertQualityWatch  UpsertQualityWatchRequest
     * @return UpsertQualityWatchResponse
     */
    CompletableFuture<UpsertQualityWatchResponse> upsertQualityWatch(UpsertQualityWatchRequest request);

    /**
     * @param request the request parameters of UpsertQualityWatchAlert  UpsertQualityWatchAlertRequest
     * @return UpsertQualityWatchAlertResponse
     */
    CompletableFuture<UpsertQualityWatchAlertResponse> upsertQualityWatchAlert(UpsertQualityWatchAlertRequest request);

}
