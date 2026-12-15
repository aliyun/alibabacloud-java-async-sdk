// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.sls20201230.models;

import com.aliyun.sdk.gateway.sls.*;
import darabonba.core.*;
import darabonba.core.async.*;
import darabonba.core.sync.*;
import darabonba.core.client.*;
import darabonba.core.RequestModel;
import darabonba.core.TeaModel;
import com.aliyun.sdk.gateway.sls.models.*;

/**
 * 
 * {@link ShardingPolicy} extends {@link TeaModel}
 *
 * <p>ShardingPolicy</p>
 */
public class ShardingPolicy extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("enabled")
    private Boolean enabled;

    @com.aliyun.core.annotation.NameInMap("queryActiveTime")
    private Long queryActiveTime;

    @com.aliyun.core.annotation.NameInMap("shardGroup")
    private ShardGroup shardGroup;

    @com.aliyun.core.annotation.NameInMap("shardHash")
    private ShardHash shardHash;

    private ShardingPolicy(Builder builder) {
        this.enabled = builder.enabled;
        this.queryActiveTime = builder.queryActiveTime;
        this.shardGroup = builder.shardGroup;
        this.shardHash = builder.shardHash;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ShardingPolicy create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return enabled
     */
    public Boolean getEnabled() {
        return this.enabled;
    }

    /**
     * @return queryActiveTime
     */
    public Long getQueryActiveTime() {
        return this.queryActiveTime;
    }

    /**
     * @return shardGroup
     */
    public ShardGroup getShardGroup() {
        return this.shardGroup;
    }

    /**
     * @return shardHash
     */
    public ShardHash getShardHash() {
        return this.shardHash;
    }

    public static final class Builder {
        private Boolean enabled; 
        private Long queryActiveTime; 
        private ShardGroup shardGroup; 
        private ShardHash shardHash; 

        private Builder() {
        } 

        private Builder(ShardingPolicy model) {
            this.enabled = model.enabled;
            this.queryActiveTime = model.queryActiveTime;
            this.shardGroup = model.shardGroup;
            this.shardHash = model.shardHash;
        } 

        /**
         * <p>The enablement status. Default value: true. If you set the value to false, the shardingPolicy feature is disabled.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        public Builder enabled(Boolean enabled) {
            this.enabled = enabled;
            return this;
        }

        /**
         * <p>The effective period of the query. The value is a UNIX timestamp.</p>
         * 
         * <strong>example:</strong>
         * <p>1764659409</p>
         */
        public Builder queryActiveTime(Long queryActiveTime) {
            this.queryActiveTime = queryActiveTime;
            return this;
        }

        /**
         * <p>The ShardGroup configuration. The hash range of the entire Logstore is evenly split into multiple ShardGroups of the same size. The system calculates the first-level hash of the data to be written and writes the data to the corresponding ShardGroup.</p>
         */
        public Builder shardGroup(ShardGroup shardGroup) {
            this.shardGroup = shardGroup;
            return this;
        }

        /**
         * <p>The ShardHash configuration. This configuration is the second-level hash and is used to select a shard within a ShardGroup for writing.</p>
         */
        public Builder shardHash(ShardHash shardHash) {
            this.shardHash = shardHash;
            return this;
        }

        public ShardingPolicy build() {
            return new ShardingPolicy(this);
        } 

    } 

    /**
     * 
     * {@link ShardingPolicy} extends {@link TeaModel}
     *
     * <p>ShardingPolicy</p>
     */
    public static class ShardGroup extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("groupCount")
        @com.aliyun.core.annotation.Validation(required = true)
        private Integer groupCount;

        @com.aliyun.core.annotation.NameInMap("keys")
        @com.aliyun.core.annotation.Validation(required = true)
        private java.util.List<String> keys;

        private ShardGroup(Builder builder) {
            this.groupCount = builder.groupCount;
            this.keys = builder.keys;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static ShardGroup create() {
            return builder().build();
        }

        /**
         * @return groupCount
         */
        public Integer getGroupCount() {
            return this.groupCount;
        }

        /**
         * @return keys
         */
        public java.util.List<String> getKeys() {
            return this.keys;
        }

        public static final class Builder {
            private Integer groupCount; 
            private java.util.List<String> keys; 

            private Builder() {
            } 

            private Builder(ShardGroup model) {
                this.groupCount = model.groupCount;
                this.keys = model.keys;
            } 

            /**
             * <p>The number of ShardGroups. The value must be a power of 2 and must be less than the number of shards. The value is typically in the range of 4 to 32.</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>8</p>
             */
            public Builder groupCount(Integer groupCount) {
                this.groupCount = groupCount;
                return this;
            }

            /**
             * <p>The keys used to calculate hashes. The keys are case-sensitive and order-sensitive. The keys must be unique.</p>
             * <p>This parameter is required.</p>
             */
            public Builder keys(java.util.List<String> keys) {
                this.keys = keys;
                return this;
            }

            public ShardGroup build() {
                return new ShardGroup(this);
            } 

        } 

    }
    /**
     * 
     * {@link ShardingPolicy} extends {@link TeaModel}
     *
     * <p>ShardingPolicy</p>
     */
    public static class ShardHash extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("keys")
        @com.aliyun.core.annotation.Validation(required = true)
        private java.util.List<String> keys;

        @com.aliyun.core.annotation.NameInMap("maxHashCount")
        @com.aliyun.core.annotation.Validation(required = true)
        private Integer maxHashCount;

        private ShardHash(Builder builder) {
            this.keys = builder.keys;
            this.maxHashCount = builder.maxHashCount;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static ShardHash create() {
            return builder().build();
        }

        /**
         * @return keys
         */
        public java.util.List<String> getKeys() {
            return this.keys;
        }

        /**
         * @return maxHashCount
         */
        public Integer getMaxHashCount() {
            return this.maxHashCount;
        }

        public static final class Builder {
            private java.util.List<String> keys; 
            private Integer maxHashCount; 

            private Builder() {
            } 

            private Builder(ShardHash model) {
                this.keys = model.keys;
                this.maxHashCount = model.maxHashCount;
            } 

            /**
             * <p>The keys used to calculate hashes. The keys are case-sensitive and order-sensitive. The keys must be unique.</p>
             * <p>This parameter is required.</p>
             */
            public Builder keys(java.util.List<String> keys) {
                this.keys = keys;
                return this;
            }

            /**
             * <p>The number of hash retries. If a write fails, the system switches to another hash value to retry the write. Valid values: 1, 2, and 4. The value 1 indicates no retry. The value 2 indicates a maximum of one retry. The value 4 indicates a maximum of three retries.</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>2</p>
             */
            public Builder maxHashCount(Integer maxHashCount) {
                this.maxHashCount = maxHashCount;
                return this;
            }

            public ShardHash build() {
                return new ShardHash(this);
            } 

        } 

    }
}
