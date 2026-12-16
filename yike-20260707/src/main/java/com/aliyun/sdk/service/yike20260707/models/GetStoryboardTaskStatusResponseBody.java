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
 * {@link GetStoryboardTaskStatusResponseBody} extends {@link TeaModel}
 *
 * <p>GetStoryboardTaskStatusResponseBody</p>
 */
public class GetStoryboardTaskStatusResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("Artifacts")
    private java.util.List<Artifacts> artifacts;

    @com.aliyun.core.annotation.NameInMap("JobId")
    private String jobId;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("Tasks")
    private java.util.List<Tasks> tasks;

    private GetStoryboardTaskStatusResponseBody(Builder builder) {
        this.artifacts = builder.artifacts;
        this.jobId = builder.jobId;
        this.requestId = builder.requestId;
        this.tasks = builder.tasks;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetStoryboardTaskStatusResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return artifacts
     */
    public java.util.List<Artifacts> getArtifacts() {
        return this.artifacts;
    }

    /**
     * @return jobId
     */
    public String getJobId() {
        return this.jobId;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    /**
     * @return tasks
     */
    public java.util.List<Tasks> getTasks() {
        return this.tasks;
    }

    public static final class Builder {
        private java.util.List<Artifacts> artifacts; 
        private String jobId; 
        private String requestId; 
        private java.util.List<Tasks> tasks; 

        private Builder() {
        } 

        private Builder(GetStoryboardTaskStatusResponseBody model) {
            this.artifacts = model.artifacts;
            this.jobId = model.jobId;
            this.requestId = model.requestId;
            this.tasks = model.tasks;
        } 

        /**
         * <p>The output assets.</p>
         * 
         * <strong>example:</strong>
         * <p>[
         *   {
         *     &quot;Status&quot;: &quot;failed&quot;,
         *     &quot;Type&quot;&quot;: &quot;video&quot;,
         *     &quot;Name&quot;: &quot;shot_001&quot;
         *   }
         * ]</p>
         */
        public Builder artifacts(java.util.List<Artifacts> artifacts) {
            this.artifacts = artifacts;
            return this;
        }

        /**
         * <p>The job ID.</p>
         * 
         * <strong>example:</strong>
         * <p>8b3ea93b38634ac1a8eca40029a10f94</p>
         */
        public Builder jobId(String jobId) {
            this.jobId = jobId;
            return this;
        }

        /**
         * <p>Id of the request</p>
         * 
         * <strong>example:</strong>
         * <p>01A11E66-8738-5FA9-825A-31033C5B394C</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>The task list.</p>
         * 
         * <strong>example:</strong>
         * <p>[{
         *   &quot;SimpleTask&quot;: []
         * }]</p>
         */
        public Builder tasks(java.util.List<Tasks> tasks) {
            this.tasks = tasks;
            return this;
        }

        public GetStoryboardTaskStatusResponseBody build() {
            return new GetStoryboardTaskStatusResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link GetStoryboardTaskStatusResponseBody} extends {@link TeaModel}
     *
     * <p>GetStoryboardTaskStatusResponseBody</p>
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

        private Artifacts(Builder builder) {
            this.assetId = builder.assetId;
            this.name = builder.name;
            this.status = builder.status;
            this.type = builder.type;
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

        public static final class Builder {
            private String assetId; 
            private String name; 
            private String status; 
            private String type; 

            private Builder() {
            } 

            private Builder(Artifacts model) {
                this.assetId = model.assetId;
                this.name = model.name;
                this.status = model.status;
                this.type = model.type;
            } 

            /**
             * <p>The asset ID, which is the media asset ID obtained after registration.</p>
             * 
             * <strong>example:</strong>
             * <p>xxxx77i16crgqtn96ip914bmixxxx</p>
             */
            public Builder assetId(String assetId) {
                this.assetId = assetId;
                return this;
            }

            /**
             * <p>The asset name.</p>
             * 
             * <strong>example:</strong>
             * <p>test_pre</p>
             */
            public Builder name(String name) {
                this.name = name;
                return this;
            }

            /**
             * <p>The asset status.</p>
             * 
             * <strong>example:</strong>
             * <p>generating</p>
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

            public Artifacts build() {
                return new Artifacts(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetStoryboardTaskStatusResponseBody} extends {@link TeaModel}
     *
     * <p>GetStoryboardTaskStatusResponseBody</p>
     */
    public static class Tasks extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("BatchJobId")
        private String batchJobId;

        @com.aliyun.core.annotation.NameInMap("BizType")
        private String bizType;

        @com.aliyun.core.annotation.NameInMap("CreatedAt")
        private String createdAt;

        @com.aliyun.core.annotation.NameInMap("ErrorMessage")
        private String errorMessage;

        @com.aliyun.core.annotation.NameInMap("ObjectId")
        private String objectId;

        @com.aliyun.core.annotation.NameInMap("Result")
        private String result;

        @com.aliyun.core.annotation.NameInMap("Status")
        private String status;

        @com.aliyun.core.annotation.NameInMap("StoryboardId")
        private String storyboardId;

        @com.aliyun.core.annotation.NameInMap("SubType")
        private String subType;

        @com.aliyun.core.annotation.NameInMap("TaskId")
        private String taskId;

        @com.aliyun.core.annotation.NameInMap("UpdatedAt")
        private String updatedAt;

        private Tasks(Builder builder) {
            this.batchJobId = builder.batchJobId;
            this.bizType = builder.bizType;
            this.createdAt = builder.createdAt;
            this.errorMessage = builder.errorMessage;
            this.objectId = builder.objectId;
            this.result = builder.result;
            this.status = builder.status;
            this.storyboardId = builder.storyboardId;
            this.subType = builder.subType;
            this.taskId = builder.taskId;
            this.updatedAt = builder.updatedAt;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Tasks create() {
            return builder().build();
        }

        /**
         * @return batchJobId
         */
        public String getBatchJobId() {
            return this.batchJobId;
        }

        /**
         * @return bizType
         */
        public String getBizType() {
            return this.bizType;
        }

        /**
         * @return createdAt
         */
        public String getCreatedAt() {
            return this.createdAt;
        }

        /**
         * @return errorMessage
         */
        public String getErrorMessage() {
            return this.errorMessage;
        }

        /**
         * @return objectId
         */
        public String getObjectId() {
            return this.objectId;
        }

        /**
         * @return result
         */
        public String getResult() {
            return this.result;
        }

        /**
         * @return status
         */
        public String getStatus() {
            return this.status;
        }

        /**
         * @return storyboardId
         */
        public String getStoryboardId() {
            return this.storyboardId;
        }

        /**
         * @return subType
         */
        public String getSubType() {
            return this.subType;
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
        public String getUpdatedAt() {
            return this.updatedAt;
        }

        public static final class Builder {
            private String batchJobId; 
            private String bizType; 
            private String createdAt; 
            private String errorMessage; 
            private String objectId; 
            private String result; 
            private String status; 
            private String storyboardId; 
            private String subType; 
            private String taskId; 
            private String updatedAt; 

            private Builder() {
            } 

            private Builder(Tasks model) {
                this.batchJobId = model.batchJobId;
                this.bizType = model.bizType;
                this.createdAt = model.createdAt;
                this.errorMessage = model.errorMessage;
                this.objectId = model.objectId;
                this.result = model.result;
                this.status = model.status;
                this.storyboardId = model.storyboardId;
                this.subType = model.subType;
                this.taskId = model.taskId;
                this.updatedAt = model.updatedAt;
            } 

            /**
             * <p>The batch job ID.</p>
             * 
             * <strong>example:</strong>
             * <p>123</p>
             */
            public Builder batchJobId(String batchJobId) {
                this.batchJobId = batchJobId;
                return this;
            }

            /**
             * <p>The business type.</p>
             * 
             * <strong>example:</strong>
             * <p>default</p>
             */
            public Builder bizType(String bizType) {
                this.bizType = bizType;
                return this;
            }

            /**
             * <p>The creation time.</p>
             * 
             * <strong>example:</strong>
             * <p>2026-10-04T10:16:36</p>
             */
            public Builder createdAt(String createdAt) {
                this.createdAt = createdAt;
                return this;
            }

            /**
             * <p>The error message.</p>
             * 
             * <strong>example:</strong>
             * <p>Message does not exist.</p>
             */
            public Builder errorMessage(String errorMessage) {
                this.errorMessage = errorMessage;
                return this;
            }

            /**
             * <p>The task object ID.</p>
             * 
             * <strong>example:</strong>
             * <p>130</p>
             */
            public Builder objectId(String objectId) {
                this.objectId = objectId;
                return this;
            }

            /**
             * <p>The download URL of the output media asset.</p>
             * 
             * <strong>example:</strong>
             * <p>http://*****</p>
             */
            public Builder result(String result) {
                this.result = result;
                return this;
            }

            /**
             * <p>The pre-check status. Valid values: Success: The check passed. Failed: The check failed.</p>
             * 
             * <strong>example:</strong>
             * <p>Success</p>
             */
            public Builder status(String status) {
                this.status = status;
                return this;
            }

            /**
             * <p>The storyboard ID.</p>
             * 
             * <strong>example:</strong>
             * <p>8ee78060959871f1acd5e6e6c4586602</p>
             */
            public Builder storyboardId(String storyboardId) {
                this.storyboardId = storyboardId;
                return this;
            }

            /**
             * <p>The subtype.</p>
             * 
             * <strong>example:</strong>
             * <p>webApp</p>
             */
            public Builder subType(String subType) {
                this.subType = subType;
                return this;
            }

            /**
             * <p>The task ID.</p>
             * 
             * <strong>example:</strong>
             * <p>96adefa2242ca97aefbd4cc1f643ea55</p>
             */
            public Builder taskId(String taskId) {
                this.taskId = taskId;
                return this;
            }

            /**
             * <p>The update time.</p>
             * 
             * <strong>example:</strong>
             * <p>2026-06-09T10:26:26</p>
             */
            public Builder updatedAt(String updatedAt) {
                this.updatedAt = updatedAt;
                return this;
            }

            public Tasks build() {
                return new Tasks(this);
            } 

        } 

    }
}
