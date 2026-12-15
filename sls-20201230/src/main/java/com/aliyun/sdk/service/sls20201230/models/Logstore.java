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
 * {@link Logstore} extends {@link TeaModel}
 *
 * <p>Logstore</p>
 */
public class Logstore extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("appendMeta")
    private Boolean appendMeta;

    @com.aliyun.core.annotation.NameInMap("autoSplit")
    private Boolean autoSplit;

    @com.aliyun.core.annotation.NameInMap("createTime")
    private Integer createTime;

    @com.aliyun.core.annotation.NameInMap("enableModify")
    private Boolean enableModify;

    @com.aliyun.core.annotation.NameInMap("enable_tracking")
    private Boolean enableTracking;

    @com.aliyun.core.annotation.NameInMap("encrypt_conf")
    private EncryptConf encryptConf;

    @com.aliyun.core.annotation.NameInMap("hot_ttl")
    private Integer hotTtl;

    @com.aliyun.core.annotation.NameInMap("infrequentAccessTTL")
    private Integer infrequentAccessTTL;

    @com.aliyun.core.annotation.NameInMap("lastModifyTime")
    private Integer lastModifyTime;

    @com.aliyun.core.annotation.NameInMap("logstoreName")
    @com.aliyun.core.annotation.Validation(required = true)
    private String logstoreName;

    @com.aliyun.core.annotation.NameInMap("maxSplitShard")
    private Integer maxSplitShard;

    @com.aliyun.core.annotation.NameInMap("mode")
    private String mode;

    @com.aliyun.core.annotation.NameInMap("processorId")
    private String processorId;

    @com.aliyun.core.annotation.NameInMap("productType")
    private String productType;

    @com.aliyun.core.annotation.NameInMap("resourceGroupId")
    private String resourceGroupId;

    @com.aliyun.core.annotation.NameInMap("shardCount")
    @com.aliyun.core.annotation.Validation(required = true)
    private Integer shardCount;

    @com.aliyun.core.annotation.NameInMap("shardingPolicy")
    private ShardingPolicy shardingPolicy;

    @com.aliyun.core.annotation.NameInMap("telemetryType")
    private String telemetryType;

    @com.aliyun.core.annotation.NameInMap("ttl")
    @com.aliyun.core.annotation.Validation(required = true)
    private Integer ttl;

    private Logstore(Builder builder) {
        this.appendMeta = builder.appendMeta;
        this.autoSplit = builder.autoSplit;
        this.createTime = builder.createTime;
        this.enableModify = builder.enableModify;
        this.enableTracking = builder.enableTracking;
        this.encryptConf = builder.encryptConf;
        this.hotTtl = builder.hotTtl;
        this.infrequentAccessTTL = builder.infrequentAccessTTL;
        this.lastModifyTime = builder.lastModifyTime;
        this.logstoreName = builder.logstoreName;
        this.maxSplitShard = builder.maxSplitShard;
        this.mode = builder.mode;
        this.processorId = builder.processorId;
        this.productType = builder.productType;
        this.resourceGroupId = builder.resourceGroupId;
        this.shardCount = builder.shardCount;
        this.shardingPolicy = builder.shardingPolicy;
        this.telemetryType = builder.telemetryType;
        this.ttl = builder.ttl;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static Logstore create() {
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
    public Integer getCreateTime() {
        return this.createTime;
    }

    /**
     * @return enableModify
     */
    public Boolean getEnableModify() {
        return this.enableModify;
    }

    /**
     * @return enableTracking
     */
    public Boolean getEnableTracking() {
        return this.enableTracking;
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
    public Integer getLastModifyTime() {
        return this.lastModifyTime;
    }

    /**
     * @return logstoreName
     */
    public String getLogstoreName() {
        return this.logstoreName;
    }

    /**
     * @return maxSplitShard
     */
    public Integer getMaxSplitShard() {
        return this.maxSplitShard;
    }

    /**
     * @return mode
     */
    public String getMode() {
        return this.mode;
    }

    /**
     * @return processorId
     */
    public String getProcessorId() {
        return this.processorId;
    }

    /**
     * @return productType
     */
    public String getProductType() {
        return this.productType;
    }

    /**
     * @return resourceGroupId
     */
    public String getResourceGroupId() {
        return this.resourceGroupId;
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
     * @return telemetryType
     */
    public String getTelemetryType() {
        return this.telemetryType;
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
        private Integer createTime; 
        private Boolean enableModify; 
        private Boolean enableTracking; 
        private EncryptConf encryptConf; 
        private Integer hotTtl; 
        private Integer infrequentAccessTTL; 
        private Integer lastModifyTime; 
        private String logstoreName; 
        private Integer maxSplitShard; 
        private String mode; 
        private String processorId; 
        private String productType; 
        private String resourceGroupId; 
        private Integer shardCount; 
        private ShardingPolicy shardingPolicy; 
        private String telemetryType; 
        private Integer ttl; 

        private Builder() {
        } 

        private Builder(Logstore model) {
            this.appendMeta = model.appendMeta;
            this.autoSplit = model.autoSplit;
            this.createTime = model.createTime;
            this.enableModify = model.enableModify;
            this.enableTracking = model.enableTracking;
            this.encryptConf = model.encryptConf;
            this.hotTtl = model.hotTtl;
            this.infrequentAccessTTL = model.infrequentAccessTTL;
            this.lastModifyTime = model.lastModifyTime;
            this.logstoreName = model.logstoreName;
            this.maxSplitShard = model.maxSplitShard;
            this.mode = model.mode;
            this.processorId = model.processorId;
            this.productType = model.productType;
            this.resourceGroupId = model.resourceGroupId;
            this.shardCount = model.shardCount;
            this.shardingPolicy = model.shardingPolicy;
            this.telemetryType = model.telemetryType;
            this.ttl = model.ttl;
        } 

        /**
         * <p>Specifies whether to record public IP addresses. Default value: false.</p>
         * <ul>
         * <li>true: records public IP addresses.</li>
         * <li>false: does not record public IP addresses.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        public Builder appendMeta(Boolean appendMeta) {
            this.appendMeta = appendMeta;
            return this;
        }

        /**
         * <p>Specifies whether to enable automatic sharding.</p>
         * <ul>
         * <li>true: Enables automatic sharding.</li>
         * <li>false: Disables automatic sharding.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        public Builder autoSplit(Boolean autoSplit) {
            this.autoSplit = autoSplit;
            return this;
        }

        /**
         * <p>The time when the Logstore was created. The value is a UNIX timestamp representing the number of seconds that have elapsed since 00:00:00 UTC on January 1, 1970.</p>
         * 
         * <strong>example:</strong>
         * <p>1453949705</p>
         */
        public Builder createTime(Integer createTime) {
            this.createTime = createTime;
            return this;
        }

        /**
         * <p>Specifies whether to enable the log modification and deletion feature.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        public Builder enableModify(Boolean enableModify) {
            this.enableModify = enableModify;
            return this;
        }

        /**
         * <p>Specifies whether to enable the WebTracking feature. Default value: false.</p>
         * <ul>
         * <li>true: enables WebTracking.</li>
         * <li>false: disables WebTracking.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        public Builder enableTracking(Boolean enableTracking) {
            this.enableTracking = enableTracking;
            return this;
        }

        /**
         * <p>The data encryption configuration.</p>
         */
        public Builder encryptConf(EncryptConf encryptConf) {
            this.encryptConf = encryptConf;
            return this;
        }

        /**
         * <p>The retention period of data in the hot tier of the Logstore. Minimum value: 30. Unit: days.</p>
         * 
         * <strong>example:</strong>
         * <p>60</p>
         */
        public Builder hotTtl(Integer hotTtl) {
            this.hotTtl = hotTtl;
            return this;
        }

        /**
         * <p>The retention period of data in the infrequent access (IA) tier.</p>
         * 
         * <strong>example:</strong>
         * <p>30</p>
         */
        public Builder infrequentAccessTTL(Integer infrequentAccessTTL) {
            this.infrequentAccessTTL = infrequentAccessTTL;
            return this;
        }

        /**
         * <p>The time when the Logstore was last updated. The value is a UNIX timestamp representing the number of seconds that have elapsed since 00:00:00 UTC on January 1, 1970.</p>
         * 
         * <strong>example:</strong>
         * <p>1524155379</p>
         */
        public Builder lastModifyTime(Integer lastModifyTime) {
            this.lastModifyTime = lastModifyTime;
            return this;
        }

        /**
         * <p>The name of the Logstore.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>my-logstore</p>
         */
        public Builder logstoreName(String logstoreName) {
            this.logstoreName = logstoreName;
            return this;
        }

        /**
         * <p>The maximum number of shards for automatic sharding. Minimum value: 1. Maximum value: 64.</p>
         * 
         * <strong>example:</strong>
         * <p>6</p>
         */
        public Builder maxSplitShard(Integer maxSplitShard) {
            this.maxSplitShard = maxSplitShard;
            return this;
        }

        /**
         * <p>Simple Log Service provides two types of Logstores: Standard and Query.</p>
         * <ul>
         * <li><strong>standard</strong>: supports the all-in-one data analytics feature of Simple Log Service and is suitable for scenarios such as real-time monitoring, interactive analysis, and building full-stack observability systems.</li>
         * <li><strong>query</strong>: supports high-performance queries. The index traffic fee is about half of that of the Standard type, but SQL analysis is not supported. It is suitable for scenarios with large data volumes, long retention periods (weeks or months), and no log analysis requirements.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>standard</p>
         */
        public Builder mode(String mode) {
            this.mode = mode;
            return this;
        }

        /**
         * <p>IngestProcessor ID</p>
         * 
         * <strong>example:</strong>
         * <p>ingest-processor-1756802123-953901</p>
         */
        public Builder processorId(String processorId) {
            this.processorId = processorId;
            return this;
        }

        /**
         * <p>The product type to which the logs belong.</p>
         * 
         * <strong>example:</strong>
         * <p>aliyun</p>
         */
        public Builder productType(String productType) {
            this.productType = productType;
            return this;
        }

        /**
         * <p>The resource group.</p>
         * 
         * <strong>example:</strong>
         * <p>rg-acf******sq</p>
         */
        public Builder resourceGroupId(String resourceGroupId) {
            this.resourceGroupId = resourceGroupId;
            return this;
        }

        /**
         * <p>The number of shards.</p>
         * <p>This parameter is required.</p>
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
         * <p>The log type to query. Valid values:</p>
         * <ul>
         * <li>Metrics: time series storage.</li>
         * <li>None: non-time series storage.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>Metrics</p>
         */
        public Builder telemetryType(String telemetryType) {
            this.telemetryType = telemetryType;
            return this;
        }

        /**
         * <p>The data retention period, in days. Valid values: 1 to 3650. A value of 3650 indicates permanent retention.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder ttl(Integer ttl) {
            this.ttl = ttl;
            return this;
        }

        public Logstore build() {
            return new Logstore(this);
        } 

    } 

}
