// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.rdsai20250507.models;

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
 * {@link ChatMessagesTaskStopRequest} extends {@link RequestModel}
 *
 * <p>ChatMessagesTaskStopRequest</p>
 */
public class ChatMessagesTaskStopRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("FlowId")
    private String flowId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ScheduleId")
    private String scheduleId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("TaskId")
    private String taskId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("WorkspaceId")
    private String workspaceId;

    private ChatMessagesTaskStopRequest(Builder builder) {
        super(builder);
        this.flowId = builder.flowId;
        this.scheduleId = builder.scheduleId;
        this.taskId = builder.taskId;
        this.workspaceId = builder.workspaceId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ChatMessagesTaskStopRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return flowId
     */
    public String getFlowId() {
        return this.flowId;
    }

    /**
     * @return scheduleId
     */
    public String getScheduleId() {
        return this.scheduleId;
    }

    /**
     * @return taskId
     */
    public String getTaskId() {
        return this.taskId;
    }

    /**
     * @return workspaceId
     */
    public String getWorkspaceId() {
        return this.workspaceId;
    }

    public static final class Builder extends Request.Builder<ChatMessagesTaskStopRequest, Builder> {
        private String flowId; 
        private String scheduleId; 
        private String taskId; 
        private String workspaceId; 

        private Builder() {
            super();
        } 

        private Builder(ChatMessagesTaskStopRequest request) {
            super(request);
            this.flowId = request.flowId;
            this.scheduleId = request.scheduleId;
            this.taskId = request.taskId;
            this.workspaceId = request.workspaceId;
        } 

        /**
         * <p>The ID of the connection flow bound to the scheduled task. Pass this parameter together with ScheduleId when accessing the session of a scheduled task run.</p>
         * 
         * <strong>example:</strong>
         * <p>flow-0bf1640de8714271a2d5</p>
         */
        public Builder flowId(String flowId) {
            this.putQueryParameter("FlowId", flowId);
            this.flowId = flowId;
            return this;
        }

        /**
         * <p>The UUID of the scheduled task. Pass this parameter together with FlowId when accessing the session of a scheduled task run.</p>
         * 
         * <strong>example:</strong>
         * <p>68c91a09-59e0-4050-b477-5188653c82d4</p>
         */
        public Builder scheduleId(String scheduleId) {
            this.putQueryParameter("ScheduleId", scheduleId);
            this.scheduleId = scheduleId;
            return this;
        }

        /**
         * <p>The unique identifier of the task.</p>
         * 
         * <strong>example:</strong>
         * <p>09a81048-0528-4de5-9dbd-12c8a12b****</p>
         */
        public Builder taskId(String taskId) {
            this.putQueryParameter("TaskId", taskId);
            this.taskId = taskId;
            return this;
        }

        /**
         * <p>The ContextDB workspace ID.</p>
         * 
         * <strong>example:</strong>
         * <p>00000000-0000-4000-8000-000000000001</p>
         */
        public Builder workspaceId(String workspaceId) {
            this.putQueryParameter("WorkspaceId", workspaceId);
            this.workspaceId = workspaceId;
            return this;
        }

        @Override
        public ChatMessagesTaskStopRequest build() {
            return new ChatMessagesTaskStopRequest(this);
        } 

    } 

}
