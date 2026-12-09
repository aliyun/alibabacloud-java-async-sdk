// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.pai_dlc20201203.models;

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
 * {@link UpdateJobRequest} extends {@link RequestModel}
 *
 * <p>UpdateJobRequest</p>
 */
public class UpdateJobRequest extends Request {
    @com.aliyun.core.annotation.Path
    @com.aliyun.core.annotation.NameInMap("JobId")
    private String jobId;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("Accessibility")
    private String accessibility;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("Description")
    private String description;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("HotReplaceSpec")
    private HotReplaceSpec hotReplaceSpec;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("JobSpecs")
    private java.util.List<JobSpec> jobSpecs;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("Priority")
    private Integer priority;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("UserCommand")
    private String userCommand;

    private UpdateJobRequest(Builder builder) {
        super(builder);
        this.jobId = builder.jobId;
        this.accessibility = builder.accessibility;
        this.description = builder.description;
        this.hotReplaceSpec = builder.hotReplaceSpec;
        this.jobSpecs = builder.jobSpecs;
        this.priority = builder.priority;
        this.userCommand = builder.userCommand;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static UpdateJobRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return jobId
     */
    public String getJobId() {
        return this.jobId;
    }

    /**
     * @return accessibility
     */
    public String getAccessibility() {
        return this.accessibility;
    }

    /**
     * @return description
     */
    public String getDescription() {
        return this.description;
    }

    /**
     * @return hotReplaceSpec
     */
    public HotReplaceSpec getHotReplaceSpec() {
        return this.hotReplaceSpec;
    }

    /**
     * @return jobSpecs
     */
    public java.util.List<JobSpec> getJobSpecs() {
        return this.jobSpecs;
    }

    /**
     * @return priority
     */
    public Integer getPriority() {
        return this.priority;
    }

    /**
     * @return userCommand
     */
    public String getUserCommand() {
        return this.userCommand;
    }

    public static final class Builder extends Request.Builder<UpdateJobRequest, Builder> {
        private String jobId; 
        private String accessibility; 
        private String description; 
        private HotReplaceSpec hotReplaceSpec; 
        private java.util.List<JobSpec> jobSpecs; 
        private Integer priority; 
        private String userCommand; 

        private Builder() {
            super();
        } 

        private Builder(UpdateJobRequest request) {
            super(request);
            this.jobId = request.jobId;
            this.accessibility = request.accessibility;
            this.description = request.description;
            this.hotReplaceSpec = request.hotReplaceSpec;
            this.jobSpecs = request.jobSpecs;
            this.priority = request.priority;
            this.userCommand = request.userCommand;
        } 

        /**
         * <p>The job ID. For information about how to obtain the job ID, see <a href="https://help.aliyun.com/document_detail/459676.html">ListJobs</a>.</p>
         * 
         * <strong>example:</strong>
         * <p>dlc*************</p>
         */
        public Builder jobId(String jobId) {
            this.putPathParameter("JobId", jobId);
            this.jobId = jobId;
            return this;
        }

        /**
         * <p>The visibility of the job. You can only increase the visibility scope, but cannot decrease it. Valid values:</p>
         * <ul>
         * <li>PUBLIC: The job is visible to all users in the workspace.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>PUBLIC</p>
         */
        public Builder accessibility(String accessibility) {
            this.putBodyParameter("Accessibility", accessibility);
            this.accessibility = accessibility;
            return this;
        }

        /**
         * <p>The description of the job.</p>
         * 
         * <strong>example:</strong>
         * <p>This is a training job</p>
         */
        public Builder description(String description) {
            this.putBodyParameter("Description", description);
            this.description = description;
            return this;
        }

        /**
         * <p>The hot replacement configuration.</p>
         */
        public Builder hotReplaceSpec(HotReplaceSpec hotReplaceSpec) {
            this.putBodyParameter("HotReplaceSpec", hotReplaceSpec);
            this.hotReplaceSpec = hotReplaceSpec;
            return this;
        }

        /**
         * <p>The job specifications.</p>
         */
        public Builder jobSpecs(java.util.List<JobSpec> jobSpecs) {
            this.putBodyParameter("JobSpecs", jobSpecs);
            this.jobSpecs = jobSpecs;
            return this;
        }

        /**
         * <p>The priority of the job. Valid values: 1 to 9.</p>
         * <ul>
         * <li>1: lowest priority.</li>
         * <li>9: highest priority.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>5</p>
         */
        public Builder priority(Integer priority) {
            this.putBodyParameter("Priority", priority);
            this.priority = priority;
            return this;
        }

        /**
         * <p>The user command.</p>
         * 
         * <strong>example:</strong>
         * <p>sleep 1d</p>
         */
        public Builder userCommand(String userCommand) {
            this.putBodyParameter("UserCommand", userCommand);
            this.userCommand = userCommand;
            return this;
        }

        @Override
        public UpdateJobRequest build() {
            return new UpdateJobRequest(this);
        } 

    } 

}
