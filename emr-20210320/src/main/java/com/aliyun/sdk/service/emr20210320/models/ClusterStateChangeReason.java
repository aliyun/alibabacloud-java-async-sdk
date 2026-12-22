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
 * {@link ClusterStateChangeReason} extends {@link TeaModel}
 *
 * <p>ClusterStateChangeReason</p>
 */
public class ClusterStateChangeReason extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("Code")
    private String code;

    @com.aliyun.core.annotation.NameInMap("Message")
    private String message;

    private ClusterStateChangeReason(Builder builder) {
        this.code = builder.code;
        this.message = builder.message;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ClusterStateChangeReason create() {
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

        private Builder(ClusterStateChangeReason model) {
            this.code = model.code;
            this.message = model.message;
        } 

        /**
         * <p>The status code. Valid values:</p>
         * <ul>
         * <li>UserRequest: User request.</li>
         * <li>OutOfStock: The requested ECS instance type is out of stock.</li>
         * <li>NotAuthorized: Unauthorized.</li>
         * <li>QuotaExceeded: Quota exceeded.</li>
         * <li>OperationDenied: Operation denied.</li>
         * <li>AccountException: Account exception.</li>
         * <li>NodeFailure: ECS node failure.</li>
         * <li>BootstrapFailure: Bootstrap failure.</li>
         * <li>ValidationFail: Business logic validation failure.</li>
         * <li>ServiceFailure: Dependent service failure.</li>
         * <li>InternalError: Internal error.</li>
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
         * <p>The status change message.</p>
         * 
         * <strong>example:</strong>
         * <p>The requested resource is sold out in the specified zone, try other types of resources or other regions and zones.</p>
         */
        public Builder message(String message) {
            this.message = message;
            return this;
        }

        public ClusterStateChangeReason build() {
            return new ClusterStateChangeReason(this);
        } 

    } 

}
