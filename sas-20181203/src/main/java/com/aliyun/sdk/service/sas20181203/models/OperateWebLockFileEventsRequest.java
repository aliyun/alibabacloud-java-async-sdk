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
 * {@link OperateWebLockFileEventsRequest} extends {@link RequestModel}
 *
 * <p>OperateWebLockFileEventsRequest</p>
 */
public class OperateWebLockFileEventsRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("DealAll")
    @com.aliyun.core.annotation.Validation(required = true)
    private Integer dealAll;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("EventIds")
    @com.aliyun.core.annotation.Validation(required = true)
    private java.util.List<Long> eventIds;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("OperationCode")
    @com.aliyun.core.annotation.Validation(required = true)
    private String operationCode;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ResourceDirectoryAccountId")
    private Long resourceDirectoryAccountId;

    private OperateWebLockFileEventsRequest(Builder builder) {
        super(builder);
        this.dealAll = builder.dealAll;
        this.eventIds = builder.eventIds;
        this.operationCode = builder.operationCode;
        this.resourceDirectoryAccountId = builder.resourceDirectoryAccountId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static OperateWebLockFileEventsRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return dealAll
     */
    public Integer getDealAll() {
        return this.dealAll;
    }

    /**
     * @return eventIds
     */
    public java.util.List<Long> getEventIds() {
        return this.eventIds;
    }

    /**
     * @return operationCode
     */
    public String getOperationCode() {
        return this.operationCode;
    }

    /**
     * @return resourceDirectoryAccountId
     */
    public Long getResourceDirectoryAccountId() {
        return this.resourceDirectoryAccountId;
    }

    public static final class Builder extends Request.Builder<OperateWebLockFileEventsRequest, Builder> {
        private Integer dealAll; 
        private java.util.List<Long> eventIds; 
        private String operationCode; 
        private Long resourceDirectoryAccountId; 

        private Builder() {
            super();
        } 

        private Builder(OperateWebLockFileEventsRequest request) {
            super(request);
            this.dealAll = request.dealAll;
            this.eventIds = request.eventIds;
            this.operationCode = request.operationCode;
            this.resourceDirectoryAccountId = request.resourceDirectoryAccountId;
        } 

        /**
         * <p>Specifies whether to process all events. Valid values:</p>
         * <ul>
         * <li><strong>1</strong>: Yes.</li>
         * <li><strong>0</strong>: No.</li>
         * </ul>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder dealAll(Integer dealAll) {
            this.putQueryParameter("DealAll", dealAll);
            this.dealAll = dealAll;
            return this;
        }

        /**
         * <p>The list of alert event IDs.</p>
         * <p>This parameter is required.</p>
         */
        public Builder eventIds(java.util.List<Long> eventIds) {
            this.putQueryParameter("EventIds", eventIds);
            this.eventIds = eventIds;
            return this;
        }

        /**
         * <p>Specifies the processing method for the alert event. Valid values:</p>
         * <ul>
         * <li><strong>mark_mis_info</strong>: Marks the event as a false positive.</li>
         * <li><strong>rm_mark_mis_info</strong>: Unmarks the false positive.</li>
         * <li><strong>offline_handled</strong>: Indicates that the event is processed offline.</li>
         * <li><strong>whitelist</strong>: Adds the event to the whitelist.</li>
         * <li><strong>rm_whitelist</strong>: Removes the event from the whitelist.</li>
         * </ul>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>whitelist</p>
         */
        public Builder operationCode(String operationCode) {
            this.putQueryParameter("OperationCode", operationCode);
            this.operationCode = operationCode;
            return this;
        }

        /**
         * <p>The ID of the Resource Directory member account (Alibaba Cloud account).</p>
         * <blockquote>
         * <p>You can call the <a href="~~DescribeMonitorAccounts~~">DescribeMonitorAccounts</a> operation to obtain this parameter.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>127608589417****</p>
         */
        public Builder resourceDirectoryAccountId(Long resourceDirectoryAccountId) {
            this.putQueryParameter("ResourceDirectoryAccountId", resourceDirectoryAccountId);
            this.resourceDirectoryAccountId = resourceDirectoryAccountId;
            return this;
        }

        @Override
        public OperateWebLockFileEventsRequest build() {
            return new OperateWebLockFileEventsRequest(this);
        } 

    } 

}
