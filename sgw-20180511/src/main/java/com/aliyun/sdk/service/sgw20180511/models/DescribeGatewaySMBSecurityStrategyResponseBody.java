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
 * {@link DescribeGatewaySMBSecurityStrategyResponseBody} extends {@link TeaModel}
 *
 * <p>DescribeGatewaySMBSecurityStrategyResponseBody</p>
 */
public class DescribeGatewaySMBSecurityStrategyResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("Code")
    private String code;

    @com.aliyun.core.annotation.NameInMap("Message")
    private String message;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("SecurityStrategy")
    private String securityStrategy;

    @com.aliyun.core.annotation.NameInMap("SmbEncryptStrategy")
    private String smbEncryptStrategy;

    @com.aliyun.core.annotation.NameInMap("Success")
    private Boolean success;

    private DescribeGatewaySMBSecurityStrategyResponseBody(Builder builder) {
        this.code = builder.code;
        this.message = builder.message;
        this.requestId = builder.requestId;
        this.securityStrategy = builder.securityStrategy;
        this.smbEncryptStrategy = builder.smbEncryptStrategy;
        this.success = builder.success;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DescribeGatewaySMBSecurityStrategyResponseBody create() {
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

    /**
     * @return securityStrategy
     */
    public String getSecurityStrategy() {
        return this.securityStrategy;
    }

    /**
     * @return smbEncryptStrategy
     */
    public String getSmbEncryptStrategy() {
        return this.smbEncryptStrategy;
    }

    /**
     * @return success
     */
    public Boolean getSuccess() {
        return this.success;
    }

    public static final class Builder {
        private String code; 
        private String message; 
        private String requestId; 
        private String securityStrategy; 
        private String smbEncryptStrategy; 
        private Boolean success; 

        private Builder() {
        } 

        private Builder(DescribeGatewaySMBSecurityStrategyResponseBody model) {
            this.code = model.code;
            this.message = model.message;
            this.requestId = model.requestId;
            this.securityStrategy = model.securityStrategy;
            this.smbEncryptStrategy = model.smbEncryptStrategy;
            this.success = model.success;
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
         * <p>395B1136-982E-4F95-BDCE-7323FFEF499E</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>The security level. Valid values:</p>
         * <ul>
         * <li>ClientNegotiated: Client negotiation.</li>
         * <li>EnforceSigning: Enforced signing.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>ClientNegotiated</p>
         */
        public Builder securityStrategy(String securityStrategy) {
            this.securityStrategy = securityStrategy;
            return this;
        }

        /**
         * <p>The SMB encryption level. Valid values:</p>
         * <ul>
         * <li>ClientNegotiated: Client negotiation.</li>
         * <li>EnforceEncryption: Enforced encryption (AES-128-CCM).</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>ClientNegotiated</p>
         */
        public Builder smbEncryptStrategy(String smbEncryptStrategy) {
            this.smbEncryptStrategy = smbEncryptStrategy;
            return this;
        }

        /**
         * <p>Indicates whether the request is successful. Valid values:</p>
         * <ul>
         * <li><p>true: Successful.</p>
         * </li>
         * <li><p>false: Failed.</p>
         * </li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        public Builder success(Boolean success) {
            this.success = success;
            return this;
        }

        public DescribeGatewaySMBSecurityStrategyResponseBody build() {
            return new DescribeGatewaySMBSecurityStrategyResponseBody(this);
        } 

    } 

}
