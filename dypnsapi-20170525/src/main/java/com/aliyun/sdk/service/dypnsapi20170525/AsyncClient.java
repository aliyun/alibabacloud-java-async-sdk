// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.dypnsapi20170525;

import com.aliyun.core.utils.SdkAutoCloseable;
import com.aliyun.sdk.service.dypnsapi20170525.models.*;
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
     * @param request the request parameters of CheckSmsVerifyCode  CheckSmsVerifyCodeRequest
     * @return CheckSmsVerifyCodeResponse
     */
    CompletableFuture<CheckSmsVerifyCodeResponse> checkSmsVerifyCode(CheckSmsVerifyCodeRequest request);

    /**
     * @param request the request parameters of CreateSchemeConfig  CreateSchemeConfigRequest
     * @return CreateSchemeConfigResponse
     */
    CompletableFuture<CreateSchemeConfigResponse> createSchemeConfig(CreateSchemeConfigRequest request);

    /**
     * <b>description</b> :
     * <h3>QPS limit</h3>
     * <p>The QPS limit for a single user is 100 calls per second. If the limit is exceeded, API calls are throttled, which may affect your business. Make API calls at a reasonable rate.</p>
     * 
     * @param request the request parameters of CreateVerifyScheme  CreateVerifySchemeRequest
     * @return CreateVerifySchemeResponse
     */
    CompletableFuture<CreateVerifySchemeResponse> createVerifyScheme(CreateVerifySchemeRequest request);

    /**
     * <b>description</b> :
     * <ul>
     * <li>After the scheme is deleted, authentication can no longer be initiated based on this scheme. Proceed with caution.</li>
     * <li>Newly added authentication schemes cannot be modified. If necessary, call this operation to delete the original scheme, create a new one, and integrate your application based on the parameters of the new scheme.</li>
     * </ul>
     * <h3>QPS limit</h3>
     * <p>The QPS limit for a single user is 100 calls per second. If the limit is exceeded, API calls are throttled, which may affect your business. Make API calls at a reasonable rate.</p>
     * 
     * @param request the request parameters of DeleteVerifyScheme  DeleteVerifySchemeRequest
     * @return DeleteVerifySchemeResponse
     */
    CompletableFuture<DeleteVerifySchemeResponse> deleteVerifyScheme(DeleteVerifySchemeRequest request);

    /**
     * <b>description</b> :
     * <h3>QPS limit</h3>
     * <p>The QPS limit for a single user is 100 calls per second. If the limit is exceeded, API calls are throttled, which may affect your business. Call this API operation at a reasonable rate.</p>
     * 
     * @param request the request parameters of DescribeVerifyScheme  DescribeVerifySchemeRequest
     * @return DescribeVerifySchemeResponse
     */
    CompletableFuture<DescribeVerifySchemeResponse> describeVerifyScheme(DescribeVerifySchemeRequest request);

    /**
     * <b>description</b> :
     * <h3>Preparations</h3>
     * <p>Before you begin, complete the registration of an Alibaba Cloud account, obtain Alibaba Cloud access credentials, and create an authentication scheme. For more information, see <a href="https://www.alibabacloud.com/help/en/pnvs/getting-started/h5-page-integration">H5 local phone number verification workflow</a>.</p>
     * <h3>QPS limit</h3>
     * <p>The QPS limit for a single user calling this API operation is 1,000 calls per second. If the limit is exceeded, API calls are throttled, which may affect your business. Make API calls at a reasonable frequency.</p>
     * 
     * @param request the request parameters of GetAuthToken  GetAuthTokenRequest
     * @return GetAuthTokenResponse
     */
    CompletableFuture<GetAuthTokenResponse> getAuthToken(GetAuthTokenRequest request);

    /**
     * <b>description</b> :
     * <h3>Preparations</h3>
     * <p>Complete the Alibaba Cloud account registration and obtain the Alibaba Cloud access key pair. For more information, see <a href="https://help.aliyun.com/document_detail/196922.html">Procedure for using Communication Authorization Service</a>.</p>
     * <h3>QPS limit</h3>
     * <p>The QPS limit per user is 1,000 queries per second. If the limit is exceeded, API calls are throttled, which may affect your services. Call the API operation at a reasonable frequency.</p>
     * 
     * @param request the request parameters of GetAuthorizationUrl  GetAuthorizationUrlRequest
     * @return GetAuthorizationUrlResponse
     */
    CompletableFuture<GetAuthorizationUrlResponse> getAuthorizationUrl(GetAuthorizationUrlRequest request);

    /**
     * @param request the request parameters of GetFusionAuthToken  GetFusionAuthTokenRequest
     * @return GetFusionAuthTokenResponse
     */
    CompletableFuture<GetFusionAuthTokenResponse> getFusionAuthToken(GetFusionAuthTokenRequest request);

    /**
     * <b>description</b> :
     * <h3>Preparations</h3>
     * <ul>
     * <li>Make sure that you fully understand the billing methods and <a href="https://help.aliyun.com/document_detail/85132.html">pricing</a> of the Phone  Number Verification Service before you invoke this operation.</li>
     * <li>Complete operations such as creating an Alibaba Cloud account, obtaining an Alibaba Cloud AccessKey pair, and creating an authentication scheme. For more information, see <a href="https://help.aliyun.com/document_detail/84541.html">Quick Start</a>.<blockquote>
     * <p>This operation applies only to one-click logon or registration scenarios. It can be invoked only after the end user confirms authorization on the authorization page provided by the one-click logon SDK. Developers must not impersonate or bypass authorization by any means. Otherwise, we reserve the right to terminate the service and pursue corresponding legal liabilities.</p>
     * </blockquote>
     * </li>
     * </ul>
     * <h3>QPS limit</h3>
     * <p>The QPS limit per user for this operation is 5,000 invocations per second. If the limit is exceeded, API invocations are throttled, which may affect your business. Invoke the API appropriately.</p>
     * 
     * @param request the request parameters of GetMobile  GetMobileRequest
     * @return GetMobileResponse
     */
    CompletableFuture<GetMobileResponse> getMobile(GetMobileRequest request);

    /**
     * <b>description</b> :
     * <h3><a href="#"></a>Preparations</h3>
     * <p>You must register an Alibaba Cloud account, obtain an Alibaba Cloud AccessKey pair, and create a verification service. For more information, see <a href="https://help.aliyun.com/document_detail/84541.html">Getting Started</a>.</p>
     * <blockquote>
     * <p> This operation is applicable only to one-click logon or registration in HTML5 pages. You can call this operation only after you confirm the authorization on the authorization page provided by the JavaScript SDK. You are prohibited from simulating or bypassing the authorization process. Alibaba Cloud reserves the right to terminate our services and take legal actions against such violations.</p>
     * </blockquote>
     * <h3><a href="#qps"></a>QPS limits</h3>
     * <p>You can call this operation up to 500 times per second per account. If the number of calls per second exceeds the limit, throttling is triggered. As a result, your business may be affected. We recommend that you take note of the limit when you call this operation.</p>
     * 
     * @param request the request parameters of GetPhoneWithToken  GetPhoneWithTokenRequest
     * @return GetPhoneWithTokenResponse
     */
    CompletableFuture<GetPhoneWithTokenResponse> getPhoneWithToken(GetPhoneWithTokenRequest request);

    /**
     * <b>description</b> :
     * <h3>Preparations</h3>
     * <p>Complete Alibaba Cloud account registration, obtain Alibaba Cloud access credentials, and create an authentication scheme. For more information, see <a href="https://help.aliyun.com/document_detail/313209.html">SMS authentication workflow</a>.</p>
     * <h3>QPS limits</h3>
     * <p>The QPS limit for a single user is 5,000 calls per second. If the limit is exceeded, API calls are throttled, which may affect your business. Make API calls at a reasonable rate.</p>
     * 
     * @param request the request parameters of GetSmsAuthTokens  GetSmsAuthTokensRequest
     * @return GetSmsAuthTokensResponse
     */
    CompletableFuture<GetSmsAuthTokensResponse> getSmsAuthTokens(GetSmsAuthTokensRequest request);

    /**
     * <b>description</b> :
     * <h3>QPS limits</h3>
     * <p>The queries per second (QPS) limit per user is 500. If the limit is exceeded, API calls are throttled, which may affect your services. Call the API at a reasonable frequency.</p>
     * 
     * @param request the request parameters of QueryGateVerifyBillingPublic  QueryGateVerifyBillingPublicRequest
     * @return QueryGateVerifyBillingPublicResponse
     */
    CompletableFuture<QueryGateVerifyBillingPublicResponse> queryGateVerifyBillingPublic(QueryGateVerifyBillingPublicRequest request);

    /**
     * <b>description</b> :
     * <h3>QPS limit</h3>
     * <p>The QPS limit for a single user calling this API operation is 500 queries per second. If the limit is exceeded, API calls are throttled, which may affect your business. Call this API operation at a reasonable frequency.</p>
     * 
     * @param request the request parameters of QueryGateVerifyStatisticPublic  QueryGateVerifyStatisticPublicRequest
     * @return QueryGateVerifyStatisticPublicResponse
     */
    CompletableFuture<QueryGateVerifyStatisticPublicResponse> queryGateVerifyStatisticPublic(QueryGateVerifyStatisticPublicRequest request);

    /**
     * <b>description</b> :
     * <ul>
     * <li>Due to recent stricter control over SMS signatures by carriers, custom signatures may fail to be delivered. Use the complimentary SMS signatures and templates provided in the Phone  Number Verification Service console for SMS verification. Complimentary signatures must be used with complimentary templates.</li>
     * <li>Before using this operation, make sure that you fully understand the billing methods and <a href="https://help.aliyun.com/document_detail/85132.html">pricing</a> of Phone  Number Verification Service. The SMS verification service charges only SMS sending fees (billed based on the carrier receipt status. No fee is charged if the SMS commit succeeds but the carrier receipt failed). The verification service is free of charge.</li>
     * </ul>
     * 
     * @param request the request parameters of SendSmsVerifyCode  SendSmsVerifyCodeRequest
     * @return SendSmsVerifyCodeResponse
     */
    CompletableFuture<SendSmsVerifyCodeResponse> sendSmsVerifyCode(SendSmsVerifyCodeRequest request);

    /**
     * <b>description</b> :
     * <h3>Preparations</h3>
     * <ul>
     * <li>Make sure that you fully understand the billing methods and <a href="https://help.aliyun.com/document_detail/85132.html">pricing</a> of Phone  Number Verification Service before you call this operation.</li>
     * <li>Register an Alibaba Cloud account, obtain an AccessKey pair, and create a verification scheme. For more information, see <a href="https://help.aliyun.com/document_detail/84541.html">Quick Start</a>.<blockquote>
     * <p>This operation applies only to local mobile phone number verification. If you want to use one-click logon, see <a href="https://help.aliyun.com/document_detail/189865.html">GetMobile</a>.</p>
     * </blockquote>
     * </li>
     * </ul>
     * <h3>QPS limits</h3>
     * <p>The QPS limit per user is 5,000 calls per second. If the limit is exceeded, API calls are throttled, which may affect your services. Call this operation as needed.</p>
     * 
     * @param request the request parameters of VerifyMobile  VerifyMobileRequest
     * @return VerifyMobileResponse
     */
    CompletableFuture<VerifyMobileResponse> verifyMobile(VerifyMobileRequest request);

    /**
     * <b>description</b> :
     * <h3>Preparations</h3>
     * <ul>
     * <li>Ensure that you fully understand the billing methods and <a href="https://help.aliyun.com/document_detail/85132.html">pricing</a> of Phone  Number Verification Service before you call this operation.</li>
     * <li>Register an Alibaba Cloud account, obtain an Alibaba Cloud AccessKey pair, and create a verification scheme. For more information, see <a href="https://help.aliyun.com/document_detail/169786.html">H5 local phone number verification workflow</a>.</li>
     * </ul>
     * <h3>QPS limit</h3>
     * <p>The QPS limit for a single user is 1,000 calls per second. If the limit is exceeded, API calls are throttled, which may affect your services. Call the operation at a reasonable frequency.</p>
     * 
     * @param request the request parameters of VerifyPhoneWithToken  VerifyPhoneWithTokenRequest
     * @return VerifyPhoneWithTokenResponse
     */
    CompletableFuture<VerifyPhoneWithTokenResponse> verifyPhoneWithToken(VerifyPhoneWithTokenRequest request);

    /**
     * <b>description</b> :
     * <h3>Preparations</h3>
     * <p>Before you begin, create an Alibaba Cloud account, obtain Alibaba Cloud access credentials, and create an authentication scheme. For more information, see <a href="https://help.aliyun.com/document_detail/313209.html">SMS authentication procedure</a>.</p>
     * <h3>Rate limit</h3>
     * <p>The QPS limit per user is 500 calls per second. If the limit is exceeded, API calls are throttled, which may affect your services. Call this API operation at a reasonable frequency.</p>
     * 
     * @param request the request parameters of VerifySmsCode  VerifySmsCodeRequest
     * @return VerifySmsCodeResponse
     */
    CompletableFuture<VerifySmsCodeResponse> verifySmsCode(VerifySmsCodeRequest request);

    /**
     * @param request the request parameters of VerifyWithFusionAuthToken  VerifyWithFusionAuthTokenRequest
     * @return VerifyWithFusionAuthTokenResponse
     */
    CompletableFuture<VerifyWithFusionAuthTokenResponse> verifyWithFusionAuthToken(VerifyWithFusionAuthTokenRequest request);

}
