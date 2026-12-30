// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.realtranslationagent20260622;

import com.aliyun.core.utils.SdkAutoCloseable;
import com.aliyun.sdk.service.realtranslationagent20260622.models.*;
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
    CompletableFuture<CancelTranslationTaskResponse> cancelTranslationTask(CancelTranslationTaskRequest request);

    /**
     * @param request the request parameters of GetOriginalFileUrl  GetOriginalFileUrlRequest
     * @return GetOriginalFileUrlResponse
     */
    CompletableFuture<GetOriginalFileUrlResponse> getOriginalFileUrl(GetOriginalFileUrlRequest request);

    /**
     * @param request the request parameters of GetSubtitleUploadCredential  GetSubtitleUploadCredentialRequest
     * @return GetSubtitleUploadCredentialResponse
     */
    CompletableFuture<GetSubtitleUploadCredentialResponse> getSubtitleUploadCredential(GetSubtitleUploadCredentialRequest request);

    /**
     * @param request the request parameters of GetTranslatedFileUrl  GetTranslatedFileUrlRequest
     * @return GetTranslatedFileUrlResponse
     */
    CompletableFuture<GetTranslatedFileUrlResponse> getTranslatedFileUrl(GetTranslatedFileUrlRequest request);

    /**
     * @param request the request parameters of GetTranslationTask  GetTranslationTaskRequest
     * @return GetTranslationTaskResponse
     */
    CompletableFuture<GetTranslationTaskResponse> getTranslationTask(GetTranslationTaskRequest request);

    /**
     * @param request the request parameters of ListTranslationTasks  ListTranslationTasksRequest
     * @return ListTranslationTasksResponse
     */
    CompletableFuture<ListTranslationTasksResponse> listTranslationTasks(ListTranslationTasksRequest request);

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
    CompletableFuture<SubmitTranslationTaskResponse> submitTranslationTask(SubmitTranslationTaskRequest request);

}
