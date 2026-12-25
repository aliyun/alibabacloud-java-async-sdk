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
 * {@link DescribeGatewayADInfoResponseBody} extends {@link TeaModel}
 *
 * <p>DescribeGatewayADInfoResponseBody</p>
 */
public class DescribeGatewayADInfoResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("Code")
    private String code;

    @com.aliyun.core.annotation.NameInMap("DomainName")
    private String domainName;

    @com.aliyun.core.annotation.NameInMap("IsEnabled")
    private Boolean isEnabled;

    @com.aliyun.core.annotation.NameInMap("Message")
    private String message;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("ServerIp")
    private String serverIp;

    @com.aliyun.core.annotation.NameInMap("Success")
    private Boolean success;

    @com.aliyun.core.annotation.NameInMap("Username")
    private String username;

    private DescribeGatewayADInfoResponseBody(Builder builder) {
        this.code = builder.code;
        this.domainName = builder.domainName;
        this.isEnabled = builder.isEnabled;
        this.message = builder.message;
        this.requestId = builder.requestId;
        this.serverIp = builder.serverIp;
        this.success = builder.success;
        this.username = builder.username;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DescribeGatewayADInfoResponseBody create() {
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
     * @return domainName
     */
    public String getDomainName() {
        return this.domainName;
    }

    /**
     * @return isEnabled
     */
    public Boolean getIsEnabled() {
        return this.isEnabled;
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
     * @return serverIp
     */
    public String getServerIp() {
        return this.serverIp;
    }

    /**
     * @return success
     */
    public Boolean getSuccess() {
        return this.success;
    }

    /**
     * @return username
     */
    public String getUsername() {
        return this.username;
    }

    public static final class Builder {
        private String code; 
        private String domainName; 
        private Boolean isEnabled; 
        private String message; 
        private String requestId; 
        private String serverIp; 
        private Boolean success; 
        private String username; 

        private Builder() {
        } 

        private Builder(DescribeGatewayADInfoResponseBody model) {
            this.code = model.code;
            this.domainName = model.domainName;
            this.isEnabled = model.isEnabled;
            this.message = model.message;
            this.requestId = model.requestId;
            this.serverIp = model.serverIp;
            this.success = model.success;
            this.username = model.username;
        } 

        /**
         * <p>The status code. A status code of 200 indicates that the request is successful.</p>
         * 
         * <strong>example:</strong>
         * <p>200</p>
         */
        public Builder code(String code) {
            this.code = code;
            return this;
        }

        /**
         * <p>The domain name used to connect to the AD server.</p>
         * 
         * <strong>example:</strong>
         * <p>ad.aliyundoc.com</p>
         */
        public Builder domainName(String domainName) {
            this.domainName = domainName;
            return this;
        }

        /**
         * <p>Indicates whether the AD server is enabled. Valid values:</p>
         * <ul>
         * <li><p>true: The AD server is enabled.</p>
         * </li>
         * <li><p>false: The AD server is disabled.</p>
         * </li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        public Builder isEnabled(Boolean isEnabled) {
            this.isEnabled = isEnabled;
            return this;
        }

        /**
         * <p>The description of the request result.</p>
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
         * <p>BB2D3121-8271-5DD7-9957-D52433FF****</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>The IP address of the AD server.</p>
         * 
         * <strong>example:</strong>
         * <p><code>47.101.**.**</code>*</p>
         */
        public Builder serverIp(String serverIp) {
            this.serverIp = serverIp;
            return this;
        }

        /**
         * <p>The call result. Valid values:</p>
         * <ul>
         * <li>true: The request is successful.                                </li>
         * <li>false: The request failed.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        public Builder success(Boolean success) {
            this.success = success;
            return this;
        }

        /**
         * <p>The domain administrator username.</p>
         * 
         * <strong>example:</strong>
         * <p>administrator</p>
         */
        public Builder username(String username) {
            this.username = username;
            return this;
        }

        public DescribeGatewayADInfoResponseBody build() {
            return new DescribeGatewayADInfoResponseBody(this);
        } 

    } 

}
