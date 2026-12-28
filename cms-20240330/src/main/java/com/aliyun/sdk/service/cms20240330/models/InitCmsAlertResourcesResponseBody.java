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
 * {@link InitCmsAlertResourcesResponseBody} extends {@link TeaModel}
 *
 * <p>InitCmsAlertResourcesResponseBody</p>
 */
public class InitCmsAlertResourcesResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("code")
    private String code;

    @com.aliyun.core.annotation.NameInMap("message")
    private String message;

    @com.aliyun.core.annotation.NameInMap("requestId")
    private String requestId;

    private InitCmsAlertResourcesResponseBody(Builder builder) {
        this.code = builder.code;
        this.message = builder.message;
        this.requestId = builder.requestId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static InitCmsAlertResourcesResponseBody create() {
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

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    public static final class Builder {
        private String code; 
        private String message; 
        private String requestId; 

        private Builder() {
        } 

        private Builder(InitCmsAlertResourcesResponseBody model) {
            this.code = model.code;
            this.message = model.message;
            this.requestId = model.requestId;
        } 

        /**
         * <p>The business status code. The string <code>200</code> is returned when the alert resources are successfully initialized.</p>
         * 
         * <strong>example:</strong>
         * <p>200</p>
         */
        public Builder code(String code) {
            this.code = code;
            return this;
        }

        /**
         * <p>The error message returned when initialization fails. This field is omitted when initialization succeeds. An example of this field is the <code>InvalidWorkspaceName</code> error (HTTP 400) prompt returned when the workspace name contains invalid characters. A <code>code</code> value of <code>200</code> indicates successful initialization.</p>
         * 
         * <strong>example:</strong>
         * <p>The workspace name contains invalid characters.</p>
         */
        public Builder message(String message) {
            this.message = message;
            return this;
        }

        /**
         * <p>Id of the request</p>
         * 
         * <strong>example:</strong>
         * <p>7D36CBD2-8BE4-4C41-9B28-1A52BF7B54E9</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        public InitCmsAlertResourcesResponseBody build() {
            return new InitCmsAlertResourcesResponseBody(this);
        } 

    } 

}
