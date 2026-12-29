// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.yike20260707.models;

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
 * {@link GetAIAppJobResponseBody} extends {@link TeaModel}
 *
 * <p>GetAIAppJobResponseBody</p>
 */
public class GetAIAppJobResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("AIAppJob")
    private AIAppJob AIAppJob;

    @com.aliyun.core.annotation.NameInMap("Artifacts")
    private java.util.List<Artifacts> artifacts;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    private GetAIAppJobResponseBody(Builder builder) {
        this.AIAppJob = builder.AIAppJob;
        this.artifacts = builder.artifacts;
        this.requestId = builder.requestId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetAIAppJobResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return AIAppJob
     */
    public AIAppJob getAIAppJob() {
        return this.AIAppJob;
    }

    /**
     * @return artifacts
     */
    public java.util.List<Artifacts> getArtifacts() {
        return this.artifacts;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    public static final class Builder {
        private AIAppJob AIAppJob; 
        private java.util.List<Artifacts> artifacts; 
        private String requestId; 

        private Builder() {
        } 

        private Builder(GetAIAppJobResponseBody model) {
            this.AIAppJob = model.AIAppJob;
            this.artifacts = model.artifacts;
            this.requestId = model.requestId;
        } 

        /**
         * <p>The task information.</p>
         */
        public Builder AIAppJob(AIAppJob AIAppJob) {
            this.AIAppJob = AIAppJob;
            return this;
        }

        /**
         * <p>The output artifacts.</p>
         * 
         * <strong>example:</strong>
         * <p>[
         *   {
         *     &quot;Status&quot;: &quot;completed&quot;,
         *     &quot;Type&quot;: &quot;image&quot;,
         *     &quot;Url&quot;: &quot;xxx&quot;,
         *     &quot;Name&quot;: &quot;blue.png&quot;
         *   },
         *   {
         *     &quot;Status&quot;: &quot;completed&quot;,
         *     &quot;Type&quot;: &quot;image&quot;,
         *     &quot;Url&quot;: &quot;xxx&quot;,
         *     &quot;Name&quot;: &quot;red.png&quot;
         *   }
         * ]</p>
         */
        public Builder artifacts(java.util.List<Artifacts> artifacts) {
            this.artifacts = artifacts;
            return this;
        }

        /**
         * <p>The request ID.</p>
         * 
         * <strong>example:</strong>
         * <p><strong><strong><strong>11-DB8D-4A9A-875B-275798</strong></strong></strong></p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        public GetAIAppJobResponseBody build() {
            return new GetAIAppJobResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link GetAIAppJobResponseBody} extends {@link TeaModel}
     *
     * <p>GetAIAppJobResponseBody</p>
     */
    public static class NodeRunsArtifacts extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("AssetId")
        private String assetId;

        @com.aliyun.core.annotation.NameInMap("Description")
        private String description;

        @com.aliyun.core.annotation.NameInMap("Name")
        private String name;

        @com.aliyun.core.annotation.NameInMap("Status")
        private String status;

        @com.aliyun.core.annotation.NameInMap("Type")
        private String type;

        @com.aliyun.core.annotation.NameInMap("Url")
        private String url;

        private NodeRunsArtifacts(Builder builder) {
            this.assetId = builder.assetId;
            this.description = builder.description;
            this.name = builder.name;
            this.status = builder.status;
            this.type = builder.type;
            this.url = builder.url;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static NodeRunsArtifacts create() {
            return builder().build();
        }

        /**
         * @return assetId
         */
        public String getAssetId() {
            return this.assetId;
        }

        /**
         * @return description
         */
        public String getDescription() {
            return this.description;
        }

        /**
         * @return name
         */
        public String getName() {
            return this.name;
        }

        /**
         * @return status
         */
        public String getStatus() {
            return this.status;
        }

        /**
         * @return type
         */
        public String getType() {
            return this.type;
        }

        /**
         * @return url
         */
        public String getUrl() {
            return this.url;
        }

        public static final class Builder {
            private String assetId; 
            private String description; 
            private String name; 
            private String status; 
            private String type; 
            private String url; 

            private Builder() {
            } 

            private Builder(NodeRunsArtifacts model) {
                this.assetId = model.assetId;
                this.description = model.description;
                this.name = model.name;
                this.status = model.status;
                this.type = model.type;
                this.url = model.url;
            } 

            /**
             * <p>The artifact ID.</p>
             * 
             * <strong>example:</strong>
             * <p>asset-example</p>
             */
            public Builder assetId(String assetId) {
                this.assetId = assetId;
                return this;
            }

            /**
             * <p>The text content of the artifact.</p>
             * 
             * <strong>example:</strong>
             * <p>Sample description</p>
             */
            public Builder description(String description) {
                this.description = description;
                return this;
            }

            /**
             * <p>The artifact name.</p>
             * 
             * <strong>example:</strong>
             * <p>llm-response</p>
             */
            public Builder name(String name) {
                this.name = name;
                return this;
            }

            /**
             * <p>The artifact status.</p>
             * 
             * <strong>example:</strong>
             * <p>completed</p>
             */
            public Builder status(String status) {
                this.status = status;
                return this;
            }

            /**
             * <p>The asset type.</p>
             * 
             * <strong>example:</strong>
             * <p>mainBody</p>
             */
            public Builder type(String type) {
                this.type = type;
                return this;
            }

            /**
             * <p>The artifact URL.</p>
             * 
             * <strong>example:</strong>
             * <p><a href="https://example.com/asset.png">https://example.com/asset.png</a></p>
             */
            public Builder url(String url) {
                this.url = url;
                return this;
            }

            public NodeRunsArtifacts build() {
                return new NodeRunsArtifacts(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetAIAppJobResponseBody} extends {@link TeaModel}
     *
     * <p>GetAIAppJobResponseBody</p>
     */
    public static class NodeRuns extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Artifacts")
        private java.util.List<NodeRunsArtifacts> artifacts;

        @com.aliyun.core.annotation.NameInMap("ChildOutputs")
        private Object childOutputs;

        @com.aliyun.core.annotation.NameInMap("ChildStatus")
        private String childStatus;

        @com.aliyun.core.annotation.NameInMap("ChildTaskId")
        private String childTaskId;

        @com.aliyun.core.annotation.NameInMap("ErrorMessage")
        private String errorMessage;

        @com.aliyun.core.annotation.NameInMap("NodeId")
        private String nodeId;

        @com.aliyun.core.annotation.NameInMap("NodeType")
        private String nodeType;

        @com.aliyun.core.annotation.NameInMap("NodeVersionId")
        private String nodeVersionId;

        @com.aliyun.core.annotation.NameInMap("Outputs")
        private Object outputs;

        @com.aliyun.core.annotation.NameInMap("Status")
        private String status;

        private NodeRuns(Builder builder) {
            this.artifacts = builder.artifacts;
            this.childOutputs = builder.childOutputs;
            this.childStatus = builder.childStatus;
            this.childTaskId = builder.childTaskId;
            this.errorMessage = builder.errorMessage;
            this.nodeId = builder.nodeId;
            this.nodeType = builder.nodeType;
            this.nodeVersionId = builder.nodeVersionId;
            this.outputs = builder.outputs;
            this.status = builder.status;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static NodeRuns create() {
            return builder().build();
        }

        /**
         * @return artifacts
         */
        public java.util.List<NodeRunsArtifacts> getArtifacts() {
            return this.artifacts;
        }

        /**
         * @return childOutputs
         */
        public Object getChildOutputs() {
            return this.childOutputs;
        }

        /**
         * @return childStatus
         */
        public String getChildStatus() {
            return this.childStatus;
        }

        /**
         * @return childTaskId
         */
        public String getChildTaskId() {
            return this.childTaskId;
        }

        /**
         * @return errorMessage
         */
        public String getErrorMessage() {
            return this.errorMessage;
        }

        /**
         * @return nodeId
         */
        public String getNodeId() {
            return this.nodeId;
        }

        /**
         * @return nodeType
         */
        public String getNodeType() {
            return this.nodeType;
        }

        /**
         * @return nodeVersionId
         */
        public String getNodeVersionId() {
            return this.nodeVersionId;
        }

        /**
         * @return outputs
         */
        public Object getOutputs() {
            return this.outputs;
        }

        /**
         * @return status
         */
        public String getStatus() {
            return this.status;
        }

        public static final class Builder {
            private java.util.List<NodeRunsArtifacts> artifacts; 
            private Object childOutputs; 
            private String childStatus; 
            private String childTaskId; 
            private String errorMessage; 
            private String nodeId; 
            private String nodeType; 
            private String nodeVersionId; 
            private Object outputs; 
            private String status; 

            private Builder() {
            } 

            private Builder(NodeRuns model) {
                this.artifacts = model.artifacts;
                this.childOutputs = model.childOutputs;
                this.childStatus = model.childStatus;
                this.childTaskId = model.childTaskId;
                this.errorMessage = model.errorMessage;
                this.nodeId = model.nodeId;
                this.nodeType = model.nodeType;
                this.nodeVersionId = model.nodeVersionId;
                this.outputs = model.outputs;
                this.status = model.status;
            } 

            /**
             * <p>The list of artifacts generated by the current node, including information such as the artifact name, type, and generation status.</p>
             */
            public Builder artifacts(java.util.List<NodeRunsArtifacts> artifacts) {
                this.artifacts = artifacts;
                return this;
            }

            /**
             * <p>The original output object returned by the child workflow called by the current node. This field may be empty if the child workflow is not executed or no output is obtained.</p>
             * 
             * <strong>example:</strong>
             * <p>{&quot;Status&quot;:&quot;Success&quot;,&quot;Total&quot;:391}</p>
             */
            public Builder childOutputs(Object childOutputs) {
                this.childOutputs = childOutputs;
                return this;
            }

            /**
             * <p>The child task status.</p>
             * 
             * <strong>example:</strong>
             * <p>succeeded</p>
             */
            public Builder childStatus(String childStatus) {
                this.childStatus = childStatus;
                return this;
            }

            /**
             * <p>The child task ID.</p>
             * 
             * <strong>example:</strong>
             * <p>child-task-example</p>
             */
            public Builder childTaskId(String childTaskId) {
                this.childTaskId = childTaskId;
                return this;
            }

            /**
             * <p>The node error message.</p>
             * 
             * <strong>example:</strong>
             * <p>example-error</p>
             */
            public Builder errorMessage(String errorMessage) {
                this.errorMessage = errorMessage;
                return this;
            }

            /**
             * <p>The business node ID.</p>
             * 
             * <strong>example:</strong>
             * <p>llm</p>
             */
            public Builder nodeId(String nodeId) {
                this.nodeId = nodeId;
                return this;
            }

            /**
             * <p>The run node type.</p>
             * 
             * <strong>example:</strong>
             * <p>code</p>
             */
            public Builder nodeType(String nodeType) {
                this.nodeType = nodeType;
                return this;
            }

            /**
             * <p>The node version ID.</p>
             * 
             * <strong>example:</strong>
             * <p>node-version-example</p>
             */
            public Builder nodeVersionId(String nodeVersionId) {
                this.nodeVersionId = nodeVersionId;
                return this;
            }

            /**
             * <p>The output data of the current node. The field names and types are determined by the output definition of the node.</p>
             * 
             * <strong>example:</strong>
             * <p>{&quot;Total&quot;:391}</p>
             */
            public Builder outputs(Object outputs) {
                this.outputs = outputs;
                return this;
            }

            /**
             * <p>The node status.</p>
             * 
             * <strong>example:</strong>
             * <p>succeeded</p>
             */
            public Builder status(String status) {
                this.status = status;
                return this;
            }

            public NodeRuns build() {
                return new NodeRuns(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetAIAppJobResponseBody} extends {@link TeaModel}
     *
     * <p>GetAIAppJobResponseBody</p>
     */
    public static class AIAppJob extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("CreateTime")
        private String createTime;

        @com.aliyun.core.annotation.NameInMap("ExecutionScope")
        private String executionScope;

        @com.aliyun.core.annotation.NameInMap("FinishTime")
        private String finishTime;

        @com.aliyun.core.annotation.NameInMap("JobId")
        private String jobId;

        @com.aliyun.core.annotation.NameInMap("NodeResults")
        private String nodeResults;

        @com.aliyun.core.annotation.NameInMap("NodeRuns")
        private java.util.List<NodeRuns> nodeRuns;

        @com.aliyun.core.annotation.NameInMap("Outputs")
        private String outputs;

        @com.aliyun.core.annotation.NameInMap("RunId")
        private String runId;

        @com.aliyun.core.annotation.NameInMap("Status")
        private String status;

        @com.aliyun.core.annotation.NameInMap("Usage")
        private String usage;

        @com.aliyun.core.annotation.NameInMap("UserData")
        private String userData;

        @com.aliyun.core.annotation.NameInMap("Version")
        private String version;

        private AIAppJob(Builder builder) {
            this.createTime = builder.createTime;
            this.executionScope = builder.executionScope;
            this.finishTime = builder.finishTime;
            this.jobId = builder.jobId;
            this.nodeResults = builder.nodeResults;
            this.nodeRuns = builder.nodeRuns;
            this.outputs = builder.outputs;
            this.runId = builder.runId;
            this.status = builder.status;
            this.usage = builder.usage;
            this.userData = builder.userData;
            this.version = builder.version;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static AIAppJob create() {
            return builder().build();
        }

        /**
         * @return createTime
         */
        public String getCreateTime() {
            return this.createTime;
        }

        /**
         * @return executionScope
         */
        public String getExecutionScope() {
            return this.executionScope;
        }

        /**
         * @return finishTime
         */
        public String getFinishTime() {
            return this.finishTime;
        }

        /**
         * @return jobId
         */
        public String getJobId() {
            return this.jobId;
        }

        /**
         * @return nodeResults
         */
        public String getNodeResults() {
            return this.nodeResults;
        }

        /**
         * @return nodeRuns
         */
        public java.util.List<NodeRuns> getNodeRuns() {
            return this.nodeRuns;
        }

        /**
         * @return outputs
         */
        public String getOutputs() {
            return this.outputs;
        }

        /**
         * @return runId
         */
        public String getRunId() {
            return this.runId;
        }

        /**
         * @return status
         */
        public String getStatus() {
            return this.status;
        }

        /**
         * @return usage
         */
        public String getUsage() {
            return this.usage;
        }

        /**
         * @return userData
         */
        public String getUserData() {
            return this.userData;
        }

        /**
         * @return version
         */
        public String getVersion() {
            return this.version;
        }

        public static final class Builder {
            private String createTime; 
            private String executionScope; 
            private String finishTime; 
            private String jobId; 
            private String nodeResults; 
            private java.util.List<NodeRuns> nodeRuns; 
            private String outputs; 
            private String runId; 
            private String status; 
            private String usage; 
            private String userData; 
            private String version; 

            private Builder() {
            } 

            private Builder(AIAppJob model) {
                this.createTime = model.createTime;
                this.executionScope = model.executionScope;
                this.finishTime = model.finishTime;
                this.jobId = model.jobId;
                this.nodeResults = model.nodeResults;
                this.nodeRuns = model.nodeRuns;
                this.outputs = model.outputs;
                this.runId = model.runId;
                this.status = model.status;
                this.usage = model.usage;
                this.userData = model.userData;
                this.version = model.version;
            } 

            /**
             * <p>The creation time of the task.</p>
             * 
             * <strong>example:</strong>
             * <p>2026-10-06T02:06:00Z</p>
             */
            public Builder createTime(String createTime) {
                this.createTime = createTime;
                return this;
            }

            /**
             * <p>The execution scope.</p>
             * 
             * <strong>example:</strong>
             * <p>NODE</p>
             */
            public Builder executionScope(String executionScope) {
                this.executionScope = executionScope;
                return this;
            }

            /**
             * <p>The end time of the task.</p>
             * 
             * <strong>example:</strong>
             * <p>2026-10-06T16:59:25Z</p>
             */
            public Builder finishTime(String finishTime) {
                this.finishTime = finishTime;
                return this;
            }

            /**
             * <p>The task ID.</p>
             * 
             * <strong>example:</strong>
             * <p>a2880a70cec1414cac476bce0bd39ad7</p>
             */
            public Builder jobId(String jobId) {
                this.jobId = jobId;
                return this;
            }

            /**
             * <p>The node results of the workflow task. The content is in JSON format and varies based on the workflow configuration.</p>
             * 
             * <strong>example:</strong>
             * <p>{&quot;Key&quot;:&quot;Value&quot;}</p>
             */
            public Builder nodeResults(String nodeResults) {
                this.nodeResults = nodeResults;
                return this;
            }

            /**
             * <p>The list of node run records. You can associate the records with nodes in the workflow by NodeId to view the execution status, outputs, and generated artifacts.</p>
             */
            public Builder nodeRuns(java.util.List<NodeRuns> nodeRuns) {
                this.nodeRuns = nodeRuns;
                return this;
            }

            /**
             * <p>The task outputs.</p>
             * 
             * <strong>example:</strong>
             * <p>{&quot;Status&quot;:&quot;Success&quot;}</p>
             */
            public Builder outputs(String outputs) {
                this.outputs = outputs;
                return this;
            }

            /**
             * <p>The node run record identifier.</p>
             * 
             * <strong>example:</strong>
             * <p>job-example</p>
             */
            public Builder runId(String runId) {
                this.runId = runId;
                return this;
            }

            /**
             * <p>The task status. Valid values:</p>
             * <ul>
             * <li>init: The task is created.</li>
             * <li>running: The task is running.</li>
             * <li>succeeded: The task execution succeeded.</li>
             * <li>failed: The task execution failed.</li>
             * <li>stopped: The task is stopped.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>succeeded</p>
             */
            public Builder status(String status) {
                this.status = status;
                return this;
            }

            /**
             * <p>The token consumption of the LLM nodes in the workflow.</p>
             * 
             * <strong>example:</strong>
             * <p>{&quot;total_token&quot;:&quot;123&quot;}</p>
             */
            public Builder usage(String usage) {
                this.usage = usage;
                return this;
            }

            /**
             * <p>The custom information.</p>
             * 
             * <strong>example:</strong>
             * <p>{&quot;Key&quot;:&quot;Value&quot;}</p>
             */
            public Builder userData(String userData) {
                this.userData = userData;
                return this;
            }

            /**
             * <p>The application version.</p>
             * 
             * <strong>example:</strong>
             * <p>6414082205852633601002</p>
             */
            public Builder version(String version) {
                this.version = version;
                return this;
            }

            public AIAppJob build() {
                return new AIAppJob(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetAIAppJobResponseBody} extends {@link TeaModel}
     *
     * <p>GetAIAppJobResponseBody</p>
     */
    public static class Artifacts extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("AssetId")
        private String assetId;

        @com.aliyun.core.annotation.NameInMap("Name")
        private String name;

        @com.aliyun.core.annotation.NameInMap("Status")
        private String status;

        @com.aliyun.core.annotation.NameInMap("Type")
        private String type;

        @com.aliyun.core.annotation.NameInMap("Url")
        private String url;

        private Artifacts(Builder builder) {
            this.assetId = builder.assetId;
            this.name = builder.name;
            this.status = builder.status;
            this.type = builder.type;
            this.url = builder.url;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Artifacts create() {
            return builder().build();
        }

        /**
         * @return assetId
         */
        public String getAssetId() {
            return this.assetId;
        }

        /**
         * @return name
         */
        public String getName() {
            return this.name;
        }

        /**
         * @return status
         */
        public String getStatus() {
            return this.status;
        }

        /**
         * @return type
         */
        public String getType() {
            return this.type;
        }

        /**
         * @return url
         */
        public String getUrl() {
            return this.url;
        }

        public static final class Builder {
            private String assetId; 
            private String name; 
            private String status; 
            private String type; 
            private String url; 

            private Builder() {
            } 

            private Builder(Artifacts model) {
                this.assetId = model.assetId;
                this.name = model.name;
                this.status = model.status;
                this.type = model.type;
                this.url = model.url;
            } 

            /**
             * <p>The artifact ID, which is the media asset ID obtained after registration.</p>
             * 
             * <strong>example:</strong>
             * <p>xxxx77i16crgqtn96ip914bmixxxx</p>
             */
            public Builder assetId(String assetId) {
                this.assetId = assetId;
                return this;
            }

            /**
             * <p>The artifact name.</p>
             * 
             * <strong>example:</strong>
             * <p>test_00x</p>
             */
            public Builder name(String name) {
                this.name = name;
                return this;
            }

            /**
             * <p>The artifact status.</p>
             * 
             * <strong>example:</strong>
             * <p>completed</p>
             */
            public Builder status(String status) {
                this.status = status;
                return this;
            }

            /**
             * <p>The asset type. Valid values: image, audio, video, document, and text.</p>
             * 
             * <strong>example:</strong>
             * <p>image</p>
             */
            public Builder type(String type) {
                this.type = type;
                return this;
            }

            /**
             * <p>The artifact URL.</p>
             * 
             * <strong>example:</strong>
             * <p><a href="https://img.alicdn.com/imgextra/i1/O1CN0157aHKQ1LlJ45vCQ8w_!!6000000001339-0-tps-1080-773.jpg">https://img.alicdn.com/imgextra/i1/O1CN0157aHKQ1LlJ45vCQ8w_!!6000000001339-0-tps-1080-773.jpg</a></p>
             */
            public Builder url(String url) {
                this.url = url;
                return this;
            }

            public Artifacts build() {
                return new Artifacts(this);
            } 

        } 

    }
}
