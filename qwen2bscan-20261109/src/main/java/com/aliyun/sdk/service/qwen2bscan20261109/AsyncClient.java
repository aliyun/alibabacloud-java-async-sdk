// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.qwen2bscan20261109;

import com.aliyun.core.utils.SdkAutoCloseable;
import com.aliyun.sdk.service.qwen2bscan20261109.models.*;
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
     * @param request the request parameters of OpenQwenScanService  OpenQwenScanServiceRequest
     * @return OpenQwenScanServiceResponse
     */
    CompletableFuture<OpenQwenScanServiceResponse> openQwenScanService(OpenQwenScanServiceRequest request);

    /**
     * @param request the request parameters of QwenScanDoc  QwenScanDocRequest
     * @return QwenScanDocResponse
     */
    CompletableFuture<QwenScanDocResponse> qwenScanDoc(QwenScanDocRequest request);

    /**
     * @param request the request parameters of QwenScanOcr  QwenScanOcrRequest
     * @return QwenScanOcrResponse
     */
    CompletableFuture<QwenScanOcrResponse> qwenScanOcr(QwenScanOcrRequest request);

}
