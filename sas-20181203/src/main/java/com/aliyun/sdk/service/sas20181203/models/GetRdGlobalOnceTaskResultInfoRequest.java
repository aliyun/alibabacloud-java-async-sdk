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
 * {@link GetRdGlobalOnceTaskResultInfoRequest} extends {@link RequestModel}
 *
 * <p>GetRdGlobalOnceTaskResultInfoRequest</p>
 */
public class GetRdGlobalOnceTaskResultInfoRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("TaskName")
    @com.aliyun.core.annotation.Validation(required = true)
    private String taskName;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("TaskType")
    @com.aliyun.core.annotation.Validation(required = true)
    private String taskType;

    private GetRdGlobalOnceTaskResultInfoRequest(Builder builder) {
        super(builder);
        this.taskName = builder.taskName;
        this.taskType = builder.taskType;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetRdGlobalOnceTaskResultInfoRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return taskName
     */
    public String getTaskName() {
        return this.taskName;
    }

    /**
     * @return taskType
     */
    public String getTaskType() {
        return this.taskType;
    }

    public static final class Builder extends Request.Builder<GetRdGlobalOnceTaskResultInfoRequest, Builder> {
        private String taskName; 
        private String taskType; 

        private Builder() {
            super();
        } 

        private Builder(GetRdGlobalOnceTaskResultInfoRequest request) {
            super(request);
            this.taskName = request.taskName;
            this.taskType = request.taskType;
        } 

        /**
         * <p>The task name. This is the task name passed when the global task is initiated and is used to match the most recent root task record. Valid values:</p>
         * <ul>
         * <li><strong>RefreshAssets</strong>: Synchronize assets.</li>
         * <li><strong>CreateOrUpdateAssetGroup</strong>: Create or update an asset group.</li>
         * <li><strong>DeleteGroup</strong>: Delete a group.</li>
         * <li><strong>ModifyAssetImportant</strong>: Modify asset importance.</li>
         * <li><strong>ModifyTagWithUuid</strong>: Modify asset tags.</li>
         * <li><strong>DeleteTagWithUuid</strong>: Delete asset tags.</li>
         * <li><strong>ModifyPushAllTask</strong>: Deliver a plug-in task.
         * Other names are passed through as one-time task names.</li>
         * </ul>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>RefreshAssets</p>
         */
        public Builder taskName(String taskName) {
            this.putQueryParameter("TaskName", taskName);
            this.taskName = taskName;
            return this;
        }

        /**
         * <p>The task type. Only <strong>RESOURCE_DIRECTORY_JOB</strong> (global task for a resource directory) is supported. Other values return an invalid parameter error.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>RESOURCE_DIRECTORY_JOB</p>
         */
        public Builder taskType(String taskType) {
            this.putQueryParameter("TaskType", taskType);
            this.taskType = taskType;
            return this;
        }

        @Override
        public GetRdGlobalOnceTaskResultInfoRequest build() {
            return new GetRdGlobalOnceTaskResultInfoRequest(this);
        } 

    } 

}
