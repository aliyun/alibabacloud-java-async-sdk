// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.qwencreate20261120;

import com.aliyun.core.utils.SdkAutoCloseable;
import com.aliyun.sdk.service.qwencreate20261120.models.*;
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
     * <p>Activates the pay-as-you-go Qwen Creation API service for the current Alibaba Cloud account or queries the activation status of the current request. Authorized RAM users activate the service for their parent Alibaba Cloud accounts. The service becomes available after ACTIVE is returned.</p>
     * 
     * @param request the request parameters of ActivateQwenCreateApi  ActivateQwenCreateApiRequest
     * @return ActivateQwenCreateApiResponse
     */
    CompletableFuture<ActivateQwenCreateApiResponse> activateQwenCreateApi(ActivateQwenCreateApiRequest request);

    /**
     * <b>description</b> :
     * <p>Creates a video generation task by submitting a JSON body through a POST request. This operation supports calls from Alibaba Cloud accounts and RAM users. The task ownership is determined by the verified x-acs-account-id. Before creation, the system verifies the activated instances of the account. Use the returned taskId to query the progress and results. For accepted tasks that fail during preparation, refer to data.code and data.message for the cause of failure.</p>
     * 
     * @param request the request parameters of CreateVideoTask  CreateVideoTaskRequest
     * @return CreateVideoTaskResponse
     */
    CompletableFuture<CreateVideoTaskResponse> createVideoTask(CreateVideoTaskRequest request);

    /**
     * <b>description</b> :
     * <p>Creates a viral video replication task by submitting a JSON payload in a POST request. This operation supports calls from Alibaba Cloud accounts and RAM users. The task ownership is determined by the verified x-acs-account-id. Before creation, the system verifies the activated instance of the Alibaba Cloud account. After the task is created, use the taskId to call GetGenerationTask. If task preparation fails, the response may still return HTTP 200 and a top-level OK status. Check data.taskStatus, data.code, and data.message for details. Each submission generates a unique task ID.</p>
     * 
     * @param request the request parameters of CreateViralReplicaTask  CreateViralReplicaTaskRequest
     * @return CreateViralReplicaTaskResponse
     */
    CompletableFuture<CreateViralReplicaTaskResponse> createViralReplicaTask(CreateViralReplicaTaskRequest request);

    /**
     * <b>description</b> :
     * <p>Queries video generation or viral video replica tasks under the current Alibaba Cloud account by using the taskId returned by the create operation. This operation supports both the Alibaba Cloud account and RAM users. It uses a GET request without a body, and the taskId is passed once as a query parameter. If the task is not found, HTTP 404 and TaskNotFound are returned.</p>
     * 
     * @param request the request parameters of GetGenerationTask  GetGenerationTaskRequest
     * @return GetGenerationTaskResponse
     */
    CompletableFuture<GetGenerationTaskResponse> getGenerationTask(GetGenerationTaskRequest request);

}
