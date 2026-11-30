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
 * {@link JobFailure} extends {@link TeaModel}
 *
 * <p>JobFailure</p>
 */
public class JobFailure extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("failedAt")
    private Long failedAt;

    @com.aliyun.core.annotation.NameInMap("message")
    private String message;

    @com.aliyun.core.annotation.NameInMap("reason")
    private String reason;

    private JobFailure(Builder builder) {
        this.failedAt = builder.failedAt;
        this.message = builder.message;
        this.reason = builder.reason;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static JobFailure create() {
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

        private Builder(JobFailure model) {
            this.failedAt = model.failedAt;
            this.message = model.message;
            this.reason = model.reason;
        } 

        /**
         * <p>The time when the deployment fails.</p>
         * 
         * <strong>example:</strong>
         * <p>1660120062</p>
         */
        public Builder failedAt(Long failedAt) {
            this.failedAt = failedAt;
            return this;
        }

        /**
         * <p>The details of the failure.</p>
         * 
         * <strong>example:</strong>
         * <p>Kubernetes deployment resource with name job-8b7db913-5b1f-4ac5-a332-8d50f342**** is not progressing.</p>
         */
        public Builder message(String message) {
            this.message = message;
            return this;
        }

        /**
         * <p>The reason for the failure.</p>
         * 
         * <strong>example:</strong>
         * <p>KubernetesDeploymentNotProgressing</p>
         */
        public Builder reason(String reason) {
            this.reason = reason;
            return this;
        }

        public JobFailure build() {
            return new JobFailure(this);
        } 

    } 

}
