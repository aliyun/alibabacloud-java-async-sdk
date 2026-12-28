// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.sas20181203.models;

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
 * {@link FinishGuidTaskRequest} extends {@link RequestModel}
 *
 * <p>FinishGuidTaskRequest</p>
 */
public class FinishGuidTaskRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ResourceDirectoryAccountId")
    private Long resourceDirectoryAccountId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("TaskTypeName")
    @com.aliyun.core.annotation.Validation(required = true)
    private String taskTypeName;

    private FinishGuidTaskRequest(Builder builder) {
        super(builder);
        this.resourceDirectoryAccountId = builder.resourceDirectoryAccountId;
        this.taskTypeName = builder.taskTypeName;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static FinishGuidTaskRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return resourceDirectoryAccountId
     */
    public Long getResourceDirectoryAccountId() {
        return this.resourceDirectoryAccountId;
    }

    /**
     * @return taskTypeName
     */
    public String getTaskTypeName() {
        return this.taskTypeName;
    }

    public static final class Builder extends Request.Builder<FinishGuidTaskRequest, Builder> {
        private Long resourceDirectoryAccountId; 
        private String taskTypeName; 

        private Builder() {
            super();
        } 

        private Builder(FinishGuidTaskRequest request) {
            super(request);
            this.resourceDirectoryAccountId = request.resourceDirectoryAccountId;
            this.taskTypeName = request.taskTypeName;
        } 

        /**
         * <p>The ID of the member accounts in the resource folder, which is an Alibaba Cloud account. You can invoke the <a href="~~DescribeMonitorAccounts~~">DescribeMonitorAccounts</a> operation to obtain this parameter.</p>
         * 
         * <strong>example:</strong>
         * <p>127608589417****</p>
         */
        public Builder resourceDirectoryAccountId(Long resourceDirectoryAccountId) {
            this.putQueryParameter("ResourceDirectoryAccountId", resourceDirectoryAccountId);
            this.resourceDirectoryAccountId = resourceDirectoryAccountId;
            return this;
        }

        /**
         * <p>The name of the task type.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>guide_sub_task_config_add_collection</p>
         */
        public Builder taskTypeName(String taskTypeName) {
            this.putQueryParameter("TaskTypeName", taskTypeName);
            this.taskTypeName = taskTypeName;
            return this;
        }

        @Override
        public FinishGuidTaskRequest build() {
            return new FinishGuidTaskRequest(this);
        } 

    } 

}
