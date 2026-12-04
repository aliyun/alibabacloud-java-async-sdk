// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.dm20151123.models;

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
 * {@link GetTrackListByMailFromAndTagNameRequest} extends {@link RequestModel}
 *
 * <p>GetTrackListByMailFromAndTagNameRequest</p>
 */
public class GetTrackListByMailFromAndTagNameRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("AccountName")
    private String accountName;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ConfigSetId")
    private String configSetId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("DedicatedIp")
    private String dedicatedIp;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("DedicatedIpPoolId")
    private String dedicatedIpPoolId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("EndTime")
    @com.aliyun.core.annotation.Validation(required = true)
    private String endTime;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Esp")
    private String esp;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Offset")
    private String offset;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("OffsetCreateTime")
    private String offsetCreateTime;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("OffsetCreateTimeDesc")
    private String offsetCreateTimeDesc;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("OwnerId")
    private Long ownerId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("PageNumber")
    private String pageNumber;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("PageSize")
    private String pageSize;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ResourceOwnerAccount")
    private String resourceOwnerAccount;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ResourceOwnerId")
    private Long resourceOwnerId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("StartTime")
    @com.aliyun.core.annotation.Validation(required = true)
    private String startTime;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("TagName")
    private String tagName;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Total")
    private String total;

    private GetTrackListByMailFromAndTagNameRequest(Builder builder) {
        super(builder);
        this.accountName = builder.accountName;
        this.configSetId = builder.configSetId;
        this.dedicatedIp = builder.dedicatedIp;
        this.dedicatedIpPoolId = builder.dedicatedIpPoolId;
        this.endTime = builder.endTime;
        this.esp = builder.esp;
        this.offset = builder.offset;
        this.offsetCreateTime = builder.offsetCreateTime;
        this.offsetCreateTimeDesc = builder.offsetCreateTimeDesc;
        this.ownerId = builder.ownerId;
        this.pageNumber = builder.pageNumber;
        this.pageSize = builder.pageSize;
        this.resourceOwnerAccount = builder.resourceOwnerAccount;
        this.resourceOwnerId = builder.resourceOwnerId;
        this.startTime = builder.startTime;
        this.tagName = builder.tagName;
        this.total = builder.total;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetTrackListByMailFromAndTagNameRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return accountName
     */
    public String getAccountName() {
        return this.accountName;
    }

    /**
     * @return configSetId
     */
    public String getConfigSetId() {
        return this.configSetId;
    }

    /**
     * @return dedicatedIp
     */
    public String getDedicatedIp() {
        return this.dedicatedIp;
    }

    /**
     * @return dedicatedIpPoolId
     */
    public String getDedicatedIpPoolId() {
        return this.dedicatedIpPoolId;
    }

    /**
     * @return endTime
     */
    public String getEndTime() {
        return this.endTime;
    }

    /**
     * @return esp
     */
    public String getEsp() {
        return this.esp;
    }

    /**
     * @return offset
     */
    public String getOffset() {
        return this.offset;
    }

    /**
     * @return offsetCreateTime
     */
    public String getOffsetCreateTime() {
        return this.offsetCreateTime;
    }

    /**
     * @return offsetCreateTimeDesc
     */
    public String getOffsetCreateTimeDesc() {
        return this.offsetCreateTimeDesc;
    }

    /**
     * @return ownerId
     */
    public Long getOwnerId() {
        return this.ownerId;
    }

    /**
     * @return pageNumber
     */
    public String getPageNumber() {
        return this.pageNumber;
    }

    /**
     * @return pageSize
     */
    public String getPageSize() {
        return this.pageSize;
    }

    /**
     * @return resourceOwnerAccount
     */
    public String getResourceOwnerAccount() {
        return this.resourceOwnerAccount;
    }

    /**
     * @return resourceOwnerId
     */
    public Long getResourceOwnerId() {
        return this.resourceOwnerId;
    }

    /**
     * @return startTime
     */
    public String getStartTime() {
        return this.startTime;
    }

    /**
     * @return tagName
     */
    public String getTagName() {
        return this.tagName;
    }

    /**
     * @return total
     */
    public String getTotal() {
        return this.total;
    }

    public static final class Builder extends Request.Builder<GetTrackListByMailFromAndTagNameRequest, Builder> {
        private String accountName; 
        private String configSetId; 
        private String dedicatedIp; 
        private String dedicatedIpPoolId; 
        private String endTime; 
        private String esp; 
        private String offset; 
        private String offsetCreateTime; 
        private String offsetCreateTimeDesc; 
        private Long ownerId; 
        private String pageNumber; 
        private String pageSize; 
        private String resourceOwnerAccount; 
        private Long resourceOwnerId; 
        private String startTime; 
        private String tagName; 
        private String total; 

        private Builder() {
            super();
        } 

        private Builder(GetTrackListByMailFromAndTagNameRequest request) {
            super(request);
            this.accountName = request.accountName;
            this.configSetId = request.configSetId;
            this.dedicatedIp = request.dedicatedIp;
            this.dedicatedIpPoolId = request.dedicatedIpPoolId;
            this.endTime = request.endTime;
            this.esp = request.esp;
            this.offset = request.offset;
            this.offsetCreateTime = request.offsetCreateTime;
            this.offsetCreateTimeDesc = request.offsetCreateTimeDesc;
            this.ownerId = request.ownerId;
            this.pageNumber = request.pageNumber;
            this.pageSize = request.pageSize;
            this.resourceOwnerAccount = request.resourceOwnerAccount;
            this.resourceOwnerId = request.resourceOwnerId;
            this.startTime = request.startTime;
            this.tagName = request.tagName;
            this.total = request.total;
        } 

        /**
         * <p>The sender address.</p>
         * <blockquote>
         * <p>If you do not specify this parameter, all addresses are queried. If TagName is specified, this parameter cannot be empty.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p><a href="mailto:e-service@amegroups.cn">e-service@amegroups.cn</a></p>
         */
        public Builder accountName(String accountName) {
            this.putQueryParameter("AccountName", accountName);
            this.accountName = accountName;
            return this;
        }

        /**
         * <p>The ID of the configuration set.</p>
         * 
         * <strong>example:</strong>
         * <p>a3xxxfee-f95e-459c-a15e-fd5xxxxxx1ba</p>
         */
        public Builder configSetId(String configSetId) {
            this.putQueryParameter("ConfigSetId", configSetId);
            this.configSetId = configSetId;
            return this;
        }

        /**
         * <p>The dedicated IP address. For users with dedicated IP addresses, this parameter is used to query data for a specific dedicated IP address.</p>
         * <p>If you do not specify this parameter, all data is queried by default.</p>
         * 
         * <strong>example:</strong>
         * <p>115.124.21.89</p>
         */
        public Builder dedicatedIp(String dedicatedIp) {
            this.putQueryParameter("DedicatedIp", dedicatedIp);
            this.dedicatedIp = dedicatedIp;
            return this;
        }

        /**
         * <p>The ID of the dedicated IP pool. For users with dedicated IP addresses, this parameter is used to query data for a specific dedicated IP pool.</p>
         * <p>If you do not specify this parameter, all data is queried by default.</p>
         * 
         * <strong>example:</strong>
         * <p>55xxxcff-ff22-4c00-854b-8997xxxxxx3a</p>
         */
        public Builder dedicatedIpPoolId(String dedicatedIpPoolId) {
            this.putQueryParameter("DedicatedIpPoolId", dedicatedIpPoolId);
            this.dedicatedIpPoolId = dedicatedIpPoolId;
            return this;
        }

        /**
         * <p>The end time. The time span between the start time and the end time cannot exceed 15 days. Format: yyyy-MM-dd.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>2019-09-29</p>
         */
        public Builder endTime(String endTime) {
            this.putQueryParameter("EndTime", endTime);
            this.endTime = endTime;
            return this;
        }

        /**
         * <p>The Email Service Provider (ESP). For users with dedicated IP addresses, this parameter is used to query data for a specific ESP. Valid values:</p>
         * <ul>
         * <li>gmail.com</li>
         * <li>yahoo.com</li>
         * <li>outlook.com</li>
         * <li>icloud.com</li>
         * <li>others: Data of ESPs other than the preceding ones.</li>
         * </ul>
         * <p>If you do not specify this parameter, all data is queried by default.</p>
         * 
         * <strong>example:</strong>
         * <p>gmail.com</p>
         */
        public Builder esp(String esp) {
            this.putQueryParameter("Esp", esp);
            this.esp = esp;
            return this;
        }

        /**
         * <p><strong>[Deprecated]</strong> The value is 0 for the first query and fixed to 1 for subsequent queries. A value of 1 indicates a paging query in chronological order.</p>
         * 
         * <strong>example:</strong>
         * <p><strong>[Deprecated]</strong></p>
         */
        public Builder offset(String offset) {
            this.putQueryParameter("Offset", offset);
            this.offset = offset;
            return this;
        }

        /**
         * <p><strong>[Deprecated]</strong> Used for pagination. Do not set this parameter for the first query. For subsequent queries, set this parameter to the value of OffsetCreateTime in the previous response.</p>
         * 
         * <strong>example:</strong>
         * <p><strong>[Deprecated]</strong></p>
         */
        public Builder offsetCreateTime(String offsetCreateTime) {
            this.putQueryParameter("OffsetCreateTime", offsetCreateTime);
            this.offsetCreateTime = offsetCreateTime;
            return this;
        }

        /**
         * <p><strong>[Deprecated]</strong></p>
         * 
         * <strong>example:</strong>
         * <p><strong>[Deprecated]</strong></p>
         */
        public Builder offsetCreateTimeDesc(String offsetCreateTimeDesc) {
            this.putQueryParameter("OffsetCreateTimeDesc", offsetCreateTimeDesc);
            this.offsetCreateTimeDesc = offsetCreateTimeDesc;
            return this;
        }

        /**
         * OwnerId.
         */
        public Builder ownerId(Long ownerId) {
            this.putQueryParameter("OwnerId", ownerId);
            this.ownerId = ownerId;
            return this;
        }

        /**
         * <p>The current page number.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder pageNumber(String pageNumber) {
            this.putQueryParameter("PageNumber", pageNumber);
            this.pageNumber = pageNumber;
            return this;
        }

        /**
         * <p>The number of entries per page.</p>
         * 
         * <strong>example:</strong>
         * <p>10</p>
         */
        public Builder pageSize(String pageSize) {
            this.putQueryParameter("PageSize", pageSize);
            this.pageSize = pageSize;
            return this;
        }

        /**
         * ResourceOwnerAccount.
         */
        public Builder resourceOwnerAccount(String resourceOwnerAccount) {
            this.putQueryParameter("ResourceOwnerAccount", resourceOwnerAccount);
            this.resourceOwnerAccount = resourceOwnerAccount;
            return this;
        }

        /**
         * ResourceOwnerId.
         */
        public Builder resourceOwnerId(Long resourceOwnerId) {
            this.putQueryParameter("ResourceOwnerId", resourceOwnerId);
            this.resourceOwnerId = resourceOwnerId;
            return this;
        }

        /**
         * <p>The start time. The time cannot be earlier than 30 days ago. Format: yyyy-MM-dd.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>2019-09-29</p>
         */
        public Builder startTime(String startTime) {
            this.putQueryParameter("StartTime", startTime);
            this.startTime = startTime;
            return this;
        }

        /**
         * <p>The email tag. If you do not specify this parameter, all tags are queried.</p>
         * 
         * <strong>example:</strong>
         * <p>Subscription</p>
         */
        public Builder tagName(String tagName) {
            this.putQueryParameter("TagName", tagName);
            this.tagName = tagName;
            return this;
        }

        /**
         * <p><strong>[Deprecated]</strong></p>
         * 
         * <strong>example:</strong>
         * <p><strong>[Deprecated]</strong></p>
         */
        public Builder total(String total) {
            this.putQueryParameter("Total", total);
            this.total = total;
            return this;
        }

        @Override
        public GetTrackListByMailFromAndTagNameRequest build() {
            return new GetTrackListByMailFromAndTagNameRequest(this);
        } 

    } 

}
