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
 * {@link AsyncDraftDeployResult} extends {@link TeaModel}
 *
 * <p>AsyncDraftDeployResult</p>
 */
public class AsyncDraftDeployResult extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("artifactValidationDetail")
    private ValidateStatementResult artifactValidationDetail;

    @com.aliyun.core.annotation.NameInMap("deploymentId")
    private String deploymentId;

    @com.aliyun.core.annotation.NameInMap("message")
    private String message;

    @com.aliyun.core.annotation.NameInMap("success")
    private Boolean success;

    @com.aliyun.core.annotation.NameInMap("ticketStatus")
    private String ticketStatus;

    private AsyncDraftDeployResult(Builder builder) {
        this.artifactValidationDetail = builder.artifactValidationDetail;
        this.deploymentId = builder.deploymentId;
        this.message = builder.message;
        this.success = builder.success;
        this.ticketStatus = builder.ticketStatus;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static AsyncDraftDeployResult create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return artifactValidationDetail
     */
    public ValidateStatementResult getArtifactValidationDetail() {
        return this.artifactValidationDetail;
    }

    /**
     * @return deploymentId
     */
    public String getDeploymentId() {
        return this.deploymentId;
    }

    /**
     * @return message
     */
    public String getMessage() {
        return this.message;
    }

    /**
     * @return success
     */
    public Boolean getSuccess() {
        return this.success;
    }

    /**
     * @return ticketStatus
     */
    public String getTicketStatus() {
        return this.ticketStatus;
    }

    public static final class Builder {
        private ValidateStatementResult artifactValidationDetail; 
        private String deploymentId; 
        private String message; 
        private Boolean success; 
        private String ticketStatus; 

        private Builder() {
        } 

        private Builder(AsyncDraftDeployResult model) {
            this.artifactValidationDetail = model.artifactValidationDetail;
            this.deploymentId = model.deploymentId;
            this.message = model.message;
            this.success = model.success;
            this.ticketStatus = model.ticketStatus;
        } 

        /**
         * <p>The verification result of the SQL syntax.</p>
         */
        public Builder artifactValidationDetail(ValidateStatementResult artifactValidationDetail) {
            this.artifactValidationDetail = artifactValidationDetail;
            return this;
        }

        /**
         * <p>The deployment ID.</p>
         * 
         * <strong>example:</strong>
         * <p>CBC799F0-AS7S-1D30-8A4F-882ED4DD****</p>
         */
        public Builder deploymentId(String deploymentId) {
            this.deploymentId = deploymentId;
            return this;
        }

        /**
         * <p>The information about the deployment result.</p>
         * 
         * <strong>example:</strong>
         * <p>&quot;Validation error: SQL validate failed&quot;</p>
         */
        public Builder message(String message) {
            this.message = message;
            return this;
        }

        /**
         * <p>Indicates whether the request was successful.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        public Builder success(Boolean success) {
            this.success = success;
            return this;
        }

        /**
         * <p>The state of the execution.</p>
         * 
         * <strong>example:</strong>
         * <p>FINISHED</p>
         */
        public Builder ticketStatus(String ticketStatus) {
            this.ticketStatus = ticketStatus;
            return this;
        }

        public AsyncDraftDeployResult build() {
            return new AsyncDraftDeployResult(this);
        } 

    } 

}
