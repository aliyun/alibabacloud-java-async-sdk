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
 * {@link DescribeNotificationTargetsResponseBody} extends {@link TeaModel}
 *
 * <p>DescribeNotificationTargetsResponseBody</p>
 */
public class DescribeNotificationTargetsResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("requestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("targets")
    private java.util.List<Targets> targets;

    @com.aliyun.core.annotation.NameInMap("totalCount")
    private Integer totalCount;

    private DescribeNotificationTargetsResponseBody(Builder builder) {
        this.requestId = builder.requestId;
        this.targets = builder.targets;
        this.totalCount = builder.totalCount;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DescribeNotificationTargetsResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    /**
     * @return targets
     */
    public java.util.List<Targets> getTargets() {
        return this.targets;
    }

    /**
     * @return totalCount
     */
    public Integer getTotalCount() {
        return this.totalCount;
    }

    public static final class Builder {
        private String requestId; 
        private java.util.List<Targets> targets; 
        private Integer totalCount; 

        private Builder() {
        } 

        private Builder(DescribeNotificationTargetsResponseBody model) {
            this.requestId = model.requestId;
            this.targets = model.targets;
            this.totalCount = model.totalCount;
        } 

        /**
         * <p>Id of the request</p>
         * 
         * <strong>example:</strong>
         * <p>81A7C20D-CED4-2B35-A518-6D7E92407483</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>The list of notification targets returned in this query. Each target includes an identifier, a display name, and a list of channels.</p>
         */
        public Builder targets(java.util.List<Targets> targets) {
            this.targets = targets;
            return this;
        }

        /**
         * <p>The number of notification targets returned in this request, which is equal to the number of elements in <code>targets</code>.</p>
         * 
         * <strong>example:</strong>
         * <p>2</p>
         */
        public Builder totalCount(Integer totalCount) {
            this.totalCount = totalCount;
            return this;
        }

        public DescribeNotificationTargetsResponseBody build() {
            return new DescribeNotificationTargetsResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link DescribeNotificationTargetsResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeNotificationTargetsResponseBody</p>
     */
    public static class Channels extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("address")
        private String address;

        @com.aliyun.core.annotation.NameInMap("channelType")
        private String channelType;

        @com.aliyun.core.annotation.NameInMap("verified")
        private Boolean verified;

        private Channels(Builder builder) {
            this.address = builder.address;
            this.channelType = builder.channelType;
            this.verified = builder.verified;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Channels create() {
            return builder().build();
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
         * @return verified
         */
        public Boolean getVerified() {
            return this.verified;
        }

        public static final class Builder {
            private String address; 
            private String channelType; 
            private Boolean verified; 

            private Builder() {
            } 

            private Builder(Channels model) {
                this.address = model.address;
                this.channelType = model.channelType;
                this.verified = model.verified;
            } 

            /**
             * <p>The notification address of the channel. Email channels return email addresses, SMS and call channels return phone numbers, and webhook channels return webhook URLs.</p>
             * 
             * <strong>example:</strong>
             * <p><a href="mailto:ops@example.com">ops@example.com</a></p>
             */
            public Builder address(String address) {
                this.address = address;
                return this;
            }

            /**
             * <p>The type of the channel. The valid values are the same as the enum values of the <code>channelType</code> request parameter.</p>
             * 
             * <strong>example:</strong>
             * <p>EMAIL</p>
             */
            public Builder channelType(String channelType) {
                this.channelType = channelType;
                return this;
            }

            /**
             * <p>Indicates whether the channel address is verified. This field is returned only for email, SMS, and call channels. A value of <code>true</code> indicates that the address is verified. A value of <code>false</code> indicates that the address is not verified.</p>
             */
            public Builder verified(Boolean verified) {
                this.verified = verified;
                return this;
            }

            public Channels build() {
                return new Channels(this);
            } 

        } 

    }
    /**
     * 
     * {@link DescribeNotificationTargetsResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeNotificationTargetsResponseBody</p>
     */
    public static class Targets extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("channels")
        private java.util.List<Channels> channels;

        @com.aliyun.core.annotation.NameInMap("identifier")
        private String identifier;

        @com.aliyun.core.annotation.NameInMap("name")
        private String name;

        private Targets(Builder builder) {
            this.channels = builder.channels;
            this.identifier = builder.identifier;
            this.name = builder.name;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Targets create() {
            return builder().build();
        }

        /**
         * @return channels
         */
        public java.util.List<Channels> getChannels() {
            return this.channels;
        }

        /**
         * @return identifier
         */
        public String getIdentifier() {
            return this.identifier;
        }

        /**
         * @return name
         */
        public String getName() {
            return this.name;
        }

        public static final class Builder {
            private java.util.List<Channels> channels; 
            private String identifier; 
            private String name; 

            private Builder() {
            } 

            private Builder(Targets model) {
                this.channels = model.channels;
                this.identifier = model.identifier;
                this.name = model.name;
            } 

            /**
             * <p>The list of notification channels returned in this query. If <code>channelType</code> is specified, only channels of that type are returned for each target.</p>
             */
            public Builder channels(java.util.List<Channels> channels) {
                this.channels = channels;
                return this;
            }

            /**
             * <p>The identifier of the notification target. You can use this value to specify the receiving target when sending notifications.</p>
             * 
             * <strong>example:</strong>
             * <p>opscontact</p>
             */
            public Builder identifier(String identifier) {
                this.identifier = identifier;
                return this;
            }

            /**
             * <p>The display name of the notification target.</p>
             * 
             * <strong>example:</strong>
             * <p>Operations Duty</p>
             */
            public Builder name(String name) {
                this.name = name;
                return this;
            }

            public Targets build() {
                return new Targets(this);
            } 

        } 

    }
}
