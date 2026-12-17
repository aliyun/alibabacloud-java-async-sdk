// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.mts20140618;

import com.aliyun.core.utils.SdkAutoCloseable;
import com.aliyun.sdk.service.mts20140618.models.*;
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
     * <p>Activates a media workflow that is in the inactive state. When a media workflow is in the active state, you cannot modify the workflow information, such as the name, topology, and trigger mode. A newly created workflow is in the Active state by default and does not require manual activation.</p>
     * <h2>QPS limit</h2>
     * <p>The QPS limit for a single user is 100 calls per second. If the limit is exceeded, API calls are throttled, which may affect your business. Make API calls at a reasonable rate. For more information, see <a href="https://help.aliyun.com/document_detail/342832.html">QPS limit</a>.</p>
     * 
     * @param request the request parameters of ActivateMediaWorkflow  ActivateMediaWorkflowRequest
     * @return ActivateMediaWorkflowResponse
     */
    CompletableFuture<ActivateMediaWorkflowResponse> activateMediaWorkflow(ActivateMediaWorkflowRequest request);

    /**
     * <b>description</b> :
     * <ul>
     * <li>If you have existing videos in OSS, you can use this operation to process them without re-uploading the videos to OSS. If a workflow is configured, OSS automatically notifies ApsaraVideo Media Processing (MPS) after a media file is uploaded to OSS. Based on the configured OSS bucket, the object automatically matches and triggers an active workflow. Therefore, you usually do not need to manually call the AddMedia operation to process files.</li>
     * <li>Media information is automatically retrieved only when an active workflow is specified to process the media file. If no workflow is specified or a workflow in another state is specified, media information is not retrieved.</li>
     * </ul>
     * <h2>QPS limit</h2>
     * <p>The QPS limit for a single user for this operation is 100 calls per second. If the limit is exceeded, API calls are throttled, which may affect your business. Make API calls properly. For more information, see <a href="https://help.aliyun.com/document_detail/342832.html">QPS limits</a>.</p>
     * 
     * @param request the request parameters of AddMedia  AddMediaRequest
     * @return AddMediaResponse
     */
    CompletableFuture<AddMediaResponse> addMedia(AddMediaRequest request);

    /**
     * <b>description</b> :
     * <p>You can call this operation to add only one tag. To add multiple tags at a time, you can call the <a href="https://help.aliyun.com/document_detail/44464.html">UpdateMedia</a> operation.</p>
     * <h3>QPS limit</h3>
     * <p>You can call this operation up to 100 times per second per account. Requests that exceed this limit are dropped and you will experience service interruptions. We recommend that you take note of this limit when you call this operation. For more information, see <a href="https://help.aliyun.com/document_detail/342832.html">QPS limit</a>.</p>
     * 
     * @param request the request parameters of AddMediaTag  AddMediaTagRequest
     * @return AddMediaTagResponse
     */
    CompletableFuture<AddMediaTagResponse> addMediaTag(AddMediaTagRequest request);

    /**
     * <b>description</b> :
     * <ul>
     * <li>This operation defines the topology (DAG), activities, and dependencies of a media workflow. For more information about activities, see <a href="https://help.aliyun.com/document_detail/68494.html">Introduction to media workflow activities</a>. Workflows created by using this operation can be viewed and called in the ApsaraVideo Media Processing console.</li>
     * <li>ApsaraVideo Media Processing media workflows can only be automatically triggered by prefixes (file paths). They cannot be triggered by file name extensions. For detailed trigger rules, see <a href="https://help.aliyun.com/document_detail/68574.html">File trigger matching rules for media workflows</a>.</li>
     * </ul>
     * <h2>QPS limit</h2>
     * <p>The QPS limit for a single user is 100 calls per second. If the limit is exceeded, API calls are throttled, which may affect your business. Call the API operation at a reasonable rate. For more information, see <a href="https://help.aliyun.com/document_detail/342832.html">QPS limits</a>.</p>
     * 
     * @param request the request parameters of AddMediaWorkflow  AddMediaWorkflowRequest
     * @return AddMediaWorkflowResponse
     */
    CompletableFuture<AddMediaWorkflowResponse> addMediaWorkflow(AddMediaWorkflowRequest request);

    /**
     * @param request the request parameters of AddPipeline  AddPipelineRequest
     * @return AddPipelineResponse
     */
    CompletableFuture<AddPipelineResponse> addPipeline(AddPipelineRequest request);

    /**
     * <b>description</b> :
     * <p>The template added by this operation specifies the analysis algorithms used in a smart tagging job. You can combine different parameters based on your actual business requirements.</p>
     * <h2>QPS limit</h2>
     * <p>The QPS limit for a single user is 100 calls per second. If the limit is exceeded, API calls are throttled, which may affect your business. Make API calls at a reasonable rate. For more information, see <a href="https://help.aliyun.com/document_detail/342832.html">QPS limit</a>.</p>
     * 
     * @param request the request parameters of AddSmarttagTemplate  AddSmarttagTemplateRequest
     * @return AddSmarttagTemplateResponse
     */
    CompletableFuture<AddSmarttagTemplateResponse> addSmarttagTemplate(AddSmarttagTemplateRequest request);

    /**
     * <b>description</b> :
     * <p>The request parameters of this operation include container information, video stream settings, and audio stream settings. If you do not configure a specific part, the corresponding information is not included in the output stream transcoded by using the template.</p>
     * <h2>QPS limit</h2>
     * <p>The QPS limit for a single user is 100 calls per second. If the limit is exceeded, API calls are throttled, which may affect your business. Make API calls at a reasonable rate. For more information, see <a href="https://help.aliyun.com/document_detail/342832.html">QPS limits</a>.</p>
     * 
     * @param request the request parameters of AddTemplate  AddTemplateRequest
     * @return AddTemplateResponse
     */
    CompletableFuture<AddTemplateResponse> addTemplate(AddTemplateRequest request);

    /**
     * <b>description</b> :
     * <p>After you create a watermark template by calling this operation, you can specify the watermark template and watermark asset when you <a href="https://help.aliyun.com/document_detail/29226.html">submit a transcoding job</a>. This allows you to add watermark information to the output video.</p>
     * <h3>QPS limit</h3>
     * <p>You can call this operation up to 100 times per second per account. Requests that exceed this limit are dropped and you will experience service interruptions. We recommend that you take note of this limit when you call this operation. For more information, see <a href="https://help.aliyun.com/document_detail/342832.html">QPS limit</a>.</p>
     * 
     * @param request the request parameters of AddWaterMarkTemplate  AddWaterMarkTemplateRequest
     * @return AddWaterMarkTemplateResponse
     */
    CompletableFuture<AddWaterMarkTemplateResponse> addWaterMarkTemplate(AddWaterMarkTemplateRequest request);

    /**
     * <b>description</b> :
     * <p>Before you call this operation to bind an input media bucket, you must create a media bucket. For more information, see <a href="https://help.aliyun.com/document_detail/42430.html">Add media buckets</a>.</p>
     * <h3>QPS limit</h3>
     * <p>You can call this operation up to 100 times per second per account. Requests that exceed this limit are dropped and you will experience service interruptions. We recommend that you take note of this limit when you call this operation. For more information, see <a href="https://help.aliyun.com/document_detail/342832.html">QPS limit</a>.</p>
     * 
     * @param request the request parameters of BindInputBucket  BindInputBucketRequest
     * @return BindInputBucketResponse
     */
    CompletableFuture<BindInputBucketResponse> bindInputBucket(BindInputBucketRequest request);

    /**
     * <b>description</b> :
     * <p>Before you call this operation to bind an output media bucket to the media library, you must create a media bucket. For more information, see <a href="https://help.aliyun.com/document_detail/42430.html">Add media buckets</a>.</p>
     * <h3>QPS limit</h3>
     * <p>You can call this operation up to 100 times per second per account. Requests that exceed this limit are dropped and you will experience service interruptions. We recommend that you take note of this limit when you call this operation. For more information, see <a href="https://help.aliyun.com/document_detail/342832.html">QPS limit</a>.</p>
     * 
     * @param request the request parameters of BindOutputBucket  BindOutputBucketRequest
     * @return BindOutputBucketResponse
     */
    CompletableFuture<BindOutputBucketResponse> bindOutputBucket(BindOutputBucketRequest request);

    /**
     * <b>description</b> :
     * <p>  You can cancel a transcoding job only if the job is in the Submitted state.</p>
     * <ul>
     * <li>We recommend that you call the <strong>UpdatePipeline</strong> operation to set the status of the ApsaraVideo Media Processing (MPS) queue to Paused before you cancel a job. This suspends job scheduling in the MPS queue. After the job is canceled, you must set the status of the MPS queue back to Active so that the other jobs in the MPS queue can be scheduled.</li>
     * </ul>
     * <h3>QPS limit</h3>
     * <p>You can call this operation up to 100 times per second per account. Requests that exceed this limit are dropped and you will experience service interruptions. We recommend that you take note of this limit when you call this operation. For more information, see <a href="https://help.aliyun.com/document_detail/342832.html">QPS limit</a>.</p>
     * 
     * @param request the request parameters of CancelJob  CancelJobRequest
     * @return CancelJobResponse
     */
    CompletableFuture<CancelJobResponse> cancelJob(CancelJobRequest request);

    /**
     * <b>description</b> :
     * <p>This operation is currently supported in the China (Beijing), China (Shanghai), and China (Hangzhou) regions. Other regions are not supported.</p>
     * <h2>QPS limit</h2>
     * <p>The QPS limit per user for this operation is 50 calls per second. If the limit is exceeded, API calls are throttled, which may affect your business. Make API calls at a reasonable rate. For more information, see <a href="https://help.aliyun.com/document_detail/342832.html">QPS limits</a>.</p>
     * 
     * @param request the request parameters of CreateCustomEntity  CreateCustomEntityRequest
     * @return CreateCustomEntityResponse
     */
    CompletableFuture<CreateCustomEntityResponse> createCustomEntity(CreateCustomEntityRequest request);

    /**
     * <b>description</b> :
     * <ul>
     * <li>This operation is currently supported only in the China (Beijing), China (Shanghai), and China (Hangzhou) regions.</li>
     * <li>To use self-registered objects or landmarks (taking objects as an example): create a custom object library and a custom object entity. After creation, register images for the custom object entity. After registration, create Template A that includes the self-registered object library, submit an analysis job by using Template A, and then query the results.</li>
     * </ul>
     * <h2>QPS limits</h2>
     * <p>The QPS limit for a single user is 50 calls per second. If the limit is exceeded, API calls are throttled, which may affect your services. Make API calls at a reasonable rate. For more information, see <a href="https://help.aliyun.com/document_detail/342832.html">QPS limits</a>.</p>
     * 
     * @param request the request parameters of CreateCustomGroup  CreateCustomGroupRequest
     * @return CreateCustomGroupResponse
     */
    CompletableFuture<CreateCustomGroupResponse> createCustomGroup(CreateCustomGroupRequest request);

    /**
     * <b>description</b> :
     * <ul>
     * <li>This operation creates video, audio, image, and text DNA libraries.</li>
     * <li>Text DNA-related operations are currently supported only in the China (Shanghai) region.</li>
     * <li>By default, each user can create up to 5 fingerprint libraries. To increase the quota, submit a ticket. You can call the SubmitFpDBDeleteJob operation to delete unused fingerprint libraries.</li>
     * </ul>
     * <h2>QPS limit</h2>
     * <p>The QPS limit for this operation is 100 requests per second per user. If the limit is exceeded, API calls are throttled, which may affect your services. Make API calls at a reasonable rate. For more information, see <a href="https://help.aliyun.com/document_detail/342832.html">QPS limits</a>.</p>
     * 
     * @param request the request parameters of CreateFpShotDB  CreateFpShotDBRequest
     * @return CreateFpShotDBResponse
     */
    CompletableFuture<CreateFpShotDBResponse> createFpShotDB(CreateFpShotDBRequest request);

    /**
     * <b>description</b> :
     * <ul>
     * <li>You can modify the information about a media workflow when it is deactivated.</li>
     * <li>After a media workflow is deleted or deactivated, it becomes unavailable. If you upload a file to the bucket path specified for the workflow, the workflow is not automatically triggered.
     * &lt;props=&quot;china&quot;&gt;<blockquote>
     * <p>Notice: Deleting or deactivating a media workflow does not affect submitted jobs. If you delete or deactivate a workflow after submitting a job, the job that is already queued for processing cannot be canceled. The job will be executed as usual and you will be charged for it.</p>
     * </blockquote>
     * </li>
     * </ul>
     * <h2>QPS limits</h2>
     * <p>The Queries Per Second (QPS) limit per user for this API operation is 100. If the number of calls per second exceeds the limit, throttling is triggered, which may affect your business. Call this API operation at a reasonable frequency. For more information, see <a href="https://help.aliyun.com/document_detail/342832.html">QPS limits</a>.</p>
     * 
     * @param request the request parameters of DeactivateMediaWorkflow  DeactivateMediaWorkflowRequest
     * @return DeactivateMediaWorkflowResponse
     */
    CompletableFuture<DeactivateMediaWorkflowResponse> deactivateMediaWorkflow(DeactivateMediaWorkflowRequest request);

    /**
     * <b>description</b> :
     * <p>This operation is currently supported in the China (Beijing), China (Shanghai), and China (Hangzhou) regions. Other regions are not supported.</p>
     * <h2>QPS limits</h2>
     * <p>The QPS limit per user for this operation is 50 calls per second. If the limit is exceeded, API calls are throttled, which may affect your business. Make API calls at a reasonable rate. For more information, see <a href="https://help.aliyun.com/document_detail/342832.html">QPS limits</a>.</p>
     * 
     * @param request the request parameters of DeleteCustomEntity  DeleteCustomEntityRequest
     * @return DeleteCustomEntityResponse
     */
    CompletableFuture<DeleteCustomEntityResponse> deleteCustomEntity(DeleteCustomEntityRequest request);

    /**
     * <b>description</b> :
     * <p>This operation is currently supported only in the China (Beijing), China (Shanghai), and China (Hangzhou) regions. Other regions are not supported.</p>
     * <h2>QPS limit</h2>
     * <p>The QPS limit for a single user is 50 calls per second. If the limit is exceeded, API calls are throttled, which may affect your services. Make API calls at a reasonable rate. For more information, see <a href="https://help.aliyun.com/document_detail/342832.html">QPS limits</a>.</p>
     * 
     * @param request the request parameters of DeleteCustomGroup  DeleteCustomGroupRequest
     * @return DeleteCustomGroupResponse
     */
    CompletableFuture<DeleteCustomGroupResponse> deleteCustomGroup(DeleteCustomGroupRequest request);

    /**
     * <b>description</b> :
     * <p>This operation is currently supported only in the China (Beijing), China (Shanghai), and China (Hangzhou) regions.</p>
     * <h2>QPS limit</h2>
     * <p>The QPS limit per user for this operation is 50 calls per second. If the limit is exceeded, API calls are throttled, which may affect your business. Make API calls at a reasonable rate. For more information, see <a href="https://help.aliyun.com/document_detail/342832.html">QPS limits</a>.</p>
     * 
     * @param request the request parameters of DeleteCustomView  DeleteCustomViewRequest
     * @return DeleteCustomViewResponse
     */
    CompletableFuture<DeleteCustomViewResponse> deleteCustomView(DeleteCustomViewRequest request);

    /**
     * <b>description</b> :
     * <p>This operation allows you to logically delete a media file. The media file can no longer be processed, but the corresponding objects in the input and output Object Storage Service (OSS) buckets are retained.</p>
     * <h3>QPS limit</h3>
     * <p>You can call this operation up to 100 times per second per account. Requests that exceed this limit are dropped and you will experience service interruptions. We recommend that you take note of this limit when you call this operation. For more information, see <a href="https://help.aliyun.com/document_detail/342832.html">QPS limit</a>.</p>
     * 
     * @param request the request parameters of DeleteMedia  DeleteMediaRequest
     * @return DeleteMediaResponse
     */
    CompletableFuture<DeleteMediaResponse> deleteMedia(DeleteMediaRequest request);

    /**
     * <b>description</b> :
     * <p>You can call this operation to remove only one tag at a time.</p>
     * <h3>QPS limit</h3>
     * <p>You can call this operation up to 100 times per second per account. Requests that exceed this limit are dropped and you will experience service interruptions. We recommend that you take note of this limit when you call this operation. For more information, see <a href="https://help.aliyun.com/document_detail/342832.html">QPS limit</a>.</p>
     * 
     * @param request the request parameters of DeleteMediaTag  DeleteMediaTagRequest
     * @return DeleteMediaTagResponse
     */
    CompletableFuture<DeleteMediaTagResponse> deleteMediaTag(DeleteMediaTagRequest request);

    /**
     * <b>description</b> :
     * <p>After a workflow is deleted or disabled, it becomes unavailable. In this case, if you upload a file to the bucket path specified by the workflow, the workflow is not automatically triggered.
     * &lt;props=&quot;china&quot;&gt;</p>
     * <blockquote>
     * <p>Notice: Deleting or disabling a workflow does not affect submitted jobs. If you delete or disable a workflow after submitting a job, jobs that have entered the processing queue cannot be canceled. They are executed normally and you are charged accordingly.</p>
     * </blockquote>
     * <h2>QPS limit</h2>
     * <p>The QPS limit for a single user calling this API operation is 100 calls per second. If the limit is exceeded, API calls are throttled, which may affect your business. Make API calls at a reasonable rate. For more information, see <a href="https://help.aliyun.com/document_detail/342832.html">QPS limit</a>.</p>
     * 
     * @param request the request parameters of DeleteMediaWorkflow  DeleteMediaWorkflowRequest
     * @return DeleteMediaWorkflowResponse
     */
    CompletableFuture<DeleteMediaWorkflowResponse> deleteMediaWorkflow(DeleteMediaWorkflowRequest request);

    /**
     * <b>description</b> :
     * <p>You can call this operation to delete only one MPS queue at a time.</p>
     * <h3>QPS limit</h3>
     * <p>You can call this operation up to 100 times per second per account. Requests that exceed this limit are dropped and you will experience service interruptions. We recommend that you take note of this limit when you call this operation. For more information, see <a href="https://help.aliyun.com/document_detail/342832.html">QPS limit</a>.</p>
     * 
     * @param request the request parameters of DeletePipeline  DeletePipelineRequest
     * @return DeletePipelineResponse
     */
    CompletableFuture<DeletePipelineResponse> deletePipeline(DeletePipelineRequest request);

    /**
     * <b>description</b> :
     * <p>You can delete only one template at a time by calling this operation.</p>
     * <h2>QPS limits</h2>
     * <p>The QPS limit per user is 100 calls per second. If this limit is exceeded, API calls are throttled, which may affect your services. Call this operation at a reasonable frequency. For more information, see <a href="https://help.aliyun.com/document_detail/342832.html">QPS limits</a>.</p>
     * 
     * @param request the request parameters of DeleteSmarttagTemplate  DeleteSmarttagTemplateRequest
     * @return DeleteSmarttagTemplateResponse
     */
    CompletableFuture<DeleteSmarttagTemplateResponse> deleteSmarttagTemplate(DeleteSmarttagTemplateRequest request);

    /**
     * <b>description</b> :
     * <p>A custom transcoding template cannot be deleted if it is being used by a job that has been submitted.</p>
     * <h3>QPS limit</h3>
     * <p>You can call this operation up to 100 times per second per account. Requests that exceed this limit are dropped and you will experience service interruptions. We recommend that you take note of this limit when you call this operation. For more information, see <a href="https://help.aliyun.com/document_detail/342832.html">QPS limit</a>.</p>
     * 
     * @param request the request parameters of DeleteTemplate  DeleteTemplateRequest
     * @return DeleteTemplateResponse
     */
    CompletableFuture<DeleteTemplateResponse> deleteTemplate(DeleteTemplateRequest request);

    /**
     * <b>description</b> :
     * <p>A watermark template cannot be deleted if it is being used by a submitted job.</p>
     * <h3>QPS limit</h3>
     * <p>You can call this operation up to 100 times per second per account. Requests that exceed this limit are dropped and you will experience service interruptions. We recommend that you take note of this limit when you call this operation. For more information, see <a href="https://help.aliyun.com/document_detail/342832.html">QPS limit</a>.</p>
     * 
     * @param request the request parameters of DeleteWaterMarkTemplate  DeleteWaterMarkTemplateRequest
     * @return DeleteWaterMarkTemplateResponse
     */
    CompletableFuture<DeleteWaterMarkTemplateResponse> deleteWaterMarkTemplate(DeleteWaterMarkTemplateRequest request);

    /**
     * <b>description</b> :
     * <ul>
     * <li>The moderation results are synchronously returned after the moderation is completed.</li>
     * <li>The image and text moderation feature is currently available in the China (Beijing), China (Shanghai), and Singapore regions. Other regions are not supported.</li>
     * </ul>
     * <h2>QPS limits</h2>
     * <p>The QPS limit per user is 100 calls per second. If the limit is exceeded, API calls are throttled, which may affect your business. Make API calls at a reasonable frequency. For more information, see <a href="https://help.aliyun.com/document_detail/342832.html">QPS limits</a>.</p>
     * 
     * @param request the request parameters of ImAudit  ImAuditRequest
     * @return ImAuditResponse
     */
    CompletableFuture<ImAuditResponse> imAudit(ImAuditRequest request);

    /**
     * <b>description</b> :
     * <ul>
     * <li>This operation imports text in batches into a text DNA library by extracting and saving text features.</li>
     * <li>Text DNA features are currently supported only in the China (Shanghai) region.</li>
     * </ul>
     * <h2>QPS limits</h2>
     * <p>The QPS limit per user for this operation is 100 calls per second. If this limit is exceeded, API calls are throttled, which may affect your services. Make API calls at a reasonable rate. For more information, see <a href="https://help.aliyun.com/document_detail/342832.html">QPS limits</a>.</p>
     * 
     * @param request the request parameters of ImportFpShotJob  ImportFpShotJobRequest
     * @return ImportFpShotJobResponse
     */
    CompletableFuture<ImportFpShotJobResponse> importFpShotJob(ImportFpShotJobRequest request);

    /**
     * <b>description</b> :
     * <p>A maximum of 100 media buckets can be returned.</p>
     * <h3>QPS limit</h3>
     * <p>You can call this operation up to 10 times per second per account. Requests that exceed this limit are dropped and you will experience service interruptions. We recommend that you take note of this limit when you call this operation. For more information, see <a href="https://help.aliyun.com/document_detail/342832.html">QPS limit</a>.</p>
     * 
     * @param request the request parameters of ListAllMediaBucket  ListAllMediaBucketRequest
     * @return ListAllMediaBucketResponse
     */
    CompletableFuture<ListAllMediaBucketResponse> listAllMediaBucket(ListAllMediaBucketRequest request);

    /**
     * <b>description</b> :
     * <p>This API operation is currently available only in the China (Beijing), China (Shanghai), and China (Hangzhou) regions.</p>
     * <h2>QPS limits</h2>
     * <p>The QPS limit per user for this API operation is 50 queries per second. If the limit is exceeded, API calls are throttled, which may affect your services. Call the API operation at a reasonable rate. For more information, see <a href="https://help.aliyun.com/document_detail/342832.html">QPS limits</a>.</p>
     * 
     * @param request the request parameters of ListCustomEntities  ListCustomEntitiesRequest
     * @return ListCustomEntitiesResponse
     */
    CompletableFuture<ListCustomEntitiesResponse> listCustomEntities(ListCustomEntitiesRequest request);

    /**
     * <b>description</b> :
     * <p>This API operation is currently available only in the China (Beijing), China (Shanghai), and China (Hangzhou) regions.</p>
     * <h2>QPS limits</h2>
     * <p>The QPS limit per user is 50 calls per second. If the limit is exceeded, API calls are throttled, which may affect your business. Call the API operation at a reasonable frequency. For more information, see <a href="https://help.aliyun.com/document_detail/342832.html">QPS limits</a>.</p>
     * 
     * @param request the request parameters of ListCustomGroups  ListCustomGroupsRequest
     * @return ListCustomGroupsResponse
     */
    CompletableFuture<ListCustomGroupsResponse> listCustomGroups(ListCustomGroupsRequest request);

    /**
     * <b>description</b> :
     * <p>This operation queries by person ID and person library ID. If neither is specified, all person libraries and face information of the current Resource Access Management (RAM) user are listed by default.</p>
     * <h2>QPS limit</h2>
     * <p>The single-user QPS limit for this operation is 100 calls per second. If this limit is exceeded, the API invocation is throttled, which may affect your business. Invoke this operation appropriately. For more information, see <a href="https://help.aliyun.com/document_detail/342832.html">QPS limit</a>.</p>
     * 
     * @param request the request parameters of ListCustomPersons  ListCustomPersonsRequest
     * @return ListCustomPersonsResponse
     */
    CompletableFuture<ListCustomPersonsResponse> listCustomPersons(ListCustomPersonsRequest request);

    /**
     * <b>description</b> :
     * <p>This operation is currently supported in the China (Beijing), China (Shanghai), and China (Hangzhou) regions. Other regions are not supported.</p>
     * <h2>QPS limits</h2>
     * <p>The QPS limit for a single user is 50 calls per second. If the limit is exceeded, API calls are throttled, which may affect your services. Make API calls at a reasonable frequency. For more information, see <a href="https://help.aliyun.com/document_detail/342832.html">QPS limits</a>.</p>
     * 
     * @param request the request parameters of ListCustomViews  ListCustomViewsRequest
     * @return ListCustomViewsResponse
     */
    CompletableFuture<ListCustomViewsResponse> listCustomViews(ListCustomViewsRequest request);

    /**
     * <b>description</b> :
     * <ul>
     * <li>This operation returns the status and information of DNA libraries based on their IDs.</li>
     * <li>Text DNA-related features are currently supported only in the China (Shanghai) region.</li>
     * <li>You can query up to 10 DNA libraries in a single call.</li>
     * </ul>
     * <h2>QPS limits</h2>
     * <p>The QPS limit for a single user is 100 calls per second. If the limit is exceeded, API calls are throttled, which may affect your business. Make API calls at a reasonable rate. For more information, see <a href="https://help.aliyun.com/document_detail/342832.html">QPS limits</a>.</p>
     * 
     * @param request the request parameters of ListFpShotDB  ListFpShotDBRequest
     * @return ListFpShotDBResponse
     */
    CompletableFuture<ListFpShotDBResponse> listFpShotDB(ListFpShotDBRequest request);

    /**
     * <b>description</b> :
     * <ul>
     * <li>This operation queries the file list by media fingerprint library ID and supports paging.</li>
     * <li>This operation is currently available in the China (Beijing), China (Hangzhou), China (Shanghai), Asia-Pacific Southeast 1 (Singapore), and Saudi Arabia (Riyadh) regions.</li>
     * </ul>
     * <h2>QPS limit</h2>
     * <p>A single user can invoke this operation up to 100 times per second. If the number of calls per second exceeds the limit, throttling is triggered. This may affect your business. Manage your calls appropriately. For more information, see <a href="https://help.aliyun.com/document_detail/342832.html">QPS limit</a>.</p>
     * 
     * @param request the request parameters of ListFpShotFiles  ListFpShotFilesRequest
     * @return ListFpShotFilesResponse
     */
    CompletableFuture<ListFpShotFilesResponse> listFpShotFiles(ListFpShotFilesRequest request);

    /**
     * <b>description</b> :
     * <p>Text fingerprint-related API operations are currently supported only in the China (Shanghai) region.</p>
     * <h2>QPS limits</h2>
     * <p>The QPS limit for a single user is 100 queries per second. If the limit is exceeded, API calls are throttled, which may affect your business. Make API calls at a reasonable rate. For more information, see <a href="https://help.aliyun.com/document_detail/342832.html">QPS limits</a>.</p>
     * 
     * @param request the request parameters of ListFpShotImportJob  ListFpShotImportJobRequest
     * @return ListFpShotImportJobResponse
     */
    CompletableFuture<ListFpShotImportJobResponse> listFpShotImportJob(ListFpShotImportJobRequest request);

    /**
     * <b>description</b> :
     * <ul>
     * <li>By default, the response returned by this operation is sorted in descending order of CreationTime.</li>
     * <li>This operation returns only the nodes created within the last 90 days. If the specified time range is less than 90 days, the nodes are returned based on the actual Settings time.</li>
     * <li>You can perform a filtered query based on the Settings of request parameters such as the job status, creation time range, and MPS queue.</li>
     * <li>By default, data in different regions within the same account is not interconnected in ApsaraVideo Media Processing. Before you invoke this operation, confirm that the region you specify is the same as the region where the files to be queried are stored. Otherwise, it may result in a failed API invocation or inconsistent information.</li>
     * </ul>
     * <h2>QPS limit</h2>
     * <p>The QPS limit for a single user is 100 invocations per second. If the limit is exceeded, API invocations are throttled, which may affect your business. Make API invocations at a reasonable rate. For more information, see <a href="https://help.aliyun.com/document_detail/342832.html">QPS limit</a>.</p>
     * 
     * @param request the request parameters of ListJob  ListJobRequest
     * @return ListJobResponse
     */
    CompletableFuture<ListJobResponse> listJob(ListJobRequest request);

    /**
     * <b>description</b> :
     * <p>This operation returns only the execution instances from the last 90 days.</p>
     * <h2>QPS limits</h2>
     * <p>The QPS limit for a single user is 100 calls per second. If the limit is exceeded, API calls are throttled, which may affect your business. Make API calls at a reasonable frequency. For more information, see <a href="https://help.aliyun.com/document_detail/342832.html">QPS limits</a>.</p>
     * 
     * @param request the request parameters of ListMediaWorkflowExecutions  ListMediaWorkflowExecutionsRequest
     * @return ListMediaWorkflowExecutionsResponse
     */
    CompletableFuture<ListMediaWorkflowExecutionsResponse> listMediaWorkflowExecutions(ListMediaWorkflowExecutionsRequest request);

    /**
     * <b>description</b> :
     * <p>This operation queries up to 10 template analysis jobs at a time.</p>
     * <h2>QPS limits</h2>
     * <p>The QPS limit for a single user is 100 queries per second. If the limit is exceeded, API calls are throttled, which may affect your business. Make API calls at a reasonable frequency. For more information, see <a href="https://help.aliyun.com/document_detail/342832.html">QPS limits</a>.</p>
     * 
     * @param request the request parameters of QueryAnalysisJobList  QueryAnalysisJobListRequest
     * @return QueryAnalysisJobListResponse
     */
    CompletableFuture<QueryAnalysisJobListResponse> queryAnalysisJobList(QueryAnalysisJobListRequest request);

    /**
     * <b>description</b> :
     * <p>Currently, digital watermarking API operations are supported only in the China (Shanghai) and China (Beijing) regions.</p>
     * 
     * @param request the request parameters of QueryCopyrightExtractJob  QueryCopyrightExtractJobRequest
     * @return QueryCopyrightExtractJobResponse
     */
    CompletableFuture<QueryCopyrightExtractJobResponse> queryCopyrightExtractJob(QueryCopyrightExtractJobRequest request);

    /**
     * <b>description</b> :
     * <ul>
     * <li>Currently, digital watermarking API operations are supported only in the China (Shanghai) and China (Beijing) regions. </li>
     * <li>The maximum time range for querying historical data (job information) is six months.</li>
     * </ul>
     * 
     * @param request the request parameters of QueryCopyrightJob  QueryCopyrightJobRequest
     * @return QueryCopyrightJobResponse
     */
    CompletableFuture<QueryCopyrightJobResponse> queryCopyrightJob(QueryCopyrightJobRequest request);

    /**
     * <b>description</b> :
     * <p>This operation queries jobs based on the IDs of jobs that clear or delete DNA libraries. If no IDs are specified, a list of the latest 20 jobs is returned by default.</p>
     * <h2>QPS limits</h2>
     * <p>The QPS limit for a single user is 100 calls per second. If the limit is exceeded, API calls are throttled, which may affect your services. Call this operation properly. For more information, see <a href="https://help.aliyun.com/document_detail/342832.html">QPS limits</a>.</p>
     * 
     * @param request the request parameters of QueryFpDBDeleteJobList  QueryFpDBDeleteJobListRequest
     * @return QueryFpDBDeleteJobListResponse
     */
    CompletableFuture<QueryFpDBDeleteJobListResponse> queryFpDBDeleteJobList(QueryFpDBDeleteJobListRequest request);

    /**
     * <b>description</b> :
     * <p>This operation queries the details of DNA file deletion jobs by job ID. If no job ID is specified, it returns a list of the 20 most recent jobs.</p>
     * <h2>QPS limits</h2>
     * <p>The QPS limit for a single user is 100 calls per second. If the limit is exceeded, API calls are throttled, which may affect your business. Make API calls at a reasonable rate. For more information, see <a href="https://help.aliyun.com/document_detail/342832.html">QPS limits</a>.</p>
     * 
     * @param request the request parameters of QueryFpFileDeleteJobList  QueryFpFileDeleteJobListRequest
     * @return QueryFpFileDeleteJobListResponse
     */
    CompletableFuture<QueryFpFileDeleteJobListResponse> queryFpFileDeleteJobList(QueryFpFileDeleteJobListRequest request);

    /**
     * <b>description</b> :
     * <ul>
     * <li>After you submit a DNA job, the DNA service performs DNA comparison. You can call this operation to query the job results.</li>
     * <li>Querying text DNA jobs is currently supported only in the China (Shanghai) region.</li>
     * <li>This operation supports querying DNA job information only within the last six months.</li>
     * </ul>
     * <h2>QPS limits</h2>
     * <p>The QPS limit for a single user is 100 calls per second. If the limit is exceeded, API calls are throttled, which may affect your business. Make API calls properly. For more information, see <a href="https://help.aliyun.com/document_detail/342832.html">QPS limits</a>.</p>
     * 
     * @param request the request parameters of QueryFpShotJobList  QueryFpShotJobListRequest
     * @return QueryFpShotJobListResponse
     */
    CompletableFuture<QueryFpShotJobListResponse> queryFpShotJobList(QueryFpShotJobListRequest request);

    /**
     * <b>description</b> :
     * <ul>
     * <li>The query results of this operation contain the processing results of the corresponding request algorithm.</li>
     * <li>If the response contains only RequestId and JobId, confirm whether the job is an intelligent production job.</li>
     * </ul>
     * <h2>QPS limit</h2>
     * <p>The queries per second (QPS) limit for a single user of this operation is 100. If the limit is exceeded, API calls are throttled, which may affect your business. Call this operation appropriately. For more information, see <a href="https://help.aliyun.com/document_detail/342832.html">QPS limit</a>.</p>
     * 
     * @param request the request parameters of QueryIProductionJob  QueryIProductionJobRequest
     * @return QueryIProductionJobResponse
     */
    CompletableFuture<QueryIProductionJobResponse> queryIProductionJob(QueryIProductionJobRequest request);

    /**
     * <b>description</b> :
     * <ul>
     * <li>This operation queries up to 10 transcoding jobs at a time.</li>
     * <li>If you do not specify JobIds, the <code>InvalidParameter</code> error code is returned.</li>
     * </ul>
     * <h2>QPS limit</h2>
     * <p>The QPS limit for a single user is 100 queries per second. If the limit is exceeded, API calls are throttled, which may affect your business. Make API calls at a reasonable frequency. For more information, see <a href="https://help.aliyun.com/document_detail/342832.html">QPS limit</a>.</p>
     * 
     * @param request the request parameters of QueryJobList  QueryJobListRequest
     * @return QueryJobListResponse
     */
    CompletableFuture<QueryJobListResponse> queryJobList(QueryJobListRequest request);

    /**
     * <b>description</b> :
     * <p>In the content moderation results, the video section is organized into a timeline sorted by timestamp in ascending order. If the video is very long, the query returns only the first page of results. To query the full results of the video section, call this operation separately.</p>
     * <h2>QPS limit</h2>
     * <p>The QPS limit for a single user for this operation is 100 queries per second. If the limit is exceeded, API calls are throttled, which may affect your business. Make API calls at a reasonable rate. For more information, see <a href="https://help.aliyun.com/document_detail/342832.html">QPS limit</a>.</p>
     * 
     * @param request the request parameters of QueryMediaCensorJobDetail  QueryMediaCensorJobDetailRequest
     * @return QueryMediaCensorJobDetailResponse
     */
    CompletableFuture<QueryMediaCensorJobDetailResponse> queryMediaCensorJobDetail(QueryMediaCensorJobDetailRequest request);

    /**
     * <b>description</b> :
     * <p>This operation only supports querying content moderation jobs from the past three months.</p>
     * <h2>QPS limits</h2>
     * <p>The QPS limit for a single user is 100 queries per second. If the limit is exceeded, API calls are throttled, which may affect your services. Make API calls at a reasonable rate. For more information, see <a href="https://help.aliyun.com/document_detail/342832.html">QPS limits</a>.</p>
     * 
     * @param request the request parameters of QueryMediaCensorJobList  QueryMediaCensorJobListRequest
     * @return QueryMediaCensorJobListResponse
     */
    CompletableFuture<QueryMediaCensorJobListResponse> queryMediaCensorJobList(QueryMediaCensorJobListRequest request);

    /**
     * <b>description</b> :
     * <ul>
     * <li>In asynchronous mode, media information can be queried only after the Message Service (MNS) callback for the <strong><a href="https://help.aliyun.com/document_detail/602827.html">Submit a media information analysis job</a></strong> operation succeeds. If you cannot query the media information after a long period of time, the media information analysis job may have failed.</li>
     * <li>You can query up to 10 media information analysis jobs at a time by calling this operation.</li>
     * <li>By default, the response elements are sorted in descending order of CreationTime.</li>
     * </ul>
     * <h2>QPS limit</h2>
     * <p>The queries per second (QPS) limit for a single user is 100. If the limit is exceeded, API calls are throttled, which may affect your business. Call this operation at a reasonable frequency. For more information, see <a href="https://help.aliyun.com/document_detail/342832.html">QPS limits</a>.</p>
     * 
     * @param request the request parameters of QueryMediaInfoJobList  QueryMediaInfoJobListRequest
     * @return QueryMediaInfoJobListResponse
     */
    CompletableFuture<QueryMediaInfoJobListResponse> queryMediaInfoJobList(QueryMediaInfoJobListRequest request);

    /**
     * <b>description</b> :
     * <p>This operation queries up to 10 media files at a time.</p>
     * <h2>QPS limit</h2>
     * <p>The QPS limit for this operation is 100 requests per second per user. If the limit is exceeded, API calls are throttled, which may affect your business. Make API calls at a reasonable rate. For more information, see <a href="https://help.aliyun.com/document_detail/342832.html">QPS limits</a>.</p>
     * 
     * @param request the request parameters of QueryMediaList  QueryMediaListRequest
     * @return QueryMediaListResponse
     */
    CompletableFuture<QueryMediaListResponse> queryMediaList(QueryMediaListRequest request);

    /**
     * <b>description</b> :
     * <ul>
     * <li>This operation queries up to 10 media files at a time.</li>
     * <li>Before you call this operation, call the <a href="https://help.aliyun.com/document_detail/44458.html">Add media</a> operation to add media files, and then call this operation to query media information.</li>
     * <li>This operation only supports querying file information processed by workflows. For newly uploaded media files, the file information obtained by using this operation is complete only after the workflow execution is completed. To obtain video data information for non-workflow processing tasks, you must call the <a href="https://help.aliyun.com/document_detail/29220.html">SubmitMediaInfoJob</a> operation to submit a media information analysis job before you can view the information.</li>
     * </ul>
     * <h2>QPS limits</h2>
     * <p>The QPS limit for a single user is 100 queries per second. If the limit is exceeded, API calls are throttled, which may affect your business. Make API calls at a reasonable rate. For more information, see <a href="https://help.aliyun.com/document_detail/342832.html">QPS limits</a>.</p>
     * 
     * @param request the request parameters of QueryMediaListByURL  QueryMediaListByURLRequest
     * @return QueryMediaListByURLResponse
     */
    CompletableFuture<QueryMediaListByURLResponse> queryMediaListByURL(QueryMediaListByURLRequest request);

    /**
     * <b>description</b> :
     * <ul>
     * <li>This operation queries up to 10 media workflow execute instances at a time.</li>
     * <li>Make sure that the MPS queue used in the workflow is in the enabling status. Otherwise, the workflow may not operate in a Normal state. For example, the workflow streaming node may be displayed as invalid, or the workflow status may remain stuck in the commit state.</li>
     * </ul>
     * <h2>QPS limit</h2>
     * <p>The QPS limit for a single user is 100 times per second. If the limit is exceeded, API invoke requests are throttled, which may affect your business. Invoke APIs at a reasonable frequency. For more information, see <a href="https://help.aliyun.com/document_detail/342832.html">QPS limit</a>.</p>
     * 
     * @param request the request parameters of QueryMediaWorkflowExecutionList  QueryMediaWorkflowExecutionListRequest
     * @return QueryMediaWorkflowExecutionListResponse
     */
    CompletableFuture<QueryMediaWorkflowExecutionListResponse> queryMediaWorkflowExecutionList(QueryMediaWorkflowExecutionListRequest request);

    /**
     * <b>description</b> :
     * <p>This operation queries up to 10 media workflows at a time.</p>
     * <h2>QPS limits</h2>
     * <p>The QPS limit for a single user is 100 queries per second. If the limit is exceeded, API calls are throttled, which may affect your business. Make API calls at a reasonable rate. For more information, see <a href="https://help.aliyun.com/document_detail/342832.html">QPS limits</a>.</p>
     * 
     * @param request the request parameters of QueryMediaWorkflowList  QueryMediaWorkflowListRequest
     * @return QueryMediaWorkflowListResponse
     */
    CompletableFuture<QueryMediaWorkflowListResponse> queryMediaWorkflowList(QueryMediaWorkflowListRequest request);

    /**
     * <b>description</b> :
     * <ul>
     * <li>You can query up to 10 MPS queues at a time by calling this operation.</li>
     * <li>If the response contains <code>&quot;Code&quot;: &quot;InvalidIdentity.ServiceDisabled&quot;,&quot;Message&quot;: &quot;The request identity was not allowed operated.&quot;,&quot;Recommend&quot;</code>, check whether you have the permissions on ApsaraVideo Media Processing (whether the AliyunMTSDefaultRole role is authorized) and whether your account has overdue payments.</li>
     * </ul>
     * <h2>QPS limits</h2>
     * <p>The QPS limit for a single user is 100 calls per second. If the limit is exceeded, API calls are throttled, which may affect your business. Make API calls properly. For more information, see <a href="https://help.aliyun.com/document_detail/342832.html">QPS limits</a>.</p>
     * 
     * @param request the request parameters of QueryPipelineList  QueryPipelineListRequest
     * @return QueryPipelineListResponse
     */
    CompletableFuture<QueryPipelineListResponse> queryPipelineList(QueryPipelineListRequest request);

    /**
     * <b>description</b> :
     * <ul>
     * <li>The response data of this operation includes data obtained through intelligent algorithm analysis, such as figures, scenes, and keywords in a video.</li>
     * <li>The smart tag feature is currently available only in the China (Beijing), China (Shanghai), and China (Hangzhou) regions. Other regions are not supported.</li>
     * </ul>
     * <h3>QPS limit</h3>
     * <p>The queries per second (QPS) limit on this API operation is 100 calls per second for a single user. If the limit is exceeded, API calls are throttled, which may affect your business. Plan your API calls accordingly. For more information, see <a href="https://help.aliyun.com/document_detail/342832.html">QPS limit</a>.</p>
     * 
     * @param request the request parameters of QuerySmarttagJob  QuerySmarttagJobRequest
     * @return QuerySmarttagJobResponse
     */
    CompletableFuture<QuerySmarttagJobResponse> querySmarttagJob(QuerySmarttagJobRequest request);

    /**
     * <b>description</b> :
     * <p>This operation queries a template by template ID. If no template ID is specified, all templates of the current Resource Access Management (RAM) user are queried by default.</p>
     * <h2>QPS limit</h2>
     * <p>The single-user QPS limit for this operation is 100 calls per second. If this limit is exceeded, the API invoke is throttled, which may affect your business. Invoke this operation appropriately. For more information, see <a href="https://help.aliyun.com/document_detail/342832.html">QPS limit</a>.</p>
     * 
     * @param request the request parameters of QuerySmarttagTemplateList  QuerySmarttagTemplateListRequest
     * @return QuerySmarttagTemplateListResponse
     */
    CompletableFuture<QuerySmarttagTemplateListResponse> querySmarttagTemplateList(QuerySmarttagTemplateListRequest request);

    /**
     * <b>description</b> :
     * <ul>
     * <li>You can specify multiple snapshot job IDs (SnapshotJobIds) to query. Alternatively, you can perform a paging query by filtering conditions such as snapshot status, creation time, and MPS queue without specifying specific snapshot job IDs.</li>
     * <li>This operation can query up to 10 snapshot jobs at a time.</li>
     * <li>By default, the response of this operation is sorted in descending order of CreationTime.</li>
     * </ul>
     * <h2>QPS limit</h2>
     * <p>The queries per second (QPS) limit for a single user is 100 calls per second. If the limit is exceeded, API calls are throttled, which may affect your business. Call the API properly. For more information, see <a href="https://help.aliyun.com/document_detail/342832.html">QPS limits</a>.</p>
     * 
     * @param request the request parameters of QuerySnapshotJobList  QuerySnapshotJobListRequest
     * @return QuerySnapshotJobListResponse
     */
    CompletableFuture<QuerySnapshotJobListResponse> querySnapshotJobList(QuerySnapshotJobListRequest request);

    /**
     * <b>description</b> :
     * <p>You can query the information of up to 10 templates in a single request.</p>
     * <h2>QPS limit</h2>
     * <p>The QPS limit for a single user is 100 requests per second. If the limit is exceeded, API calls are throttled, which may affect your services. Make API calls at a reasonable rate. For more information, see <a href="https://help.aliyun.com/document_detail/342832.html">QPS limits</a>.</p>
     * 
     * @param request the request parameters of QueryTemplateList  QueryTemplateListRequest
     * @return QueryTemplateListResponse
     */
    CompletableFuture<QueryTemplateListResponse> queryTemplateList(QueryTemplateListRequest request);

    /**
     * <b>description</b> :
     * <p>Currently, API operations related to digital watermarking are supported only in the China (Shanghai) and China (Beijing) regions.</p>
     * 
     * @param request the request parameters of QueryTraceAbJob  QueryTraceAbJobRequest
     * @return QueryTraceAbJobResponse
     */
    CompletableFuture<QueryTraceAbJobResponse> queryTraceAbJob(QueryTraceAbJobRequest request);

    /**
     * <b>description</b> :
     * <p>Digital watermarking API operations are currently supported only in the China (Shanghai) and China (Beijing) regions.</p>
     * 
     * @param request the request parameters of QueryTraceExtractJob  QueryTraceExtractJobRequest
     * @return QueryTraceExtractJobResponse
     */
    CompletableFuture<QueryTraceExtractJobResponse> queryTraceExtractJob(QueryTraceExtractJobRequest request);

    /**
     * <b>description</b> :
     * <ul>
     * <li>Currently, API operations related to digital watermarking are supported only in the China (Shanghai) and China (Beijing) regions.</li>
     * <li>The signature authentication for the absolute path of the M3U8 file generated by a video tracing watermark M3U8 job is valid for 24 hours starting from the completion of the job. Query the result promptly. After the signature authentication expires, the watermark information of the job cannot be queried. To obtain the information after expiration, recommit the video tracing watermark M3U8 job.</li>
     * <li>The maximum time range for querying historical data (job information) is six months.</li>
     * </ul>
     * 
     * @param request the request parameters of QueryTraceM3u8Job  QueryTraceM3u8JobRequest
     * @return QueryTraceM3u8JobResponse
     */
    CompletableFuture<QueryTraceM3u8JobResponse> queryTraceM3u8Job(QueryTraceM3u8JobRequest request);

    /**
     * <b>description</b> :
     * <p>You can call this operation to query up to 10 watermark templates at a time.</p>
     * <h3>QPS limit</h3>
     * <p>You can call this operation up to 100 times per second per account. Requests that exceed this limit are dropped and you will experience service interruptions. We recommend that you take note of this limit when you call this operation. For more information, see <a href="https://help.aliyun.com/document_detail/342832.html">QPS limit</a>.</p>
     * 
     * @param request the request parameters of QueryWaterMarkTemplateList  QueryWaterMarkTemplateListRequest
     * @return QueryWaterMarkTemplateListResponse
     */
    CompletableFuture<QueryWaterMarkTemplateListResponse> queryWaterMarkTemplateList(QueryWaterMarkTemplateListRequest request);

    /**
     * <b>description</b> :
     * <ul>
     * <li>This operation can register only one custom face at a time.</li>
     * <li>You can register up to 10 images for a single custom face.</li>
     * </ul>
     * <h2>Rate limit</h2>
     * <p>The rate limit for a single user is 100 calls per second. If the limit is exceeded, API calls are throttled, which may affect your services. Call the API at a reasonable frequency. For more information, see <a href="https://help.aliyun.com/document_detail/342832.html">QPS limits</a>.</p>
     * 
     * @param request the request parameters of RegisterCustomFace  RegisterCustomFaceRequest
     * @return RegisterCustomFaceResponse
     */
    CompletableFuture<RegisterCustomFaceResponse> registerCustomFace(RegisterCustomFaceRequest request);

    /**
     * <b>description</b> :
     * <p>This API operation is currently supported in the China (Beijing), China (Shanghai), and China (Hangzhou) regions. Other regions are not supported.</p>
     * <h2>QPS limits</h2>
     * <p>The QPS limit per user for this API operation is 50 calls per second. If this limit is exceeded, API calls are throttled, which may affect your services. Call this API operation at a reasonable frequency. For more information, see <a href="https://help.aliyun.com/document_detail/342832.html">QPS limits</a>.</p>
     * 
     * @param request the request parameters of RegisterCustomView  RegisterCustomViewRequest
     * @return RegisterCustomViewResponse
     */
    CompletableFuture<RegisterCustomViewResponse> registerCustomView(RegisterCustomViewRequest request);

    /**
     * <b>description</b> :
     * <p>This operation searches for media workflows by workflow state. If no state is specified, workflows in all states are searched by default.</p>
     * <h2>QPS limits</h2>
     * <p>The queries per second (QPS) limit per user is 100. If the limit is exceeded, API calls are throttled, which may affect your services. Call the operation at a reasonable frequency. For more information, see <a href="https://help.aliyun.com/document_detail/342832.html">QPS limits</a>.</p>
     * 
     * @param request the request parameters of SearchMediaWorkflow  SearchMediaWorkflowRequest
     * @return SearchMediaWorkflowResponse
     */
    CompletableFuture<SearchMediaWorkflowResponse> searchMediaWorkflow(SearchMediaWorkflowRequest request);

    /**
     * <b>description</b> :
     * <p>This operation searches for MPS queues by status. If no status is specified, all MPS queues are searched by default.</p>
     * <h2>QPS limits</h2>
     * <p>The QPS limit for a single user is 100 calls per second. If the limit is exceeded, API calls are throttled, which may affect your business. Make API calls at a reasonable rate. For more information, see <a href="https://help.aliyun.com/document_detail/342832.html">QPS limits</a>.</p>
     * 
     * @param request the request parameters of SearchPipeline  SearchPipelineRequest
     * @return SearchPipelineResponse
     */
    CompletableFuture<SearchPipelineResponse> searchPipeline(SearchPipelineRequest request);

    /**
     * <b>description</b> :
     * <p>You can call this operation up to 100 times per second. If the number of calls per second exceeds the limit, throttling is triggered. As a result, your business may be affected. We recommend that you take note of the limit when you call this operation. For more information, see <a href="https://help.aliyun.com/document_detail/342832.html">QPS limit</a>.</p>
     * 
     * @param request the request parameters of SearchTemplate  SearchTemplateRequest
     * @return SearchTemplateResponse
     */
    CompletableFuture<SearchTemplateResponse> searchTemplate(SearchTemplateRequest request);

    /**
     * <b>description</b> :
     * <p>This operation searches for watermark templates by status. If no status is specified, all templates are searched by default.</p>
     * <h2>QPS limits</h2>
     * <p>The queries per second (QPS) limit for a single user is 100. If the limit is exceeded, API calls are throttled, which may affect your services. Call the operation at a reasonable rate. For more information, see <a href="https://help.aliyun.com/document_detail/342832.html">QPS limits</a>.</p>
     * 
     * @param request the request parameters of SearchWaterMarkTemplate  SearchWaterMarkTemplateRequest
     * @return SearchWaterMarkTemplateResponse
     */
    CompletableFuture<SearchWaterMarkTemplateResponse> searchWaterMarkTemplate(SearchWaterMarkTemplateRequest request);

    /**
     * <b>description</b> :
     * <ul>
     * <li>After you submit a job by calling this operation, ApsaraVideo Media Processing intelligently analyzes the input file and recommends preset templates that are suitable for the input file. You can obtain the template analysis job result by calling the <a href="https://help.aliyun.com/document_detail/29224.html">Query template analysis jobs</a> operation, or use the asynchronous notification mechanism.</li>
     * <li>The preset template analysis results are retained for only half a month from the time the results are generated. After half a month, the results are deleted. If you use a recommended preset template to submit a job after half a month, the transcoding job fails and the <code>AnalysisResultNotFound</code> error code is returned.</li>
     * </ul>
     * <h2>QPS limits</h2>
     * <p>The QPS limit for a single user is 100 calls per second. If the limit is exceeded, API calls are throttled, which may affect your business. Make API calls at a reasonable rate. For more information, see <a href="https://help.aliyun.com/document_detail/342832.html">QPS limits</a>.</p>
     * 
     * @param request the request parameters of SubmitAnalysisJob  SubmitAnalysisJobRequest
     * @return SubmitAnalysisJobResponse
     */
    CompletableFuture<SubmitAnalysisJobResponse> submitAnalysisJob(SubmitAnalysisJobRequest request);

    /**
     * <b>description</b> :
     * <ul>
     * <li>Currently, digital watermarking-related API operations are only supported in the China (Shanghai) and China (Beijing) regions.</li>
     * <li>This is an <a href="https://help.aliyun.com/document_detail/3027615.html">asynchronous API operation</a>. After you submit a node, a node ID is returned. The node is not completed at this time and is queued to execute asynchronously in the background. The final result is sent through a callback notification. You can also call the <a href="https://help.aliyun.com/document_detail/2834790.html">Query copyright watermark extraction jobs</a> operation to query the node status.</li>
     * </ul>
     * 
     * @param request the request parameters of SubmitCopyrightExtractJob  SubmitCopyrightExtractJobRequest
     * @return SubmitCopyrightExtractJobResponse
     */
    CompletableFuture<SubmitCopyrightExtractJobResponse> submitCopyrightExtractJob(SubmitCopyrightExtractJobRequest request);

    /**
     * <b>description</b> :
     * <ul>
     * <li>By default, submitting a video copyright watermark job supports only videos that are 3 minutes or longer. If the video is too short, the API call may fail or produce no output. To add a copyright watermark to a short video that is less than 3 minutes long, you can specify this by using the Params parameter. For more information, see the parameter description.</li>
     * <li>Each API call for submitting a video copyright watermark job adds a watermark to a single video. Submitting multiple videos at the same time is not supported.</li>
     * <li>Digital watermark-related API operations are currently supported only in the China (Shanghai) and China (Beijing) regions. For more information about limits, see <a href="~~2527021#893034503fwvw~~">Digital watermarking</a>.</li>
     * <li>This API operation is an <a href="https://help.aliyun.com/document_detail/3027615.html">asynchronous operation</a>. After you submit a job, a job ID is returned. The job is not completed at this time and enters the background queue for asynchronous execution. The final result is notified by using a callback. You can also call the <a href="https://help.aliyun.com/document_detail/2834792.html">Query a video copyright watermark job</a> operation to query the job status.</li>
     * </ul>
     * 
     * @param request the request parameters of SubmitCopyrightJob  SubmitCopyrightJobRequest
     * @return SubmitCopyrightJobResponse
     */
    CompletableFuture<SubmitCopyrightJobResponse> submitCopyrightJob(SubmitCopyrightJobRequest request);

    /**
     * <b>description</b> :
     * <p>This operation clears or deletes a DNA library by specifying the DNA library ID. Clearing a DNA library removes all content in the library without deleting the library itself, whereas deleting a DNA library removes the library entirely. If the operation type is not specified, the DNA library is cleared by default. Note that new fingerprint libraries with a modelId in the range of [11, 14] only support the delete operation, which means DelType must be set to Delete.</p>
     * <h2>QPS limit</h2>
     * <p>The QPS limit for a single user is 100 calls per second. If the limit is exceeded, API calls are throttled, which may affect your business. Make API calls at a reasonable rate. For more information, see <a href="https://help.aliyun.com/document_detail/342832.html">QPS limits</a>.</p>
     * 
     * @param request the request parameters of SubmitFpDBDeleteJob  SubmitFpDBDeleteJobRequest
     * @return SubmitFpDBDeleteJobResponse
     */
    CompletableFuture<SubmitFpDBDeleteJobResponse> submitFpDBDeleteJob(SubmitFpDBDeleteJobRequest request);

    /**
     * <b>description</b> :
     * <ul>
     * <li>This operation deletes up to 200 DNA files at a time.</li>
     * <li>This operation is currently supported in the China (Beijing), China (Hangzhou), China (Shanghai), Singapore, and Saudi Arabia (Riyadh) regions.</li>
     * </ul>
     * <h2>QPS limits</h2>
     * <p>The QPS limit for a single user is 10 calls per second. If the limit is exceeded, API calls are throttled, which may affect your business. Make API calls at a reasonable rate. For more information, see <a href="https://help.aliyun.com/document_detail/342832.html">QPS limits</a>.</p>
     * 
     * @param request the request parameters of SubmitFpFileDeleteJob  SubmitFpFileDeleteJobRequest
     * @return SubmitFpFileDeleteJobResponse
     */
    CompletableFuture<SubmitFpFileDeleteJobResponse> submitFpFileDeleteJob(SubmitFpFileDeleteJobRequest request);

    /**
     * <b>description</b> :
     * <ul>
     * <li>You can call this operation to submit video, audio, image, and text DNA jobs.</li>
     * <li>This operation is an <a href="https://help.aliyun.com/document_detail/3027615.html">asynchronous operation</a>. After you submit a job, a job ID is returned. The job is not completed immediately but queued for asynchronous execution in the background. The final result is sent through a callback notification. You can also call the <a href="https://help.aliyun.com/document_detail/602896.html">Query DNA job results</a> operation to actively query the job status.</li>
     * <li>DNA-related operations are currently available in the China (Beijing), China (Shanghai), China (Hangzhou), Singapore, and Saudi Arabia (Riyadh) regions. The Saudi Arabia (Riyadh) region is operated by a partner. Other regions are not supported. Text DNA-related features are currently available only in the China (Shanghai) region.</li>
     * <li>Input file format limits:<ul>
     * <li>Image formats: JPEG, PNG, and BMP.</li>
     * <li>Video formats: MP4, AVI, MKV, MPG, TS, MOV, FLV, and MXF.</li>
     * <li>Video codecs: MPEG-2, MPEG-4, H.264, HEVC, and WMV.</li>
     * </ul>
     * </li>
     * <li>Text DNA scenarios: The library only supports importing long text strings with TextType=Text. For search, the input with TextType=ASR is the ASR recognition result, which is a JSON string array containing start, end, and text.</li>
     * </ul>
     * <h2>QPS limits</h2>
     * <p>The queries per second (QPS) limit on this operation is 100 per user. If the limit is exceeded, API calls are throttled, which may affect your business. Call this operation within the limit. For more information, see <a href="https://help.aliyun.com/document_detail/342832.html">QPS limits</a>.</p>
     * 
     * @param request the request parameters of SubmitFpShotJob  SubmitFpShotJobRequest
     * @return SubmitFpShotJobResponse
     */
    CompletableFuture<SubmitFpShotJobResponse> submitFpShotJob(SubmitFpShotJobRequest request);

    /**
     * <b>description</b> :
     * <p>Jobs committed by invoking this operation are executed in <a href="https://help.aliyun.com/document_detail/3027615.html">asynchronous mode</a>. The job is added to an MPS queue for scheduling and execution. You can invoke the <a href="https://help.aliyun.com/document_detail/170217.html">QueryIProductionJob</a> operation to query the job execution result, or use the asynchronous message notification mechanism to obtain the result.</p>
     * <h2>QPS limit</h2>
     * <p>You can call this operation up to 100 times per second per account. If the number of calls per second exceeds the limit, throttling is triggered. This may affect your business. For more information, see <a href="https://help.aliyun.com/document_detail/342832.html">QPS limit</a>.</p>
     * 
     * @param request the request parameters of SubmitIProductionJob  SubmitIProductionJobRequest
     * @return SubmitIProductionJobResponse
     */
    CompletableFuture<SubmitIProductionJobResponse> submitIProductionJob(SubmitIProductionJobRequest request);

    /**
     * <b>description</b> :
     * <ul>
     * <li>This operation currently supports transparent image watermarks. A transparent image watermark is a transparent image that contains invisible watermark information. You can place this image at the top layer of a web page to defend against attacks such as screenshot capturing. You must specify the Params, Output, and Message parameters.</li>
     * <li>This operation is available only in the China (Shanghai) region.</li>
     * <li>This operation is an <a href="https://help.aliyun.com/document_detail/3027615.html">asynchronous operation</a>. After you submit a job, the system returns a job ID. The job is not completed immediately and is queued for asynchronous execution in the background. The final result is returned through a callback notification.</li>
     * </ul>
     * 
     * @param request the request parameters of SubmitImageCopyright  SubmitImageCopyrightRequest
     * @return SubmitImageCopyrightResponse
     */
    CompletableFuture<SubmitImageCopyrightResponse> submitImageCopyright(SubmitImageCopyrightRequest request);

    /**
     * <b>description</b> :
     * <ul>
     * <li>A transcoding job is an <a href="https://help.aliyun.com/document_detail/3027615.html">asynchronous job</a>, and its completion time is not guaranteed. After you submit a transcoding job, the job is added to an ApsaraVideo Media Processing (MPS) queue for scheduling and execution. Therefore, when the operation returns, transcoding may not be complete. After the job completes, call the <a href="https://help.aliyun.com/document_detail/602836.html">Query transcoding jobs</a> operation to poll the execution result, or attach a Message Service (MNS) message to the MPS queue to receive the execution result. For more information, see &lt;props=&quot;china&quot;&gt;<a href="https://help.aliyun.com/document_detail/42618.html">Receive message notifications</a>&lt;props=&quot;intl&quot;&gt;<a href="https://www.alibabacloud.com/help/zh/apsaravideo-for-media-processing/latest/receive-message-notifications">Receive message notifications</a>.</li>
     * <li>The maximum size of a single input file is 100 GB. If the size exceeds 100 GB, the job may fail.</li>
     * <li>To transcode an input file by using a <strong>preset intelligent template</strong>, you must first call the operation that submits a preset template analysis job (<a href="https://help.aliyun.com/document_detail/29223.html">SubmitAnalysisJob</a>). After the analysis job succeeds, you can call the operation that queries template analysis jobs (<a href="https://help.aliyun.com/document_detail/29224.html">QueryAnalysisJobList</a>) to obtain the list of available preset templates for the input file. When you submit a transcoding job, the TemplateId parameter Settings must be an available preset template ID. If the template specified in the submitted transcoding job is not in the list of available preset templates, the transcoding job fails.</li>
     * <li>To transcode an input file by using a <strong>preset static template</strong>, you do not need to submit a template analysis job.</li>
     * <li>If you need to use multiple accounts in MPS, you can create a Resource Access Management (RAM) user for your Alibaba Cloud account and grant permissions to the user. For more information, see <a href="https://help.aliyun.com/document_detail/42841.html">Create a RAM user and grant permissions</a>. If you use different Alibaba Cloud accounts to submit and query a transcoding job, the query returns no data.
     * &lt;props=&quot;china&quot;&gt;- If your account has an overdue payment, the service is paused within 24 hours after the payment becomes overdue. For more information, see <a href="https://help.aliyun.com/document_detail/29203.html">Overdue payments</a>.</li>
     * <li>For more frequently asked questions about transcoding, see <a href="https://help.aliyun.com/document_detail/38986.html">ApsaraVideo Media Processing FAQ</a>.</li>
     * </ul>
     * <h2>QPS limit</h2>
     * <p>The single-user queries per second (QPS) limit for this operation is 100 requests per second. If you exceed this limit, API calls are throttled. This may affect your business. Call this operation as needed. For more information, see <a href="https://help.aliyun.com/document_detail/342832.html">QPS limit</a>.</p>
     * 
     * @param request the request parameters of SubmitJobs  SubmitJobsRequest
     * @return SubmitJobsResponse
     */
    CompletableFuture<SubmitJobsResponse> submitJobs(SubmitJobsRequest request);

    /**
     * <b>description</b> :
     * <ul>
     * <li>This is an <a href="https://help.aliyun.com/document_detail/3027615.html">asynchronous operation</a>. After you submit a task, the task ID is returned. The task is not yet complete at this point and enters a backend queue for asynchronous execution. The final result is sent through a callback notification. You can also proactively query the task status by calling <a href="https://help.aliyun.com/document_detail/91779.html">QueryMediaCensorJobDetail</a>.</li>
     * <li>The content moderation feature is currently available only in the China (Beijing), China (Shanghai), and Asia-Pacific Southeast 1 (Singapore) regions. Other regions are not supported.</li>
     * </ul>
     * <h2>QPS limit</h2>
     * <p>The queries per second (QPS) limit for a single user for this operation is 100. If the limit is exceeded, API calls are throttled, which may affect your business. Call this operation as needed. For more information, see <a href="https://help.aliyun.com/document_detail/342832.html">QPS limit</a>.</p>
     * 
     * @param request the request parameters of SubmitMediaCensorJob  SubmitMediaCensorJobRequest
     * @return SubmitMediaCensorJobResponse
     */
    CompletableFuture<SubmitMediaCensorJobResponse> submitMediaCensorJob(SubmitMediaCensorJobRequest request);

    /**
     * <b>description</b> :
     * <ul>
     * <li>Make sure that the file is successfully uploaded to OSS before you submit a media information analysis job. Otherwise, the job fails. You can check the file upload status by <strong>configuring OSS callback messages</strong>.</li>
     * <li>Media information analysis jobs support synchronous and asynchronous modes.</li>
     * <li>The asynchronous mode does not guarantee timeliness. After you submit a media information analysis job, the task is added to the MPS queue for scheduling and execution. Therefore, the job may not be generated when the API response is returned. After the execution is complete, you must call the <a href="https://help.aliyun.com/document_detail/602828.html">Query media information analysis jobs</a> operation to poll the execution result, or bind an MNS message to the MPS queue to receive the execution result. For more information, see &lt;props=&quot;china&quot;&gt;<a href="https://help.aliyun.com/document_detail/42618.html">Receive message notifications</a>&lt;props=&quot;intl&quot;&gt;<a href="https://www.alibabacloud.com/help/en/mps/receive-message-notifications/?spm=a2c63.p38356.0.0.b48576d2jxNSca">Receive message notifications</a>.</li>
     * </ul>
     * <h2>QPS limit</h2>
     * <p>The QPS limit for a single user is 50 calls per second. If the limit is exceeded, API calls are throttled, which may affect your business. Make API calls at a reasonable frequency. For more information, see <a href="https://help.aliyun.com/document_detail/342832.html">QPS limits</a>.</p>
     * 
     * @param request the request parameters of SubmitMediaInfoJob  SubmitMediaInfoJobRequest
     * @return SubmitMediaInfoJobResponse
     */
    CompletableFuture<SubmitMediaInfoJobResponse> submitMediaInfoJob(SubmitMediaInfoJobRequest request);

    /**
     * <b>description</b> :
     * <ul>
     * <li>When you call this operation to submit a smart tagging job, you must first configure the analysis type by using a template. For more information, see <a href="https://help.aliyun.com/document_detail/187759.html">Add a template</a>.</li>
     * <li>The smart tagging feature is available only in the China (Beijing), China (Shanghai), and China (Hangzhou) regions.</li>
     * <li>This operation is an <a href="https://help.aliyun.com/document_detail/3027615.html">asynchronous operation</a>. After you submit a job, a job ID is returned. The job is not completed at this time and is queued for asynchronous execution in the background. The final result is sent by using a callback notification. You can also call the <a href="https://help.aliyun.com/document_detail/602909.html">Query smart tagging jobs</a> operation to query the job status.</li>
     * <li>The default concurrency of a smart tagging MPS queue is 2. If you require a higher concurrency, &lt;props=&quot;china&quot;&gt;<a href="https://smartservice.console.aliyun.com/service/create-ticket?product=mts">submit a ticket</a>&lt;props=&quot;intl&quot;&gt;<a href="https://workorder-intl.console.aliyun.com/?spm=5176.12246746.top-nav.dticket.68797bbcm8H408#/ticket/add/?productId=1232">submit a ticket</a> to contact Alibaba Cloud technical support for evaluation and configuration.</li>
     * <li>Smart tagging jobs and related results are retained for 180 days and are automatically cleared after this period.</li>
     * </ul>
     * <h2>QPS limits</h2>
     * <p>The queries per second (QPS) limit for a single user calling this operation is 100. If the limit is exceeded, API calls are throttled, which may affect your business. Call the operation at a reasonable frequency. For more information, see <a href="https://help.aliyun.com/document_detail/342832.html">QPS limits</a>.</p>
     * 
     * @param request the request parameters of SubmitSmarttagJob  SubmitSmarttagJobRequest
     * @return SubmitSmarttagJobResponse
     */
    CompletableFuture<SubmitSmarttagJobResponse> submitSmarttagJob(SubmitSmarttagJobRequest request);

    /**
     * <b>description</b> :
     * <ul>
     * <li>The maximum size of a single input file is 100 GB. If the file size exceeds this limit, the job may fail.</li>
     * <li>Make sure that the file is uploaded to Object Storage Service (OSS) before you submit the snapshot job. Otherwise, the job fails. You can configure OSS callback messages to check the file upload status.</li>
     * <li>Snapshot jobs support synchronous and asynchronous modes.<ul>
     * <li>The synchronous mode supports only single-frame snapshots. The snapshot is generated when the API response is returned.</li>
     * <li>The <a href="https://help.aliyun.com/document_detail/3027615.html">asynchronous mode</a> does not guarantee real-time processing. After you submit a snapshot job, the task is added to an MPS queue for scheduling and execution. Therefore, the snapshot may not be generated when the API response is returned. After the job is completed, you must call the <a href="https://help.aliyun.com/document_detail/602858.html">query snapshot job result</a> operation to poll the execution result, or bind an MNS message to the MPS queue to receive the execution result. For more information, see &lt;props=&quot;china&quot;&gt;<a href="https://help.aliyun.com/document_detail/42618.html">Receive message notifications</a>&lt;props=&quot;intl&quot;&gt;<a href="https://www.alibabacloud.com/help/zh/apsaravideo-for-media-processing/latest/receive-message-notifications">Receive message notifications</a>.</li>
     * <li>If you specify the <strong>Interval</strong> or <strong>Num</strong> parameter, the asynchronous mode is used.</li>
     * </ul>
     * </li>
     * <li>Only JPG images can be generated.</li>
     * <li>For more information about snapshot FAQs, see <a href="https://help.aliyun.com/document_detail/60805.html">FAQ about snapshots</a>.</li>
     * </ul>
     * <h2>QPS limits</h2>
     * <p>The QPS limit for a single user is 50 calls per second. If the limit is exceeded, API calls are throttled, which may affect your business. Make API calls at a reasonable rate. For more information, see <a href="https://help.aliyun.com/document_detail/342832.html">QPS limits</a>.</p>
     * 
     * @param request the request parameters of SubmitSnapshotJob  SubmitSnapshotJobRequest
     * @return SubmitSnapshotJobResponse
     */
    CompletableFuture<SubmitSnapshotJobResponse> submitSnapshotJob(SubmitSnapshotJobRequest request);

    /**
     * <b>description</b> :
     * <ul>
     * <li>You can submit a video tracing watermark A/B stream job only for videos that are 3 minutes or longer. Processing shorter videos may cause the operation to fail or produce no output.</li>
     * <li>Digital watermark-related operations are currently available only in the China (Shanghai) and China (Beijing) regions.</li>
     * <li>This is an <a href="https://help.aliyun.com/document_detail/3027615.html">asynchronous operation</a>. After submission, the system returns a job ID and processes the job in the background. A callback notification delivers the final result. You can also call the <a href="https://help.aliyun.com/document_detail/2834788.html">QueryTraceAbJob</a> operation to query the job status.</li>
     * </ul>
     * 
     * @param request the request parameters of SubmitTraceAbJob  SubmitTraceAbJobRequest
     * @return SubmitTraceAbJobResponse
     */
    CompletableFuture<SubmitTraceAbJobResponse> submitTraceAbJob(SubmitTraceAbJobRequest request);

    /**
     * <b>description</b> :
     * <ul>
     * <li>Digital watermark APIs are available only in the China (Shanghai) and China (Beijing) regions.</li>
     * <li>This is an <a href="https://help.aliyun.com/document_detail/3027615.html">asynchronous API</a>. After you submit a job, a job ID is returned. The job is then queued for background processing. The final result is sent via a callback. You can also check the job status by calling the <a href="https://help.aliyun.com/document_detail/2834787.html">Query Trace Extraction Job</a> operation.</li>
     * </ul>
     * 
     * @param request the request parameters of SubmitTraceExtractJob  SubmitTraceExtractJobRequest
     * @return SubmitTraceExtractJobResponse
     */
    CompletableFuture<SubmitTraceExtractJobResponse> submitTraceExtractJob(SubmitTraceExtractJobRequest request);

    /**
     * <b>description</b> :
     * <ul>
     * <li>Before invoking this operation, invoke the operation for committing a video tracing watermark AB stream to obtain the media ID of the processed AB stream, and then invoke this operation.</li>
     * <li>Currently, operations related to digital watermarking are supported only in the China (Shanghai) and China (Beijing) regions.</li>
     * <li>This operation is an <a href="https://help.aliyun.com/document_detail/3027615.html">asynchronous operation</a>. After a node is committed, a node ID is returned. The node is not completed immediately but is queued and executed asynchronously in the background. The final result is notified through a callback. You can also invoke the <a href="https://help.aliyun.com/document_detail/2834784.html">Query a video tracing watermark M3U8 job</a> operation to query the node status.</li>
     * <li>The signature authentication for the M3U8 file generated by the video tracing watermark M3U8 job is valid for 24 hours starting from the completion of the job. Query the result promptly. After the signature authentication expires, the watermark information of the job cannot be queried. To obtain the watermark information after expiration, recommit the video tracing watermark M3U8 job.</li>
     * </ul>
     * 
     * @param request the request parameters of SubmitTraceM3u8Job  SubmitTraceM3u8JobRequest
     * @return SubmitTraceM3u8JobResponse
     */
    CompletableFuture<SubmitTraceM3u8JobResponse> submitTraceM3u8Job(SubmitTraceM3u8JobRequest request);

    /**
     * <b>description</b> :
     * <p>You can add labels to a custom person library or a person in two ways:</p>
     * <ul>
     * <li>Specify CategoryId, and set CategoryName and CategoryDescription.</li>
     * <li>Specify PersonId, and set PersonName and PersonDescription.
     * You can set both at the same time or set only one at a time.</li>
     * </ul>
     * <h2>Queries per second (QPS) limit</h2>
     * <p>The queries per second (QPS) limit for this API is 100 requests per second per user. If you exceed this limit, your API calls will be subject to rate limiting, which may impact your business. Call the API appropriately. For more information, see <a href="https://help.aliyun.com/document_detail/342832.html">QPS limits</a>.</p>
     * 
     * @param request the request parameters of TagCustomPerson  TagCustomPersonRequest
     * @return TagCustomPersonResponse
     */
    CompletableFuture<TagCustomPersonResponse> tagCustomPerson(TagCustomPersonRequest request);

    /**
     * <b>description</b> :
     * <h1>Usage notes</h1>
     * <p>You can call this operation to unbind an input media bucket from the media library based on the name of the output media bucket.</p>
     * <h1>QPS limits</h1>
     * <p>You can call this API operation up to 100 times per second per account. Requests that exceed this limit are dropped and you will experience service interruptions. We recommend that you take note of this limit when you call this operation. For more information, see <a href="https://help.aliyun.com/document_detail/342832.html">QPS limit</a>.</p>
     * 
     * @param request the request parameters of UnbindInputBucket  UnbindInputBucketRequest
     * @return UnbindInputBucketResponse
     */
    CompletableFuture<UnbindInputBucketResponse> unbindInputBucket(UnbindInputBucketRequest request);

    /**
     * <b>description</b> :
     * <p>This API operation detaches the specified output media bucket by its bucket name.</p>
     * <h2>QPS limit</h2>
     * <p>The queries per second (QPS) limit for this API operation is 100 per user. Exceeding this limit triggers rate limiting, which may affect your business. Call this operation only as needed. For more information, see <a href="https://help.aliyun.com/document_detail/342832.html">QPS limits</a>.</p>
     * 
     * @param request the request parameters of UnbindOutputBucket  UnbindOutputBucketRequest
     * @return UnbindOutputBucketResponse
     */
    CompletableFuture<UnbindOutputBucketResponse> unbindOutputBucket(UnbindOutputBucketRequest request);

    /**
     * <b>description</b> :
     * <p>This operation unregisters a custom face, or all faces or the person library under a specific custom person library.</p>
     * <h2>QPS limit</h2>
     * <p>The QPS limit per user is 100 queries per second (QPS). If the limit is exceeded, API calls are throttled, which may affect your services. Call the operation at a reasonable frequency. For more information, see <a href="https://help.aliyun.com/document_detail/342832.html">QPS limit</a>.</p>
     * 
     * @param request the request parameters of UnregisterCustomFace  UnregisterCustomFaceRequest
     * @return UnregisterCustomFaceResponse
     */
    CompletableFuture<UnregisterCustomFaceResponse> unregisterCustomFace(UnregisterCustomFaceRequest request);

    /**
     * <b>description</b> :
     * <p>This operation updates the basic information of a media file, including the title, description, and category. Note that this is a full update. You must specify all properties. Unspecified properties will be overwritten with null values.</p>
     * <h2>QPS limits</h2>
     * <p>The QPS limit for a single user is 100 calls per second. If the limit is exceeded, API calls are throttled, which may affect your business. Make API calls at a reasonable rate. For more information, see <a href="https://help.aliyun.com/document_detail/342832.html">QPS limits</a>.</p>
     * 
     * @param request the request parameters of UpdateMedia  UpdateMediaRequest
     * @return UpdateMediaResponse
     */
    CompletableFuture<UpdateMediaResponse> updateMedia(UpdateMediaRequest request);

    /**
     * <b>description</b> :
     * <p>You can call this operation to update only the category of a media file. For more information about how to update all the information about a media file, see <a href="https://help.aliyun.com/document_detail/44464.html">UpdateMedia</a>.</p>
     * <h3>QPS limit</h3>
     * <p>You can call this operation up to 100 times per second per account. Requests that exceed this limit are dropped and you will experience service interruptions. We recommend that you take note of this limit when you call this operation. For more information, see <a href="https://help.aliyun.com/document_detail/342832.html">QPS limit</a>.</p>
     * 
     * @param request the request parameters of UpdateMediaCategory  UpdateMediaCategoryRequest
     * @return UpdateMediaCategoryResponse
     */
    CompletableFuture<UpdateMediaCategoryResponse> updateMediaCategory(UpdateMediaCategoryRequest request);

    /**
     * <b>description</b> :
     * <p>You can call this operation to update only the thumbnail of a media file. For more information about how to update all the information about a media file, see <a href="https://help.aliyun.com/document_detail/44464.html">UpdateMedia</a>.</p>
     * <h2>Limits on QPS</h2>
     * <p>You can call this operation up to 100 times per second. If the number of calls per second exceeds the limit, throttling is triggered. As a result, your business may be affected. We recommend that you take note of the limit when you call this operation. For more information, see <a href="https://www.alibabacloud.com/help/en/apsaravideo-for-media-processing/latest/qps-limit">QPS limits</a>.</p>
     * 
     * @param request the request parameters of UpdateMediaCover  UpdateMediaCoverRequest
     * @return UpdateMediaCoverResponse
     */
    CompletableFuture<UpdateMediaCoverResponse> updateMediaCover(UpdateMediaCoverRequest request);

    /**
     * <b>description</b> :
     * <p>The published state indicates that the access control list (ACL) of media playback resources and snapshot files is set to inherit the ACL of the bucket to which they belong. The unpublished state indicates that the ACL of media playback resources and snapshot files is set to private.</p>
     * <h3>QPS limit</h3>
     * <p>You can call this operation up to 100 times per second per account. Requests that exceed this limit are dropped and you will experience service interruptions. We recommend that you take note of this limit when you call this operation. For more information, see <a href="https://help.aliyun.com/document_detail/342832.html">QPS limit</a>.</p>
     * 
     * @param request the request parameters of UpdateMediaPublishState  UpdateMediaPublishStateRequest
     * @return UpdateMediaPublishStateResponse
     */
    CompletableFuture<UpdateMediaPublishStateResponse> updateMediaPublishState(UpdateMediaPublishStateRequest request);

    /**
     * <b>description</b> :
     * <ul>
     * <li>This operation updates the topology of a media workflow. To update the trigger mode of a media workflow, see <a href="https://help.aliyun.com/document_detail/70372.html">Update the trigger mode of a media workflow</a>.</li>
     * <li>After a workflow is deleted or disabled, the workflow becomes unavailable. In this case, if you upload a file to the Object Storage Service (OSS) bucket path specified by the workflow, the workflow is not automatically triggered.
     * &lt;props=&quot;china&quot;&gt;<blockquote>
     * <p>Notice: Deleting or disabling a workflow does not affect submitted jobs. If you delete or disable a workflow after submitting a job, jobs that have entered the processing queue cannot be canceled. These jobs are executed as usual and you are charged for the execution.</p>
     * </blockquote>
     * </li>
     * </ul>
     * <h2>QPS limit</h2>
     * <p>The QPS limit for a single user is 100 calls per second. If the limit is exceeded, API calls are throttled, which may affect your business. Make API calls at a reasonable rate. For more information, see <a href="https://help.aliyun.com/document_detail/342832.html">QPS limits</a>.</p>
     * 
     * @param request the request parameters of UpdateMediaWorkflow  UpdateMediaWorkflowRequest
     * @return UpdateMediaWorkflowResponse
     */
    CompletableFuture<UpdateMediaWorkflowResponse> updateMediaWorkflow(UpdateMediaWorkflowRequest request);

    /**
     * <b>description</b> :
     * <p>This operation only modifies the trigger mode of a workflow. To modify other information, refer to <a href="https://help.aliyun.com/document_detail/44438.html">Update a media workflow</a>.</p>
     * <h2>QPS limit</h2>
     * <p>The QPS limit per user is 100 calls per second. If this limit is exceeded, API calls are throttled, which may affect your services. Call the API at a reasonable frequency. For more information, refer to <a href="https://help.aliyun.com/document_detail/342832.html">QPS limits</a>.</p>
     * 
     * @param request the request parameters of UpdateMediaWorkflowTriggerMode  UpdateMediaWorkflowTriggerModeRequest
     * @return UpdateMediaWorkflowTriggerModeResponse
     */
    CompletableFuture<UpdateMediaWorkflowTriggerModeResponse> updateMediaWorkflowTriggerMode(UpdateMediaWorkflowTriggerModeRequest request);

    /**
     * <b>description</b> :
     * <ul>
     * <li>This API allows you to modify the name, status, and notification settings of a specified MPS queue.  </li>
     * <li>If an MPS queue is paused, any pipeline or individual job (such as automated review or media fingerprint) that uses this paused queue will fail and cannot proceed.
     * &lt;props=&quot;china&quot;&gt;<blockquote>
     * <p>Notice: Pausing an MPS queue does not affect jobs already submitted. If an MPS queue is shut down after a job is submitted, any job already queued for processing cannot be canceled and will execute normally, incurring the corresponding fee.</p>
     * </blockquote>
     * </li>
     * </ul>
     * <h2>Queries per second (QPS) limit</h2>
     * <p>The QPS limit for this API is 100 requests per second per user. If this limit is exceeded, API calls will be rate-limited, which may impact your business operations. Please invoke the API appropriately. For more information, see <a href="https://help.aliyun.com/document_detail/342832.html">QPS limits</a>.</p>
     * 
     * @param request the request parameters of UpdatePipeline  UpdatePipelineRequest
     * @return UpdatePipelineResponse
     */
    CompletableFuture<UpdatePipelineResponse> updatePipeline(UpdatePipelineRequest request);

    /**
     * <b>description</b> :
     * <p>The template updated by this operation specifies the analysis algorithm for a smart tag job. You can combine different parameters based on your business requirements.</p>
     * <h2>QPS limit</h2>
     * <p>The QPS limit for a single user is 100 calls per second. If the limit is exceeded, API calls are throttled, which may affect your services. Make API calls at a reasonable frequency. For more information, see <a href="https://help.aliyun.com/document_detail/342832.html">QPS limit</a>.</p>
     * 
     * @param request the request parameters of UpdateSmarttagTemplate  UpdateSmarttagTemplateRequest
     * @return UpdateSmarttagTemplateResponse
     */
    CompletableFuture<UpdateSmarttagTemplateResponse> updateSmarttagTemplate(UpdateSmarttagTemplateRequest request);

    /**
     * <b>description</b> :
     * <p>If a job in the Submitted state is configured to use this custom template, the corresponding transcoding template information cannot be updated.</p>
     * <h2>QPS limits</h2>
     * <p>The QPS limit for a single user is 100 calls per second. If the limit is exceeded, API calls are throttled, which may affect your services. Make API calls at a reasonable rate. For more information, see <a href="https://help.aliyun.com/document_detail/342832.html">QPS limits</a>.</p>
     * 
     * @param request the request parameters of UpdateTemplate  UpdateTemplateRequest
     * @return UpdateTemplateResponse
     */
    CompletableFuture<UpdateTemplateResponse> updateTemplate(UpdateTemplateRequest request);

    /**
     * <b>description</b> :
     * <p>  You can call this operation to update the information about a watermark template based on the ID of the watermark template. For example, you can update the name and configurations of a watermark template.</p>
     * <ul>
     * <li>A watermark template cannot be updated if it is being used by a job that has been submitted.</li>
     * </ul>
     * <h3>QPS limit</h3>
     * <p>You can call this operation up to 100 times per second per account. Requests that exceed this limit are dropped and you will experience service interruptions. We recommend that you take note of this limit when you call this operation. For more information, see <a href="https://help.aliyun.com/document_detail/342832.html">QPS limit</a>.</p>
     * 
     * @param request the request parameters of UpdateWaterMarkTemplate  UpdateWaterMarkTemplateRequest
     * @return UpdateWaterMarkTemplateResponse
     */
    CompletableFuture<UpdateWaterMarkTemplateResponse> updateWaterMarkTemplate(UpdateWaterMarkTemplateRequest request);

}
