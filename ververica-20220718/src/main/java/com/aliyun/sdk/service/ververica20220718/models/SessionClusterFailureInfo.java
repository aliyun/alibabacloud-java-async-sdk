// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.ververica20220718.models;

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
 * {@link SessionClusterFailureInfo} extends {@link TeaModel}
 *
 * <p>SessionClusterFailureInfo</p>
 */
public class SessionClusterFailureInfo extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("failedAt")
    private Long failedAt;

    @com.aliyun.core.annotation.NameInMap("message")
    private String message;

    @com.aliyun.core.annotation.NameInMap("reason")
    private String reason;

    private SessionClusterFailureInfo(Builder builder) {
        this.failedAt = builder.failedAt;
        this.message = builder.message;
        this.reason = builder.reason;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static SessionClusterFailureInfo create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return failedAt
     */
    public Long getFailedAt() {
        return this.failedAt;
    }

    /**
     * @return message
     */
    public String getMessage() {
        return this.message;
    }

    /**
     * @return reason
     */
    public String getReason() {
        return this.reason;
    }

    public static final class Builder {
        private Long failedAt; 
        private String message; 
        private String reason; 

        private Builder() {
        } 

        private Builder(SessionClusterFailureInfo model) {
            this.failedAt = model.failedAt;
            this.message = model.message;
            this.reason = model.reason;
        } 

        /**
         * <p>The failure time.</p>
         * 
         * <strong>example:</strong>
         * <p>1660120062</p>
         */
        public Builder failedAt(Long failedAt) {
            this.failedAt = failedAt;
            return this;
        }

        /**
         * <p>The failure message.</p>
         * 
         * <strong>example:</strong>
         * <p>Session集群启动失败。</p>
         */
        public Builder message(String message) {
            this.message = message;
            return this;
        }

        /**
         * <p>The failure cause.</p>
         * 
         * <strong>example:</strong>
         * <p>KubernetesDeploymentNotProgressing</p>
         */
        public Builder reason(String reason) {
            this.reason = reason;
            return this;
        }

        public SessionClusterFailureInfo build() {
            return new SessionClusterFailureInfo(this);
        } 

    } 

}
