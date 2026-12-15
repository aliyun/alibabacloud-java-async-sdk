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
 * {@link UpdateMetricStoreRequest} extends {@link RequestModel}
 *
 * <p>UpdateMetricStoreRequest</p>
 */
public class UpdateMetricStoreRequest extends Request {
    @com.aliyun.core.annotation.Host
    @com.aliyun.core.annotation.NameInMap("project")
    private String project;

    @com.aliyun.core.annotation.Path
    @com.aliyun.core.annotation.NameInMap("name")
    @com.aliyun.core.annotation.Validation(required = true)
    private String name;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("appendMeta")
    private Boolean appendMeta;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("autoSplit")
    private Boolean autoSplit;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("encryptConf")
    private EncryptConf encryptConf;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("hot_ttl")
    private Integer hotTtl;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("infrequentAccessTTL")
    private Integer infrequentAccessTTL;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("maxSplitShard")
    private Integer maxSplitShard;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("mode")
    private String mode;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("shardingPolicy")
    private ShardingPolicy shardingPolicy;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("ttl")
    private Integer ttl;

    private UpdateMetricStoreRequest(Builder builder) {
        super(builder);
        this.project = builder.project;
        this.name = builder.name;
        this.appendMeta = builder.appendMeta;
        this.autoSplit = builder.autoSplit;
        this.encryptConf = builder.encryptConf;
        this.hotTtl = builder.hotTtl;
        this.infrequentAccessTTL = builder.infrequentAccessTTL;
        this.maxSplitShard = builder.maxSplitShard;
        this.mode = builder.mode;
        this.shardingPolicy = builder.shardingPolicy;
        this.ttl = builder.ttl;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static UpdateMetricStoreRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return project
     */
    public String getProject() {
        return this.project;
    }

    /**
     * @return name
     */
    public String getName() {
        return this.name;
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

    public static final class Builder extends Request.Builder<UpdateMetricStoreRequest, Builder> {
        private String project; 
        private String name; 
        private Boolean appendMeta; 
        private Boolean autoSplit; 
        private EncryptConf encryptConf; 
        private Integer hotTtl; 
        private Integer infrequentAccessTTL; 
        private Integer maxSplitShard; 
        private String mode; 
        private ShardingPolicy shardingPolicy; 
        private Integer ttl; 

        private Builder() {
            super();
        } 

        private Builder(UpdateMetricStoreRequest request) {
            super(request);
            this.project = request.project;
            this.name = request.name;
            this.appendMeta = request.appendMeta;
            this.autoSplit = request.autoSplit;
            this.encryptConf = request.encryptConf;
            this.hotTtl = request.hotTtl;
            this.infrequentAccessTTL = request.infrequentAccessTTL;
            this.maxSplitShard = request.maxSplitShard;
            this.mode = request.mode;
            this.shardingPolicy = request.shardingPolicy;
            this.ttl = request.ttl;
        } 

        /**
         * <p>The name of the project.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>my-project</p>
         */
        public Builder project(String project) {
            this.putHostParameter("project", project);
            this.project = project;
            return this;
        }

        /**
         * <p>The name of the Metricstore.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>my_metric_store</p>
         */
        public Builder name(String name) {
            this.putPathParameter("name", name);
            this.name = name;
            return this;
        }

        /**
         * <p>Specifies whether to record public IP addresses. Default value: false.</p>
         * <ul>
         * <li>true: Records public IP addresses.</li>
         * <li>false: Does not record public IP addresses.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        public Builder appendMeta(Boolean appendMeta) {
            this.putBodyParameter("appendMeta", appendMeta);
            this.appendMeta = appendMeta;
            return this;
        }

        /**
         * <p>Specifies whether to enable automatic sharding.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        public Builder autoSplit(Boolean autoSplit) {
            this.putBodyParameter("autoSplit", autoSplit);
            this.autoSplit = autoSplit;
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
            this.putBodyParameter("encryptConf", encryptConf);
            this.encryptConf = encryptConf;
            return this;
        }

        /**
         * <p>Data retention period of data in the hot tier of the Logstore. Unit: days. Valid values: 7 to 3000. The minimum retention period is 7 days. After data retention period of data in the hot tier expires, the data is moved to the infrequent access (IA) tier. For more information, see <a href="https://help.aliyun.com/document_detail/308645.html">Intelligent tiering</a>.</p>
         * 
         * <strong>example:</strong>
         * <p>60</p>
         */
        public Builder hotTtl(Integer hotTtl) {
            this.putBodyParameter("hot_ttl", hotTtl);
            this.hotTtl = hotTtl;
            return this;
        }

        /**
         * <p>The retention period of data in the infrequent access (IA) tier. Unit: days. No minimum retention period is required. Data is moved to the archive tier after it is stored in the IA tier for at least 30 days.</p>
         * 
         * <strong>example:</strong>
         * <p>30</p>
         */
        public Builder infrequentAccessTTL(Integer infrequentAccessTTL) {
            this.putBodyParameter("infrequentAccessTTL", infrequentAccessTTL);
            this.infrequentAccessTTL = infrequentAccessTTL;
            return this;
        }

        /**
         * <p>The maximum number of shards for automatic sharding. This parameter takes effect only when autoSplit is set to true.</p>
         * 
         * <strong>example:</strong>
         * <p>64</p>
         */
        public Builder maxSplitShard(Integer maxSplitShard) {
            this.putBodyParameter("maxSplitShard", maxSplitShard);
            this.maxSplitShard = maxSplitShard;
            return this;
        }

        /**
         * <p>The type of the Metricstore.</p>
         * 
         * <strong>example:</strong>
         * <p>standard</p>
         */
        public Builder mode(String mode) {
            this.putBodyParameter("mode", mode);
            this.mode = mode;
            return this;
        }

        /**
         * <p>The hash write configuration.</p>
         */
        public Builder shardingPolicy(ShardingPolicy shardingPolicy) {
            this.putBodyParameter("shardingPolicy", shardingPolicy);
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
            this.putBodyParameter("ttl", ttl);
            this.ttl = ttl;
            return this;
        }

        @Override
        public UpdateMetricStoreRequest build() {
            return new UpdateMetricStoreRequest(this);
        } 

    } 

    /**
     * 
     * {@link UpdateMetricStoreRequest} extends {@link TeaModel}
     *
     * <p>UpdateMetricStoreRequest</p>
     */
    public static class UserCmkInfo extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("arn")
        private String arn;

        @com.aliyun.core.annotation.NameInMap("cmkKeyId")
        private String cmkKeyId;

        @com.aliyun.core.annotation.NameInMap("regionId")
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
             * 
             * <strong>example:</strong>
             * <p>f5136b95-2420-ab31-xxxxxxxxx</p>
             */
            public Builder cmkKeyId(String cmkKeyId) {
                this.cmkKeyId = cmkKeyId;
                return this;
            }

            /**
             * <p>The region where the customer master key (CMK) resides.</p>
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
     * {@link UpdateMetricStoreRequest} extends {@link TeaModel}
     *
     * <p>UpdateMetricStoreRequest</p>
     */
    public static class EncryptConf extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("enable")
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
             * <p>Specifies whether to enable data encryption.</p>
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
