// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.sgw20180511.models;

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
 * {@link ListAlertEventsRequest} extends {@link RequestModel}
 *
 * <p>ListAlertEventsRequest</p>
 */
public class ListAlertEventsRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("FirstTriggerTimestampEndTime")
    private Long firstTriggerTimestampEndTime;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("FirstTriggerTimestampStartTime")
    private Long firstTriggerTimestampStartTime;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("GatewayId")
    private String gatewayId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("GatewayRegionId")
    private String gatewayRegionId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("PageNumber")
    private Integer pageNumber;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("PageSize")
    private Integer pageSize;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("SecurityToken")
    private String securityToken;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ShareIndexId")
    private String shareIndexId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Status")
    private String status;

    private ListAlertEventsRequest(Builder builder) {
        super(builder);
        this.firstTriggerTimestampEndTime = builder.firstTriggerTimestampEndTime;
        this.firstTriggerTimestampStartTime = builder.firstTriggerTimestampStartTime;
        this.gatewayId = builder.gatewayId;
        this.gatewayRegionId = builder.gatewayRegionId;
        this.pageNumber = builder.pageNumber;
        this.pageSize = builder.pageSize;
        this.securityToken = builder.securityToken;
        this.shareIndexId = builder.shareIndexId;
        this.status = builder.status;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ListAlertEventsRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return firstTriggerTimestampEndTime
     */
    public Long getFirstTriggerTimestampEndTime() {
        return this.firstTriggerTimestampEndTime;
    }

    /**
     * @return firstTriggerTimestampStartTime
     */
    public Long getFirstTriggerTimestampStartTime() {
        return this.firstTriggerTimestampStartTime;
    }

    /**
     * @return gatewayId
     */
    public String getGatewayId() {
        return this.gatewayId;
    }

    /**
     * @return gatewayRegionId
     */
    public String getGatewayRegionId() {
        return this.gatewayRegionId;
    }

    /**
     * @return pageNumber
     */
    public Integer getPageNumber() {
        return this.pageNumber;
    }

    /**
     * @return pageSize
     */
    public Integer getPageSize() {
        return this.pageSize;
    }

    /**
     * @return securityToken
     */
    public String getSecurityToken() {
        return this.securityToken;
    }

    /**
     * @return shareIndexId
     */
    public String getShareIndexId() {
        return this.shareIndexId;
    }

    /**
     * @return status
     */
    public String getStatus() {
        return this.status;
    }

    public static final class Builder extends Request.Builder<ListAlertEventsRequest, Builder> {
        private Long firstTriggerTimestampEndTime; 
        private Long firstTriggerTimestampStartTime; 
        private String gatewayId; 
        private String gatewayRegionId; 
        private Integer pageNumber; 
        private Integer pageSize; 
        private String securityToken; 
        private String shareIndexId; 
        private String status; 

        private Builder() {
            super();
        } 

        private Builder(ListAlertEventsRequest request) {
            super(request);
            this.firstTriggerTimestampEndTime = request.firstTriggerTimestampEndTime;
            this.firstTriggerTimestampStartTime = request.firstTriggerTimestampStartTime;
            this.gatewayId = request.gatewayId;
            this.gatewayRegionId = request.gatewayRegionId;
            this.pageNumber = request.pageNumber;
            this.pageSize = request.pageSize;
            this.securityToken = request.securityToken;
            this.shareIndexId = request.shareIndexId;
            this.status = request.status;
        } 

        /**
         * <p>The end timestamp.</p>
         * 
         * <strong>example:</strong>
         * <p>1761570323090</p>
         */
        public Builder firstTriggerTimestampEndTime(Long firstTriggerTimestampEndTime) {
            this.putQueryParameter("FirstTriggerTimestampEndTime", firstTriggerTimestampEndTime);
            this.firstTriggerTimestampEndTime = firstTriggerTimestampEndTime;
            return this;
        }

        /**
         * <p>The start timestamp.</p>
         * 
         * <strong>example:</strong>
         * <p>1761559501337</p>
         */
        public Builder firstTriggerTimestampStartTime(Long firstTriggerTimestampStartTime) {
            this.putQueryParameter("FirstTriggerTimestampStartTime", firstTriggerTimestampStartTime);
            this.firstTriggerTimestampStartTime = firstTriggerTimestampStartTime;
            return this;
        }

        /**
         * <p>The gateway ID.</p>
         * 
         * <strong>example:</strong>
         * <p>gw-000eg44nmxbsfwbvq***</p>
         */
        public Builder gatewayId(String gatewayId) {
            this.putQueryParameter("GatewayId", gatewayId);
            this.gatewayId = gatewayId;
            return this;
        }

        /**
         * <p>The region ID of the gateway.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-shanghai</p>
         */
        public Builder gatewayRegionId(String gatewayRegionId) {
            this.putQueryParameter("GatewayRegionId", gatewayRegionId);
            this.gatewayRegionId = gatewayRegionId;
            return this;
        }

        /**
         * <p>The page number of the gateway list.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder pageNumber(Integer pageNumber) {
            this.putQueryParameter("PageNumber", pageNumber);
            this.pageNumber = pageNumber;
            return this;
        }

        /**
         * <p>The number of entries per page in the gateway list.</p>
         * 
         * <strong>example:</strong>
         * <p>10</p>
         */
        public Builder pageSize(Integer pageSize) {
            this.putQueryParameter("PageSize", pageSize);
            this.pageSize = pageSize;
            return this;
        }

        /**
         * SecurityToken.
         */
        public Builder securityToken(String securityToken) {
            this.putQueryParameter("SecurityToken", securityToken);
            this.securityToken = securityToken;
            return this;
        }

        /**
         * <p>The share name.</p>
         * 
         * <strong>example:</strong>
         * <p>nfs_share</p>
         */
        public Builder shareIndexId(String shareIndexId) {
            this.putQueryParameter("ShareIndexId", shareIndexId);
            this.shareIndexId = shareIndexId;
            return this;
        }

        /**
         * <p>The status of the alert events to list. Valid values:</p>
         * <ul>
         * <li><strong>alerting</strong>: Lists only active alert events.</li>
         * <li>Empty: Lists all alert events.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>alerting</p>
         */
        public Builder status(String status) {
            this.putQueryParameter("Status", status);
            this.status = status;
            return this;
        }

        @Override
        public ListAlertEventsRequest build() {
            return new ListAlertEventsRequest(this);
        } 

    } 

}
