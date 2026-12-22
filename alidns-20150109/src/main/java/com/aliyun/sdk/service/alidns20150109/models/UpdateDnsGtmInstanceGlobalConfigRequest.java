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
 * {@link UpdateDnsGtmInstanceGlobalConfigRequest} extends {@link RequestModel}
 *
 * <p>UpdateDnsGtmInstanceGlobalConfigRequest</p>
 */
public class UpdateDnsGtmInstanceGlobalConfigRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("AlertConfig")
    private java.util.List<AlertConfig> alertConfig;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("AlertGroup")
    private String alertGroup;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("CnameType")
    private String cnameType;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ForceUpdate")
    private Boolean forceUpdate;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("InstanceId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String instanceId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("InstanceName")
    private String instanceName;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Lang")
    private String lang;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("PublicCnameMode")
    private String publicCnameMode;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("PublicRr")
    private String publicRr;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("PublicUserDomainName")
    private String publicUserDomainName;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("PublicZoneName")
    private String publicZoneName;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Ttl")
    @com.aliyun.core.annotation.Validation(maximum = 9999999, minimum = 1)
    private Integer ttl;

    private UpdateDnsGtmInstanceGlobalConfigRequest(Builder builder) {
        super(builder);
        this.alertConfig = builder.alertConfig;
        this.alertGroup = builder.alertGroup;
        this.cnameType = builder.cnameType;
        this.forceUpdate = builder.forceUpdate;
        this.instanceId = builder.instanceId;
        this.instanceName = builder.instanceName;
        this.lang = builder.lang;
        this.publicCnameMode = builder.publicCnameMode;
        this.publicRr = builder.publicRr;
        this.publicUserDomainName = builder.publicUserDomainName;
        this.publicZoneName = builder.publicZoneName;
        this.ttl = builder.ttl;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static UpdateDnsGtmInstanceGlobalConfigRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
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
    public String getAlertGroup() {
        return this.alertGroup;
    }

    /**
     * @return cnameType
     */
    public String getCnameType() {
        return this.cnameType;
    }

    /**
     * @return forceUpdate
     */
    public Boolean getForceUpdate() {
        return this.forceUpdate;
    }

    /**
     * @return instanceId
     */
    public String getInstanceId() {
        return this.instanceId;
    }

    /**
     * @return instanceName
     */
    public String getInstanceName() {
        return this.instanceName;
    }

    /**
     * @return lang
     */
    public String getLang() {
        return this.lang;
    }

    /**
     * @return publicCnameMode
     */
    public String getPublicCnameMode() {
        return this.publicCnameMode;
    }

    /**
     * @return publicRr
     */
    public String getPublicRr() {
        return this.publicRr;
    }

    /**
     * @return publicUserDomainName
     */
    public String getPublicUserDomainName() {
        return this.publicUserDomainName;
    }

    /**
     * @return publicZoneName
     */
    public String getPublicZoneName() {
        return this.publicZoneName;
    }

    /**
     * @return ttl
     */
    public Integer getTtl() {
        return this.ttl;
    }

    public static final class Builder extends Request.Builder<UpdateDnsGtmInstanceGlobalConfigRequest, Builder> {
        private java.util.List<AlertConfig> alertConfig; 
        private String alertGroup; 
        private String cnameType; 
        private Boolean forceUpdate; 
        private String instanceId; 
        private String instanceName; 
        private String lang; 
        private String publicCnameMode; 
        private String publicRr; 
        private String publicUserDomainName; 
        private String publicZoneName; 
        private Integer ttl; 

        private Builder() {
            super();
        } 

        private Builder(UpdateDnsGtmInstanceGlobalConfigRequest request) {
            super(request);
            this.alertConfig = request.alertConfig;
            this.alertGroup = request.alertGroup;
            this.cnameType = request.cnameType;
            this.forceUpdate = request.forceUpdate;
            this.instanceId = request.instanceId;
            this.instanceName = request.instanceName;
            this.lang = request.lang;
            this.publicCnameMode = request.publicCnameMode;
            this.publicRr = request.publicRr;
            this.publicUserDomainName = request.publicUserDomainName;
            this.publicZoneName = request.publicZoneName;
            this.ttl = request.ttl;
        } 

        /**
         * <p>The alert configurations.</p>
         */
        public Builder alertConfig(java.util.List<AlertConfig> alertConfig) {
            this.putQueryParameter("AlertConfig", alertConfig);
            this.alertConfig = alertConfig;
            return this;
        }

        /**
         * <p>The alert contact group. The value is a JSON-formatted `List&lt;string&gt;`.</p>
         * 
         * <strong>example:</strong>
         * <p>[&quot;test1&quot;,&quot;test2&quot;]</p>
         */
        public Builder alertGroup(String alertGroup) {
            this.putQueryParameter("AlertGroup", alertGroup);
            this.alertGroup = alertGroup;
            return this;
        }

        /**
         * <p>The type of the CNAME record. Valid value:</p>
         * <ul>
         * <li>PUBLIC: The CNAME record is used for Internet access.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>PUBLIC</p>
         */
        public Builder cnameType(String cnameType) {
            this.putQueryParameter("CnameType", cnameType);
            this.cnameType = cnameType;
            return this;
        }

        /**
         * <p>Specifies whether to forcefully update the instance. Valid values:</p>
         * <ul>
         * <li><p>true: Forcefully updates the instance without checking for conflicts.</p>
         * </li>
         * <li><p>false or null: Does not forcefully update the instance. The system checks for conflicts before the update.</p>
         * </li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        public Builder forceUpdate(Boolean forceUpdate) {
            this.putQueryParameter("ForceUpdate", forceUpdate);
            this.forceUpdate = forceUpdate;
            return this;
        }

        /**
         * <p>The ID of the GTM instance. To obtain the instance ID, call the <a href="https://www.alibabacloud.com/help/en/dns/api-alidns-2015-01-09-describednsgtminstances?spm=a2c63.p38356.help-menu-search-29697.d_0">DescribeDnsGtmInstances</a> operation.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>gtm-cn-wwo3a3hbz**</p>
         */
        public Builder instanceId(String instanceId) {
            this.putQueryParameter("InstanceId", instanceId);
            this.instanceId = instanceId;
            return this;
        }

        /**
         * <p>The name of the instance. This parameter is required when you update the instance for the first time. It is optional for subsequent updates.</p>
         * 
         * <strong>example:</strong>
         * <p>test-1</p>
         */
        public Builder instanceName(String instanceName) {
            this.putQueryParameter("InstanceName", instanceName);
            this.instanceName = instanceName;
            return this;
        }

        /**
         * <p>The language of the response. Valid values: en, zh, and ja. The default value is en.</p>
         * 
         * <strong>example:</strong>
         * <p>en</p>
         */
        public Builder lang(String lang) {
            this.putQueryParameter("Lang", lang);
            this.lang = lang;
            return this;
        }

        /**
         * <p>The method used to access the instance over the Internet. Valid values:</p>
         * <ul>
         * <li><p>SYSTEM_ASSIGN: The system assigns a canonical name (CNAME) record. This option is disabled.</p>
         * </li>
         * <li><p>CUSTOM: You specify a CNAME record.</p>
         * </li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>CUSTOM</p>
         */
        public Builder publicCnameMode(String publicCnameMode) {
            this.putQueryParameter("PublicCnameMode", publicCnameMode);
            this.publicCnameMode = publicCnameMode;
            return this;
        }

        /**
         * <p>The hostname of the CNAME record that is used for Internet access.</p>
         * 
         * <strong>example:</strong>
         * <p>test.rr</p>
         */
        public Builder publicRr(String publicRr) {
            this.putQueryParameter("PublicRr", publicRr);
            this.publicRr = publicRr;
            return this;
        }

        /**
         * <p>The service domain name that is accessed over the Internet.</p>
         * 
         * <strong>example:</strong>
         * <p>example.com</p>
         */
        public Builder publicUserDomainName(String publicUserDomainName) {
            this.putQueryParameter("PublicUserDomainName", publicUserDomainName);
            this.publicUserDomainName = publicUserDomainName;
            return this;
        }

        /**
         * <p>The primary domain name that is used to access the instance over the Internet using a CNAME record. This parameter is required if you set PublicCnameMode to CUSTOM.</p>
         * <blockquote>
         * <p>Enter the primary domain name. Do not include the hostname specified by the PublicRr parameter.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p><a href="http://www.example.com">www.example.com</a></p>
         */
        public Builder publicZoneName(String publicZoneName) {
            this.putQueryParameter("PublicZoneName", publicZoneName);
            this.publicZoneName = publicZoneName;
            return this;
        }

        /**
         * <p>The global time to live (TTL).</p>
         * 
         * <strong>example:</strong>
         * <p>60</p>
         */
        public Builder ttl(Integer ttl) {
            this.putQueryParameter("Ttl", ttl);
            this.ttl = ttl;
            return this;
        }

        @Override
        public UpdateDnsGtmInstanceGlobalConfigRequest build() {
            return new UpdateDnsGtmInstanceGlobalConfigRequest(this);
        } 

    } 

    /**
     * 
     * {@link UpdateDnsGtmInstanceGlobalConfigRequest} extends {@link TeaModel}
     *
     * <p>UpdateDnsGtmInstanceGlobalConfigRequest</p>
     */
    public static class AlertConfig extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("DingtalkNotice")
        private Boolean dingtalkNotice;

        @com.aliyun.core.annotation.NameInMap("EmailNotice")
        private Boolean emailNotice;

        @com.aliyun.core.annotation.NameInMap("NoticeType")
        private String noticeType;

        @com.aliyun.core.annotation.NameInMap("SmsNotice")
        private Boolean smsNotice;

        private AlertConfig(Builder builder) {
            this.dingtalkNotice = builder.dingtalkNotice;
            this.emailNotice = builder.emailNotice;
            this.noticeType = builder.noticeType;
            this.smsNotice = builder.smsNotice;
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
         * @return smsNotice
         */
        public Boolean getSmsNotice() {
            return this.smsNotice;
        }

        public static final class Builder {
            private Boolean dingtalkNotice; 
            private Boolean emailNotice; 
            private String noticeType; 
            private Boolean smsNotice; 

            private Builder() {
            } 

            private Builder(AlertConfig model) {
                this.dingtalkNotice = model.dingtalkNotice;
                this.emailNotice = model.emailNotice;
                this.noticeType = model.noticeType;
                this.smsNotice = model.smsNotice;
            } 

            /**
             * <p>Specifies whether to send alerts through DingTalk. Valid values:</p>
             * <ul>
             * <li><p>true: yes</p>
             * </li>
             * <li><p>false: no</p>
             * </li>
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
             * <p>Specifies whether to send alerts by email. Valid values:</p>
             * <ul>
             * <li><p>true: yes</p>
             * </li>
             * <li><p>false or null: no</p>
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
             * <p>The type of the alert event. Valid values:</p>
             * <ul>
             * <li><p>ADDR_ALERT: An address becomes unavailable.</p>
             * </li>
             * <li><p>ADDR_RESUME: An address becomes available.</p>
             * </li>
             * <li><p>ADDR_POOL_GROUP_UNAVAILABLE: An address pool group becomes unavailable.</p>
             * </li>
             * <li><p>ADDR_POOL_GROUP_AVAILABLE: An address pool group becomes available.</p>
             * </li>
             * <li><p>ACCESS_STRATEGY_POOL_GROUP_SWITCH: A switchover occurs between the primary and secondary address pools.</p>
             * </li>
             * <li><p>MONITOR_NODE_IP_CHANGE: The IP address of a monitoring node changes.</p>
             * </li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>ADDR_ALERT</p>
             */
            public Builder noticeType(String noticeType) {
                this.noticeType = noticeType;
                return this;
            }

            /**
             * <p>Specifies whether to send alerts through text messages. Valid values:</p>
             * <ul>
             * <li><p>true: yes</p>
             * </li>
             * <li><p>false or null: no</p>
             * </li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>true</p>
             */
            public Builder smsNotice(Boolean smsNotice) {
                this.smsNotice = smsNotice;
                return this;
            }

            public AlertConfig build() {
                return new AlertConfig(this);
            } 

        } 

    }
}
