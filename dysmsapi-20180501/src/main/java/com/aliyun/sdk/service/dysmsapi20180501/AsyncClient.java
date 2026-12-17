// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.dysmsapi20180501;

import com.aliyun.core.utils.SdkAutoCloseable;
import com.aliyun.sdk.service.dysmsapi20180501.models.*;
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
     * <ul>
     * <li>This operation does not support sending text messages to the Chinese mainland.</li>
     * <li>The BatchSendMessageToGlobe operation is mainly used for sending small batches of promotional and notification text messages. To send text messages in large batches, use the quick send feature in the Short Message Service (SMS) console.</li>
     * <li>If you have requirements for text message timeliness, use the <a href="https://www.alibabacloud.com/help/zh/sms/developer-reference/api-dysmsapi-2018-05-01-batchsendmessagetoglobe">SendMessageToGlobe</a> operation.</li>
     * <li>In a single request, you can send text messages to up to 1,000 mobile phone numbers.</li>
     * </ul>
     * <h3>QPS limit</h3>
     * <p>The queries per second (QPS) limit for a single user (the same Alibaba Cloud account) is 1 call per second. If the limit is exceeded, API calls are throttled, which may affect your business. Make API calls at a reasonable frequency.</p>
     * 
     * @param request the request parameters of BatchSendMessageToGlobe  BatchSendMessageToGlobeRequest
     * @return BatchSendMessageToGlobeResponse
     */
    CompletableFuture<BatchSendMessageToGlobeResponse> batchSendMessageToGlobe(BatchSendMessageToGlobeRequest request);

    /**
     * <b>description</b> :
     * <p>Metric descriptions:</p>
     * <ul>
     * <li>OTP sent: The number of OTP messages sent.</li>
     * <li>OTP conversions: The number of OTP conversions. (The user successfully receives the verification code, and the event is reported back.)
     * Conversion rate = OTP conversions / OTP sent.</li>
     * </ul>
     * 
     * @param request the request parameters of ConversionData  ConversionDataRequest
     * @return ConversionDataResponse
     */
    CompletableFuture<ConversionDataResponse> conversionData(ConversionDataRequest request);

    /**
     * <b>description</b> :
     * <h3>QPS limits</h3>
     * <p>The queries per second (QPS) limit on this API operation for a single user (within the same Alibaba Cloud account) is 300 calls per second. If the limit is exceeded, API calls are throttled, which may affect your business. Call this API operation at a reasonable frequency.</p>
     * 
     * @param request the request parameters of QueryMessage  QueryMessageRequest
     * @return QueryMessageResponse
     */
    CompletableFuture<QueryMessageResponse> queryMessage(QueryMessageRequest request);

    /**
     * <b>description</b> :
     * <ul>
     * <li>You can invoke this operation to send text messages to Hong Kong (China), Macao (China), Taiwan (China), and regions outside the Chinese mainland, or manually send text messages on the <a href="https://sms.console.alibabacloud.com/batch">Send node</a> interface.</li>
     * <li>This operation does not support sending text messages to the Chinese mainland.</li>
     * <li>Resource plans cannot be used when your account has an overdue payment. Check your <a href="https://home.console.alibabacloud.com/home/dashboard/ProductAndService">account balance</a> and <a href="https://sms-intl.console.aliyun.com/expense">resource plan balance</a> before you invoke this operation.</li>
     * <li>Short Message Service (SMS) on the international site is billed based on the commit status of text messages. You are still charged even if the carrier receipt indicates &quot;failed&quot;. For details about resource plans and the pay-as-you-go billing method, see <a href="https://www.alibabacloud.com/help/zh/sms/product-overview/pricing">Billing</a>.</li>
     * </ul>
     * <h3>QPS limit</h3>
     * <p>The queries per second (QPS) limit for a single user (the same Alibaba Cloud account) on this operation is 2,000 calls per second. If the limit is exceeded, API calls are throttled, which may affect your business. Call this operation at a reasonable frequency.</p>
     * 
     * @param request the request parameters of SendMessageToGlobe  SendMessageToGlobeRequest
     * @return SendMessageToGlobeResponse
     */
    CompletableFuture<SendMessageToGlobeResponse> sendMessageToGlobe(SendMessageToGlobeRequest request);

    /**
     * <b>description</b> :
     * <h3>Usage notes</h3>
     * <p>The SendMessageWithTemplate operation only supports sending text messages to the Chinese mainland.</p>
     * 
     * @param request the request parameters of SendMessageWithTemplate  SendMessageWithTemplateRequest
     * @return SendMessageWithTemplateResponse
     */
    CompletableFuture<SendMessageWithTemplateResponse> sendMessageWithTemplate(SendMessageWithTemplateRequest request);

    /**
     * @param request the request parameters of SendRcsMessage  SendRcsMessageRequest
     * @return SendRcsMessageResponse
     */
    CompletableFuture<SendRcsMessageResponse> sendRcsMessage(SendRcsMessageRequest request);

    /**
     * <b>description</b> :
     * <p>Metric description:</p>
     * <ul>
     * <li>OTP sent: The number of verification codes sent.</li>
     * <li>OTP conversions: The number of verification codes successfully received and reported back by users.
     * Conversion rate = OTP conversions / OTP sent.<blockquote>
     * <p>The conversion rate feedback feature may intrude on your business system to some extent. To prevent API call fluctuations from affecting your business logic, consider the following measures:</p>
     * </blockquote>
     * </li>
     * <li>Use an asynchronous mode, such as a queue or event-driven approach, to call the API.</li>
     * <li>Implement a fallback mechanism to protect your business logic, such as manual fallback or automatic fallback by using a circuit breaker.</li>
     * </ul>
     * 
     * @param request the request parameters of SmsConversion  SmsConversionRequest
     * @return SmsConversionResponse
     */
    CompletableFuture<SmsConversionResponse> smsConversion(SmsConversionRequest request);

}
