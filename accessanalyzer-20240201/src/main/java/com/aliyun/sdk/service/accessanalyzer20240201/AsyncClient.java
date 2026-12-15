// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.accessanalyzer20240201;

import com.aliyun.core.utils.SdkAutoCloseable;
import com.aliyun.sdk.service.accessanalyzer20240201.models.*;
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
     * @param request the request parameters of ApplyArchiveRule  ApplyArchiveRuleRequest
     * @return ApplyArchiveRuleResponse
     */
    CompletableFuture<ApplyArchiveRuleResponse> applyArchiveRule(ApplyArchiveRuleRequest request);

    /**
     * @param request the request parameters of CreateAnalyzer  CreateAnalyzerRequest
     * @return CreateAnalyzerResponse
     */
    CompletableFuture<CreateAnalyzerResponse> createAnalyzer(CreateAnalyzerRequest request);

    /**
     * <b>description</b> :
     * <p>Note: The Filter field does not support Status as a filter key. You can create a maximum of 100 archive rules for each analyzer.</p>
     * 
     * @param request the request parameters of CreateArchiveRule  CreateArchiveRuleRequest
     * @return CreateArchiveRuleResponse
     */
    CompletableFuture<CreateArchiveRuleResponse> createArchiveRule(CreateArchiveRuleRequest request);

    /**
     * @param request the request parameters of DeleteAnalyzer  DeleteAnalyzerRequest
     * @return DeleteAnalyzerResponse
     */
    CompletableFuture<DeleteAnalyzerResponse> deleteAnalyzer(DeleteAnalyzerRequest request);

    /**
     * @param request the request parameters of DeleteArchiveRule  DeleteArchiveRuleRequest
     * @return DeleteArchiveRuleResponse
     */
    CompletableFuture<DeleteArchiveRuleResponse> deleteArchiveRule(DeleteArchiveRuleRequest request);

    /**
     * @param request the request parameters of GenerateFindingRecommendation  GenerateFindingRecommendationRequest
     * @return GenerateFindingRecommendationResponse
     */
    CompletableFuture<GenerateFindingRecommendationResponse> generateFindingRecommendation(GenerateFindingRecommendationRequest request);

    /**
     * @param request the request parameters of GetAnalyzedResource  GetAnalyzedResourceRequest
     * @return GetAnalyzedResourceResponse
     */
    CompletableFuture<GetAnalyzedResourceResponse> getAnalyzedResource(GetAnalyzedResourceRequest request);

    /**
     * @param request the request parameters of GetAnalyzer  GetAnalyzerRequest
     * @return GetAnalyzerResponse
     */
    CompletableFuture<GetAnalyzerResponse> getAnalyzer(GetAnalyzerRequest request);

    /**
     * @param request the request parameters of GetArchiveRule  GetArchiveRuleRequest
     * @return GetArchiveRuleResponse
     */
    CompletableFuture<GetArchiveRuleResponse> getArchiveRule(GetArchiveRuleRequest request);

    /**
     * @param request the request parameters of GetFinding  GetFindingRequest
     * @return GetFindingResponse
     */
    CompletableFuture<GetFindingResponse> getFinding(GetFindingRequest request);

    /**
     * @param request the request parameters of GetFindingRecommendation  GetFindingRecommendationRequest
     * @return GetFindingRecommendationResponse
     */
    CompletableFuture<GetFindingRecommendationResponse> getFindingRecommendation(GetFindingRecommendationRequest request);

    /**
     * @param request the request parameters of GetFindingsStatistics  GetFindingsStatisticsRequest
     * @return GetFindingsStatisticsResponse
     */
    CompletableFuture<GetFindingsStatisticsResponse> getFindingsStatistics(GetFindingsStatisticsRequest request);

    /**
     * @param request the request parameters of ListAnalyzedResources  ListAnalyzedResourcesRequest
     * @return ListAnalyzedResourcesResponse
     */
    CompletableFuture<ListAnalyzedResourcesResponse> listAnalyzedResources(ListAnalyzedResourcesRequest request);

    /**
     * @param request the request parameters of ListAnalyzers  ListAnalyzersRequest
     * @return ListAnalyzersResponse
     */
    CompletableFuture<ListAnalyzersResponse> listAnalyzers(ListAnalyzersRequest request);

    /**
     * @param request the request parameters of ListArchiveRules  ListArchiveRulesRequest
     * @return ListArchiveRulesResponse
     */
    CompletableFuture<ListArchiveRulesResponse> listArchiveRules(ListArchiveRulesRequest request);

    /**
     * @param request the request parameters of ListFindings  ListFindingsRequest
     * @return ListFindingsResponse
     */
    CompletableFuture<ListFindingsResponse> listFindings(ListFindingsRequest request);

    /**
     * @param request the request parameters of StartResourceScan  StartResourceScanRequest
     * @return StartResourceScanResponse
     */
    CompletableFuture<StartResourceScanResponse> startResourceScan(StartResourceScanRequest request);

    /**
     * @param request the request parameters of UpdateArchiveRule  UpdateArchiveRuleRequest
     * @return UpdateArchiveRuleResponse
     */
    CompletableFuture<UpdateArchiveRuleResponse> updateArchiveRule(UpdateArchiveRuleRequest request);

    /**
     * @param request the request parameters of UpdateFindings  UpdateFindingsRequest
     * @return UpdateFindingsResponse
     */
    CompletableFuture<UpdateFindingsResponse> updateFindings(UpdateFindingsRequest request);

    /**
     * @param request the request parameters of ValidatePolicy  ValidatePolicyRequest
     * @return ValidatePolicyResponse
     */
    CompletableFuture<ValidatePolicyResponse> validatePolicy(ValidatePolicyRequest request);

}
