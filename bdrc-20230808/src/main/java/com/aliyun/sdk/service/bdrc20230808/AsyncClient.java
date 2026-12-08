// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.bdrc20230808;

import com.aliyun.core.utils.SdkAutoCloseable;
import com.aliyun.sdk.service.bdrc20230808.models.*;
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
     * @param request the request parameters of ArchiveAgentSession  ArchiveAgentSessionRequest
     * @return ArchiveAgentSessionResponse
     */
    CompletableFuture<ArchiveAgentSessionResponse> archiveAgentSession(ArchiveAgentSessionRequest request);

    /**
     * @param request the request parameters of CheckRules  CheckRulesRequest
     * @return CheckRulesResponse
     */
    CompletableFuture<CheckRulesResponse> checkRules(CheckRulesRequest request);

    /**
     * @param request the request parameters of CloseBdrcService  CloseBdrcServiceRequest
     * @return CloseBdrcServiceResponse
     */
    CompletableFuture<CloseBdrcServiceResponse> closeBdrcService(CloseBdrcServiceRequest request);

    /**
     * @param request the request parameters of CreateAgentSession  CreateAgentSessionRequest
     * @return CreateAgentSessionResponse
     */
    CompletableFuture<CreateAgentSessionResponse> createAgentSession(CreateAgentSessionRequest request);

    /**
     * @param request the request parameters of CreateProtectionPolicy  CreateProtectionPolicyRequest
     * @return CreateProtectionPolicyResponse
     */
    CompletableFuture<CreateProtectionPolicyResponse> createProtectionPolicy(CreateProtectionPolicyRequest request);

    /**
     * @param request the request parameters of CreateResourceCategory  CreateResourceCategoryRequest
     * @return CreateResourceCategoryResponse
     */
    CompletableFuture<CreateResourceCategoryResponse> createResourceCategory(CreateResourceCategoryRequest request);

    /**
     * @param request the request parameters of DeleteAgentSession  DeleteAgentSessionRequest
     * @return DeleteAgentSessionResponse
     */
    CompletableFuture<DeleteAgentSessionResponse> deleteAgentSession(DeleteAgentSessionRequest request);

    /**
     * @param request the request parameters of DeleteProtectionPolicy  DeleteProtectionPolicyRequest
     * @return DeleteProtectionPolicyResponse
     */
    CompletableFuture<DeleteProtectionPolicyResponse> deleteProtectionPolicy(DeleteProtectionPolicyRequest request);

    /**
     * @param request the request parameters of DeleteResourceCategory  DeleteResourceCategoryRequest
     * @return DeleteResourceCategoryResponse
     */
    CompletableFuture<DeleteResourceCategoryResponse> deleteResourceCategory(DeleteResourceCategoryRequest request);

    /**
     * @param request the request parameters of DescribeCheckDetails  DescribeCheckDetailsRequest
     * @return DescribeCheckDetailsResponse
     */
    CompletableFuture<DescribeCheckDetailsResponse> describeCheckDetails(DescribeCheckDetailsRequest request);

    /**
     * @param request the request parameters of DescribeProductDataRedundancyTypeStat  DescribeProductDataRedundancyTypeStatRequest
     * @return DescribeProductDataRedundancyTypeStatResponse
     */
    CompletableFuture<DescribeProductDataRedundancyTypeStatResponse> describeProductDataRedundancyTypeStat(DescribeProductDataRedundancyTypeStatRequest request);

    /**
     * @param request the request parameters of DescribeProducts  DescribeProductsRequest
     * @return DescribeProductsResponse
     */
    CompletableFuture<DescribeProductsResponse> describeProducts(DescribeProductsRequest request);

    /**
     * <b>description</b> :
     * <p>BDRC is a centralized service. This operation is used for features that are related to specific regions.</p>
     * 
     * @param request the request parameters of DescribeRegions  DescribeRegionsRequest
     * @return DescribeRegionsResponse
     */
    CompletableFuture<DescribeRegionsResponse> describeRegions(DescribeRegionsRequest request);

    /**
     * @param request the request parameters of DescribeResources  DescribeResourcesRequest
     * @return DescribeResourcesResponse
     */
    CompletableFuture<DescribeResourcesResponse> describeResources(DescribeResourcesRequest request);

    /**
     * @param request the request parameters of DescribeRules  DescribeRulesRequest
     * @return DescribeRulesResponse
     */
    CompletableFuture<DescribeRulesResponse> describeRules(DescribeRulesRequest request);

    /**
     * @param request the request parameters of DescribeTask  DescribeTaskRequest
     * @return DescribeTaskResponse
     */
    CompletableFuture<DescribeTaskResponse> describeTask(DescribeTaskRequest request);

    /**
     * @param request the request parameters of DescribeTasks  DescribeTasksRequest
     * @return DescribeTasksResponse
     */
    CompletableFuture<DescribeTasksResponse> describeTasks(DescribeTasksRequest request);

    /**
     * @param request the request parameters of DescribeTopRiskyResources  DescribeTopRiskyResourcesRequest
     * @return DescribeTopRiskyResourcesResponse
     */
    CompletableFuture<DescribeTopRiskyResourcesResponse> describeTopRiskyResources(DescribeTopRiskyResourcesRequest request);

    /**
     * @param request the request parameters of DisableCheckProduct  DisableCheckProductRequest
     * @return DisableCheckProductResponse
     */
    CompletableFuture<DisableCheckProductResponse> disableCheckProduct(DisableCheckProductRequest request);

    /**
     * @param request the request parameters of DisableCheckResource  DisableCheckResourceRequest
     * @return DisableCheckResourceResponse
     */
    CompletableFuture<DisableCheckResourceResponse> disableCheckResource(DisableCheckResourceRequest request);

    /**
     * @param request the request parameters of EnableCheckProduct  EnableCheckProductRequest
     * @return EnableCheckProductResponse
     */
    CompletableFuture<EnableCheckProductResponse> enableCheckProduct(EnableCheckProductRequest request);

    /**
     * @param request the request parameters of EnableCheckResource  EnableCheckResourceRequest
     * @return EnableCheckResourceResponse
     */
    CompletableFuture<EnableCheckResourceResponse> enableCheckResource(EnableCheckResourceRequest request);

    /**
     * @param request the request parameters of EnableCrossAccountManagement  EnableCrossAccountManagementRequest
     * @return EnableCrossAccountManagementResponse
     */
    CompletableFuture<EnableCrossAccountManagementResponse> enableCrossAccountManagement(EnableCrossAccountManagementRequest request);

    /**
     * @param request the request parameters of GenerateAgentFileDownloadLink  GenerateAgentFileDownloadLinkRequest
     * @return GenerateAgentFileDownloadLinkResponse
     */
    CompletableFuture<GenerateAgentFileDownloadLinkResponse> generateAgentFileDownloadLink(GenerateAgentFileDownloadLinkRequest request);

    /**
     * @param request the request parameters of GetAgentSession  GetAgentSessionRequest
     * @return GetAgentSessionResponse
     */
    CompletableFuture<GetAgentSessionResponse> getAgentSession(GetAgentSessionRequest request);

    /**
     * @param request the request parameters of GetBdrcAgentService  GetBdrcAgentServiceRequest
     * @return GetBdrcAgentServiceResponse
     */
    CompletableFuture<GetBdrcAgentServiceResponse> getBdrcAgentService(GetBdrcAgentServiceRequest request);

    /**
     * @param request the request parameters of GetBdrcService  GetBdrcServiceRequest
     * @return GetBdrcServiceResponse
     */
    CompletableFuture<GetBdrcServiceResponse> getBdrcService(GetBdrcServiceRequest request);

    /**
     * @param request the request parameters of GetMessage  GetMessageRequest
     * @return GetMessageResponse
     */
    CompletableFuture<GetMessageResponse> getMessage(GetMessageRequest request);

    /**
     * @param request the request parameters of GetProtectionPolicy  GetProtectionPolicyRequest
     * @return GetProtectionPolicyResponse
     */
    CompletableFuture<GetProtectionPolicyResponse> getProtectionPolicy(GetProtectionPolicyRequest request);

    /**
     * @param request the request parameters of GetResourceCategory  GetResourceCategoryRequest
     * @return GetResourceCategoryResponse
     */
    CompletableFuture<GetResourceCategoryResponse> getResourceCategory(GetResourceCategoryRequest request);

    /**
     * @param request the request parameters of InterruptAgentSession  InterruptAgentSessionRequest
     * @return InterruptAgentSessionResponse
     */
    CompletableFuture<InterruptAgentSessionResponse> interruptAgentSession(InterruptAgentSessionRequest request);

    /**
     * @param request the request parameters of ListAgentEvents  ListAgentEventsRequest
     * @return ListAgentEventsResponse
     */
    CompletableFuture<ListAgentEventsResponse> listAgentEvents(ListAgentEventsRequest request);

    /**
     * @param request the request parameters of ListAgentSessions  ListAgentSessionsRequest
     * @return ListAgentSessionsResponse
     */
    CompletableFuture<ListAgentSessionsResponse> listAgentSessions(ListAgentSessionsRequest request);

    /**
     * @param request the request parameters of ListAgentSkills  ListAgentSkillsRequest
     * @return ListAgentSkillsResponse
     */
    CompletableFuture<ListAgentSkillsResponse> listAgentSkills(ListAgentSkillsRequest request);

    /**
     * @param request the request parameters of ListCrossAccounts  ListCrossAccountsRequest
     * @return ListCrossAccountsResponse
     */
    CompletableFuture<ListCrossAccountsResponse> listCrossAccounts(ListCrossAccountsRequest request);

    /**
     * @param request the request parameters of ListMessages  ListMessagesRequest
     * @return ListMessagesResponse
     */
    CompletableFuture<ListMessagesResponse> listMessages(ListMessagesRequest request);

    /**
     * @param request the request parameters of ListProtectionPolicies  ListProtectionPoliciesRequest
     * @return ListProtectionPoliciesResponse
     */
    CompletableFuture<ListProtectionPoliciesResponse> listProtectionPolicies(ListProtectionPoliciesRequest request);

    /**
     * @param request the request parameters of ListProtectionPolicyApplications  ListProtectionPolicyApplicationsRequest
     * @return ListProtectionPolicyApplicationsResponse
     */
    CompletableFuture<ListProtectionPolicyApplicationsResponse> listProtectionPolicyApplications(ListProtectionPolicyApplicationsRequest request);

    /**
     * @param request the request parameters of ListResourceCategories  ListResourceCategoriesRequest
     * @return ListResourceCategoriesResponse
     */
    CompletableFuture<ListResourceCategoriesResponse> listResourceCategories(ListResourceCategoriesRequest request);

    /**
     * @param request the request parameters of OpenBdrcAgentService  OpenBdrcAgentServiceRequest
     * @return OpenBdrcAgentServiceResponse
     */
    CompletableFuture<OpenBdrcAgentServiceResponse> openBdrcAgentService(OpenBdrcAgentServiceRequest request);

    /**
     * @param request the request parameters of OpenBdrcService  OpenBdrcServiceRequest
     * @return OpenBdrcServiceResponse
     */
    CompletableFuture<OpenBdrcServiceResponse> openBdrcService(OpenBdrcServiceRequest request);

    /**
     * @param request the request parameters of PrecheckResourceCount  PrecheckResourceCountRequest
     * @return PrecheckResourceCountResponse
     */
    CompletableFuture<PrecheckResourceCountResponse> precheckResourceCount(PrecheckResourceCountRequest request);

    /**
     * @param request the request parameters of SendAgentMessage  SendAgentMessageRequest
     * @return SendAgentMessageResponse
     */
    CompletableFuture<SendAgentMessageResponse> sendAgentMessage(SendAgentMessageRequest request);

    /**
     * @param request the request parameters of StreamAgentEvents  StreamAgentEventsRequest
     * @return StreamAgentEventsResponse
     */
    CompletableFuture<StreamAgentEventsResponse> streamAgentEvents(StreamAgentEventsRequest request);

<ReturnT> CompletableFuture<ReturnT> streamAgentEventsWithAsyncResponseHandler(StreamAgentEventsRequest request, AsyncResponseHandler<StreamAgentEventsResponse, ReturnT> responseHandler);

    ResponseIterable<StreamAgentEventsResponseBody> streamAgentEventsWithResponseIterable(StreamAgentEventsRequest request);

    /**
     * @param request the request parameters of SubmitAgentToolResult  SubmitAgentToolResultRequest
     * @return SubmitAgentToolResultResponse
     */
    CompletableFuture<SubmitAgentToolResultResponse> submitAgentToolResult(SubmitAgentToolResultRequest request);

    /**
     * @param request the request parameters of UpdateAgentSession  UpdateAgentSessionRequest
     * @return UpdateAgentSessionResponse
     */
    CompletableFuture<UpdateAgentSessionResponse> updateAgentSession(UpdateAgentSessionRequest request);

    /**
     * @param request the request parameters of UpdateCrossAccounts  UpdateCrossAccountsRequest
     * @return UpdateCrossAccountsResponse
     */
    CompletableFuture<UpdateCrossAccountsResponse> updateCrossAccounts(UpdateCrossAccountsRequest request);

    /**
     * @param request the request parameters of UpdateProtectionPolicy  UpdateProtectionPolicyRequest
     * @return UpdateProtectionPolicyResponse
     */
    CompletableFuture<UpdateProtectionPolicyResponse> updateProtectionPolicy(UpdateProtectionPolicyRequest request);

    /**
     * @param request the request parameters of UpdateResourceCategory  UpdateResourceCategoryRequest
     * @return UpdateResourceCategoryResponse
     */
    CompletableFuture<UpdateResourceCategoryResponse> updateResourceCategory(UpdateResourceCategoryRequest request);

    /**
     * @param request the request parameters of UpdateResources  UpdateResourcesRequest
     * @return UpdateResourcesResponse
     */
    CompletableFuture<UpdateResourcesResponse> updateResources(UpdateResourcesRequest request);

}
