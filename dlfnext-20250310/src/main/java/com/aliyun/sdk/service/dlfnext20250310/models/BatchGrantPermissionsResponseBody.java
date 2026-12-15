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
 * {@link BatchGrantPermissionsResponseBody} extends {@link TeaModel}
 *
 * <p>BatchGrantPermissionsResponseBody</p>
 */
public class BatchGrantPermissionsResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("errorMessage")
    private String errorMessage;

    @com.aliyun.core.annotation.NameInMap("failurePermissions")
    private java.util.List<FailurePermission> failurePermissions;

    @com.aliyun.core.annotation.NameInMap("success")
    private Boolean success;

    private BatchGrantPermissionsResponseBody(Builder builder) {
        this.errorMessage = builder.errorMessage;
        this.failurePermissions = builder.failurePermissions;
        this.success = builder.success;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static BatchGrantPermissionsResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return errorMessage
     */
    public String getErrorMessage() {
        return this.errorMessage;
    }

    /**
     * @return failurePermissions
     */
    public java.util.List<FailurePermission> getFailurePermissions() {
        return this.failurePermissions;
    }

    /**
     * @return success
     */
    public Boolean getSuccess() {
        return this.success;
    }

    public static final class Builder {
        private String errorMessage; 
        private java.util.List<FailurePermission> failurePermissions; 
        private Boolean success; 

        private Builder() {
        } 

        private Builder(BatchGrantPermissionsResponseBody model) {
            this.errorMessage = model.errorMessage;
            this.failurePermissions = model.failurePermissions;
            this.success = model.success;
        } 

        /**
         * <p>The business error message. This value is not empty when success is set to false, and is empty when success is set to true.</p>
         * 
         * <strong>example:</strong>
         * <p>null</p>
         */
        public Builder errorMessage(String errorMessage) {
            this.errorMessage = errorMessage;
            return this;
        }

        /**
         * <p>The list of failed grants.</p>
         */
        public Builder failurePermissions(java.util.List<FailurePermission> failurePermissions) {
            this.failurePermissions = failurePermissions;
            return this;
        }

        /**
         * <p>Indicates whether the API call is successful.</p>
         * 
         * <strong>example:</strong>
         * <p>True</p>
         */
        public Builder success(Boolean success) {
            this.success = success;
            return this;
        }

        public BatchGrantPermissionsResponseBody build() {
            return new BatchGrantPermissionsResponseBody(this);
        } 

    } 

}
