// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.ada20260701.models;

import com.aliyun.sdk.gateway.pop.*;
import darabonba.core.*;
import darabonba.core.async.*;
import darabonba.core.sync.*;
import darabonba.core.client.*;
import darabonba.core.RequestModel;
import darabonba.core.TeaModel;
import com.aliyun.sdk.gateway.pop.models.*;

/**
 * 
 * {@link GetEmbodiedOperatorTaskResponseBody} extends {@link TeaModel}
 *
 * <p>GetEmbodiedOperatorTaskResponseBody</p>
 */
public class GetEmbodiedOperatorTaskResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("CancelRequested")
    @com.aliyun.core.annotation.Validation(required = true)
    private Boolean cancelRequested;

    @com.aliyun.core.annotation.NameInMap("CreatedAt")
    @com.aliyun.core.annotation.Validation(required = true)
    private Long createdAt;

    @com.aliyun.core.annotation.NameInMap("ErrorCode")
    private String errorCode;

    @com.aliyun.core.annotation.NameInMap("ErrorMessage")
    private String errorMessage;

    @com.aliyun.core.annotation.NameInMap("Input")
    @com.aliyun.core.annotation.Validation(required = true)
    private Input input;

    @com.aliyun.core.annotation.NameInMap("Name")
    private String name;

    @com.aliyun.core.annotation.NameInMap("OperatorId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String operatorId;

    @com.aliyun.core.annotation.NameInMap("OutputUri")
    private String outputUri;

    @com.aliyun.core.annotation.NameInMap("Parameters")
    @com.aliyun.core.annotation.Validation(required = true)
    private Parameters parameters;

    @com.aliyun.core.annotation.NameInMap("Progress")
    private Progress progress;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("ResolvedVersion")
    @com.aliyun.core.annotation.Validation(required = true)
    private String resolvedVersion;

    @com.aliyun.core.annotation.NameInMap("ResultErrorCode")
    private String resultErrorCode;

    @com.aliyun.core.annotation.NameInMap("ResultStatus")
    @com.aliyun.core.annotation.Validation(required = true)
    private String resultStatus;

    @com.aliyun.core.annotation.NameInMap("State")
    @com.aliyun.core.annotation.Validation(required = true)
    private String state;

    @com.aliyun.core.annotation.NameInMap("Success")
    @com.aliyun.core.annotation.Validation(required = true)
    private Boolean success;

    @com.aliyun.core.annotation.NameInMap("TaskId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String taskId;

    @com.aliyun.core.annotation.NameInMap("UpdatedAt")
    @com.aliyun.core.annotation.Validation(required = true)
    private Long updatedAt;

    private GetEmbodiedOperatorTaskResponseBody(Builder builder) {
        this.cancelRequested = builder.cancelRequested;
        this.createdAt = builder.createdAt;
        this.errorCode = builder.errorCode;
        this.errorMessage = builder.errorMessage;
        this.input = builder.input;
        this.name = builder.name;
        this.operatorId = builder.operatorId;
        this.outputUri = builder.outputUri;
        this.parameters = builder.parameters;
        this.progress = builder.progress;
        this.requestId = builder.requestId;
        this.resolvedVersion = builder.resolvedVersion;
        this.resultErrorCode = builder.resultErrorCode;
        this.resultStatus = builder.resultStatus;
        this.state = builder.state;
        this.success = builder.success;
        this.taskId = builder.taskId;
        this.updatedAt = builder.updatedAt;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetEmbodiedOperatorTaskResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return cancelRequested
     */
    public Boolean getCancelRequested() {
        return this.cancelRequested;
    }

    /**
     * @return createdAt
     */
    public Long getCreatedAt() {
        return this.createdAt;
    }

    /**
     * @return errorCode
     */
    public String getErrorCode() {
        return this.errorCode;
    }

    /**
     * @return errorMessage
     */
    public String getErrorMessage() {
        return this.errorMessage;
    }

    /**
     * @return input
     */
    public Input getInput() {
        return this.input;
    }

    /**
     * @return name
     */
    public String getName() {
        return this.name;
    }

    /**
     * @return operatorId
     */
    public String getOperatorId() {
        return this.operatorId;
    }

    /**
     * @return outputUri
     */
    public String getOutputUri() {
        return this.outputUri;
    }

    /**
     * @return parameters
     */
    public Parameters getParameters() {
        return this.parameters;
    }

    /**
     * @return progress
     */
    public Progress getProgress() {
        return this.progress;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    /**
     * @return resolvedVersion
     */
    public String getResolvedVersion() {
        return this.resolvedVersion;
    }

    /**
     * @return resultErrorCode
     */
    public String getResultErrorCode() {
        return this.resultErrorCode;
    }

    /**
     * @return resultStatus
     */
    public String getResultStatus() {
        return this.resultStatus;
    }

    /**
     * @return state
     */
    public String getState() {
        return this.state;
    }

    /**
     * @return success
     */
    public Boolean getSuccess() {
        return this.success;
    }

    /**
     * @return taskId
     */
    public String getTaskId() {
        return this.taskId;
    }

    /**
     * @return updatedAt
     */
    public Long getUpdatedAt() {
        return this.updatedAt;
    }

    public static final class Builder {
        private Boolean cancelRequested; 
        private Long createdAt; 
        private String errorCode; 
        private String errorMessage; 
        private Input input; 
        private String name; 
        private String operatorId; 
        private String outputUri; 
        private Parameters parameters; 
        private Progress progress; 
        private String requestId; 
        private String resolvedVersion; 
        private String resultErrorCode; 
        private String resultStatus; 
        private String state; 
        private Boolean success; 
        private String taskId; 
        private Long updatedAt; 

        private Builder() {
        } 

        private Builder(GetEmbodiedOperatorTaskResponseBody model) {
            this.cancelRequested = model.cancelRequested;
            this.createdAt = model.createdAt;
            this.errorCode = model.errorCode;
            this.errorMessage = model.errorMessage;
            this.input = model.input;
            this.name = model.name;
            this.operatorId = model.operatorId;
            this.outputUri = model.outputUri;
            this.parameters = model.parameters;
            this.progress = model.progress;
            this.requestId = model.requestId;
            this.resolvedVersion = model.resolvedVersion;
            this.resultErrorCode = model.resultErrorCode;
            this.resultStatus = model.resultStatus;
            this.state = model.state;
            this.success = model.success;
            this.taskId = model.taskId;
            this.updatedAt = model.updatedAt;
        } 

        /**
         * <p>Indicates whether a cancellation request has been accepted. A value of <code>true</code> does not mean that remote execution has stopped.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        public Builder cancelRequested(Boolean cancelRequested) {
            this.cancelRequested = cancelRequested;
            return this;
        }

        /**
         * <p>The time when the task was accepted. The value is a UNIX timestamp in milliseconds.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>1797590000000</p>
         */
        public Builder createdAt(Long createdAt) {
            this.createdAt = createdAt;
            return this;
        }

        /**
         * <p>The public error code for the task failure cause. <code>null</code> is returned if no task error occurs.</p>
         * 
         * <strong>example:</strong>
         * <p>TaskTimeout</p>
         */
        public Builder errorCode(String errorCode) {
            this.errorCode = errorCode;
            return this;
        }

        /**
         * <p>The task error description and recovery suggestions. <code>null</code> is returned if no known description is available, which does not indicate a data quality conclusion.</p>
         * 
         * <strong>example:</strong>
         * <p>The task reached the 3,600-second time limit from acceptance (including input preparation and computing). Remote execution has been confirmed to stop</p>
         */
        public Builder errorMessage(String errorMessage) {
            this.errorMessage = errorMessage;
            return this;
        }

        /**
         * <p>The normalized frozen input object. For specific fields, refer to the additional response parameter descriptions.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;Type&quot;:&quot;OSS_VIDEO&quot;,&quot;SourceId&quot;:&quot;esrc_0123456789abcdef&quot;,&quot;VideoUri&quot;:&quot;oss://example-bucket/videos/demo.mp4&quot;}</p>
         */
        public Builder input(Input input) {
            this.input = input;
            return this;
        }

        /**
         * <p>The display name of the task. If Name is not specified during creation, TaskId is returned.</p>
         * 
         * <strong>example:</strong>
         * <p>qc-demo-task</p>
         */
        public Builder name(String name) {
            this.name = name;
            return this;
        }

        /**
         * <p>The unique identifier of the operator used by the task.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>embodied_precheck_mc</p>
         */
        public Builder operatorId(String operatorId) {
            this.operatorId = operatorId;
            return this;
        }

        /**
         * <p>Optional. For single-video quality inspection tasks, if <code>OutputUri</code> is explicitly specified, the directory where the report is located is returned (the report file name is <code>&lt;TaskId&gt;.json</code>). If no directory is specified or batch input is used, the actual result directory is returned. This field is omitted for tasks that use platform-managed storage.</p>
         * 
         * <strong>example:</strong>
         * <p>oss://example-bucket/operator-outputs/</p>
         */
        public Builder outputUri(String outputUri) {
            this.outputUri = outputUri;
            return this;
        }

        /**
         * <p>The normalized business parameters of the task. For specific fields, refer to the additional response parameter descriptions.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;TimeoutSeconds&quot;:3600,&quot;Options&quot;:{&quot;DecisionThresholds&quot;:{&quot;R01&quot;:{&quot;Warning&quot;:0.05,&quot;Fail&quot;:0.1}}}}</p>
         */
        public Builder parameters(Parameters parameters) {
            this.parameters = parameters;
            return this;
        }

        /**
         * <p>Optional. The verified task progress after post-collection quality inspection. This field is omitted if the list is not frozen, the task is not <code>embodied_precheck_mc</code>, or the progress is unavailable. For specific fields, refer to the additional response parameter descriptions.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;Total&quot;:1,&quot;Remaining&quot;:0,&quot;Running&quot;:0,&quot;Succeeded&quot;:1,&quot;Failed&quot;:0}</p>
         */
        public Builder progress(Progress progress) {
            this.progress = progress;
            return this;
        }

        /**
         * <p>The request ID, which is used for Tracing Analysis and troubleshooting.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>0A1B2C3D-4E5F-6789-ABCD-EF0123456789</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>The operator version fixed at the time of acceptance.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>v1.0.0</p>
         */
        public Builder resolvedVersion(String resolvedVersion) {
            this.resolvedVersion = resolvedVersion;
            return this;
        }

        /**
         * <p>The independent error code for the artifact archiving or export failure cause. <code>null</code> is returned if no archiving error occurs.</p>
         * 
         * <strong>example:</strong>
         * <p>ResultExportFailed</p>
         */
        public Builder resultErrorCode(String resultErrorCode) {
            this.resultErrorCode = resultErrorCode;
            return this;
        }

        /**
         * <p>The readiness status of the artifact, which is independent of the execution status. Valid values: <code>pending</code> (waiting for results), <code>available</code> (readable), <code>unavailable</code> (no available artifacts), and <code>failed</code> (archiving failed).</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>available</p>
         */
        public Builder resultStatus(String resultStatus) {
            this.resultStatus = resultStatus;
            return this;
        }

        /**
         * <p>The execution status of the task. Valid values: <code>accepted</code>, <code>submitting</code>, <code>queued</code>, <code>running</code>, <code>cancelling</code>, <code>succeeded</code>, <code>failed</code>, <code>cancelled</code>, and <code>unknown</code>.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>succeeded</p>
         */
        public Builder state(String state) {
            this.state = state;
            return this;
        }

        /**
         * <p>Indicates whether the operation is successful. <code>true</code> is returned for a successful response, and an error response is returned upon failure.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        public Builder success(Boolean success) {
            this.success = success;
            return this;
        }

        /**
         * <p>The unique identifier of the task. The format is <code>opt_</code> followed by 32 lowercase hexadecimal characters.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>opt_0123456789abcdef0123456789abcdef</p>
         */
        public Builder taskId(String taskId) {
            this.taskId = taskId;
            return this;
        }

        /**
         * <p>The time when the task status was last updated. The value is a UNIX timestamp in milliseconds.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>1797590120000</p>
         */
        public Builder updatedAt(Long updatedAt) {
            this.updatedAt = updatedAt;
            return this;
        }

        public GetEmbodiedOperatorTaskResponseBody build() {
            return new GetEmbodiedOperatorTaskResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link GetEmbodiedOperatorTaskResponseBody} extends {@link TeaModel}
     *
     * <p>GetEmbodiedOperatorTaskResponseBody</p>
     */
    public static class Input extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("DatasetId")
        private String datasetId;

        @com.aliyun.core.annotation.NameInMap("DatasetUris")
        private java.util.List<String> datasetUris;

        @com.aliyun.core.annotation.NameInMap("SourceId")
        private String sourceId;

        @com.aliyun.core.annotation.NameInMap("Type")
        @com.aliyun.core.annotation.Validation(required = true)
        private String type;

        @com.aliyun.core.annotation.NameInMap("VersionId")
        private String versionId;

        @com.aliyun.core.annotation.NameInMap("VideoUri")
        private String videoUri;

        private Input(Builder builder) {
            this.datasetId = builder.datasetId;
            this.datasetUris = builder.datasetUris;
            this.sourceId = builder.sourceId;
            this.type = builder.type;
            this.versionId = builder.versionId;
            this.videoUri = builder.videoUri;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Input create() {
            return builder().build();
        }

        /**
         * @return datasetId
         */
        public String getDatasetId() {
            return this.datasetId;
        }

        /**
         * @return datasetUris
         */
        public java.util.List<String> getDatasetUris() {
            return this.datasetUris;
        }

        /**
         * @return sourceId
         */
        public String getSourceId() {
            return this.sourceId;
        }

        /**
         * @return type
         */
        public String getType() {
            return this.type;
        }

        /**
         * @return versionId
         */
        public String getVersionId() {
            return this.versionId;
        }

        /**
         * @return videoUri
         */
        public String getVideoUri() {
            return this.videoUri;
        }

        public static final class Builder {
            private String datasetId; 
            private java.util.List<String> datasetUris; 
            private String sourceId; 
            private String type; 
            private String versionId; 
            private String videoUri; 

            private Builder() {
            } 

            private Builder(Input model) {
                this.datasetId = model.datasetId;
                this.datasetUris = model.datasetUris;
                this.sourceId = model.sourceId;
                this.type = model.type;
                this.versionId = model.versionId;
                this.videoUri = model.videoUri;
            } 

            /**
             * <p>Required for <code>DATASET_VERSION</code>. Specify the ID of the published embodied dataset.</p>
             * 
             * <strong>example:</strong>
             * <p>eds_0123456789abcdef</p>
             */
            public Builder datasetId(String datasetId) {
                this.datasetId = datasetId;
                return this;
            }

            /**
             * <p>Required for <code>OSS_PATH</code>. Specify non-overlapping OSS directory URIs within the same authorized data source. <code>embodied_precheck_mc</code> accepts only a single complete collection directory and automatically identifies its format.</p>
             * 
             * <strong>example:</strong>
             * <p>[&quot;oss://example-bucket/datasets/capture-001/&quot;]</p>
             */
            public Builder datasetUris(java.util.List<String> datasetUris) {
                this.datasetUris = datasetUris;
                return this;
            }

            /**
             * <p>Required for <code>OSS_PATH</code> and for <code>OSS_VIDEO</code> that uses the <code>oss://</code> protocol. Do not pass this parameter for <code>OSS_VIDEO</code> that uses native OSS HTTPS signed links or for <code>DATASET_VERSION</code>.</p>
             * 
             * <strong>example:</strong>
             * <p>esrc_0123456789abcdef</p>
             */
            public Builder sourceId(String sourceId) {
                this.sourceId = sourceId;
                return this;
            }

            /**
             * <p>The input type, which corresponds to the input types supported by the operator version. Valid values: <code>OSS_VIDEO</code>, <code>OSS_PATH</code>, and <code>DATASET_VERSION</code>.</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>OSS_VIDEO</p>
             */
            public Builder type(String type) {
                this.type = type;
                return this;
            }

            /**
             * <p>Optional for <code>DATASET_VERSION</code>. Specify an explicit immutable version ID. If this parameter is omitted or an empty string is passed, the acceptance phase automatically resolves and freezes the latest published version. GetEmbodiedOperatorTask echoes the actual frozen version ID.</p>
             * 
             * <strong>example:</strong>
             * <p>edv_0123456789abcdef</p>
             */
            public Builder versionId(String versionId) {
                this.versionId = versionId;
                return this;
            }

            /**
             * <p>Required for <code>OSS_VIDEO</code>. Supports an authorized <code>oss://</code> MP4 path with SourceId (up to 2,048 characters) or a native OSS HTTPS MP4 signed download link without SourceId (up to 1 GiB per file and up to 16,384 characters). You can use TargetSourceId to write the results to the customer&quot;s own OSS.</p>
             * 
             * <strong>example:</strong>
             * <p>oss://example-bucket/videos/demo.mp4</p>
             */
            public Builder videoUri(String videoUri) {
                this.videoUri = videoUri;
                return this;
            }

            public Input build() {
                return new Input(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetEmbodiedOperatorTaskResponseBody} extends {@link TeaModel}
     *
     * <p>GetEmbodiedOperatorTaskResponseBody</p>
     */
    public static class Parameters extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Options")
        private java.util.Map<String, ?> options;

        @com.aliyun.core.annotation.NameInMap("TimeoutSeconds")
        @com.aliyun.core.annotation.Validation(maximum = 259200, minimum = 60)
        private Integer timeoutSeconds;

        private Parameters(Builder builder) {
            this.options = builder.options;
            this.timeoutSeconds = builder.timeoutSeconds;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Parameters create() {
            return builder().build();
        }

        /**
         * @return options
         */
        public java.util.Map<String, ?> getOptions() {
            return this.options;
        }

        /**
         * @return timeoutSeconds
         */
        public Integer getTimeoutSeconds() {
            return this.timeoutSeconds;
        }

        public static final class Builder {
            private java.util.Map<String, ?> options; 
            private Integer timeoutSeconds; 

            private Builder() {
            } 

            private Builder(Parameters model) {
                this.options = model.options;
                this.timeoutSeconds = model.timeoutSeconds;
            } 

            /**
             * <p>The dictionary of operator extension parameters, which retains inner key names and original JSON types. Optional for <code>embodied_precheck_mc</code>. You can use <code>DecisionThresholds</code> to adjust the judgment thresholds for <code>R01</code> to <code>R12</code>. For specific fields, refer to the supplementary request parameter descriptions.</p>
             * 
             * <strong>example:</strong>
             * <p>{&quot;DecisionThresholds&quot;:{&quot;R01&quot;:{&quot;Warning&quot;:0.05,&quot;Fail&quot;:0.1}}}</p>
             */
            public Builder options(java.util.Map<String, ?> options) {
                this.options = options;
                return this;
            }

            /**
             * <p>The maximum allowed runtime duration in seconds for a single task, calculated from the acceptance time (<code>CreatedAt</code>). This includes queuing, input preparation, and remote computing. Valid values: 60 to 259200 (72 hours). The actual maximum upper limit is subject to the region configuration. If omitted, the default value of the current region is used. The default value for <code>embodied_precheck_mc</code> is 259200 seconds. After a timeout, the platform automatically triggers cancellation and sets <code>ErrorCode</code> to <code>TaskTimeout</code>. There may be a short delay in cancellation convergence.</p>
             * 
             * <strong>example:</strong>
             * <p>3600</p>
             */
            public Builder timeoutSeconds(Integer timeoutSeconds) {
                this.timeoutSeconds = timeoutSeconds;
                return this;
            }

            public Parameters build() {
                return new Parameters(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetEmbodiedOperatorTaskResponseBody} extends {@link TeaModel}
     *
     * <p>GetEmbodiedOperatorTaskResponseBody</p>
     */
    public static class Progress extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Failed")
        @com.aliyun.core.annotation.Validation(required = true)
        private Long failed;

        @com.aliyun.core.annotation.NameInMap("Remaining")
        @com.aliyun.core.annotation.Validation(required = true)
        private Long remaining;

        @com.aliyun.core.annotation.NameInMap("Running")
        @com.aliyun.core.annotation.Validation(required = true)
        private Long running;

        @com.aliyun.core.annotation.NameInMap("Succeeded")
        @com.aliyun.core.annotation.Validation(required = true)
        private Long succeeded;

        @com.aliyun.core.annotation.NameInMap("Total")
        @com.aliyun.core.annotation.Validation(required = true)
        private Long total;

        private Progress(Builder builder) {
            this.failed = builder.failed;
            this.remaining = builder.remaining;
            this.running = builder.running;
            this.succeeded = builder.succeeded;
            this.total = builder.total;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Progress create() {
            return builder().build();
        }

        /**
         * @return failed
         */
        public Long getFailed() {
            return this.failed;
        }

        /**
         * @return remaining
         */
        public Long getRemaining() {
            return this.remaining;
        }

        /**
         * @return running
         */
        public Long getRunning() {
            return this.running;
        }

        /**
         * @return succeeded
         */
        public Long getSucceeded() {
            return this.succeeded;
        }

        /**
         * @return total
         */
        public Long getTotal() {
            return this.total;
        }

        public static final class Builder {
            private Long failed; 
            private Long remaining; 
            private Long running; 
            private Long succeeded; 
            private Long total; 

            private Builder() {
            } 

            private Builder(Progress model) {
                this.failed = model.failed;
                this.remaining = model.remaining;
                this.running = model.running;
                this.succeeded = model.succeeded;
                this.total = model.total;
            } 

            /**
             * <p>The number of logical details that failed to be processed.</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>0</p>
             */
            public Builder failed(Long failed) {
                this.failed = failed;
                return this;
            }

            /**
             * <p>The number of logical details that have not started or remain incomplete after task termination.</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>0</p>
             */
            public Builder remaining(Long remaining) {
                this.remaining = remaining;
                return this;
            }

            /**
             * <p>The number of logical details currently being processed.</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>0</p>
             */
            public Builder running(Long running) {
                this.running = running;
                return this;
            }

            /**
             * <p>The number of logical details for which valid evaluation results have been generated, including details identified with quality issues.</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder succeeded(Long succeeded) {
                this.succeeded = succeeded;
                return this;
            }

            /**
             * <p>The total number of frozen logical details, which is equal to the sum of Remaining, Running, Succeeded, and Failed.</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder total(Long total) {
                this.total = total;
                return this;
            }

            public Progress build() {
                return new Progress(this);
            } 

        } 

    }
}
