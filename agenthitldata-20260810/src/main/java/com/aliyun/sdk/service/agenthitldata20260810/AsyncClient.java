// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.agenthitldata20260810;

import com.aliyun.core.utils.SdkAutoCloseable;
import com.aliyun.sdk.service.agenthitldata20260810.models.*;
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
     * @param request the request parameters of GetApproval  GetApprovalRequest
     * @return GetApprovalResponse
     */
    CompletableFuture<GetApprovalResponse> getApproval(GetApprovalRequest request);

    /**
     * @param request the request parameters of ListApprovals  ListApprovalsRequest
     * @return ListApprovalsResponse
     */
    CompletableFuture<ListApprovalsResponse> listApprovals(ListApprovalsRequest request);

    /**
     * @param request the request parameters of ProcessApproval  ProcessApprovalRequest
     * @return ProcessApprovalResponse
     */
    CompletableFuture<ProcessApprovalResponse> processApproval(ProcessApprovalRequest request);

}
