// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.imm20200930;

import com.aliyun.core.utils.SdkAutoCloseable;
import com.aliyun.sdk.service.imm20200930.models.*;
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
     * <p>  Before you call this operation, make sure that you are familiar with the <a href="https://help.aliyun.com/document_detail/88317.html">billing</a> of Intelligent Media Management (IMM).****</p>
     * <ul>
     * <li>Make sure that the specified project exists in the current region. For more information, see <a href="https://help.aliyun.com/document_detail/478152.html">Project management</a>.</li>
     * <li>The operation accepts JPG and PNG images with a maximum side length of 30,000 pixels and a total of up to 250 million pixels.</li>
     * </ul>
     * 
     * @param request the request parameters of AddImageMosaic  AddImageMosaicRequest
     * @return AddImageMosaicResponse
     */
    CompletableFuture<AddImageMosaicResponse> addImageMosaic(AddImageMosaicRequest request);

    /**
     * @param request the request parameters of AddStoryFiles  AddStoryFilesRequest
     * @return AddStoryFilesResponse
     */
    CompletableFuture<AddStoryFilesResponse> addStoryFiles(AddStoryFilesRequest request);

    /**
     * <b>description</b> :
     * <p>  Before you call this operation, make sure that you are familiar with the <a href="https://help.aliyun.com/document_detail/477042.html">billing</a> of Intelligent Media Management (IMM).****</p>
     * <ul>
     * <li>To use data processing capabilities of IMM based on the x-oss-process parameter, you must bind an OSS bucket to an IMM project. For more information, see <a href="https://help.aliyun.com/document_detail/2391270.html">x-oss-process</a>.</li>
     * <li>Make sure that the specified project exists in the current region. For more information, see <a href="https://help.aliyun.com/document_detail/478152.html">Project management</a>.</li>
     * </ul>
     * 
     * @param request the request parameters of AttachOSSBucket  AttachOSSBucketRequest
     * @return AttachOSSBucketResponse
     */
    CompletableFuture<AttachOSSBucketResponse> attachOSSBucket(AttachOSSBucketRequest request);

    /**
     * <b>description</b> :
     * <p>  Before you call this operation, make sure that you are familiar with the <a href="https://help.aliyun.com/document_detail/477042.html">billing</a> of Intelligent Media Management (IMM).****</p>
     * <ul>
     * <li>A successful deletion message is returned regardless of whether the metadata of the file exists in the dataset.<blockquote>
     * </blockquote>
     * </li>
     * <li>If you delete the metadata of a file from a dataset, the file stored in Object Storage Service (OSS) or Photo and Drive Service is <strong>not</strong> deleted. If you want to delete the file, use the operations provided by OSS or Photo and Drive Service.</li>
     * <li>Metadata deletion affects existing face groups and stories but does not affect existing spatiotemporal groups.</li>
     * </ul>
     * 
     * @param request the request parameters of BatchDeleteFileMeta  BatchDeleteFileMetaRequest
     * @return BatchDeleteFileMetaResponse
     */
    CompletableFuture<BatchDeleteFileMetaResponse> batchDeleteFileMeta(BatchDeleteFileMetaRequest request);

    /**
     * @param request the request parameters of BatchGetFigureCluster  BatchGetFigureClusterRequest
     * @return BatchGetFigureClusterResponse
     */
    CompletableFuture<BatchGetFigureClusterResponse> batchGetFigureCluster(BatchGetFigureClusterRequest request);

    /**
     * <b>description</b> :
     * <ul>
     * <li><strong>Before calling this operation, make sure that you fully understand the billing method and <a href="https://help.aliyun.com/document_detail/477042.html">pricing</a> of Intelligent Media Management.</strong></li>
     * <li>Before calling this operation, make sure that you have indexed the files into a dataset by using the binding method (<a href="https://help.aliyun.com/document_detail/478202.html">CreateBinding</a>) or the active indexing method (<a href="https://help.aliyun.com/document_detail/478166.html">IndexFileMeta</a> or <a href="https://help.aliyun.com/document_detail/478167.html">BatchIndexFileMeta</a>).</li>
     * <li>The response is only an example. Depending on the <a href="https://help.aliyun.com/document_detail/466304.html">workflow template configuration</a>, the categories and content of the retrieved file metadata may differ from the example. If you have any questions, join the DingTalk group for feedback. For the DingTalk group ID, refer to <a href="https://help.aliyun.com/document_detail/84454.html">Contact us</a>.</li>
     * </ul>
     * 
     * @param request the request parameters of BatchGetFileMeta  BatchGetFileMetaRequest
     * @return BatchGetFileMetaResponse
     */
    CompletableFuture<BatchGetFileMetaResponse> batchGetFileMeta(BatchGetFileMetaRequest request);

    /**
     * <b>description</b> :
     * <ul>
     * <li><strong>Before you use this API, review the billing methods and <a href="https://help.aliyun.com/document_detail/477042.html">pricing</a> of Intelligent Media Management.</strong></li>
     * <li>For a list of supported data processing tasks, see <a href="https://help.aliyun.com/document_detail/466304.html">Define a workflow</a>.</li>
     * <li>The files to be indexed are subject to limits on their total number and size. For more information about dataset limits, see <a href="https://help.aliyun.com/document_detail/475569.html">Limits</a>. For information about how to create a dataset, see the parameter descriptions.</li>
     * <li>For information about the regions that support file indexing, see the dataset and index information in <a href="https://help.aliyun.com/document_detail/475569.html">Limits</a>.</li>
     * </ul>
     * 
     * @param request the request parameters of BatchIndexFileMeta  BatchIndexFileMetaRequest
     * @return BatchIndexFileMetaResponse
     */
    CompletableFuture<BatchIndexFileMetaResponse> batchIndexFileMeta(BatchIndexFileMetaRequest request);

    /**
     * <b>description</b> :
     * <p>  Before you call this operation, make sure that you are familiar with the <a href="https://help.aliyun.com/document_detail/477042.html">billing</a> of Intelligent Media Management (IMM).****</p>
     * <ul>
     * <li>You cannot call this operation to update all metadata. You can update only metadata fields such as CustomLabels, CustomId, and Figures. For more information, see the &quot;Request parameters&quot; section of this topic.</li>
     * </ul>
     * 
     * @param request the request parameters of BatchUpdateFileMeta  BatchUpdateFileMetaRequest
     * @return BatchUpdateFileMetaResponse
     */
    CompletableFuture<BatchUpdateFileMetaResponse> batchUpdateFileMeta(BatchUpdateFileMetaRequest request);

    /**
     * <b>description</b> :
     * <p>  Before you call this operation, make sure that you are familiar with the <a href="https://help.aliyun.com/document_detail/88317.html">billing</a> of Intelligent Media Management (IMM).****</p>
     * <ul>
     * <li>For the input image, only the face with the largest face frame in the image is used for face comparison. The face frame detection result is consistent with the responses of the <a href="https://help.aliyun.com/document_detail/478213.html">DetectImageFaces</a> operation.</li>
     * </ul>
     * 
     * @param request the request parameters of CompareImageFaces  CompareImageFacesRequest
     * @return CompareImageFacesResponse
     */
    CompletableFuture<CompareImageFacesResponse> compareImageFaces(CompareImageFacesRequest request);

    /**
     * <b>description</b> :
     * <h3>Precautions</h3>
     * <ul>
     * <li>Before calling this operation, make sure that you fully understand the billing methods and <a href="https://www.alibabacloud.com/help/en/imm/product-overview/billable-items">pricing</a> of Intelligent Media Management.</li>
     * <li>Before calling this operation, make sure that you have indexed files into a dataset by using bindings (<a href="https://www.alibabacloud.com/help/en/imm/developer-reference/api-imm-2020-09-30-createbinding">CreateBinding</a>) or active indexing (<a href="https://www.alibabacloud.com/help/en/imm/developer-reference/api-imm-2020-09-30-indexfilemeta">IndexFileMeta</a> or <a href="https://www.alibabacloud.com/help/en/imm/developer-reference/api-imm-2020-09-30-batchindexfilemeta">BatchIndexFileMeta</a>).</li>
     * <li>The returned results are for reference only. Depending on the <a href="https://www.alibabacloud.com/help/en/imm/user-guide/workflow-templates-and-operators">workflow template configurations</a>, the categories and content of the obtained file metadata may differ from the examples. If you have any questions, search for the DingTalk group ID 21714099 in DingTalk to join the group and provide feedback.</li>
     * </ul>
     * <h3>Limits</h3>
     * <ul>
     * <li>The maximum length of the conversation history is 100 messages, including user and assistant messages.</li>
     * <li>The length of each message cannot exceed 1,000 Chinese characters.</li>
     * </ul>
     * 
     * @param request the request parameters of ContextualAnswer  ContextualAnswerRequest
     * @return ContextualAnswerResponse
     */
    CompletableFuture<ContextualAnswerResponse> contextualAnswer(ContextualAnswerRequest request);

    ResponseIterable<ContextualAnswerResponseBody> contextualAnswerWithResponseIterable(ContextualAnswerRequest request);

    /**
     * <b>description</b> :
     * <h3>Precautions</h3>
     * <ul>
     * <li>Make sure that you fully understand the billing methods and <a href="https://www.alibabacloud.com/help/en/imm/product-overview/billable-items">pricing</a> of Intelligent Media Management before you call this operation.</li>
     * <li>Before you call this operation, make sure that you have indexed files into a dataset by using the binding method (<a href="https://www.alibabacloud.com/help/en/imm/developer-reference/api-imm-2020-09-30-createbinding">CreateBinding</a>) or the active indexing method (<a href="https://www.alibabacloud.com/help/en/imm/developer-reference/api-imm-2020-09-30-indexfilemeta">IndexFileMeta</a> or <a href="https://www.alibabacloud.com/help/en/imm/developer-reference/api-imm-2020-09-30-batchindexfilemeta">BatchIndexFileMeta</a>).</li>
     * <li>The return results are for reference only. Depending on the <a href="https://www.alibabacloud.com/help/en/imm/user-guide/workflow-templates-and-operators">workflow template configurations</a>, the categories and content of the obtained file metadata may differ from the examples. If you have any questions, search for the DingTalk group number 21714099 in DingTalk to join the group and provide feedback.</li>
     * </ul>
     * <h3>Limits</h3>
     * <ul>
     * <li>The maximum length of the conversation history is 100, including user messages and assistant messages.</li>
     * <li>The length of each message cannot exceed 1,000 Chinese characters.</li>
     * </ul>
     * 
     * @param request the request parameters of ContextualRetrieval  ContextualRetrievalRequest
     * @return ContextualRetrievalResponse
     */
    CompletableFuture<ContextualRetrievalResponse> contextualRetrieval(ContextualRetrievalRequest request);

    /**
     * <b>description</b> :
     * <blockquote>
     * <p>This API operation is in public preview. If you encounter any issues, join the DingTalk group for feedback. For the DingTalk group ID, refer to <a href="https://help.aliyun.com/document_detail/84454.html">Contact us</a>.</p>
     * </blockquote>
     * <ul>
     * <li><strong>Before calling this API operation, make sure that you fully understand the billing methods and <a href="https://help.aliyun.com/document_detail/477042.html">pricing</a> of Intelligent Media Management.</strong><blockquote>
     * <p>Notice: Asynchronous tasks do not guarantee timeliness.</p>
     * </blockquote>
     * </li>
     * <li>File count limit: An archive can contain up to 80,000 files.</li>
     * <li>File size limit: The maximum size is 200 GB for ZIP and RAR formats, and 50 GB for 7z format.</li>
     * <li>This API operation is asynchronous. After a task starts, the task information is retained for only 7 days and cannot be retrieved after this period. Call the <a href="https://help.aliyun.com/document_detail/478241.html">GetTask</a> or <a href="https://help.aliyun.com/document_detail/478242.html">ListTasks</a> API operation to obtain the returned <code>TaskId</code> and view the task information. You can also configure the <a href="https://help.aliyun.com/document_detail/2743997.html">Notification</a> parameter to receive task information through message notifications.</li>
     * </ul>
     * 
     * @param request the request parameters of CreateArchiveFileInspectionTask  CreateArchiveFileInspectionTaskRequest
     * @return CreateArchiveFileInspectionTaskResponse
     */
    CompletableFuture<CreateArchiveFileInspectionTaskResponse> createArchiveFileInspectionTask(CreateArchiveFileInspectionTaskRequest request);

    /**
     * <b>description</b> :
     * <p>Creates a batch task. If you need to process data by using the <a href="https://help.aliyun.com/document_detail/99372.html">OSS data processing method</a>, make sure that you have <a href="https://help.aliyun.com/document_detail/478206.html">bound an OSS bucket</a>.</p>
     * 
     * @param request the request parameters of CreateBatch  CreateBatchRequest
     * @return CreateBatchResponse
     */
    CompletableFuture<CreateBatchResponse> createBatch(CreateBatchRequest request);

    /**
     * <b>description</b> :
     * <p><em>Make sure that you fully understand the billing methods and <a href="https://help.aliyun.com/document_detail/2743997.html">pricing</a> of Intelligent Media Management (IMM) before you call this operation.</em>*</p>
     * <blockquote>
     * <p>Notice: Asynchronous tasks do not guarantee immediate completion.
     * Before you create a binding relationship, make sure that you have created the corresponding project and dataset.</p>
     * </blockquote>
     * <ul>
     * <li><a href="https://help.aliyun.com/document_detail/478153.html">Create a project</a></li>
     * <li><a href="https://help.aliyun.com/document_detail/478160.html">Create a dataset</a><blockquote>
     * <p>Data binding uses the <a href="https://help.aliyun.com/document_detail/466304.html">workflow template</a> specified when the project or dataset is created to process files.
     * After the binding relationship is created, IMM first performs a full scan on the existing data in the OSS bucket and extracts file metadata for indexing. After the full scan is complete, IMM continues to perform near real-time incremental tracking, extraction, and indexing for new files in the OSS bucket. After files are indexed in this way, you can use file query operations such as <a href="https://help.aliyun.com/document_detail/478175.html">SimpleQuery</a> to query, manage, and collect statistics on the files.</p>
     * </blockquote>
     * </li>
     * </ul>
     * 
     * @param request the request parameters of CreateBinding  CreateBindingRequest
     * @return CreateBindingResponse
     */
    CompletableFuture<CreateBindingResponse> createBinding(CreateBindingRequest request);

    /**
     * <b>description</b> :
     * <p><strong>Before you use this operation, make sure that you are familiar with the billing of Intelligent Media Management (IMM). For more information, see <a href="https://help.aliyun.com/document_detail/477042.html">Billing</a>.</strong>
     * <notice>Asynchronous tasks do not guarantee timeliness.</notice></p>
     * <ul>
     * <li>File format limit: Only point cloud files in PCD format are supported.</li>
     * <li>This is an asynchronous operation. After the task starts, task information is retained for only 7 days. After 7 days, the task information can no longer be retrieved. Call the <a href="https://help.aliyun.com/document_detail/478241.html">GetTask</a> or <a href="https://help.aliyun.com/document_detail/478242.html">ListTasks</a> operation to obtain the returned <code>TaskId</code> and view the task information. You can also configure the <a href="https://help.aliyun.com/document_detail/2743997.html">Notification</a> parameter to receive task information through message notifications.</li>
     * </ul>
     * 
     * @param request the request parameters of CreateCompressPointCloudTask  CreateCompressPointCloudTaskRequest
     * @return CreateCompressPointCloudTaskResponse
     */
    CompletableFuture<CreateCompressPointCloudTaskResponse> createCompressPointCloudTask(CreateCompressPointCloudTaskRequest request);

    /**
     * <b>description</b> :
     * <ul>
     * <li><strong>Before calling this operation, make sure that you fully understand the billing methods and <a href="https://help.aliyun.com/document_detail/477042.html">pricing</a> of Intelligent Media Management.</strong></li>
     * <li>Before calling this operation, make sure that you have indexed files into a dataset by creating a binding (<a href="https://help.aliyun.com/document_detail/478202.html">CreateBinding</a>) or actively indexing files (<a href="https://help.aliyun.com/document_detail/478166.html">IndexFileMeta</a> or <a href="https://help.aliyun.com/document_detail/478167.html">BatchIndexFileMeta</a>).</li>
     * </ul>
     * 
     * @param request the request parameters of CreateCustomizedStory  CreateCustomizedStoryRequest
     * @return CreateCustomizedStoryResponse
     */
    CompletableFuture<CreateCustomizedStoryResponse> createCustomizedStory(CreateCustomizedStoryRequest request);

    /**
     * <b>description</b> :
     * <ul>
     * <li><strong>Before calling this operation, make sure that you fully understand the billing methods and <a href="https://help.aliyun.com/document_detail/477042.html">pricing</a> of Intelligent Media Management</strong>.</li>
     * <li>The dataset name must be unique within a project.</li>
     * <li>The number of datasets that you can create is limited. You can call the <a href="https://help.aliyun.com/document_detail/478155.html">GetProjcet</a> operation to query the limit.</li>
     * <li>After creating a dataset, you can call the <a href="https://help.aliyun.com/document_detail/478166.html">IndexFileMeta</a> operation to create file metadata indexes for diversified <a href="https://help.aliyun.com/document_detail/478175.html">data retrieval and statistics</a> and intelligent management.</li>
     * </ul>
     * 
     * @param request the request parameters of CreateDataset  CreateDatasetRequest
     * @return CreateDatasetResponse
     */
    CompletableFuture<CreateDatasetResponse> createDataset(CreateDatasetRequest request);

    /**
     * <b>description</b> :
     * <ul>
     * <li>Before you call this operation, make sure that you fully understand the billing methods and pricing of Intelligent Media Management.<blockquote>
     * <p>Notice: Asynchronous tasks do not guarantee real-time processing.</p>
     * </blockquote>
     * </li>
     * <li>Make sure that you have created a project in Intelligent Media Management. For more information, see <a href="https://help.aliyun.com/document_detail/478153.html">Create a project</a>.</li>
     * <li>Make sure that the region and project used for extracting the blind watermark are the same as those used for adding the blind watermark (<a href="https://help.aliyun.com/document_detail/2743655.html">EncodeBlindWatermark</a>). Otherwise, the extraction fails.</li>
     * <li>You can still extract the watermark content from an image with a blind watermark even if the image has undergone certain attacks, such as compression, scaling, cropping, and color transformation.</li>
     * <li>This operation is compatible with the legacy blind watermark feature. Some operation parameters are from the legacy DecodeBlindWatermark operation.</li>
     * <li>This operation is asynchronous. After a task starts, the task information is retained for only 7 days. You cannot retrieve the information after 7 days. Call the <a href="https://help.aliyun.com/document_detail/478241.html">GetTask</a> or <a href="https://help.aliyun.com/document_detail/478242.html">ListTasks</a> operation to obtain the returned TaskId and view the task information. You can also configure the <a href="https://help.aliyun.com/document_detail/2743997.html">Notification</a> parameter to receive task information through message notifications.</li>
     * </ul>
     * 
     * @param request the request parameters of CreateDecodeBlindWatermarkTask  CreateDecodeBlindWatermarkTaskRequest
     * @return CreateDecodeBlindWatermarkTaskResponse
     */
    CompletableFuture<CreateDecodeBlindWatermarkTaskResponse> createDecodeBlindWatermarkTask(CreateDecodeBlindWatermarkTaskRequest request);

    /**
     * <b>description</b> :
     * <ul>
     * <li><strong>Before you call this operation, make sure that you fully understand the billing methods and <a href="https://help.aliyun.com/document_detail/477042.html">pricing</a> of Intelligent Media Management.</strong><blockquote>
     * <p>Notice: Asynchronous tasks do not guarantee immediate completion.</p>
     * </blockquote>
     * </li>
     * <li>For each input image, only the face with the largest bounding box is selected for the face search.</li>
     * <li>This operation is asynchronous. After a task starts, the task information is retained for only 7 days and cannot be retrieved after this period. Call the <a href="https://help.aliyun.com/document_detail/478241.html">GetTask</a> or <a href="https://help.aliyun.com/document_detail/478242.html">ListTasks</a> operation to obtain the returned <code>TaskId</code> and view the task information. You can also configure the <a href="https://help.aliyun.com/document_detail/2743997.html">Notification</a> parameter to receive task information through message notifications.</li>
     * </ul>
     * 
     * @param request the request parameters of CreateFacesSearchingTask  CreateFacesSearchingTaskRequest
     * @return CreateFacesSearchingTaskResponse
     */
    CompletableFuture<CreateFacesSearchingTaskResponse> createFacesSearchingTask(CreateFacesSearchingTaskRequest request);

    /**
     * <b>description</b> :
     * <ul>
     * <li><strong>Before you call this operation, make sure that you fully understand the billing methods and <a href="https://help.aliyun.com/document_detail/477042.html">pricing</a> of Intelligent Media Management.</strong><blockquote>
     * <p>Notice: The completion time of asynchronous tasks is not guaranteed.</p>
     * </blockquote>
     * </li>
     * <li>Before you call this operation, make sure that you have indexed files to a dataset (<a href="~~CreateDataset~~">CreateDataset</a>) by attaching them (<a href="~~CreateBinding~~">CreateBinding</a>) or by indexing them (<a href="~~IndexFileMeta~~">IndexFileMeta</a> or <a href="~~BatchIndexFileMeta~~">BatchIndexFileMeta</a>).</li>
     * <li>Each time you call this operation, files in the dataset (<a href="~~CreateDataset~~">CreateDataset</a>) are incrementally processed. You can periodically call this operation to process new files.</li>
     * <li>After the clustering is complete, you can call the <a href="~~GetFigureCluster~~">GetFigureCluster</a> or <a href="~~BatchGetFigureCluster~~">BatchGetFigureCluster</a> operation to retrieve information about specific groups. You can also call <a href="~~QueryFigureClusters~~">QueryFigureClusters</a> to query and list the groups in the dataset.</li>
     * <li>Deleting files from a dataset changes the face clustering results. When all images that contain the faces in a cluster are deleted, the cluster is also deleted.</li>
     * <li>This is an asynchronous operation. After a task starts, its information is saved for only 7 days. You cannot retrieve the task information after this period. You can call the <a href="~~GetTask~~">GetTask</a> or <a href="~~ListTasks~~">ListTasks</a> operation to view the task information. Alternatively, you can set the <a href="https://help.aliyun.com/document_detail/2743997.html">Notification</a> parameter to receive task information from asynchronous notification messages.</li>
     * </ul>
     * 
     * @param request the request parameters of CreateFigureClusteringTask  CreateFigureClusteringTaskRequest
     * @return CreateFigureClusteringTaskResponse
     */
    CompletableFuture<CreateFigureClusteringTaskResponse> createFigureClusteringTask(CreateFigureClusteringTaskRequest request);

    /**
     * <b>description</b> :
     * <ul>
     * <li><strong>Before you call this operation, make sure that you understand the billing methods and <a href="https://help.aliyun.com/document_detail/477042.html">pricing</a> of Intelligent Media Management.</strong></li>
     * <li>Before you call this operation, make sure that you have clustered all faces in the dataset by calling the <a href="https://help.aliyun.com/document_detail/478180.html">CreateFigureClusteringTask</a> operation.</li>
     * <li>Merging unrelated groups affects the feature values of the destination group. This may cause inaccurate grouping of incremental data when you create a figure clustering task.</li>
     * <li>This operation is asynchronous. Task information is retained for only 7 days. During this period, you can query task information by calling the <a href="https://help.aliyun.com/document_detail/478241.html">GetTask</a> or <a href="https://help.aliyun.com/document_detail/478242.html">ListTasks</a> operation with the returned <code>TaskId</code>. You can also set the <a href="https://help.aliyun.com/document_detail/2743997.html">Notification</a> parameter to receive asynchronous notification messages about the task.</li>
     * </ul>
     * 
     * @param request the request parameters of CreateFigureClustersMergingTask  CreateFigureClustersMergingTaskRequest
     * @return CreateFigureClustersMergingTaskResponse
     */
    CompletableFuture<CreateFigureClustersMergingTaskResponse> createFigureClustersMergingTask(CreateFigureClustersMergingTaskRequest request);

    /**
     * <b>description</b> :
     * <blockquote>
     * <p>This API is in public preview. If you have any questions, join our DingTalk group to provide feedback. For the group number, see <a href="https://help.aliyun.com/document_detail/84454.html">Contact us</a>.
     * This API currently supports packaging but not compression. The compression feature will be added later.</p>
     * </blockquote>
     * <ul>
     * <li><strong>Before using this API, make sure you understand the billing methods and <a href="https://help.aliyun.com/document_detail/477042.html">pricing</a> of Intelligent Media Management (IMM)</strong>.<blockquote>
     * <p>Notice: The completion time of asynchronous tasks is not guaranteed.</p>
     * </blockquote>
     * </li>
     * <li>File count limit: You can package up to 80,000 files.</li>
     * <li>File size limit: The total size of all files before packaging must not exceed 200 GB.</li>
     * <li>This feature supports files of the Standard storage class on OSS. To package files of other storage classes, first <a href="https://help.aliyun.com/document_detail/90090.html">convert their storage class</a>.</li>
     * <li>This is an asynchronous API. After a task starts, its information is stored for 7 days. After 7 days, the information can no longer be retrieved. To view task information, call the <a href="https://help.aliyun.com/document_detail/478241.html">GetTask</a> or <a href="https://help.aliyun.com/document_detail/478242.html">ListTasks</a> operation with the returned <code>TaskId</code>. You can also set the <a href="https://help.aliyun.com/document_detail/2743997.html">Notification</a> parameter to receive task information through asynchronous notification messages.</li>
     * </ul>
     * 
     * @param request the request parameters of CreateFileCompressionTask  CreateFileCompressionTaskRequest
     * @return CreateFileCompressionTaskResponse
     */
    CompletableFuture<CreateFileCompressionTaskResponse> createFileCompressionTask(CreateFileCompressionTaskRequest request);

    /**
     * <b>description</b> :
     * <blockquote>
     * <p>This API operation is in public preview. If you encounter any issues, join the DingTalk group for feedback. For the DingTalk group ID, refer to <a href="https://help.aliyun.com/document_detail/84454.html">Contact us</a>.</p>
     * </blockquote>
     * <ul>
     * <li><strong>Before you call this API operation, make sure that you fully understand the billing methods and <a href="https://help.aliyun.com/document_detail/477042.html">pricing</a> of Intelligent Media Management.</strong>
     * <notice>Asynchronous tasks do not guarantee timeliness.</notice></li>
     * <li>File count limit: An archive can contain up to 80,000 files.</li>
     * <li>File size limit: ZIP and RAR formats support up to 200 GB, and the 7z format supports up to 50 GB.</li>
     * <li>File extraction tasks use streaming decompression, decompressing and outputting files simultaneously during processing. If file corruption occurs during decompression, causing the decompression operation to abort, the already decompressed files are not deleted.</li>
     * <li>This API operation is asynchronous. After a task starts, task information is retained for only 7 days. You cannot retrieve the information after 7 days. Call the <a href="https://help.aliyun.com/document_detail/478241.html">GetTask</a> or <a href="https://help.aliyun.com/document_detail/478242.html">ListTasks</a> API operation to obtain the returned <code>TaskId</code> and view the task information. You can also configure the <a href="https://help.aliyun.com/document_detail/2743997.html">Notification</a> parameter to receive task information through message notifications.</li>
     * </ul>
     * 
     * @param request the request parameters of CreateFileUncompressionTask  CreateFileUncompressionTaskRequest
     * @return CreateFileUncompressionTaskResponse
     */
    CompletableFuture<CreateFileUncompressionTaskResponse> createFileUncompressionTask(CreateFileUncompressionTaskRequest request);

    /**
     * <b>description</b> :
     * <ul>
     * <li>**Before you call this operation, make sure that you fully understand the billing methods and <strong><a href="https://www.alibabacloud.com/help/en/imm/product-overview/billing-overview">pricing</a></strong> of Intelligent Media Management. You will be charged for highlight extraction and media processing.</li>
     * <li>Before you call this operation, make sure that an available project exists in the current region. For more information, see <a href="https://www.alibabacloud.com/help/en/imm/developer-reference/api-imm-2020-09-30-createproject">Project management</a>.<blockquote>
     * <p>Notice: Asynchronous tasks do not guarantee immediate completion.</p>
     * </blockquote>
     * </li>
     * </ul>
     * 
     * @param request the request parameters of CreateHighlightTask  CreateHighlightTaskRequest
     * @return CreateHighlightTaskResponse
     */
    CompletableFuture<CreateHighlightTaskResponse> createHighlightTask(CreateHighlightTaskRequest request);

    /**
     * <b>description</b> :
     * <p><strong>Before you call this operation, make sure that you fully understand the billing methods and <a href="https://help.aliyun.com/document_detail/477042.html">pricing</a> of Intelligent Media Management.</strong>
     * <notice>Asynchronous tasks do not guarantee timeliness.</notice></p>
     * <ul>
     * <li>Image requirements:<ul>
     * <li>Image URLs support the following protocols: HTTP and HTTPS.</li>
     * <li>Images support the following formats: PNG, JPG, JPEG, BMP, GIF, and WEBP.</li>
     * <li>The image size is limited to 20 MB (applicable to both synchronous and asynchronous calls). The height or width cannot exceed 30,000 pixels (px), and the total number of pixels cannot exceed 250 million (px). For GIF images, the total number of pixels cannot exceed 4,194,304 (px), and the height or width cannot exceed 30,000 pixels (px).</li>
     * <li>The image download time is limited to 3 seconds. If the download time exceeds 3 seconds, a download timeout error is returned.</li>
     * <li>We recommend that the image resolution be no less than 256 × 256 px. A low resolution may affect the recognition effect.</li>
     * <li>The response time of the image detection API operation depends on the image download time. Make sure that the storage service where the detected images are stored is stable and reliable. We recommend that you use Alibaba Cloud OSS or CDN caching.</li>
     * </ul>
     * </li>
     * <li>This operation is asynchronous. After a task starts, the task information is retained for only 7 days. You cannot obtain the task information after 7 days. Call the <a href="https://help.aliyun.com/document_detail/478241.html">GetTask</a> or <a href="https://help.aliyun.com/document_detail/478242.html">ListTasks</a> operation to obtain the returned <code>TaskId</code> and view the task information. You can also set the <a href="https://help.aliyun.com/document_detail/2743997.html">Notification</a> parameter to obtain the task information through message notifications.<blockquote>
     * <p>Detection results are returned through asynchronous message notifications. Valid values of the Suggestion field in asynchronous message notifications:</p>
     * <ul>
     * <li>pass: The image passes the check. No non-compliant content is detected.</li>
     * <li>block: Non-compliant content is detected. The Categories field indicates the non-compliant categories. For more information, see content moderation results.</li>
     * <li>review: Manual review is required. After the manual review is completed, another asynchronous message notification is sent to inform you of the review result.&gt;</li>
     * </ul>
     * </blockquote>
     * </li>
     * </ul>
     * 
     * @param request the request parameters of CreateImageModerationTask  CreateImageModerationTaskRequest
     * @return CreateImageModerationTaskResponse
     */
    CompletableFuture<CreateImageModerationTaskResponse> createImageModerationTask(CreateImageModerationTaskRequest request);

    /**
     * <b>description</b> :
     * <ul>
     * <li><strong>Before you call this operation, make sure that you understand the billing methods and <a href="https://help.aliyun.com/document_detail/88317.html">pricing</a> of Intelligent Media Management.</strong></li>
     * <li>Before you call this operation, ensure that an active project exists in the current region. For more information, see <a href="https://help.aliyun.com/document_detail/478152.html">Project management</a>.</li>
     * <li>You can stitch a maximum of 10 images in this operation. The length of a single edge of each image cannot exceed 32,876 pixels. The total number of pixels cannot exceed 1 billion.</li>
     * <li>This is an asynchronous operation. After a task starts, its information is saved for 7 days. After this period, you can no longer query the task information. To query task information, call the <a href="https://help.aliyun.com/document_detail/478241.html">GetTask</a> or <a href="https://help.aliyun.com/document_detail/478242.html">ListTasks</a> operation and use the returned <code>TaskId</code>. You can also set the <a href="https://help.aliyun.com/document_detail/2743997.html">Notification</a> parameter to receive asynchronous notifications about the task.</li>
     * </ul>
     * 
     * @param request the request parameters of CreateImageSplicingTask  CreateImageSplicingTaskRequest
     * @return CreateImageSplicingTaskResponse
     */
    CompletableFuture<CreateImageSplicingTaskResponse> createImageSplicingTask(CreateImageSplicingTaskRequest request);

    /**
     * <b>description</b> :
     * <ul>
     * <li><strong>Before using this API, make sure you understand the billing methods and <a href="https://help.aliyun.com/document_detail/88317.html">pricing</a> of Intelligent Media Management.</strong></li>
     * <li>Before calling this API, make sure that an active project exists in the current region. For more information, see <a href="https://help.aliyun.com/document_detail/478152.html">Project management</a>.</li>
     * <li>This API supports up to 100 input images.</li>
     * <li>This is an asynchronous API. After a task starts, its information is stored for only 7 days and cannot be retrieved after this period. To view task information, call the <a href="https://help.aliyun.com/document_detail/478241.html">GetTask</a> or <a href="https://help.aliyun.com/document_detail/478242.html">ListTasks</a> API with the returned <code>TaskId</code>. You can also receive task information through asynchronous notification messages by setting the <a href="https://help.aliyun.com/document_detail/2743997.html">Notification</a> parameter.</li>
     * </ul>
     * 
     * @param request the request parameters of CreateImageToPDFTask  CreateImageToPDFTaskRequest
     * @return CreateImageToPDFTaskResponse
     */
    CompletableFuture<CreateImageToPDFTaskResponse> createImageToPDFTask(CreateImageToPDFTaskRequest request);

    /**
     * <b>description</b> :
     * <p><strong>Before you call this operation, make sure that you fully understand the billing methods and <a href="https://help.aliyun.com/document_detail/477042.html">pricing</a> of Intelligent Media Management.</strong></p>
     * <blockquote>
     * <p>Notice: The completion time of asynchronous tasks is not guaranteed.</p>
     * </blockquote>
     * <ul>
     * <li>Before you call this operation, make sure that you have indexed files into a dataset by using the binding method (<a href="https://help.aliyun.com/document_detail/478202.html">CreateBinding</a>) or the active indexing method (<a href="https://help.aliyun.com/document_detail/478166.html">IndexFileMeta</a> or <a href="https://help.aliyun.com/document_detail/478167.html">BatchIndexFileMeta</a>).</li>
     * <li>Each time you call this operation, the files in the dataset are processed <strong>incrementally</strong>. You can call this operation on a regular basis to process new files based on the newly added files.</li>
     * <li>After the clustering is complete, you can call the <a href="https://help.aliyun.com/document_detail/478189.html">QueryLocationDateClusters</a> operation to obtain the clustering results.</li>
     * <li>Deleting files from a dataset does not change the spatiotemporal clusters. To delete existing spatiotemporal clusters, call the <a href="https://help.aliyun.com/document_detail/478191.html">DeleteLocationDateCluster</a> operation. </li>
     * <li>This operation is asynchronous. After the task starts, the task information is retained for only 7 days. You cannot obtain the task information after 7 days. Call the <a href="~~GetTask~~">GetTask</a> or <a href="~~ListTasks~~">ListTasks</a> operation to obtain the returned TaskId and view the task information. You can also set the <a href="https://help.aliyun.com/document_detail/2743997.html">Notification</a> parameter to obtain the task information through message notifications.</li>
     * </ul>
     * 
     * @param request the request parameters of CreateLocationDateClusteringTask  CreateLocationDateClusteringTaskRequest
     * @return CreateLocationDateClusteringTaskResponse
     */
    CompletableFuture<CreateLocationDateClusteringTaskResponse> createLocationDateClusteringTask(CreateLocationDateClusteringTaskRequest request);

    /**
     * <b>description</b> :
     * <ul>
     * <li><strong>Before using this operation, make sure that you fully understand the billing methods and <a href="https://help.aliyun.com/document_detail/88317.html">pricing</a> of Intelligent Media Management.</strong></li>
     * <li>Before calling this operation, make sure that an available project exists in the current region. For more information, see <a href="https://help.aliyun.com/document_detail/478152.html">Project management</a>.<blockquote>
     * <p>Notice: Asynchronous tasks do not guarantee immediate execution.</p>
     * </blockquote>
     * </li>
     * <li>When you use this operation for media transcoding, only one video, audio, or subtitle stream is processed by default. You can configure the number of video, audio, or subtitle streams to be processed.</li>
     * <li>When you use this operation for media concatenation, a maximum of 11 media files are supported. The configured parameters such as transcoding and frame extraction apply to the concatenated media data.</li>
     * <li>This operation is asynchronous. After a task starts, the task information is retained for only 7 days and cannot be retrieved after 7 days. Call the <a href="https://help.aliyun.com/document_detail/478241.html">GetTask</a> or <a href="https://help.aliyun.com/document_detail/478242.html">ListTasks</a> operation to obtain the returned TaskId and view the task information. You can also configure the <a href="https://help.aliyun.com/document_detail/2743997.html">Notification</a> parameter to obtain the task information through message notifications.</li>
     * </ul>
     * 
     * @param request the request parameters of CreateMediaConvertTask  CreateMediaConvertTaskRequest
     * @return CreateMediaConvertTaskResponse
     */
    CompletableFuture<CreateMediaConvertTaskResponse> createMediaConvertTask(CreateMediaConvertTaskRequest request);

    /**
     * <b>description</b> :
     * <ul>
     * <li><strong>Before you use this operation, make sure that you understand the billing methods and <a href="https://help.aliyun.com/document_detail/477042.html">pricing</a> of Intelligent Media Management (IMM).</strong><blockquote>
     * <p>Notice: The execution time of asynchronous tasks is not guaranteed.</p>
     * </blockquote>
     * </li>
     * <li>Supported input file formats:<ul>
     * <li>Word processor documents (Word): doc, docx, wps, wpss, docm, dotm, dot, and dotx.</li>
     * <li>Presentation documents (PowerPoint): pptx, ppt, pot, potx, pps, ppsx, dps, dpt, pptm, potm, ppsm, and dpss.</li>
     * <li>Spreadsheet documents (Excel): xls, xlt, et, ett, xlsx, xltx, csv, xlsb, xlsm, xltm, and ets.</li>
     * <li>PDF documents: pdf.</li>
     * </ul>
     * </li>
     * <li>Supported output file formats:<ul>
     * <li>Images: png and jpg.</li>
     * <li>Text: txt.</li>
     * <li>PDF: pdf.</li>
     * </ul>
     * </li>
     * <li>The maximum size of a single file is 200 MB. This limit cannot be changed.</li>
     * <li>If a file is large or its content is complex, the conversion may time out.</li>
     * <li>The number of requests per second is limited to 50 for a single user.</li>
     * <li>Task information is stored for only 7 days after a task starts. After this period, the information cannot be retrieved. You can promptly obtain task information using one of the following methods:<ul>
     * <li>You can call the <a href="https://help.aliyun.com/document_detail/478241.html">GetTask</a> or <a href="https://help.aliyun.com/document_detail/478242.html">ListTasks</a> operation to obtain the returned <code>TaskId</code> and view the task information.</li>
     * <li>You can activate Message Service (MNS) in the same region as IMM and configure a subscription to promptly receive task information notifications. For more information about the format of asynchronous notification messages, see <a href="https://help.aliyun.com/document_detail/2743997.html">Asynchronous notification message format</a>. For more information about the MNS software development kit (SDK), see <a href="https://help.aliyun.com/document_detail/32449.html">Receive and delete messages</a>.</li>
     * <li>You can activate RocketMQ in the same region as IMM, and create a RocketMQ 4.0 instance, a topic, and a group to promptly receive task information notifications. For more information about the format of asynchronous notification messages, see <a href="https://help.aliyun.com/document_detail/2743997.html">Asynchronous notification message format</a>. For more information about how to use RocketMQ, see <a href="https://help.aliyun.com/document_detail/169009.html">Use an SDK for HTTP to send and receive normal messages</a>.</li>
     * <li>You can activate and connect to <a href="https://www.aliyun.com/product/aliware/eventbridge">EventBridge</a> in the same region as IMM to promptly receive task information notifications. For more information, see <a href="https://help.aliyun.com/document_detail/205730.html">Intelligent Media Management IMM events</a>.</li>
     * </ul>
     * </li>
     * </ul>
     * 
     * @param request the request parameters of CreateOfficeConversionTask  CreateOfficeConversionTaskRequest
     * @return CreateOfficeConversionTaskResponse
     */
    CompletableFuture<CreateOfficeConversionTaskResponse> createOfficeConversionTask(CreateOfficeConversionTaskRequest request);

    /**
     * <b>description</b> :
     * <p>The project name must be unique within a region.</p>
     * <ul>
     * <li>The number of projects you can create is limited. By default, you can create up to 100 projects. To increase the quota, submit a ticket or search for the DingTalk group number 88490020073 in DingTalk to join the group and apply for an increase.</li>
     * <li>After you create a project, you can continue to create other Intelligent Media Management (IMM) resources:<ul>
     * <li><a href="https://help.aliyun.com/document_detail/478160.html">Create a dataset</a></li>
     * <li><a href="https://help.aliyun.com/document_detail/479912.html">Create a trigger</a></li>
     * <li><a href="https://help.aliyun.com/document_detail/606694.html">Create a batch task</a></li>
     * <li><a href="https://help.aliyun.com/document_detail/478202.html">Create a binding task</a></li>
     * </ul>
     * </li>
     * </ul>
     * 
     * @param request the request parameters of CreateProject  CreateProjectRequest
     * @return CreateProjectResponse
     */
    CompletableFuture<CreateProjectResponse> createProject(CreateProjectRequest request);

    /**
     * <b>description</b> :
     * <p><strong>Before you call this operation, make sure that you fully understand the billing methods and <a href="https://help.aliyun.com/document_detail/477042.html">pricing</a> of Intelligent Media Management.</strong></p>
     * <blockquote>
     * <p>Notice: Asynchronous tasks do not guarantee timeliness.</p>
     * </blockquote>
     * <ul>
     * <li>Before you call this operation, make sure that you have indexed files into a dataset by using bindings (<a href="https://help.aliyun.com/document_detail/478202.html">CreateBinding</a>) or active indexing (<a href="https://help.aliyun.com/document_detail/478166.html">IndexFileMeta</a> or <a href="https://help.aliyun.com/document_detail/478167.html">BatchIndexFileMeta</a>).</li>
     * <li>Each time you call this operation, the files in the <code>Dataset</code> are processed <strong>incrementally</strong>. You can call this operation on a regular basis to process new files as they are added.</li>
     * <li>After the clustering is complete, you can call the <a href="https://help.aliyun.com/document_detail/611304.html">QuerySimilarImageClusters</a> operation to obtain the clustering results.</li>
     * <li>Each similar image cluster must contain at least two images. Deleting files from the dataset causes changes to the similar image clusters. If the number of images in a cluster drops below two after you delete images from the dataset, the cluster is automatically deleted.</li>
     * <li>This operation is asynchronous. After the task starts, the task information is retained for only 7 days and cannot be retrieved after 7 days. Call the <a href="https://help.aliyun.com/document_detail/478241.html">GetTask</a> or <a href="https://help.aliyun.com/document_detail/478242.html">ListTasks</a> operation to obtain the returned <code>TaskId</code> and view the task information. You can also configure the <a href="https://help.aliyun.com/document_detail/2743997.html">Notification</a> parameter to obtain the task information through message notifications.</li>
     * </ul>
     * 
     * @param request the request parameters of CreateSimilarImageClusteringTask  CreateSimilarImageClusteringTaskRequest
     * @return CreateSimilarImageClusteringTaskResponse
     */
    CompletableFuture<CreateSimilarImageClusteringTaskResponse> createSimilarImageClusteringTask(CreateSimilarImageClusteringTaskRequest request);

    /**
     * <b>description</b> :
     * <ul>
     * <li><strong>Before calling this operation, understand the billing methods and <a href="https://help.aliyun.com/document_detail/477042.html">pricing</a> of Intelligent Media Management (IMM).</strong></li>
     * <li>Before calling this operation, index files to a dataset by calling <a href="https://help.aliyun.com/document_detail/478202.html">CreateBinding</a>, <a href="https://help.aliyun.com/document_detail/478166.html">IndexFileMeta</a>, or <a href="https://help.aliyun.com/document_detail/478167.html">BatchIndexFileMeta</a>.</li>
     * <li>This is an asynchronous operation. After a task starts, its information is saved for only 7 days. The information cannot be retrieved after this period. Call <a href="https://help.aliyun.com/document_detail/478241.html">GetTask</a> or <a href="https://help.aliyun.com/document_detail/478242.html">ListTasks</a> with the returned TaskId to view task information. Alternatively, set the <a href="https://help.aliyun.com/document_detail/2743997.html">Notification</a> parameter to obtain task information from notification messages.</li>
     * </ul>
     * 
     * @param request the request parameters of CreateStory  CreateStoryRequest
     * @return CreateStoryResponse
     */
    CompletableFuture<CreateStoryResponse> createStory(CreateStoryRequest request);

    /**
     * <b>description</b> :
     * <p>Creates a trigger task. If you need to process data by using the <a href="https://help.aliyun.com/document_detail/99372.html">OSS data processing method</a>, make sure that you have <a href="https://help.aliyun.com/document_detail/478206.html">bound an OSS bucket</a>.</p>
     * 
     * @param request the request parameters of CreateTrigger  CreateTriggerRequest
     * @return CreateTriggerResponse
     */
    CompletableFuture<CreateTriggerResponse> createTrigger(CreateTriggerRequest request);

    /**
     * <b>description</b> :
     * <ul>
     * <li><strong>Before you call this operation, make sure that you fully understand the billing methods and <a href="https://help.aliyun.com/document_detail/2747104.html">pricing</a> of Intelligent Media Management.</strong></li>
     * <li>Before you call this operation, make sure that you have created a project in Intelligent Media Management. For more information, see <a href="https://help.aliyun.com/document_detail/478153.html">Create a project</a>.<blockquote>
     * <p>Notice: Asynchronous tasks do not guarantee real-time processing.</p>
     * </blockquote>
     * </li>
     * <li>For more information about the features of this operation, see <a href="https://help.aliyun.com/document_detail/477189.html">Video label detection</a>.</li>
     * <li>This operation supports multiple video formats, such as MP4, MPEG-TS, MKV, MOV, AVI, FLV, and M3U8.</li>
     * <li>This operation is asynchronous. After a task starts, the task information is retained for only 7 days. You cannot obtain the task information after 7 days. Call the <a href="https://help.aliyun.com/document_detail/478241.html">GetTask</a> or <a href="https://help.aliyun.com/document_detail/478242.html">ListTasks</a> operation to obtain the returned <code>TaskId</code> and view the task information. You can also configure the <a href="https://help.aliyun.com/document_detail/2743997.html">Notification</a> parameter to obtain the task information through message notifications.</li>
     * </ul>
     * 
     * @param request the request parameters of CreateVideoLabelClassificationTask  CreateVideoLabelClassificationTaskRequest
     * @return CreateVideoLabelClassificationTaskResponse
     */
    CompletableFuture<CreateVideoLabelClassificationTaskResponse> createVideoLabelClassificationTask(CreateVideoLabelClassificationTaskRequest request);

    /**
     * <b>description</b> :
     * <ul>
     * <li><strong>Before you call this operation, make sure that you fully understand the billing methods and <a href="https://help.aliyun.com/document_detail/88317.html">pricing</a> of Intelligent Media Management.</strong>
     * <notice>Asynchronous tasks do not guarantee timeliness.</notice></li>
     * <li>Detection results are returned through asynchronous message notifications. Valid values of the Suggestion field in the asynchronous message notification:<ul>
     * <li>pass: Approved. No non-compliant content is detected.</li>
     * <li>block: Blocked. Non-compliant content is detected. The Categories field indicates the non-compliant categories. For more information about the categories, see <a href="https://help.aliyun.com/document_detail/2743995.html">Content moderation results</a>.</li>
     * <li>review: Manual review required. After the manual review is completed, another asynchronous message notification is sent to inform you of the manual review result.</li>
     * </ul>
     * </li>
     * <li>Requirements for video frame capture:<ul>
     * <li>Video frame URLs support the following protocols: HTTP and HTTPS.</li>
     * <li>Video frames support the following formats: PNG, JPG, JPEG, BMP, GIF, and WEBP.</li>
     * <li>The size of a video frame cannot exceed 10 MB.</li>
     * <li>The resolution of a video frame should be no less than 256 × 256 pixels. A lower resolution may affect the recognition accuracy.</li>
     * <li>The response time of the video detection API operation depends on the download time of video frames. Make sure that the storage service where the video frames are stored is stable and reliable. We recommend that you use Alibaba Cloud Object Storage Service (OSS) or Content Delivery Network (CDN) caching.</li>
     * </ul>
     * </li>
     * <li>This operation is asynchronous. After a task starts, the task information is retained for only 7 days. You cannot obtain the task information after 7 days. Call the <a href="https://help.aliyun.com/document_detail/478241.html">GetTask</a> or <a href="https://help.aliyun.com/document_detail/478242.html">ListTasks</a> operation to obtain the returned TaskId and view the task information. You can also set the <a href="https://help.aliyun.com/document_detail/2743997.html">Notification</a> parameter to obtain the task information through message notifications.&gt;</li>
     * </ul>
     * 
     * @param request the request parameters of CreateVideoModerationTask  CreateVideoModerationTaskRequest
     * @return CreateVideoModerationTaskResponse
     */
    CompletableFuture<CreateVideoModerationTaskResponse> createVideoModerationTask(CreateVideoModerationTaskRequest request);

    /**
     * <b>description</b> :
     * <ul>
     * <li>You can delete a batch task only when it is in the Ready, Failed, Suspended, or Succeeded state. You cannot delete tasks in other running states.</li>
     * <li>Before deleting a batch task, call <a href="https://help.aliyun.com/document_detail/479922.html">GetBatch</a> to query the batch task status and ensure that the task can be successfully deleted.</li>
     * </ul>
     * 
     * @param request the request parameters of DeleteBatch  DeleteBatchRequest
     * @return DeleteBatchResponse
     */
    CompletableFuture<DeleteBatchResponse> deleteBatch(DeleteBatchRequest request);

    /**
     * <b>description</b> :
     * <ul>
     * <li>Before you call this operation, make sure that you are familiar with the <a href="https://help.aliyun.com/document_detail/477042.html">billing</a> of Intelligent Media Management (IMM).\<em>\</em>\<em>\</em></li>
     * <li>If you delete a binding, new changes in the OSS bucket are not synchronized to the dataset. Exercise caution when you perform this operation.</li>
     * </ul>
     * 
     * @param request the request parameters of DeleteBinding  DeleteBindingRequest
     * @return DeleteBindingResponse
     */
    CompletableFuture<DeleteBindingResponse> deleteBinding(DeleteBindingRequest request);

    /**
     * <b>description</b> :
     * <ul>
     * <li>Before you delete a dataset, make sure that you have deleted all index files created in the dataset. For more information about how to delete index files, refer to <a href="https://help.aliyun.com/document_detail/478172.html">DeleteFileMeta</a> and <a href="https://help.aliyun.com/document_detail/478173.html">BatchDeleteFileMeta</a>.</li>
     * <li>Before you delete a <a href="https://help.aliyun.com/document_detail/478160.html">dataset</a>, make sure that you have dissociated the dataset from the OSS bucket. For more information about how to dissociate the dataset, refer to <a href="https://help.aliyun.com/document_detail/478205.html">DeleteBinding</a>. Even if you set the <code>Cleanup</code> request parameter of <a href="https://help.aliyun.com/document_detail/478205.html">DeleteBinding</a> to <code>true</code>, manually added index files are not deleted. In this case, you must still use <a href="https://help.aliyun.com/document_detail/478172.html">DeleteFileMeta</a> and <a href="https://help.aliyun.com/document_detail/478173.html">BatchDeleteFileMeta</a> to manually delete the index files. For more information about the differences between automatically and manually created index files, refer to <a href="https://help.aliyun.com/document_detail/478166.html">Create metadata indexes</a>.</li>
     * </ul>
     * 
     * @param request the request parameters of DeleteDataset  DeleteDatasetRequest
     * @return DeleteDatasetResponse
     */
    CompletableFuture<DeleteDatasetResponse> deleteDataset(DeleteDatasetRequest request);

    /**
     * <b>description</b> :
     * <ul>
     * <li><strong>Before you call this operation, make sure that you fully understand the billing methods and <a href="https://help.aliyun.com/document_detail/477042.html">pricing</a> of Intelligent Media Management.</strong></li>
     * <li>A success response is returned regardless of whether the metadata of the file exists in the dataset.<blockquote>
     * <ul>
     * <li>Deleting metadata in a dataset <strong>does not</strong> delete the files stored in OSS or PDS. To delete the files, use the operations provided by OSS or PDS.</li>
     * </ul>
     * </blockquote>
     * </li>
     * <li>When you delete the metadata of a file, the corresponding face clustering group information and stories (if any) are updated accordingly, but the spatiotemporal clustering remains unchanged.</li>
     * </ul>
     * 
     * @param request the request parameters of DeleteFileMeta  DeleteFileMetaRequest
     * @return DeleteFileMetaResponse
     */
    CompletableFuture<DeleteFileMetaResponse> deleteFileMeta(DeleteFileMetaRequest request);

    /**
     * <b>description</b> :
     * <ul>
     * <li><strong>Make sure that you fully understand the billing methods and <a href="https://help.aliyun.com/document_detail/477042.html">pricing</a> of Intelligent Media Management before you call this operation.</strong></li>
     * <li>Before you call this operation, call the <a href="https://help.aliyun.com/document_detail/478188.html">CreateLocationDateClusteringTask</a> operation to perform spatiotemporal clustering.</li>
     * <li>A success response is returned regardless of whether the specified spatiotemporal clustering group ID exists.</li>
     * </ul>
     * 
     * @param request the request parameters of DeleteLocationDateCluster  DeleteLocationDateClusterRequest
     * @return DeleteLocationDateClusterResponse
     */
    CompletableFuture<DeleteLocationDateClusterResponse> deleteLocationDateCluster(DeleteLocationDateClusterRequest request);

    /**
     * <b>description</b> :
     * <ul>
     * <li>Before you delete a project, make sure that all resources in the project, such as datasets, bindings, batch processing tasks, and triggers, are deleted. For more information, see <a href="https://help.aliyun.com/document_detail/478164.html">DeleteDataset</a>, <a href="https://help.aliyun.com/document_detail/479918.html">DeleteBatch</a>, and <a href="https://help.aliyun.com/document_detail/479915.html">DeleteTrigger</a>.</li>
     * <li>After a project is deleted, all resources used by the project are recycled, and all related data is lost and cannot be recovered.</li>
     * </ul>
     * 
     * @param request the request parameters of DeleteProject  DeleteProjectRequest
     * @return DeleteProjectResponse
     */
    CompletableFuture<DeleteProjectResponse> deleteProject(DeleteProjectRequest request);

    /**
     * <b>description</b> :
     * <p>  Before you call this operation, make sure that you are familiar with the <a href="https://help.aliyun.com/document_detail/477042.html">billing</a> of Intelligent Media Management (IMM).****</p>
     * <ul>
     * <li>Before you call this operation, make sure that you have indexed file metadata into the dataset automatically by calling the <a href="https://help.aliyun.com/document_detail/478202.html">CreateBinding</a> operation or manually by calling the <a href="https://help.aliyun.com/document_detail/478166.html">IndexFileMeta</a> or <a href="https://help.aliyun.com/document_detail/478167.html">BatchIndexFileMeta</a> operation.</li>
     * <li>Before you call this operation, make sure that you have called the <a href="https://help.aliyun.com/document_detail/478193.html">CreateStory</a> or <a href="https://help.aliyun.com/document_detail/478196.html">CreateCustomizedStory</a> operation to create a story.</li>
     * </ul>
     * 
     * @param request the request parameters of DeleteStory  DeleteStoryRequest
     * @return DeleteStoryResponse
     */
    CompletableFuture<DeleteStoryResponse> deleteStory(DeleteStoryRequest request);

    /**
     * <b>description</b> :
     * <p>You can delete a trigger when the task is in the Ready, Failed, Suspended, or Succeeded state. You cannot delete a trigger for a task that is in the Running state.</p>
     * 
     * @param request the request parameters of DeleteTrigger  DeleteTriggerRequest
     * @return DeleteTriggerResponse
     */
    CompletableFuture<DeleteTriggerResponse> deleteTrigger(DeleteTriggerRequest request);

    /**
     * <b>description</b> :
     * <p>  Before you call this operation, make sure that you are familiar with the <a href="https://help.aliyun.com/document_detail/88317.html">billing</a> of Intelligent Media Management (IMM).****</p>
     * <ul>
     * <li>Before you call this operation, make sure that the project is bound to a bucket. For more information, see <a href="https://help.aliyun.com/document_detail/478206.html">AttachOSSBucket</a>.</li>
     * </ul>
     * 
     * @param request the request parameters of DetachOSSBucket  DetachOSSBucketRequest
     * @return DetachOSSBucketResponse
     */
    CompletableFuture<DetachOSSBucketResponse> detachOSSBucket(DetachOSSBucketRequest request);

    /**
     * <b>description</b> :
     * <p>  Before you call this operation, make sure that an Intelligent Media Management (IMM) project is created. For information about how to create a project, see <a href="https://help.aliyun.com/document_detail/478153.html">CreateProject</a>.</p>
     * <ul>
     * <li>For information about the image encoding formats supported by this operation, see <a href="https://help.aliyun.com/document_detail/475569.html">Limits on images</a>.</li>
     * </ul>
     * 
     * @param request the request parameters of DetectImageBodies  DetectImageBodiesRequest
     * @return DetectImageBodiesResponse
     */
    CompletableFuture<DetectImageBodiesResponse> detectImageBodies(DetectImageBodiesRequest request);

    /**
     * <b>description</b> :
     * <p>  For information about the image encoding formats supported by this operation, see <a href="https://help.aliyun.com/document_detail/475569.html">Limits</a>.</p>
     * 
     * @param request the request parameters of DetectImageCars  DetectImageCarsRequest
     * @return DetectImageCarsResponse
     */
    CompletableFuture<DetectImageCarsResponse> detectImageCars(DetectImageCarsRequest request);

    /**
     * <b>description</b> :
     * <p>  For information about the image encoding formats supported by this operation, see <a href="https://help.aliyun.com/document_detail/475569.html">Limits on images</a>.</p>
     * 
     * @param request the request parameters of DetectImageCodes  DetectImageCodesRequest
     * @return DetectImageCodesResponse
     */
    CompletableFuture<DetectImageCodesResponse> detectImageCodes(DetectImageCodesRequest request);

    /**
     * @param request the request parameters of DetectImageCropping  DetectImageCroppingRequest
     * @return DetectImageCroppingResponse
     */
    CompletableFuture<DetectImageCroppingResponse> detectImageCropping(DetectImageCroppingRequest request);

    /**
     * <b>description</b> :
     * <p>  Before you call this operation, make sure that you are familiar with the <a href="https://help.aliyun.com/document_detail/477042.html">billing</a> of Intelligent Media Management (IMM).****</p>
     * <ul>
     * <li>For information about the image encoding formats supported by this operation, see <a href="https://help.aliyun.com/document_detail/475569.html">Limits</a>.</li>
     * </ul>
     * 
     * @param request the request parameters of DetectImageFaces  DetectImageFacesRequest
     * @return DetectImageFacesResponse
     */
    CompletableFuture<DetectImageFacesResponse> detectImageFaces(DetectImageFacesRequest request);

    /**
     * <b>description</b> :
     * <ul>
     * <li>Before you call this operation, make sure that you are familiar with the <a href="https://help.aliyun.com/document_detail/477042.html">billing</a> of Intelligent Media Management (IMM).\<em>\</em>\<em>\</em></li>
     * <li>Make sure that an IMM <a href="https://help.aliyun.com/document_detail/478273.html">project</a> is created. For information about how to create a project, see <a href="https://help.aliyun.com/document_detail/478153.html">CreateProject</a>.</li>
     * <li>For more information about the features of this operation, see <a href="https://help.aliyun.com/document_detail/477179.html">Image label detection</a>.</li>
     * <li>For more information about the input images supported by this operation, see <a href="https://help.aliyun.com/document_detail/475569.html">Limits on images</a>.</li>
     * </ul>
     * 
     * @param request the request parameters of DetectImageLabels  DetectImageLabelsRequest
     * @return DetectImageLabelsResponse
     */
    CompletableFuture<DetectImageLabelsResponse> detectImageLabels(DetectImageLabelsRequest request);

    /**
     * <b>description</b> :
     * <ul>
     * <li><strong>Before you call this operation, make sure that you fully understand the billing methods and <a href="https://help.aliyun.com/document_detail/88317.html">pricing</a> of Intelligent Media Management.</strong></li>
     * <li>Before you call this operation, make sure that an available project (<a href="https://help.aliyun.com/document_detail/478273.html">Project</a>) exists in the current region. For more information, see <a href="https://help.aliyun.com/document_detail/478152.html">Project management</a>.</li>
     * <li>For more information about the input images supported by this feature, see <a href="https://help.aliyun.com/document_detail/475569.html">Image limits</a>.</li>
     * </ul>
     * 
     * @param request the request parameters of DetectImageScore  DetectImageScoreRequest
     * @return DetectImageScoreResponse
     */
    CompletableFuture<DetectImageScoreResponse> detectImageScore(DetectImageScoreRequest request);

    /**
     * <b>description</b> :
     * <p>  Before you call this operation, make sure that you are familiar with the <a href="https://help.aliyun.com/document_detail/477042.html">billing</a> of Intelligent Media Management (IMM).****</p>
     * <ul>
     * <li>The size of the image cannot exceed 20 MB.</li>
     * <li>The shortest side of the image is not less than 20 px, and the longest side is not more than 30,000 px.</li>
     * <li>The aspect ratio of the image is less than 1:2.</li>
     * <li>We recommend that you do not use an image that is smaller than 15 px × 15 px in size. Otherwise, the recognition rate is low.</li>
     * </ul>
     * 
     * @param request the request parameters of DetectImageTexts  DetectImageTextsRequest
     * @return DetectImageTextsResponse
     */
    CompletableFuture<DetectImageTextsResponse> detectImageTexts(DetectImageTextsRequest request);

    /**
     * <b>description</b> :
     * <ul>
     * <li><strong>Before you use this operation, make sure that you are familiar with the billing of Intelligent Media Management (IMM) and its <a href="https://help.aliyun.com/document_detail/88317.html">pricing</a>.</strong></li>
     * <li>Before you call this operation, make sure that a project is available in the current region. For more information, see <a href="https://help.aliyun.com/document_detail/478152.html">Project management</a>.</li>
     * </ul>
     * 
     * @param request the request parameters of DetectMediaMeta  DetectMediaMetaRequest
     * @return DetectMediaMetaResponse
     */
    CompletableFuture<DetectMediaMetaResponse> detectMediaMeta(DetectMediaMetaRequest request);

    /**
     * <b>description</b> :
     * <ul>
     * <li><strong>Before you use this API operation, make sure that you fully understand the billing method and <a href="https://help.aliyun.com/document_detail/477042.html">pricing</a> of Intelligent Media Management.</strong><blockquote>
     * <p>Text compliance detection supports only Chinese.</p>
     * </blockquote>
     * </li>
     * </ul>
     * 
     * @param request the request parameters of DetectTextAnomaly  DetectTextAnomalyRequest
     * @return DetectTextAnomalyResponse
     */
    CompletableFuture<DetectTextAnomalyResponse> detectTextAnomaly(DetectTextAnomalyRequest request);

    /**
     * <b>description</b> :
     * <p>  Before you call this operation, make sure that you are familiar with the billing of Intelligent Media Management (IMM).</p>
     * <ul>
     * <li>Make sure that an IMM project is created. For information about how to create a project, see <a href="https://help.aliyun.com/document_detail/478153.html">CreateProject</a>.</li>
     * <li>You can embed only text as blind watermarks to an image.</li>
     * <li>The format of the output image is the same as that of the input image.</li>
     * <li>A blind watermark can still be extracted even if attacks, such as compression, scaling, cropping, and color transformation, are performed on the image.</li>
     * <li>Pure black and white images and images with low resolution (roughly less than 200 px × 200 px,) are not supported.</li>
     * </ul>
     * 
     * @param request the request parameters of EncodeBlindWatermark  EncodeBlindWatermarkRequest
     * @return EncodeBlindWatermarkResponse
     */
    CompletableFuture<EncodeBlindWatermarkResponse> encodeBlindWatermark(EncodeBlindWatermarkRequest request);

    /**
     * <b>description</b> :
     * <ul>
     * <li><strong>Before using this interface, please make sure you fully understand the billing method and <a href="https://help.aliyun.com/document_detail/88317.html">pricing</a> of the Intelligent Media Management product.</strong></li>
     * <li>Before calling this interface, ensure that there is an available project (<a href="https://help.aliyun.com/document_detail/478273.html">Project</a>) in the current Region. For more details, see <a href="https://help.aliyun.com/document_detail/478152.html">Project Management</a>.</li>
     * <li>Supports common Word, Excel, PPT, PDF, and TXT documents.</li>
     * <li>The file size must not exceed 200 MB. The extracted plain text file size should not exceed 2 MB (approximately 600,000 Chinese characters).<blockquote>
     * <p>Notice: If the document format is complex or the text volume is too large, a timeout error may occur. In such scenarios, it is recommended to use the <a href="478228">CreateOfficeConversionTask</a> interface and specify the output format as txt to achieve similar functionality.</p>
     * </blockquote>
     * </li>
     * </ul>
     * 
     * @param request the request parameters of ExtractDocumentText  ExtractDocumentTextRequest
     * @return ExtractDocumentTextResponse
     */
    CompletableFuture<ExtractDocumentTextResponse> extractDocumentText(ExtractDocumentTextRequest request);

    /**
     * <b>description</b> :
     * <ul>
     * <li><strong>Before you call this operation, make sure that you fully understand the billing methods and <a href="https://help.aliyun.com/document_detail/477042.html">pricing</a> of Intelligent Media Management.</strong></li>
     * <li>Before you call this operation, make sure that you have indexed files into a dataset by using bindings (<a href="https://help.aliyun.com/document_detail/478202.html">CreateBinding</a>) or active indexing (<a href="https://help.aliyun.com/document_detail/478166.html">IndexFileMeta</a> or <a href="https://help.aliyun.com/document_detail/478167.html">BatchIndexFileMeta</a>).</li>
     * <li>The returned results are for reference only. Depending on the <a href="https://help.aliyun.com/document_detail/466304.html">workflow template configuration</a>, the categories and content of the obtained file metadata may differ from the examples. If you have any questions, join the DingTalk group for feedback. For the DingTalk group ID, refer to <a href="https://help.aliyun.com/document_detail/84454.html">Contact us</a>.</li>
     * <li>For the fields that participate in the search, refer to the <a href="https://help.aliyun.com/document_detail/2743991.html">list of supported fields and operators</a>.</li>
     * </ul>
     * 
     * @param request the request parameters of FuzzyQuery  FuzzyQueryRequest
     * @return FuzzyQueryResponse
     */
    CompletableFuture<FuzzyQueryResponse> fuzzyQuery(FuzzyQueryRequest request);

    /**
     * <b>description</b> :
     * <ul>
     * <li><strong>Before using this operation, make sure that you fully understand the billing of Intelligent Media Management and its <a href="https://help.aliyun.com/document_detail/88317.html">pricing</a>.</strong></li>
     * <li>Before invoking this operation, make sure that an active project exists in the current region. For details, see <a href="https://help.aliyun.com/document_detail/478152.html">Project management</a>.</li>
     * <li>By default, this operation processes only one video, audio, or subtitle stream. You can configure the number of video, audio, and subtitle streams to process.
     * <notice>The Video, Audio, and Subtitle parameters under Targets cannot all be empty. An empty value indicates that the corresponding processing is disabled. For example, if Video is empty, video processing is disabled and the output TS files do not contain a video stream.</notice></li>
     * <li>This operation requires the source video to have a minimum duration of approximately 0.x seconds, which varies depending on the output frame rate.</li>
     * <li>This operation supports generating both Media Playlists and Master Playlists. Pay attention to the metric descriptions in this document.</li>
     * <li>This is a synchronous operation. Synchronous or asynchronous transcoding is triggered only during playback or pre-transcoding. You can set the <a href="https://help.aliyun.com/document_detail/2743997.html">Notification</a> message notification parameter to obtain the transcoding task result through message notifications.</li>
     * <li>For more information about this feature, see <a href="https://help.aliyun.com/document_detail/477192.html">Just-in-time transcoding</a>.</li>
     * <li>The data processing capability of OSS also provides a playlist generation feature, but it only supports generating Media Playlists with simplified parameters. For details, see <a href="https://help.aliyun.com/document_detail/2709281.html">Generate a playlist</a> in OSS data processing.</li>
     * </ul>
     * 
     * @param request the request parameters of GenerateVideoPlaylist  GenerateVideoPlaylistRequest
     * @return GenerateVideoPlaylistResponse
     */
    CompletableFuture<GenerateVideoPlaylistResponse> generateVideoPlaylist(GenerateVideoPlaylistRequest request);

    /**
     * <b>description</b> :
     * <ul>
     * <li><strong>Before you use this operation, make sure that you are familiar with the billing of Intelligent Media Management. For more information, see <a href="https://help.aliyun.com/document_detail/477042.html">Pricing</a></strong>.</li>
     * <li>Do not perform cross-border access on OSS files. For example, if a file is stored in a bucket in the Singapore region, do not initiate preview, read, or download requests from the Chinese mainland. In such scenarios, the network link quality is significantly affected by the cross-border network environment, which may cause increased access latency, preview failures, download interruptions, or unstable connections. Network stability and access experience cannot be guaranteed. Make sure that the access point and the bucket are in the same region to avoid uncertainties caused by cross-border access.</li>
     * <li>The access credential expires in 30 minutes, and the refresh credential expires in 1 day.</li>
     * <li>The returned expiration time is in UTC, which is 8 hours behind UTC+8.</li>
     * <li>Supported input file formats:<ul>
     * <li>Word documents: doc, docx, txt, dot, wps, wpt, dotx, docm, dotm, and rtf.</li>
     * <li>Presentation documents (PPT): ppt, pptx, pptm, ppsx, ppsm, pps, potx, potm, dpt, and dps.</li>
     * <li>Excel documents: et, xls, xlt, xlsx, xlsm, xltx, xltm, and csv.</li>
     * <li>PDF documents: pdf.</li>
     * </ul>
     * </li>
     * <li>The maximum supported file size is 200 MB.</li>
     * <li>The maximum supported number of document pages is 5,000.</li>
     * <li>For projects created before December 1, 2023, billing is based on the number of document opens. Currently, billing is based on the number of API calls. To switch to the new billing mode, create a new project. Note that each API call can be used by only one user. If the call is reused, only the last user can access the document normally, and the access permissions of other users are revoked.</li>
     * <li>Activate Message Service (MNS) in the same region as Intelligent Media Management, create a topic and a queue, and configure a subscription. You can pass in the MNS topic name by using the NotifyTopicName parameter to receive message notifications about file saves. For more information about the MNS SDK, see <a href="https://help.aliyun.com/document_detail/32449.html">Receive and delete messages</a>.
     * For an example of the JSON format of the Message field in file save message notifications, see <a href="https://help.aliyun.com/document_detail/2743999.html">WebOffice message notification format</a>.<blockquote>
     * <p>To use the versioning feature, you must first enable versioning in OSS and then set the History parameter to true.
     * .</p>
     * </blockquote>
     * </li>
     * </ul>
     * 
     * @param request the request parameters of GenerateWebofficeToken  GenerateWebofficeTokenRequest
     * @return GenerateWebofficeTokenResponse
     */
    CompletableFuture<GenerateWebofficeTokenResponse> generateWebofficeToken(GenerateWebofficeTokenRequest request);

    /**
     * @param request the request parameters of GetBatch  GetBatchRequest
     * @return GetBatchResponse
     */
    CompletableFuture<GetBatchResponse> getBatch(GetBatchRequest request);

    /**
     * <b>description</b> :
     * <ul>
     * <li><strong>Ensure that you fully understand the billing methods and <a href="https://help.aliyun.com/document_detail/477042.html">pricing</a> of Intelligent Media Management before you call this operation.</strong></li>
     * <li>Ensure that you have created the corresponding binding relationship by calling the <a href="https://help.aliyun.com/document_detail/478202.html">CreateBinding</a> operation.</li>
     * </ul>
     * 
     * @param request the request parameters of GetBinding  GetBindingRequest
     * @return GetBindingResponse
     */
    CompletableFuture<GetBindingResponse> getBinding(GetBindingRequest request);

    /**
     * @deprecated OpenAPI GetDRMLicense is deprecated  * @param request  the request parameters of GetDRMLicense  GetDRMLicenseRequest
     * @return GetDRMLicenseResponse
     */
    @Deprecated
    CompletableFuture<GetDRMLicenseResponse> getDRMLicense(GetDRMLicenseRequest request);

    /**
     * <b>description</b> :
     * <ul>
     * <li><strong>Before you call this operation, make sure that you fully understand the billing methods and <a href="https://help.aliyun.com/document_detail/477042.html">pricing</a> of Intelligent Media Management.</strong></li>
     * <li>You can obtain real-time file statistics information when you query dataset information. This feature is enabled through parameter settings. For more details, see the request parameters section.</li>
     * </ul>
     * 
     * @param request the request parameters of GetDataset  GetDatasetRequest
     * @return GetDatasetResponse
     */
    CompletableFuture<GetDatasetResponse> getDataset(GetDatasetRequest request);

    /**
     * <b>description</b> :
     * <ul>
     * <li>Before calling this operation, ensure that you have created a project in Intelligent Media Management. For more information, see <a href="https://help.aliyun.com/document_detail/478153.html">Create a project</a>.</li>
     * <li>Before calling this operation, ensure that you have created an image blind watermark extraction task and obtained the <code>TaskId</code> of the task.</li>
     * </ul>
     * 
     * @param request the request parameters of GetDecodeBlindWatermarkResult  GetDecodeBlindWatermarkResultRequest
     * @return GetDecodeBlindWatermarkResultResponse
     */
    CompletableFuture<GetDecodeBlindWatermarkResultResponse> getDecodeBlindWatermarkResult(GetDecodeBlindWatermarkResultRequest request);

    /**
     * <b>description</b> :
     * <ul>
     * <li><strong>Before you call this operation, make sure that you fully understand the billing methods and <a href="https://help.aliyun.com/document_detail/477042.html">pricing</a> of Intelligent Media Management.</strong></li>
     * <li>Before you call this operation, make sure that you have grouped all faces in the dataset (<a href="~~CreateDataset~~">CreateDataset</a>) by creating a face clustering task (<a href="~~CreateFigureClusteringTask~~">CreateFigureClusteringTask</a>).</li>
     * </ul>
     * 
     * @param request the request parameters of GetFigureCluster  GetFigureClusterRequest
     * @return GetFigureClusterResponse
     */
    CompletableFuture<GetFigureClusterResponse> getFigureCluster(GetFigureClusterRequest request);

    /**
     * <b>description</b> :
     * <ul>
     * <li><strong>Before calling this operation, make sure that you fully understand the billing methods and <a href="https://help.aliyun.com/document_detail/477042.html">pricing</a> of Intelligent Media Management.</strong></li>
     * <li>Before calling this operation, make sure that you have indexed the files into a dataset by using the binding method (<a href="https://help.aliyun.com/document_detail/478202.html">CreateBinding</a>) or the active indexing method (<a href="https://help.aliyun.com/document_detail/478166.html">IndexFileMeta</a> or <a href="https://help.aliyun.com/document_detail/478167.html">BatchIndexFileMeta</a>).</li>
     * <li>The response is only an example. The categories and content of the retrieved file metadata may vary from the example based on the <a href="https://help.aliyun.com/document_detail/466304.html">workflow template configuration</a>. If you have any questions, join the DingTalk group for feedback. For the DingTalk group ID, refer to <a href="https://help.aliyun.com/document_detail/84454.html">Contact us</a>.</li>
     * </ul>
     * 
     * @param request the request parameters of GetFileMeta  GetFileMetaRequest
     * @return GetFileMetaResponse
     */
    CompletableFuture<GetFileMetaResponse> getFileMeta(GetFileMetaRequest request);

    /**
     * @param request the request parameters of GetImageModerationResult  GetImageModerationResultRequest
     * @return GetImageModerationResultResponse
     */
    CompletableFuture<GetImageModerationResultResponse> getImageModerationResult(GetImageModerationResultRequest request);

    /**
     * <b>description</b> :
     * <ul>
     * <li><strong>Before you call this operation, make sure that you fully understand the billing methods and <a href="https://help.aliyun.com/document_detail/477042.html">pricing</a> of Intelligent Media Management.</strong></li>
     * <li>Before you call this operation, make sure that you have called the <a href="https://help.aliyun.com/document_detail/478206.html">Bind an OSS bucket</a> operation to bind the project to an OSS bucket.</li>
     * </ul>
     * 
     * @param request the request parameters of GetOSSBucketAttachment  GetOSSBucketAttachmentRequest
     * @return GetOSSBucketAttachmentResponse
     */
    CompletableFuture<GetOSSBucketAttachmentResponse> getOSSBucketAttachment(GetOSSBucketAttachmentRequest request);

    /**
     * <b>description</b> :
     * <p>Querying project information supports obtaining real-time file statistics information, which is enabled through parameter settings. For details, see the request parameters section.</p>
     * <blockquote>
     * <p>Notice: File statistics are supported only for datasets created before December 20, 2025.</p>
     * </blockquote>
     * 
     * @param request the request parameters of GetProject  GetProjectRequest
     * @return GetProjectResponse
     */
    CompletableFuture<GetProjectResponse> getProject(GetProjectRequest request);

    /**
     * <b>description</b> :
     * <ul>
     * <li><strong>Before you call this operation, make sure that you fully understand the billing methods and <a href="https://help.aliyun.com/document_detail/477042.html">pricing</a> of Intelligent Media Management.</strong></li>
     * <li>Before calling this operation, make sure that you have indexed files into a dataset by using bindings (<a href="https://help.aliyun.com/document_detail/478202.html">CreateBinding</a>) or active indexing (<a href="https://help.aliyun.com/document_detail/478166.html">IndexFileMeta</a> or <a href="https://help.aliyun.com/document_detail/478167.html">BatchIndexFileMeta</a>).</li>
     * <li>Before calling this operation, make sure that you have generated album stories by using the <a href="https://help.aliyun.com/document_detail/478193.html">Create a story</a> or <a href="https://help.aliyun.com/document_detail/478196.html">Create a custom story</a> operation.</li>
     * </ul>
     * 
     * @param request the request parameters of GetStory  GetStoryRequest
     * @return GetStoryResponse
     */
    CompletableFuture<GetStoryResponse> getStory(GetStoryRequest request);

    /**
     * <b>description</b> :
     * <p><em>Before you call this API operation, make sure that you fully understand the billing methods and <a href="https://help.aliyun.com/document_detail/477042.html">pricing</a> of Intelligent Media Management.</em>*</p>
     * 
     * @param request the request parameters of GetTask  GetTaskRequest
     * @return GetTaskResponse
     */
    CompletableFuture<GetTaskResponse> getTask(GetTaskRequest request);

    /**
     * @param request the request parameters of GetTrigger  GetTriggerRequest
     * @return GetTriggerResponse
     */
    CompletableFuture<GetTriggerResponse> getTrigger(GetTriggerRequest request);

    /**
     * <b>description</b> :
     * <ul>
     * <li>Before calling this operation, ensure that you have created a project (<a href="https://help.aliyun.com/document_detail/478273.html">Project</a>) in Intelligent Media Management. For more information, see <a href="https://help.aliyun.com/document_detail/478153.html">Create a project</a>.</li>
     * <li>Before calling this operation, ensure that you have created a <a href="https://help.aliyun.com/document_detail/478223.html">video tagging task</a> and obtained the <code>TaskId</code> of the task.</li>
     * </ul>
     * 
     * @param request the request parameters of GetVideoLabelClassificationResult  GetVideoLabelClassificationResultRequest
     * @return GetVideoLabelClassificationResultResponse
     */
    CompletableFuture<GetVideoLabelClassificationResultResponse> getVideoLabelClassificationResult(GetVideoLabelClassificationResultRequest request);

    /**
     * @param request the request parameters of GetVideoModerationResult  GetVideoModerationResultRequest
     * @return GetVideoModerationResultResponse
     */
    CompletableFuture<GetVideoModerationResultResponse> getVideoModerationResult(GetVideoModerationResultRequest request);

    /**
     * <b>description</b> :
     * <ul>
     * <li><strong>Make sure you understand the billing methods and <a href="https://help.aliyun.com/document_detail/477042.html">pricing</a> of Intelligent Media Management before you use this API.</strong></li>
     * <li>For a list of supported data processing operations for indexing object metadata, see <a href="https://help.aliyun.com/document_detail/466304.html">Workflow templates and operators</a>.</li>
     * <li>The total number and size of files that can be indexed are limited. For more information, see the Dataset limits section in <a href="https://help.aliyun.com/document_detail/475569.html">Limits</a>. For information about how to create a dataset, see the parameter descriptions.</li>
     * <li>For a list of regions where you can index object metadata, see the \&quot;Features supported by region, Datasets and indexes\&quot; section in <a href="https://help.aliyun.com/document_detail/475569.html">Limits</a>.</li>
     * <li>After you index object metadata, you can retrieve data using <a href="https://help.aliyun.com/document_detail/478175.html">Simple query</a>. For information about other retrieval features, see <a href="https://help.aliyun.com/document_detail/2402363.html">Query and statistics</a>. You can also create face groups using <a href="https://help.aliyun.com/document_detail/478180.html">Create a face clustering task</a>. For information about other clustering features, see <a href="https://help.aliyun.com/document_detail/2402365.html">Intelligent management</a>.<blockquote>
     * <ul>
     * <li>This is an asynchronous operation. After you submit a request, the file is processed. The processing time can range from several seconds to several minutes or longer, depending on the <a href="https://help.aliyun.com/document_detail/466304.html">workflow template and operators</a> and file content. After the processing is complete, the metadata is stored in the dataset. You can use the <a href="https://help.aliyun.com/document_detail/603317.html">message subscription</a> feature to receive a notification when the task is complete.</li>
     * </ul>
     * </blockquote>
     * </li>
     * </ul>
     * 
     * @param request the request parameters of IndexFileMeta  IndexFileMetaRequest
     * @return IndexFileMetaResponse
     */
    CompletableFuture<IndexFileMetaResponse> indexFileMeta(IndexFileMetaRequest request);

    /**
     * <b>description</b> :
     * <ul>
     * <li><strong>Please ensure that you fully understand the billing method and <a href="https://help.aliyun.com/document_detail/88317.html">pricing</a> of the Intelligent Media Management product before using this interface.</strong></li>
     * <li>Ensure that you have called <a href="%EF%BD%9E%EF%BD%9E478206%EF%BD%9E%EF%BD%9E">Bind Object Storage Bucket</a> to bind the OSS Bucket to the project.</li>
     * </ul>
     * 
     * @param request the request parameters of ListAttachedOSSBuckets  ListAttachedOSSBucketsRequest
     * @return ListAttachedOSSBucketsResponse
     */
    CompletableFuture<ListAttachedOSSBucketsResponse> listAttachedOSSBuckets(ListAttachedOSSBucketsRequest request);

    /**
     * @param request the request parameters of ListBatches  ListBatchesRequest
     * @return ListBatchesResponse
     */
    CompletableFuture<ListBatchesResponse> listBatches(ListBatchesRequest request);

    /**
     * <b>description</b> :
     * <p><em>Before you call this operation, make sure that you fully understand the billing methods and <a href="https://help.aliyun.com/document_detail/477042.html">pricing</a> of Intelligent Media Management.</em>*</p>
     * 
     * @param request the request parameters of ListBindings  ListBindingsRequest
     * @return ListBindingsResponse
     */
    CompletableFuture<ListBindingsResponse> listBindings(ListBindingsRequest request);

    /**
     * @param request the request parameters of ListDatasets  ListDatasetsRequest
     * @return ListDatasetsResponse
     */
    CompletableFuture<ListDatasetsResponse> listDatasets(ListDatasetsRequest request);

    /**
     * <b>description</b> :
     * <p>Supports paginated data retrieval. Paged query the first page, set MaxResults to limit the number of returned entries. The NextToken value in the response serves as the token for querying subsequent pages. Paged query subsequent pages, set the NextToken parameter to the NextToken value obtained from the previous response, and set MaxResults to limit the number of returned entries.</p>
     * 
     * @param request the request parameters of ListProjects  ListProjectsRequest
     * @return ListProjectsResponse
     */
    CompletableFuture<ListProjectsResponse> listProjects(ListProjectsRequest request);

    /**
     * @param request the request parameters of ListRegions  ListRegionsRequest
     * @return ListRegionsResponse
     */
    CompletableFuture<ListRegionsResponse> listRegions(ListRegionsRequest request);

    /**
     * <b>description</b> :
     * <p><em>Before you call this operation, make sure that you fully understand the billing methods and <a href="https://help.aliyun.com/document_detail/477042.html">pricing</a> of Intelligent Media Management.</em>*</p>
     * 
     * @param request the request parameters of ListTasks  ListTasksRequest
     * @return ListTasksResponse
     */
    CompletableFuture<ListTasksResponse> listTasks(ListTasksRequest request);

    /**
     * @param request the request parameters of ListTriggers  ListTriggersRequest
     * @return ListTriggersResponse
     */
    CompletableFuture<ListTriggersResponse> listTriggers(ListTriggersRequest request);

    /**
     * <b>description</b> :
     * <ul>
     * <li><strong>Before calling this operation, make sure that you fully understand the billing methods and <a href="https://help.aliyun.com/document_detail/477042.html">pricing</a> of Intelligent Media Management.</strong></li>
     * <li>Before calling this operation, make sure that you have grouped all faces in the dataset (<a href="~~CreateDataset~~">CreateDataset</a>) by creating a face clustering task (<a href="~~CreateFigureClusteringTask~~">CreateFigureClusteringTask</a>).</li>
     * </ul>
     * 
     * @param request the request parameters of QueryFigureClusters  QueryFigureClustersRequest
     * @return QueryFigureClustersResponse
     */
    CompletableFuture<QueryFigureClustersResponse> queryFigureClusters(QueryFigureClustersRequest request);

    /**
     * <b>description</b> :
     * <p>  Before you call this operation, make sure that you are familiar with the <a href="https://help.aliyun.com/document_detail/477042.html">billing</a> of IMM.****</p>
     * <ul>
     * <li>Before you call this operation, make sure that you have called the <a href="https://help.aliyun.com/document_detail/478188.html">CreateLocationDateClusteringTask</a> operation to create spatiotemporal clusters in the project.</li>
     * </ul>
     * 
     * @param request the request parameters of QueryLocationDateClusters  QueryLocationDateClustersRequest
     * @return QueryLocationDateClustersResponse
     */
    CompletableFuture<QueryLocationDateClustersResponse> queryLocationDateClusters(QueryLocationDateClustersRequest request);

    /**
     * <b>description</b> :
     * <ul>
     * <li><strong>Before you call this operation, make sure that you fully understand the billing methods and <a href="https://help.aliyun.com/document_detail/477042.html">pricing</a> of Intelligent Media Management.</strong></li>
     * <li>Before you call this operation, call the <a href="https://help.aliyun.com/document_detail/611302.html">CreateSimilarImageClusteringTask</a> operation to cluster similar images in the dataset.</li>
     * </ul>
     * 
     * @param request the request parameters of QuerySimilarImageClusters  QuerySimilarImageClustersRequest
     * @return QuerySimilarImageClustersResponse
     */
    CompletableFuture<QuerySimilarImageClustersResponse> querySimilarImageClusters(QuerySimilarImageClustersRequest request);

    /**
     * <b>description</b> :
     * <ul>
     * <li><strong>Before calling this operation, make sure that you fully understand the billing methods and <a href="https://help.aliyun.com/document_detail/477042.html">pricing</a> of Intelligent Media Management.</strong></li>
     * <li>Before calling this operation, make sure that you have indexed files into a dataset by using the binding method (<a href="https://help.aliyun.com/document_detail/478202.html">CreateBinding</a>) or the active indexing method (<a href="https://help.aliyun.com/document_detail/478166.html">IndexFileMeta</a> or <a href="https://help.aliyun.com/document_detail/478167.html">BatchIndexFileMeta</a>).</li>
     * <li>Before calling this operation, make sure that you have generated album stories by using the <a href="https://help.aliyun.com/document_detail/478193.html">Create a story</a> or <a href="https://help.aliyun.com/document_detail/478196.html">Create a custom story</a> operation.</li>
     * </ul>
     * 
     * @param request the request parameters of QueryStories  QueryStoriesRequest
     * @return QueryStoriesResponse
     */
    CompletableFuture<QueryStoriesResponse> queryStories(QueryStoriesRequest request);

    /**
     * <b>description</b> :
     * <p><em>Make sure that you are familiar with the billing method and <a href="https://help.aliyun.com/document_detail/477042.html">pricing</a> of Intelligent Media Management (IMM) before you invoke this operation.</em>*</p>
     * <ul>
     * <li>For billing details, refer to <a href="https://help.aliyun.com/document_detail/2639703.html">WebOffice billing</a>.</li>
     * <li>The access token expires in 30 minutes. Open the preview before the access token expires. After the token expires, previewing is no longer available.</li>
     * <li>The refresh token expires in 1 day. Invoke the refresh operation before the refresh token expires. After the token expires, it becomes invalid.</li>
     * <li>The returned expiration time is in UTC, which is 8 hours behind UTC+8.<blockquote>
     * <p>The access token is used for actual preview session access. The refresh token simplifies the parameter settings required for refreshing tokens. You can use the refresh token to directly obtain a new token with the previously configured settings.</p>
     * </blockquote>
     * </li>
     * </ul>
     * 
     * @param request the request parameters of RefreshWebofficeToken  RefreshWebofficeTokenRequest
     * @return RefreshWebofficeTokenResponse
     */
    CompletableFuture<RefreshWebofficeTokenResponse> refreshWebofficeToken(RefreshWebofficeTokenRequest request);

    /**
     * @param request the request parameters of RemoveStoryFiles  RemoveStoryFilesRequest
     * @return RemoveStoryFilesResponse
     */
    CompletableFuture<RemoveStoryFilesResponse> removeStoryFiles(RemoveStoryFilesRequest request);

    /**
     * <b>description</b> :
     * <p>Only batch tasks in the Suspended or Failed state can be resumed. After a batch task is resumed, it continues to execute unfinished tasks.</p>
     * 
     * @param request the request parameters of ResumeBatch  ResumeBatchRequest
     * @return ResumeBatchResponse
     */
    CompletableFuture<ResumeBatchResponse> resumeBatch(ResumeBatchRequest request);

    /**
     * <b>description</b> :
     * <p>Only triggers in the Suspended or Failed state can be resumed. After a trigger is resumed, it continues to execute unfinished tasks.</p>
     * 
     * @param request the request parameters of ResumeTrigger  ResumeTriggerRequest
     * @return ResumeTriggerResponse
     */
    CompletableFuture<ResumeTriggerResponse> resumeTrigger(ResumeTriggerRequest request);

    /**
     * <b>description</b> :
     * <ul>
     * <li><strong>Before you use this operation, make sure that you fully understand the billing methods and <a href="https://help.aliyun.com/document_detail/88317.html">pricing</a> of Intelligent Media Management.</strong></li>
     * <li>Before you call this operation, make sure that you have clustered all faces in the dataset by creating a figure clustering task (<a href="https://help.aliyun.com/document_detail/478180.html">CreateFigureClusteringTask</a>).</li>
     * </ul>
     * 
     * @param request the request parameters of SearchImageFigureCluster  SearchImageFigureClusterRequest
     * @return SearchImageFigureClusterResponse
     */
    CompletableFuture<SearchImageFigureClusterResponse> searchImageFigureCluster(SearchImageFigureClusterRequest request);

    /**
     * <b>description</b> :
     * <h3>Precautions</h3>
     * <ul>
     * <li><strong>Before calling this operation, ensure that you fully understand the billing methods and <a href="https://help.aliyun.com/document_detail/477042.html">pricing</a> of Intelligent Media Management.</strong> Each request to this operation incurs one semantic understanding fee and one query fee.</li>
     * <li>Before calling this operation, ensure that you have indexed files into a dataset by binding (<a href="https://help.aliyun.com/document_detail/478202.html">CreateBinding</a>) or active indexing (<a href="https://help.aliyun.com/document_detail/478166.html">IndexFileMeta</a> or <a href="https://help.aliyun.com/document_detail/478167.html">BatchIndexFileMeta</a>).</li>
     * <li>The returned results are for reference only. Depending on the <a href="https://help.aliyun.com/document_detail/466304.html">workflow template configuration</a>, the categories and content of the retrieved file metadata may differ from the examples. If you have any questions, join the DingTalk group for feedback. For the DingTalk group ID, refer to <a href="https://help.aliyun.com/document_detail/84454.html">Contact us</a>.</li>
     * </ul>
     * <h3>Limits</h3>
     * <ul>
     * <li>A maximum of 100 file records are returned for each query.</li>
     * <li>Paged queries are not supported.</li>
     * <li>Natural language understanding is not guaranteed to be completely accurate.</li>
     * <li>This feature is not supported in the US (Silicon Valley) and US (Virginia) regions.</li>
     * </ul>
     * <h3>Usage</h3>
     * <p>Use natural language keywords to search for files in a dataset. Currently, the supported key information includes labels (Labels.LabelName), time (ProduceTime), and locations (Address.AddressLine). For example, if you use <code>scenery in Hangzhou in 2023</code> as the query condition, it is intelligently split into the following three conditions to find files that meet all these conditions:</p>
     * <ul>
     * <li>ProduceTime: From 00:00:00 on January 1, 2023 to 23:59:59 on December 31, 2023.</li>
     * <li>Address.AddressLine: Contains the keyword <code>Hangzhou</code>.</li>
     * <li>Labels.LabelName: Contains the <code>scenery</code> label.
     * In combination with the <a href="https://help.aliyun.com/document_detail/466304.html">workflow template configuration</a>, when the template includes the <code>ImageEmbeddingExtraction</code> operator, the search request provides content-based image search. This means the <code>Query</code> content you enter is also understood as the content contained in the image, thereby implementing intelligent image retrieval.</li>
     * </ul>
     * 
     * @param request the request parameters of SemanticQuery  SemanticQueryRequest
     * @return SemanticQueryResponse
     */
    CompletableFuture<SemanticQueryResponse> semanticQuery(SemanticQueryRequest request);

    /**
     * <b>description</b> :
     * <ul>
     * <li><strong>Before calling this operation, make sure that you fully understand the billing methods and <a href="https://help.aliyun.com/document_detail/477042.html">pricing</a> of Intelligent Media Management.</strong></li>
     * <li>Before calling this operation, make sure that you have indexed files into a dataset by using bindings (<a href="https://help.aliyun.com/document_detail/478202.html">CreateBinding</a>) or active indexing (<a href="https://help.aliyun.com/document_detail/478166.html">IndexFileMeta</a> or <a href="https://help.aliyun.com/document_detail/478167.html">BatchIndexFileMeta</a>).</li>
     * <li>The returned results are only examples. Depending on the <a href="https://help.aliyun.com/document_detail/466304.html">workflow template configuration</a>, the categories and content of the obtained file metadata may differ from the examples. If you have any questions, join the DingTalk group for feedback. For the DingTalk group ID, refer to <a href="https://help.aliyun.com/document_detail/84454.html">Contact us</a>.
     * <strong>Limits</strong></li>
     * <li>Each query returns a maximum of 100 files.</li>
     * <li>Each query returns a maximum of 2,000 pieces of aggregation statistics information.</li>
     * <li>A maximum of 100 subquery conditions are supported.</li>
     * <li>A maximum nesting depth of 5 levels is supported for subqueries.
     * <strong>Query condition examples</strong></li>
     * <li>To search for JPEG images with a size greater than 1,000 pixels, specify the Query parameter as follows:</li>
     * </ul>
     * <pre><code>{
     *   &quot;SubQueries&quot;:[
     *     {
     *       &quot;Field&quot;:&quot;ContentType&quot;,
     *       &quot;Value&quot;: &quot;image/jpeg&quot;,
     *       &quot;Operation&quot;:&quot;eq&quot;
     *     },         
     *     {
     *       &quot;Field&quot;:&quot;ImageWidth&quot;,
     *       &quot;Value&quot;:&quot;1000&quot;,
     *       &quot;Operation&quot;:&quot;gt&quot;
     *     }
     *   ],
     *   &quot;Operation&quot;:&quot;and&quot;
     * }
     * </code></pre>
     * <ul>
     * <li>To search for all files in <code>oss://examplebucket/path/</code> that contain the <code>TV</code> or <code>Speaker</code> tag and are larger than 10 MB, specify the Query parameter as follows:<blockquote>
     * <p>Here, <code>TV</code> and <code>Speaker</code> are different tags of the same file and exist as two independent objects in the <code>Labels</code> field. Note the difference between this and the next example.</p>
     * </blockquote>
     * </li>
     * </ul>
     * <pre><code>{
     *   &quot;SubQueries&quot;: [
     *     {
     *       &quot;Field&quot;: &quot;URI&quot;,
     *       &quot;Value&quot;: &quot;oss://examplebucket/path/&quot;,
     *       &quot;Operation&quot;: &quot;prefix&quot;
     *     },
     *     {
     *       &quot;Field&quot;: &quot;Size&quot;,
     *       &quot;Value&quot;: &quot;1048576&quot;,
     *       &quot;Operation&quot;: &quot;gt&quot;
     *     },
     *     {
     *       &quot;SubQueries&quot;: [
     *         {
     *           &quot;Field&quot;: &quot;Labels.LabelName&quot;,
     *           &quot;Value&quot;: &quot;TV&quot;,
     *           &quot;Operation&quot;: &quot;eq&quot;
     *         },
     *         {
     *           &quot;Field&quot;: &quot;Labels.LabelName&quot;,
     *           &quot;Value&quot;: &quot;Speaker&quot;,
     *           &quot;Operation&quot;: &quot;eq&quot;
     *         }
     *       ],
     *       &quot;Operation&quot;: &quot;or&quot;
     *     }
     *   ],
     *   &quot;Operation&quot;: &quot;and&quot;
     * }
     *         
     * </code></pre>
     * <ul>
     * <li>To exclude files that contain face information of a male older than 36 years, specify the Query parameter as follows:<blockquote>
     * <p>Unlike the previous example, this requires a single face to meet both conditions: older than 36 years and male. This is different from a requirement where an image contains multiple faces, one of which is male and another is older than 36 years. In this request, you must use a <code>nested</code> query to ensure that the conditions are met within the same element.</p>
     * </blockquote>
     * </li>
     * </ul>
     * <pre><code>{
     *     &quot;Operation&quot;: &quot;not&quot;,
     *     &quot;SubQueries&quot;: [{
     *         &quot;Operation&quot;: &quot;nested&quot;,
     *         &quot;SubQueries&quot;: [{
     *             &quot;Operation&quot;: &quot;and&quot;,
     *             &quot;SubQueries&quot;: [{
     *                 &quot;Field&quot;: &quot;Figures.Age&quot;,
     *                 &quot;Operation&quot;: &quot;gt&quot;,
     *                 &quot;Value&quot;: &quot;36&quot;
     *             }, {
     *                 &quot;Field&quot;: &quot;Figures.Gender&quot;,
     *                 &quot;Operation&quot;: &quot;eq&quot;,
     *                 &quot;Value&quot;: &quot;male&quot;
     *             }]
     *         }]
     *     }]
     * }
     * </code></pre>
     * <ul>
     * <li>To search for JPEG images that have both custom tags and system tags, specify the Query parameter as follows:</li>
     * </ul>
     * <pre><code>{
     *   &quot;SubQueries&quot;:[
     *     {
     *       &quot;Field&quot;:&quot;ContentType&quot;,
     *       &quot;Value&quot;: &quot;image/jpeg&quot;,
     *       &quot;Operation&quot;:&quot;eq&quot;
     *     },         
     *     {
     *       &quot;Field&quot;:&quot;CustomLabels.test&quot;,
     *       &quot;Operation&quot;:&quot;exist&quot;
     *     },         
     *     {
     *       &quot;Field&quot;:&quot;Labels.LabelName&quot;,
     *       &quot;Operation&quot;:&quot;exist&quot;
     *     }
     *   ],
     *   &quot;Operation&quot;:&quot;and&quot;
     * }
     * </code></pre>
     * <p>Based on the preceding search conditions, you can also use aggregation operations to collect statistics and analyze different data. For example, you can calculate the total size, count, average, or extreme values of all files that meet the search conditions, or collect statistics on the size distribution of all images that meet the search conditions.</p>
     * 
     * @param request the request parameters of SimpleQuery  SimpleQueryRequest
     * @return SimpleQueryResponse
     */
    CompletableFuture<SimpleQueryResponse> simpleQuery(SimpleQueryRequest request);

    /**
     * <b>description</b> :
     * <p>You can pause a task when it is in the Running state. To resume the task, call the <a href="https://help.aliyun.com/document_detail/479914.html">ResumeBatch</a> operation.</p>
     * 
     * @param request the request parameters of SuspendBatch  SuspendBatchRequest
     * @return SuspendBatchResponse
     */
    CompletableFuture<SuspendBatchResponse> suspendBatch(SuspendBatchRequest request);

    /**
     * <b>description</b> :
     * <p>You can pause a trigger when it is in the Running state. To resume execution, call the <a href="https://help.aliyun.com/document_detail/479919.html">ResumeTrigger</a> operation.</p>
     * 
     * @param request the request parameters of SuspendTrigger  SuspendTriggerRequest
     * @return SuspendTriggerResponse
     */
    CompletableFuture<SuspendTriggerResponse> suspendTrigger(SuspendTriggerRequest request);

    /**
     * <b>description</b> :
     * <ul>
     * <li>When you update a batch task, the task can be updated only when its status is Ready or Failed. The update does not change the current task status.</li>
     * <li>After the update is complete, the previously unfinished batch task does not automatically resume execution. You can call the <a href="https://help.aliyun.com/document_detail/479914.html">ResumeBatch</a> operation to resume the execution of the batch task.</li>
     * </ul>
     * 
     * @param request the request parameters of UpdateBatch  UpdateBatchRequest
     * @return UpdateBatchResponse
     */
    CompletableFuture<UpdateBatchResponse> updateBatch(UpdateBatchRequest request);

    /**
     * <b>description</b> :
     * <ul>
     * <li><strong>Before you call this operation, make sure that you fully understand the billing methods and <a href="https://help.aliyun.com/document_detail/477042.html">pricing</a> of Intelligent Media Management</strong>.</li>
     * <li>When you update a dataset, make sure that the dataset is created. For more information about how to create a dataset, see the request parameter description.</li>
     * <li>When you update a dataset, you only need to specify the fields that you want to update. Unspecified fields remain unchanged.</li>
     * <li>The dataset update does not take effect immediately. It takes up to 5 minutes for the update to take effect.</li>
     * </ul>
     * 
     * @param request the request parameters of UpdateDataset  UpdateDatasetRequest
     * @return UpdateDatasetResponse
     */
    CompletableFuture<UpdateDatasetResponse> updateDataset(UpdateDatasetRequest request);

    /**
     * <b>description</b> :
     * <p>  Before you call this operation, make sure that you are familiar with the <a href="https://help.aliyun.com/document_detail/477042.html">billing</a> of Intelligent Media Management (IMM).****</p>
     * <ul>
     * <li>Before you call this operation, make sure that you have called the <a href="https://help.aliyun.com/document_detail/478180.html">CreateFigureClusteringTask</a> operation to cluster all faces in the dataset.</li>
     * <li>The operation updates only the cover image, cluster name, and tags.</li>
     * <li>After the operation is successful, you can call the <a href="https://help.aliyun.com/document_detail/478182.html">GetFigureCluster</a> or <a href="https://help.aliyun.com/document_detail/2248450.html">BatchGetFigureCluster</a> operation to query the updated cluster.</li>
     * </ul>
     * 
     * @param request the request parameters of UpdateFigureCluster  UpdateFigureClusterRequest
     * @return UpdateFigureClusterResponse
     */
    CompletableFuture<UpdateFigureClusterResponse> updateFigureCluster(UpdateFigureClusterRequest request);

    /**
     * <b>description</b> :
     * <p>  Before you call this operation, make sure that you are familiar with the <a href="https://help.aliyun.com/document_detail/477042.html">billing</a> of Intelligent Media Management (IMM).****</p>
     * <ul>
     * <li>You cannot call this operation to update all metadata. You can update only metadata specified by CustomLabels, CustomId, and Figures. For more information, see the &quot;Request parameters&quot; section of this topic.</li>
     * </ul>
     * 
     * @param request the request parameters of UpdateFileMeta  UpdateFileMetaRequest
     * @return UpdateFileMetaResponse
     */
    CompletableFuture<UpdateFileMetaResponse> updateFileMeta(UpdateFileMetaRequest request);

    /**
     * <b>description</b> :
     * <p>  Before you call this operation, make sure that you are familiar with the <a href="https://help.aliyun.com/document_detail/477042.html">billing</a> of Intelligent Media Management (IMM).****</p>
     * <ul>
     * <li>Before you call this operation, make sure that you have called the <a href="https://help.aliyun.com/document_detail/478188.html">CreateLocationDateClusteringTask</a> operation to create spatiotemporal clusters in the project.</li>
     * </ul>
     * 
     * @param request the request parameters of UpdateLocationDateCluster  UpdateLocationDateClusterRequest
     * @return UpdateLocationDateClusterResponse
     */
    CompletableFuture<UpdateLocationDateClusterResponse> updateLocationDateCluster(UpdateLocationDateClusterRequest request);

    /**
     * <b>description</b> :
     * <ul>
     * <li>When updating project information, ensure that the project has been successfully created. For more information about creating a project, refer to the request parameter descriptions.</li>
     * <li>When updating project information, you only need to specify the fields that you want to update. Unspecified fields remain unchanged.</li>
     * <li>Project updates do not take effect immediately. It may take up to 5 minutes for the updates to take effect.</li>
     * </ul>
     * 
     * @param request the request parameters of UpdateProject  UpdateProjectRequest
     * @return UpdateProjectResponse
     */
    CompletableFuture<UpdateProjectResponse> updateProject(UpdateProjectRequest request);

    /**
     * @param request the request parameters of UpdateStory  UpdateStoryRequest
     * @return UpdateStoryResponse
     */
    CompletableFuture<UpdateStoryResponse> updateStory(UpdateStoryRequest request);

    /**
     * <b>description</b> :
     * <ul>
     * <li>Only trigger tasks in the Ready or Failed state can be updated. The update does not change the task status.</li>
     * <li>After the update is complete, previously unfinished trigger tasks are no longer executed. You can call the <a href="https://help.aliyun.com/document_detail/479916.html">ResumeTrigger</a> operation to resume the execution of the trigger task.</li>
     * </ul>
     * 
     * @param request the request parameters of UpdateTrigger  UpdateTriggerRequest
     * @return UpdateTriggerResponse
     */
    CompletableFuture<UpdateTriggerResponse> updateTrigger(UpdateTriggerRequest request);

}
