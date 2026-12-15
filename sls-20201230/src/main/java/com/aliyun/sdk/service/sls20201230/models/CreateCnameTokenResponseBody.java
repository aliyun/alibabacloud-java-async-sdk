// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.sls20201230.models;

import com.aliyun.sdk.gateway.sls.*;
import darabonba.core.*;
import darabonba.core.async.*;
import darabonba.core.sync.*;
import darabonba.core.client.*;
import darabonba.core.RequestModel;
import darabonba.core.TeaModel;
import com.aliyun.sdk.gateway.sls.models.*;

/**
 * 
 * {@link CreateCnameTokenResponseBody} extends {@link TeaModel}
 *
 * <p>CreateCnameTokenResponseBody</p>
 */
public class CreateCnameTokenResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("expireTime")
    private Long expireTime;

    @com.aliyun.core.annotation.NameInMap("hostRecord")
    private String hostRecord;

    @com.aliyun.core.annotation.NameInMap("token")
    private String token;

    private CreateCnameTokenResponseBody(Builder builder) {
        this.expireTime = builder.expireTime;
        this.hostRecord = builder.hostRecord;
        this.token = builder.token;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static CreateCnameTokenResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return expireTime
     */
    public Long getExpireTime() {
        return this.expireTime;
    }

    /**
     * @return hostRecord
     */
    public String getHostRecord() {
        return this.hostRecord;
    }

    /**
     * @return token
     */
    public String getToken() {
        return this.token;
    }

    public static final class Builder {
        private Long expireTime; 
        private String hostRecord; 
        private String token; 

        private Builder() {
        } 

        private Builder(CreateCnameTokenResponseBody model) {
            this.expireTime = model.expireTime;
            this.hostRecord = model.hostRecord;
            this.token = model.token;
        } 

        /**
         * <p>The expiration time of the verification token. The value is a UNIX timestamp in seconds. By default, the token expires 72 hours after it is created.</p>
         * 
         * <strong>example:</strong>
         * <p>1796961600</p>
         */
        public Builder expireTime(Long expireTime) {
            this.expireTime = expireTime;
            return this;
        }

        /**
         * <p>The full TXT host record name that must be added to the DNS provider. The fixed format is <code>_dnsauth.&lt;cname&gt;</code>.</p>
         * 
         * <strong>example:</strong>
         * <p>_dnsauth.logs.example.com</p>
         */
        public Builder hostRecord(String hostRecord) {
            this.hostRecord = hostRecord;
            return this;
        }

        /**
         * <p>The system-generated domain ownership verification token, which is used as the DNS TXT record value.</p>
         * 
         * <strong>example:</strong>
         * <p>76e45690f2f9a6d2bee909c7c8b19121</p>
         */
        public Builder token(String token) {
            this.token = token;
            return this;
        }

        public CreateCnameTokenResponseBody build() {
            return new CreateCnameTokenResponseBody(this);
        } 

    } 

}
