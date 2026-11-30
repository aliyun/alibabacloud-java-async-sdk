// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.qweneduaisuite20261102;

import com.aliyun.core.utils.SdkAutoCloseable;
import com.aliyun.sdk.service.qweneduaisuite20261102.models.*;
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
     * <h2>Request description</h2>
     * <ul>
     * <li>This operation activates the Qwen Learning AI Suite capability for the current Alibaba Cloud account.</li>
     * <li>You must call this operation first and wait until <code>ACTIVE</code> is returned before you can call business API operations such as problem solving and grading.</li>
     * </ul>
     * <h3>Important notes</h3>
     * <ul>
     * <li>This operation can be called by Alibaba Cloud accounts and RAM users.</li>
     * <li>When a RAM user calls this operation, make sure that the RAM user has the required RAM permissions. The service is activated for the Alibaba Cloud account to which the RAM user belongs.</li>
     * <li>This operation is idempotent based on the Alibaba Cloud account ID. Repeated calls do not result in multiple activations.</li>
     * </ul>
     * 
     * @param request the request parameters of ActivateQwenEduApi  ActivateQwenEduApiRequest
     * @return ActivateQwenEduApiResponse
     */
    CompletableFuture<ActivateQwenEduApiResponse> activateQwenEduApi(ActivateQwenEduApiRequest request);

    /**
     * <b>description</b> :
     * <h2>Request description</h2>
     * <ul>
     * <li>This operation is used to submit a homework image to the server for question segmentation, recognition, and grading.</li>
     * <li>You can submit the image by using imageBase64 or imageUrl. imageBase64 takes precedence.</li>
     * <li>The optional parameter dewarp specifies whether to correct the image distortion. Default value: true.</li>
     * <li>Provide requestId to facilitate troubleshooting and reconciliation.</li>
     * <li>Image size limit: The Base64-encoded image cannot exceed 15 MB.</li>
     * <li>All requests and responses use the JSON format.</li>
     * </ul>
     * 
     * @param request the request parameters of CreateEduHomeworkCorrectSubmit  CreateEduHomeworkCorrectSubmitRequest
     * @return CreateEduHomeworkCorrectSubmitResponse
     */
    CompletableFuture<CreateEduHomeworkCorrectSubmitResponse> createEduHomeworkCorrectSubmit(CreateEduHomeworkCorrectSubmitRequest request);

    /**
     * <b>description</b> :
     * <h2>Request instructions</h2>
     * <ul>
     * <li>This operation retrieves problem-solving results by using the URL or Base64 encoding of a problem image.</li>
     * <li>Only a single image is supported per request, and the image format must be JPG, JPEG, or PNG.</li>
     * <li>The image must be clear and complete. Avoid tilted, obscured, or irrelevant content.</li>
     * <li>Each request can process only one image. Multi-image or plain text requests are not supported.</li>
     * <li>The recommended image size is up to 1 MB, with a maximum limit of 10 MB. The width and height of the image must not exceed 8,000 pixels, and the total number of pixels must not exceed 2.6 million.</li>
     * <li>You must use HTTPS to call the API operation and provide image URLs.</li>
     * <li>The user_id must be an anonymized identifier. Do not pass direct identity information such as names or phone numbers.</li>
     * <li>This operation uses the HTTP POST method combined with Server-Sent Events (SSE) streaming response technology. The client must read the response event by event and must not wait for the connection to close before reading the entire response.</li>
     * <li>A successful response returns the problem-solving process progressively through a series of message events and ends with a complete event. If an error occurs, an error event is sent.</li>
     * <li>For retryable errors such as TOO_MANY_ACTIVE_STREAMS, use an exponential backoff strategy to retry the request.</li>
     * <li>The client must set a reasonable timeout period of at least 3 minutes and ensure that the proxy layer does not cache SSE responses.</li>
     * </ul>
     * 
     * @param request the request parameters of CreateEduProblemSolve  CreateEduProblemSolveRequest
     * @return CreateEduProblemSolveResponse
     */
    CompletableFuture<CreateEduProblemSolveResponse> createEduProblemSolve(CreateEduProblemSolveRequest request);

    ResponseIterable<CreateEduProblemSolveResponseBody> createEduProblemSolveWithResponseIterable(CreateEduProblemSolveRequest request);

    /**
     * <b>description</b> :
     * <h2>Request description</h2>
     * <ul>
     * <li>This operation queries the status and detailed results of single-page job grading by using the taskId returned when the node is submitted.</li>
     * <li>The caller must poll this operation at an interval of 1 to 2 seconds until the node status changes to success or failed.</li>
     * <li>When the node status is success, the response contains complete grading information, including question recognition, grading conclusions, corrected images, and rendering.</li>
     * <li>If the node fails and the status is failed, check the message field in the response or the specific fault information in data.</li>
     * <li>All requests and responses use the JSON format.</li>
     * </ul>
     * 
     * @param request the request parameters of GetEduHomeworkCorrectionResult  GetEduHomeworkCorrectionResultRequest
     * @return GetEduHomeworkCorrectionResultResponse
     */
    CompletableFuture<GetEduHomeworkCorrectionResultResponse> getEduHomeworkCorrectionResult(GetEduHomeworkCorrectionResultRequest request);

    /**
     * <b>description</b> :
     * <h2>Operation description</h2>
     * <p>This operation queries whether a specified Alibaba Cloud account or RAM user has successfully activated the Qwen Learning AI suite. Before you call any business API operations, you must use this operation to confirm that the service status is <code>ACTIVE</code>. If the service is not activated, perform the corresponding operations based on the returned status information, such as waiting for a period of time and retrying.</p>
     * <h3>Precautions</h3>
     * <ul>
     * <li>This operation supports calls from Alibaba Cloud accounts and RAM users.</li>
     * <li>When a RAM user calls this operation, make sure that the RAM user has the required permissions. The service is activated for the Alibaba Cloud account to which the RAM user belongs.</li>
     * <li>This operation is idempotent based on the Alibaba Cloud account ID. Repeated calls do not result in multiple activations.</li>
     * <li>When the status is <code>ACTIVATING</code>, query again after the time interval recommended by the <code>retry_after_seconds</code> field in the response.</li>
     * <li>If the status is <code>FAILED</code>, refer to the specific error codes and take appropriate measures before retrying.</li>
     * </ul>
     * 
     * @param request the request parameters of GetQwenEduApiActivationStatus  GetQwenEduApiActivationStatusRequest
     * @return GetQwenEduApiActivationStatusResponse
     */
    CompletableFuture<GetQwenEduApiActivationStatusResponse> getQwenEduApiActivationStatus(GetQwenEduApiActivationStatusRequest request);

}
