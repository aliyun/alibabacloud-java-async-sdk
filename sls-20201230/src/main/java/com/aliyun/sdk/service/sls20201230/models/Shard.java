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
 * {@link Shard} extends {@link TeaModel}
 *
 * <p>Shard</p>
 */
public class Shard extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("createTime")
    private Integer createTime;

    @com.aliyun.core.annotation.NameInMap("exclusiveEndKey")
    private String exclusiveEndKey;

    @com.aliyun.core.annotation.NameInMap("inclusiveBeginKey")
    private String inclusiveBeginKey;

    @com.aliyun.core.annotation.NameInMap("shardID")
    private Integer shardID;

    @com.aliyun.core.annotation.NameInMap("status")
    private String status;

    private Shard(Builder builder) {
        this.createTime = builder.createTime;
        this.exclusiveEndKey = builder.exclusiveEndKey;
        this.inclusiveBeginKey = builder.inclusiveBeginKey;
        this.shardID = builder.shardID;
        this.status = builder.status;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static Shard create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return createTime
     */
    public Integer getCreateTime() {
        return this.createTime;
    }

    /**
     * @return exclusiveEndKey
     */
    public String getExclusiveEndKey() {
        return this.exclusiveEndKey;
    }

    /**
     * @return inclusiveBeginKey
     */
    public String getInclusiveBeginKey() {
        return this.inclusiveBeginKey;
    }

    /**
     * @return shardID
     */
    public Integer getShardID() {
        return this.shardID;
    }

    /**
     * @return status
     */
    public String getStatus() {
        return this.status;
    }

    public static final class Builder {
        private Integer createTime; 
        private String exclusiveEndKey; 
        private String inclusiveBeginKey; 
        private Integer shardID; 
        private String status; 

        private Builder() {
        } 

        private Builder(Shard model) {
            this.createTime = model.createTime;
            this.exclusiveEndKey = model.exclusiveEndKey;
            this.inclusiveBeginKey = model.inclusiveBeginKey;
            this.shardID = model.shardID;
            this.status = model.status;
        } 

        /**
         * <p>The time at which the shard was created. The value is a UNIX timestamp representing the number of seconds that have elapsed since January 1, 1970, 00:00:00 UTC.</p>
         * 
         * <strong>example:</strong>
         * <p>1524222931</p>
         */
        public Builder createTime(Integer createTime) {
            this.createTime = createTime;
            return this;
        }

        /**
         * <p>The end of the MD5 hash range.</p>
         * 
         * <strong>example:</strong>
         * <p>8000000000000000000000000000000</p>
         */
        public Builder exclusiveEndKey(String exclusiveEndKey) {
            this.exclusiveEndKey = exclusiveEndKey;
            return this;
        }

        /**
         * <p>The start of the MD5 hash range. The value is included in the MD5 hash range of the shard.</p>
         * 
         * <strong>example:</strong>
         * <p>00000000000000000000000000000000</p>
         */
        public Builder inclusiveBeginKey(String inclusiveBeginKey) {
            this.inclusiveBeginKey = inclusiveBeginKey;
            return this;
        }

        /**
         * <p>shard id</p>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        public Builder shardID(Integer shardID) {
            this.shardID = shardID;
            return this;
        }

        /**
         * <p>The status of the shard. After you create a shard, the shard enters the readwrite state. If you split a shard or merge shards, the shard status changes to readonly. The newly generated shards are in the readwrite state. The status of a shard does not affect the performance of read operations that are performed on the shard. Data can be written to the shards that are in the readwrite state, but data cannot be written to the shards that are in the readonly state. Valid values:</p>
         * <ul>
         * <li>readwrite</li>
         * <li>readonly</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>readwrite</p>
         */
        public Builder status(String status) {
            this.status = status;
            return this;
        }

        public Shard build() {
            return new Shard(this);
        } 

    } 

}
