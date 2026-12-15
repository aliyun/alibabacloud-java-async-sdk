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
 * {@link GetMetricStoreResponseBody} extends {@link TeaModel}
 *
 * <p>GetMetricStoreResponseBody</p>
 */
public class GetMetricStoreResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("appendMeta")
    private Boolean appendMeta;

    @com.aliyun.core.annotation.NameInMap("autoSplit")
    private Boolean autoSplit;

    @com.aliyun.core.annotation.NameInMap("createTime")
    private Long createTime;

    @com.aliyun.core.annotation.NameInMap("encryptConf")
    private EncryptConf encryptConf;

    @com.aliyun.core.annotation.NameInMap("hot_ttl")
    private Integer hotTtl;

    @com.aliyun.core.annotation.NameInMap("infrequentAccessTTL")
    private Integer infrequentAccessTTL;

    @com.aliyun.core.annotation.NameInMap("lastModifyTime")
    private Long lastModifyTime;

    @com.aliyun.core.annotation.NameInMap("maxSplitShard")
    private Integer maxSplitShard;

    @com.aliyun.core.annotation.NameInMap("metricType")
    private String metricType;

    @com.aliyun.core.annotation.NameInMap("mode")
    private String mode;

    @com.aliyun.core.annotation.NameInMap("name")
    private String name;

    @com.aliyun.core.annotation.NameInMap("processorId")
    private String processorId;

    @com.aliyun.core.annotation.NameInMap("shardCount")
    private Integer shardCount;

    @com.aliyun.core.annotation.NameInMap("shardingPolicy")
    private ShardingPolicy shardingPolicy;

    @com.aliyun.core.annotation.NameInMap("ttl")
    private Integer ttl;

    private GetMetricStoreResponseBody(Builder builder) {
        this.appendMeta = builder.appendMeta;
        this.autoSplit = builder.autoSplit;
        this.createTime = builder.createTime;
        this.encryptConf = builder.encryptConf;
        this.hotTtl = builder.hotTtl;
        this.infrequentAccessTTL = builder.infrequentAccessTTL;
        this.lastModifyTime = builder.lastModifyTime;
        this.maxSplitShard = builder.maxSplitShard;
        this.metricType = builder.metricType;
        this.mode = builder.mode;
        this.name = builder.name;
        this.processorId = builder.processorId;
        this.shardCount = builder.shardCount;
        this.shardingPolicy = builder.shardingPolicy;
        this.ttl = builder.ttl;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetMetricStoreResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return appendMeta
     */
    public Boolean getAppendMeta() {
        return this.appendMeta;
    }

    /**
     * @return autoSplit
     */
    public Boolean getAutoSplit() {
        return this.autoSplit;
    }

    /**
     * @return createTime
     */
    public Long getCreateTime() {
        return this.createTime;
    }

    /**
     * @return encryptConf
     */
    public EncryptConf getEncryptConf() {
        return this.encryptConf;
    }

    /**
     * @return hotTtl
     */
    public Integer getHotTtl() {
        return this.hotTtl;
    }

    /**
     * @return infrequentAccessTTL
     */
    public Integer getInfrequentAccessTTL() {
        return this.infrequentAccessTTL;
    }

    /**
     * @return lastModifyTime
     */
    public Long getLastModifyTime() {
        return this.lastModifyTime;
    }

    /**
     * @return maxSplitShard
     */
    public Integer getMaxSplitShard() {
        return this.maxSplitShard;
    }

    /**
     * @return metricType
     */
    public String getMetricType() {
        return this.metricType;
    }

    /**
     * @return mode
     */
    public String getMode() {
        return this.mode;
    }

    /**
     * @return name
     */
    public String getName() {
        return this.name;
    }

    /**
     * @return processorId
     */
    public String getProcessorId() {
        return this.processorId;
    }

    /**
     * @return shardCount
     */
    public Integer getShardCount() {
        return this.shardCount;
    }

    /**
     * @return shardingPolicy
     */
    public ShardingPolicy getShardingPolicy() {
        return this.shardingPolicy;
    }

    /**
     * @return ttl
     */
    public Integer getTtl() {
        return this.ttl;
    }

    public static final class Builder {
        private Boolean appendMeta; 
        private Boolean autoSplit; 
        private Long createTime; 
        private EncryptConf encryptConf; 
        private Integer hotTtl; 
        private Integer infrequentAccessTTL; 
        private Long lastModifyTime; 
        private Integer maxSplitShard; 
        private String metricType; 
        private String mode; 
        private String name; 
        private String processorId; 
        private Integer shardCount; 
        private ShardingPolicy shardingPolicy; 
        private Integer ttl; 

        private Builder() {
        } 

        private Builder(GetMetricStoreResponseBody model) {
            this.appendMeta = model.appendMeta;
            this.autoSplit = model.autoSplit;
            this.createTime = model.createTime;
            this.encryptConf = model.encryptConf;
            this.hotTtl = model.hotTtl;
            this.infrequentAccessTTL = model.infrequentAccessTTL;
            this.lastModifyTime = model.lastModifyTime;
            this.maxSplitShard = model.maxSplitShard;
            this.metricType = model.metricType;
            this.mode = model.mode;
            this.name = model.name;
            this.processorId = model.processorId;
            this.shardCount = model.shardCount;
            this.shardingPolicy = model.shardingPolicy;
            this.ttl = model.ttl;
        } 

        /**
         * <p>Specifies whether to record the public IP addresses and the time when logs are received.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        public Builder appendMeta(Boolean appendMeta) {
            this.appendMeta = appendMeta;
            return this;
        }

        /**
         * <p>Specifies whether automatic sharding is enabled.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        public Builder autoSplit(Boolean autoSplit) {
            this.autoSplit = autoSplit;
            return this;
        }

        /**
         * <p>The time when the Metricstore was created. The value is a UNIX timestamp.</p>
         * 
         * <strong>example:</strong>
         * <p>1698933894</p>
         */
        public Builder createTime(Long createTime) {
            this.createTime = createTime;
            return this;
        }

        /**
         * <p>The data encryption configuration.</p>
         * 
         * <strong>example:</strong>
         * <p>{
         *     &quot;enable&quot;: &quot;true&quot;,
         *     &quot;encryptType&quot;: &quot;default&quot;,
         *     &quot;userCmkInfo&quot;: {
         *         &quot;cmkKeyId&quot;: &quot;f5136b95-2420-ab31-xxxxxxxxx&quot;,
         *         &quot;arn&quot;: &quot;acs:ram::13234:role/logsource&quot;,
         *         &quot;regionId&quot;: &quot;cn-hangzhou&quot;
         *     }
         * }</p>
         */
        public Builder encryptConf(EncryptConf encryptConf) {
            this.encryptConf = encryptConf;
            return this;
        }

        /**
         * <p>The retention period of data in the hot tier. Unit: days.</p>
         * 
         * <strong>example:</strong>
         * <p>60</p>
         */
        public Builder hotTtl(Integer hotTtl) {
            this.hotTtl = hotTtl;
            return this;
        }

        /**
         * <p>The retention period of data in the infrequent access (IA) tier. Unit: days.</p>
         * 
         * <strong>example:</strong>
         * <p>30</p>
         */
        public Builder infrequentAccessTTL(Integer infrequentAccessTTL) {
            this.infrequentAccessTTL = infrequentAccessTTL;
            return this;
        }

        /**
         * <p>The time when the Metricstore was last updated. The value is a UNIX timestamp.</p>
         * 
         * <strong>example:</strong>
         * <p>1712023974</p>
         */
        public Builder lastModifyTime(Long lastModifyTime) {
            this.lastModifyTime = lastModifyTime;
            return this;
        }

        /**
         * <p>The maximum number of shards for automatic sharding.</p>
         * 
         * <strong>example:</strong>
         * <p>64</p>
         */
        public Builder maxSplitShard(Integer maxSplitShard) {
            this.maxSplitShard = maxSplitShard;
            return this;
        }

        /**
         * <p>The type of the Metricstore. Example: prometheus.</p>
         * 
         * <strong>example:</strong>
         * <p>prometheus</p>
         */
        public Builder metricType(String metricType) {
            this.metricType = metricType;
            return this;
        }

        /**
         * <p>The specification type of the Metricstore. Example: standard.</p>
         * 
         * <strong>example:</strong>
         * <p>standard</p>
         */
        public Builder mode(String mode) {
            this.mode = mode;
            return this;
        }

        /**
         * <p>The name of the Metricstore.</p>
         * 
         * <strong>example:</strong>
         * <p>my_metric_store</p>
         */
        public Builder name(String name) {
            this.name = name;
            return this;
        }

        /**
         * <p>The ID of the write processor associated with the Metricstore.</p>
         * 
         * <strong>example:</strong>
         * <p>ingest-processor-1756802123-953901</p>
         */
        public Builder processorId(String processorId) {
            this.processorId = processorId;
            return this;
        }

        /**
         * <p>The number of shards.</p>
         * 
         * <strong>example:</strong>
         * <p>2</p>
         */
        public Builder shardCount(Integer shardCount) {
            this.shardCount = shardCount;
            return this;
        }

        /**
         * <p>The hash-based write configuration.</p>
         */
        public Builder shardingPolicy(ShardingPolicy shardingPolicy) {
            this.shardingPolicy = shardingPolicy;
            return this;
        }

        /**
         * <p>The data retention period. Unit: days.</p>
         * 
         * <strong>example:</strong>
         * <p>7</p>
         */
        public Builder ttl(Integer ttl) {
            this.ttl = ttl;
            return this;
        }

        public GetMetricStoreResponseBody build() {
            return new GetMetricStoreResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link GetMetricStoreResponseBody} extends {@link TeaModel}
     *
     * <p>GetMetricStoreResponseBody</p>
     */
    public static class UserCmkInfo extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("arn")
        @com.aliyun.core.annotation.Validation(required = true)
        private String arn;

        @com.aliyun.core.annotation.NameInMap("cmkKeyId")
        @com.aliyun.core.annotation.Validation(required = true)
        private String cmkKeyId;

        @com.aliyun.core.annotation.NameInMap("regionId")
        @com.aliyun.core.annotation.Validation(required = true)
        private String regionId;

        private UserCmkInfo(Builder builder) {
            this.arn = builder.arn;
            this.cmkKeyId = builder.cmkKeyId;
            this.regionId = builder.regionId;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static UserCmkInfo create() {
            return builder().build();
        }

        /**
         * @return arn
         */
        public String getArn() {
            return this.arn;
        }

        /**
         * @return cmkKeyId
         */
        public String getCmkKeyId() {
            return this.cmkKeyId;
        }

        /**
         * @return regionId
         */
        public String getRegionId() {
            return this.regionId;
        }

        public static final class Builder {
            private String arn; 
            private String cmkKeyId; 
            private String regionId; 

            private Builder() {
            } 

            private Builder(UserCmkInfo model) {
                this.arn = model.arn;
                this.cmkKeyId = model.cmkKeyId;
                this.regionId = model.regionId;
            } 

            /**
             * <p>The ARN of the RAM role.</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>acs:ram::13234:role/logsource</p>
             */
            public Builder arn(String arn) {
                this.arn = arn;
                return this;
            }

            /**
             * <p>The key ID of the customer master key (CMK).</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>f5136b95-2420-ab31-xxxxxxxxx</p>
             */
            public Builder cmkKeyId(String cmkKeyId) {
                this.cmkKeyId = cmkKeyId;
                return this;
            }

            /**
             * <p>The region where the customer master key (CMK) resides. This master key is used for encryption.</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>cn-hangzhou</p>
             */
            public Builder regionId(String regionId) {
                this.regionId = regionId;
                return this;
            }

            public UserCmkInfo build() {
                return new UserCmkInfo(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetMetricStoreResponseBody} extends {@link TeaModel}
     *
     * <p>GetMetricStoreResponseBody</p>
     */
    public static class EncryptConf extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("enable")
        @com.aliyun.core.annotation.Validation(required = true)
        private Boolean enable;

        @com.aliyun.core.annotation.NameInMap("encryptType")
        private String encryptType;

        @com.aliyun.core.annotation.NameInMap("userCmkInfo")
        private UserCmkInfo userCmkInfo;

        private EncryptConf(Builder builder) {
            this.enable = builder.enable;
            this.encryptType = builder.encryptType;
            this.userCmkInfo = builder.userCmkInfo;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static EncryptConf create() {
            return builder().build();
        }

        /**
         * @return enable
         */
        public Boolean getEnable() {
            return this.enable;
        }

        /**
         * @return encryptType
         */
        public String getEncryptType() {
            return this.encryptType;
        }

        /**
         * @return userCmkInfo
         */
        public UserCmkInfo getUserCmkInfo() {
            return this.userCmkInfo;
        }

        public static final class Builder {
            private Boolean enable; 
            private String encryptType; 
            private UserCmkInfo userCmkInfo; 

            private Builder() {
            } 

            private Builder(EncryptConf model) {
                this.enable = model.enable;
                this.encryptType = model.encryptType;
                this.userCmkInfo = model.userCmkInfo;
            } 

            /**
             * <p>Specifies whether data encryption is enabled.</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>true</p>
             */
            public Builder enable(Boolean enable) {
                this.enable = enable;
                return this;
            }

            /**
             * <p>The encryption algorithm.</p>
             * 
             * <strong>example:</strong>
             * <p>default</p>
             */
            public Builder encryptType(String encryptType) {
                this.encryptType = encryptType;
                return this;
            }

            /**
             * <p>The Bring Your Own Key (BYOK) configuration. If this parameter is not configured, the service key of Simple Log Service is used.</p>
             * 
             * <strong>example:</strong>
             * <p>{
             *         &quot;cmkKeyId&quot;: &quot;f5136b95-2420-ab31-xxxxxxxxx&quot;,
             *         &quot;arn&quot;: &quot;acs:ram::13234:role/logsource&quot;,
             *         &quot;regionId&quot;: &quot;cn-hangzhou&quot;
             * }</p>
             */
            public Builder userCmkInfo(UserCmkInfo userCmkInfo) {
                this.userCmkInfo = userCmkInfo;
                return this;
            }

            public EncryptConf build() {
                return new EncryptConf(this);
            } 

        } 

    }
}
