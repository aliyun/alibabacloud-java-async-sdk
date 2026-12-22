// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.emr20210320.models;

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
 * {@link OperationStateChangeReason} extends {@link TeaModel}
 *
 * <p>OperationStateChangeReason</p>
 */
public class OperationStateChangeReason extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("Code")
    private String code;

    @com.aliyun.core.annotation.NameInMap("Message")
    private String message;

    private OperationStateChangeReason(Builder builder) {
        this.code = builder.code;
        this.message = builder.message;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static OperationStateChangeReason create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return code
     */
    public String getCode() {
        return this.code;
    }

    /**
     * @return message
     */
    public String getMessage() {
        return this.message;
    }

    public static final class Builder {
        private String code; 
        private String message; 

        private Builder() {
        } 

        private Builder(OperationStateChangeReason model) {
            this.code = model.code;
            this.message = model.message;
        } 

        /**
         * <p>The operation status code. Valid values:</p>
         * <ul>
         * <li>UserRequest: user request</li>
         * <li>OutOfStock: out of stock for the requested ECS instance type</li>
         * <li>NotAuthorized: not authorized</li>
         * <li>QuotaExceeded: quota exceeded</li>
         * <li>OperationDenied: operation denied</li>
         * <li>AccountException: account exception</li>
         * <li>NodeFailure: ECS node failure</li>
         * <li>BootstrapFailure: bootstrap failure</li>
         * <li>ValidationFail: business logic validation failure</li>
         * <li>ServiceFailure: dependent service failure</li>
         * <li>InternalError: internal error</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>OutOfStock</p>
         */
        public Builder code(String code) {
            this.code = code;
            return this;
        }

        /**
         * <p>The operation status change message.</p>
         * 
         * <strong>example:</strong>
         * <p>The requested resource is sold out in the specified zone, try other types of resources or other regions and zones.</p>
         */
        public Builder message(String message) {
            this.message = message;
            return this;
        }

        public OperationStateChangeReason build() {
            return new OperationStateChangeReason(this);
        } 

    } 

}
