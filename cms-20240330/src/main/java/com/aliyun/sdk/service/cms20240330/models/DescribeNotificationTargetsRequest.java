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
 * {@link DescribeNotificationTargetsRequest} extends {@link RequestModel}
 *
 * <p>DescribeNotificationTargetsRequest</p>
 */
public class DescribeNotificationTargetsRequest extends Request {
    @com.aliyun.core.annotation.Host
    @com.aliyun.core.annotation.NameInMap("RegionId")
    private String regionId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("address")
    private String address;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("channelType")
    private String channelType;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("maxResults")
    private Integer maxResults;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("name")
    private String name;

    private DescribeNotificationTargetsRequest(Builder builder) {
        super(builder);
        this.regionId = builder.regionId;
        this.address = builder.address;
        this.channelType = builder.channelType;
        this.maxResults = builder.maxResults;
        this.name = builder.name;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DescribeNotificationTargetsRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return regionId
     */
    public String getRegionId() {
        return this.regionId;
    }

    /**
     * @return address
     */
    public String getAddress() {
        return this.address;
    }

    /**
     * @return channelType
     */
    public String getChannelType() {
        return this.channelType;
    }

    /**
     * @return maxResults
     */
    public Integer getMaxResults() {
        return this.maxResults;
    }

    /**
     * @return name
     */
    public String getName() {
        return this.name;
    }

    public static final class Builder extends Request.Builder<DescribeNotificationTargetsRequest, Builder> {
        private String regionId; 
        private String address; 
        private String channelType; 
        private Integer maxResults; 
        private String name; 

        private Builder() {
            super();
        } 

        private Builder(DescribeNotificationTargetsRequest request) {
            super(request);
            this.regionId = request.regionId;
            this.address = request.address;
            this.channelType = request.channelType;
            this.maxResults = request.maxResults;
            this.name = request.name;
        } 

        /**
         * RegionId.
         */
        public Builder regionId(String regionId) {
            this.putHostParameter("RegionId", regionId);
            this.regionId = regionId;
            return this;
        }

        /**
         * <p>The channel address used to filter notification targets. When an address is provided, <code>channelType</code> must also be specified. Email channels use email addresses, SMS and call channels use phone numbers, and webhook channels use webhook URLs.</p>
         * 
         * <strong>example:</strong>
         * <p><a href="mailto:ops@example.com">ops@example.com</a></p>
         */
        public Builder address(String address) {
            this.putQueryParameter("address", address);
            this.address = address;
            return this;
        }

        /**
         * <p>The channel type used to filter notification targets. If not specified, both contacts and webhooks are queried. Valid values: <code>EMAIL</code> (email), <code>SMS</code> (text message), <code>CALL</code> (phone call), <code>WEBHOOK</code> (custom webhook), <code>DINGTALK</code> (DingTalk chatbot), <code>FEISHU</code> (Lark chatbot), <code>WECHAT</code> (WeCom chatbot), and <code>SLACK</code> (Slack).</p>
         * 
         * <strong>example:</strong>
         * <p>EMAIL</p>
         */
        public Builder channelType(String channelType) {
            this.putQueryParameter("channelType", channelType);
            this.channelType = channelType;
            return this;
        }

        /**
         * <p>The maximum number of notification targets to return. Valid values: 1 to 100. Default value: 20.</p>
         * 
         * <strong>example:</strong>
         * <p>20</p>
         */
        public Builder maxResults(Integer maxResults) {
            this.putQueryParameter("maxResults", maxResults);
            this.maxResults = maxResults;
            return this;
        }

        /**
         * <p>The name used for fuzzy matching of notification targets. If both <code>name</code> and <code>address</code> are specified, the results must meet both filter conditions.</p>
         * 
         * <strong>example:</strong>
         * <p>Operations</p>
         */
        public Builder name(String name) {
            this.putQueryParameter("name", name);
            this.name = name;
            return this;
        }

        @Override
        public DescribeNotificationTargetsRequest build() {
            return new DescribeNotificationTargetsRequest(this);
        } 

    } 

}
