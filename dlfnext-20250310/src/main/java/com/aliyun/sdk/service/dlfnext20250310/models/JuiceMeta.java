// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.dlfnext20250310.models;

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
 * {@link JuiceMeta} extends {@link TeaModel}
 *
 * <p>JuiceMeta</p>
 */
public class JuiceMeta extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("catalogId")
    private String catalogId;

    @com.aliyun.core.annotation.NameInMap("comment")
    private String comment;

    @com.aliyun.core.annotation.NameInMap("createdAt")
    private Long createdAt;

    @com.aliyun.core.annotation.NameInMap("location")
    private String location;

    @com.aliyun.core.annotation.NameInMap("metaAddress")
    private String metaAddress;

    @com.aliyun.core.annotation.NameInMap("name")
    private String name;

    @com.aliyun.core.annotation.NameInMap("status")
    private String status;

    @com.aliyun.core.annotation.NameInMap("vpcId")
    private String vpcId;

    @com.aliyun.core.annotation.NameInMap("vswitchId")
    private String vswitchId;

    @com.aliyun.core.annotation.NameInMap("zoneId")
    private String zoneId;

    private JuiceMeta(Builder builder) {
        this.catalogId = builder.catalogId;
        this.comment = builder.comment;
        this.createdAt = builder.createdAt;
        this.location = builder.location;
        this.metaAddress = builder.metaAddress;
        this.name = builder.name;
        this.status = builder.status;
        this.vpcId = builder.vpcId;
        this.vswitchId = builder.vswitchId;
        this.zoneId = builder.zoneId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static JuiceMeta create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return catalogId
     */
    public String getCatalogId() {
        return this.catalogId;
    }

    /**
     * @return comment
     */
    public String getComment() {
        return this.comment;
    }

    /**
     * @return createdAt
     */
    public Long getCreatedAt() {
        return this.createdAt;
    }

    /**
     * @return location
     */
    public String getLocation() {
        return this.location;
    }

    /**
     * @return metaAddress
     */
    public String getMetaAddress() {
        return this.metaAddress;
    }

    /**
     * @return name
     */
    public String getName() {
        return this.name;
    }

    /**
     * @return status
     */
    public String getStatus() {
        return this.status;
    }

    /**
     * @return vpcId
     */
    public String getVpcId() {
        return this.vpcId;
    }

    /**
     * @return vswitchId
     */
    public String getVswitchId() {
        return this.vswitchId;
    }

    /**
     * @return zoneId
     */
    public String getZoneId() {
        return this.zoneId;
    }

    public static final class Builder {
        private String catalogId; 
        private String comment; 
        private Long createdAt; 
        private String location; 
        private String metaAddress; 
        private String name; 
        private String status; 
        private String vpcId; 
        private String vswitchId; 
        private String zoneId; 

        private Builder() {
        } 

        private Builder(JuiceMeta model) {
            this.catalogId = model.catalogId;
            this.comment = model.comment;
            this.createdAt = model.createdAt;
            this.location = model.location;
            this.metaAddress = model.metaAddress;
            this.name = model.name;
            this.status = model.status;
            this.vpcId = model.vpcId;
            this.vswitchId = model.vswitchId;
            this.zoneId = model.zoneId;
        } 

        /**
         * <p>The catalog ID.</p>
         * 
         * <strong>example:</strong>
         * <p>clg-paimon-0123456789abcdef0123456789abcdef</p>
         */
        public Builder catalogId(String catalogId) {
            this.catalogId = catalogId;
            return this;
        }

        /**
         * <p>The comment.</p>
         * 
         * <strong>example:</strong>
         * <p>shared training data</p>
         */
        public Builder comment(String comment) {
            this.comment = comment;
            return this;
        }

        /**
         * <p>The creation time. UNIX timestamp in milliseconds.</p>
         * 
         * <strong>example:</strong>
         * <p>1704067200000</p>
         */
        public Builder createdAt(Long createdAt) {
            this.createdAt = createdAt;
            return this;
        }

        /**
         * <p>The data storage directory.</p>
         * 
         * <strong>example:</strong>
         * <p>oss://example-bucket/db-0123.db/obj_tbl-0123</p>
         */
        public Builder location(String location) {
            this.location = location;
            return this;
        }

        /**
         * <p>The file system mount address.</p>
         * 
         * <strong>example:</strong>
         * <p>dlf://example.com:12345/example-volume</p>
         */
        public Builder metaAddress(String metaAddress) {
            this.metaAddress = metaAddress;
            return this;
        }

        /**
         * <p>The JuiceMeta instance name.</p>
         * 
         * <strong>example:</strong>
         * <p>fs1</p>
         */
        public Builder name(String name) {
            this.name = name;
            return this;
        }

        /**
         * <p>The instance status. Valid values: CREATING, RUNNING, CREATE_FAILED, DELETING, and DELETE_FAILED.</p>
         * 
         * <strong>example:</strong>
         * <p>RUNNING</p>
         */
        public Builder status(String status) {
            this.status = status;
            return this;
        }

        /**
         * <p>The VPC ID.</p>
         * 
         * <strong>example:</strong>
         * <p>vpc-bp1example</p>
         */
        public Builder vpcId(String vpcId) {
            this.vpcId = vpcId;
            return this;
        }

        /**
         * <p>The vSwitch ID.</p>
         * 
         * <strong>example:</strong>
         * <p>vsw-bp1example</p>
         */
        public Builder vswitchId(String vswitchId) {
            this.vswitchId = vswitchId;
            return this;
        }

        /**
         * <p>The zone ID.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-hangzhou-j</p>
         */
        public Builder zoneId(String zoneId) {
            this.zoneId = zoneId;
            return this;
        }

        public JuiceMeta build() {
            return new JuiceMeta(this);
        } 

    } 

}
