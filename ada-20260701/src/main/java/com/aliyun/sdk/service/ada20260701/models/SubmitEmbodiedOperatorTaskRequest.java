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
 * {@link SubmitEmbodiedOperatorTaskRequest} extends {@link RequestModel}
 *
 * <p>SubmitEmbodiedOperatorTaskRequest</p>
 */
public class SubmitEmbodiedOperatorTaskRequest extends Request {
    @com.aliyun.core.annotation.Host
    @com.aliyun.core.annotation.NameInMap("RegionId")
    private String regionId;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("ClientToken")
    @com.aliyun.core.annotation.Validation(required = true, maxLength = 128, minLength = 1)
    private String clientToken;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("Input")
    @com.aliyun.core.annotation.Validation(required = true)
    private Input input;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("Name")
    @com.aliyun.core.annotation.Validation(maxLength = 128)
    private String name;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("OperatorId")
    @com.aliyun.core.annotation.Validation(required = true, maxLength = 128)
    private String operatorId;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("OperatorVersion")
    @com.aliyun.core.annotation.Validation(maxLength = 64)
    private String operatorVersion;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("OutputUri")
    @com.aliyun.core.annotation.Validation(maxLength = 2048)
    private String outputUri;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("Parameters")
    private Parameters parameters;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("TargetSourceId")
    @com.aliyun.core.annotation.Validation(maxLength = 128)
    private String targetSourceId;

    private SubmitEmbodiedOperatorTaskRequest(Builder builder) {
        super(builder);
        this.regionId = builder.regionId;
        this.clientToken = builder.clientToken;
        this.input = builder.input;
        this.name = builder.name;
        this.operatorId = builder.operatorId;
        this.operatorVersion = builder.operatorVersion;
        this.outputUri = builder.outputUri;
        this.parameters = builder.parameters;
        this.targetSourceId = builder.targetSourceId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static SubmitEmbodiedOperatorTaskRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return regionId
     */
    public String getRegionId() {
        return this.regionId;
    }

    /**
     * @return clientToken
     */
    public String getClientToken() {
        return this.clientToken;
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
     * @return operatorVersion
     */
    public String getOperatorVersion() {
        return this.operatorVersion;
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
     * @return targetSourceId
     */
    public String getTargetSourceId() {
        return this.targetSourceId;
    }

    public static final class Builder extends Request.Builder<SubmitEmbodiedOperatorTaskRequest, Builder> {
        private String regionId; 
        private String clientToken; 
        private Input input; 
        private String name; 
        private String operatorId; 
        private String operatorVersion; 
        private String outputUri; 
        private Parameters parameters; 
        private String targetSourceId; 

        private Builder() {
            super();
        } 

        private Builder(SubmitEmbodiedOperatorTaskRequest request) {
            super(request);
            this.regionId = request.regionId;
            this.clientToken = request.clientToken;
            this.input = request.input;
            this.name = request.name;
            this.operatorId = request.operatorId;
            this.operatorVersion = request.operatorVersion;
            this.outputUri = request.outputUri;
            this.parameters = request.parameters;
            this.targetSourceId = request.targetSourceId;
        } 

        /**
         * <p>用于可信POP host路由和RAM ARN，不进入业务body/query，不作为客户账号归属来源。</p>
         * <p>This parameter is required.</p>
         */
        public Builder regionId(String regionId) {
            this.putHostParameter("RegionId", regionId);
            this.regionId = regionId;
            return this;
        }

        /**
         * <p>The creator-scoped idempotency token. It must be 1 to 128 characters in length and can contain letters, digits, periods, underscores, colons, and hyphens. Identical requests return the original task, while different requests return 409 EmbodiedOperator.IdempotencyConflict.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>client-token-20261218-001</p>
         */
        public Builder clientToken(String clientToken) {
            this.putBodyParameter("ClientToken", clientToken);
            this.clientToken = clientToken;
            return this;
        }

        /**
         * <p>The task input object. Pass the corresponding fields based on <code>Input.Type</code>: <code>OSS_VIDEO</code> (an <code>oss://</code> MP4 path with <code>SourceId</code> or a native OSS HTTPS MP4 signed URL without <code>SourceId</code>), <code>OSS_PATH</code> (a single collection directory with <code>SourceId</code>), or <code>DATASET_VERSION</code> (a published dataset, where <code>VersionId</code> can be omitted). For specific fields, refer to the supplementary request parameter descriptions.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;Type&quot;:&quot;OSS_VIDEO&quot;,&quot;SourceId&quot;:&quot;esrc_0123456789abcdef&quot;,&quot;VideoUri&quot;:&quot;oss://example-bucket/videos/demo.mp4&quot;}</p>
         */
        public Builder input(Input input) {
            String inputShrink = shrink(input, "Input", "json");
            this.putBodyParameter("Input", inputShrink);
            this.input = input;
            return this;
        }

        /**
         * <p>Optional. The name must be 1 to 128 characters in length, cannot be empty after leading and trailing spaces are removed, and cannot contain control characters.</p>
         * 
         * <strong>example:</strong>
         * <p>qc-demo-task</p>
         */
        public Builder name(String name) {
            this.putBodyParameter("Name", name);
            this.name = name;
            return this;
        }

        /**
         * <p>The unique identifier of the operator. It must be 1 to 128 characters in length and can contain letters, digits, underscores, and hyphens. Currently, only <code>embodied_precheck_mc</code> is available.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>embodied_precheck_mc</p>
         */
        public Builder operatorId(String operatorId) {
            this.putBodyParameter("OperatorId", operatorId);
            this.operatorId = operatorId;
            return this;
        }

        /**
         * <p>Optional. The explicit semantic version (for example, <code>v1.0.0</code> for <code>embodied_precheck_mc</code>). If omitted, the current default version is automatically fixed during the acceptance phase. For idempotent retries, this parameter must be omitted or match the initially fixed version.</p>
         * 
         * <strong>example:</strong>
         * <p>v1.0.0</p>
         */
        public Builder operatorVersion(String operatorVersion) {
            this.putBodyParameter("OperatorVersion", operatorVersion);
            this.operatorVersion = operatorVersion;
            return this;
        }

        /**
         * <p>The optional OSS result output directory. It must be within the scope of a customer-authorized writable data source. For a single-video quality check task (<code>OSS_VIDEO</code>), if explicitly specified, the report is written to this directory with the file name <code>&lt;TaskId&gt;.json</code>. If not specified or for batch input, refer to the actual result directory returned by <code>GetEmbodiedOperatorTask</code>.</p>
         * 
         * <strong>example:</strong>
         * <p>oss://example-bucket/operator-outputs/</p>
         */
        public Builder outputUri(String outputUri) {
            this.putBodyParameter("OutputUri", outputUri);
            this.outputUri = outputUri;
            return this;
        }

        /**
         * <p>Optional. The unified task parameter object, which includes the timeout period <code>TimeoutSeconds</code> and the extended operator dictionary <code>Options</code>. If omitted, default values are used. For specific fields, refer to the supplementary request parameter descriptions.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;TimeoutSeconds&quot;:3600,&quot;Options&quot;:{&quot;DecisionThresholds&quot;:{&quot;R01&quot;:{&quot;Warning&quot;:0.05,&quot;Fail&quot;:0.1}}}}</p>
         */
        public Builder parameters(Parameters parameters) {
            String parametersShrink = shrink(parameters, "Parameters", "json");
            this.putBodyParameter("Parameters", parametersShrink);
            this.parameters = parameters;
            return this;
        }

        /**
         * <p>The optional target write data source ID. It is used to write task results to a specified customer-owned OSS data source for read-only public datasets or native OSS HTTPS <code>VideoUri</code> without <code>SourceId</code>. If this parameter is not passed, the customer <code>OutputUri</code> cannot be specified; otherwise, <code>403 Forbidden</code> is returned. After this parameter is specified, the platform temporarily stores the input video in the target customer OSS.</p>
         * 
         * <strong>example:</strong>
         * <p>esrc_0123456789abcdef</p>
         */
        public Builder targetSourceId(String targetSourceId) {
            this.putBodyParameter("TargetSourceId", targetSourceId);
            this.targetSourceId = targetSourceId;
            return this;
        }

        @Override
        public SubmitEmbodiedOperatorTaskRequest build() {
            return new SubmitEmbodiedOperatorTaskRequest(this);
        } 

    } 

    /**
     * 
     * {@link SubmitEmbodiedOperatorTaskRequest} extends {@link TeaModel}
     *
     * <p>SubmitEmbodiedOperatorTaskRequest</p>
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
             * <p>Required for <code>DATASET_VERSION</code>. The ID of the published embodied dataset.</p>
             * 
             * <strong>example:</strong>
             * <p>eds_0123456789abcdef</p>
             */
            public Builder datasetId(String datasetId) {
                this.datasetId = datasetId;
                return this;
            }

            /**
             * <p>Required for <code>OSS_PATH</code>. The non-overlapping OSS directory URIs within the same authorized data source. <code>embodied_precheck_mc</code> accepts only a single complete collection directory and automatically identifies its format.</p>
             * 
             * <strong>example:</strong>
             * <p>[&quot;oss://example-bucket/datasets/capture-001/&quot;]</p>
             */
            public Builder datasetUris(java.util.List<String> datasetUris) {
                this.datasetUris = datasetUris;
                return this;
            }

            /**
             * <p>Required for <code>OSS_PATH</code> and <code>OSS_VIDEO</code> that uses the <code>oss://</code> protocol. Do not pass this parameter for <code>OSS_VIDEO</code> that uses native OSS HTTPS signed URLs or for <code>DATASET_VERSION</code>.</p>
             * 
             * <strong>example:</strong>
             * <p>esrc_0123456789abcdef</p>
             */
            public Builder sourceId(String sourceId) {
                this.sourceId = sourceId;
                return this;
            }

            /**
             * <p>The input type supported by the operator version. Valid values: <code>OSS_VIDEO</code>, <code>OSS_PATH</code>, and <code>DATASET_VERSION</code>.</p>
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
             * <p>Optional for <code>DATASET_VERSION</code>. The explicit immutable version ID. If omitted or an empty string is passed, the acceptance phase automatically resolves and freezes the latest published version. <code>GetEmbodiedOperatorTask</code> echoes the actually frozen version ID.</p>
             * 
             * <strong>example:</strong>
             * <p>edv_0123456789abcdef</p>
             */
            public Builder versionId(String versionId) {
                this.versionId = versionId;
                return this;
            }

            /**
             * <p>Required for <code>OSS_VIDEO</code>. Supports an authorized <code>oss://</code> MP4 path with <code>SourceId</code> (up to 2,048 characters) or a native OSS HTTPS MP4 signed download URL without <code>SourceId</code> (up to 1 GiB per file, up to 16,384 characters. Can be used with <code>TargetSourceId</code> to write results to the customer&quot;s own OSS).</p>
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
     * {@link SubmitEmbodiedOperatorTaskRequest} extends {@link TeaModel}
     *
     * <p>SubmitEmbodiedOperatorTaskRequest</p>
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
             * <p>The dictionary of extended operator parameters, which retains inner key names and original JSON types. Optional for <code>embodied_precheck_mc</code>. Supports adjusting the decision thresholds for <code>R01</code> to <code>R12</code> through <code>DecisionThresholds</code>. For specific fields, refer to the supplementary request parameter descriptions.</p>
             * 
             * <strong>example:</strong>
             * <p>{&quot;DecisionThresholds&quot;:{&quot;R01&quot;:{&quot;Warning&quot;:0.05,&quot;Fail&quot;:0.1}}}</p>
             */
            public Builder options(java.util.Map<String, ?> options) {
                this.options = options;
                return this;
            }

            /**
             * <p>The maximum allowed runtime in seconds for a single task, calculated from the acceptance time (<code>CreatedAt</code>). This includes queuing, input preparation, and remote computing. Valid values: 60 to 259200 (72 hours). The actual maximum limit is subject to the region configuration. If omitted, the default value of the current region is used (259200 seconds for <code>embodied_precheck_mc</code>). Upon timeout, the platform automatically triggers a cancellation and sets <code>ErrorCode</code> to <code>TaskTimeout</code>. A short delay may occur during cancellation convergence.</p>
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
}
