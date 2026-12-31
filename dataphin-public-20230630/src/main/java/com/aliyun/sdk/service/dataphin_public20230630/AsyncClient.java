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
     * <b>description</b> :
     * <p>Creates one or more automatically calculated derived metric drafts at a time without autocommit. First, use ListStatPeriods to select an epoch, and then invoke GetDerivedIndexOptions for each AtomicIndexId and StatPeriodId. The system matches or generates an aggregate table based on the selected granularity, so you do not need to pass the aggregate table ID. Upon success, read Data.Items in the input order, extract the DerivedIndexId of each item to form an array, and pass it to SubmitDerivedIndex. If the invocation fails, use ListDerivedIndex to verify by name before deciding whether to retry.</p>
     * 
     * @param request the request parameters of BatchCreateDerivedIndexes  BatchCreateDerivedIndexesRequest
     * @return BatchCreateDerivedIndexesResponse
     */
    CompletableFuture<BatchCreateDerivedIndexesResponse> batchCreateDerivedIndexes(BatchCreateDerivedIndexesRequest request);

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
     * @param request the request parameters of ClearKgData  ClearKgDataRequest
     * @return ClearKgDataResponse
     */
    CompletableFuture<ClearKgDataResponse> clearKgData(ClearKgDataRequest request);

    /**
     * <b>description</b> :
     * <p>If only PipelineId is provided, the current draft is compared with the online version. For BASIC projects, the latest submitted version is used. For dual-environment projects, the latest published version is used. If no online version exists, specify RightVersion.
     * To compare two historical commits, first query the commit version numbers by using ListPipelineVersions, and then specify both LeftVersion and RightVersion. For example, set LeftVersion to 7 and RightVersion to 8 to compare the 7th and 8th versions.
     * The JSON strings in the left and right snapshots are normalized. Personnel are compared by ID. The arrangement order of steps and connections does not affect the result, but ordered configurations such as field mappings retain their original order. You can first determine which part has changed based on the three equality flags, and then view the corresponding snapshot.
     * Assume that the online version and the draft differ only in the daily scheduling time. You can verify this as follows.</p>
     * <pre><code class="language-json">{
     *   &quot;CompareCommand&quot;: {
     *     &quot;PipelineId&quot;: 12345
     *   }
     * }
     * </code></pre>
     * <p>The corresponding response snippet.</p>
     * <pre><code class="language-json">{
     *   &quot;Data&quot;: {
     *     &quot;BasicInfoEqual&quot;: true,
     *     &quot;ScheduleConfigEqual&quot;: false,
     *     &quot;PipelineConfigEqual&quot;: true
     *   }
     * }
     * </code></pre>
     * 
     * @param request the request parameters of ComparePipelineVersions  ComparePipelineVersionsRequest
     * @return ComparePipelineVersionsResponse
     */
    CompletableFuture<ComparePipelineVersionsResponse> comparePipelineVersions(ComparePipelineVersionsRequest request);

    /**
     * @param request the request parameters of CreateAdHocFile  CreateAdHocFileRequest
     * @return CreateAdHocFileResponse
     */
    CompletableFuture<CreateAdHocFileResponse> createAdHocFile(CreateAdHocFileRequest request);

    /**
     * <b>description</b> :
     * <p>Creates a draft of a native atomic metric. Provide one computing logic for each required time granularity of an online business entity. The time field can be omitted when the source is an event fact table. An event time field is required for a process fact table. A time format is also required for dimension tables and snapshot fact tables. After creation, call UpdateAtomicIndex or SubmitAtomicIndex by using Data.AtomicIndexId.</p>
     * 
     * @param request the request parameters of CreateAtomicIndex  CreateAtomicIndexRequest
     * @return CreateAtomicIndexResponse
     */
    CompletableFuture<CreateAtomicIndexResponse> createAtomicIndex(CreateAtomicIndexRequest request);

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
     * <b>description</b> :
     * <p>Creates a basic business condition draft for an online business entity. Specify a filter expression for each source instead of a complete query statement. After creation, use Data.BizConditionId to call UpdateBizCondition or SubmitBizCondition. To combine existing business conditions, use CreateCompositeBizCondition.</p>
     * 
     * @param request the request parameters of CreateBizCondition  CreateBizConditionRequest
     * @return CreateBizConditionResponse
     */
    CompletableFuture<CreateBizConditionResponse> createBizCondition(CreateBizConditionRequest request);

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
     * <b>description</b> :
     * <p>Combines at least two submitted business conditions under the same business entity into a new condition by using AND or OR. All references must share exactly one set of common source tables and timeliness. After the operation succeeds, use Data.BizConditionId to call UpdateCompositeBizCondition or SubmitBizCondition.</p>
     * 
     * @param request the request parameters of CreateCompositeBizCondition  CreateCompositeBizConditionRequest
     * @return CreateCompositeBizConditionResponse
     */
    CompletableFuture<CreateCompositeBizConditionResponse> createCompositeBizCondition(CreateCompositeBizConditionRequest request);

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
     * <b>description</b> :
     * <p>Writes a formula by using the English names of submitted atomic metrics in the current business unit to create a draft derived atomic metric. At least one available common computing timeliness must exist. After the operation succeeds, use Data.AtomicIndexId to call UpdateDerivedAtomicIndex or SubmitAtomicIndex. To create derived metrics by statistical period, dimension, and qualifier, use BatchCreateDerivedIndexes instead.</p>
     * 
     * @param request the request parameters of CreateDerivedAtomicIndex  CreateDerivedAtomicIndexRequest
     * @return CreateDerivedAtomicIndexResponse
     */
    CompletableFuture<CreateDerivedAtomicIndexResponse> createDerivedAtomicIndex(CreateDerivedAtomicIndexRequest request);

    /**
     * @param request the request parameters of CreateDevProdProject  CreateDevProdProjectRequest
     * @return CreateDevProdProjectResponse
     */
    CompletableFuture<CreateDevProdProjectResponse> createDevProdProject(CreateDevProdProjectRequest request);

    /**
     * <b>description</b> :
     * <p>Creates a common, enumeration, or virtual dimension draft for an online business object. You must specify the validity period for a common dimension, provide complete enumeration values for an enumeration dimension, and no source configuration is required for a virtual dimension. After saving, call GetDimTable with Data.ModelId and set QueryDraft to true. For a common dimension, use UpdateDimTable to complete fields and scheduling. For an enumeration dimension, use UpdateEnumDimTable. For a virtual dimension, you can only modify basic information. Call SubmitDimTable when the draft is ready.</p>
     * 
     * @param request the request parameters of CreateDimTable  CreateDimTableRequest
     * @return CreateDimTableResponse
     */
    CompletableFuture<CreateDimTableResponse> createDimTable(CreateDimTableRequest request);

    /**
     * @param request the request parameters of CreateDirectory  CreateDirectoryRequest
     * @return CreateDirectoryResponse
     */
    CompletableFuture<CreateDirectoryResponse> createDirectory(CreateDirectoryRequest request);

    /**
     * <b>description</b> :
     * <p>Creates a draft of an event, snapshot, or process fact table by using an online business activity. Specify the full table name and time granularity. After the operation succeeds, call GetFactTable with the Data.ModelId value and set QueryDraft to true. Then, call UpdateFactTable to save the fields, sources, and scheduling configurations. After checking the dependencies, call SubmitFactTable.</p>
     * 
     * @param request the request parameters of CreateFactTable  CreateFactTableRequest
     * @return CreateFactTableResponse
     */
    CompletableFuture<CreateFactTableResponse> createFactTable(CreateFactTableRequest request);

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
     * @param request the request parameters of CreateKgWorkspace  CreateKgWorkspaceRequest
     * @return CreateKgWorkspaceResponse
     */
    CompletableFuture<CreateKgWorkspaceResponse> createKgWorkspace(CreateKgWorkspaceRequest request);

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
     * <b>description</b> :
     * <p>Deletes the draft and submitted versions of a specified atomic metric. If a submitted version exists, it is also taken offline without the need to call the offline API first. Verify the target ID and downstream impacts before proceeding. This operation applies to native and derived atomic metrics. A successful call only indicates that the request is accepted. To query the result, pass Data.SubmissionId as is to GetModelAsyncResult, using the same tenant, operating user, and ProjectId. If the status is RUNNING, retry the query later instead of initiating the operation again.</p>
     * 
     * @param request the request parameters of DeleteAtomicIndex  DeleteAtomicIndexRequest
     * @return DeleteAtomicIndexResponse
     */
    CompletableFuture<DeleteAtomicIndexResponse> deleteAtomicIndex(DeleteAtomicIndexRequest request);

    /**
     * @param request the request parameters of DeleteBatchTask  DeleteBatchTaskRequest
     * @return DeleteBatchTaskResponse
     */
    CompletableFuture<DeleteBatchTaskResponse> deleteBatchTask(DeleteBatchTaskRequest request);

    /**
     * <b>description</b> :
     * <p>Deletes the draft and submitted versions of a specified business filter. If a submitted version exists, it is also taken offline without the need to call the offline API first. Verify the target ID and downstream impacts before proceeding. This operation applies to basic and composite business filters. A successful call only indicates that the request is accepted. To query the result, pass Data.SubmissionId as is to GetModelAsyncResult, using the same tenant, operating user, and ProjectId. If the status is RUNNING, retry the query later instead of initiating the operation again.</p>
     * 
     * @param request the request parameters of DeleteBizCondition  DeleteBizConditionRequest
     * @return DeleteBizConditionResponse
     */
    CompletableFuture<DeleteBizConditionResponse> deleteBizCondition(DeleteBizConditionRequest request);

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
     * <b>description</b> :
     * <p>Deletes the draft and submitted versions of the specified derived metrics. If a submitted version exists, it is also taken offline without the need to call the offline API first. Verify the target IDs and downstream impacts before proceeding. You can process multiple derived metrics in the same project at a time, but registered and attached metrics are not supported. Check the results of each item based on the ModelId in the returned details. A successful call only indicates that the request is accepted. To query the result, pass the original Data.SubmissionId to GetModelAsyncResult along with the same tenant, operating user, and ProjectId. If the status is RUNNING, query again later and do not initiate the operation repeatedly.</p>
     * 
     * @param request the request parameters of DeleteDerivedIndex  DeleteDerivedIndexRequest
     * @return DeleteDerivedIndexResponse
     */
    CompletableFuture<DeleteDerivedIndexResponse> deleteDerivedIndex(DeleteDerivedIndexRequest request);

    /**
     * <b>description</b> :
     * <p>Deletes the draft and submitted versions of a specified dimension table. If a submitted version exists, it is also taken offline without the need to call the offline API first. Verify the target ID and downstream impacts before proceeding. This operation applies to common, enumeration, and virtual dimensions. A successful call only indicates that the request is accepted. To query the result, pass Data.SubmissionId as is to GetModelAsyncResult, using the same tenant, operating user, and ProjectId. If the status is RUNNING, retry the query later instead of initiating the operation again.</p>
     * 
     * @param request the request parameters of DeleteDimTable  DeleteDimTableRequest
     * @return DeleteDimTableResponse
     */
    CompletableFuture<DeleteDimTableResponse> deleteDimTable(DeleteDimTableRequest request);

    /**
     * @param request the request parameters of DeleteDirectory  DeleteDirectoryRequest
     * @return DeleteDirectoryResponse
     */
    CompletableFuture<DeleteDirectoryResponse> deleteDirectory(DeleteDirectoryRequest request);

    /**
     * <b>description</b> :
     * <p>Deletes the draft and submitted versions of a specified fact table. If a submitted version exists, it is also taken offline without the need to call the offline API first. Confirm the target ID and downstream impacts before proceeding. This operation applies to logical fact tables. A successful call only indicates that the request is accepted. To query the result, pass the Data.SubmissionId as is to GetModelAsyncResult, using the same tenant, operating user, and ProjectId. If the status is RUNNING, query again later instead of initiating the operation repeatedly.</p>
     * 
     * @param request the request parameters of DeleteFactTable  DeleteFactTableRequest
     * @return DeleteFactTableResponse
     */
    CompletableFuture<DeleteFactTableResponse> deleteFactTable(DeleteFactTableRequest request);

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
     * @param request the request parameters of DeleteManageTable  DeleteManageTableRequest
     * @return DeleteManageTableResponse
     */
    CompletableFuture<DeleteManageTableResponse> deleteManageTable(DeleteManageTableRequest request);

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
     * <b>description</b> :
     * <p>Deletes a resource file in a project. You can use the Env parameter to specify whether to delete the resource file in the development environment (DEV) or production environment (PROD). If this parameter is not specified, the system executes the deletion based on the default environment logic of the project.</p>
     * 
     * @param request the request parameters of DeleteResourceWithEnv  DeleteResourceWithEnvRequest
     * @return DeleteResourceWithEnvResponse
     */
    CompletableFuture<DeleteResourceWithEnvResponse> deleteResourceWithEnv(DeleteResourceWithEnvRequest request);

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
     * <b>description</b> :
     * <p>Deletes the draft and submitted versions of a specified aggregate table. If a submitted version exists, it is also taken offline without the need to call the offline API first. Verify the target ID and downstream impact before proceeding. Use ListSummaryTables or GetSummaryTable to confirm the ProjectId and ModelId. A successful call only indicates that the request is accepted. Pass the Data.SubmissionId as is to GetModelAsyncResult along with the same tenant, operating user, and ProjectId to query the result. If the status is RUNNING, query again later and do not repeat the operation.</p>
     * 
     * @param request the request parameters of DeleteSummaryTable  DeleteSummaryTableRequest
     * @return DeleteSummaryTableResponse
     */
    CompletableFuture<DeleteSummaryTableResponse> deleteSummaryTable(DeleteSummaryTableRequest request);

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
     * <b>description</b> :
     * <p>Queries an atomic metric by using the object ID returned by ListAtomicIndex. Set QueryDraft to true to query a newly created and unsubmitted metric. If this parameter is omitted, the submitted content in the current environment is queried. Use AtomIndexType to distinguish between common and derived atomic metrics, and view the calculation logic for each period based on AtomicIndexLogics. To query historical versions, first call GetObjectVersions to obtain the version number, and then call GetAtomicIndexVersion.</p>
     * 
     * @param request the request parameters of GetAtomicIndex  GetAtomicIndexRequest
     * @return GetAtomicIndexResponse
     */
    CompletableFuture<GetAtomicIndexResponse> getAtomicIndex(GetAtomicIndexRequest request);

    /**
     * <b>description</b> :
     * <p>Retrieves the snapshot of an atomic metric saved in a commit. First, call GetObjectVersions and set Type to ATOM_INDEX. After selecting a record, populate Id and ModelVersion with ModelId and Version respectively, and keep ProjectId and Env consistent. To view the current draft, use GetAtomicIndex and set QueryDraft to true instead.</p>
     * 
     * @param request the request parameters of GetAtomicIndexVersion  GetAtomicIndexVersionRequest
     * @return GetAtomicIndexVersionResponse
     */
    CompletableFuture<GetAtomicIndexVersionResponse> getAtomicIndexVersion(GetAtomicIndexVersionRequest request);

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
     * <b>description</b> :
     * <p>Queries a business filter by using the object ID returned by ListBizCondition. Set QueryDraft to true to query an object that is created but not submitted. If this parameter is omitted, the submitted content in the current environment is queried. Use BizConditionType to distinguish between basic and composite filters, and view filter expressions or composite relationships in BizConditionLogics. To query a historical version, call GetObjectVersions to obtain the version number, and then call GetBizConditionVersion.</p>
     * 
     * @param request the request parameters of GetBizCondition  GetBizConditionRequest
     * @return GetBizConditionResponse
     */
    CompletableFuture<GetBizConditionResponse> getBizCondition(GetBizConditionRequest request);

    /**
     * <b>description</b> :
     * <p>Retrieves the snapshot of a business condition saved in a commit. First, call GetObjectVersions with Type=BIZ_CONDITION. After selecting a record, set Id and ModelVersion to the values of ModelId and Version respectively, and keep ProjectId and Env consistent. To view the current draft, use GetBizCondition and pass QueryDraft=true instead.</p>
     * 
     * @param request the request parameters of GetBizConditionVersion  GetBizConditionVersionRequest
     * @return GetBizConditionVersionResponse
     */
    CompletableFuture<GetBizConditionVersionResponse> getBizConditionVersion(GetBizConditionVersionRequest request);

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
     * <b>description</b> :
     * <p>Queries a derived metric by using the object ID returned by ListDerivedIndex. To query an unsubmitted newly created metric, set QueryDraft to true. If this parameter is omitted, the submitted content in the current environment is queried. Verify the parent atomic metric, business filter, statistical period, granularity, and path. To obtain the optional paths required for creation, call GetDerivedIndexOptions. To query a historical version, first call GetObjectVersions to obtain the version number, and then call GetDerivedIndexVersion.</p>
     * 
     * @param request the request parameters of GetDerivedIndex  GetDerivedIndexRequest
     * @return GetDerivedIndexResponse
     */
    CompletableFuture<GetDerivedIndexResponse> getDerivedIndex(GetDerivedIndexRequest request);

    /**
     * <b>description</b> :
     * <p>Before creating a derived metric, query the available sources, business conditions, and dimension paths based on a submitted atomic metric and a statistical period. A native atomic metric returns itself, while a derived atomic metric can return multiple deduplicated sources. Place the input parameters AtomicIndexId and StatPeriodId in each Items element of BatchCreateDerivedIndexes, and then configure the conditions and dimensions by using the AtomicIndexId of each source in Data.Parents. Re-query after changing the statistical period or atomic metric.</p>
     * 
     * @param request the request parameters of GetDerivedIndexOptions  GetDerivedIndexOptionsRequest
     * @return GetDerivedIndexOptionsResponse
     */
    CompletableFuture<GetDerivedIndexOptionsResponse> getDerivedIndexOptions(GetDerivedIndexOptionsRequest request);

    /**
     * <b>description</b> :
     * <p>Reads the snapshot of a derived metric saved in a commit. First, call GetObjectVersions with Type set to DERIVED_INDEX. After selecting a record, set Id to ModelId and ModelVersion to Version, and keep ProjectId and Env consistent. To view the current draft, use GetDerivedIndex and set QueryDraft to true.</p>
     * 
     * @param request the request parameters of GetDerivedIndexVersion  GetDerivedIndexVersionRequest
     * @return GetDerivedIndexVersionResponse
     */
    CompletableFuture<GetDerivedIndexVersionResponse> getDerivedIndexVersion(GetDerivedIndexVersionRequest request);

    /**
     * @param request the request parameters of GetDevObjectDependency  GetDevObjectDependencyRequest
     * @return GetDevObjectDependencyResponse
     */
    CompletableFuture<GetDevObjectDependencyResponse> getDevObjectDependency(GetDevObjectDependencyRequest request);

    /**
     * <b>description</b> :
     * <p>Obtain the ModelId from CreateDimTable or ListLogicalTables. Check the dimension type and primary key in DimDTO. For enum values, see EnumDimensionValueList. Specify QueryDraft=true when querying a newly created but unsubmitted table. Retain the existing field IDs in AttributeList when calling UpdateDimTable to save the structure in full. For tables with primary keys, specify RefMainSourceFieldName for each source instead of directly passing back the entire details.</p>
     * 
     * @param request the request parameters of GetDimTable  GetDimTableRequest
     * @return GetDimTableResponse
     */
    CompletableFuture<GetDimTableResponse> getDimTable(GetDimTableRequest request);

    /**
     * @param request the request parameters of GetDirectoryTree  GetDirectoryTreeRequest
     * @return GetDirectoryTreeResponse
     */
    CompletableFuture<GetDirectoryTreeResponse> getDirectoryTree(GetDirectoryTreeRequest request);

    /**
     * <b>description</b> :
     * <p>Obtain the ModelId from CreateFactTable or ListLogicalTables. Check the business activity, main table, and primary key in FactTableDTO. Set QueryDraft to true when querying an unsubmitted newly created table. When calling UpdateFactTable to save the full structure, retain the existing field IDs in AttributeList. For tables with a primary key, you must also specify RefMainSourceFieldName for each source, and you cannot directly pass back the entire details.</p>
     * 
     * @param request the request parameters of GetFactTable  GetFactTableRequest
     * @return GetFactTableResponse
     */
    CompletableFuture<GetFactTableResponse> getFactTable(GetFactTableRequest request);

    /**
     * @param request the request parameters of GetFileStorageCredential  GetFileStorageCredentialRequest
     * @return GetFileStorageCredentialResponse
     */
    CompletableFuture<GetFileStorageCredentialResponse> getFileStorageCredential(GetFileStorageCredentialRequest request);

    /**
     * <b>description</b> :
     * <p>Obtains temporary read and write authorization credentials for file storage and returns information such as AccessId, AccessKey, SecurityToken, Bucket, and Endpoint required to access the file storage. You can use the Env parameter to specify whether to retrieve credentials for the development environment (DEV) or production environment (PROD). If this parameter is not specified, credentials are returned based on the default environment logic of the project.</p>
     * 
     * @param request the request parameters of GetFileStorageCredentialWithEnv  GetFileStorageCredentialWithEnvRequest
     * @return GetFileStorageCredentialWithEnvResponse
     */
    CompletableFuture<GetFileStorageCredentialWithEnvResponse> getFileStorageCredentialWithEnv(GetFileStorageCredentialWithEnvRequest request);

    /**
     * <b>description</b> :
     * <p>Queries the statistical granularity of a summary logical table. Recursive objects are referenced by ID. Logical tree node IDs are valid only within the currently returned tree.</p>
     * 
     * @param request the request parameters of GetGranularityBySummaryId  GetGranularityBySummaryIdRequest
     * @return GetGranularityBySummaryIdResponse
     */
    CompletableFuture<GetGranularityBySummaryIdResponse> getGranularityBySummaryId(GetGranularityBySummaryIdRequest request);

    /**
     * <b>description</b> :
     * <p>Retrieves groups of homologous atomic metrics based on source logical tables, starting from a specified atomic metric. Uses the GroupKey in Data.DerivedAtomicIndexGroups to identify the source table, and calls GetAtomicIndex for each ID to view details. The group may be empty if no available source logic exists.</p>
     * 
     * @param request the request parameters of GetHomoAtomicIndex  GetHomoAtomicIndexRequest
     * @return GetHomoAtomicIndexResponse
     */
    CompletableFuture<GetHomoAtomicIndexResponse> getHomoAtomicIndex(GetHomoAtomicIndexRequest request);

    /**
     * <b>description</b> :
     * <p>Returns homogenous business condition groups by source logical table based on a specified business condition. Uses the GroupKey in Data.DerivedBizConditionGroups to identify the source table and invokes GetBizCondition for each ID in Ids to view details. The groups may be empty if no source logic is active.</p>
     * 
     * @param request the request parameters of GetHomoBizCondition  GetHomoBizConditionRequest
     * @return GetHomoBizConditionResponse
     */
    CompletableFuture<GetHomoBizConditionResponse> getHomoBizCondition(GetHomoBizConditionRequest request);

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
     * @param request the request parameters of GetKgDataClearResult  GetKgDataClearResultRequest
     * @return GetKgDataClearResultResponse
     */
    CompletableFuture<GetKgDataClearResultResponse> getKgDataClearResult(GetKgDataClearResultRequest request);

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
     * <b>description</b> :
     * <p>Tracks modeling submissions, offline operations, or deletions. Use the tenant ID, operating user ID, and ProjectId from when the operation was initiated, and pass the returned Data.SubmissionId exactly as is. Check whether the request is successful before checking Data.Status. If the status is RUNNING, requery using the same credential later. If the status is WAITING_APPROVAL, wait for approval. If the status is INTERRUPTED, resolve the issues in the details first. For terminal states, check Data.Items item by item to avoid duplicate operations on successful objects. If the submission is successful and PublishRequired is true, you must also publish it separately.</p>
     * 
     * @param request the request parameters of GetModelAsyncResult  GetModelAsyncResultRequest
     * @return GetModelAsyncResultResponse
     */
    CompletableFuture<GetModelAsyncResultResponse> getModelAsyncResult(GetModelAsyncResultRequest request);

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
     * <b>description</b> :
     * <p>Queries the submitted versions of a single object in a specified project and environment. The Type parameter only supports ATOM_INDEX, BIZ_CONDITION, and DERIVED_INDEX. After you select a record, use ModelId as Id and Version as ModelVersion, and then call GetAtomicIndexVersion, GetBizConditionVersion, or GetDerivedIndexVersion. Querying logical table versions is not supported.</p>
     * 
     * @param request the request parameters of GetObjectVersions  GetObjectVersionsRequest
     * @return GetObjectVersionsResponse
     */
    CompletableFuture<GetObjectVersionsResponse> getObjectVersions(GetObjectVersionsRequest request);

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
     * <b>description</b> :
     * <p>Queries the current working version of an aggregate table in a specified environment, including the project, statistical granularity, primary key, partitions, and physical fields. Use the BizUnitId and ModelId returned by ListSummaryTables, and keep the same Env as the list query. You do not need to provide ProjectId or QueryDraft.</p>
     * 
     * @param request the request parameters of GetSummaryTable  GetSummaryTableRequest
     * @return GetSummaryTableResponse
     */
    CompletableFuture<GetSummaryTableResponse> getSummaryTable(GetSummaryTableRequest request);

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
     * @param request the request parameters of HandleApprovalTask  HandleApprovalTaskRequest
     * @return HandleApprovalTaskResponse
     */
    CompletableFuture<HandleApprovalTaskResponse> handleApprovalTask(HandleApprovalTaskRequest request);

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
     * <p>Performs a paging query for the atomic metrics that you have permissions to view by business unit, and returns the results in descending order of modification time. You can specify a project, filter criteria, and keywords. Use the Id and ProjectId of each item in Data.Data[] as the Id and ProjectId for GetAtomicIndex, and use the same Env. To view uncommitted content, set QueryDraft to true.</p>
     * 
     * @param request the request parameters of ListAtomicIndex  ListAtomicIndexRequest
     * @return ListAtomicIndexResponse
     */
    CompletableFuture<ListAtomicIndexResponse> listAtomicIndex(ListAtomicIndexRequest request);

    /**
     * <b>description</b> :
     * <h2>Request description</h2>
     * <p>This API allows you to query APIs authorized to an application by providing the tenant ID, AppKey, or keywords of the application name. Paged queries are supported. The returned data includes the API ID, name, associated project, authorization validity periods for the development and production environments, permission type, and field lists for the production and development environments (including field or parameter name, parameter type, description, example value, and authorization status). Note that paging parameters are required.</p>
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
     * <b>description</b> :
     * <p>Performs a paging query for business conditions that you have permissions to view by business unit, and returns the results in descending order of modification time. You can specify a project, filter criteria, and keywords. Use the Id and ProjectId of each item in Data.Data[] as the Id and ProjectId for GetBizCondition, and use the same Env. To view uncommitted content, set QueryDraft to true.</p>
     * 
     * @param request the request parameters of ListBizCondition  ListBizConditionRequest
     * @return ListBizConditionResponse
     */
    CompletableFuture<ListBizConditionResponse> listBizCondition(ListBizConditionRequest request);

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
     * <b>description</b> :
     * <p>Performs a paging query for derived metrics that you have permissions to view by business unit, and returns the results in descending order of modification time. You can specify the project, filter criteria, and keywords. Use the Id and Project.Id of each item in Data.Data[] as the Id and ProjectId for GetDerivedIndex, and keep the same Env. To view uncommitted content, set QueryDraft to true.</p>
     * 
     * @param request the request parameters of ListDerivedIndex  ListDerivedIndexRequest
     * @return ListDerivedIndexResponse
     */
    CompletableFuture<ListDerivedIndexResponse> listDerivedIndex(ListDerivedIndexRequest request);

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
     * <b>description</b> :
     * <p>Searches for dimension tables and fact tables that you have permissions to access within a project by page. To search by name, pass Query.Keyword, and then select GetDimTable or GetFactTable based on the returned TableType. Pass the original ProjectId, Env, and the ModelId of each row to the detail API. To read a recently saved draft, pass QueryDraft=true to the detail API. For aggregate tables, use ListSummaryTables.</p>
     * 
     * @param request the request parameters of ListLogicalTables  ListLogicalTablesRequest
     * @return ListLogicalTablesResponse
     */
    CompletableFuture<ListLogicalTablesResponse> listLogicalTables(ListLogicalTablesRequest request);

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
     * <b>description</b> :
     * <p>Specify only one of PipelineId, FileId, or NodeId in QueryId. The result includes the version number, submitter, submission time, comment, and publish status, but does not include unsubmitted drafts or the version configuration body. You can use the returned Version as the LeftVersion or RightVersion for ComparePipelineVersions.
     * Use a pipeline ID to query version records.</p>
     * <pre><code class="language-json">{
     *   &quot;QueryId&quot;: {
     *     &quot;PipelineId&quot;: 12345
     *   }
     * }
     * </code></pre>
     * <p>Corresponding response snippet.</p>
     * <pre><code class="language-json">{
     *   &quot;Data&quot;: {
     *     &quot;Versions&quot;: [
     *       {
     *         &quot;Version&quot;: 8,
     *         &quot;Published&quot;: true
     *       },
     *       {
     *         &quot;Version&quot;: 7,
     *         &quot;Published&quot;: true
     *       }
     *     ]
     *   }
     * }
     * </code></pre>
     * 
     * @param request the request parameters of ListPipelineVersions  ListPipelineVersionsRequest
     * @return ListPipelineVersionsResponse
     */
    CompletableFuture<ListPipelineVersionsResponse> listPipelineVersions(ListPipelineVersionsRequest request);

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
     * <p>Performs a paging query on the statistical periods of the current tenant and returns them in ascending order of statistical period ID. Use Query.Keyword to match the English or Chinese name. After selecting a period, pass StatPeriodId along with the submitted AtomicIndexId to GetDerivedIndexOptions, and use the same pair of IDs when creating a derived metric.</p>
     * 
     * @param request the request parameters of ListStatPeriods  ListStatPeriodsRequest
     * @return ListStatPeriodsResponse
     */
    CompletableFuture<ListStatPeriodsResponse> listStatPeriods(ListStatPeriodsRequest request);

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
     * <b>description</b> :
     * <p>Performs a paging query on aggregate tables that you have permissions to view by business unit and environment. You can narrow down the scope by using Query.Keyword or Query.PeriodTypes. To query details, pass the BizUnitId, ModelId, and original Env of the current row to GetSummaryTable. To take the table offline or delete it, use the ProjectId and ModelId of the row.</p>
     * 
     * @param request the request parameters of ListSummaryTables  ListSummaryTablesRequest
     * @return ListSummaryTablesResponse
     */
    CompletableFuture<ListSummaryTablesResponse> listSummaryTables(ListSummaryTablesRequest request);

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
     * <b>description</b> :
     * <p>Takes a submitted atomic metric offline. You cannot take an atomic metric offline if it only has a draft. This operation applies to native and derived atomic metrics. A successful call only indicates that the request is accepted. To query the result, pass the original Data.SubmissionId to GetModelAsyncResult along with the same tenant, operating user, and ProjectId. If the status is RUNNING, query again later. Do not initiate the operation repeatedly.</p>
     * 
     * @param request the request parameters of OfflineAtomicIndex  OfflineAtomicIndexRequest
     * @return OfflineAtomicIndexResponse
     */
    CompletableFuture<OfflineAtomicIndexResponse> offlineAtomicIndex(OfflineAtomicIndexRequest request);

    /**
     * @param request the request parameters of OfflineBatchTask  OfflineBatchTaskRequest
     * @return OfflineBatchTaskResponse
     */
    CompletableFuture<OfflineBatchTaskResponse> offlineBatchTask(OfflineBatchTaskRequest request);

    /**
     * <b>description</b> :
     * <p>Takes a submitted business condition offline. A business condition cannot be taken offline if it only has a draft. This operation applies to basic and composite business conditions. A successful call only indicates that the request is accepted. To query the result, pass the Data.SubmissionId value as is to GetModelAsyncResult, along with the same tenant, operating user, and ProjectId. If the status is RUNNING, query again later. Do not initiate the operation repeatedly.</p>
     * 
     * @param request the request parameters of OfflineBizCondition  OfflineBizConditionRequest
     * @return OfflineBizConditionResponse
     */
    CompletableFuture<OfflineBizConditionResponse> offlineBizCondition(OfflineBizConditionRequest request);

    /**
     * @param request the request parameters of OfflineBizEntity  OfflineBizEntityRequest
     * @return OfflineBizEntityResponse
     */
    CompletableFuture<OfflineBizEntityResponse> offlineBizEntity(OfflineBizEntityRequest request);

    /**
     * <b>description</b> :
     * <p>Takes submitted derived metrics offline. Derived metrics that exist only as drafts cannot be taken offline. You can take multiple derived metrics in the same project offline at a time. Registered and mounted metrics are not supported. Check the results of each item based on the ModelId returned in the details. A successful call only indicates that the request is accepted. To query the result, pass Data.SubmissionId as is to GetModelAsyncResult along with the same tenant, operation user, and ProjectId. If the status is RUNNING, query again later. Do not initiate the operation repeatedly.</p>
     * 
     * @param request the request parameters of OfflineDerivedIndex  OfflineDerivedIndexRequest
     * @return OfflineDerivedIndexResponse
     */
    CompletableFuture<OfflineDerivedIndexResponse> offlineDerivedIndex(OfflineDerivedIndexRequest request);

    /**
     * <b>description</b> :
     * <p>Takes a submitted dimension table offline. A dimension table cannot be taken offline if it only has a draft. This operation applies to common, enumeration, and virtual dimensions. A successful call only indicates that the request is accepted. To query the result, pass the Data.SubmissionId value as is to the GetModelAsyncResult operation, using the same tenant, operating user, and ProjectId. If the status is RUNNING, query the result again later. Do not initiate the operation repeatedly.</p>
     * 
     * @param request the request parameters of OfflineDimTable  OfflineDimTableRequest
     * @return OfflineDimTableResponse
     */
    CompletableFuture<OfflineDimTableResponse> offlineDimTable(OfflineDimTableRequest request);

    /**
     * <b>description</b> :
     * <p>Takes a submitted fact table offline. A fact table cannot be taken offline if it only has a draft. This operation applies to logical fact tables. A successful call only indicates that the request is accepted. To query the result, pass the original Data.SubmissionId to GetModelAsyncResult by using the same tenant, operation user, and ProjectId. If the status is RUNNING, query the result later. Do not initiate the operation repeatedly.</p>
     * 
     * @param request the request parameters of OfflineFactTable  OfflineFactTableRequest
     * @return OfflineFactTableResponse
     */
    CompletableFuture<OfflineFactTableResponse> offlineFactTable(OfflineFactTableRequest request);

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
     * <b>description</b> :
     * <p>Takes a submitted aggregate table offline. An aggregate table cannot be taken offline if it only has a draft. Use ListSummaryTables or GetSummaryTable to confirm the ProjectId and ModelId first. A successful call only indicates that the request is accepted. Pass Data.SubmissionId as is to GetModelAsyncResult along with the same tenant, operating user, and ProjectId to query the result. If the status is RUNNING, query again later and do not repeat the operation.</p>
     * 
     * @param request the request parameters of OfflineSummaryTable  OfflineSummaryTableRequest
     * @return OfflineSummaryTableResponse
     */
    CompletableFuture<OfflineSummaryTableResponse> offlineSummaryTable(OfflineSummaryTableRequest request);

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
     * <b>description</b> :
     * <p>Resolves the scheduling dependencies of the current working version of a common dimension table or fact table. Save the source and field mappings before passing ProjectId and ModelId. This operation is read-only. It does not save data or automatically attach a root node. Save Data.UpstreamNodes as Command.Schedule.UpstreamNodes in UpdateDimTable or UpdateFactTable. If the result is empty, verify that no upstream dependencies exist. If a root node must be attached and Data.RootNode has a value, pass [Data.RootNode]. Do not directly write an empty array back to a table that already has dependencies.</p>
     * 
     * @param request the request parameters of ParseLogicalTableDependency  ParseLogicalTableDependencyRequest
     * @return ParseLogicalTableDependencyResponse
     */
    CompletableFuture<ParseLogicalTableDependencyResponse> parseLogicalTableDependency(ParseLogicalTableDependencyRequest request);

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
     * @param request the request parameters of RefreshTableMetadata  RefreshTableMetadataRequest
     * @return RefreshTableMetadataResponse
     */
    CompletableFuture<RefreshTableMetadataResponse> refreshTableMetadata(RefreshTableMetadataRequest request);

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
     * <b>description</b> :
     * <p>Submits the current draft of an atomic metric. This operation applies to native and derived atomic metrics. After a successful submission, check the PublishRequired field. If the value is true, you must publish the metric separately. A successful call only indicates that the request is accepted. To query the result, pass the Data.SubmissionId value as is to the GetModelAsyncResult operation, using the same tenant, operating user, and ProjectId. If the status is RUNNING, query again later. Do not initiate the operation repeatedly.</p>
     * 
     * @param request the request parameters of SubmitAtomicIndex  SubmitAtomicIndexRequest
     * @return SubmitAtomicIndexResponse
     */
    CompletableFuture<SubmitAtomicIndexResponse> submitAtomicIndex(SubmitAtomicIndexRequest request);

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
     * <b>description</b> :
     * <p>Submits the current draft of a business filter. This operation applies to basic and composite business filters. After a successful submission, check the PublishRequired field. If the value is true, you must publish the filter separately. A successful call only indicates that the request is accepted. To query the result, pass the original ProjectId, tenant ID, operator ID, and Data.SubmissionId to the GetModelAsyncResult operation. If the status is RUNNING, retry the query later. Do not initiate the operation repeatedly.</p>
     * 
     * @param request the request parameters of SubmitBizCondition  SubmitBizConditionRequest
     * @return SubmitBizConditionResponse
     */
    CompletableFuture<SubmitBizConditionResponse> submitBizCondition(SubmitBizConditionRequest request);

    /**
     * <b>description</b> :
     * <p>Submits the current draft of derived metrics. You can operate on multiple derived metrics in the same project at a time, but registering and mounting metrics is not supported. Verify each result based on the ModelId returned in the details. After a successful submission, check PublishRequired. If the value is true, you must publish the metrics separately. A successful call only indicates that the request is accepted. To query the result, pass Data.SubmissionId exactly as returned to GetModelAsyncResult, along with the same tenant, operating user, and ProjectId. If the status is RUNNING, query again later and do not repeatedly initiate the operation.</p>
     * 
     * @param request the request parameters of SubmitDerivedIndex  SubmitDerivedIndexRequest
     * @return SubmitDerivedIndexResponse
     */
    CompletableFuture<SubmitDerivedIndexResponse> submitDerivedIndex(SubmitDerivedIndexRequest request);

    /**
     * <b>description</b> :
     * <p>Submits the current draft of a dimension table. This operation applies to common, enumeration, and virtual dimensions. For tables with scheduling, save valid dependencies first. If approval is required, wait for the approval to complete before querying the status. After a successful submission, check the PublishRequired field. If the value is true, you must publish the table separately. A successful call only indicates that the request is accepted. To query the result, pass the Data.SubmissionId value as is to the GetModelAsyncResult operation, using the same tenant, operating user, and ProjectId. If the status is RUNNING, retry the query later. Do not initiate the operation repeatedly.</p>
     * 
     * @param request the request parameters of SubmitDimTable  SubmitDimTableRequest
     * @return SubmitDimTableResponse
     */
    CompletableFuture<SubmitDimTableResponse> submitDimTable(SubmitDimTableRequest request);

    /**
     * <b>description</b> :
     * <p>Submits the current draft of a fact table. This operation applies to logical fact tables. For tables with scheduling, save valid dependencies first. If approval is required, wait for the approval to complete before querying. After a successful submission, check PublishRequired. If the value is true, you must publish the table separately. A successful call only indicates that the request is accepted. To query the result, pass Data.SubmissionId as is to GetModelAsyncResult along with the same tenant, operation user, and ProjectId. If the status is RUNNING, retry the query later. Do not initiate the operation repeatedly.</p>
     * 
     * @param request the request parameters of SubmitFactTable  SubmitFactTableRequest
     * @return SubmitFactTableResponse
     */
    CompletableFuture<SubmitFactTableResponse> submitFactTable(SubmitFactTableRequest request);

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
     * @param request the request parameters of SwitchBatchTaskType  SwitchBatchTaskTypeRequest
     * @return SwitchBatchTaskTypeResponse
     */
    CompletableFuture<SwitchBatchTaskTypeResponse> switchBatchTaskType(SwitchBatchTaskTypeRequest request);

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
     * <b>description</b> :
     * <p>Saves the draft of a native atomic metric. You can modify the basic information other than the name, or completely replace the Logics configured by time granularity. Omitted fields retain their original values. For derived atomic metrics, use UpdateDerivedAtomicIndex. Call SubmitAtomicIndex after saving.</p>
     * 
     * @param request the request parameters of UpdateAtomicIndex  UpdateAtomicIndexRequest
     * @return UpdateAtomicIndexResponse
     */
    CompletableFuture<UpdateAtomicIndexResponse> updateAtomicIndex(UpdateAtomicIndexRequest request);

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
     * <b>description</b> :
     * <p>Saves a basic business condition draft. You must pass BizEntityId even if you only modify basic information. When adjusting filter logic, pass the complete Logics for each time period. Existing segmented logic cannot be overwritten by this operation. Call SubmitBizCondition after saving.</p>
     * 
     * @param request the request parameters of UpdateBizCondition  UpdateBizConditionRequest
     * @return UpdateBizConditionResponse
     */
    CompletableFuture<UpdateBizConditionResponse> updateBizCondition(UpdateBizConditionRequest request);

    /**
     * <b>description</b> :
     * <p>Synchronously updates a business object or business activity by business entity ID. Pass BizObject when Type is BIZ_OBJECT, and pass BizProcess when Type is BIZ_PROCESS. If you only change the display name, pass the original values for other required fields and omit optional fields. Avoid explicitly passing null when calling the CLI. To remove the inheritance relationship of a common business object, set ClearParent to true in BizObject and omit ParentId. Use Success to determine whether the update is successful.</p>
     * 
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
     * <b>description</b> :
     * <p>Saves a composite business condition draft. You must pass BizEntityId even if you only modify basic information. If you omit Expression, the original combination is retained. If you pass Expression, the entire expression is replaced. This operation cannot overwrite multi-validity period combinations or segmented logic. After saving, call SubmitBizCondition.</p>
     * 
     * @param request the request parameters of UpdateCompositeBizCondition  UpdateCompositeBizConditionRequest
     * @return UpdateCompositeBizConditionResponse
     */
    CompletableFuture<UpdateCompositeBizConditionResponse> updateCompositeBizCondition(UpdateCompositeBizConditionRequest request);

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
     * <b>description</b> :
     * <p>Synchronously updates a data domain based on the business unit and data domain ID. When you only change the display name, pass the original values for other required fields. You can omit ParentId and ClearParent to retain the original parent. To change the parent, pass ParentId. To move the data domain to the root level, set only ClearParent to true. When you call this operation by using the CLI, omit optional fields that do not need to be modified instead of explicitly passing null. Check the Success field to determine whether the update is successful.</p>
     * 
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
     * <b>description</b> :
     * <p>Saves the basic information, data domain, or calculation formula of a derived atomic metric. Omit the Expression parameter if you only modify the basic information. When you change the formula, ensure that at least one timeliness option is available. If downstream dependencies prevent the removal of a timeliness option, resolve the dependencies first. After saving, call SubmitAtomicIndex.</p>
     * 
     * @param request the request parameters of UpdateDerivedAtomicIndex  UpdateDerivedAtomicIndexRequest
     * @return UpdateDerivedAtomicIndexResponse
     */
    CompletableFuture<UpdateDerivedAtomicIndexResponse> updateDerivedAtomicIndex(UpdateDerivedAtomicIndexRequest request);

    /**
     * <b>description</b> :
     * <p>Saves only the working version of an automatically calculated derived metric. You can modify the basic information, business filters for each source, or scheduling configurations. Modifying the statistical period, atomic metric, statistical granularity, and path is not supported. Before modifying filters, call GetDerivedIndexOptions based on the original metric and period. After saving, add Data.DerivedIndexId to the DerivedIndexIdList parameter of SubmitDerivedIndex.</p>
     * 
     * @param request the request parameters of UpdateDerivedIndex  UpdateDerivedIndexRequest
     * @return UpdateDerivedIndexResponse
     */
    CompletableFuture<UpdateDerivedIndexResponse> updateDerivedIndex(UpdateDerivedIndexRequest request);

    /**
     * @param request the request parameters of UpdateDevProdProject  UpdateDevProdProjectRequest
     * @return UpdateDevProdProjectResponse
     */
    CompletableFuture<UpdateDevProdProjectResponse> updateDevProdProject(UpdateDevProdProjectRequest request);

    /**
     * <b>description</b> :
     * <p>Saves the working version of a common dimension or virtual dimension. To modify only basic information, pass only DisplayName or Description. Before editing the structure of a common dimension, call GetDimTable to query the draft and retain the IDs of the primary key and system partition. For virtual dimensions, only basic information can be modified. For enumeration dimensions, use UpdateEnumDimTable. Hierarchy dimensions are not supported. After saving, you must call SubmitDimTable.</p>
     * 
     * @param request the request parameters of UpdateDimTable  UpdateDimTableRequest
     * @return UpdateDimTableResponse
     */
    CompletableFuture<UpdateDimTableResponse> updateDimTable(UpdateDimTableRequest request);

    /**
     * <b>description</b> :
     * <p>Saves the working version of an enumeration dimension table. You can modify only the basic information or replace the entire set of enumeration values. To add, modify, or remove a single enumeration value, first call GetDimTable to query the draft, merge the changes, and then pass the complete EnumValues. After saving, call SubmitDimTable.</p>
     * 
     * @param request the request parameters of UpdateEnumDimTable  UpdateEnumDimTableRequest
     * @return UpdateEnumDimTableResponse
     */
    CompletableFuture<UpdateEnumDimTableResponse> updateEnumDimTable(UpdateEnumDimTableRequest request);

    /**
     * <b>description</b> :
     * <p>Saves the working version of an event, snapshot, or process fact table. Omit Attributes and Sources when modifying only basic information or scheduling configurations. Before adjusting the structure, call GetFactTable to query the draft and retain the original field IDs. After changing sources, you can call ParseLogicalTableDependency to reparse and save scheduling dependencies. Call SubmitFactTable after saving. Multi-transaction fact tables are not supported.</p>
     * 
     * @param request the request parameters of UpdateFactTable  UpdateFactTableRequest
     * @return UpdateFactTableResponse
     */
    CompletableFuture<UpdateFactTableResponse> updateFactTable(UpdateFactTableRequest request);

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
     * <b>description</b> :
     * <p>Applies to existing integration pipelines and workflows. Workflows are supported only in basic projects. Permissions and configurable items are validated based on the actual task type. This operation does not support switching task types or configuration modes.</p>
     * <ul>
     * <li>In NodeInfo, specify only one of the following identifiers: PipelineId, FileId, or NodeId. To change the directory of a task, specify an existing target directory path in NodeInfo.Directory. You can rename the task, modify the configuration, or submit the task in the same request.</li>
     * <li>Pass only the fields that you want to change. ScheduleConfig and Settings are JSON object strings. Objects are recursively merged by key, arrays are replaced as a whole, and null is not used to clear configurations.</li>
     * <li>Within the same scheduling cycle, you can modify only the cronExpression. When switching cycles, pass both scheduleIntervalType and the matching cronExpression. For custom time periods, you must also configure customIntervalConfigs. For tasks whose scheduling time is managed through basic templates, modify the time in the template.</li>
     * <li>In graph mode, a non-empty PipelineConfig replaces all steps and hops. For example, to delete an input, you must pass all the steps and hops that you want to retain. Workflows use only graph mode. For integration pipelines in script mode, PipelineJson replaces the entire script. You cannot update both configurations at the same time.</li>
     * <li>When you only move a task, the configuration is not saved and no new version is generated. When you modify the configuration, only the draft is saved by default. If Submit is set to true, submission validation is performed and the system attempts to submit the task. For dual-environment projects, you must still publish the task according to the release process.
     * For example, to postpone a regular daily schedule from 01:00 to 04:00 every day while keeping other settings unchanged, use the following snippet of business parameters. Pass the tenant and Context separately, and replace the task identifier.</li>
     * </ul>
     * <pre><code class="language-json">{&quot;UpdateCommand&quot;:{&quot;NodeInfo&quot;:{&quot;PipelineId&quot;:12345},&quot;ScheduleConfig&quot;:&quot;{\\&quot;cronExpression\\&quot;:\\&quot;0 0 4 * * ?\\&quot;}&quot;,&quot;Submit&quot;:false}}
     * </code></pre>
     * <p>To turn off the allow rerun switch separately, you can call the operation as follows. The spelling of rerunable follows the API definition and is configured separately from the automatic rerun count and interval.</p>
     * <pre><code class="language-json">{
     *   &quot;UpdateCommand&quot;: {
     *     &quot;NodeInfo&quot;: {
     *       &quot;PipelineId&quot;: 12345
     *     },
     *     &quot;ScheduleConfig&quot;: &quot;{\\&quot;rerunable\\&quot;:false}&quot;
     *   }
     * }
     * </code></pre>
     * <p><strong>Move a task and modify the scheduling time at the same time</strong>
     * The following example moves the task to /orders and changes the daily scheduling time to 04:00. The target directory must already exist.</p>
     * <pre><code class="language-json">{
     *   &quot;UpdateCommand&quot;: {
     *     &quot;NodeInfo&quot;: {
     *       &quot;PipelineId&quot;: 12345,
     *       &quot;Directory&quot;: &quot;/orders&quot;
     *     },
     *     &quot;ScheduleConfig&quot;: &quot;{\\&quot;cronExpression\\&quot;:\\&quot;0 0 4 * * ?\\&quot;}&quot;,
     *     &quot;Submit&quot;: false
     *   }
     * }
     * </code></pre>
     * <p>A combined update saves or submits the changes first, and then moves the task. If the save or submission fails, the task is not moved. If the move fails, the completed save or submission is not automatically rolled back. Check the task directory and version first. If necessary, retry only the move to avoid duplicate submissions.
     * <strong>Construct a scheduling increment</strong>
     * Java callers can use the following method to generate a string that contains only one scheduling field.</p>
     * <pre><code class="language-java">String scheduleConfig = OAScheduleConfig.incrementalBuilder()
     *     .cronExpression(&quot;0 0 4 * * ?&quot;)
     *     .build()
     *     .toJsonString();
     * </code></pre>
     * <p><strong>Construct steps in graph mode</strong>
     * The following is a snippet of a MySQL input step. Replace the data source ID, table name, and column definitions, and provide other steps and hops required by the actual task. PluginConfig is a string in the outer request.</p>
     * <pre><code class="language-json">{
     *   &quot;StepName&quot;: &quot;read_orders&quot;,
     *   &quot;StepType&quot;: &quot;input&quot;,
     *   &quot;Key&quot;: &quot;mysqlinput&quot;,
     *   &quot;PluginConfig&quot;: &quot;{\\&quot;column\\&quot;:[{\\&quot;name\\&quot;:\\&quot;id\\&quot;,\\&quot;type\\&quot;:\\&quot;BIGINT\\&quot;}],\\&quot;dataSourceCategory\\&quot;:\\&quot;DATA_SOURCE\\&quot;,\\&quot;dsId\\&quot;:\\&quot;123\\&quot;,\\&quot;multiTable\\&quot;:false,\\&quot;prefix\\&quot;:\\&quot;orders\\&quot;,\\&quot;tables\\&quot;:[\\&quot;orders\\&quot;],\\&quot;timeZoneFrom\\&quot;:\\&quot;datasource\\&quot;}&quot;
     * }
     * </code></pre>
     * <p>Java callers can use OAStepConfig.builder().stepName(&quot;read_orders&quot;).pluginConfig(input).build(), where input is an OAMysqlInputConfig instance with the data source, table, and columns filled in. This method automatically fills in StepType, Key, and PluginConfig. For other languages, assemble the fields according to the preceding structure. For example, the traditional and simplified Chinese conversion operator in a workflow uses com.alibaba.dataphin.pipeline.common.facade.openapi.model.plugin.unstructured.neuron.OAChineseConversionNeuronConfig, where StepType is text and Key is chinese_conversion.
     * <strong>Combination rules for scheduling fields</strong>
     * The following fields are located in ScheduleConfig and are case-sensitive. When you modify only the scheduling configuration, omit PipelineConfig and PipelineJson.</p>
     * <ul>
     * <li>To pause scheduling, pass <code>{&quot;paused&quot;:true}</code>. A nodeStatus of 1 indicates normal, 2 indicates paused, and 3 indicates dry run. If both are specified, only status 2 corresponds to paused being true.</li>
     * <li>opsOwnerList and developOwnerList are string arrays of user IDs for O&amp;M and development owners, respectively. At least one person must be retained. If owner or developOwner is also passed, it must match the first item in the corresponding list.</li>
     * <li>rerunable is the allow rerun switch. In executeRerunConfig, followSystem specifies whether to follow the system settings. customRerunTimes and customRerunInterval are the custom rerun count and interval, respectively, and are both represented as strings. Refer to VdmExecuteRerunConfig.</li>
     * <li>validPeriod is the effective period. beginTimeMillis and endTimeMillis use positive integer millisecond timestamps. If a complete period already exists, you can modify only one end. After merging, the start time cannot be later than the end time. Refer to VdmValidPeriod.</li>
     * <li>When you newly enable custom time points or time periods, scheduleIntervalType must be HOURLY. When customIntervalConfigType is CUSTOM_TIME_PERIOD, the merged customIntervalConfigs cannot be empty. For each time period, fill in startTime, endTime, customInterval, and customIntervalUnit according to VdmCustomIntervalConfig.</li>
     * <li>After you modify the primary cronExpression, conditions in conditionScheduleParamDTOList where followScheduleParam is true are updated synchronously. Independent conditions continue to use their own expressions. For the condition structure, refer to VdmConditionScheduleParam.</li>
     * <li>Pass the complete upstream dependency array for taskUpstreamNodes. For regular manual dependencies, fill in nodeId. For self-dependencies, set selfDepend to true and ensure that the task has outputs. nodeOutputNameList is a string array of output names for the task. Passing an empty array for the dependency list clears the dependencies. When you modify only the scheduling time, omit this list. When you replace the graph or script at the same time, dependencies are re-parsed. For dependency items, refer to com.alibaba.dataphin.pipeline.common.facade.openapi.model.OAUpStreamConfig.
     * The preceding types starting with Vdm are located in the com.alibaba.dataphin.pipeline.common.facade.openapi.vdm package.
     * The following snippet of business parameters sets the custom rerun count to 4 and the concurrency to 5, while retaining the original rerun interval.</li>
     * </ul>
     * <pre><code class="language-json">{
     *   &quot;UpdateCommand&quot;: {
     *     &quot;NodeInfo&quot;: {
     *       &quot;PipelineId&quot;: 12345
     *     },
     *     &quot;ScheduleConfig&quot;: &quot;{\\&quot;executeRerunConfig\\&quot;:{\\&quot;followSystem\\&quot;:false,\\&quot;customRerunTimes\\&quot;:\\&quot;4\\&quot;}}&quot;,
     *     &quot;Settings&quot;: &quot;{\\&quot;speed\\&quot;:{\\&quot;concurrent\\&quot;:5}}&quot;
     *   }
     * }
     * </code></pre>
     * 
     * @param request the request parameters of UpdatePipelineIncrementally  UpdatePipelineIncrementallyRequest
     * @return UpdatePipelineIncrementallyResponse
     */
    CompletableFuture<UpdatePipelineIncrementallyResponse> updatePipelineIncrementally(UpdatePipelineIncrementallyRequest request);

    /**
     * <b>description</b> :
     * <p>A successful request indicates only that the update is being processed asynchronously. Use the returned Data value as the AsyncId parameter for GetPipelineAsyncResult to query the result. Execute dependent operations only after you confirm the final status.
     * This operation applies to existing integration pipelines and workflows. Workflows support only BASIC projects. The system verifies permissions and configurable items based on the actual task type. You cannot change the task type or configuration mode by using this operation.</p>
     * <ul>
     * <li>Specify only one identifier among PipelineId, FileId, and NodeId in NodeInfo. To change the directory of a task, specify an existing target directory path in NodeInfo.Directory. You can rename the task, modify the configuration, or submit the task in the same request.</li>
     * <li>Pass only the fields that you want to change. ScheduleConfig and Settings are JSON object strings. Objects are recursively merged by key, arrays are replaced as a whole, and null values do not clear configurations.</li>
     * <li>You can modify only cronExpression within the same scheduling cycle. When you switch cycles, pass both scheduleIntervalType and the matching cronExpression. For custom time periods, you must also configure customIntervalConfigs. For tasks whose scheduling time is managed by using basic templates, modify the settings in the templates.</li>
     * <li>In graph mode, a non-empty PipelineConfig replaces all steps and hops as a whole. For example, when you delete an input, you must pass all the steps and hops that you want to retain. Workflows use only graph mode. For integration pipelines in script mode, PipelineJson replaces the entire script. You cannot update both configurations at the same time.</li>
     * <li>When you only move a task, the configuration is not saved and no new version is generated. When you modify the configuration, only the draft is saved by default. If Submit is set to true, the system performs submission verification and attempts to submit the task. For dual-environment projects, you must still publish the task according to the release process.
     * For example, to postpone a regular daily schedule from 01:00 to 04:00 every day while keeping other settings unchanged, use the following business parameter snippet. Pass the tenant and Context parameters separately, and replace the task identifier.</li>
     * </ul>
     * <pre><code class="language-json">{&quot;UpdateCommand&quot;:{&quot;NodeInfo&quot;:{&quot;PipelineId&quot;:12345},&quot;ScheduleConfig&quot;:&quot;{\\&quot;cronExpression\\&quot;:\\&quot;0 0 4 * * ?\\&quot;}&quot;,&quot;Submit&quot;:false}}
     * </code></pre>
     * <p>For example, if the first request returns 56789 for Data, use the following parameter query for GetPipelineAsyncResult.</p>
     * <pre><code class="language-json">{
     *   &quot;AsyncId&quot;: 56789
     * }
     * </code></pre>
     * <p><strong>Move a task and change the scheduling time at the same time</strong>
     * The following example moves the task to /orders and changes the daily scheduling time to 04:00. The target directory must already exist.</p>
     * <pre><code class="language-json">{
     *   &quot;UpdateCommand&quot;: {
     *     &quot;NodeInfo&quot;: {
     *       &quot;PipelineId&quot;: 12345,
     *       &quot;Directory&quot;: &quot;/orders&quot;
     *     },
     *     &quot;ScheduleConfig&quot;: &quot;{\\&quot;cronExpression\\&quot;:\\&quot;0 0 4 * * ?\\&quot;}&quot;,
     *     &quot;Submit&quot;: false
     *   }
     * }
     * </code></pre>
     * <p>For combined updates, the system saves or submits the changes first, and then moves the task. If the save or submission fails, the task is not moved. If the move fails, the system does not automatically roll back the completed save or submission. Check the task directory and version first. If necessary, retry only the move to avoid duplicate submissions.
     * <strong>Construct a scheduling increment</strong>
     * Java callers can use the following method to generate a string that contains only one scheduling field.</p>
     * <pre><code class="language-java">String scheduleConfig = OAScheduleConfig.incrementalBuilder()
     *     .cronExpression(&quot;0 0 4 * * ?&quot;)
     *     .build()
     *     .toJsonString();
     * </code></pre>
     * <p><strong>Construct steps in graph mode</strong>
     * The following snippet shows a MySQL input step. Replace the data source ID, table name, and column definitions, and provide other steps and hops required by the actual task. PluginConfig is a string in the outer request.</p>
     * <pre><code class="language-json">{
     *   &quot;StepName&quot;: &quot;read_orders&quot;,
     *   &quot;StepType&quot;: &quot;input&quot;,
     *   &quot;Key&quot;: &quot;mysqlinput&quot;,
     *   &quot;PluginConfig&quot;: &quot;{\\&quot;column\\&quot;:[{\\&quot;name\\&quot;:\\&quot;id\\&quot;,\\&quot;type\\&quot;:\\&quot;BIGINT\\&quot;}],\\&quot;dataSourceCategory\\&quot;:\\&quot;DATA_SOURCE\\&quot;,\\&quot;dsId\\&quot;:\\&quot;123\\&quot;,\\&quot;multiTable\\&quot;:false,\\&quot;prefix\\&quot;:\\&quot;orders\\&quot;,\\&quot;tables\\&quot;:[\\&quot;orders\\&quot;],\\&quot;timeZoneFrom\\&quot;:\\&quot;datasource\\&quot;}&quot;
     * }
     * </code></pre>
     * <p>Java callers can use OAStepConfig.builder().stepName(&quot;read_orders&quot;).pluginConfig(input).build(), where input is an OAMysqlInputConfig instance with the data source, table, and columns populated. This method automatically populates StepType, Key, and PluginConfig. For other languages, assemble the fields according to the preceding structure. For example, the traditional and simplified Chinese conversion operator in a workflow uses com.alibaba.dataphin.pipeline.common.facade.openapi.model.plugin.unstructured.neuron.OAChineseConversionNeuronConfig, where StepType is text and Key is chinese_conversion.
     * <strong>Combination rules for scheduling fields</strong>
     * The following fields are located in ScheduleConfig. The field names are case-sensitive. When you only modify the scheduling configuration, omit PipelineConfig and PipelineJson.</p>
     * <ul>
     * <li>To pause scheduling, pass {&quot;paused&quot;:true}. A nodeStatus of 1 indicates normal, 2 indicates paused, and 3 indicates dry run. If both are specified, only status 2 corresponds to paused being true.</li>
     * <li>opsOwnerList and developOwnerList are string arrays of user IDs for O&amp;M and development owners. At least one person must be retained. If owner or developOwner is also passed, it must match the first item in the corresponding list.</li>
     * <li>rerunable is the switch for allowing reruns. followSystem in executeRerunConfig specifies whether to follow the system settings. customRerunTimes and customRerunInterval specify the custom number of reruns and the rerun interval. Both are represented as strings. Refer to VdmExecuteRerunConfig.</li>
     * <li>validPeriod is the effective period. beginTimeMillis and endTimeMillis use positive integer millisecond timestamps. If a complete period already exists, you can modify only one end. After merging, the start time cannot be later than the end time. Refer to VdmValidPeriod.</li>
     * <li>When you newly enable custom time points or time periods, scheduleIntervalType must be HOURLY. When customIntervalConfigType is CUSTOM_TIME_PERIOD, the merged customIntervalConfigs cannot be empty. Populate startTime, endTime, customInterval, and customIntervalUnit for each time period according to VdmCustomIntervalConfig.</li>
     * <li>After you modify the main cronExpression, conditions where followScheduleParam is true in conditionScheduleParamDTOList are updated synchronously. Independent conditions retain their own expressions. Refer to VdmConditionScheduleParam for the condition structure.</li>
     * <li>Pass the complete upstream dependency array for taskUpstreamNodes. For regular manual dependencies, populate nodeId. For self-dependencies, set selfDepend to true and ensure that the task has outputs. nodeOutputNameList is a string array of output names for the task. Passing an empty array for the dependency list clears the dependencies. Omit this list when you only change the scheduling time. The system reparses dependencies when the graph or script is replaced at the same time. Refer to com.alibaba.dataphin.pipeline.common.facade.openapi.model.OAUpStreamConfig for dependency items.
     * The preceding types that start with Vdm are located in the com.alibaba.dataphin.pipeline.common.facade.openapi.vdm package.
     * The following business parameter snippet sets the custom number of reruns to 4 and the concurrency to 5, while retaining the original rerun interval.</li>
     * </ul>
     * <pre><code class="language-json">{
     *   &quot;UpdateCommand&quot;: {
     *     &quot;NodeInfo&quot;: {
     *       &quot;PipelineId&quot;: 12345
     *     },
     *     &quot;ScheduleConfig&quot;: &quot;{\\&quot;executeRerunConfig\\&quot;:{\\&quot;followSystem\\&quot;:false,\\&quot;customRerunTimes\\&quot;:\\&quot;4\\&quot;}}&quot;,
     *     &quot;Settings&quot;: &quot;{\\&quot;speed\\&quot;:{\\&quot;concurrent\\&quot;:5}}&quot;
     *   }
     * }
     * </code></pre>
     * 
     * @param request the request parameters of UpdatePipelineIncrementallyByAsync  UpdatePipelineIncrementallyByAsyncRequest
     * @return UpdatePipelineIncrementallyByAsyncResponse
     */
    CompletableFuture<UpdatePipelineIncrementallyByAsyncResponse> updatePipelineIncrementallyByAsync(UpdatePipelineIncrementallyByAsyncRequest request);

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
