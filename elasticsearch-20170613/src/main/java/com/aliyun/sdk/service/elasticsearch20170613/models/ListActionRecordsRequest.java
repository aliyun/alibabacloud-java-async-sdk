// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.elasticsearch20170613.models;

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
 * {@link ListActionRecordsRequest} extends {@link RequestModel}
 *
 * <p>ListActionRecordsRequest</p>
 */
public class ListActionRecordsRequest extends Request {
    @com.aliyun.core.annotation.Path
    @com.aliyun.core.annotation.NameInMap("InstanceId")
    private String instanceId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("actionNames")
    private String actionNames;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("endTime")
    private Long endTime;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("filter")
    private String filter;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("page")
    private Integer page;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("requestId")
    private String requestId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("size")
    private Integer size;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("startTime")
    private Long startTime;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("userId")
    private String userId;

    private ListActionRecordsRequest(Builder builder) {
        super(builder);
        this.instanceId = builder.instanceId;
        this.actionNames = builder.actionNames;
        this.endTime = builder.endTime;
        this.filter = builder.filter;
        this.page = builder.page;
        this.requestId = builder.requestId;
        this.size = builder.size;
        this.startTime = builder.startTime;
        this.userId = builder.userId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ListActionRecordsRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return instanceId
     */
    public String getInstanceId() {
        return this.instanceId;
    }

    /**
     * @return actionNames
     */
    public String getActionNames() {
        return this.actionNames;
    }

    /**
     * @return endTime
     */
    public Long getEndTime() {
        return this.endTime;
    }

    /**
     * @return filter
     */
    public String getFilter() {
        return this.filter;
    }

    /**
     * @return page
     */
    public Integer getPage() {
        return this.page;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    /**
     * @return size
     */
    public Integer getSize() {
        return this.size;
    }

    /**
     * @return startTime
     */
    public Long getStartTime() {
        return this.startTime;
    }

    /**
     * @return userId
     */
    public String getUserId() {
        return this.userId;
    }

    public static final class Builder extends Request.Builder<ListActionRecordsRequest, Builder> {
        private String instanceId; 
        private String actionNames; 
        private Long endTime; 
        private String filter; 
        private Integer page; 
        private String requestId; 
        private Integer size; 
        private Long startTime; 
        private String userId; 

        private Builder() {
            super();
        } 

        private Builder(ListActionRecordsRequest request) {
            super(request);
            this.instanceId = request.instanceId;
            this.actionNames = request.actionNames;
            this.endTime = request.endTime;
            this.filter = request.filter;
            this.page = request.page;
            this.requestId = request.requestId;
            this.size = request.size;
            this.startTime = request.startTime;
            this.userId = request.userId;
        } 

        /**
         * <p>A short description of struct</p>
         * 
         * <strong>example:</strong>
         * <p>es-cn-nif24adwc0082****</p>
         */
        public Builder instanceId(String instanceId) {
            this.putPathParameter("InstanceId", instanceId);
            this.instanceId = instanceId;
            return this;
        }

        /**
         * <p>Filters records by the names of change operations. Separate multiple names with commas.</p>
         * 
         * <strong>example:</strong>
         * <p>RestartInstance</p>
         */
        public Builder actionNames(String actionNames) {
            this.putQueryParameter("actionNames", actionNames);
            this.actionNames = actionNames;
            return this;
        }

        /**
         * <p>The upper bound of the change start time for the query. The value is a UNIX timestamp in milliseconds. If you do not specify this parameter, the current time is used.</p>
         * 
         * <strong>example:</strong>
         * <p>1767312000000</p>
         */
        public Builder endTime(Long endTime) {
            this.putQueryParameter("endTime", endTime);
            this.endTime = endTime;
            return this;
        }

        /**
         * <p>The display type of change records. Default value: ACTION_RECORD.</p>
         * 
         * <strong>example:</strong>
         * <p>ACTION_RECORD</p>
         */
        public Builder filter(String filter) {
            this.putQueryParameter("filter", filter);
            this.filter = filter;
            return this;
        }

        /**
         * <p>The page number.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder page(Integer page) {
            this.putQueryParameter("page", page);
            this.page = page;
            return this;
        }

        /**
         * <p>Filters records by the ID of the request that triggered the change.</p>
         * 
         * <strong>example:</strong>
         * <p>request-123</p>
         */
        public Builder requestId(String requestId) {
            this.putQueryParameter("requestId", requestId);
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>The number of records returned per page.</p>
         * 
         * <strong>example:</strong>
         * <p>10</p>
         */
        public Builder size(Integer size) {
            this.putQueryParameter("size", size);
            this.size = size;
            return this;
        }

        /**
         * <p>The lower bound of the change start time for the query. The value is a UNIX timestamp in milliseconds.</p>
         * 
         * <strong>example:</strong>
         * <p>1767225600000</p>
         */
        public Builder startTime(Long startTime) {
            this.putQueryParameter("startTime", startTime);
            this.startTime = startTime;
            return this;
        }

        /**
         * <p>Filters records by the ID of the user that triggered the change.</p>
         * 
         * <strong>example:</strong>
         * <p>user-123</p>
         */
        public Builder userId(String userId) {
            this.putQueryParameter("userId", userId);
            this.userId = userId;
            return this;
        }

        @Override
        public ListActionRecordsRequest build() {
            return new ListActionRecordsRequest(this);
        } 

    } 

}
