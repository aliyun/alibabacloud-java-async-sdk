// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.dtsai20260401;

import com.aliyun.core.utils.SdkAutoCloseable;
import com.aliyun.sdk.service.dtsai20260401.models.*;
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
     * @param request the request parameters of AuthorizeFileUpload  AuthorizeFileUploadRequest
     * @return AuthorizeFileUploadResponse
     */
    CompletableFuture<AuthorizeFileUploadResponse> authorizeFileUpload(AuthorizeFileUploadRequest request);

    /**
     * <b>description</b> :
     * <ul>
     * <li>Region: Only the China (Beijing) region is supported.</li>
     * <li>Billing: Free to use during the public preview. No fees are charged.</li>
     * <li>Call the DescribeDocParserJobResult operation to retrieve the parsing result of a document parsing task. Call this operation only after the DescribeDocParserJobStatus operation returns success for the Status parameter. The task result is retained for 72 hours and cannot be retrieved after it expires.</li>
     * </ul>
     * 
     * @param request the request parameters of DescribeDocParserJobResult  DescribeDocParserJobResultRequest
     * @return DescribeDocParserJobResultResponse
     */
    CompletableFuture<DescribeDocParserJobResultResponse> describeDocParserJobResult(DescribeDocParserJobResultRequest request);

    /**
     * <b>description</b> :
     * <ul>
     * <li>Region: Only China (Beijing) is supported.</li>
     * <li>Billing: Free of charge during the public preview.</li>
     * </ul>
     * 
     * @param request the request parameters of DescribeDocParserJobStatus  DescribeDocParserJobStatusRequest
     * @return DescribeDocParserJobStatusResponse
     */
    CompletableFuture<DescribeDocParserJobStatusResponse> describeDocParserJobStatus(DescribeDocParserJobStatusRequest request);

    /**
     * <b>description</b> :
     * <ul>
     * <li>Region: Supported regions are China (Beijing) (<code>cn-beijing</code>) and Hong Kong (China) (<code>cn-hongkong</code>).</li>
     * <li>Billing: This feature is free of charge during the public preview.
     * General notes:</li>
     * <li>WebFetch and WebSearch are AI-based automated information retrieval tools. Search keywords, target web pages, and content extraction results are automatically generated and processed by DTS based on your instructions. There may be misinterpretations, omissions, or errors. </li>
     * <li>The information returned by these two features is sourced from third-party public networks. DTS does not verify, review, or endorse this information. The content does not represent the views or positions of DTS. The original sources are responsible for its authenticity, accuracy, completeness, timeliness, and legality. </li>
     * <li>DTS makes no express or implied warranties regarding the accuracy, completeness, timeliness, legality, security, or fitness for a particular purpose of the search and collection results. DTS also does not guarantee that the service will always be available, uninterrupted, or error-free. </li>
     * <li>You must independently assess and assume the risks of using the results. Before using the results for decision-making, citation, external publication, commercial use, or other scenarios, verify the content and comply with relevant laws, regulations, and the terms and intellectual property requirements of third-party websites. You are solely responsible for any losses or disputes arising from the use of the results.</li>
     * <li>The results do not constitute professional advice or recommendations in legal, medical, financial, investment, or other professional fields. For important matters, consult qualified professionals.</li>
     * </ul>
     * 
     * @param request the request parameters of WebFetch  WebFetchRequest
     * @return WebFetchResponse
     */
    CompletableFuture<WebFetchResponse> webFetch(WebFetchRequest request);

    /**
     * <b>description</b> :
     * <ul>
     * <li>Region: Supports China North 2 (Beijing, <code>cn-beijing</code>) and Hong Kong (China) (<code>cn-hongkong</code>).</li>
     * <li>Billing: Free during the public preview. No fees are charged.</li>
     * <li>SLA: This feature is not covered by the DTS Service-Level Agreement (SLA).
     * General notes:</li>
     * <li>WebFetch and WebSearch are AI-based automated information retrieval tools. Search keywords, target web pages, and content extraction results are automatically generated and processed by DTS based on your instructions. Misunderstandings, omissions, or errors may occur. </li>
     * <li>The information returned by both features originates from third-party public networks. DTS does not verify, review, or endorse this information. The content does not represent the views or positions of DTS. The original sources are responsible for its authenticity, accuracy, completeness, timeliness, and legality. </li>
     * <li>DTS makes no express or implied warranties regarding the accuracy, completeness, timeliness, legality, security, or fitness for a particular purpose of the search and collection results. DTS also does not guarantee that the service will always be available, uninterrupted, or error-free. </li>
     * <li>You must evaluate and bear the risks of using the results. Before using the results for decision-making, citation, public release, commercial use, or other scenarios, verify the content and comply with relevant laws, regulations, and the terms and intellectual property requirements of third-party websites. You are solely responsible for any losses or disputes arising from the use of the results.</li>
     * <li>The results do not constitute professional advice in legal, medical, financial, investment, or other fields. For important matters, consult qualified professionals.</li>
     * </ul>
     * 
     * @param request the request parameters of WebSearch  WebSearchRequest
     * @return WebSearchResponse
     */
    CompletableFuture<WebSearchResponse> webSearch(WebSearchRequest request);

}
