// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.sgw20180511.models;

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
 * {@link DescribeGatewayLoggingResponseBody} extends {@link TeaModel}
 *
 * <p>DescribeGatewayLoggingResponseBody</p>
 */
public class DescribeGatewayLoggingResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("Code")
    private String code;

    @com.aliyun.core.annotation.NameInMap("GatewayLoggingStatus")
    private String gatewayLoggingStatus;

    @com.aliyun.core.annotation.NameInMap("Message")
    private String message;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("SlsLogstore")
    private String slsLogstore;

    @com.aliyun.core.annotation.NameInMap("SlsProject")
    private String slsProject;

    @com.aliyun.core.annotation.NameInMap("Success")
    private Boolean success;

    private DescribeGatewayLoggingResponseBody(Builder builder) {
        this.code = builder.code;
        this.gatewayLoggingStatus = builder.gatewayLoggingStatus;
        this.message = builder.message;
        this.requestId = builder.requestId;
        this.slsLogstore = builder.slsLogstore;
        this.slsProject = builder.slsProject;
        this.success = builder.success;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DescribeGatewayLoggingResponseBody create() {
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
     * @return gatewayLoggingStatus
     */
    public String getGatewayLoggingStatus() {
        return this.gatewayLoggingStatus;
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

    /**
     * @return slsLogstore
     */
    public String getSlsLogstore() {
        return this.slsLogstore;
    }

    /**
     * @return slsProject
     */
    public String getSlsProject() {
        return this.slsProject;
    }

    /**
     * @return success
     */
    public Boolean getSuccess() {
        return this.success;
    }

    public static final class Builder {
        private String code; 
        private String gatewayLoggingStatus; 
        private String message; 
        private String requestId; 
        private String slsLogstore; 
        private String slsProject; 
        private Boolean success; 

        private Builder() {
        } 

        private Builder(DescribeGatewayLoggingResponseBody model) {
            this.code = model.code;
            this.gatewayLoggingStatus = model.gatewayLoggingStatus;
            this.message = model.message;
            this.requestId = model.requestId;
            this.slsLogstore = model.slsLogstore;
            this.slsProject = model.slsProject;
            this.success = model.success;
        } 

        /**
         * <p>The status code. The status code 200 indicates that the request was successful.</p>
         * 
         * <strong>example:</strong>
         * <p>200</p>
         */
        public Builder code(String code) {
            this.code = code;
            return this;
        }

        /**
         * <p>The logging status of the gateway. Valid values:</p>
         * <ul>
         * <li>None: Logging is not configured for the gateway.</li>
         * <li>Enabled: Logging is enabled.</li>
         * <li>Disabled: Logging is disabled.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>Enabled</p>
         */
        public Builder gatewayLoggingStatus(String gatewayLoggingStatus) {
            this.gatewayLoggingStatus = gatewayLoggingStatus;
            return this;
        }

        /**
         * <p>The returned message.</p>
         * 
         * <strong>example:</strong>
         * <p>successful</p>
         */
        public Builder message(String message) {
            this.message = message;
            return this;
        }

        /**
         * <p>The request ID.</p>
         * 
         * <strong>example:</strong>
         * <p>17D08346-BD08-4107-BFBC-01A6AAD5F5FB</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>The Logstore name.</p>
         * 
         * <strong>example:</strong>
         * <p>alex***</p>
         */
        public Builder slsLogstore(String slsLogstore) {
            this.slsLogstore = slsLogstore;
            return this;
        }

        /**
         * <p>The project name.</p>
         * 
         * <strong>example:</strong>
         * <p>123***</p>
         */
        public Builder slsProject(String slsProject) {
            this.slsProject = slsProject;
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

        public DescribeGatewayLoggingResponseBody build() {
            return new DescribeGatewayLoggingResponseBody(this);
        } 

    } 

}
