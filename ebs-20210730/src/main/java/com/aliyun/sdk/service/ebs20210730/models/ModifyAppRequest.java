// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.ebs20210730.models;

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
 * {@link ModifyAppRequest} extends {@link RequestModel}
 *
 * <p>ModifyAppRequest</p>
 */
public class ModifyAppRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("AppId")
    private String appId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("AppName")
    private String appName;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("AppTags")
    @com.aliyun.core.annotation.Validation(required = true)
    private java.util.List<AppTags> appTags;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ClientToken")
    private String clientToken;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Description")
    private String description;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Owner")
    private String owner;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("RegionId")
    private String regionId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ReportSendEnabled")
    private Boolean reportSendEnabled;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("SubscribePeriod")
    @com.aliyun.core.annotation.Validation(required = true)
    private String subscribePeriod;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("SubscribeStatus")
    @com.aliyun.core.annotation.Validation(required = true)
    private String subscribeStatus;

    private ModifyAppRequest(Builder builder) {
        super(builder);
        this.appId = builder.appId;
        this.appName = builder.appName;
        this.appTags = builder.appTags;
        this.clientToken = builder.clientToken;
        this.description = builder.description;
        this.owner = builder.owner;
        this.regionId = builder.regionId;
        this.reportSendEnabled = builder.reportSendEnabled;
        this.subscribePeriod = builder.subscribePeriod;
        this.subscribeStatus = builder.subscribeStatus;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ModifyAppRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return appId
     */
    public String getAppId() {
        return this.appId;
    }

    /**
     * @return appName
     */
    public String getAppName() {
        return this.appName;
    }

    /**
     * @return appTags
     */
    public java.util.List<AppTags> getAppTags() {
        return this.appTags;
    }

    /**
     * @return clientToken
     */
    public String getClientToken() {
        return this.clientToken;
    }

    /**
     * @return description
     */
    public String getDescription() {
        return this.description;
    }

    /**
     * @return owner
     */
    public String getOwner() {
        return this.owner;
    }

    /**
     * @return regionId
     */
    public String getRegionId() {
        return this.regionId;
    }

    /**
     * @return reportSendEnabled
     */
    public Boolean getReportSendEnabled() {
        return this.reportSendEnabled;
    }

    /**
     * @return subscribePeriod
     */
    public String getSubscribePeriod() {
        return this.subscribePeriod;
    }

    /**
     * @return subscribeStatus
     */
    public String getSubscribeStatus() {
        return this.subscribeStatus;
    }

    public static final class Builder extends Request.Builder<ModifyAppRequest, Builder> {
        private String appId; 
        private String appName; 
        private java.util.List<AppTags> appTags; 
        private String clientToken; 
        private String description; 
        private String owner; 
        private String regionId; 
        private Boolean reportSendEnabled; 
        private String subscribePeriod; 
        private String subscribeStatus; 

        private Builder() {
            super();
        } 

        private Builder(ModifyAppRequest request) {
            super(request);
            this.appId = request.appId;
            this.appName = request.appName;
            this.appTags = request.appTags;
            this.clientToken = request.clientToken;
            this.description = request.description;
            this.owner = request.owner;
            this.regionId = request.regionId;
            this.reportSendEnabled = request.reportSendEnabled;
            this.subscribePeriod = request.subscribePeriod;
            this.subscribeStatus = request.subscribeStatus;
        } 

        /**
         * <p>The application ID.</p>
         * 
         * <strong>example:</strong>
         * <p>app-xxx</p>
         */
        public Builder appId(String appId) {
            this.putQueryParameter("AppId", appId);
            this.appId = appId;
            return this;
        }

        /**
         * <p>The name of the application.</p>
         * 
         * <strong>example:</strong>
         * <p>App1</p>
         */
        public Builder appName(String appName) {
            this.putQueryParameter("AppName", appName);
            this.appName = appName;
            return this;
        }

        /**
         * <p>The custom tags.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>default</p>
         */
        public Builder appTags(java.util.List<AppTags> appTags) {
            this.putQueryParameter("AppTags", appTags);
            this.appTags = appTags;
            return this;
        }

        /**
         * <p>The client token generated by the server to identify the client request.</p>
         * 
         * <strong>example:</strong>
         * <p>0c593ea1-3bea-11e9-b96b-88e9fe63****</p>
         */
        public Builder clientToken(String clientToken) {
            this.putQueryParameter("ClientToken", clientToken);
            this.clientToken = clientToken;
            return this;
        }

        /**
         * <p>The description of the application.</p>
         * 
         * <strong>example:</strong>
         * <p>This is description.</p>
         */
        public Builder description(String description) {
            this.putQueryParameter("Description", description);
            this.description = description;
            return this;
        }

        /**
         * <p>The owner.</p>
         * 
         * <strong>example:</strong>
         * <p>dev789`</p>
         */
        public Builder owner(String owner) {
            this.putQueryParameter("Owner", owner);
            this.owner = owner;
            return this;
        }

        /**
         * <p>The region ID. You can call the <a href="https://help.aliyun.com/document_detail/25609.html">DescribeRegions</a> operation to query the most recent region list.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-shanghai</p>
         */
        public Builder regionId(String regionId) {
            this.putQueryParameter("RegionId", regionId);
            this.regionId = regionId;
            return this;
        }

        /**
         * <p>Specifies whether to send reports to email and internal messages.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        public Builder reportSendEnabled(Boolean reportSendEnabled) {
            this.putQueryParameter("ReportSendEnabled", reportSendEnabled);
            this.reportSendEnabled = reportSendEnabled;
            return this;
        }

        /**
         * <p>The send interval of the application usage report. Valid values:</p>
         * <ul>
         * <li>Weekly</li>
         * <li>Biweekly</li>
         * <li>Monthly</li>
         * </ul>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>Weekly</p>
         */
        public Builder subscribePeriod(String subscribePeriod) {
            this.putQueryParameter("SubscribePeriod", subscribePeriod);
            this.subscribePeriod = subscribePeriod;
            return this;
        }

        /**
         * <p>The subscription status of the application usage report. Valid values:</p>
         * <ul>
         * <li>UnSubscribe</li>
         * <li>Subscribe</li>
         * </ul>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>Subscribe</p>
         */
        public Builder subscribeStatus(String subscribeStatus) {
            this.putQueryParameter("SubscribeStatus", subscribeStatus);
            this.subscribeStatus = subscribeStatus;
            return this;
        }

        @Override
        public ModifyAppRequest build() {
            return new ModifyAppRequest(this);
        } 

    } 

    /**
     * 
     * {@link ModifyAppRequest} extends {@link TeaModel}
     *
     * <p>ModifyAppRequest</p>
     */
    public static class AppTags extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("TagKey")
        private String tagKey;

        @com.aliyun.core.annotation.NameInMap("TagValue")
        private String tagValue;

        private AppTags(Builder builder) {
            this.tagKey = builder.tagKey;
            this.tagValue = builder.tagValue;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static AppTags create() {
            return builder().build();
        }

        /**
         * @return tagKey
         */
        public String getTagKey() {
            return this.tagKey;
        }

        /**
         * @return tagValue
         */
        public String getTagValue() {
            return this.tagValue;
        }

        public static final class Builder {
            private String tagKey; 
            private String tagValue; 

            private Builder() {
            } 

            private Builder(AppTags model) {
                this.tagKey = model.tagKey;
                this.tagValue = model.tagValue;
            } 

            /**
             * <p>The tag key.</p>
             * 
             * <strong>example:</strong>
             * <p>key</p>
             */
            public Builder tagKey(String tagKey) {
                this.tagKey = tagKey;
                return this;
            }

            /**
             * <p>The tag value.</p>
             * 
             * <strong>example:</strong>
             * <p>value</p>
             */
            public Builder tagValue(String tagValue) {
                this.tagValue = tagValue;
                return this;
            }

            public AppTags build() {
                return new AppTags(this);
            } 

        } 

    }
}
