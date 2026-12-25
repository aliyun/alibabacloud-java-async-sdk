// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.dm20151123.models;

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
 * {@link ValidateEmailResponseBody} extends {@link TeaModel}
 *
 * <p>ValidateEmailResponseBody</p>
 */
public class ValidateEmailResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("DomainPart")
    private String domainPart;

    @com.aliyun.core.annotation.NameInMap("IsAsync")
    private Boolean isAsync;

    @com.aliyun.core.annotation.NameInMap("IsFreeMail")
    private Boolean isFreeMail;

    @com.aliyun.core.annotation.NameInMap("LocalPart")
    private String localPart;

    @com.aliyun.core.annotation.NameInMap("Provider")
    private String provider;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("Status")
    @com.aliyun.core.annotation.Validation(required = true)
    private String status;

    @com.aliyun.core.annotation.NameInMap("SubStatus")
    @com.aliyun.core.annotation.Validation(required = true)
    private String subStatus;

    private ValidateEmailResponseBody(Builder builder) {
        this.domainPart = builder.domainPart;
        this.isAsync = builder.isAsync;
        this.isFreeMail = builder.isFreeMail;
        this.localPart = builder.localPart;
        this.provider = builder.provider;
        this.requestId = builder.requestId;
        this.status = builder.status;
        this.subStatus = builder.subStatus;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ValidateEmailResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return domainPart
     */
    public String getDomainPart() {
        return this.domainPart;
    }

    /**
     * @return isAsync
     */
    public Boolean getIsAsync() {
        return this.isAsync;
    }

    /**
     * @return isFreeMail
     */
    public Boolean getIsFreeMail() {
        return this.isFreeMail;
    }

    /**
     * @return localPart
     */
    public String getLocalPart() {
        return this.localPart;
    }

    /**
     * @return provider
     */
    public String getProvider() {
        return this.provider;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    /**
     * @return status
     */
    public String getStatus() {
        return this.status;
    }

    /**
     * @return subStatus
     */
    public String getSubStatus() {
        return this.subStatus;
    }

    public static final class Builder {
        private String domainPart; 
        private Boolean isAsync; 
        private Boolean isFreeMail; 
        private String localPart; 
        private String provider; 
        private String requestId; 
        private String status; 
        private String subStatus; 

        private Builder() {
        } 

        private Builder(ValidateEmailResponseBody model) {
            this.domainPart = model.domainPart;
            this.isAsync = model.isAsync;
            this.isFreeMail = model.isFreeMail;
            this.localPart = model.localPart;
            this.provider = model.provider;
            this.requestId = model.requestId;
            this.status = model.status;
            this.subStatus = model.subStatus;
        } 

        /**
         * <p>The domain part of the email address parsed through syntax validation. The value is converted to lowercase.</p>
         * 
         * <strong>example:</strong>
         * <p>yyy.com</p>
         */
        public Builder domainPart(String domainPart) {
            this.domainPart = domainPart;
            return this;
        }

        /**
         * <p>Indicates whether the request has been transferred to the server-side asynchronous processing workflow.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        public Builder isAsync(Boolean isAsync) {
            this.isAsync = isAsync;
            return this;
        }

        /**
         * <p>Indicates whether the address is a free email address.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        public Builder isFreeMail(Boolean isFreeMail) {
            this.isFreeMail = isFreeMail;
            return this;
        }

        /**
         * <p>The local part of the email address parsed through syntax validation. The value is converted to lowercase and the plus sign part is removed.</p>
         * 
         * <strong>example:</strong>
         * <p>bsldzpdfugo734</p>
         */
        public Builder localPart(String localPart) {
            this.localPart = localPart;
            return this;
        }

        /**
         * <p>The email provider category of the address.</p>
         * 
         * <strong>example:</strong>
         * <p>Gmail</p>
         */
        public Builder provider(String provider) {
            this.provider = provider;
            return this;
        }

        /**
         * <p>The request ID.</p>
         * 
         * <strong>example:</strong>
         * <p>xxxx-xxxx-xxxx-xxxx</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>The status of the validated email address.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>VALID</p>
         */
        public Builder status(String status) {
            this.status = status;
            return this;
        }

        /**
         * <p>The substatus of the validated email address, which provides a detailed description of the status.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>UNSPECIFIED</p>
         */
        public Builder subStatus(String subStatus) {
            this.subStatus = subStatus;
            return this;
        }

        public ValidateEmailResponseBody build() {
            return new ValidateEmailResponseBody(this);
        } 

    } 

}
