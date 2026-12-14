// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.rds20140815.models;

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
 * {@link ModifySQLCatalogProfileResponseBody} extends {@link TeaModel}
 *
 * <p>ModifySQLCatalogProfileResponseBody</p>
 */
public class ModifySQLCatalogProfileResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("ProfileVersion")
    private Long profileVersion;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("Status")
    private String status;

    @com.aliyun.core.annotation.NameInMap("TaskId")
    private String taskId;

    @com.aliyun.core.annotation.NameInMap("TemplateId")
    private String templateId;

    private ModifySQLCatalogProfileResponseBody(Builder builder) {
        this.profileVersion = builder.profileVersion;
        this.requestId = builder.requestId;
        this.status = builder.status;
        this.taskId = builder.taskId;
        this.templateId = builder.templateId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ModifySQLCatalogProfileResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return profileVersion
     */
    public Long getProfileVersion() {
        return this.profileVersion;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    /**
     * @return status
     */
    public String getStatus() {
        return this.status;
    }

    /**
     * @return taskId
     */
    public String getTaskId() {
        return this.taskId;
    }

    /**
     * @return templateId
     */
    public String getTemplateId() {
        return this.templateId;
    }

    public static final class Builder {
        private Long profileVersion; 
        private String requestId; 
        private String status; 
        private String taskId; 
        private String templateId; 

        private Builder() {
        } 

        private Builder(ModifySQLCatalogProfileResponseBody model) {
            this.profileVersion = model.profileVersion;
            this.requestId = model.requestId;
            this.status = model.status;
            this.taskId = model.taskId;
            this.templateId = model.templateId;
        } 

        /**
         * <p>The current version of the profile and user edits. When modifying, use the recently read version as ExpectedProfileVersion.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder profileVersion(Long profileVersion) {
            this.profileVersion = profileVersion;
            return this;
        }

        /**
         * <p>The ID of the request, which is used for troubleshooting. This is not an asynchronous task ID.</p>
         * 
         * <strong>example:</strong>
         * <p>00000000-0000-0000-0000-000000000000</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>The status of the current object. For profile tasks, READY indicates completion, while PENDING or PROCESSING only indicates that the task is accepted or being executed. The data watermark status must be evaluated together with CompleteThrough.</p>
         * 
         * <strong>example:</strong>
         * <p>READY</p>
         */
        public Builder status(String status) {
            this.status = status;
            return this;
        }

        /**
         * <p>The ID of the asynchronous task. Use DescribeTaskInfo to query switch tasks. For profile tasks, read the status back through ProfileStatus and ProfileTaskId in the template details.</p>
         * 
         * <strong>example:</strong>
         * <p>00000000-0000-0000-0000-000000000001</p>
         */
        public Builder taskId(String taskId) {
            this.taskId = taskId;
            return this;
        }

        /**
         * <p>The ID of the SQL template. The format is t2_ followed by 64 lowercase hexadecimal characters. You can obtain it from the template list of the current instance.</p>
         * 
         * <strong>example:</strong>
         * <p>t2_aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa</p>
         */
        public Builder templateId(String templateId) {
            this.templateId = templateId;
            return this;
        }

        public ModifySQLCatalogProfileResponseBody build() {
            return new ModifySQLCatalogProfileResponseBody(this);
        } 

    } 

}
