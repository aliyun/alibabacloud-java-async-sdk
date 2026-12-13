// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.polardbx20200202.models;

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
 * {@link RestoreDBInstanceResponseBody} extends {@link TeaModel}
 *
 * <p>RestoreDBInstanceResponseBody</p>
 */
public class RestoreDBInstanceResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("ConfigVersion")
    private Long configVersion;

    @com.aliyun.core.annotation.NameInMap("DBInstanceName")
    private String DBInstanceName;

    @com.aliyun.core.annotation.NameInMap("OrderId")
    private String orderId;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("Status")
    private String status;

    private RestoreDBInstanceResponseBody(Builder builder) {
        this.configVersion = builder.configVersion;
        this.DBInstanceName = builder.DBInstanceName;
        this.orderId = builder.orderId;
        this.requestId = builder.requestId;
        this.status = builder.status;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static RestoreDBInstanceResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return configVersion
     */
    public Long getConfigVersion() {
        return this.configVersion;
    }

    /**
     * @return DBInstanceName
     */
    public String getDBInstanceName() {
        return this.DBInstanceName;
    }

    /**
     * @return orderId
     */
    public String getOrderId() {
        return this.orderId;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    /**
     * @return status
     */
    public String getStatus() {
        return this.status;
    }

    public static final class Builder {
        private Long configVersion; 
        private String DBInstanceName; 
        private String orderId; 
        private String requestId; 
        private String status; 

        private Builder() {
        } 

        private Builder(RestoreDBInstanceResponseBody model) {
            this.configVersion = model.configVersion;
            this.DBInstanceName = model.DBInstanceName;
            this.orderId = model.orderId;
            this.requestId = model.requestId;
            this.status = model.status;
        } 

        /**
         * <p>The version number of the serverless configuration. The version number increments after the configuration is changed.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder configVersion(Long configVersion) {
            this.configVersion = configVersion;
            return this;
        }

        /**
         * <p>The name of the instance.</p>
         * 
         * <strong>example:</strong>
         * <p>pxc-*********</p>
         */
        public Builder DBInstanceName(String DBInstanceName) {
            this.DBInstanceName = DBInstanceName;
            return this;
        }

        /**
         * <p>The order ID.</p>
         * 
         * <strong>example:</strong>
         * <p>12345</p>
         */
        public Builder orderId(String orderId) {
            this.orderId = orderId;
            return this;
        }

        /**
         * <p>The request ID.</p>
         * 
         * <strong>example:</strong>
         * <p>9B2F3840-XXXX-XXXX-XXXX-2D5C3A31797C</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>The current status of the serverless operation or configuration.</p>
         * 
         * <strong>example:</strong>
         * <p>ACTIVE</p>
         */
        public Builder status(String status) {
            this.status = status;
            return this;
        }

        public RestoreDBInstanceResponseBody build() {
            return new RestoreDBInstanceResponseBody(this);
        } 

    } 

}
