// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.waf_openapi20190910.models;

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
 * {@link DescribeInstanceInfoResponseBody} extends {@link TeaModel}
 *
 * <p>DescribeInstanceInfoResponseBody</p>
 */
public class DescribeInstanceInfoResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("InstanceInfo")
    private InstanceInfo instanceInfo;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    private DescribeInstanceInfoResponseBody(Builder builder) {
        this.instanceInfo = builder.instanceInfo;
        this.requestId = builder.requestId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DescribeInstanceInfoResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return instanceInfo
     */
    public InstanceInfo getInstanceInfo() {
        return this.instanceInfo;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    public static final class Builder {
        private InstanceInfo instanceInfo; 
        private String requestId; 

        private Builder() {
        } 

        private Builder(DescribeInstanceInfoResponseBody model) {
            this.instanceInfo = model.instanceInfo;
            this.requestId = model.requestId;
        } 

        /**
         * <p>The details of the WAF instance.</p>
         */
        public Builder instanceInfo(InstanceInfo instanceInfo) {
            this.instanceInfo = instanceInfo;
            return this;
        }

        /**
         * <p>The ID of the request.</p>
         * 
         * <strong>example:</strong>
         * <p>D7861F61-5B61-46CE-A47C-6B19160D5EB0</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        public DescribeInstanceInfoResponseBody build() {
            return new DescribeInstanceInfoResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link DescribeInstanceInfoResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeInstanceInfoResponseBody</p>
     */
    public static class InstanceInfo extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("EndDate")
        private Long endDate;

        @com.aliyun.core.annotation.NameInMap("InDebt")
        private Integer inDebt;

        @com.aliyun.core.annotation.NameInMap("InstanceId")
        private String instanceId;

        @com.aliyun.core.annotation.NameInMap("PayType")
        private Integer payType;

        @com.aliyun.core.annotation.NameInMap("Region")
        private String region;

        @com.aliyun.core.annotation.NameInMap("RemainDay")
        private Integer remainDay;

        @com.aliyun.core.annotation.NameInMap("Status")
        private Integer status;

        @com.aliyun.core.annotation.NameInMap("SubscriptionType")
        private String subscriptionType;

        @com.aliyun.core.annotation.NameInMap("Trial")
        private Integer trial;

        @com.aliyun.core.annotation.NameInMap("Version")
        private String version;

        private InstanceInfo(Builder builder) {
            this.endDate = builder.endDate;
            this.inDebt = builder.inDebt;
            this.instanceId = builder.instanceId;
            this.payType = builder.payType;
            this.region = builder.region;
            this.remainDay = builder.remainDay;
            this.status = builder.status;
            this.subscriptionType = builder.subscriptionType;
            this.trial = builder.trial;
            this.version = builder.version;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static InstanceInfo create() {
            return builder().build();
        }

        /**
         * @return endDate
         */
        public Long getEndDate() {
            return this.endDate;
        }

        /**
         * @return inDebt
         */
        public Integer getInDebt() {
            return this.inDebt;
        }

        /**
         * @return instanceId
         */
        public String getInstanceId() {
            return this.instanceId;
        }

        /**
         * @return payType
         */
        public Integer getPayType() {
            return this.payType;
        }

        /**
         * @return region
         */
        public String getRegion() {
            return this.region;
        }

        /**
         * @return remainDay
         */
        public Integer getRemainDay() {
            return this.remainDay;
        }

        /**
         * @return status
         */
        public Integer getStatus() {
            return this.status;
        }

        /**
         * @return subscriptionType
         */
        public String getSubscriptionType() {
            return this.subscriptionType;
        }

        /**
         * @return trial
         */
        public Integer getTrial() {
            return this.trial;
        }

        /**
         * @return version
         */
        public String getVersion() {
            return this.version;
        }

        public static final class Builder {
            private Long endDate; 
            private Integer inDebt; 
            private String instanceId; 
            private Integer payType; 
            private String region; 
            private Integer remainDay; 
            private Integer status; 
            private String subscriptionType; 
            private Integer trial; 
            private String version; 

            private Builder() {
            } 

            private Builder(InstanceInfo model) {
                this.endDate = model.endDate;
                this.inDebt = model.inDebt;
                this.instanceId = model.instanceId;
                this.payType = model.payType;
                this.region = model.region;
                this.remainDay = model.remainDay;
                this.status = model.status;
                this.subscriptionType = model.subscriptionType;
                this.trial = model.trial;
                this.version = model.version;
            } 

            /**
             * <p>The expiration time of the WAF instance. The value is a UNIX timestamp. Unit: seconds.</p>
             * <blockquote>
             * <p>This parameter is not returned when <strong>PayType</strong> is set to <strong>0</strong>, which indicates that no WAF instance is activated.</p>
             * </blockquote>
             * 
             * <strong>example:</strong>
             * <p>1512921600</p>
             */
            public Builder endDate(Long endDate) {
                this.endDate = endDate;
                return this;
            }

            /**
             * <p>Indicates whether the WAF instance has an overdue payment. Valid values:</p>
             * <ul>
             * <li><strong>0</strong>: The instance has an overdue payment.</li>
             * <li><strong>1</strong>: The instance does not have an overdue payment.</li>
             * </ul>
             * <blockquote>
             * <p>This parameter is not returned when <strong>PayType</strong> is set to <strong>0</strong>, which indicates that no WAF instance is activated.</p>
             * </blockquote>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder inDebt(Integer inDebt) {
                this.inDebt = inDebt;
                return this;
            }

            /**
             * <p>The ID of the WAF instance.</p>
             * <blockquote>
             * <p>This parameter is not returned when <strong>PayType</strong> is set to <strong>0</strong>, which indicates that no WAF instance is activated.</p>
             * </blockquote>
             * 
             * <strong>example:</strong>
             * <p>waf-cn-tl32ast****</p>
             */
            public Builder instanceId(String instanceId) {
                this.instanceId = instanceId;
                return this;
            }

            /**
             * <p>The activation status of the WAF instance. Valid values:</p>
             * <ul>
             * <li><strong>0</strong>: No WAF instance is activated within the current Alibaba Cloud account.</li>
             * <li><strong>1</strong>: A WAF subscription instance is active within the current Alibaba Cloud account.
             * &lt;props=&quot;china&quot;&gt;- <strong>2</strong>: A WAF instance that uses the pay-as-you-go billing method is active within the current Alibaba Cloud account.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder payType(Integer payType) {
                this.payType = payType;
                return this;
            }

            /**
             * <p>The region of the WAF instance. Valid values:</p>
             * <ul>
             * <li><strong>cn</strong>: the Chinese mainland.</li>
             * <li><strong>cn-hongkong</strong>: outside the Chinese mainland.</li>
             * </ul>
             * <blockquote>
             * <p>This parameter is not returned when <strong>PayType</strong> is set to <strong>0</strong>, which indicates that no WAF instance is activated.</p>
             * </blockquote>
             * 
             * <strong>example:</strong>
             * <p>cn</p>
             */
            public Builder region(String region) {
                this.region = region;
                return this;
            }

            /**
             * <p>The available days of the trial WAF instance.</p>
             * <blockquote>
             * <p>This parameter is returned only when <strong>Trial</strong> is set to <strong>1</strong>, which indicates that a trial WAF instance is active.</p>
             * </blockquote>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder remainDay(Integer remainDay) {
                this.remainDay = remainDay;
                return this;
            }

            /**
             * <p>Indicates whether the WAF instance has expired. Valid values:</p>
             * <ul>
             * <li><strong>0</strong>: The instance has expired.</li>
             * <li><strong>1</strong>: The instance has not expired.</li>
             * </ul>
             * <blockquote>
             * <p>This parameter is not returned when <strong>PayType</strong> is set to <strong>0</strong>, which indicates that no WAF instance is activated.</p>
             * </blockquote>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder status(Integer status) {
                this.status = status;
                return this;
            }

            /**
             * <p>&lt;props=&quot;china&quot;&gt;The billing method of the WAF instance. Valid values:
             * &lt;props=&quot;china&quot;&gt;- <strong>Subscription</strong>: subscription.
             * &lt;props=&quot;china&quot;&gt;- <strong>PayAsYouGo</strong>: pay-as-you-go billing method.</p>
             * <p>&lt;props=&quot;intl&quot;&gt;The billing method of the WAF instance. The value is fixed to <strong>Subscription</strong>, which indicates the subscription billing method.</p>
             * <blockquote>
             * <p>This parameter is not returned when <strong>PayType</strong> is set to <strong>0</strong>, which indicates that no WAF instance is activated.</p>
             * </blockquote>
             * 
             * <strong>example:</strong>
             * <p>Subscription</p>
             */
            public Builder subscriptionType(String subscriptionType) {
                this.subscriptionType = subscriptionType;
                return this;
            }

            /**
             * <p>Indicates whether a trial WAF instance is activated within the current Alibaba Cloud account. Valid values:</p>
             * <ul>
             * <li><strong>0</strong>: No.</li>
             * <li><strong>1</strong>: Yes.</li>
             * </ul>
             * <blockquote>
             * <p>This parameter is returned only when a trial WAF instance is activated within the current Alibaba Cloud account.</p>
             * </blockquote>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder trial(Integer trial) {
                this.trial = trial;
                return this;
            }

            /**
             * <p>The edition of the WAF instance. Valid values:</p>
             * <p>&lt;props=&quot;china&quot;&gt;- <strong>version_3</strong>: Premium Edition in the Chinese mainland.
             * &lt;props=&quot;china&quot;&gt;- <strong>version_4</strong>: Business Edition in the Chinese mainland.
             * &lt;props=&quot;china&quot;&gt;- <strong>version_5</strong>: Ultimate Edition in the Chinese mainland.
             * &lt;props=&quot;china&quot;&gt;- <strong>version_exclusive_cluster</strong>: Virtual Exclusive Cluster Edition in the Chinese mainland.
             * &lt;props=&quot;china&quot;&gt;- <strong>version_hybrid_cloud_standard</strong>: Hybrid Cloud WAF in the Chinese mainland.
             * &lt;props=&quot;china&quot;&gt;- <strong>version_pro_asia</strong>: Premium Edition outside the Chinese mainland.
             * &lt;props=&quot;china&quot;&gt;- <strong>version_business_asia</strong>: Business Edition outside the Chinese mainland.
             * &lt;props=&quot;china&quot;&gt;- <strong>version_enterprise_asia</strong>: Ultimate Edition outside the Chinese mainland.
             * &lt;props=&quot;china&quot;&gt;- <strong>version_exclusive_cluster_asia</strong>: Virtual Exclusive Cluster Edition outside the Chinese mainland.
             * &lt;props=&quot;china&quot;&gt;- <strong>version_hybrid_cloud_standard_asia</strong>: Hybrid Cloud WAF outside the Chinese mainland.
             * &lt;props=&quot;china&quot;&gt;- <strong>version_elastic_bill</strong>: pay-as-you-go billing method edition.
             * &lt;props=&quot;china&quot;&gt;- <strong>version_elastic_bill_new</strong>: pay-as-you-go billing method 2.0 edition.</p>
             * <p>&lt;props=&quot;china&quot;&gt;If the returned value of the version parameter is not in the preceding list, confirm that you are using an Alibaba Cloud account on the Alibaba Cloud China site. </p>
             * <p>&lt;props=&quot;intl&quot;&gt;- <strong>version_pro_china</strong>: Premium Edition in the Chinese mainland.
             * &lt;props=&quot;intl&quot;&gt;- <strong>version_business_china</strong>: Business Edition in the Chinese mainland.
             * &lt;props=&quot;intl&quot;&gt;- <strong>version_enterprise_china</strong>: Ultimate Edition in the Chinese mainland.
             * &lt;props=&quot;intl&quot;&gt;- <strong>version_exclusive_china</strong>: Virtual Exclusive Cluster Edition in the Chinese mainland.
             * &lt;props=&quot;intl&quot;&gt;- <strong>version_hybrid_cloud_standard_china</strong>: Hybrid Cloud WAF in the Chinese mainland.
             * &lt;props=&quot;intl&quot;&gt;- <strong>version_pro</strong>: Premium Edition outside the Chinese mainland.
             * &lt;props=&quot;intl&quot;&gt;- <strong>version_business</strong>: Business Edition outside the Chinese mainland.
             * &lt;props=&quot;intl&quot;&gt;- <strong>version_enterprise</strong>: Ultimate Edition outside the Chinese mainland.
             * &lt;props=&quot;intl&quot;&gt;- <strong>version_exclusive</strong>: Virtual Exclusive Cluster Edition outside the Chinese mainland.
             * &lt;props=&quot;intl&quot;&gt;- <strong>version_hybrid_cloud_standard</strong>: Hybrid Cloud WAF outside the Chinese mainland.</p>
             * <p>&lt;props=&quot;intl&quot;&gt;If the returned value of the version parameter is not in the preceding list, confirm that you are using an Alibaba Cloud account on the Alibaba Cloud International site.</p>
             * <blockquote>
             * <p>This parameter is not returned when <strong>PayType</strong> is set to <strong>0</strong>, which indicates that no WAF instance is activated.</p>
             * </blockquote>
             * 
             * <strong>example:</strong>
             * <p>version_3</p>
             */
            public Builder version(String version) {
                this.version = version;
                return this;
            }

            public InstanceInfo build() {
                return new InstanceInfo(this);
            } 

        } 

    }
}
