// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.realtranslationagent20260622;

import com.aliyun.core.http.*;
import com.aliyun.sdk.service.realtranslationagent20260622.models.*;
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
        this.product = "RealTranslationAgent";
        this.version = "2026-06-22";
        this.endpointRule = "regional";
        this.endpointMap = CommonUtil.buildMap(
            new TeaPair("public", "realtranslationagent.aliyuncs.com")
        );
        this.REQUEST = TeaRequest.create().setProduct(product).setEndpointRule(endpointRule).setEndpointMap(endpointMap).setVersion(version);
    }

    @Override
    public void close() {
        this.handler.close();
    }

    /**
     * <b>description</b> :
     * <p><em>Billing description</em>*
     * After the task is successfully canceled, the Credits frozen for this translation task will be fully refunded to your account.
     * <strong>Before you begin</strong></p>
     * <ul>
     * <li>This operation only supports canceling translation tasks that are in the processing state. Tasks that are completed or failed cannot be canceled.</li>
     * </ul>
     * 
     * @param request the request parameters of CancelTranslationTask  CancelTranslationTaskRequest
     * @return CancelTranslationTaskResponse
     */
    @Override
    public CompletableFuture<CancelTranslationTaskResponse> cancelTranslationTask(CancelTranslationTaskRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("CancelTranslationTask").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(CancelTranslationTaskResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<CancelTranslationTaskResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * @param request the request parameters of GetOriginalFileUrl  GetOriginalFileUrlRequest
     * @return GetOriginalFileUrlResponse
     */
    @Override
    public CompletableFuture<GetOriginalFileUrlResponse> getOriginalFileUrl(GetOriginalFileUrlRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("GetOriginalFileUrl").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(GetOriginalFileUrlResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<GetOriginalFileUrlResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * @param request the request parameters of GetSubtitleUploadCredential  GetSubtitleUploadCredentialRequest
     * @return GetSubtitleUploadCredentialResponse
     */
    @Override
    public CompletableFuture<GetSubtitleUploadCredentialResponse> getSubtitleUploadCredential(GetSubtitleUploadCredentialRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("GetSubtitleUploadCredential").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(GetSubtitleUploadCredentialResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<GetSubtitleUploadCredentialResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * @param request the request parameters of GetTranslatedFileUrl  GetTranslatedFileUrlRequest
     * @return GetTranslatedFileUrlResponse
     */
    @Override
    public CompletableFuture<GetTranslatedFileUrlResponse> getTranslatedFileUrl(GetTranslatedFileUrlRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("GetTranslatedFileUrl").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(GetTranslatedFileUrlResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<GetTranslatedFileUrlResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * @param request the request parameters of GetTranslationTask  GetTranslationTaskRequest
     * @return GetTranslationTaskResponse
     */
    @Override
    public CompletableFuture<GetTranslationTaskResponse> getTranslationTask(GetTranslationTaskRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("GetTranslationTask").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(GetTranslationTaskResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<GetTranslationTaskResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * @param request the request parameters of ListTranslationTasks  ListTranslationTasksRequest
     * @return ListTranslationTasksResponse
     */
    @Override
    public CompletableFuture<ListTranslationTasksResponse> listTranslationTasks(ListTranslationTasksRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("ListTranslationTasks").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(ListTranslationTasksResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<ListTranslationTasksResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p><em>Billing</em>*
     * This operation consumes credits. Before you submit a translation task, make sure that your account has a sufficient credit balance. After you call <code>UploadTranslationFile</code>, you can check the <code>CreditsAvailable</code> field in the response to confirm whether the current balance meets the requirements of the translation task. For billing details, refer to the <code>CreditBreakdown</code> field.
     * <strong>Task submission</strong></p>
     * <ul>
     * <li>To submit a new translation task, pass the <code>TaskId</code> returned by the <code>UploadTranslationFile</code> operation.</li>
     * <li>To resubmit a historical task for translation, pass the ID of a previously submitted translation task, which is <code>BaseTaskId</code>.</li>
     * <li>You must pass either <code>TaskId</code> or <code>BaseTaskId</code>. You cannot pass both at the same time.
     * <strong>Precautions</strong></li>
     * <li>The <code>Style</code> parameter takes effect only when the file to be translated is a PPT file. This parameter does not take effect for files in other formats.</li>
     * <li>For a new task, you can obtain the list of available fonts from the <code>Fonts</code> field in the response of <code>UploadTranslationFile</code>. For a historical task that is resubmitted for translation, you can obtain the list of available fonts by calling the <code>GetTranslationTask</code> operation.</li>
     * </ul>
     * 
     * @param request the request parameters of SubmitTranslationTask  SubmitTranslationTaskRequest
     * @return SubmitTranslationTaskResponse
     */
    @Override
    public CompletableFuture<SubmitTranslationTaskResponse> submitTranslationTask(SubmitTranslationTaskRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("SubmitTranslationTask").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(SubmitTranslationTaskResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<SubmitTranslationTaskResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

}
