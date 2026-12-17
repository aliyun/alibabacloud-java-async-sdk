// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.pvtz20180101.models;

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
 * {@link UpdatePvtzGlobalAlertRequest} extends {@link RequestModel}
 *
 * <p>UpdatePvtzGlobalAlertRequest</p>
 */
public class UpdatePvtzGlobalAlertRequest extends Request {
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

    private UpdatePvtzGlobalAlertRequest(Builder builder) {
        super(builder);
        this.acceptLanguage = builder.acceptLanguage;
        this.alertConfig = builder.alertConfig;
        this.alertGroup = builder.alertGroup;
        this.clientToken = builder.clientToken;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static UpdatePvtzGlobalAlertRequest create() {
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

    public static final class Builder extends Request.Builder<UpdatePvtzGlobalAlertRequest, Builder> {
        private String acceptLanguage; 
        private java.util.List<AlertConfig> alertConfig; 
        private java.util.List<String> alertGroup; 
        private String clientToken; 

        private Builder() {
            super();
        } 

        private Builder(UpdatePvtzGlobalAlertRequest request) {
            super(request);
            this.acceptLanguage = request.acceptLanguage;
            this.alertConfig = request.alertConfig;
            this.alertGroup = request.alertGroup;
            this.clientToken = request.clientToken;
        } 

        /**
         * <p>The supported language. Valid values:</p>
         * <ul>
         * <li>zh-CN: Chinese.</li>
         * <li>en-US: English.</li>
         * <li>ja: Japanese.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>zh-CN</p>
         */
        public Builder acceptLanguage(String acceptLanguage) {
            this.putQueryParameter("AcceptLanguage", acceptLanguage);
            this.acceptLanguage = acceptLanguage;
            return this;
        }

        /**
         * <p>The list of global alert notification configurations.</p>
         */
        public Builder alertConfig(java.util.List<AlertConfig> alertConfig) {
            String alertConfigShrink = shrink(alertConfig, "AlertConfig", "json");
            this.putQueryParameter("AlertConfig", alertConfigShrink);
            this.alertConfig = alertConfig;
            return this;
        }

        /**
         * <p>The list of contact groups that receive alert notifications.</p>
         */
        public Builder alertGroup(java.util.List<String> alertGroup) {
            String alertGroupShrink = shrink(alertGroup, "AlertGroup", "json");
            this.putQueryParameter("AlertGroup", alertGroupShrink);
            this.alertGroup = alertGroup;
            return this;
        }

        /**
         * <p>The client token used for backend request tracking.</p>
         * 
         * <strong>example:</strong>
         * <p>7b96f4c93d52450b8a6a19c720de4831</p>
         */
        public Builder clientToken(String clientToken) {
            this.putQueryParameter("ClientToken", clientToken);
            this.clientToken = clientToken;
            return this;
        }

        @Override
        public UpdatePvtzGlobalAlertRequest build() {
            return new UpdatePvtzGlobalAlertRequest(this);
        } 

    } 

    /**
     * 
     * {@link UpdatePvtzGlobalAlertRequest} extends {@link TeaModel}
     *
     * <p>UpdatePvtzGlobalAlertRequest</p>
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
             * <p>Specifies whether to enable DingTalk notifications. Valid values:</p>
             * <ul>
             * <li>true: Enabled.</li>
             * <li>false: Disabled.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>true</p>
             */
            public Builder dingtalkNotice(Boolean dingtalkNotice) {
                this.dingtalkNotice = dingtalkNotice;
                return this;
            }

            /**
             * <p>Specifies whether to enable email notifications. Valid values:</p>
             * <ul>
             * <li>true: Enabled.</li>
             * <li>false: Disabled.</li>
             * </ul>
             */
            public Builder emailNotice(Boolean emailNotice) {
                this.emailNotice = emailNotice;
                return this;
            }

            /**
             * <p>The alert event type. Valid values:</p>
             * <ul>
             * <li>resolve_success_decrease_ratio: A sudden drop in the DNS resolution success rate.</li>
             * <li>resolve_qps_increase_ratio: A sudden increase in queries per second (QPS).</li>
             * <li>resolve_qps_decrease_ratio: A sudden drop in QPS.</li>
             * <li>resolve_rt_avg: The average DNS resolution latency exceeds the threshold.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>resolve_rt_avg</p>
             */
            public Builder noticeType(String noticeType) {
                this.noticeType = noticeType;
                return this;
            }

            /**
             * <p>The QPS threshold.</p>
             * 
             * <strong>example:</strong>
             * <p>10</p>
             */
            public Builder qpsThreshold(Long qpsThreshold) {
                this.qpsThreshold = qpsThreshold;
                return this;
            }

            /**
             * <p>Specifies whether to enable SMS notifications. Valid values:</p>
             * <ul>
             * <li>true: Enabled.</li>
             * <li>false: Disabled.
             * SMS notifications are disabled for users on the Alibaba Cloud International site.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>true</p>
             */
            public Builder smsNotice(Boolean smsNotice) {
                this.smsNotice = smsNotice;
                return this;
            }

            /**
             * <p>The alert threshold. For a sudden drop in the DNS resolution success rate or a sudden increase or drop in QPS, enter a percentage value. For the average DNS resolution latency, enter a latency value in milliseconds.</p>
             * 
             * <strong>example:</strong>
             * <p>150</p>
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
