// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.promotion20161220;

import com.aliyun.core.utils.SdkAutoCloseable;
import com.aliyun.sdk.service.promotion20161220.models.*;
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
     * @param request the request parameters of CheckCode  CheckCodeRequest
     * @return CheckCodeResponse
     */
    CompletableFuture<CheckCodeResponse> checkCode(CheckCodeRequest request);

    /**
     * @param request the request parameters of ClaimCode  ClaimCodeRequest
     * @return ClaimCodeResponse
     */
    CompletableFuture<ClaimCodeResponse> claimCode(ClaimCodeRequest request);

    /**
     * @param request the request parameters of FindCode  FindCodeRequest
     * @return FindCodeResponse
     */
    CompletableFuture<FindCodeResponse> findCode(FindCodeRequest request);

    /**
     * @param request the request parameters of FindLatestUserCode  FindLatestUserCodeRequest
     * @return FindLatestUserCodeResponse
     */
    CompletableFuture<FindLatestUserCodeResponse> findLatestUserCode(FindLatestUserCodeRequest request);

    /**
     * @param request the request parameters of GetClickDetail  GetClickDetailRequest
     * @return GetClickDetailResponse
     */
    CompletableFuture<GetClickDetailResponse> getClickDetail(GetClickDetailRequest request);

    /**
     * @param request the request parameters of GetPromotionClickDetail  GetPromotionClickDetailRequest
     * @return GetPromotionClickDetailResponse
     */
    CompletableFuture<GetPromotionClickDetailResponse> getPromotionClickDetail(GetPromotionClickDetailRequest request);

    /**
     * @param request the request parameters of SaveCodeCommonUseLog  SaveCodeCommonUseLogRequest
     * @return SaveCodeCommonUseLogResponse
     */
    CompletableFuture<SaveCodeCommonUseLogResponse> saveCodeCommonUseLog(SaveCodeCommonUseLogRequest request);

}
