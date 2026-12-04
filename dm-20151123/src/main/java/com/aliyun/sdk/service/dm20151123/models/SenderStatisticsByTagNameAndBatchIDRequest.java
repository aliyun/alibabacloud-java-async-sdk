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
 * {@link SenderStatisticsByTagNameAndBatchIDRequest} extends {@link RequestModel}
 *
 * <p>SenderStatisticsByTagNameAndBatchIDRequest</p>
 */
public class SenderStatisticsByTagNameAndBatchIDRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("AccountName")
    private String accountName;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("DedicatedIp")
    private String dedicatedIp;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("DedicatedIpPoolId")
    private String dedicatedIpPoolId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Domain")
    private String domain;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("EndTime")
    @com.aliyun.core.annotation.Validation(required = true)
    private String endTime;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Esp")
    private String esp;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("OwnerId")
    private Long ownerId;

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

    private SenderStatisticsByTagNameAndBatchIDRequest(Builder builder) {
        super(builder);
        this.accountName = builder.accountName;
        this.dedicatedIp = builder.dedicatedIp;
        this.dedicatedIpPoolId = builder.dedicatedIpPoolId;
        this.domain = builder.domain;
        this.endTime = builder.endTime;
        this.esp = builder.esp;
        this.ownerId = builder.ownerId;
        this.resourceOwnerAccount = builder.resourceOwnerAccount;
        this.resourceOwnerId = builder.resourceOwnerId;
        this.startTime = builder.startTime;
        this.tagName = builder.tagName;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static SenderStatisticsByTagNameAndBatchIDRequest create() {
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
     * @return domain
     */
    public String getDomain() {
        return this.domain;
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
     * @return ownerId
     */
    public Long getOwnerId() {
        return this.ownerId;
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

    public static final class Builder extends Request.Builder<SenderStatisticsByTagNameAndBatchIDRequest, Builder> {
        private String accountName; 
        private String dedicatedIp; 
        private String dedicatedIpPoolId; 
        private String domain; 
        private String endTime; 
        private String esp; 
        private Long ownerId; 
        private String resourceOwnerAccount; 
        private Long resourceOwnerId; 
        private String startTime; 
        private String tagName; 

        private Builder() {
            super();
        } 

        private Builder(SenderStatisticsByTagNameAndBatchIDRequest request) {
            super(request);
            this.accountName = request.accountName;
            this.dedicatedIp = request.dedicatedIp;
            this.dedicatedIpPoolId = request.dedicatedIpPoolId;
            this.domain = request.domain;
            this.endTime = request.endTime;
            this.esp = request.esp;
            this.ownerId = request.ownerId;
            this.resourceOwnerAccount = request.resourceOwnerAccount;
            this.resourceOwnerId = request.resourceOwnerId;
            this.startTime = request.startTime;
            this.tagName = request.tagName;
        } 

        /**
         * <p>The sender address. If you do not specify this parameter, all addresses are included.</p>
         * 
         * <strong>example:</strong>
         * <p>xxx</p>
         */
        public Builder accountName(String accountName) {
            this.putQueryParameter("AccountName", accountName);
            this.accountName = accountName;
            return this;
        }

        /**
         * <p>For users with dedicated IP addresses, the dedicated IP address for which you want to query data. If you do not specify this parameter, data for all dedicated IP addresses is queried.</p>
         * 
         * <strong>example:</strong>
         * <p>xxx.xxx.xxx.xxx</p>
         */
        public Builder dedicatedIp(String dedicatedIp) {
            this.putQueryParameter("DedicatedIp", dedicatedIp);
            this.dedicatedIp = dedicatedIp;
            return this;
        }

        /**
         * <p>For users with dedicated IP addresses, the ID of the dedicated IP pool for which you want to query data. If you do not specify this parameter, data for all dedicated IP pools is queried.</p>
         * 
         * <strong>example:</strong>
         * <p>xxx</p>
         */
        public Builder dedicatedIpPoolId(String dedicatedIpPoolId) {
            this.putQueryParameter("DedicatedIpPoolId", dedicatedIpPoolId);
            this.dedicatedIpPoolId = dedicatedIpPoolId;
            return this;
        }

        /**
         * <p>The sender domain name.</p>
         * 
         * <strong>example:</strong>
         * <p>dmdomain.com</p>
         */
        public Builder domain(String domain) {
            this.putQueryParameter("Domain", domain);
            this.domain = domain;
            return this;
        }

        /**
         * <p>The end time. The time span between the start time and the end time cannot exceed 31 days. Format: yyyy-MM-dd.</p>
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
         * <p>For users with dedicated IP addresses, the email service provider (ESP) for which you want to query data. Valid values:</p>
         * <ul>
         * <li>gmail.com</li>
         * <li>yahoo.com</li>
         * <li>outlook.com</li>
         * <li>icloud.com</li>
         * <li>others: data for ESPs other than the preceding ones.</li>
         * </ul>
         * <p>If you do not specify this parameter, data for all ESPs is queried.</p>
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
         * OwnerId.
         */
        public Builder ownerId(Long ownerId) {
            this.putQueryParameter("OwnerId", ownerId);
            this.ownerId = ownerId;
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
         * <p>The start time. The time cannot be more than 90 days in the past. Format: yyyy-MM-dd.</p>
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
         * <p>The email tag. If you do not specify this parameter, all tags are included.</p>
         * 
         * <strong>example:</strong>
         * <p>xxx</p>
         */
        public Builder tagName(String tagName) {
            this.putQueryParameter("TagName", tagName);
            this.tagName = tagName;
            return this;
        }

        @Override
        public SenderStatisticsByTagNameAndBatchIDRequest build() {
            return new SenderStatisticsByTagNameAndBatchIDRequest(this);
        } 

    } 

}
