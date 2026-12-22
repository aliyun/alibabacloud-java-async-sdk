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
 * {@link StateChangeReason} extends {@link TeaModel}
 *
 * <p>StateChangeReason</p>
 */
public class StateChangeReason extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("Code")
    private String code;

    @com.aliyun.core.annotation.NameInMap("Message")
    private String message;

    private StateChangeReason(Builder builder) {
        this.code = builder.code;
        this.message = builder.message;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static StateChangeReason create() {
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

        private Builder(StateChangeReason model) {
            this.code = model.code;
            this.message = model.message;
        } 

        /**
         * <p>The status code. Valid values:</p>
         * <ul>
         * <li>UserRequest: user request</li>
         * <li>QuotaExceeded: quota exceeded</li>
         * <li>InternalError: internal error</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>MissingParameter</p>
         */
        public Builder code(String code) {
            this.code = code;
            return this;
        }

        /**
         * <p>The description.</p>
         * 
         * <strong>example:</strong>
         * <p>The instance type is required.</p>
         */
        public Builder message(String message) {
            this.message = message;
            return this;
        }

        public StateChangeReason build() {
            return new StateChangeReason(this);
        } 

    } 

}
