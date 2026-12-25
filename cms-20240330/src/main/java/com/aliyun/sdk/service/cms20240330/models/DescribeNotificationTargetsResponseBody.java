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
         * requestId.
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * targets.
         */
        public Builder targets(java.util.List<Targets> targets) {
            this.targets = targets;
            return this;
        }

        /**
         * totalCount.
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
             * address.
             */
            public Builder address(String address) {
                this.address = address;
                return this;
            }

            /**
             * channelType.
             */
            public Builder channelType(String channelType) {
                this.channelType = channelType;
                return this;
            }

            /**
             * verified.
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
             * channels.
             */
            public Builder channels(java.util.List<Channels> channels) {
                this.channels = channels;
                return this;
            }

            /**
             * identifier.
             */
            public Builder identifier(String identifier) {
                this.identifier = identifier;
                return this;
            }

            /**
             * name.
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
