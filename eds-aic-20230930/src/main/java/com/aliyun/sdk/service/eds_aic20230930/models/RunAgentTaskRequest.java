// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.eds_aic20230930.models;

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
 * {@link RunAgentTaskRequest} extends {@link RequestModel}
 *
 * <p>RunAgentTaskRequest</p>
 */
public class RunAgentTaskRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("BizRegionId")
    private String bizRegionId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("InstanceIds")
    private java.util.List<String> instanceIds;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("MaxSteps")
    private Integer maxSteps;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("RunConfig")
    private RunConfig runConfig;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("SaveArtifacts")
    private Boolean saveArtifacts;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ScheduleId")
    private String scheduleId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Targets")
    private java.util.List<Targets> targets;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("TaskConfigId")
    private String taskConfigId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("TimeoutSeconds")
    private Integer timeoutSeconds;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("UserPrompt")
    private String userPrompt;

    private RunAgentTaskRequest(Builder builder) {
        super(builder);
        this.bizRegionId = builder.bizRegionId;
        this.instanceIds = builder.instanceIds;
        this.maxSteps = builder.maxSteps;
        this.runConfig = builder.runConfig;
        this.saveArtifacts = builder.saveArtifacts;
        this.scheduleId = builder.scheduleId;
        this.targets = builder.targets;
        this.taskConfigId = builder.taskConfigId;
        this.timeoutSeconds = builder.timeoutSeconds;
        this.userPrompt = builder.userPrompt;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static RunAgentTaskRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return bizRegionId
     */
    public String getBizRegionId() {
        return this.bizRegionId;
    }

    /**
     * @return instanceIds
     */
    public java.util.List<String> getInstanceIds() {
        return this.instanceIds;
    }

    /**
     * @return maxSteps
     */
    public Integer getMaxSteps() {
        return this.maxSteps;
    }

    /**
     * @return runConfig
     */
    public RunConfig getRunConfig() {
        return this.runConfig;
    }

    /**
     * @return saveArtifacts
     */
    public Boolean getSaveArtifacts() {
        return this.saveArtifacts;
    }

    /**
     * @return scheduleId
     */
    public String getScheduleId() {
        return this.scheduleId;
    }

    /**
     * @return targets
     */
    public java.util.List<Targets> getTargets() {
        return this.targets;
    }

    /**
     * @return taskConfigId
     */
    public String getTaskConfigId() {
        return this.taskConfigId;
    }

    /**
     * @return timeoutSeconds
     */
    public Integer getTimeoutSeconds() {
        return this.timeoutSeconds;
    }

    /**
     * @return userPrompt
     */
    public String getUserPrompt() {
        return this.userPrompt;
    }

    public static final class Builder extends Request.Builder<RunAgentTaskRequest, Builder> {
        private String bizRegionId; 
        private java.util.List<String> instanceIds; 
        private Integer maxSteps; 
        private RunConfig runConfig; 
        private Boolean saveArtifacts; 
        private String scheduleId; 
        private java.util.List<Targets> targets; 
        private String taskConfigId; 
        private Integer timeoutSeconds; 
        private String userPrompt; 

        private Builder() {
            super();
        } 

        private Builder(RunAgentTaskRequest request) {
            super(request);
            this.bizRegionId = request.bizRegionId;
            this.instanceIds = request.instanceIds;
            this.maxSteps = request.maxSteps;
            this.runConfig = request.runConfig;
            this.saveArtifacts = request.saveArtifacts;
            this.scheduleId = request.scheduleId;
            this.targets = request.targets;
            this.taskConfigId = request.taskConfigId;
            this.timeoutSeconds = request.timeoutSeconds;
            this.userPrompt = request.userPrompt;
        } 

        /**
         * <p>The region ID of the mobile node.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-shanghai</p>
         */
        public Builder bizRegionId(String bizRegionId) {
            this.putQueryParameter("BizRegionId", bizRegionId);
            this.bizRegionId = bizRegionId;
            return this;
        }

        /**
         * <p>The list of mobile node IDs. A single request supports up to 100 nodes.</p>
         */
        public Builder instanceIds(java.util.List<String> instanceIds) {
            this.putQueryParameter("InstanceIds", instanceIds);
            this.instanceIds = instanceIds;
            return this;
        }

        /**
         * <p>The maximum number of execution steps for the task to prevent infinite loops. Valid values: 50 to 1000. Default value: 50.</p>
         * 
         * <strong>example:</strong>
         * <p>50</p>
         */
        public Builder maxSteps(Integer maxSteps) {
            this.putQueryParameter("MaxSteps", maxSteps);
            this.maxSteps = maxSteps;
            return this;
        }

        /**
         * <p>The runtime configuration that contains the runtime parameters for the current task, such as skills.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;Skills&quot;:[&quot;sk-abc&quot;,&quot;sk-def&quot;]}</p>
         */
        public Builder runConfig(RunConfig runConfig) {
            String runConfigShrink = shrink(runConfig, "RunConfig", "json");
            this.putQueryParameter("RunConfig", runConfigShrink);
            this.runConfig = runConfig;
            return this;
        }

        /**
         * <p>Specifies whether to write the task artifacts to the user&quot;s OSS.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        public Builder saveArtifacts(Boolean saveArtifacts) {
            this.putQueryParameter("SaveArtifacts", saveArtifacts);
            this.saveArtifacts = saveArtifacts;
            return this;
        }

        /**
         * <p>The scheduling plan ID. If specified, the execution record is associated with the corresponding scheduled task to facilitate aggregation by scheduling dimension.</p>
         * 
         * <strong>example:</strong>
         * <p>sch-260625-pbj2****</p>
         */
        public Builder scheduleId(String scheduleId) {
            this.putQueryParameter("ScheduleId", scheduleId);
            this.scheduleId = scheduleId;
            return this;
        }

        /**
         * <p>The target array. Each element is an object that contains InstanceId and SessionId.</p>
         */
        public Builder targets(java.util.List<Targets> targets) {
            this.putQueryParameter("Targets", targets);
            this.targets = targets;
            return this;
        }

        /**
         * <p>The task configuration ID. This ID is used to trigger a task with the specified configuration.</p>
         * 
         * <strong>example:</strong>
         * <p>tsk-260625-49be****</p>
         */
        public Builder taskConfigId(String taskConfigId) {
            this.putQueryParameter("TaskConfigId", taskConfigId);
            this.taskConfigId = taskConfigId;
            return this;
        }

        /**
         * <p>The task timeout period in seconds. Valid values: 300 to 3600. Default value: 3600.</p>
         * 
         * <strong>example:</strong>
         * <p>3600</p>
         */
        public Builder timeoutSeconds(Integer timeoutSeconds) {
            this.putQueryParameter("TimeoutSeconds", timeoutSeconds);
            this.timeoutSeconds = timeoutSeconds;
            return this;
        }

        /**
         * <p>The user prompt in natural language. The agent performs operations based on this prompt.</p>
         * 
         * <strong>example:</strong>
         * <p>Download DingTalk from the app store</p>
         */
        public Builder userPrompt(String userPrompt) {
            this.putQueryParameter("UserPrompt", userPrompt);
            this.userPrompt = userPrompt;
            return this;
        }

        @Override
        public RunAgentTaskRequest build() {
            return new RunAgentTaskRequest(this);
        } 

    } 

    /**
     * 
     * {@link RunAgentTaskRequest} extends {@link TeaModel}
     *
     * <p>RunAgentTaskRequest</p>
     */
    public static class Artifact extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Type")
        private String type;

        @com.aliyun.core.annotation.NameInMap("Uri")
        private String uri;

        private Artifact(Builder builder) {
            this.type = builder.type;
            this.uri = builder.uri;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Artifact create() {
            return builder().build();
        }

        /**
         * @return type
         */
        public String getType() {
            return this.type;
        }

        /**
         * @return uri
         */
        public String getUri() {
            return this.uri;
        }

        public static final class Builder {
            private String type; 
            private String uri; 

            private Builder() {
            } 

            private Builder(Artifact model) {
                this.type = model.type;
                this.uri = model.uri;
            } 

            /**
             * <p>The artifact destination type: OSS, CLOUD_PHONE_LOCAL, or OSSFS_MOUNT. If this parameter is omitted, only OSS is identified by the Uri prefix, and the device path must be explicitly declared. OSSFS_MOUNT is currently rolled out as a canary release feature based on the account whitelist. If a non-whitelisted account specifies this type, the request is synchronously rejected before the task is created, and the UnsupportedOssfsArtifactTarget error code is returned. CLOUD_PHONE_LOCAL is not subject to the whitelist restriction.</p>
             * 
             * <strong>example:</strong>
             * <p>OSS</p>
             */
            public Builder type(String type) {
                this.type = type;
                return this;
            }

            /**
             * <p>The artifact target directory. When Type is set to OSS, the value is in the oss://bucket/prefix/ format and must be the same as the bound workspace storage. Custom artifact buckets are not supported in the current phase. When Type is set to a local or mounted path, the value is the absolute directory on the device.</p>
             * 
             * <strong>example:</strong>
             * <p>oss://bucket/tasks/task-1/</p>
             */
            public Builder uri(String uri) {
                this.uri = uri;
                return this;
            }

            public Artifact build() {
                return new Artifact(this);
            } 

        } 

    }
    /**
     * 
     * {@link RunAgentTaskRequest} extends {@link TeaModel}
     *
     * <p>RunAgentTaskRequest</p>
     */
    public static class InputFiles extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("SourceType")
        private String sourceType;

        @com.aliyun.core.annotation.NameInMap("Uri")
        private String uri;

        private InputFiles(Builder builder) {
            this.sourceType = builder.sourceType;
            this.uri = builder.uri;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static InputFiles create() {
            return builder().build();
        }

        /**
         * @return sourceType
         */
        public String getSourceType() {
            return this.sourceType;
        }

        /**
         * @return uri
         */
        public String getUri() {
            return this.uri;
        }

        public static final class Builder {
            private String sourceType; 
            private String uri; 

            private Builder() {
            } 

            private Builder(InputFiles model) {
                this.sourceType = model.sourceType;
                this.uri = model.uri;
            } 

            /**
             * <p>The attachment source type: OSS, CLOUD_PHONE_LOCAL, or OSSFS_MOUNT. The attachment source does not verify the account whitelist. The path visibility of OSSFS_MOUNT is determined by the client-side runtime.</p>
             * 
             * <strong>example:</strong>
             * <p>OSS</p>
             */
            public Builder sourceType(String sourceType) {
                this.sourceType = sourceType;
                return this;
            }

            /**
             * <p>The attachment address. When SourceType is set to OSS, this is an HTTPS presigned download URL that supports the GET method. When SourceType is set to CLOUD_PHONE_LOCAL or OSSFS_MOUNT, this is the absolute path on the device.</p>
             * 
             * <strong>example:</strong>
             * <p><a href="https://bucket.oss-cn-hangzhou.aliyuncs.com/uid/task-input/req/a.png?Expires=..&Signature=">https://bucket.oss-cn-hangzhou.aliyuncs.com/uid/task-input/req/a.png?Expires=..&amp;Signature=</a>..</p>
             */
            public Builder uri(String uri) {
                this.uri = uri;
                return this;
            }

            public InputFiles build() {
                return new InputFiles(this);
            } 

        } 

    }
    /**
     * 
     * {@link RunAgentTaskRequest} extends {@link TeaModel}
     *
     * <p>RunAgentTaskRequest</p>
     */
    public static class RunConfig extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("AgentId")
        private String agentId;

        @com.aliyun.core.annotation.NameInMap("Artifact")
        private Artifact artifact;

        @com.aliyun.core.annotation.NameInMap("InputFiles")
        private java.util.List<InputFiles> inputFiles;

        @com.aliyun.core.annotation.NameInMap("ModelId")
        private String modelId;

        @com.aliyun.core.annotation.NameInMap("Skills")
        private java.util.List<String> skills;

        private RunConfig(Builder builder) {
            this.agentId = builder.agentId;
            this.artifact = builder.artifact;
            this.inputFiles = builder.inputFiles;
            this.modelId = builder.modelId;
            this.skills = builder.skills;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static RunConfig create() {
            return builder().build();
        }

        /**
         * @return agentId
         */
        public String getAgentId() {
            return this.agentId;
        }

        /**
         * @return artifact
         */
        public Artifact getArtifact() {
            return this.artifact;
        }

        /**
         * @return inputFiles
         */
        public java.util.List<InputFiles> getInputFiles() {
            return this.inputFiles;
        }

        /**
         * @return modelId
         */
        public String getModelId() {
            return this.modelId;
        }

        /**
         * @return skills
         */
        public java.util.List<String> getSkills() {
            return this.skills;
        }

        public static final class Builder {
            private String agentId; 
            private Artifact artifact; 
            private java.util.List<InputFiles> inputFiles; 
            private String modelId; 
            private java.util.List<String> skills; 

            private Builder() {
            } 

            private Builder(RunConfig model) {
                this.agentId = model.agentId;
                this.artifact = model.artifact;
                this.inputFiles = model.inputFiles;
                this.modelId = model.modelId;
                this.skills = model.skills;
            } 

            /**
             * <p>The custom agent ID. This parameter specifies the agent that executes the current task. If you do not specify this parameter, the agent parsed from the session or task configuration is used.</p>
             * 
             * <strong>example:</strong>
             * <p>agt-0hbe4n5gm9uc*****</p>
             */
            public Builder agentId(String agentId) {
                this.agentId = agentId;
                return this;
            }

            /**
             * <p>The artifact destination. This parameter is optional. If this parameter is not specified, the existing semantics of SaveArtifacts are used, and artifacts are saved to the default instance directory of the bound workspace bucket. When Type is set to OSSFS_MOUNT, it is a canary release feature and is currently available only to user accounts. If a non-user account specifies this type, the request is synchronously rejected before the task is created, and the UnsupportedOssfsArtifactTarget error code is returned. CLOUD_PHONE_LOCAL is not subject to this restriction. Only version 2612W1 is supported.</p>
             * 
             * <strong>example:</strong>
             * <p>{&quot;Type&quot;:&quot;OSSFS_MOUNT&quot;,&quot;Uri&quot;:&quot;/mnt/qwen/output/&quot;}</p>
             */
            public Builder artifact(Artifact artifact) {
                this.artifact = artifact;
                return this;
            }

            /**
             * <p>The list of task attachments. The SourceType of all attachments within the same task must be consistent, with a maximum of 5 attachments. By default, 15 file types are allowed: videos (mp4, mov, mkv, avi), images (jpg, jpeg, png), and plain text (txt, md, html, json, csv, xml, yaml, log), and the whitelist can be extended online. The size of a single file is validated by the frontend (videos and images ≤ 100 MB, plain text ≤ 500 MB). Authorization is borne by the address itself, and no AccessToken is required. Only version 2612W1 is supported.</p>
             * 
             * <strong>example:</strong>
             * <p>[{&quot;SourceType&quot;:&quot;OSS&quot;,&quot;Uri&quot;:&quot;<a href="https://bucket.oss-cn-hangzhou.aliyuncs.com/uid/task-input/req/a.png?Expires=..&Signature=..%22,%22Name%22:%22a.png%22%7D%5D">https://bucket.oss-cn-hangzhou.aliyuncs.com/uid/task-input/req/a.png?Expires=..&amp;Signature=..&quot;,&quot;Name&quot;:&quot;a.png&quot;}]</a></p>
             */
            public Builder inputFiles(java.util.List<InputFiles> inputFiles) {
                this.inputFiles = inputFiles;
                return this;
            }

            /**
             * <p>The model code. This parameter specifies the model used for the current task. If you do not specify this parameter, the model bound to the agent is used.</p>
             * 
             * <strong>example:</strong>
             * <p>qwen3.7-plus</p>
             */
            public Builder modelId(String modelId) {
                this.modelId = modelId;
                return this;
            }

            /**
             * <p>The list of skill IDs. You can specify up to 10 skill IDs. Only the first skill ID is passed through when the command is issued. All skill IDs are stored in the task_skill_relation table for reverse lookup.</p>
             * 
             * <strong>example:</strong>
             * <p>[&quot;sk-abc&quot;,&quot;sk-def&quot;]</p>
             */
            public Builder skills(java.util.List<String> skills) {
                this.skills = skills;
                return this;
            }

            public RunConfig build() {
                return new RunConfig(this);
            } 

        } 

    }
    /**
     * 
     * {@link RunAgentTaskRequest} extends {@link TeaModel}
     *
     * <p>RunAgentTaskRequest</p>
     */
    public static class Targets extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("InstanceId")
        private String instanceId;

        @com.aliyun.core.annotation.NameInMap("SessionId")
        private String sessionId;

        private Targets(Builder builder) {
            this.instanceId = builder.instanceId;
            this.sessionId = builder.sessionId;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Targets create() {
            return builder().build();
        }

        /**
         * @return instanceId
         */
        public String getInstanceId() {
            return this.instanceId;
        }

        /**
         * @return sessionId
         */
        public String getSessionId() {
            return this.sessionId;
        }

        public static final class Builder {
            private String instanceId; 
            private String sessionId; 

            private Builder() {
            } 

            private Builder(Targets model) {
                this.instanceId = model.instanceId;
                this.sessionId = model.sessionId;
            } 

            /**
             * <p>The mobile node ID, such as acp-xxx.</p>
             * 
             * <strong>example:</strong>
             * <p>acp-5hh4a31emkt6u****</p>
             */
            public Builder instanceId(String instanceId) {
                this.instanceId = instanceId;
                return this;
            }

            /**
             * <p>The session ID. Tasks with the same session ID share the context, such as ses-260702-21b****.</p>
             * 
             * <strong>example:</strong>
             * <p>ses-260702-21bh****。</p>
             */
            public Builder sessionId(String sessionId) {
                this.sessionId = sessionId;
                return this;
            }

            public Targets build() {
                return new Targets(this);
            } 

        } 

    }
}
