// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.starops20260428;

import com.aliyun.core.utils.SdkAutoCloseable;
import com.aliyun.sdk.service.starops20260428.models.*;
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
     * <p>Obtains the link required to upload content. This operation is applicable to large files.</p>
     * 
     * @param request the request parameters of CreateArtifactUploadToken  CreateArtifactUploadTokenRequest
     * @return CreateArtifactUploadTokenResponse
     */
    CompletableFuture<CreateArtifactUploadTokenResponse> createArtifactUploadToken(CreateArtifactUploadTokenRequest request);

    /**
     * <b>description</b> :
     * <p>Initiates a conversation.</p>
     * 
     * @param request the request parameters of CreateChat  CreateChatRequest
     * @return CreateChatResponse
     */
    CompletableFuture<CreateChatResponse> createChat(CreateChatRequest request);

    CompletableFuture<CreateChatResponse> createChatWithRequestBody(CreateChatRequest request, RequestBody requestBody);

<ReturnT> CompletableFuture<ReturnT> createChatWithAsyncResponseHandler(CreateChatRequest request, AsyncResponseHandler<CreateChatResponse, ReturnT> responseHandler);

    ResponseIterable<CreateChatResponseBody> createChatWithResponseIterable(CreateChatRequest request);

    /**
     * <b>description</b> :
     * <p>Creates a digital employee.</p>
     * 
     * @param request the request parameters of CreateDigitalEmployee  CreateDigitalEmployeeRequest
     * @return CreateDigitalEmployeeResponse
     */
    CompletableFuture<CreateDigitalEmployeeResponse> createDigitalEmployee(CreateDigitalEmployeeRequest request);

    /**
     * <b>description</b> :
     * <p>Creates a new skill for a specified digital employee.</p>
     * 
     * @param request the request parameters of CreateDigitalEmployeeSkill  CreateDigitalEmployeeSkillRequest
     * @return CreateDigitalEmployeeSkillResponse
     */
    CompletableFuture<CreateDigitalEmployeeSkillResponse> createDigitalEmployeeSkill(CreateDigitalEmployeeSkillRequest request);

    /**
     * <b>description</b> :
     * <p>Creates an MCP service.</p>
     * 
     * @param request the request parameters of CreateMcpService  CreateMcpServiceRequest
     * @return CreateMcpServiceResponse
     */
    CompletableFuture<CreateMcpServiceResponse> createMcpService(CreateMcpServiceRequest request);

    /**
     * <b>description</b> :
     * <p>Creates a mission under a specified digital employee. You can configure cron-based or event-triggered blueprint scheduling, runtime parameters, and notification channels.</p>
     * 
     * @param request the request parameters of CreateMission  CreateMissionRequest
     * @return CreateMissionResponse
     */
    CompletableFuture<CreateMissionResponse> createMission(CreateMissionRequest request);

    /**
     * <b>description</b> :
     * <p>Creates an environment agent (Satellite) under a specified digital worker and returns a token used to bind a machine.</p>
     * 
     * @param request the request parameters of CreateSatellite  CreateSatelliteRequest
     * @return CreateSatelliteResponse
     */
    CompletableFuture<CreateSatelliteResponse> createSatellite(CreateSatelliteRequest request);

    /**
     * <b>description</b> :
     * <p>Creates an extension configuration, such as a private HTTP MCP server, and a tool execution policy under a specified environment agent.</p>
     * 
     * @param request the request parameters of CreateSatelliteExtension  CreateSatelliteExtensionRequest
     * @return CreateSatelliteExtensionResponse
     */
    CompletableFuture<CreateSatelliteExtensionResponse> createSatelliteExtension(CreateSatelliteExtensionRequest request);

    /**
     * <b>description</b> :
     * <p>Creates a thread for a specified digital employee.</p>
     * 
     * @param request the request parameters of CreateThread  CreateThreadRequest
     * @return CreateThreadResponse
     */
    CompletableFuture<CreateThreadResponse> createThread(CreateThreadRequest request);

    /**
     * @param request the request parameters of CreateTicket  CreateTicketRequest
     * @return CreateTicketResponse
     */
    CompletableFuture<CreateTicketResponse> createTicket(CreateTicketRequest request);

    /**
     * <b>description</b> :
     * <p>Deletes a digital employee.</p>
     * 
     * @param request the request parameters of DeleteDigitalEmployee  DeleteDigitalEmployeeRequest
     * @return DeleteDigitalEmployeeResponse
     */
    CompletableFuture<DeleteDigitalEmployeeResponse> deleteDigitalEmployee(DeleteDigitalEmployeeRequest request);

    /**
     * <b>description</b> :
     * <p>Deletes a skill from the specified digital employee.</p>
     * 
     * @param request the request parameters of DeleteDigitalEmployeeSkill  DeleteDigitalEmployeeSkillRequest
     * @return DeleteDigitalEmployeeSkillResponse
     */
    CompletableFuture<DeleteDigitalEmployeeSkillResponse> deleteDigitalEmployeeSkill(DeleteDigitalEmployeeSkillRequest request);

    /**
     * @param request the request parameters of DeleteDigitalEmployeeUmodelCommonSchemaRef  DeleteDigitalEmployeeUmodelCommonSchemaRefRequest
     * @return DeleteDigitalEmployeeUmodelCommonSchemaRefResponse
     */
    CompletableFuture<DeleteDigitalEmployeeUmodelCommonSchemaRefResponse> deleteDigitalEmployeeUmodelCommonSchemaRef(DeleteDigitalEmployeeUmodelCommonSchemaRefRequest request);

    /**
     * @param request the request parameters of DeleteMcpService  DeleteMcpServiceRequest
     * @return DeleteMcpServiceResponse
     */
    CompletableFuture<DeleteMcpServiceResponse> deleteMcpService(DeleteMcpServiceRequest request);

    /**
     * <b>description</b> :
     * <p>Deletes the specified mission and its associated scheduling configurations.</p>
     * 
     * @param request the request parameters of DeleteMission  DeleteMissionRequest
     * @return DeleteMissionResponse
     */
    CompletableFuture<DeleteMissionResponse> deleteMission(DeleteMissionRequest request);

    /**
     * <b>description</b> :
     * <p>Deletes an environment agent under a specified digital employee, dissociates the bound machines, and clears the associated extension configurations.</p>
     * 
     * @param request the request parameters of DeleteSatellite  DeleteSatelliteRequest
     * @return DeleteSatelliteResponse
     */
    CompletableFuture<DeleteSatelliteResponse> deleteSatellite(DeleteSatelliteRequest request);

    /**
     * <b>description</b> :
     * <p>Deletes the extension configuration and tool policies under a specified environment agent.</p>
     * 
     * @param request the request parameters of DeleteSatelliteExtension  DeleteSatelliteExtensionRequest
     * @return DeleteSatelliteExtensionResponse
     */
    CompletableFuture<DeleteSatelliteExtensionResponse> deleteSatelliteExtension(DeleteSatelliteExtensionRequest request);

    /**
     * <b>description</b> :
     * <p>This operation deletes a specified thread.</p>
     * 
     * @param request the request parameters of DeleteThread  DeleteThreadRequest
     * @return DeleteThreadResponse
     */
    CompletableFuture<DeleteThreadResponse> deleteThread(DeleteThreadRequest request);

    /**
     * <b>description</b> :
     * <p>Retrieves the tool list from a remote MCP service.</p>
     * 
     * @param request the request parameters of FetchRemoteMcpTools  FetchRemoteMcpToolsRequest
     * @return FetchRemoteMcpToolsResponse
     */
    CompletableFuture<FetchRemoteMcpToolsResponse> fetchRemoteMcpTools(FetchRemoteMcpToolsRequest request);

    /**
     * <b>description</b> :
     * <p>Temporarily connects to a private MCP server and reads the available tool catalog by using the specified connection parameters before saving the configuration.</p>
     * 
     * @param request the request parameters of FetchSatelliteExtensionTools  FetchSatelliteExtensionToolsRequest
     * @return FetchSatelliteExtensionToolsResponse
     */
    CompletableFuture<FetchSatelliteExtensionToolsResponse> fetchSatelliteExtensionTools(FetchSatelliteExtensionToolsRequest request);

    /**
     * <b>description</b> :
     * <p>Retrieves the content of an artifact.</p>
     * 
     * @param request the request parameters of GetArtifact  GetArtifactRequest
     * @return GetArtifactResponse
     */
    CompletableFuture<GetArtifactResponse> getArtifact(GetArtifactRequest request);

    /**
     * <b>description</b> :
     * <p>Retrieves the download URL for artifact content. This operation is suitable for large files.</p>
     * 
     * @param request the request parameters of GetArtifactDownloadUrl  GetArtifactDownloadUrlRequest
     * @return GetArtifactDownloadUrlResponse
     */
    CompletableFuture<GetArtifactDownloadUrlResponse> getArtifactDownloadUrl(GetArtifactDownloadUrlRequest request);

    /**
     * <b>description</b> :
     * <p>Retrieves a digital employee.</p>
     * 
     * @param request the request parameters of GetDigitalEmployee  GetDigitalEmployeeRequest
     * @return GetDigitalEmployeeResponse
     */
    CompletableFuture<GetDigitalEmployeeResponse> getDigitalEmployee(GetDigitalEmployeeRequest request);

    /**
     * <b>description</b> :
     * <p>Queries the entity data of a digital human.</p>
     * 
     * @param request the request parameters of GetDigitalEmployeeEntityData  GetDigitalEmployeeEntityDataRequest
     * @return GetDigitalEmployeeEntityDataResponse
     */
    CompletableFuture<GetDigitalEmployeeEntityDataResponse> getDigitalEmployeeEntityData(GetDigitalEmployeeEntityDataRequest request);

    /**
     * <b>description</b> :
     * <p>Retrieves the details of a skill.</p>
     * 
     * @param request the request parameters of GetDigitalEmployeeSkill  GetDigitalEmployeeSkillRequest
     * @return GetDigitalEmployeeSkillResponse
     */
    CompletableFuture<GetDigitalEmployeeSkillResponse> getDigitalEmployeeSkill(GetDigitalEmployeeSkillRequest request);

    /**
     * @param request the request parameters of GetDigitalEmployeeUmodel  GetDigitalEmployeeUmodelRequest
     * @return GetDigitalEmployeeUmodelResponse
     */
    CompletableFuture<GetDigitalEmployeeUmodelResponse> getDigitalEmployeeUmodel(GetDigitalEmployeeUmodelRequest request);

    /**
     * <b>description</b> :
     * <p>Queries the configuration of an MCP service.</p>
     * 
     * @param request the request parameters of GetMcpService  GetMcpServiceRequest
     * @return GetMcpServiceResponse
     */
    CompletableFuture<GetMcpServiceResponse> getMcpService(GetMcpServiceRequest request);

    /**
     * <b>description</b> :
     * <p>Queries the complete definition of a mission by its name, including the basic information, scheduling blueprint, runtime configuration, variables, and notification policies.</p>
     * 
     * @param request the request parameters of GetMission  GetMissionRequest
     * @return GetMissionResponse
     */
    CompletableFuture<GetMissionResponse> getMission(GetMissionRequest request);

    /**
     * <b>description</b> :
     * <p>Queries the configuration information and binding token of an environment agent under a specified digital worker.</p>
     * 
     * @param request the request parameters of GetSatellite  GetSatelliteRequest
     * @return GetSatelliteResponse
     */
    CompletableFuture<GetSatelliteResponse> getSatellite(GetSatelliteRequest request);

    /**
     * <b>description</b> :
     * <p>Queries the configuration information, synchronization status, and runtime reported tool catalog of a specified environment agent extension.</p>
     * 
     * @param request the request parameters of GetSatelliteExtension  GetSatelliteExtensionRequest
     * @return GetSatelliteExtensionResponse
     */
    CompletableFuture<GetSatelliteExtensionResponse> getSatelliteExtension(GetSatelliteExtensionRequest request);

    /**
     * <b>description</b> :
     * <p>Retrieves a session.</p>
     * 
     * @param request the request parameters of GetThread  GetThreadRequest
     * @return GetThreadResponse
     */
    CompletableFuture<GetThreadResponse> getThread(GetThreadRequest request);

    /**
     * <b>description</b> :
     * <p>Retrieves session data.</p>
     * 
     * @param request the request parameters of GetThreadData  GetThreadDataRequest
     * @return GetThreadDataResponse
     */
    CompletableFuture<GetThreadDataResponse> getThreadData(GetThreadDataRequest request);

    /**
     * <b>description</b> :
     * <p>Lists the artifacts.</p>
     * 
     * @param request the request parameters of ListArtifacts  ListArtifactsRequest
     * @return ListArtifactsResponse
     */
    CompletableFuture<ListArtifactsResponse> listArtifacts(ListArtifactsRequest request);

    /**
     * <b>description</b> :
     * <p>Lists historical versions of a skill.</p>
     * 
     * @param request the request parameters of ListDigitalEmployeeSkillVersions  ListDigitalEmployeeSkillVersionsRequest
     * @return ListDigitalEmployeeSkillVersionsResponse
     */
    CompletableFuture<ListDigitalEmployeeSkillVersionsResponse> listDigitalEmployeeSkillVersions(ListDigitalEmployeeSkillVersionsRequest request);

    /**
     * <b>description</b> :
     * <p>Lists skills.</p>
     * 
     * @param request the request parameters of ListDigitalEmployeeSkills  ListDigitalEmployeeSkillsRequest
     * @return ListDigitalEmployeeSkillsResponse
     */
    CompletableFuture<ListDigitalEmployeeSkillsResponse> listDigitalEmployeeSkills(ListDigitalEmployeeSkillsRequest request);

    /**
     * <b>description</b> :
     * <p>Lists digital employees.</p>
     * 
     * @param request the request parameters of ListDigitalEmployees  ListDigitalEmployeesRequest
     * @return ListDigitalEmployeesResponse
     */
    CompletableFuture<ListDigitalEmployeesResponse> listDigitalEmployees(ListDigitalEmployeesRequest request);

    /**
     * <b>description</b> :
     * <p>Queries the list of MCP services.</p>
     * 
     * @param request the request parameters of ListMcpServices  ListMcpServicesRequest
     * @return ListMcpServicesResponse
     */
    CompletableFuture<ListMcpServicesResponse> listMcpServices(ListMcpServicesRequest request);

    /**
     * <b>description</b> :
     * <p>Performs a paged query to list missions under the current account. Supports paging and filtering by digital employee name.</p>
     * 
     * @param request the request parameters of ListMissions  ListMissionsRequest
     * @return ListMissionsResponse
     */
    CompletableFuture<ListMissionsResponse> listMissions(ListMissionsRequest request);

    /**
     * <b>description</b> :
     * <p>Queries the configurations, synchronization progress, and running statuses of all extensions under a specified environment agent.</p>
     * 
     * @param request the request parameters of ListSatelliteExtensions  ListSatelliteExtensionsRequest
     * @return ListSatelliteExtensionsResponse
     */
    CompletableFuture<ListSatelliteExtensionsResponse> listSatelliteExtensions(ListSatelliteExtensionsRequest request);

    /**
     * <b>description</b> :
     * <p>Queries the information, capabilities, and online status of the machines bound to a specified environment agent.</p>
     * 
     * @param request the request parameters of ListSatelliteMachines  ListSatelliteMachinesRequest
     * @return ListSatelliteMachinesResponse
     */
    CompletableFuture<ListSatelliteMachinesResponse> listSatelliteMachines(ListSatelliteMachinesRequest request);

    /**
     * <b>description</b> :
     * <p>Performs a paged query to list the satellites for a specified digital employee. The list response does not return bound tokens.</p>
     * 
     * @param request the request parameters of ListSatellites  ListSatellitesRequest
     * @return ListSatellitesResponse
     */
    CompletableFuture<ListSatellitesResponse> listSatellites(ListSatellitesRequest request);

    /**
     * <b>description</b> :
     * <p>Performs a paging query for tasks under a specified mission. Supports filtering by blueprint ID, task status, and trigger time range, and summarizes the number of tasks by status. Tasks are returned in descending order of trigger time.</p>
     * 
     * @param request the request parameters of ListTasks  ListTasksRequest
     * @return ListTasksResponse
     */
    CompletableFuture<ListTasksResponse> listTasks(ListTasksRequest request);

    /**
     * <b>description</b> :
     * <p>Lists sessions.</p>
     * 
     * @param request the request parameters of ListThreads  ListThreadsRequest
     * @return ListThreadsResponse
     */
    CompletableFuture<ListThreadsResponse> listThreads(ListThreadsRequest request);

    /**
     * <b>description</b> :
     * <p>Notifies the machine to immediately reconnect to the specified environment agent extension, refresh the tool catalog, and report the latest status.</p>
     * 
     * @param request the request parameters of RecheckSatelliteExtension  RecheckSatelliteExtensionRequest
     * @return RecheckSatelliteExtensionResponse
     */
    CompletableFuture<RecheckSatelliteExtensionResponse> recheckSatelliteExtension(RecheckSatelliteExtensionRequest request);

    /**
     * <b>description</b> :
     * <p>Immediately triggers a task execution for an enabled blueprint under the specified Mission and returns the generated session ID and task ID.</p>
     * 
     * @param request the request parameters of RunMissionTask  RunMissionTaskRequest
     * @return RunMissionTaskResponse
     */
    CompletableFuture<RunMissionTaskResponse> runMissionTask(RunMissionTaskRequest request);

    /**
     * <b>description</b> :
     * <p>Dissociates a specified machine from an environment agent.</p>
     * 
     * @param request the request parameters of UnbindSatelliteMachine  UnbindSatelliteMachineRequest
     * @return UnbindSatelliteMachineResponse
     */
    CompletableFuture<UnbindSatelliteMachineResponse> unbindSatelliteMachine(UnbindSatelliteMachineRequest request);

    /**
     * <b>description</b> :
     * <p>Updates a digital employee.</p>
     * 
     * @param request the request parameters of UpdateDigitalEmployee  UpdateDigitalEmployeeRequest
     * @return UpdateDigitalEmployeeResponse
     */
    CompletableFuture<UpdateDigitalEmployeeResponse> updateDigitalEmployee(UpdateDigitalEmployeeRequest request);

    /**
     * <b>description</b> :
     * <p>This operation updates a skill for a specified digital employee.</p>
     * 
     * @param request the request parameters of UpdateDigitalEmployeeSkill  UpdateDigitalEmployeeSkillRequest
     * @return UpdateDigitalEmployeeSkillResponse
     */
    CompletableFuture<UpdateDigitalEmployeeSkillResponse> updateDigitalEmployeeSkill(UpdateDigitalEmployeeSkillRequest request);

    /**
     * @param request the request parameters of UpdateDigitalEmployeeUmodel  UpdateDigitalEmployeeUmodelRequest
     * @return UpdateDigitalEmployeeUmodelResponse
     */
    CompletableFuture<UpdateDigitalEmployeeUmodelResponse> updateDigitalEmployeeUmodel(UpdateDigitalEmployeeUmodelRequest request);

    /**
     * <b>description</b> :
     * <p>Updates the configuration of an MCP service.</p>
     * 
     * @param request the request parameters of UpdateMcpService  UpdateMcpServiceRequest
     * @return UpdateMcpServiceResponse
     */
    CompletableFuture<UpdateMcpServiceResponse> updateMcpService(UpdateMcpServiceRequest request);

    /**
     * <b>description</b> :
     * <p>Updates the display name, description, enablement status, scheduling blueprint, runtime configuration, and notification configuration of a specified mission. Top-level configuration objects and subfields under configuration that are not provided retain their original values. The digitalEmployeeName and variables fields cannot be modified.</p>
     * 
     * @param request the request parameters of UpdateMission  UpdateMissionRequest
     * @return UpdateMissionResponse
     */
    CompletableFuture<UpdateMissionResponse> updateMission(UpdateMissionRequest request);

    /**
     * <b>description</b> :
     * <p>Modifies the name or description of a specified environment agent. Fields that are not specified remain unchanged.</p>
     * 
     * @param request the request parameters of UpdateSatellite  UpdateSatelliteRequest
     * @return UpdateSatelliteResponse
     */
    CompletableFuture<UpdateSatelliteResponse> updateSatellite(UpdateSatelliteRequest request);

    /**
     * <b>description</b> :
     * <p>Replaces the entire configuration and tool policies of a specified satellite extension. Optional fields that are not provided are restored to their default values.</p>
     * 
     * @param request the request parameters of UpdateSatelliteExtension  UpdateSatelliteExtensionRequest
     * @return UpdateSatelliteExtensionResponse
     */
    CompletableFuture<UpdateSatelliteExtensionResponse> updateSatelliteExtension(UpdateSatelliteExtensionRequest request);

    /**
     * <b>description</b> :
     * <p>Updates a session.</p>
     * 
     * @param request the request parameters of UpdateThread  UpdateThreadRequest
     * @return UpdateThreadResponse
     */
    CompletableFuture<UpdateThreadResponse> updateThread(UpdateThreadRequest request);

    /**
     * @param request the request parameters of UpsertDigitalEmployeeUmodelCommonSchemaRef  UpsertDigitalEmployeeUmodelCommonSchemaRefRequest
     * @return UpsertDigitalEmployeeUmodelCommonSchemaRefResponse
     */
    CompletableFuture<UpsertDigitalEmployeeUmodelCommonSchemaRefResponse> upsertDigitalEmployeeUmodelCommonSchemaRef(UpsertDigitalEmployeeUmodelCommonSchemaRefRequest request);

}
