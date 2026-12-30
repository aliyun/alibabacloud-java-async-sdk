// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.adb20211201.models;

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
 * {@link GetOperatorTaskRequest} extends {@link RequestModel}
 *
 * <p>GetOperatorTaskRequest</p>
 */
public class GetOperatorTaskRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("DBClusterId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String DBClusterId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("IncludeData")
    private Boolean includeData;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ItemIds")
    private String itemIds;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("TaskId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String taskId;

    private GetOperatorTaskRequest(Builder builder) {
        super(builder);
        this.DBClusterId = builder.DBClusterId;
        this.includeData = builder.includeData;
        this.itemIds = builder.itemIds;
        this.taskId = builder.taskId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetOperatorTaskRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return DBClusterId
     */
    public String getDBClusterId() {
        return this.DBClusterId;
    }

    /**
     * @return includeData
     */
    public Boolean getIncludeData() {
        return this.includeData;
    }

    /**
     * @return itemIds
     */
    public String getItemIds() {
        return this.itemIds;
    }

    /**
     * @return taskId
     */
    public String getTaskId() {
        return this.taskId;
    }

    public static final class Builder extends Request.Builder<GetOperatorTaskRequest, Builder> {
        private String DBClusterId; 
        private Boolean includeData; 
        private String itemIds; 
        private String taskId; 

        private Builder() {
            super();
        } 

        private Builder(GetOperatorTaskRequest request) {
            super(request);
            this.DBClusterId = request.DBClusterId;
            this.includeData = request.includeData;
            this.itemIds = request.itemIds;
            this.taskId = request.taskId;
        } 

        /**
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>am-bp19aaaaaa****</p>
         */
        public Builder DBClusterId(String DBClusterId) {
            this.putQueryParameter("DBClusterId", DBClusterId);
            this.DBClusterId = DBClusterId;
            return this;
        }

        /**
         * IncludeData.
         */
        public Builder includeData(Boolean includeData) {
            this.putQueryParameter("IncludeData", includeData);
            this.includeData = includeData;
            return this;
        }

        /**
         * ItemIds.
         */
        public Builder itemIds(String itemIds) {
            this.putQueryParameter("ItemIds", itemIds);
            this.itemIds = itemIds;
            return this;
        }

        /**
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>op_9f1c2b3a4d5e6f708192a3b4c5d6e7f8</p>
         */
        public Builder taskId(String taskId) {
            this.putQueryParameter("TaskId", taskId);
            this.taskId = taskId;
            return this;
        }

        @Override
        public GetOperatorTaskRequest build() {
            return new GetOperatorTaskRequest(this);
        } 

    } 

}
