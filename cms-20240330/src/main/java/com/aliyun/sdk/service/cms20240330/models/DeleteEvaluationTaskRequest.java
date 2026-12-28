// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.cms20240330.models;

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
 * {@link DeleteEvaluationTaskRequest} extends {@link RequestModel}
 *
 * <p>DeleteEvaluationTaskRequest</p>
 */
public class DeleteEvaluationTaskRequest extends Request {
    @com.aliyun.core.annotation.Path
    @com.aliyun.core.annotation.NameInMap("workspace")
    private String workspace;

    @com.aliyun.core.annotation.Path
    @com.aliyun.core.annotation.NameInMap("taskId")
    private String taskId;

    private DeleteEvaluationTaskRequest(Builder builder) {
        super(builder);
        this.workspace = builder.workspace;
        this.taskId = builder.taskId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DeleteEvaluationTaskRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return workspace
     */
    public String getWorkspace() {
        return this.workspace;
    }

    /**
     * @return taskId
     */
    public String getTaskId() {
        return this.taskId;
    }

    public static final class Builder extends Request.Builder<DeleteEvaluationTaskRequest, Builder> {
        private String workspace; 
        private String taskId; 

        private Builder() {
            super();
        } 

        private Builder(DeleteEvaluationTaskRequest request) {
            super(request);
            this.workspace = request.workspace;
            this.taskId = request.taskId;
        } 

        /**
         * <p>The name of the CloudMonitor workspace to which the evaluation task belongs.</p>
         * 
         * <strong>example:</strong>
         * <p>workspace-test-001</p>
         */
        public Builder workspace(String workspace) {
            this.putPathParameter("workspace", workspace);
            this.workspace = workspace;
            return this;
        }

        /**
         * <p>The ID of the evaluation task to delete. You can view the ID in the evaluation task list.</p>
         * 
         * <strong>example:</strong>
         * <p>demo-task-27b495e163a80c2df7be4951638acdfb</p>
         */
        public Builder taskId(String taskId) {
            this.putPathParameter("taskId", taskId);
            this.taskId = taskId;
            return this;
        }

        @Override
        public DeleteEvaluationTaskRequest build() {
            return new DeleteEvaluationTaskRequest(this);
        } 

    } 

}
