// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.ververica20220718.models;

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
 * {@link ChatAiAgentRequest} extends {@link RequestModel}
 *
 * <p>ChatAiAgentRequest</p>
 */
public class ChatAiAgentRequest extends Request {
    @com.aliyun.core.annotation.Path
    @com.aliyun.core.annotation.NameInMap("namespace")
    @com.aliyun.core.annotation.Validation(required = true)
    private String namespace;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("hitlDecisions")
    private java.util.List<HitlDecisions> hitlDecisions;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("refs")
    private Refs refs;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("sessionId")
    private String sessionId;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("userMessage")
    private String userMessage;

    @com.aliyun.core.annotation.Header
    @com.aliyun.core.annotation.NameInMap("workspace")
    @com.aliyun.core.annotation.Validation(required = true)
    private String workspace;

    private ChatAiAgentRequest(Builder builder) {
        super(builder);
        this.namespace = builder.namespace;
        this.hitlDecisions = builder.hitlDecisions;
        this.refs = builder.refs;
        this.sessionId = builder.sessionId;
        this.userMessage = builder.userMessage;
        this.workspace = builder.workspace;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ChatAiAgentRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return namespace
     */
    public String getNamespace() {
        return this.namespace;
    }

    /**
     * @return hitlDecisions
     */
    public java.util.List<HitlDecisions> getHitlDecisions() {
        return this.hitlDecisions;
    }

    /**
     * @return refs
     */
    public Refs getRefs() {
        return this.refs;
    }

    /**
     * @return sessionId
     */
    public String getSessionId() {
        return this.sessionId;
    }

    /**
     * @return userMessage
     */
    public String getUserMessage() {
        return this.userMessage;
    }

    /**
     * @return workspace
     */
    public String getWorkspace() {
        return this.workspace;
    }

    public static final class Builder extends Request.Builder<ChatAiAgentRequest, Builder> {
        private String namespace; 
        private java.util.List<HitlDecisions> hitlDecisions; 
        private Refs refs; 
        private String sessionId; 
        private String userMessage; 
        private String workspace; 

        private Builder() {
            super();
        } 

        private Builder(ChatAiAgentRequest request) {
            super(request);
            this.namespace = request.namespace;
            this.hitlDecisions = request.hitlDecisions;
            this.refs = request.refs;
            this.sessionId = request.sessionId;
            this.userMessage = request.userMessage;
            this.workspace = request.workspace;
        } 

        /**
         * <p>The name of the namespace.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>test-flink-bigdata-default</p>
         */
        public Builder namespace(String namespace) {
            this.putPathParameter("namespace", namespace);
            this.namespace = namespace;
            return this;
        }

        /**
         * <p>The list of human-in-the-loop (HITL) approval decisions, which is used to resume a session interrupted by a hitlPending event.</p>
         */
        public Builder hitlDecisions(java.util.List<HitlDecisions> hitlDecisions) {
            this.putBodyParameter("hitlDecisions", hitlDecisions);
            this.hitlDecisions = hitlDecisions;
            return this;
        }

        /**
         * <p>The resource references, including the list of jobs and skills.</p>
         */
        public Builder refs(Refs refs) {
            this.putBodyParameter("refs", refs);
            this.refs = refs;
            return this;
        }

        /**
         * <p>The session ID. If you do not specify this parameter, the server generates a session ID. For multi-turn conversations, you must use the same session ID.</p>
         * 
         * <strong>example:</strong>
         * <p>019F8CC7-EAD3-5E06-B0BF-3A2A0638B3DD-deliverData-20260723102220-VM8X0A5VZQ</p>
         */
        public Builder sessionId(String sessionId) {
            this.putBodyParameter("sessionId", sessionId);
            this.sessionId = sessionId;
            return this;
        }

        /**
         * <p>The natural language input from the user (1 to 64,000 characters).</p>
         * 
         * <strong>example:</strong>
         * <p>“”</p>
         */
        public Builder userMessage(String userMessage) {
            this.putBodyParameter("userMessage", userMessage);
            this.userMessage = userMessage;
            return this;
        }

        /**
         * <p>The workspace ID.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>710d6a64d8****</p>
         */
        public Builder workspace(String workspace) {
            this.putHeaderParameter("workspace", workspace);
            this.workspace = workspace;
            return this;
        }

        @Override
        public ChatAiAgentRequest build() {
            return new ChatAiAgentRequest(this);
        } 

    } 

    /**
     * 
     * {@link ChatAiAgentRequest} extends {@link TeaModel}
     *
     * <p>ChatAiAgentRequest</p>
     */
    public static class HitlDecisions extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("decision")
        private String decision;

        @com.aliyun.core.annotation.NameInMap("hitlId")
        private String hitlId;

        private HitlDecisions(Builder builder) {
            this.decision = builder.decision;
            this.hitlId = builder.hitlId;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static HitlDecisions create() {
            return builder().build();
        }

        /**
         * @return decision
         */
        public String getDecision() {
            return this.decision;
        }

        /**
         * @return hitlId
         */
        public String getHitlId() {
            return this.hitlId;
        }

        public static final class Builder {
            private String decision; 
            private String hitlId; 

            private Builder() {
            } 

            private Builder(HitlDecisions model) {
                this.decision = model.decision;
                this.hitlId = model.hitlId;
            } 

            /**
             * <p>The approval decision.</p>
             * 
             * <strong>example:</strong>
             * <p>approve</p>
             */
            public Builder decision(String decision) {
                this.decision = decision;
                return this;
            }

            /**
             * <p>The ID of the approval item in the corresponding hitlPending event.</p>
             * 
             * <strong>example:</strong>
             * <p>hitl-20261109-0001</p>
             */
            public Builder hitlId(String hitlId) {
                this.hitlId = hitlId;
                return this;
            }

            public HitlDecisions build() {
                return new HitlDecisions(this);
            } 

        } 

    }
    /**
     * 
     * {@link ChatAiAgentRequest} extends {@link TeaModel}
     *
     * <p>ChatAiAgentRequest</p>
     */
    public static class Jobs extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("deploymentId")
        private String deploymentId;

        @com.aliyun.core.annotation.NameInMap("jobId")
        private String jobId;

        private Jobs(Builder builder) {
            this.deploymentId = builder.deploymentId;
            this.jobId = builder.jobId;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Jobs create() {
            return builder().build();
        }

        /**
         * @return deploymentId
         */
        public String getDeploymentId() {
            return this.deploymentId;
        }

        /**
         * @return jobId
         */
        public String getJobId() {
            return this.jobId;
        }

        public static final class Builder {
            private String deploymentId; 
            private String jobId; 

            private Builder() {
            } 

            private Builder(Jobs model) {
                this.deploymentId = model.deploymentId;
                this.jobId = model.jobId;
            } 

            /**
             * <p>The deployment job ID.</p>
             * 
             * <strong>example:</strong>
             * <p>2a63abb7-7ae7-4902-9970-fe5cff4bd7c1</p>
             */
            public Builder deploymentId(String deploymentId) {
                this.deploymentId = deploymentId;
                return this;
            }

            /**
             * <p>The job instance ID.</p>
             * 
             * <strong>example:</strong>
             * <p>ccb853c3-1d5a-438d-bf98-346815ad875a</p>
             */
            public Builder jobId(String jobId) {
                this.jobId = jobId;
                return this;
            }

            public Jobs build() {
                return new Jobs(this);
            } 

        } 

    }
    /**
     * 
     * {@link ChatAiAgentRequest} extends {@link TeaModel}
     *
     * <p>ChatAiAgentRequest</p>
     */
    public static class Refs extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("jobs")
        private java.util.List<Jobs> jobs;

        @com.aliyun.core.annotation.NameInMap("skills")
        private java.util.List<String> skills;

        private Refs(Builder builder) {
            this.jobs = builder.jobs;
            this.skills = builder.skills;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Refs create() {
            return builder().build();
        }

        /**
         * @return jobs
         */
        public java.util.List<Jobs> getJobs() {
            return this.jobs;
        }

        /**
         * @return skills
         */
        public java.util.List<String> getSkills() {
            return this.skills;
        }

        public static final class Builder {
            private java.util.List<Jobs> jobs; 
            private java.util.List<String> skills; 

            private Builder() {
            } 

            private Builder(Refs model) {
                this.jobs = model.jobs;
                this.skills = model.skills;
            } 

            /**
             * <p>The list of job references.</p>
             */
            public Builder jobs(java.util.List<Jobs> jobs) {
                this.jobs = jobs;
                return this;
            }

            /**
             * <p>The list of skills to inject.</p>
             */
            public Builder skills(java.util.List<String> skills) {
                this.skills = skills;
                return this;
            }

            public Refs build() {
                return new Refs(this);
            } 

        } 

    }
}
