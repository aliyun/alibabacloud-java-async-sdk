// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.push20160801.models;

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
 * {@link QueryDeviceInfoResponseBody} extends {@link TeaModel}
 *
 * <p>QueryDeviceInfoResponseBody</p>
 */
public class QueryDeviceInfoResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("DeviceInfo")
    private DeviceInfo deviceInfo;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    private QueryDeviceInfoResponseBody(Builder builder) {
        this.deviceInfo = builder.deviceInfo;
        this.requestId = builder.requestId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static QueryDeviceInfoResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return deviceInfo
     */
    public DeviceInfo getDeviceInfo() {
        return this.deviceInfo;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    public static final class Builder {
        private DeviceInfo deviceInfo; 
        private String requestId; 

        private Builder() {
        } 

        private Builder(QueryDeviceInfoResponseBody model) {
            this.deviceInfo = model.deviceInfo;
            this.requestId = model.requestId;
        } 

        /**
         * <p>The device details.</p>
         */
        public Builder deviceInfo(DeviceInfo deviceInfo) {
            this.deviceInfo = deviceInfo;
            return this;
        }

        /**
         * <p>The request ID.</p>
         * 
         * <strong>example:</strong>
         * <p>6EEF262B-EA7D-41DC-89B9-20F3D1E28194</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        public QueryDeviceInfoResponseBody build() {
            return new QueryDeviceInfoResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link QueryDeviceInfoResponseBody} extends {@link TeaModel}
     *
     * <p>QueryDeviceInfoResponseBody</p>
     */
    public static class DeviceInfo extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Account")
        private String account;

        @com.aliyun.core.annotation.NameInMap("Alias")
        private String alias;

        @com.aliyun.core.annotation.NameInMap("Brand")
        private String brand;

        @com.aliyun.core.annotation.NameInMap("DeviceId")
        private String deviceId;

        @com.aliyun.core.annotation.NameInMap("DeviceToken")
        private String deviceToken;

        @com.aliyun.core.annotation.NameInMap("DeviceType")
        private String deviceType;

        @com.aliyun.core.annotation.NameInMap("LastOnlineTime")
        private String lastOnlineTime;

        @com.aliyun.core.annotation.NameInMap("Model")
        private String model;

        @com.aliyun.core.annotation.NameInMap("Online")
        private Boolean online;

        @com.aliyun.core.annotation.NameInMap("PhoneNumber")
        private String phoneNumber;

        @com.aliyun.core.annotation.NameInMap("PushEnabled")
        private Boolean pushEnabled;

        @com.aliyun.core.annotation.NameInMap("Tags")
        private String tags;

        private DeviceInfo(Builder builder) {
            this.account = builder.account;
            this.alias = builder.alias;
            this.brand = builder.brand;
            this.deviceId = builder.deviceId;
            this.deviceToken = builder.deviceToken;
            this.deviceType = builder.deviceType;
            this.lastOnlineTime = builder.lastOnlineTime;
            this.model = builder.model;
            this.online = builder.online;
            this.phoneNumber = builder.phoneNumber;
            this.pushEnabled = builder.pushEnabled;
            this.tags = builder.tags;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static DeviceInfo create() {
            return builder().build();
        }

        /**
         * @return account
         */
        public String getAccount() {
            return this.account;
        }

        /**
         * @return alias
         */
        public String getAlias() {
            return this.alias;
        }

        /**
         * @return brand
         */
        public String getBrand() {
            return this.brand;
        }

        /**
         * @return deviceId
         */
        public String getDeviceId() {
            return this.deviceId;
        }

        /**
         * @return deviceToken
         */
        public String getDeviceToken() {
            return this.deviceToken;
        }

        /**
         * @return deviceType
         */
        public String getDeviceType() {
            return this.deviceType;
        }

        /**
         * @return lastOnlineTime
         */
        public String getLastOnlineTime() {
            return this.lastOnlineTime;
        }

        /**
         * @return model
         */
        public String getModel() {
            return this.model;
        }

        /**
         * @return online
         */
        public Boolean getOnline() {
            return this.online;
        }

        /**
         * @return phoneNumber
         */
        public String getPhoneNumber() {
            return this.phoneNumber;
        }

        /**
         * @return pushEnabled
         */
        public Boolean getPushEnabled() {
            return this.pushEnabled;
        }

        /**
         * @return tags
         */
        public String getTags() {
            return this.tags;
        }

        public static final class Builder {
            private String account; 
            private String alias; 
            private String brand; 
            private String deviceId; 
            private String deviceToken; 
            private String deviceType; 
            private String lastOnlineTime; 
            private String model; 
            private Boolean online; 
            private String phoneNumber; 
            private Boolean pushEnabled; 
            private String tags; 

            private Builder() {
            } 

            private Builder(DeviceInfo model) {
                this.account = model.account;
                this.alias = model.alias;
                this.brand = model.brand;
                this.deviceId = model.deviceId;
                this.deviceToken = model.deviceToken;
                this.deviceType = model.deviceType;
                this.lastOnlineTime = model.lastOnlineTime;
                this.model = model.model;
                this.online = model.online;
                this.phoneNumber = model.phoneNumber;
                this.pushEnabled = model.pushEnabled;
                this.tags = model.tags;
            } 

            /**
             * <p>The account bound to the device.</p>
             * 
             * <strong>example:</strong>
             * <p><a href="mailto:test@aliyun.com">test@aliyun.com</a></p>
             */
            public Builder account(String account) {
                this.account = account;
                return this;
            }

            /**
             * <p>The alias bound to the device.</p>
             * 
             * <strong>example:</strong>
             * <p>test_alias,test_alias2</p>
             */
            public Builder alias(String alias) {
                this.alias = alias;
                return this;
            }

            /**
             * <p>The device brand.</p>
             * 
             * <strong>example:</strong>
             * <p>HUAWEI</p>
             */
            public Builder brand(String brand) {
                this.brand = brand;
                return this;
            }

            /**
             * <p>The device ID.</p>
             * 
             * <strong>example:</strong>
             * <p>a64ae296f3b04a58a05b30c95****</p>
             */
            public Builder deviceId(String deviceId) {
                this.deviceId = deviceId;
                return this;
            }

            /**
             * <p>The APNs token of the iOS device.</p>
             * 
             * <strong>example:</strong>
             * <p>5ecc7b4012aaa801b63******5543ccbda6b4930d09629e936e1ac4b762a7df</p>
             */
            public Builder deviceToken(String deviceToken) {
                this.deviceToken = deviceToken;
                return this;
            }

            /**
             * <p>The device type.</p>
             * 
             * <strong>example:</strong>
             * <p>iOS</p>
             */
            public Builder deviceType(String deviceType) {
                this.deviceType = deviceType;
                return this;
            }

            /**
             * <p>The last online time.</p>
             * 
             * <strong>example:</strong>
             * <p>2018-03-27T02:19:40Z</p>
             */
            public Builder lastOnlineTime(String lastOnlineTime) {
                this.lastOnlineTime = lastOnlineTime;
                return this;
            }

            /**
             * <p>The device model.</p>
             * 
             * <strong>example:</strong>
             * <p>VOG-AL00</p>
             */
            public Builder model(String model) {
                this.model = model;
                return this;
            }

            /**
             * <p>Indicates whether the device is online.</p>
             * 
             * <strong>example:</strong>
             * <p>false</p>
             */
            public Builder online(Boolean online) {
                this.online = online;
                return this;
            }

            /**
             * <p>The mobile phone number.</p>
             * 
             * <strong>example:</strong>
             * <p>133********</p>
             */
            public Builder phoneNumber(String phoneNumber) {
                this.phoneNumber = phoneNumber;
                return this;
            }

            /**
             * <p>Indicates whether the push feature is enabled.</p>
             * 
             * <strong>example:</strong>
             * <p>true</p>
             */
            public Builder pushEnabled(Boolean pushEnabled) {
                this.pushEnabled = pushEnabled;
                return this;
            }

            /**
             * <p>The tags bound to the device.</p>
             * 
             * <strong>example:</strong>
             * <p>test_tag,test_tag2</p>
             */
            public Builder tags(String tags) {
                this.tags = tags;
                return this;
            }

            public DeviceInfo build() {
                return new DeviceInfo(this);
            } 

        } 

    }
}
