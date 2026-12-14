// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.cms20240330.models;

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
 * {@link AlertTargetConflictFailure} extends {@link TeaModel}
 *
 * <p>AlertTargetConflictFailure</p>
 */
public class AlertTargetConflictFailure extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("code")
    private String code;

    @com.aliyun.core.annotation.NameInMap("message")
    private String message;

    private AlertTargetConflictFailure(Builder builder) {
        this.code = builder.code;
        this.message = builder.message;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static AlertTargetConflictFailure create() {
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

        private Builder(AlertTargetConflictFailure model) {
            this.code = model.code;
            this.message = model.message;
        } 

        /**
         * <p>The security failure code during the detection phase, which is not an API call error code.</p>
         * 
         * <strong>example:</strong>
         * <p>DETECTION_READ_TIMEOUT</p>
         */
        public Builder code(String code) {
            this.code = code;
            return this;
        }

        /**
         * <p>The general security failure description, which does not contain customer configurations, SQL statements, URLs, or credentials.</p>
         * 
         * <strong>example:</strong>
         * <p>The detection timed out while reading source data. Try again later</p>
         */
        public Builder message(String message) {
            this.message = message;
            return this;
        }

        public AlertTargetConflictFailure build() {
            return new AlertTargetConflictFailure(this);
        } 

    } 

}
