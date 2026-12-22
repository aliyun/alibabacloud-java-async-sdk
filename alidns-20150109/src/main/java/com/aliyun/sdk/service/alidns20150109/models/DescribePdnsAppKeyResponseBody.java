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
 * {@link DescribePdnsAppKeyResponseBody} extends {@link TeaModel}
 *
 * <p>DescribePdnsAppKeyResponseBody</p>
 */
public class DescribePdnsAppKeyResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("AppKey")
    private AppKey appKey;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    private DescribePdnsAppKeyResponseBody(Builder builder) {
        this.appKey = builder.appKey;
        this.requestId = builder.requestId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DescribePdnsAppKeyResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return appKey
     */
    public AppKey getAppKey() {
        return this.appKey;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    public static final class Builder {
        private AppKey appKey; 
        private String requestId; 

        private Builder() {
        } 

        private Builder(DescribePdnsAppKeyResponseBody model) {
            this.appKey = model.appKey;
            this.requestId = model.requestId;
        } 

        /**
         * <p>The details of the Public DNS AppKey.</p>
         */
        public Builder appKey(AppKey appKey) {
            this.appKey = appKey;
            return this;
        }

        /**
         * <p>The ID of the request.</p>
         * 
         * <strong>example:</strong>
         * <p>536E9CAD-DB30-4647-AC87-AA5CC38C5382</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        public DescribePdnsAppKeyResponseBody build() {
            return new DescribePdnsAppKeyResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link DescribePdnsAppKeyResponseBody} extends {@link TeaModel}
     *
     * <p>DescribePdnsAppKeyResponseBody</p>
     */
    public static class AppKey extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("AppKeyId")
        private String appKeyId;

        @com.aliyun.core.annotation.NameInMap("AppKeySecret")
        private String appKeySecret;

        @com.aliyun.core.annotation.NameInMap("CreateDate")
        private String createDate;

        @com.aliyun.core.annotation.NameInMap("CreateTimestamp")
        private Long createTimestamp;

        @com.aliyun.core.annotation.NameInMap("Remark")
        private String remark;

        @com.aliyun.core.annotation.NameInMap("State")
        private String state;

        private AppKey(Builder builder) {
            this.appKeyId = builder.appKeyId;
            this.appKeySecret = builder.appKeySecret;
            this.createDate = builder.createDate;
            this.createTimestamp = builder.createTimestamp;
            this.remark = builder.remark;
            this.state = builder.state;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static AppKey create() {
            return builder().build();
        }

        /**
         * @return appKeyId
         */
        public String getAppKeyId() {
            return this.appKeyId;
        }

        /**
         * @return appKeySecret
         */
        public String getAppKeySecret() {
            return this.appKeySecret;
        }

        /**
         * @return createDate
         */
        public String getCreateDate() {
            return this.createDate;
        }

        /**
         * @return createTimestamp
         */
        public Long getCreateTimestamp() {
            return this.createTimestamp;
        }

        /**
         * @return remark
         */
        public String getRemark() {
            return this.remark;
        }

        /**
         * @return state
         */
        public String getState() {
            return this.state;
        }

        public static final class Builder {
            private String appKeyId; 
            private String appKeySecret; 
            private String createDate; 
            private Long createTimestamp; 
            private String remark; 
            private String state; 

            private Builder() {
            } 

            private Builder(AppKey model) {
                this.appKeyId = model.appKeyId;
                this.appKeySecret = model.appKeySecret;
                this.createDate = model.createDate;
                this.createTimestamp = model.createTimestamp;
                this.remark = model.remark;
                this.state = model.state;
            } 

            /**
             * <p>The ID of the Public DNS AppKey.</p>
             * 
             * <strong>example:</strong>
             * <p>123456_789012</p>
             */
            public Builder appKeyId(String appKeyId) {
                this.appKeyId = appKeyId;
                return this;
            }

            /**
             * <p>The AppKey secret used to call Public DNS. Keep it secure.</p>
             * 
             * <strong>example:</strong>
             * <p>0123456789ab****0123456789abcdef</p>
             */
            public Builder appKeySecret(String appKeySecret) {
                this.appKeySecret = appKeySecret;
                return this;
            }

            /**
             * <p>The time when the AppKey was created. The time is in UTC+8 and formatted as yyyy-MM-dd HH:mm:ss.</p>
             * 
             * <strong>example:</strong>
             * <p>2024-06-14 08:00:00</p>
             */
            public Builder createDate(String createDate) {
                this.createDate = createDate;
                return this;
            }

            /**
             * <p>The timestamp of when the AppKey was created, in milliseconds.</p>
             * 
             * <strong>example:</strong>
             * <p>1527690629357</p>
             */
            public Builder createTimestamp(Long createTimestamp) {
                this.createTimestamp = createTimestamp;
                return this;
            }

            /**
             * <p>The remark specified when the AppKey was created or modified.</p>
             * 
             * <strong>example:</strong>
             * <p>Test remark</p>
             */
            public Builder remark(String remark) {
                this.remark = remark;
                return this;
            }

            /**
             * <p>The status of the AppKey. Valid values: OPENED: Enabled. CLOSED: Disabled.</p>
             * 
             * <strong>example:</strong>
             * <p>OPENED</p>
             */
            public Builder state(String state) {
                this.state = state;
                return this;
            }

            public AppKey build() {
                return new AppKey(this);
            } 

        } 

    }
}
