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
 * {@link NodeGroupStateChangeReason} extends {@link TeaModel}
 *
 * <p>NodeGroupStateChangeReason</p>
 */
public class NodeGroupStateChangeReason extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("Code")
    private String code;

    @com.aliyun.core.annotation.NameInMap("Message")
    private String message;

    private NodeGroupStateChangeReason(Builder builder) {
        this.code = builder.code;
        this.message = builder.message;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static NodeGroupStateChangeReason create() {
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

        private Builder(NodeGroupStateChangeReason model) {
            this.code = model.code;
            this.message = model.message;
        } 

        /**
         * <p>The status code. Valid values:</p>
         * <ul>
         * <li>UserRequest: The change is triggered by a user request.</li>
         * <li>OutOfStock: The requested ECS instance type is out of stock.</li>
         * <li>NotAuthorized: You are not authorized.</li>
         * <li>QuotaExceeded: The quota is exceeded.</li>
         * <li>OperationDenied: The operation is denied.</li>
         * <li>AccountException: An account exception occurred.</li>
         * <li>NodeFailure: An ECS node failure occurred.</li>
         * <li>BootstrapFailure: The bootstrap failed.</li>
         * <li>ValidationFail: Business logic validation failed.</li>
         * <li>ServiceFailure: A dependent service failed.</li>
         * <li>InternalError: An internal error occurred.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>UserRequest</p>
         */
        public Builder code(String code) {
            this.code = code;
            return this;
        }

        /**
         * <p>The detailed description of the status change.</p>
         * 
         * <strong>example:</strong>
         * <p>The instance type is required.</p>
         */
        public Builder message(String message) {
            this.message = message;
            return this;
        }

        public NodeGroupStateChangeReason build() {
            return new NodeGroupStateChangeReason(this);
        } 

    } 

}
