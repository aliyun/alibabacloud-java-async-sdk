// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.alidns20150109.models;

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
 * {@link UpdateCloudGtmGlobalAlertRequest} extends {@link RequestModel}
 *
 * <p>UpdateCloudGtmGlobalAlertRequest</p>
 */
public class UpdateCloudGtmGlobalAlertRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("AcceptLanguage")
    private String acceptLanguage;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("AlertConfig")
    private java.util.List<AlertConfig> alertConfig;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("AlertGroup")
    private java.util.List<String> alertGroup;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ClientToken")
    private String clientToken;

    private UpdateCloudGtmGlobalAlertRequest(Builder builder) {
        super(builder);
        this.acceptLanguage = builder.acceptLanguage;
        this.alertConfig = builder.alertConfig;
        this.alertGroup = builder.alertGroup;
        this.clientToken = builder.clientToken;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static UpdateCloudGtmGlobalAlertRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return acceptLanguage
     */
    public String getAcceptLanguage() {
        return this.acceptLanguage;
    }

    /**
     * @return alertConfig
     */
    public java.util.List<AlertConfig> getAlertConfig() {
        return this.alertConfig;
    }

    /**
     * @return alertGroup
     */
    public java.util.List<String> getAlertGroup() {
        return this.alertGroup;
    }

    /**
     * @return clientToken
     */
    public String getClientToken() {
        return this.clientToken;
    }

    public static final class Builder extends Request.Builder<UpdateCloudGtmGlobalAlertRequest, Builder> {
        private String acceptLanguage; 
        private java.util.List<AlertConfig> alertConfig; 
        private java.util.List<String> alertGroup; 
        private String clientToken; 

        private Builder() {
            super();
        } 

        private Builder(UpdateCloudGtmGlobalAlertRequest request) {
            super(request);
            this.acceptLanguage = request.acceptLanguage;
            this.alertConfig = request.alertConfig;
            this.alertGroup = request.alertGroup;
            this.clientToken = request.clientToken;
        } 

        /**
         * <p>The language in which the response is returned. Valid values:</p>
         * <ul>
         * <li><p>zh-CN: Chinese.</p>
         * </li>
         * <li><p>en-US: English.</p>
         * </li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>en-US</p>
         */
        public Builder acceptLanguage(String acceptLanguage) {
            this.putQueryParameter("AcceptLanguage", acceptLanguage);
            this.acceptLanguage = acceptLanguage;
            return this;
        }

        /**
         * <p>The list of alert configurations.</p>
         */
        public Builder alertConfig(java.util.List<AlertConfig> alertConfig) {
            String alertConfigShrink = shrink(alertConfig, "AlertConfig", "json");
            this.putQueryParameter("AlertConfig", alertConfigShrink);
            this.alertConfig = alertConfig;
            return this;
        }

        /**
         * <p>The list of alert notification groups.</p>
         */
        public Builder alertGroup(java.util.List<String> alertGroup) {
            String alertGroupShrink = shrink(alertGroup, "AlertGroup", "json");
            this.putQueryParameter("AlertGroup", alertGroupShrink);
            this.alertGroup = alertGroup;
            return this;
        }

        /**
         * <p>The client token that is used to ensure the idempotence of the request. You can customize the value of this parameter, but you must ensure that it is unique among different requests. The value can be up to 64 ASCII characters in length.</p>
         * 
         * <strong>example:</strong>
         * <p>1ae05db4-10e7-11ef-b126-00163e24**22</p>
         */
        public Builder clientToken(String clientToken) {
            this.putQueryParameter("ClientToken", clientToken);
            this.clientToken = clientToken;
            return this;
        }

        @Override
        public UpdateCloudGtmGlobalAlertRequest build() {
            return new UpdateCloudGtmGlobalAlertRequest(this);
        } 

    } 

    /**
     * 
     * {@link UpdateCloudGtmGlobalAlertRequest} extends {@link TeaModel}
     *
     * <p>UpdateCloudGtmGlobalAlertRequest</p>
     */
    public static class AlertConfig extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("DingtalkNotice")
        private Boolean dingtalkNotice;

        @com.aliyun.core.annotation.NameInMap("EmailNotice")
        private Boolean emailNotice;

        @com.aliyun.core.annotation.NameInMap("NoticeType")
        private String noticeType;

        @com.aliyun.core.annotation.NameInMap("QpsThreshold")
        private Long qpsThreshold;

        @com.aliyun.core.annotation.NameInMap("SmsNotice")
        private Boolean smsNotice;

        @com.aliyun.core.annotation.NameInMap("Threshold")
        private Integer threshold;

        private AlertConfig(Builder builder) {
            this.dingtalkNotice = builder.dingtalkNotice;
            this.emailNotice = builder.emailNotice;
            this.noticeType = builder.noticeType;
            this.qpsThreshold = builder.qpsThreshold;
            this.smsNotice = builder.smsNotice;
            this.threshold = builder.threshold;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static AlertConfig create() {
            return builder().build();
        }

        /**
         * @return dingtalkNotice
         */
        public Boolean getDingtalkNotice() {
            return this.dingtalkNotice;
        }

        /**
         * @return emailNotice
         */
        public Boolean getEmailNotice() {
            return this.emailNotice;
        }

        /**
         * @return noticeType
         */
        public String getNoticeType() {
            return this.noticeType;
        }

        /**
         * @return qpsThreshold
         */
        public Long getQpsThreshold() {
            return this.qpsThreshold;
        }

        /**
         * @return smsNotice
         */
        public Boolean getSmsNotice() {
            return this.smsNotice;
        }

        /**
         * @return threshold
         */
        public Integer getThreshold() {
            return this.threshold;
        }

        public static final class Builder {
            private Boolean dingtalkNotice; 
            private Boolean emailNotice; 
            private String noticeType; 
            private Long qpsThreshold; 
            private Boolean smsNotice; 
            private Integer threshold; 

            private Builder() {
            } 

            private Builder(AlertConfig model) {
                this.dingtalkNotice = model.dingtalkNotice;
                this.emailNotice = model.emailNotice;
                this.noticeType = model.noticeType;
                this.qpsThreshold = model.qpsThreshold;
                this.smsNotice = model.smsNotice;
                this.threshold = model.threshold;
            } 

            /**
             * <p>Specifies whether to configure DingTalk alert notifications. Valid values:</p>
             * <ul>
             * <li>true: Configured. A DingTalk notification is sent when an alert is triggered.</li>
             * <li>false: Not configured.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>false</p>
             */
            public Builder dingtalkNotice(Boolean dingtalkNotice) {
                this.dingtalkNotice = dingtalkNotice;
                return this;
            }

            /**
             * <p>Specifies whether to configure email alert notifications. Valid values:</p>
             * <ul>
             * <li><p>true: Configured. An email notification is sent when an alert is triggered.</p>
             * </li>
             * <li><p>false or null: Not configured.</p>
             * </li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>true</p>
             */
            public Builder emailNotice(Boolean emailNotice) {
                this.emailNotice = emailNotice;
                return this;
            }

            /**
             * <p>The alert event type. Valid values:</p>
             * <ul>
             * <li><p>addr_alert: The address is unavailable.</p>
             * </li>
             * <li><p>addr_resume: The address is available.</p>
             * </li>
             * <li><p>addr_pool_unavailable: The address pool is unavailable.</p>
             * </li>
             * <li><p>addr_pool_available: The address pool is available.</p>
             * </li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>addr_alert</p>
             */
            public Builder noticeType(String noticeType) {
                this.noticeType = noticeType;
                return this;
            }

            /**
             * <p>The queries per second (QPS) threshold.</p>
             * 
             * <strong>example:</strong>
             * <p>10</p>
             */
            public Builder qpsThreshold(Long qpsThreshold) {
                this.qpsThreshold = qpsThreshold;
                return this;
            }

            /**
             * <p>Specifies whether to configure SMS alert notifications. Valid values:</p>
             * <ul>
             * <li>true: Configured. An SMS notification is sent when an alert is triggered.</li>
             * <li>false or null: Not configured.</li>
             * </ul>
             * <p>SMS notifications are supported only on the Alibaba Cloud China site and are not supported on the Alibaba Cloud International site.</p>
             * 
             * <strong>example:</strong>
             * <p>true</p>
             */
            public Builder smsNotice(Boolean smsNotice) {
                this.smsNotice = smsNotice;
                return this;
            }

            /**
             * <p>The threshold. This parameter is supported only for spike and drop metrics.</p>
             * 
             * <strong>example:</strong>
             * <p>100</p>
             */
            public Builder threshold(Integer threshold) {
                this.threshold = threshold;
                return this;
            }

            public AlertConfig build() {
                return new AlertConfig(this);
            } 

        } 

    }
}
