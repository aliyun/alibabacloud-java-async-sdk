// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.starops20260428.models;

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
 * {@link GetSatelliteResponseBody} extends {@link TeaModel}
 *
 * <p>GetSatelliteResponseBody</p>
 */
public class GetSatelliteResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("requestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("satellite")
    private Satellite satellite;

    private GetSatelliteResponseBody(Builder builder) {
        this.requestId = builder.requestId;
        this.satellite = builder.satellite;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetSatelliteResponseBody create() {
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
     * @return satellite
     */
    public Satellite getSatellite() {
        return this.satellite;
    }

    public static final class Builder {
        private String requestId; 
        private Satellite satellite; 

        private Builder() {
        } 

        private Builder(GetSatelliteResponseBody model) {
            this.requestId = model.requestId;
            this.satellite = model.satellite;
        } 

        /**
         * <p>The request ID.</p>
         * 
         * <strong>example:</strong>
         * <p>0E5B3C2A-1D4F-4A6B-8C9D-7E1F2A3B4C5D</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>The detailed information about the environment agent, including the binding token.</p>
         */
        public Builder satellite(Satellite satellite) {
            this.satellite = satellite;
            return this;
        }

        public GetSatelliteResponseBody build() {
            return new GetSatelliteResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link GetSatelliteResponseBody} extends {@link TeaModel}
     *
     * <p>GetSatelliteResponseBody</p>
     */
    public static class Satellite extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("createTime")
        private String createTime;

        @com.aliyun.core.annotation.NameInMap("description")
        private String description;

        @com.aliyun.core.annotation.NameInMap("satelliteId")
        private String satelliteId;

        @com.aliyun.core.annotation.NameInMap("satelliteName")
        private String satelliteName;

        @com.aliyun.core.annotation.NameInMap("token")
        private String token;

        @com.aliyun.core.annotation.NameInMap("updateTime")
        private String updateTime;

        private Satellite(Builder builder) {
            this.createTime = builder.createTime;
            this.description = builder.description;
            this.satelliteId = builder.satelliteId;
            this.satelliteName = builder.satelliteName;
            this.token = builder.token;
            this.updateTime = builder.updateTime;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Satellite create() {
            return builder().build();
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
         * @return satelliteId
         */
        public String getSatelliteId() {
            return this.satelliteId;
        }

        /**
         * @return satelliteName
         */
        public String getSatelliteName() {
            return this.satelliteName;
        }

        /**
         * @return token
         */
        public String getToken() {
            return this.token;
        }

        /**
         * @return updateTime
         */
        public String getUpdateTime() {
            return this.updateTime;
        }

        public static final class Builder {
            private String createTime; 
            private String description; 
            private String satelliteId; 
            private String satelliteName; 
            private String token; 
            private String updateTime; 

            private Builder() {
            } 

            private Builder(Satellite model) {
                this.createTime = model.createTime;
                this.description = model.description;
                this.satelliteId = model.satelliteId;
                this.satelliteName = model.satelliteName;
                this.token = model.token;
                this.updateTime = model.updateTime;
            } 

            /**
             * <p>The creation time. The time is in ISO 8601 format (UTC) and accurate to seconds.</p>
             * 
             * <strong>example:</strong>
             * <p>2026-10-13T08:00:00Z</p>
             */
            public Builder createTime(String createTime) {
                this.createTime = createTime;
                return this;
            }

            /**
             * <p>The description of the environment agent. If not set, this field is an empty string.</p>
             * 
             * <strong>example:</strong>
             * <p>Environment agent in the production network</p>
             */
            public Builder description(String description) {
                this.description = description;
                return this;
            }

            /**
             * <p>The ID of the environment agent (Satellite).</p>
             * 
             * <strong>example:</strong>
             * <p>sat-0123456789abcdef</p>
             */
            public Builder satelliteId(String satelliteId) {
                this.satelliteId = satelliteId;
                return this;
            }

            /**
             * <p>The name of the environment agent.</p>
             * 
             * <strong>example:</strong>
             * <p>prod-network</p>
             */
            public Builder satelliteName(String satelliteName) {
                this.satelliteName = satelliteName;
                return this;
            }

            /**
             * <p>The binding token. The token is in the format of st- followed by 32 lowercase hexadecimal characters. It is used to bind an environment agent to a machine. Anyone with this token can bind a machine to this environment agent, so keep it secure. After a machine is unbound, you can use the same token to bind a new machine.</p>
             * 
             * <strong>example:</strong>
             * <p>st-0123456789abcdef0123456789abcdef</p>
             */
            public Builder token(String token) {
                this.token = token;
                return this;
            }

            /**
             * <p>The last update time. The time is in ISO 8601 format (UTC) and accurate to seconds.</p>
             * 
             * <strong>example:</strong>
             * <p>2026-10-13T08:00:00Z</p>
             */
            public Builder updateTime(String updateTime) {
                this.updateTime = updateTime;
                return this;
            }

            public Satellite build() {
                return new Satellite(this);
            } 

        } 

    }
}
