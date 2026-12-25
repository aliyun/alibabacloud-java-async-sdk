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
 * {@link DescribeAccountConfigResponseBody} extends {@link TeaModel}
 *
 * <p>DescribeAccountConfigResponseBody</p>
 */
public class DescribeAccountConfigResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("Code")
    private String code;

    @com.aliyun.core.annotation.NameInMap("IsSupportClientSideEncryption")
    private Boolean isSupportClientSideEncryption;

    @com.aliyun.core.annotation.NameInMap("IsSupportElasticGatewayBeta")
    private Boolean isSupportElasticGatewayBeta;

    @com.aliyun.core.annotation.NameInMap("IsSupportGatewayLogging")
    private Boolean isSupportGatewayLogging;

    @com.aliyun.core.annotation.NameInMap("IsSupportServerSideEncryption")
    private Boolean isSupportServerSideEncryption;

    @com.aliyun.core.annotation.NameInMap("Message")
    private String message;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("Success")
    private Boolean success;

    private DescribeAccountConfigResponseBody(Builder builder) {
        this.code = builder.code;
        this.isSupportClientSideEncryption = builder.isSupportClientSideEncryption;
        this.isSupportElasticGatewayBeta = builder.isSupportElasticGatewayBeta;
        this.isSupportGatewayLogging = builder.isSupportGatewayLogging;
        this.isSupportServerSideEncryption = builder.isSupportServerSideEncryption;
        this.message = builder.message;
        this.requestId = builder.requestId;
        this.success = builder.success;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DescribeAccountConfigResponseBody create() {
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
     * @return isSupportClientSideEncryption
     */
    public Boolean getIsSupportClientSideEncryption() {
        return this.isSupportClientSideEncryption;
    }

    /**
     * @return isSupportElasticGatewayBeta
     */
    public Boolean getIsSupportElasticGatewayBeta() {
        return this.isSupportElasticGatewayBeta;
    }

    /**
     * @return isSupportGatewayLogging
     */
    public Boolean getIsSupportGatewayLogging() {
        return this.isSupportGatewayLogging;
    }

    /**
     * @return isSupportServerSideEncryption
     */
    public Boolean getIsSupportServerSideEncryption() {
        return this.isSupportServerSideEncryption;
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
     * @return success
     */
    public Boolean getSuccess() {
        return this.success;
    }

    public static final class Builder {
        private String code; 
        private Boolean isSupportClientSideEncryption; 
        private Boolean isSupportElasticGatewayBeta; 
        private Boolean isSupportGatewayLogging; 
        private Boolean isSupportServerSideEncryption; 
        private String message; 
        private String requestId; 
        private Boolean success; 

        private Builder() {
        } 

        private Builder(DescribeAccountConfigResponseBody model) {
            this.code = model.code;
            this.isSupportClientSideEncryption = model.isSupportClientSideEncryption;
            this.isSupportElasticGatewayBeta = model.isSupportElasticGatewayBeta;
            this.isSupportGatewayLogging = model.isSupportGatewayLogging;
            this.isSupportServerSideEncryption = model.isSupportServerSideEncryption;
            this.message = model.message;
            this.requestId = model.requestId;
            this.success = model.success;
        } 

        /**
         * <p>The status code. A value of 200 indicates success, and other status codes indicate errors.</p>
         * 
         * <strong>example:</strong>
         * <p>200</p>
         */
        public Builder code(String code) {
            this.code = code;
            return this;
        }

        /**
         * <p><strong>[Deprecated]</strong>.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        public Builder isSupportClientSideEncryption(Boolean isSupportClientSideEncryption) {
            this.isSupportClientSideEncryption = isSupportClientSideEncryption;
            return this;
        }

        /**
         * <p><strong>[Deprecated]</strong>.</p>
         */
        public Builder isSupportElasticGatewayBeta(Boolean isSupportElasticGatewayBeta) {
            this.isSupportElasticGatewayBeta = isSupportElasticGatewayBeta;
            return this;
        }

        /**
         * <p>Indicates whether the account supports gateway log monitoring. Valid values:</p>
         * <ul>
         * <li>true: Supported.</li>
         * <li>false: Not supported.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        public Builder isSupportGatewayLogging(Boolean isSupportGatewayLogging) {
            this.isSupportGatewayLogging = isSupportGatewayLogging;
            return this;
        }

        /**
         * <p><strong>[Deprecated]</strong>.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        public Builder isSupportServerSideEncryption(Boolean isSupportServerSideEncryption) {
            this.isSupportServerSideEncryption = isSupportServerSideEncryption;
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
         * <p>ADBBF2E5-3B01-54D3-B2CA-F09EBD48****</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>The request result. Valid values:</p>
         * <ul>
         * <li>true: The request succeeded.</li>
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

        public DescribeAccountConfigResponseBody build() {
            return new DescribeAccountConfigResponseBody(this);
        } 

    } 

}
