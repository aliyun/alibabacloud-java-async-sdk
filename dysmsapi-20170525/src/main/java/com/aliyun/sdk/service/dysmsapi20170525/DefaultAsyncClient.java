// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.dysmsapi20170525;

import com.aliyun.core.http.*;
import com.aliyun.sdk.service.dysmsapi20170525.models.*;
import darabonba.core.utils.*;
import com.aliyun.sdk.gateway.pop.*;
import darabonba.core.*;
import darabonba.core.async.*;
import darabonba.core.sync.*;
import darabonba.core.client.*;

import java.util.concurrent.CompletableFuture;


/**
 * <p>Main client.</p>
 */
public final class DefaultAsyncClient implements AsyncClient {

    protected final String product;
    protected final String version;
    protected final String endpointRule;
    protected final java.util.Map<String, String> endpointMap;
    protected final TeaRequest REQUEST;
    protected final TeaAsyncHandler handler;

    protected DefaultAsyncClient(ClientConfiguration configuration) {
        this.handler = new TeaAsyncHandler(configuration);
        this.product = "Dysmsapi";
        this.version = "2017-05-25";
        this.endpointRule = "central";
        this.endpointMap = CommonUtil.buildMap(
            new TeaPair("ap-southeast-1", "dysmsapi.ap-southeast-1.aliyuncs.com"),
            new TeaPair("ap-southeast-5", "dysmsapi.ap-southeast-5.aliyuncs.com"),
            new TeaPair("cn-beijing", "dysmsapi-proxy.cn-beijing.aliyuncs.com"),
            new TeaPair("cn-hongkong", "dysmsapi-xman.cn-hongkong.aliyuncs.com"),
            new TeaPair("eu-central-1", "dysmsapi.eu-central-1.aliyuncs.com"),
            new TeaPair("us-east-1", "dysmsapi.us-east-1.aliyuncs.com")
        );
        this.REQUEST = TeaRequest.create().setProduct(product).setEndpointRule(endpointRule).setEndpointMap(endpointMap).setVersion(version);
    }

    @Override
    public void close() {
        this.handler.close();
    }

    /**
     * @param request the request parameters of AddExtCodeSign  AddExtCodeSignRequest
     * @return AddExtCodeSignResponse
     */
    @Override
    public CompletableFuture<AddExtCodeSignResponse> addExtCodeSign(AddExtCodeSignRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("AddExtCodeSign").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(AddExtCodeSignResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<AddExtCodeSignResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <h2>Before you begin</h2>
     * <p>You have upgraded a text message signature to a 5G messaging signature by calling the <a href="~~UpgradeToRCSSignature~~">UpgradeToRCSSignature</a> operation.</p>
     * <h2>Usage notes</h2>
     * <ul>
     * <li>Only one fixed menu is supported under the same signature. Repeated calls overwrite the existing menu content.</li>
     * </ul>
     * <h2>QPS limit</h2>
     * <p>The queries per second (QPS) limit per user for this operation is 50. If the limit is exceeded, API calls are throttled, which may affect your services. Call this operation as needed.</p>
     * 
     * @param request the request parameters of AddRcsSignMenu  AddRcsSignMenuRequest
     * @return AddRcsSignMenuResponse
     */
    @Override
    public CompletableFuture<AddRcsSignMenuResponse> addRcsSignMenu(AddRcsSignMenuRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("AddRcsSignMenu").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(AddRcsSignMenuResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<AddRcsSignMenuResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <blockquote>
     * <p>Notice: Short Message Service (SMS) does not currently support this operation.</p>
     * </blockquote>
     * <ul>
     * <li>You can create up to 3,000 short URLs per calendar year day.</li>
     * <li>After a short URL is generated, it must undergo a security review. The review typically takes 10 minutes to 2 hours. The short URL cannot be accessed until the security review is passed.</li>
     * </ul>
     * 
     * @param request the request parameters of AddShortUrl  AddShortUrlRequest
     * @return AddShortUrlResponse
     */
    @Override
    public CompletableFuture<AddShortUrlResponse> addShortUrl(AddShortUrlRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("AddShortUrl").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(AddShortUrlResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<AddShortUrlResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <ul>
     * <li>In accordance with the regulations of the Ministry of Industry and Information Technology (MIIT) and <a href="https://help.aliyun.com/document_detail/2806975.html">carrier requirements</a>, Alibaba Cloud has upgraded the signature-related API feature. To improve the review efficiency and approval rate of your signatures, use the new operation <a href="https://help.aliyun.com/document_detail/2807427.html">CreateSmsSign</a>.</li>
     * <li>Individual users can apply for one signature per calendar day per Alibaba Cloud account. Enterprise users have no limit on the number of applications. For more information about the differences between individual and enterprise user privileges, see <a href="https://help.aliyun.com/document_detail/55324.html">Before you begin</a>.</li>
     * <li>Signatures applied for through this operation are synchronized to the Short Message Service console. For information about how to manage signatures in the console, see <a href="https://help.aliyun.com/document_detail/108073.html">SMS signatures</a>.</li>
     * <li>After you submit a signature application, you can call the <a href="https://help.aliyun.com/document_detail/419283.html">QuerySmsSign</a> operation to query the review status and details of the signature. You can also <a href="https://help.aliyun.com/document_detail/101508.html">configure receipt messages</a> and call the <a href="https://help.aliyun.com/document_detail/120998.html">SignSmsReport</a> operation to obtain the review status of the signature.</li>
     * </ul>
     * <h3>QPS limit</h3>
     * <p>The single-user QPS limit for this operation is 1 call per second. If this limit is exceeded, throttling is triggered, which may affect your business. Call this operation as needed.</p>
     * 
     * @param request the request parameters of AddSmsSign  AddSmsSignRequest
     * @return AddSmsSignResponse
     */
    @Override
    public CompletableFuture<AddSmsSignResponse> addSmsSign(AddSmsSignRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("AddSmsSign").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(AddSmsSignResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<AddSmsSignResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * @deprecated OpenAPI AddSmsTemplate is deprecated, please use Dysmsapi::2017-05-25::CreateSmsTemplate instead.  * @description - In accordance with the regulations of the Ministry of Industry and Information Technology and [carrier requirements](https://help.aliyun.com/document_detail/2806975.html), Alibaba Cloud has upgraded the template-related API features. To improve the review efficiency and approval rate of your templates, use the new operation [CreateSmsTemplate](https://help.aliyun.com/document_detail/2807431.html).
     * - You can commit up to 100 SMS template applications per calendar day through the API. Wait at least 30 seconds between submissions. If you apply for SMS templates through the [console](https://dysms.console.aliyun.com/domestic/text/template), there is no limit on the number of submissions.
     * - Template information submitted through the API is synchronized with the China Short Message Service (China SMS) console. For related operations on templates in the console, see [SMS templates](https://help.aliyun.com/document_detail/108085.html).
     * - After you commit a template application, you can call the [QuerySmsTemplate](https://help.aliyun.com/document_detail/419289.html) operation to query the template review status and details. You can also [configure receipt messages](https://help.aliyun.com/document_detail/101508.html) and obtain the template review status through [TemplateSmsReport](https://help.aliyun.com/document_detail/120999.html).
     * - China SMS templates and international/Hong Kong, Macao, and Taiwan SMS templates are not interchangeable. Apply for templates based on your business scenarios.
     * - Only users who verify your identity - Enterprise account can apply for promotional SMS messages and international/Hong Kong, Macao, and Taiwan messages. For more information about the differences between individual and enterprise user privileges, see [Before you begin](https://help.aliyun.com/document_detail/55324.html).
     * ### QPS limit
     * The single-user QPS limit for this operation is 1,000 calls per second. If this limit is exceeded, the API calls are throttled, which may affect your business. Call this operation as appropriate.
     * 
     * @param request the request parameters of AddSmsTemplate  AddSmsTemplateRequest
     * @return AddSmsTemplateResponse
     */
    @Deprecated
    @Override
    public CompletableFuture<AddSmsTemplateResponse> addSmsTemplate(AddSmsTemplateRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("AddSmsTemplate").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(AddSmsTemplateResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<AddSmsTemplateResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * @param request the request parameters of AddTemplateSignRel  AddTemplateSignRelRequest
     * @return AddTemplateSignRelResponse
     */
    @Override
    public CompletableFuture<AddTemplateSignRelResponse> addTemplateSignRel(AddTemplateSignRelRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("AddTemplateSignRel").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(AddTemplateSignRelResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<AddTemplateSignRelResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * @param request the request parameters of ChangeSignatureQualification  ChangeSignatureQualificationRequest
     * @return ChangeSignatureQualificationResponse
     */
    @Override
    public CompletableFuture<ChangeSignatureQualificationResponse> changeSignatureQualification(ChangeSignatureQualificationRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("ChangeSignatureQualification").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(ChangeSignatureQualificationResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<ChangeSignatureQualificationResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <ul>
     * <li>Alibaba Cloud accounts that have not activated the card message service cannot call this API.</li>
     * <li>Card messages are currently in the internal invitation phase. Contact your Alibaba Cloud account manager to apply for activation or <a href="https://help.aliyun.com/document_detail/464625.html">contact Alibaba Cloud pre-sales consulting</a>.</li>
     * <li>Use the new operation <a href="~~QueryMobilesCardSupport~~">QueryMobilesCardSupport</a> to query whether a phone number supports card messages.</li>
     * </ul>
     * <h3>QPS limit</h3>
     * <p>The single-user QPS limit for this operation is 2,000 calls per second. If this limit is exceeded, the API calls are throttled, which may affect your business. Call this operation as needed.</p>
     * 
     * @param request the request parameters of CheckMobilesCardSupport  CheckMobilesCardSupportRequest
     * @return CheckMobilesCardSupportResponse
     */
    @Override
    public CompletableFuture<CheckMobilesCardSupportResponse> checkMobilesCardSupport(CheckMobilesCardSupportRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("CheckMobilesCardSupport").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(CheckMobilesCardSupportResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<CheckMobilesCardSupportResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Metric description: Conversion rate = OTP conversions / OTP sends.</p>
     * <ul>
     * <li>OTP sends: The number of verification codes sent.</li>
     * <li>OTP conversions: The number of verification codes converted (the user successfully obtains the verification code and reports it back).<blockquote>
     * <p>The conversion rate feedback feature is somewhat intrusive to your business system. To prevent jitter from calling the conversion rate API from affecting your business logic, consider the following: </p>
     * <ul>
     * <li>Use an asynchronous mode (such as a queue or event-driven approach) to call the API. </li>
     * <li>Add a degradable solution to protect your business logic (such as manual degradation or automatic degradation using a circuit breaker).</li>
     * </ul>
     * </blockquote>
     * </li>
     * </ul>
     * 
     * @param request the request parameters of ConversionDataIntl  ConversionDataIntlRequest
     * @return ConversionDataIntlResponse
     */
    @Override
    public CompletableFuture<ConversionDataIntlResponse> conversionDataIntl(ConversionDataIntlRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("ConversionDataIntl").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(ConversionDataIntlResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<ConversionDataIntlResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <ul>
     * <li>Card SMS is currently in the internal invitation phase. Contact your Alibaba Cloud account manager to apply for activation, or contact <a href="https://help.aliyun.com/document_detail/464625.html?spm=a2c4g.11186623.0.0.213273d4Xe6UEu#section-81n-72q-ybm">Alibaba Cloud pre-sales consultation</a>.</li>
     * <li>Saves the card SMS template information, submits it to mobile phone manufacturers for review, and returns the template code.</li>
     * <li>When you use CreateCardSmsTemplate to create a card SMS template, if the template contains templatetypes or events that are not supported by a manufacturer, the template is not committed to that manufacturer for review. For more information, see <a href="https://help.aliyun.com/document_detail/434611.html">Template types supported by manufacturers</a>.</li>
     * <li>For more card SMS template examples, see <a href="https://help.aliyun.com/document_detail/435361.html">Card SMS template examples</a>.</li>
     * </ul>
     * <h3>QPS limit</h3>
     * <p>The single-user QPS limit for this operation is 300 calls per second. If this limit is exceeded, the API invocations are throttled, which may affect your business. Invoke this operation as appropriate.</p>
     * 
     * @param request the request parameters of CreateCardSmsTemplate  CreateCardSmsTemplateRequest
     * @return CreateCardSmsTemplateResponse
     */
    @Override
    public CompletableFuture<CreateCardSmsTemplateResponse> createCardSmsTemplate(CreateCardSmsTemplateRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("CreateCardSmsTemplate").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(CreateCardSmsTemplateResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<CreateCardSmsTemplateResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Creates, updates, or deletes a signature.</p>
     * 
     * @param request the request parameters of CreateDigitalSignOrder  CreateDigitalSignOrderRequest
     * @return CreateDigitalSignOrderResponse
     */
    @Override
    public CompletableFuture<CreateDigitalSignOrderResponse> createDigitalSignOrder(CreateDigitalSignOrderRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("CreateDigitalSignOrder").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(CreateDigitalSignOrderResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<CreateDigitalSignOrderResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Creates a digital SMS template.</p>
     * 
     * @param request the request parameters of CreateDigitalSmsTemplate  CreateDigitalSmsTemplateRequest
     * @return CreateDigitalSmsTemplateResponse
     */
    @Override
    public CompletableFuture<CreateDigitalSmsTemplateResponse> createDigitalSmsTemplate(CreateDigitalSmsTemplateRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("CreateDigitalSmsTemplate").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(CreateDigitalSmsTemplateResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<CreateDigitalSmsTemplateResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <h3>Before you begin</h3>
     * <ul>
     * <li>You have upgraded a text message signature to a 5G messaging signature by calling the <a href="~~UpgradeToRCSSignature~~">UpgradeToRCSSignature</a> operation.</li>
     * <li>You have obtained the OSS upload information by calling the <a href="~~GetOSSInfoForUploadFile~~">GetOSSInfoForUploadFile</a> operation with the BusinessType parameter set to fcMediaSms, and uploaded the file directly to OSS. For more information, see <a href="https://help.aliyun.com/document_detail/2833114.html">How to upload files to OSS</a>.</li>
     * </ul>
     * <h3>Usage notes</h3>
     * <ul>
     * <li>After you pass in the OSS key, an asset record is synchronously created and the asset code (assetCode) is returned. The format is ASSET_ followed by a timestamp and a random suffix. The review task is triggered asynchronously.</li>
     * <li>The maximum size of an image is 20 MB. Supported formats include JPG, JPEG, PNG, BMP, and GIF. The maximum size of an audio file is 20 MB. Supported formats include AMR, MP3, M4A, and AAC. The maximum size of a video file is 20 MB. Supported formats include 3GP, MP4, and WEBM. The maximum size of a thumbnail is 10 KB. Supported formats include JPG, JPEG, PNG, and BMP.</li>
     * <li>Thumbnails are optional for images, but required for audio and video files.</li>
     * </ul>
     * <h3>Asset validity period and limits</h3>
     * <ul>
     * <li>If an asset is not used for more than one month, it expires. Expired assets do not count towards the asset quantity and storage capacity quotas.</li>
     * <li>Assets under a single signature are subject to the following limits:<ul>
     * <li>The total number of assets cannot exceed 100.</li>
     * <li>The total size of assets cannot exceed 450 MB.</li>
     * </ul>
     * </li>
     * </ul>
     * <h3>Error codes</h3>
     * <p>If the call fails, the Success parameter returns false and the Code parameter returns the corresponding error code:</p>
     * <ul>
     * <li><strong>ILLEGAL_PARAM</strong>: Parameter verification failed. The Message parameter returns the specific verification error message.</li>
     * <li><strong>SIGN_NOT_FOUND</strong>: The signature does not exist.</li>
     * <li><strong>SYSTEM_ERROR</strong>: A system error occurred.</li>
     * </ul>
     * <h3>QPS limit</h3>
     * <p>The QPS limit per user for this operation is 50. If the limit is exceeded, API calls are throttled, which may affect your services. Call the operation at a reasonable frequency.</p>
     * 
     * @param request the request parameters of CreateRCSAsset  CreateRCSAssetRequest
     * @return CreateRCSAssetResponse
     */
    @Override
    public CompletableFuture<CreateRCSAssetResponse> createRCSAsset(CreateRCSAssetRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("CreateRCSAsset").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(CreateRCSAssetResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<CreateRCSAssetResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Calls the CreateRCSMobileCapableTask operation to create a task that queries the 5G compatibility of terminals.</p>
     * <h3>Usage notes</h3>
     * <ul>
     * <li>The maximum QPS for the task submission operation is 5, and up to 100,000 mobile phone numbers can be submitted in a single request.</li>
     * <li>After submission, you must asynchronously poll the results by calling the QueryRCSMobileCapableTaskResult operation.</li>
     * <li>The task completes the query within a maximum of 1 hour.</li>
     * </ul>
     * 
     * @param request the request parameters of CreateRCSMobileCapableTask  CreateRCSMobileCapableTaskRequest
     * @return CreateRCSMobileCapableTaskResponse
     */
    @Override
    public CompletableFuture<CreateRCSMobileCapableTaskResponse> createRCSMobileCapableTask(CreateRCSMobileCapableTaskRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("CreateRCSMobileCapableTask").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(CreateRCSMobileCapableTaskResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<CreateRCSMobileCapableTaskResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <h2>Before you begin</h2>
     * <p>You have upgraded a text message signature to a 5G message signature by calling the <a href="~~UpgradeToRCSSignature~~">UpgradeToRCSSignature</a> operation.</p>
     * <h2>Usage notes</h2>
     * <p>After a template is created and submitted, it must be reviewed. You can use the template to send messages only after it passes the review. The TemplateCode returned after a successful creation can be used as an input parameter for the <a href="~~SendRCS~~">SendRCS</a> and <a href="~~SendRCSReply~~">SendRCSReply</a> operations to send messages. The template variable rules specified in TemplateRule must correspond one-to-one with the variables in the template content.</p>
     * <h2>QPS limit</h2>
     * <p>The QPS limit for a single user is 50 calls per second. If the limit is exceeded, API calls are throttled, which may affect your business. Make API calls at a reasonable rate.</p>
     * 
     * @param request the request parameters of CreateRCSTemplate  CreateRCSTemplateRequest
     * @return CreateRCSTemplateResponse
     */
    @Override
    public CompletableFuture<CreateRCSTemplateResponse> createRCSTemplate(CreateRCSTemplateRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("CreateRCSTemplate").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(CreateRCSTemplateResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<CreateRCSTemplateResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * @param request the request parameters of CreateSmartShortUrl  CreateSmartShortUrlRequest
     * @return CreateSmartShortUrlResponse
     */
    @Override
    public CompletableFuture<CreateSmartShortUrlResponse> createSmartShortUrl(CreateSmartShortUrlRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("CreateSmartShortUrl").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(CreateSmartShortUrlResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<CreateSmartShortUrlResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p><notice>The signature source <strong>Released APP</strong> is no longer supported.</notice>
     * If you select Released APP as the signature source, you must upload an ICP filing screenshot.</p>
     * 
     * @param request the request parameters of CreateSmsAppIcpRecord  CreateSmsAppIcpRecordRequest
     * @return CreateSmsAppIcpRecordResponse
     */
    @Override
    public CompletableFuture<CreateSmsAppIcpRecordResponse> createSmsAppIcpRecord(CreateSmsAppIcpRecordRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("CreateSmsAppIcpRecord").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(CreateSmsAppIcpRecordResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<CreateSmsAppIcpRecordResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <ul>
     * <li>Before you begin, read the <a href="https://help.aliyun.com/document_detail/56741.html">Authorization letter specifications</a>, download the <a href="https://help-static-aliyun-doc.aliyuncs.com/file-manage-files/zh-CN/20250414/bvpcmo/%E6%8E%88%E6%9D%83%E5%A7%94%E6%89%98%E4%B9%A6%E6%A8%A1%E7%89%88.doc">authorization letter template</a>, fill in the template according to the specifications, stamp it, and upload it.</li>
     * <li>The authorization letter you create can be used when you apply for SMS qualifications or SMS signatures. If your qualification or signature involves third-party use, you must create and submit an authorization letter.</li>
     * <li>After creating an authorization letter, you can call <a href="~~QuerySmsAuthorizationLetter~~">QuerySmsAuthorizationLetter</a> to query the details of the created authorization letter. Authorization letter information created through the API is synchronized to the Short Message Service console.</li>
     * </ul>
     * 
     * @param request the request parameters of CreateSmsAuthorizationLetter  CreateSmsAuthorizationLetterRequest
     * @return CreateSmsAuthorizationLetterResponse
     */
    @Override
    public CompletableFuture<CreateSmsAuthorizationLetterResponse> createSmsAuthorizationLetter(CreateSmsAuthorizationLetterRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("CreateSmsAuthorizationLetter").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(CreateSmsAuthorizationLetterResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<CreateSmsAuthorizationLetterResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <ul>
     * <li>For details about the changes between the new and original API operations, see <a href="https://help.aliyun.com/document_detail/2806975.html">Announcement on updating the signature and template API operations of Short Message Service</a>.</li>
     * <li>Users who verify your identity - Individual account can apply for one formal signature per natural day under the same Alibaba Cloud account. Users who verify your identity - Enterprise account currently have no limits. For details about the differences in benefits between individual and enterprise users, see <a href="https://help.aliyun.com/document_detail/55324.html">Usage notes</a>.</li>
     * <li>Read the <a href="https://help.aliyun.com/document_detail/108076.html">Signature specifications</a> to understand the specific review specifications for text message signatures.</li>
     * <li>Signature information applied through the API operation undergoes synchronization in the Short Message Service console. For console Related operations, see <a href="https://help.aliyun.com/document_detail/108073.html">Text message signatures</a>.</li>
     * <li>After committing a signature application, you can call the <a href="https://help.aliyun.com/document_detail/2807429.html">GetSmsSign</a> API operation to query the review status and details of the signature. You can also <a href="https://help.aliyun.com/document_detail/101508.html">configure receipt messages</a> to obtain the review status messages of the signature through <a href="https://help.aliyun.com/document_detail/120998.html">SignSmsReport</a>.</li>
     * </ul>
     * 
     * @param request the request parameters of CreateSmsSign  CreateSmsSignRequest
     * @return CreateSmsSignResponse
     */
    @Override
    public CompletableFuture<CreateSmsSignResponse> createSmsSign(CreateSmsSignRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("CreateSmsSign").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(CreateSmsSignResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<CreateSmsSignResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <ul>
     * <li>For details about the changes between the new and original operations, see <a href="https://help.aliyun.com/document_detail/2806975.html">Announcement on updating signature and template operations for Short Message Service</a>.</li>
     * <li>When applying for SMS templates through the API, allow at least 30 seconds between consecutive requests.</li>
     * <li>Templates applied through the API are synchronized to the Short Message Service console in synchronization. For console-based operations on templates, see <a href="https://help.aliyun.com/document_detail/108085.html">SMS templates</a>. For related operations on templates in the console, see <a href="https://help.aliyun.com/document_detail/108085.html">SMS templates</a>.</li>
     * <li>After you submit a template application, you can call the <a href="https://help.aliyun.com/document_detail/2807433.html">GetSmsTemplate</a> operation to query the template review status and details. You can also <a href="https://help.aliyun.com/document_detail/101508.html">configure receipt messages</a> and use <a href="https://help.aliyun.com/document_detail/120999.html">TemplateSmsReport</a> to obtain the template review status.</li>
     * <li>China mainland SMS templates and international/Hong Kong (China), Macao (China), and Taiwan (China) SMS templates are not interchangeable. Apply for templates based on your business scenarios.</li>
     * <li>Only users that have completed verify your identity - Enterprise account can apply for promotional SMS and international/Hong Kong (China), Macao (China), and Taiwan (China) messages. For differences between individual and enterprise user privileges, see <a href="https://help.aliyun.com/document_detail/55324.html">Usage notes</a>.</li>
     * </ul>
     * 
     * @param request the request parameters of CreateSmsTemplate  CreateSmsTemplateRequest
     * @return CreateSmsTemplateResponse
     */
    @Override
    public CompletableFuture<CreateSmsTemplateResponse> createSmsTemplate(CreateSmsTemplateRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("CreateSmsTemplate").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(CreateSmsTemplateResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<CreateSmsTemplateResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>The trademark must be searchable on the China Trademark Office website of the National Intellectual Property Administration, and the trademark owner must match the enterprise name.</p>
     * 
     * @param request the request parameters of CreateSmsTrademark  CreateSmsTrademarkRequest
     * @return CreateSmsTrademarkResponse
     */
    @Override
    public CompletableFuture<CreateSmsTrademarkResponse> createSmsTrademark(CreateSmsTrademarkRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("CreateSmsTrademark").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(CreateSmsTrademarkResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<CreateSmsTrademarkResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * @param request the request parameters of DeleteExtCodeSign  DeleteExtCodeSignRequest
     * @return DeleteExtCodeSignResponse
     */
    @Override
    public CompletableFuture<DeleteExtCodeSignResponse> deleteExtCodeSign(DeleteExtCodeSignRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("DeleteExtCodeSign").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(DeleteExtCodeSignResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<DeleteExtCodeSignResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <h3>Before you begin</h3>
     * <p>You have uploaded a 5G message asset by calling the <a href="~~CreateRCSAsset~~">CreateRCSAsset</a> operation.</p>
     * <h3>Usage notes</h3>
     * <ul>
     * <li>Synchronously marks the asset as deleted and asynchronously triggers the vendor to clean up files.</li>
     * <li>Deleted assets cannot be recovered. If you attempt to delete an already deleted asset, an error is returned.</li>
     * </ul>
     * <h3>Error codes</h3>
     * <p>If the call fails, Success returns false and Code returns the corresponding error code:</p>
     * <ul>
     * <li><strong>ILLEGAL_PARAM</strong>: Parameter verification failed. The specific error message is returned in Message.</li>
     * <li><strong>ASSET_NOT_FOUND</strong>: The asset does not exist.</li>
     * <li><strong>ASSET_ALREADY_DELETED</strong>: The asset is already deleted.</li>
     * <li><strong>SYSTEM_ERROR</strong>: A system error occurred.</li>
     * </ul>
     * <h3>QPS limit</h3>
     * <p>The queries per second (QPS) limit for a single user is 50 calls per second. If the limit is exceeded, API calls are throttled, which may affect your services. Make API calls within the limit.</p>
     * 
     * @param request the request parameters of DeleteRCSAsset  DeleteRCSAssetRequest
     * @return DeleteRCSAssetResponse
     */
    @Override
    public CompletableFuture<DeleteRCSAssetResponse> deleteRCSAsset(DeleteRCSAssetRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("DeleteRCSAsset").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(DeleteRCSAssetResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<DeleteRCSAssetResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <blockquote>
     * <p>Notice: Short Message Service (SMS) does not currently support this operation.</p>
     * </blockquote>
     * <h3>QPS limit</h3>
     * <p>The single-user QPS limit for this operation is 100 calls per second. If this limit is exceeded, the API calls are throttled, which may affect your business. Call this operation appropriately.</p>
     * 
     * @param request the request parameters of DeleteShortUrl  DeleteShortUrlRequest
     * @return DeleteShortUrlResponse
     */
    @Override
    public CompletableFuture<DeleteShortUrlResponse> deleteShortUrl(DeleteShortUrlRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("DeleteShortUrl").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(DeleteShortUrlResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<DeleteShortUrlResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <blockquote>
     * <p>Warning: A deleted qualification cannot be recovered and cannot be selected when you apply for signatures later. Proceed with caution.</p>
     * </blockquote>
     * <ul>
     * <li>Qualifications under review cannot be modified or deleted. You can withdraw the application on the Short Message Service <a href="https://dysms.console.aliyun.com/domestic/text/qualification">console</a> before performing the operation.</li>
     * <li>An approved qualification that is already bound to a signature cannot be deleted.</li>
     * <li>A rejected qualification can be resubmitted for review after you <a href="~~UpdateSmsQualification~~">update the qualification information</a>.</li>
     * </ul>
     * 
     * @param request the request parameters of DeleteSmsQualification  DeleteSmsQualificationRequest
     * @return DeleteSmsQualificationResponse
     */
    @Override
    public CompletableFuture<DeleteSmsQualificationResponse> deleteSmsQualification(DeleteSmsQualificationRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("DeleteSmsQualification").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(DeleteSmsQualificationResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<DeleteSmsQualificationResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <ul>
     * <li>You can delete signatures that have been withdrawn, failed the review, or passed the review. Signatures that are under review cannot be deleted.</li>
     * <li>Deleted SMS signatures cannot be recovered, and the deleted signature can no longer be used to send messages. Proceed with caution.</li>
     * <li>Signature deletions performed through this API are subject to synchronization with the China Short Message Service console. For related operations on templates in the console, see <a href="https://help.aliyun.com/document_detail/108073.html">SMS signatures</a>.</li>
     * </ul>
     * 
     * @param request the request parameters of DeleteSmsSign  DeleteSmsSignRequest
     * @return DeleteSmsSignResponse
     */
    @Override
    public CompletableFuture<DeleteSmsSignResponse> deleteSmsSign(DeleteSmsSignRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("DeleteSmsSign").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(DeleteSmsSignResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<DeleteSmsSignResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <ul>
     * <li>You can delete templates that are withdrawn, rejected, or approved. Templates that are under review cannot be deleted.</li>
     * <li>Deleted SMS templates cannot be recovered, and the deleted template can no longer be used to send messages. Proceed with caution.</li>
     * <li>Deleting a template through this API operation is synchronized to the Short Message Service (SMS) console. For information about template-related operations in the console, see <a href="https://help.aliyun.com/document_detail/108085.html">SMS templates</a>.</li>
     * </ul>
     * <h3>QPS limit</h3>
     * <p>The single-user QPS limit for this API is 1,000 calls per second. If this limit is exceeded, throttling is triggered, which may affect your business. Call this operation as appropriate.</p>
     * 
     * @param request the request parameters of DeleteSmsTemplate  DeleteSmsTemplateRequest
     * @return DeleteSmsTemplateResponse
     */
    @Override
    public CompletableFuture<DeleteSmsTemplateResponse> deleteSmsTemplate(DeleteSmsTemplateRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("DeleteSmsTemplate").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(DeleteSmsTemplateResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<DeleteSmsTemplateResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * @param request the request parameters of DeleteTemplateSignRel  DeleteTemplateSignRelRequest
     * @return DeleteTemplateSignRelResponse
     */
    @Override
    public CompletableFuture<DeleteTemplateSignRelResponse> deleteTemplateSignRel(DeleteTemplateSignRelRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("DeleteTemplateSignRel").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(DeleteTemplateSignRelResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<DeleteTemplateSignRelResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * @param request the request parameters of GetCardSmsDetails  GetCardSmsDetailsRequest
     * @return GetCardSmsDetailsResponse
     */
    @Override
    public CompletableFuture<GetCardSmsDetailsResponse> getCardSmsDetails(GetCardSmsDetailsRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("GetCardSmsDetails").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(GetCardSmsDetailsResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<GetCardSmsDetailsResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <ul>
     * <li>Card messages are currently in the internal invitation phase. Contact your Alibaba Cloud account manager to apply for activation or contact <a href="https://help.aliyun.com/document_detail/464625.html?spm=a2c4g.11186623.0.0.213273d4Xe6UEu#section-81n-72q-ybm">Alibaba Cloud pre-sales consultation</a>.</li>
     * </ul>
     * <h3>QPS limits</h3>
     * <ul>
     * <li>The QPS limit for a single user calling this API operation is 1,000 calls per second. If the limit is exceeded, API calls are throttled, which may affect your services. Call this API operation at a reasonable frequency.</li>
     * </ul>
     * 
     * @param request the request parameters of GetCardSmsLink  GetCardSmsLinkRequest
     * @return GetCardSmsLinkResponse
     */
    @Override
    public CompletableFuture<GetCardSmsLinkResponse> getCardSmsLink(GetCardSmsLinkRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("GetCardSmsLink").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(GetCardSmsLinkResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<GetCardSmsLinkResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <h3>QPS limit</h3>
     * <p>The single-user QPS limit for this operation is 300 calls per second. If this limit is exceeded, the API calls are throttled, which may affect your business. Call this operation as appropriate.</p>
     * 
     * @param request the request parameters of GetMediaResourceId  GetMediaResourceIdRequest
     * @return GetMediaResourceIdResponse
     */
    @Override
    public CompletableFuture<GetMediaResourceIdResponse> getMediaResourceId(GetMediaResourceIdRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("GetMediaResourceId").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(GetMediaResourceIdResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<GetMediaResourceIdResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <ul>
     * <li>Before you invoke API operations related to card text messages, you must activate the card text message feature. Currently, the card text message feature is in the internal invitation phase. Contact your Alibaba Cloud account manager to apply for activation or contact <a href="https://help.aliyun.com/document_detail/464625.html">Alibaba Cloud pre-sales consultation</a>.</li>
     * <li>Media assets such as images and videos used in card text message templates can be uploaded to the OSS file system for storage. For file upload operations, refer to <a href="https://help.aliyun.com/document_detail/437303.html">OSS file upload</a>.</li>
     * </ul>
     * <h3>QPS limits</h3>
     * <p>The queries per second (QPS) limit for a single user invoking this API operation is 300. If the limit is exceeded, API invocations are throttled, which may affect your services. Invoke the API operation at a reasonable frequency.</p>
     * 
     * @param request the request parameters of GetOSSInfoForCardTemplate  GetOSSInfoForCardTemplateRequest
     * @return GetOSSInfoForCardTemplateResponse
     */
    @Override
    public CompletableFuture<GetOSSInfoForCardTemplateResponse> getOSSInfoForCardTemplate(GetOSSInfoForCardTemplateRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("GetOSSInfoForCardTemplate").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(GetOSSInfoForCardTemplateResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<GetOSSInfoForCardTemplateResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <ul>
     * <li>When you create a signature or template, you can upload materials such as login page screenshots with links, backend page screenshots, software copyright certificates, and supplementary agreements. These materials help reviewers understand your business details. If you have multiple materials, you can combine them into a single file. Supported formats include png, jpg, jpeg, doc, docx, and pdf.</li>
     * <li>Additional materials required for creating a signature or template can be uploaded to the OSS file system for storage. For file upload operations, see <a href="https://help.aliyun.com/document_detail/2833114.html">Upload files to OSS</a>.</li>
     * </ul>
     * 
     * @param request the request parameters of GetOSSInfoForUploadFile  GetOSSInfoForUploadFileRequest
     * @return GetOSSInfoForUploadFileResponse
     */
    @Override
    public CompletableFuture<GetOSSInfoForUploadFileResponse> getOSSInfoForUploadFile(GetOSSInfoForUploadFileRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("GetOSSInfoForUploadFile").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(GetOSSInfoForUploadFileResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<GetOSSInfoForUploadFileResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <ul>
     * <li>When you apply for a qualification or signature, if the purpose is for other use or involves a third party, you must provide an <a href="https://help.aliyun.com/document_detail/56741.html">authorization letter</a>.</li>
     * <li>After you use this API to obtain the OSS resource configuration information, upload the related qualification materials through OSS. For more information, see <a href="https://help.aliyun.com/document_detail/2833114.html">Upload files through OSS</a>.</li>
     * <li>The names of files to be uploaded cannot contain Chinese characters or special symbols.</li>
     * </ul>
     * 
     * @param request the request parameters of GetQualificationOssInfo  GetQualificationOssInfoRequest
     * @return GetQualificationOssInfoResponse
     */
    @Override
    public CompletableFuture<GetQualificationOssInfoResponse> getQualificationOssInfo(GetQualificationOssInfoRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("GetQualificationOssInfo").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(GetQualificationOssInfoResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<GetQualificationOssInfoResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <h2>Before you begin</h2>
     * <p>You have upgraded a text message signature to a 5G message signature by calling the <a href="~~UpgradeToRCSSignature~~">UpgradeToRCSSignature</a> operation.</p>
     * <h2>Operation description</h2>
     * <p>Queries the complete information of a signature by signature name, including Chatbot information, service information, registration results, and listing results.</p>
     * <h2>Rate limit</h2>
     * <p>The single-user QPS limit for this operation is 50 calls per second. If this limit is exceeded, the API calls are throttled, which may affect your business. Call this operation as needed.</p>
     * 
     * @param request the request parameters of GetRCSSignature  GetRCSSignatureRequest
     * @return GetRCSSignatureResponse
     */
    @Override
    public CompletableFuture<GetRCSSignatureResponse> getRCSSignature(GetRCSSignatureRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("GetRCSSignature").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(GetRCSSignatureResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<GetRCSSignatureResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * @param request the request parameters of GetSmsOcrOssInfo  GetSmsOcrOssInfoRequest
     * @return GetSmsOcrOssInfoResponse
     */
    @Override
    public CompletableFuture<GetSmsOcrOssInfoResponse> getSmsOcrOssInfo(GetSmsOcrOssInfoRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("GetSmsOcrOssInfo").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(GetSmsOcrOssInfoResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<GetSmsOcrOssInfoResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <ul>
     * <li>You can query only the information of signatures that are <strong>created for the first time</strong> or <strong>most recently approved</strong>.</li>
     * <li>For more information about the changes to the new and original API operations, see <a href="https://help.aliyun.com/document_detail/2806975.html">Announcement on updating the signature and template API operations of Short Message Service</a>.</li>
     * <li>Review duration: In most cases, Alibaba Cloud completes the review within 2 hours after a signature is submitted. Review working hours are 09:00 to 19:00 from Monday to Sunday. The review time is extended for statutory holidays.</li>
     * <li>If a signature fails the review, the reason for the failure is returned. Refer to <a href="https://help.aliyun.com/document_detail/65990.html">Suggestions for handling text message review failures</a>, call the <a href="https://help.aliyun.com/document_detail/2807428.html">UpdateSmsSign</a> operation, or modify the unapproved text message signature on the <a href="https://dysms.console.aliyun.com/domestic/text/sign">Signature Management</a> page.</li>
     * <li>You can call the <a href="~~QuerySmsSignList~~">QuerySmsSignList</a> operation to query all signatures under your account, including the signature review status, signature type, and signature name.</li>
     * <li>The queries per second (QPS) limit for a single user on this operation is 150. If the limit is exceeded, API calls are throttled, which may affect your services. Make API calls at a reasonable frequency.</li>
     * </ul>
     * 
     * @param request the request parameters of GetSmsSign  GetSmsSignRequest
     * @return GetSmsSignResponse
     */
    @Override
    public CompletableFuture<GetSmsSignResponse> getSmsSign(GetSmsSignRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("GetSmsSign").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(GetSmsSignResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<GetSmsSignResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <ul>
     * <li>For details about the changes between the new and original operations, see <a href="https://help.aliyun.com/document_detail/2806975.html">Announcement on updating signature and template operations for Short Message Service</a>.</li>
     * <li>Review time: In most cases, Alibaba Cloud completes the review within 2 hours after the template is submitted. The review working hours are 09:00 to 19:00 from Monday to Sunday, and the review time is extended for statutory holidays.</li>
     * <li>If the template fails the review, the reason for the failure is returned. Refer to <a href="https://help.aliyun.com/document_detail/65990.html">Suggestions for handling SMS review failures</a>, call the <a href="~~UpdateSmsTemplate~~">UpdateSmsTemplate</a> operation, or modify the message template on the <a href="https://dysms.console.aliyun.com/domestic/text/template">Template Management</a> page.</li>
     * <li>This operation queries the review details of a single template by template code. You can call the <a href="https://help.aliyun.com/document_detail/419288.html">QuerySmsTemplateList</a> operation to query the details of all templates under your current account.</li>
     * </ul>
     * 
     * @param request the request parameters of GetSmsTemplate  GetSmsTemplateRequest
     * @return GetSmsTemplateResponse
     */
    @Override
    public CompletableFuture<GetSmsTemplateResponse> getSmsTemplate(GetSmsTemplateRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("GetSmsTemplate").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(GetSmsTemplateResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<GetSmsTemplateResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * @param request the request parameters of GetSmsTemplateList  GetSmsTemplateListRequest
     * @return GetSmsTemplateListResponse
     */
    @Override
    public CompletableFuture<GetSmsTemplateListResponse> getSmsTemplateList(GetSmsTemplateListRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("GetSmsTemplateList").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(GetSmsTemplateListResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<GetSmsTemplateListResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>You can log on to the Short Message Service (SMS) console and go to the <a href="https://dysms.console.aliyun.com/domestic/text/template">Template Management</a> page to filter SMS templates that are bound to tag key-value pairs, or click <strong>Details</strong> in the Actions column to view the tags that are bound to the current template.</p>
     * <h3>QPS limit</h3>
     * <p>The per-user QPS limit of this operation is 50 calls per second. If the limit is exceeded, API calls will be throttled, which may affect your business. Call this operation properly.</p>
     * 
     * @param request the request parameters of ListTagResources  ListTagResourcesRequest
     * @return ListTagResourcesResponse
     */
    @Override
    public CompletableFuture<ListTagResourcesResponse> listTagResources(ListTagResourcesRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("ListTagResources").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(ListTagResourcesResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<ListTagResourcesResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <ul>
     * <li>In accordance with the regulations of the Ministry of Industry and Information Technology (MIIT) and the <a href="https://help.aliyun.com/document_detail/2806975.html">relevant requirements</a> of carriers, Alibaba Cloud has upgraded the features of signature-related API operations. To improve the review efficiency and approval rate of your signatures, use the new <a href="https://help.aliyun.com/document_detail/2807428.html">UpdateSmsSign - Update SMS signature</a> API operation.</li>
     * <li>You can only modify signatures that have failed the review. For more information, see <a href="https://help.aliyun.com/document_detail/65990.html">Suggestions for handling SMS review failures</a>. After you invoke this API operation to modify a signature, an autocommit is triggered to commit the signature for review, and the signature enters the pending review state.</li>
     * <li>Signature modifications made by invoking this API operation undergo synchronization to the Short Message Service console. For related operations on signatures in the console, see <a href="https://help.aliyun.com/document_detail/108073.html">SMS signatures</a>.</li>
     * </ul>
     * 
     * @param request the request parameters of ModifySmsSign  ModifySmsSignRequest
     * @return ModifySmsSignResponse
     */
    @Override
    public CompletableFuture<ModifySmsSignResponse> modifySmsSign(ModifySmsSignRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("ModifySmsSign").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(ModifySmsSignResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<ModifySmsSignResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * @deprecated OpenAPI ModifySmsTemplate is deprecated, please use Dysmsapi::2017-05-25::UpdateSmsTemplate instead.  * @description - In accordance with the regulations of the Ministry of Industry and Information Technology (MIIT) and the [relevant requirements](https://help.aliyun.com/document_detail/2806975.html) of telecom carriers, Alibaba Cloud has upgraded the features of template-related API operations. To improve the review efficiency and approval rate of your templates, use the new [UpdateSmsTemplate - Modify SMS templates](https://help.aliyun.com/document_detail/2807432.html) API operation.
     * - You can only modify templates that failed the review. For more information, see [Suggestions for handling SMS review failures](https://help.aliyun.com/document_detail/65990.html). After modifying the template by calling this API operation, resubmit it for review.
     * - Template modifications made through API operations are synchronized to the Short Message Service console. For related operations on templates in the console, see [SMS templates](https://help.aliyun.com/document_detail/108085.html).
     * ### QPS limit
     * The QPS limit for a single user is 1,000 calls per second. If the limit is exceeded, API calls are throttled, which may affect your business. Make API calls at a reasonable frequency.
     * 
     * @param request the request parameters of ModifySmsTemplate  ModifySmsTemplateRequest
     * @return ModifySmsTemplateResponse
     */
    @Deprecated
    @Override
    public CompletableFuture<ModifySmsTemplateResponse> modifySmsTemplate(ModifySmsTemplateRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("ModifySmsTemplate").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(ModifySmsTemplateResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<ModifySmsTemplateResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <ul>
     * <li>Alibaba Cloud accounts that have not activated the card message service cannot call this API.</li>
     * <li>The card message service is currently in an internal invitation phase. Contact your Alibaba Cloud account manager to apply for activation or <a href="https://help.aliyun.com/document_detail/464625.html">contact Alibaba Cloud pre-sales consulting</a>.</li>
     * <li>You can also log on to the console and go to the <a href="https://dysms.console.aliyun.com/domestic/card">China Card Messages</a> page to view the review status of card message templates on the Template Management tab.</li>
     * </ul>
     * <h3>QPS limit</h3>
     * <p>The single-user QPS limit for this API is 300 calls per second. If this limit is exceeded, the API calls are throttled, which may affect your business. Call this API appropriately.</p>
     * 
     * @param request the request parameters of QueryCardSmsTemplate  QueryCardSmsTemplateRequest
     * @return QueryCardSmsTemplateResponse
     */
    @Override
    public CompletableFuture<QueryCardSmsTemplateResponse> queryCardSmsTemplate(QueryCardSmsTemplateRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("QueryCardSmsTemplate").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(QueryCardSmsTemplateResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<QueryCardSmsTemplateResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <h3>QPS limit</h3>
     * <p>The QPS limit on this operation is 300 calls per second per user. If the number of calls per second exceeds the limit, throttling is triggered. This may affect your business. Call this operation at a reasonable pace.</p>
     * 
     * @param request the request parameters of QueryCardSmsTemplateReport  QueryCardSmsTemplateReportRequest
     * @return QueryCardSmsTemplateReportResponse
     */
    @Override
    public CompletableFuture<QueryCardSmsTemplateReportResponse> queryCardSmsTemplateReport(QueryCardSmsTemplateReportRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("QueryCardSmsTemplateReport").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(QueryCardSmsTemplateReportResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<QueryCardSmsTemplateReportResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Query scope: Only digital SMS signatures applied for under the current Alibaba Cloud account can be queried.</p>
     * 
     * @param request the request parameters of QueryDigitalSignByName  QueryDigitalSignByNameRequest
     * @return QueryDigitalSignByNameResponse
     */
    @Override
    public CompletableFuture<QueryDigitalSignByNameResponse> queryDigitalSignByName(QueryDigitalSignByNameRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("QueryDigitalSignByName").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(QueryDigitalSignByNameResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<QueryDigitalSignByNameResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * @param request the request parameters of QueryExtCodeSign  QueryExtCodeSignRequest
     * @return QueryExtCodeSignResponse
     */
    @Override
    public CompletableFuture<QueryExtCodeSignResponse> queryExtCodeSign(QueryExtCodeSignRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("QueryExtCodeSign").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(QueryExtCodeSignResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<QueryExtCodeSignResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <ul>
     * <li>Alibaba Cloud accounts that have not activated the card SMS service cannot call this API operation.</li>
     * <li>Card SMS is currently in the internal invitation phase. Contact your Alibaba Cloud account manager to apply for activation or <a href="https://help.aliyun.com/document_detail/464625.html">contact Alibaba Cloud pre-sales consulting</a>.</li>
     * </ul>
     * 
     * @param request the request parameters of QueryMobilesCardSupport  QueryMobilesCardSupportRequest
     * @return QueryMobilesCardSupportResponse
     */
    @Override
    public CompletableFuture<QueryMobilesCardSupportResponse> queryMobilesCardSupport(QueryMobilesCardSupportRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("QueryMobilesCardSupport").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(QueryMobilesCardSupportResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<QueryMobilesCardSupportResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * @param request the request parameters of QueryPageSmartShortUrlLog  QueryPageSmartShortUrlLogRequest
     * @return QueryPageSmartShortUrlLogResponse
     */
    @Override
    public CompletableFuture<QueryPageSmartShortUrlLogResponse> queryPageSmartShortUrlLog(QueryPageSmartShortUrlLogRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("QueryPageSmartShortUrlLog").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(QueryPageSmartShortUrlLogResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<QueryPageSmartShortUrlLogResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <h3>Before you begin</h3>
     * <p>You have uploaded a 5G message asset by calling the <a href="~~CreateRCSAsset~~">CreateRCSAsset</a> operation.</p>
     * <h3>Operation description</h3>
     * <ul>
     * <li>Returns basic asset information, including the file type, file size, download URL, and expiration status. The file size is in kB.</li>
     * <li>Returns a list of review statuses aggregated by carrier and product type. Review failure information is returned only when the review fails.</li>
     * <li>The download URLs for asset files and thumbnails include signatures and expiration times. Use them promptly.</li>
     * </ul>
     * <h3>Asset validity period and limits</h3>
     * <ul>
     * <li>If an asset is not used for more than one month, it changes to the expired status. Expired assets do not count toward the asset quantity or storage capacity quota.</li>
     * <li>Assets under a single signature are subject to the following limits:<ul>
     * <li>The total number of assets cannot exceed 100.</li>
     * <li>The total size of assets cannot exceed 450 MB.</li>
     * </ul>
     * </li>
     * </ul>
     * <h3>Error codes</h3>
     * <p>If the invocation fails, Success returns false and Code returns the corresponding error code:</p>
     * <ul>
     * <li><strong>ILLEGAL_PARAM</strong>: Parameter validation failed. The specific validation error message is returned in Message.</li>
     * <li><strong>ASSET_NOT_FOUND</strong>: The asset does not exist.</li>
     * <li><strong>SYSTEM_ERROR</strong>: A system error occurred.</li>
     * </ul>
     * <h3>QPS limit</h3>
     * <p>The single-user QPS limit for this operation is 50 calls per second. If this limit is exceeded, the API call is throttled, which may affect your business. Call this operation appropriately.</p>
     * 
     * @param request the request parameters of QueryRCSAssetDetail  QueryRCSAssetDetailRequest
     * @return QueryRCSAssetDetailResponse
     */
    @Override
    public CompletableFuture<QueryRCSAssetDetailResponse> queryRCSAssetDetail(QueryRCSAssetDetailRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("QueryRCSAssetDetail").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(QueryRCSAssetDetailResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<QueryRCSAssetDetailResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <h3>Before you begin</h3>
     * <p>You have uploaded 5G message assets by calling the <a href="~~CreateRCSAsset~~">CreateRCSAsset</a> operation.</p>
     * <h3>Operation description</h3>
     * <ul>
     * <li>This operation performs a paged query of the asset list by signature with paging. It returns the total number of assets, total size, and the review status of each asset with aggregation by carrier and product type. The file size in the list items is in kB.</li>
     * <li>You can filter assets by expiration status. If you do not specify ExpireStatus, all assets are returned.</li>
     * <li>The download URLs for asset files and thumbnails contain signatures and expiration times. Use them promptly.</li>
     * </ul>
     * <h3>Asset validity period and limits</h3>
     * <ul>
     * <li>An asset that has not been used for more than one month becomes expired. Expired assets do not count toward the asset quantity or storage capacity quota.</li>
     * <li>Assets under a single signature are subject to the following limits:<ul>
     * <li>The total number of assets cannot exceed 100.</li>
     * <li>The total size of assets cannot exceed 450 MB.</li>
     * </ul>
     * </li>
     * </ul>
     * <h3>Error codes</h3>
     * <p>If the invoke fails, Success returns false and Code returns the corresponding error code:</p>
     * <ul>
     * <li><strong>ILLEGAL_PARAM</strong>: Parameter validation failed. The Message field returns the specific validation error message.</li>
     * <li><strong>SYSTEM_ERROR</strong>: A system fault occurred.</li>
     * </ul>
     * <h3>Rate limit</h3>
     * <p>The single-user queries per second (QPS) limit for this operation is 50. If this limit is exceeded, the API calls are throttled, which may affect your business. Call this operation as appropriate.</p>
     * 
     * @param request the request parameters of QueryRCSAssetList  QueryRCSAssetListRequest
     * @return QueryRCSAssetListResponse
     */
    @Override
    public CompletableFuture<QueryRCSAssetListResponse> queryRCSAssetList(QueryRCSAssetListRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("QueryRCSAssetList").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(QueryRCSAssetListResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<QueryRCSAssetListResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <h2>Before you begin</h2>
     * <ul>
     * <li>You have upgraded a text message signature to a 5G message signature by calling the <a href="~~UpgradeToRCSSignature~~">UpgradeToRCSSignature</a> operation.</li>
     * <li>You have created a 5G message template by calling the <a href="~~CreateRCSTemplate~~">CreateRCSTemplate</a> operation.</li>
     * </ul>
     * <h2>Usage notes</h2>
     * <ul>
     * <li>The query results are returned synchronously in the API response.</li>
     * <li>You can query up to 100 mobile phone numbers at a time. Separate multiple mobile phone numbers with commas (,).</li>
     * <li>The response includes four lists of mobile phone numbers: supported, not supported, unknown, and invalid.</li>
     * </ul>
     * <h2>QPS limits</h2>
     * <p>The queries per second (QPS) limit per user for this API operation is 5. If the limit is exceeded, API calls are throttled. This may affect your business. Call the operation at a reasonable rate.</p>
     * 
     * @param request the request parameters of QueryRCSMobileCapable  QueryRCSMobileCapableRequest
     * @return QueryRCSMobileCapableResponse
     */
    @Override
    public CompletableFuture<QueryRCSMobileCapableResponse> queryRCSMobileCapable(QueryRCSMobileCapableRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("QueryRCSMobileCapable").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(QueryRCSMobileCapableResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<QueryRCSMobileCapableResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Call the QueryRCSMobileCapableTaskResult operation to query the execution result of an asynchronous task.</p>
     * <h3>Usage notes</h3>
     * <ul>
     * <li>After you create a task by calling the CreateRCSMobileCapableTask operation, use this operation to poll the result.</li>
     * <li>When Finished is set to true, it indicates that the task is completed, and the result is returned as a Base64-encoded TXT file.</li>
     * <li>The task takes up to 1 hour to complete.</li>
     * </ul>
     * <h3>QPS limit</h3>
     * <p>The QPS limit for a single user is 50 calls per second. If the limit is exceeded, API calls are throttled. Use the API properly.</p>
     * 
     * @param request the request parameters of QueryRCSMobileCapableTaskResult  QueryRCSMobileCapableTaskResultRequest
     * @return QueryRCSMobileCapableTaskResultResponse
     */
    @Override
    public CompletableFuture<QueryRCSMobileCapableTaskResultResponse> queryRCSMobileCapableTaskResult(QueryRCSMobileCapableTaskResultRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("QueryRCSMobileCapableTaskResult").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(QueryRCSMobileCapableTaskResultResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<QueryRCSMobileCapableTaskResultResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * @param request the request parameters of QueryRCSSendRecords  QueryRCSSendRecordsRequest
     * @return QueryRCSSendRecordsResponse
     */
    @Override
    public CompletableFuture<QueryRCSSendRecordsResponse> queryRCSSendRecords(QueryRCSSendRecordsRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("QueryRCSSendRecords").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(QueryRCSSendRecordsResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<QueryRCSSendRecordsResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <h3>Before you begin</h3>
     * <p>A 5G message template has been created by calling the <a href="~~CreateRCSTemplate~~">CreateRCSTemplate</a> operation.</p>
     * <h3>Description</h3>
     * <p>You can query the complete information of a template by template code, including the template content, variable rules, floating menu, review status, and validity status.</p>
     * <h3>QPS limit</h3>
     * <p>The single-user QPS limit for this operation is 50 calls per second. If this limit is exceeded, the API call is throttled, which may affect your business. Call this operation as needed.</p>
     * 
     * @param request the request parameters of QueryRCSTemplate  QueryRCSTemplateRequest
     * @return QueryRCSTemplateResponse
     */
    @Override
    public CompletableFuture<QueryRCSTemplateResponse> queryRCSTemplate(QueryRCSTemplateRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("QueryRCSTemplate").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(QueryRCSTemplateResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<QueryRCSTemplateResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * @param request the request parameters of QueryRCSUpRecords  QueryRCSUpRecordsRequest
     * @return QueryRCSUpRecordsResponse
     */
    @Override
    public CompletableFuture<QueryRCSUpRecordsResponse> queryRCSUpRecords(QueryRCSUpRecordsRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("QueryRCSUpRecords").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(QueryRCSUpRecordsResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<QueryRCSUpRecordsResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <h2>Before you begin</h2>
     * <p>You have upgraded a text message signature to a 5G message signature by calling the <a href="~~UpgradeToRCSSignature~~">UpgradeToRCSSignature</a> operation, and created a fixed menu by calling the <a href="~~AddRcsSignMenu~~">AddRcsSignMenu</a> operation.</p>
     * <h2>Usage notes</h2>
     * <p>You can only query the most recently submitted version, as well as versions that are partially or fully effective.</p>
     * <h2>QPS limit</h2>
     * <p>The queries per second (QPS) limit for a single user calling this operation is 50. If the limit is exceeded, API calls are throttled, which may affect your services. Make API calls at a reasonable rate.</p>
     * 
     * @param request the request parameters of QueryRcsSignMenuByVersion  QueryRcsSignMenuByVersionRequest
     * @return QueryRcsSignMenuByVersionResponse
     */
    @Override
    public CompletableFuture<QueryRcsSignMenuByVersionResponse> queryRcsSignMenuByVersion(QueryRcsSignMenuByVersionRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("QueryRcsSignMenuByVersion").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(QueryRcsSignMenuByVersionResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<QueryRcsSignMenuByVersionResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <ul>
     * <li>This operation queries the details of SMS messages sent to a specific phone number on a specified date. You can also specify the sending serial number (BizId) to query a specific sending record for the phone number.</li>
     * <li>This operation only supports querying the sending details of a single phone number. To view the sending details of SMS messages in batches, call the <a href="https://help.aliyun.com/document_detail/419276.html">QuerySendStatistics</a> operation to query the statistical details of SMS sending, or log on to the <a href="https://dysms.console.aliyun.com/record">Sending Record Query</a> page in the console.</li>
     * </ul>
     * <h3>QPS limit</h3>
     * <p>The QPS limit for a single user is 5,000 requests per second. If the limit is exceeded, API calls are throttled. Use the API properly.</p>
     * 
     * @param request the request parameters of QuerySendDetails  QuerySendDetailsRequest
     * @return QuerySendDetailsResponse
     */
    @Override
    public CompletableFuture<QuerySendDetailsResponse> querySendDetails(QuerySendDetailsRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("QuerySendDetails").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(QuerySendDetailsResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<QuerySendDetailsResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <ul>
     * <li>If the selected time range is long, you can view the records by page. Specify the number of SMS details to display on each page and the page number to view the sending records by page.</li>
     * <li>You can log on to the <a href="https://dysms.console.aliyun.com/dysms.htm#/overview">Short Message Service console</a> and choose <strong>Business Statistics</strong> &gt; <strong>Sending Records</strong> to query the sending details.</li>
     * </ul>
     * 
     * @param request the request parameters of QuerySendStatistics  QuerySendStatisticsRequest
     * @return QuerySendStatisticsResponse
     */
    @Override
    public CompletableFuture<QuerySendStatisticsResponse> querySendStatistics(QuerySendStatisticsRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("QuerySendStatistics").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(QuerySendStatisticsResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<QuerySendStatisticsResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <blockquote>
     * <p>Notice: Short Message Service (SMS) does not support this operation.</p>
     * </blockquote>
     * <h3>QPS limit</h3>
     * <p>The single-user QPS limit for this operation is 20 calls per second. If this limit is exceeded, the API calls are throttled, which may affect your business. Call this operation appropriately.</p>
     * 
     * @param request the request parameters of QueryShortUrl  QueryShortUrlRequest
     * @return QueryShortUrlResponse
     */
    @Override
    public CompletableFuture<QueryShortUrlResponse> queryShortUrl(QueryShortUrlRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("QueryShortUrl").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(QueryShortUrlResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<QueryShortUrlResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <ul>
     * <li>This operation queries the details of a single qualification, including enterprise information, legal representative information, and administrator information.</li>
     * <li>To query all qualifications under your current account or to query review details, call <a href="~~QuerySmsQualificationRecord~~">Query qualification list</a>.</li>
     * <li>Due to the real-name registration requirements for SMS signatures, the volume of qualification review tickets is growing rapidly, and the review time may be extended. Please be patient. The review is expected to be completed within 2 business days (review working hours: Monday to Sunday, 09:00 to 19:00, postponed on statutory holidays). In special cases, the review time may be further extended. Please be patient.</li>
     * </ul>
     * 
     * @param request the request parameters of QuerySingleSmsQualification  QuerySingleSmsQualificationRequest
     * @return QuerySingleSmsQualificationResponse
     */
    @Override
    public CompletableFuture<QuerySingleSmsQualificationResponse> querySingleSmsQualification(QuerySingleSmsQualificationRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("QuerySingleSmsQualification").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(QuerySingleSmsQualificationResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<QuerySingleSmsQualificationResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Queries the details of ICP filings based on a list of ICP filing IDs. For example, you can obtain ICP filing IDs by calling signature query operations such as QuerySmsSignList or GetSmsSign, and then use this operation to query the details.</p>
     * 
     * @param request the request parameters of QuerySmsAppIcpRecord  QuerySmsAppIcpRecordRequest
     * @return QuerySmsAppIcpRecordResponse
     */
    @Override
    public CompletableFuture<QuerySmsAppIcpRecordResponse> querySmsAppIcpRecord(QuerySmsAppIcpRecordRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("QuerySmsAppIcpRecord").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(QuerySmsAppIcpRecordResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<QuerySmsAppIcpRecordResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <ul>
     * <li>Supports full query or conditional query:<ul>
     * <li><strong>Full query</strong>: Queries all authorization letters under your current account. No parameters are required. This is the default query mode.</li>
     * <li><strong>Conditional query</strong>: Supports querying by authorization letter ID, signature name, and authorization letter review status. Specify the parameters that you want to use for filtering.</li>
     * </ul>
     * </li>
     * <li>Review time: Due to the real-name registration requirements for SMS signatures, the volume of qualification verification tickets is increasing rapidly, which may extend the review time. The review is expected to be completed within two business days. SMS signatures and templates are expected to be reviewed within 2 hours after submission. If government or enterprise entities are involved, the review is generally completed within two business days. In case of upgraded verification, a large number of review tasks, or non-working hours, the review time may be extended (review working hours: Monday to Sunday, 09:00 to 19:00, postponed on statutory holidays).</li>
     * </ul>
     * 
     * @param request the request parameters of QuerySmsAuthorizationLetter  QuerySmsAuthorizationLetterRequest
     * @return QuerySmsAuthorizationLetterResponse
     */
    @Override
    public CompletableFuture<QuerySmsAuthorizationLetterResponse> querySmsAuthorizationLetter(QuerySmsAuthorizationLetterRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("QuerySmsAuthorizationLetter").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(QuerySmsAuthorizationLetterResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<QuerySmsAuthorizationLetterResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <ul>
     * <li>Supports full or conditional queries:<ul>
     * <li><strong>Full query</strong>: Queries all SMS qualifications under your current account. No parameters are required. This is the default query mode.</li>
     * <li><strong>Conditional query</strong>: Queries SMS qualifications based on the qualification name, enterprise name, legal representative name, review status, review ticket ID, or qualification purpose. Specify the parameters you want to filter by.</li>
     * </ul>
     * </li>
     * <li>This operation is used to query qualifications and their review information. To query the specific information of a single qualification, such as enterprise information, legal representative information, and administrator information, call the <a href="~~QuerySingleSmsQualification~~">Query the details of a single SMS qualification</a> operation.</li>
     * <li>Due to the real-name registration requirements for SMS signatures, the number of qualification verification tickets is growing rapidly, and the qualification verification time may be extended. Please wait patiently. The qualification verification is expected to be completed within 2 business days (qualification verification business hours: Monday to Sunday, 09:00 to 19:00, extended on statutory holidays). In special cases, the qualification verification time may be further extended. Please wait patiently.</li>
     * <li>If a qualification fails the qualification verification, the qualification verification remark <code>AuditRemark</code> returns the reason for the failure. Refer to <a href="~~2384377#a96cc318b94x1~~">Suggestions for handling qualification verification failures</a>, call the <a href="~~UpdateSmsQualification~~">Update an SMS qualification</a> operation, or modify the qualification information on the <a href="https://dysms.console.aliyun.com/domestic/text/qualification">Qualification Management</a> page in the console, and then resubmit the qualification for verification.</li>
     * </ul>
     * 
     * @param request the request parameters of QuerySmsQualificationRecord  QuerySmsQualificationRecordRequest
     * @return QuerySmsQualificationRecordResponse
     */
    @Override
    public CompletableFuture<QuerySmsQualificationRecordResponse> querySmsQualificationRecord(QuerySmsQualificationRecordRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("QuerySmsQualificationRecord").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(QuerySmsQualificationRecordResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<QuerySmsQualificationRecordResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <ul>
     * <li>In accordance with the regulations of the Ministry of Industry and Information Technology and the <a href="https://help.aliyun.com/document_detail/2806975.html">relevant requirements</a> of carriers, Alibaba Cloud has upgraded the features of signature-related API operations. Use the new <a href="https://help.aliyun.com/document_detail/2807429.html">GetSmsSign - Query signature details</a> operation. The response parameters of the new operation return more signature details than the original operation.</li>
     * <li>Review time: Generally, Alibaba Cloud completes the review within 2 hours after a signature is submitted. The review working hours are from 09:00 to 19:00 (UTC+8) Monday to Sunday, excluding public holidays. Submit your application before 18:00.</li>
     * <li>If a signature fails the review, the reason for the failure is returned. Refer to <a href="https://help.aliyun.com/document_detail/65990.html">Suggestions for handling SMS review failures</a>, call the <a href="https://help.aliyun.com/document_detail/419287.html">ModifySmsTemplate</a> operation, or modify the SMS signature on the <a href="https://dysms.console.aliyun.com/domestic/text">Signature Management</a> page.</li>
     * <li>This operation queries the review details of a single signature by signature name. You can call the <a href="https://help.aliyun.com/document_detail/419288.html">QuerySmsSignList</a> operation to query the details of all signatures under your current account.</li>
     * </ul>
     * 
     * @param request the request parameters of QuerySmsSign  QuerySmsSignRequest
     * @return QuerySmsSignResponse
     */
    @Override
    public CompletableFuture<QuerySmsSignResponse> querySmsSign(QuerySmsSignRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("QuerySmsSign").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(QuerySmsSignResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<QuerySmsSignResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>This operation queries the signature details that were <strong>initially created</strong> or <strong>most recently approved</strong> under your current account. To query additional information such as common scenarios content or file materials uploaded during the application, invoke the <a href="~~GetSmsSign~~">GetSmsSign</a> operation to query the approval details of a single signature by signature name.</p>
     * 
     * @param request the request parameters of QuerySmsSignList  QuerySmsSignListRequest
     * @return QuerySmsSignListResponse
     */
    @Override
    public CompletableFuture<QuerySmsSignListResponse> querySmsSignList(QuerySmsSignListRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("QuerySmsSignList").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(QuerySmsSignListResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<QuerySmsSignListResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * @deprecated OpenAPI QuerySmsTemplate is deprecated, please use Dysmsapi::2017-05-25::GetSmsTemplate instead.  * @description - In accordance with the regulations of the Ministry of Industry and Information Technology (MIIT) and the [relevant requirements](https://help.aliyun.com/document_detail/2806975.html) of carriers, Alibaba Cloud has upgraded the features of template-related API operations. Use the new [GetSmsTemplate - Query template review details](https://help.aliyun.com/document_detail/2807433.html) API operation. The new API operation returns more template details in the response parameters than the original API operation.
     * - Review time: In most cases, Alibaba Cloud completes the review within 2 hours after a template is submitted. The review working hours are from 09:00 to 19:00 from Monday to Sunday, and the time is extended for statutory holidays. Submit your application before 18:00.
     * - If a template fails the review, the cause of the failure is returned. Refer to [Suggestions for handling SMS review failures](https://help.aliyun.com/document_detail/65990.html), call the [ModifySmsTemplate](https://help.aliyun.com/document_detail/419287.html) API operation, or modify the SMS template on the [Template Management](https://dysms.console.aliyun.com/domestic/text/template) page.
     * - The QuerySmsTemplate API operation queries the review details of a single template by template code. The [QuerySmsTemplateList](https://help.aliyun.com/document_detail/419288.html) API operation queries the details of all templates under your current account.
     * 
     * @param request the request parameters of QuerySmsTemplate  QuerySmsTemplateRequest
     * @return QuerySmsTemplateResponse
     */
    @Deprecated
    @Override
    public CompletableFuture<QuerySmsTemplateResponse> querySmsTemplate(QuerySmsTemplateRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("QuerySmsTemplate").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(QuerySmsTemplateResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<QuerySmsTemplateResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <ul>
     * <li>This operation queries the details of all templates under your current account. If you need to query more information such as the template variable content and the file materials uploaded during the application, you can call the <a href="~~GetSmsTemplate~~">GetSmsTemplate</a> operation to query the review details of a single template by template code.</li>
     * <li>You can also log on to the <a href="https://dysms.console.aliyun.com/domestic/text/template">Template Management</a> page in the Short Message Service console to view the details of all templates under your current account.</li>
     * </ul>
     * 
     * @param request the request parameters of QuerySmsTemplateList  QuerySmsTemplateListRequest
     * @return QuerySmsTemplateListResponse
     */
    @Override
    public CompletableFuture<QuerySmsTemplateListResponse> querySmsTemplateList(QuerySmsTemplateListRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("QuerySmsTemplateList").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(QuerySmsTemplateListResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<QuerySmsTemplateListResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Pass in a list of trademark IDs to retrieve trademark details.
     * If you call a signature query operation (QuerySmsSignList/GetSmsSign), the response returns trademark IDs. You can then use this operation to query the details.</p>
     * 
     * @param request the request parameters of QuerySmsTrademark  QuerySmsTrademarkRequest
     * @return QuerySmsTrademarkResponse
     */
    @Override
    public CompletableFuture<QuerySmsTrademarkResponse> querySmsTrademark(QuerySmsTrademarkRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("QuerySmsTrademark").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(QuerySmsTrademarkResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<QuerySmsTrademarkResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <ul>
     * <li>After receiving the phone verification code, pass it to the <code>CertifyCode</code> parameter of the <a href="~~SubmitSmsQualification~~">Apply for SMS qualifications</a> or <a href="~~UpdateSmsQualification~~">Update SMS qualifications</a> operation.</li>
     * <li>You can call the <a href="~~ValidPhoneCode~~">ValidPhoneCode</a> operation to check whether the SMS verification code is correct.</li>
     * <li>This operation has <a href="~~44335#section-0wh-xn6-0t7~~">rate limits</a> for obtaining SMS verification codes. Do not call this operation frequently. A maximum of 1 message per minute, 5 messages per hour, and 10 messages per day can be sent to the same phone number.</li>
     * </ul>
     * 
     * @param request the request parameters of RequiredPhoneCode  RequiredPhoneCodeRequest
     * @return RequiredPhoneCodeResponse
     */
    @Override
    public CompletableFuture<RequiredPhoneCodeResponse> requiredPhoneCode(RequiredPhoneCodeRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("RequiredPhoneCode").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(RequiredPhoneCodeResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<RequiredPhoneCodeResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <ul>
     * <li>Sending card messages is a billable operation. You are not charged if the card message fails to be sent or rendered. For more information, see <a href="https://help.aliyun.com/document_detail/437951.html">Multimedia message pricing</a>.</li>
     * <li>Card messages are currently in the internal invitation phase. Contact your Alibaba Cloud account manager to apply for activation or contact <a href="https://help.aliyun.com/document_detail/464625.html?spm=a2c4g.11186623.0.0.213219fcSn2Ykj#section-81n-72q-ybm">Alibaba Cloud pre-sales consultation</a>.</li>
     * <li>Set the timeout period for card messages to 3 seconds or more. If a timeout failure occurs, check the receipt status before deciding whether to retry. Do not enable the SDK retry logic when calling this operation. Otherwise, the message may be sent multiple times. For more information about timeout and retry settings, see <a href="https://help.aliyun.com/document_detail/262079.html">Timeout mechanism</a> and <a href="https://help.aliyun.com/document_detail/262080.html">Retry mechanism</a>.</li>
     * <li>Domestic messages, international messages, and multimedia messages do not support idempotence. Implement idempotence control to prevent duplicate operations caused by multiple retries.</li>
     * <li>Before sending card messages, add a card message template and ensure it passes the review. This operation verifies whether the phone number supports card messages. If the phone number does not support card messages, you can configure fallback to digital messages or text messages to improve the delivery rate.</li>
     * <li>When sending card messages in a batch, each phone number can use a different signature and a different fallback. You can send card messages to up to 100 phone numbers in a single request.</li>
     * </ul>
     * <h3>QPS limit</h3>
     * <p>The single-user QPS limit for this operation is 1,000 calls per second. If this limit is exceeded, the API calls are throttled, which may affect your business. Call this operation appropriately.</p>
     * 
     * @param request the request parameters of SendBatchCardSms  SendBatchCardSmsRequest
     * @return SendBatchCardSmsResponse
     */
    @Override
    public CompletableFuture<SendBatchCardSmsResponse> sendBatchCardSms(SendBatchCardSmsRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("SendBatchCardSms").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(SendBatchCardSmsResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<SendBatchCardSmsResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <h3>Basic information</h3>
     * <ul>
     * <li>You can send messages to a maximum of 100 phone numbers in a single call.</li>
     * <li>The global <a href="https://help.aliyun.com/document_detail/419270.html">endpoint</a> is <code>dysmsapi.aliyuncs.com</code>. For a list of region-specific endpoints, see <a href="https://help.aliyun.com/document_detail/419270.html">Endpoints</a>.</li>
     * </ul>
     * <h3>API calls</h3>
     * <ul>
     * <li>We recommend calling this operation using an SDK. For more information, see <a href="https://help.aliyun.com/document_detail/2841024.html">Make your first API call</a>.</li>
     * <li>To send messages from the console, see <a href="https://help.aliyun.com/document_detail/108266.html">Send group messages</a>.</li>
     * <li>To build your own API requests, see <a href="https://help.aliyun.com/document_detail/2593177.html">V3 request body and signature mechanism</a>.</li>
     * </ul>
     * <h3>Usage notes</h3>
     * <ul>
     * <li>For domestic SMS, we recommend setting the timeout period to 1 second or longer. If a timeout occurs, check the delivery receipt status before you retry the request. For more information about timeout and retry settings, see <a href="https://help.aliyun.com/document_detail/262079.html">timeout mechanism</a> and <a href="https://help.aliyun.com/document_detail/262080.html">retry mechanism</a>.</li>
     * <li>This operation does not support idempotence for domestic SMS, international SMS, or Multimedia Messaging Service (MMS) messages. You must implement your own idempotence controls to prevent duplicate operations caused by multiple retries.</li>
     * <li>This is a billable operation. For domestic SMS, you are charged based on the delivery receipt status from the carrier. You are not charged for messages that are successfully submitted but fail carrier delivery. For more information, see <a href="https://help.aliyun.com/document_detail/44340.html">Billing overview</a>.<blockquote>
     * <p>Warning: 
     * Batch message delivery may be delayed due to system capacity limits. For time-sensitive messages, such as verification codes or alert notifications, use the SendSms operation to send messages individually.</p>
     * </blockquote>
     * </li>
     * </ul>
     * <h3>QPS limit</h3>
     * <p>The Queries Per Second (QPS) limit for a single user is 5,000. Calls that exceed this limit are throttled. Plan your usage accordingly.</p>
     * 
     * @param request the request parameters of SendBatchSms  SendBatchSmsRequest
     * @return SendBatchSmsResponse
     */
    @Override
    public CompletableFuture<SendBatchSmsResponse> sendBatchSms(SendBatchSmsRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("SendBatchSms").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(SendBatchSmsResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<SendBatchSmsResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <ul>
     * <li>Sending card short messages is a billable operation. You are not charged if the card short message fails to be sent or rendered. For more information, see <a href="https://help.aliyun.com/document_detail/437951.html">Multimedia message pricing</a>.</li>
     * <li>Card short messages are currently in the internal invitation phase. Contact your Alibaba Cloud account manager to apply for activation or contact <a href="https://help.aliyun.com/document_detail/464625.html?spm=a2c4g.11186623.0.0.213219fcSn2Ykj#section-81n-72q-ybm">Alibaba Cloud pre-sales consultation</a>.</li>
     * <li>Set the timeout period for card short messages to 3 seconds or more. If a timeout failure occurs, check the receipt status before deciding whether to retry. Do not enable the SDK retry logic when calling this operation. Otherwise, the message may be sent multiple times. For more information about timeout and retry settings, see <a href="https://help.aliyun.com/document_detail/262079.html">Timeout mechanism</a> and <a href="https://help.aliyun.com/document_detail/262080.html">Retry mechanism</a>.</li>
     * <li>Domestic messages, international messages, and multimedia messages do not support idempotence. Implement idempotence control to prevent duplicate operations caused by multiple retries.</li>
     * <li>Before sending a card short message, add a card short message template and ensure that the template passes the review. This operation verifies whether the phone number supports card short messages. If the phone number does not support card short messages, you can specify whether to fall back to a digital short message or a text short message to improve the delivery rate.</li>
     * </ul>
     * <h3>QPS limit</h3>
     * <p>The single-user QPS limit for this operation is 1,000 calls per second. If this limit is exceeded, the API calls are throttled, which may affect your business. Call this operation appropriately.</p>
     * 
     * @param request the request parameters of SendCardSms  SendCardSmsRequest
     * @return SendCardSmsResponse
     */
    @Override
    public CompletableFuture<SendCardSmsResponse> sendCardSms(SendCardSmsRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("SendCardSms").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(SendCardSmsResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<SendCardSmsResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * @param request the request parameters of SendLogisticsSms  SendLogisticsSmsRequest
     * @return SendLogisticsSmsResponse
     */
    @Override
    public CompletableFuture<SendLogisticsSmsResponse> sendLogisticsSms(SendLogisticsSmsRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("SendLogisticsSms").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(SendLogisticsSmsResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<SendLogisticsSmsResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <h3>Before you begin</h3>
     * <ul>
     * <li>You have upgraded a text message signature to a 5G message signature by calling the <a href="~~UpgradeToRCSSignature~~">UpgradeToRCSSignature</a> operation.</li>
     * <li>You have created a 5G message template by calling the <a href="~~CreateRCSTemplate~~">CreateRCSTemplate</a> operation, and the template has been approved.</li>
     * </ul>
     * <h3>Usage notes</h3>
     * <ul>
     * <li>Supports sending 5G message templates such as plain text and rich media cards.</li>
     * <li>Initial outbound messages do not need to be associated with an inbound message ID.</li>
     * <li>If the terminal does not support 5G messages, the message automatically falls back to a text message.</li>
     * <li>Delivery results are pushed through receipt messages, which carry the BizId and OutId.</li>
     * </ul>
     * <h3>Supported scope</h3>
     * <ul>
     * <li>Supported carriers: China Mobile, China Unicom, and China Telecom.</li>
     * <li>Supported terminals: Requires support from the terminal operating system or SMS app, and the corresponding switches must be enabled. Supported terminal operating systems and SMS apps include:<ul>
     * <li>iPhone 11 and later, with iOS 18.1 and later.</li>
     * <li>Huawei HarmonyOS 2.0, or EMUI 9.0 to 11.0, with Messages app version 11.1.0.551 and later.</li>
     * <li>Xiaomi 2 to 15, with SMS app version 12.3.2.7.</li>
     * <li>Honor Magic OS or Magic UI 4.0 and later, with Smart SMS plugin 8.0.1.300 and later.</li>
     * <li>vivo Android 7.0 and later, FuntouchOS or OriginOS, with Quick App framework version 1.09.40900 and later, and SMS app 6.0.0 and later.</li>
     * <li>OPPO ColorOS 11 and later, or ColorOS 7.0 and later with Android 10 to 11, Quick App 5.7 and later, and SMS app 5.17 and later.</li>
     * <li>Samsung OneUI 4.1 and later, with SMS app 13.2.20.13.</li>
     * </ul>
     * </li>
     * <li>Mobile terminals must also enable switches for 5G, RCS messaging, smart SMS recognition, rich text SMS, smart information services, and information card display based on the device model.</li>
     * </ul>
     * <h3>QPS limits</h3>
     * <ul>
     * <li>The QPS limit for a single user calling this operation is 1,000 requests per second. If the limit is exceeded, API calls are throttled, which may affect your business. Make API calls at a reasonable rate.</li>
     * <li>The maximum message sending rate is 300 messages per second. Messages that exceed the maximum sending rate are queued and sent one by one.</li>
     * </ul>
     * 
     * @param request the request parameters of SendRCS  SendRCSRequest
     * @return SendRCSResponse
     */
    @Override
    public CompletableFuture<SendRCSResponse> sendRCS(SendRCSRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("SendRCS").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(SendRCSResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<SendRCSResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <h3>Before you begin</h3>
     * <ul>
     * <li>You have upgraded a text message signature to a 5G message signature by calling the <a href="~~UpgradeToRCSSignature~~">UpgradeToRCSSignature</a> operation.</li>
     * <li>You have created a 5G message template by calling the <a href="~~CreateRCSTemplate~~">CreateRCSTemplate</a> operation, and the template has been approved.</li>
     * <li>You have received the upstream message receipt from the user and obtained the rcs_id from the receipt.</li>
     * </ul>
     * <h3>Usage notes</h3>
     * <ul>
     * <li>An interactive downstream message must be associated with the RcsID of the user\&quot;s upstream message.</li>
     * <li>You can only specify the rcs_id of the user\&quot;s upstream message for InReplyToRcsID. Do not specify the ID of a downstream message.</li>
     * <li>The sending result is pushed through a receipt message. The receipt contains BizId and OutId.</li>
     * </ul>
     * <h3>Supported scope</h3>
     * <ul>
     * <li>Supported carriers: China Mobile, China Unicom, and China Telecom.</li>
     * <li>Supported devices: The device operating system or SMS app must support 5G messages, and the corresponding switches must be turned on. Supported operating systems and SMS apps include:<ul>
     * <li>iPhone 11 or later with iOS 18.1 or later.</li>
     * <li>Huawei HarmonyOS 2.0, or EMUI 9.0 to 11.0, with Messages app version 11.1.0.551 or later.</li>
     * <li>Xiaomi 2 to 15 with SMS app version 12.3.2.7.</li>
     * <li>Honor Magic OS or Magic UI 4.0 or later with Smart SMS plugin 8.0.1.300 or later.</li>
     * <li>vivo devices with Android 7.0 or later, running FuntouchOS or OriginOS, with Quick App framework version 1.09.40900 or later and SMS app 6.0.0 or later.</li>
     * <li>OPPO devices with ColorOS 11 or later, or ColorOS 7.0 or later with Android 10 to 11, Quick App 5.7 or later, and SMS app 5.17 or later.</li>
     * <li>Samsung devices with One UI 4.1 or later and SMS app 13.2.20.13.</li>
     * </ul>
     * </li>
     * <li>You must also turn on switches for 5G, RCS messages, smart SMS recognition, rich media SMS, smart information services, and information card display on the mobile device based on the device model.</li>
     * </ul>
     * <h3>QPS limits</h3>
     * <ul>
     * <li>The queries per second (QPS) limit per user for this operation is 1,000. If the limit is exceeded, API calls are throttled, which may affect your business. Make API calls at a reasonable rate.</li>
     * <li>The maximum message sending rate is 300 messages per second. If the maximum rate is exceeded, messages are queued and sent one by one.</li>
     * </ul>
     * 
     * @param request the request parameters of SendRCSReply  SendRCSReplyRequest
     * @return SendRCSReplyResponse
     */
    @Override
    public CompletableFuture<SendRCSReplyResponse> sendRCSReply(SendRCSReplyRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("SendRCSReply").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(SendRCSReplyResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<SendRCSReplyResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Use this API to send an SMS message to a single mobile number. This API also supports sending messages with the same signature and template variables to multiple mobile numbers, up to 1,000 per request. Note that bulk sending may experience some latency. If you need to send messages with different signatures or template variables to multiple recipients, use the <a href="https://help.aliyun.com/document_detail/419274.html">SendBatchSms</a> API, which supports up to 100 mobile numbers per request.</p>
     * <h3>Usage notes</h3>
     * <ul>
     * <li>For SMS messages sent to the Chinese mainland, we recommend setting the timeout period to 1 second or longer. If a timeout occurs, check the delivery receipt status before retrying the request. For more information about timeout and retry settings, see <a href="https://help.aliyun.com/document_detail/262079.html">Timeout mechanism</a> and <a href="https://help.aliyun.com/document_detail/262080.html">Retry mechanism</a>.</li>
     * <li>This API does not support idempotence for domestic, international, or multimedia SMS messages. You must implement your own idempotence controls to prevent sending duplicate messages during retries.</li>
     * <li>This is a billable API. For messages sent to the Chinese mainland, billing is based on the delivery receipt status from the carrier. You are not charged if the API call is successful but the carrier fails to deliver the message. For more information, see <a href="https://help.aliyun.com/document_detail/44340.html">Billing</a>.</li>
     * </ul>
     * <h3>QPS limit</h3>
     * <p>This API has a queries per second (QPS) limit of 5,000 for each user. The system throttles calls that exceed this limit. To avoid throttling, use this API within the specified limit.</p>
     * 
     * @param request the request parameters of SendSms  SendSmsRequest
     * @return SendSmsResponse
     */
    @Override
    public CompletableFuture<SendSmsResponse> sendSms(SendSmsRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("SendSms").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(SendSmsResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<SendSmsResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * @param request the request parameters of SendTestVerification  SendTestVerificationRequest
     * @return SendTestVerificationResponse
     */
    @Override
    public CompletableFuture<SendTestVerificationResponse> sendTestVerification(SendTestVerificationRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("SendTestVerification").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(SendTestVerificationResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<SendTestVerificationResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Metric description:</p>
     * <ul>
     * <li>OTP send volume: The number of verification codes sent.</li>
     * <li>OTP conversion volume: The number of verification codes converted. (The user successfully receives the verification code and reports it back.)
     * Conversion rate = OTP conversion volume / OTP send volume.<blockquote>
     * <p>The conversion rate feedback feature is somewhat intrusive to your business system. To prevent jitter in conversion rate API calls from affecting your business logic, consider the following:  - Use an asynchronous mode (such as a queue or event-driven approach) to call the API.  - Add a degradable solution to protect your business logic (such as manual degradation or automatic degradation using a circuit breaker).</p>
     * </blockquote>
     * </li>
     * </ul>
     * 
     * @param request the request parameters of SmsConversionIntl  SmsConversionIntlRequest
     * @return SmsConversionIntlResponse
     */
    @Override
    public CompletableFuture<SmsConversionIntlResponse> smsConversionIntl(SmsConversionIntlRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("SmsConversionIntl").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(SmsConversionIntlResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<SmsConversionIntlResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <ul>
     * <li>Before submitting an application, read the <a href="https://help.aliyun.com/document_detail/2384377.html">Qualification material instructions</a> and prepare the relevant qualification materials.</li>
     * <li>Currently, only users who have completed <strong>verify your identity - Enterprise account</strong> can use the API to apply for SMS qualifications. If your current Alibaba Cloud account has completed <strong>verify your identity - Individual account</strong>, apply for qualifications through the SMS Service <a href="https://dysms.console.aliyun.com/domestic/text/qualification/add">console</a>, or <a href="https://help.aliyun.com/document_detail/37178.html">upgrade to verify your identity - Enterprise account</a>. <a href="https://myaccount.console.aliyun.com/cert-info">View my account verification type</a></li>
     * <li>Batch applications for SMS qualifications are not supported. Leave an interval of at least 5 seconds between applications.</li>
     * </ul>
     * 
     * @param request the request parameters of SubmitSmsQualification  SubmitSmsQualificationRequest
     * @return SubmitSmsQualificationResponse
     */
    @Override
    public CompletableFuture<SubmitSmsQualificationResponse> submitSmsQualification(SubmitSmsQualificationRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("SubmitSmsQualification").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(SubmitSmsQualificationResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<SubmitSmsQualificationResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <ul>
     * <li>Each template can have up to 20 tags attached.</li>
     * <li>Tag keys must be unique for the same template. If two tags with the same key but different values are set for a template, the new value overwrites the old value.</li>
     * <li>This feature applies only to China site domestic text messages of Short Message Service.</li>
     * </ul>
     * <h3>QPS limit</h3>
     * <p>The single-user QPS limit for this operation is 50 calls per second. If this limit is exceeded, the API call is throttled, which may affect your business. Call this operation appropriately.</p>
     * 
     * @param request the request parameters of TagResources  TagResourcesRequest
     * @return TagResourcesResponse
     */
    @Override
    public CompletableFuture<TagResourcesResponse> tagResources(TagResourcesRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("TagResources").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(TagResourcesResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<TagResourcesResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <h3>QPS limit</h3>
     * <p>The QPS limit per user for this operation is 50 calls per second. If the limit is exceeded, API calls will be throttled, which may affect your business. Please call the operation reasonably.</p>
     * 
     * @param request the request parameters of UntagResources  UntagResourcesRequest
     * @return UntagResourcesResponse
     */
    @Override
    public CompletableFuture<UntagResourcesResponse> untagResources(UntagResourcesRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("UntagResources").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(UntagResourcesResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<UntagResourcesResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * @param request the request parameters of UpdateExtCodeSign  UpdateExtCodeSignRequest
     * @return UpdateExtCodeSignResponse
     */
    @Override
    public CompletableFuture<UpdateExtCodeSignResponse> updateExtCodeSign(UpdateExtCodeSignRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("UpdateExtCodeSign").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(UpdateExtCodeSignResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<UpdateExtCodeSignResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <h2>Before you begin</h2>
     * <p>Use the <a href="~~UpgradeToRCSSignature~~">UpgradeToRCSSignature</a> operation to upgrade a text SMS signature to a 5G message signature.</p>
     * <h2>Instructions</h2>
     * <ul>
     * <li>The edited signature information is resubmitted for review and takes effect after approval.</li>
     * <li>The signature name SignName cannot be modified. It is used only to locate the 5G signature to edit.</li>
     * </ul>
     * <h3>QPS limit</h3>
     * <p>The QPS limit for this operation is 50 calls per second per user. Requests that exceed this limit are throttled. Use this operation responsibly.</p>
     * 
     * @param request the request parameters of UpdateRCSSignature  UpdateRCSSignatureRequest
     * @return UpdateRCSSignatureResponse
     */
    @Override
    public CompletableFuture<UpdateRCSSignatureResponse> updateRCSSignature(UpdateRCSSignatureRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("UpdateRCSSignature").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(UpdateRCSSignatureResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<UpdateRCSSignatureResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <ul>
     * <li>Qualifications under review cannot be modified. Wait for the review process to finish or <a href="https://dysms.console.aliyun.com/domestic/text/qualification">withdraw the application</a> in the Short Message Service console before making modifications.</li>
     * <li>Modified SMS qualifications <strong>must be reviewed again</strong> (including approved qualifications). Upload materials that meet the specifications according to the <a href="https://help.aliyun.com/document_detail/2384377.html">qualification material instructions</a>.</li>
     * <li>You <strong>cannot modify</strong> the qualification name, application purpose, or unified social credit code.</li>
     * <li>Batch modification of SMS qualifications is not supported. Leave an interval of at least 5 seconds between modifications.</li>
     * </ul>
     * 
     * @param request the request parameters of UpdateSmsQualification  UpdateSmsQualificationRequest
     * @return UpdateSmsQualificationResponse
     */
    @Override
    public CompletableFuture<UpdateSmsQualificationResponse> updateSmsQualification(UpdateSmsQualificationRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("UpdateSmsQualification").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(UpdateSmsQualificationResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<UpdateSmsQualificationResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <ul>
     * <li>For details about the changes between the new and original API operations, see <a href="https://help.aliyun.com/document_detail/2806975.html">Announcement on updating the signature and template API operations of Short Message Service</a>.</li>
     * <li>You can modify signatures that <strong>failed the review</strong> or <strong>have been approved</strong>. For more information, see <a href="https://help.aliyun.com/document_detail/65990.html">Suggestions for handling SMS review failures</a>. Call this API operation to modify the signature and resubmit it for review.</li>
     * <li>This API operation does not support editing the name of a signature that <strong>failed the review</strong>. To edit the name, go to the console. <a href="https://dysms.console.aliyun.com/domestic/text/sign">Short Message Service signature console</a>.</li>
     * <li>Signature information applied for through API operations is synchronized to the Short Message Service console. For related operations on signatures in the console, see <a href="https://help.aliyun.com/document_detail/108073.html">SMS signatures</a>.</li>
     * </ul>
     * 
     * @param request the request parameters of UpdateSmsSign  UpdateSmsSignRequest
     * @return UpdateSmsSignResponse
     */
    @Override
    public CompletableFuture<UpdateSmsSignResponse> updateSmsSign(UpdateSmsSignRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("UpdateSmsSign").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(UpdateSmsSignResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<UpdateSmsSignResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <ul>
     * <li>For details about the changes between the new and original operations, see <a href="https://help.aliyun.com/document_detail/2806975.html">Announcement on updating signature and Related operations for Short Message Service</a>.</li>
     * <li>Only templates that failed the review can be modified. Refer to <a href="https://help.aliyun.com/document_detail/65990.html">Suggestions for handling SMS review failures</a>, modify the template by calling this operation, and resubmit it for review.</li>
     * <li>Template modifications made through this operation are synchronized to the Short Message Service console. For console-based Related operations, see <a href="https://help.aliyun.com/document_detail/108085.html">SMS templates</a>.</li>
     * </ul>
     * <h3>QPS limit</h3>
     * <p>The single-user QPS limit for this operation is 1,000 calls per second. If this limit is exceeded, the API calls are throttled, which may affect your business. Call this operation as appropriate.</p>
     * 
     * @param request the request parameters of UpdateSmsTemplate  UpdateSmsTemplateRequest
     * @return UpdateSmsTemplateResponse
     */
    @Override
    public CompletableFuture<UpdateSmsTemplateResponse> updateSmsTemplate(UpdateSmsTemplateRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("UpdateSmsTemplate").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(UpdateSmsTemplateResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<UpdateSmsTemplateResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Upgrades an approved SMS signature to a 5G message signature. After a successful upgrade, the system assigns a unique SignId and ChatbotCode to the signature for use in subsequent 5G message sending.</p>
     * <h2>Before you begin</h2>
     * <ul>
     * <li>You have created an SMS signature in the SMS console, and the signature approval status is <strong>Approved</strong>.</li>
     * <li>You have activated the 5G message service.</li>
     * </ul>
     * <h2>Usage notes</h2>
     * <ul>
     * <li>After you submit a signature upgrade, the carrier must review it.</li>
     * <li>The fileKey for the Logo and BackgroundImage parameters must be obtained by uploading files through the <a href="~~GetOSSInfoForUploadFile~~">GetOSSInfoForUploadFile</a> operation.</li>
     * </ul>
     * 
     * @param request the request parameters of UpgradeToRCSSignature  UpgradeToRCSSignatureRequest
     * @return UpgradeToRCSSignatureResponse
     */
    @Override
    public CompletableFuture<UpgradeToRCSSignatureResponse> upgradeToRCSSignature(UpgradeToRCSSignatureRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("UpgradeToRCSSignature").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(UpgradeToRCSSignatureResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<UpgradeToRCSSignatureResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <ul>
     * <li>Call the <a href="~~RequiredPhoneCode~~">Get phone verification code</a> operation first. Alibaba Cloud will send an SMS verification code to the phone number you provided.</li>
     * <li>This operation does not affect the SMS qualification application process and is only used to verify the SMS verification code. When actually applying, pass the verification code in the <code>CertifyCode</code> parameter of the <a href="~~SubmitSmsQualification~~">Apply for SMS qualification</a> operation.</li>
     * </ul>
     * 
     * @param request the request parameters of ValidPhoneCode  ValidPhoneCodeRequest
     * @return ValidPhoneCodeResponse
     */
    @Override
    public CompletableFuture<ValidPhoneCodeResponse> validPhoneCode(ValidPhoneCodeRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("ValidPhoneCode").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(ValidPhoneCodeResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<ValidPhoneCodeResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * @param request the request parameters of VerifyLogisticsSmsMailNo  VerifyLogisticsSmsMailNoRequest
     * @return VerifyLogisticsSmsMailNoResponse
     */
    @Override
    public CompletableFuture<VerifyLogisticsSmsMailNoResponse> verifyLogisticsSmsMailNo(VerifyLogisticsSmsMailNoRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("VerifyLogisticsSmsMailNo").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(VerifyLogisticsSmsMailNoResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<VerifyLogisticsSmsMailNoResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

}
