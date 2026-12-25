// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.kvcachestore20260617.models;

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
 * {@link GetPoolResponseBody} extends {@link TeaModel}
 *
 * <p>GetPoolResponseBody</p>
 */
public class GetPoolResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("Pool")
    private Pool pool;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    private GetPoolResponseBody(Builder builder) {
        this.pool = builder.pool;
        this.requestId = builder.requestId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetPoolResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return pool
     */
    public Pool getPool() {
        return this.pool;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    public static final class Builder {
        private Pool pool; 
        private String requestId; 

        private Builder() {
        } 

        private Builder(GetPoolResponseBody model) {
            this.pool = model.pool;
            this.requestId = model.requestId;
        } 

        /**
         * <p>The pool details.</p>
         */
        public Builder pool(Pool pool) {
            this.pool = pool;
            return this;
        }

        /**
         * <p>The request ID.</p>
         * 
         * <strong>example:</strong>
         * <p>request-id-xxx</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        public GetPoolResponseBody build() {
            return new GetPoolResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link GetPoolResponseBody} extends {@link TeaModel}
     *
     * <p>GetPoolResponseBody</p>
     */
    public static class Pool extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("AccessEndpoint")
        private String accessEndpoint;

        @com.aliyun.core.annotation.NameInMap("CreateTime")
        private String createTime;

        @com.aliyun.core.annotation.NameInMap("Description")
        private String description;

        @com.aliyun.core.annotation.NameInMap("EndpointServiceWhitelist")
        private java.util.List<String> endpointServiceWhitelist;

        @com.aliyun.core.annotation.NameInMap("Name")
        private String name;

        @com.aliyun.core.annotation.NameInMap("PoolId")
        private String poolId;

        @com.aliyun.core.annotation.NameInMap("RegionId")
        private String regionId;

        @com.aliyun.core.annotation.NameInMap("Status")
        private String status;

        @com.aliyun.core.annotation.NameInMap("ZoneId")
        private String zoneId;

        private Pool(Builder builder) {
            this.accessEndpoint = builder.accessEndpoint;
            this.createTime = builder.createTime;
            this.description = builder.description;
            this.endpointServiceWhitelist = builder.endpointServiceWhitelist;
            this.name = builder.name;
            this.poolId = builder.poolId;
            this.regionId = builder.regionId;
            this.status = builder.status;
            this.zoneId = builder.zoneId;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Pool create() {
            return builder().build();
        }

        /**
         * @return accessEndpoint
         */
        public String getAccessEndpoint() {
            return this.accessEndpoint;
        }

        /**
         * @return createTime
         */
        public String getCreateTime() {
            return this.createTime;
        }

        /**
         * @return description
         */
        public String getDescription() {
            return this.description;
        }

        /**
         * @return endpointServiceWhitelist
         */
        public java.util.List<String> getEndpointServiceWhitelist() {
            return this.endpointServiceWhitelist;
        }

        /**
         * @return name
         */
        public String getName() {
            return this.name;
        }

        /**
         * @return poolId
         */
        public String getPoolId() {
            return this.poolId;
        }

        /**
         * @return regionId
         */
        public String getRegionId() {
            return this.regionId;
        }

        /**
         * @return status
         */
        public String getStatus() {
            return this.status;
        }

        /**
         * @return zoneId
         */
        public String getZoneId() {
            return this.zoneId;
        }

        public static final class Builder {
            private String accessEndpoint; 
            private String createTime; 
            private String description; 
            private java.util.List<String> endpointServiceWhitelist; 
            private String name; 
            private String poolId; 
            private String regionId; 
            private String status; 
            private String zoneId; 

            private Builder() {
            } 

            private Builder(Pool model) {
                this.accessEndpoint = model.accessEndpoint;
                this.createTime = model.createTime;
                this.description = model.description;
                this.endpointServiceWhitelist = model.endpointServiceWhitelist;
                this.name = model.name;
                this.poolId = model.poolId;
                this.regionId = model.regionId;
                this.status = model.status;
                this.zoneId = model.zoneId;
            } 

            /**
             * <p>The access endpoint, which is the user-side endpoint domain name. This parameter is returned only when the access link is Active.</p>
             * 
             * <strong>example:</strong>
             * <p>ep-xxxxx.epsrv-xxxxx.cn-hangzhou.privatelink.aliyuncs.com</p>
             */
            public Builder accessEndpoint(String accessEndpoint) {
                this.accessEndpoint = accessEndpoint;
                return this;
            }

            /**
             * <p>The creation time in ISO 8601 format.</p>
             * 
             * <strong>example:</strong>
             * <p>2026-06-18T10:00:00Z</p>
             */
            public Builder createTime(String createTime) {
                this.createTime = createTime;
                return this;
            }

            /**
             * <p>The pool description.</p>
             * 
             * <strong>example:</strong>
             * <p>production g3 pool</p>
             */
            public Builder description(String description) {
                this.description = description;
                return this;
            }

            /**
             * <p>The list of account UIDs in the endpoint service whitelist.</p>
             */
            public Builder endpointServiceWhitelist(java.util.List<String> endpointServiceWhitelist) {
                this.endpointServiceWhitelist = endpointServiceWhitelist;
                return this;
            }

            /**
             * <p>The pool name.</p>
             * 
             * <strong>example:</strong>
             * <p>production-pool</p>
             */
            public Builder name(String name) {
                this.name = name;
                return this;
            }

            /**
             * <p>Pool ID</p>
             * 
             * <strong>example:</strong>
             * <p>kvcs-pool-xxx</p>
             */
            public Builder poolId(String poolId) {
                this.poolId = poolId;
                return this;
            }

            /**
             * <p>The region ID.</p>
             * 
             * <strong>example:</strong>
             * <p>cn-hangzhou</p>
             */
            public Builder regionId(String regionId) {
                this.regionId = regionId;
                return this;
            }

            /**
             * <p>The pool status. Valid values: Creating, Created, Stopping, Stopped, Resuming, and Deleting.</p>
             * 
             * <strong>example:</strong>
             * <p>Created</p>
             */
            public Builder status(String status) {
                this.status = status;
                return this;
            }

            /**
             * <p>The zone ID.</p>
             * 
             * <strong>example:</strong>
             * <p>cn-hangzhou-a</p>
             */
            public Builder zoneId(String zoneId) {
                this.zoneId = zoneId;
                return this;
            }

            public Pool build() {
                return new Pool(this);
            } 

        } 

    }
}
